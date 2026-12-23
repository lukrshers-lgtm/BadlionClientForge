/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer;

import java.util.BitSet;
import java.util.List;
import net.badlion.a.C03530_aQF;
import net.badlion.a.C03571_aQu;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04147_akD;
import net.badlion.a.C05016_bY;
import net.badlion.a.C05125_db;
import net.badlion.a.EntityVisibilityHooks;
import net.badlion.a.FaceGroupedWorldRenderer;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.hooks.C06395_c;
import net.badlion.clientcommon.mods.render.C06639_aQ;
import net.badlion.clientcommon.util.C06910_W;
import net.minecraft.block.Block;
import net.minecraft.block.BlockColored;
import net.minecraft.block.BlockDispenser;
import net.minecraft.block.BlockStoneBrick;
import net.minecraft.block.BlockTripWire;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ReportedException;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3i;
import net.minecraft.world.IBlockAccess;

public class BlockModelRenderer {
    public boolean renderModel(IBlockAccess iBlockAccess, IBakedModel iBakedModel, IBlockState iBlockState, BlockPos blockPos, WorldRenderer worldRenderer) {
        Block block = iBlockState.getBlock();
        block.setBlockBoundsBasedOnState(iBlockAccess, blockPos);
        return this.renderModel(iBlockAccess, iBakedModel, iBlockState, blockPos, worldRenderer, true);
    }

    public boolean renderModel(IBlockAccess iBlockAccess, IBakedModel iBakedModel, IBlockState iBlockState, BlockPos blockPos, WorldRenderer worldRenderer, boolean bl) {
        boolean bl2 = Minecraft.isAmbientOcclusionEnabled() && iBlockState.getBlock().getLightValue() == 0 && iBakedModel.isAmbientOcclusion();
        try {
            Block block = iBlockState.getBlock();
            return bl2 ? this.renderModelAmbientOcclusion(iBlockAccess, iBlockState, iBakedModel, block, blockPos, worldRenderer, bl) : this.renderModelStandard(iBlockAccess, iBlockState, iBakedModel, block, blockPos, worldRenderer, bl);
        }
        catch (Throwable throwable) {
            CrashReport crashReport = CrashReport.makeCrashReport(throwable, "Tesselating block model");
            CrashReportCategory crashReportCategory = crashReport.makeCategory("Block model being tesselated");
            CrashReportCategory.addBlockInfo(crashReportCategory, blockPos, iBlockState);
            crashReportCategory.addCrashSection("Using AO", bl2);
            throw new ReportedException(crashReport);
        }
    }

    public boolean renderModelAmbientOcclusion(IBlockAccess iBlockAccess, IBlockState iBlockState, IBakedModel iBakedModel, Block block, BlockPos blockPos, WorldRenderer worldRenderer, boolean bl) {
        if (Wrapper.checkClearglassBlock(block, iBlockAccess, blockPos)) {
            return true;
        }
        boolean bl2 = false;
        float[] fArray = new float[EnumFacing.values().length * 2];
        BitSet bitSet = new BitSet(3);
        AmbientOcclusionFace ambientOcclusionFace = new AmbientOcclusionFace();
        for (EnumFacing enumFacing : EnumFacing.values()) {
            List<BakedQuad> list = iBakedModel.getFaceQuads(enumFacing);
            if (list.isEmpty()) continue;
            BlockPos blockPos2 = blockPos.offset(enumFacing);
            if (bl && !block.shouldSideBeRendered(iBlockAccess, blockPos2, enumFacing)) continue;
            if (worldRenderer instanceof FaceGroupedWorldRenderer) {
                ((FaceGroupedWorldRenderer)worldRenderer).c(enumFacing);
            }
            this.renderModelAmbientOcclusionQuads(iBlockAccess, iBlockState, block, blockPos, worldRenderer, list, fArray, bitSet, ambientOcclusionFace);
            bl2 = true;
        }
        List<BakedQuad> list = iBakedModel.getGeneralQuads();
        if (list.size() > 0) {
            this.renderModelAmbientOcclusionQuads(iBlockAccess, iBlockState, block, blockPos, worldRenderer, list, fArray, bitSet, ambientOcclusionFace);
            bl2 = true;
        }
        return bl2;
    }

    public boolean renderModelStandard(IBlockAccess iBlockAccess, IBlockState iBlockState, IBakedModel iBakedModel, Block block, BlockPos blockPos, WorldRenderer worldRenderer, boolean bl) {
        if (Wrapper.checkClearglassBlock(block, iBlockAccess, blockPos)) {
            return true;
        }
        boolean bl2 = false;
        BitSet bitSet = new BitSet(3);
        for (EnumFacing enumFacing : EnumFacing.values()) {
            List<BakedQuad> list = iBakedModel.getFaceQuads(enumFacing);
            if (list.isEmpty()) continue;
            BlockPos blockPos2 = blockPos.offset(enumFacing);
            if (bl && !block.shouldSideBeRendered(iBlockAccess, blockPos2, enumFacing)) continue;
            int n = block.getMixedBrightnessForBlock(iBlockAccess, blockPos2);
            if (worldRenderer instanceof FaceGroupedWorldRenderer) {
                ((FaceGroupedWorldRenderer)worldRenderer).c(enumFacing);
            }
            this.renderModelStandardQuads(iBlockAccess, iBlockState, block, blockPos, enumFacing, n, false, worldRenderer, list, bitSet);
            bl2 = true;
        }
        List<BakedQuad> list = iBakedModel.getGeneralQuads();
        if (list.size() > 0) {
            this.renderModelStandardQuads(iBlockAccess, iBlockState, block, blockPos, null, -1, true, worldRenderer, list, bitSet);
            bl2 = true;
        }
        return bl2;
    }

