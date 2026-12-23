/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.boss;

import net.minecraft.entity.Entity;
import net.minecraft.entity.IEntityMultiPart;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;

public class EntityDragonPart
extends Entity {
    public final IEntityMultiPart entityDragonObj;
    public final String partName;

    public EntityDragonPart(IEntityMultiPart iEntityMultiPart, String string, float f2, float f3) {
        super(iEntityMultiPart.getWorld());
        this.setSize(f2, f3);
        this.entityDragonObj = iEntityMultiPart;
        this.partName = string;
    }

    @Override
    protected void entityInit() {
    }

    @Override
    protected void readEntityFromNBT(NBTTagCompound nBTTagCompound) {
    }

    @Override
    protected void writeEntityToNBT(NBTTagCompound nBTTagCompound) {
    }

    @Override
    public boolean canBeCollidedWith() {
        return true;
    }

    @Override
    public boolean attackEntityFrom(DamageSource damageSource, float f2) {
        if (this.isEntityInvulnerable(damageSource)) {
            return false;
        }
        return this.entityDragonObj.attackEntityFromPart(this, damageSource, f2);
    }

    @Override
    public boolean isEntityEqual(Entity entity) {
        return this == entity || this.entityDragonObj == entity;
    }
}

