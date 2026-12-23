/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Locale;
import net.badlion.a.C05125_db;

public enum C03843_aeR {
    ATTACK("sword.png"),
    DEFEND("shield.png"),
    LOOT("chest.png"),
    DANGER("hazard.png"),
    LOCATION("location.png");

    private final String fileName;
    private String textureKey;

    private C03843_aeR(String string2) {
        this.fileName = string2;
    }

    public String getTextureKey() {
        if (this.textureKey == null) {
            this.textureKey = C05125_db.jl.ad("mod-marker-" + this.name().toLowerCase(Locale.ROOT), "blc/textures/mod/marker/" + this.fileName);
        }
        return this.textureKey;
    }
}

