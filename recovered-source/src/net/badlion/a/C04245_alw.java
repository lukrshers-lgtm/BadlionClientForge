/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C04569_asB;

public enum C04245_alw {
    FANCY,
    HIGHRES,
    SECRETS,
    ROOM_NAME,
    SECRETS_AND_NAME,
    HYPIXEL_NEW,
    HYPIXEL_OLD,
    NONE;

    private static final C04245_alw[] knownRoomValues;
    private static final C04245_alw[] unknownRoomValues;

    public static C04245_alw[] knownRoomValues() {
        return knownRoomValues;
    }

    public static C04245_alw[] unknownRoomValues() {
        return unknownRoomValues;
    }

    public String toString() {
        return C04569_asB.kg(this.name());
    }

    static {
        knownRoomValues = new C04245_alw[]{FANCY, SECRETS, ROOM_NAME, SECRETS_AND_NAME, HYPIXEL_NEW, HYPIXEL_OLD, HIGHRES};
        unknownRoomValues = new C04245_alw[]{FANCY, HYPIXEL_NEW, HYPIXEL_OLD, HIGHRES, NONE};
    }
}

