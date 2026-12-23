/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01326_Ac;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01593_Fe;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03890_afL;
import net.badlion.a.C03891_afM;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05295_gm;
import net.badlion.a.C05721_oo;
import net.badlion.a.C05722_op;
import net.badlion.a.C05723_oq;
import net.badlion.a.C05725_os;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05720_on
extends C06223_yM {
    public C05720_on(C03890_afL c03890_afL) {
        this.g(C05725_os.class);
        this.aM(true);
        C06309_zt c06309_zt = (C06309_zt)((C06309_zt)new C06309_zt().bT("quickplay-anchor")).d(new C06310_zu[]{new C01326_Ac(C01883_LC.b("Quickplay", new Object[0])).BV(), ((C06309_zt)new C06309_zt().bT("quickplay-game-title")).d(new C06310_zu[]{new C01328_Ae(c03890_afL.aya()).bT("quickplay-game-title-icon"), new C01331_Ah(c03890_afL.getName()).bT("quickplay-game-title-text")}), ((C06309_zt)new C06309_zt().bT("quickplay-game-buttons")).l(this.a(c03890_afL))});
        this.p(c06309_zt);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    private Collection<C06310_zu<?>> a(C03890_afL c03890_afL) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, C03891_afM> entry : c03890_afL.axZ().entrySet()) {
            C05295_gm c05295_gm = entry.getValue().ayf();
            C01348_Ay c01348_Ay = (C01348_Ay)new C01300_AC("quickplay-game-buttons-reset", C05272_gP.vL).bj(!c05295_gm.mn());
            c01348_Ay.f(new C05721_oo(this, c05295_gm, c01348_Ay));
            arrayList.add((C06310_zu<?>)((C06309_zt)new C06309_zt().bT("quickplay-game-buttons-anchor")).d(new C06310_zu[]{((C01312_AO)new C01312_AO(entry.getKey()).bT("quickplay-game-buttons-btn")).f(new C05722_op(this, entry)), ((C01593_Fe)new C01593_Fe(c05295_gm, C01883_LC.b("QuickPlay", new Object[0])).bT("quickplay-game-buttons-keybind")).C(new C05723_oq(this, c01348_Ay)), c01348_Ay}));
        }
        return arrayList;
    }
}

