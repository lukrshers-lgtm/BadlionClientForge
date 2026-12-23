/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2d
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 *  org.joml.Vector3ic
 */
package net.badlion.a;

import net.badlion.a.C02524_XH;
import net.badlion.a.C02525_XI;
import org.joml.Vector2d;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.joml.Vector3ic;

public final class C03208_aKB {
    private C03208_aKB() {
        throw new IllegalStateException();
    }

    public static Vector2d m(Vector3dc vector3dc) {
        return new Vector2d(vector3dc.x(), vector3dc.z());
    }

    public static C02525_XI c(Vector3ic vector3ic) {
        return new C02525_XI(vector3ic.x(), vector3ic.y(), vector3ic.z());
    }

    public static Vector3d a(Vector3d vector3d, float f2) {
        float f3 = (float)C02524_XH.cos(f2);
        float f4 = (float)C02524_XH.sin(f2);
        double d2 = vector3d.x() * (double)f3 + vector3d.z() * (double)f4;
        double d3 = vector3d.z() * (double)f3 - vector3d.x() * (double)f4;
        vector3d.x = d2;
        vector3d.z = d3;
        return vector3d;
    }
}

