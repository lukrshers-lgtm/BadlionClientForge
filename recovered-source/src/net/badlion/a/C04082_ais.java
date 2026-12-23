/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import net.badlion.a.C02749_aBT;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public enum C04082_ais {
    v1_7(8),
    v1_8(1),
    v1_12(6),
    v1_14(14),
    v1_14_2(14),
    v1_14_3(14),
    v1_14_4(14),
    v1_15(14),
    v1_15_1(14),
    v1_15_2(14),
    v1_16(14),
    v1_16_1(14),
    v1_16_2(14),
    v1_16_3(14),
    v1_16_4(14),
    v1_16_5(14),
    v1_17(14),
    v1_17_1(14),
    v1_18(14),
    v1_18_1(14),
    v1_18_2(14),
    v1_19(14),
    v1_19_1(14),
    v1_19_2(14),
    v1_19_3(14),
    v1_19_4(14),
    v1_20(14),
    v1_20_1(14),
    v1_20_2(14),
    v1_20_3(14),
    v1_20_4(14),
    v1_20_5(14),
    v1_20_6(14),
    v1_21(14),
    v1_21_1(14),
    v1_21_2(14),
    v1_21_3(14),
    v1_21_4(14),
    v1_21_5(14),
    v1_21_5_CRAFT_MINE(14),
    v1_21_6(14),
    v1_21_7(14),
    v1_21_8(14),
    v1_21_9(14),
    v1_21_10(14);

    private static final Logger LOGGER;
    private final int fileFormatVersion;

    private C04082_ais(int n2) {
        this.fileFormatVersion = n2;
    }

    public int getFileFormatVersion() {
        return this.fileFormatVersion;
    }

    public static C04082_ais currentVersion() {
        C02749_aBT c02749_aBT = C05125_db.getInstance().fr();
        try {
            return C04082_ais.valueOf(c02749_aBT.name());
        }
        catch (IllegalArgumentException illegalArgumentException) {
            LOGGER.error("Missing ReplayMod enum for " + (Object)((Object)c02749_aBT));
            return C04082_ais.values()[C04082_ais.values().length - 1];
        }
    }

    static {
        LOGGER = LogManager.getLogger(C04082_ais.class);
    }
}

