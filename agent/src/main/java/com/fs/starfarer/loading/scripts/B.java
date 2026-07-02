package com.fs.starfarer.loading.scripts;

import io.github.starfabricated.mixinbootstrap.agent.classloader.ModClassLoader;

public class B extends ClassLoader {

        public B(ClassLoader var1) {
            super(ModClassLoader.getInstance());
        }

        public Class<?> loadClass(String var1, boolean var2) throws ClassNotFoundException {
            return super.loadClass(var1, var2);
        }
}
