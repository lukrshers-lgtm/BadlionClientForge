/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.particle.EntityDiggingFX;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.particle.IParticleFactory;
import net.minecraft.world.World;

public class EntityBlockDustFX
extends EntityDiggingFX {
    protected EntityBlockDustFX(World world, double d2, double d3, double d4, double d5, double d6, double d7, IBlockState iBlockState) {
        super(world, d2, d3, d4, d5, d6, d7, iBlockState);
        this.motionX = d5;
        this.motionY = d6;
        this.motionZ = d7;
    }

    public static class Factory
    implements IParticleFactory {
        @Override
        public EntityFX getEntityFX(int n, World world, double d2, double d3, double d4, double d5, double d6, double d7, int ... nArray) {
            IBlockState iBlockState = Block.getStateById(nArray[0]);
            if (iBlockState.getBlock().getRenderType() == -1) {
                return null;
            }
            return new EntityBlockDustFX(world, d2, d3, d4, d5, d6, d7, iBlockState).func_174845_l();
        }
    }
}

