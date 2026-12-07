package me.vqlt.bladesmp.managers;

import me.vqlt.bladesmp.BladeSMP;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.List;

public class BladeManager {

    private final BladeSMP plugin;
    private final NamespacedKey bladeKey;

    public BladeManager(BladeSMP plugin) {
        this.plugin = plugin;
        this.bladeKey = new NamespacedKey(plugin, "custom_blade");
    }

    // =========================
    // FLAME BLADE
    // =========================

    public ItemStack createFlameBlade() {
        ItemStack blade = new ItemStack(Material.NETHERITE_SWORD);
        ItemMeta meta = blade.getItemMeta();

        meta.setItemModel(new NamespacedKey("bladesmp", "flame_blade"));

        meta.getPersistentDataContainer().set(
                bladeKey,
                PersistentDataType.STRING,
                "flameBlade"
        );

        meta.displayName(
                Component.text("✦ FLAME BLADE ✦")
                        .color(TextColor.fromHexString("#FF4A1C"))
                        .decorate(TextDecoration.BOLD)
                        .decoration(TextDecoration.ITALIC, false)
        );

        meta.lore(List.of(
                Component.text("🔥 PASSIVE • Fireborn")
                        .color(TextColor.fromHexString("#FF7A2F"))
                        .decorate(TextDecoration.BOLD)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("Gain Fire Resistance while holding the blade.")
                        .color(NamedTextColor.GRAY)
                        .decoration(TextDecoration.ITALIC, false),

                Component.empty(),

                Component.text("✦ ABILITY I • Flame Sweep")
                        .color(TextColor.fromHexString("#FF9A3C"))
                        .decorate(TextDecoration.BOLD)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("Sweep flames through a 120° arc.")
                        .color(NamedTextColor.GRAY)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("Deals damage and knocks enemies back.")
                        .color(NamedTextColor.GRAY)
                        .decoration(TextDecoration.ITALIC, false),
                Component.text("⌛ Cooldown: " + plugin.getConfig().getLong("flame.ability-one.cooldown", 60) + "s")
                        .color(NamedTextColor.DARK_GRAY)
                        .decoration(TextDecoration.ITALIC, false),

                Component.empty(),

                Component.text("◆ ABILITY II • Inferno")
                        .color(TextColor.fromHexString("#FFD166"))
                        .decorate(TextDecoration.BOLD)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("Create a fiery explosion around yourself.")
                        .color(NamedTextColor.GRAY)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("Deals massive damage and launches enemies away.")
                        .color(NamedTextColor.GRAY)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("⌛ Cooldown: " + plugin.getConfig().getLong("flame.ability-two.cooldown", 90) + "s")
                        .color(NamedTextColor.DARK_GRAY)
                        .decoration(TextDecoration.ITALIC, false)
        ));

        blade.setItemMeta(meta);
        return blade;
    }

    // =========================
    // FROST BLADE
    // =========================

