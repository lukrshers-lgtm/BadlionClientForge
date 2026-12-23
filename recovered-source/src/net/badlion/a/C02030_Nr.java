/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02744_aBO;
import net.badlion.a.C05125_db;

@C02744_aBO
public class C02030_Nr {
    private final String gameType;
    private final String mcVersion;

    public C02030_Nr(String string) {
        this.gameType = string;
        this.mcVersion = C05125_db.getInstance().fr().toFormattedString();
    }
}

