/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL20
 */
package net.badlion.a;

import net.badlion.a.C02055_OP;
import net.badlion.a.C02491_Wb;
import net.badlion.a.C02492_Wc;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02837_aDB;
import net.badlion.a.C02862_aDa;
import net.badlion.a.C02866_aDe;
import net.badlion.a.C02987_aFt;
import net.badlion.a.C04080_aiq;
import net.badlion.a.C05125_db;
import net.badlion.a.C06203_xt;
import net.badlion.clientcommon.hooks.C06398_f;
import net.badlion.clientcommon.hooks.C06401_i;
import net.badlion.clientcommon.util.C06910_W;
import org.lwjgl.opengl.GL20;

public class C02957_aFP
implements C02837_aDB {
    public static boolean cze;
    private C02492_Wc czf;
    private C02492_Wc czg;
    private C02987_aFt czh;
    private static C02055_OP awR;
    private static boolean initialized;

    public void b(C02491_Wb c02491_Wb) {
        if (!C05125_db.getInstance().fr().is1_14()) {
            c02491_Wb.b("wing.skin", -56, 88);
            c02491_Wb.b("wingtip.skin", -56, 144);
            c02491_Wb.b("wing.bone", 112, 88);
            c02491_Wb.b("wingtip.bone", 112, 136);
        }
        this.czf = C05125_db.jd.a(c02491_Wb, "wing");
        this.czf.aZ(256, 256);
        this.czf.t(-12.0f, 5.0f, 2.0f);
        this.czf.a("bone", -56.0f, -4.0f, -4.0f, 56, 8, 8, 112, 88);
        this.czf.a("skin", -56.0f, 0.0f, 2.0f, 56, 0, 56, -56, 88);
        c02491_Wb.a(this.czf);
        this.czg = C05125_db.jd.a(c02491_Wb, "wingtip");
        this.czg.aZ(256, 256);
        this.czg.t(-56.0f, 0.0f, 0.0f);
        this.czg.a("bone", -56.0f, -2.0f, -2.0f, 56, 4, 4, 112, 136);
        this.czg.a("skin", -56.0f, 0.0f, 2.0f, 56, 0, 56, -56, 144);
        this.czf.a("tip", this.czg);
        c02491_Wb.a(this.czg);
        this.czh = new C02987_aFt();
    }

    @Override
    public boolean a(C02862_aDa c02862_aDa, C02491_Wb c02491_Wb, C02804_aCV c02804_aCV) {
        float f2;
        boolean bl;
        C05125_db.iW.aet();
        C05125_db.iW.aep();
        C05125_db.iW.aea();
        C05125_db.iW.aW(770, 771);
        C05125_db.iW.adU();
        if (c02862_aDa.cB()) {
            c02491_Wb.a(C02491_Wb.N03367_a.BIPED_BODY, 0.0625f);
        }
        double d2 = c02862_aDa.btf();
        double d3 = c02862_aDa.bth();
        float f3 = c02862_aDa.bti();
        double d4 = C02524_XH.sin(f3 * (float)Math.PI / 180.0f);
        double d5 = -C02524_XH.cos(f3 * (float)Math.PI / 180.0f);
        float f4 = (float)(d2 * d4 + d3 * d5);
        float f5 = (float)(d2 * d5 - d3 * d4);
        float f6 = 1.0f - (f4 * 0.5f + f5 * 0.5f);
        C02866_aDe c02866_aDe = c02862_aDa.c(c02804_aCV.brL());
        long l = System.currentTimeMillis();
        if (C06203_xt.Sb) {
            f6 += 0.7f;
        } else if (!C05125_db.minecraft.Vt()) {
            long l2 = System.nanoTime() - c02866_aDe.ckr;
            double d6 = (double)l2 / 1.0E7;
            d6 = d6 >= 20.0 ? 0.0 : (d6 *= 2.0);
            c02866_aDe.cuy += 0.001 * d6;
            long l3 = l - c02866_aDe.cux;
            if (l3 <= 600L) {
                double d7 = 1.0 - (double)l3 / 600.0;
                d7 *= d7;
                c02866_aDe.cuy += 0.003 * d6 + c02866_aDe.cuy * 0.016 * d6 * d7;
            }
            if (c02862_aDa.Xm() > 0.1) {
                c02866_aDe.cux = l;
            }
        }
        c02866_aDe.cuy %= 1.0;
        f6 = (float)((double)f6 + c02866_aDe.cuy);
        f6 = C04080_aiq.cW(f6);
        float f7 = (float)(C02524_XH.sin(f6 * (float)Math.PI * 2.0f - 1.0f) + 1.0);
        f7 = (f7 * f7 * 1.0f + f7 * 2.0f) * 0.05f;
        C05125_db.iW.s(0.0f, -2.05f, -2.98f);
        C05125_db.iW.A(f7 * 2.0f, 1.0f, 0.0f, 0.0f);
        float f8 = 1.5f;
        float f9 = 0.0f;
        C05125_db.iW.aet();
        C05125_db.getInstance().eY().W(c02804_aCV);
        float f10 = c02862_aDa.lL() ? 0.2f : 0.0f;
        C05125_db.iW.s(-0.04f, 1.1f + f10, -0.04f);
        C05125_db.iW.A(-f9 * f8 * 1.0f, 0.0f, 0.0f, 1.0f);
        C05125_db.iW.s(0.0f, -0.9f, 0.0f);
        C05125_db.iW.A(-50.0f, 1.0f, 0.0f, 0.0f);
        C05125_db.iW.s(0.043f, -1.25f, 3.43f);
        boolean bl2 = C05125_db.getInstance().fr().ordinal() >= C02749_aBT.v1_15.ordinal();
        double d8 = bl2 ? 0.16 : 0.01;
        C05125_db.iW.y(d8, d8, d8);
        float f11 = C05125_db.getInstance().getActiveModProfile().getBetterframesConfig().getActualWingsScale();
        C05125_db.iW.r(f11, f11, f11);
        C02797_aCO c02797_aCO = c02804_aCV.getModColor();
        boolean bl3 = c02797_aCO.brk();
        boolean bl4 = bl = !C05125_db.getInstance().fr().is1_17AndUp();
        if (bl3) {
            float f12 = (0.99f - c02797_aCO.bre()) * 2000.0f;
            f2 = (float)C06398_f.KQ() % f12 / f12;
            float f13 = C06910_W.O(c02797_aCO);
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            if (bl) {
                if (!C02957_aFP.buO()) {
                    bl3 = false;
                } else {
                    awR.enable();
                    GL20.glUniform1f((int)awR.dq("time"), (float)f2);
                    GL20.glUniform1f((int)awR.dq("saturation"), (float)f13);
                }
            } else {
                C06401_i.F(f2, f13);
            }
        }
        for (int i = 0; i < 2; ++i) {
            C05125_db.iW.aej();
            f2 = f6 * (float)Math.PI * 2.0f;
            this.czf.cj(0.025f - (float)C02524_XH.cos(f2) * 0.2f);
            this.czf.ck(0.25f);
            this.czf.cl((float)(C02524_XH.sin(f2) + 0.125) * 0.8f);
            if ((double)this.czf.aeZ() < -0.1) {
                this.czf.cl(-0.1f);
            }
            this.czg.cl(-((float)(C02524_XH.sin(f2 + 2.0f) + 0.5)) * 0.75f);
            this.czf.d(1.0f, c02862_aDa.dH());
            C05125_db.iW.s(bl2 ? -0.16875f : -2.7f, 0.0f, 0.0f);
            C05125_db.iW.r(-1.0f, 1.0f, 1.0f);
            if (i == 0) {
                C05125_db.iW.de(1028);
            }
            this.czh.o(new C02987_aFt.N03939_a(c02804_aCV, c02862_aDa, (float)(-Math.toDegrees(Math.min(f2 * 0.9f, 9.5f))), -0.2f, i == 0));
        }
        if (bl3 && bl) {
            awR.disable();
        }
        C06401_i.KU();
        C05125_db.iW.y(1.0 / d8, 1.0 / d8, 1.0 / d8);
        C05125_db.iW.aeu();
        C05125_db.iW.de(1029);
        C05125_db.iW.aeq();
        C05125_db.iW.aeu();
        c02866_aDe.ckr = System.nanoTime();
        return true;
    }

    private static boolean buO() {
        if (!initialized) {
            initialized = true;
            awR = new C02055_OP("#version 120\nvarying vec2 texCoord;\nvarying vec4 color;\nuniform float time;\nuniform float saturation;\n\nvec3 hsv2rgb(vec3 c)\n{\n    vec4 K = vec4(1.0, 2.0 / 3.0, 1.0 / 3.0, 3.0);\n    vec3 p = abs(fract(c.xxx + K.xyz) * 6.0 - K.www);\n    return c.z * mix(K.xxx, clamp(p - K.xxx, 0.0, 1.0), c.y);\n}\n\nvoid main() {\n   gl_Position = gl_ModelViewProjectionMatrix * gl_Vertex;\n   float hue = mod(gl_Position.x + gl_Position.y + time, 1.0);\n   vec4 rgb = vec4(hsv2rgb(vec3(hue, saturation, 1.0)), 1.0);\n   color = gl_Color * rgb;\n   texCoord = gl_MultiTexCoord0.xy;}\n", "#version 120\nvarying vec2 texCoord;\nvarying vec4 color;\nuniform sampler2D texture;\nvoid main() {\n   gl_FragColor = texture2D(texture, texCoord) * color;\n}\n", false);
            if (awR.getProgram() == -1) {
                awR = null;
                return false;
            }
            awR.dp("time");
            awR.dp("texture");
            awR.dp("saturation");
            awR.enable();
            GL20.glUniform1i((int)awR.dq("texture"), (int)0);
            awR.disable();
        }
        return awR != null;
    }
}

