/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01346_Aw;
import net.badlion.a.C01508_Dz;
import net.badlion.a.C01518_EI;
import net.badlion.a.C01524_EO;
import net.badlion.a.C01770_Iw;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03080_aHg;
import net.badlion.a.C03785_adM;
import net.badlion.a.C04754_avb;
import net.badlion.a.C04758_avf;
import net.badlion.a.C04759_avg;
import net.badlion.a.C04760_avh;
import net.badlion.a.C04768_avp;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C04757_ave
implements C03785_adM<C03080_aHg, Float, List<C06310_zu<?>>> {
    final /* synthetic */ C04754_avb ciw;

    C04757_ave(C04754_avb c04754_avb) {
        this.ciw = c04754_avb;
    }

    public List<C06310_zu<?>> a(C03080_aHg c03080_aHg, Float f) {
        if (!(c03080_aHg instanceof C04768_avp)) {
            return new ArrayList();
        }
        C04768_avp c04768_avp = (C04768_avp)c03080_aHg;
        ArrayList arrayList = new ArrayList();
        DecimalFormat decimalFormat = new DecimalFormat("0.0");
        C01331_Ah c01331_Ah = (C01331_Ah)new C01331_Ah(decimalFormat.format(c04768_avp.localKeyGraphicModeSettings.js().getValue())).bT("mod-option-slider-value");
        arrayList.add((C06310_zu<?>)((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f.floatValue() - 20.0f, 30.0f, f.floatValue() - 20.0f, 300.0f)).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Display Character", new Object[0])).bT("mod-list-options-option-sub-option-label"), ((C01518_EI)((C01518_EI)((C01518_EI)new C01518_EI().bT("mod-list-options-option-sub-option-input-container")).f("mod-list-options-option-sub-option-input-container-text")).c(C01524_EO.aff)).z(new C04758_avf(this, c04768_avp))}));
        if (c04768_avp.bjn() != C04768_avp.N06064_a.SPACEBAR) {
            arrayList.add((C06310_zu<?>)((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f.floatValue() - 20.0f, 30.0f, f.floatValue() - 20.0f, 300.0f)).d(new C06310_zu[]{new C01346_Aw(c04768_avp.bjp()).bT("mod-list-options-option-sub-option-toggle-switch"), new C01331_Ah(C01883_LC.b("Override Text Size", new Object[0])).bT("mod-list-options-option-sub-option-label")}));
            arrayList.add((C06310_zu<?>)((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f.floatValue() - 20.0f, 30.0f, f.floatValue() - 20.0f, 300.0f)).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Text Size", new Object[0])).bT("mod-list-options-option-sub-option-label"), c01331_Ah, ((C01770_Iw)((C01770_Iw)((C01770_Iw)new C01770_Iw(new C04759_avg(this, c04768_avp, c01331_Ah, decimalFormat)).bT("mod-option-slider")).D(0.2f, 1.3f)).aM(0.1f)).aN(c04768_avp.localKeyGraphicModeSettings.js().getValue().floatValue())}));
        }
        if (c04768_avp.bjn() != C04768_avp.N06064_a.SPACEBAR) {
            arrayList.add((C06310_zu<?>)((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f.floatValue() - 20.0f, 30.0f, f.floatValue() - 20.0f, 300.0f)).d(new C06310_zu[]{new C01346_Aw(new MutableBoolean(c04768_avp.localKeyGraphicModeSettings.jj().isEnabled()), mutableBoolean -> c04768_avp.localKeyGraphicModeSettings.jj().setEnabled(mutableBoolean.booleanValue())).bT("mod-list-options-option-sub-option-toggle-switch"), new C01331_Ah(C01883_LC.b("Show Brackets", new Object[0])).bT("mod-list-options-option-sub-option-label")}));
        }
        if (c04768_avp.bjn() == C04768_avp.N06064_a.MOUSE) {
            arrayList.add((C06310_zu<?>)((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f.floatValue() - 20.0f, 30.0f, f.floatValue() - 20.0f, 300.0f)).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("CPS Mode", new Object[0])).bT("mod-list-options-option-sub-option-label"), new C01508_Dz<C04754_avb.N06048_a>(c04768_avp.bjo(), C04754_avb.N06048_a.values(), new C04760_avh(this, c04768_avp)).bT("mod-list-options-option-sub-option-dropdown")}));
            arrayList.add((C06310_zu<?>)((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f.floatValue() - 20.0f, 30.0f, f.floatValue() - 20.0f, 300.0f)).d(new C06310_zu[]{new C01346_Aw(c04768_avp.bgc()).bT("mod-list-options-option-sub-option-toggle-switch"), new C01331_Ah(C01883_LC.b("Show Decimal", new Object[0])).bT("mod-list-options-option-sub-option-label")}));
            arrayList.add((C06310_zu<?>)((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f.floatValue() - 20.0f, 30.0f, f.floatValue() - 20.0f, 300.0f)).d(new C06310_zu[]{new C01346_Aw(c04768_avp.bjq()).bT("mod-list-options-option-sub-option-toggle-switch"), new C01331_Ah(C01883_LC.b("Ignore Cancelled Clicks", new Object[0])).bT("mod-list-options-option-sub-option-label")}));
        }
        return arrayList;
    }

    @Override
    public /* synthetic */ Object apply(Object object, Object object2) {
        return this.a((C03080_aHg)object, (Float)object2);
    }
}

