package io.github.starfabricated.mixinbootstrap.api.pre;

import java.net.URLClassLoader;

public interface IModClassloader {
    URLClassLoader getAsURLClassLoader();
    ClassLoader getAsClassLoader();
}
