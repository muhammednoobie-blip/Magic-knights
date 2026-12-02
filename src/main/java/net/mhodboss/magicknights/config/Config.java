package net.mhodboss.magicknights.config;

import net.neoforged.neoforge.common.ModConfigSpec;

/**
 * Configuration for Magic Knights.
 * Split into COMMON (server-authoritative gameplay values) and CLIENT (visual/QoL only).
 */
public final class Config {

    // ===================== COMMON (SERVER) =====================
    public static final Common COMMON;

    // ===================== CLIENT (CLIENT-ONLY) =====================
    public static final Client CLIENT;

    // ===================== SPEC HOLDERS =====================
    public static final ModConfigSpec COMMON_SPEC;
    public static final ModConfigSpec CLIENT_SPEC;

    static {
        ModConfigSpec.Builder commonBuilder = new ModConfigSpec.Builder();
        COMMON = new Common(commonBuilder);
        COMMON_SPEC = commonBuilder.build();

        ModConfigSpec.Builder clientBuilder = new ModConfigSpec.Builder();
        CLIENT = new Client(clientBuilder);
        CLIENT_SPEC = clientBuilder.build();
    }

    // ------------------------------------------------------------------
    // COMMON CONFIG — gameplay, balance, mechanics
    // ------------------------------------------------------------------
    public static final class Common {
        // ---- Pyroknight ----
        public final Pyroknight pyroknight = new Pyroknight();

        // ---- Winter Solstice ----
        public final WinterSolstice winterSolstice = new WinterSolstice();

        // ---- General / Shared ----
        public final General general = new General();

        Common(ModConfigSpec.Builder builder) {
            builder.push("pyroknight");
            pyroknight.build(builder);
            builder.pop();

            builder.push("winter_solstice");
            winterSolstice.build(builder);
            builder.pop();

            builder.push("general");
            general.build(builder);
            builder.pop();
        }

        // ---- PYROKNIGHT SUBCATEGORIES ----
        public static final class Pyroknight {
            // Ability: True Invisibility
            public ModConfigSpec.IntValue trueInvisibilityDurationTicks;
            public ModConfigSpec.IntValue trueInvisibilityCooldownTicks;
            public ModConfigSpec.DoubleValue trueInvisibilityManaCost;

            // Passive: Last Ember (Cuirass)
            public ModConfigSpec.IntValue lastEmberCooldownTicks;
            public ModConfigSpec.DoubleValue lastEmberRadius;
            public ModConfigSpec.IntValue lastEmberBurnDurationTicks;
            public ModConfigSpec.DoubleValue lastEmberHpFloor;

            // Piece Attributes (per-piece stat bonuses)
            public PieceAttributes helm;
            public PieceAttributes chest;
            public PieceAttributes legs;
            public PieceAttributes boots;

            Pyroknight() {
                helm = new PieceAttributes("helm");
                chest = new PieceAttributes("chest");
                legs = new PieceAttributes("legs");
                boots = new PieceAttributes("boots");
            }

