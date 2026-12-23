/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3f
 *  org.joml.Vector4f
 */
package net.badlion.a;

import net.badlion.a.C02839_aDD;
import net.badlion.a.C05125_db;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class C02922_aEh {
    private C02839_aDD cxm;
    private Vector4f cxn;
    private Vector3f cxo;
    private float scale;

    public C02922_aEh(C02839_aDD c02839_aDD, Vector4f vector4f, Vector3f vector3f, float f2) {
        this.cxm = c02839_aDD;
        this.cxn = vector4f;
        this.cxo = vector3f;
        this.scale = f2;
    }

    public float bvz() {
        if (this.cxn != null) {
            C05125_db.iW.A(this.cxn.x, this.cxn.y, this.cxn.z, this.cxn.w);
        }
        if (this.cxo != null) {
            C05125_db.iW.s(this.cxo.x, this.cxo.y, this.cxo.z);
        }
        return this.scale;
    }

    public boolean bun() {
        return this.cxm.buP();
    }

    public void buo() {
        this.cxm.aj(null);
    }
}

