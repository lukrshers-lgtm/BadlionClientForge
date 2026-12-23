/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.DamageSource;
import net.minecraft.util.IChatComponent;

public class CombatEntry {
    private final DamageSource damageSrc;
    private final int field_94567_b;
    private final float damage;
    private final float health;
    private final String field_94566_e;
    private final float fallDistance;

    public CombatEntry(DamageSource damageSource, int n, float f2, float f3, String string, float f4) {
        this.damageSrc = damageSource;
        this.field_94567_b = n;
        this.damage = f3;
        this.health = f2;
        this.field_94566_e = string;
        this.fallDistance = f4;
    }

    public DamageSource getDamageSrc() {
        return this.damageSrc;
    }

    public float func_94563_c() {
        return this.damage;
    }

    public boolean isLivingDamageSrc() {
        return this.damageSrc.getEntity() instanceof EntityLivingBase;
    }

    public String func_94562_g() {
        return this.field_94566_e;
    }

    public IChatComponent getDamageSrcDisplayName() {
        return this.getDamageSrc().getEntity() == null ? null : this.getDamageSrc().getEntity().getDisplayName();
    }

    public float getDamageAmount() {
        if (this.damageSrc == DamageSource.outOfWorld) {
            return Float.MAX_VALUE;
        }
        return this.fallDistance;
    }
}

