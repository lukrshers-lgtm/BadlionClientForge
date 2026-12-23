/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Joiner
 */
package net.badlion.a;

import com.google.common.base.Joiner;
import java.util.ArrayList;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01414_CK;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02961_aFT;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05470_kB;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C01413_CJ
extends C01348_Ay<C01413_CJ> {
    private final String abq;
    private final C02961_aFT abr;

    public C01413_CJ(C02961_aFT c02961_aFT) {
        Object object2;
        this.abr = c02961_aFT;
        this.abq = "datapack-thumbnail-" + this.abr.getId();
        ArrayList<String> arrayList = new ArrayList<String>();
        for (Object object2 : c02961_aFT.anG()) {
            if (object2 == null) continue;
            arrayList.add(object2.getNiceName());
        }
        C06310_zu[] c06310_zuArray = new C06310_zu[6];
        C01328_Ae c01328_Ae = (C01328_Ae)new C01328_Ae(this.abq).bT("data-pack-preview");
        c06310_zuArray[0] = c01328_Ae;
        c06310_zuArray[1] = new C01331_Ah(c02961_aFT.getName()).bT("data-pack-name");
        c06310_zuArray[2] = new C01331_Ah(C01883_LC.b("Published By {0}", c02961_aFT.amZ())).bT("data-pack-sub");
        c06310_zuArray[3] = new C01331_Ah(C01883_LC.b("Tags: {0}", Joiner.on((String)", ").join(arrayList))).bT("data-pack-sub");
        c06310_zuArray[4] = new C01331_Ah(C01883_LC.b("Versions: {0}", Joiner.on((String)", ").join(c02961_aFT.bxe()))).bT("data-pack-sub");
        c06310_zuArray[5] = ((C06309_zt)new C06309_zt().bT("data-pack-numbers")).d(new C06310_zu[]{((C01328_Ae)((C01328_Ae)new C01328_Ae(C05272_gP.yU).bT("data-pack-number-icon")).bx(true)).a(C01328_Ae.N02077_a.BOTH), new C01331_Ah(String.valueOf(c02961_aFT.bxg())).bT("data-pack-number"), ((C01328_Ae)((C01328_Ae)new C01328_Ae(C05272_gP.yV).bT("data-pack-number-icon data-pack-middle-number-icon")).bx(true)).a(C01328_Ae.N02077_a.BOTH), new C01331_Ah(String.valueOf(c02961_aFT.anO())).bT("data-pack-number data-pack-middle-number"), ((C01328_Ae)((C01328_Ae)new C01328_Ae(C05272_gP.yW).bT("data-pack-number-icon")).bx(true)).a(C01328_Ae.N02077_a.BOTH), new C01331_Ah(String.valueOf(c02961_aFT.bxf())).bT("data-pack-number")});
        ((C01413_CJ)this.bT("data-pack-element")).d(c06310_zuArray);
        object2 = c02961_aFT.Fe().get(0);
        if (object2 != null && !((String)object2).isEmpty()) {
            c01328_Ae.d(new C01414_CK(this, (String)object2, c02961_aFT));
        }
    }

    @Override
    public void onClick() {
        ((C05470_kB)this.Hv).a(this.abr);
    }

    static /* synthetic */ String a(C01413_CJ c01413_CJ) {
        return c01413_CJ.abq;
    }
}

