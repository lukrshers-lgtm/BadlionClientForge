/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector3f
 */
package net.badlion.a;

import java.util.EnumSet;
import java.util.List;
import net.badlion.a.C01888_LH;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02379_UV;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02491_Wb;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02717_aAo;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02839_aDD;
import net.badlion.a.C02851_aDP;
import net.badlion.a.C02862_aDa;
import net.badlion.a.C02875_aDn;
import net.badlion.a.C02991_aFx;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C03379_aNN;
import net.badlion.a.C03446_aOb;
import net.badlion.a.C03906_afb;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.hooks.C06405_m;
import net.badlion.clientcommon.util.C06920_aF;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3f;

public class C02838_aDC {
    private static final Logger LOGGER = LogManager.getLogger(C02838_aDC.class);
    private C02491_Wb Xf;
    private C02491_Wb akK;
    private final Vector3f cve = new Vector3f();

    public void a(C02862_aDa c02862_aDa, C02491_Wb c02491_Wb, C02804_aCV c02804_aCV, List<C02804_aCV> list) {
        boolean bl;
        float f2;
        Object object;
        C03379_aNN c03379_aNN = C05125_db.getInstance().eY().a(c02804_aCV.brv(), C03374_aNI.PLAYER_PET);
        if (c03379_aNN == null) {
            LOGGER.error("Mini Me Renderer cosmetic data is null {}", (Object)c02804_aCV);
            return;
        }
        C02875_aDn.N03815_b n03815_b = C02875_aDn.N03815_b.RIGHT;
        C02875_aDn.N03814_a n03814_a = C02875_aDn.N03814_a.SHOULDER;
        String string = "";
        float f3 = 1.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        C02875_aDn c02875_aDn = c02804_aCV.brH();
        if (c02875_aDn != null) {
            n03815_b = c02875_aDn.bux();
            n03814_a = c02875_aDn.buy();
            string = c02875_aDn.buz();
            f3 = c02875_aDn.buB();
            f4 = c02875_aDn.bpp();
            f5 = c02875_aDn.bpq();
            f6 = c02875_aDn.bpr();
        }
        boolean bl2 = c02862_aDa.btG();
        C02804_aCV c02804_aCV2 = null;
        for (C02804_aCV c02804_aCV3 : list) {
            if (c02804_aCV3.brw() != C03374_aNI.PET) continue;
            c02804_aCV2 = c02804_aCV3;
            break;
        }
        if (c02804_aCV2 != null) {
            object = c02804_aCV2.brH().bux();
            n03815_b = object == C02875_aDn.N03815_b.LEFT ? C02875_aDn.N03815_b.RIGHT : C02875_aDn.N03815_b.LEFT;
        }
        object = this.cve;
        C02851_aDP.a(object, c02862_aDa, n03814_a, n03815_b, f4, f5, f6, bl2);
        float f7 = object.x;
        float f8 = object.y;
        float f9 = object.z;
        if (c02862_aDa.bta()) {
            f8 -= 0.03f;
        }
        if (c02862_aDa.lL()) {
            f8 += 0.05f;
        }
        C06920_aF.glPushMatrix();
        if (c02862_aDa.cB()) {
            c02491_Wb.a(C02491_Wb.N03367_a.BIPED_HEAD, 0.0625f);
            if (n03814_a != C02875_aDn.N03814_a.HEAD) {
                f8 -= 0.25f;
                f7 += n03815_b == C02875_aDn.N03815_b.RIGHT ? -0.2f : 0.2f;
            }
        }
        C06920_aF.glPushMatrix();
        C03446_aOb c03446_aOb = c03379_aNN.bHz();
        float f10 = n03815_b == C02875_aDn.N03815_b.RIGHT || n03814_a == C02875_aDn.N03814_a.HEAD ? c03446_aOb.bpp() : -c03446_aOb.bpp();
        float f11 = -c03446_aOb.bpq();
        float f12 = f2 = n03815_b == C02875_aDn.N03815_b.RIGHT || n03814_a == C02875_aDn.N03814_a.HEAD ? c03446_aOb.bpr() : -c03446_aOb.bpr();
        if (!bl2 && n03814_a == C02875_aDn.N03814_a.HEAD) {
            C06920_aF.glRotatef(c02862_aDa.bto() - c02862_aDa.bti(), 0.0f, 1.0f, 0.0f);
            C06920_aF.glRotatef(c02862_aDa.btp(), 1.0f, 0.0f, 0.0f);
        }
        C06920_aF.glTranslatef(f10, f11, f2);
        C06920_aF.glTranslatef(f7, f8, f9);
        C06920_aF.glRotatef(180.0f, 0.0f, 0.0f, 1.0f);
        C06920_aF.glRotatef(180.0f, 0.0f, 1.0f, 0.0f);
        C06920_aF.glRotatef(-90.0f, 1.0f, 0.0f, 0.0f);
        C06920_aF.glScaled(c03446_aOb.getScale(), c03446_aOb.getScale(), c03446_aOb.getScale());
        if (bl2) {
            C06920_aF.glScaled(1.5, 1.5, 1.5);
        }
        C06920_aF.glScaled(0.1, 0.1, 0.1);
        float f13 = C05125_db.minecraft.Vt() ? C05125_db.minecraft.VU() : C05125_db.minecraft.US().akf();
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        C02374_UQ c02374_UQ = c02599_Yd == null ? null : c02599_Yd.q(c02862_aDa.bsW());
        float f14 = 0.0f;
        float f15 = 0.0f;
        float f16 = 0.0f;
        float f17 = 0.0f;
        float f18 = 0.0f;
        float f19 = 0.0f;
        int n = 0;
        boolean bl3 = false;
        boolean bl4 = false;
        boolean bl5 = c02875_aDn.buv();
        if (c02374_UQ != null && bl5) {
            f14 = c02374_UQ.cd(f13);
            f16 = c02374_UQ.bZ(f13);
            f17 = c02374_UQ.cb(f13);
            f18 = c02374_UQ.cc(f13);
            f19 = (float)c02374_UQ.Xd() + f13;
            f15 = (float)c02374_UQ.Yt().lengthSquared();
            n = (int)c02374_UQ.Yv();
            bl3 = c02374_UQ.Yw();
            bl4 = c02862_aDa.lL();
        }
        float f20 = C02839_aDD.cvy ? 0.0f : c02862_aDa.bto() - c02862_aDa.bti();
        float f21 = c02862_aDa.btp();
        boolean bl6 = bl = c02804_aCV.brH().buA() != null;
        C02474_WK c02474_WK = C02839_aDD.cvy || bl ? (bl ? c02804_aCV.brH().buA().blw() : C05125_db.getInstance().fo().Q(C05125_db.minecraft.lT().getPlayerUUID())) : C05125_db.jd.dY(c02862_aDa.bsX());
        boolean bl7 = c02862_aDa.bpy();
        if (c02474_WK == null) {
            c02474_WK = bl7 ? C05125_db.jl.bAe() : C05125_db.jl.eN();
        } else if (bl) {
            bl7 = c02804_aCV.brH().buA().bpb() == C02717_aAo.N03624_a.slim;
        }
        C05125_db.minecraft.UN().q(c02474_WK);
        C06920_aF.glPushMatrix();
        C06920_aF.glRotatef(-90.0f, 1.0f, 0.0f, 0.0f);
        C06920_aF.glTranslatef(0.0f, -3.0f, 0.0f);
        C06920_aF.glScalef(2.0f, 2.0f, 2.0f);
        if (this.Xf == null) {
            this.Xf = C05125_db.jd.g(0.0f, false);
            this.akK = C05125_db.jd.g(0.0f, true);
        }
        C05125_db.iW.aep();
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C05125_db.iW.aea();
        C05125_db.iW.n(770, 771, 1, 0);
        C02991_aFx.a(f17, f18, f19, f20, f21, 0.0625f, EnumSet.allOf(C02379_UV.class), true, false, bl4, !C02839_aDD.cvy, f16, f15, n, bl3, bl7 ? this.akK : this.Xf, f14);
        C06920_aF.glPopMatrix();
        C06920_aF.glPopMatrix();
        if (string != null && !string.isEmpty() && c02862_aDa.dH() && (!c02862_aDa.cB() || C05125_db.getInstance().getActiveModProfile().getBetterframesConfig().getHideNameTagsInEmotes().isFalse())) {
            C01888_LH.f(c02862_aDa.bsW());
            this.a(c02875_aDn.buD(), c02862_aDa, f3, f7, f8, f9);
            C01888_LH.f(null);
        }
        C06920_aF.glPopMatrix();
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
    }

