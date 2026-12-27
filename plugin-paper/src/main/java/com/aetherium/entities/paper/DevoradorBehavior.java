package com.aetherium.entities.paper;

import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.entity.Ravager;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitTask;
import java.util.Comparator;

/** Server-authoritative target selection, bounded to nearby players and worlds. */
public final class DevoradorBehavior {
    private final JavaPlugin plugin;
    private final NamespacedKey idKey;
    private BukkitTask task;
    public DevoradorBehavior(JavaPlugin plugin) { this.plugin=plugin; this.idKey=new NamespacedKey(plugin,"creature_id"); }
    public void start() { if(task==null) task=Bukkit.getScheduler().runTaskTimer(plugin,this::tick,20L,20L); }
    private void tick() {
        for (var world:Bukkit.getWorlds()) for (var mob:world.getEntitiesByClass(Ravager.class)) {
            if (!"aetherium:devorador_del_umbral".equals(mob.getPersistentDataContainer().get(idKey,PersistentDataType.STRING)) || !mob.isValid() || mob.isDead()) continue;
            Player target=world.getPlayers().stream().filter(p->p.isValid()&&!p.isDead()&&p.getGameMode()!=org.bukkit.GameMode.SPECTATOR)
                .filter(p->p.getLocation().distanceSquared(mob.getLocation())<=24*24)
                .min(Comparator.comparingDouble(p->p.getLocation().distanceSquared(mob.getLocation()))).orElse(null);
            if(target!=null) mob.setTarget(target);
            else if(mob.getTarget()!=null && mob.getTarget().getLocation().distanceSquared(mob.getLocation())>30*30) mob.setTarget(null);
        }
    }
    public void stop(){if(task!=null){task.cancel();task=null;}}
}