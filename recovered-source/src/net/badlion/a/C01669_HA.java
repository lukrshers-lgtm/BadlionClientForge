/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01325_Ab;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05269_gM;
import net.badlion.a.C06018_uT;

public class C01669_HA
extends C01325_Ab<C01669_HA> {
    protected final C06018_uT aju;
    protected boolean Hx = false;
    protected boolean selected = false;

    public C01669_HA(C06018_uT c06018_uT) {
        this.aju = c06018_uT;
        this.a(C01856_Kc.RENDER, C01856_Kc.MOUSE_HOVER, C01856_Kc.MOUSE_CLICK);
        this.bT("resource-pack-element-hover");
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        boolean bl = super.m(n, n2, n3);
        if (!bl && !this.selected && this.H(n, n2)) {
            this.selected = true;
            bl = true;
            this.aju.l(this);
        }
        return bl;
    }

    @Override
    public boolean d(int n, int n2, boolean bl) {
        if (bl) {
            this.Hx = false;
            return false;
        }
        this.Hx = this.H(n, n2);
        return this.Hx;
    }

    @Override
    protected C02797_aCO d(C05269_gM<?> c05269_gM) {
        if (C05125_db.eX() && this.FR()) {
            return c05269_gM.oh();
        }
        return super.d(c05269_gM);
    }

    public boolean FR() {
        return this.Hx;
    }

    public void FS() {
        this.selected = false;
    }

    public void focus() {
        this.selected = true;
    }
}

