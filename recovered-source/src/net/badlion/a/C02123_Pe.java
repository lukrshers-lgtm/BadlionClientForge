/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 *  org.joml.Vector4f
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C02125_Pg;
import net.badlion.a.C02128_Pj;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02475_WL;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C03688_abV;
import net.badlion.a.C04861_axc;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C07002_bi;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public class C02123_Pe {
    private final Map<Integer, C02128_Pj> aFk = new HashMap<Integer, C02128_Pj>();
    private C02125_Pg aFl;
    private boolean aFm = true;

    public C02123_Pe() {
        if (!C05125_db.getInstance().ft() && C05125_db.iW.aeD()) {
            this.aFl = new C02125_Pg();
            this.SD();
        }
    }

    public boolean a(C02599_Yd c02599_Yd) {
        return C05125_db.jz.cr(c02599_Yd.anj().getId()) != null;
    }

    public boolean a(C02599_Yd c02599_Yd, C02474_WK c02474_WK, C02474_WK c02474_WK2, float f2) {
        C02128_Pj c02128_Pj = C05125_db.jz.cr(c02599_Yd.anj().getId());
        if (c02128_Pj == null) {
            return false;
        }
        C05125_db.iW.aek();
        C05125_db.iW.adY();
        C05125_db.iW.aed();
        C05125_db.iW.adU();
        C06920_aF.matrixToBuffer(5889);
        C06920_aF.matrixToBuffer(5888);
        Matrix4f matrix4f = C07002_bi.e(C06920_aF.getMatrixBuffer(5889));
        Matrix4f matrix4f2 = C07002_bi.e(C06920_aF.getMatrixBuffer(5888));
        this.aFl.a(matrix4f, matrix4f2, C05125_db.jy.t(f2));
        long l = C05125_db.jy.ep();
        float f3 = 1.0f - C05125_db.jy.r(f2);
        float f4 = C05125_db.jy.q(f2);
        this.aFl.a(c02128_Pj, matrix4f, matrix4f2, l, f3, f4);
        C03688_abV c03688_abV = C05125_db.getInstance().getWrapper().getActiveModProfile().getWeatherChanger();
        float f5 = 1.0f - (c03688_abV.isEnabled() ? c03688_abV.asq() : C05125_db.jy.r(f2));
        Vector4f vector4f = new Vector4f(1.0f, 1.0f, 1.0f, f5);
        if (this.aFm) {
            if (C05125_db.getInstance().fr().is1_21_2AndUp()) {
                C06920_aF.glPushMatrix();
                C06920_aF.identity();
            }
            C06920_aF.glPushMatrix();
            C06920_aF.glRotatef(-90.0f, 0.0f, 1.0f, 0.0f);
            C06920_aF.glRotatef(C05125_db.jy.s(f2) * 360.0f, 1.0f, 0.0f, 0.0f);
            C04861_axc c04861_axc = C05125_db.getInstance().getWrapper().getActiveModProfile().getShaders();
            if (c04861_axc.isEnabled() && c04861_axc.bkR()) {
                C06920_aF.glRotatef(20.0f, 0.0f, 0.0f, -1.0f);
            }
            C05125_db.iW.aea();
            C05125_db.iW.n(770, 1, 1, 0);
            this.a(c02474_WK, vector4f);
            this.b(c02474_WK2, vector4f);
            C06920_aF.glPopMatrix();
            C05125_db.iW.n(770, 771, 1, 0);
            if (C05125_db.getInstance().fr().is1_21_2AndUp()) {
                C06920_aF.glPopMatrix();
            }
        }
        C05125_db.iW.aej();
        C05125_db.iW.adZ();
        C05125_db.iW.adU();
        C05125_db.iW.aec();
        return true;
    }

    private void a(C02474_WK c02474_WK, Vector4f vector4f) {
        float f2 = 30.0f;
        C05125_db.minecraft.UN().q(c02474_WK);
        C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION_TEX_COLOR);
        C05125_db.ja.A(-f2, 100.0, -f2).b(0.0, 0.0).B(vector4f.x, vector4f.y, vector4f.z, vector4f.w).endVertex();
        C05125_db.ja.A(f2, 100.0, -f2).b(1.0, 0.0).B(vector4f.x, vector4f.y, vector4f.z, vector4f.w).endVertex();
        C05125_db.ja.A(f2, 100.0, f2).b(1.0, 1.0).B(vector4f.x, vector4f.y, vector4f.z, vector4f.w).endVertex();
        C05125_db.ja.A(-f2, 100.0, f2).b(0.0, 1.0).B(vector4f.x, vector4f.y, vector4f.z, vector4f.w).endVertex();
        C05125_db.ja.RI();
    }

    private void b(C02474_WK c02474_WK, Vector4f vector4f) {
        float f2 = 20.0f;
        C05125_db.minecraft.UN().q(c02474_WK);
        int n = C05125_db.jy.eo();
        int n2 = n % 4;
        int n3 = n / 4 % 2;
        float f3 = (float)n2 / 4.0f;
        float f4 = (float)n3 / 2.0f;
        float f5 = (float)(n2 + 1) / 4.0f;
        float f6 = (float)(n3 + 1) / 2.0f;
        C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION_TEX_COLOR);
        C05125_db.ja.A(-f2, -100.0, f2).b(f5, f6).B(vector4f.x, vector4f.y, vector4f.z, vector4f.w).endVertex();
        C05125_db.ja.A(f2, -100.0, f2).b(f3, f6).B(vector4f.x, vector4f.y, vector4f.z, vector4f.w).endVertex();
        C05125_db.ja.A(f2, -100.0, -f2).b(f3, f4).B(vector4f.x, vector4f.y, vector4f.z, vector4f.w).endVertex();
        C05125_db.ja.A(-f2, -100.0, -f2).b(f5, f4).B(vector4f.x, vector4f.y, vector4f.z, vector4f.w).endVertex();
        C05125_db.ja.RI();
    }

    public void SD() {
        if (this.aFl != null) {
            this.aFk.clear();
            for (C02475_WL c02475_WL : C05125_db.minecraft.Va().acD()) {
                if (c02475_WL.aiB()) continue;
                for (int i = 0; i < 3; ++i) {
                    this.a(i, c02475_WL);
                }
            }
        }
    }

    private void a(int n, C02475_WL c02475_WL) {
        C02128_Pj c02128_Pj = this.aFk.get(n);
        if (c02128_Pj == null) {
            c02128_Pj = new C02128_Pj(n);
            this.aFk.put(n, c02128_Pj);
        }
        c02128_Pj.c(c02475_WL);
    }

    public C02128_Pj cr(int n) {
        return this.aFk.get(n);
    }

    public int SE() {
        C02128_Pj c02128_Pj = this.cr(0);
        if (c02128_Pj == null || c02128_Pj.SH().size() < 1) {
            return -1;
        }
        return c02128_Pj.SH().get(0).Da();
    }

    public void dr(boolean bl) {
        this.aFm = bl;
    }
}

