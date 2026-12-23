/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Joiner
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Matrix3f
 *  org.joml.Matrix3x2f
 *  org.joml.Matrix3x2fc
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 *  org.joml.Vector2i
 *  org.joml.Vector3dc
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.clientcommon.util;

import com.google.common.base.Joiner;
import java.io.Closeable;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Objects;
import net.badlion.a.C02745_aBP;
import net.badlion.a.C03147_aIu;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.render.C06634_aL;
import net.badlion.clientcommon.util.C06921_aG;
import net.badlion.clientcommon.util.C06922_aH;
import net.badlion.clientcommon.util.C06923_aI;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Matrix3f;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector2i;
import org.joml.Vector3dc;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

@C02745_aBP
public class C06920_aF {
    private static final Logger LOGGER = LogManager.getLogger(C06920_aF.class);
    private static final boolean cFN;
    private static final C03147_aIu cFO;
    private static final C03147_aIu cFP;
    private static final C03147_aIu cFQ;
    private static final C03147_aIu cFR;
    public static boolean cFS;
    public static boolean cFT;
    public static int cFU;
    public static final FloatBuffer cFV;
    public static int cFW;
    public static C03147_aIu cFX;
    public static final int[] cFY;
    private static final Matrix4f cFZ;
    public static Vector3f cGa;
    public static Vector3f cGb;
    public static FloatBuffer cGc;
    public static int cGd;
    public static Vector2i cGe;
    private static final FloatBuffer cGf;
    private static final Matrix3f cGg;
    public static boolean cGh;
    private static final N08490_b cGi;
    private static final N08490_b cGj;

    public static void setLightMatrix() {
        FloatBuffer floatBuffer = C06920_aF.mapMatrixStack(5888).bzy();
        cGc.put(floatBuffer);
        floatBuffer.position(0);
        cGc.position(0);
    }

    public static void identity() {
        C06920_aF.identity(true);
    }

    public static void identity(boolean bl) {
        cFX.bzz().bBz().identity();
        if (bl && !C06920_aF.isBlockingGL()) {
            GL11.glLoadIdentity();
        }
    }

    public static void multMatrix(Matrix4f matrix4f) {
        C06920_aF.multMatrix(matrix4f, true);
    }

    public static void multMatrix(Matrix4f matrix4f, boolean bl) {
        C03147_aIu c03147_aIu = cFX;
        c03147_aIu.bzz().bBz().mul((Matrix4fc)matrix4f);
        if (bl && !C06920_aF.isBlockingGL()) {
            c03147_aIu.bzx();
            C05125_db.iW.c(c03147_aIu.bzy());
        }
    }

    public static void multMatrix(Matrix3x2f matrix3x2f) {
        C06920_aF.multMatrix(matrix3x2f, true);
    }

    public static void multMatrix(Matrix3x2f matrix3x2f, boolean bl) {
        C03147_aIu c03147_aIu = cFX;
        c03147_aIu.bzz().bBz().mul((Matrix3x2fc)matrix3x2f);
        if (bl && !C06920_aF.isBlockingGL()) {
            c03147_aIu.bzx();
            C05125_db.iW.c(c03147_aIu.bzy());
        }
    }

    public static void matrixMode(int n) {
        C06920_aF.matrixMode(n, true);
    }

    public static void matrixMode(int n, boolean bl) {
        if (cFW != n) {
            cFW = n;
            cFX = C06920_aF.mapMatrixStack(n);
        }
        if (bl && !C06920_aF.isBlockingGL()) {
            C05125_db.iW.matrixMode(n);
        }
    }

    public static void matrixToBuffer(int n) {
        C06920_aF.mapMatrixStack(n).bzx();
    }

    public static FloatBuffer getMatrixBuffer(int n) {
        return C06920_aF.mapMatrixStack(n).bzy();
    }

    public static Matrix4f getMatrix(int n) {
        return C06920_aF.mapMatrixStack(n).bzz().bBz();
    }

    public static N08490_b push(boolean bl) {
        C06920_aF.glPushMatrix(bl);
        return bl ? cGj : cGi;
    }

    public static N08490_b push(String string, boolean bl) {
        C06920_aF.glPushMatrix(bl);
        if (string == null) {
            return bl ? cGj : cGi;
        }
        return new C06923_aI(string, bl);
    }

    public static void glPushMatrix() {
        C06920_aF.glPushMatrix(true);
    }

    public static void glPushMatrix(boolean bl) {
        C06920_aF.glPushMatrix(null, bl);
    }

    public static void glPushMatrix(String string) {
        C06920_aF.glPushMatrix(string, true);
    }

    public static void glPushMatrix(String string, boolean bl) {
        N08489_a n08489_a = cFX.bzz();
        N08489_a n08489_a2 = cFX.bzA();
        n08489_a2.cGl.set((Matrix4fc)n08489_a.cGl);
        n08489_a2.id = string;
        if (bl && !C06920_aF.isBlockingGL()) {
            C05125_db.iW.aet();
        }
    }

