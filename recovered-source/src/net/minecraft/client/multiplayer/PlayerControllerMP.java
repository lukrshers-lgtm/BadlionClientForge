/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.multiplayer;

import net.badlion.a.C02420_VJ;
import net.badlion.a.C02606_Yk;
import net.badlion.a.C03365_aN;
import net.badlion.a.C03428_aOJ;
import net.badlion.a.C03515_aPr;
import net.badlion.a.C03524_aQ;
import net.badlion.a.C03529_aQE;
import net.badlion.a.C03532_aQH;
import net.badlion.a.C03571_aQu;
import net.badlion.a.C04007_ahW;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04179_akj;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05163_eM;
import net.badlion.a.C05240_fk;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.util.C07036_ck;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ContainerPlayer;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import net.minecraft.network.play.client.C0EPacketClickWindow;
import net.minecraft.network.play.client.C10PacketCreativeInventoryAction;
import net.minecraft.network.play.client.C11PacketEnchantItem;
import net.minecraft.network.play.server.S25PacketBlockBreakAnim;
import net.minecraft.network.play.server.S28PacketEffect;
import net.minecraft.stats.StatFileWriter;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;
import net.minecraft.world.WorldSettings;

public class PlayerControllerMP {
    private final Minecraft mc;
    private final NetHandlerPlayClient netClientHandler;
    private BlockPos currentBlock = new BlockPos(-1, -1, -1);
    private ItemStack currentItemHittingBlock;
    private float curBlockDamageMP;
    private float stepSoundTickCounter;
    private int blockHitDelay;
    private boolean isHittingBlock;
    private WorldSettings.GameType currentGameType = WorldSettings.GameType.SURVIVAL;
    private int currentPlayerItem;
    private Block block;
    public final C02420_VJ badlionController = new C03515_aPr(this);

    public PlayerControllerMP(Minecraft minecraft, NetHandlerPlayClient netHandlerPlayClient) {
        this.mc = minecraft;
        this.netClientHandler = netHandlerPlayClient;
    }

    public static void clickBlockCreative(Minecraft minecraft, PlayerControllerMP playerControllerMP, BlockPos blockPos, EnumFacing enumFacing) {
        if (!minecraft.theWorld.extinguishFire(minecraft.thePlayer, blockPos, enumFacing)) {
            playerControllerMP.onPlayerDestroyBlock(blockPos, enumFacing);
        }
    }

    public void setPlayerCapabilities(EntityPlayer entityPlayer) {
        this.currentGameType.configurePlayerCapabilities(entityPlayer.capabilities);
    }

    public boolean isSpectator() {
        return this.currentGameType == WorldSettings.GameType.SPECTATOR;
    }

    public void setGameType(WorldSettings.GameType gameType) {
        this.currentGameType = gameType;
        this.currentGameType.configurePlayerCapabilities(this.mc.thePlayer.capabilities);
    }

    public void flipPlayer(EntityPlayer entityPlayer) {
        entityPlayer.rotationYaw = -180.0f;
    }

    public boolean shouldDrawHUD() {
        return this.currentGameType.isSurvivalOrAdventure();
    }

