/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01348_Ay;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01809_Ji;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02382_UY;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05269_gM;
import net.badlion.a.C06272_zI;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07040_co;

public class C01762_Io
extends C01348_Ay<C01762_Io> {
    private C07040_co<Boolean> akS = null;
    private boolean selected = false;

    public C01762_Io(C02449_Vm c02449_Vm) {
        this.d(new C06310_zu[]{new C06272_zI(c02449_Vm).bT("sba-profile-viewer-item")});
    }

    public C01762_Io(C02449_Vm c02449_Vm, String string) {
        this.d(new C06310_zu[]{new C06272_zI(c02449_Vm).bT("sba-profile-viewer-item" + string)});
    }

    public C01762_Io(C02382_UY c02382_UY) {
        this.c(C01856_Kc.TICK);
        this.d(new C06310_zu[]{new C06272_zI(c02382_UY).bT("sba-profile-viewer-item")});
    }

    public C01762_Io(C02382_UY c02382_UY, String string) {
        this.c(C01856_Kc.TICK);
        this.d(new C06310_zu[]{new C06272_zI(c02382_UY).bT("sba-profile-viewer-item" + string)});
    }

    public C01762_Io(C02444_Vh c02444_Vh) {
        this.c(C01856_Kc.TICK);
        this.d(new C06310_zu[]{new C06272_zI(c02444_Vh).bT("sba-profile-viewer-item")});
    }

    public C01762_Io(C02444_Vh c02444_Vh, String string) {
        this.c(C01856_Kc.TICK);
        this.d(new C06310_zu[]{new C06272_zI(c02444_Vh).bT("sba-profile-viewer-item" + string)});
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        this.Gn();
        C05269_gM<?> c05269_gM = this.nv();
        C02797_aCO c02797_aCO = this.Yl ? c05269_gM.oh() : c05269_gM.getColor();
        C01809_Ji c01809_Ji = c05269_gM.oe();
        if (c01809_Ji != null && c01809_Ji.IA()) {
            C05265_gI.c(this.x, this.y, this.width, this.height, c01809_Ji.IC() ? c01809_Ji.IG() : 0.0f, c01809_Ji.IE() ? c01809_Ji.II() : 0.0f, c01809_Ji.ID() ? c01809_Ji.IH() : 0.0f, c01809_Ji.IF() ? c01809_Ji.IJ() : 0.0f, c02797_aCO);
        } else {
            C05265_gI.a(this.x, this.y, this.width, this.height, c02797_aCO);
        }
        this.a(c05269_gM.op(), c01809_Ji);
    }

    public C01762_Io r(C07040_co<Boolean> c07040_co) {
        this.akS = c07040_co;
        return this;
    }

    private void Gn() {
        boolean bl = this.isSelected();
        if (bl != this.selected) {
            this.selected = bl;
            if (this.selected) {
                this.bT("tab-active");
            } else {
                this.bU("tab-active");
            }
        }
    }

    private boolean isSelected() {
        if (this.akS == null) {
            return false;
        }
        return this.akS.get();
    }
}

