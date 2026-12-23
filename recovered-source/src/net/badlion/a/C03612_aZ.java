/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C03466_aOv;
import net.badlion.a.C03532_aQH;
import net.badlion.a.C03611_aY;
import net.badlion.a.C04785_awF;
import net.badlion.a.C04789_awJ;
import net.badlion.a.C04796_awQ;
import net.badlion.a.C05016_bY;
import net.badlion.a.C05017_bZ;
import net.badlion.a.C05019_bb;
import net.badlion.a.C05022_be;
import net.badlion.a.C05027_bj;
import net.badlion.a.C05028_bk;
import net.badlion.a.C05075_ce;
import net.badlion.a.C05125_db;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemBucket;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;
import org.apache.logging.log4j.LogManager;

public class C03612_aZ
implements C04789_awJ {
    public static final C03612_aZ fq = new C03612_aZ();
    private final Minecraft minecraft = Minecraft.getMinecraft();
    private boolean fr = false;
    private C05075_ce fs = null;
    private byte[][][] ft = null;
    private Map<BlockPos, Integer> fu = new HashMap<BlockPos, Integer>();

    @Override
    public boolean dU() {
        this.fr = !this.fr && this.fs != null;
        return this.fr;
    }

    @Override
    public boolean dV() {
        return this.fr;
    }

    @Override
    public void a(C04796_awQ c04796_awQ) {
        this.fr = false;
        this.fs = (C05075_ce)c04796_awQ;
        this.refresh();
    }

    @Override
    public boolean a(C02599_Yd c02599_Yd, C02374_UQ c02374_UQ) {
        World world = ((C03532_aQH)c02599_Yd).bJO();
        EntityPlayer entityPlayer = ((C03466_aOv)c02374_UQ).bJg();
        if (world instanceof WorldClient && entityPlayer instanceof EntityPlayerSP) {
            return this.a((WorldClient)world, (EntityPlayerSP)entityPlayer);
        }
        return false;
    }

    @Override
    public void refresh() {
        this.ft = this.fs != null ? new byte[this.fs.eh().getWidth()][this.fs.getHeight()][this.fs.eh().getLength()] : (byte[][][])null;
        this.fu.clear();
    }

    private boolean a(WorldClient worldClient, EntityPlayerSP entityPlayerSP) {
        C04785_awF c04785_awF = C05125_db.getInstance().getWrapper().getActiveModProfile().getSchematica();
        double d2 = C04785_awF.ckW.x - (double)this.fs.em().getX();
        double d3 = C04785_awF.ckW.y - (double)this.fs.em().getY();
        double d4 = C04785_awF.ckW.z - (double)this.fs.em().getZ();
        int n = (int)Math.floor(d2);
        int n2 = (int)Math.floor(d3);
        int n3 = (int)Math.floor(d4);
        int n4 = c04785_awF.placeDistance.intValue();
        int n5 = Math.max(0, n - n4);
        int n6 = Math.min(this.fs.eh().getWidth() - 1, n + n4);
        int n7 = Math.max(0, n2 - n4);
        int n8 = Math.min(this.fs.getHeight() - 1, n2 + n4);
        int n9 = Math.max(0, n3 - n4);
        int n10 = Math.min(this.fs.eh().getLength() - 1, n3 + n4);
        if (n5 > n6 || n7 > n8 || n9 > n10) {
            return false;
        }
        int n11 = entityPlayerSP.inventory.currentItem;
        boolean bl = entityPlayerSP.isSneaking();
        switch (this.fs.ej()) {
            case ALL: {
                break;
            }
            case SINGLE_LAYER: {
                if (this.fs.el() > n8 || this.fs.el() < n7) {
                    return false;
                }
                n7 = n8 = this.fs.el();
                break;
            }
            case ALL_BELOW: {
                if (this.fs.el() < n7) {
                    return false;
                }
                n8 = this.fs.el();
            }
        }
        this.a(entityPlayerSP, true);
        double d5 = (double)this.minecraft.playerController.getBlockReachDistance() - 0.1;
        double d6 = d5 * d5;
        for (BlockPos.MutableBlockPos mutableBlockPos : BlockPos.getAllInBoxMutable(new BlockPos(n5, n7, n9), new BlockPos(n6, n8, n10))) {
            if (mutableBlockPos.distanceSqToCenter(d2, d3, d4) > d6) continue;
            try {
                if (!this.a(c04785_awF, worldClient, entityPlayerSP, mutableBlockPos)) continue;
                return this.a(entityPlayerSP, n11, bl, true);
            }
            catch (Exception exception) {
                LogManager.getLogger().error("Could not place block!", (Throwable)exception);
                return this.a(entityPlayerSP, n11, bl, false);
            }
        }
        return this.a(entityPlayerSP, n11, bl, true);
    }

    private boolean a(EntityPlayerSP entityPlayerSP, int n, boolean bl, boolean bl2) {
        entityPlayerSP.inventory.currentItem = n;
        this.a(entityPlayerSP, bl);
        return bl2;
    }

    private boolean a(C04785_awF c04785_awF, WorldClient worldClient, EntityPlayerSP entityPlayerSP, BlockPos blockPos) {
        int n;
        int n2;
        int n3 = blockPos.getX();
        if (this.ft[n3][n2 = blockPos.getY()][n = blockPos.getZ()] > 0) {
            byte[] byArray = this.ft[n3][n2];
            int n4 = n;
            byArray[n4] = (byte)(byArray[n4] - 1);
            return false;
        }
        int n5 = this.fs.em().getX() + n3;
        int n6 = this.fs.em().getY() + n2;
        int n7 = this.fs.em().getZ() + n;
        BlockPos blockPos2 = new BlockPos(n5, n6, n7);
        IBlockState iBlockState = this.fs.getBlockState(blockPos);
        IBlockState iBlockState2 = worldClient.getBlockState(blockPos2);
        Block block = iBlockState2.getBlock();
        if (C05016_bY.a(iBlockState, iBlockState2)) {
            C05019_bb c05019_bb = C05022_be.fw.e(block);
            if (c05019_bb != null) {
                this.ft[n3][n2][n] = (byte)c04785_awF.timeout.intValue();
                Integer n8 = this.fu.get(blockPos2);
                if (n8 == null) {
                    n8 = 0;
                } else if (n8 >= 10) {
                    return false;
                }
                LogManager.getLogger().trace("Trying to sync block at {} {}", (Object)blockPos2, (Object)n8);
                boolean bl = c05019_bb.a(entityPlayerSP, this.fs, blockPos, worldClient, blockPos2);
                if (bl) {
                    this.fu.put(blockPos2, n8 + 1);
                }
                return bl;
            }
            return false;
        }
        if (c04785_awF.destroyBlocks.isTrue() && !worldClient.isAirBlock(blockPos2) && this.minecraft.playerController.isInCreativeMode()) {
            this.minecraft.playerController.clickBlock(blockPos2, EnumFacing.DOWN);
            this.ft[n3][n2][n] = (byte)c04785_awF.timeout.intValue();
            return !c04785_awF.destroyInstantly.isTrue();
        }
        if (this.fs.isAirBlock(blockPos)) {
            return false;
        }
        if (!block.isReplaceable(worldClient, blockPos2)) {
            return false;
        }
        ItemStack itemStack = C05017_bZ.a(iBlockState, this.fs, blockPos);
        if (itemStack == null || itemStack.getItem() == null) {
            LogManager.getLogger().debug("{} is missing a mapping!", (Object)iBlockState);
            return false;
        }
        if (this.a(c04785_awF, worldClient, entityPlayerSP, blockPos2, iBlockState, itemStack)) {
            this.ft[n3][n2][n] = (byte)c04785_awF.timeout.intValue();
            return !c04785_awF.placeInstantly.isTrue();
        }
        return false;
    }

    private boolean a(World world, BlockPos blockPos, EnumFacing enumFacing) {
        BlockPos blockPos2 = blockPos.offset(enumFacing);
        IBlockState iBlockState = world.getBlockState(blockPos2);
        Block block = iBlockState.getBlock();
        return block != null && block.getMaterial() != Material.air && !(block instanceof BlockLiquid) && !block.isReplaceable(world, blockPos2);
    }

    private List<EnumFacing> a(C04785_awF c04785_awF, World world, BlockPos blockPos) {
        if (!c04785_awF.placeAdjacent.isTrue()) {
            return Arrays.asList(EnumFacing.VALUES);
        }
        ArrayList<EnumFacing> arrayList = new ArrayList<EnumFacing>();
        for (EnumFacing enumFacing : EnumFacing.VALUES) {
            if (!this.a(world, blockPos, enumFacing)) continue;
            arrayList.add(enumFacing);
        }
        return arrayList;
    }

    private boolean a(C04785_awF c04785_awF, WorldClient worldClient, EntityPlayerSP entityPlayerSP, BlockPos blockPos, IBlockState iBlockState, ItemStack itemStack) {
        int n;
        float f2;
        float f3;
        float f4;
        EnumFacing enumFacing;
        if (itemStack.getItem() instanceof ItemBucket) {
            return false;
        }
        C05027_bj c05027_bj = C05028_bk.fE.a(iBlockState, itemStack);
        if (c05027_bj != null && !c05027_bj.b(iBlockState, entityPlayerSP, blockPos, worldClient)) {
            return false;
        }
        List<EnumFacing> list = this.a(c04785_awF, worldClient, blockPos);
        if (list.size() == 0) {
            return false;
        }
        if (c05027_bj != null) {
            List<EnumFacing> list2 = c05027_bj.a(list, iBlockState);
            if (list2.size() == 0) {
                return false;
            }
            enumFacing = list2.get(0);
            f4 = c05027_bj.k(iBlockState);
            f3 = c05027_bj.l(iBlockState);
            f2 = c05027_bj.m(iBlockState);
            n = c05027_bj.d(iBlockState);
        } else {
            enumFacing = list.get(0);
            f4 = 0.5f;
            f3 = 0.5f;
            f2 = 0.5f;
            n = 0;
        }
        if (!this.a(c04785_awF, entityPlayerSP.inventory, itemStack)) {
            return false;
        }
        return this.a(c04785_awF, worldClient, entityPlayerSP, blockPos, enumFacing, f4, f3, f2, n);
    }

    private boolean a(C04785_awF c04785_awF, WorldClient worldClient, EntityPlayerSP entityPlayerSP, BlockPos blockPos, EnumFacing enumFacing, float f2, float f3, float f4, int n) {
        ItemStack itemStack = entityPlayerSP.getCurrentEquippedItem();
        if (!this.minecraft.playerController.isInCreativeMode() && itemStack != null && itemStack.stackSize <= n) {
            return false;
        }
        BlockPos blockPos2 = blockPos.offset(enumFacing);
        EnumFacing enumFacing2 = enumFacing.getOpposite();
        Vec3 vec3 = new Vec3((float)blockPos2.getX() + f2, (float)blockPos2.getY() + f3, (float)blockPos2.getZ() + f4);
        boolean bl = this.a(c04785_awF, worldClient, entityPlayerSP, itemStack, blockPos2, enumFacing2, vec3);
        for (int i = 0; bl && i < n; ++i) {
            bl = this.a(c04785_awF, worldClient, entityPlayerSP, itemStack, blockPos2, enumFacing2, vec3);
        }
        if (itemStack != null && itemStack.stackSize == 0 && bl) {
            entityPlayerSP.inventory.mainInventory[entityPlayerSP.inventory.currentItem] = null;
        }
        return bl;
    }

    private boolean a(C04785_awF c04785_awF, WorldClient worldClient, EntityPlayerSP entityPlayerSP, ItemStack itemStack, BlockPos blockPos, EnumFacing enumFacing, Vec3 vec3) {
        boolean bl;
        if (c04785_awF.headRotationEnabled.isTrue()) {
            C03611_aY.b(vec3, entityPlayerSP);
        }
        if (bl = this.minecraft.playerController.onPlayerRightClick(entityPlayerSP, worldClient, itemStack, blockPos, enumFacing, vec3)) {
            entityPlayerSP.swingItem();
        }
        return bl;
    }

    private void a(EntityPlayerSP entityPlayerSP, boolean bl) {
        entityPlayerSP.setSneaking(bl);
        entityPlayerSP.sendQueue.addToSendQueue(new C0BPacketEntityAction(entityPlayerSP, bl ? C0BPacketEntityAction.Action.START_SNEAKING : C0BPacketEntityAction.Action.STOP_SNEAKING));
    }

    private boolean a(C04785_awF c04785_awF, InventoryPlayer inventoryPlayer, ItemStack itemStack) {
        return this.a(c04785_awF, inventoryPlayer, itemStack, true);
    }

    private boolean a(C04785_awF c04785_awF, InventoryPlayer inventoryPlayer, ItemStack itemStack, boolean bl) {
        int n = this.a(inventoryPlayer, itemStack);
        if (this.minecraft.playerController.isInCreativeMode() && (n < 0 || n >= 9) && c04785_awF.clg.size() > 0) {
            inventoryPlayer.currentItem = this.a(c04785_awF);
            inventoryPlayer.setInventorySlotContents(inventoryPlayer.currentItem, itemStack.copy());
            this.minecraft.playerController.sendSlotPacket(inventoryPlayer.getStackInSlot(inventoryPlayer.currentItem), 36 + inventoryPlayer.currentItem);
            return true;
        }
        if (n >= 0 && n < 9) {
            inventoryPlayer.currentItem = n;
            return true;
        }
        if (bl && n >= 9 && n < 36 && this.a(c04785_awF, n)) {
            return this.a(c04785_awF, inventoryPlayer, itemStack, false);
        }
        return false;
    }

    private int a(InventoryPlayer inventoryPlayer, ItemStack itemStack) {
        for (int i = 0; i < inventoryPlayer.mainInventory.length; ++i) {
            if (inventoryPlayer.mainInventory[i] == null || !inventoryPlayer.mainInventory[i].isItemEqual(itemStack)) continue;
            return i;
        }
        return -1;
    }

    private boolean a(C04785_awF c04785_awF, int n) {
        if (c04785_awF.clg.size() > 0) {
            int n2 = this.a(c04785_awF);
            this.k(n, n2);
            return true;
        }
        return false;
    }

    private int a(C04785_awF c04785_awF) {
        Integer n = c04785_awF.clg.poll();
        if (n == null) {
            return 8;
        }
        int n2 = n % 9;
        c04785_awF.clg.offer(n2);
        return n2;
    }

    private void k(int n, int n2) {
        this.minecraft.playerController.windowClick(this.minecraft.thePlayer.inventoryContainer.windowId, n, n2, 2, this.minecraft.thePlayer);
    }
}

