/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Sets
 *  com.google.gson.JsonObject
 *  io.netty.buffer.Unpooled
 *  org.apache.commons.codec.digest.DigestUtils
 *  org.apache.logging.log4j.LogManager
 */
package net.badlion.a;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import com.google.gson.JsonObject;
import io.netty.buffer.Unpooled;
import java.io.File;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.locks.Lock;
import net.badlion.a.C03365_aN;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C03471_aP;
import net.badlion.a.C03896_afR;
import net.badlion.a.C05125_db;
import net.badlion.a.C05680_o;
import net.badlion.clientcommon.emotes.emotes.Emote;
import net.badlion.clientcommon.type.cosmetics.response.C06875_g;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityOtherPlayerMP;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.client.resources.FileResourcePack;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLeashKnot;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.entity.item.EntityEnderCrystal;
import net.minecraft.entity.item.EntityEnderEye;
import net.minecraft.entity.item.EntityEnderPearl;
import net.minecraft.entity.item.EntityExpBottle;
import net.minecraft.entity.item.EntityFallingBlock;
import net.minecraft.entity.item.EntityFireworkRocket;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.item.EntityPainting;
import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.passive.IAnimals;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntityEgg;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.entity.projectile.EntityFishHook;
import net.minecraft.entity.projectile.EntityPotion;
import net.minecraft.entity.projectile.EntitySmallFireball;
import net.minecraft.entity.projectile.EntitySnowball;
import net.minecraft.entity.projectile.EntityWitherSkull;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.network.play.server.S01PacketJoinGame;
import net.minecraft.network.play.server.S04PacketEntityEquipment;
import net.minecraft.network.play.server.S05PacketSpawnPosition;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.network.play.server.S09PacketHeldItemChange;
import net.minecraft.network.play.server.S0APacketUseBed;
import net.minecraft.network.play.server.S0CPacketSpawnPlayer;
import net.minecraft.network.play.server.S0EPacketSpawnObject;
import net.minecraft.network.play.server.S0FPacketSpawnMob;
import net.minecraft.network.play.server.S10PacketSpawnPainting;
import net.minecraft.network.play.server.S11PacketSpawnExperienceOrb;
import net.minecraft.network.play.server.S19PacketEntityHeadLook;
import net.minecraft.network.play.server.S1BPacketEntityAttach;
import net.minecraft.network.play.server.S1CPacketEntityMetadata;
import net.minecraft.network.play.server.S1DPacketEntityEffect;
import net.minecraft.network.play.server.S26PacketMapChunkBulk;
import net.minecraft.network.play.server.S38PacketPlayerListItem;
import net.minecraft.network.play.server.S39PacketPlayerAbilities;
import net.minecraft.network.play.server.S3BPacketScoreboardObjective;
import net.minecraft.network.play.server.S3CPacketUpdateScore;
import net.minecraft.network.play.server.S3DPacketDisplayScoreboard;
import net.minecraft.network.play.server.S3EPacketTeams;
import net.minecraft.network.play.server.S3FPacketCustomPayload;
import net.minecraft.network.play.server.S44PacketWorldBorder;
import net.minecraft.network.play.server.S48PacketResourcePackSend;
import net.minecraft.network.play.server.S49PacketUpdateEntityNBT;
import net.minecraft.potion.PotionEffect;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.WorldSettings;
import net.minecraft.world.chunk.Chunk;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.logging.log4j.LogManager;