    private void renderModelAmbientOcclusionQuads(IBlockAccess iBlockAccess, IBlockState iBlockState, Block block, BlockPos blockPos, WorldRenderer worldRenderer, List<BakedQuad> list, float[] fArray, BitSet bitSet, AmbientOcclusionFace ambientOcclusionFace) {
        double d2 = blockPos.getX();
        double d3 = blockPos.getY();
        double d4 = blockPos.getZ();
        Block.EnumOffsetType enumOffsetType = block.getOffsetType();
        if (enumOffsetType != Block.EnumOffsetType.NONE) {
            long l = MathHelper.getPositionRandom(blockPos);
            d2 += ((double)((float)(l >> 16 & 0xFL) / 15.0f) - 0.5) * 0.5;
            d4 += ((double)((float)(l >> 24 & 0xFL) / 15.0f) - 0.5) * 0.5;
            if (enumOffsetType == Block.EnumOffsetType.XYZ) {
                d3 += ((double)((float)(l >> 20 & 0xFL) / 15.0f) - 1.0) * 0.2;
            }
        }
        for (BakedQuad bakedQuad : list) {
            if (worldRenderer instanceof FaceGroupedWorldRenderer) {
                ((FaceGroupedWorldRenderer)worldRenderer).c(bakedQuad.getFace());
            }
            this.fillQuadBounds(block, bakedQuad.getVertexData(), bakedQuad.getFace(), fArray, bitSet);
            ambientOcclusionFace.updateVertexBrightness(iBlockAccess, block, blockPos, bakedQuad.getFace(), fArray, bitSet);
            worldRenderer.addVertexData(bakedQuad.getVertexData());
            worldRenderer.putBrightness4(ambientOcclusionFace.vertexBrightness[0], ambientOcclusionFace.vertexBrightness[1], ambientOcclusionFace.vertexBrightness[2], ambientOcclusionFace.vertexBrightness[3]);
            if (bakedQuad.hasTintIndex()) {
                float f2;
                float f3;
                float f4;
                int n = block.colorMultiplier(iBlockAccess, blockPos, bakedQuad.getTintIndex());
                if (EntityRenderer.anaglyphEnable) {
                    n = TextureUtil.anaglyphColor(n);
                }
                if (EntityVisibilityHooks.applyBiomeBlockBlending(block, iBlockAccess, blockPos, worldRenderer, f4 = (float)(n >> 16 & 0xFF) / 255.0f, f3 = (float)(n >> 8 & 0xFF) / 255.0f, f2 = (float)(n & 0xFF) / 255.0f, ambientOcclusionFace.vertexColorMultiplier)) {
                    worldRenderer.putColorMultiplier(ambientOcclusionFace.vertexColorMultiplier[0] * f4, ambientOcclusionFace.vertexColorMultiplier[0] * f3, ambientOcclusionFace.vertexColorMultiplier[0] * f2, 4);
                    worldRenderer.putColorMultiplier(ambientOcclusionFace.vertexColorMultiplier[1] * f4, ambientOcclusionFace.vertexColorMultiplier[1] * f3, ambientOcclusionFace.vertexColorMultiplier[1] * f2, 3);
                    worldRenderer.putColorMultiplier(ambientOcclusionFace.vertexColorMultiplier[2] * f4, ambientOcclusionFace.vertexColorMultiplier[2] * f3, ambientOcclusionFace.vertexColorMultiplier[2] * f2, 2);
                    worldRenderer.putColorMultiplier(ambientOcclusionFace.vertexColorMultiplier[3] * f4, ambientOcclusionFace.vertexColorMultiplier[3] * f3, ambientOcclusionFace.vertexColorMultiplier[3] * f2, 1);
                }
            } else {
                worldRenderer.putColorMultiplier(ambientOcclusionFace.vertexColorMultiplier[0], ambientOcclusionFace.vertexColorMultiplier[0], ambientOcclusionFace.vertexColorMultiplier[0], 4);
                worldRenderer.putColorMultiplier(ambientOcclusionFace.vertexColorMultiplier[1], ambientOcclusionFace.vertexColorMultiplier[1], ambientOcclusionFace.vertexColorMultiplier[1], 3);
                worldRenderer.putColorMultiplier(ambientOcclusionFace.vertexColorMultiplier[2], ambientOcclusionFace.vertexColorMultiplier[2], ambientOcclusionFace.vertexColorMultiplier[2], 2);
                worldRenderer.putColorMultiplier(ambientOcclusionFace.vertexColorMultiplier[3], ambientOcclusionFace.vertexColorMultiplier[3], ambientOcclusionFace.vertexColorMultiplier[3], 1);
            }
            C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            if (c04083_ait.aDf() && (iBlockState.getBlock() instanceof BlockDispenser || iBlockState.getBlock() instanceof BlockStoneBrick)) {
                int n = 0;
                if (iBlockState.getBlock() instanceof BlockStoneBrick) {
                    IProperty iProperty = C05016_bY.a(iBlockState, "variant");
                    if (iProperty != null && iBlockState.getValue(iProperty) == BlockStoneBrick.EnumType.CRACKED) {
                        n = C06910_W.c(c04083_ait.cracakedStoneBrickColor.Ay());
                    }
                } else {
                    n = C06910_W.c(c04083_ait.dispenserColor.Ay());
                }
                if (n != 0) {
                    worldRenderer.putColor4(n);
                }
            }
            worldRenderer.putPosition(d2, d3, d4);
        }
    }

