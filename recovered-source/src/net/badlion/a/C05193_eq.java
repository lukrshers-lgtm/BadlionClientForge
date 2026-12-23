/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02474_WK;
import net.badlion.a.C05125_db;

public class C05193_eq {
    public C02474_WK texture;
    public C02474_WK po;
    public boolean pp = false;
    public boolean visible = true;
    public boolean smooth = false;
    public int color = 0xFFFFFF;
    public float alpha = 1.0f;
    public boolean pq;
    public float cH;
    public float cI;

    public void ka() {
        if (this.texture != null) {
            C05125_db.minecraft.UN().q(this.texture);
        }
    }

    public void kb() {
        if (this.po != null) {
            C05125_db.iW.dh(33988);
            C05125_db.minecraft.UN().q(this.po);
        }
    }

    public C05193_eq kc() {
        C05193_eq c05193_eq = new C05193_eq();
        c05193_eq.texture = this.texture;
        c05193_eq.pp = this.pp;
        c05193_eq.smooth = this.smooth;
        c05193_eq.visible = this.visible;
        c05193_eq.color = this.color;
        c05193_eq.alpha = this.alpha;
        return c05193_eq;
    }

    public /* synthetic */ Object clone() {
        return this.kc();
    }
}

