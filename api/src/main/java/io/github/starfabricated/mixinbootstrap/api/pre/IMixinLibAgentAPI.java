package io.github.starfabricated.mixinbootstrap.api.pre;


import java.lang.instrument.Instrumentation;


public interface IMixinLibAgentAPI {
    Instrumentation getInstrumentation();
    IModClassloader getModClassLoader();
}