    private void fillQuadBounds(Block block, int[] nArray, EnumFacing enumFacing, float[] fArray, BitSet bitSet) {
        float f2;
        float f3 = 32.0f;
        float f4 = 32.0f;
        float f5 = 32.0f;
        float f6 = -32.0f;
        float f7 = -32.0f;
        float f8 = -32.0f;
        for (int i = 0; i < 4; ++i) {
            f2 = Float.intBitsToFloat(nArray[i * 7]);
            float f9 = Float.intBitsToFloat(nArray[i * 7 + 1]);
            float f10 = Float.intBitsToFloat(nArray[i * 7 + 2]);
            f3 = Math.min(f3, f2);
            f4 = Math.min(f4, f9);
            f5 = Math.min(f5, f10);
            f6 = Math.max(f6, f2);
            f7 = Math.max(f7, f9);
            f8 = Math.max(f8, f10);
        }
        if (fArray != null) {
            fArray[EnumFacing.WEST.getIndex()] = f3;
            fArray[EnumFacing.EAST.getIndex()] = f6;
            fArray[EnumFacing.DOWN.getIndex()] = f4;
            fArray[EnumFacing.UP.getIndex()] = f7;
            fArray[EnumFacing.NORTH.getIndex()] = f5;
            fArray[EnumFacing.SOUTH.getIndex()] = f8;
            fArray[EnumFacing.WEST.getIndex() + EnumFacing.values().length] = 1.0f - f3;
            fArray[EnumFacing.EAST.getIndex() + EnumFacing.values().length] = 1.0f - f6;
            fArray[EnumFacing.DOWN.getIndex() + EnumFacing.values().length] = 1.0f - f4;
            fArray[EnumFacing.UP.getIndex() + EnumFacing.values().length] = 1.0f - f7;
            fArray[EnumFacing.NORTH.getIndex() + EnumFacing.values().length] = 1.0f - f5;
            fArray[EnumFacing.SOUTH.getIndex() + EnumFacing.values().length] = 1.0f - f8;
        }
        float f11 = 1.0E-4f;
        f2 = 0.9999f;
        switch (enumFacing) {
            case DOWN: {
                bitSet.set(1, f3 >= 1.0E-4f || f5 >= 1.0E-4f || f6 <= 0.9999f || f8 <= 0.9999f);
                bitSet.set(0, (f4 < 1.0E-4f || block.isFullCube()) && f4 == f7);
                break;
            }
            case UP: {
                bitSet.set(1, f3 >= 1.0E-4f || f5 >= 1.0E-4f || f6 <= 0.9999f || f8 <= 0.9999f);
                bitSet.set(0, (f7 > 0.9999f || block.isFullCube()) && f4 == f7);
                break;
            }
            case NORTH: {
                bitSet.set(1, f3 >= 1.0E-4f || f4 >= 1.0E-4f || f6 <= 0.9999f || f7 <= 0.9999f);
                bitSet.set(0, (f5 < 1.0E-4f || block.isFullCube()) && f5 == f8);
                break;
            }
            case SOUTH: {
                bitSet.set(1, f3 >= 1.0E-4f || f4 >= 1.0E-4f || f6 <= 0.9999f || f7 <= 0.9999f);
                bitSet.set(0, (f8 > 0.9999f || block.isFullCube()) && f5 == f8);
                break;
            }
            case WEST: {
                bitSet.set(1, f4 >= 1.0E-4f || f5 >= 1.0E-4f || f7 <= 0.9999f || f8 <= 0.9999f);
                bitSet.set(0, (f3 < 1.0E-4f || block.isFullCube()) && f3 == f6);
                break;
            }
            case EAST: {
                bitSet.set(1, f4 >= 1.0E-4f || f5 >= 1.0E-4f || f7 <= 0.9999f || f8 <= 0.9999f);
                bitSet.set(0, (f6 > 0.9999f || block.isFullCube()) && f3 == f6);
            }
        }
    }

