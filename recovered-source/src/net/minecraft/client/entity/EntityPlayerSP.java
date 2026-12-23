/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.entity;

import net.badlion.a.C03919_afo;
import net.badlion.a.C04083_ait;
import net.badlion.a.C05125_db;
import net.badlion.a.C05161_eK;
import net.badlion.a.C05246_fq;
import net.badlion.a.C05255_fz;
import net.badlion.client.Wrapper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.MovingSoundMinecartRiding;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.gui.GuiCommandBlock;
import net.minecraft.client.gui.GuiEnchantment;
import net.minecraft.client.gui.GuiHopper;
import net.minecraft.client.gui.GuiMerchant;
import net.minecraft.client.gui.GuiRepair;
import net.minecraft.client.gui.GuiScreenBook;
import net.minecraft.client.gui.inventory.GuiBeacon;
import net.minecraft.client.gui.inventory.GuiBrewingStand;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.client.gui.inventory.GuiCrafting;
import net.minecraft.client.gui.inventory.GuiDispenser;
import net.minecraft.client.gui.inventory.GuiEditSign;
import net.minecraft.client.gui.inventory.GuiFurnace;
import net.minecraft.client.gui.inventory.GuiScreenHorseInventory;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.command.server.CommandBlockLogic;
import net.minecraft.entity.Entity;
import net.minecraft.entity.IMerchant;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.inventory.ContainerPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C01PacketChatMessage;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.network.play.client.C0CPacketInput;
import net.minecraft.network.play.client.C0DPacketCloseWindow;
import net.minecraft.network.play.client.C13PacketPlayerAbilities;
import net.minecraft.network.play.client.C16PacketClientStatus;
import net.minecraft.potion.Potion;
import net.minecraft.stats.StatBase;
import net.minecraft.stats.StatFileWriter;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovementInput;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.world.IInteractionObject;
import net.minecraft.world.World;

