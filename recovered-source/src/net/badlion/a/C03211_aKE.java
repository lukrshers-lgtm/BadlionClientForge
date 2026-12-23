/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 */
package net.badlion.a;

import org.joml.Vector3f;
import org.joml.Vector3fc;

public class C03211_aKE {
    private final Vector3f cLb;
    private final Vector3f cLc;

    public C03211_aKE(Vector3f vector3f) {
        this.cLb = new Vector3f((Vector3fc)vector3f).div(16.0f);
        this.cLc = new Vector3f((Vector3fc)this.cLb);
    }

    public Vector3f bEB() {
        return this.cLb;
    }

    public Vector3f bEC() {
        return this.cLc;
    }
}

