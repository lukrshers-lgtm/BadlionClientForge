/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Quaternionf
 *  org.joml.Quaternionfc
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 */
package net.badlion.a;

import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public class C03089_aHp {
    public int cAs;
    public Vector3f cAn;
    public Quaternionf cAw;

    public C03089_aHp() {
    }

    public C03089_aHp(Vector3f vector3f, Vector3f vector3f2) {
        this.cAn = new Vector3f((Vector3fc)vector3f);
        this.cAw = new Quaternionf(vector3f2.x, vector3f2.y, vector3f2.z, 0.0f);
    }

    public C03089_aHp a(C03089_aHp c03089_aHp) {
        this.cAs = c03089_aHp.cAs;
        Vector3f vector3f = this.cAn;
        if (vector3f == null) {
            this.cAn = new Vector3f((Vector3fc)c03089_aHp.cAn);
        } else {
            vector3f.set((Vector3fc)c03089_aHp.cAn);
        }
        Quaternionf quaternionf = this.cAw;
        Quaternionf quaternionf2 = c03089_aHp.cAw;
        if (quaternionf == null) {
            this.cAw = new Quaternionf(quaternionf2.x, quaternionf2.y, quaternionf2.z, quaternionf2.w);
        } else {
            quaternionf.set(quaternionf2.x, quaternionf2.y, quaternionf2.z, quaternionf2.w);
        }
        return this;
    }

    public static C03089_aHp a(C03089_aHp c03089_aHp, C03089_aHp c03089_aHp2, float f2, C03089_aHp c03089_aHp3) {
        c03089_aHp3.a(c03089_aHp);
        c03089_aHp3.cAs = c03089_aHp.cAs;
        Vector3f vector3f = c03089_aHp3.cAn;
        if (vector3f == null) {
            vector3f = new Vector3f();
        }
        c03089_aHp3.cAn = c03089_aHp.cAn.lerp((Vector3fc)c03089_aHp2.cAn, f2, vector3f);
        Quaternionf quaternionf = c03089_aHp3.cAw;
        if (quaternionf == null) {
            quaternionf = new Quaternionf();
        }
        c03089_aHp3.cAw = c03089_aHp.cAw.slerp((Quaternionfc)c03089_aHp2.cAw, f2, quaternionf);
        return c03089_aHp3;
    }

    public static C03089_aHp a(C03089_aHp c03089_aHp, C03089_aHp c03089_aHp2, float f2) {
        return C03089_aHp.a(c03089_aHp, c03089_aHp2, f2, new C03089_aHp());
    }
}

