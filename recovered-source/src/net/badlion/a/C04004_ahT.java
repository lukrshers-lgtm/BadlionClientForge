/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import org.joml.Vector3d;
import org.joml.Vector3dc;

public final class C04004_ahT {
    private C04004_ahT() {
    }

    public static Vector3dc a(Vector3dc vector3dc, Vector3dc vector3dc2, Vector3dc vector3dc3, float f2) {
        double d2 = (double)((1.0f - f2) * (1.0f - f2)) * vector3dc.x() + (double)((1.0f - f2) * 2.0f * f2) * vector3dc2.x() + (double)(f2 * f2) * vector3dc3.x();
        double d3 = (double)((1.0f - f2) * (1.0f - f2)) * vector3dc.y() + (double)((1.0f - f2) * 2.0f * f2) * vector3dc2.y() + (double)(f2 * f2) * vector3dc3.y();
        double d4 = (double)((1.0f - f2) * (1.0f - f2)) * vector3dc.z() + (double)((1.0f - f2) * 2.0f * f2) * vector3dc2.z() + (double)(f2 * f2) * vector3dc3.z();
        return new Vector3d(d2, d3, d4);
    }

    public static Vector3dc a(Vector3dc vector3dc, Vector3dc vector3dc2, Vector3dc vector3dc3, Vector3dc vector3dc4, float f2) {
        double d2 = (double)((1.0f - f2) * (1.0f - f2) * (1.0f - f2)) * vector3dc.x() + (double)((1.0f - f2) * (1.0f - f2) * 3.0f * f2) * vector3dc2.x() + (double)((1.0f - f2) * 3.0f * f2 * f2) * vector3dc3.x() + (double)(f2 * f2 * f2) * vector3dc4.x();
        double d3 = (double)((1.0f - f2) * (1.0f - f2) * (1.0f - f2)) * vector3dc.y() + (double)((1.0f - f2) * (1.0f - f2) * 3.0f * f2) * vector3dc2.y() + (double)((1.0f - f2) * 3.0f * f2 * f2) * vector3dc3.y() + (double)(f2 * f2 * f2) * vector3dc4.y();
        double d4 = (double)((1.0f - f2) * (1.0f - f2) * (1.0f - f2)) * vector3dc.z() + (double)((1.0f - f2) * (1.0f - f2) * 3.0f * f2) * vector3dc2.z() + (double)((1.0f - f2) * 3.0f * f2 * f2) * vector3dc3.z() + (double)(f2 * f2 * f2) * vector3dc4.z();
        return new Vector3d(d2, d3, d4);
    }
}

