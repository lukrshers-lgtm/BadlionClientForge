/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3f
 */
package net.badlion.a;

import java.nio.FloatBuffer;
import net.badlion.a.C03248_aKp;
import net.badlion.a.C05189_em;
import org.joml.Vector3f;

class C05192_ep
extends C03248_aKp<Vector3f> {
    final /* synthetic */ C05189_em pn;

    C05192_ep(C05189_em c05189_em, int n, int n2, int n3, FloatBuffer floatBuffer) {
        this.pn = c05189_em;
        super(n, n2, n3, floatBuffer);
    }

    @Override
    public void a(Vector3f vector3f, int n, FloatBuffer floatBuffer) {
        vector3f.set(n, floatBuffer);
    }
}

