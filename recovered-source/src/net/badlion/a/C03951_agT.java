/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableLong
 */
package net.badlion.a;

import java.util.Objects;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C06310_zu;
import org.apache.commons.lang3.mutable.MutableLong;

public abstract class C03951_agT {
    public final MutableLong start = new MutableLong();
    public final MutableLong end = new MutableLong();
    protected final C02797_aCO effectFrameColor = new C02797_aCO(-23296);

    public C03951_agT(long l, long l2) {
        this.start.setValue(l);
        this.end.setValue(l2);
    }

    public abstract C06310_zu<?> getSettings(boolean var1);

    public abstract void applyEffect(long var1);

    protected boolean isNotInRange(long l) {
        return l < this.start.longValue() || l > this.end.longValue();
    }

    protected C02797_aCO getColor() {
        return this.effectFrameColor;
    }

    public void deserialize(String string) {
    }

    public String getEffectSettings() {
        return "";
    }

    public String getClassName() {
        return this.getClass().getName();
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        C03951_agT c03951_agT = (C03951_agT)object;
        return Objects.equals(this.start, c03951_agT.start) && Objects.equals(this.end, c03951_agT.end) && Objects.equals(this.effectFrameColor, c03951_agT.effectFrameColor);
    }

    public int hashCode() {
        return Objects.hash(this.start, this.end, this.effectFrameColor);
    }
}

