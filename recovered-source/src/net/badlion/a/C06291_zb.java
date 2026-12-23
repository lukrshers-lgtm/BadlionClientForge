/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2f
 *  org.joml.Vector2fc
 */
package net.badlion.a;

import net.badlion.a.C06233_yW;
import net.badlion.a.C06310_zu;
import org.joml.Vector2f;
import org.joml.Vector2fc;

public class C06291_zb
extends C06233_yW {
    private final Vector2f Vb;

    public C06291_zb(float f2, float f3, long l) {
        this(f2, f3, l, 0L);
    }

    public C06291_zb(float f2, float f3, long l, long l2) {
        super(l, l2);
        this.Vb = new Vector2f(f2, f3);
    }

    @Override
    public boolean r(C06310_zu<?> c06310_zu) {
        Vector2f vector2f = new Vector2f(c06310_zu.nt(), c06310_zu.nu());
        Vector2f vector2f2 = new Vector2f(c06310_zu.nt(), c06310_zu.nu()).add((Vector2fc)this.Vb);
        Vector2f vector2f3 = vector2f.lerp((Vector2fc)vector2f2, (float)Math.pow(this.Ar(), 0.3), new Vector2f());
        c06310_zu.moveTo(vector2f3.x, vector2f3.y);
        return super.r(c06310_zu);
    }

    @Override
    public void s(C06310_zu<?> c06310_zu) {
        Vector2f vector2f = new Vector2f(c06310_zu.nt(), c06310_zu.nu()).add((Vector2fc)this.Vb);
        c06310_zu.moveTo(vector2f.x, vector2f.y);
        super.s(c06310_zu);
    }
}

