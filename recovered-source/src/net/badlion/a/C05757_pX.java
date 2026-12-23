/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05757_pX
extends C06223_yM {
    public C05757_pX(String string) {
        C01325_Ab c01325_Ab = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("poll-thank-you")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("poll-thank-you-texture-anchor")).d(new C06310_zu[]{new C01328_Ae(C05272_gP.wn).bT("poll-thank-you-texture")}), new C01331_Ah(string).bT("poll-thank-you-title"), new C01331_Ah(C01883_LC.b("We will use this to improve the experience on the client.", new Object[0])).bT("poll-thank-you-description"), ((C01312_AO)((C01312_AO)new C01312_AO(C01883_LC.b("Close", new Object[0])).p(100.0f, 30.0f)).nX()).f(this::close)});
        this.p(c01325_Ab);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }
}

