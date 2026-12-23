/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.cache.LoadingCache
 */
package net.minecraft.block;

import com.google.common.cache.LoadingCache;
import java.util.Random;
import net.badlion.client.Wrapper;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBreakable;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.BlockWorldState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.state.pattern.BlockPattern;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemMonsterPlacer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockPortal
extends BlockBreakable {
    public static final PropertyEnum<EnumFacing.Axis> AXIS = PropertyEnum.create((String)"axis", EnumFacing.Axis.class, (Enum[])new EnumFacing.Axis[]{EnumFacing.Axis.X, EnumFacing.Axis.Z});

    public BlockPortal() {
        super(Material.portal, false);
        this.setDefaultState(this.blockState.getBaseState().withProperty(AXIS, EnumFacing.Axis.X));
        this.setTickRandomly(true);
    }

    @Override
    public void updateTick(World world, BlockPos blockPos, IBlockState iBlockState, Random random) {
        super.updateTick(world, blockPos, iBlockState, random);
        if (world.provider.isSurfaceWorld() && world.getGameRules().getBoolean("doMobSpawning") && random.nextInt(2000) < world.getDifficulty().getDifficultyId()) {
            Entity entity;
            int n = blockPos.getY();
            BlockPos blockPos2 = blockPos;
            while (!World.doesBlockHaveSolidTopSurface(world, blockPos2) && blockPos2.getY() > 0) {
                blockPos2 = blockPos2.down();
            }
            if (n > 0 && !world.getBlockState(blockPos2.up()).getBlock().isNormalCube() && (entity = ItemMonsterPlacer.spawnCreature(world, 57, (double)blockPos2.getX() + 0.5, (double)blockPos2.getY() + 1.1, (double)blockPos2.getZ() + 0.5)) != null) {
                entity.timeUntilPortal = entity.getPortalCooldown();
            }
        }
    }

    @Override
    public AxisAlignedBB getCollisionBoundingBox(World world, BlockPos blockPos, IBlockState iBlockState) {
        return null;
    }

    @Override
    public void setBlockBoundsBasedOnState(IBlockAccess iBlockAccess, BlockPos blockPos) {
        EnumFacing.Axis axis = iBlockAccess.getBlockState(blockPos).getValue(AXIS);
        float f2 = 0.125f;
        float f3 = 0.125f;
        if (axis == EnumFacing.Axis.X) {
            f2 = 0.5f;
        }
        if (axis == EnumFacing.Axis.Z) {
            f3 = 0.5f;
        }
        this.setBlockBounds(0.5f - f2, 0.0f, 0.5f - f3, 0.5f + f2, 1.0f, 0.5f + f3);
    }

    public static int getMetaForAxis(EnumFacing.Axis axis) {
        return axis == EnumFacing.Axis.X ? 1 : (axis == EnumFacing.Axis.Z ? 2 : 0);
    }

    @Override
    public boolean isFullCube() {
        return false;
    }

    public boolean func_176548_d(World world, BlockPos blockPos) {
        Size size = new Size(world, blockPos, EnumFacing.Axis.X);
        if (size.func_150860_b() && size.field_150864_e == 0) {
            size.func_150859_c();
            return true;
        }
        Size size2 = new Size(world, blockPos, EnumFacing.Axis.Z);
        if (size2.func_150860_b() && size2.field_150864_e == 0) {
            size2.func_150859_c();
            return true;
        }
        return false;
    }

    @Override
    public void onNeighborBlockChange(World world, BlockPos blockPos, IBlockState iBlockState, Block block) {
        Size size;
        EnumFacing.Axis axis = iBlockState.getValue(AXIS);
        if (axis == EnumFacing.Axis.X) {
            Size size2 = new Size(world, blockPos, EnumFacing.Axis.X);
            if (!size2.func_150860_b() || size2.field_150864_e < size2.field_150868_h * size2.field_150862_g) {
                world.setBlockState(blockPos, Blocks.air.getDefaultState());
            }
        } else if (!(axis != EnumFacing.Axis.Z || (size = new Size(world, blockPos, EnumFacing.Axis.Z)).func_150860_b() && size.field_150864_e >= size.field_150868_h * size.field_150862_g)) {
            world.setBlockState(blockPos, Blocks.air.getDefaultState());
        }
    }

    @Override
    public boolean shouldSideBeRendered(IBlockAccess iBlockAccess, BlockPos blockPos, EnumFacing enumFacing) {
        boolean bl;
        EnumFacing.Axis axis = null;
        IBlockState iBlockState = iBlockAccess.getBlockState(blockPos);
        if (iBlockAccess.getBlockState(blockPos).getBlock() == this) {
            axis = iBlockState.getValue(AXIS);
            if (axis == null) {
                return false;
            }
            if (axis == EnumFacing.Axis.Z && enumFacing != EnumFacing.EAST && enumFacing != EnumFacing.WEST) {
                return false;
            }
            if (axis == EnumFacing.Axis.X && enumFacing != EnumFacing.SOUTH && enumFacing != EnumFacing.NORTH) {
                return false;
            }
        }
        boolean bl2 = iBlockAccess.getBlockState(blockPos.west()).getBlock() == this && iBlockAccess.getBlockState(blockPos.west(2)).getBlock() != this;
        boolean bl3 = iBlockAccess.getBlockState(blockPos.east()).getBlock() == this && iBlockAccess.getBlockState(blockPos.east(2)).getBlock() != this;
        boolean bl4 = iBlockAccess.getBlockState(blockPos.north()).getBlock() == this && iBlockAccess.getBlockState(blockPos.north(2)).getBlock() != this;
        boolean bl5 = iBlockAccess.getBlockState(blockPos.south()).getBlock() == this && iBlockAccess.getBlockState(blockPos.south(2)).getBlock() != this;
        boolean bl6 = bl2 || bl3 || axis == EnumFacing.Axis.X;
        boolean bl7 = bl = bl4 || bl5 || axis == EnumFacing.Axis.Z;
        return bl6 && enumFacing == EnumFacing.WEST ? true : (bl6 && enumFacing == EnumFacing.EAST ? true : (bl && enumFacing == EnumFacing.NORTH ? true : bl && enumFacing == EnumFacing.SOUTH));
    }

    @Override
    public int quantityDropped(Random random) {
        return 0;
    }

    @Override
    public EnumWorldBlockLayer getBlockLayer() {
        return EnumWorldBlockLayer.TRANSLUCENT;
    }

    @Override
    public void onEntityCollidedWithBlock(World world, BlockPos blockPos, IBlockState iBlockState, Entity entity) {
        if (entity.ridingEntity == null && entity.riddenByEntity == null) {
            entity.setPortal(blockPos);
        }
    }

    @Override
    public void randomDisplayTick(World world, BlockPos blockPos, IBlockState iBlockState, Random random) {
        if (random.nextInt(100) == 0) {
            world.playSound((double)blockPos.getX() + 0.5, (double)blockPos.getY() + 0.5, (double)blockPos.getZ() + 0.5, "portal.portal", 0.5f, random.nextFloat() * 0.4f + 0.8f, false);
        }
        if (!Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getDisablePortalTextures().booleanValue()) {
            for (int i = 0; i < 4; ++i) {
                double d2 = (float)blockPos.getX() + random.nextFloat();
                double d3 = (float)blockPos.getY() + random.nextFloat();
                double d4 = (float)blockPos.getZ() + random.nextFloat();
                double d5 = ((double)random.nextFloat() - 0.5) * 0.5;
                double d6 = ((double)random.nextFloat() - 0.5) * 0.5;
                double d7 = ((double)random.nextFloat() - 0.5) * 0.5;
                int n = random.nextInt(2) * 2 - 1;
                if (world.getBlockState(blockPos.west()).getBlock() != this && world.getBlockState(blockPos.east()).getBlock() != this) {
                    d2 = (double)blockPos.getX() + 0.5 + 0.25 * (double)n;
                    d5 = random.nextFloat() * 2.0f * (float)n;
                } else {
                    d4 = (double)blockPos.getZ() + 0.5 + 0.25 * (double)n;
                    d7 = random.nextFloat() * 2.0f * (float)n;
                }
                world.spawnParticle(EnumParticleTypes.PORTAL, d2, d3, d4, d5, d6, d7, new int[0]);
            }
        }
    }

    @Override
    public Item getItem(World world, BlockPos blockPos) {
        return null;
    }

    @Override
    public IBlockState getStateFromMeta(int n) {
        return this.getDefaultState().withProperty(AXIS, (n & 3) == 2 ? EnumFacing.Axis.Z : EnumFacing.Axis.X);
    }

    @Override
    public int getMetaFromState(IBlockState iBlockState) {
        return BlockPortal.getMetaForAxis(iBlockState.getValue(AXIS));
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, AXIS);
    }

    /*
     * WARNING - void declaration
     */
    public BlockPattern.PatternHelper func_181089_f(World world, BlockPos blockPos) {
        void var9_11;
        EnumFacing.Axis axis = EnumFacing.Axis.Z;
        Size size = new Size(world, blockPos, EnumFacing.Axis.X);
        LoadingCache<BlockPos, BlockWorldState> loadingCache = BlockPattern.func_181627_a(world, true);
        if (!size.func_150860_b()) {
            axis = EnumFacing.Axis.X;
            size = new Size(world, blockPos, EnumFacing.Axis.Z);
        }
        if (!size.func_150860_b()) {
            return new BlockPattern.PatternHelper(blockPos, EnumFacing.NORTH, EnumFacing.UP, loadingCache, 1, 1, 1);
        }
        int[] nArray = new int[EnumFacing.AxisDirection.values().length];
        EnumFacing enumFacing = size.field_150866_c.rotateYCCW();
        BlockPos blockPos2 = size.field_150861_f.up(size.func_181100_a() - 1);
        for (EnumFacing.AxisDirection axisDirection : EnumFacing.AxisDirection.values()) {
            Object object = new BlockPattern.PatternHelper(enumFacing.getAxisDirection() == axisDirection ? blockPos2 : blockPos2.offset(size.field_150866_c, size.func_181101_b() - 1), EnumFacing.getFacingFromAxis(axisDirection, axis), EnumFacing.UP, loadingCache, size.func_181101_b(), size.func_181100_a(), 1);
            for (int i = 0; i < size.func_181101_b(); ++i) {
                for (int j = 0; j < size.func_181100_a(); ++j) {
                    BlockWorldState blockWorldState = ((BlockPattern.PatternHelper)object).translateOffset(i, j, 1);
                    if (blockWorldState.getBlockState() == null || blockWorldState.getBlockState().getBlock().getMaterial() == Material.air) continue;
                    int n = axisDirection.ordinal();
                    nArray[n] = nArray[n] + 1;
                }
            }
        }
        EnumFacing.AxisDirection axisDirection = EnumFacing.AxisDirection.POSITIVE;
        for (Object object : EnumFacing.AxisDirection.values()) {
            if (nArray[object.ordinal()] >= nArray[var9_11.ordinal()]) continue;
            EnumFacing.AxisDirection axisDirection2 = object;
        }
        return new BlockPattern.PatternHelper(enumFacing.getAxisDirection() == var9_11 ? blockPos2 : blockPos2.offset(size.field_150866_c, size.func_181101_b() - 1), EnumFacing.getFacingFromAxis((EnumFacing.AxisDirection)var9_11, axis), EnumFacing.UP, loadingCache, size.func_181101_b(), size.func_181100_a(), 1);
    }

    public static class Size {
        private final World world;
        private final EnumFacing.Axis axis;
        private final EnumFacing field_150866_c;
        private final EnumFacing field_150863_d;
        private int field_150864_e = 0;
        private BlockPos field_150861_f;
        private int field_150862_g;
        private int field_150868_h;

        public Size(World world, BlockPos blockPos, EnumFacing.Axis axis) {
            this.world = world;
            this.axis = axis;
            if (axis == EnumFacing.Axis.X) {
                this.field_150863_d = EnumFacing.EAST;
                this.field_150866_c = EnumFacing.WEST;
            } else {
                this.field_150863_d = EnumFacing.NORTH;
                this.field_150866_c = EnumFacing.SOUTH;
            }
            BlockPos blockPos2 = blockPos;
            while (blockPos.getY() > blockPos2.getY() - 21 && blockPos.getY() > 0 && this.func_150857_a(world.getBlockState(blockPos.down()).getBlock())) {
                blockPos = blockPos.down();
            }
            int n = this.func_180120_a(blockPos, this.field_150863_d) - 1;
            if (n >= 0) {
                this.field_150861_f = blockPos.offset(this.field_150863_d, n);
                this.field_150868_h = this.func_180120_a(this.field_150861_f, this.field_150866_c);
                if (this.field_150868_h < 2 || this.field_150868_h > 21) {
                    this.field_150861_f = null;
                    this.field_150868_h = 0;
                }
            }
            if (this.field_150861_f != null) {
                this.field_150862_g = this.func_150858_a();
            }
        }

        protected int func_180120_a(BlockPos blockPos, EnumFacing enumFacing) {
            Object object;
            int n;
            for (n = 0; n < 22 && this.func_150857_a(this.world.getBlockState((BlockPos)(object = blockPos.offset(enumFacing, n))).getBlock()) && this.world.getBlockState(((BlockPos)object).down()).getBlock() == Blocks.obsidian; ++n) {
            }
            object = this.world.getBlockState(blockPos.offset(enumFacing, n)).getBlock();
            return object == Blocks.obsidian ? n : 0;
        }

        public int func_181100_a() {
            return this.field_150862_g;
        }

        public int func_181101_b() {
            return this.field_150868_h;
        }

        protected int func_150858_a() {
            int n;
            this.field_150862_g = 0;
            block0: while (this.field_150862_g < 21) {
                for (n = 0; n < this.field_150868_h; ++n) {
                    BlockPos blockPos = this.field_150861_f.offset(this.field_150866_c, n).up(this.field_150862_g);
                    Block block = this.world.getBlockState(blockPos).getBlock();
                    if (!this.func_150857_a(block)) break block0;
                    if (block == Blocks.portal) {
                        ++this.field_150864_e;
                    }
                    if (n == 0 ? (block = this.world.getBlockState(blockPos.offset(this.field_150863_d)).getBlock()) != Blocks.obsidian : n == this.field_150868_h - 1 && (block = this.world.getBlockState(blockPos.offset(this.field_150866_c)).getBlock()) != Blocks.obsidian) break block0;
                }
                ++this.field_150862_g;
            }
            for (n = 0; n < this.field_150868_h; ++n) {
                if (this.world.getBlockState(this.field_150861_f.offset(this.field_150866_c, n).up(this.field_150862_g)).getBlock() == Blocks.obsidian) continue;
                this.field_150862_g = 0;
                break;
            }
            if (this.field_150862_g <= 21 && this.field_150862_g >= 3) {
                return this.field_150862_g;
            }
            this.field_150861_f = null;
            this.field_150868_h = 0;
            this.field_150862_g = 0;
            return 0;
        }

        protected boolean func_150857_a(Block block) {
            return block.blockMaterial == Material.air || block == Blocks.fire || block == Blocks.portal;
        }

        public boolean func_150860_b() {
            return this.field_150861_f != null && this.field_150868_h >= 2 && this.field_150868_h <= 21 && this.field_150862_g >= 3 && this.field_150862_g <= 21;
        }

        public void func_150859_c() {
            for (int i = 0; i < this.field_150868_h; ++i) {
                BlockPos blockPos = this.field_150861_f.offset(this.field_150866_c, i);
                for (int j = 0; j < this.field_150862_g; ++j) {
                    this.world.setBlockState(blockPos.up(j), Blocks.portal.getDefaultState().withProperty(AXIS, this.axis), 2);
                }
            }
        }
    }
}

