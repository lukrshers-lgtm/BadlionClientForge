/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C05125_db;

public enum C04579_asL {
    GAME_PLAYER("game.player", "entity.player", C02749_aBT.v1_12),
    GAME_PLAYER_DIE("game.player.die", "entity.player.death", C02749_aBT.v1_12),
    GAME_PLAYER_HURT_FALL_SMALL("game.player.hurt.fall.small", "entity.player.small_fall", C02749_aBT.v1_12),
    GAME_PLAYER_HURT_FALL_BIG("game.player.hurt.fall.big", "entity.player.big_fall", C02749_aBT.v1_12),
    GAME_PLAYER_SWIN_SPLASH("game.player.swim.splash", "entity.player.splash", C02749_aBT.v1_12),
    MOB("mob", "entity", C02749_aBT.v1_12),
    ENDERDRAGON("enderdragon", "ender_dragon", C02749_aBT.v1_16),
    ZOMBIE_PIG("zombie_pig", "zombified_piglin", C02749_aBT.v1_16),
    ZOMBIEPIG("zombiepig", "zombified_piglin", C02749_aBT.v1_12),
    ZPIGANGRY("zpigangry", "angry", C02749_aBT.v1_12),
    ZPIGDEATH("zpigdeath", "death", C02749_aBT.v1_12),
    ZPIGHURT("zpighurt", "hurt", C02749_aBT.v1_12),
    HIT("hit", "hurt", C02749_aBT.v1_12),
    HITT("hitt", "hurt", C02749_aBT.v1_12),
    ZPIG("zpig", "ambient", C02749_aBT.v1_12),
    SAY("say", "ambient", C02749_aBT.v1_12),
    IDLE("idle", "ambient", C02749_aBT.v1_12),
    MEOW("meow", "ambient", C02749_aBT.v1_12),
    DIE("die", "death", C02749_aBT.v1_12);

    public static final Map<String, C04579_asL> OLD_MAPPINGS;
    public static final Map<String, C04579_asL> NEW_MAPPINGS;
    protected final String oldMapping;
    protected final String newMapping;
    protected final C02749_aBT mcVersion;

    private C04579_asL(String string2, String string3, C02749_aBT c02749_aBT) {
        this.oldMapping = string2;
        this.newMapping = string3;
        this.mcVersion = c02749_aBT;
    }

    public static String getUniversalNameForSound(String string) {
        String string2 = string;
        C04579_asL c04579_asL = OLD_MAPPINGS.get(string);
        if (c04579_asL != null && C05125_db.getInstance().fr().ordinal() < c04579_asL.mcVersion.ordinal()) {
            string2 = string2.replace(string, c04579_asL.newMapping);
        } else {
            for (String string3 : string.split("\\.")) {
                c04579_asL = OLD_MAPPINGS.get(string3);
                if (c04579_asL == null || C05125_db.getInstance().fr().ordinal() >= c04579_asL.mcVersion.ordinal()) continue;
                string2 = string2.replace(string3, c04579_asL.newMapping);
            }
        }
        return string2;
    }

    static {
        OLD_MAPPINGS = new HashMap<String, C04579_asL>();
        NEW_MAPPINGS = new HashMap<String, C04579_asL>();
        for (C04579_asL c04579_asL : C04579_asL.values()) {
            OLD_MAPPINGS.put(c04579_asL.oldMapping, c04579_asL);
            NEW_MAPPINGS.put(c04579_asL.newMapping, c04579_asL);
        }
    }
}

