package io.github.starfabricated.mixinbootstrap.agent.mixin;

import io.github.starfabricated.mixinbootstrap.agent.classloader.ModClassLoader;
import org.spongepowered.asm.service.IClassTracker;

/**
 * 跟踪 ModClassLoader 的类加载状态。
 * 模式同 MixinServiceLaunchWrapper 的 LaunchClassLoaderUtil。
 */
public class ModClassTracker implements IClassTracker {

    private final ModClassLoader classLoader;
    private static volatile ModClassTracker instance;

    private ModClassTracker(ModClassLoader classLoader) {
        this.classLoader = classLoader;
    }

    public static ModClassTracker getInstance() {
        if (instance == null) {
            synchronized (ModClassTracker.class) {
                if (instance == null) {
                    instance = new ModClassTracker(ModClassLoader.getInstance());
                }
            }
        }
        return instance;
    }

    @Override
    public void registerInvalidClass(String className) {
        classLoader.markClassInvalid(className);
    }

    @Override
    public boolean isClassLoaded(String className) {
        return classLoader.findLoaded(className) != null
                || classLoader.getCachedClasses().containsKey(className);
    }

    @Override
    public String getClassRestrictions(String className) {
        if (classLoader.isInvalidClass(className)) {
            return "INVALID";
        }
        return "";
    }
}
