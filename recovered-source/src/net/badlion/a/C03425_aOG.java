/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02439_Vc;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02555_Xm;
import net.badlion.clientcommon.util.C06942_ab;
import net.minecraft.enchantment.Enchantment;

public class C03425_aOG
implements C02439_Vc {
    private Enchantment cUr;

    public C03425_aOG(Enchantment enchantment) {
        this.cUr = enchantment;
    }

    @Override
    public C02555_Xm cL(int n) {
        return C06942_ab.mr(this.cUr.getTranslatedName(n));
    }

    @Override
    public int ZY() {
        return this.cUr.effectId;
    }

    @Override
    public C02474_WK getResourceLocation() {
        return null;
    }

    @Override
    public Object ZZ() {
        return this.cUr;
    }

    @Override
    public boolean a(C02439_Vc c02439_Vc) {
        return this.cUr.canApplyTogether((Enchantment)c02439_Vc.ZZ());
    }
}

