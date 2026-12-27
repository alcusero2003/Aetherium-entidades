package com.aetherium.entities.paper;

import com.aetherium.entities.shared.CreatureCatalog;
import com.aetherium.entities.shared.CreatureDefinition;
import org.bukkit.Location;
import org.bukkit.NamespacedKey;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.*;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.Locale;
import java.util.Optional;

public final class CreatureSpawnService {
    private final NamespacedKey creatureIdKey;
    public CreatureSpawnService(JavaPlugin plugin) { creatureIdKey=new NamespacedKey(plugin,"creature_id"); }

    public Optional<Entity> spawnPrototype(Player player,String requestedId) {
        String id=normalizeId(requestedId);
        Optional<CreatureDefinition> definition=CreatureCatalog.find(id);
        if(definition.isEmpty()) return Optional.empty();
        Location at=player.getLocation().clone().add(player.getLocation().getDirection().normalize().multiply(2.5));
        at.setPitch(0);
        Entity spawned=switch(id) {
            case "aetherium:zafiriel" -> spawnZafiriel(at);
            case "aetherium:guardian_de_marmol" -> spawnMarbleGuardian(at);
            case "aetherium:wyvern_de_ceniza" -> spawnAshWyvern(at);
            case "aetherium:devorador_del_umbral" -> spawnDevorador(at);
            default -> null;
        };
        if(spawned!=null) {
            spawned.getPersistentDataContainer().set(creatureIdKey,PersistentDataType.STRING,id);
            spawned.setPersistent(true);
            spawned.setCustomName(definition.get().displayName());
            spawned.setCustomNameVisible(true);
        }
        return Optional.ofNullable(spawned);
    }
    private Entity spawnZafiriel(Location l){return l.getWorld().spawn(l,Fox.class,e->{e.setFoxType(Fox.Type.SNOW);e.setAware(true);e.setAdult();set(e,Attribute.MAX_HEALTH,12);set(e,Attribute.MOVEMENT_SPEED,.32);});}
    private Entity spawnMarbleGuardian(Location l){return l.getWorld().spawn(l,IronGolem.class,e->{e.setAware(true);e.setCanPickupItems(false);set(e,Attribute.MAX_HEALTH,120);set(e,Attribute.MOVEMENT_SPEED,.22);e.setHealth(120);});}
    private Entity spawnAshWyvern(Location l){return l.getWorld().spawn(l,Phantom.class,e->{e.setSize(3);e.setAware(true);set(e,Attribute.MAX_HEALTH,80);e.setHealth(80);});}
    /** Ravager is a temporary hostile proxy until the custom Fabric renderer/entity pipeline is completed. */
    private Entity spawnDevorador(Location l){return l.getWorld().spawn(l,Ravager.class,e->{
        e.setAware(true); e.setCanPickupItems(false); e.setRemoveWhenFarAway(false); e.setInvisible(true);
        set(e,Attribute.MAX_HEALTH,160); set(e,Attribute.MOVEMENT_SPEED,.34);
        set(e,Attribute.ATTACK_DAMAGE,18); set(e,Attribute.KNOCKBACK_RESISTANCE,.75);
        e.setHealth(160);
    });}
    private void set(LivingEntity e,Attribute a,double v){var x=e.getAttribute(a);if(x!=null)x.setBaseValue(v);}
    private String normalizeId(String input){String v=input.toLowerCase(Locale.ROOT);return v.contains(":")?v:"aetherium:"+v;}
}