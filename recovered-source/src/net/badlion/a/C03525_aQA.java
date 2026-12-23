/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import net.badlion.a.C02367_UJ;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02566_Xx;
import net.badlion.a.C03571_aQu;
import net.badlion.a.RenderDirection;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class C03525_aQA
implements C02566_Xx {
    private final MovingObjectPosition cXr;

    public C03525_aQA(MovingObjectPosition movingObjectPosition) {
        this.cXr = movingObjectPosition;
    }

    @Override
    public C02566_Xx.N03457_a ajV() {
        MovingObjectPosition.MovingObjectType movingObjectType;
        if (this.cXr != null && (movingObjectType = this.cXr.typeOfHit) != null) {
            return C02566_Xx.N03457_a.valueOf(movingObjectType.name());
        }
        return C02566_Xx.N03457_a.MISS;
    }

    @Override
    public C02554_Xl kx() {
        return new C03571_aQu(this.cXr.getBlockPos());
    }

    @Override
    public C02367_UJ ajW() {
        if (this.cXr.entityHit == null) {
            return null;
        }
        return this.cXr.entityHit.getBadlionEntity();
    }

    @Override
    public Vector3dc ajX() {
        Vec3 vec3 = this.cXr.hitVec;
        return new Vector3d(vec3.xCoord, vec3.yCoord, vec3.zCoord);
    }

    @Override
    public RenderDirection ajY() {
        return RenderDirection.fromMinecraftFacing(this.cXr.sideHit);
    }
}