            void build(ModConfigSpec.Builder builder) {
                builder.comment("Pyroknight (Fire) armor set configuration").push("ability");

                builder.comment("True Invisibility active ability");
                trueInvisibilityDurationTicks = builder
                        .comment("Duration of True Invisibility in ticks (20 ticks = 1 second)")
                        .defineInRange("true_invisibility_duration_ticks", 300, 1, 72000);
                trueInvisibilityCooldownTicks = builder
                        .comment("Cooldown before True Invisibility can be used again (ticks)")
                        .defineInRange("true_invisibility_cooldown_ticks", 1200, 1, 72000);
                trueInvisibilityManaCost = builder
                        .comment("Mana cost to activate True Invisibility")
                        .defineInRange("true_invisibility_mana_cost", 20.0, 0.0, 1000.0);

                builder.pop().push("passive");

                builder.comment("Last Ember (Cuirass) — cheat-death + AoE ignite");
                lastEmberCooldownTicks = builder
                        .comment("Cooldown between Last Ember triggers (ticks)")
                        .defineInRange("last_ember_cooldown_ticks", 1200, 1, 72000);
                lastEmberRadius = builder
                        .comment("Radius in blocks for the ignite AoE")
                        .defineInRange("last_ember_radius", 4.0, 0.5, 32.0);
                lastEmberBurnDurationTicks = builder
                        .comment("Burn duration applied to nearby enemies (ticks)")
                        .defineInRange("last_ember_burn_duration_ticks", 120, 1, 72000);
                lastEmberHpFloor = builder
                        .comment("Health set to when Last Ember triggers (half-hearts, 1.0 = half heart)")
                        .defineInRange("last_ember_hp_floor", 1.0, 0.5, 20.0);

                builder.pop().push("attributes");

                // Helmet: +100 max mana, +10% mana regen, +5% spell power, +15% fire spell power
                helm = new PieceAttributes("helm") {
                    @Override
                    public void build(ModConfigSpec.Builder b) {
                        super.build(b);
                        maxMana = b.comment("Maximum mana bonus").defineInRange("max_mana", 100.0, 0.0, 500.0);
                        manaRegen = b.comment("Mana regeneration multiplier").defineInRange("mana_regen", 0.10, 0.0, 2.0);
                        spellPower = b.comment("Global spell power multiplier").defineInRange("spell_power", 0.05, 0.0, 2.0);
                        fireSpellPower = b.comment("Fire spell power multiplier").defineInRange("fire_spell_power", 0.15, 0.0, 2.0);
                        fireMagicResist = b.comment("Fire magic resistance").defineInRange("fire_magic_resist", 0.0, 0.0, 1.0);
                        movementSpeed = b.comment("Movement speed multiplier").defineInRange("movement_speed", 0.0, 0.0, 1.0);
                        castingMoveSpeed = b.comment("Casting movement speed multiplier").defineInRange("casting_move_speed", 0.0, 0.0, 1.0);
                        attackSpeed = b.comment("Attack speed multiplier").defineInRange("attack_speed", 0.0, 0.0, 1.0);
                        armorToughness = b.comment("Armor toughness flat bonus").defineInRange("armor_toughness", 0.0, 0.0, 20.0);
                        bonusArmor = b.comment("Flat armor bonus").defineInRange("bonus_armor", 0.0, 0.0, 20.0);
                        bonusMaxHealth = b.comment("Maximum health bonus").defineInRange("bonus_max_health", 0.0, 0.0, 40.0);
                        knockbackResistance = b.comment("Knockback resistance").defineInRange("knockback_resistance", 0.0, 0.0, 1.0);
                    }
                };

                // Chest: +150 max mana, +20% fire spell power, +10% spell power, +15% fire resist
                chest = new PieceAttributes("chest") {
                    @Override
                    public void build(ModConfigSpec.Builder b) {
                        super.build(b);
                        maxMana = b.comment("Maximum mana bonus").defineInRange("max_mana", 150.0, 0.0, 500.0);
                        manaRegen = b.comment("Mana regeneration multiplier").defineInRange("mana_regen", 0.0, 0.0, 2.0);
                        spellPower = b.comment("Global spell power multiplier").defineInRange("spell_power", 0.10, 0.0, 2.0);
                        fireSpellPower = b.comment("Fire spell power multiplier").defineInRange("fire_spell_power", 0.20, 0.0, 2.0);
                        fireMagicResist = b.comment("Fire magic resistance").defineInRange("fire_magic_resist", 0.15, 0.0, 1.0);
                        movementSpeed = b.comment("Movement speed multiplier").defineInRange("movement_speed", 0.0, 0.0, 1.0);
                        castingMoveSpeed = b.comment("Casting movement speed multiplier").defineInRange("casting_move_speed", 0.0, 0.0, 1.0);
                        attackSpeed = b.comment("Attack speed multiplier").defineInRange("attack_speed", 0.0, 0.0, 1.0);
                        armorToughness = b.comment("Armor toughness flat bonus").defineInRange("armor_toughness", 0.0, 0.0, 20.0);
                        bonusArmor = b.comment("Flat armor bonus").defineInRange("bonus_armor", 2.0, 0.0, 20.0);
                        bonusMaxHealth = b.comment("Maximum health bonus").defineInRange("bonus_max_health", 4.0, 0.0, 40.0);
                        knockbackResistance = b.comment("Knockback resistance").defineInRange("knockback_resistance", 0.10, 0.0, 1.0);
                    }
                };

                // Legs: +100 max mana, +3% move speed, +15% casting movespeed, +10% attack speed
                legs = new PieceAttributes("legs") {
                    @Override
                    public void build(ModConfigSpec.Builder b) {
                        super.build(b);
                        maxMana = b.comment("Maximum mana bonus").defineInRange("max_mana", 100.0, 0.0, 500.0);
                        manaRegen = b.comment("Mana regeneration multiplier").defineInRange("mana_regen", 0.0, 0.0, 2.0);
                        spellPower = b.comment("Global spell power multiplier").defineInRange("spell_power", 0.0, 0.0, 2.0);
                        fireSpellPower = b.comment("Fire spell power multiplier").defineInRange("fire_spell_power", 0.0, 0.0, 2.0);
                        fireMagicResist = b.comment("Fire magic resistance").defineInRange("fire_magic_resist", 0.0, 0.0, 1.0);
                        movementSpeed = b.comment("Movement speed multiplier").defineInRange("movement_speed", 0.03, 0.0, 1.0);
                        castingMoveSpeed = b.comment("Casting movement speed multiplier").defineInRange("casting_move_speed", 0.15, 0.0, 1.0);
                        attackSpeed = b.comment("Attack speed multiplier").defineInRange("attack_speed", 0.10, 0.0, 1.0);
                        armorToughness = b.comment("Armor toughness flat bonus").defineInRange("armor_toughness", 0.0, 0.0, 20.0);
                        bonusArmor = b.comment("Flat armor bonus").defineInRange("bonus_armor", 0.0, 0.0, 20.0);
                        bonusMaxHealth = b.comment("Maximum health bonus").defineInRange("bonus_max_health", 0.0, 0.0, 40.0);
                        knockbackResistance = b.comment("Knockback resistance").defineInRange("knockback_resistance", 0.0, 0.0, 1.0);
                    }
                };

                // Boots: +100 max mana, +10% fire spell power, +25% fire resist, +2 armor toughness
                boots = new PieceAttributes("boots") {
                    @Override
                    public void build(ModConfigSpec.Builder b) {
                        super.build(b);
                        maxMana = b.comment("Maximum mana bonus").defineInRange("max_mana", 100.0, 0.0, 500.0);
                        manaRegen = b.comment("Mana regeneration multiplier").defineInRange("mana_regen", 0.0, 0.0, 2.0);
                        spellPower = b.comment("Global spell power multiplier").defineInRange("spell_power", 0.0, 0.0, 2.0);
                        fireSpellPower = b.comment("Fire spell power multiplier").defineInRange("fire_spell_power", 0.10, 0.0, 2.0);
                        fireMagicResist = b.comment("Fire magic resistance").defineInRange("fire_magic_resist", 0.25, 0.0, 1.0);
                        movementSpeed = b.comment("Movement speed multiplier").defineInRange("movement_speed", 0.0, 0.0, 1.0);
                        castingMoveSpeed = b.comment("Casting movement speed multiplier").defineInRange("casting_move_speed", 0.0, 0.0, 1.0);
                        attackSpeed = b.comment("Attack speed multiplier").defineInRange("attack_speed", 0.0, 0.0, 1.0);
                        armorToughness = b.comment("Armor toughness flat bonus").defineInRange("armor_toughness", 2.0, 0.0, 20.0);
                        bonusArmor = b.comment("Flat armor bonus").defineInRange("bonus_armor", 0.0, 0.0, 20.0);
                        bonusMaxHealth = b.comment("Maximum health bonus").defineInRange("bonus_max_health", 0.0, 0.0, 40.0);
                        knockbackResistance = b.comment("Knockback resistance").defineInRange("knockback_resistance", 0.0, 0.0, 1.0);
                    }
                };

                helm.build(builder);
                chest.build(builder);
                legs.build(builder);
                boots.build(builder);

                builder.pop();
            }

