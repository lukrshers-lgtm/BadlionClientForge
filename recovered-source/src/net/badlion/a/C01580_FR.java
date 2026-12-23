/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01300_AC;
import net.badlion.a.C01322_AY;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01518_EI;
import net.badlion.a.C01581_FS;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01883_LC;
import net.badlion.a.C04703_aud;
import net.badlion.a.C04704_aue;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05580_mF;
import net.badlion.a.C05823_qk;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C01580_FR
extends C01325_Ab<C01580_FR> {
    private final C05580_mF agU;
    private final C04704_aue agV;
    private final C04703_aud agW;
    private final C01518_EI<?> Bp;

    public C01580_FR(C05580_mF c05580_mF, C04704_aue c04704_aue, C04703_aud c04703_aud, boolean bl) {
        this.a(new C01856_Kc[]{C01856_Kc.MOUSE_CLICK});
        this.agU = c05580_mF;
        this.agV = c04704_aue;
        this.agW = c04703_aud;
        this.bT("insider-customize-text-menu-mod-text-element-container");
        C06309_zt c06309_zt = (C06309_zt)new C06309_zt().bT("insider-customize-text-menu-mod-text-element-row-1-anchor");
        if (c04703_aud.bhI()) {
            this.Bp = (C01518_EI)new C01518_EI(C01883_LC.b("Click to type", new Object[0]), c04703_aud.getText(), string -> {
                this.agW.setText((String)string);
                this.agU.rS();
            }, null, null).bT("insider-customize-text-menu-mod-text-element-input-field");
            c06309_zt.y(this.Bp);
            this.Bp.Eg().bT("insider-customize-text-menu-mod-text-element-input-field-input");
            ((C01518_EI)this.Bp.ch(true)).bk(120);
        } else {
            this.Bp = null;
            c06309_zt.y((C06310_zu<?>)new C01331_Ah(c04703_aud.bhK().getNiceName()).bT("insider-customize-text-menu-mod-text-element-variable-text"));
        }
        this.y(c06309_zt);
        if (bl) {
            C06309_zt c06309_zt2 = (C06309_zt)new C06309_zt().bT("insider-customize-text-menu-mod-text-element-row-2-anchor");
            c06309_zt2.y((C06310_zu<?>)new C01322_AY(c04703_aud.getModColor()).bT("insider-customize-text-menu-mod-text-element-color-picker"));
            c06309_zt2.y((C06310_zu<?>)((C01300_AC)new C01300_AC(C05272_gP.vk).bT("insider-customize-text-menu-mod-text-element-delete-icon")).f(() -> {
                C05823_qk c05823_qk = new C05823_qk(C01883_LC.b("Delete text section", new Object[0]), C01883_LC.b("Are you sure you want to delete the text section {0}", this.agW.bhI() ? this.agW.getText() : this.agW.bhK().getNiceName()), C01883_LC.b("Delete", new Object[0]), C01883_LC.b("Cancel", new Object[0]), C05823_qk.N07207_a.DELETE, new C01581_FS(this));
                C05125_db.getInstance().fI().a((C06223_yM)c05823_qk, true);
            }));
            this.y(c06309_zt2);
        }
    }

    public C04703_aud EM() {
        return this.agW;
    }

    static /* synthetic */ C04703_aud a(C01580_FR c01580_FR) {
        return c01580_FR.agW;
    }

    static /* synthetic */ C04704_aue b(C01580_FR c01580_FR) {
        return c01580_FR.agV;
    }

    static /* synthetic */ C05580_mF c(C01580_FR c01580_FR) {
        return c01580_FR.agU;
    }
}

