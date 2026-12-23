/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package net.badlion.clientcommon.mods.render.keystrokes.animations;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02524_XH;
import net.badlion.a.C04004_ahT;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public enum C06811_a {
    EASE(0.25f, 0.1f, 0.25f, 1.0f, C01883_LC.cW("Ease")),
    LINEAR(0.0f, 0.0f, 1.0f, 1.0f, C01883_LC.cW("Linear")),
    EASE_IN(0.42f, 0.0f, 1.0f, 1.0f, C01883_LC.cW("Ease in")),
    EASE_OUT(0.0f, 0.0f, 0.58f, 1.0f, C01883_LC.cW("Ease out")),
    EASE_IN_OUT(0.42f, 0.0f, 0.58f, 1.0f, C01883_LC.cW("Ease in out"));

    private static final Vector3dc p0;
    private static final Vector3dc p3;
    private final Vector3dc p1;
    private final Vector3dc p2;
    private final String name;

    private C06811_a(float f2, float f3, float f4, float f5, String string2) {
        this.p1 = new Vector3d((double)f2, (double)f3, 0.0);
        this.p2 = new Vector3d((double)f4, (double)f5, 0.0);
        this.name = string2;
    }

    public float compute(float f2) {
        return C02524_XH.v((float)C04004_ahT.a(p0, this.p1, this.p2, p3, f2).y(), 0.0f, 1.0f);
    }

    public String getName() {
        return C01883_LC.translate(this.name, new Object[0]);
    }

    static {
        p0 = new Vector3d(0.0, 0.0, 0.0);
        p3 = new Vector3d(1.0, 1.0, 0.0);
    }
}

