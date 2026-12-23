/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 */
package net.badlion.a;

import java.nio.FloatBuffer;
import net.badlion.a.C02918_aEd;
import net.badlion.a.C03248_aKp;
import org.joml.Vector3f;
import org.joml.Vector3fc;

class C02921_aEg
extends C03248_aKp<Vector3f> {
    private final Vector3f cxc;
    private final Vector3f cxd;
    private final Vector3f cxe;
    private final Vector3f cxf;
    final /* synthetic */ C02918_aEd cxl;

    C02921_aEg(C02918_aEd c02918_aEd, int n, int n2, int n3, FloatBuffer floatBuffer) {
        this.cxl = c02918_aEd;
        super(n, n2, n3, floatBuffer);
        this.cxc = new Vector3f();
        this.cxd = new Vector3f();
        this.cxe = new Vector3f();
        this.cxf = new Vector3f();
    }

    @Override
    public void a(Vector3f vector3f, int n, FloatBuffer floatBuffer) {
        int n2 = n / 3;
        int n3 = n2 * 5;
        if (n2 % 2 == 0) {
            this.cxc.set(n3, floatBuffer);
            this.cxd.set(n3 + 5, floatBuffer);
            this.cxe.set(n3 + 10, floatBuffer);
        } else {
            this.cxc.set(n3 + 5, floatBuffer);
            this.cxd.set(n3, floatBuffer);
            this.cxe.set(n3 + 10, floatBuffer);
        }
        this.cxd.sub((Vector3fc)this.cxc, vector3f);
        this.cxe.sub((Vector3fc)this.cxc, this.cxf);
        float f = vector3f.y * this.cxf.z - vector3f.z * this.cxf.y;
        float f2 = vector3f.z * this.cxf.x - vector3f.x * this.cxf.z;
        float f3 = vector3f.x * this.cxf.y - vector3f.y * this.cxf.x;
        vector3f.set(f, f2, f3).normalize();
    }
}

