package io.github.starfabricated.mixinbootstrap.mixin;


import com.fs.starfarer.StarfarerLauncher;
import io.github.starfabricated.mixinbootstrap.MixinModAPI;
import io.github.starfabricated.mixinbootstrap.api.MixinLibAPI;
import io.github.starfabricated.mixinbootstrap.api.post.IMixinLibEntrypointPlugin;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ServiceLoader;

@Mixin(StarfarerLauncher.class)
public class StarfarerLauncherMixin {
    @Inject(method = "main([Ljava/lang/String;)V",at = @At("TAIL"))
    private static void hookLauncherAfterInit(String[] par1, CallbackInfo ci){
        ServiceLoader.load(IMixinLibEntrypointPlugin.class,
                        MixinLibAPI.getMixinAgentAPI()
                                .getModClassLoader()
                                .getAsClassLoader())
                .forEach(MixinModAPI::register);
        MixinModAPI.getEntrypointPlugins().forEach(IMixinLibEntrypointPlugin::invoke);
    }
}
