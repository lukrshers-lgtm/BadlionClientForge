/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.net.URISyntaxException;
import java.util.Locale;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01306_AI;
import net.badlion.a.C01307_AJ;
import net.badlion.a.C01310_AM;
import net.badlion.a.C01322_AY;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01343_At;
import net.badlion.a.C01346_Aw;
import net.badlion.a.C01388_Bl;
import net.badlion.a.C01390_Bn;
import net.badlion.a.C01391_Bo;
import net.badlion.a.C01392_Bp;
import net.badlion.a.C01393_Bq;
import net.badlion.a.C01394_Br;
import net.badlion.a.C01395_Bs;
import net.badlion.a.C01396_Bt;
import net.badlion.a.C01400_Bx;
import net.badlion.a.C01437_Ch;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02535_XS;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05455_jn;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C06966_az;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;

public class C01387_Bk
extends C01310_AM<C01387_Bk> {
    private static final Logger LOGGER = LogManager.getLogger(C01387_Bk.class);
    protected C01346_Aw ZE;
    protected final C05455_jn ZF;
    protected final boolean ZG;
    protected MutableBoolean enabled;
    protected C02804_aCV Cf;
    protected boolean ZH;

    public C01387_Bk(C05455_jn c05455_jn, C02804_aCV c02804_aCV, boolean bl, C01437_Ch c01437_Ch) {
        this.ZF = c05455_jn;
        this.Cf = c02804_aCV;
        this.ZG = bl;
        if (c02804_aCV.brw() == C03374_aNI.BLC_NAMETAG_ICON) {
            C06966_az c06966_az = new C06966_az(this.Cf.isActive());
            c06966_az.a(true, C01883_LC.b("The BLC Icon will always be active if you have no other icon enabled!", new Object[0]));
            this.enabled = c06966_az;
        } else if (this.Cf.isLocked()) {
            C06966_az c06966_az = new C06966_az(this.Cf.isActive());
            c06966_az.a(false, C01883_LC.b("Re-subscribe to Premium to regain access to these cosmetics", new Object[0]));
            this.enabled = c06966_az;
        } else {
            this.enabled = new MutableBoolean(this.Cf.isActive());
        }
        this.ZH = C05125_db.getInstance().fu().hj().contains(this.Cf.brK());
        this.a(c01437_Ch);
    }

    protected C06310_zu<?> CA() {
        C06966_az c06966_az;
        if (this.ZG) {
            return new C01306_AI("cosmetics-menu-cosmetic-buy", C05272_gP.wC, "$" + String.format(Locale.ROOT, "%.2f", (double)this.Cf.brC() / 100.0)).f(() -> {
                String string = "https://store.badlion.net/product/" + this.Cf.brB();
                try {
                    C05125_db.minecraft.dI(C02535_XS.a(string, "store", "minecraft", "cosmetics"));
                }
                catch (URISyntaxException uRISyntaxException) {
                    LOGGER.error((Object)uRISyntaxException);
                    C05125_db.minecraft.dI(string);
                }
            });
        }
        this.ZE = (C01346_Aw)new C01346_Aw(this.enabled, new C01388_Bl(this)).bT("cosmetics-menu-cosmetic-toggle");
        if (this.enabled instanceof C06966_az && (c06966_az = (C06966_az)this.enabled).bBv() && c06966_az.getForceReason() != null) {
            this.ZE.y((C06310_zu<?>)new C01730_II(c06966_az.getForceReason(), new String[0]).a(C01731_IJ.N02504_a.DOWN));
        }
        return this.ZE;
    }

    public boolean isFavorite() {
        return this.ZH;
    }

    public void CB() {
        this.enabled.setValue(this.Cf.isActive());
        this.ZE.L(this.enabled);
    }

    protected void a(C01437_Ch c01437_Ch) {
        ((C01387_Bk)((C01387_Bk)((C01387_Bk)this.bT("cosmetics-menu-cosmetic-container")).j(new C01391_Bo(this))).f(new C01390_Bn(this))).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("cosmetics-menu-cosmetic-title-container")).d(((C01331_Ah)new C01331_Ah(this.Cf.getName() != null ? this.Cf.getName() : C01883_LC.b("Unknown", new Object[0])).bT("cosmetics-menu-cosmetic-title")).e(new C01392_Bp(this)), !this.ZG ? ((C01307_AJ)new C01307_AJ(C05272_gP.vy, C05272_gP.vx, this.ZH, (C01343_At.N02094_a)new C01393_Bq(this)).bT("cosmetics-menu-cosmetic-favorite-icon")).bx(true) : null), this.CC(), this.b(c01437_Ch)});
    }

    protected C06310_zu<?> CC() {
        return ((C06309_zt)new C06309_zt().bT("cosmetics-menu-cosmetic-image-container")).d(new C06310_zu[]{new C01400_Bx(this.Cf).bT("cosmetics-menu-cosmetic-image")});
    }

    protected C06310_zu<?> b(C01437_Ch c01437_Ch) {
        return ((C06309_zt)new C06309_zt().bT("cosmetics-menu-cosmetic-bottom-row")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("cosmetics-menu-cosmetic-bottom-left")).d(this.Cf.brr() ? ((C01322_AY)new C01322_AY(this.Cf.getModColor()).g(new C01395_Bs(this)).bT("cosmetics-menu-cosmetic-color-picker")).bJ(true).i(new C01394_Br(this)) : null, this.CD()), ((C06309_zt)new C06309_zt().bT("cosmetics-menu-cosmetic-bottom-middle")).d(this.CA()), ((C06309_zt)new C06309_zt().bT("cosmetics-menu-cosmetic-bottom-right")).d(new C06310_zu[]{((C06310_zu)((C01300_AC)new C01300_AC("cosmetics-menu-cosmetic-settings", c01437_Ch != null ? c01437_Ch.getTexture() : C05272_gP.vv).f(new C01396_Bt(this, c01437_Ch))).b(C01328_Ae.N02077_a.BOTH)).bj(c01437_Ch == null)})});
    }

    @Nullable
    protected C06310_zu<?> CD() {
        boolean bl = C05125_db.getInstance().getWrapper().hasPerm("insider");
        boolean bl2 = C05125_db.getInstance().getWrapper().hasPerm("premiumplus");
        if (this.Cf.brN() && (bl || bl2) && !this.ZG) {
            return ((C01328_Ae)new C01328_Ae(bl2 ? C05272_gP.zG : C05272_gP.zF).bT("cosmetics-menu-cosmetic-bottom-premium-icon")).d(new C06310_zu[]{new C01730_II(bl2 ? C01883_LC.b("This cosmetic is only available to players that are currently subscribed to Premium+ but will still be there if you renew your subscription", new Object[0]) : C01883_LC.b("This cosmetic is only available to players that are currently subscribed to Premium", new Object[0]), "cosmetics-menu-cosmetic-bottom-premium").a(C01731_IJ.N02504_a.MOUSE_BOTTOM)});
        }
        return null;
    }

    protected void C(C02804_aCV c02804_aCV) {
        this.ZF.b(c02804_aCV);
        this.Cf = c02804_aCV;
    }
}

