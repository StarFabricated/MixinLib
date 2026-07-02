package io.github.starfabricated.mixinbootstrap.agent.mixin;

import io.github.starfabricated.mixinbootstrap.agent.classloader.ModClassLoader;
import org.jetbrains.annotations.Nullable;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.service.IClassBytecodeProvider;
import org.spongepowered.asm.service.IClassProvider;
import org.spongepowered.asm.util.asm.ASM;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;

/**
 * 纯委托给 ModClassLoader，不缓存、不 defineClass。
 */
public class ModResProvider implements IClassProvider, IClassBytecodeProvider {

    private static final ModResProvider INSTANCE = new ModResProvider();
    private static ModClassLoader modClassLoader;


    private ModResProvider() {
        modClassLoader = ModClassLoader.getInstance();
    }

    public static ModResProvider getInstance() {
        return INSTANCE;
    }

    // ===== IClassProvider =====

    @Override
    @SuppressWarnings("deprecation")
    public URL[] getClassPath() {
        return modClassLoader.getURLs();
    }

    @Override
    public Class<?> findClass(String name) throws ClassNotFoundException {
        return findClass(name, false);
    }

    @Override
    public Class<?> findClass(String name, boolean initialize) throws ClassNotFoundException {
        return Class.forName(name, initialize, modClassLoader);
    }

    @Override
    public Class<?> findAgentClass(String name, boolean initialize) throws ClassNotFoundException {
        return Class.forName(name, initialize, ModResProvider.class.getClassLoader());
    }

    // ===== IClassBytecodeProvider =====

    @Override
    public ClassNode getClassNode(String name) throws ClassNotFoundException, IOException {
        return getClassNode(name, true);
    }

    @Override
    public ClassNode getClassNode(String name, boolean runTransformers) throws ClassNotFoundException, IOException {
        String path = name.replace('.', '/') + ".class";
        try (InputStream is = modClassLoader.getResourceAsStream(path)) {
            if (is == null) throw new ClassNotFoundException(name);
            ClassNode node = new ClassNode(ASM.API_VERSION);
            new ClassReader(is).accept(node, 0);
            return node;
        }
    }

    @Override
    public ClassNode getClassNode(String name, boolean runTransformers, int readerFlags) throws ClassNotFoundException, IOException {
        String path = name.replace('.', '/') + ".class";
        try (InputStream is = modClassLoader.getResourceAsStream(path)) {
            if (is == null) throw new ClassNotFoundException(name);
            ClassNode node = new ClassNode(ASM.API_VERSION);
            new ClassReader(is).accept(node, readerFlags);
            return node;
        }
    }
}
