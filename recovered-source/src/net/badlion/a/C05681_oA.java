/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01326_Ac;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05682_oB;
import net.badlion.a.C05683_oC;
import net.badlion.a.C05725_os;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05681_oA
extends C06223_yM {
    public C05681_oA() {
        this.g(C05725_os.class);
        this.aM(true);
        C06309_zt c06309_zt = (C06309_zt)((C06309_zt)new C06309_zt().bT("quickplay-anchor")).d(new C06310_zu[]{new C01326_Ac(C01883_LC.b("Quickplay", new Object[0])).BV(), ((C06309_zt)new C06309_zt().bT("quickplay-game-title")).d(new C06310_zu[]{new C01328_Ae(C05272_gP.xr).bT("quickplay-game-title-icon"), new C01331_Ah(C01883_LC.b("Party Mode", new Object[0])).bT("quickplay-game-title-text")}), ((C06309_zt)new C06309_zt().bT("quickplay-game-buttons")).l(this.tt())});
        this.p(c06309_zt);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    private Collection<C06310_zu<?>> tt() {
        ArrayList arrayList = new ArrayList();
        arrayList.add((C06310_zu<?>)((C01312_AO)new C01312_AO(C01883_LC.cW("Configuration")).bT("quickplay-game-party-buttons")).f(new C05682_oB(this)));
        arrayList.add((C06310_zu<?>)((C01312_AO)new C01312_AO(C01883_LC.cW("Launch")).bT("quickplay-game-party-buttons")).f(new C05683_oC(this)));
        return arrayList;
    }
}