    public static void glPopMatrix() {
        C06920_aF.glPopMatrix(true);
    }

    public static void glPopMatrix(boolean bl) {
        C06920_aF.glPopMatrix(null, bl);
    }

    public static void glPopMatrix(String string) {
        C06920_aF.glPopMatrix(string, true);
    }

    public static void glPopMatrix(String string, boolean bl) {
        N08489_a n08489_a;
        if (C06920_aF.cFX.cBt >= 0 && !Objects.equals((n08489_a = cFX.bzz()).id, string)) {
            C06920_aF.reportMatrixIdMismatch(string, n08489_a);
            return;
        }
        if (--C06920_aF.cFX.cBt < 0) {
            LOGGER.error((Object)new IllegalStateException("GL stack underflow!!!"));
        }
        if (bl && !C06920_aF.isBlockingGL()) {
            C05125_db.iW.aeu();
        }
    }

    public static void glScalef(float f2, float f3, float f4) {
        C06920_aF.glScalef(f2, f3, f4, true);
    }

    public static void glScalef(float f2, float f3, float f4, boolean bl) {
        if (f2 == 1.0f && f3 == 1.0f && f4 == 1.0f) {
            return;
        }
        cFX.bzz().L(f2, f3, f4);
        if (bl && !C06920_aF.isBlockingGL()) {
            C05125_db.iW.r(f2, f3, f4);
        }
    }

    public static void glScaled(double d2, double d3, double d4) {
        C06920_aF.glScaled(d2, d3, d4, true);
    }

    public static void glScaled(double d2, double d3, double d4, boolean bl) {
        if (d2 == 1.0 && d3 == 1.0 && d4 == 1.0) {
            return;
        }
        cFX.bzz().L((float)d2, (float)d3, (float)d4);
        if (bl && !C06920_aF.isBlockingGL()) {
            C05125_db.iW.y(d2, d3, d4);
        }
    }

    public static void glTranslated(Vector3dc vector3dc) {
        C06920_aF.glTranslated(vector3dc.x(), vector3dc.y(), vector3dc.z());
    }

    public static void glTranslated(double d2, double d3, double d4) {
        C06920_aF.glTranslated(d2, d3, d4, true);
    }

    public static void glTranslated(double d2, double d3, double d4, boolean bl) {
        cFX.bzz().M((float)d2, (float)d3, (float)d4);
        if (bl && !C06920_aF.isBlockingGL()) {
            C05125_db.iW.z(d2, d3, d4);
        }
    }

    public static void glTranslatef(Vector3fc vector3fc) {
        C06920_aF.glTranslatef(vector3fc.x(), vector3fc.y(), vector3fc.z());
    }

    public static void glTranslatef(float f2, float f3, float f4) {
        C06920_aF.glTranslatef(f2, f3, f4, true);
    }

    public static void glTranslatef(float f2, float f3, float f4, boolean bl) {
        cFX.bzz().M(f2, f3, f4);
        if (bl && !C06920_aF.isBlockingGL()) {
            C05125_db.iW.s(f2, f3, f4);
        }
    }

    public static void glRotatef(float f2, float f3, float f4, float f5) {
        C06920_aF.glRotatef(f2, f3, f4, f5, true);
    }

    public static void glRotatef(float f2, float f3, float f4, float f5, boolean bl) {
        cFX.bzz().F(f2, f3, f4, f5);
        if (bl && !C06920_aF.isBlockingGL()) {
            C05125_db.iW.A(f2, f3, f4, f5);
        }
    }

    public static void glPerspective(float f2, float f3, float f4, float f5) {
        C06920_aF.glPerspective(f2, f3, f4, f5, true);
    }

    public static void glPerspective(float f2, float f3, float f4, float f5, boolean bl) {
        float f6 = f2 / 2.0f * (float)Math.PI / 180.0f;
        float f7 = f5 - f4;
        float f8 = (float)Math.sin(f6);
        if (f7 != 0.0f && f8 != 0.0f && f3 != 0.0f) {
            float f9 = (float)Math.cos(f6) / f8;
            Matrix4f matrix4f = cFZ;
            matrix4f.m00(f9 / f3);
            matrix4f.m11(f9);
            matrix4f.m22(-(f5 + f4) / f7);
            matrix4f.m32(-2.0f * f4 * f5 / f7);
            C06920_aF.multMatrix(matrix4f, bl);
        }
    }

    public static void glOrtho(float f2, float f3, float f4, float f5, float f6, float f7) {
        C06920_aF.glOrtho(f2, f3, f4, f5, f6, f7, true);
    }

