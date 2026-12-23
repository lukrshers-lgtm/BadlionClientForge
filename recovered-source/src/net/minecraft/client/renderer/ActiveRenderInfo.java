/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.util.glu.GLU
 */
package net.minecraft.client.renderer;

import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06920_aF;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;
import org.lwjgl.util.glu.GLU;

public class ActiveRenderInfo {
    private static final IntBuffer VIEWPORT = GLAllocation.createDirectIntBuffer(16);
    private static final FloatBuffer MODELVIEW = GLAllocation.createDirectFloatBuffer(16);
    private static final FloatBuffer PROJECTION = GLAllocation.createDirectFloatBuffer(16);
    private static final FloatBuffer OBJECTCOORDS = GLAllocation.createDirectFloatBuffer(3);
    private static final Vec3 position = new Vec3(0.0, 0.0, 0.0);
    private static final Vec3 projectVec = new Vec3(0.0, 0.0, 0.0);
    private static float rotationX;
    private static float rotationXZ;
    private static float rotationZ;
    private static float rotationYZ;
    private static float rotationXY;

    public static void updateRenderInfo(EntityPlayer entityPlayer, boolean bl) {
        float f2 = (C06920_aF.cFY[0] + C06920_aF.cFY[2]) / 2;
        float f3 = (C06920_aF.cFY[1] + C06920_aF.cFY[3]) / 2;
        VIEWPORT.put(C06920_aF.cFY);
        VIEWPORT.rewind();
        GLU.gluUnProject((float)f2, (float)f3, (float)0.0f, (FloatBuffer)C06920_aF.getMatrixBuffer(5888), (FloatBuffer)C06920_aF.getMatrixBuffer(5889), (IntBuffer)VIEWPORT, (FloatBuffer)OBJECTCOORDS);
        ActiveRenderInfo.position.xCoord = OBJECTCOORDS.get(0);
        ActiveRenderInfo.position.yCoord = OBJECTCOORDS.get(1);
        ActiveRenderInfo.position.zCoord = OBJECTCOORDS.get(2);
        int n = bl ? 1 : 0;
        float f4 = C05125_db.minecraft.getRenderManager().getPlayerViewX();
        float f5 = C05125_db.minecraft.getRenderManager().getPlayerViewY();
        rotationX = MathHelper.cos(f5 * (float)Math.PI / 180.0f) * (float)(1 - n * 2);
        rotationZ = MathHelper.sin(f5 * (float)Math.PI / 180.0f) * (float)(1 - n * 2);
        rotationYZ = -rotationZ * MathHelper.sin(f4 * (float)Math.PI / 180.0f) * (float)(1 - n * 2);
        rotationXY = rotationX * MathHelper.sin(f4 * (float)Math.PI / 180.0f) * (float)(1 - n * 2);
        rotationXZ = MathHelper.cos(f4 * (float)Math.PI / 180.0f);
    }

    public static Vec3 projectViewFromEntity(Entity entity, double d2) {
        double d3 = entity.prevPosX + (entity.posX - entity.prevPosX) * d2;
        double d4 = entity.prevPosY + (entity.posY - entity.prevPosY) * d2;
        double d5 = entity.prevPosZ + (entity.posZ - entity.prevPosZ) * d2;
        double d6 = d3 + ActiveRenderInfo.position.xCoord;
        double d7 = d4 + ActiveRenderInfo.position.yCoord;
        double d8 = d5 + ActiveRenderInfo.position.zCoord;
        return projectVec.set(d6, d7, d8);
    }

    public static Block getBlockAtEntityViewpoint(World world, Entity entity, float f2) {
        int n;
        int n2;
        Vec3 vec3 = ActiveRenderInfo.projectViewFromEntity(entity, f2);
        int n3 = MathHelper.floor_double(vec3.xCoord);
        IBlockState iBlockState = world.getBlockState(n3, n2 = MathHelper.floor_double(vec3.yCoord), n = MathHelper.floor_double(vec3.zCoord));
        Block block = iBlockState.getBlock();
        if (block.getMaterial().isLiquid()) {
            float f3;
            float f4 = 0.0f;
            if (iBlockState.getBlock() instanceof BlockLiquid) {
                f4 = BlockLiquid.getLiquidHeightPercent(iBlockState.getValue(BlockLiquid.LEVEL)) - 0.11111111f;
            }
            if (vec3.yCoord >= (double)(f3 = (float)(n2 + 1) - f4)) {
                block = world.getBlockState(n3, n2 + 1, n).getBlock();
            }
        }
        return block;
    }

    public static Vec3 getPosition() {
        return position;
    }

    public static float getRotationX() {
        if (Minecraft.getMinecraft().gameSettings.thirdPersonView == 2) {
            return -rotationX;
        }
        return rotationX;
    }

    public static float getRotationXZ() {
        return rotationXZ;
    }

    public static float getRotationZ() {
        if (Minecraft.getMinecraft().gameSettings.thirdPersonView == 2) {
            return -rotationZ;
        }
        return rotationZ;
    }

    public static float getRotationYZ() {
        return rotationYZ;
    }

    public static float getRotationXY() {
        return rotationXY;
    }
}