    public ItemStack createFrostBlade() {
        ItemStack blade = new ItemStack(Material.NETHERITE_SWORD);
        ItemMeta meta = blade.getItemMeta();

        meta.setItemModel(new NamespacedKey("bladesmp", "frost_blade"));

        meta.getPersistentDataContainer().set(
                bladeKey,
                PersistentDataType.STRING,
                "frostBlade"
        );

        meta.displayName(
                Component.text("❄ FROST BLADE ❄")
                        .color(TextColor.fromHexString("#6EE7FF"))
                        .decorate(TextDecoration.BOLD)
                        .decoration(TextDecoration.ITALIC, false)
        );

        meta.lore(List.of(
                Component.text("❄ PASSIVE • Frostbite")
                        .color(TextColor.fromHexString("#9CEBFF"))
                        .decorate(TextDecoration.BOLD)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("Every " + plugin.getConfig().getInt("frost.passive.hits-to-freeze", 10) + "th hit freezes the enemy.")
                        .color(NamedTextColor.GRAY)
                        .decoration(TextDecoration.ITALIC, false),

                Component.empty(),

                Component.text("✦ ABILITY I • Frozen Dash")
                        .color(TextColor.fromHexString("#64DFFF"))
                        .decorate(TextDecoration.BOLD)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("Dash forward and freeze enemies you pass through.")
                        .color(NamedTextColor.GRAY)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("⌛ Cooldown: " + plugin.getConfig().getLong("frost.ability-one.cooldown", 60) + "s")
                        .color(NamedTextColor.DARK_GRAY)
                        .decoration(TextDecoration.ITALIC, false),

                Component.empty(),

                Component.text("◆ ABILITY II • Frozen Domain")
                        .color(TextColor.fromHexString("#C7F5FF"))
                        .decorate(TextDecoration.BOLD)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("Freeze all players within a " + plugin.getConfig().getDouble("frost.ability-two.radius", 3.0) + " block radius.")
                        .color(NamedTextColor.GRAY)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("Frozen players take " + plugin.getConfig().getDouble("frost.ability-two.damage-multiplier", 1.1) + "x damage.")
                        .color(NamedTextColor.GRAY)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("⌛ Cooldown: " + plugin.getConfig().getLong("frost.ability-two.cooldown", 60) + "s")
                        .color(NamedTextColor.DARK_GRAY)
                        .decoration(TextDecoration.ITALIC, false)
        ));

        blade.setItemMeta(meta);
        return blade;
    }

    // =========================
    // BLOOM BLADE
    // =========================

    public ItemStack createBloomBlade() {
        ItemStack blade = new ItemStack(Material.NETHERITE_SWORD);
        ItemMeta meta = blade.getItemMeta();

        meta.setItemModel(new NamespacedKey("bladesmp", "bloom_blade"));

        meta.getPersistentDataContainer().set(
                bladeKey,
                PersistentDataType.STRING,
                "bloomBlade"
        );

        meta.displayName(
                Component.text("❀ BLOOM BLADE ❀")
                        .color(TextColor.fromHexString("#F50CAB"))
                        .decorate(TextDecoration.BOLD)
                        .decoration(TextDecoration.ITALIC, false)
        );

        meta.lore(List.of(
                Component.text("❤ PASSIVE • Lifesteal")
                        .color(TextColor.fromHexString("#FF65C8"))
                        .decorate(TextDecoration.BOLD)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("Every " + plugin.getConfig().getInt("bloom.passive.hits-to-activate", 10) + "th hit heals you for the damage dealt.")
                        .color(NamedTextColor.GRAY)
                        .decoration(TextDecoration.ITALIC, false),

                Component.empty(),

                Component.text("✦ ABILITY I • Vital Surge")
                        .color(TextColor.fromHexString("#FF7DD1"))
                        .decorate(TextDecoration.BOLD)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("Raise yourself to " + plugin.getConfig().getDouble("bloom.ability-one.max-hearts", 30) / 2 + " hearts for 15 seconds.")
                        .color(NamedTextColor.GRAY)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("⌛ Cooldown: " + plugin.getConfig().getLong("bloom.ability-one.cooldown", 60) + "s")
                        .color(NamedTextColor.DARK_GRAY)
                        .decoration(TextDecoration.ITALIC, false),

                Component.empty(),

                Component.text("◆ ABILITY II • Lifebind")
                        .color(TextColor.fromHexString("#F50CAB"))
                        .decorate(TextDecoration.BOLD)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("Cap your next victim's maximum health temporarily.")
                        .color(NamedTextColor.GRAY)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("Minimum: " + plugin.getConfig().getDouble("bloom.ability-two.min-hp", 60) / 2 + " hearts")
                        .color(NamedTextColor.DARK_GRAY)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("⌛ Cooldown: " + plugin.getConfig().getLong("bloom.ability-two.cooldown", 100) + "s")
                        .color(NamedTextColor.DARK_GRAY)
                        .decoration(TextDecoration.ITALIC, false)
        ));

        blade.setItemMeta(meta);
        return blade;
    }

    // =========================
    // PULSE BLADE
    // =========================

