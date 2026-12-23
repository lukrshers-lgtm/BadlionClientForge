/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01979_Mt;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C03466_aOv;
import net.badlion.a.C04620_at;
import net.badlion.a.C05125_db;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public class C04567_as
extends C01979_Mt {
    public static final C04567_as eF = new C04567_as();
    private final N05794_a[] eG = new N05794_a[9];
    private int eH;

    @Override
    protected boolean da() {
        int n;
        boolean bl = false;
        C02367_UJ c02367_UJ = C05125_db.minecraft.Vk();
        if (c02367_UJ instanceof C03466_aOv) {
            C03466_aOv c03466_aOv = (C03466_aOv)c02367_UJ;
            EntityPlayer entityPlayer = c03466_aOv.bJg();
            n = entityPlayer.inventory.currentItem;
            for (int i = 0; i < this.eG.length; ++i) {
                N05794_a n05794_a = this.A(i);
                ItemStack itemStack = entityPlayer.inventory.mainInventory[i];
                IBakedModel iBakedModel = null;
                if (itemStack != null) {
                    iBakedModel = Minecraft.getMinecraft().getRenderItem().getItemModelMesher().getItemModel(itemStack);
                }
                if (this.b(itemStack, iBakedModel)) {
                    bl = true;
                }
                if (!n05794_a.i(itemStack)) continue;
                n05794_a.eI = itemStack != null ? itemStack.copy() : null;
                bl = true;
            }
        } else {
            n = -1;
        }
        boolean bl2 = n != this.eH;
        this.eH = n;
        return bl |= bl2;
    }

    private N05794_a A(int n) {
        N05794_a n05794_a = this.eG[n];
        if (n05794_a == null) {
            this.eG[n] = n05794_a = new N05794_a(null);
        }
        return n05794_a;
    }

    private boolean b(ItemStack itemStack, IBakedModel iBakedModel) {
        if (itemStack == null) {
            return false;
        }
        if (iBakedModel != null && iBakedModel.getParticleTexture() != null && iBakedModel.getParticleTexture().getFrameCount() > 1) {
            return true;
        }
        if (itemStack.hasEffect() || itemStack.isItemEnchanted()) {
            return true;
        }
        float f2 = (float)itemStack.animationsToGo - C05125_db.minecraft.US().akf();
        return f2 > 0.0f;
    }

    private static class N05794_a {
        private ItemStack eI;

        private N05794_a() {
        }

        public boolean i(ItemStack itemStack) {
            if (this.eI == null && itemStack == null) {
                return false;
            }
            return this.eI == null || !this.eI.isItemEqual(itemStack) || this.eI.stackSize != itemStack.stackSize;
        }

        /* synthetic */ N05794_a(C04620_at c04620_at) {
            this();
        }
    }
}

