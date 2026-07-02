package io.github.starfabricated.mixinbootstrap.api;

import io.github.starfabricated.mixinbootstrap.api.post.IMixinModAPI;
import io.github.starfabricated.mixinbootstrap.api.pre.IMixinAgentAPI;
import lombok.Setter;
import lombok.experimental.UtilityClass;

@UtilityClass
public class MixinLibAPI {

    @Setter
    private static IMixinAgentAPI agentAPI;
    @Setter
    private static IMixinModAPI modAPI;


    public static boolean isAgentLoaded(){
        return agentAPI != null;
    }

    public static boolean isModLoaded(){
        return modAPI != null;
    }

    public static IMixinAgentAPI getMixinAgentAPI() {
        return agentAPI;
    }

    public static IMixinModAPI getMixinModAPI() {
        return modAPI;
    }

}
