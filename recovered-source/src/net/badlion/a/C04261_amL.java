/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01343_At;
import net.badlion.a.C04083_ait;
import net.badlion.a.C05125_db;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C04261_amL
extends C06223_yM {
    private final Map<String, C01312_AO<?>> byT = new HashMap();
    private final C06309_zt byU;

    public C04261_amL() {
        this.bQ("skyblock-container-buttons");
        this.byU = (C06309_zt)new C06309_zt().bT("sba-sign-autofill-container");
        this.p(this.byU);
        this.init();
        this.aG(false);
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    public void d(String string, C01343_At.N02094_a n02094_a) {
        if (!C04083_ait.bib.C(C04261_amL.class)) {
            return;
        }
        if (this.byT.containsKey(string)) {
            return;
        }
        C01312_AO c01312_AO = (C01312_AO)((C01312_AO)new C01312_AO(string).f(n02094_a)).bT("sba-sign-autofill-button");
        this.byT.put(string, c01312_AO);
        this.aOt();
    }

    private void aOt() {
        for (C06310_zu<?> c01312_AO : this.byU.getChildren()) {
            c01312_AO.rE();
        }
        this.byU.getChildren().clear();
        for (C01312_AO c01312_AO : this.byT.values()) {
            this.byU.y(c01312_AO);
            c01312_AO.k(this);
        }
        this.byU.bm(true);
    }
}

