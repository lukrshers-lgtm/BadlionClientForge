/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02415_VE;
import net.badlion.a.RenderDirection;
import net.minecraft.client.renderer.block.model.BakedQuad;

public class C03511_aPn
implements C02415_VE {
    private BakedQuad cVe;

    public C03511_aPn(BakedQuad bakedQuad) {
        this.cVe = bakedQuad;
    }

    @Override
    public int[] acP() {
        return this.cVe.getVertexData();
    }

    @Override
    public RenderDirection acQ() {
        return RenderDirection.fromMinecraftFacing(this.cVe.getFace());
    }

    @Override
    public String acR() {
        return null;
    }

    @Override
    public Object acS() {
        return this.cVe;
    }
}

