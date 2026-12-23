/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.clientcommon.mods.render;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01322_AY;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01346_Aw;
import net.badlion.a.C01518_EI;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03080_aHg;
import net.badlion.a.C03785_adM;
import net.badlion.a.C04830_awy;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.mods.render.C06720_bs;
import net.badlion.clientcommon.mods.render.C06725_bx;
import net.badlion.clientcommon.mods.render.C06726_by;
import net.badlion.clientcommon.mods.render.C06727_bz;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C06724_bw
implements C03785_adM<C03080_aHg, Float, List<C06310_zu<?>>> {
    final /* synthetic */ C06720_bs ccA;

    C06724_bw(C06720_bs c06720_bs) {
        this.ccA = c06720_bs;
    }

    public List<C06310_zu<?>> a(C03080_aHg c03080_aHg, Float f) {
        if (!(c03080_aHg instanceof C04830_awy)) {
            return new ArrayList();
        }
        C04830_awy c04830_awy = (C04830_awy)c03080_aHg;
        ArrayList arrayList = new ArrayList();
        arrayList.add((C06310_zu<?>)((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f.floatValue() - 20.0f, 30.0f, f.floatValue() - 20.0f, 300.0f)).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Potion Display Name", new Object[0])).bT("mod-list-options-option-sub-option-label"), ((C01518_EI)((C01518_EI)((C01518_EI)new C01518_EI().bT("mod-list-options-option-sub-option-input-container")).f("mod-list-options-option-sub-option-input-container-text")).ck(c04830_awy.bkF())).z(new C06725_bx(this, c04830_awy))}));
        Object t = ((C01518_EI)((C01518_EI)((C06310_zu)((C01518_EI)new C01518_EI().z(new C06727_bz(this, c04830_awy))).c(new C06726_by(this))).bT("mod-list-options-option-sub-option-input-container")).f("mod-list-options-option-sub-option-input-container-text")).ck(String.valueOf(c04830_awy.getOrder()));
        ((C01518_EI)t).Eg().bf(2);
        arrayList.add((C06310_zu<?>)((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f.floatValue() - 20.0f, 30.0f, f.floatValue() - 20.0f, 300.0f)).d(new C06310_zu[]{(C06310_zu)((C01331_Ah)new C01331_Ah(C01883_LC.b("Potion Order", new Object[0])).bT("mod-list-options-option-sub-option-label")).P(10.0f), new C01300_AC("mod-options", C05272_gP.vD).d(new C06310_zu[]{new C01730_II(C01883_LC.b("Order must be a digit, smallest digits will appear first.", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.LEFT)}), t}));
        arrayList.add((C06310_zu<?>)((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f.floatValue() - 20.0f, 30.0f, f.floatValue() - 20.0f, 300.0f)).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Potion Name Color", new Object[0])).bT("mod-list-options-option-sub-option-label"), new C01346_Aw(new MutableBoolean(c04830_awy.bkH().isEnabled()), mutableBoolean -> c04830_awy.bkH().setEnabled(mutableBoolean.booleanValue())).bT("mod-list-options-option-sub-option-color-toggle-switch"), new C01322_AY(c04830_awy.bkH()).bT("mod-list-options-option-sub-option-color-picker")}));
        arrayList.add((C06310_zu<?>)((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f.floatValue() - 20.0f, 30.0f, f.floatValue() - 20.0f, 300.0f)).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Potion Timer Color", new Object[0])).bT("mod-list-options-option-sub-option-label"), new C01346_Aw(new MutableBoolean(c04830_awy.bkJ().isEnabled()), mutableBoolean -> c04830_awy.bkJ().setEnabled(mutableBoolean.booleanValue())).bT("mod-list-options-option-sub-option-color-toggle-switch"), new C01322_AY(c04830_awy.bkJ()).bT("mod-list-options-option-sub-option-color-picker")}));
        return arrayList;
    }

    @Override
    public /* synthetic */ Object apply(Object object, Object object2) {
        return this.a((C03080_aHg)object, (Float)object2);
    }
}

