package com.aetherium.entities.shared;

import java.util.Objects;

public record CreatureDefinition(String id, String displayName, World world, Temperament temperament, Threat threat, String habitat) {
    public CreatureDefinition {
        Objects.requireNonNull(id); Objects.requireNonNull(displayName); Objects.requireNonNull(world);
        Objects.requireNonNull(temperament); Objects.requireNonNull(threat); Objects.requireNonNull(habitat);
        if (!id.matches("[a-z0-9_]+:[a-z0-9_]+")) throw new IllegalArgumentException("Invalid namespaced creature id: " + id);
    }
    public enum World { CELESTIAL, DRACONIC, ASTERION }
    public enum Temperament { PASSIVE, NEUTRAL, HOSTILE }
    public enum Threat { COMMON, UNCOMMON, RARE, ELITE, BOSS }
}