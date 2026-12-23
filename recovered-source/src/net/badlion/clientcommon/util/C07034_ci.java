/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 *  org.joml.Vector3ic
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.clientcommon.util;

import net.badlion.a.C02367_UJ;
import net.badlion.a.C02457_Vu;
import net.badlion.a.C02460_Vx;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07056_h;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.joml.Vector3ic;
import org.lwjgl.opengl.GL11;

public class C07034_ci {
    private static final C02474_WK bnK = C05125_db.jd.dY("textures/entity/beacon_beam.png");

    public static void a(C02554_Xl c02554_Xl, C02797_aCO c02797_aCO, boolean bl, boolean bl2, float f2) {
        C07034_ci.a((double)c02554_Xl.getX(), (double)c02554_Xl.getY(), (double)c02554_Xl.getZ(), 1.0, 1.0, 1.0, c02797_aCO, bl, bl2, f2);
    }

    public static void a(C02554_Xl c02554_Xl, C02797_aCO c02797_aCO, float f2, boolean bl, boolean bl2, float f3) {
        C07034_ci.a((double)c02554_Xl.getX(), (double)c02554_Xl.getY(), (double)c02554_Xl.getZ(), 1.0, 1.0, 1.0, c02797_aCO, bl, f2, bl2, f3);
    }

    public static void a(C02367_UJ c02367_UJ, double d2, double d3, C02797_aCO c02797_aCO, boolean bl, boolean bl2, float f2) {
        C07034_ci.a(c02367_UJ, d2, d3, c02797_aCO, 1.0f, bl, bl2, f2);
    }

    public static void a(C02367_UJ c02367_UJ, double d2, double d3, C02797_aCO c02797_aCO, float f2, boolean bl, boolean bl2, float f3) {
        double d4 = c02367_UJ.Xy() + (c02367_UJ.lO() - c02367_UJ.Xy()) * (double)f3;
        double d5 = c02367_UJ.Xz() + (c02367_UJ.lP() - c02367_UJ.Xz()) * (double)f3;
        double d6 = c02367_UJ.XA() + (c02367_UJ.lQ() - c02367_UJ.XA()) * (double)f3;
        C07034_ci.a(d4 - d2 / 2.0, d5, d6 - d2 / 2.0, d2, d3, d2, c02797_aCO, bl, f2, bl2, f3);
    }

    public static void a(Vector3ic vector3ic, C02797_aCO c02797_aCO, boolean bl, boolean bl2, float f2) {
        C07034_ci.a((double)vector3ic.get(0), (double)vector3ic.get(1), (double)vector3ic.get(2), 1.0, 1.0, 1.0, c02797_aCO, bl, bl2, f2);
    }

    public static void a(Vector3ic vector3ic, C02797_aCO c02797_aCO, float f2, boolean bl, boolean bl2, float f3) {
        C07034_ci.a((double)vector3ic.get(0), (double)vector3ic.get(1), (double)vector3ic.get(2), 1.0, 1.0, 1.0, c02797_aCO, bl, f2, bl2, f3);
    }

    public static void a(Vector3dc vector3dc, C02797_aCO c02797_aCO, boolean bl, boolean bl2, float f2) {
        C07034_ci.a(vector3dc.get(0), vector3dc.get(1), vector3dc.get(2), 1.0, 1.0, 1.0, c02797_aCO, bl, bl2, f2);
    }

    public static void a(C02554_Xl c02554_Xl, C02797_aCO c02797_aCO, float f2, boolean bl, float f3) {
        C07034_ci.a((double)c02554_Xl.getX(), (double)c02554_Xl.getY(), (double)c02554_Xl.getZ(), 1.0, 1.0, 1.0, c02797_aCO, false, f2, bl, f3);
    }

    public static void a(double d2, double d3, double d4, double d5, double d6, double d7, C02797_aCO c02797_aCO, boolean bl, boolean bl2, float f2) {
        C07034_ci.a(d2, d3, d4, d5, d6, d7, c02797_aCO, bl, 1.0f, bl2, f2);
    }