    public ItemStack createPulseBlade() {
        ItemStack blade = new ItemStack(Material.NETHERITE_SWORD);
        ItemMeta meta = blade.getItemMeta();

        meta.setItemModel(new NamespacedKey("bladesmp", "pulse_blade"));

        meta.getPersistentDataContainer().set(
                bladeKey,
                PersistentDataType.STRING,
                "pulseBlade"
        );

        meta.displayName(
                Component.text("✧ PULSE BLADE ✧")
                        .color(TextColor.fromHexString("#A855F7"))
                        .decorate(TextDecoration.BOLD)
                        .decoration(TextDecoration.ITALIC, false)
        );

        meta.lore(List.of(
                Component.text("➤ PASSIVE • Featherfall")
                        .color(TextColor.fromHexString("#C084FC"))
                        .decorate(TextDecoration.BOLD)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("Become completely immune to fall damage.")
                        .color(NamedTextColor.GRAY)
                        .decoration(TextDecoration.ITALIC, false),

                Component.empty(),

                Component.text("✦ ABILITY I • Velocity")
                        .color(TextColor.fromHexString("#B968FF"))
                        .decorate(TextDecoration.BOLD)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("Dash in the direction you are looking.")
                        .color(NamedTextColor.GRAY)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("⌛ Cooldown: " + plugin.getConfig().getLong("pulse.ability-one.cooldown", 30) + "s")
                        .color(NamedTextColor.DARK_GRAY)
                        .decoration(TextDecoration.ITALIC, false),

                Component.empty(),

                Component.text("◆ ABILITY II • Shockwave")
                        .color(TextColor.fromHexString("#D8B4FE"))
                        .decorate(TextDecoration.BOLD)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("Launch 5 blocks upward and smash into the ground.")
                        .color(NamedTextColor.GRAY)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("Deals damage to players within a 3 block radius.")
                        .color(NamedTextColor.GRAY)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("⌛ Cooldown: " + plugin.getConfig().getLong("pulse.ability-two.cooldown", 60) + "s")
                        .color(NamedTextColor.DARK_GRAY)
                        .decoration(TextDecoration.ITALIC, false)
        ));

        blade.setItemMeta(meta);
        return blade;
    }

    // =========================
    // FORTUNE BLADE
    // =========================

    public ItemStack createFortuneBlade() {
        ItemStack blade = new ItemStack(Material.NETHERITE_SWORD);
        ItemMeta meta = blade.getItemMeta();

        meta.setItemModel(new NamespacedKey("bladesmp", "fortune_blade"));

        meta.getPersistentDataContainer().set(
                bladeKey,
                PersistentDataType.STRING,
                "fortuneBlade"
        );

        meta.displayName(
                Component.text("✦ FORTUNE BLADE ✦")
                        .color(TextColor.fromHexString("#FFD700"))
                        .decorate(TextDecoration.BOLD)
                        .decoration(TextDecoration.ITALIC, false)
        );

        meta.lore(List.of(
                Component.text("✧ PASSIVE • Experience")
                        .color(TextColor.fromHexString("#FFE66D"))
                        .decorate(TextDecoration.BOLD)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("Gain " + plugin.getConfig().getDouble("fortune.passive.xp-multiplier", 2.0) + "x XP while holding the blade.")
                        .color(NamedTextColor.GRAY)
                        .decoration(TextDecoration.ITALIC, false),

                Component.empty(),

                Component.text("✦ ABILITY I • Conservation")
                        .color(TextColor.fromHexString("#F6C85F"))
                        .decorate(TextDecoration.BOLD)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("Any food that you eat is not consumed")
                        .color(NamedTextColor.GRAY)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("⌛ Cooldown: " + plugin.getConfig().getLong("fortune.ability-one.cooldown", 60) + "s")
                        .color(NamedTextColor.DARK_GRAY)
                        .decoration(TextDecoration.ITALIC, false),

                Component.empty(),

                Component.text("◆ ABILITY II • Lucky Strike")
                        .color(TextColor.fromHexString("#A7E76B"))
                        .decorate(TextDecoration.BOLD)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("Your hits gain random damage multipliers.")
                        .color(NamedTextColor.GRAY)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("Damage ranges from 1.1x to " + plugin.getConfig().getDouble("fortune.ability-two.max-damage", 1.3) + "x.")
                        .color(NamedTextColor.GRAY)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("⌛ Cooldown: " + plugin.getConfig().getLong("fortune.ability-two.cooldown", 60) + "s")
                        .color(NamedTextColor.DARK_GRAY)
                        .decoration(TextDecoration.ITALIC, false)
        ));

        blade.setItemMeta(meta);
        return blade;
    }

