/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2i
 */
package net.badlion.a;

import net.badlion.a.C01300_AC;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02537_XU;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04817_awl;
import net.badlion.a.C05125_db;
import net.badlion.a.C05270_gN;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05615_mo;
import net.badlion.a.C05617_mq;
import net.badlion.a.C05618_mr;
import net.badlion.a.C05619_ms;
import net.badlion.a.C05620_mt;
import net.badlion.a.C05621_mu;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import org.joml.Vector2i;

public class C05616_mp
extends C06223_yM {
    private static final C02797_aCO Fz = new C02797_aCO(1.0f, 1.0f, 1.0f, 0.2f);
    private static final C02797_aCO FA = new C02797_aCO(1.0f, 1.0f, 1.0f, 1.0f);
    private final C04817_awl Fw;
    private final C01331_Ah<?> FB;
    private final C06309_zt FC;
    private final C05615_mo FD;

    public C05616_mp(C04817_awl c04817_awl) {
        this.Fw = c04817_awl;
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        C06310_zu[] c06310_zuArray2 = new C06310_zu[1];
        C06310_zu[] c06310_zuArray3 = new C06310_zu[3];
        c06310_zuArray3[0] = ((C06309_zt)new C06309_zt().bT("full-map-menu-header-anchor")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("full-map-menu-header")).d(this.a(C02537_XU.OVERWORLD), this.a(C02537_XU.NETHER), this.a(C02537_XU.END))});
        c06310_zuArray3[1] = ((C06309_zt)new C06309_zt().bT("full-map-menu-sidebar-anchor")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("full-map-menu-sidebar")).d(new C06310_zu[]{((C01300_AC)((C01300_AC)new C01300_AC(C05272_gP.zB).bT("full-map-menu-icon-button")).f(new C05618_mr(this))).d(new C06310_zu[]{new C01730_II(C01883_LC.b("Open Waypoints", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.MOUSE_BOTTOM)}), ((C01300_AC)((C01300_AC)new C01300_AC(C05272_gP.zz).bT("full-map-menu-icon-button")).f(new C05619_ms(this, c04817_awl))).d(new C06310_zu[]{new C01730_II(C01883_LC.b("Center to Player", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.MOUSE_BOTTOM)})})});
        C06310_zu[] c06310_zuArray4 = new C06310_zu[1];
        C06310_zu[] c06310_zuArray5 = new C06310_zu[1];
        this.FB = (C01331_Ah)new C01331_Ah("").bT("full-map-header-info");
        c06310_zuArray5[0] = this.FB;
        c06310_zuArray4[0] = ((C01325_Ab)new C01325_Ab().bT("full-map-menu-footer")).d(c06310_zuArray5);
        this.FC = (C06309_zt)((C06309_zt)new C06309_zt().bT("full-map-menu-footer-anchor")).d(c06310_zuArray4);
        c06310_zuArray3[2] = this.FC;
        this.FD = (C05615_mo)((C05615_mo)new C05615_mo(c04817_awl).bT("full-map-menu-map")).a(new C05617_mq(this, c04817_awl)).d(c06310_zuArray3);
        c06310_zuArray2[0] = this.FD;
        c06310_zuArray[0] = ((C01325_Ab)new C01325_Ab().bT("full-map-full-screen-menu-container")).d(c06310_zuArray2);
        Object t = ((C06309_zt)new C06309_zt().bT("full-map-menu-root")).d(c06310_zuArray);
        this.aO(false);
        this.p((C06310_zu<?>)t);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
        c04817_awl.a(new Vector2i((int)C05125_db.minecraft.UQ().lO(), (int)C05125_db.minecraft.UQ().lQ()));
    }

    private C01300_AC<?> a(C02537_XU c02537_XU) {
        C05270_gN c05270_gN;
        switch (c02537_XU) {
            case OVERWORLD: {
                c05270_gN = C05272_gP.zC;
                break;
            }
            case NETHER: {
                c05270_gN = C05272_gP.zD;
                break;
            }
            case END: {
                c05270_gN = C05272_gP.zE;
                break;
            }
            default: {
                throw new IllegalStateException("Unhandled dimension type " + (Object)((Object)c02537_XU));
            }
        }
        return (C01300_AC)((C01300_AC)((C06310_zu)((C01300_AC)new C01300_AC(c05270_gN).f(new C05621_mu(this, c02537_XU))).h(new C05620_mt(this, c02537_XU))).bT("full-map-menu-icon-button")).d(new C06310_zu[]{new C01730_II(c02537_XU.getDisplay(), new String[0]).a(C01731_IJ.N02504_a.MOUSE_BOTTOM)});
    }

    static /* synthetic */ C05615_mo a(C05616_mp c05616_mp) {
        return c05616_mp.FD;
    }

    static /* synthetic */ C01331_Ah b(C05616_mp c05616_mp) {
        return c05616_mp.FB;
    }

    static /* synthetic */ C06309_zt c(C05616_mp c05616_mp) {
        return c05616_mp.FC;
    }

    static /* synthetic */ C04817_awl d(C05616_mp c05616_mp) {
        return c05616_mp.Fw;
    }

    static /* synthetic */ C02797_aCO rF() {
        return FA;
    }

    static /* synthetic */ C02797_aCO rG() {
        return Fz;
    }
}

