package com.huziyang520.forbiddenchimera.config;

import com.huziyang520.forbiddenchimera.Constants;
import com.huziyang520.keenlib.config.KeenBusinessConfig;
import com.huziyang520.keenlib.config.KeenConfigApi;
import com.huziyang520.keenlib.config.KeenConfigScope;
import com.huziyang520.keenlib.text.KeenText;
import net.minecraft.network.chat.Component;

/**
 * Registers the options this mod shows on the loader's native config screen.
 *
 * <p>KeenLib owns everything screen related: on NeoForge the entries become a client config spec on this
 * mod's own container, on Fabric they go through Forge Config API Port. This class therefore never
 * touches a screen, a widget or a TOML file - it only describes the options.
 *
 * <p>Every option registered here is also read through {@link ForbiddenChimeraConfig}'s {@code *Live()}
 * accessors, which is what makes an edit apply to the next tick instead of the next restart. Keys that
 * are <b>not</b> registered here (pure geometry, derived constants) stay field-only on purpose: exposing
 * them would only invite players to break their own game.
 *
 * <p>The options are split into five sections ({@link KeenBusinessConfig#category}); the loader renders
 * them as collapsible groups, so no single screen holds three dozen rows at once.
 *
 * <p>Timing: {@code submit()} must run during mod construction, which is where {@link #register()} is
 * called from. It also runs the one-shot migration of the existing JSON config into the spec, so an
 * upgrading player keeps every value they had tuned.
 */
public final class ChimeraConfigOptions {

    private ChimeraConfigOptions() {
    }

    /** Root of this mod's screen translation keys. */
    private static final String LANG = "config." + Constants.MOD_ID + ".";

    private static Component label(String key, String fallback) {
        return KeenText.trans(LANG + key + ".label", fallback);
    }

    private static Component tip(String key, String fallback) {
        return KeenText.trans(LANG + key + ".tip", fallback);
    }

    private static Component section(String key, String fallback) {
        return KeenText.trans(LANG + "category." + key, fallback);
    }

