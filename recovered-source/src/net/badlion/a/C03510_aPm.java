/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C02414_VD;
import net.badlion.a.C02415_VE;
import net.badlion.a.C02541_XY;
import net.badlion.a.C03511_aPn;
import net.badlion.a.RenderDirection;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.util.EnumFacing;

public class C03510_aPm
implements C02414_VD {
    private IBakedModel cVd;

    public C03510_aPm(IBakedModel iBakedModel) {
        this.cVd = iBakedModel;
    }

    @Override
    public List<C02415_VE> a(C02541_XY c02541_XY, RenderDirection renderDirection, long l) {
        List<BakedQuad> list = renderDirection == null ? this.cVd.getGeneralQuads() : this.cVd.getFaceQuads(EnumFacing.values()[renderDirection.ordinal()]);
        ArrayList<C02415_VE> arrayList = new ArrayList<C02415_VE>();
        for (BakedQuad bakedQuad : list) {
            arrayList.add(new C03511_aPn(bakedQuad));
        }
        return arrayList;
    }

    @Override
    public Object getModel() {
        return this.cVd;
    }
}

