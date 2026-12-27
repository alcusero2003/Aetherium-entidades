package com.aetherium.entities.shared;

import java.util.List;
import java.util.Optional;
import static com.aetherium.entities.shared.CreatureDefinition.*;

public final class CreatureCatalog {
    private static final List<CreatureDefinition> INITIAL = List.of(
        new CreatureDefinition("aetherium:zafiriel","Zafiriel",World.CELESTIAL,Temperament.PASSIVE,Threat.RARE,"Jardines del Edén"),
        new CreatureDefinition("aetherium:guardian_de_marmol","Guardián de Mármol",World.CELESTIAL,Temperament.HOSTILE,Threat.ELITE,"Ruinas de los Dioses"),
        new CreatureDefinition("aetherium:wyvern_de_ceniza","Wyvern de Ceniza",World.DRACONIC,Temperament.HOSTILE,Threat.ELITE,"Cordillera de los Dragones"),
        new CreatureDefinition("aetherium:devorador_del_umbral","El Devorador del Umbral",World.ASTERION,Temperament.HOSTILE,Threat.BOSS,"Laberintos y zonas de pesadilla")
    );
    private CreatureCatalog() {}
    public static List<CreatureDefinition> all() { return INITIAL; }
    public static Optional<CreatureDefinition> find(String id) { return INITIAL.stream().filter(c -> c.id().equals(id)).findFirst(); }
}