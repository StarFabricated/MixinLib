package io.github.starfabricated.mixinbootstrap.api.post;


import java.util.List;

public interface IMixinModAPI {
   List<IMixinLibEntrypointPlugin> getActiveEntrypointPlugins();
}
