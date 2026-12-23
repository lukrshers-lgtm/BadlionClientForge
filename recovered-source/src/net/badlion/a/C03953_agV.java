/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02797_aCO;
import net.badlion.a.C03951_agT;
import net.badlion.a.C03952_agU;

public class C03953_agV
implements C03952_agU {
    private final C03951_agT Oh;
    private final boolean bem;

    public C03953_agV(C03951_agT c03951_agT, boolean bl) {
        this.Oh = c03951_agT;
        this.bem = bl;
    }

    @Override
    public long getTime() {
        return this.bem ? this.Oh.start.longValue() : this.Oh.end.longValue();
    }

    @Override
    public void setTime(long l) {
        if (this.bem) {
            this.Oh.start.setValue(l);
        } else {
            this.Oh.end.setValue(l);
        }
    }

    @Override
    public C03951_agT aAC() {
        return this.Oh;
    }

    @Override
    public C02797_aCO getColor() {
        return this.Oh.getColor();
    }
}