    public static void a(double d2, double d3, double d4, double d5, double d6, double d7, C02797_aCO c02797_aCO, boolean bl, float f2, boolean bl2, float f3) {
        C05125_db.iW.aeo();
        C05125_db.iW.adU();
        C05125_db.iW.aea();
        C05125_db.iW.n(770, 771, 1, 0);
        C05125_db.iW.ci(f2);
        C05125_db.iW.aet();
        C07034_ci.bDe();
        if (!bl2) {
            C05125_db.iW.adY();
            C05125_db.iW.dM(false);
        }
        C02496_Wg c02496_Wg = C05125_db.ja;
        c02797_aCO.bind();
        c02496_Wg.a(bl ? 7 : 3, C02496_Wg.N03373_a.POSITION);
        if (bl) {
            if (d6 != 0.0) {
                c02496_Wg.A(d2 - 0.01, d3 - 0.01, d4 - 0.01).endVertex();
                c02496_Wg.A(d2 - 0.01, d3 - 0.01, d4 + 0.01 + d7).endVertex();
                c02496_Wg.A(d2 - 0.01, d3 + 0.01 + d6, d4 + 0.01 + d7).endVertex();
                c02496_Wg.A(d2 - 0.01, d3 + 0.01 + d6, d4 - 0.01).endVertex();
                c02496_Wg.A(d2 - 0.01, d3 - 0.01, d4 + 0.01 + d7).endVertex();
                c02496_Wg.A(d2 - 0.01, d3 - 0.01, d4 - 0.01).endVertex();
                c02496_Wg.A(d2 + 0.01 + d5, d3 - 0.01, d4 - 0.01).endVertex();
                c02496_Wg.A(d2 + 0.01 + d5, d3 - 0.01, d4 + 0.01 + d7).endVertex();
                c02496_Wg.A(d2 - 0.01, d3 - 0.01, d4 - 0.01).endVertex();
                c02496_Wg.A(d2 - 0.01, d3 + 0.01 + d6, d4 - 0.01).endVertex();
                c02496_Wg.A(d2 + 0.01 + d5, d3 + 0.01 + d6, d4 - 0.01).endVertex();
                c02496_Wg.A(d2 + 0.01 + d5, d3 - 0.01, d4 - 0.01).endVertex();
                c02496_Wg.A(d2 + 0.01 + d5, d3 - 0.01, d4 + 0.01 + d7).endVertex();
                c02496_Wg.A(d2 + 0.01 + d5, d3 - 0.01, d4 - 0.01).endVertex();
                c02496_Wg.A(d2 + 0.01 + d5, d3 + 0.01 + d6, d4 - 0.01).endVertex();
                c02496_Wg.A(d2 + 0.01 + d5, d3 + 0.01 + d6, d4 + 0.01 + d7).endVertex();
            }
            c02496_Wg.A(d2 + 0.01 + d5, d3 + 0.01 + d6, d4 + 0.01 + d7).endVertex();
            c02496_Wg.A(d2 + 0.01 + d5, d3 + 0.01 + d6, d4 - 0.01).endVertex();
            c02496_Wg.A(d2 - 0.01, d3 + 0.01 + d6, d4 - 0.01).endVertex();
            c02496_Wg.A(d2 - 0.01, d3 + 0.01 + d6, d4 + 0.01 + d7).endVertex();
            if (d6 != 0.0) {
                c02496_Wg.A(d2 + 0.01 + d5, d3 - 0.01, d4 + 0.01 + d7).endVertex();
                c02496_Wg.A(d2 + 0.01 + d5, d3 + 0.01 + d6, d4 + 0.01 + d7).endVertex();
                c02496_Wg.A(d2 - 0.01, d3 + 0.01 + d6, d4 + 0.01 + d7).endVertex();
                c02496_Wg.A(d2 - 0.01, d3 - 0.01, d4 + 0.01 + d7).endVertex();
            }
        } else {
            c02496_Wg.A(d2 - 0.005, d3 - 0.005, d4 - 0.005).endVertex();
            c02496_Wg.A(d2 - 0.005, d3 + 0.005 + d6, d4 - 0.005).endVertex();
            c02496_Wg.A(d2 + 0.005 + d5, d3 + 0.005 + d6, d4 - 0.005).endVertex();
            c02496_Wg.A(d2 + 0.005 + d5, d3 - 0.005, d4 - 0.005).endVertex();
            c02496_Wg.A(d2 - 0.005, d3 - 0.005, d4 - 0.005).endVertex();
            c02496_Wg.A(d2 + 0.005 + d5, d3 - 0.005, d4 - 0.005).endVertex();
            c02496_Wg.A(d2 + 0.005 + d5, d3 + 0.005 + d6, d4 - 0.005).endVertex();
            c02496_Wg.A(d2 + 0.005 + d5, d3 + 0.005 + d6, d4 + 0.005 + d7).endVertex();
            c02496_Wg.A(d2 + 0.005 + d5, d3 - 0.005, d4 + 0.005 + d7).endVertex();
            c02496_Wg.A(d2 + 0.005 + d5, d3 - 0.005, d4 - 0.005).endVertex();
            c02496_Wg.A(d2 + 0.005 + d5, d3 - 0.005, d4 + 0.005 + d7).endVertex();
            c02496_Wg.A(d2 + 0.005 + d5, d3 + 0.005 + d6, d4 + 0.005 + d7).endVertex();
            c02496_Wg.A(d2 - 0.005, d3 + 0.005 + d6, d4 + 0.005 + d7).endVertex();
            c02496_Wg.A(d2 - 0.005, d3 - 0.005, d4 + 0.005 + d7).endVertex();
            c02496_Wg.A(d2 + 0.005 + d5, d3 - 0.005, d4 + 0.005 + d7).endVertex();
            c02496_Wg.A(d2 - 0.005, d3 - 0.005, d4 + 0.005 + d7).endVertex();
            c02496_Wg.A(d2 - 0.005, d3 + 0.005 + d6, d4 + 0.005 + d7).endVertex();
            c02496_Wg.A(d2 - 0.005, d3 + 0.005 + d6, d4 - 0.005).endVertex();
            c02496_Wg.A(d2 - 0.005, d3 - 0.005, d4 - 0.005).endVertex();
            c02496_Wg.A(d2 - 0.005, d3 - 0.005, d4 + 0.005 + d7).endVertex();
        }
        c02496_Wg.RI();
        if (!bl2) {
            C05125_db.iW.adZ();
            C05125_db.iW.dM(true);
        }
        C05125_db.iW.aeu();
        C05125_db.iW.ci(1.0f);
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C05125_db.iW.aeb();
        C05125_db.iW.adU();
        C05125_db.iW.aen();
    }