    public boolean onPlayerDestroyBlock(BlockPos blockPos, EnumFacing enumFacing) {
        ItemStack itemStack;
        Object object;
        Object object2;
        if (this.currentGameType.isAdventure()) {
            if (this.currentGameType == WorldSettings.GameType.SPECTATOR) {
                return false;
            }
            if (!this.mc.thePlayer.isAllowEdit()) {
                object2 = this.mc.theWorld.getBlockState(blockPos).getBlock();
                object = this.mc.thePlayer.getCurrentEquippedItem();
                if (object == null) {
                    return false;
                }
                if (!((ItemStack)object).canDestroy((Block)object2)) {
                    return false;
                }
            }
        }
        if (this.currentGameType.isCreative() && this.mc.thePlayer.getHeldItem() != null && this.mc.thePlayer.getHeldItem().getItem() instanceof ItemSword) {
            return false;
        }
        object2 = this.mc.theWorld;
        object = ((World)object2).getBlockState(blockPos);
        Block block = object.getBlock();
        if (block.getMaterial() == Material.air) {
            return false;
        }
        if (C05125_db.getInstance().fC().isRecording()) {
            S28PacketEffect s28PacketEffect = new S28PacketEffect(2001, blockPos, Block.getIdFromBlock(block), false);
            C05125_db.getInstance().fC().d(new C03365_aN(s28PacketEffect));
        }
        C04083_ait.bhe.a(new C03571_aQu(blockPos), new C03529_aQE(this.block));
        ((World)object2).playAuxSFX(2001, blockPos, Block.getStateId((IBlockState)object));
        boolean bl = ((World)object2).setBlockToAir(blockPos);
        if (bl) {
            block.onBlockDestroyedByPlayer((World)object2, blockPos, (IBlockState)object);
        }
        this.currentBlock = new BlockPos(this.currentBlock.getX(), -1, this.currentBlock.getZ());
        if (!this.currentGameType.isCreative() && (itemStack = this.mc.thePlayer.getCurrentEquippedItem()) != null) {
            itemStack.onBlockDestroyed((World)object2, block, blockPos, this.mc.thePlayer);
            if (itemStack.stackSize == 0) {
                this.mc.thePlayer.destroyCurrentEquippedItem();
            }
        }
        return bl;
    }