            public static class PieceAttributes {
                public ModConfigSpec.DoubleValue maxMana;
                public ModConfigSpec.DoubleValue manaRegen;
                public ModConfigSpec.DoubleValue spellPower;
                public ModConfigSpec.DoubleValue fireSpellPower;
                public ModConfigSpec.DoubleValue fireMagicResist;
                public ModConfigSpec.DoubleValue movementSpeed;
                public ModConfigSpec.DoubleValue castingMoveSpeed;
                public ModConfigSpec.DoubleValue attackSpeed;
                public ModConfigSpec.DoubleValue armorToughness;
                public ModConfigSpec.DoubleValue bonusArmor;
                public ModConfigSpec.DoubleValue bonusMaxHealth;
                public ModConfigSpec.DoubleValue knockbackResistance;

                private final String name;

                PieceAttributes(String name) {
                    this.name = name;
                }

                public void build(ModConfigSpec.Builder builder) {
                    builder.push(name);
                    maxMana = builder
                            .comment("Maximum mana bonus")
                            .defineInRange("max_mana", 0.0, 0.0, 500.0);
                    manaRegen = builder
                            .comment("Mana regeneration multiplier (0.1 = +10%)")
                            .defineInRange("mana_regen", 0.0, 0.0, 2.0);
                    spellPower = builder
                            .comment("Global spell power multiplier")
                            .defineInRange("spell_power", 0.0, 0.0, 2.0);
                    fireSpellPower = builder
                            .comment("Fire spell power multiplier")
                            .defineInRange("fire_spell_power", 0.0, 0.0, 2.0);
                    fireMagicResist = builder
                            .comment("Fire magic resistance (0.25 = 25% reduction)")
                            .defineInRange("fire_magic_resist", 0.0, 0.0, 1.0);
                    movementSpeed = builder
                            .comment("Movement speed multiplier")
                            .defineInRange("movement_speed", 0.0, 0.0, 1.0);
                    castingMoveSpeed = builder
                            .comment("Casting movement speed multiplier")
                            .defineInRange("casting_move_speed", 0.0, 0.0, 1.0);
                    attackSpeed = builder
                            .comment("Attack speed multiplier")
                            .defineInRange("attack_speed", 0.0, 0.0, 1.0);
                    armorToughness = builder
                            .comment("Armor toughness flat bonus")
                            .defineInRange("armor_toughness", 0.0, 0.0, 20.0);
                    bonusArmor = builder
                            .comment("Flat armor bonus (armor points)")
                            .defineInRange("bonus_armor", 0.0, 0.0, 20.0);
                    bonusMaxHealth = builder
                            .comment("Maximum health bonus (half-hearts)")
                            .defineInRange("bonus_max_health", 0.0, 0.0, 40.0);
                    knockbackResistance = builder
                            .comment("Knockback resistance (0.1 = 10%)")
                            .defineInRange("knockback_resistance", 0.0, 0.0, 1.0);
                    builder.pop();
                }
            }
        }

