/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2f
 */
package net.badlion.a;

import java.nio.FloatBuffer;
import net.badlion.a.C03248_aKp;
import net.badlion.a.C05189_em;
import org.joml.Vector2f;

class C05191_eo
extends C03248_aKp<Vector2f> {
    final /* synthetic */ C05189_em pn;

    C05191_eo(C05189_em c05189_em, int n, int n2, int n3, FloatBuffer floatBuffer) {
        this.pn = c05189_em;
        super(n, n2, n3, floatBuffer);
    }

    @Override
    public void a(Vector2f vector2f, int n, FloatBuffer floatBuffer) {
        vector2f.set(n, floatBuffer);
    }
}

