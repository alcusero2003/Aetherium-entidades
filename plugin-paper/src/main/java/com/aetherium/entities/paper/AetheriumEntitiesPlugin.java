package com.aetherium.entities.paper;

import com.aetherium.entities.shared.CreatureCatalog;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.java.JavaPlugin;

public final class AetheriumEntitiesPlugin extends JavaPlugin {
    @Override
    public void onEnable() {
        getLogger().info("AETHERIUM-ENTIDADES " + getPluginMeta().getVersion()
                + " habilitado. Criaturas catalogadas: " + CreatureCatalog.all().size());
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!command.getName().equalsIgnoreCase("aetheriumentities")) {
            return false;
        }
        if (!sender.hasPermission("aetherium.entities.admin")) {
            sender.sendMessage(ChatColor.RED + "No tienes permiso para usar este comando.");
            return true;
        }

        sender.sendMessage(ChatColor.GOLD + "AETHERIUM | Sistema de entidades");
        sender.sendMessage(ChatColor.GRAY + "Versión: " + getPluginMeta().getVersion());
        sender.sendMessage(ChatColor.GRAY + "Criaturas registradas en catálogo: "
                + CreatureCatalog.all().size());
        sender.sendMessage(ChatColor.YELLOW + "Estado: base inicial; sin aparición ni combate habilitados.");
        return true;
    }
}
