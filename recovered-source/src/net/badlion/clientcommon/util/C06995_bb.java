/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

public enum C06995_bb {
    WATER,
    NIGHT_VISION,
    INVISIBILITY,
    LEAPING,
    FIRE_RESISTANCE,
    SWIFTNESS,
    SLOWNESS,
    WATER_BREATHING,
    HEALING,
    HARMING,
    POISON,
    REGENERATION,
    STRENGTH,
    WEAKNESS;

    private static final int POTION_BIT = 15;

    public static C06995_bb fromDamage(int n) {
        C06995_bb c06995_bb;
        switch (n & 0xF) {
            case 1: {
                c06995_bb = REGENERATION;
                break;
            }
            case 2: {
                c06995_bb = SWIFTNESS;
                break;
            }
            case 3: {
                c06995_bb = FIRE_RESISTANCE;
                break;
            }
            case 4: {
                c06995_bb = POISON;
                break;
            }
            case 5: {
                c06995_bb = HEALING;
                break;
            }
            case 6: {
                c06995_bb = NIGHT_VISION;
                break;
            }
            case 8: {
                c06995_bb = WEAKNESS;
                break;
            }
            case 9: {
                c06995_bb = STRENGTH;
                break;
            }
            case 10: {
                c06995_bb = SLOWNESS;
                break;
            }
            case 11: {
                c06995_bb = LEAPING;
                break;
            }
            case 12: {
                c06995_bb = HARMING;
                break;
            }
            case 13: {
                c06995_bb = WATER_BREATHING;
                break;
            }
            case 14: {
                c06995_bb = INVISIBILITY;
                break;
            }
            default: {
                c06995_bb = WATER;
            }
        }
        return c06995_bb;
    }
}

