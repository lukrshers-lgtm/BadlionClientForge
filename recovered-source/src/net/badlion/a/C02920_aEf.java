/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2f
 */
package net.badlion.a;

import java.nio.FloatBuffer;
import net.badlion.a.C02918_aEd;
import net.badlion.a.C03248_aKp;
import org.joml.Vector2f;

class C02920_aEf
extends C03248_aKp<Vector2f> {
    final /* synthetic */ C02918_aEd cxl;

    C02920_aEf(C02918_aEd c02918_aEd, int n, int n2, int n3, FloatBuffer floatBuffer) {
        this.cxl = c02918_aEd;
        super(n, n2, n3, floatBuffer);
    }

    @Override
    public void a(Vector2f vector2f, int n, FloatBuffer floatBuffer) {
        int n2 = n / 3;
        int n3 = n % 3;
        int n4 = n2 * 5 + 3;
        if (n2 % 2 == 0) {
            vector2f.set(n4 + n3 * 5, floatBuffer);
        } else {
            switch (n3) {
                case 0: {
                    vector2f.set(n4 + 5, floatBuffer);
                    break;
                }
                case 1: {
                    vector2f.set(n4, floatBuffer);
                    break;
                }
                case 2: {
                    vector2f.set(n4 + 10, floatBuffer);
                }
            }
        }
    }
}

