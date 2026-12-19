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
    private AetheriumCoreLink coreLink;

    @Override
    public void onEnable() {
        spawnService = new CreatureSpawnService(this);
        getLogger().info("AETHERIUM-ENTIDADES " + getPluginMeta().getVersion()
                + " habilitado. Criaturas catalogadas: " + CreatureCatalog.all().size());
        getLogger().warning("Los spawns actuales son prototipos vanilla temporales; no son modelos finales.");
        coreLink = AetheriumCoreLink.connect(this);
    }

    @Override
    public void onDisable() {
        if (coreLink != null) coreLink.close();
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!command.getName().equalsIgnoreCase("aetheriumentities")) return false;
        if (!sender.hasPermission("aetherium.entities.admin")) {
            sender.sendMessage(ChatColor.RED + "No tienes permiso para usar este comando.");
            return true;
        }
        if (args.length == 0 || args[0].equalsIgnoreCase("status")) {
            sendStatus(sender);
            return true;
        }
        if (args[0].equalsIgnoreCase("list")) {
            sender.sendMessage(ChatColor.GOLD + "AETHERIUM | Catálogo de criaturas");
            CreatureCatalog.all().forEach(creature -> sender.sendMessage(
                    ChatColor.YELLOW + creature.id() + ChatColor.GRAY + " — "
                            + creature.displayName() + " (" + creature.threat() + ")"));
            return true;
        }
        if (args[0].equalsIgnoreCase("spawn")) {
            if (!(sender instanceof Player player)) {
                sender.sendMessage(ChatColor.RED + "Este comando solo puede ejecutarlo un jugador.");
                return true;
            }
            if (args.length < 2) {
                sender.sendMessage(ChatColor.RED + "Uso: /aetheriumentities spawn <zafiriel|guardian_de_marmol|wyvern_de_ceniza>");
                return true;
            }
            Optional<Entity> result = spawnService.spawnPrototype(player, args[1]);
            if (result.isEmpty()) {
                sender.sendMessage(ChatColor.RED + "Criatura desconocida. Usa /aetheriumentities list.");
                return true;
            }
            sender.sendMessage(ChatColor.GREEN + "Prototipo creado: " + result.get().getCustomName()
                    + ChatColor.GRAY + " (representación vanilla temporal).");
            return true;
        }
        sender.sendMessage(ChatColor.YELLOW + "Comandos: /aetheriumentities status | list | spawn <id>");
        return true;
    }

    private void sendStatus(CommandSender sender) {
        sender.sendMessage(ChatColor.GOLD + "AETHERIUM | Sistema de entidades");
        sender.sendMessage(ChatColor.GRAY + "Versión: " + getPluginMeta().getVersion());
        sender.sendMessage(ChatColor.GRAY + "Criaturas catalogadas: " + CreatureCatalog.all().size());
        sender.sendMessage(ChatColor.YELLOW + "Prototipos de prueba disponibles; sin aparición automática.");
    }
}
