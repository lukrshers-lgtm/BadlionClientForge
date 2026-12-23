/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01341_Ar;
import net.badlion.a.C01699_He;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03935_agD;
import net.badlion.a.C03936_agE;
import net.badlion.a.C03989_ahE;
import net.badlion.a.C03990_ahF;
import net.badlion.a.C03991_ahG;
import net.badlion.a.C04002_ahR;
import net.badlion.a.C04005_ahU;
import net.badlion.a.C05125_db;
import net.badlion.a.C05789_qC;
import net.badlion.a.C05893_sA;
import net.badlion.a.C05969_tX;
import net.badlion.a.C06037_um;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C06036_ul
extends C05969_tX {
    private final C05893_sA OT;
    private C04005_ahU OU = C04005_ahU.QUADRATIC;
    private MutableBoolean OV = new MutableBoolean(true);
    private MutableBoolean OW = new MutableBoolean(false);
    private MutableBoolean OX = new MutableBoolean(false);

    public C06036_ul(C05893_sA c05893_sA) {
        super(C01883_LC.b("Replay Path Smoothing", new Object[0]), C01883_LC.b("Confirm", new Object[0]), C01883_LC.b("Cancel", new Object[0]));
        this.OT = c05893_sA;
        this.setup();
    }

    @Override
    public Collection<C06310_zu<?>> wI() {
        return Lists.newArrayList((Object[])new C06310_zu[]{((C06309_zt)new C06309_zt().bT("replay-edit-popup-entry")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Smooth Position", new Object[0])).bT("replay-edit-popup-entry-text"), new C01341_Ar(this.OV).bT("replay-edit-popup-icon")}), ((C06309_zt)new C06309_zt().bT("replay-edit-popup-entry")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Smooth Angle", new Object[0])).bT("replay-edit-popup-entry-text"), new C01341_Ar(this.OW).bT("replay-edit-popup-icon")}), ((C06309_zt)new C06309_zt().bT("replay-edit-popup-entry")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Smooth Time", new Object[0])).bT("replay-edit-popup-entry-text"), new C01341_Ar(this.OX).bT("replay-edit-popup-icon")})});
    }

    @Override
    public void wK() {
        List<C03989_ahE> list;
        super.wK();
        try {
            list = this.wN();
        }
        catch (N07425_a n07425_a) {
            C05125_db.getInstance().fI().f(new C05789_qC(C01883_LC.b("Could not smooth path!", new Object[0]), n07425_a.getMessage(), C01883_LC.b("Close", new Object[0])));
            return;
        }
        String string = this.OT.wy().FK();
        C03935_agD c03935_agD = C05125_db.getInstance().fC().ayk().gc(string);
        C04002_ahR c04002_ahR = new C04002_ahR().b(c03935_agD).P(list).a(this.OU).eV(this.OV.getValue()).eW(this.OW.getValue()).eX(this.OX.getValue());
        c04002_ahR.aBA();
        c03935_agD.a(c03935_agD.aAp());
        c03935_agD.aAp().aBa();
    }

    private List<C03989_ahE> wN() {
        Object object;
        C03991_ahG c03991_ahG2;
        C01699_He c01699_He = this.OT.wy();
        List<C03991_ahG> list = c01699_He.FF();
        if (list == null || list.size() <= 2) {
            throw new N07425_a(C01883_LC.b("Not enough keyframes selected!", new Object[0]));
        }
        ArrayList<C03989_ahE> arrayList = new ArrayList<C03989_ahE>();
        for (C03991_ahG c03991_ahG2 : list) {
            if (c03991_ahG2 instanceof C03989_ahE && (object = (C03989_ahE)c03991_ahG2).d(C03936_agE.bdW).isPresent()) {
                arrayList.add((C03989_ahE)object);
                continue;
            }
            throw new N07425_a(C01883_LC.b("Only position keyframes can be used!", new Object[0]));
        }
        Collections.sort(arrayList, new C06037_um(this));
        C03989_ahE c03989_ahE = (C03989_ahE)arrayList.get(0);
        c03991_ahG2 = (C03989_ahE)arrayList.get(arrayList.size() - 1);
        object = c01699_He.FK();
        C03935_agD c03935_agD = C05125_db.getInstance().fC().ayk().gc((String)object);
        if (c03935_agD == null) {
            throw new N07425_a(C01883_LC.b("Could not find timeline!", new Object[0]));
        }
        long l = c03989_ahE.getTime();
        long l2 = c03991_ahG2.getTime();
        C03990_ahF c03990_ahF = c03935_agD.aAp();
        for (C03989_ahE c03989_ahE2 : c03990_ahF.aAY()) {
            if (c03989_ahE2.getTime() <= l || c03989_ahE2.getTime() >= l2 || arrayList.contains(c03989_ahE2)) continue;
            throw new N07425_a(C01883_LC.b("Found unselected keyframe between selection!", new Object[0]));
        }
        return arrayList;
    }

    private static class N07425_a
    extends Exception {
        public N07425_a(String string) {
            super(string);
        }
    }
}

