/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Locale;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01343_At;
import net.badlion.a.C01651_Gj;
import net.badlion.a.C01655_Gn;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02421_VK;
import net.badlion.a.C05125_db;
import net.badlion.a.C05269_gM;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05741_pH;
import net.badlion.a.C05743_pJ;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C01654_Gm
extends C01651_Gj {
    public C01654_Gm(C05743_pJ c05743_pJ, C05741_pH c05741_pH, C02421_VK c02421_VK) {
        super(c05743_pJ, c05741_pH, c02421_VK);
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        this.ahB = (C01328_Ae)new C01328_Ae(this.Kl.adg()).bT("multiplayer-menu-server-listing-bac-server-icon");
        c06310_zuArray2[0] = this.ahB;
        C06310_zu[] c06310_zuArray3 = new C06310_zu[2];
        C06310_zu[] c06310_zuArray4 = new C06310_zu[2];
        this.ahC = (C01655_Gn)new C01655_Gn("", "").bT("multiplayer-menu-server-listing-bac-server-description");
        c06310_zuArray4[0] = this.ahC;
        c06310_zuArray4[1] = new C01331_Ah("Region: " + c05741_pH.getRegion().toUpperCase(Locale.ROOT)).bT("multiplayer-menu-server-listing-bac-server-info-bac-count");
        this.ahJ = (C06309_zt)((C06309_zt)new C06309_zt().bT("multiplayer-menu-server-listing-bac-server-info-players")).d(c06310_zuArray4);
        c06310_zuArray3[0] = this.ahJ;
        this.ahD = (C01331_Ah)new C01331_Ah("").bT("multiplayer-menu-server-listing-bac-server-description");
        c06310_zuArray3[1] = this.ahD;
        c06310_zuArray2[1] = ((C06309_zt)new C06309_zt().bT("multiplayer-menu-server-listing-bac-server-info-side")).d(c06310_zuArray3);
        c06310_zuArray[0] = ((C06309_zt)new C06309_zt().bT("multiplayer-menu-server-listing-bac-server-info")).d(c06310_zuArray2);
        this.d(c06310_zuArray);
        if (this.Kl.adg() == null) {
            this.ahB.a(C05272_gP.ze);
        }
    }

    @Override
    protected boolean isFavorite() {
        return C05125_db.getInstance().fu().I(this.Kl.getServerName());
    }

    @Override
    protected C01343_At.N02094_a ES() {
        return () -> {
            C05125_db.getInstance().fu().J(this.Kl.getServerName());
            C05125_db.getInstance().fB();
            this.ahy.vs();
        };
    }

    @Override
    public void tick() {
        if (!this.ahH && !this.Kl.adj() && this.Kl.adk() != -3L) {
            C05269_gM<?> c05269_gM;
            String string;
            this.ahA.a(this.Kl.adk(), this.Kl.getVersion());
            if (this.Kl.getVersion() == C05125_db.minecraft.getProtocolVersion()) {
                string = "\u00a72";
                if (this.Kl.adh() != null) {
                    string = this.Kl.adh().contains("/") ? string + this.Kl.adh().split("/")[0] : string + this.Kl.adh();
                    string = string + " \u00a7f" + C01883_LC.b("Players Online", new Object[0]);
                }
            } else {
                string = "\u00a74" + C01883_LC.b("Requires Version {0}", this.Kl.adf());
            }
            if (!this.ahC.BL().startsWith(string)) {
                this.ahC.bw(string.length() > this.ahC.BM());
                this.ahC.bX(string);
                this.ahC.BK();
                if (this.ahy != null) {
                    c05269_gM = this.ahC.nv();
                    this.ahC.a(c05269_gM.om(), c05269_gM.oD(), 0.0f);
                }
            }
            this.ahC.cr(this.Kl.adi());
            if (!this.ahD.getText().equals(this.Kl.add())) {
                this.ahD.ca(this.Kl.add());
                this.ahD.d(this.Kl.ade());
                c05269_gM = this.ahD.nv();
                this.ahD.a(c05269_gM.om(), c05269_gM.oD(), 0.0f);
            }
            this.ahI = true;
            this.ahH = true;
        }
    }
}

