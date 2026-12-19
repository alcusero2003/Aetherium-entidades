package com.aetherium.entities.shared;

import java.util.Objects;

public record CreatureDefinition(
        String id,
        String displayName,
        World world,
        Temperament temperament,
        Threat threat,
        String habitat
) {
    public CreatureDefinition {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(displayName, "displayName");
        Objects.requireNonNull(world, "world");
        Objects.requireNonNull(temperament, "temperament");
        Objects.requireNonNull(threat, "threat");
        Objects.requireNonNull(habitat, "habitat");
        if (!id.matches("[a-z0-9_]+:[a-z0-9_]+")) {
            throw new IllegalArgumentException("Invalid namespaced creature id: " + id);
        }
    }

    public enum World { CELESTIAL, DRACONIC }
    public enum Temperament { PASSIVE, NEUTRAL, HOSTILE }
    public enum Threat { COMMON, UNCOMMON, RARE, ELITE, BOSS }
}
