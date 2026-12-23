/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C01312_AO;
import net.badlion.a.C02507_Wr;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C04083_ait;
import net.badlion.a.C05125_db;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C06942_ab;

public class C04263_amN
extends C06223_yM {
    private final Map<String, C01312_AO<?>> byT = new HashMap();
    private final C06309_zt byU;

    public C04263_amN() {
        this.bQ("skyblock-sign-autofill");
        this.byU = (C06309_zt)new C06309_zt().bT("sba-sign-autofill-container");
        this.p(this.byU);
        this.init();
        this.aG(false);
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    public void K(String string, String string2) {
        if (!C04083_ait.bib.C(C04263_amN.class)) {
            return;
        }
        if (this.byT.containsKey(string)) {
            return;
        }
        C01312_AO c01312_AO = (C01312_AO)((C01312_AO)new C01312_AO(string).f(() -> {
            if (C05125_db.minecraft.UT() == null) {
                return;
            }
            C02507_Wr c02507_Wr = C05125_db.minecraft.UT().afR();
            if (c02507_Wr == null) {
                return;
            }
            C02555_Xm[] c02555_XmArray = c02507_Wr.afI();
            c02555_XmArray[0] = C06942_ab.mp(string2);
            c02507_Wr.a(c02555_XmArray);
            c02507_Wr.close();
        })).bT("sba-sign-autofill-button");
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

