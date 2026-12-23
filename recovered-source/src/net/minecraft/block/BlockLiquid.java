/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import java.util.Random;
import net.badlion.a.C02524_XH;
import net.badlion.a.C03532_aQH;
import net.badlion.client.Wrapper;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDynamicLiquid;
import net.minecraft.block.BlockStaticLiquid;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeColorHelper;

public abstract class BlockLiquid
extends Block {
    public static final PropertyInteger LEVEL = PropertyInteger.create("level", 0, 15);

    protected BlockLiquid(Material material) {
        super(material);
        this.setDefaultState(this.blockState.getBaseState().withProperty(LEVEL, 0));
        this.setBlockBounds(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f);
        this.setTickRandomly(true);
    }

    @Override
    public boolean isPassable(IBlockAccess iBlockAccess, BlockPos blockPos) {
        return this.blockMaterial != Material.lava;
    }

    @Override
    public int colorMultiplier(IBlockAccess iBlockAccess, BlockPos blockPos, int n) {
        return this.blockMaterial == Material.water ? BiomeColorHelper.getWaterColorAtPos(iBlockAccess, blockPos) : 0xFFFFFF;
    }

    public static float getLiquidHeightPercent(int n) {
        if (n >= 8) {
            n = 0;
        }
        return (float)(n + 1) / 9.0f;
    }

    protected int getLevel(World world, int n, int n2, int n3) {
        IBlockState iBlockState = world.getBlockState(n, n2, n3);
        return iBlockState.getBlock().getMaterial() == this.blockMaterial ? iBlockState.getValue(LEVEL) : -1;
    }

    protected int getLevel(IBlockAccess iBlockAccess, BlockPos blockPos) {
        return iBlockAccess.getBlockState(blockPos).getBlock().getMaterial() == this.blockMaterial ? iBlockAccess.getBlockState(blockPos).getValue(LEVEL) : -1;
    }

    protected int getEffectiveFlowDecay(World world, int n, int n2, int n3) {
        int n4 = this.getLevel(world, n, n2, n3);
        return n4 >= 8 ? 0 : n4;
    }

    protected int getEffectiveFlowDecay(IBlockAccess iBlockAccess, BlockPos blockPos) {
        int n = this.getLevel(iBlockAccess, blockPos);
        return n >= 8 ? 0 : n;
    }

    @Override
    public boolean isFullCube() {
        return false;
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    @Override
    public boolean canCollideCheck(IBlockState iBlockState, boolean bl) {
        return bl && iBlockState.getValue(LEVEL) == 0;
    }

    @Override
    public boolean isBlockSolid(IBlockAccess iBlockAccess, BlockPos blockPos, EnumFacing enumFacing) {
        Material material = iBlockAccess.getBlockState(blockPos).getBlock().getMaterial();
        return material == this.blockMaterial ? false : (enumFacing == EnumFacing.UP ? true : (material == Material.ice ? false : super.isBlockSolid(iBlockAccess, blockPos, enumFacing)));
    }

    @Override
    public boolean shouldSideBeRendered(IBlockAccess iBlockAccess, BlockPos blockPos, EnumFacing enumFacing) {
        return iBlockAccess.getBlockState(blockPos).getBlock().getMaterial() == this.blockMaterial ? false : (enumFacing == EnumFacing.UP ? true : super.shouldSideBeRendered(iBlockAccess, blockPos, enumFacing));
    }

    public boolean shouldRenderSides(IBlockAccess iBlockAccess, BlockPos blockPos) {
        BlockPos.MutableBlockPos mutableBlockPos = C03532_aQH.av(0, 0, 0);
        int n = blockPos.getX();
        int n2 = blockPos.getY();
        int n3 = blockPos.getZ();
        for (int i = -1; i <= 1; ++i) {
            for (int j = -1; j <= 1; ++j) {
                IBlockState iBlockState = iBlockAccess.getBlockState(mutableBlockPos.set(n + i, n2, n3 + j));
                Block block = iBlockState.getBlock();
                Material material = block.getMaterial();
                if (material == this.blockMaterial || block.isFullBlock()) continue;
                return true;
            }
        }
        return false;
    }

    @Override
    public AxisAlignedBB getCollisionBoundingBox(World world, BlockPos blockPos, IBlockState iBlockState) {
        return null;
    }

    @Override
    public int getRenderType() {
        return 1;
    }

    @Override
    public Item getItemDropped(IBlockState iBlockState, Random random, int n) {
        return null;
    }

    @Override
    public int quantityDropped(Random random) {
        return 0;
    }

    protected Vec3 getFlowVector(IBlockAccess iBlockAccess, BlockPos blockPos) {
        BlockPos blockPos2;
        Vec3 vec3 = new Vec3(0.0, 0.0, 0.0);
        int n = this.getEffectiveFlowDecay(iBlockAccess, blockPos);
        for (EnumFacing enumFacing : EnumFacing.Plane.HORIZONTAL) {
            int n2;
            blockPos2 = blockPos.offset(enumFacing);
            int n3 = this.getEffectiveFlowDecay(iBlockAccess, blockPos2);
            if (n3 < 0) {
                if (iBlockAccess.getBlockState(blockPos2).getBlock().getMaterial().blocksMovement() || (n3 = this.getEffectiveFlowDecay(iBlockAccess, blockPos2.down())) < 0) continue;
                n2 = n3 - (n - 8);
                vec3 = vec3.addThis((blockPos2.getX() - blockPos.getX()) * n2, (blockPos2.getY() - blockPos.getY()) * n2, (blockPos2.getZ() - blockPos.getZ()) * n2);
                continue;
            }
            if (n3 < 0) continue;
            n2 = n3 - n;
            vec3 = vec3.addThis((blockPos2.getX() - blockPos.getX()) * n2, (blockPos2.getY() - blockPos.getY()) * n2, (blockPos2.getZ() - blockPos.getZ()) * n2);
        }
        if (iBlockAccess.getBlockState(blockPos).getValue(LEVEL) >= 8) {
            for (EnumFacing enumFacing : EnumFacing.Plane.HORIZONTAL) {
                blockPos2 = blockPos.offset(enumFacing);
                if (!this.isBlockSolid(iBlockAccess, blockPos2, enumFacing) && !this.isBlockSolid(iBlockAccess, blockPos2.up(), enumFacing)) continue;
                vec3 = vec3.normalizeThis().addThis(0.0, -6.0, 0.0);
                break;
            }
        }
        return vec3.normalizeThis();
    }

    protected void modifyFlowVector(World world, BlockPos blockPos, Vec3 vec3) {
        double d2;
        int n;
        int n2;
        int n3;
        int n4 = blockPos.getX();
        int n5 = blockPos.getY();
        int n6 = blockPos.getZ();
        double d3 = 0.0;
        double d4 = 0.0;
        double d5 = 0.0;
        int n7 = this.getEffectiveFlowDecay(world, n4, n5, n6);
        for (EnumFacing enumFacing : EnumFacing.Plane.HORIZONTAL.facings()) {
            int n8;
            int n9 = n4 + enumFacing.getFrontOffsetX();
            n = this.getEffectiveFlowDecay(world, n9, n3 = n5 + enumFacing.getFrontOffsetY(), n2 = n6 + enumFacing.getFrontOffsetZ());
            if (n < 0) {
                if (world.getBlockState(n9, n3, n2).getBlock().getMaterial().blocksMovement() || (n = this.getEffectiveFlowDecay(world, n9, n3 - 1, n2)) < 0) continue;
                n8 = n - (n7 - 8);
                d3 += (double)((n9 - blockPos.getX()) * n8);
                d4 += (double)((n3 - blockPos.getY()) * n8);
                d5 += (double)((n2 - blockPos.getZ()) * n8);
                continue;
            }
            if (n < 0) continue;
            n8 = n - n7;
            d3 += (double)((n9 - blockPos.getX()) * n8);
            d4 += (double)((n3 - blockPos.getY()) * n8);
            d5 += (double)((n2 - blockPos.getZ()) * n8);
        }
        if (world.getBlockState(blockPos).getValue(LEVEL) >= 8) {
            BlockPos.MutableBlockPos mutableBlockPos = C03532_aQH.av(0, 0, 0);
            for (EnumFacing enumFacing : EnumFacing.Plane.HORIZONTAL.facings()) {
                n3 = n4 + enumFacing.getFrontOffsetX();
                n2 = n5 + enumFacing.getFrontOffsetY();
                n = n6 + enumFacing.getFrontOffsetZ();
                mutableBlockPos.set(n3, n2, n);
                if (!this.isBlockSolid(world, mutableBlockPos, enumFacing) && !this.isBlockSolid(world, mutableBlockPos.set(n3, n2 + 1, n), enumFacing)) continue;
                double d6 = C02524_XH.length(d3, d4, d5);
                if (d6 < 1.0E-4) {
                    d3 = 0.0;
                    d4 = 0.0;
                    d5 = 0.0;
                } else {
                    d3 /= d6;
                    d4 /= d6;
                    d5 /= d6;
                }
                d4 -= 6.0;
                break;
            }
        }
        if ((d2 = C02524_XH.length(d3, d4, d5)) < 1.0E-4) {
            d3 = 0.0;
            d4 = 0.0;
            d5 = 0.0;
        } else {
            d3 /= d2;
            d4 /= d2;
            d5 /= d2;
        }
        vec3.xCoord += d3;
        vec3.yCoord += d4;
        vec3.zCoord += d5;
    }

    @Override
    public Vec3 modifyAcceleration(World world, BlockPos blockPos, Entity entity, Vec3 vec3) {
        this.modifyFlowVector(world, blockPos, vec3);
        return vec3;
    }

    @Override
    public int tickRate(World world) {
        return this.blockMaterial == Material.water ? 5 : (this.blockMaterial == Material.lava ? (world.provider.getHasNoSky() ? 10 : 30) : 0);
    }

    @Override
    public int getMixedBrightnessForBlock(IBlockAccess iBlockAccess, BlockPos blockPos) {
        int n = iBlockAccess.getCombinedLight(blockPos, 0);
        int n2 = iBlockAccess.getCombinedLight(blockPos.up(), 0);
        int n3 = n & 0xFF;
        int n4 = n2 & 0xFF;
        int n5 = n >> 16 & 0xFF;
        int n6 = n2 >> 16 & 0xFF;
        return (n3 > n4 ? n3 : n4) | (n5 > n6 ? n5 : n6) << 16;
    }

    @Override
    public EnumWorldBlockLayer getBlockLayer() {
        return this.blockMaterial == Material.water ? EnumWorldBlockLayer.TRANSLUCENT : EnumWorldBlockLayer.SOLID;
    }

    @Override
    public void randomDisplayTick(World world, BlockPos blockPos, IBlockState iBlockState, Random random) {
        Material material;
        double d2 = blockPos.getX();
        double d3 = blockPos.getY();
        double d4 = blockPos.getZ();
        if (this.blockMaterial == Material.water) {
            int n = iBlockState.getValue(LEVEL);
            if (n > 0 && n < 8) {
                if (random.nextInt(64) == 0) {
                    world.playSound(d2 + 0.5, d3 + 0.5, d4 + 0.5, "liquid.water", random.nextFloat() * 0.25f + 0.75f, random.nextFloat() * 1.0f + 0.5f, false);
                }
            } else if (random.nextInt(10) == 0) {
                world.spawnParticle(EnumParticleTypes.SUSPENDED, d2 + (double)random.nextFloat(), d3 + (double)random.nextFloat(), d4 + (double)random.nextFloat(), 0.0, 0.0, 0.0, new int[0]);
            }
        }
        if (this.blockMaterial == Material.lava && world.getBlockState(blockPos.up()).getBlock().getMaterial() == Material.air && !world.getBlockState(blockPos.up()).getBlock().isOpaqueCube()) {
            if (!Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getDisableLavaParticles().booleanValue() && random.nextInt(100) == 0) {
                double d5 = d2 + (double)random.nextFloat();
                double d6 = d3 + this.maxY;
                double d7 = d4 + (double)random.nextFloat();
                world.spawnParticle(EnumParticleTypes.LAVA, d5, d6, d7, 0.0, 0.0, 0.0, new int[0]);
                world.playSound(d5, d6, d7, "liquid.lavapop", 0.2f + random.nextFloat() * 0.2f, 0.9f + random.nextFloat() * 0.15f, false);
            }
            if (random.nextInt(200) == 0) {
                world.playSound(d2, d3, d4, "liquid.lava", 0.2f + random.nextFloat() * 0.2f, 0.9f + random.nextFloat() * 0.15f, false);
            }
        }
        if (random.nextInt(10) == 0 && World.doesBlockHaveSolidTopSurface(world, blockPos.down()) && !(material = world.getBlockState(blockPos.down(2)).getBlock().getMaterial()).blocksMovement() && !material.isLiquid()) {
            double d8 = d2 + (double)random.nextFloat();
            double d9 = d3 - 1.05;
            double d10 = d4 + (double)random.nextFloat();
            if (this.blockMaterial == Material.water) {
                world.spawnParticle(EnumParticleTypes.DRIP_WATER, d8, d9, d10, 0.0, 0.0, 0.0, new int[0]);
            } else {
                world.spawnParticle(EnumParticleTypes.DRIP_LAVA, d8, d9, d10, 0.0, 0.0, 0.0, new int[0]);
            }
        }
    }

    public static double getFlowDirection(IBlockAccess iBlockAccess, BlockPos blockPos, Material material) {
        Vec3 vec3 = BlockLiquid.getFlowingBlock(material).getFlowVector(iBlockAccess, blockPos);
        return vec3.xCoord == 0.0 && vec3.zCoord == 0.0 ? -1000.0 : MathHelper.atan2(vec3.zCoord, vec3.xCoord) - 1.5707963267948966;
    }

    @Override
    public void onBlockAdded(World world, BlockPos blockPos, IBlockState iBlockState) {
        this.checkForMixing(world, blockPos, iBlockState);
    }

    @Override
    public void onNeighborBlockChange(World world, BlockPos blockPos, IBlockState iBlockState, Block block) {
        this.checkForMixing(world, blockPos, iBlockState);
    }

    public boolean checkForMixing(World world, BlockPos blockPos, IBlockState iBlockState) {
        if (this.blockMaterial == Material.lava) {
            boolean bl = false;
            for (EnumFacing enumFacing : EnumFacing.values()) {
                if (enumFacing == EnumFacing.DOWN || world.getBlockState(blockPos.offset(enumFacing)).getBlock().getMaterial() != Material.water) continue;
                bl = true;
                break;
            }
            if (bl) {
                Integer n = iBlockState.getValue(LEVEL);
                if (n == 0) {
                    world.setBlockState(blockPos, Blocks.obsidian.getDefaultState());
                    this.triggerMixEffects(world, blockPos);
                    return true;
                }
                if (n <= 4) {
                    world.setBlockState(blockPos, Blocks.cobblestone.getDefaultState());
                    this.triggerMixEffects(world, blockPos);
                    return true;
                }
            }
        }
        return false;
    }

    protected void triggerMixEffects(World world, BlockPos blockPos) {
        double d2 = blockPos.getX();
        double d3 = blockPos.getY();
        double d4 = blockPos.getZ();
        world.playSoundEffect(d2 + 0.5, d3 + 0.5, d4 + 0.5, "random.fizz", 0.5f, 2.6f + (world.rand.nextFloat() - world.rand.nextFloat()) * 0.8f);
        for (int i = 0; i < 8; ++i) {
            world.spawnParticle(EnumParticleTypes.SMOKE_LARGE, d2 + Math.random(), d3 + 1.2, d4 + Math.random(), 0.0, 0.0, 0.0, new int[0]);
        }
    }

    @Override
    public IBlockState getStateFromMeta(int n) {
        return this.getDefaultState().withProperty(LEVEL, n);
    }

    @Override
    public int getMetaFromState(IBlockState iBlockState) {
        return iBlockState.getValue(LEVEL);
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, LEVEL);
    }

    public static BlockDynamicLiquid getFlowingBlock(Material material) {
        if (material == Material.water) {
            return Blocks.flowing_water;
        }
        if (material == Material.lava) {
            return Blocks.flowing_lava;
        }
        throw new IllegalArgumentException("Invalid material");
    }

    public static BlockStaticLiquid getStaticBlock(Material material) {
        if (material == Material.water) {
            return Blocks.water;
        }
        if (material == Material.lava) {
            return Blocks.lava;
        }
        throw new IllegalArgumentException("Invalid material");
    }
}

