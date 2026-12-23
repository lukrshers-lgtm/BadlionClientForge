/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02365_UH;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C03462_aOr;
import net.badlion.a.C03530_aQF;
import net.badlion.a.C03571_aQu;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.util.BlockPos;

public class C03461_aOq
extends C03462_aOr
implements C02365_UH {
    private C02367_UJ cTW;
    private C02554_Xl cTX;
    private C02541_XY cTY;

    public C03461_aOq(EntityArrow entityArrow) {
        super(entityArrow);
    }

    @Override
    public C02367_UJ ZA() {
        Entity entity;
        C02367_UJ c02367_UJ = this.cTW;
        if (c02367_UJ == null && (entity = ((EntityArrow)this.bJf()).shootingEntity) != null) {
            this.cTW = entity.getBadlionEntity();
            return this.cTW;
        }
        return c02367_UJ;
    }

    @Override
    public C02554_Xl Wx() {
        C02554_Xl c02554_Xl = this.cTX;
        if (c02554_Xl == null) {
            EntityArrow entityArrow = (EntityArrow)this.bJf();
            if (!entityArrow.inGround) {
                return null;
            }
            this.cTX = new C03571_aQu(new BlockPos(entityArrow.xTile, entityArrow.yTile, entityArrow.zTile));
            return this.cTX;
        }
        return c02554_Xl;
    }

    @Override
    public C02541_XY Wy() {
        C02541_XY c02541_XY = this.cTY;
        if (c02541_XY == null) {
            EntityArrow entityArrow = (EntityArrow)this.bJf();
            if (!entityArrow.inGround) {
                return null;
            }
            this.cTY = new C03530_aQF(entityArrow.getEntityWorld().getBlockState(new BlockPos(entityArrow.xTile, entityArrow.yTile, entityArrow.zTile)));
            return this.cTY;
        }
        return c02541_XY;
    }
}

