package io.github.starfabricated.mixinbootstrap.agent;

import io.github.starfabricated.mixinbootstrap.agent.classloader.ModClassLoader;
import io.github.starfabricated.mixinbootstrap.api.pre.IMixinAgentAPI;
import io.github.starfabricated.mixinbootstrap.api.pre.IModClassloader;

import java.lang.instrument.Instrumentation;

public class MixinAgentAPI implements IMixinAgentAPI {

    private final Instrumentation instrumentation;


    public MixinAgentAPI(Instrumentation instrumentation) {
        this.instrumentation = instrumentation;
    }

    @Override
    public Instrumentation getInstrumentation() {
        return instrumentation;
    }

    @Override
    public IModClassloader getModClassLoader() {
        return ModClassLoader.getInstance();
    }


}
