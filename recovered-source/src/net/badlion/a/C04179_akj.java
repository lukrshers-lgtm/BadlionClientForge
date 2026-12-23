/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02489_WZ;
import net.badlion.a.C04180_akk;
import net.badlion.a.C05125_db;

public class C04179_akj {
    public static boolean bqX = false;
    private static final int sH = 16;
    private final float scale;
    private final int x;
    private final int y;
    private final String text;
    private final int bqY;
    private final int size;
    private boolean value;
    private N05325_a bqZ;

    C04179_akj(int n, int n2, int n3, String string, boolean bl) {
        this.x = n;
        this.y = n2;
        this.scale = (float)n3 / 16.0f;
        this.text = string;
        this.bqY = C05125_db.minecraft.UP().cq(string);
        this.size = n3;
        this.value = bl;
    }

    public void RI() {
        int n = Math.round((float)this.x / this.scale);
        int n2 = Math.round((float)this.y / this.scale);
        C05125_db.iW.aet();
        C05125_db.iW.r(this.scale, this.scale, 1.0f);
        C02489_WZ c02489_WZ = this.value ? C02489_WZ.WHITE : C02489_WZ.GRAY;
        C05125_db.minecraft.UP().c((Object)((Object)c02489_WZ) + this.text, n + Math.round((float)this.size * 1.5f / this.scale), n2 + this.size / 2, -1, false);
        C05125_db.iW.adY();
        C05125_db.iW.aea();
        C05125_db.minecraft.UN().q(C04180_akk.ICONS);
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        if (this.value) {
            C05125_db.iY.b(n, n2, 49.0f, 34.0f, 16, 16, 256.0f, 256.0f);
        } else {
            C05125_db.iY.b(n, n2, 33.0f, 34.0f, 16, 16, 256.0f, 256.0f);
        }
        C05125_db.iW.adZ();
        C05125_db.iW.aeu();
    }

    void ad(int n, int n2, int n3) {
        if (n3 == 0 && n > this.x && n < this.x + this.size + this.bqY && n2 > this.y && n2 < this.y + this.size) {
            this.value = !this.value;
            C05125_db.minecraft.UQ().b("gui.button.press", 1.0f, 1.0f);
            if (this.bqZ != null) {
                this.bqZ.fl(this.value);
            }
            bqX = true;
        }
    }

    void setValue(boolean bl) {
        this.value = bl;
    }

    boolean getValue() {
        return this.value;
    }

    void a(N05325_a n05325_a) {
        this.bqZ = n05325_a;
    }

    public static interface N05325_a {
        public void fl(boolean var1);
    }
}

