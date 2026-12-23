/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.text.WordUtils
 */
package net.badlion.a;

import java.util.Locale;
import net.badlion.a.C02474_WK;
import net.badlion.a.C05125_db;
import org.apache.commons.lang3.text.WordUtils;

public enum C04606_asm {
    WITHER,
    SPIDER,
    UNDEAD,
    DRAGON,
    GOLD,
    DIAMOND,
    ICE,
    CRIMSON;

    private final String niceName = WordUtils.capitalizeFully((String)this.name());
    private final C02474_WK resourceLocation = C05125_db.jd.n("skyblockaddons", "essences/" + this.name().toLowerCase(Locale.US) + ".png");

    public static C04606_asm fromName(String string) {
        for (C04606_asm c04606_asm : C04606_asm.values()) {
            if (!c04606_asm.niceName.equals(string)) continue;
            return c04606_asm;
        }
        return null;
    }

    public C02474_WK getResourceLocation() {
        return this.resourceLocation;
    }
}

