package io.github.starfabricated.mixinbootstrap.api.post;

public interface IMixinLibEntrypointPlugin {
    String getName();
    String getDescription();
    String getVersion();
    String getAuthor();

    void invoke();
}
