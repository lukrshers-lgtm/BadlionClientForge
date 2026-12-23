/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.clientcommon.mods.render;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01346_Aw;
import net.badlion.a.C01508_Dz;
import net.badlion.a.C01518_EI;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03080_aHg;
import net.badlion.a.C03785_adM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.mods.render.C06805_g;
import net.badlion.clientcommon.mods.render.C06805_g$N08351_b;
import net.badlion.clientcommon.mods.render.C06828_p;
import net.badlion.clientcommon.mods.render.C06829_q;
import net.badlion.clientcommon.mods.render.C06830_r;
import net.badlion.clientcommon.mods.render.C06831_s;
import net.badlion.clientcommon.mods.render.C06832_t;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C06827_o
implements C03785_adM<C03080_aHg, Float, List<C06310_zu<?>>> {
    final /* synthetic */ C06805_g bZx;

    C06827_o(C06805_g c06805_g) {
        this.bZx = c06805_g;
    }

    public List<C06310_zu<?>> a(C03080_aHg c03080_aHg, Float f) {
        if (!(c03080_aHg instanceof C06805_g$N08351_b)) {
            return new ArrayList();
        }
        C06805_g$N08351_b c06805_g$N08351_b = (C06805_g$N08351_b)c03080_aHg;
        ArrayList arrayList = new ArrayList();
        arrayList.add((C06310_zu<?>)((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f.floatValue() - 20.0f, 30.0f, f.floatValue() - 20.0f, 300.0f)).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Matching Key", new Object[0])).bT("mod-list-options-option-sub-option-label"), ((C01518_EI)((C01518_EI)((C01518_EI)((C01518_EI)new C01518_EI().bT("mod-list-options-option-sub-option-input-container")).f("mod-list-options-option-sub-option-input-container-text")).z(new C06829_q(this, c06805_g$N08351_b))).A(new C06828_p(this, c06805_g$N08351_b))).ck(C06805_g$N08351_b.a(c06805_g$N08351_b))}));
        if (C06805_g$N08351_b.b(c06805_g$N08351_b).isFalse()) {
            arrayList.add((C06310_zu<?>)((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f.floatValue() - 20.0f, 30.0f, f.floatValue() - 20.0f, 300.0f)).d(new C06310_zu[]{new C01346_Aw(new MutableBoolean(!C06805_g$N08351_b.c(c06805_g$N08351_b).booleanValue()), mutableBoolean -> {
                C06805_g$N08351_b.c(c06805_g$N08351_b).setValue(!mutableBoolean.booleanValue());
                this.bZx.refreshSettingsPage();
            }).bT("mod-list-options-option-sub-option-toggle-switch"), new C01331_Ah(C01883_LC.b("Literal Matching (whole message)", new Object[0])).bT("mod-list-options-option-sub-option-label")}));
            arrayList.add((C06310_zu<?>)((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f.floatValue() - 20.0f, 30.0f, f.floatValue() - 20.0f, 300.0f)).d(new C06310_zu[]{new C01346_Aw(C06805_g$N08351_b.d(c06805_g$N08351_b), mutableBoolean -> this.bZx.refreshSettingsPage()).bT("mod-list-options-option-sub-option-toggle-switch"), new C01331_Ah(C01883_LC.b("Case Sensitive", new Object[0])).bT("mod-list-options-option-sub-option-label")}));
        }
        arrayList.add((C06310_zu<?>)((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f.floatValue() - 20.0f, 30.0f, f.floatValue() - 20.0f, 300.0f)).d(new C06310_zu[]{new C01346_Aw(C06805_g$N08351_b.b(c06805_g$N08351_b), mutableBoolean -> this.bZx.refreshSettingsPage()).bT("mod-list-options-option-sub-option-toggle-switch"), new C01331_Ah(C01883_LC.b("Use Regular Expression", new Object[0])).bT("mod-list-options-option-sub-option-label")}));
        arrayList.add((C06310_zu<?>)((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f.floatValue() - 20.0f, 30.0f, f.floatValue() - 20.0f, 300.0f)).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Action", new Object[0])).bT("mod-list-options-option-sub-option-label"), new C01508_Dz<C06805_g.N08350_a>(C06805_g$N08351_b.e(c06805_g$N08351_b), C06805_g.N08350_a.values(), new C06830_r(this, c06805_g$N08351_b), new C06831_s(this)).bT("mod-list-options-option-sub-option-dropdown")}));
        if (C06805_g$N08351_b.e(c06805_g$N08351_b) == C06805_g.N08350_a.SHOW_TITLE || C06805_g$N08351_b.e(c06805_g$N08351_b) == C06805_g.N08350_a.HIDE_AND_SHOW_TITLE) {
            arrayList.add((C06310_zu<?>)((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f.floatValue() - 20.0f, 30.0f, f.floatValue() - 20.0f, 300.0f)).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Text to show (supports color codes)", new Object[0])).bT("mod-list-options-option-sub-option-label"), ((C01518_EI)((C01518_EI)((C01518_EI)new C01518_EI().bT("mod-list-options-option-sub-option-input-container")).f("mod-list-options-option-sub-option-input-container-text")).z(new C06832_t(this, c06805_g$N08351_b))).ck(C06805_g$N08351_b.f(c06805_g$N08351_b))}));
        }
        return arrayList;
    }

    @Override
    public /* synthetic */ Object apply(Object object, Object object2) {
        return this.a((C03080_aHg)object, (Float)object2);
    }
}

