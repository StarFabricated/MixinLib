package io.github.starfabricated.mixinbootstrap.agent.classloader;

import io.github.starfabricated.mixinbootstrap.api.pre.IModClassloader;

import java.net.URL;
import java.net.URLClassLoader;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class ModClassLoader extends URLClassLoader implements IModClassloader {

    private static volatile ModClassLoader instance;

    final Map<String, Class<?>> cachedClasses = new ConcurrentHashMap<>();

    final Set<String> invalidClasses = ConcurrentHashMap.newKeySet();

    private ModClassLoader(URL[] urls, ClassLoader parent) {
        super(urls, parent);
    }


    public static void init(URL[] urls, ClassLoader parent) {
        if (instance != null) {
            throw new IllegalStateException("ModClassLoader already initialized");
        }
        instance = new ModClassLoader(urls, parent);
    }

    public static ModClassLoader getInstance() {
        var inst = instance;
        if (inst == null) {
            throw new IllegalStateException(
                "ModClassLoader not initialized. premain must call ModClassLoader.init() first");
        }
        return inst;
    }

    @Override
    protected Class<?> loadClass(String name, boolean resolve) throws ClassNotFoundException {
        if (invalidClasses.contains(name)) {
            throw new ClassNotFoundException("Blocked by invalid class registration: " + name);
        }

        Class<?> loaded = findLoadedClass(name);
        if (loaded != null) {
            if (resolve) resolveClass(loaded);
            return loaded;
        }

        try {
            return getParent().loadClass(name);
        } catch (ClassNotFoundException ignored) {
        }

        Class<?> c = findClass(name);
        if (c != null) {
            cachedClasses.put(name, c);
            if (resolve) resolveClass(c);
            return c;
        }

        throw new ClassNotFoundException(name);
    }

    @Override
    public URLClassLoader getAsURLClassLoader() {
        return getInstance();
    }

    @Override
    public ClassLoader getAsClassLoader() {
        return getInstance();
    }


    public Class<?> findLoaded(String name) {
        return findLoadedClass(name);
    }

    public Map<String, Class<?>> getCachedClasses() {
        return Collections.unmodifiableMap(cachedClasses);
    }

    public boolean isInvalidClass(String name) {
        return invalidClasses.contains(name);
    }

    public void markClassInvalid(String name) {
        invalidClasses.add(name);
    }
}
