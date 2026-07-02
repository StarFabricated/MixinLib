package io.github.starfabricated.mixinbootstrap.agent.mixin.model;

import com.google.gson.annotations.SerializedName;
import lombok.Getter;

import java.util.List;

public class MixinConfigSchema {

    @Getter
    @SerializedName("package")
    private String mixinPackage;

    @Getter
    @SerializedName("refmap")
    private String refmap;

    @Getter
    @SerializedName("mixins")
    private List<String> mixinClasses;

    @SerializedName("client")
    private List<String> mixinClassesClient;

    @SerializedName("server")
    private List<String> mixinClassesServer;

    public List<String> getClientClasses(){
        return mixinClassesClient;
    }

    public List<String> getServerClasses(){
        return mixinClassesServer;
    }

    public List<String> getAllMixinClassNames() {
        var all = new java.util.ArrayList<String>();
        if (mixinPackage == null) return all;
        addAll(all, mixinClasses);
        addAll(all, mixinClassesClient);
        addAll(all, mixinClassesServer);
        return all;
    }

    private void addAll(List<String> target, List<String> source) {
        if (source != null) {
            for (String name : source) {
                target.add(mixinPackage + "." + name);
            }
        }
    }
}