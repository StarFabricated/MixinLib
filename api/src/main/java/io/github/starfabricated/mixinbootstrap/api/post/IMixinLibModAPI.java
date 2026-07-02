package io.github.starfabricated.mixinbootstrap.api.post;


import java.util.List;

public interface IMixinLibModAPI {
   List<IMixinLibEntrypointPlugin> getActiveEntrypointPlugins();
}
