package io.github.starfabricated.mixinbootstrap.agent.mixin;

import com.google.auto.service.AutoService;
import org.spongepowered.asm.service.IGlobalPropertyService;
import org.spongepowered.asm.service.IPropertyKey;

import java.util.concurrent.ConcurrentHashMap;

@AutoService(IGlobalPropertyService.class)
public class SimpleBlackboard implements IGlobalPropertyService {

    private final ConcurrentHashMap<String, Object> board = new ConcurrentHashMap<>();
    private static volatile SimpleBlackboard instance;

    public static SimpleBlackboard getInstance() {
        if (instance == null) {
            synchronized (SimpleBlackboard.class) {
                if (instance == null) {
                    instance = new SimpleBlackboard();
                }
            }
        }
        return instance;
    }



    @Override
    public IPropertyKey resolveKey(String name) {
        return new SimpleKey(name);
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> T getProperty(IPropertyKey key) {
        return (T) board.get(key.toString());
    }

    @Override
    public void setProperty(IPropertyKey key, Object value) {
        board.put(key.toString(), value);
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> T getProperty(IPropertyKey key, T defaultValue) {
        return (T) board.getOrDefault(key.toString(), defaultValue);
    }

    @Override
    public String getPropertyString(IPropertyKey key, String defaultValue) {
        Object v = board.get(key.toString());
        return v != null ? v.toString() : defaultValue;    }

    private record SimpleKey(String name) implements IPropertyKey {}
}
