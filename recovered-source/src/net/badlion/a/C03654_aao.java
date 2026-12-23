/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01322_AY;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01346_Aw;
import net.badlion.a.C01518_EI;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03080_aHg;
import net.badlion.a.C03651_aal;
import net.badlion.a.C03655_aap;
import net.badlion.a.C03656_aaq;
import net.badlion.a.C03785_adM;
import net.badlion.a.C03837_aeL;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C03654_aao
implements C03785_adM<C03080_aHg, Float, List<C06310_zu<?>>> {
    final /* synthetic */ C03651_aal aSY;

    C03654_aao(C03651_aal c03651_aal) {
        this.aSY = c03651_aal;
    }

    public List<C06310_zu<?>> a(C03080_aHg c03080_aHg, Float f) {
        if (!(c03080_aHg instanceof C03837_aeL)) {
            return new ArrayList();
        }
        C03837_aeL c03837_aeL = (C03837_aeL)c03080_aHg;
        ArrayList arrayList = new ArrayList();
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        c06310_zuArray[0] = new C01331_Ah(C01883_LC.b("Item", new Object[0])).bT("mod-list-options-option-sub-option-label");
        Object t = ((C01518_EI)((C01518_EI)((C01518_EI)new C01518_EI().bT("mod-list-options-option-sub-option-input-container")).f("mod-list-options-option-sub-option-input-container-text")).z(new C03655_aap(this, c03837_aeL))).ck(c03837_aeL.apw());
        c06310_zuArray[1] = t;
        arrayList.add((C06310_zu<?>)((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f.floatValue() - 20.0f, 30.0f, f.floatValue() - 20.0f, 300.0f)).d(c06310_zuArray));
        arrayList.add((C06310_zu<?>)((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f.floatValue() - 20.0f, 30.0f, f.floatValue() - 20.0f, 300.0f)).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Item Glint Color", new Object[0])).bT("mod-list-options-option-sub-option-label"), new C01346_Aw(new MutableBoolean(c03837_aeL.avT().isEnabled()), mutableBoolean -> c03837_aeL.avT().setEnabled(mutableBoolean.booleanValue())).bT("mod-list-options-option-sub-option-color-toggle-switch"), new C01322_AY(c03837_aeL.avT(), false, false, false).bT("mod-list-options-option-sub-option-color-picker")}));
        arrayList.add((C06310_zu<?>)new C01312_AO("mod-list-options-option-sub-option-button", C01883_LC.b("Use held item", new Object[0])).f(new C03656_aaq(this, c03837_aeL, (C01518_EI)t)));
        return arrayList;
    }

    @Override
    public /* synthetic */ Object apply(Object object, Object object2) {
        return this.a((C03080_aHg)object, (Float)object2);
    }
}

