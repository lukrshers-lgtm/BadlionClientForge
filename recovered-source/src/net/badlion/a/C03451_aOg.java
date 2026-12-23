/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3f
 *  org.joml.Vector4f
 */
package net.badlion.a;

import net.badlion.a.C03376_aNK;
import org.joml.Vector3f;
import org.joml.Vector4f;

@C03376_aNK
public class C03451_aOg {
    private Vector3f translate;
    private Vector4f rotate;
    private Vector3f scale;

    public C03451_aOg(Vector3f vector3f) {
        this.translate = vector3f;
    }

    public C03451_aOg() {
    }

    public Vector3f bII() {
        return this.translate;
    }

    public Vector4f bIJ() {
        return this.rotate;
    }

    public Vector3f bIK() {
        return this.scale;
    }

    public void j(Vector3f vector3f) {
        this.translate = vector3f;
    }

    public void h(Vector4f vector4f) {
        this.rotate = vector4f;
    }

    public void k(Vector3f vector3f) {
        this.scale = vector3f;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof C03451_aOg)) {
            return false;
        }
        C03451_aOg c03451_aOg = (C03451_aOg)object;
        if (!c03451_aOg.G(this)) {
            return false;
        }
        Vector3f vector3f = this.bII();
        Vector3f vector3f2 = c03451_aOg.bII();
        if (vector3f == null ? vector3f2 != null : !vector3f.equals(vector3f2)) {
            return false;
        }
        Vector4f vector4f = this.bIJ();
        Vector4f vector4f2 = c03451_aOg.bIJ();
        if (vector4f == null ? vector4f2 != null : !vector4f.equals(vector4f2)) {
            return false;
        }
        Vector3f vector3f3 = this.bIK();
        Vector3f vector3f4 = c03451_aOg.bIK();
        return !(vector3f3 == null ? vector3f4 != null : !vector3f3.equals(vector3f4));
    }

    protected boolean G(Object object) {
        return object instanceof C03451_aOg;
    }

    public int hashCode() {
        int n = 59;
        int n2 = 1;
        Vector3f vector3f = this.bII();
        n2 = n2 * 59 + (vector3f == null ? 43 : vector3f.hashCode());
        Vector4f vector4f = this.bIJ();
        n2 = n2 * 59 + (vector4f == null ? 43 : vector4f.hashCode());
        Vector3f vector3f2 = this.bIK();
        n2 = n2 * 59 + (vector3f2 == null ? 43 : vector3f2.hashCode());
        return n2;
    }

    public String toString() {
        return "PerspectiveData(translate=" + this.bII() + ", rotate=" + this.bIJ() + ", scale=" + this.bIK() + ")";
    }
}

