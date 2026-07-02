package io.github.starfabricated.mixinbootstrap;

import io.github.starfabricated.mixinbootstrap.api.post.IMixinLibEntrypointPlugin;
import io.github.starfabricated.mixinbootstrap.api.post.IMixinLibModAPI;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class MixinModAPI implements IMixinLibModAPI {

    private static final List<IMixinLibEntrypointPlugin> activeEntrypointPlugins = new ArrayList<>();


    @Override
    public List<IMixinLibEntrypointPlugin> getActiveEntrypointPlugins() {
        return Collections.unmodifiableList(activeEntrypointPlugins);
    }

    public static void register(IMixinLibEntrypointPlugin plugin) {
        activeEntrypointPlugins.add(plugin);
    }

    public static void unregister(IMixinLibEntrypointPlugin plugin) {
        activeEntrypointPlugins.remove(plugin);
    }

    public static List<IMixinLibEntrypointPlugin> getEntrypointPlugins() {
        return activeEntrypointPlugins;
    }


}
