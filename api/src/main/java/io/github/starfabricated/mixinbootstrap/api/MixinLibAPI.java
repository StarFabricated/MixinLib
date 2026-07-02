package io.github.starfabricated.mixinbootstrap.api;

import io.github.starfabricated.mixinbootstrap.api.post.IMixinLibModAPI;
import io.github.starfabricated.mixinbootstrap.api.pre.IMixinLibAgentAPI;
import lombok.Setter;
import lombok.experimental.UtilityClass;

@UtilityClass
public class MixinLibAPI {

    @Setter
    private static IMixinLibAgentAPI agentAPI;
    @Setter
    private static IMixinLibModAPI modAPI;


    public static boolean isAgentLoaded(){
        return agentAPI != null;
    }

    public static boolean isModLoaded(){
        return modAPI != null;
    }

    public static IMixinLibAgentAPI getMixinAgentAPI() {
        return agentAPI;
    }

    public static IMixinLibModAPI getMixinModAPI() {
        return modAPI;
    }

}
