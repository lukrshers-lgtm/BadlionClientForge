/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01299_AB;
import net.badlion.a.C01306_AI;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01334_Ak;
import net.badlion.a.C01427_CX;
import net.badlion.a.C01518_EI;
import net.badlion.a.C01521_EL;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05759_pZ;
import net.badlion.a.C05794_qH;
import net.badlion.a.C05813_qa;
import net.badlion.a.C05815_qc;
import net.badlion.a.C05817_qe;
import net.badlion.a.C05818_qf;
import net.badlion.a.C05819_qg;
import net.badlion.a.C06305_zp;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05758_pY
extends C05794_qH {
    private final C01334_Ak KV;
    private final C01325_Ab<?> KW;
    private final C01306_AI<?> KX;
    private final C01312_AO<?> KY;
    private boolean KZ = false;
    private boolean success = false;
    private C06305_zp Bf;
    private String text;
    private String password;
    private boolean La = false;
    private boolean Lb = false;

    public C05758_pY(C01334_Ak c01334_Ak) {
        this.KV = c01334_Ak;
        C05759_pZ c05759_pZ = new C05759_pZ(this);
        C05813_qa c05813_qa = new C05813_qa(this);
        C05815_qc c05815_qc = new C05815_qc(this);
        C06310_zu[] c06310_zuArray = new C06310_zu[6];
        c06310_zuArray[0] = ((C01325_Ab)new C01325_Ab().bT("popup-menu-header")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Login to Minecraft", new Object[0])).bT("popup-menu-header-title"), new C01299_AB("popup-menu").f(c05759_pZ)});
        this.KX = (C01306_AI)((C01306_AI)new C01306_AI("popup-microsoft-button", C05272_gP.vR, C01883_LC.b("Login with Microsoft Account", new Object[0])).bT("popup-full-width-button popup-confirm")).f(c05815_qc);
        c06310_zuArray[1] = this.KX;
        c06310_zuArray[2] = ((C06309_zt)new C06309_zt().bT("popup-divider-anchor")).d(new C06310_zu[]{new C01427_CX().bT("popup-or-divider"), new C01331_Ah(C01883_LC.b("OR", new Object[0])).bT("popup-or-text"), new C01427_CX().bT("popup-or-divider")});
        c06310_zuArray[3] = ((C06309_zt)((C06309_zt)new C06309_zt().bT("popup-menu-anchor")).bT("popup-account-anchor")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Email", new Object[0])).bT("popup-menu-vertical-label"), ((C01518_EI)new C01518_EI(new C05817_qe(this)).bT("popup-menu-input-field")).bT("popup-account-input-field")});
        c06310_zuArray[4] = ((C06309_zt)((C06309_zt)new C06309_zt().bT("popup-menu-anchor")).bT("popup-account-anchor")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Password", new Object[0])).bT("popup-menu-vertical-label"), ((C01521_EL)new C01521_EL(new C05818_qf(this)).bT("popup-menu-input-field")).bT("popup-account-input-field")});
        C06310_zu[] c06310_zuArray2 = new C06310_zu[1];
        this.KY = (C01312_AO)((C01312_AO)new C01312_AO(C01883_LC.b("Login with Mojang Account", new Object[0])).f(c05813_qa)).bT("popup-full-width-button popup-confirm");
        c06310_zuArray2[0] = this.KY;
        c06310_zuArray[5] = ((C01325_Ab)new C01325_Ab().bT("popup-menu-footer popup-menu-footer-xl")).d(c06310_zuArray2);
        this.KW = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("popup-menu")).d(c06310_zuArray);
        this.p(this.KW);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    @Override
    public void close(boolean bl) {
        super.close(bl);
        if (this.Lb) {
            C05125_db.getInstance().fo().cancelLoginMicrosoftProfile();
        }
        if (!this.success && this.KZ) {
            C05125_db.getInstance().getWrapper().closeLoginPopup(false);
        }
    }

    public void aq(boolean bl) {
        this.KZ = bl;
    }

    public void a(C06305_zp.N07706_a n07706_a, String string, String string2) {
        if (this.Bf == null) {
            this.Bf = new C06305_zp("login-popup", string, n07706_a, string2);
        } else {
            this.Bf.bR(string).a(n07706_a).bS(string2);
        }
        if (!this.KW.getChildren().contains(this.Bf)) {
            this.KW.a(1, this.Bf);
        }
        this.KW.Bl();
    }

    private void vF() {
        this.KX.bT("login-popup-button-disabled");
        this.KY.bT("login-popup-button-disabled");
        this.KX.nx();
        this.KY.nx();
    }

    private void g(String string, String string2) {
        this.La = false;
        this.Lb = false;
        this.KX.bU("login-popup-button-disabled");
        this.KY.bU("login-popup-button-disabled");
        this.KX.nx();
        this.KY.nx();
        if (!C05125_db.minecraft.isMainThread()) {
            C05125_db.minecraft.q(new C05819_qg(this, string, string2));
            return;
        }
        if (string == null) {
            if (this.KV != null) {
                this.KV.b(C05125_db.minecraft.lT());
            }
            if (this.KZ) {
                C05125_db.getInstance().getWrapper().closeLoginPopup(true);
            }
            this.success = true;
            this.close();
        } else {
            this.a(C06305_zp.N07706_a.ERROR, C01883_LC.b("Failed to log in to your account: {0}", string), string2);
        }
    }

    static /* synthetic */ boolean a(C05758_pY c05758_pY) {
        return c05758_pY.La;
    }

    static /* synthetic */ boolean b(C05758_pY c05758_pY) {
        return c05758_pY.Lb;
    }

    static /* synthetic */ boolean a(C05758_pY c05758_pY, boolean bl) {
        c05758_pY.La = bl;
        return c05758_pY.La;
    }

    static /* synthetic */ void c(C05758_pY c05758_pY) {
        c05758_pY.vF();
    }

    static /* synthetic */ String d(C05758_pY c05758_pY) {
        return c05758_pY.text;
    }

    static /* synthetic */ String e(C05758_pY c05758_pY) {
        return c05758_pY.password;
    }

    static /* synthetic */ void a(C05758_pY c05758_pY, String string, String string2) {
        c05758_pY.g(string, string2);
    }

    static /* synthetic */ boolean b(C05758_pY c05758_pY, boolean bl) {
        c05758_pY.Lb = bl;
        return c05758_pY.Lb;
    }

    static /* synthetic */ String a(C05758_pY c05758_pY, String string) {
        c05758_pY.text = string;
        return c05758_pY.text;
    }

    static /* synthetic */ String b(C05758_pY c05758_pY, String string) {
        c05758_pY.password = string;
        return c05758_pY.password;
    }
}

