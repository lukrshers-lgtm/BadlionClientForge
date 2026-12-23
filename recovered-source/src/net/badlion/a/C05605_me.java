/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01299_AB;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06310_zu;

public class C05605_me
extends C06223_yM {
    public C05605_me() {
        Object t = ((C01328_Ae)new C01328_Ae(C05272_gP.zi).bT("premium-popup-main")).d(new C06310_zu[]{new C01299_AB("premium-popup").f(this::close), new C01312_AO("premium-popup", C01883_LC.b("Upgrade now!", new Object[0]))});
        this.p((C06310_zu<?>)t);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }
}

