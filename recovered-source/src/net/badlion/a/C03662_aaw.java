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
import net.badlion.a.C03659_aat;
import net.badlion.a.C03659_aat$N04736_a;
import net.badlion.a.C03663_aax;
import net.badlion.a.C03785_adM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

class C03662_aaw
implements C03785_adM<C03080_aHg, Float, List<C06310_zu<?>>> {
    final /* synthetic */ C03659_aat aTg;

    C03662_aaw(C03659_aat c03659_aat) {
        this.aTg = c03659_aat;
    }

    public List<C06310_zu<?>> a(C03080_aHg c03080_aHg, Float f) {
        if (!(c03080_aHg instanceof C03659_aat$N04736_a)) {
            return new ArrayList();
        }
        C03659_aat$N04736_a c03659_aat$N04736_a = (C03659_aat$N04736_a)c03080_aHg;
        ArrayList arrayList = new ArrayList();
        arrayList.add((C06310_zu<?>)((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f.floatValue() - 20.0f, 30.0f, f.floatValue() - 20.0f, 300.0f)).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Name", new Object[0])).bT("mod-list-options-option-sub-option-label"), ((C01518_EI)((C01518_EI)((C01518_EI)new C01518_EI().bT("mod-list-options-option-sub-option-input-container")).f("mod-list-options-option-sub-option-input-container-text")).z(new C03663_aax(this, c03659_aat$N04736_a))).ck(C03659_aat$N04736_a.a(c03659_aat$N04736_a))}));
        return arrayList;
    }

    @Override
    public /* synthetic */ Object apply(Object object, Object object2) {
        return this.a((C03080_aHg)object, (Float)object2);
    }
}