public class EntityPlayerSP
extends AbstractClientPlayer {
    public final NetHandlerPlayClient sendQueue;
    private final StatFileWriter statWriter;
    private double lastReportedPosX;
    private double lastReportedPosY;
    private double lastReportedPosZ;
    private float lastReportedYaw;
    private float lastReportedPitch;
    private boolean serverSneakState;
    private boolean serverSprintState;
    private int positionUpdateTicks;
    private boolean hasValidHealth;
    private String clientBrand;
    public MovementInput movementInput;
    protected Minecraft mc;
    protected int sprintToggleTimer;
    public int sprintingTicksLeft;
    public float renderArmYaw;
    public float renderArmPitch;
    public float prevRenderArmYaw;
    public float prevRenderArmPitch;
    private int horseJumpPowerCounter;
    private float horseJumpPower;
    public float timeInPortal;
    public float prevTimeInPortal;

    public EntityPlayerSP(Minecraft minecraft, World world, NetHandlerPlayClient netHandlerPlayClient, StatFileWriter statFileWriter) {
        super(world, netHandlerPlayClient.getGameProfile());
        this.sendQueue = netHandlerPlayClient;
        this.statWriter = statFileWriter;
        this.mc = minecraft;
        this.dimension = 0;
    }

    @Override
    public boolean attackEntityFrom(DamageSource damageSource, float f2) {
        return false;
    }

    @Override
    public void heal(float f2) {
    }

    @Override
    public void mountEntity(Entity entity) {
        super.mountEntity(entity);
        if (entity instanceof EntityMinecart) {
            this.mc.getSoundHandler().playSound(new MovingSoundMinecartRiding(this, (EntityMinecart)entity));
        }
    }

    @Override
    public void onUpdate() {
        if (this.worldObj.isBlockLoaded(MathHelper.floor_double(this.posX), 0, MathHelper.floor_double(this.posZ))) {
            super.onUpdate();
            C05246_fq c05246_fq = new C05246_fq(this.posX, this.renderArmYaw.minY, this.posY, this.posZ, this.rotationYaw, this.rotationPitch, this.onGround);
            Wrapper.getInstance().getActiveModProfile().passEvent(c05246_fq);
            if (this.isRiding()) {
                this.sendQueue.addToSendQueue(new C03PacketPlayer.C05PacketPlayerLook(this.rotationYaw, this.rotationPitch, this.onGround));
                this.sendQueue.addToSendQueue(new C0CPacketInput(this.moveStrafing, this.moveForward, this.movementInput.jump, this.movementInput.sneak));
            } else {
                this.onUpdateWalkingPlayer();
            }
        }
    }

    public void onUpdateWalkingPlayer() {
        boolean bl;
        boolean bl2 = this.isSprinting();
        if (bl2 != this.serverSprintState) {
            if (bl2) {
                this.sendQueue.addToSendQueue(new C0BPacketEntityAction(this, C0BPacketEntityAction.Action.START_SPRINTING));
            } else {
                this.sendQueue.addToSendQueue(new C0BPacketEntityAction(this, C0BPacketEntityAction.Action.STOP_SPRINTING));
            }
            this.serverSprintState = bl2;
        }
        if ((bl = this.isSneaking()) != this.serverSneakState) {
            if (bl) {
                this.sendQueue.addToSendQueue(new C0BPacketEntityAction(this, C0BPacketEntityAction.Action.START_SNEAKING));
            } else {
                this.sendQueue.addToSendQueue(new C0BPacketEntityAction(this, C0BPacketEntityAction.Action.STOP_SNEAKING));
            }
            this.serverSneakState = bl;
        }
        if (this.isCurrentViewEntity()) {
            boolean bl3;
            double d2 = this.posX - this.lastReportedPosX;
            double d3 = this.getEntityBoundingBox().minY - this.lastReportedPosY;
            double d4 = this.posZ - this.lastReportedPosZ;
            double d5 = this.rotationYaw - this.lastReportedYaw;
            double d6 = this.rotationPitch - this.lastReportedPitch;
            boolean bl4 = d2 * d2 + d3 * d3 + d4 * d4 > 9.0E-4 || this.positionUpdateTicks >= 20;
            boolean bl5 = bl3 = d5 != 0.0 || d6 != 0.0;
            if (this.ridingEntity == null) {
                if (bl4 && bl3) {
                    this.sendQueue.addToSendQueue(new C03PacketPlayer.C06PacketPlayerPosLook(this.posX, this.getEntityBoundingBox().minY, this.posZ, this.rotationYaw, this.rotationPitch, this.onGround));
                } else if (bl4) {
                    this.sendQueue.addToSendQueue(new C03PacketPlayer.C04PacketPlayerPosition(this.posX, this.getEntityBoundingBox().minY, this.posZ, this.onGround));
                } else if (bl3) {
                    this.sendQueue.addToSendQueue(new C03PacketPlayer.C05PacketPlayerLook(this.rotationYaw, this.rotationPitch, this.onGround));
                } else {
                    this.sendQueue.addToSendQueue(new C03PacketPlayer(this.onGround));
                }
            } else {
                this.sendQueue.addToSendQueue(new C03PacketPlayer.C06PacketPlayerPosLook(this.motionX, -999.0, this.motionZ, this.rotationYaw, this.rotationPitch, this.onGround));
                bl4 = false;
            }
            ++this.positionUpdateTicks;
            if (bl4) {
                this.lastReportedPosX = this.posX;
                this.lastReportedPosY = this.getEntityBoundingBox().minY;
                this.lastReportedPosZ = this.posZ;
                this.positionUpdateTicks = 0;
            }
            if (bl3) {
                this.lastReportedYaw = this.rotationYaw;
                this.lastReportedPitch = this.rotationPitch;
            }
        }
    }

    @Override
    public EntityItem dropOneItem(boolean bl) {
        if (C04083_ait.bhj.s(this.mc.thePlayer.inventory.currentItem + 36, this.mc.thePlayer.openContainer instanceof ContainerPlayer)) {
            return null;
        }
        C07PacketPlayerDigging.Action action = bl ? C07PacketPlayerDigging.Action.DROP_ALL_ITEMS : C07PacketPlayerDigging.Action.DROP_ITEM;
        this.sendQueue.addToSendQueue(new C07PacketPlayerDigging(action, BlockPos.ORIGIN, EnumFacing.DOWN));
        return null;
    }

    @Override
    protected void joinEntityItemWithWorld(EntityItem entityItem) {
    }

    public void sendChatMessage(String string) {
        string = C03919_afo.nickManager.fS(string);
        boolean bl = C05125_db.minecraft.Vx().eJ(string);
        if (!bl && !(bl = C05125_db.minecraft.Vm().dS(string)) && Minecraft.getMinecraft().gameSettings.chatVisibility != EntityPlayer.EnumChatVisibility.HIDDEN) {
            this.sendQueue.addToSendQueue(new C01PacketChatMessage(string));
        }
    }

    @Override
    public void swingItem() {
        super.swingItem();
        this.sendQueue.addToSendQueue(new C0APacketAnimation());
    }

    @Override
    public void respawnPlayer() {
        this.sendQueue.addToSendQueue(new C16PacketClientStatus(C16PacketClientStatus.EnumState.PERFORM_RESPAWN));
    }

    @Override
    protected void damageEntity(DamageSource damageSource, float f2) {
        if (!this.isEntityInvulnerable(damageSource)) {
            this.setHealth(this.getHealth() - f2);
        }
    }

    @Override
    public void closeScreen() {
        this.sendQueue.addToSendQueue(new C0DPacketCloseWindow(this.openContainer.windowId));
        this.closeScreenAndDropStack();
    }

    public void closeScreenAndDropStack() {
        this.inventory.setItemStack(null);
        super.closeScreen();
        this.mc.displayGuiScreen(null);
    }

    public void setPlayerSPHealth(float f2) {
        if (this.hasValidHealth) {
            float f3 = this.getHealth() - f2;
            if (f3 <= 0.0f) {
                this.setHealth(f2);
                if (f3 < 0.0f) {
                    this.hurtResistantTime = this.maxHurtResistantTime / 2;
                }
            } else {
                this.lastDamage = f3;
                this.setHealth(this.getHealth());
                this.hurtResistantTime = this.maxHurtResistantTime;
                this.damageEntity(DamageSource.generic, f3);
                this.maxHurtTime = 10;
                this.hurtTime = 10;
            }
        } else {
            this.setHealth(f2);
            this.hasValidHealth = true;
        }
        Wrapper.getInstance().getActiveModProfile().passEvent(new C05255_fz());
    }

    @Override
    public void addStat(StatBase statBase, int n) {
        if (statBase != null && statBase.isIndependent) {
            super.addStat(statBase, n);
        }
    }

    @Override
    public void sendPlayerAbilities() {
        this.sendQueue.addToSendQueue(new C13PacketPlayerAbilities(this.capabilities));
    }

    @Override
    public boolean isUser() {
        return true;
    }

    protected void sendHorseJump() {
        this.sendQueue.addToSendQueue(new C0BPacketEntityAction(this, C0BPacketEntityAction.Action.RIDING_JUMP, (int)(this.getHorseJumpPower() * 100.0f)));
    }

    public void sendHorseInventory() {
        this.sendQueue.addToSendQueue(new C0BPacketEntityAction(this, C0BPacketEntityAction.Action.OPEN_INVENTORY));
    }

    public void setClientBrand(String string) {
        this.clientBrand = string;
    }

    public String getClientBrand() {
        return this.clientBrand;
    }

    public StatFileWriter getStatFileWriter() {
        return this.statWriter;
    }

    @Override
    public void addChatComponentMessage(IChatComponent iChatComponent) {
        this.mc.ingameGUI.getChatGUI().printChatMessage(iChatComponent);
    }

    @Override
    protected boolean pushOutOfBlocks(double d2, double d3, double d4) {
        if (this.noClip) {
            return false;
        }
        int n = MathHelper.floor_double(d2);
        int n2 = MathHelper.floor_double(d3);
        int n3 = MathHelper.floor_double(d4);
        double d5 = d2 - (double)n;
        double d6 = d4 - (double)n3;
        if (!this.isOpenBlockSpace(n, n2, n3)) {
            int n4 = -1;
            double d7 = 9999.0;
            if (this.isOpenBlockSpace(n - 1, n2, n3) && d5 < d7) {
                d7 = d5;
                n4 = 0;
            }
            if (this.isOpenBlockSpace(n + 1, n2, n3) && 1.0 - d5 < d7) {
                d7 = 1.0 - d5;
                n4 = 1;
            }
            if (this.isOpenBlockSpace(n, n2, n3 - 1) && d6 < d7) {
                d7 = d6;
                n4 = 4;
            }
            if (this.isOpenBlockSpace(n, n2, n3 + 1) && 1.0 - d6 < d7) {
                d7 = 1.0 - d6;
                n4 = 5;
            }
            float f2 = 0.1f;
            if (n4 == 0) {
                this.motionX = -f2;
            }
            if (n4 == 1) {
                this.motionX = f2;
            }
            if (n4 == 4) {
                this.motionZ = -f2;
            }
            if (n4 == 5) {
                this.motionZ = f2;
            }
        }
        return false;
    }

    private boolean isOpenBlockSpace(int n, int n2, int n3) {
        return !this.worldObj.getBlockState(n, n2, n3).getBlock().isNormalCube() && !this.worldObj.getBlockState(n, n2 + 1, n3).getBlock().isNormalCube();
    }

    private boolean isOpenBlockSpace(BlockPos blockPos) {
        return this.isOpenBlockSpace(blockPos.getX(), blockPos.getY(), blockPos.getZ());
    }

    @Override
    public void setSprinting(boolean bl) {
        super.setSprinting(bl);
        this.sprintingTicksLeft = bl ? 600 : 0;
    }

    public void setXPStats(float f2, int n, int n2) {
        this.experience = f2;
        this.experienceTotal = n;
        this.experienceLevel = n2;
    }

    @Override
    public void addChatMessage(IChatComponent iChatComponent) {
        this.mc.ingameGUI.getChatGUI().printChatMessage(iChatComponent);
    }

    @Override
    public boolean canCommandSenderUseCommand(int n, String string) {
        return n <= 0;
    }

    @Override
    public BlockPos getPosition() {
        return new BlockPos(this.posX + 0.5, this.posY + 0.5, this.posZ + 0.5);
    }

    @Override
    public void playSound(String string, float f2, float f3) {
        this.worldObj.playSound(this.posX, this.posY, this.posZ, string, f2, f3, false);
    }

    @Override
    public boolean isServerWorld() {
        return true;
    }

    public boolean isRidingHorse() {
        return this.ridingEntity != null && this.ridingEntity instanceof EntityHorse && ((EntityHorse)this.ridingEntity).isHorseSaddled();
    }

    public float getHorseJumpPower() {
        return this.horseJumpPower;
    }

    @Override
    public void openEditSign(TileEntitySign tileEntitySign) {
        this.mc.displayGuiScreen(new GuiEditSign(tileEntitySign));
    }

    @Override
    public void openEditCommandBlock(CommandBlockLogic commandBlockLogic) {
        this.mc.displayGuiScreen(new GuiCommandBlock(commandBlockLogic));
    }

    @Override
    public void displayGUIBook(ItemStack itemStack) {
        Item item = itemStack.getItem();
        if (item == Items.writable_book) {
            this.mc.displayGuiScreen(new GuiScreenBook(this, itemStack, true));
        }
    }

    @Override
    public void displayGUIChest(IInventory iInventory) {
        String string;
        String string2 = string = iInventory instanceof IInteractionObject ? ((IInteractionObject)((Object)iInventory)).getGuiID() : "minecraft:container";
        if ("minecraft:chest".equals(string)) {
            this.mc.displayGuiScreen(new GuiChest(this.inventory, iInventory));
        } else if ("minecraft:hopper".equals(string)) {
            this.mc.displayGuiScreen(new GuiHopper(this.inventory, iInventory));
        } else if ("minecraft:furnace".equals(string)) {
            this.mc.displayGuiScreen(new GuiFurnace(this.inventory, iInventory));
        } else if ("minecraft:brewing_stand".equals(string)) {
            this.mc.displayGuiScreen(new GuiBrewingStand(this.inventory, iInventory));
        } else if ("minecraft:beacon".equals(string)) {
            this.mc.displayGuiScreen(new GuiBeacon(this.inventory, iInventory));
        } else if (!"minecraft:dispenser".equals(string) && !"minecraft:dropper".equals(string)) {
            this.mc.displayGuiScreen(new GuiChest(this.inventory, iInventory));
        } else {
            this.mc.displayGuiScreen(new GuiDispenser(this.inventory, iInventory));
        }
    }

    @Override
    public void displayGUIHorse(EntityHorse entityHorse, IInventory iInventory) {
        this.mc.displayGuiScreen(new GuiScreenHorseInventory(this.inventory, iInventory, entityHorse));
    }

    @Override
    public void displayGui(IInteractionObject iInteractionObject) {
        String string = iInteractionObject.getGuiID();
        if ("minecraft:crafting_table".equals(string)) {
            this.mc.displayGuiScreen(new GuiCrafting(this.inventory, this.worldObj));
        } else if ("minecraft:enchanting_table".equals(string)) {
            this.mc.displayGuiScreen(new GuiEnchantment(this.inventory, this.worldObj, iInteractionObject));
        } else if ("minecraft:anvil".equals(string)) {
            this.mc.displayGuiScreen(new GuiRepair(this.inventory, this.worldObj));
        }
    }

    @Override
    public void displayVillagerTradeGui(IMerchant iMerchant) {
        this.mc.displayGuiScreen(new GuiMerchant(this.inventory, iMerchant, this.worldObj));
    }

    @Override
    public void onCriticalHit(Entity entity) {
        this.mc.effectRenderer.emitParticleAtEntity(entity, EnumParticleTypes.CRIT);
    }

    @Override
    public void onEnchantmentCritical(Entity entity) {
        this.mc.effectRenderer.emitParticleAtEntity(entity, EnumParticleTypes.CRIT_MAGIC);
    }

    @Override
    public boolean isSneaking() {
        boolean bl = this.movementInput != null ? this.movementInput.sneak : false;
        return bl && !this.sleeping;
    }

    @Override
    public void updateEntityActionState() {
        super.updateEntityActionState();
        if (this.isCurrentViewEntity()) {
            this.moveStrafing = this.movementInput.moveStrafe;
            this.moveForward = this.movementInput.moveForward;
            this.isJumping = this.movementInput.jump;
            this.prevRenderArmYaw = this.renderArmYaw;
            this.prevRenderArmPitch = this.renderArmPitch;
            this.renderArmPitch = (float)((double)this.renderArmPitch + (double)(this.rotationPitch - this.renderArmPitch) * 0.5);
            this.renderArmYaw = (float)((double)this.renderArmYaw + (double)(this.rotationYaw - this.renderArmYaw) * 0.5);
        }
    }

    protected boolean isCurrentViewEntity() {
        return this.mc.getRenderViewEntity() == this;
    }

    @Override
    public void onLivingUpdate() {
        boolean bl;
        if (this.sprintingTicksLeft > 0) {
            --this.sprintingTicksLeft;
            if (this.sprintingTicksLeft == 0) {
                this.setSprinting(false);
            }
        }
        if (this.sprintToggleTimer > 0) {
            --this.sprintToggleTimer;
        }
        this.prevTimeInPortal = this.timeInPortal;
        if (this.inPortal) {
            if (this.mc.currentScreen != null && !this.mc.currentScreen.doesGuiPauseGame()) {
                this.mc.displayGuiScreen(null);
            }
            if (this.timeInPortal == 0.0f) {
                this.mc.getSoundHandler().playSound(PositionedSoundRecord.create(new ResourceLocation("portal.trigger"), this.rand.nextFloat() * 0.4f + 0.8f));
            }
            this.timeInPortal += 0.0125f;
            if (this.timeInPortal >= 1.0f) {
                this.timeInPortal = 1.0f;
            }
            this.inPortal = false;
        } else if (this.isPotionActive(Potion.confusion) && this.getActivePotionEffect(Potion.confusion).getDuration() > 60) {
            this.timeInPortal += 0.006666667f;
            if (this.timeInPortal > 1.0f) {
                this.timeInPortal = 1.0f;
            }
        } else {
            if (this.timeInPortal > 0.0f) {
                this.timeInPortal -= 0.05f;
            }
            if (this.timeInPortal < 0.0f) {
                this.timeInPortal = 0.0f;
            }
        }
        if (this.timeUntilPortal > 0) {
            --this.timeUntilPortal;
        }
        boolean bl2 = this.movementInput.jump;
        boolean bl3 = this.movementInput.sneak;
        float f2 = 0.8f;
        boolean bl4 = this.movementInput.moveForward >= f2;
        this.movementInput.updatePlayerMoveState();
        if (this.isUsingItem() && !this.isRiding()) {
            this.movementInput.moveStrafe *= 0.2f;
            this.movementInput.moveForward *= 0.2f;
            this.sprintToggleTimer = 0;
        }
        this.pushOutOfBlocks(this.posX - (double)this.width * 0.35, this.getEntityBoundingBox().minY + 0.5, this.posZ + (double)this.width * 0.35);
        this.pushOutOfBlocks(this.posX - (double)this.width * 0.35, this.getEntityBoundingBox().minY + 0.5, this.posZ - (double)this.width * 0.35);
        this.pushOutOfBlocks(this.posX + (double)this.width * 0.35, this.getEntityBoundingBox().minY + 0.5, this.posZ - (double)this.width * 0.35);
        this.pushOutOfBlocks(this.posX + (double)this.width * 0.35, this.getEntityBoundingBox().minY + 0.5, this.posZ + (double)this.width * 0.35);
        boolean bl5 = bl = (float)this.getFoodStats().getFoodLevel() > 6.0f || this.capabilities.allowFlying;
        if (this.onGround && !bl3 && !bl4 && this.movementInput.moveForward >= f2 && !this.isSprinting() && bl && !this.isUsingItem() && !this.isPotionActive(Potion.blindness)) {
            if (this.sprintToggleTimer <= 0 && !this.mc.gameSettings.keyBindSprint.isKeyDown()) {
                this.sprintToggleTimer = 7;
            } else {
                this.setSprinting(true);
            }
        }
        if (!this.isSprinting() && this.movementInput.moveForward >= f2 && bl && !this.isUsingItem() && !this.isPotionActive(Potion.blindness) && this.mc.gameSettings.keyBindSprint.isKeyDown()) {
            this.setSprinting(true);
        }
        if (this.isSprinting() && (this.movementInput.moveForward < f2 || this.isCollidedHorizontally || !bl)) {
            this.setSprinting(false);
        }
        if (this.capabilities.allowFlying) {
            if (this.mc.playerController.isSpectatorMode()) {
                if (!this.capabilities.isFlying) {
                    this.capabilities.isFlying = true;
                    this.sendPlayerAbilities();
                }
            } else if (!bl2 && this.movementInput.jump) {
                if (this.flyToggleTimer == 0) {
                    this.flyToggleTimer = 7;
                } else {
                    this.capabilities.isFlying = !this.capabilities.isFlying;
                    this.sendPlayerAbilities();
                    this.flyToggleTimer = 0;
                }
            }
        }
        if (this.capabilities.isFlying && this.isCurrentViewEntity()) {
            if (this.movementInput.sneak) {
                this.motionY -= (double)(this.capabilities.getFlySpeed() * 3.0f);
            }
            if (this.movementInput.jump) {
                this.motionY += (double)(this.capabilities.getFlySpeed() * 3.0f);
            }
        }
        if (this.isRidingHorse()) {
            if (this.horseJumpPowerCounter < 0) {
                ++this.horseJumpPowerCounter;
                if (this.horseJumpPowerCounter == 0) {
                    this.horseJumpPower = 0.0f;
                }
            }
            if (bl2 && !this.movementInput.jump) {
                this.horseJumpPowerCounter = -10;
                this.sendHorseJump();
            } else if (!bl2 && this.movementInput.jump) {
                this.horseJumpPowerCounter = 0;
                this.horseJumpPower = 0.0f;
            } else if (bl2) {
                ++this.horseJumpPowerCounter;
                this.horseJumpPower = this.horseJumpPowerCounter < 10 ? (float)this.horseJumpPowerCounter * 0.1f : 0.8f + 2.0f / (float)(this.horseJumpPowerCounter - 9) * 0.1f;
            }
        } else {
            this.horseJumpPower = 0.0f;
        }
        super.onLivingUpdate();
        if (this.onGround && this.capabilities.isFlying && !this.mc.playerController.isSpectatorMode()) {
            this.capabilities.isFlying = false;
            this.sendPlayerAbilities();
        }
        C04083_ait.bhD.a(this.getBadlionEntity(), this.posX, this.posY, this.posZ);
    }

    @Override
    public Vec3 getLook(float f2) {
        if (f2 == 1.0f) {
            return this.getVectorForRotation(this.rotationPitch, this.rotationYaw);
        }
        float f3 = this.prevRotationPitch + (this.rotationPitch - this.prevRotationPitch) * f2;
        float f4 = this.prevRotationYaw + (this.rotationYaw - this.prevRotationYaw) * f2;
        return this.getVectorForRotation(f3, f4);
    }

    @Override
    public void attackTargetEntityWithCurrentItem(Entity entity) {
        Wrapper.getInstance().getActiveModProfile().passEvent(new C05161_eK(entity.getBadlionEntity()));
        super.attackTargetEntityWithCurrentItem(entity);
    }

    @Override
    public boolean executeServersideAction() {
        return true;
    }
}

