/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01298_AA;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C05125_db;
import net.badlion.a.C05270_gN;

public class C01349_Az
extends C01300_AC<C01349_Az> {
    private final C01730_II SL;
    private boolean Yy = false;
    private String Yz = C01883_LC.b("Double click to confirm", new Object[0]);

    public C01349_Az(String string) {
        this("", string);
    }

    public C01349_Az(String string, String string2) {
        this(string, string2, new String[0]);
    }

    public C01349_Az(C05270_gN c05270_gN) {
        this("", c05270_gN);
    }

    public C01349_Az(String string, C05270_gN c05270_gN) {
        this(string, c05270_gN, new String[0]);
    }

    public C01349_Az(String string, C05270_gN c05270_gN, String ... stringArray) {
        this(string, c05270_gN.nz(), stringArray);
    }

    public C01349_Az(String string, String string2, String ... stringArray) {
        super(string, string2, stringArray);
        this.bT("confirm-button");
        this.CF.bT("confirm-icon");
        this.CF.d(new C01298_AA(this));
        this.SL = ((C01730_II)new C01730_II("", new String[0]).a(C01731_IJ.N02504_a.MOUSE_BOTTOM)).cC(true);
        this.y(this.SL);
    }

    @Override
    public boolean d(int n, int n2, boolean bl) {
        if (C05125_db.minecraft.cG(0) && !this.H(n, n2)) {
            this.bF(false);
        }
        return super.d(n, n2, bl);
    }

    @Override
    public void onClick() {
        if (!this.Yy && !C05125_db.jG.k(C02565_Xw.N03455_a.KEY_LSHIFT)) {
            this.bF(true);
        } else {
            super.onClick();
        }
    }

    private void bF(boolean bl) {
        this.Yy = bl;
        if (bl) {
            this.SL.cA(this.Yz);
            this.SL.Bl();
            this.SL.cD(false);
        } else {
            this.SL.cA("");
            this.SL.cD(true);
        }
    }

    public C01349_Az cd(String string) {
        this.Yz = string;
        return this;
    }

    static /* synthetic */ boolean a(C01349_Az c01349_Az) {
        return c01349_Az.Yy;
    }
}