public class C03418_aO
extends C03896_afR {
    private NetworkManager networkManager;
    private ItemStack fe;
    private ItemStack ff;
    private ItemStack fg;
    private ItemStack fh;
    private ItemStack fi;
    private World fj;

    public C03418_aO(C03471_aP c03471_aP) {
        super(c03471_aP);
    }

    @Override
    public void dE() {
        Packet<INetHandlerPlayClient> packet;
        if (this.networkManager == null || !this.networkManager.isChannelOpen() || !(this.networkManager.getNetHandler() instanceof NetHandlerPlayClient)) {
            return;
        }
        EntityPlayerSP entityPlayerSP = Minecraft.getMinecraft().thePlayer;
        PlayerControllerMP playerControllerMP = Minecraft.getMinecraft().playerController;
        WorldClient worldClient = Minecraft.getMinecraft().theWorld;
        NetHandlerPlayClient netHandlerPlayClient = (NetHandlerPlayClient)this.networkManager.getNetHandler();
        S01PacketJoinGame s01PacketJoinGame = new S01PacketJoinGame(entityPlayerSP.getEntityId(), playerControllerMP.getCurrentGameType(), worldClient.getWorldInfo().isHardcoreModeEnabled(), entityPlayerSP.dimension, Minecraft.getMinecraft().gameSettings.difficulty, netHandlerPlayClient.currentServerMaxPlayers, worldClient.getWorldType(), entityPlayerSP.hasReducedDebug());
        this.b(s01PacketJoinGame);
        String string = entityPlayerSP.getClientBrand();
        if (string != null) {
            packet = new S3FPacketCustomPayload("MC|Brand", new PacketBuffer(Unpooled.buffer()).writeString(string));
            this.b(packet);
        }
        packet = new S05PacketSpawnPosition(worldClient.getSpawnPoint());
        this.b(packet);
        S39PacketPlayerAbilities s39PacketPlayerAbilities = new S39PacketPlayerAbilities(entityPlayerSP.capabilities);
        this.b(s39PacketPlayerAbilities);
        S09PacketHeldItemChange s09PacketHeldItemChange = new S09PacketHeldItemChange(entityPlayerSP.inventory.currentItem);
        this.b(s09PacketHeldItemChange);
        S44PacketWorldBorder s44PacketWorldBorder = new S44PacketWorldBorder(worldClient.getWorldBorder(), S44PacketWorldBorder.Action.INITIALIZE);
        this.b(s44PacketWorldBorder);
        this.dG();
        S08PacketPlayerPosLook s08PacketPlayerPosLook = new S08PacketPlayerPosLook(entityPlayerSP.posX, entityPlayerSP.posY, entityPlayerSP.posZ, entityPlayerSP.rotationYaw, entityPlayerSP.rotationPitch, Collections.emptySet());
        this.b(s08PacketPlayerPosLook);
        LinkedList<Packet> linkedList = new LinkedList<Packet>();
        this.dF();
        this.fj = entityPlayerSP.getEntityWorld();
        this.a(entityPlayerSP, linkedList);
        this.b(linkedList);
        this.ayi();
        for (Packet object2 : linkedList) {
            this.b(object2);
        }
        Scoreboard scoreboard = worldClient.getScoreboard();
        this.b(scoreboard);
        IResourcePack iResourcePack = Minecraft.getMinecraft().getResourcePackRepository().getResourcePackInstance();
        if (iResourcePack instanceof FileResourcePack) {
            File file = ((FileResourcePack)iResourcePack).resourcePackFile;
            try {
                byte[] exception = Files.readAllBytes(file.toPath());
                String string2 = DigestUtils.shaHex((byte[])exception);
                this.b(new S48PacketResourcePackSend("~~replay~~", string2));
                this.jC.a(exception, string2);
            }
            catch (Exception exception) {
                C03896_afR.LOGGER.error("Could not save resource pack", (Throwable)exception);
            }
        }
    }

    public void dF() {
        if (Minecraft.getMinecraft().getNetHandler() == null) {
            return;
        }
        S38PacketPlayerListItem s38PacketPlayerListItem = new S38PacketPlayerListItem(S38PacketPlayerListItem.Action.ADD_PLAYER, new EntityPlayerMP[0]);
        Collection<NetworkPlayerInfo> collection = Minecraft.getMinecraft().getNetHandler().getPlayerInfoMap();
        for (NetworkPlayerInfo object : collection) {
            s38PacketPlayerListItem.players.add(new S38PacketPlayerListItem.AddPlayerData(object.getGameProfile(), object.getResponseTime(), object.getGameType(), object.getDisplayName()));
        }
        for (Entity entity : Minecraft.getMinecraft().theWorld.loadedEntityList) {
            if (!(entity instanceof EntityOtherPlayerMP)) continue;
            EntityOtherPlayerMP entityOtherPlayerMP = (EntityOtherPlayerMP)entity;
            s38PacketPlayerListItem.players.add(new S38PacketPlayerListItem.AddPlayerData(entityOtherPlayerMP.getGameProfile(), 0, WorldSettings.GameType.ADVENTURE, entity.getDisplayName()));
        }
        this.b(s38PacketPlayerListItem);
    }

    public void b(Scoreboard scoreboard) {
        HashSet hashSet = Sets.newHashSet();
        for (ScorePlayerTeam object : scoreboard.getTeams()) {
            this.b(new S3EPacketTeams(object, 0));
        }
        for (int i = 0; i < 19; ++i) {
            ScoreObjective scoreObjective = scoreboard.getObjectiveInDisplaySlot(i);
            if (scoreObjective == null || hashSet.contains(scoreObjective)) continue;
            for (Packet packet : this.a(scoreboard, scoreObjective)) {
                this.b(packet);
            }
            hashSet.add(scoreObjective);
        }
    }

    private List<Packet> a(Scoreboard scoreboard, ScoreObjective scoreObjective) {
        ArrayList arrayList = Lists.newArrayList();
        arrayList.add(new S3BPacketScoreboardObjective(scoreObjective, 0));
        for (int i = 0; i < 19; ++i) {
            if (scoreboard.getObjectiveInDisplaySlot(i) != scoreObjective) continue;
            arrayList.add(new S3DPacketDisplayScoreboard(i, scoreObjective));
        }
        for (Score score : scoreboard.getSortedScores(scoreObjective)) {
            arrayList.add(new S3CPacketUpdateScore(score));
        }
        return arrayList;
    }

    public void dG() {
        List<Chunk> list = Minecraft.getMinecraft().theWorld.clientChunkProvider.chunkListing;
        if (!list.isEmpty()) {
            S26PacketMapChunkBulk s26PacketMapChunkBulk = new S26PacketMapChunkBulk(list);
            this.b(s26PacketMapChunkBulk);
            for (Chunk chunk : list) {
                for (TileEntity tileEntity : chunk.getTileEntityMap().values()) {
                    Packet packet = tileEntity.getDescriptionPacket();
                    if (packet == null) continue;
                    this.b(packet);
                }
            }
        }
    }

    public void b(List<Packet> list) {
        List list2 = Minecraft.getMinecraft().theWorld.loadedEntityList;
        for (Entity entity : list2) {
            int n;
            Emote emote;
            C05680_o c05680_o;
            if (entity instanceof EntityPlayer && (c05680_o = ((EntityPlayer)entity).controller).cB() && (emote = c05680_o.co) != null && (n = C05125_db.getInstance().fk().ac(emote.id)) != -1) {
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("infinite", Boolean.valueOf(c05680_o.cn.pw));
                C05125_db.getInstance().fC().ayl().a(new C06875_g(entity.getUniqueID(), C03374_aNI.EMOTE, n).r(jsonObject).f(Float.valueOf(c05680_o.cn.pt)));
            }
            if (entity instanceof EntityPlayerSP) continue;
            LogManager.getLogger().info("Saving entity packets: " + entity.getClass().getName());
            this.a(entity, list);
        }
    }

    public void a(EntityPlayer entityPlayer, List<Packet> list) {
        if (!this.jC.isRecording()) {
            return;
        }
        this.a((Entity)entityPlayer, list);
    }

    public void b(Packet packet) {
        C05125_db.getInstance().fC().d(new C03365_aN(packet));
    }

    public void a(NetworkManager networkManager) {
        this.networkManager = networkManager;
    }

    private void a(Entity entity, List<Packet> list) {
        EntityPlayer entityPlayer;
        Object object;
        int n;
        NBTTagCompound nBTTagCompound;
        Packet packet = this.y(entity);
        this.b(packet);
        if (!entity.getDataWatcher().getIsBlank()) {
            this.b(new S1CPacketEntityMetadata(entity.getEntityId(), entity.getDataWatcher(), true));
        }
        if ((nBTTagCompound = entity.getNBTTagCompound()) != null) {
            this.b(new S49PacketUpdateEntityNBT(entity.getEntityId(), nBTTagCompound));
        }
        if (!(packet instanceof S0FPacketSpawnMob)) {
            // empty if block
        }
        if (entity.ridingEntity != null) {
            if (list != null) {
                list.add(new S1BPacketEntityAttach(0, entity, entity.ridingEntity));
            } else {
                this.b(new S1BPacketEntityAttach(0, entity, entity.ridingEntity));
            }
        }
        if (entity instanceof EntityLiving && ((EntityLiving)entity).getLeashedToEntity() != null) {
            if (list != null) {
                list.add(new S1BPacketEntityAttach(1, entity, ((EntityLiving)entity).getLeashedToEntity()));
            } else {
                this.b(new S1BPacketEntityAttach(1, entity, ((EntityLiving)entity).getLeashedToEntity()));
            }
        }
        if (entity instanceof EntityLivingBase) {
            for (n = 0; n < 5; ++n) {
                object = ((EntityLivingBase)entity).getEquipmentInSlot(n);
                if (object == null) continue;
                this.b(new S04PacketEntityEquipment(entity.getEntityId(), n, (ItemStack)object));
            }
        }
        if (entity instanceof EntityPlayer && (entityPlayer = (EntityPlayer)entity).isPlayerSleeping()) {
            this.b(new S0APacketUseBed(entityPlayer, new BlockPos(entity)));
        }
        if (entity instanceof EntityLivingBase) {
            EntityLivingBase entityLivingBase = (EntityLivingBase)entity;
            for (PotionEffect potionEffect : entityLivingBase.getActivePotionEffects()) {
                this.b(new S1DPacketEntityEffect(entity.getEntityId(), potionEffect));
            }
        }
        if (entity instanceof EntityPlayer) {
            n = MathHelper.floor_float(entity.rotationYaw * 256.0f / 360.0f);
            object = new S19PacketEntityHeadLook(entity, (byte)n);
            this.b((Packet)object);
        }
    }

    public Packet y(Entity entity) {
        if (entity.isDead) {
            LogManager.getLogger().warn("Fetching addPacket for removed entity");
        }
        if (entity instanceof EntityItem) {
            return new S0EPacketSpawnObject(entity, 2, 1);
        }
        if (entity instanceof EntityPlayer) {
            return new S0CPacketSpawnPlayer((EntityPlayer)entity);
        }
        if (entity instanceof EntityMinecart) {
            EntityMinecart entityMinecart = (EntityMinecart)entity;
            return new S0EPacketSpawnObject(entity, 10, entityMinecart.getMinecartType().getNetworkID());
        }
        if (entity instanceof EntityBoat) {
            return new S0EPacketSpawnObject(entity, 1);
        }
        if (entity instanceof IAnimals) {
            return new S0FPacketSpawnMob((EntityLivingBase)entity);
        }
        if (entity instanceof EntityFishHook) {
            EntityPlayer entityPlayer = ((EntityFishHook)entity).angler;
            return new S0EPacketSpawnObject(entity, 90, entityPlayer != null ? entityPlayer.getEntityId() : entity.getEntityId());
        }
        if (entity instanceof EntityArrow) {
            Entity entity2 = ((EntityArrow)entity).shootingEntity;
            return new S0EPacketSpawnObject(entity, 60, entity2 != null ? entity2.getEntityId() : entity.getEntityId());
        }
        if (entity instanceof EntitySnowball) {
            return new S0EPacketSpawnObject(entity, 61);
        }
        if (entity instanceof EntityPotion) {
            return new S0EPacketSpawnObject(entity, 73, ((EntityPotion)entity).getPotionDamage());
        }
        if (entity instanceof EntityExpBottle) {
            return new S0EPacketSpawnObject(entity, 75);
        }
        if (entity instanceof EntityEnderPearl) {
            return new S0EPacketSpawnObject(entity, 65);
        }
        if (entity instanceof EntityEnderEye) {
            return new S0EPacketSpawnObject(entity, 72);
        }
        if (entity instanceof EntityFireworkRocket) {
            return new S0EPacketSpawnObject(entity, 76);
        }
        if (entity instanceof EntityFireball) {
            EntityFireball entityFireball = (EntityFireball)entity;
            S0EPacketSpawnObject s0EPacketSpawnObject = null;
            int n = 63;
            if (entity instanceof EntitySmallFireball) {
                n = 64;
            } else if (entity instanceof EntityWitherSkull) {
                n = 66;
            }
            s0EPacketSpawnObject = entityFireball.shootingEntity != null ? new S0EPacketSpawnObject(entity, n, ((EntityFireball)entity).shootingEntity.getEntityId()) : new S0EPacketSpawnObject(entity, n, 0);
            s0EPacketSpawnObject.setSpeedX((int)(entityFireball.accelerationX * 8000.0));
            s0EPacketSpawnObject.setSpeedY((int)(entityFireball.accelerationY * 8000.0));
            s0EPacketSpawnObject.setSpeedZ((int)(entityFireball.accelerationZ * 8000.0));
            return s0EPacketSpawnObject;
        }
        if (entity instanceof EntityEgg) {
            return new S0EPacketSpawnObject(entity, 62);
        }
        if (entity instanceof EntityTNTPrimed) {
            return new S0EPacketSpawnObject(entity, 50);
        }
        if (entity instanceof EntityEnderCrystal) {
            return new S0EPacketSpawnObject(entity, 51);
        }
        if (entity instanceof EntityFallingBlock) {
            EntityFallingBlock entityFallingBlock = (EntityFallingBlock)entity;
            return new S0EPacketSpawnObject(entity, 70, Block.getStateId(entityFallingBlock.getBlock()));
        }
        if (entity instanceof EntityArmorStand) {
            return new S0EPacketSpawnObject(entity, 78);
        }
        if (entity instanceof EntityPainting) {
            return new S10PacketSpawnPainting((EntityPainting)entity);
        }
        if (entity instanceof EntityItemFrame) {
            EntityItemFrame entityItemFrame = (EntityItemFrame)entity;
            S0EPacketSpawnObject s0EPacketSpawnObject = new S0EPacketSpawnObject(entity, 71, entityItemFrame.facingDirection.getHorizontalIndex());
            BlockPos blockPos = entityItemFrame.getHangingPosition();
            s0EPacketSpawnObject.setX(MathHelper.floor_float(blockPos.getX() * 32));
            s0EPacketSpawnObject.setY(MathHelper.floor_float(blockPos.getY() * 32));
            s0EPacketSpawnObject.setZ(MathHelper.floor_float(blockPos.getZ() * 32));
            return s0EPacketSpawnObject;
        }
        if (entity instanceof EntityLeashKnot) {
            EntityLeashKnot entityLeashKnot = (EntityLeashKnot)entity;
            S0EPacketSpawnObject s0EPacketSpawnObject = new S0EPacketSpawnObject(entity, 77);
            BlockPos blockPos = entityLeashKnot.getHangingPosition();
            s0EPacketSpawnObject.setX(MathHelper.floor_float(blockPos.getX() * 32));
            s0EPacketSpawnObject.setY(MathHelper.floor_float(blockPos.getY() * 32));
            s0EPacketSpawnObject.setZ(MathHelper.floor_float(blockPos.getZ() * 32));
            return s0EPacketSpawnObject;
        }
        if (entity instanceof EntityXPOrb) {
            return new S11PacketSpawnExperienceOrb((EntityXPOrb)entity);
        }
        throw new IllegalArgumentException("Don't know how to add " + entity.getClass() + "!");
    }

    @Override
    public void tick() {
        EntityPlayerSP entityPlayerSP = Minecraft.getMinecraft().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        Lock lock = this.jC.ayt();
        lock.lock();
        try {
            if (entityPlayerSP.getEntityWorld() != this.fj) {
                this.fj = entityPlayerSP.getEntityWorld();
                this.a(entityPlayerSP, null);
            }
            if (entityPlayerSP.inventory.getCurrentItem() != this.fe) {
                this.fe = entityPlayerSP.inventory.getCurrentItem();
                this.b(new S04PacketEntityEquipment(entityPlayerSP.getEntityId(), 0, this.fe));
            }
            if (entityPlayerSP.inventory.armorInventory[0] != this.ff) {
                this.ff = entityPlayerSP.inventory.armorInventory[0];
                this.b(new S04PacketEntityEquipment(entityPlayerSP.getEntityId(), 1, this.ff));
            }
            if (entityPlayerSP.inventory.armorInventory[1] != this.fg) {
                this.fg = entityPlayerSP.inventory.armorInventory[1];
                this.b(new S04PacketEntityEquipment(entityPlayerSP.getEntityId(), 2, this.fg));
            }
            if (entityPlayerSP.inventory.armorInventory[2] != this.fh) {
                this.fh = entityPlayerSP.inventory.armorInventory[2];
                this.b(new S04PacketEntityEquipment(entityPlayerSP.getEntityId(), 3, this.fh));
            }
            if (entityPlayerSP.inventory.armorInventory[3] != this.fi) {
                this.fi = entityPlayerSP.inventory.armorInventory[3];
                this.b(new S04PacketEntityEquipment(entityPlayerSP.getEntityId(), 4, this.fi));
            }
        }
        finally {
            lock.unlock();
        }
    }
}

