/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02535_XS;
import net.badlion.a.C02568_Xz;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;

public class C03526_aQB
implements C02568_Xz {
    private PotionEffect cXs;

    public C03526_aQB(PotionEffect potionEffect) {
        this.cXs = potionEffect;
    }

    @Override
    public int ajZ() {
        return this.cXs.getPotionID();
    }

    @Override
    public int ke() {
        return this.cXs.getDuration();
    }

    @Override
    public int aka() {
        return this.cXs.getAmplifier();
    }

    @Override
    public String akb() {
        return C02535_XS.t(Potion.getDurationString(this.cXs), this.cXs.getDuration());
    }

    @Override
    public boolean akc() {
        return this.cXs.getIsPotionDurationMax();
    }

    public int hashCode() {
        return this.ajZ();
    }

    public boolean equals(Object object) {
        if (!(object instanceof C03526_aQB)) {
            return false;
        }
        C03526_aQB c03526_aQB = (C03526_aQB)object;
        return this.ajZ() == c03526_aQB.ajZ() && this.aka() == c03526_aQB.aka() && this.ke() == c03526_aQB.ke();
    }
}