    public static void a(double d2, double d3, double d4, String string, boolean bl, boolean bl2, boolean bl3, boolean bl4, C02797_aCO c02797_aCO, float f2) {
        C07034_ci.a(d2, d3, d4, string, bl, bl2, bl3, bl4, 1.0f, f2);
    }

    public static void a(double d2, double d3, double d4, String string, boolean bl, boolean bl2, boolean bl3, float f2) {
        C07034_ci.a(d2, d3, d4, string, bl, bl2, bl3, true, 1.0f, f2);
    }

    public static void a(Vector3d vector3d, String string, boolean bl, boolean bl2, boolean bl3, boolean bl4, float f2) {
        C07034_ci.a(vector3d.get(0), vector3d.get(1), vector3d.get(2), string, bl, bl2, bl3, bl4, 1.0f, f2);
    }

    public static void a(double d2, double d3, double d4, String string, boolean bl, boolean bl2, boolean bl3, boolean bl4, float f2) {
        C07034_ci.a(d2, d3, d4, string, bl, bl2, bl3, bl4, 1.0f, f2);
    }

    public static void a(double d2, double d3, double d4, String string, boolean bl, boolean bl2, boolean bl3, boolean bl4, float f2, float f3) {
        C07034_ci.a(d2, d3, d4, string, bl, bl2, bl3, bl4, f2, C02489_WZ.RED.getModColor(), f3);
    }

