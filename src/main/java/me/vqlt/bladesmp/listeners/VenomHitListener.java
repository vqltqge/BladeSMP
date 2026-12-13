package me.vqlt.bladesmp.listeners;

import me.vqlt.bladesmp.BladeSMP;
import me.vqlt.bladesmp.managers.BladeManager;
import me.vqlt.bladesmp.managers.PassiveManager;
import me.vqlt.bladesmp.managers.TrustManager;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;

public class VenomHitListener implements Listener {

    private final BladeManager bladeManager;
    private final PassiveManager passiveManager;
    private final BladeSMP plugin;
    private final TrustManager trustManager;

    public VenomHitListener(BladeManager bladeManager, PassiveManager passiveManager, BladeSMP plugin, TrustManager trustManager) {
        this.bladeManager = bladeManager;
        this.passiveManager = passiveManager;
        this.plugin = plugin;
        this.trustManager = trustManager;
    }

    @EventHandler
    public void onEntityDamageByEntity(EntityDamageByEntityEvent event) {

        if (!plugin.getConfig().getBoolean("venom.passive.enabled", true)) {
            return;
        }

        if (!(event.getDamager() instanceof Player damager)) {
            return;
        }


        if (!(event.getEntity() instanceof Player victim)) {
            return;
        }

        ItemStack hand = damager.getInventory().getItemInMainHand();

        if (!(bladeManager.isVenomBlade(hand))) {
            return;
        }

        if (trustManager.isTrusted(damager.getUniqueId(), victim.getUniqueId())) {
            return;
        }

        passiveManager.venomPassive(victim);
    }

}
