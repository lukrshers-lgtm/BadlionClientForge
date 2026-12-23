/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2f
 */
package net.badlion.a;

import java.nio.FloatBuffer;
import net.badlion.a.C02893_aEE;
import net.badlion.a.C03248_aKp;
import org.joml.Vector2f;

class C02895_aEG
extends C03248_aKp<Vector2f> {
    final /* synthetic */ C02893_aEE cxU;

    C02895_aEG(C02893_aEE c02893_aEE, int n, int n2, int n3, FloatBuffer floatBuffer) {
        this.cxU = c02893_aEE;
        super(n, n2, n3, floatBuffer);
    }

    @Override
    public void a(Vector2f vector2f, int n, FloatBuffer floatBuffer) {
        vector2f.set(n, floatBuffer);
    }
}

