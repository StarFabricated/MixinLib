package io.github.starfabricated.mixinbootstrap.agent.utils;

import com.google.gson.*;
import io.github.starfabricated.mixinbootstrap.agent.MixinBootstrapAgent;
import io.github.starfabricated.mixinbootstrap.agent.mixin.model.MixinConfigSchema;

import java.io.*;
import java.util.*;
import java.util.jar.JarFile;
import java.util.jar.JarEntry;

/**
 * 扫描 mods 目录，收集 jar 路径、mixin config 和 refmap。
 * 不再缓存 class 字节——类加载交给 ModClassLoader。
 */
public class ModScanner {

    private static final Gson gson = new Gson();

    public record ScanResult(
            List<String> configs,
            List<File> jarFiles
    ) {}

    public static ScanResult scan(String modsPath) {
        List<String> configs = new ArrayList<>();
        Map<String, byte[]> refmaps = new HashMap<>();
        List<File> jars = new ArrayList<>();

        File modsDir = new File(modsPath);
        if (!modsDir.isDirectory()) return new ScanResult(configs, jars);

        File[] modDirs = modsDir.listFiles(File::isDirectory);
        if (modDirs == null) return new ScanResult(configs, jars);

        for (File modDir : modDirs) {
            scanMod(modDir, configs, jars);
        }

        return new ScanResult(configs, jars);
    }

    private static void scanMod(File modDir, List<String> configs, List<File> jars) {
        File infoFile = new File(modDir, "mod_info.json");
        if (!infoFile.isFile()) return;

        JsonObject info;
        try (Reader r = new FileReader(infoFile)) {
            info = gson.fromJson(r, JsonObject.class);
        } catch (Exception e) {
            System.err.println("[MixinBootstrap] Bad mod_info.json in " + modDir.getName() + ": " + e.getMessage());
            return;
        }
        if (info == null) return;

        JsonElement jarsEl = info.get("jars");
        if (jarsEl == null || !jarsEl.isJsonArray()) return;
        JsonArray jarsArray = jarsEl.getAsJsonArray();

        for (JsonElement el : jarsArray) {
            if (!el.isJsonPrimitive()) continue;
            String relPath = el.getAsString();
            File jarFile = new File(modDir, relPath);
            if (!jarFile.isFile()) {
                MixinBootstrapAgent.LOGGER.warn(relPath + " not found in " + modDir.getName());
                continue;
            }
            jars.add(jarFile);
            scanJar(jarFile, configs);
        }
    }

    private static void scanJar(File jarFile, List<String> configs) {
        try (JarFile jar = new JarFile(jarFile)) {

            List<JarEntry> configEntries = findMixinConfigs(jar);
            if (configEntries.isEmpty()) return;

            for (JarEntry configEntry : configEntries) {
                MixinConfigSchema schema;
                try (InputStream is = jar.getInputStream(configEntry)) {
                    schema = gson.fromJson(new InputStreamReader(is), MixinConfigSchema.class);
                } catch (Exception e) {
                    MixinBootstrapAgent.LOGGER.error("Bad config " + configEntry.getName() + ": " + e.getMessage());
                    continue;
                }
                if (schema == null) continue;

                configs.add(configEntry.getName());
            }

        } catch (IOException e) {
            MixinBootstrapAgent.LOGGER.error("Error reading " + jarFile.getName() + ": " + e.getMessage());
        }
    }

    private static List<JarEntry> findMixinConfigs(JarFile jar) {
        List<JarEntry> result = new ArrayList<>();
        jar.entries().asIterator().forEachRemaining(entry -> {
            if (!entry.isDirectory() && entry.getName().endsWith("mixins.json")) {
                result.add(entry);
            }
        });
        return result;
    }
}
