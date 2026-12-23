/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01518_EI;
import net.badlion.a.C01770_Iw;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03080_aHg;
import net.badlion.a.C03670_abD;
import net.badlion.a.C03671_abE;
import net.badlion.a.C03672_abF;
import net.badlion.a.C03710_abr;
import net.badlion.a.C03710_abr$N04802_a;
import net.badlion.a.C03785_adM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

class C03669_abC
implements C03785_adM<C03080_aHg, Float, List<C06310_zu<?>>> {
    final /* synthetic */ C03710_abr aUU;

    C03669_abC(C03710_abr c03710_abr) {
        this.aUU = c03710_abr;
    }

    public List<C06310_zu<?>> a(C03080_aHg c03080_aHg, Float f) {
        if (!(c03080_aHg instanceof C03710_abr$N04802_a)) {
            return new ArrayList();
        }
        C03710_abr$N04802_a c03710_abr$N04802_a = (C03710_abr$N04802_a)c03080_aHg;
        ArrayList arrayList = new ArrayList();
        arrayList.add((C06310_zu<?>)((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f.floatValue() - 20.0f, 30.0f, f.floatValue() - 20.0f, 300.0f)).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Item", new Object[0])).bT("mod-list-options-option-sub-option-label"), ((C01518_EI)((C01518_EI)((C01518_EI)new C01518_EI().bT("mod-list-options-option-sub-option-input-container")).f("mod-list-options-option-sub-option-input-container-text")).z(new C03670_abD(this, c03710_abr$N04802_a))).ck(c03710_abr$N04802_a.apw())}));
        arrayList.add((C06310_zu<?>)new C01312_AO("mod-list-options-option-sub-option-button", C01883_LC.b("Use held item", new Object[0])).f(new C03671_abE(this, c03710_abr$N04802_a)));
        arrayList.add((C06310_zu<?>)((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f.floatValue() - 20.0f, 30.0f, f.floatValue() - 20.0f, 300.0f)).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Scale", new Object[0])).bT("mod-list-options-option-sub-option-label"), ((C01770_Iw)((C01770_Iw)((C01770_Iw)new C01770_Iw(new C03672_abF(this, c03710_abr$N04802_a)).bT("mod-option-slider")).D(1.0f, 5.0f)).aM(0.1f)).aN(c03710_abr$N04802_a.getScale() * 2.0f)}));
        return arrayList;
    }

    @Override
    public /* synthetic */ Object apply(Object object, Object object2) {
        return this.a((C03080_aHg)object, (Float)object2);
    }
}

