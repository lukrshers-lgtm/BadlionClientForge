/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3dc
 */
package net.badlion.clientcommon.util;

import net.badlion.a.BetterFramesConfig;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02470_WG;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02552_Xj;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06978_bK;
import net.badlion.clientcommon.util.C07019_bz;
import org.joml.Vector3dc;

public class C07018_by {
    private static final boolean cHl = C05125_db.getInstance().fr().is1_12AndUp();
    private static final boolean aUx = C05125_db.getInstance().fr().is1_17AndUp();

    public static boolean ak(C02367_UJ c02367_UJ) {
        C05125_db c05125_db = C05125_db.getInstance();
        C02608_Ym c02608_Ym = c05125_db.getWrapper().getActiveModProfile();
        if (c02608_Ym.getBetterframesConfig().getOcclusionCulling() == BetterFramesConfig.N06440_f.OFF) {
            return false;
        }
        if (C02470_WG.aig()) {
            return false;
        }
        C02749_aBT c02749_aBT = c05125_db.fr();
        if (c02749_aBT.is1_7()) {
            return false;
        }
        if (c02749_aBT.is1_18AndUp() && c02608_Ym.getShaders().isEnabled()) {
            return false;
        }
        boolean bl = c02367_UJ.WP();
        if (bl && !c02367_UJ.WQ() || c02367_UJ.Xe() || c02367_UJ.Xa()) {
            Object object;
            C02444_Vh c02444_Vh = c02367_UJ.Xf();
            if (c02444_Vh != null && (object = c02444_Vh.aaO()) != null && object.ej("CustomModelData")) {
                return false;
            }
            object = c02367_UJ.XG();
            if (bl) {
                object = object.C(0.3, 0.3, 0.3);
                if (!cHl) {
                    object = object.B(0.0, 1.8, 0.0);
                }
                if (aUx) {
                    object = object.C(0.3, 0.3, 0.3);
                }
            }
            boolean bl2 = C05125_db.minecraft.getRenderManager().a((C02552_Xj)object);
            boolean bl3 = c02367_UJ.XL();
            c02367_UJ.dz(bl2);
            return C07018_by.a(c02367_UJ, (C02552_Xj)object, !bl3 && bl2);
        }
        return false;
    }

    private static boolean a(C02367_UJ c02367_UJ, C02552_Xj c02552_Xj, boolean bl) {
        boolean bl2 = false;
        C06978_bK c06978_bK = c02367_UJ.XM();
        if (c06978_bK == null) {
            c06978_bK = new C06978_bK();
            c02367_UJ.a(c06978_bK);
            bl2 = true;
        }
        if (!bl2 && c06978_bK.hD(bl)) {
            return true;
        }
        if (!c06978_bK.bCK()) {
            Vector3dc vector3dc = C05125_db.ja.aff();
            double d2 = vector3dc.x();
            double d3 = vector3dc.y();
            double d4 = vector3dc.z();
            c02552_Xj = c02552_Xj.D(-d2, -d3, -d4);
            c06978_bK.start();
            C07018_by.e(c02552_Xj);
            c06978_bK.end();
        }
        return false;
    }

    public static void update() {
        C05125_db.minecraft.q(new C07019_bz());
    }

    private static void e(C02552_Xj c02552_Xj) {
        C05125_db.iW.adT();
        C05125_db.iW.aek();
        C05125_db.iW.dM(false);
        C05125_db.iW.b(false, false, false, false);
        C02496_Wg c02496_Wg = C05125_db.ja;
        double d2 = c02552_Xj.ajf();
        double d3 = c02552_Xj.ajg();
        double d4 = c02552_Xj.ajh();
        double d5 = c02552_Xj.aji();
        double d6 = c02552_Xj.ajj();
        double d7 = c02552_Xj.ajk();
        c02496_Wg.a(8, C02496_Wg.N03373_a.POSITION);
        c02496_Wg.A(d5, d6, d7).endVertex();
        c02496_Wg.A(d5, d6, d4).endVertex();
        c02496_Wg.A(d2, d6, d7).endVertex();
        c02496_Wg.A(d2, d6, d4).endVertex();
        c02496_Wg.A(d2, d3, d7).endVertex();
        c02496_Wg.A(d2, d3, d4).endVertex();
        c02496_Wg.A(d2, d6, d4).endVertex();
        c02496_Wg.A(d2, d3, d4).endVertex();
        c02496_Wg.A(d5, d6, d4).endVertex();
        c02496_Wg.A(d5, d3, d4).endVertex();
        c02496_Wg.A(d5, d6, d7).endVertex();
        c02496_Wg.A(d5, d3, d7).endVertex();
        c02496_Wg.A(d2, d6, d7).endVertex();
        c02496_Wg.A(d2, d3, d7).endVertex();
        c02496_Wg.A(d2, d3, d7).endVertex();
        c02496_Wg.A(d5, d3, d7).endVertex();
        c02496_Wg.A(d2, d3, d4).endVertex();
        c02496_Wg.A(d5, d3, d4).endVertex();
        c02496_Wg.RI();
        C05125_db.iW.b(true, true, true, true);
        C05125_db.iW.dM(true);
        C05125_db.iW.aej();
        C05125_db.iW.adU();
    }
}

