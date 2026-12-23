/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 */
package net.badlion.a;

import java.util.UUID;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02524_XH;
import net.badlion.a.C03959_agb;
import net.badlion.a.C04006_ahV;
import net.badlion.a.C04009_ahY;
import net.badlion.a.C04010_ahZ;
import net.badlion.a.C04064_aia;
import net.badlion.a.C05125_db;
import net.badlion.a.C05893_sA;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatFileWriter;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraft.world.WorldSettings;
import org.joml.Vector3d;

public class C03524_aQ
extends EntityPlayerSP
implements C04009_ahY {
    public C03524_aQ(Minecraft minecraft, World world, NetHandlerPlayClient netHandlerPlayClient, StatFileWriter statFileWriter) {
        super(minecraft, world, netHandlerPlayClient, statFileWriter);
        this.capabilities.allowFlying = true;
        this.capabilities.isFlying = true;
        C05125_db.getInstance().fC().wr().a(this);
        C05125_db.getInstance().fI().k(C05893_sA.class);
        C05125_db.getInstance().getWrapper().getActiveModProfile().getReplay().azr();
    }

    @Override
    public boolean dK() {
        Entity entity = Minecraft.getMinecraft().getRenderViewEntity();
        return entity != null && !entity.equals(this);
    }

    @Override
    public void m(double d2, double d3, double d4) {
        this.n(this.posX + d2, this.posY + d3, this.posZ + d4);
    }

    @Override
    public void n(double d2, double d3, double d4) {
        this.prevPosX = this.posX = d2;
        this.lastTickPosX = this.posX;
        this.prevPosY = this.posY = d3;
        this.lastTickPosY = this.posY;
        this.prevPosZ = this.posZ = d4;
        this.lastTickPosZ = this.posZ;
        float f2 = this.width / 2.0f;
        float f3 = this.height;
        this.setEntityBoundingBox(new AxisAlignedBB(d2 - (double)f2, d3, d4 - (double)f2, d2 + (double)f2, d3 + (double)f3, d4 + (double)f2));
    }

    @Override
    public void d(float f2, float f3) {
        this.prevRotationPitch = this.rotationPitch = C02524_XH.cz(f2);
        this.prevRotationYaw = this.rotationYaw = f3;
    }

    @Override
    public void onUpdate() {
        Entity entity;
        C04006_ahV c04006_ahV = C05125_db.getInstance().fC().wr().aBP();
        C03959_agb c03959_agb = C05125_db.getInstance().fC().ayu();
        if (c03959_agb.ayZ() != null || c03959_agb.ayY() != null) {
            this.a(c03959_agb);
        }
        if (c04006_ahV instanceof C04010_ahZ && (entity = Minecraft.getMinecraft().getRenderViewEntity()) instanceof EntityPlayer) {
            this.inventory.currentItem = 0;
            this.inventory.mainInventory[0] = ((EntityPlayer)entity).getCurrentEquippedItem();
        }
        if (c04006_ahV instanceof C04064_aia) {
            super.onUpdate();
            this.capabilities.isFlying = true;
        }
    }

    @Override
    public void forceUpdate() {
        ++this.ticksExisted;
        this.onUpdate();
    }

    @Override
    public void a(C03959_agb c03959_agb) {
        if (c03959_agb.ayY() != null && C05125_db.minecraft.kA() != null) {
            for (C02374_UQ c02374_UQ : C05125_db.minecraft.kA().anh()) {
                if (!c02374_UQ.WM().equals(c03959_agb.ayY().WM())) continue;
                C05125_db.minecraft.d(c02374_UQ);
                C05125_db.getInstance().fC().wr().q(c02374_UQ);
                break;
            }
        } else if (c03959_agb.ayZ() != null) {
            this.n(c03959_agb.ayZ().x, c03959_agb.ayZ().y, c03959_agb.ayZ().z);
            this.d(c03959_agb.azb(), c03959_agb.azc());
        }
        c03959_agb.aza();
    }

    @Override
    public void dL() {
        this.prevRenderArmYaw = this.renderArmYaw;
        this.prevRenderArmPitch = this.renderArmPitch;
        this.renderArmPitch += (this.rotationPitch - this.renderArmPitch) * 0.5f;
        this.renderArmYaw += (this.rotationYaw - this.renderArmYaw) * 0.5f;
    }

    @Override
    public Vector3d dM() {
        return new Vector3d(this.posX, this.posY, this.posZ);
    }

    @Override
    public float getPitch() {
        return this.prevRotationPitch;
    }

    @Override
    public float getYaw() {
        return this.prevRotationYaw;
    }

    @Override
    public Vector3d dN() {
        return new Vector3d(this.lastTickPosX, this.lastTickPosY, this.lastTickPosZ);
    }

    @Override
    public void dO() {
        MovingObjectPosition movingObjectPosition = Minecraft.getMinecraft().objectMouseOver;
        if (movingObjectPosition != null && movingObjectPosition.typeOfHit == MovingObjectPosition.MovingObjectType.ENTITY && movingObjectPosition.entityHit != null && (movingObjectPosition.entityHit instanceof EntityPlayer || movingObjectPosition.entityHit instanceof EntityLiving)) {
            C05125_db.getInstance().fC().wr().q(movingObjectPosition.entityHit.getBadlionEntity());
        }
    }

    @Override
    public boolean dP() {
        Entity entity = Minecraft.getMinecraft().getRenderViewEntity();
        return entity != null && !entity.equals(this) && entity instanceof EntityPlayer;
    }

    @Override
    public C02367_UJ F(int n) {
        Entity entity = this.worldObj.getEntityByID(n);
        return entity == null ? null : entity.getBadlionEntity();
    }

    @Override
    public boolean canBeCollidedWith() {
        return false;
    }

    @Override
    public boolean canBePushed() {
        return false;
    }

    @Override
    public boolean canPlayerEdit(BlockPos blockPos, EnumFacing enumFacing, ItemStack itemStack) {
        return false;
    }

    @Override
    public void createRunningParticles() {
    }

    @Override
    public boolean isSpectator() {
        if (this.dK()) {
            UUID uUID = C05125_db.minecraft.Vk().WM();
            NetworkPlayerInfo networkPlayerInfo = Minecraft.getMinecraft().getNetHandler().getPlayerInfo(uUID);
            return networkPlayerInfo != null && networkPlayerInfo.getGameType() == WorldSettings.GameType.SPECTATOR;
        }
        return false;
    }

    @Override
    public boolean isInvisible() {
        if (this.dK()) {
            return Minecraft.getMinecraft().getRenderViewEntity().isInvisible();
        }
        return true;
    }

    @Override
    public boolean isEntityInsideOpaqueBlock() {
        if (this.dK()) {
            return Minecraft.getMinecraft().getRenderViewEntity().isEntityInsideOpaqueBlock();
        }
        return false;
    }

    @Override
    public boolean isInsideOfMaterial(Material material) {
        if (this.dK()) {
            return Minecraft.getMinecraft().getRenderViewEntity().isInsideOfMaterial(material);
        }
        return false;
    }

    @Override
    public boolean isBurning() {
        if (this.dK()) {
            return Minecraft.getMinecraft().getRenderViewEntity().isBurning();
        }
        return false;
    }

    @Override
    public boolean isInLava() {
        if (this.dK()) {
            return Minecraft.getMinecraft().getRenderViewEntity().isInLava();
        }
        return false;
    }

    @Override
    public boolean isInWater() {
        if (this.dK()) {
            return Minecraft.getMinecraft().getRenderViewEntity().isInWater();
        }
        return false;
    }

    @Override
    public ResourceLocation getLocationSkin() {
        Entity entity = Minecraft.getMinecraft().getRenderViewEntity();
        if (entity != null && !entity.equals(this) && entity instanceof AbstractClientPlayer) {
            return ((AbstractClientPlayer)entity).getLocationSkin();
        }
        return super.getLocationSkin();
    }

    @Override
    public String getSkinType() {
        Entity entity = this.mc.getRenderViewEntity();
        if (entity != null && !entity.equals(this) && entity instanceof AbstractClientPlayer) {
            return ((AbstractClientPlayer)entity).getSkinType();
        }
        return super.getSkinType();
    }

    @Override
    public float getSwingProgress(float f2) {
        Entity entity = Minecraft.getMinecraft().getRenderViewEntity();
        if (entity != null && !entity.equals(this) && entity instanceof EntityPlayer) {
            return ((EntityPlayer)entity).getSwingProgress(f2);
        }
        return 0.0f;
    }
}

