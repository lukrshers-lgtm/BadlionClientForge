/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  com.google.common.collect.Collections2
 *  org.jetbrains.annotations.NotNull
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import com.google.common.base.Function;
import com.google.common.collect.Collections2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import net.badlion.a.C02034_Nv;
import net.badlion.a.C02358_UA;
import net.badlion.a.C02363_UF;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02379_UV;
import net.badlion.a.C02438_Vb;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02445_Vi;
import net.badlion.a.C02446_Vj;
import net.badlion.a.C02447_Vk;
import net.badlion.a.C02464_WA;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02491_Wb;
import net.badlion.a.C02515_Wz;
import net.badlion.a.C02539_XW;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02568_Xz;
import net.badlion.a.C02862_aDa;
import net.badlion.a.C03424_aOF;
import net.badlion.a.C03434_aOP;
import net.badlion.a.C03435_aOQ;
import net.badlion.a.C03436_aOR;
import net.badlion.a.C03438_aOT;
import net.badlion.a.C03465_aOu;
import net.badlion.a.C03467_aOw;
import net.badlion.a.C03477_aPF;
import net.badlion.a.C03497_aPZ;
import net.badlion.a.C03526_aQB;
import net.badlion.a.C03552_aQb;
import net.badlion.a.C03563_aQm;
import net.badlion.a.C03572_aQv;
import net.badlion.clientcommon.emotes.emotes.Emote;
import net.minecraft.block.BlockBed;
import net.minecraft.block.BlockDirectional;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EnumPlayerModelParts;
import net.minecraft.entity.projectile.EntityFishHook;
import net.minecraft.init.Items;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ContainerPlayer;
import net.minecraft.inventory.InventoryEnderChest;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.Team;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class C03466_aOv
extends C03465_aOu
implements C02374_UQ {
    private static final Function<PotionEffect, C02568_Xz> cUe = new C03467_aOw();
    private final EntityPlayer cUf;
    private final C02446_Vj cUg;
    private final C02445_Vi cUh;
    private C03497_aPZ cUi;

    public C03466_aOv(EntityPlayer entityPlayer) {
        super(entityPlayer);
        this.cUf = entityPlayer;
        this.cUg = new C03436_aOR(entityPlayer.inventory);
        this.cUh = new C03435_aOQ((ContainerPlayer)entityPlayer.inventoryContainer);
    }

    @Override
    @NotNull
    public C02444_Vh a(C02363_UF c02363_UF) {
        ItemStack itemStack;
        EntityPlayer entityPlayer = this.cUf;
        switch (c02363_UF) {
            case MAINHAND: {
                itemStack = entityPlayer.getHeldItem();
                break;
            }
            case FEET: {
                itemStack = entityPlayer.getCurrentArmor(0);
                break;
            }
            case LEGS: {
                itemStack = entityPlayer.getCurrentArmor(1);
                break;
            }
            case CHEST: {
                itemStack = entityPlayer.getCurrentArmor(2);
                break;
            }
            case HEAD: {
                itemStack = entityPlayer.getCurrentArmor(3);
                break;
            }
            default: {
                return C03424_aOF.cUq;
            }
        }
        return itemStack == null ? C03424_aOF.cUq : new C03434_aOP(itemStack);
    }

    @Override
    @NotNull
    public C02444_Vh YL() {
        ItemStack itemStack = this.cUf.getHeldItem();
        if (itemStack == null) {
            return C03424_aOF.cUq;
        }
        return new C03434_aOP(itemStack);
    }

    @Override
    @NotNull
    public C02444_Vh YM() {
        ItemStack itemStack = this.cUf.getCurrentEquippedItem();
        if (itemStack == null) {
            return C03424_aOF.cUq;
        }
        return new C03434_aOP(itemStack);
    }

    @Override
    public C02446_Vj YN() {
        return this.cUg;
    }

    @Override
    public C02445_Vi YO() {
        return this.cUh;
    }

    @Override
    public int YP() {
        return this.cUf.getItemInUseCount();
    }

    @Override
    public int YQ() {
        return this.cUf.getTotalArmorValue();
    }

    @Override
    public void dP(String string) {
        if (this.cUf instanceof EntityPlayerSP) {
            ((EntityPlayerSP)this.cUf).sendChatMessage(string);
        }
    }

    @Override
    public void f(C02555_Xm c02555_Xm) {
        this.cUf.addChatMessage(((C03572_aQv)c02555_Xm).bJI());
    }

    @Override
    public boolean a(C02447_Vk c02447_Vk) {
        return this.cUf.isPotionActive(c02447_Vk.getID());
    }

    @Override
    public Collection<C02568_Xz> YR() {
        Collection<PotionEffect> collection = this.cUf.getActivePotionEffects();
        if (collection.isEmpty()) {
            return Collections.emptyList();
        }
        return Collections2.transform(collection, cUe);
    }

    @Override
    public C02568_Xz b(C02447_Vk c02447_Vk) {
        return new C03526_aQB(this.cUf.getActivePotionEffect(((C03438_aOT)c02447_Vk).bJk()));
    }

    @Override
    public boolean YS() {
        return this.cUf.isSprinting();
    }

    @Override
    public boolean YT() {
        return this.cUf.capabilities.isFlying;
    }

    @Override
    public boolean YU() {
        return this.cUf.isUsingItem() && this.cUf.getItemInUse().getItem() == Items.bow;
    }

    @Override
    public boolean YV() {
        return this.cUf.capabilities.isCreativeMode;
    }

    @Override
    public boolean YW() {
        return this.cUf.isSpectator();
    }

    @Override
    public boolean b(C02374_UQ c02374_UQ) {
        return this.cUf.isInvisibleToPlayer(((C03466_aOv)c02374_UQ).cUf);
    }

    @Override
    public boolean YX() {
        return this.cUf.riddenByEntity != null;
    }

    @Override
    public boolean YY() {
        return this.cUf.hasCustomName();
    }

    @Override
    public int YZ() {
        return this.cUf.getItemInUseDuration();
    }

    @Override
    public String WR() {
        return this.cUf.getCustomNameTag();
    }

    @Override
    public boolean Za() {
        return this.cUf.getAlwaysRenderNameTagForRender();
    }

    @Override
    public String getName() {
        return this.cUf.getName();
    }

    @Override
    public C02555_Xm Zb() {
        return new C03572_aQv(this.cUf.getDisplayName());
    }

    @Override
    public double b(C02554_Xl c02554_Xl) {
        return this.cUf.getDistanceSq((BlockPos)c02554_Xl.ajm());
    }

    @Override
    public double c(C02374_UQ c02374_UQ) {
        return this.cUf.getDistanceSqToEntity(((C03466_aOv)c02374_UQ).cUf);
    }

    @Override
    public C02515_Wz Zc() {
        C03497_aPZ c03497_aPZ = this.cUi;
        Scoreboard scoreboard = this.cUf.getWorldScoreboard();
        if (c03497_aPZ == null || c03497_aPZ.agl() != scoreboard) {
            this.cUi = c03497_aPZ = new C03497_aPZ(scoreboard);
        }
        return c03497_aPZ;
    }

    @Override
    public C02464_WA Zd() {
        Team team = this.cUf.getTeam();
        if (team == null) {
            return null;
        }
        return new C03552_aQb(team);
    }

    @Override
    public float Ze() {
        return this.cUf.capabilities.getFlySpeed();
    }

    @Override
    public void ce(float f2) {
        if (this.cUf.capabilities != null) {
            this.cUf.capabilities.setFlySpeed(f2);
        }
    }

    @Override
    public float cf(float f2) {
        return this.cUf.getSwingProgress(f2);
    }

    @Override
    public float Zf() {
        return this.cUf.getFoodStats().getSaturationLevel();
    }

    @Override
    public int getDimension() {
        return this.cUf.dimension;
    }

    @Override
    public void setAngles(float f2, float f3) {
        this.cUf.setAngles(f2, f3);
    }

    @Override
    public UUID WM() {
        return this.cUf.getUniqueID();
    }

    @Override
    public void a(Emote emote, Float f2) {
        this.cUf.controller.a(this.cUf, emote, f2);
    }

    @Override
    public void Zg() {
        this.cUf.controller.v(0);
    }

    @Override
    public void cC() {
        this.cUf.controller.cC();
    }

    @Override
    public boolean cB() {
        return this.cUf.controller.cB();
    }

    @Override
    public Vector3dc o(double d2) {
        MovingObjectPosition movingObjectPosition = this.cUf.rayTrace(d2, 0.0f);
        return movingObjectPosition != null && movingObjectPosition.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK ? new Vector3d(movingObjectPosition.hitVec.xCoord, movingObjectPosition.hitVec.yCoord, movingObjectPosition.hitVec.zCoord) : null;
    }

    @Override
    public C02438_Vb Zi() {
        Container container = this.cUf.openContainer;
        if (container == null) {
            return null;
        }
        return container.getBadlionContainer();
    }

    @Override
    public float Xw() {
        return this.cUf.getHealth();
    }

    @Override
    public float YF() {
        return this.cUf.getMaxHealth();
    }

    @Override
    public float Zj() {
        return this.cUf.capabilities.getWalkSpeed();
    }

    @Override
    public C02367_UJ Zk() {
        EntityFishHook entityFishHook = this.cUf.fishEntity;
        return entityFishHook == null ? null : entityFishHook.getBadlionEntity();
    }

    public EntityPlayer bJg() {
        return this.cUf;
    }

    @Override
    public boolean Xx() {
        return this.cUf.isPlayerSleeping();
    }

    @Override
    public int Zl() {
        return this.cUf.chunkCoordX;
    }

    @Override
    public int Zm() {
        return this.cUf.chunkCoordZ;
    }

    @Override
    public float Zn() {
        return this.cUf.getAbsorptionAmount();
    }

    @Override
    public String Zo() {
        if (this.cUf instanceof EntityPlayerSP) {
            return ((EntityPlayerSP)this.cUf).getClientBrand();
        }
        return null;
    }

    @Override
    public void Zp() {
        if (this.cUf instanceof EntityPlayerSP) {
            ((EntityPlayerSP)this.cUf).closeScreen();
        }
    }

    @Override
    public float YI() {
        return this.cUf.renderOffsetX;
    }

    @Override
    public float YJ() {
        return this.cUf.renderOffsetY;
    }

    @Override
    public float YK() {
        return this.cUf.renderOffsetZ;
    }

    @Override
    public boolean a(C02379_UV c02379_UV) {
        return this.cUf.isWearing(EnumPlayerModelParts.values()[c02379_UV.ordinal()]);
    }

    @Override
    @NotNull
    public Vector3d Zq() {
        Vec3 vec3 = this.cUf.getPositionEyes(Minecraft.getMinecraft().getTimer().renderPartialTicks);
        return new Vector3d(vec3.xCoord, vec3.yCoord - (double)this.cUf.getEyeHeight(), vec3.zCoord);
    }

    @Override
    public C02034_Nv Zr() {
        return this.cUf.nameTagHolder.aBu;
    }

    @Override
    public C02034_Nv Zs() {
        return this.cUf.nameTagHolder.aBv;
    }

    @Override
    public float Zt() {
        if (this.cUf instanceof AbstractClientPlayer) {
            return ((AbstractClientPlayer)this.cUf).getFovModifier();
        }
        return 0.0f;
    }

    @Override
    public float Zu() {
        return this.cUf.getEyeHeight();
    }

    @Override
    public boolean dA(boolean bl) {
        Render render = Minecraft.getMinecraft().getRenderManager().getEntityRenderObject(this.cUf);
        if (render instanceof RenderPlayer && this.cUf instanceof AbstractClientPlayer) {
            return ((RenderPlayer)render).canRenderName((AbstractClientPlayer)this.cUf, bl);
        }
        return false;
    }

    @Override
    public C02862_aDa WB() {
        if (this.cUf instanceof AbstractClientPlayer) {
            AbstractClientPlayer abstractClientPlayer = (AbstractClientPlayer)this.cUf;
            C02862_aDa c02862_aDa = abstractClientPlayer.cosmeticRenderData;
            if (c02862_aDa == null) {
                abstractClientPlayer.cosmeticRenderData = c02862_aDa = new C02862_aDa(abstractClientPlayer.getBadlionEntity());
            }
            return c02862_aDa;
        }
        return null;
    }

    @Override
    public C02539_XW Zv() {
        NetworkPlayerInfo networkPlayerInfo;
        if (this.cUf instanceof AbstractClientPlayer && (networkPlayerInfo = ((AbstractClientPlayer)this.cUf).getPlayerInfo()) != null) {
            return C02539_XW.fromMinecraftEnum(networkPlayerInfo.getGameType());
        }
        return C02539_XW.SURVIVAL;
    }

    @Override
    public List<C02444_Vh> Zw() {
        InventoryEnderChest inventoryEnderChest = this.cUf.getInventoryEnderChest();
        ArrayList<C02444_Vh> arrayList = new ArrayList<C02444_Vh>(inventoryEnderChest.getSizeInventory());
        for (int i = 0; i < inventoryEnderChest.getSizeInventory(); ++i) {
            arrayList.add(inventoryEnderChest.getStackInSlot(i).getBadlionItemStack());
        }
        return arrayList;
    }

    @Override
    public C02474_WK WA() {
        if (this.cUf instanceof AbstractClientPlayer) {
            return new C03563_aQm(((AbstractClientPlayer)this.cUf).getLocationSkin());
        }
        return null;
    }

    @Override
    public String Zx() {
        if (this.cUf instanceof AbstractClientPlayer) {
            return ((AbstractClientPlayer)this.cUf).getSkinType();
        }
        return "default";
    }

    @Override
    public C02491_Wb Wz() {
        Render render = Minecraft.getMinecraft().getRenderManager().getEntityRenderObject(this.cUf);
        if (render instanceof RenderPlayer) {
            return new C03477_aPF(((RenderPlayer)render).getMainModel());
        }
        return null;
    }

    @Override
    public int Zy() {
        return this.cUf.experienceLevel;
    }

    @Override
    public float Zz() {
        return 0.0f;
    }

    @Override
    public C02358_UA Yz() {
        if (this.cUf.playerLocation != null) {
            IBlockState iBlockState = this.cUf.worldObj.getBlockState(this.cUf.playerLocation);
            if (!(iBlockState.getBlock() instanceof BlockBed)) {
                return C02358_UA.SOUTH;
            }
            EnumFacing enumFacing = iBlockState.getValue(BlockDirectional.FACING);
            switch (enumFacing) {
                case SOUTH: {
                    return C02358_UA.SOUTH;
                }
                case NORTH: {
                    return C02358_UA.NORTH;
                }
                case WEST: {
                    return C02358_UA.WEST;
                }
                case EAST: {
                    return C02358_UA.EAST;
                }
            }
        }
        return super.Yz();
    }

    @Override
    public /* synthetic */ Object Zh() {
        return this.bJg();
    }
}