    public static void a(double d2, double d3, double d4, String string, boolean bl, boolean bl2, boolean bl3, boolean bl4, float f2, C02797_aCO c02797_aCO, float f3) {
        C05125_db.iW.aet();
        C02367_UJ c02367_UJ = C05125_db.minecraft.Vk();
        double d5 = c02367_UJ.Xy() + (c02367_UJ.lO() - c02367_UJ.Xy()) * (double)f3;
        double d6 = c02367_UJ.Xz() + (c02367_UJ.lP() - c02367_UJ.Xz()) * (double)f3;
        double d7 = c02367_UJ.XA() + (c02367_UJ.lQ() - c02367_UJ.XA()) * (double)f3;
        Vector3d vector3d = new Vector3d(d5, d6, d7);
        if (bl4) {
            double d8 = vector3d.distanceSquared(d2, d3, d4);
            if (d8 > 2500.0) {
                f2 *= 5.0f;
                double d9 = C05125_db.minecraft.UQ() == c02367_UJ ? (double)C05125_db.minecraft.UQ().Zu() : 0.0;
                Vector3d vector3d2 = new Vector3d(d2, d3, d4).sub(0.0, d9, 0.0).sub((Vector3dc)vector3d).normalize(50.0).add((Vector3dc)vector3d).add(0.0, d9, 0.0);
                d2 = vector3d2.x();
                d3 = vector3d2.y();
                d4 = vector3d2.z();
            } else {
                f2 = (float)((double)f2 * Math.max(1.0, Math.sqrt(d8) / 10.0));
            }
        }
        C07034_ci.bDe();
        C05125_db.iW.z(d2, d3, d4);
        if (!bl3) {
            C05125_db.iW.adY();
            C05125_db.iW.dM(false);
        }
        if (!C05125_db.getInstance().fr().is1_17AndUp()) {
            GL11.glNormal3f((float)0.0f, (float)1.0f, (float)0.0f);
        }
        float f4 = 1.6f * f2;
        float f5 = f4 * 0.016666668f;
        C02460_Vx c02460_Vx = C05125_db.minecraft.getRenderManager();
        C02457_Vu c02457_Vu = C05125_db.minecraft.UP();
        float f6 = -c02460_Vx.getPlayerViewY();
        float f7 = c02460_Vx.getPlayerViewX();
        int n = C05125_db.minecraft.UP().cq(string) / 2;
        C05125_db.iW.A(f6, 0.0f, 1.0f, 0.0f);
        C05125_db.iW.A(f7, 1.0f, 0.0f, 0.0f);
        C05125_db.iW.r(-f5, -f5, -f5);
        C05125_db.iW.aea();
        C05125_db.iW.adX();
        C05125_db.iW.n(770, 771, 1, 0);
        if (bl) {
            C05125_db.badlionFontRenderer.a((float)(-n), -2.0f, string, 10.0f, C07056_h.N08647_a.TITLE, c02797_aCO);
        } else {
            c02457_Vu.a(string, -n, 0, c02797_aCO, bl2, true);
        }
        if (!bl3) {
            C05125_db.iW.adZ();
            C05125_db.iW.dM(true);
        }
        C05125_db.iW.aeb();
        C05125_db.iW.aeu();
    }

    public static void a(Vector3dc vector3dc, Vector3dc vector3dc2, C02797_aCO c02797_aCO, float f2, boolean bl, float f3) {
        C07034_ci.a(vector3dc.x(), vector3dc.y(), vector3dc.z(), vector3dc2.x(), vector3dc2.y(), vector3dc2.z(), c02797_aCO, f2, bl, false, f3);
    }

    public static void a(double d2, double d3, double d4, double d5, double d6, double d7, C02797_aCO c02797_aCO, float f2, boolean bl, float f3) {
        C07034_ci.a(d2, d3, d4, d5, d6, d7, c02797_aCO, f2, bl, false, f3);
    }