    // =========================
    // STORM BLADE
    // =========================

    public ItemStack createStormBlade() {
        ItemStack blade = new ItemStack(Material.NETHERITE_SWORD);
        ItemMeta meta = blade.getItemMeta();

        meta.setItemModel(new NamespacedKey("bladesmp", "storm_blade"));

        meta.getPersistentDataContainer().set(
                bladeKey,
                PersistentDataType.STRING,
                "stormBlade"
        );

        meta.displayName(
                Component.text("✦ STORM BLADE ✦")
                        .color(TextColor.fromHexString("#00BFFF"))
                        .decorate(TextDecoration.BOLD)
                        .decoration(TextDecoration.ITALIC, false)
        );

        meta.lore(List.of(
                Component.text("✧ PASSIVE • Static")
                        .color(TextColor.fromHexString("#80E5FF"))
                        .decorate(TextDecoration.BOLD)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("Every " + plugin.getConfig().getInt("storm.passive.hits-to-strike", 10) + "th hit strikes lightning.")
                        .color(NamedTextColor.GRAY)
                        .decoration(TextDecoration.ITALIC, false),

                Component.empty(),

                Component.text("✦ ABILITY I • Overcharge")
                        .color(TextColor.fromHexString("#00BFFF"))
                        .decorate(TextDecoration.BOLD)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("Strike lightning every " + plugin.getConfig().getInt("storm.ability-one.strike-hits", 1) + " hits while active.")
                        .color(NamedTextColor.GRAY)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("Duration: " + plugin.getConfig().getInt("storm.ability-one.duration", 10) + "s")
                        .color(NamedTextColor.GRAY)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("⌛ Cooldown: " + plugin.getConfig().getLong("storm.ability-one.cooldown", 45) + "s")
                        .color(NamedTextColor.DARK_GRAY)
                        .decoration(TextDecoration.ITALIC, false),

                Component.empty(),

                Component.text("◆ ABILITY II • Thunderfield")
                        .color(TextColor.fromHexString("#A0C4FF"))
                        .decorate(TextDecoration.BOLD)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("Create a thunderstorm around you.")
                        .color(NamedTextColor.GRAY)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("Gain Regeneration " + (plugin.getConfig().getInt("storm.ability-two.regen-amplifier", 1) + 1) + " while opponents")
                        .color(NamedTextColor.GRAY)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("within " + plugin.getConfig().getDouble("storm.ability-two.radius", 10.0) + " blocks gain Weakness and Slowness.")
                        .color(NamedTextColor.GRAY)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("Duration: " + plugin.getConfig().getInt("storm.ability-two.duration", 10) + "s")
                        .color(NamedTextColor.GRAY)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("⌛ Cooldown: " + plugin.getConfig().getLong("storm.ability-two.cooldown", 60) + "s")
                        .color(NamedTextColor.DARK_GRAY)
                        .decoration(TextDecoration.ITALIC, false)
        ));

        blade.setItemMeta(meta);
        return blade;
    }

    // =========================
    // DRAGON BLADE
    // =========================

