/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer;

import net.badlion.a.C03710_abr;
import net.badlion.a.EntityVisibilityHooks;
import net.badlion.a.FaceGroupedWorldRenderer;
import net.badlion.client.Wrapper;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.world.IBlockAccess;

public class BlockFluidRenderer {
    private TextureAtlasSprite[] atlasSpritesLava = new TextureAtlasSprite[2];
    private TextureAtlasSprite[] atlasSpritesWater = new TextureAtlasSprite[2];

    public BlockFluidRenderer() {
        this.initAtlasSprites();
    }

    protected void initAtlasSprites() {
        TextureMap textureMap = Minecraft.getMinecraft().getTextureMapBlocks();
        this.atlasSpritesLava[0] = textureMap.getAtlasSprite("minecraft:blocks/lava_still");
        this.atlasSpritesLava[1] = textureMap.getAtlasSprite("minecraft:blocks/lava_flow");
        this.atlasSpritesWater[0] = textureMap.getAtlasSprite("minecraft:blocks/water_still");
        this.atlasSpritesWater[1] = textureMap.getAtlasSprite("minecraft:blocks/water_flow");
    }

    public boolean renderFluid(IBlockAccess iBlockAccess, IBlockState iBlockState, BlockPos blockPos, WorldRenderer worldRenderer) {
        float f2;
        float f3;
        float f4;
        float f5;
        worldRenderer.currentFluid = blockPos;
        BlockLiquid blockLiquid = (BlockLiquid)iBlockState.getBlock();
        blockLiquid.setBlockBoundsBasedOnState(iBlockAccess, blockPos);
        TextureAtlasSprite[] textureAtlasSpriteArray = blockLiquid.getMaterial() == Material.lava ? this.atlasSpritesLava : this.atlasSpritesWater;
        int n = blockLiquid.colorMultiplier(iBlockAccess, blockPos);
        float f6 = (float)(n >> 16 & 0xFF) / 255.0f;
        float f7 = (float)(n >> 8 & 0xFF) / 255.0f;
        float f8 = (float)(n & 0xFF) / 255.0f;
        boolean bl = blockLiquid.shouldSideBeRendered(iBlockAccess, blockPos.up(), EnumFacing.UP);
        boolean bl2 = blockLiquid.shouldSideBeRendered(iBlockAccess, blockPos.down(), EnumFacing.DOWN);
        boolean[] blArray = new boolean[]{blockLiquid.shouldSideBeRendered(iBlockAccess, blockPos.north(), EnumFacing.NORTH), blockLiquid.shouldSideBeRendered(iBlockAccess, blockPos.south(), EnumFacing.SOUTH), blockLiquid.shouldSideBeRendered(iBlockAccess, blockPos.west(), EnumFacing.WEST), blockLiquid.shouldSideBeRendered(iBlockAccess, blockPos.east(), EnumFacing.EAST)};
        if (!(bl || bl2 || blArray[0] || blArray[1] || blArray[2] || blArray[3])) {
            return false;
        }
        if (worldRenderer instanceof FaceGroupedWorldRenderer) {
            ((FaceGroupedWorldRenderer)worldRenderer).c(null);
        }
        boolean bl3 = false;
        float f9 = 0.5f;
        float f10 = 1.0f;
        float f11 = 0.8f;
        float f12 = 0.6f;
        Material material = blockLiquid.getMaterial();
        float f13 = this.getFluidHeight(iBlockAccess, blockPos, material);
        float f14 = this.getFluidHeight(iBlockAccess, blockPos.south(), material);
        float f15 = this.getFluidHeight(iBlockAccess, blockPos.east().south(), material);
        float f16 = this.getFluidHeight(iBlockAccess, blockPos.east(), material);
        double d2 = blockPos.getX();
        double d3 = blockPos.getY();
        double d4 = blockPos.getZ();
        float f17 = 0.001f;
        float f18 = 1.0f;
        C03710_abr c03710_abr = Wrapper.getInstance().getActiveModProfile().getPackTweaks();
        if (material != Material.lava && c03710_abr.isEnabled()) {
            f18 = c03710_abr.arr();
        }
        if (bl) {
            float f19;
            float f20;
            float f21;
            float f22;
            float f23;
            float f24;
            bl3 = true;
            TextureAtlasSprite textureAtlasSprite = textureAtlasSpriteArray[0];
            f5 = (float)BlockLiquid.getFlowDirection(iBlockAccess, blockPos, material);
            if (f5 > -999.0f) {
                textureAtlasSprite = textureAtlasSpriteArray[1];
            }
            f13 -= f17;
            f14 -= f17;
            f15 -= f17;
            f16 -= f17;
            if (f5 < -999.0f) {
                f4 = textureAtlasSprite.getInterpolatedU(0.0);
                f24 = textureAtlasSprite.getInterpolatedV(0.0);
                f3 = f4;
                f23 = textureAtlasSprite.getInterpolatedV(16.0);
                f22 = textureAtlasSprite.getInterpolatedU(16.0);
                f21 = f23;
                f20 = f22;
                f19 = f24;
            } else {
                float f25 = MathHelper.sin(f5) * 0.25f;
                float f26 = MathHelper.cos(f5) * 0.25f;
                float f27 = 8.0f;
                f4 = textureAtlasSprite.getInterpolatedU(8.0f + (-f26 - f25) * 16.0f);
                f24 = textureAtlasSprite.getInterpolatedV(8.0f + (-f26 + f25) * 16.0f);
                f3 = textureAtlasSprite.getInterpolatedU(8.0f + (-f26 + f25) * 16.0f);
                f23 = textureAtlasSprite.getInterpolatedV(8.0f + (f26 + f25) * 16.0f);
                f22 = textureAtlasSprite.getInterpolatedU(8.0f + (f26 + f25) * 16.0f);
                f21 = textureAtlasSprite.getInterpolatedV(8.0f + (f26 - f25) * 16.0f);
                f20 = textureAtlasSprite.getInterpolatedU(8.0f + (f26 - f25) * 16.0f);
                f19 = textureAtlasSprite.getInterpolatedV(8.0f + (-f26 - f25) * 16.0f);
            }
            int n2 = blockLiquid.getMixedBrightnessForBlock(iBlockAccess, blockPos);
            int n3 = n2 >> 16 & 0xFFFF;
            int n4 = n2 & 0xFFFF;
            float f28 = f10 * f6;
            float f29 = f10 * f7;
            f2 = f10 * f8;
            if (EntityVisibilityHooks.applyBiomeLiquidBlending(blockLiquid, iBlockAccess, blockPos, worldRenderer, f6, f7, f8, d2, d3, f13, f14, f15, f16, f18, f4, f3, f22, f20, f24, f23, f21, f19, n3, n4, d4)) {
                worldRenderer.pos(d2 + 0.0, d3 + (double)f13, d4 + 0.0).color(f28, f29, f2, f18).tex(f4, f24).lightmap(n3, n4).endVertex();
                worldRenderer.pos(d2 + 0.0, d3 + (double)f14, d4 + 1.0).color(f28, f29, f2, f18).tex(f3, f23).lightmap(n3, n4).endVertex();
                worldRenderer.pos(d2 + 1.0, d3 + (double)f15, d4 + 1.0).color(f28, f29, f2, f18).tex(f22, f21).lightmap(n3, n4).endVertex();
                worldRenderer.pos(d2 + 1.0, d3 + (double)f16, d4 + 0.0).color(f28, f29, f2, f18).tex(f20, f19).lightmap(n3, n4).endVertex();
                if (blockLiquid.shouldRenderSides(iBlockAccess, blockPos.up())) {
                    worldRenderer.pos(d2 + 0.0, d3 + (double)f13, d4 + 0.0).color(f28, f29, f2, f18).tex(f4, f24).lightmap(n3, n4).endVertex();
                    worldRenderer.pos(d2 + 1.0, d3 + (double)f16, d4 + 0.0).color(f28, f29, f2, f18).tex(f20, f19).lightmap(n3, n4).endVertex();
                    worldRenderer.pos(d2 + 1.0, d3 + (double)f15, d4 + 1.0).color(f28, f29, f2, f18).tex(f22, f21).lightmap(n3, n4).endVertex();
                    worldRenderer.pos(d2 + 0.0, d3 + (double)f14, d4 + 1.0).color(f28, f29, f2, f18).tex(f3, f23).lightmap(n3, n4).endVertex();
                }
            }
        }
        if (bl2) {
            float f30 = textureAtlasSpriteArray[0].getMinU();
            f5 = textureAtlasSpriteArray[0].getMaxU();
            f4 = textureAtlasSpriteArray[0].getMinV();
            f3 = textureAtlasSpriteArray[0].getMaxV();
            int n5 = blockLiquid.getMixedBrightnessForBlock(iBlockAccess, blockPos.down());
            int n6 = n5 >> 16 & 0xFFFF;
            int n7 = n5 & 0xFFFF;
            worldRenderer.pos(d2, d3, d4 + 1.0).color(f9, f9, f9, f18).tex(f30, f3).lightmap(n6, n7).endVertex();
            worldRenderer.pos(d2, d3, d4).color(f9, f9, f9, f18).tex(f30, f4).lightmap(n6, n7).endVertex();
            worldRenderer.pos(d2 + 1.0, d3, d4).color(f9, f9, f9, f18).tex(f5, f4).lightmap(n6, n7).endVertex();
            worldRenderer.pos(d2 + 1.0, d3, d4 + 1.0).color(f9, f9, f9, f18).tex(f5, f3).lightmap(n6, n7).endVertex();
            bl3 = true;
        }
        for (int i = 0; i < 4; ++i) {
            double d5;
            double d6;
            double d7;
            double d8;
            float f31;
            float f32;
            int n8 = 0;
            int n9 = 0;
            if (i == 0) {
                --n9;
            }
            if (i == 1) {
                ++n9;
            }
            if (i == 2) {
                --n8;
            }
            if (i == 3) {
                ++n8;
            }
            BlockPos blockPos2 = blockPos.add(n8, 0, n9);
            TextureAtlasSprite textureAtlasSprite = textureAtlasSpriteArray[1];
            if (!blArray[i]) continue;
            if (i == 0) {
                f32 = f13;
                f31 = f16;
                d8 = d2;
                d7 = d2 + 1.0;
                d6 = d4 + (double)f17;
                d5 = d4 + (double)f17;
            } else if (i == 1) {
                f32 = f15;
                f31 = f14;
                d8 = d2 + 1.0;
                d7 = d2;
                d6 = d4 + 1.0 - (double)f17;
                d5 = d4 + 1.0 - (double)f17;
            } else if (i == 2) {
                f32 = f14;
                f31 = f13;
                d8 = d2 + (double)f17;
                d7 = d2 + (double)f17;
                d6 = d4 + 1.0;
                d5 = d4;
            } else {
                f32 = f16;
                f31 = f15;
                d8 = d2 + 1.0 - (double)f17;
                d7 = d2 + 1.0 - (double)f17;
                d6 = d4;
                d5 = d4 + 1.0;
            }
            bl3 = true;
            f2 = textureAtlasSprite.getInterpolatedU(0.0);
            float f33 = textureAtlasSprite.getInterpolatedU(8.0);
            float f34 = textureAtlasSprite.getInterpolatedV((1.0f - f32) * 16.0f * 0.5f);
            float f35 = textureAtlasSprite.getInterpolatedV((1.0f - f31) * 16.0f * 0.5f);
            float f36 = textureAtlasSprite.getInterpolatedV(8.0);
            int n10 = blockLiquid.getMixedBrightnessForBlock(iBlockAccess, blockPos2);
            int n11 = n10 >> 16 & 0xFFFF;
            int n12 = n10 & 0xFFFF;
            float f37 = i < 2 ? f11 : f12;
            float f38 = f10 * f37 * f6;
            float f39 = f10 * f37 * f7;
            float f40 = f10 * f37 * f8;
            worldRenderer.pos(d8, d3 + (double)f32, d6).color(f38, f39, f40, f18).tex(f2, f34).lightmap(n11, n12).endVertex();
            worldRenderer.pos(d7, d3 + (double)f31, d5).color(f38, f39, f40, f18).tex(f33, f35).lightmap(n11, n12).endVertex();
            worldRenderer.pos(d7, d3 + 0.0, d5).color(f38, f39, f40, f18).tex(f33, f36).lightmap(n11, n12).endVertex();
            worldRenderer.pos(d8, d3 + 0.0, d6).color(f38, f39, f40, f18).tex(f2, f36).lightmap(n11, n12).endVertex();
            worldRenderer.pos(d8, d3 + 0.0, d6).color(f38, f39, f40, f18).tex(f2, f36).lightmap(n11, n12).endVertex();
            worldRenderer.pos(d7, d3 + 0.0, d5).color(f38, f39, f40, f18).tex(f33, f36).lightmap(n11, n12).endVertex();
            worldRenderer.pos(d7, d3 + (double)f31, d5).color(f38, f39, f40, f18).tex(f33, f35).lightmap(n11, n12).endVertex();
            worldRenderer.pos(d8, d3 + (double)f32, d6).color(f38, f39, f40, f18).tex(f2, f34).lightmap(n11, n12).endVertex();
        }
        return bl3;
    }

    private float getFluidHeight(IBlockAccess iBlockAccess, BlockPos blockPos, Material material) {
        int n = 0;
        float f2 = 0.0f;
        for (int i = 0; i < 4; ++i) {
            BlockPos blockPos2 = blockPos.add(-(i & 1), 0, -(i >> 1 & 1));
            if (iBlockAccess.getBlockState(blockPos2.up()).getBlock().getMaterial() == material) {
                return 1.0f;
            }
            IBlockState iBlockState = iBlockAccess.getBlockState(blockPos2);
            Material material2 = iBlockState.getBlock().getMaterial();
            if (material2 != material) {
                if (material2.isSolid()) continue;
                f2 += 1.0f;
                ++n;
                continue;
            }
            int n2 = iBlockState.getValue(BlockLiquid.LEVEL);
            if (n2 >= 8 || n2 == 0) {
                f2 += BlockLiquid.getLiquidHeightPercent(n2) * 10.0f;
                n += 10;
            }
            f2 += BlockLiquid.getLiquidHeightPercent(n2);
            ++n;
        }
        return 1.0f - f2 / (float)n;
    }
}

