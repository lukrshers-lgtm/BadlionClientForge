/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C01300_AC;
import net.badlion.a.C01310_AM;
import net.badlion.a.C01322_AY;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01346_Aw;
import net.badlion.a.C01362_BL;
import net.badlion.a.C01363_BM;
import net.badlion.a.C01365_BO;
import net.badlion.a.C01366_BP;
import net.badlion.a.C01367_BQ;
import net.badlion.a.C01368_BR;
import net.badlion.a.C01369_BS;
import net.badlion.a.C01370_BT;
import net.badlion.a.C01371_BU;
import net.badlion.a.C01372_BV;
import net.badlion.a.C01400_Bx;
import net.badlion.a.C01437_Ch;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C03379_aNN;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C06966_az;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C01361_BK
extends C01310_AM<C01361_BK> {
    protected MutableBoolean enabled;

    public C01361_BK(C02804_aCV c02804_aCV) {
        Object object;
        Object object2;
        if (c02804_aCV.brw() == C03374_aNI.BLC_NAMETAG_ICON) {
            object2 = new C06966_az(c02804_aCV.isActive());
            object2.a(true, C01883_LC.b("The BLC Icon will always be active if you have no other icon enabled!", new Object[0]));
            this.enabled = object2;
        } else if (c02804_aCV.isLocked()) {
            object2 = new C06966_az(c02804_aCV.isActive());
            object2.a(false, C01883_LC.b("Re-subscribe to Premium to regain access to these cosmetics", new Object[0]));
            this.enabled = object2;
        } else {
            this.enabled = new MutableBoolean(c02804_aCV.isActive());
        }
        object2 = C05125_db.getInstance().eY();
        C01346_Aw c01346_Aw = new C01346_Aw(this.enabled, arg_0 -> C01361_BK.a(c02804_aCV, (C02807_aCY)object2, arg_0));
        if (this.enabled instanceof C06966_az && ((C06966_az)((Object)(object = (C06966_az)this.enabled))).bBv() && ((C06966_az)((Object)object)).getForceReason() != null) {
            c01346_Aw.y((C06310_zu<?>)new C01730_II(((C06966_az)((Object)object)).getForceReason(), new String[0]).a(C01731_IJ.N02504_a.DOWN));
        }
        object = C01361_BK.D(c02804_aCV);
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        c06310_zuArray[0] = ((C06309_zt)new C06309_zt().bT("new-cosmetic-element-row")).d(new C06310_zu[]{((C01322_AY)new C01322_AY(c02804_aCV.getModColor()).bJ(true).i(c02797_aCO -> {
            c02804_aCV.awr();
            C05125_db.getInstance().eY().P(c02804_aCV);
        }).bj(!c02804_aCV.brr())).bT("cosmetics-store-menu-element-header-color"), ((C01331_Ah)new C01331_Ah(c02804_aCV.getName()).N(true)).bT("new-cosmetics-menu-element-header-title"), ((C01300_AC)((C06310_zu)((C01300_AC)new C01300_AC("cosmetics-menu-cosmetic-settings", object != null ? ((C01437_Ch)object).getTexture() : C05272_gP.vv).f(() -> C01361_BK.a((C01437_Ch)object, c02804_aCV))).b(C01328_Ae.N02077_a.BOTH)).bj(object == null)).bT("cosmetics-store-menu-element-header-btn")});
        c06310_zuArray[1] = new C01400_Bx(c02804_aCV).bN(c02804_aCV.brw() == C03374_aNI.AURA).bT("new-cosmetics-store-menu-element-preview");
        C06310_zu[] c06310_zuArray2 = new C06310_zu[1];
        c06310_zuArray2[0] = c01346_Aw.g(c02804_aCV::isActive).bT("new-cosmetic-element-toggle");
        c06310_zuArray[2] = ((C06309_zt)new C06309_zt().bT("new-cosmetic-element-row")).d(c06310_zuArray2);
        ((C01361_BK)this.bT("new-cosmetics-element")).d(c06310_zuArray);
    }

    private static C01437_Ch D(C02804_aCV c02804_aCV) {
        C03379_aNN c03379_aNN = C05125_db.getInstance().eY().a(c02804_aCV.brL());
        C01437_Ch c01437_Ch = null;
        switch (c02804_aCV.brw()) {
            case CAPE: {
                c01437_Ch = new C01362_BL(c02804_aCV);
                break;
            }
            case BANDANA: {
                c01437_Ch = new C01365_BO(c02804_aCV);
                break;
            }
            case MASK: 
            case NOSE: 
            case EYES: {
                c01437_Ch = new C01366_BP(c02804_aCV);
                break;
            }
            case SHIELD: {
                c01437_Ch = new C01367_BQ(c02804_aCV);
                break;
            }
            case BOW: {
                c01437_Ch = new C01368_BR(c02804_aCV);
                break;
            }
            case PLAYER_PET: 
            case PET: {
                c01437_Ch = new C01369_BS(c02804_aCV);
                break;
            }
            case BOOTS: {
                if (c03379_aNN.bHE()) {
                    c01437_Ch = new C01370_BT(c03379_aNN);
                    break;
                }
                if (!c02804_aCV.brs()) break;
                c01437_Ch = new C01371_BU(c02804_aCV);
                break;
            }
            case ARM_BAND: {
                c01437_Ch = new C01372_BV(c02804_aCV);
                break;
            }
            default: {
                if (!c02804_aCV.brs()) break;
                c01437_Ch = new C01363_BM(c02804_aCV);
            }
        }
        return c01437_Ch;
    }

    private static /* synthetic */ void a(C01437_Ch c01437_Ch, C02804_aCV c02804_aCV) {
        c01437_Ch.accept(c02804_aCV);
    }

    private static /* synthetic */ void a(C02804_aCV c02804_aCV, C02807_aCY c02807_aCY, MutableBoolean mutableBoolean) {
        c02804_aCV.setActive(mutableBoolean.booleanValue());
        if (mutableBoolean.booleanValue()) {
            c02807_aCY.b(c02804_aCV, null);
        } else {
            c02807_aCY.a(c02804_aCV, (C07049_cx<Boolean>)null);
        }
    }
}

