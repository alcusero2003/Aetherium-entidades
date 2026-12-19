package com.aetherium.entities.paper;

import com.aetherium.entities.shared.CreatureCatalog;
import com.aetherium.entities.shared.CreatureDefinition;
import org.bukkit.Location;
import org.bukkit.NamespacedKey;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Fox;
import org.bukkit.entity.IronGolem;
import org.bukkit.entity.Phantom;
import org.bukkit.entity.Player;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Locale;
import java.util.Optional;

/** Temporary vanilla-backed prototypes for server integration testing. */
public final class CreatureSpawnService {
    private final NamespacedKey creatureIdKey;

    public CreatureSpawnService(JavaPlugin plugin) {
        this.creatureIdKey = new NamespacedKey(plugin, "creature_id");
    }

    public Optional<Entity> spawnPrototype(Player player, String requestedId) {
        String id = normalizeId(requestedId);
        Optional<CreatureDefinition> definition = CreatureCatalog.find(id);
        if (definition.isEmpty()) return Optional.empty();

        Location spawnAt = player.getLocation().clone().add(
                player.getLocation().getDirection().normalize().multiply(2.5));
        spawnAt.setPitch(0);

        Entity spawned = switch (id) {
            case "aetherium:zafiriel" -> spawnZafiriel(spawnAt);
            case "aetherium:guardian_de_marmol" -> spawnMarbleGuardian(spawnAt);
            case "aetherium:wyvern_de_ceniza" -> spawnAshWyvern(spawnAt);
            default -> null;
        };

        if (spawned != null) {
            spawned.getPersistentDataContainer().set(creatureIdKey, PersistentDataType.STRING, id);
            spawned.setPersistent(true);
            spawned.setCustomName(definition.get().displayName());
            spawned.setCustomNameVisible(true);
        }
        return Optional.ofNullable(spawned);
    }

    private Entity spawnZafiriel(Location location) {
        return location.getWorld().spawn(location, Fox.class, fox -> {
            fox.setFoxType(Fox.Type.SNOW);
            fox.setAware(true);
            fox.setAdult();
            fox.setPersistent(true);
            setBaseAttribute(fox, Attribute.MAX_HEALTH, 12.0);
            setBaseAttribute(fox, Attribute.MOVEMENT_SPEED, 0.32);
        });
    }

    private Entity spawnMarbleGuardian(Location location) {
        return location.getWorld().spawn(location, IronGolem.class, golem -> {
            golem.setAware(true);
            golem.setPersistent(true);
            golem.setCanPickupItems(false);
            setBaseAttribute(golem, Attribute.MAX_HEALTH, 120.0);
            setBaseAttribute(golem, Attribute.MOVEMENT_SPEED, 0.22);
            golem.setHealth(120.0);
        });
    }

    private Entity spawnAshWyvern(Location location) {
        return location.getWorld().spawn(location, Phantom.class, phantom -> {
            phantom.setSize(3);
            phantom.setPersistent(true);
            phantom.setAware(true);
            setBaseAttribute(phantom, Attribute.MAX_HEALTH, 80.0);
            phantom.setHealth(80.0);
        });
    }

    private void setBaseAttribute(org.bukkit.entity.LivingEntity entity,
                                  Attribute attribute, double value) {
        var instance = entity.getAttribute(attribute);
        if (instance != null) instance.setBaseValue(value);
    }

    private String normalizeId(String input) {
        String value = input.toLowerCase(Locale.ROOT);
        return value.contains(":") ? value : "aetherium:" + value;
    }
}
