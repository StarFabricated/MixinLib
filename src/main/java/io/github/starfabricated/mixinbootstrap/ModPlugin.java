package io.github.starfabricated.mixinbootstrap;

import com.fs.starfarer.api.BaseModPlugin;
import io.github.starfabricated.mixinbootstrap.api.MixinLibAPI;

public class ModPlugin extends BaseModPlugin {


    private static final String Notice =
            """
            I Hate You Alex.
            =========[ MixinLib ]=========
            Agent not detected! MixinLib requires a Java agent to function.
            
            Installation:
              Windows:  run install.bat in the MixinLib mod folder
              Manual:   add to Starsector/vmparams before com.fs.starfarer.StarfarerLauncher:
                        -javaagent:{You-Path}/MixinLib/agent/MixinLib-agent.jar
            
            After installing, enable "MixinBootstrap" in the launcher and restart.
            ===========================
            """;

    @Override
    public void onApplicationLoad() {
        init();
    }



    private static void init(){
        if (!isAgentLoaded()) throw new RuntimeException(Notice);
        MixinLibAPI.setModAPI(new MixinModAPI());
    }

    private static boolean isAgentLoaded() {
        try {
            Class.forName("io.github.starfabricated.mixinbootstrap.api.MixinLibAPI");
            return MixinLibAPI.isAgentLoaded();
        } catch (Exception e) {
            return false;
        }
    }
}