    public ItemStack createDragonBlade() {
        ItemStack blade = new ItemStack(Material.NETHERITE_SWORD);
        ItemMeta meta = blade.getItemMeta();

        meta.setItemModel(new NamespacedKey("bladesmp", "dragon_blade"));

        meta.getPersistentDataContainer().set(
                bladeKey,
                PersistentDataType.STRING,
                "dragonBlade"
        );

        meta.displayName(
                Component.text("✦ DRAGON BLADE ✦")
                        .color(TextColor.fromHexString("#3C096C"))
                        .decorate(TextDecoration.BOLD)
                        .decoration(TextDecoration.ITALIC, false)
        );

        meta.lore(List.of(
                Component.text("✧ PASSIVE • Voidstride")
                        .color(TextColor.fromHexString("#5A189A"))
                        .decorate(TextDecoration.BOLD)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("Gain Speed " + (plugin.getConfig().getLong("dragon.passive.speed-amplifier", 1) + 1) + " when walking on endstone.")
                        .color(NamedTextColor.GRAY)
                        .decoration(TextDecoration.ITALIC, false),

                Component.empty(),

                Component.text("✦ ABILITY I • Dragon's Wrath")
                        .color(TextColor.fromHexString("#5A189A"))
                        .decorate(TextDecoration.BOLD)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("Release a burst of dragon energy that knocks enemies back.")
                        .color(NamedTextColor.GRAY)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("⌛ Cooldown: " + plugin.getConfig().getLong("dragon.ability-one.cooldown", 60) + "s")
                        .color(NamedTextColor.DARK_GRAY)
                        .decoration(TextDecoration.ITALIC, false),

                Component.empty(),

                Component.text("◆ ABILITY II • Dragon's Fury")
                        .color(TextColor.fromHexString("#5A189A"))
                        .decorate(TextDecoration.BOLD)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("All of your hits become critical hits")
                        .color(NamedTextColor.GRAY)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("Duration: " + plugin.getConfig().getInt("dragon.ability-two.duration", 10) + "s")
                        .color(NamedTextColor.GRAY)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("⌛ Cooldown: " + plugin.getConfig().getLong("dragon.ability-two.cooldown", 120) + "s")
                        .color(NamedTextColor.DARK_GRAY)
                        .decoration(TextDecoration.ITALIC, false)
        ));

        blade.setItemMeta(meta);
        return blade;
    }

    // =========================
    // VENOM BLADE
    // =========================

    public ItemStack createVenomBlade() {
        ItemStack blade = new ItemStack(Material.NETHERITE_SWORD);
        ItemMeta meta = blade.getItemMeta();

        meta.setItemModel(new NamespacedKey("bladesmp", "venom_blade"));

        meta.getPersistentDataContainer().set(
                bladeKey,
                PersistentDataType.STRING,
                "venomBlade"
        );

        meta.displayName(
                Component.text("✦ VENOM BLADE ✦")
                        .color(TextColor.fromHexString("#006B3C"))
                        .decorate(TextDecoration.BOLD)
                        .decoration(TextDecoration.ITALIC, false)
        );

        meta.lore(List.of(
                Component.text("✧ PASSIVE • Venomous Touch")
                        .color(TextColor.fromHexString("#50C878"))
                        .decorate(TextDecoration.BOLD)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("Every " + plugin.getConfig().getInt("venom.passive.hits-to-strike", 10) + "th hit gives your opponent poison")
                        .color(NamedTextColor.GRAY)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text((plugin.getConfig().getInt("venom.passive.poison-amplifier", 1) + 1) + " for " + plugin.getConfig().getInt("venom.passive.duration", 3) + " seconds.")
                        .color(NamedTextColor.GRAY)
                        .decoration(TextDecoration.ITALIC, false),

                Component.empty(),

                Component.text("✦ ABILITY I • Poison Cloud")
                        .color(TextColor.fromHexString("#5A189A"))
                        .decorate(TextDecoration.BOLD)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("Emit a cloud of poison around you")
                        .color(NamedTextColor.GRAY)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("⌛ Cooldown: " + plugin.getConfig().getLong("venom.ability-one.cooldown", 60) + "s")
                        .color(NamedTextColor.DARK_GRAY)
                        .decoration(TextDecoration.ITALIC, false),

                Component.empty(),

                Component.text("◆ ABILITY II • Toxic Mark")
                        .color(TextColor.fromHexString("#5A189A"))
                        .decorate(TextDecoration.BOLD)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("Mark the next player you hit. That player will take " + plugin.getConfig().getDouble("venom.ability-two.amplifier", 1.1) + "x damage from you.")
                        .color(NamedTextColor.GRAY)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("Duration: " + plugin.getConfig().getInt("venom.ability-two.duration", 10) + "s")
                        .color(NamedTextColor.GRAY)
                        .decoration(TextDecoration.ITALIC, false),

                Component.text("⌛ Cooldown: " + plugin.getConfig().getLong("venom.ability-two.cooldown", 60) + "s")
                        .color(NamedTextColor.DARK_GRAY)
                        .decoration(TextDecoration.ITALIC, false)
        ));

        blade.setItemMeta(meta);
        return blade;
    }


