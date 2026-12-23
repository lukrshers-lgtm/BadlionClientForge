/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.client.mods.render;

import java.util.Random;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.render.C06728_c;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.entity.RenderEntityItem;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

@C02746_aBQ
public class ItemPhysic
extends C06728_c {
    private static final Minecraft mc = Minecraft.getMinecraft();
    private static final Random random = new Random();

    public boolean doRender(RenderEntityItem renderEntityItem, Entity entity, double d2, double d3, double d4) {
        float f2;
        EntityItem entityItem = (EntityItem)entity;
        ItemStack itemStack = entityItem.getEntityItem();
        if (entityItem.getAge() == 0) {
            return false;
        }
        random.setSeed(itemStack.getItem() == null ? 187L : (long)(Item.getIdFromItem(itemStack.getItem()) + itemStack.getMetadata()));
        ResourceLocation resourceLocation = TextureMap.locationBlocksTexture;
        renderEntityItem.bindTexture(resourceLocation);
        renderEntityItem.getRenderManager().renderEngine.getTexture(resourceLocation).setBlurMipmap(false, false);
        C05125_db.iW.aep();
        C05125_db.iW.i(516, 0.1f);
        C05125_db.iW.aea();
        RenderHelper.enableStandardItemLighting();
        C05125_db.iW.n(770, 771, 1, 0);
        C05125_db.iW.aet();
        IBakedModel iBakedModel = mc.getRenderItem().getItemModelMesher().getItemModel(itemStack);
        int n = this.getModelCount(itemStack);
        boolean bl = iBakedModel.isGui3d();
        boolean bl2 = !mc.isGamePaused() && entityItem.getAge() > 0 && (bl || ItemPhysic.mc.getRenderManager().options != null);
        double d5 = (double)(System.nanoTime() - this.tick) / 2500000.0 * this.rotateSpeed.doubleValue();
        C05125_db.iW.s((float)d2, (float)d3, (float)d4);
        GL11.glRotatef((float)90.0f, (float)1.0f, (float)0.0f, (float)0.0f);
        GL11.glRotatef((float)entityItem.rotationYaw, (float)0.0f, (float)0.0f, (float)1.0f);
        if (bl) {
            C05125_db.iW.z(0.0, -0.2, -0.08);
        } else if (entity.worldObj.getBlockState(entity.getPosition()).getBlock() == Blocks.snow_layer) {
            C05125_db.iW.z(0.0, 0.0, -0.14);
        } else {
            C05125_db.iW.z(0.0, 0.0, -0.04);
        }
        if (bl2) {
            Double d6;
            double d7;
            if (bl) {
                if (!entityItem.onGround) {
                    d7 = d5 * 2.0;
                    d6 = this.getFluidDensity(entityItem, true);
                    if (d6 != null) {
                        d7 /= d6 / 1000.0 * 10.0;
                    }
                    entityItem.rotationPitch = (float)((double)entityItem.rotationPitch + d7);
                }
            } else if (!(Double.isNaN(entityItem.posX) || Double.isNaN(entityItem.posY) || Double.isNaN(entityItem.posZ) || entityItem.worldObj == null)) {
                if (entityItem.onGround) {
                    entityItem.rotationPitch = 0.0f;
                } else {
                    d7 = d5 * 2.0;
                    d6 = this.getFluidDensity(entityItem, false);
                    if (d6 != null) {
                        d7 /= d6 / 1000.0 * 10.0;
                    }
                    entityItem.rotationPitch = (float)((double)entityItem.rotationPitch + d7);
                }
            }
            if (bl) {
                C05125_db.iW.z(0.0, 0.2, 0.0);
            }
            C05125_db.iW.A(entityItem.rotationPitch, 1.0f, 0.0f, 0.0f);
        }
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        if (!bl) {
            float f3 = -0.0f * (float)(n - 1) * 0.5f;
            f2 = -0.0f * (float)(n - 1) * 0.5f;
            float f4 = -0.09375f * (float)(n - 1) * 0.5f;
            C05125_db.iW.s(f3, f2, f4);
        }
        for (int i = 0; i < n; ++i) {
            if (bl) {
                C05125_db.iW.aet();
                if (i > 0) {
                    f2 = (random.nextFloat() * 2.0f - 1.0f) * 0.15f;
                    float f5 = (random.nextFloat() * 2.0f - 1.0f) * 0.15f;
                    float f6 = (random.nextFloat() * 2.0f - 1.0f) * 0.15f;
                    C05125_db.iW.s(f2, f5, f6);
                }
                f2 = C05125_db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().u(itemStack.getBadlionItemStack());
                GlStateManager.scale(f2, f2, f2);
                iBakedModel.getItemCameraTransforms().applyTransform(ItemCameraTransforms.TransformType.GROUND);
                mc.getRenderItem().renderItem(itemStack, iBakedModel);
                C05125_db.iW.aeu();
                continue;
            }
            C05125_db.iW.aet();
            f2 = C05125_db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().v(itemStack.getBadlionItemStack());
            GlStateManager.scale(f2, f2, f2);
            iBakedModel.getItemCameraTransforms().applyTransform(ItemCameraTransforms.TransformType.GROUND);
            mc.getRenderItem().renderItem(itemStack, iBakedModel);
            C05125_db.iW.aeu();
            C05125_db.iW.s(0.0f, 0.0f, 0.05375f);
        }
        C05125_db.iW.aeu();
        C05125_db.iW.aeq();
        C05125_db.iW.aeb();
        renderEntityItem.bindTexture(TextureMap.locationBlocksTexture);
        renderEntityItem.getRenderManager().renderEngine.getTexture(resourceLocation).restoreLastBlurMipmap();
        return true;
    }

    private BlockLiquid getFluid(EntityItem entityItem, boolean bl) {
        int n;
        BlockPos blockPos;
        IBlockState iBlockState;
        Block block;
        if (entityItem.worldObj == null) {
            return null;
        }
        double d2 = entityItem.posY + (double)entityItem.getEyeHeight();
        int n2 = C02524_XH.w(entityItem.posX);
        int n3 = C02524_XH.w(C02524_XH.w(d2));
        if (bl) {
            --n3;
        }
        if (!((block = (iBlockState = entityItem.worldObj.getBlockState(blockPos = new BlockPos(n2, n3, n = C02524_XH.w(entityItem.posZ)))).getBlock()) instanceof BlockLiquid)) {
            return null;
        }
        BlockLiquid blockLiquid = (BlockLiquid)block;
        if (bl) {
            return blockLiquid;
        }
        double d3 = BlockLiquid.getLiquidHeightPercent(iBlockState.getValue(BlockLiquid.LEVEL));
        if (d3 < 0.0 ? d2 > (double)n3 + (1.0 - (d3 *= -1.0)) : d2 < (double)n3 + d3) {
            return blockLiquid;
        }
        return null;
    }

    private Double getFluidDensity(EntityItem entityItem, boolean bl) {
        BlockLiquid blockLiquid = this.getFluid(entityItem, false);
        if (blockLiquid == null) {
            if (bl) {
                blockLiquid = this.getFluid(entityItem, true);
            }
            if (blockLiquid == null) {
                return null;
            }
        }
        if (blockLiquid == Blocks.water || blockLiquid == Blocks.flowing_water) {
            return 1000.0;
        }
        return 3000.0;
    }

    private int getModelCount(ItemStack itemStack) {
        int n = 1;
        if (itemStack.stackSize > 48) {
            n = 5;
        } else if (itemStack.stackSize > 32) {
            n = 4;
        } else if (itemStack.stackSize > 16) {
            n = 3;
        } else if (itemStack.stackSize > 1) {
            n = 2;
        }
        return n;
    }
}

