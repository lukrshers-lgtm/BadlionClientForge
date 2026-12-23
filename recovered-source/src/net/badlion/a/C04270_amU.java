/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import java.util.Optional;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04569_asB;
import net.badlion.a.C05125_db;
import net.badlion.a.C05228_fY;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C07002_bi;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class C04270_amU
extends C04054_aiQ {
    private static final double bzg = 0.02;

    @C04045_aiH
    private void b(C05228_fY c05228_fY) {
        boolean bl;
        if (C05125_db.minecraft.UQ() == null) {
            return;
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (!c02374_UQ.lL()) {
            return;
        }
        C02444_Vh c02444_Vh = c02374_UQ.YL();
        if (c02444_Vh == null || c02444_Vh.isEmpty()) {
            return;
        }
        Optional<C02425_VO> optional = c02444_Vh.aaP();
        if (!optional.isPresent()) {
            return;
        }
        C02425_VO c02425_VO = optional.get();
        boolean bl2 = bl = c02425_VO.ek("ethermerge") == 1;
        if (!bl) {
            return;
        }
        int n = 57 + c02425_VO.ek("tuned_transmission");
        Vector3dc vector3dc = C04270_amU.fJ(n);
        if (vector3dc == null) {
            return;
        }
        this.a((int)Math.floor(vector3dc.x()), (int)Math.floor(vector3dc.y()), (int)Math.floor(vector3dc.z()), C04054_aiQ.getSkyblockAddons());
    }

    public static Vector3dc fJ(int n) {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        Vector3d vector3d = c02374_UQ.WN().normalize(C07002_bi.bBT()).mul(0.02);
        Vector3dc vector3dc = C04569_asB.bbf();
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        for (double d2 = 0.0; d2 < (double)n; d2 += 0.02) {
            if (n2 == (int)Math.floor((vector3dc = vector3dc.add((Vector3dc)vector3d, C07002_bi.bBT())).x()) && n3 == (int)Math.floor(vector3dc.y()) && n4 == (int)Math.floor(vector3dc.z())) continue;
            n2 = (int)Math.floor(vector3dc.x());
            n3 = (int)Math.floor(vector3dc.y());
            n4 = (int)Math.floor(vector3dc.z());
            C02541_XY c02541_XY = c02599_Yd.k(C05125_db.minecraft.Vs().T(n2, n3, n4));
            if (c02541_XY == null || c02541_XY.alX().akL()) continue;
            return vector3dc;
        }
        return null;
    }

    private void a(int n, int n2, int n3, C04083_ait c04083_ait) {
        C02541_XY c02541_XY;
        C02541_XY c02541_XY2;
        C06908_U c06908_U = c04083_ait.etherwarpOverlayAllowed.Ay();
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        C02541_XY c02541_XY3 = c02599_Yd.k(C05125_db.minecraft.Vs().T(n, n2, n3));
        if (c02541_XY3 != null && (!c02541_XY3.amo() || c02541_XY3.amC())) {
            c06908_U = c04083_ait.etherwarpOverlayDenied.Ay();
        }
        if ((c02541_XY2 = c02599_Yd.k(C05125_db.minecraft.Vs().T(n, n2 + 1, n3))) != null && c02541_XY2.amo() && !c02541_XY2.amC()) {
            c06908_U = c04083_ait.etherwarpOverlayDenied.Ay();
        }
        if ((c02541_XY = c02599_Yd.k(C05125_db.minecraft.Vs().T(n, n2 + 2, n3))) != null && c02541_XY.amo() && !c02541_XY.amC()) {
            c06908_U = c04083_ait.etherwarpOverlayDenied.Ay();
        }
        C05125_db.iW.aea();
        C05125_db.iW.aeo();
        C05125_db.iW.adU();
        C05125_db.iW.aea();
        C05125_db.iW.n(770, 771, 1, 0);
        C05125_db.iW.aet();
        Vector3d vector3d = C07002_bi.l(C05125_db.ja.aff());
        C05125_db.iW.b((Vector3dc)vector3d.negate());
        C02496_Wg c02496_Wg = C05125_db.ja;
        C06910_W.a(c06908_U);
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION);
        c02496_Wg.A((double)n - 0.01, (double)n2 - 0.01, (double)n3 - 0.01).endVertex();
        c02496_Wg.A((double)n - 0.01, (double)n2 - 0.01, (double)n3 + 1.01).endVertex();
        c02496_Wg.A((double)n - 0.01, (double)n2 + 1.01, (double)n3 + 1.01).endVertex();
        c02496_Wg.A((double)n - 0.01, (double)n2 + 1.01, (double)n3 - 0.01).endVertex();
        c02496_Wg.A((double)n - 0.01, (double)n2 - 0.01, (double)n3 + 1.01).endVertex();
        c02496_Wg.A((double)n - 0.01, (double)n2 - 0.01, (double)n3 - 0.01).endVertex();
        c02496_Wg.A((double)n + 1.01, (double)n2 - 0.01, (double)n3 - 0.01).endVertex();
        c02496_Wg.A((double)n + 1.01, (double)n2 - 0.01, (double)n3 + 1.01).endVertex();
        c02496_Wg.A((double)n - 0.01, (double)n2 - 0.01, (double)n3 - 0.01).endVertex();
        c02496_Wg.A((double)n - 0.01, (double)n2 + 1.01, (double)n3 - 0.01).endVertex();
        c02496_Wg.A((double)n + 1.01, (double)n2 + 1.01, (double)n3 - 0.01).endVertex();
        c02496_Wg.A((double)n + 1.01, (double)n2 - 0.01, (double)n3 - 0.01).endVertex();
        c02496_Wg.A((double)n + 1.01, (double)n2 - 0.01, (double)n3 + 1.01).endVertex();
        c02496_Wg.A((double)n + 1.01, (double)n2 - 0.01, (double)n3 - 0.01).endVertex();
        c02496_Wg.A((double)n + 1.01, (double)n2 + 1.01, (double)n3 - 0.01).endVertex();
        c02496_Wg.A((double)n + 1.01, (double)n2 + 1.01, (double)n3 + 1.01).endVertex();
        c02496_Wg.A((double)n + 1.01, (double)n2 + 1.01, (double)n3 + 1.01).endVertex();
        c02496_Wg.A((double)n + 1.01, (double)n2 + 1.01, (double)n3 - 0.01).endVertex();
        c02496_Wg.A((double)n - 0.01, (double)n2 + 1.01, (double)n3 - 0.01).endVertex();
        c02496_Wg.A((double)n - 0.01, (double)n2 + 1.01, (double)n3 + 1.01).endVertex();
        c02496_Wg.A((double)n + 1.01, (double)n2 - 0.01, (double)n3 + 1.01).endVertex();
        c02496_Wg.A((double)n + 1.01, (double)n2 + 1.01, (double)n3 + 1.01).endVertex();
        c02496_Wg.A((double)n - 0.01, (double)n2 + 1.01, (double)n3 + 1.01).endVertex();
        c02496_Wg.A((double)n - 0.01, (double)n2 - 0.01, (double)n3 + 1.01).endVertex();
        c02496_Wg.RI();
        C05125_db.iW.aeu();
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C05125_db.iW.aeb();
        C05125_db.iW.adU();
        C05125_db.iW.aen();
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && C04054_aiQ.getSkyblockAddons().showEtherwarpOverlay.isTrue();
    }
}