    public static void a(Vector3dc vector3dc, Vector3dc vector3dc2, C02797_aCO c02797_aCO, float f2, boolean bl, boolean bl2, float f3) {
        C07034_ci.a(vector3dc.x(), vector3dc.y(), vector3dc.z(), vector3dc2.x(), vector3dc2.y(), vector3dc2.z(), c02797_aCO, f2, bl, bl2, f3);
    }

    public static void a(double d2, double d3, double d4, double d5, double d6, double d7, C02797_aCO c02797_aCO, float f2, boolean bl, boolean bl2, float f3) {
        C05125_db.iW.aea();
        C05125_db.iW.aeo();
        C05125_db.iW.adU();
        C05125_db.iW.aea();
        C05125_db.iW.n(770, 771, 1, 0);
        C05125_db.iW.aet();
        C07034_ci.bDe();
        C05125_db.iW.ci(f2);
        if (!bl) {
            C05125_db.iW.adY();
            C05125_db.iW.dM(false);
        }
        C02496_Wg c02496_Wg = C05125_db.ja;
        c02797_aCO.bind();
        c02496_Wg.a(3, C02496_Wg.N03373_a.POSITION);
        c02496_Wg.A(d2, d3, d4).endVertex();
        c02496_Wg.A(d5, d6, d7).endVertex();
        c02496_Wg.RI();
        if (bl2) {
            C07034_ci.a(d2, d3, d4, d5, d6, d7, c02496_Wg);
        }
        if (!bl) {
            C05125_db.iW.adZ();
            C05125_db.iW.dM(true);
        }
        C05125_db.iW.aeu();
        C05125_db.iW.ci(1.0f);
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C05125_db.iW.aeb();
        C05125_db.iW.adU();
        C05125_db.iW.aen();
    }

    private static void a(double d2, double d3, double d4, double d5, double d6, double d7, C02496_Wg c02496_Wg) {
        Vector3d vector3d = new Vector3d(d2, d3, d4);
        Vector3d vector3d2 = new Vector3d(d5, d6, d7);
        double d8 = 0.3;
        double d9 = 0.2;
        Vector3d vector3d3 = vector3d2.sub((Vector3dc)vector3d, new Vector3d()).normalize(d8);
        Vector3d vector3d4 = vector3d3.cross((Vector3dc)vector3d3.rotateAxis(1.5707963267948966, 1.0, 1.0, 1.0, new Vector3d()), new Vector3d()).normalize(d9 / 2.0);
        Vector3d vector3d5 = vector3d4.cross((Vector3dc)vector3d3, new Vector3d()).normalize(d9 / 2.0);
        Vector3d vector3d6 = vector3d2.sub((Vector3dc)vector3d3, new Vector3d());
        Vector3d vector3d7 = vector3d6.add((Vector3dc)vector3d4, new Vector3d());
        Vector3d vector3d8 = vector3d6.sub((Vector3dc)vector3d4, new Vector3d());
        Vector3d vector3d9 = vector3d6.add((Vector3dc)vector3d5, new Vector3d());
        Vector3d vector3d10 = vector3d6.sub((Vector3dc)vector3d5, new Vector3d());
        C05125_db.iW.aek();
        c02496_Wg.a(4, C02496_Wg.N03373_a.POSITION);
        c02496_Wg.A(vector3d2.x(), vector3d2.y(), vector3d2.z()).endVertex();
        c02496_Wg.A(vector3d7.x(), vector3d7.y(), vector3d7.z()).endVertex();
        c02496_Wg.A(vector3d8.x(), vector3d8.y(), vector3d8.z()).endVertex();
        c02496_Wg.A(vector3d2.x(), vector3d2.y(), vector3d2.z()).endVertex();
        c02496_Wg.A(vector3d9.x(), vector3d9.y(), vector3d9.z()).endVertex();
        c02496_Wg.A(vector3d10.x(), vector3d10.y(), vector3d10.z()).endVertex();
        c02496_Wg.RI();
        C05125_db.iW.aej();
    }

