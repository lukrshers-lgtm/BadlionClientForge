/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.Map;
import java.util.UUID;
import net.badlion.a.C01299_AB;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01576_FN;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02748_aBS;
import net.badlion.a.C04843_axK;
import net.badlion.a.C04849_axQ;
import net.badlion.a.C04850_axR;
import net.badlion.a.C04851_axS;
import net.badlion.a.C04852_axT;
import net.badlion.a.C04899_ayN;
import net.badlion.a.C04900_ayO;
import net.badlion.a.C04933_ayv;
import net.badlion.a.C04934_ayw;
import net.badlion.a.C04936_ayy;
import net.badlion.a.C05125_db;
import net.badlion.a.C05794_qH;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C06943_ac;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C04893_ayH
extends C05794_qH {
    private final C06309_zt coa;
    private final C04851_axS waypoint;
    private final C04852_axT cob;
    private final Runnable buQ;
    private UUID coc = null;

    public C04893_ayH(C04851_axS c04851_axS, C04852_axT c04852_axT, Runnable runnable) {
        super(false);
        this.waypoint = c04851_axS;
        this.cob = c04852_axT;
        this.buQ = runnable;
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        c06310_zuArray[0] = ((C01325_Ab)new C01325_Ab().c("popup-menu-header", "lite-popup-menu-header")).d(new C06310_zu[]{new C01331_Ah(this.getTitle()).c("popup-menu-header-title", "lite-popup-menu-header-title"), new C01299_AB("lite-popup-menu").f(() -> {
            this.close(true);
            runnable.run();
        })});
        this.coa = (C06309_zt)new C06309_zt().c("popup-menu-anchor", "lite-popup-menu-anchor");
        c06310_zuArray[1] = this.coa;
        c06310_zuArray[2] = ((C01325_Ab)new C01325_Ab().c("popup-menu-footer", "lite-popup-menu-footer")).d(new C06310_zu[]{((C01312_AO)new C01312_AO(C01883_LC.b("Close", new Object[0])).f(() -> {
            this.close(true);
            runnable.run();
        })).c("popup-menu-btn", "lite-popup-menu-btn")});
        Object t = ((C01325_Ab)new C01325_Ab().c("popup-menu", "lite-popup-menu")).d(c06310_zuArray);
        this.p((C06310_zu<?>)t);
        this.bQ("waypoints-edit-waypoint-visual-menu");
        this.init();
        this.bmR();
        this.aG(false);
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    private String getTitle() {
        boolean bl;
        boolean bl2 = this.waypoint == null && this.cob != null;
        boolean bl3 = bl = this.waypoint == null && this.cob == null;
        if (bl2) {
            return C01883_LC.b("Edit Waypoint Group", new Object[0]);
        }
        if (bl) {
            return C01883_LC.b("Edit Default Settings", new Object[0]);
        }
        return C01883_LC.b("Edit Waypoint", new Object[0]);
    }

    private void bmR() {
        Object object;
        C04850_axR c04850_axR;
        boolean bl2;
        for (C06310_zu<?> c06310_zu : this.coa.getChildren()) {
            c06310_zu.rE();
        }
        this.coa.Bi();
        this.bmU();
        C04843_axK c04843_axK = C05125_db.getInstance().getActiveModProfile().getWaypoints();
        boolean bl3 = this.waypoint == null && this.cob != null;
        boolean bl4 = bl2 = this.waypoint == null && this.cob == null;
        C04850_axR c04850_axR2 = bl2 ? c04843_axK.blH() : (c04850_axR = bl3 ? this.cob.bmn() : this.waypoint.bmn());
        C04849_axQ c04849_axQ = bl2 ? null : (bl3 ? this.cob.bmy() : this.waypoint.bmq());
        C02585_YP c02585_YP = new C02585_YP(c04843_axK, 600.0f);
        if (!bl2) {
            object = c02585_YP.fg(C01883_LC.b("Override Settings", new Object[0]));
            if (bl3) {
                ((C02587_YR)object).fh(C01883_LC.b("By default waypoint groups copy the visual settings", new Object[0]));
                ((C02587_YR)object).fh(C01883_LC.b("from the global default.", new Object[0]));
            } else {
                ((C02587_YR)object).fh(C01883_LC.b("By default waypoints copy the settings from the group.", new Object[0]));
            }
            if (!bl3) {
                ((C02587_YR)object).a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Overwrite Waypoint's Render When", new Object[0]), new MutableBoolean(c04849_axQ != null), mutableBoolean -> {
                    if (mutableBoolean.isTrue()) {
                        this.waypoint.a(this.cob.bmy().blZ());
                    } else {
                        this.waypoint.a((C04849_axQ)null);
                    }
                    this.waypoint.bms();
                    this.bmR();
                })});
            }
            ((C02587_YR)object).a(new C02584_YO[]{new C02657_Zi(bl3 ? C01883_LC.b("Overwrite Waypoint Group's Visual Settings", new Object[0]) : C01883_LC.b("Overwrite Waypoint's Visual Settings", new Object[0]), new MutableBoolean(c04850_axR != null), mutableBoolean -> {
                C04850_axR c04850_axR = null;
                if (mutableBoolean.isTrue()) {
                    c04850_axR = bl3 ? C05125_db.getInstance().getActiveModProfile().getWaypoints().blH().bma() : this.cob.bmw().bma();
                }
                if (bl3) {
                    this.cob.a(c04850_axR);
                    this.cob.bms();
                } else {
                    this.waypoint.a(c04850_axR);
                    this.waypoint.bms();
                }
                this.bmR();
            })});
        }
        if (c04849_axQ != null) {
            object = c02585_YP.fg(C01883_LC.b("Render When", new Object[0]));
            for (C04934_ayw iterator : C04934_ayw.values()) {
                if (!iterator.shouldShowSetting(c04849_axQ)) continue;
                ((C02587_YR)object).a(iterator.buildOption(c04849_axQ, this.J(this::bmR)));
            }
        }
        if (c04850_axR != null) {
            if (bl2 || bl3 && this.cob.bmx() == C04936_ayy.ORDERED_LINES) {
                object = c02585_YP.fg(C01883_LC.b("Ordered Waypoint Options", new Object[0]));
                C02584_YO[] c02584_YOArray = new C02584_YO[1];
                c02584_YOArray[0] = new C02654_Zf<C04933_ayv>(C01883_LC.b("Line Start", new Object[0]), c04850_axR.bmm(), C04933_ayv.values(), this.e(c04850_axR::a));
                ((C02587_YR)object).a(c02584_YOArray);
            }
            object = c02585_YP.fg(C01883_LC.b("Visual Options", new Object[0]));
            ((C02587_YR)object).a(new C02659_Zk(C01883_LC.b("Waypoint Color", new Object[0]), c04850_axR.getColor(), this.bmS()), new C02657_Zi(C01883_LC.b("Box Block", new Object[0]), c04850_axR.bme(), this.bmS()), new C02657_Zi(C01883_LC.b("Text Marker", new Object[0]), c04850_axR.bml(), this.e(mutableBoolean -> this.bmR())));
            if (c04850_axR.bml().isTrue()) {
                ((C02587_YR)object).a(new C02659_Zk(C01883_LC.b("Background Color", new Object[0]), c04850_axR.Ic(), this.bmS()).a(c04850_axR.bmb(), this.bmS()), new C02659_Zk(C01883_LC.b("Text Color", new Object[0]), c04850_axR.getTextColor(), this.bmS()), new C02657_Zi(C01883_LC.b("Badlion Font", new Object[0]), c04850_axR.iG(), this.bmS()));
            }
            ((C02587_YR)object).a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Show Beam", new Object[0]), c04850_axR.bmc(), this.e(mutableBoolean -> this.bmR()))});
            if (c04850_axR.bmc().isTrue()) {
                C02584_YO[] c02584_YOArray = new C02584_YO[2];
                c02584_YOArray[0] = new C02657_Zi(C01883_LC.b("Beam To Bedrock", new Object[0]), c04850_axR.bmd(), this.bmS());
                c02584_YOArray[1] = new C02654_Zf<C04843_axK.N06148_b>(C01883_LC.b("Beam Mode", new Object[0]), c04850_axR.blU(), C04843_axK.N06148_b.values(), this.e(c04850_axR::b));
                ((C02587_YR)object).a(c02584_YOArray);
            }
            C02587_YR c02587_YR = c02585_YP.fg(C01883_LC.b("Integrations", new Object[0]));
            c02587_YR.a(new C02584_YO[]{new C02659_Zk(C01883_LC.b("Direction Mod Marker", new Object[0]), c04850_axR.bmg(), this.bmS()).a(c04850_axR.bmf(), this.e(bl -> this.bmR()))});
            if (c04850_axR.bmf().isTrue()) {
                C02584_YO[] c02584_YOArray = new C02584_YO[1];
                c02584_YOArray[0] = new C02654_Zf<C02748_aBS>(C01883_LC.b("Direction Mod Marker Type", new Object[0]), c04850_axR.bmh(), C02748_aBS.values(), this.e(c04850_axR::c));
                c02587_YR.a(c02584_YOArray);
            }
            c02587_YR.a(new C02584_YO[]{new C02659_Zk(C01883_LC.b("Minimap Mod Marker", new Object[0]), c04850_axR.bmj(), this.bmS()).a(c04850_axR.bmi(), this.e(bl -> this.bmR()))});
            if (c04850_axR.bmi().isTrue()) {
                C02584_YO[] c02584_YOArray = new C02584_YO[1];
                c02584_YOArray[0] = new C02654_Zf<C02748_aBS>(C01883_LC.b("Minimap Mod Marker Type", new Object[0]), c04850_axR.bmk(), C02748_aBS.values(), this.e(c04850_axR::d));
                c02587_YR.a(c02584_YOArray);
            }
        }
        object = c02585_YP.r(c04843_axK);
        for (Map.Entry entry : object.entrySet()) {
            C01576_FN c01576_FN = new C01576_FN(c04843_axK, null, (String)entry.getKey(), 600.0f);
            for (Map.Entry entry2 : ((Map)entry.getValue()).entrySet()) {
                c01576_FN.a((String)entry2.getValue(), (C06310_zu)entry2.getKey());
            }
            this.coa.y(c01576_FN);
            c01576_FN.k(this);
        }
        this.coa.Bl();
    }

    private <T> C07049_cx<T> bmS() {
        boolean bl = this.waypoint == null && this.cob != null;
        boolean bl2 = this.waypoint == null && this.cob == null;
        return object -> {
            if (bl) {
                this.cob.bms();
            } else if (!bl2) {
                this.waypoint.bms();
            }
        };
    }

    private Runnable J(Runnable runnable) {
        boolean bl = this.waypoint == null && this.cob != null;
        boolean bl2 = this.waypoint == null && this.cob == null;
        return () -> {
            runnable.run();
            if (bl) {
                this.cob.bms();
            } else if (!bl2) {
                this.waypoint.bms();
            }
        };
    }

    private <T> C07049_cx<T> e(C06943_ac<T> c06943_ac) {
        boolean bl = this.waypoint == null && this.cob != null;
        boolean bl2 = this.waypoint == null && this.cob == null;
        return object -> {
            c06943_ac.accept(object);
            if (bl) {
                this.cob.bms();
            } else if (!bl2) {
                this.waypoint.bms();
            }
        };
    }

    @Override
    public void close(boolean bl) {
        super.close(bl);
        this.bmT();
    }

    private void bmT() {
        if (this.coc != null) {
            if (this.waypoint != null && this.waypoint instanceof C04899_ayN) {
                ((C04899_ayN)this.waypoint).F(this.coc);
            }
            if (this.cob != null && this.cob instanceof C04900_ayO) {
                ((C04900_ayO)this.cob).F(this.coc);
            }
        }
    }

    private void bmU() {
        this.bmT();
        if (this.waypoint != null && this.waypoint instanceof C04899_ayN) {
            this.coc = ((C04899_ayN)this.waypoint).M(() -> C05125_db.jp.b(this::bmR, 0L));
        }
        if (this.cob != null && this.cob instanceof C04900_ayO) {
            this.coc = ((C04900_ayO)this.cob).e((Boolean bl) -> C05125_db.jp.b(this::bmR, 0L));
        }
    }
}

