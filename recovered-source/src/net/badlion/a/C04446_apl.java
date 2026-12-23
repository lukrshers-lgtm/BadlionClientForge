/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02480_WQ;
import net.badlion.a.C04443_api;

public enum C04446_apl {
    TITLE,
    SUB_TITLE,
    TEXT,
    PLAYER;


    public static C04446_apl fromLine(String string) {
        String string2 = C02480_WQ.ey(string);
        if (string2.startsWith(" ")) {
            return TEXT;
        }
        if (C04443_api.iB(string2) != null) {
            return PLAYER;
        }
        return SUB_TITLE;
    }
}

