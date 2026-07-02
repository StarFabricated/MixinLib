package io.github.starfabricated.mixinbootstrap.agent.utils;

import lombok.experimental.UtilityClass;
import org.spongepowered.asm.mixin.transformer.IMixinTransformer;

import java.lang.instrument.ClassFileTransformer;
import java.security.ProtectionDomain;


@UtilityClass
public class MixinTransformerFactory {

    private static final String FACTORY_CLASS =
            "org.spongepowered.asm.mixin.transformer.MixinTransformer$Factory";

    public static IMixinTransformer create() {
        try {
            Class<?> cl = Class.forName(FACTORY_CLASS);
            var ctor = cl.getDeclaredConstructor();
            ctor.setAccessible(true);
            Object factory = ctor.newInstance();

            var createMethod = cl.getMethod("createTransformer");
            createMethod.setAccessible(true);
            return (IMixinTransformer) createMethod.invoke(factory);
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException("Failed to create MixinTransformer", e);
        }
    }


    public static ClassFileTransformer wrap(IMixinTransformer transformer) {
        return new ClassFileTransformer() {
            @Override
            public byte[] transform(ClassLoader loader, String className,
                                    Class<?> classBeingRedefined,
                                    ProtectionDomain protectionDomain,
                                    byte[] classfileBuffer) {
                if (className == null) return null;
                return transformer.transformClassBytes(
                        null, className.replace('/', '.'), classfileBuffer);
            }
        };
    }
}