    public static void glOrtho(float f2, float f3, float f4, float f5, float f6, float f7, boolean bl) {
        cFX.bzz().bBz().ortho(f2, f3, f4, f5, f6, f7);
        if (bl && !C06920_aF.isBlockingGL()) {
            GL11.glOrtho((double)f2, (double)f3, (double)f4, (double)f5, (double)f6, (double)f7);
        }
    }

    public static void viewport(int n, int n2, int n3, int n4) {
        C06920_aF.viewport(n, n2, n3, n4, true);
    }

    public static void viewport(int n, int n2, int n3, int n4, boolean bl) {
        C06920_aF.cFY[0] = n;
        C06920_aF.cFY[1] = n2;
        C06920_aF.cFY[2] = n3;
        C06920_aF.cFY[3] = n4;
        if (bl && !C06920_aF.isBlockingGL()) {
            GL11.glViewport((int)n, (int)n2, (int)n3, (int)n4);
        }
    }

    public static void reset() {
        C06920_aF.cFX.cBt = 0;
    }

    public static void updateProjectionMatrix() {
        C05125_db.iW.c(C06920_aF.getMatrix(5889));
    }

    public static void updateModelViewMatrix() {
        C05125_db.iW.b(C06920_aF.getMatrix(5888));
    }

    public static FloatBuffer getNormalMatrixBuffer() {
        return cGf;
    }

    public static void setupNormalMatrixForHud() {
        cGg.get(cGf);
    }

    public static void bindLightmap() {
        C06634_aL c06634_aL = C05125_db.getInstance().getWrapper().getActiveModProfile().getFullbright();
        if (c06634_aL.useFullbright()) {
            C05125_db.minecraft.UN().q(c06634_aL.getFullbrightLightmapTexture());
        } else {
            C05125_db.iW.cw(cGd);
        }
    }

    public static FloatBuffer createDirectFloatBuffer(int n) {
        return C05125_db.je.createDirectFloatBuffer(n);
    }

    public static boolean isBlockingGL() {
        return cFN || cFS;
    }

    private static void reportMatrixIdMismatch(String string, N08489_a n08489_a) {
        ArrayList<String> arrayList = new ArrayList<String>();
        for (N08489_a n08489_a2 : cFX.bzB()) {
            arrayList.add(n08489_a2.id == null ? "null" : n08489_a2.id);
        }
        String string2 = "matrices: " + Joiner.on((String)",").join(arrayList);
        if (C05125_db.jZ == null || C05125_db.jZ.isEmpty()) {
            C05125_db.jZ = string2;
            throw new IllegalStateException("Mismatched opengl push / pop: " + n08489_a.id + " -> " + string);
        }
        C05125_db.jZ = C05125_db.jZ + string2;
    }

    private static C03147_aIu mapMatrixStack(int n) {
        switch (n) {
            case 5888: {
                return cFO;
            }
            case 5889: {
                return cFP;
            }
            case 5890: {
                return cFQ;
            }
        }
        if (n == 6144) {
            return cFR;
        }
        throw new IllegalArgumentException("Unknown matrix mode: " + n);
    }

    static {
        cFO = new C03147_aIu();
        cFP = new C03147_aIu();
        cFQ = new C03147_aIu();
        cFR = new C03147_aIu();
        cFS = false;
        cFT = false;
        cFU = 0;
        cFV = BufferUtils.createFloatBuffer((int)16);
        cFY = new int[4];
        cFZ = new Matrix4f();
        cGa = new Vector3f();
        cGb = new Vector3f();
        cGc = BufferUtils.createFloatBuffer((int)16);
        cGe = new Vector2i();
        cGf = BufferUtils.createFloatBuffer((int)9);
        cGg = new Matrix3f();
        cGi = new C06921_aG();
        cGj = new C06922_aH();
        cFN = C05125_db.getInstance().fr().is1_17AndUp();
        C06920_aF.matrixMode(5888, false);
        cFZ.identity().m23(-1.0f).m33(0.0f);
    }

    public static interface N08490_b
    extends Closeable {
        @Override
        public void close();
    }

    public static class N08489_a {
        private final Matrix4f cGl = new Matrix4f();
        private String id = null;

        public N08489_a() {
            this.cGl.identity();
        }

        public N08489_a(N08489_a n08489_a) {
            this.cGl.set((Matrix4fc)n08489_a.cGl);
            this.id = n08489_a.id;
        }

        public void L(float f2, float f3, float f4) {
            this.cGl.scale(f2, f3, f4);
        }

        public void M(float f2, float f3, float f4) {
            this.cGl.translate(f2, f3, f4);
        }

        public Matrix4f bBz() {
            return this.cGl;
        }

        public String getId() {
            return this.id;
        }

        public void F(float f2, float f3, float f4, float f5) {
            float f6 = (float)(1.0 / Math.sqrt(f3 * f3 + f4 * f4 + f5 * f5));
            this.cGl.rotate((float)Math.toRadians(f2), f3 *= f6, f4 *= f6, f5 *= f6);
        }
    }
}

