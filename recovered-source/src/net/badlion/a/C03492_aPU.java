/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02501_Wl;
import net.badlion.a.C02509_Wt;
import net.badlion.a.C03489_aPR;
import net.badlion.a.C05125_db;
import net.badlion.a.C05328_hS;
import net.badlion.a.C05348_hm;
import net.badlion.a.C05679_nz;
import net.badlion.a.C06223_yM;

public class C03492_aPU
extends C03489_aPR
implements C02509_Wt {
    private boolean TL = true;
    private Class<? extends C06223_yM> cWe;

    public C03492_aPU() {
    }

    public C03492_aPU(Class<? extends C06223_yM> clazz) {
        this.cWe = clazz;
    }

    public void bJy() {
        if (this.cWe != null) {
            Class<? extends C06223_yM> clazz = this.cWe;
            if (this.cWe.equals(C05348_hm.class) && C05125_db.getInstance().fC().ayw()) {
                clazz = C05328_hS.class;
            }
            C05125_db.getInstance().fI().s(clazz);
        }
    }

    @Override
    protected void keyTyped(char c2, int n) {
        C05679_nz c05679_nz = C05125_db.getInstance().fI().r(C05679_nz.class);
        if (c05679_nz != null && c05679_nz.rr()) {
            return;
        }
        if (n != 1) {
            super.keyTyped(c2, n);
        }
    }

    @Override
    public boolean doesGuiPauseGame() {
        return this.TL;
    }

    @Override
    public void aG(boolean bl) {
        this.TL = bl;
    }

    @Override
    public C02501_Wl afK() {
        return C02501_Wl.BADLION_OVERLAY;
    }

    @Override
    public boolean afV() {
        return false;
    }

    @Override
    public boolean afX() {
        return false;
    }

    @Override
    public String afY() {
        return null;
    }

    public void bJz() {
        if (this.cWe != null) {
            C05125_db.getInstance().fI().o(this.cWe);
        }
    }

    @Override
    public void onGuiClosed() {
        super.onGuiClosed();
        C05125_db.getInstance().fI().zV();
    }
}

