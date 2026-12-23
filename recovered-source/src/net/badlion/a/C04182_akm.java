/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C04179_akj;
import net.badlion.a.C04180_akk;
import net.badlion.a.C04183_akn;
import net.badlion.a.C05125_db;

public class C04182_akm {
    public static final int sH = 32;
    private static final int MARGIN = 2;
    public static C04180_akk bre = C04180_akk.FREE;
    public static boolean brf = true;
    private final int x;
    private final int y;
    private final C04179_akj brg;

    public C04182_akm(int n, int n2) {
        this.x = n;
        this.y = n2;
        int n3 = n2 - 2 - 8;
        this.brg = new C04179_akj(n, n3, 8, C01883_LC.b("Block crafting incomplete patterns (recommended)", new Object[0]), brf);
        this.brg.a(new C04183_akn(this));
    }

    public void aIo() {
        brf = true;
    }

    public void RI() {
        C05125_db.iW.adY();
        C05125_db.iW.aea();
        C05125_db.minecraft.UN().q(C04180_akk.ICONS);
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        for (C04180_akk c04180_akk : C04180_akk.values()) {
            int n = this.ft(c04180_akk.getIndex());
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C05125_db.iY.b(this.x, this.y + n, 0.0f, n, 32, 32, 256.0f, 256.0f);
            if (c04180_akk == bre) continue;
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 0.5f);
            C05125_db.iY.b(this.x, this.y + n, 33.0f, 0.0f, 32, 32, 256.0f, 256.0f);
        }
        C05125_db.iW.aeb();
        C05125_db.iW.adZ();
        this.brg.RI();
    }

    public void mouseClicked(int n, int n2, int n3) {
        this.brg.ad(n, n2, n3);
        if (n3 != 0 || n < this.x || n > this.x + 32 || n2 < this.y || n2 > this.y + C04180_akk.values().length * 34) {
            return;
        }
        for (C04180_akk c04180_akk : C04180_akk.values()) {
            int n4 = this.ft(c04180_akk.getIndex());
            if (n2 <= this.y + n4 || n2 >= this.y + n4 + 32 || bre == c04180_akk) continue;
            C05125_db.minecraft.UQ().b("gui.button.press", 1.0f, 1.0f);
            bre = c04180_akk;
        }
        C04179_akj.bqX = true;
    }

    private int ft(int n) {
        return n * 34;
    }
}

