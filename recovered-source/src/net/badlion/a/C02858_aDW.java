/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL20
 */
package net.badlion.a;

import net.badlion.a.C02478_WO;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06909_V;
import net.badlion.clientcommon.util.C06920_aF;
import org.lwjgl.opengl.GL20;

public class C02858_aDW {
    private static C02858_aDW cwz;

    public void a(Runnable runnable, C02797_aCO c02797_aCO) {
        C02858_aDW.a(c02797_aCO.brd(), C06909_V.ARGB, -1);
        C05125_db.minecraft.UN().q(C02478_WO.aMA);
        C05125_db.iW.aW(768, 1);
        C05125_db.iW.matrixMode(5890);
        C05125_db.iW.aet();
        C05125_db.iW.r(0.5f, 0.5f, 0.5f);
        float f2 = (float)(C05125_db.minecraft.Ve() % 3000L) / 3000.0f / 8.0f * 16.0f;
        C05125_db.iW.s(f2, 0.0f, 0.0f);
        C05125_db.iW.A(-50.0f, 0.0f, 0.0f, 1.0f);
        runnable.run();
        C05125_db.iW.aeu();
        C05125_db.iW.aet();
        C05125_db.iW.r(0.5f, 0.5f, 0.5f);
        float f3 = (float)(C05125_db.minecraft.Ve() % 4873L) / 4873.0f / 8.0f * 16.0f;
        C05125_db.iW.s(-f3, 0.0f, 0.0f);
        C05125_db.iW.A(10.0f, 0.0f, 0.0f, 1.0f);
        runnable.run();
        C05125_db.iW.aeu();
        C05125_db.iW.matrixMode(5888);
        C05125_db.iW.aW(770, 771);
    }

    public void a(Runnable runnable, int n, int n2, C02797_aCO c02797_aCO) {
        C02858_aDW.a(c02797_aCO.brd(), C06909_V.ARGB, n2);
        C05125_db.minecraft.UN().q(C02478_WO.aMA);
        C05125_db.iW.aW(768, 1);
        C06920_aF.matrixMode(5890);
        C06920_aF.glPushMatrix(false);
        C06920_aF.glScalef(0.5f, 0.5f, 0.5f, false);
        float f2 = (float)(C05125_db.minecraft.Ve() % 3000L) / 3000.0f / 8.0f * 16.0f;
        C06920_aF.glTranslatef(f2, 0.0f, 0.0f, false);
        C06920_aF.glRotatef(-50.0f, 0.0f, 0.0f, 1.0f, false);
        C06920_aF.matrixToBuffer(5890);
        C05125_db.jh.glUniformMatrix4(n, false, C06920_aF.getMatrixBuffer(5890));
        runnable.run();
        C06920_aF.glPopMatrix(false);
        C06920_aF.glPushMatrix(false);
        C06920_aF.glScalef(0.5f, 0.5f, 0.5f, false);
        float f3 = (float)(C05125_db.minecraft.Ve() % 4873L) / 4873.0f / 8.0f * 16.0f;
        C06920_aF.glTranslatef(-f3, 0.0f, 0.0f, false);
        C06920_aF.glRotatef(10.0f, 0.0f, 0.0f, 1.0f, false);
        C06920_aF.matrixToBuffer(5890);
        C05125_db.jh.glUniformMatrix4(n, false, C06920_aF.getMatrixBuffer(5890));
        runnable.run();
        C06920_aF.glPopMatrix(false);
        C06920_aF.matrixMode(5888);
        C05125_db.iW.aW(770, 771);
    }

    public static int a(int n, C06909_V c06909_V) {
        float f2 = c06909_V.getRedF(n);
        float f3 = c06909_V.getGreenF(n);
        float f4 = c06909_V.getBlueF(n);
        f2 /= 0.5019608f;
        f3 /= 0.2509804f;
        f4 /= 0.8f;
        f2 = C02524_XH.v(f2, 0.0f, 1.0f);
        f3 = C02524_XH.v(f3, 0.0f, 1.0f);
        f4 = C02524_XH.v(f4, 0.0f, 1.0f);
        return c06909_V.asFormat(c06909_V.getAlphaF(n), f2, f3, f4);
    }

    public static void a(int n, C06909_V c06909_V, int n2) {
        if (C05125_db.getInstance().fr().is1_16AndUp()) {
            n = C02858_aDW.a(n, c06909_V);
        }
        float f2 = c06909_V.getRedF(n);
        float f3 = c06909_V.getGreenF(n);
        float f4 = c06909_V.getBlueF(n);
        float f5 = c06909_V.getAlphaF(n);
        if (n2 == -1) {
            C05125_db.iW.color(f2, f3, f4, f5);
        } else {
            GL20.glUniform4f((int)n2, (float)f2, (float)f3, (float)f4, (float)f5);
        }
    }

    public static C02858_aDW bvf() {
        if (cwz == null) {
            cwz = new C02858_aDW();
        }
        return cwz;
    }
}

