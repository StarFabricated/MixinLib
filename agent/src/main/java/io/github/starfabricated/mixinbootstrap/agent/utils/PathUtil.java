package io.github.starfabricated.mixinbootstrap.agent.utils;

import lombok.experimental.UtilityClass;

import java.io.File;

@UtilityClass
public class PathUtil {
   public static final String modsPathProp = System.getProperty("com.fs.starfarer.settings.paths.mods");


   public static String getModsPath() {
       return modsPathProp == null ? new File(".","../mods").getPath() : modsPathProp;
   }

}
