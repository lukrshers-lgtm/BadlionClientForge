/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import java.util.List;
import java.util.Random;
import net.badlion.client.Wrapper;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.item.Item;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityEndPortal;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockEndPortal
extends BlockContainer {
    protected BlockEndPortal(Material material) {
        super(material);
        this.setLightLevel(1.0f);
    }

    @Override
    public TileEntity createNewTileEntity(World world, int n) {
        return new TileEntityEndPortal();
    }

    @Override
    public void setBlockBoundsBasedOnState(IBlockAccess iBlockAccess, BlockPos blockPos) {
        float f2 = 0.0625f;
        this.setBlockBounds(0.0f, 0.0f, 0.0f, 1.0f, f2, 1.0f);
    }

    @Override
    public boolean shouldSideBeRendered(IBlockAccess iBlockAccess, BlockPos blockPos, EnumFacing enumFacing) {
        return enumFacing == EnumFacing.DOWN ? super.shouldSideBeRendered(iBlockAccess, blockPos, enumFacing) : false;
    }

    @Override
    public void addCollisionBoxesToList(World world, BlockPos blockPos, IBlockState iBlockState, AxisAlignedBB axisAlignedBB, List<AxisAlignedBB> list, Entity entity) {
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    @Override
    public boolean isFullCube() {
        return false;
    }

    @Override
    public int quantityDropped(Random random) {
        return 0;
    }

    @Override
    public void onEntityCollidedWithBlock(World world, BlockPos blockPos, IBlockState iBlockState, Entity entity) {
        if (entity.ridingEntity == null && entity.riddenByEntity == null && !world.isRemote) {
            entity.travelToDimension(1);
        }
    }

    @Override
    public void randomDisplayTick(World world, BlockPos blockPos, IBlockState iBlockState, Random random) {
        if (!Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getDisablePortalTextures().booleanValue()) {
            double d2 = (float)blockPos.getX() + random.nextFloat();
            double d3 = (float)blockPos.getY() + 0.8f;
            double d4 = (float)blockPos.getZ() + random.nextFloat();
            double d5 = 0.0;
            double d6 = 0.0;
            double d7 = 0.0;
            world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, d2, d3, d4, d5, d6, d7, new int[0]);
        }
    }

    @Override
    public Item getItem(World world, BlockPos blockPos) {
        return null;
    }

    @Override
    public MapColor getMapColor(IBlockState iBlockState) {
        return MapColor.blackColor;
    }
}

