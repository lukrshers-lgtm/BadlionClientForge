/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.AxisAngle4f
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 *  org.joml.Quaternionf
 *  org.joml.Vector2f
 *  org.joml.Vector2fc
 *  org.joml.Vector2i
 *  org.joml.Vector2ic
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 *  org.joml.Vector3i
 *  org.joml.Vector3ic
 *  org.joml.Vector4f
 *  org.joml.Vector4fc
 */
package net.badlion.clientcommon.util;

import java.nio.FloatBuffer;
import net.badlion.a.C05129_df;
import net.badlion.clientcommon.util.C06894_I;
import org.joml.AxisAngle4f;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Quaternionf;
import org.joml.Vector2f;
import org.joml.Vector2fc;
import org.joml.Vector2i;
import org.joml.Vector2ic;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector3i;
import org.joml.Vector3ic;
import org.joml.Vector4f;
import org.joml.Vector4fc;

public final class C07002_bi {
    public static final Matrix4fc cGM = new Matrix4f();
    public static final Vector2fc cGN = new Vector2f();
    public static final Vector2ic cGO = new Vector2i();
    public static final Vector3fc cGP = new Vector3f();
    public static final Vector4fc cGQ = new Vector4f();
    public static final Vector3dc cGR = new Vector3d();

    private C07002_bi() {
    }

    public static Vector2f bBP() {
        return C07002_bi.bBY().cDH.bAI().zero();
    }

    public static Vector2f ae(float f2, float f3) {
        return C07002_bi.bBY().cDH.bAI().set(f2, f3);
    }

    public static Vector2f a(Vector2fc vector2fc) {
        return C07002_bi.bBY().cDH.bAI().set(vector2fc);
    }

    public static Vector2i bBQ() {
        return C07002_bi.bBY().cDI.bAI().zero();
    }

    public static Vector2i cc(int n, int n2) {
        return C07002_bi.bBY().cDI.bAI().set(n, n2);
    }

    public static Vector2i b(Vector2ic vector2ic) {
        return C07002_bi.bBY().cDI.bAI().set(vector2ic);
    }

    public static Vector3f bBR() {
        return C07002_bi.bBY().cDJ.bAI().zero();
    }

    public static Vector3f N(float f2, float f3, float f4) {
        return C07002_bi.bBY().cDJ.bAI().set(f2, f3, f4);
    }

    public static Vector3f i(Vector3fc vector3fc) {
        return C07002_bi.bBY().cDJ.bAI().set(vector3fc);
    }

    public static Vector3i bBS() {
        return C07002_bi.bBY().cDK.bAI().zero();
    }

    public static Vector3i as(int n, int n2, int n3) {
        return C07002_bi.bBY().cDK.bAI().set(n, n2, n3);
    }

    public static Vector3i b(Vector3ic vector3ic) {
        return C07002_bi.bBY().cDK.bAI().set(vector3ic);
    }

    public static Vector3d bBT() {
        return C07002_bi.bBY().cDL.bAI().zero();
    }

    public static Vector3d Z(double d2, double d3, double d4) {
        return C07002_bi.bBY().cDL.bAI().set(d2, d3, d4);
    }

    public static Vector3d l(Vector3dc vector3dc) {
        return C07002_bi.bBY().cDL.bAI().set(vector3dc);
    }

    public static Vector4f bBU() {
        return C07002_bi.bBY().cDM.bAI().zero();
    }

    public static Vector4f G(float f2, float f3, float f4, float f5) {
        return C07002_bi.bBY().cDM.bAI().set(f2, f3, f4, f5);
    }

    public static Vector4f a(Vector4fc vector4fc) {
        return C07002_bi.bBY().cDM.bAI().set(vector4fc);
    }

    public static AxisAngle4f bBV() {
        return C07002_bi.bBY().cDO.bAI().set(0.0f, 0.0f, 0.0f, 1.0f);
    }

    public static AxisAngle4f H(float f2, float f3, float f4, float f5) {
        return C07002_bi.bBY().cDO.bAI().set(f2, f3, f4, f5);
    }

    public static Quaternionf bBW() {
        return C07002_bi.bBY().cDN.bAI().set(0.0f, 0.0f, 0.0f, 1.0f);
    }

    public static Quaternionf a(AxisAngle4f axisAngle4f) {
        return C07002_bi.bBY().cDN.bAI().set(axisAngle4f);
    }

    public static Matrix4f bBX() {
        return C07002_bi.bBY().cDP.bAI().identity();
    }

    public static Matrix4f a(Matrix4fc matrix4fc) {
        return C07002_bi.bBY().cDP.bAI().set(matrix4fc);
    }

    public static Matrix4f e(FloatBuffer floatBuffer) {
        return C07002_bi.bBY().cDP.bAI().set(floatBuffer);
    }

    private static C06894_I bBY() {
        return C05129_df.gf().kY;
    }
}

