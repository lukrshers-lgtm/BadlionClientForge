/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2f
 */
package net.badlion.a;

import java.nio.FloatBuffer;
import net.badlion.a.C02861_aDZ;
import net.badlion.a.C03248_aKp;
import org.joml.Vector2f;

class C02916_aEb
extends C03248_aKp<Vector2f> {
    final /* synthetic */ C02861_aDZ cxb;

    C02916_aEb(C02861_aDZ c02861_aDZ, int n, int n2, int n3, FloatBuffer floatBuffer) {
        this.cxb = c02861_aDZ;
        super(n, n2, n3, floatBuffer);
    }

    @Override
    public void a(Vector2f vector2f, int n, FloatBuffer floatBuffer) {
        int n2 = n / 3;
        int n3 = n % 3;
        int n4 = n2 * 2;
        if (n2 % 2 == 0) {
            vector2f.set(n4 + n3 * 2, floatBuffer);
        } else {
            switch (n3) {
                case 0: {
                    vector2f.set(n4 + 2, floatBuffer);
                    break;
                }
                case 1: {
                    vector2f.set(n4, floatBuffer);
                    break;
                }
                case 2: {
                    vector2f.set(n4 + 4, floatBuffer);
                }
            }
        }
    }
}

