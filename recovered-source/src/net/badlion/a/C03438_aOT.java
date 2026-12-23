/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02447_Vk;
import net.minecraft.potion.Potion;

public class C03438_aOT
implements C02447_Vk {
    private Potion cUD;

    public C03438_aOT(Potion potion) {
        this.cUD = potion;
    }

    public Potion bJk() {
        return this.cUD;
    }

    @Override
    public int getID() {
        return this.cUD.getId();
    }

    @Override
    public Object abp() {
        return this.cUD;
    }

    @Override
    public String getName() {
        return this.cUD.getName();
    }

    @Override
    public boolean abq() {
        return this.cUD.hasStatusIcon();
    }

    @Override
    public int abr() {
        return this.cUD.getStatusIconIndex();
    }

    @Override
    public float[] abs() {
        throw new UnsupportedOperationException("1.14 method");
    }
}