        // ---- WINTER SOLSTICE SUBCATEGORIES ----
        public static final class WinterSolstice {
            // Ability: Ice Spikes
            public ModConfigSpec.IntValue iceSpikesCooldownTicks;
            public ModConfigSpec.IntValue iceSpikesSpellLevel;

            // Piece Attributes
            public PieceAttributes helm;
            public PieceAttributes chest;
            public PieceAttributes legs;
            public PieceAttributes boots;

            WinterSolstice() {
                helm = new PieceAttributes("helm");
                chest = new PieceAttributes("chest");
                legs = new PieceAttributes("legs");
                boots = new PieceAttributes("boots");
            }

            void build(ModConfigSpec.Builder builder) {
                builder.comment("Winter Solstice (Ice) armor set configuration").push("ability");

                builder.comment("Ice Spikes active ability");
                iceSpikesCooldownTicks = builder
                        .comment("Cooldown before Ice Spikes can be used again (ticks)")
                        .defineInRange("ice_spikes_cooldown_ticks", 400, 1, 72000);
                iceSpikesSpellLevel = builder
                        .comment("Spell level at which Ice Spikes is cast")
                        .defineInRange("ice_spikes_spell_level", 1, 1, 5);

                builder.pop().push("attributes");

                // Helmet: +15% ice spell power, +100 max mana
                helm = new PieceAttributes("helm") {
                    @Override
                    public void build(ModConfigSpec.Builder b) {
                        super.build(b);
                        maxMana = b.comment("Maximum mana bonus").defineInRange("max_mana", 100.0, 0.0, 500.0);
                        manaRegen = b.comment("Mana regeneration multiplier").defineInRange("mana_regen", 0.0, 0.0, 2.0);
                        spellPower = b.comment("Global spell power multiplier").defineInRange("spell_power", 0.0, 0.0, 2.0);
                        iceSpellPower = b.comment("Ice spell power multiplier").defineInRange("ice_spell_power", 0.15, 0.0, 2.0);
                        iceMagicResist = b.comment("Ice magic resistance").defineInRange("ice_magic_resist", 0.0, 0.0, 1.0);
                        cooldownReduction = b.comment("Spell cooldown reduction").defineInRange("cooldown_reduction", 0.0, 0.0, 1.0);
                        castingMoveSpeed = b.comment("Casting movement speed multiplier").defineInRange("casting_move_speed", 0.0, 0.0, 1.0);
                        movementSpeed = b.comment("Movement speed multiplier").defineInRange("movement_speed", 0.0, 0.0, 1.0);
                    }
                };

                // Chest: +150 max mana, +15% mana regen, +5% spell power
                chest = new PieceAttributes("chest") {
                    @Override
                    public void build(ModConfigSpec.Builder b) {
                        super.build(b);
                        maxMana = b.comment("Maximum mana bonus").defineInRange("max_mana", 150.0, 0.0, 500.0);
                        manaRegen = b.comment("Mana regeneration multiplier").defineInRange("mana_regen", 0.15, 0.0, 2.0);
                        spellPower = b.comment("Global spell power multiplier").defineInRange("spell_power", 0.05, 0.0, 2.0);
                        iceSpellPower = b.comment("Ice spell power multiplier").defineInRange("ice_spell_power", 0.0, 0.0, 2.0);
                        iceMagicResist = b.comment("Ice magic resistance").defineInRange("ice_magic_resist", 0.0, 0.0, 1.0);
                        cooldownReduction = b.comment("Spell cooldown reduction").defineInRange("cooldown_reduction", 0.0, 0.0, 1.0);
                        castingMoveSpeed = b.comment("Casting movement speed multiplier").defineInRange("casting_move_speed", 0.0, 0.0, 1.0);
                        movementSpeed = b.comment("Movement speed multiplier").defineInRange("movement_speed", 0.0, 0.0, 1.0);
                    }
                };

                // Legs: +100 max mana, +15% ice cooldown reduction, +10% casting movespeed
                legs = new PieceAttributes("legs") {
                    @Override
                    public void build(ModConfigSpec.Builder b) {
                        super.build(b);
                        maxMana = b.comment("Maximum mana bonus").defineInRange("max_mana", 100.0, 0.0, 500.0);
                        manaRegen = b.comment("Mana regeneration multiplier").defineInRange("mana_regen", 0.0, 0.0, 2.0);
                        spellPower = b.comment("Global spell power multiplier").defineInRange("spell_power", 0.0, 0.0, 2.0);
                        iceSpellPower = b.comment("Ice spell power multiplier").defineInRange("ice_spell_power", 0.0, 0.0, 2.0);
                        iceMagicResist = b.comment("Ice magic resistance").defineInRange("ice_magic_resist", 0.0, 0.0, 1.0);
                        cooldownReduction = b.comment("Spell cooldown reduction").defineInRange("cooldown_reduction", 0.15, 0.0, 1.0);
                        castingMoveSpeed = b.comment("Casting movement speed multiplier").defineInRange("casting_move_speed", 0.10, 0.0, 1.0);
                        movementSpeed = b.comment("Movement speed multiplier").defineInRange("movement_speed", 0.0, 0.0, 1.0);
                    }
                };

                // Boots: +100 max mana, +5% move speed, +10% ice spell power
                boots = new PieceAttributes("boots") {
                    @Override
                    public void build(ModConfigSpec.Builder b) {
                        super.build(b);
                        maxMana = b.comment("Maximum mana bonus").defineInRange("max_mana", 100.0, 0.0, 500.0);
                        manaRegen = b.comment("Mana regeneration multiplier").defineInRange("mana_regen", 0.0, 0.0, 2.0);
                        spellPower = b.comment("Global spell power multiplier").defineInRange("spell_power", 0.0, 0.0, 2.0);
                        iceSpellPower = b.comment("Ice spell power multiplier").defineInRange("ice_spell_power", 0.10, 0.0, 2.0);
                        iceMagicResist = b.comment("Ice magic resistance").defineInRange("ice_magic_resist", 0.0, 0.0, 1.0);
                        cooldownReduction = b.comment("Spell cooldown reduction").defineInRange("cooldown_reduction", 0.0, 0.0, 1.0);
                        castingMoveSpeed = b.comment("Casting movement speed multiplier").defineInRange("casting_move_speed", 0.0, 0.0, 1.0);
                        movementSpeed = b.comment("Movement speed multiplier").defineInRange("movement_speed", 0.05, 0.0, 1.0);
                    }
                };

                helm.build(builder);
                chest.build(builder);
                legs.build(builder);
                boots.build(builder);

                builder.pop();
            }

