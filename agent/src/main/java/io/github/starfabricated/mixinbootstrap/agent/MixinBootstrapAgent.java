package io.github.starfabricated.mixinbootstrap.agent;

import com.llamalad7.mixinextras.MixinExtrasBootstrap;
import io.github.starfabricated.mixinbootstrap.agent.classloader.ModClassLoader;
import io.github.starfabricated.mixinbootstrap.agent.utils.ModScanner;
import io.github.starfabricated.mixinbootstrap.agent.utils.PathUtil;
import io.github.starfabricated.mixinbootstrap.agent.utils.MixinTransformerFactory;
import io.github.starfabricated.mixinbootstrap.api.MixinLibAPI;
import lombok.Getter;
import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.spongepowered.asm.launch.MixinBootstrap;
import org.spongepowered.asm.mixin.Mixins;
import org.spongepowered.asm.mixin.transformer.IMixinTransformer;

import java.lang.instrument.Instrumentation;
import java.net.URL;
import java.util.Objects;

public class MixinBootstrapAgent {

    @Getter
    public static final Logger LOGGER = createLogger();

    public static void premain(String arg, Instrumentation inst) {
        String modsPath = PathUtil.getModsPath();

        LOGGER.info("Scanning mods at: " + modsPath);

        ModScanner.ScanResult result = ModScanner.scan(modsPath);

        LOGGER.info("Found " + result.configs().size() + " mixin configs, "
                + result.jarFiles().size() + " mod jars");

        // 1. 初始化单例 ModClassLoader，承载所有 mod jar
        URL[] jarUrls = result.jarFiles().stream()
                .map(f -> {
                    try { return f.toURI().toURL(); }
                    catch (Exception e) { return null; }
                })
                .filter(Objects::nonNull)
                .toArray(URL[]::new);
        ModClassLoader.init(jarUrls, MixinBootstrapAgent.class.getClassLoader());

        // 2. 启动 Mixin 子系统
        MixinBootstrap.init();

        // 3. 创建 MixinTransformer（通过工厂反射）
        //     必须抢在 MixinExtras 之前，因为 MixinExtras 需要一个 active transformer
        IMixinTransformer mixinTransformer = MixinTransformerFactory.create();

        // 4. 注册 MixinTransformer 到 Instrumentation
        inst.addTransformer(MixinTransformerFactory.wrap(mixinTransformer), true);

        // 5. 启动 MixinExtras（需要 active transformer 已就位）
        MixinExtrasBootstrap.init();

        // 6. 注册 agent API
        initAgentAPI(inst);

        // 7. 注册 mixin configs
        for (String configPath : result.configs()) {
            Mixins.addConfiguration(configPath);
        }

        // 8. 触发注入
        MixinBootstrap.getPlatform().inject();

        // 9. 设置 TCCL
        Thread.currentThread().setContextClassLoader(ModClassLoader.getInstance());

        LOGGER.info("MixinBootstrap agent initialized");
    }

    private static void initAgentAPI(Instrumentation inst) {
        MixinLibAPI.setAgentAPI(new MixinAgentAPI(inst));
    }

    private static Logger createLogger() {
        URL config = MixinBootstrapAgent.class.getResource("/mixinlib.log4j.properties");
        if (config != null) {
            System.setProperty("log4j.configurationFile", config.getPath());
            PropertyConfigurator.configure(config);
        }
        return LogManager.getLogger(MixinBootstrapAgent.class.getSimpleName());
    }
}