    private void a(C02555_Xm c02555_Xm, C02862_aDa c02862_aDa, float f2, float f3, float f4, float f5) {
        C03906_afb c03906_afb = C05125_db.getInstance().getWrapper().getActiveModProfile().getNameTags();
        if (c03906_afb.o(null) || c02862_aDa.lL() || C06405_m.apd) {
            return;
        }
        C06920_aF.glPushMatrix();
        C06920_aF.glTranslatef(f3, f4 - 0.65f, f5);
        C06920_aF.glRotatef(-c02862_aDa.bti(), 0.0f, 1.0f, 0.0f);
        C06920_aF.glRotatef(C05125_db.minecraft.getRenderManager().getPlayerViewY(), 0.0f, 1.0f, 0.0f);
        C06920_aF.glRotatef(C05125_db.minecraft.getRenderManager().getPlayerViewX(), 1.0f, 0.0f, 0.0f);
        int n = C05125_db.minecraft.getGameSettings().ahg();
        C02749_aBT c02749_aBT = C05125_db.getInstance().fr();
        if (!c02749_aBT.is1_14() || !c02749_aBT.is1_16AndUp() || n != 2) {
            C06920_aF.glRotatef(180.0f, 0.0f, 1.0f, 0.0f);
        }
        float f6 = 0.015f * f2;
        C06920_aF.glScaled(f6, f6, f6);
        C05125_db.iW.adX();
        C05125_db.iW.dM(false);
        C05125_db.iW.aea();
        C05125_db.iW.aen();
        C05125_db.iW.adY();
        C06405_m.a(c02862_aDa.bsW(), false, c02555_Xm, null, true, true, c03906_afb.isBadlionFont(), c02862_aDa.bpH());
        C05125_db.iW.adW();
        C05125_db.iW.dM(true);
        C05125_db.iW.aea();
        C05125_db.iW.adZ();
        C06920_aF.glPopMatrix();
    }
}