            public static class PieceAttributes {
                public ModConfigSpec.DoubleValue maxMana;
                public ModConfigSpec.DoubleValue manaRegen;
                public ModConfigSpec.DoubleValue spellPower;
                public ModConfigSpec.DoubleValue iceSpellPower;
                public ModConfigSpec.DoubleValue iceMagicResist;
                public ModConfigSpec.DoubleValue cooldownReduction;
                public ModConfigSpec.DoubleValue castingMoveSpeed;
                public ModConfigSpec.DoubleValue movementSpeed;

                private final String name;

                PieceAttributes(String name) {
                    this.name = name;
                }

                public void build(ModConfigSpec.Builder builder) {
                    builder.push(name);
                    maxMana = builder
                            .comment("Maximum mana bonus")
                            .defineInRange("max_mana", 0.0, 0.0, 500.0);
                    manaRegen = builder
                            .comment("Mana regeneration multiplier")
                            .defineInRange("mana_regen", 0.0, 0.0, 2.0);
                    spellPower = builder
                            .comment("Global spell power multiplier")
                            .defineInRange("spell_power", 0.0, 0.0, 2.0);
                    iceSpellPower = builder
                            .comment("Ice spell power multiplier")
                            .defineInRange("ice_spell_power", 0.0, 0.0, 2.0);
                    iceMagicResist = builder
                            .comment("Ice magic resistance")
                            .defineInRange("ice_magic_resist", 0.0, 0.0, 1.0);
                    cooldownReduction = builder
                            .comment("Spell cooldown reduction multiplier")
                            .defineInRange("cooldown_reduction", 0.0, 0.0, 1.0);
                    castingMoveSpeed = builder
                            .comment("Casting movement speed multiplier")
                            .defineInRange("casting_move_speed", 0.0, 0.0, 1.0);
                    movementSpeed = builder
                            .comment("Movement speed multiplier")
                            .defineInRange("movement_speed", 0.0, 0.0, 1.0);
                    builder.pop();
                }
            }
        }

