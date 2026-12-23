/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02367_UJ;
import net.badlion.a.C02375_UR;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C03462_aOr;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.projectile.EntityPotion;

public class C03469_aOy
extends C03462_aOr
implements C02375_UR {
    public C03469_aOy(EntityPotion entityPotion) {
        super(entityPotion);
    }

    @Override
    public C02444_Vh la() {
        return ((EntityPotion)this.bJf()).potionDamage.getBadlionItemStack();
    }

    @Override
    public C02367_UJ ZB() {
        EntityLivingBase entityLivingBase = ((EntityPotion)this.bJf()).getThrower();
        return entityLivingBase == null ? null : entityLivingBase.getBadlionEntity();
    }
}

