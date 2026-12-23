/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01322_AY;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01341_Ar;
import net.badlion.a.C01346_Aw;
import net.badlion.a.C01518_EI;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03080_aHg;
import net.badlion.a.C03785_adM;
import net.badlion.a.C04681_auH;
import net.badlion.a.C04686_auM;
import net.badlion.a.C04687_auN;
import net.badlion.a.C04688_auO;
import net.badlion.a.C04689_auP;
import net.badlion.a.C04690_auQ;
import net.badlion.a.C04691_auR;
import net.badlion.a.C04696_auW;
import net.badlion.a.C05125_db;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

class C04685_auL
implements C03785_adM<C03080_aHg, Float, List<C06310_zu<?>>> {
    final /* synthetic */ C04681_auH cif;

    C04685_auL(C04681_auH c04681_auH) {
        this.cif = c04681_auH;
    }

    public List<C06310_zu<?>> a(C03080_aHg c03080_aHg, Float f) {
        if (!(c03080_aHg instanceof C04696_auW)) {
            return new ArrayList();
        }
        C04696_auW c04696_auW = (C04696_auW)c03080_aHg;
        ArrayList arrayList = new ArrayList();
        arrayList.add((C06310_zu<?>)((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f.floatValue() - 20.0f, 30.0f, f.floatValue() - 20.0f, 300.0f)).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Item", new Object[0])).bT("mod-list-options-option-sub-option-label"), ((C01518_EI)((C01518_EI)((C01518_EI)new C01518_EI().bT("mod-list-options-option-sub-option-input-container")).f("mod-list-options-option-sub-option-input-container-text")).z(new C04686_auM(this, c04696_auW))).ck(c04696_auW.aaG())}));
        Object t = ((C01518_EI)((C01518_EI)((C01518_EI)new C01518_EI().bT("mod-list-options-option-sub-option-input-container")).f("mod-list-options-option-sub-option-input-container-text")).z(new C04687_auN(this, c04696_auW))).ck(String.valueOf(c04696_auW.biL()));
        if (!C05125_db.getInstance().fr().is1_12AndUp()) {
            arrayList.add((C06310_zu<?>)((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f.floatValue() - 20.0f, 30.0f, f.floatValue() - 20.0f, 300.0f)).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Meta Value", new Object[0])).bT("mod-list-options-option-sub-option-label"), t}));
        }
        arrayList.add((C06310_zu<?>)new C01312_AO("mod-list-options-option-sub-option-button", C01883_LC.b("Use held item", new Object[0])).f(new C04688_auO(this, c04696_auW, (C01518_EI)t)));
        arrayList.add((C06310_zu<?>)((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f.floatValue() - 20.0f, 30.0f, f.floatValue() - 20.0f, 300.0f)).d(new C06310_zu[]{new C01346_Aw(c04696_auW.biN()).bT("mod-list-options-option-sub-option-toggle-switch"), new C01331_Ah(C01883_LC.b("Hide When No Items", new Object[0])).bT("mod-list-options-option-sub-option-label")}));
        arrayList.add((C06310_zu<?>)((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f.floatValue() - 20.0f, 30.0f, f.floatValue() - 20.0f, 300.0f)).d(new C06310_zu[]{new C01346_Aw(c04696_auW.biM(), mutableBoolean -> this.cif.refreshSettingsPage()).bT("mod-list-options-option-sub-option-toggle-switch"), new C01331_Ah(C01883_LC.b("Override Graphics Settings", new Object[0])).bT("mod-list-options-option-sub-option-label")}));
        if (c04696_auW.biM().getValue().booleanValue()) {
            arrayList.add((C06310_zu<?>)((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f.floatValue() - 20.0f, 30.0f, f.floatValue() - 20.0f, 300.0f)).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Background Color", new Object[0])).bT("mod-list-options-option-sub-option-label"), new C01341_Ar(new C04689_auP(this, c04696_auW), c04696_auW.getGraphicModeSettings().jg().isEnabled()).bT("mod-list-options-option-sub-option-color-checkbox"), new C01322_AY(c04696_auW.getGraphicModeSettings().jg(), true, true, true).bT("mod-list-options-option-sub-option-color-picker")}));
            arrayList.add((C06310_zu<?>)((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f.floatValue() - 20.0f, 30.0f, f.floatValue() - 20.0f, 300.0f)).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Text Color", new Object[0])).bT("mod-list-options-option-sub-option-label"), (C06310_zu)((C01322_AY)new C01322_AY(c04696_auW.getGraphicModeSettings().ji(), true, true, false).bT("mod-list-options-option-sub-option-color-picker")).ob()}));
            arrayList.add((C06310_zu<?>)((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f.floatValue() - 20.0f, 30.0f, f.floatValue() - 20.0f, 300.0f)).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Text Shadow", new Object[0])).bT("mod-list-options-option-sub-option-label"), new C01346_Aw(c04696_auW.getGraphicModeSettings().jp(), new C04690_auQ(this)).bT("mod-list-options-option-sub-option-toggle")}));
            arrayList.add((C06310_zu<?>)((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f.floatValue() - 20.0f, 30.0f, f.floatValue() - 20.0f, 300.0f)).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Rounded Corners", new Object[0])).bT("mod-list-options-option-sub-option-label"), new C01346_Aw(c04696_auW.getGraphicModeSettings().jo()).bT("mod-list-options-option-sub-option-toggle")}));
            arrayList.add((C06310_zu<?>)((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f.floatValue() - 20.0f, 30.0f, f.floatValue() - 20.0f, 300.0f)).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Badlion Font", new Object[0])).bT("mod-list-options-option-sub-option-label"), new C01346_Aw(c04696_auW.getGraphicModeSettings().iG()).bT("mod-list-options-option-sub-option-toggle")}));
            arrayList.add((C06310_zu<?>)((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f.floatValue() - 20.0f, 30.0f, f.floatValue() - 20.0f, 300.0f)).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Vanilla Font", new Object[0])).bT("mod-list-options-option-sub-option-label"), new C01346_Aw(c04696_auW.getGraphicModeSettings().jn(), new C04691_auR(this)).bT("mod-list-options-option-sub-option-toggle")}));
        }
        return arrayList;
    }

    @Override
    public /* synthetic */ Object apply(Object object, Object object2) {
        return this.a((C03080_aHg)object, (Float)object2);
    }
}