    public static void register() {
        KeenBusinessConfig options = KeenConfigApi.business(Constants.MOD_ID,
                        KeenText.trans(LANG + "title", "Forbidden Chimera"))
                // Gameplay values both sides must agree on: a dedicated server reads the same file, so the
                // spawn table and the damage numbers are not client-only wishes.
                .scope(KeenConfigScope.COMMON);

        // --- 刷怪开关 ---------------------------------------------------------
        options.category("spawn", section("spawn", "Spawning"))
                .booleanToggle("enablePhantomRiderCreeper", true,
                        label("enable_phantom_rider_creeper", "Phantom Rider Creeper"),
                        tip("enable_phantom_rider_creeper",
                                "A phantom carrying a creeper on its back that dives and detonates it."))
                .booleanToggle("enableCreeperThrowerPhantom", true,
                        label("enable_creeper_thrower_phantom", "Creeper Thrower Phantom"),
                        tip("enable_creeper_thrower_phantom",
                                "A phantom hanging a creeper underneath and dropping it on the player."))
                .booleanToggle("enableCreeperPhantom", true,
                        label("enable_creeper_phantom", "Creeper Phantom"),
                        tip("enable_creeper_phantom",
                                "The diving creeper chimera that fires explosive skulls before charging."))
                .booleanToggle("enableLightningCreeperPhantom", true,
                        label("enable_lightning_creeper_phantom", "Lightning Creeper Phantom"),
                        tip("enable_lightning_creeper_phantom",
                                "Charged sibling of the Creeper Phantom: harder hitting skulls."))
                .booleanToggle("enableNuclearCreeperPhantom", true,
                        label("enable_nuclear_creeper_phantom", "Nuclear Creeper Phantom"),
                        tip("enable_nuclear_creeper_phantom",
                                "Circles, hovers, then charges in and self destructs with a huge blast."))
                .booleanToggle("enableEndermanPhantom", true,
                        label("enable_enderman_phantom", "Enderman Phantom"),
                        tip("enable_enderman_phantom",
                                "Teleports out of the way of projectiles; its dive is a plain slam."))
                .booleanToggle("chimeraSpawnerUsesPhantomGameRule", true,
                        label("spawner_uses_phantom_gamerule", "Respect doPhantoms"),
                        tip("spawner_uses_phantom_gamerule",
                                "Off lets the chimeras spawn even when the vanilla phantom game rule is disabled."));

        // --- 刷怪权重与范围 ---------------------------------------------------
        options.category("weights", section("weights", "Spawn weights and ring"))
                .intSlider("vanillaSpawnWeight", 4, 0, 50,
                        label("vanilla_spawn_weight", "Plain phantom weight"),
                        tip("vanilla_spawn_weight",
                                "Weight of a completely vanilla phantom in the insomnia spawn table. 0 removes it."))
                .intSlider("riderSpawnWeight", 3, 0, 50,
                        label("rider_spawn_weight", "Rider Creeper weight"),
                        tip("rider_spawn_weight", "Spawn weight of the Phantom Rider Creeper."))
                .intSlider("throwerSpawnWeight", 3, 0, 50,
                        label("thrower_spawn_weight", "Thrower Phantom weight"),
                        tip("thrower_spawn_weight", "Spawn weight of the Creeper Thrower Phantom."))
                .intSlider("diverSpawnWeight", 4, 0, 50,
                        label("diver_spawn_weight", "Creeper Phantom weight"),
                        tip("diver_spawn_weight", "Spawn weight of the Creeper Phantom."))
                .intSlider("lightningDiverSpawnWeight", 1, 0, 50,
                        label("lightning_diver_spawn_weight", "Lightning Creeper Phantom weight"),
                        tip("lightning_diver_spawn_weight",
                                "Spawn weight of the Lightning Creeper Phantom. 1 of 19 by default."))
                .intSlider("nuclearSpawnWeight", 1, 0, 50,
                        label("nuclear_spawn_weight", "Nuclear Creeper Phantom weight"),
                        tip("nuclear_spawn_weight",
                                "Spawn weight of the Nuclear Creeper Phantom. 1 of 19 by default."))
                .intSlider("endermanSpawnWeight", 3, 0, 50,
                        label("enderman_spawn_weight", "Enderman Phantom weight"),
                        tip("enderman_spawn_weight", "Spawn weight of the Enderman Phantom."))
                .intSlider("chimeraSpawnHeight", 20, 1, 80,
                        label("chimera_spawn_height", "Spawn ring height"),
                        tip("chimera_spawn_height",
                                "How many blocks above the player the insomnia spawner tries to spawn."))
                .intSlider("chimeraSpawnHeightJitter", 15, 1, 80,
                        label("chimera_spawn_height_jitter", "Spawn ring height jitter"),
                        tip("chimera_spawn_height_jitter",
                                "Random extra height added on top of the spawn ring height."))
                .intSlider("chimeraSpawnRadius", 10, 0, 40,
                        label("chimera_spawn_radius", "Spawn ring radius"),
                        tip("chimera_spawn_radius", "Horizontal radius of the spawn ring around the player."));

        // --- 变体 -------------------------------------------------------------
        options.category("variants", section("variants", "Variants"))
                .booleanToggle("enableSpearVariant", true,
                        label("enable_spear_variant", "Spear variant"),
                        tip("enable_spear_variant",
                                "Let Creeper Phantoms carry a random vanilla spear and use its dive damage."))
                .doubleSlider("spearVariantChance", 0.10D, 0.0D, 1.0D,
                        label("spear_variant_chance", "Spear variant chance"),
                        tip("spear_variant_chance", "Chance per freshly spawned chimera to carry a spear."))
                .booleanToggle("enableKnightVariant", true,
                        label("enable_knight_variant", "Knight variant"),
                        tip("enable_knight_variant",
                                "Let Creeper Phantoms carry a baby zombie with a mace on their back."))
                .doubleSlider("knightVariantChance", 0.10D, 0.0D, 1.0D,
                        label("knight_variant_chance", "Knight variant chance"),
                        tip("knight_variant_chance", "Chance per freshly spawned Creeper Phantom to be a knight."));

        // --- 战斗行为 ---------------------------------------------------------
        options.category("combat", section("combat", "Combat behaviour"))
                .booleanToggle("attackCreativePlayers", false,
                        label("attack_creative_players", "Attack creative players"),
                        tip("attack_creative_players",
                                "Off keeps vanilla behaviour. On makes the chimeras hunt you in creative mode - for testing."))
                .doubleSlider("throwerHoverTolerance", 2.0D, 0.0D, 8.0D,
                        label("thrower_hover_tolerance", "Thrower hover tolerance"),
                        tip("thrower_hover_tolerance",
                                "How close to its hover height the thrower must be before it drops the creeper."))
                .doubleSlider("diverClimbHeight", 8.0D, 1.0D, 32.0D,
                        label("diver_climb_height", "Dive climb height"),
                        tip("diver_climb_height", "How many blocks above the target a dive run starts from."))
                .doubleSlider("diverDiveSpeed", 1.8D, 0.2D, 6.0D,
                        label("diver_dive_speed", "Dive speed"),
                        tip("diver_dive_speed", "Flight speed of the diving charge."))
                .intSlider("diverClimbTimeoutTicks", 100, 20, 600,
                        label("diver_climb_timeout", "Dive climb timeout (ticks)"),
                        tip("diver_climb_timeout",
                                "Give up reaching the attack position after this long and attack from where it is."))
                .doubleSlider("diverPassByOvershoot", 3.0D, 0.5D, 12.0D,
                        label("diver_pass_by_overshoot", "Dive pass-by overshoot"),
                        tip("diver_pass_by_overshoot",
                                "Extra distance past the closest approach before a dive is treated as flown past."));

        // --- 核弹与爆炸 -------------------------------------------------------
        options.category("damage", section("damage", "Nuclear and explosions"))
                .doubleSlider("nuclearCircleRadius", 12.0D, 2.0D, 32.0D,
                        label("nuclear_circle_radius", "Nuclear circle radius"),
                        tip("nuclear_circle_radius", "Radius of the orbit the Nuclear Creeper Phantom circles at."))
                .intSlider("nuclearAimTicks", 12, 0, 60,
                        label("nuclear_aim_ticks", "Nuclear aim window (ticks)"),
                        tip("nuclear_aim_ticks",
                                "Ticks spent parked and facing the player right before the nuclear charge."))
                .doubleSlider("nuclearExplosionRadius", 10.0D, 1.0D, 32.0D,
                        label("nuclear_explosion_radius", "Nuclear blast radius"),
                        tip("nuclear_explosion_radius", "Blast radius of the nuclear self destruct."))
                .doubleSlider("skullExplosionRadius", 2.0D, 0.5D, 12.0D,
                        label("skull_explosion_radius", "Skull blast radius"),
                        tip("skull_explosion_radius", "Blast radius of a creeper skull."))
                .doubleSlider("bossExplosionDamageFactor", 0.1D, 0.0D, 1.0D,
                        label("boss_explosion_damage_factor", "Boss explosion damage factor"),
                        tip("boss_explosion_damage_factor",
                                "Fraction of explosion damage the boss takes. 0.1 = 90% reduction, vanilla TNT included."))
                .doubleSlider("riderExplosionDamageFactor", 0.1D, 0.0D, 1.0D,
                        label("rider_explosion_damage_factor", "Rider explosion damage factor"),
                        tip("rider_explosion_damage_factor",
                                "Fraction of this mod's explosions a carried rider takes, so a mount cannot kill it."));

        options.submit();
    }
}