        // ---- GENERAL / SHARED ----
        public static final class General {
            public ModConfigSpec.BooleanValue enableSmithingRecipes;
            public ModConfigSpec.BooleanValue enableShapelessRecipes;
            public ModConfigSpec.BooleanValue enableSetBonusParticles;
            public ModConfigSpec.DoubleValue setBonusParticleDensity;

            General() {}

            void build(ModConfigSpec.Builder builder) {
                builder.comment("General Magic Knights settings");
                enableSmithingRecipes = builder
                        .comment("Enable smithing table upgrade recipes")
                        .define("enable_smithing_recipes", true);
                enableShapelessRecipes = builder
                        .comment("Enable shapeless crafting recipes (alternative to smithing)")
                        .define("enable_shapeless_recipes", true);
                enableSetBonusParticles = builder
                        .comment("Show ambient particles when full set is equipped")
                        .define("enable_set_bonus_particles", true);
                setBonusParticleDensity = builder
                        .comment("Particle density multiplier for set bonus effects")
                        .defineInRange("set_bonus_particle_density", 1.0, 0.0, 5.0);
            }
        }
    }

    // ------------------------------------------------------------------
    // CLIENT CONFIG — visual, HUD, QoL (client-side only)
    // ------------------------------------------------------------------
    public static final class Client {
        public final Hud hud = new Hud();
        public final Particles particles = new Particles();
        public final Tooltips tooltips = new Tooltips();

