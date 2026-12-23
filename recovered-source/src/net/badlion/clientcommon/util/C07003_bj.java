/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Math
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 *  org.joml.Quaternionf
 *  org.joml.Quaternionfc
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 */
package net.badlion.clientcommon.util;

import java.lang.reflect.Array;
import net.badlion.a.C02460_Vx;
import net.badlion.a.C05125_db;
import org.joml.Math;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public class C07003_bj<T> {
    private static final Matrix4f dv = new Matrix4f();
    private static final Quaternionf axl = new Quaternionf();
    private static final Quaternionf axm = new Quaternionf();
    private static final Vector3f cGS = new Vector3f();
    private static final Vector3f cGT = new Vector3f();
    private static final Vector3f scale = new Vector3f();

    public static <T> T[][] a(Class<? extends T> clazz, T[][] TArray, int n) {
        Object[][] objectArray = (Object[][])Array.newInstance(clazz, n, n);
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < n; ++j) {
                objectArray[i][j] = TArray[i][n - 1 - j];
            }
        }
        return objectArray;
    }

    public static <T> T[][] b(Class<? extends T> clazz, T[][] TArray, int n) {
        Object[][] objectArray = (Object[][])Array.newInstance(clazz, n, n);
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < n; ++j) {
                objectArray[i][j] = TArray[n - 1 - i][j];
            }
        }
        return objectArray;
    }

    public static <T> T[][] c(Class<? extends T> clazz, T[][] TArray, int n) {
        Object[][] objectArray = (Object[][])Array.newInstance(clazz, n, n);
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < n; ++j) {
                objectArray[j][n - 1 - i] = TArray[i][j];
            }
        }
        return objectArray;
    }

    public static <T> T[][] a(Class<? extends T> clazz, T[][] TArray, int n, int n2) {
        Object[][] objectArray = (Object[][])Array.newInstance(clazz, n, n2);
        for (int i = 0; i < n; ++i) {
            objectArray[i] = (Object[])TArray[i].clone();
        }
        return objectArray;
    }

    public static <T> String a(T[][] TArray) {
        StringBuilder stringBuilder = new StringBuilder();
        T[][] TArray2 = TArray;
        int n = TArray2.length;
        for (int i = 0; i < n; ++i) {
            T[] TArray3;
            for (T t : TArray3 = TArray2[i]) {
                if (t == null) {
                    stringBuilder.append('O');
                    continue;
                }
                stringBuilder.append(t.toString());
            }
        }
        return stringBuilder.toString();
    }

    public static Matrix4f a(Matrix4f matrix4f, Matrix4f matrix4f2, Matrix4f matrix4f3, float f2) {
        Quaternionf quaternionf = axl.identity();
        Quaternionf quaternionf2 = axm.identity();
        matrix4f.getUnnormalizedRotation(quaternionf);
        matrix4f2.getUnnormalizedRotation(quaternionf2);
        C07003_bj.a((Quaternionfc)quaternionf2, f2, quaternionf, quaternionf);
        Vector3f vector3f = scale.zero();
        matrix4f2.getScale(vector3f);
        Vector3f vector3f2 = cGS.zero();
        Vector3f vector3f3 = cGT.zero();
        matrix4f.getTranslation(vector3f2);
        matrix4f2.getTranslation(vector3f3);
        C02460_Vx c02460_Vx = C05125_db.minecraft.getRenderManager();
        vector3f2.lerp((Vector3fc)vector3f3, f2).add((float)(-c02460_Vx.act()), (float)(-c02460_Vx.acu()), (float)(-c02460_Vx.acv()));
        quaternionf.get(matrix4f3);
        matrix4f3.m30(vector3f2.x);
        matrix4f3.m31(vector3f2.y);
        matrix4f3.m32(vector3f2.z);
        matrix4f3.scale((Vector3fc)vector3f);
        return matrix4f3;
    }

    public static void a(Matrix4f matrix4f, Vector3f vector3f) {
        Matrix4f matrix4f2 = dv.identity();
        Vector3f vector3f2 = cGS.zero();
        vector3f2.set(matrix4f.m00(), matrix4f.m01(), matrix4f.m02());
        vector3f2.normalize();
        matrix4f2.m00(vector3f2.x);
        matrix4f2.m01(vector3f2.y);
        matrix4f2.m02(vector3f2.z);
        vector3f2.set(matrix4f.m10(), matrix4f.m11(), matrix4f.m12());
        vector3f2.normalize();
        matrix4f2.m10(vector3f2.x);
        matrix4f2.m11(vector3f2.y);
        matrix4f2.m12(vector3f2.z);
        vector3f2.set(matrix4f.m20(), matrix4f.m21(), matrix4f.m22());
        vector3f2.normalize();
        matrix4f2.m20(vector3f2.x);
        matrix4f2.m21(vector3f2.y);
        matrix4f2.m22(vector3f2.z);
        Quaternionf quaternionf = axl.setFromNormalized((Matrix4fc)matrix4f2);
        float f2 = Math.sqrt((float)(quaternionf.x * quaternionf.x + quaternionf.y * quaternionf.y + quaternionf.z * quaternionf.z));
        float f3 = (float)C07003_bj.atan2(quaternionf.w, f2);
        float f4 = Math.sqrt((float)(quaternionf.x * quaternionf.x + quaternionf.z * quaternionf.z));
        float f5 = (float)C07003_bj.atan2(quaternionf.y, f4);
        float f6 = (float)C07003_bj.atan2(quaternionf.z, quaternionf.x);
        vector3f.x = f3;
        vector3f.y = f5;
        vector3f.z = f6;
    }

    public static void a(Matrix4f matrix4f, Matrix4f matrix4f2, Matrix4f matrix4f3) {
        if (matrix4f == null) {
            matrix4f = matrix4f2;
        }
        Vector3f vector3f = cGS;
        vector3f.set(matrix4f.m00(), matrix4f.m01(), matrix4f.m02());
        float f2 = vector3f.length();
        vector3f.normalize();
        matrix4f3.m00(vector3f.x);
        matrix4f3.m01(vector3f.y);
        matrix4f3.m02(vector3f.z);
        vector3f.set(matrix4f.m10(), matrix4f.m11(), matrix4f.m12());
        float f3 = vector3f.length();
        vector3f.normalize();
        matrix4f3.m10(vector3f.x);
        matrix4f3.m11(vector3f.y);
        matrix4f3.m12(vector3f.z);
        vector3f.set(matrix4f.m20(), matrix4f.m21(), matrix4f.m22());
        float f4 = vector3f.length();
        vector3f.normalize();
        matrix4f3.m20(vector3f.x);
        matrix4f3.m21(vector3f.y);
        matrix4f3.m22(vector3f.z);
        Quaternionf quaternionf = axl.identity().setFromNormalized((Matrix4fc)matrix4f3);
        vector3f.set(matrix4f2.m00(), matrix4f2.m01(), matrix4f2.m02());
        vector3f.normalize();
        matrix4f3.m00(vector3f.x);
        matrix4f3.m01(vector3f.y);
        matrix4f3.m02(vector3f.z);
        vector3f.set(matrix4f2.m10(), matrix4f2.m11(), matrix4f2.m12());
        vector3f.normalize();
        matrix4f3.m10(vector3f.x);
        matrix4f3.m11(vector3f.y);
        matrix4f3.m12(vector3f.z);
        vector3f.set(matrix4f2.m20(), matrix4f2.m21(), matrix4f2.m22());
        vector3f.normalize();
        matrix4f3.m20(vector3f.x);
        matrix4f3.m21(vector3f.y);
        matrix4f3.m22(vector3f.z);
        Quaternionf quaternionf2 = axm.identity().setFromNormalized((Matrix4fc)matrix4f3);
        float f5 = Math.sqrt((float)(quaternionf.x * quaternionf.x + quaternionf.y * quaternionf.y + quaternionf.z * quaternionf.z));
        float f6 = (float)C07003_bj.atan2(quaternionf.w, f5);
        float f7 = Math.sqrt((float)(quaternionf.x * quaternionf.x + quaternionf.z * quaternionf.z));
        float f8 = (float)C07003_bj.atan2(quaternionf.y, f7);
        float f9 = (float)C07003_bj.atan2(quaternionf.z, quaternionf.x);
        matrix4f3.m00(f6);
        matrix4f3.m01(f8);
        matrix4f3.m02(f9);
        matrix4f3.m10(matrix4f.m30());
        matrix4f3.m11(matrix4f.m31());
        matrix4f3.m12(matrix4f.m32());
        f5 = Math.sqrt((float)(quaternionf2.x * quaternionf2.x + quaternionf2.y * quaternionf2.y + quaternionf2.z * quaternionf2.z));
        f6 = (float)C07003_bj.atan2(quaternionf2.w, f5);
        f7 = Math.sqrt((float)(quaternionf2.x * quaternionf2.x + quaternionf2.z * quaternionf2.z));
        f8 = (float)C07003_bj.atan2(quaternionf2.y, f7);
        f9 = (float)C07003_bj.atan2(quaternionf2.z, quaternionf2.x);
        matrix4f3.m20(f6);
        matrix4f3.m21(f8);
        matrix4f3.m22(f9);
        matrix4f3.m30(matrix4f2.m30());
        matrix4f3.m31(matrix4f2.m31());
        matrix4f3.m32(matrix4f2.m32());
        matrix4f3.m03(f2);
        matrix4f3.m13(f3);
        matrix4f3.m23(f4);
    }

    private static double atan2(double d2, double d3) {
        double d4 = d3 >= 0.0 ? d3 : -d3;
        double d5 = d2 >= 0.0 ? d2 : -d2;
        double d6 = (d4 < d5 ? d4 : d5) / (d4 > d5 ? d4 : d5);
        double d7 = d6 * d6;
        double d8 = ((-0.0464964749 * d7 + 0.15931422) * d7 - 0.327622764) * d7 * d6 + d6;
        if (d5 > d4) {
            d8 = 1.57079637 - d8;
        }
        if (d3 < 0.0) {
            d8 = 3.14159274 - d8;
        }
        return d2 >= 0.0 ? d8 : -d8;
    }

    public static Quaternionf a(Quaternionfc quaternionfc, float f2, Quaternionf quaternionf, Quaternionf quaternionf2) {
        float f3;
        float f4;
        float f5 = Math.fma((float)quaternionf.x, (float)quaternionfc.x(), (float)Math.fma((float)quaternionf.y, (float)quaternionfc.y(), (float)Math.fma((float)quaternionf.z, (float)quaternionfc.z(), (float)(quaternionf.w * quaternionfc.w()))));
        float f6 = Math.abs((float)f5);
        if (1.0f - f6 > 1.0E-6f) {
            float f7 = 1.0f - f6 * f6;
            float f8 = Math.invsqrt((float)f7);
            float f9 = (float)C07003_bj.atan2(f7 * f8, f6);
            f4 = (float)(Math.sin((double)((1.0 - (double)f2) * (double)f9)) * (double)f8);
            f3 = Math.sin((float)(f2 * f9)) * f8;
        } else {
            f4 = 1.0f - f2;
            f3 = f2;
        }
        f3 = f5 >= 0.0f ? f3 : -f3;
        quaternionf2.x = Math.fma((float)f4, (float)quaternionf.x, (float)(f3 * quaternionfc.x()));
        quaternionf2.y = Math.fma((float)f4, (float)quaternionf.y, (float)(f3 * quaternionfc.y()));
        quaternionf2.z = Math.fma((float)f4, (float)quaternionf.z, (float)(f3 * quaternionfc.z()));
        quaternionf2.w = Math.fma((float)f4, (float)quaternionf.w, (float)(f3 * quaternionfc.w()));
        return quaternionf;
    }
}

