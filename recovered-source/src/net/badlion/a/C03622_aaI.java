/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01518_EI;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03080_aHg;
import net.badlion.a.C03614_aaA;
import net.badlion.a.C03623_aaJ;
import net.badlion.a.C03624_aaK;
import net.badlion.a.C03785_adM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

class C03622_aaI
implements C03785_adM<C03080_aHg, Float, List<C06310_zu<?>>> {
    final /* synthetic */ C03614_aaA aTo;

    C03622_aaI(C03614_aaA c03614_aaA) {
        this.aTo = c03614_aaA;
    }

    public List<C06310_zu<?>> a(C03080_aHg c03080_aHg, Float f) {
        if (!(c03080_aHg instanceof C03614_aaA.N04672_a)) {
            return new ArrayList();
        }
        C03614_aaA.N04672_a n04672_a = (C03614_aaA.N04672_a)c03080_aHg;
        ArrayList arrayList = new ArrayList();
        arrayList.add((C06310_zu<?>)((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f.floatValue() - 20.0f, 30.0f, f.floatValue() - 20.0f, 300.0f)).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Message", new Object[0])).bT("mod-list-options-option-sub-option-label"), ((C01518_EI)((C01518_EI)((C01518_EI)((C01518_EI)((C01518_EI)new C01518_EI().bT("mod-list-options-option-sub-option-input-container")).f("mod-list-options-option-sub-option-input-container-text")).z(new C03624_aaK(this, n04672_a))).A(new C03623_aaJ(this))).ck(n04672_a.getMessage())).bk(32)}));
        return arrayList;
    }

    @Override
    public /* synthetic */ Object apply(Object object, Object object2) {
        return this.a((C03080_aHg)object, (Float)object2);
    }
}

