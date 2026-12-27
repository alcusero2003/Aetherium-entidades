package com.aetherium.entities.paper;

import com.aetherium.entities.paper.integration.AetheriumCoreLink;
import com.aetherium.entities.shared.CreatureCatalog;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.Optional;

public final class AetheriumEntitiesPlugin extends JavaPlugin {
    private CreatureSpawnService spawnService;
    private DevoradorBehavior devoradorBehavior;
    private AetheriumCoreLink coreLink;
    @Override public void onEnable(){
        spawnService=new CreatureSpawnService(this);
        devoradorBehavior=new DevoradorBehavior(this);
        devoradorBehavior.start();
        getLogger().info("AETHERIUM-ENTIDADES "+getPluginMeta().getVersion()+" habilitado. Criaturas: "+CreatureCatalog.all().size());
        getLogger().warning("El Devorador usa un Ravager invisible como hitbox e IA temporal; el cliente Fabric dibuja su modelo articulado.");
        coreLink=AetheriumCoreLink.connect(this);
    }
    @Override public void onDisable(){if(devoradorBehavior!=null)devoradorBehavior.stop();if(coreLink!=null)coreLink.close();}
    @Override public boolean onCommand(CommandSender sender,Command command,String label,String[] args){
        if(!command.getName().equalsIgnoreCase("aetheriumentities"))return false;
        if(!sender.hasPermission("aetherium.entities.admin")){sender.sendMessage(ChatColor.RED+"No tienes permiso.");return true;}
        if(args.length==0||args[0].equalsIgnoreCase("status")){sendStatus(sender);return true;}
        if(args[0].equalsIgnoreCase("list")){sender.sendMessage(ChatColor.GOLD+"AETHERIUM | Catálogo");CreatureCatalog.all().forEach(c->sender.sendMessage(ChatColor.YELLOW+c.id()+ChatColor.GRAY+" — "+c.displayName()+" ("+c.threat()+")"));return true;}
        if(args[0].equalsIgnoreCase("spawn")){
            if(!(sender instanceof Player player)){sender.sendMessage(ChatColor.RED+"Solo un jugador puede ejecutar esto.");return true;}
            if(args.length<2){sender.sendMessage(ChatColor.RED+"Uso: /aetheriumentities spawn <id>");return true;}
            Optional<Entity> result=spawnService.spawnPrototype(player,args[1]);
            if(result.isEmpty()){sender.sendMessage(ChatColor.RED+"Criatura desconocida. Usa /aetheriumentities list.");return true;}
            sender.sendMessage(ChatColor.GREEN+"Prototipo creado: "+result.get().getCustomName()+ChatColor.GRAY+" (el Devorador usa proxy Ravager temporal).");return true;
        }
        sender.sendMessage(ChatColor.YELLOW+"Comandos: /aetheriumentities status | list | spawn <id>");return true;
    }
    private void sendStatus(CommandSender sender){
        sender.sendMessage(ChatColor.GOLD+"AETHERIUM | Sistema de entidades");
        sender.sendMessage(ChatColor.GRAY+"Versión: "+getPluginMeta().getVersion());
        sender.sendMessage(ChatColor.GRAY+"Criaturas catalogadas: "+CreatureCatalog.all().size());
        sender.sendMessage(ChatColor.YELLOW+"Sin aparición automática; los prototipos se crean manualmente.");
    }
}