        Client(ModConfigSpec.Builder builder) {
            builder.push("hud");
            hud.build(builder);
            builder.pop();

            builder.push("particles");
            particles.build(builder);
            builder.pop();

            builder.push("tooltips");
            tooltips.build(builder);
            builder.pop();
        }

        public static final class Hud {
            public ModConfigSpec.BooleanValue showAbilityCooldown;
            public ModConfigSpec.BooleanValue showManaCost;
            public ModConfigSpec.IntValue cooldownOverlayX;
            public ModConfigSpec.IntValue cooldownOverlayY;
            public ModConfigSpec.BooleanValue cooldownOverlayAnchorTopLeft;

            Hud() {}

            void build(ModConfigSpec.Builder builder) {
                builder.comment("Armor Ability HUD overlay");
                showAbilityCooldown = builder
                        .comment("Show cooldown overlay for armor ability")
                        .define("show_ability_cooldown", true);
                showManaCost = builder
                        .comment("Show mana cost in overlay")
                        .define("show_mana_cost", true);
                cooldownOverlayX = builder
                        .comment("Overlay X position (pixels from anchor)")
                        .defineInRange("cooldown_overlay_x", 10, -5000, 5000);
                cooldownOverlayY = builder
                        .comment("Overlay Y position (pixels from anchor)")
                        .defineInRange("cooldown_overlay_y", 10, -5000, 5000);
                cooldownOverlayAnchorTopLeft = builder
                        .comment("Anchor overlay to top-left (true) or bottom-right (false)")
                        .define("cooldown_overlay_anchor_top_left", true);
            }
        }

        public static final class Particles {
            public ModConfigSpec.BooleanValue abilityActivationParticles;
            public ModConfigSpec.DoubleValue abilityParticleScale;
            public ModConfigSpec.BooleanValue setBonusAmbientParticles;
            public ModConfigSpec.DoubleValue ambientParticleScale;

            Particles() {}

            void build(ModConfigSpec.Builder builder) {
                builder.comment("Particle effects");
                abilityActivationParticles = builder
                        .comment("Show particles when armor ability activates")
                        .define("ability_activation_particles", true);
                abilityParticleScale = builder
                        .comment("Scale multiplier for activation particles")
                        .defineInRange("ability_particle_scale", 1.0, 0.1, 3.0);
                setBonusAmbientParticles = builder
                        .comment("Show ambient particles on full set (client-side, requires server config enable)")
                        .define("set_bonus_ambient_particles", true);
                ambientParticleScale = builder
                        .comment("Scale multiplier for ambient set particles")
                        .defineInRange("ambient_particle_scale", 1.0, 0.1, 3.0);
            }
        }

        public static final class Tooltips {
            public ModConfigSpec.BooleanValue showAdvancedStats;
            public ModConfigSpec.BooleanValue showAbilityInfo;
            public ModConfigSpec.BooleanValue showSetBonusInfo;

            Tooltips() {}

            void build(ModConfigSpec.Builder builder) {
                builder.comment("Tooltip display options (hold Shift for advanced)");
                showAdvancedStats = builder
                        .comment("Show detailed attribute breakdown on Shift")
                        .define("show_advanced_stats", true);
                showAbilityInfo = builder
                        .comment("Show ability cooldown/mana cost in tooltip")
                        .define("show_ability_info", true);
                showSetBonusInfo = builder
                        .comment("Show set bonus description in tooltip")
                        .define("show_set_bonus_info", true);
            }
        }
    }

    private Config() {}
}