    private void renderModelStandardQuads(IBlockAccess iBlockAccess, IBlockState iBlockState, Block block, BlockPos blockPos, EnumFacing enumFacing, int n, boolean bl, WorldRenderer worldRenderer, List<BakedQuad> list, BitSet bitSet) {
        double d2 = blockPos.getX();
        double d3 = blockPos.getY();
        double d4 = blockPos.getZ();
        Block.EnumOffsetType enumOffsetType = block.getOffsetType();
        if (enumOffsetType != Block.EnumOffsetType.NONE) {
            int n2 = blockPos.getX();
            int n3 = blockPos.getZ();
            long l = (long)(n2 * 3129871) ^ (long)n3 * 116129781L;
            l = l * l * 42317861L + l * 11L;
            d2 += ((double)((float)(l >> 16 & 0xFL) / 15.0f) - 0.5) * 0.5;
            d4 += ((double)((float)(l >> 24 & 0xFL) / 15.0f) - 0.5) * 0.5;
            if (enumOffsetType == Block.EnumOffsetType.XYZ) {
                d3 += ((double)((float)(l >> 20 & 0xFL) / 15.0f) - 1.0) * 0.2;
            }
        }
        for (BakedQuad bakedQuad : list) {
            IProperty iProperty;
            IProperty iProperty2;
            Object object;
            if (worldRenderer instanceof FaceGroupedWorldRenderer) {
                ((FaceGroupedWorldRenderer)worldRenderer).c(bakedQuad.getFace());
            }
            if (bl) {
                this.fillQuadBounds(block, bakedQuad.getVertexData(), bakedQuad.getFace(), null, bitSet);
                n = bitSet.get(0) ? block.getMixedBrightnessForBlock(iBlockAccess, blockPos.offset(bakedQuad.getFace())) : block.getMixedBrightnessForBlock(iBlockAccess, blockPos);
            }
            worldRenderer.addVertexData(bakedQuad.getVertexData());
            worldRenderer.putBrightness4(n, n, n, n);
            int n4 = -1;
            C06639_aQ c06639_aQ = C05125_db.getInstance().getWrapper().getActiveModProfile().getHeightLimitBlockOverlay();
            if (c06639_aQ != null && c06639_aQ.beF()) {
                Comparable comparable;
                object = "none";
                if (block instanceof BlockColored && (comparable = (iProperty2 = ((BlockState.StateImplementation)iBlockAccess.getBlockState(blockPos)).getHashProperties()).get(BlockColored.COLOR)) != null) {
                    object = ((EnumDyeColor)BlockColored.COLOR.getValueClass().cast(comparable)).getName();
                }
                n4 = C06395_c.a(new C03571_aQu(new BlockPos(blockPos.getX(), blockPos.getY(), blockPos.getZ())), (String)object, ((ResourceLocation)Block.blockRegistry.getNameForObject(block)).getResourcePath());
            }
            if (((C04083_ait)(object = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons())).aDf() && (iBlockState.getBlock() instanceof BlockDispenser || iBlockState.getBlock() instanceof BlockStoneBrick)) {
                if (iBlockState.getBlock() instanceof BlockStoneBrick) {
                    iProperty2 = C05016_bY.a(iBlockState, "variant");
                    if (iProperty2 != null && iBlockState.getValue(iProperty2) == BlockStoneBrick.EnumType.CRACKED) {
                        n4 = C06910_W.c(((C04083_ait)object).cracakedStoneBrickColor.Ay());
                    }
                } else {
                    n4 = C06910_W.c(((C04083_ait)object).dispenserColor.Ay());
                }
            }
            if (bakedQuad.hasTintIndex() || n4 != -1) {
                float f2;
                float f3;
                float f4;
                int n5 = block.colorMultiplier(iBlockAccess, blockPos, bakedQuad.getTintIndex());
                if (EntityRenderer.anaglyphEnable) {
                    n5 = TextureUtil.anaglyphColor(n5);
                }
                if (n4 != -1 && !bakedQuad.hasTintIndex()) {
                    n5 = n4;
                }
                if (EntityVisibilityHooks.applyBiomeBlockBlending(block, iBlockAccess, blockPos, worldRenderer, f4 = (float)(n5 >> 16 & 0xFF) / 255.0f, f3 = (float)(n5 >> 8 & 0xFF) / 255.0f, f2 = (float)(n5 & 0xFF) / 255.0f, null)) {
                    worldRenderer.putColorMultiplier(f4, f3, f2, 4);
                    worldRenderer.putColorMultiplier(f4, f3, f2, 3);
                    worldRenderer.putColorMultiplier(f4, f3, f2, 2);
                    worldRenderer.putColorMultiplier(f4, f3, f2, 1);
                }
            }
            if (((C04083_ait)object).aDf() && block instanceof BlockTripWire && ((Boolean)iBlockState.getValue(iProperty = C05016_bY.a(iBlockState, "attached"))).booleanValue()) {
                long l = blockPos.toLong();
                if (C04147_akD.aJA().get(l) == null) {
                    C04147_akD.aJA().put(l, new C03530_aQF(iBlockState));
                }
            }
            worldRenderer.putPosition(d2, d3, d4);
        }
    }

    public void renderModelBrightnessColor(IBakedModel iBakedModel, float f2, float f3, float f4, float f5) {
        for (EnumFacing enumFacing : EnumFacing.values()) {
            this.renderModelBrightnessColorQuads(f2, f3, f4, f5, iBakedModel.getFaceQuads(enumFacing));
        }
        this.renderModelBrightnessColorQuads(f2, f3, f4, f5, iBakedModel.getGeneralQuads());
    }

    public void renderModelBrightness(IBakedModel iBakedModel, IBlockState iBlockState, float f2, boolean bl) {
        Block block = iBlockState.getBlock();
        block.setBlockBoundsForItemRender();
        GlStateManager.rotate(90.0f, 0.0f, 1.0f, 0.0f);
        int n = block.getRenderColor(block.getStateForEntityRender(iBlockState));
        if (EntityRenderer.anaglyphEnable) {
            n = TextureUtil.anaglyphColor(n);
        }
        float f3 = (float)(n >> 16 & 0xFF) / 255.0f;
        float f4 = (float)(n >> 8 & 0xFF) / 255.0f;
        float f5 = (float)(n & 0xFF) / 255.0f;
        if (!bl) {
            GlStateManager.color(f2, f2, f2, 1.0f);
        }
        this.renderModelBrightnessColor(iBakedModel, f2, f3, f4, f5);
    }

