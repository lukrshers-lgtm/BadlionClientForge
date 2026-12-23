/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02367_UJ;
import net.badlion.a.C02372_UO;
import net.badlion.a.C03462_aOr;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityFishHook;

public class C03464_aOt
extends C03462_aOr
implements C02372_UO {
    private C02367_UJ cTW;
    private C02367_UJ cUc;

    public C03464_aOt(EntityFishHook entityFishHook) {
        super(entityFishHook);
    }

    @Override
    public C02367_UJ ZA() {
        EntityPlayer entityPlayer;
        C02367_UJ c02367_UJ = this.cTW;
        if (c02367_UJ == null && (entityPlayer = ((EntityFishHook)this.bJf()).angler) != null) {
            this.cTW = entityPlayer.getBadlionEntity();
            return this.cTW;
        }
        return c02367_UJ;
    }

    @Override
    public C02367_UJ Yo() {
        Entity entity;
        C02367_UJ c02367_UJ = this.cUc;
        if (c02367_UJ == null && (entity = ((EntityFishHook)this.bJf()).caughtEntity) != null) {
            this.cUc = entity.getBadlionEntity();
            return this.cUc;
        }
        return c02367_UJ;
    }
}

