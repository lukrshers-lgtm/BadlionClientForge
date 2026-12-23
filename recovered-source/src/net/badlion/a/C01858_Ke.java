/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C06310_zu;

public class C01858_Ke {
    private final List<C06310_zu<?>> Jw;
    private final float aog;
    private final float aoh;
    private final float xPosition;

    public C01858_Ke(List<C06310_zu<?>> list, float f2, float f3, float f4) {
        this.Jw = new ArrayList(list);
        this.aog = f2;
        this.aoh = f3;
        this.xPosition = f4;
    }

    public List<C06310_zu<?>> getItems() {
        return this.Jw;
    }

    public float Ks() {
        return this.aog;
    }

    public float Kt() {
        return this.aoh;
    }

    public float Ku() {
        return this.xPosition;
    }
}

