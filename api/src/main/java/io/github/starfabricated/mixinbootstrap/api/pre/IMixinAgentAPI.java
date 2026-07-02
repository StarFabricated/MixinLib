package io.github.starfabricated.mixinbootstrap.api.pre;


import java.lang.instrument.Instrumentation;


public interface IMixinAgentAPI {
    Instrumentation getInstrumentation();
    IModClassloader getModClassLoader();
}
