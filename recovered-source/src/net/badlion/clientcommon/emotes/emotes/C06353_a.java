/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.emotes.emotes;

import net.badlion.a.C02474_WK;
import net.badlion.a.C05125_db;

public class C06353_a {
    public static final C06353_a qr = new C06353_a(C05125_db.jd.dY("blc/textures/slideout/emotes/emote-icon.png"), 53, 85);
    public static Integer qs = 1;
    private final C02474_WK qt;
    private final int width;
    private final int height;
    private String iconKey;
    private boolean loaded = false;

    public C06353_a(C02474_WK c02474_WK, int n, int n2) {
        this.qt = c02474_WK;
        this.width = n;
        this.height = n2;
    }

    public String kr() {
        if (this.iconKey == null) {
            Integer n = qs;
            Integer n2 = qs = Integer.valueOf(qs + 1);
            this.iconKey = "emote_icon_" + n;
        }
        if (!this.loaded) {
            C05125_db.jl.ad(this.iconKey, this.qt.ait());
            this.loaded = true;
        }
        return this.iconKey;
    }

    public String ks() {
        if (this.iconKey == null) {
            Integer n = qs;
            Integer n2 = qs = Integer.valueOf(qs + 1);
            this.iconKey = "emote_icon_" + n;
        }
        return this.iconKey;
    }

    public void render(int n, int n2) {
        if (!this.jH()) {
            return;
        }
        if (this.jI()) {
            C05125_db.iW.aea();
            C05125_db.iY.c(n, n2, 0.0f, 0.0f, this.width, this.height, this.width, this.height);
        }
    }

    public void render(int n, int n2, float f2) {
        if (!this.jH()) {
            return;
        }
        int n3 = (int)((float)this.width * f2);
        int n4 = (int)((float)this.height * f2);
        if (this.jI()) {
            C05125_db.iW.aea();
            C05125_db.iY.c(n - n3 / 2, n2, 0.0f, 0.0f, n3, n4, n3, n4);
        }
    }

    protected boolean jH() {
        return this.qt != null;
    }

    public boolean jI() {
        return C05125_db.jl.lZ(this.kr());
    }
}

