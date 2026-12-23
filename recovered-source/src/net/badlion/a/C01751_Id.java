/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import java.util.Optional;
import net.badlion.a.C01307_AJ;
import net.badlion.a.C01310_AM;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01343_At;
import net.badlion.a.C01373_BW;
import net.badlion.a.C01752_Ie;
import net.badlion.a.C01855_Kb;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02027_No;
import net.badlion.a.C02028_Np;
import net.badlion.a.C02423_VM;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02717_aAo;
import net.badlion.a.C02718_aAp;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05823_qk;
import net.badlion.a.C06184_xa;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C01751_Id
extends C01310_AM<C01751_Id> {
    protected final C02717_aAo akf;
    protected final C01373_BW BO;
    protected final C01373_BW akg;
    protected final C06184_xa akh;
    protected final C01343_At.N02094_a aki = () -> {
        boolean bl = this.akf.isFavorite();
        this.akf.bpc().setValue(!bl);
        if (bl) {
            this.akh.a(this.akf, false);
        }
    };
    protected final C01343_At.N02094_a akj = () -> {
        C05823_qk c05823_qk = new C05823_qk(C06184_xa.RK, C01883_LC.b("Are you sure you want to remove this Skin", new Object[0]), C01883_LC.b("Yes", new Object[0]), C01883_LC.b("No", new Object[0]), new C01752_Ie(this));
        C05125_db.getInstance().fI().a((C06223_yM)c05823_qk, true);
    };
    protected final C01343_At.N02094_a akk = () -> {
        C02718_aAp c02718_aAp = C05125_db.getInstance().fb();
        Runnable runnable = () -> {
            C02717_aAo c02717_aAo = this.akf;
            if (c02718_aAp.c(c02717_aAo)) {
                BufferedImage bufferedImage = c02717_aAo.getImage();
                C02474_WK c02474_WK = c02717_aAo.blw();
                this.akg.ce(c02717_aAo.bpb().name());
                this.akg.h(c02474_WK);
                c02718_aAp.a(bufferedImage, c02474_WK, c02717_aAo.bpb());
                C02423_VM c02423_VM = C05125_db.minecraft.lT();
                C05125_db.getInstance().fo().a(c02423_VM.getPlayerUUID(), c02474_WK, c02717_aAo.bpb() == C02717_aAo.N03624_a.classic ? "default" : "slim");
                c02718_aAp.a(C01883_LC.b("Successfully updated skin to {0}", c02717_aAo.getName()), C03056_aHI.N04018_a.SUCCESS);
                C05125_db.jp.b(() -> {
                    C06184_xa c06184_xa = this.akh;
                    c06184_xa.a(c02717_aAo);
                    c06184_xa.yg().BN();
                    c06184_xa.ya();
                }, 0L);
            } else {
                c02718_aAp.a(C01883_LC.b("Failed to update skin to {0}", c02717_aAo.getName()), C03056_aHI.N04018_a.ERROR);
            }
        };
        Optional<C02804_aCV> optional = C05125_db.getInstance().eY().bse().stream().filter(c02804_aCV -> c02804_aCV.brw() == C03374_aNI.HD_SKIN).findFirst();
        if (optional.isPresent()) {
            C05125_db.getInstance().fI().a((C06223_yM)new C05823_qk(C01883_LC.b("HD Skin", new Object[0]), C01883_LC.b("You currently have an HD skin active.{0}It needs to be disabled before you can use another skin.{0}Disable it?", "\n"), C01883_LC.b("Yes, disable", new Object[0]), C01883_LC.b("No, cancel", new Object[0]), bl -> {
                if (bl.booleanValue()) {
                    C05125_db.getInstance().eY().N((C02804_aCV)optional.get());
                    C05125_db.jp.l(runnable);
                }
            }), true);
        } else {
            C05125_db.jp.l(runnable);
        }
    };
    protected final C01343_At.N02094_a akl;
    protected C06309_zt akm;

    public C01751_Id(C01373_BW c01373_BW, C02717_aAo c02717_aAo, C06184_xa c06184_xa) {
        this.akg = c01373_BW;
        this.akf = c02717_aAo;
        this.akh = c06184_xa;
        this.akl = this.akh::ye;
        C02474_WK c02474_WK = c02717_aAo.blw();
        this.BO = (C01373_BW)this.a(c02717_aAo.bpb()).bT("cosmetics-menu-cosmetic-image");
        if (c02474_WK != null) {
            this.BO.h(c02474_WK);
        }
        this.Gf();
        this.f(() -> {
            if (c06184_xa != null) {
                c06184_xa.yc().ca(c02717_aAo.getName());
                C01751_Id c01751_Id = c06184_xa.yd();
                if (c01751_Id != null) {
                    c01751_Id.bU("skin-element-active-outline");
                }
                c06184_xa.a(this);
            }
            this.akg.ce(c02717_aAo.bpb().name());
            this.akg.h(c02474_WK);
        });
    }

    protected void Gf() {
        ((C01751_Id)this.bT("skin-element-skin-container")).od();
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        c06310_zuArray[0] = ((C06309_zt)new C06309_zt().bT("skin-element-title-container")).d(new C06310_zu[]{new C01331_Ah(this.akf.getName()).bT("skin-element-title"), ((C01307_AJ)new C01307_AJ(C05272_gP.vG, C05272_gP.vG, true, this.akj).bx(true)).bT("skin-element-cross-icon")});
        c06310_zuArray[1] = ((C06309_zt)new C06309_zt().bT("skin-element-skin-preview-container")).d(this.BO);
        this.akm = (C06309_zt)((C06309_zt)new C06309_zt().bT("skin-element-bottom-row")).d(new C06310_zu[]{new C06309_zt().bT("cosmetics-menu-cosmetic-color-picker-fake"), ((C01312_AO)new C01312_AO(C01883_LC.b("Use", new Object[0])).f(() -> {
            C05125_db.getInstance().fn().a(C02027_No.CLIENT_SKIN_MENU_USE_CLICKED, new C02028_Np().Qr());
            this.akk.onClick();
        })).bT("skin-element-skin-btn"), ((C01307_AJ)new C01307_AJ(C05272_gP.vy, C05272_gP.vx, this.akf.isFavorite(), this.aki).bT("skin-element-favorite-icon")).bx(true)});
        c06310_zuArray[2] = this.akm;
        this.d(c06310_zuArray);
    }

    protected C01373_BW a(C02717_aAo.N03624_a n03624_a) {
        C01855_Kb c01855_Kb = C05125_db.getInstance().fu().hy();
        float f2 = 1.0f;
        switch (c01855_Kb) {
            case SMALL: {
                f2 = -0.1f;
                break;
            }
            case NORMAL: {
                f2 = 25.0f;
                break;
            }
            case LARGE: {
                f2 = 1.5f;
                break;
            }
            case EXTRA_LARGE: {
                f2 = 0.5f;
            }
        }
        boolean bl = C05125_db.eX();
        return (C01373_BW)(bl ? new C01373_BW(f2, true, c01855_Kb == C01855_Kb.SMALL) : new C01373_BW(f2, false, c01855_Kb == C01855_Kb.SMALL)).ce(n03624_a.name()).bQ(false).bP(true).ay(315.0f).bT("cosmetics-menu-player-preview");
    }

    public void Gi() {
        if (this.akm != null) {
            this.akm.bj(true);
        }
    }
}

