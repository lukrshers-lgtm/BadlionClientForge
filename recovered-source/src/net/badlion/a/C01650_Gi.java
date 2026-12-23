/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01343_At;
import net.badlion.a.C01651_Gj;
import net.badlion.a.C01655_Gn;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02421_VK;
import net.badlion.a.C02741_aBL;
import net.badlion.a.C05125_db;
import net.badlion.a.C05269_gM;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05743_pJ;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C01650_Gi
extends C01651_Gj {
    private final C01331_Ah<?> ahx;

    public C01650_Gi(C05743_pJ c05743_pJ, C02741_aBL c02741_aBL, C02421_VK c02421_VK) {
        super(c05743_pJ, c02741_aBL, c02421_VK);
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        this.ahB = (C01328_Ae)new C01328_Ae(this.Kl.adg()).bT("multiplayer-menu-server-listing-bac-server-icon");
        c06310_zuArray2[0] = this.ahB;
        C06310_zu[] c06310_zuArray3 = new C06310_zu[2];
        C06310_zu[] c06310_zuArray4 = new C06310_zu[3];
        this.ahC = (C01655_Gn)new C01655_Gn("", "").bT("multiplayer-menu-server-listing-bac-server-info-count");
        c06310_zuArray4[0] = this.ahC;
        this.ahx = (C01331_Ah)new C01331_Ah(String.valueOf(this.Kl.adm())).bT("multiplayer-menu-server-listing-bac-server-info-bac-count");
        c06310_zuArray4[1] = this.ahx;
        c06310_zuArray4[2] = ((C06310_zu)((C01328_Ae)new C01328_Ae(C05272_gP.wQ).bT("multiplayer-menu-server-listing-bac-server-info-bac-icon")).bx(true)).d(new C06310_zu[]{new C01730_II("Badlion Anti-Cheat", new String[0]).a(C01731_IJ.N02504_a.DOWN)});
        c06310_zuArray3[0] = ((C06309_zt)new C06309_zt().bT("multiplayer-menu-server-listing-bac-server-info-players")).d(c06310_zuArray4);
        this.ahD = (C01331_Ah)new C01331_Ah("").bT("multiplayer-menu-server-listing-bac-server-description");
        c06310_zuArray3[1] = this.ahD;
        c06310_zuArray2[1] = ((C06309_zt)new C06309_zt().bT("multiplayer-menu-server-listing-bac-server-info-side")).d(c06310_zuArray3);
        c06310_zuArray[0] = ((C06309_zt)new C06309_zt().bT("multiplayer-menu-server-listing-bac-server-info")).d(c06310_zuArray2);
        this.d(c06310_zuArray);
    }

    @Override
    protected boolean isFavorite() {
        return C05125_db.getInstance().fu().K(this.Kl.getServerName());
    }

    @Override
    protected C01343_At.N02094_a ES() {
        return () -> {
            C05125_db.getInstance().fu().L(this.Kl.getServerName());
            C05125_db.getInstance().fB();
            this.ahy.vs();
        };
    }

    @Override
    public void tick() {
        Object object;
        if (!this.ahH && !this.Kl.adj() && this.Kl.adk() != -3L) {
            C05269_gM<?> c05269_gM;
            this.ahA.a(this.Kl.adk(), this.Kl.getVersion());
            if (this.Kl.getVersion() == C05125_db.minecraft.getProtocolVersion()) {
                object = "\u00a72";
                if (this.Kl.adh() != null) {
                    object = this.Kl.adh().contains("/") ? (String)object + this.Kl.adh().split("/")[0] : (String)object + this.Kl.adh();
                    object = (String)object + " \u00a7f" + C01883_LC.b("Players Online", new Object[0]);
                }
            } else {
                object = "\u00a74" + C01883_LC.b("Requires Version {0}", this.Kl.adf());
            }
            if (!this.ahC.BL().startsWith((String)object)) {
                this.ahC.bw(((String)object).length() > this.ahC.BM());
                this.ahC.bX((String)object);
                this.ahC.BK();
                if (this.ahy != null) {
                    c05269_gM = this.ahC.nv();
                    this.ahC.a(c05269_gM.om(), c05269_gM.oD(), 0.0f);
                }
            }
            this.ahC.cr(this.Kl.adi());
            this.ahx.ca(String.valueOf(this.ahz.vg()));
            if (!this.ahD.getText().equals(this.Kl.add())) {
                this.ahD.ca(this.Kl.add());
                this.ahD.d(this.Kl.ade());
                c05269_gM = this.ahD.nv();
                this.ahD.a(c05269_gM.om(), c05269_gM.oD(), 0.0f);
            }
            this.ahI = true;
            this.ahH = true;
        }
        object = this.Kl.adg();
        if (this.ahG == null || !this.ahG.equals(object)) {
            this.ahB.d((BufferedImage)object);
            this.ahG = object;
        }
    }
}