    public static void b(C02554_Xl c02554_Xl, C02797_aCO c02797_aCO, boolean bl, boolean bl2, float f2) {
        C07034_ci.a((double)c02554_Xl.getX(), bl2 ? 0.0 : (double)c02554_Xl.getY(), (double)c02554_Xl.getZ(), c02797_aCO, bl, f2);
    }

    public static void a(Vector3d vector3d, C02797_aCO c02797_aCO, boolean bl, boolean bl2, float f2) {
        C07034_ci.a(vector3d.get(0), bl2 ? 0.0 : vector3d.get(1), vector3d.get(2), c02797_aCO, bl, f2);
    }

    public static void a(double d2, double d3, double d4, C02797_aCO c02797_aCO, boolean bl, float f2) {
        C05125_db.iW.aet();
        C07034_ci.bDe();
        if (!bl) {
            C05125_db.iW.adY();
            C05125_db.iW.dM(false);
        }
        C05125_db.iW.adU();
        C05125_db.iW.aea();
        C05125_db.iW.aW(770, 771);
        int n = 255 - (int)Math.ceil(d3);
        double d5 = (float)C05125_db.minecraft.kA().and() + C05125_db.minecraft.US().akf();
        double d6 = C02524_XH.x(-d5 * 0.2 - (double)C02524_XH.w(-d5 * 0.1));
        double d7 = -1.0 + d6;
        double d8 = (double)n + d7;
        C05125_db.minecraft.UN().q(bnK);
        C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION_TEX_COLOR);
        C05125_db.ja.A(d2 + 0.2, d3 + 1.0, d4 + 0.2).b(1.0, d8).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        C05125_db.ja.A(d2 + 0.2, d3 + 1.0 + (double)n, d4 + 0.2).b(1.0, d7).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        C05125_db.ja.A(d2 + 0.8, d3 + 1.0 + (double)n, d4 + 0.2).b(0.0, d7).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        C05125_db.ja.A(d2 + 0.8, d3 + 1.0, d4 + 0.2).b(0.0, d8).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        C05125_db.ja.A(d2 + 0.8, d3 + 1.0, d4 + 0.8).b(1.0, d8).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        C05125_db.ja.A(d2 + 0.8, d3 + 1.0 + (double)n, d4 + 0.8).b(1.0, d7).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        C05125_db.ja.A(d2 + 0.2, d3 + 1.0 + (double)n, d4 + 0.8).b(0.0, d7).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        C05125_db.ja.A(d2 + 0.2, d3 + 1.0, d4 + 0.8).b(0.0, d8).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        C05125_db.ja.A(d2 + 0.8, d3 + 1.0, d4 + 0.2).b(1.0, d8).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        C05125_db.ja.A(d2 + 0.8, d3 + 1.0 + (double)n, d4 + 0.2).b(1.0, d7).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        C05125_db.ja.A(d2 + 0.8, d3 + 1.0 + (double)n, d4 + 0.8).b(0.0, d7).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        C05125_db.ja.A(d2 + 0.8, d3 + 1.0, d4 + 0.8).b(0.0, d8).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        C05125_db.ja.A(d2 + 0.2, d3 + 1.0, d4 + 0.8).b(1.0, d8).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        C05125_db.ja.A(d2 + 0.2, d3 + 1.0 + (double)n, d4 + 0.8).b(1.0, d7).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        C05125_db.ja.A(d2 + 0.2, d3 + 1.0 + (double)n, d4 + 0.2).b(0.0, d7).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        C05125_db.ja.A(d2 + 0.2, d3 + 1.0, d4 + 0.2).b(0.0, d8).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        C05125_db.ja.RI();
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C05125_db.iW.aeb();
        C05125_db.iW.adU();
        C05125_db.iW.aen();
        if (!bl) {
            C05125_db.iW.adZ();
            C05125_db.iW.dM(true);
        }
        C05125_db.iW.aeu();
    }

    public static void a(double d2, double d3, double d4, float f2, float f3, float f4) {
        C05125_db.iW.aet();
        C05125_db.iW.dM(false);
        C05125_db.iW.adZ();
        C05125_db.iW.aea();
        C05125_db.iW.dd(515);
        C05125_db.iW.aek();
        C05125_db.iW.n(770, 771, 1, 0);
        C05125_db.iW.adU();
        C05125_db.iW.aeo();
        C07034_ci.bDe();
        C02496_Wg c02496_Wg = C05125_db.ja;
        C05125_db.ja.a(8, C02496_Wg.N03373_a.POSITION);
        float f5 = 0.0f;
        float f6 = 0.1f;
        while ((double)f5 < Math.PI * 2) {
            float f7 = f2 * (float)C02524_XH.cos(f5);
            float f8 = f2 * (float)C02524_XH.sin(f5);
            c02496_Wg.A(d2 + (double)f7, d3 + (double)f3, d4 + (double)f8).endVertex();
            c02496_Wg.A(d2 + (double)f7, d3 + 0.0, d4 + (double)f8).endVertex();
            f5 += f6;
        }
        c02496_Wg.A(d2 + (double)f2, d3 + (double)f3, d4).endVertex();
        c02496_Wg.A(d2 + (double)f2, d3 + 0.0, d4).endVertex();
        c02496_Wg.RI();
        C05125_db.iW.aej();
        C05125_db.iW.aen();
        C05125_db.iW.adZ();
        C05125_db.iW.dM(true);
        C05125_db.iW.aeb();
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C05125_db.iW.aeu();
    }

    public static void a(double d2, double d3, double d4, float f2, C02797_aCO c02797_aCO, boolean bl, float f3) {
        C05125_db.iW.aet();
        C05125_db.iW.aeo();
        C05125_db.iW.adU();
        C05125_db.iW.aea();
        C05125_db.iW.n(770, 771, 1, 0);
        c02797_aCO.bind();
        if (!bl) {
            C05125_db.iW.adY();
            C05125_db.iW.dM(false);
        }
        C07034_ci.bDe();
        C02496_Wg c02496_Wg = C05125_db.ja;
        C05125_db.ja.a(8, C02496_Wg.N03373_a.POSITION);
        float f4 = 0.0f;
        float f5 = 0.1f;
        while ((double)f4 < Math.PI) {
            float f6 = (float)Math.min(Math.PI, (double)(f4 + f5));
            float f7 = (float)(-C02524_XH.cos((double)f6 + 1.5707963267948966));
            float f8 = (float)(-C02524_XH.cos((double)f4 + 1.5707963267948966));
            float f9 = (float)(-C02524_XH.cos((double)f6 + 1.5707963267948966));
            float f10 = (float)(-C02524_XH.cos((double)f4 + 1.5707963267948966));
            float f11 = f2 * (float)(-C02524_XH.cos(f4));
            float f12 = f2 * (float)(-C02524_XH.cos(f6));
            float f13 = 0.0f;
            while ((double)f13 < Math.PI * 2) {
                float f14 = f2 * (float)C02524_XH.cos(f13);
                float f15 = f2 * (float)C02524_XH.sin(f13);
                c02496_Wg.A(d2 + (double)(f14 * f7), d3 + (double)f12, d4 + (double)(f15 * f9)).endVertex();
                c02496_Wg.A(d2 + (double)(f14 * f8), d3 + (double)f11, d4 + (double)(f15 * f10)).endVertex();
                f13 += f5;
            }
            c02496_Wg.A(d2 + (double)(f2 * f7), d3 + (double)f12, d4).endVertex();
            c02496_Wg.A(d2 + (double)(f2 * f8), d3 + (double)f11, d4).endVertex();
            f4 = f6;
        }
        c02496_Wg.RI();
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        if (!bl) {
            C05125_db.iW.adZ();
            C05125_db.iW.dM(true);
        }
        C05125_db.iW.aeb();
        C05125_db.iW.aen();
        C05125_db.iW.aeu();
    }

    private static void bDe() {
        C05125_db.iW.b((Vector3dc)C05125_db.ja.aff().negate(new Vector3d()));
    }
}

