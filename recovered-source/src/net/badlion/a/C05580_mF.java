/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01324_Aa;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01427_CX;
import net.badlion.a.C01428_CY;
import net.badlion.a.C01483_Da;
import net.badlion.a.C01580_FR;
import net.badlion.a.C01770_Iw;
import net.badlion.a.C01883_LC;
import net.badlion.a.C04703_aud;
import net.badlion.a.C04704_aue;
import net.badlion.a.C04705_auf;
import net.badlion.a.C04706_aug;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05581_mG;
import net.badlion.a.C05582_mH;
import net.badlion.a.C05583_mI;
import net.badlion.a.C05584_mJ;
import net.badlion.a.C05585_mK;
import net.badlion.a.C05586_mL;
import net.badlion.a.C05587_mM;
import net.badlion.a.C05588_mN;
import net.badlion.a.C05590_mP;
import net.badlion.a.C05591_mQ;
import net.badlion.a.C05656_nc;
import net.badlion.a.C05823_qk;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.mods.render.C06681_bF;

public class C05580_mF
extends C06223_yM {
    private final C06681_bF FQ;
    private final C04705_auf customModText;
    private final C01325_Ab<?> FR;
    private final C01325_Ab<?> FS;
    private final C01331_Ah<?> FT;
    private final C01312_AO<?> FU;
    private final C01312_AO<?> FV;
    private final Map<C01428_CY, C04704_aue> FW = new HashMap<C01428_CY, C04704_aue>();

    public C05580_mF(C06681_bF c06681_bF) {
        this.aM(true);
        this.FQ = c06681_bF;
        this.customModText = this.FQ.rT();
        if (this.customModText.bie() == null) {
            this.customModText.bhV();
        }
        this.customModText.a(this.customModText);
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        c06310_zuArray[0] = new C01324_Aa(C01883_LC.b("Customize Text", new Object[0]), new C06310_zu[0]).BU();
        C06310_zu[] c06310_zuArray2 = new C06310_zu[6];
        c06310_zuArray2[0] = ((C06309_zt)new C06309_zt().bT("insider-customize-text-menu-title-container")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Building Blocks:", new Object[0])).bT("insider-customize-text-menu-title")});
        this.FR = (C01325_Ab)new C01325_Ab().bT("insider-customize-text-menu-building-block-container");
        c06310_zuArray2[1] = this.FR;
        C06310_zu[] c06310_zuArray3 = new C06310_zu[3];
        C06310_zu[] c06310_zuArray4 = new C06310_zu[2];
        this.FT = (C01331_Ah)new C01331_Ah(C01883_LC.b("Add or Subtract Background Width: {0}", this.customModText.big())).bT("insider-customize-text-menu-background-width-text");
        c06310_zuArray4[0] = this.FT;
        c06310_zuArray4[1] = ((C01770_Iw)((C01770_Iw)((C01770_Iw)new C01770_Iw(new C05584_mJ(this)).bT("insider-customize-text-menu-background-width-slider")).aN(this.customModText.big())).D(-this.customModText.bij() - 1, 50.0f)).aM(1.0f);
        c06310_zuArray3[0] = ((C06309_zt)new C06309_zt().bT("insider-customize-text-menu-background-width-anchor")).d(c06310_zuArray4);
        this.FU = (C01312_AO)((C01312_AO)new C01312_AO("insider-customize-text-menu-building-blocks-options-button", C01883_LC.b("Add New Line", new Object[0])).bT("insider-customize-text-menu-building-blocks-options-button-first")).f(new C05581_mG(this));
        c06310_zuArray3[1] = this.FU;
        this.FV = (C01312_AO)new C01312_AO("insider-customize-text-menu-building-blocks-options-button", C01883_LC.b("Add New Text Block", new Object[0])).f(new C05583_mI(this));
        c06310_zuArray3[2] = this.FV;
        c06310_zuArray2[2] = ((C06309_zt)new C06309_zt().bT("insider-customize-text-menu-building-block-options-row")).d(c06310_zuArray3);
        c06310_zuArray2[3] = new C01427_CX().bT("insider-customize-text-menu-divider");
        c06310_zuArray2[4] = ((C06309_zt)new C06309_zt().bT("insider-customize-text-menu-title-container")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Available Variables:", new Object[0])).bT("insider-customize-text-menu-title")});
        this.FS = (C01325_Ab)new C01325_Ab().bT("insider-customize-text-menu-variable-container");
        c06310_zuArray2[5] = this.FS;
        c06310_zuArray[1] = ((C06309_zt)new C06309_zt().bT("insider-customize-text-menu-main-container")).d(c06310_zuArray2);
        c06310_zuArray[2] = ((C01325_Ab)new C01325_Ab().bT("insider-customize-text-menu-footer-container")).d(new C06310_zu[]{((C01312_AO)new C01312_AO("insider-customize-text-menu-footer-button", C01883_LC.b("Reset to Default", new Object[0])).bT("insider-customize-text-menu-reset-button")).f(new C05585_mK(this)), new C01312_AO("insider-customize-text-menu-footer-button", C01883_LC.b("Undo Changes", new Object[0])).f(new C05586_mL(this)), ((C01312_AO)new C01312_AO("insider-customize-text-menu-footer-button", C01883_LC.b("Save Changes", new Object[0])).bT("insider-customize-text-menu-save-button")).f(new C05587_mM(this))});
        C01325_Ab c01325_Ab = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("insider-customize-text-menu-container")).d(c06310_zuArray);
        this.c(c01325_Ab);
        this.rP();
        this.rQ();
        this.rS();
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    @Override
    public void close(boolean bl) {
        C06223_yM c06223_yM;
        if (this.customModText.bhZ()) {
            this.customModText.aE(null);
        }
        this.customModText.a(null);
        C05125_db.getInstance().getWrapper().getModProfileManager().aof();
        super.close(false);
        if (bl && (c06223_yM = C05125_db.getInstance().fI().k(C05656_nc.rb())) != null) {
            ((C05656_nc)c06223_yM).d(this.FQ);
        }
    }

    private void rP() {
        this.FW.clear();
        int n = 0;
        for (C04704_aue c04704_aue : this.customModText.bie()) {
            if (n > 0) {
                this.FR.y((C06310_zu<?>)new C01427_CX().bT("insider-customize-text-menu-building-block-divider"));
            }
            C01300_AC c01300_AC = (C01300_AC)((C01300_AC)new C01300_AC(C05272_gP.vk).bT("insider-customize-text-menu-building-block-row-delete-icon")).f(new C05588_mN(this, c04704_aue));
            C01428_CY c01428_CY = ((C01428_CY)new C01428_CY().bT("insider-customize-text-menu-building-block-row-dnd-element")).c(new C05590_mP(this, c04704_aue));
            for (C04703_aud c04703_aud : c04704_aue.getBoxes()) {
                c01428_CY.d(new C01483_Da(new C01580_FR(this, c04704_aue, c04703_aud, true)));
            }
            this.FW.put(c01428_CY, c04704_aue);
            this.FR.y((C06310_zu<?>)((C06309_zt)new C06309_zt().bT("insider-customize-text-menu-building-block-row-container")).d(c01428_CY, c01300_AC));
            ++n;
        }
    }

    private void rQ() {
        C01428_CY c01428_CY = ((C01428_CY)new C05582_mH(this).bT("insider-customize-text-menu-variable-dnd-element")).bR(false).bS(false).c(new C05591_mQ(this));
        for (C04706_aug c04706_aug : C04706_aug.getVariables(this.FQ)) {
            c01428_CY.d(new C01483_Da(new C01580_FR(this, null, new C04703_aud(c04706_aug), false)));
        }
        this.FS.y(c01428_CY);
    }

    public void rR() {
        for (C06310_zu<?> c06310_zu : this.FR.getChildren()) {
            c06310_zu.rE();
        }
        this.FR.getChildren().clear();
        this.rP();
        for (C06310_zu<?> c06310_zu : this.FR.getChildren()) {
            c06310_zu.k(this);
        }
        this.FR.Bl();
    }

    private boolean a(C04704_aue c04704_aue, C01483_Da c01483_Da, C01483_Da c01483_Da2, C01428_CY c01428_CY) {
        if (!(c01483_Da.BP() instanceof C01580_FR) || c01483_Da2 != null && !(c01483_Da2.BP() instanceof C01580_FR)) {
            return false;
        }
        C04704_aue c04704_aue2 = this.FW.get(c01428_CY);
        if (c04704_aue2 == null) {
            return false;
        }
        C04703_aud c04703_aud = ((C01580_FR)c01483_Da.BP()).EM();
        int n = 0;
        if (c01483_Da2 != null) {
            n = c01428_CY.Df().indexOf(c01483_Da2) + 1;
        }
        if (c04704_aue != null) {
            c04704_aue.getBoxes().remove(c04703_aud);
            c04704_aue2.getBoxes().add(n, c04703_aud);
            return true;
        }
        int n2 = this.customModText.gA(true) + (c04703_aud.bhK().getLongestProbableString() == null ? 0 : c04703_aud.bhK().getLongestProbableString().length());
        if (n2 > 120) {
            C05823_qk c05823_qk = new C05823_qk(C01883_LC.b("Cannot Add Variable Block", new Object[0]), C01883_LC.b("There is not enough space left in this custom text to fit that variable block. Remove some text to add more.", new Object[0]), C01883_LC.b("Okay", new Object[0]), null, null);
            C05125_db.getInstance().fI().a((C06223_yM)c05823_qk, true);
            return false;
        }
        C04703_aud c04703_aud2 = new C04703_aud(c04703_aud.bhK());
        c04704_aue2.getBoxes().add(n, c04703_aud2);
        this.rS();
        C01483_Da c01483_Da3 = new C01483_Da(new C01580_FR(this, c04704_aue2, c04703_aud2, true));
        c01428_CY.a(n, c01483_Da3);
        c01483_Da3.BP().k(this);
        return false;
    }

    public void rS() {
        if (this.customModText.bhX()) {
            this.FU.bT("insider-customize-text-menu-building-blocks-options-button-disabled");
            this.FV.bT("insider-customize-text-menu-building-blocks-options-button-disabled");
        } else {
            this.FU.bU("insider-customize-text-menu-building-blocks-options-button-disabled");
            this.FV.bU("insider-customize-text-menu-building-blocks-options-button-disabled");
        }
    }

    public C04705_auf rT() {
        return this.customModText;
    }

    static /* synthetic */ C04705_auf a(C05580_mF c05580_mF) {
        return c05580_mF.customModText;
    }

    static /* synthetic */ C01331_Ah b(C05580_mF c05580_mF) {
        return c05580_mF.FT;
    }

    static /* synthetic */ boolean a(C05580_mF c05580_mF, C04704_aue c04704_aue, C01483_Da c01483_Da, C01483_Da c01483_Da2, C01428_CY c01428_CY) {
        return c05580_mF.a(c04704_aue, c01483_Da, c01483_Da2, c01428_CY);
    }
}

