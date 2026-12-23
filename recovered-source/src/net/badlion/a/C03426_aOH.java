/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Preconditions
 */
package net.badlion.a;

import com.google.common.base.Preconditions;
import java.util.Locale;
import net.badlion.a.C02383_UZ;
import net.badlion.a.C02439_Vc;
import net.badlion.a.C02440_Vd;
import net.badlion.a.C03425_aOG;
import net.minecraft.client.Minecraft;
import net.minecraft.enchantment.Enchantment;

public class C03426_aOH
implements C02440_Vd {
    private Minecraft minecraft;

    public C03426_aOH(Minecraft minecraft) {
        this.minecraft = minecraft;
    }

    @Override
    public C02439_Vc a(C02383_UZ c02383_UZ) {
        Object object = c02383_UZ.cachedEnchant;
        if (object == null) {
            c02383_UZ.cachedEnchant = object = new C03425_aOG((Enchantment)Preconditions.checkNotNull((Object)Enchantment.getEnchantmentByLocation(c02383_UZ.name().toLowerCase(Locale.ROOT)), (Object)("Unknown enchantment: " + c02383_UZ.name())));
        }
        return (C02439_Vc)object;
    }
}