    private void renderModelBrightnessColorQuads(float f2, float f3, float f4, float f5, List<BakedQuad> list) {
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        for (BakedQuad bakedQuad : list) {
            worldRenderer.begin(7, DefaultVertexFormats.ITEM);
            worldRenderer.addVertexData(bakedQuad.getVertexData());
            if (bakedQuad.hasTintIndex()) {
                worldRenderer.putColorRGB_F4(f3 * f2, f4 * f2, f5 * f2);
            } else {
                worldRenderer.putColorRGB_F4(f2, f2, f2);
            }
            Vec3i vec3i = bakedQuad.getFace().getDirectionVec();
            worldRenderer.putNormal(vec3i.getX(), vec3i.getY(), vec3i.getZ());
            tessellator.draw();
        }
    }

    static enum VertexTranslations {
        DOWN(0, 1, 2, 3),
        UP(2, 3, 0, 1),
        NORTH(3, 0, 1, 2),
        SOUTH(0, 1, 2, 3),
        WEST(3, 0, 1, 2),
        EAST(1, 2, 3, 0);

        private final int field_178191_g;
        private final int field_178200_h;
        private final int field_178201_i;
        private final int field_178198_j;
        private static final VertexTranslations[] VALUES;

        private VertexTranslations(int n2, int n3, int n4, int n5) {
            this.field_178191_g = n2;
            this.field_178200_h = n3;
            this.field_178201_i = n4;
            this.field_178198_j = n5;
        }

        public static VertexTranslations getVertexTranslations(EnumFacing enumFacing) {
            return VALUES[enumFacing.getIndex()];
        }

        static {
            VALUES = new VertexTranslations[6];
            VertexTranslations.VALUES[EnumFacing.DOWN.getIndex()] = DOWN;
            VertexTranslations.VALUES[EnumFacing.UP.getIndex()] = UP;
            VertexTranslations.VALUES[EnumFacing.NORTH.getIndex()] = NORTH;
            VertexTranslations.VALUES[EnumFacing.SOUTH.getIndex()] = SOUTH;
            VertexTranslations.VALUES[EnumFacing.WEST.getIndex()] = WEST;
            VertexTranslations.VALUES[EnumFacing.EAST.getIndex()] = EAST;
        }
    }

    public static enum Orientation {
        DOWN(EnumFacing.DOWN, false),
        UP(EnumFacing.UP, false),
        NORTH(EnumFacing.NORTH, false),
        SOUTH(EnumFacing.SOUTH, false),
        WEST(EnumFacing.WEST, false),
        EAST(EnumFacing.EAST, false),
        FLIP_DOWN(EnumFacing.DOWN, true),
        FLIP_UP(EnumFacing.UP, true),
        FLIP_NORTH(EnumFacing.NORTH, true),
        FLIP_SOUTH(EnumFacing.SOUTH, true),
        FLIP_WEST(EnumFacing.WEST, true),
        FLIP_EAST(EnumFacing.EAST, true);

        protected final int field_178229_m;

        private Orientation(EnumFacing enumFacing, boolean bl) {
            this.field_178229_m = enumFacing.getIndex() + (bl ? EnumFacing.values().length : 0);
        }
    }