    // =========================
    // BLADE CHOOSER
    // =========================

    public ItemStack createBladeChooser() {
        ItemStack chooser = new ItemStack(Material.ENDER_EYE);
        ItemMeta meta = chooser.getItemMeta();
        meta.setMaxStackSize(1);
        meta.setEnchantmentGlintOverride(true);

        meta.getPersistentDataContainer().set(bladeKey, PersistentDataType.STRING, "bladeChooser");

        meta.displayName(Component.text("✦ BLADE CHOOSER ✦").color(NamedTextColor.DARK_RED).decorate(TextDecoration.BOLD).decoration(TextDecoration.ITALIC, false));

        chooser.setItemMeta(meta);
        return chooser;
    }

    // =========================
    // RANDOM BLADE
    // =========================

    public ItemStack createBladeRandomiser() {
        ItemStack randomiser = new ItemStack(Material.NETHER_STAR);
        ItemMeta meta = randomiser.getItemMeta();
        meta.setMaxStackSize(1);
        meta.setEnchantmentGlintOverride(true);

        meta.getPersistentDataContainer().set(bladeKey, PersistentDataType.STRING, "bladeRandomiser");

        meta.displayName(Component.text("✦ BLADE RANDOMISER ✦").color(NamedTextColor.DARK_RED).decorate(TextDecoration.BOLD).decoration(TextDecoration.ITALIC, false));

        randomiser.setItemMeta(meta);
        return randomiser;
    }

    // =========================
    // BLADE CHECKS
    // =========================

    public boolean isBladeChooser(ItemStack item) {
        return isBlade(item, "bladeChooser");
    }

    public boolean isPulseBlade(ItemStack item) {
        return isBlade(item, "pulseBlade");
    }

    public boolean isFlameBlade(ItemStack item) {
        return isBlade(item, "flameBlade");
    }

    public boolean isFrostBlade(ItemStack item) {
        return isBlade(item, "frostBlade");
    }

    public boolean isBloomBlade(ItemStack item) {
        return isBlade(item, "bloomBlade");
    }

    public boolean isFortuneBlade(ItemStack item) {
        return isBlade(item, "fortuneBlade");
    }

    public boolean isStormBlade(ItemStack item) {
        return isBlade(item, "stormBlade");
    }

    public boolean isDragonBlade(ItemStack item) {
        return isBlade(item, "dragonBlade");
    }

    public boolean isVenomBlade(ItemStack item) {
        return isBlade(item, "venomBlade");
    }

    public boolean isRandomiser(ItemStack item) {
        return isBlade(item, "bladeRandomiser");
    }

    private boolean isBlade(ItemStack item, String type) {
        if (item == null || !item.hasItemMeta()) {
            return false;
        }

        String bladeType = item.getItemMeta()
                .getPersistentDataContainer()
                .get(bladeKey, PersistentDataType.STRING);

        return type.equals(bladeType);
    }

    public boolean isAnyBlade(ItemStack item) {
        return item != null && item.hasItemMeta() && item.getItemMeta().getPersistentDataContainer().has(bladeKey, PersistentDataType.STRING);
    }
}