    public boolean clickBlock(BlockPos blockPos, EnumFacing enumFacing) {
        Block block;
        if (C04007_ahW.aBT()) {
            return false;
        }
        if (C04083_ait.bhe.ac(blockPos.getX(), blockPos.getY(), blockPos.getZ())) {
            return false;
        }
        if (this.currentGameType.isAdventure()) {
            if (this.currentGameType == WorldSettings.GameType.SPECTATOR) {
                return false;
            }
            if (!this.mc.thePlayer.isAllowEdit()) {
                block = this.mc.theWorld.getBlockState(blockPos).getBlock();
                ItemStack itemStack = this.mc.thePlayer.getCurrentEquippedItem();
                if (itemStack == null) {
                    return false;
                }
                if (!itemStack.canDestroy(block)) {
                    return false;
                }
            }
        }
        if (!this.mc.theWorld.getWorldBorder().contains(blockPos)) {
            return false;
        }
        if (this.currentGameType.isCreative()) {
            this.netClientHandler.addToSendQueue(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.START_DESTROY_BLOCK, blockPos, enumFacing));
            PlayerControllerMP.clickBlockCreative(this.mc, this, blockPos, enumFacing);
            this.blockHitDelay = 5;
        } else if (!this.isHittingBlock || !this.isHittingPosition(blockPos)) {
            boolean bl;
            if (this.isHittingBlock) {
                this.netClientHandler.addToSendQueue(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.ABORT_DESTROY_BLOCK, this.currentBlock, enumFacing));
            }
            this.netClientHandler.addToSendQueue(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.START_DESTROY_BLOCK, blockPos, enumFacing));
            block = this.mc.theWorld.getBlockState(blockPos).getBlock();
            boolean bl2 = bl = block.getMaterial() != Material.air;
            if (bl) {
                this.block = block;
            }
            if (bl && this.curBlockDamageMP == 0.0f) {
                block.onBlockClicked(this.mc.theWorld, blockPos, this.mc.thePlayer);
            }
            if (bl && block.getPlayerRelativeBlockHardness(this.mc.thePlayer, this.mc.thePlayer.worldObj, blockPos) >= 1.0f) {
                this.onPlayerDestroyBlock(blockPos, enumFacing);
            } else {
                this.isHittingBlock = true;
                this.currentBlock = blockPos;
                this.currentItemHittingBlock = this.mc.thePlayer.getHeldItem();
                this.curBlockDamageMP = 0.0f;
                this.stepSoundTickCounter = 0.0f;
                this.mc.theWorld.sendBlockBreakProgress(this.mc.thePlayer.getEntityId(), this.currentBlock, (int)(this.curBlockDamageMP * 10.0f) - 1);
            }
        }
        return true;
    }

    public void resetBlockRemoving() {
        if (this.isHittingBlock) {
            this.netClientHandler.addToSendQueue(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.ABORT_DESTROY_BLOCK, this.currentBlock, EnumFacing.DOWN));
            this.isHittingBlock = false;
            this.curBlockDamageMP = 0.0f;
            this.mc.theWorld.sendBlockBreakProgress(this.mc.thePlayer.getEntityId(), this.currentBlock, -1);
        }
    }

    public boolean onPlayerDamageBlock(BlockPos blockPos, EnumFacing enumFacing) {
        if (C04007_ahW.aBT()) {
            return false;
        }
        this.syncCurrentPlayItem();
        if (this.blockHitDelay > 0) {
            --this.blockHitDelay;
            return true;
        }
        if (this.currentGameType.isCreative() && this.mc.theWorld.getWorldBorder().contains(blockPos)) {
            this.blockHitDelay = 5;
            this.netClientHandler.addToSendQueue(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.START_DESTROY_BLOCK, blockPos, enumFacing));
            PlayerControllerMP.clickBlockCreative(this.mc, this, blockPos, enumFacing);
            return true;
        }
        if (this.isHittingPosition(blockPos)) {
            Block block = this.mc.theWorld.getBlockState(blockPos).getBlock();
            if (block.getMaterial() == Material.air) {
                this.isHittingBlock = false;
                return false;
            }
            this.curBlockDamageMP += block.getPlayerRelativeBlockHardness(this.mc.thePlayer, this.mc.thePlayer.worldObj, blockPos);
            if (this.stepSoundTickCounter % 4.0f == 0.0f) {
                this.mc.getSoundHandler().playSound(new PositionedSoundRecord(new ResourceLocation(block.stepSound.getStepSound()), (block.stepSound.getVolume() + 1.0f) / 8.0f, block.stepSound.getFrequency() * 0.5f, (float)blockPos.getX() + 0.5f, (float)blockPos.getY() + 0.5f, (float)blockPos.getZ() + 0.5f));
            }
            this.stepSoundTickCounter += 1.0f;
            if (this.curBlockDamageMP >= 1.0f) {
                this.isHittingBlock = false;
                this.netClientHandler.addToSendQueue(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.STOP_DESTROY_BLOCK, blockPos, enumFacing));
                this.onPlayerDestroyBlock(blockPos, enumFacing);
                this.curBlockDamageMP = 0.0f;
                this.stepSoundTickCounter = 0.0f;
                this.blockHitDelay = 5;
            }
            if (C05125_db.getInstance().fC().isRecording()) {
                C05125_db.getInstance().fC().d(new C03365_aN(new S25PacketBlockBreakAnim(this.mc.thePlayer.getEntityId(), this.currentBlock, (int)(this.curBlockDamageMP * 10.0f) - 1)));
            }
            this.mc.theWorld.sendBlockBreakProgress(this.mc.thePlayer.getEntityId(), this.currentBlock, (int)(this.curBlockDamageMP * 10.0f) - 1);
            return true;
        }
        return this.clickBlock(blockPos, enumFacing);
    }

    public float getBlockReachDistance() {
        return this.currentGameType.isCreative() ? 5.0f : 4.5f;
    }

    public void updateController() {
        this.syncCurrentPlayItem();
        if (this.netClientHandler.getNetworkManager().isChannelOpen()) {
            this.netClientHandler.getNetworkManager().processReceivedPackets();
        } else {
            this.netClientHandler.getNetworkManager().checkDisconnected();
        }
    }

    private boolean isHittingPosition(BlockPos blockPos) {
        boolean bl;
        ItemStack itemStack = this.mc.thePlayer.getHeldItem();
        boolean bl2 = bl = this.currentItemHittingBlock == null && itemStack == null;
        if (this.currentItemHittingBlock != null && itemStack != null) {
            bl = itemStack.getItem() == this.currentItemHittingBlock.getItem() && ItemStack.areItemStackTagsEqual(itemStack, this.currentItemHittingBlock) && (itemStack.isItemStackDamageable() || itemStack.getMetadata() == this.currentItemHittingBlock.getMetadata());
        }
        return blockPos.equals(this.currentBlock) && bl;
    }

    private void syncCurrentPlayItem() {
        if (this.mc.thePlayer == null) {
            return;
        }
        int n = this.mc.thePlayer.inventory.currentItem;
        if (n != this.currentPlayerItem) {
            this.currentPlayerItem = n;
            this.netClientHandler.addToSendQueue(new C09PacketHeldItemChange(this.currentPlayerItem));
        }
    }

    public boolean onPlayerRightClick(EntityPlayerSP entityPlayerSP, WorldClient worldClient, ItemStack itemStack, BlockPos blockPos, EnumFacing enumFacing, Vec3 vec3) {
        if (C04083_ait.bhe.t(new C03571_aQu(blockPos))) {
            return false;
        }
        this.syncCurrentPlayItem();
        float f2 = (float)(vec3.xCoord - (double)blockPos.getX());
        float f3 = (float)(vec3.yCoord - (double)blockPos.getY());
        float f4 = (float)(vec3.zCoord - (double)blockPos.getZ());
        boolean bl = false;
        if (!this.mc.theWorld.getWorldBorder().contains(blockPos)) {
            return false;
        }
        if (C05125_db.getInstance().fC().ayw()) {
            return false;
        }
        if (this.currentGameType != WorldSettings.GameType.SPECTATOR) {
            IBlockState iBlockState = worldClient.getBlockState(blockPos);
            if ((!entityPlayerSP.isSneaking() || entityPlayerSP.getHeldItem() == null) && iBlockState.getBlock().onBlockActivated(worldClient, blockPos, iBlockState, entityPlayerSP, enumFacing, f2, f3, f4)) {
                bl = true;
            }
            if (!bl && itemStack != null && itemStack.getItem() instanceof ItemBlock) {
                ItemBlock itemBlock = (ItemBlock)itemStack.getItem();
                if (!itemBlock.canPlaceBlockOnSide(worldClient, blockPos, enumFacing, entityPlayerSP, itemStack)) {
                    return false;
                }
                C05163_eM c05163_eM = new C05163_eM(new C03532_aQH(worldClient), new C03571_aQu(blockPos), new C03428_aOJ(itemBlock), enumFacing.getIndex());
                C05125_db.getInstance().getWrapper().getActiveModProfile().passEvent(c05163_eM);
            }
        }
        this.netClientHandler.addToSendQueue(new C08PacketPlayerBlockPlacement(blockPos, enumFacing.getIndex(), entityPlayerSP.inventory.getCurrentItem(), f2, f3, f4));
        if (!bl && this.currentGameType != WorldSettings.GameType.SPECTATOR) {
            if (itemStack == null) {
                return false;
            }
            if (this.currentGameType.isCreative()) {
                int n = itemStack.getMetadata();
                int n2 = itemStack.stackSize;
                boolean bl2 = itemStack.onItemUse(entityPlayerSP, worldClient, blockPos, enumFacing, f2, f3, f4);
                itemStack.setItemDamage(n);
                itemStack.stackSize = n2;
                return bl2;
            }
            return itemStack.onItemUse(entityPlayerSP, worldClient, blockPos, enumFacing, f2, f3, f4);
        }
        return true;
    }

    public boolean sendUseItem(EntityPlayer entityPlayer, World world, ItemStack itemStack) {
        if (C04083_ait.bhe.aEW()) {
            return false;
        }
        if (this.currentGameType == WorldSettings.GameType.SPECTATOR) {
            return false;
        }
        this.syncCurrentPlayItem();
        this.netClientHandler.addToSendQueue(new C08PacketPlayerBlockPlacement(entityPlayer.inventory.getCurrentItem()));
        int n = itemStack.stackSize;
        ItemStack itemStack2 = itemStack.useItemRightClick(world, entityPlayer);
        if (itemStack2 != itemStack || itemStack2 != null && itemStack2.stackSize != n) {
            entityPlayer.inventory.mainInventory[entityPlayer.inventory.currentItem] = itemStack2;
            if (itemStack2.stackSize == 0) {
                entityPlayer.inventory.mainInventory[entityPlayer.inventory.currentItem] = null;
            }
            return true;
        }
        return false;
    }

    public EntityPlayerSP func_178892_a(World world, StatFileWriter statFileWriter) {
        if (C05125_db.getInstance().fC().ayw()) {
            return new C03524_aQ(this.mc, world, this.netClientHandler, statFileWriter);
        }
        return new EntityPlayerSP(this.mc, world, this.netClientHandler, statFileWriter);
    }

    public void attackEntity(EntityPlayer entityPlayer, Entity entity) {
        this.syncCurrentPlayItem();
        this.netClientHandler.addToSendQueue(new C02PacketUseEntity(entity, C02PacketUseEntity.Action.ATTACK));
        if (this.currentGameType != WorldSettings.GameType.SPECTATOR) {
            entityPlayer.attackTargetEntityWithCurrentItem(entity);
        }
    }

    public boolean interactWithEntitySendPacket(EntityPlayer entityPlayer, Entity entity) {
        this.syncCurrentPlayItem();
        this.netClientHandler.addToSendQueue(new C02PacketUseEntity(entity, C02PacketUseEntity.Action.INTERACT));
        return this.currentGameType != WorldSettings.GameType.SPECTATOR && entityPlayer.interactWith(entity);
    }

    public boolean isPlayerRightClickingOnEntity(EntityPlayer entityPlayer, Entity entity, MovingObjectPosition movingObjectPosition) {
        this.syncCurrentPlayItem();
        Vec3 vec3 = new Vec3(movingObjectPosition.hitVec.xCoord - entity.posX, movingObjectPosition.hitVec.yCoord - entity.posY, movingObjectPosition.hitVec.zCoord - entity.posZ);
        this.netClientHandler.addToSendQueue(new C02PacketUseEntity(entity, vec3));
        return this.currentGameType != WorldSettings.GameType.SPECTATOR && entity.interactAt(entityPlayer, vec3);
    }

    public ItemStack windowClick(int n, int n2, int n3, int n4, EntityPlayer entityPlayer) {
        Slot slot;
        Object object;
        Object object2;
        Slot slot2;
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (C04617_asx.isOnSkyblock() && c04083_ait.enableExperimentationSolver.getValue().booleanValue()) {
            c04083_ait.aCN().gK(n2);
        }
        if (C04179_akj.bqX) {
            C04179_akj.bqX = false;
            return null;
        }
        if (C04617_asx.isOnSkyblock() && n3 == 2) {
            C04083_ait.bhK.gd(n3);
        }
        int n5 = n2 + entityPlayer.openContainer.getBadlionContainer().ZV();
        Slot slot3 = entityPlayer.openContainer.getSlot(n2);
        Slot slot4 = null;
        if (n4 == C02606_Yk.SWAP.ordinal() && slot3 != null) {
            slot4 = entityPlayer.openContainer.getSlot(C05240_fk.a(entityPlayer.openContainer.getBadlionContainer(), n == 0) + n3);
        }
        C05240_fk c05240_fk = new C05240_fk(C02606_Yk.fromMinecraftIndex(n4), slot3 != null ? slot3.getBadlionSlot() : null, slot4 != null ? slot4.getBadlionSlot() : null);
        Wrapper.getInstance().getActiveModProfile().passEvent(c05240_fk);
        if (c05240_fk.isCancelled()) {
            return null;
        }
        if (C04617_asx.isInDungeon() && c04083_ait.enableTerminalSolver.getValue().booleanValue()) {
            c04083_ait.aCL().gt(n2);
        }
        if (c04083_ait.aCE() && C04617_asx.isOnSkyblock() && c04083_ait.aDB().contains(n5) && (n5 >= 9 || entityPlayer.openContainer instanceof ContainerPlayer && n5 >= 5)) {
            C05125_db.minecraft.a(C07036_ck.BASS, 0.5f);
            return null;
        }
        try {
            slot2 = entityPlayer.openContainer.getSlot(n2);
        }
        catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
            slot2 = null;
        }
        if (slot2 != null && c04083_ait.isEnabled() && c04083_ait.craftingPatterns.isTrue() && C04617_asx.isOnSkyblock()) {
            object2 = slot2.getStack();
            if (C04083_ait.bhq.a(entityPlayer.openContainer.getBadlionContainer(), object2 == null ? null : ((ItemStack)object2).getBadlionItemStack(), slot2.inventory.equals(this.mc.thePlayer.inventory), slot2.slotIndex, n4 == 1)) {
                return null;
            }
        }
        if (C04617_asx.isOnSkyblock() && slot2 != null && n4 == C02606_Yk.QUICK_MOVE.ordinal() && c04083_ait.aCG() && (object2 = entityPlayer.openContainer) instanceof ContainerPlayer && (object = C04083_ait.bhl.a(n2, c04083_ait)) != null && (slot = entityPlayer.openContainer.getSlot((Integer)object)) != null && (slot2.getHasStack() || slot.getHasStack())) {
            boolean bl = n2 - 36 < 0;
            n3 = (!bl ? n2 : (Integer)object) - 36;
            n2 = !bl ? (Integer)object : n2;
            n4 = C02606_Yk.SWAP.ordinal();
        }
        if (C04083_ait.biv.gw(n4)) {
            return null;
        }
        short s = entityPlayer.openContainer.getNextTransactionID(entityPlayer.inventory);
        object = entityPlayer.openContainer.slotClick(n2, n3, n4, entityPlayer);
        this.netClientHandler.addToSendQueue(new C0EPacketClickWindow(n, n2, n3, n4, (ItemStack)object, s));
        return object;
    }

    public void sendEnchantPacket(int n, int n2) {
        this.netClientHandler.addToSendQueue(new C11PacketEnchantItem(n, n2));
    }

    public void sendSlotPacket(ItemStack itemStack, int n) {
        if (this.currentGameType.isCreative()) {
            this.netClientHandler.addToSendQueue(new C10PacketCreativeInventoryAction(n, itemStack));
        }
    }

    public void sendPacketDropItem(ItemStack itemStack) {
        if (this.currentGameType.isCreative() && itemStack != null) {
            this.netClientHandler.addToSendQueue(new C10PacketCreativeInventoryAction(-1, itemStack));
        }
    }

    public void onStoppedUsingItem(EntityPlayer entityPlayer) {
        this.syncCurrentPlayItem();
        this.netClientHandler.addToSendQueue(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.RELEASE_USE_ITEM, BlockPos.ORIGIN, EnumFacing.DOWN));
        entityPlayer.stopUsingItem();
    }

    public boolean gameIsSurvivalOrAdventure() {
        return this.currentGameType.isSurvivalOrAdventure();
    }

    public boolean isNotCreative() {
        return !this.currentGameType.isCreative();
    }

    public boolean isInCreativeMode() {
        return this.currentGameType.isCreative();
    }

    public boolean extendedReach() {
        return this.currentGameType.isCreative();
    }

    public boolean isRidingHorse() {
        return this.mc.thePlayer.isRiding() && this.mc.thePlayer.ridingEntity instanceof EntityHorse;
    }

    public boolean isSpectatorMode() {
        return this.currentGameType == WorldSettings.GameType.SPECTATOR;
    }

    public WorldSettings.GameType getCurrentGameType() {
        return this.currentGameType;
    }

    public boolean getIsHittingBlock() {
        return this.isHittingBlock;
    }
}