    public static enum EnumNeighborInfo {
        DOWN(new EnumFacing[]{EnumFacing.WEST, EnumFacing.EAST, EnumFacing.NORTH, EnumFacing.SOUTH}, 0.5f, false, new Orientation[0], new Orientation[0], new Orientation[0], new Orientation[0]),
        UP(new EnumFacing[]{EnumFacing.EAST, EnumFacing.WEST, EnumFacing.NORTH, EnumFacing.SOUTH}, 1.0f, false, new Orientation[0], new Orientation[0], new Orientation[0], new Orientation[0]),
        NORTH(new EnumFacing[]{EnumFacing.UP, EnumFacing.DOWN, EnumFacing.EAST, EnumFacing.WEST}, 0.8f, true, new Orientation[]{Orientation.UP, Orientation.FLIP_WEST, Orientation.UP, Orientation.WEST, Orientation.FLIP_UP, Orientation.WEST, Orientation.FLIP_UP, Orientation.FLIP_WEST}, new Orientation[]{Orientation.UP, Orientation.FLIP_EAST, Orientation.UP, Orientation.EAST, Orientation.FLIP_UP, Orientation.EAST, Orientation.FLIP_UP, Orientation.FLIP_EAST}, new Orientation[]{Orientation.DOWN, Orientation.FLIP_EAST, Orientation.DOWN, Orientation.EAST, Orientation.FLIP_DOWN, Orientation.EAST, Orientation.FLIP_DOWN, Orientation.FLIP_EAST}, new Orientation[]{Orientation.DOWN, Orientation.FLIP_WEST, Orientation.DOWN, Orientation.WEST, Orientation.FLIP_DOWN, Orientation.WEST, Orientation.FLIP_DOWN, Orientation.FLIP_WEST}),
        SOUTH(new EnumFacing[]{EnumFacing.WEST, EnumFacing.EAST, EnumFacing.DOWN, EnumFacing.UP}, 0.8f, true, new Orientation[]{Orientation.UP, Orientation.FLIP_WEST, Orientation.FLIP_UP, Orientation.FLIP_WEST, Orientation.FLIP_UP, Orientation.WEST, Orientation.UP, Orientation.WEST}, new Orientation[]{Orientation.DOWN, Orientation.FLIP_WEST, Orientation.FLIP_DOWN, Orientation.FLIP_WEST, Orientation.FLIP_DOWN, Orientation.WEST, Orientation.DOWN, Orientation.WEST}, new Orientation[]{Orientation.DOWN, Orientation.FLIP_EAST, Orientation.FLIP_DOWN, Orientation.FLIP_EAST, Orientation.FLIP_DOWN, Orientation.EAST, Orientation.DOWN, Orientation.EAST}, new Orientation[]{Orientation.UP, Orientation.FLIP_EAST, Orientation.FLIP_UP, Orientation.FLIP_EAST, Orientation.FLIP_UP, Orientation.EAST, Orientation.UP, Orientation.EAST}),
        WEST(new EnumFacing[]{EnumFacing.UP, EnumFacing.DOWN, EnumFacing.NORTH, EnumFacing.SOUTH}, 0.6f, true, new Orientation[]{Orientation.UP, Orientation.SOUTH, Orientation.UP, Orientation.FLIP_SOUTH, Orientation.FLIP_UP, Orientation.FLIP_SOUTH, Orientation.FLIP_UP, Orientation.SOUTH}, new Orientation[]{Orientation.UP, Orientation.NORTH, Orientation.UP, Orientation.FLIP_NORTH, Orientation.FLIP_UP, Orientation.FLIP_NORTH, Orientation.FLIP_UP, Orientation.NORTH}, new Orientation[]{Orientation.DOWN, Orientation.NORTH, Orientation.DOWN, Orientation.FLIP_NORTH, Orientation.FLIP_DOWN, Orientation.FLIP_NORTH, Orientation.FLIP_DOWN, Orientation.NORTH}, new Orientation[]{Orientation.DOWN, Orientation.SOUTH, Orientation.DOWN, Orientation.FLIP_SOUTH, Orientation.FLIP_DOWN, Orientation.FLIP_SOUTH, Orientation.FLIP_DOWN, Orientation.SOUTH}),
        EAST(new EnumFacing[]{EnumFacing.DOWN, EnumFacing.UP, EnumFacing.NORTH, EnumFacing.SOUTH}, 0.6f, true, new Orientation[]{Orientation.FLIP_DOWN, Orientation.SOUTH, Orientation.FLIP_DOWN, Orientation.FLIP_SOUTH, Orientation.DOWN, Orientation.FLIP_SOUTH, Orientation.DOWN, Orientation.SOUTH}, new Orientation[]{Orientation.FLIP_DOWN, Orientation.NORTH, Orientation.FLIP_DOWN, Orientation.FLIP_NORTH, Orientation.DOWN, Orientation.FLIP_NORTH, Orientation.DOWN, Orientation.NORTH}, new Orientation[]{Orientation.FLIP_UP, Orientation.NORTH, Orientation.FLIP_UP, Orientation.FLIP_NORTH, Orientation.UP, Orientation.FLIP_NORTH, Orientation.UP, Orientation.NORTH}, new Orientation[]{Orientation.FLIP_UP, Orientation.SOUTH, Orientation.FLIP_UP, Orientation.FLIP_SOUTH, Orientation.UP, Orientation.FLIP_SOUTH, Orientation.UP, Orientation.SOUTH});

        protected final EnumFacing[] field_178276_g;
        protected final float field_178288_h;
        protected final boolean field_178289_i;
        protected final Orientation[] field_178286_j;
        protected final Orientation[] field_178287_k;
        protected final Orientation[] field_178284_l;
        protected final Orientation[] field_178285_m;
        private static final EnumNeighborInfo[] VALUES;

        private EnumNeighborInfo(EnumFacing[] enumFacingArray, float f2, boolean bl, Orientation[] orientationArray, Orientation[] orientationArray2, Orientation[] orientationArray3, Orientation[] orientationArray4) {
            this.field_178276_g = enumFacingArray;
            this.field_178288_h = f2;
            this.field_178289_i = bl;
            this.field_178286_j = orientationArray;
            this.field_178287_k = orientationArray2;
            this.field_178284_l = orientationArray3;
            this.field_178285_m = orientationArray4;
        }

        public static EnumNeighborInfo getNeighbourInfo(EnumFacing enumFacing) {
            return VALUES[enumFacing.getIndex()];
        }

        static {
            VALUES = new EnumNeighborInfo[6];
            EnumNeighborInfo.VALUES[EnumFacing.DOWN.getIndex()] = DOWN;
            EnumNeighborInfo.VALUES[EnumFacing.UP.getIndex()] = UP;
            EnumNeighborInfo.VALUES[EnumFacing.NORTH.getIndex()] = NORTH;
            EnumNeighborInfo.VALUES[EnumFacing.SOUTH.getIndex()] = SOUTH;
            EnumNeighborInfo.VALUES[EnumFacing.WEST.getIndex()] = WEST;
            EnumNeighborInfo.VALUES[EnumFacing.EAST.getIndex()] = EAST;
        }
    }

    class AmbientOcclusionFace {
        private final float[] vertexColorMultiplier = new float[4];
        private final int[] vertexBrightness = new int[4];

        AmbientOcclusionFace() {
        }

