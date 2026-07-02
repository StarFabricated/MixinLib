package io.github.starfabricated.mixinbootstrap.agent.mixin;

import com.google.auto.service.AutoService;
import io.github.starfabricated.mixinbootstrap.agent.classloader.ModClassLoader;
import org.spongepowered.asm.launch.platform.container.ContainerHandleURI;
import org.spongepowered.asm.launch.platform.container.IContainerHandle;
import org.spongepowered.asm.service.*;

import java.io.InputStream;
import java.util.Collection;
import java.util.List;

import static io.github.starfabricated.mixinbootstrap.agent.MixinBootstrapAgent.LOGGER;

@AutoService(IMixinService.class)
public class StarsectorMixinService extends MixinServiceAbstract implements ITransformerProvider {


    @Override
    public String getName() {
        return this.getClass().getSimpleName();
    }

    @Override
    public boolean isValid() {
        return true;
    }

    @Override
    public IClassProvider getClassProvider() {
        return ModResProvider.getInstance();
    }

    @Override
    public IClassBytecodeProvider getBytecodeProvider() {
        return (IClassBytecodeProvider) getClassProvider();
    }

    @Override
    public ITransformerProvider getTransformerProvider() {
        return this;
    }



    @Override
    public Collection<ITransformer> getTransformers() {
        return List.of();
    }

    @Override
    public Collection<ITransformer> getDelegatedTransformers() {
        return List.of();
    }

    @Override
    public void addTransformerExclusion(String name) {
    }

    @Override
    public IClassTracker getClassTracker() {
        return ModClassTracker.getInstance();
    }

    @Override
    public IMixinAuditTrail getAuditTrail() {
        return new IMixinAuditTrail() {
            public void onApply(String className, String mixinName) {
                LOGGER.info((String.format("Mixin %s applied to %s", mixinName, className)));
            }
            public void onPostProcess(String className) {
                LOGGER.debug((String.format("PostProcess %s", className)));
            }
            public void onGenerate(String className, String generatorName) {
                LOGGER.debug(String.format("Generated %s by %s", className, generatorName));
            }
        };
    }

    @Override
    public IFeatureValidator getFeatureValidator() {
        return IFeatureValidator.ALLOW_ALL;
    }

    @Override
    public IAdviceProvider getAdviceProvider() {
        return IAdviceProvider.GENERIC;
    }

    @Override
    public Collection<String> getPlatformAgents() {
        return List.of();
    }

    @Override
    public IContainerHandle getPrimaryContainer() {
        try {
            return new ContainerHandleURI(
                    getClass().getProtectionDomain().getCodeSource().getLocation().toURI());
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public InputStream getResourceAsStream(String name) {
        return ModClassLoader.getInstance().getResourceAsStream(name);
    }
}
