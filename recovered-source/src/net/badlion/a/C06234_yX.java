/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C06233_yW;
import net.badlion.a.C06292_zc;
import net.badlion.a.C06310_zu;

public class C06234_yX
extends C06233_yW {
    private final C06292_zc UY;
    private final int UZ;

    public C06234_yX(C06292_zc c06292_zc, long l) {
        this(c06292_zc, l, 0);
    }

    public C06234_yX(C06292_zc c06292_zc, long l, int n) {
        super(l);
        this.UY = c06292_zc;
        this.UZ = n;
    }

    @Override
    public boolean r(C06310_zu<?> c06310_zu) {
        float f2 = c06310_zu.x - (float)this.UZ;
        float f3 = c06310_zu.y - (float)this.UZ;
        float f4 = c06310_zu.width + (float)(this.UZ * 2);
        float f5 = c06310_zu.height + (float)(this.UZ * 2);
        float f6 = this.Ar();
        switch (this.UY) {
            case BOTTOM: {
                c06310_zu.f(f2, f3, f2 + f4, f3 + f5 * f6);
                break;
            }
            case LEFT: {
                c06310_zu.f(f2 + f4 * (1.0f - f6), f3, f2 + f4, f3 + f5);
                break;
            }
            case RIGHT: {
                c06310_zu.f(f2, f3, f2 + f4 * f6, f3 + f5);
                break;
            }
            case TOP: {
                c06310_zu.f(f2, f3 + f5 * (1.0f - f6), f2 + f4, f3 + f5);
                break;
            }
            case CENTER: {
                c06310_zu.f(f2 + f4 / 2.0f * (1.0f - f6), f3 + f5 / 2.0f * (1.0f - f6), f2 + f4 - f4 / 2.0f * (1.0f - f6), f3 + f5 - f5 / 2.0f * (1.0f - f6));
            }
        }
        return super.r(c06310_zu);
    }

    @Override
    public void s(C06310_zu<?> c06310_zu) {
        c06310_zu.nL();
        super.s(c06310_zu);
    }
}