        public void updateVertexBrightness(IBlockAccess iBlockAccess, Block block, BlockPos blockPos, EnumFacing enumFacing, float[] fArray, BitSet bitSet) {
            int n;
            float f2;
            int n2;
            float f3;
            int n3;
            float f4;
            int n4;
            float f5;
            BlockPos blockPos2 = bitSet.get(0) ? blockPos.offset(enumFacing) : blockPos;
            EnumNeighborInfo enumNeighborInfo = EnumNeighborInfo.getNeighbourInfo(enumFacing);
            BlockPos blockPos3 = blockPos2.offset(enumNeighborInfo.field_178276_g[0]);
            BlockPos blockPos4 = blockPos2.offset(enumNeighborInfo.field_178276_g[1]);
            BlockPos blockPos5 = blockPos2.offset(enumNeighborInfo.field_178276_g[2]);
            BlockPos blockPos6 = blockPos2.offset(enumNeighborInfo.field_178276_g[3]);
            int n5 = block.getMixedBrightnessForBlock(iBlockAccess, blockPos3);
            int n6 = block.getMixedBrightnessForBlock(iBlockAccess, blockPos4);
            int n7 = block.getMixedBrightnessForBlock(iBlockAccess, blockPos5);
            int n8 = block.getMixedBrightnessForBlock(iBlockAccess, blockPos6);
            float f6 = iBlockAccess.getBlockState(blockPos3).getBlock().getAmbientOcclusionLightValue();
            float f7 = iBlockAccess.getBlockState(blockPos4).getBlock().getAmbientOcclusionLightValue();
            float f8 = iBlockAccess.getBlockState(blockPos5).getBlock().getAmbientOcclusionLightValue();
            float f9 = iBlockAccess.getBlockState(blockPos6).getBlock().getAmbientOcclusionLightValue();
            boolean bl = iBlockAccess.getBlockState(blockPos3.offset(enumFacing)).getBlock().isTranslucent();
            boolean bl2 = iBlockAccess.getBlockState(blockPos4.offset(enumFacing)).getBlock().isTranslucent();
            boolean bl3 = iBlockAccess.getBlockState(blockPos5.offset(enumFacing)).getBlock().isTranslucent();
            boolean bl4 = iBlockAccess.getBlockState(blockPos6.offset(enumFacing)).getBlock().isTranslucent();
            if (!bl3 && !bl) {
                f5 = f6;
                n4 = n5;
            } else {
                BlockPos blockPos7 = blockPos3.offset(enumNeighborInfo.field_178276_g[2]);
                f5 = iBlockAccess.getBlockState(blockPos7).getBlock().getAmbientOcclusionLightValue();
                n4 = block.getMixedBrightnessForBlock(iBlockAccess, blockPos7);
            }
            if (!bl4 && !bl) {
                f4 = f6;
                n3 = n5;
            } else {
                BlockPos blockPos8 = blockPos3.offset(enumNeighborInfo.field_178276_g[3]);
                f4 = iBlockAccess.getBlockState(blockPos8).getBlock().getAmbientOcclusionLightValue();
                n3 = block.getMixedBrightnessForBlock(iBlockAccess, blockPos8);
            }
            if (!bl3 && !bl2) {
                f3 = f7;
                n2 = n6;
            } else {
                BlockPos blockPos9 = blockPos4.offset(enumNeighborInfo.field_178276_g[2]);
                f3 = iBlockAccess.getBlockState(blockPos9).getBlock().getAmbientOcclusionLightValue();
                n2 = block.getMixedBrightnessForBlock(iBlockAccess, blockPos9);
            }
            if (!bl4 && !bl2) {
                f2 = f7;
                n = n6;
            } else {
                BlockPos blockPos10 = blockPos4.offset(enumNeighborInfo.field_178276_g[3]);
                f2 = iBlockAccess.getBlockState(blockPos10).getBlock().getAmbientOcclusionLightValue();
                n = block.getMixedBrightnessForBlock(iBlockAccess, blockPos10);
            }
            int n9 = block.getMixedBrightnessForBlock(iBlockAccess, blockPos);
            if (bitSet.get(0) || !iBlockAccess.getBlockState(blockPos.offset(enumFacing)).getBlock().isOpaqueCube()) {
                n9 = block.getMixedBrightnessForBlock(iBlockAccess, blockPos.offset(enumFacing));
            }
            float f10 = bitSet.get(0) ? iBlockAccess.getBlockState(blockPos2).getBlock().getAmbientOcclusionLightValue() : iBlockAccess.getBlockState(blockPos).getBlock().getAmbientOcclusionLightValue();
            VertexTranslations vertexTranslations = VertexTranslations.getVertexTranslations(enumFacing);
            if (bitSet.get(1) && enumNeighborInfo.field_178289_i) {
                float f11 = (f9 + f6 + f4 + f10) * 0.25f;
                float f12 = (f8 + f6 + f5 + f10) * 0.25f;
                float f13 = (f8 + f7 + f3 + f10) * 0.25f;
                float f14 = (f9 + f7 + f2 + f10) * 0.25f;
                float f15 = fArray[enumNeighborInfo.field_178286_j[0].field_178229_m] * fArray[enumNeighborInfo.field_178286_j[1].field_178229_m];
                float f16 = fArray[enumNeighborInfo.field_178286_j[2].field_178229_m] * fArray[enumNeighborInfo.field_178286_j[3].field_178229_m];
                float f17 = fArray[enumNeighborInfo.field_178286_j[4].field_178229_m] * fArray[enumNeighborInfo.field_178286_j[5].field_178229_m];
                float f18 = fArray[enumNeighborInfo.field_178286_j[6].field_178229_m] * fArray[enumNeighborInfo.field_178286_j[7].field_178229_m];
                float f19 = fArray[enumNeighborInfo.field_178287_k[0].field_178229_m] * fArray[enumNeighborInfo.field_178287_k[1].field_178229_m];
                float f20 = fArray[enumNeighborInfo.field_178287_k[2].field_178229_m] * fArray[enumNeighborInfo.field_178287_k[3].field_178229_m];
                float f21 = fArray[enumNeighborInfo.field_178287_k[4].field_178229_m] * fArray[enumNeighborInfo.field_178287_k[5].field_178229_m];
                float f22 = fArray[enumNeighborInfo.field_178287_k[6].field_178229_m] * fArray[enumNeighborInfo.field_178287_k[7].field_178229_m];
                float f23 = fArray[enumNeighborInfo.field_178284_l[0].field_178229_m] * fArray[enumNeighborInfo.field_178284_l[1].field_178229_m];
                float f24 = fArray[enumNeighborInfo.field_178284_l[2].field_178229_m] * fArray[enumNeighborInfo.field_178284_l[3].field_178229_m];
                float f25 = fArray[enumNeighborInfo.field_178284_l[4].field_178229_m] * fArray[enumNeighborInfo.field_178284_l[5].field_178229_m];
                float f26 = fArray[enumNeighborInfo.field_178284_l[6].field_178229_m] * fArray[enumNeighborInfo.field_178284_l[7].field_178229_m];
                float f27 = fArray[enumNeighborInfo.field_178285_m[0].field_178229_m] * fArray[enumNeighborInfo.field_178285_m[1].field_178229_m];
                float f28 = fArray[enumNeighborInfo.field_178285_m[2].field_178229_m] * fArray[enumNeighborInfo.field_178285_m[3].field_178229_m];
                float f29 = fArray[enumNeighborInfo.field_178285_m[4].field_178229_m] * fArray[enumNeighborInfo.field_178285_m[5].field_178229_m];
                float f30 = fArray[enumNeighborInfo.field_178285_m[6].field_178229_m] * fArray[enumNeighborInfo.field_178285_m[7].field_178229_m];
                this.vertexColorMultiplier[((VertexTranslations)vertexTranslations).field_178191_g] = f11 * f15 + f12 * f16 + f13 * f17 + f14 * f18;
                this.vertexColorMultiplier[((VertexTranslations)vertexTranslations).field_178200_h] = f11 * f19 + f12 * f20 + f13 * f21 + f14 * f22;
                this.vertexColorMultiplier[((VertexTranslations)vertexTranslations).field_178201_i] = f11 * f23 + f12 * f24 + f13 * f25 + f14 * f26;
                this.vertexColorMultiplier[((VertexTranslations)vertexTranslations).field_178198_j] = f11 * f27 + f12 * f28 + f13 * f29 + f14 * f30;
                int n10 = this.getAoBrightness(n8, n5, n3, n9);
                int n11 = this.getAoBrightness(n7, n5, n4, n9);
                int n12 = this.getAoBrightness(n7, n6, n2, n9);
                int n13 = this.getAoBrightness(n8, n6, n, n9);
                this.vertexBrightness[((VertexTranslations)vertexTranslations).field_178191_g] = this.getVertexBrightness(n10, n11, n12, n13, f15, f16, f17, f18);
                this.vertexBrightness[((VertexTranslations)vertexTranslations).field_178200_h] = this.getVertexBrightness(n10, n11, n12, n13, f19, f20, f21, f22);
                this.vertexBrightness[((VertexTranslations)vertexTranslations).field_178201_i] = this.getVertexBrightness(n10, n11, n12, n13, f23, f24, f25, f26);
                this.vertexBrightness[((VertexTranslations)vertexTranslations).field_178198_j] = this.getVertexBrightness(n10, n11, n12, n13, f27, f28, f29, f30);
            } else {
                float f31 = (f9 + f6 + f4 + f10) * 0.25f;
                float f32 = (f8 + f6 + f5 + f10) * 0.25f;
                float f33 = (f8 + f7 + f3 + f10) * 0.25f;
                float f34 = (f9 + f7 + f2 + f10) * 0.25f;
                this.vertexBrightness[((VertexTranslations)vertexTranslations).field_178191_g] = this.getAoBrightness(n8, n5, n3, n9);
                this.vertexBrightness[((VertexTranslations)vertexTranslations).field_178200_h] = this.getAoBrightness(n7, n5, n4, n9);
                this.vertexBrightness[((VertexTranslations)vertexTranslations).field_178201_i] = this.getAoBrightness(n7, n6, n2, n9);
                this.vertexBrightness[((VertexTranslations)vertexTranslations).field_178198_j] = this.getAoBrightness(n8, n6, n, n9);
                this.vertexColorMultiplier[((VertexTranslations)vertexTranslations).field_178191_g] = f31;
                this.vertexColorMultiplier[((VertexTranslations)vertexTranslations).field_178200_h] = f32;
                this.vertexColorMultiplier[((VertexTranslations)vertexTranslations).field_178201_i] = f33;
                this.vertexColorMultiplier[((VertexTranslations)vertexTranslations).field_178198_j] = f34;
            }
        }

        private int getAoBrightness(int n, int n2, int n3, int n4) {
            if (n == 0) {
                n = n4;
            }
            if (n2 == 0) {
                n2 = n4;
            }
            if (n3 == 0) {
                n3 = n4;
            }
            return n + n2 + n3 + n4 >> 2 & 0xFF00FF;
        }

        private int getVertexBrightness(int n, int n2, int n3, int n4, float f2, float f3, float f4, float f5) {
            int n5 = (int)((float)(n >> 16 & 0xFF) * f2 + (float)(n2 >> 16 & 0xFF) * f3 + (float)(n3 >> 16 & 0xFF) * f4 + (float)(n4 >> 16 & 0xFF) * f5) & 0xFF;
            int n6 = (int)((float)(n & 0xFF) * f2 + (float)(n2 & 0xFF) * f3 + (float)(n3 & 0xFF) * f4 + (float)(n4 & 0xFF) * f5) & 0xFF;
            return n5 << 16 | n6;
        }
    }
}

