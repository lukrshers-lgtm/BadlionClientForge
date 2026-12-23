/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01322_AY;
import net.badlion.a.C01324_Aa;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01427_CX;
import net.badlion.a.C01508_Dz;
import net.badlion.a.C01592_Fd;
import net.badlion.a.C01770_Iw;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02795_aCM;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05823_qk;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.main.Launch;
import net.badlion.clientcommon.type.cosmetics.response.C06874_f;

public class C05602_mb
extends C06223_yM {
    private final C01331_Ah<?> EI;
    private final C01331_Ah<?> EJ;
    private final C01325_Ab<?> EK;
    private static final String EL = "https://support.badlion.net/hc/en-us/articles/4404197112978-Insider-Nametag-Border";
    private final C02804_aCV oK;
    private final C02795_aCM borderStyle;

    public C05602_mb(C02804_aCV c02804_aCV) {
        this.aM(true);
        this.oK = c02804_aCV;
        this.borderStyle = new C02795_aCM(c02804_aCV.brA());
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        c06310_zuArray[0] = new C01324_Aa(C01883_LC.b("Nametag Border", new Object[0]), new C06310_zu[]{new C01300_AC("hd-skin-menu-help", C05272_gP.vD).f(() -> C05125_db.minecraft.dI(EL))}).BU();
        C06310_zu[] c06310_zuArray2 = new C06310_zu[6];
        c06310_zuArray2[0] = ((C06309_zt)new C06309_zt().bT("nametag-border-menu-preview-container")).d(new C06310_zu[]{((C01592_Fd)((C01592_Fd)new C01592_Fd(this.borderStyle).bT("nametag-border-menu-preview-element")).aH(1)).y((C06310_zu<?>)new C01331_Ah(Launch.BADLION_USERNAME).bT("nametag-border-menu-preview-username"))});
        C06310_zu[] c06310_zuArray3 = new C06310_zu[4];
        C06310_zu[] c06310_zuArray4 = new C06310_zu[2];
        c06310_zuArray4[0] = new C01331_Ah(C01883_LC.b("Color Mode", new Object[0])).bT("nametag-border-menu-option-label");
        c06310_zuArray4[1] = new C01508_Dz<C02795_aCM.N03722_a>(this.borderStyle.bqP(), C02795_aCM.N03722_a.values(), this.borderStyle::a, C02795_aCM.N03722_a::getName).bT("nametag-border-menu-option-dropdown");
        c06310_zuArray3[0] = ((C06309_zt)new C06309_zt().bT("nametag-border-menu-option-row")).d(c06310_zuArray4);
        C06310_zu[] c06310_zuArray5 = new C06310_zu[3];
        c06310_zuArray5[0] = new C01331_Ah(C01883_LC.b("Animation Speed", new Object[0])).bT("nametag-border-menu-option-label");
        this.EI = (C01331_Ah)new C01331_Ah(String.valueOf(this.borderStyle.bqN())).bT("nametag-border-menu-option-slider-value");
        c06310_zuArray5[1] = this.EI;
        c06310_zuArray5[2] = ((C01770_Iw)((C01770_Iw)((C01770_Iw)new C01770_Iw((c01764_Iq, f2) -> {
            if (c01764_Iq.Gr()) {
                return;
            }
            this.borderStyle.hJ((int)f2);
            this.EI.ca(String.valueOf((int)f2));
        }).bT("nametag-border-menu-option-slider")).D(1.0f, 50.0f)).aM(1.0f)).aN(this.borderStyle.bqN());
        c06310_zuArray3[1] = ((C06309_zt)new C06309_zt().bT("nametag-border-menu-option-row")).d(c06310_zuArray5);
        C06310_zu[] c06310_zuArray6 = new C06310_zu[2];
        c06310_zuArray6[0] = new C01331_Ah(C01883_LC.b("Direction", new Object[0])).bT("nametag-border-menu-option-label");
        c06310_zuArray6[1] = new C01508_Dz<C02795_aCM.N03723_b>(this.borderStyle.bqS(), C02795_aCM.N03723_b.values(), this.borderStyle::a, C02795_aCM.N03723_b::getName).bT("nametag-border-menu-option-dropdown");
        c06310_zuArray3[2] = ((C06309_zt)new C06309_zt().bT("nametag-border-menu-option-row")).d(c06310_zuArray6);
        C06310_zu[] c06310_zuArray7 = new C06310_zu[3];
        c06310_zuArray7[0] = new C01331_Ah(C01883_LC.b("Segment Size", new Object[0])).bT("nametag-border-menu-option-label");
        this.EJ = (C01331_Ah)new C01331_Ah(String.valueOf(Math.round((float)this.borderStyle.bqO() / 100.0f * 32.0f))).bT("nametag-border-menu-option-slider-value");
        c06310_zuArray7[1] = this.EJ;
        c06310_zuArray7[2] = this.rj();
        c06310_zuArray3[3] = ((C06309_zt)new C06309_zt().bT("nametag-border-menu-option-row")).d(c06310_zuArray7);
        c06310_zuArray2[1] = ((C06309_zt)new C06309_zt().bT("nametag-border-menu-options-container")).d(c06310_zuArray3);
        c06310_zuArray2[2] = new C01427_CX().bT("nametag-border-menu-divider");
        c06310_zuArray2[3] = ((C06309_zt)new C06309_zt().bT("nametag-border-menu-colors-title-container")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Nametag Border Colors", new Object[0])).bT("nametag-border-menu-colors-title")});
        this.EK = (C01325_Ab)new C01325_Ab().bT("nametag-border-menu-colors-container");
        c06310_zuArray2[4] = this.EK;
        c06310_zuArray2[5] = ((C06309_zt)new C06309_zt().bT("nametag-border-menu-colors-add-container")).d(new C06310_zu[]{new C01312_AO("nametag-border-menu-colors-add", C01883_LC.b("Add Color", new Object[0])).f(() -> {
            this.borderStyle.bqR().add(new C02797_aCO());
            this.rl();
        })});
        c06310_zuArray[1] = ((C06309_zt)new C06309_zt().bT("nametag-border-menu-main-container")).d(c06310_zuArray2);
        c06310_zuArray[2] = ((C01325_Ab)new C01325_Ab().bT("nametag-border-menu-footer-container")).d(new C06310_zu[]{new C01312_AO("nametag-border-menu-footer-button", C01883_LC.b("Cancel", new Object[0])).f(() -> this.close(true)), ((C01312_AO)new C01312_AO("nametag-border-menu-footer-button", C01883_LC.b("Save", new Object[0])).bT("nametag-border-menu-save-button")).f(() -> {
            if (!this.oK.a(this.borderStyle)) {
                C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Updating Border", new Object[0])).lN(C01883_LC.b("Something went wrong trying to save your border!", new Object[0])).a(C03056_aHI.N04018_a.ERROR).byT());
                return;
            }
            C05125_db.getInstance().eY().c(this.oK, (C06874_f c06874_f) -> {
                if (c06874_f.isSuccess()) {
                    C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Updating Border", new Object[0])).lN(C01883_LC.b("Successfully updated your nametag border", new Object[0])).a(C03056_aHI.N04018_a.SUCCESS).byT());
                } else {
                    C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Updating Border", new Object[0])).lN(C01883_LC.b("Failed to update your nametag border", new Object[0])).a(C03056_aHI.N04018_a.ERROR).byT());
                }
            });
            this.close(true);
        })});
        C01325_Ab c01325_Ab = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("nametag-border-menu-container")).d(c06310_zuArray);
        this.rk();
        this.p(c01325_Ab);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
        this.aL(true);
    }

    private C01770_Iw rj() {
        return (C01770_Iw)((C01770_Iw)((C01770_Iw)((C01770_Iw)new C01770_Iw((c01764_Iq, f2) -> {
            this.EJ.ca(String.valueOf((int)f2));
            if (c01764_Iq.Gr()) {
                return;
            }
            this.borderStyle.hI(Math.round(f2 / 32.0f * 100.0f));
        }).bT("nametag-border-menu-option-slider")).D(1.0f, 32.0f)).aM(1.0f)).aN(Math.round((float)this.borderStyle.bqO() / 100.0f * 32.0f));
    }

    private void rk() {
        List<C02797_aCO> list = this.borderStyle.bqR();
        for (int i = 0; i < list.size(); ++i) {
            C02797_aCO c02797_aCO = list.get(i);
            int n = i;
            this.EK.y((C06310_zu<?>)((C06309_zt)new C06309_zt().bT("nametag-border-menu-color-row")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Color", new Object[0])).bT("nametag-border-menu-color-label"), new C01322_AY(c02797_aCO).bT("nametag-border-menu-color-picker"), list.size() > 1 ? ((C01300_AC)((C01300_AC)new C01300_AC(C05272_gP.vk).bT("nametag-border-menu-delete-btn")).f(() -> {
                C05823_qk c05823_qk = new C05823_qk(C01883_LC.b("Delete Color", new Object[0]), C01883_LC.b("Are you sure you want to delete this color?", new Object[0]), C01883_LC.b("Delete", new Object[0]), C01883_LC.b("Cancel", new Object[0]), C05823_qk.N07207_a.DELETE, bl -> {
                    if (bl.booleanValue()) {
                        this.borderStyle.bqR().remove(n);
                        this.rl();
                    }
                });
                C05125_db.getInstance().fI().a((C06223_yM)c05823_qk, true);
            })).b(C01328_Ae.N02077_a.BOTH) : null}));
        }
    }

    private void rl() {
        for (C06310_zu<?> c06310_zu : this.EK.getChildren()) {
            c06310_zu.rE();
        }
        this.EK.getChildren().clear();
        this.rk();
        for (C06310_zu<?> c06310_zu : this.EK.getChildren()) {
            c06310_zu.k(this);
        }
        this.EK.Bl();
    }
}

