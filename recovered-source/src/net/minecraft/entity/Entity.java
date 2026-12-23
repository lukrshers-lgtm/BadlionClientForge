/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity;

import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.Callable;
import net.badlion.a.C01934_MA;
import net.badlion.a.C01936_MC;
import net.badlion.a.C01987_NA;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03461_aOq;
import net.badlion.a.C03462_aOr;
import net.badlion.a.C03463_aOs;
import net.badlion.a.C03464_aOt;
import net.badlion.a.C03465_aOu;
import net.badlion.a.C03466_aOv;
import net.badlion.a.C03469_aOy;
import net.badlion.a.C03572_aQv;
import net.badlion.a.C05055_cK;
import net.badlion.a.C05125_db;
import net.badlion.a.C05627_n;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.util.C06955_ao;
import net.badlion.clientcommon.util.C06957_aq;
import net.badlion.clientcommon.util.C06978_bK;
import net.badlion.clientcommon.util.C06986_bS;
import net.minecraft.block.Block;
import net.minecraft.block.BlockFence;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.BlockWall;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.state.pattern.BlockPattern;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.command.CommandResultStats;
import net.minecraft.command.ICommandSender;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.EnchantmentProtection;
import net.minecraft.entity.DataWatcher;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntityFishHook;
import net.minecraft.entity.projectile.EntityPotion;
import net.minecraft.event.HoverEvent;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagDouble;
import net.minecraft.nbt.NBTTagFloat;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.ReportedException;
import net.minecraft.util.StatCollector;
import net.minecraft.util.Vec3;
import net.minecraft.world.Explosion;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;

public abstract class Entity
implements ICommandSender {
    private static final AxisAlignedBB ZERO_AABB = new AxisAlignedBB(0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
    private static int nextEntityID;
    private int entityId;
    public double renderDistanceWeight = 1.0;
    public boolean preventEntitySpawning;
    public Entity riddenByEntity;
    public Entity ridingEntity;
    public boolean forceSpawn;
    public World worldObj;
    public double prevPosX;
    public double prevPosY;
    public double prevPosZ;
    public double posX;
    public double posY;
    public double posZ;
    public double motionX;
    public double motionY;
    public double motionZ;
    public float rotationYaw;
    public float rotationPitch;
    public float prevRotationYaw;
    public float prevRotationPitch;
    public AxisAlignedBB boundingBox;
    public boolean onGround;
    public boolean isCollidedHorizontally;
    public boolean isCollidedVertically;
    public boolean isCollided;
    public boolean velocityChanged;
    protected boolean isInWeb;
    private boolean isOutsideBorder;
    public boolean isDead;
    public float width = 0.6f;
    public float height = 1.8f;
    public float prevDistanceWalkedModified;
    public float distanceWalkedModified;
    public float distanceWalkedOnStepModified;
    public float fallDistance;
    private int nextStepDistance = 1;
    public double lastTickPosX;
    public double lastTickPosY;
    public double lastTickPosZ;
    public float stepHeight;
    public boolean noClip;
    public float entityCollisionReduction;
    protected Random rand;
    public int ticksExisted;
    public int fireResistance = 1;
    private int fire;
    protected boolean inWater;
    public int hurtResistantTime;
    protected boolean firstUpdate = true;
    protected boolean isImmuneToFire;
    protected DataWatcher dataWatcher;
    private double entityRiderPitchDelta;
    private double entityRiderYawDelta;
    public boolean addedToChunk;
    public int chunkCoordX;
    public int chunkCoordY;
    public int chunkCoordZ;
    public int serverPosX;
    public int serverPosY;
    public int serverPosZ;
    public boolean ignoreFrustumCheck;
    public boolean isAirBorne;
    public int timeUntilPortal;
    protected boolean inPortal;
    protected int portalCounter;
    public int dimension;
    protected BlockPos lastPortalPos;
    protected Vec3 lastPortalVec;
    protected EnumFacing teleportDirection;
    private boolean invulnerable;
    protected UUID entityUniqueID;
    private final CommandResultStats cmdResultStats;
    private C02367_UJ badlionEntity;
    public final C01987_NA nameTagHolder = new C01987_NA();
    private Boolean visible = null;
    public IChatComponent cachedName;
    public String cachedFormattedName;
    public C02797_aCO nametagTextColor = null;
    public Render<?> render;
    private final BlockPos.MutableBlockPos mutablePos = new BlockPos.MutableBlockPos();
    private final AxisAlignedBB boundingBoxMirror = ZERO_AABB.copy();
    public final C06986_bS<IChatComponent> renderNameCache = new C06986_bS();
    public final C06955_ao<IChatComponent> rewriteCache = C05055_cK.eP();
    private final Vec3 lookVec = new Vec3(0.0, 0.0, 0.0);
    private final Vec3 positionVec = new Vec3(0.0, 0.0, 0.0);
    protected String uuidAsString;
    protected HoverEvent hoverEvent;
    public C01936_MC renderInstance;
    public boolean inFrustum;
    public C06978_bK cullingQuery;
    private C01934_MA<Float> lightCacheBrightness;
    private C01934_MA<Integer> lightCacheBrightnessRender;

    public int getEntityId() {
        return this.entityId;
    }

    public void setEntityId(int n) {
        this.entityId = n;
    }

    public void onKillCommand() {
        this.setDead();
    }

    public Entity(World world) {
        this.entityId = nextEntityID++;
        this.boundingBox = ZERO_AABB.copy();
        this.rand = new Random();
        this.entityUniqueID = MathHelper.getRandomUuid(this.rand);
        this.cmdResultStats = new CommandResultStats();
        this.worldObj = world;
        this.setPosition(0.0, 0.0, 0.0);
        if (world != null) {
            this.dimension = world.provider.getDimensionId();
        }
        this.dataWatcher = new DataWatcher(this);
        this.dataWatcher.addObject(0, (byte)0);
        this.dataWatcher.addObject(1, (short)300);
        this.dataWatcher.addObject(3, (byte)0);
        this.dataWatcher.addObject(2, "");
        this.dataWatcher.addObject(4, (byte)0);
        this.entityInit();
    }

    protected abstract void entityInit();

    public DataWatcher getDataWatcher() {
        return this.dataWatcher;
    }

    public boolean equals(Object object) {
        return object instanceof Entity ? ((Entity)object).entityId == this.entityId : false;
    }

    public int hashCode() {
        return this.entityId;
    }

    protected void preparePlayerToSpawn() {
        if (this.worldObj != null) {
            while (this.posY > 0.0 && this.posY < 256.0) {
                this.setPosition(this.posX, this.posY, this.posZ);
                if (!this.worldObj.hasCollidingBoundingBoxes(this, this.getEntityBoundingBox())) break;
                this.posY += 1.0;
            }
            this.motionZ = 0.0;
            this.motionY = 0.0;
            this.motionX = 0.0;
            this.rotationPitch = 0.0f;
        }
    }

    public void setDead() {
        this.isDead = true;
    }

    protected void setSize(float f2, float f3) {
        if (f2 != this.width || f3 != this.height) {
            float f4 = this.width;
            this.width = f2;
            this.height = f3;
            AxisAlignedBB axisAlignedBB = this.getEntityBoundingBox();
            axisAlignedBB.set(axisAlignedBB.minX, axisAlignedBB.minY, axisAlignedBB.minZ, axisAlignedBB.minX + (double)this.width, axisAlignedBB.minY + (double)this.height, axisAlignedBB.minZ + (double)this.width);
            if (this.width > f4 && !this.firstUpdate && !this.worldObj.isRemote) {
                this.moveEntity(f4 - this.width, 0.0, f4 - this.width);
            }
        }
    }

    protected void setRotation(float f2, float f3) {
        this.rotationYaw = f2 % 360.0f;
        this.rotationPitch = f3 % 360.0f;
    }

    public void setPosition(double d2, double d3, double d4) {
        this.posX = d2;
        this.posY = d3;
        this.posZ = d4;
        float f2 = this.width / 2.0f;
        float f3 = this.height;
        this.getEntityBoundingBox().set(d2 - (double)f2, d3, d4 - (double)f2, d2 + (double)f2, d3 + (double)f3, d4 + (double)f2);
    }

    public void setAngles(float f2, float f3) {
        float f4 = this.rotationPitch;
        float f5 = this.rotationYaw;
        this.rotationYaw = (float)((double)this.rotationYaw + (double)f2 * 0.15);
        this.rotationPitch = (float)((double)this.rotationPitch - (double)f3 * 0.15);
        this.rotationPitch = MathHelper.clamp_float(this.rotationPitch, -90.0f, 90.0f);
        this.prevRotationPitch += this.rotationPitch - f4;
        this.prevRotationYaw += this.rotationYaw - f5;
    }

    public void onUpdate() {
        this.onEntityUpdate();
    }

    public void onEntityUpdate() {
        this.worldObj.theProfiler.startSection("entityBaseTick");
        if (this.ridingEntity != null && this.ridingEntity.isDead) {
            this.ridingEntity = null;
        }
        this.prevDistanceWalkedModified = this.distanceWalkedModified;
        this.prevPosX = this.posX;
        this.prevPosY = this.posY;
        this.prevPosZ = this.posZ;
        this.prevRotationPitch = this.rotationPitch;
        this.prevRotationYaw = this.rotationYaw;
        if (!this.worldObj.isRemote && this.worldObj instanceof WorldServer) {
            this.worldObj.theProfiler.startSection("portal");
            MinecraftServer minecraftServer = ((WorldServer)this.worldObj).getMinecraftServer();
            int n = this.getMaxInPortalTime();
            if (this.inPortal) {
                if (minecraftServer.getAllowNether()) {
                    if (this.ridingEntity == null && this.portalCounter++ >= n) {
                        this.portalCounter = n;
                        this.timeUntilPortal = this.getPortalCooldown();
                        int n2 = this.worldObj.provider.getDimensionId() == -1 ? 0 : -1;
                        this.travelToDimension(n2);
                    }
                    this.inPortal = false;
                }
            } else {
                if (this.portalCounter > 0) {
                    this.portalCounter -= 4;
                }
                if (this.portalCounter < 0) {
                    this.portalCounter = 0;
                }
            }
            if (this.timeUntilPortal > 0) {
                --this.timeUntilPortal;
            }
            this.worldObj.theProfiler.endSection();
        }
        this.spawnRunningParticles();
        this.handleWaterMovement();
        if (this.worldObj.isRemote) {
            this.fire = 0;
        } else if (this.fire > 0) {
            if (this.isImmuneToFire) {
                this.fire -= 4;
                if (this.fire < 0) {
                    this.fire = 0;
                }
            } else {
                if (this.fire % 20 == 0) {
                    this.attackEntityFrom(DamageSource.onFire, 1.0f);
                }
                --this.fire;
            }
        }
        if (this.isInLava()) {
            this.setOnFireFromLava();
            this.fallDistance *= 0.5f;
        }
        if (this.posY < -64.0) {
            this.kill();
        }
        if (!this.worldObj.isRemote) {
            this.setFlag(0, this.fire > 0);
        }
        this.firstUpdate = false;
        this.worldObj.theProfiler.endSection();
    }

    public int getMaxInPortalTime() {
        return 0;
    }

    protected void setOnFireFromLava() {
        if (!this.isImmuneToFire) {
            this.attackEntityFrom(DamageSource.lava, 4.0f);
            this.setFire(15);
        }
    }

    public void setFire(int n) {
        int n2 = n * 20;
        if (this.fire < (n2 = EnchantmentProtection.getFireTimeForEntity(this, n2))) {
            this.fire = n2;
        }
    }

    public void extinguish() {
        this.fire = 0;
    }

    protected void kill() {
        this.setDead();
    }

    public boolean isOffsetPositionInLiquid(double d2, double d3, double d4) {
        AxisAlignedBB axisAlignedBB = this.getBoundingBoxMirror().offsetThis(d2, d3, d4);
        return this.isLiquidPresentInAABB(axisAlignedBB);
    }

    private boolean isLiquidPresentInAABB(AxisAlignedBB axisAlignedBB) {
        return !this.worldObj.hasCollidingBoundingBoxes(this, axisAlignedBB) && !this.worldObj.isAnyLiquid(axisAlignedBB);
    }

    public void moveEntity(double d2, double d3, double d4) {
        if (Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getOptimizedEntityMovement().isTrue() && this.worldObj.isRemote && C05627_n.v(this)) {
            C05125_db.jO.a(d2, d3, d4, new C05627_n(this));
            return;
        }
        if (this.noClip) {
            this.getEntityBoundingBox().offsetThis(d2, d3, d4);
            this.resetPositionToBB();
        } else {
            Block block;
            Object object;
            Object object2;
            AxisAlignedBB axisAlignedBB;
            int n;
            boolean bl;
            this.worldObj.theProfiler.startSection("move");
            double d5 = this.posX;
            double d6 = this.posY;
            double d7 = this.posZ;
            if (this.isInWeb) {
                this.isInWeb = false;
                d2 *= 0.25;
                d3 *= (double)0.05f;
                d4 *= 0.25;
                this.motionX = 0.0;
                this.motionY = 0.0;
                this.motionZ = 0.0;
            }
            double d8 = d2;
            double d9 = d3;
            double d10 = d4;
            boolean bl2 = bl = this.onGround && this.isSneaking() && this instanceof EntityPlayer;
            if (bl) {
                double d11 = 0.05;
                while (d2 != 0.0 && !this.worldObj.hasCollidingBoundingBoxes(this, this.getBoundingBoxMirror().offsetThis(d2, -1.0, 0.0))) {
                    d2 = d2 < d11 && d2 >= -d11 ? 0.0 : (d2 > 0.0 ? (d2 -= d11) : (d2 += d11));
                    d8 = d2;
                }
                while (d4 != 0.0 && !this.worldObj.hasCollidingBoundingBoxes(this, this.getBoundingBoxMirror().offsetThis(0.0, -1.0, d4))) {
                    d4 = d4 < d11 && d4 >= -d11 ? 0.0 : (d4 > 0.0 ? (d4 -= d11) : (d4 += d11));
                    d10 = d4;
                }
                while (d2 != 0.0 && d4 != 0.0 && !this.worldObj.hasCollidingBoundingBoxes(this, this.getBoundingBoxMirror().offsetThis(d2, -1.0, d4))) {
                    d2 = d2 < d11 && d2 >= -d11 ? 0.0 : (d2 > 0.0 ? (d2 -= d11) : (d2 += d11));
                    d8 = d2;
                    d4 = d4 < d11 && d4 >= -d11 ? 0.0 : (d4 > 0.0 ? (d4 -= d11) : (d4 += d11));
                    d10 = d4;
                }
            }
            List<AxisAlignedBB> list = this.worldObj.getCollidingBoundingBoxes(this, this.getBoundingBoxMirror().addCoordThis(d2, d3, d4));
            AxisAlignedBB axisAlignedBB2 = this.getEntityBoundingBox();
            int n2 = list.size();
            for (n = 0; n < n2; ++n) {
                AxisAlignedBB axisAlignedBB3 = list.get(n);
                d3 = axisAlignedBB3.calculateYOffset(this.getEntityBoundingBox(), d3);
            }
            this.setEntityBoundingBox(this.getEntityBoundingBox().offset(0.0, d3, 0.0));
            n = this.onGround || d9 != d3 && d9 < 0.0 ? 1 : 0;
            int n3 = list.size();
            for (n2 = 0; n2 < n3; ++n2) {
                axisAlignedBB = list.get(n2);
                d2 = axisAlignedBB.calculateXOffset(this.getEntityBoundingBox(), d2);
            }
            this.getEntityBoundingBox().offsetThis(d2, 0.0, 0.0);
            n3 = list.size();
            for (n2 = 0; n2 < n3; ++n2) {
                axisAlignedBB = list.get(n2);
                d4 = axisAlignedBB.calculateZOffset(this.getEntityBoundingBox(), d4);
            }
            this.getEntityBoundingBox().offsetThis(0.0, 0.0, d4);
            if (this.stepHeight > 0.0f && n != 0 && (d8 != d2 || d10 != d4)) {
                double d12 = d2;
                double d13 = d3;
                double d14 = d4;
                object2 = this.getEntityBoundingBox();
                this.setEntityBoundingBox(axisAlignedBB2);
                d3 = this.stepHeight;
                object = this.worldObj.getCollidingBoundingBoxes(this, this.getBoundingBoxMirror().addCoordThis(d8, d3, d10));
                AxisAlignedBB axisAlignedBB4 = this.getEntityBoundingBox();
                AxisAlignedBB axisAlignedBB5 = axisAlignedBB4.addCoord(d8, 0.0, d10);
                double d15 = d3;
                int n4 = object.size();
                for (int i = 0; i < n4; ++i) {
                    AxisAlignedBB axisAlignedBB6 = object.get(i);
                    d15 = axisAlignedBB6.calculateYOffset(axisAlignedBB5, d15);
                }
                axisAlignedBB4 = axisAlignedBB4.offset(0.0, d15, 0.0);
                double d16 = d8;
                int n5 = object.size();
                for (int i = 0; i < n5; ++i) {
                    AxisAlignedBB axisAlignedBB7 = object.get(i);
                    d16 = axisAlignedBB7.calculateXOffset(axisAlignedBB4, d16);
                }
                axisAlignedBB4 = axisAlignedBB4.offsetThis(d16, 0.0, 0.0);
                double d17 = d10;
                int n6 = object.size();
                for (int i = 0; i < n6; ++i) {
                    AxisAlignedBB axisAlignedBB8 = object.get(i);
                    d17 = axisAlignedBB8.calculateZOffset(axisAlignedBB4, d17);
                }
                axisAlignedBB4 = axisAlignedBB4.offsetThis(0.0, 0.0, d17);
                AxisAlignedBB axisAlignedBB9 = this.getEntityBoundingBox();
                double d18 = d3;
                int n7 = object.size();
                for (int i = 0; i < n7; ++i) {
                    AxisAlignedBB axisAlignedBB10 = object.get(i);
                    d18 = axisAlignedBB10.calculateYOffset(axisAlignedBB9, d18);
                }
                axisAlignedBB9 = axisAlignedBB9.offset(0.0, d18, 0.0);
                double d19 = d8;
                int n8 = object.size();
                for (int i = 0; i < n8; ++i) {
                    AxisAlignedBB axisAlignedBB11 = (AxisAlignedBB)object.get(i);
                    d19 = axisAlignedBB11.calculateXOffset(axisAlignedBB9, d19);
                }
                axisAlignedBB9 = axisAlignedBB9.offsetThis(d19, 0.0, 0.0);
                double d20 = d10;
                int n9 = object.size();
                for (int i = 0; i < n9; ++i) {
                    AxisAlignedBB axisAlignedBB12 = (AxisAlignedBB)object.get(i);
                    d20 = axisAlignedBB12.calculateZOffset(axisAlignedBB9, d20);
                }
                axisAlignedBB9 = axisAlignedBB9.offsetThis(0.0, 0.0, d20);
                double d21 = d16 * d16 + d17 * d17;
                double d22 = d19 * d19 + d20 * d20;
                if (d21 > d22) {
                    d2 = d16;
                    d4 = d17;
                    d3 = -d15;
                    this.setEntityBoundingBox(axisAlignedBB4);
                } else {
                    d2 = d19;
                    d4 = d20;
                    d3 = -d18;
                    this.setEntityBoundingBox(axisAlignedBB9);
                }
                int n10 = object.size();
                for (int i = 0; i < n10; ++i) {
                    AxisAlignedBB axisAlignedBB13 = (AxisAlignedBB)object.get(i);
                    d3 = axisAlignedBB13.calculateYOffset(this.getEntityBoundingBox(), d3);
                }
                this.getEntityBoundingBox().offsetThis(0.0, d3, 0.0);
                if (d12 * d12 + d14 * d14 >= d2 * d2 + d4 * d4) {
                    d2 = d12;
                    d3 = d13;
                    d4 = d14;
                    this.setEntityBoundingBox((AxisAlignedBB)object2);
                }
            }
            this.worldObj.theProfiler.endSection();
            this.worldObj.theProfiler.startSection("rest");
            this.resetPositionToBB();
            this.isCollidedHorizontally = d8 != d2 || d10 != d4;
            this.isCollidedVertically = d9 != d3;
            this.onGround = this.isCollidedVertically && d9 < 0.0;
            this.isCollided = this.isCollidedHorizontally || this.isCollidedVertically;
            int n11 = MathHelper.floor_double(this.posX);
            n3 = MathHelper.floor_double(this.posY - (double)0.2f);
            int n12 = MathHelper.floor_double(this.posZ);
            Block block2 = this.worldObj.getBlockState(n11, n3, n12).getBlock();
            if (block2.getMaterial() == Material.air && ((block = this.worldObj.getBlockState(n11, n3 - 1, n12).getBlock()) instanceof BlockFence || block instanceof BlockWall || block instanceof BlockFenceGate)) {
                block2 = block;
                --n3;
            }
            BlockPos.MutableBlockPos mutableBlockPos = this.mutablePos;
            mutableBlockPos.set(n11, n3, n12);
            this.updateFallState(d3, this.onGround, block2, mutableBlockPos);
            if (d8 != d2) {
                this.motionX = 0.0;
            }
            if (d10 != d4) {
                this.motionZ = 0.0;
            }
            if (d9 != d3) {
                block2.onLanded(this.worldObj, this);
            }
            if (this.canTriggerWalking() && !bl && this.ridingEntity == null) {
                double d23 = this.posX - d5;
                double d24 = this.posY - d6;
                double d25 = this.posZ - d7;
                if (block2 != Blocks.ladder) {
                    d24 = 0.0;
                }
                if (block2 != null && this.onGround) {
                    block2.onEntityCollidedWithBlock(this.worldObj, mutableBlockPos, this);
                }
                this.distanceWalkedModified = (float)((double)this.distanceWalkedModified + (double)MathHelper.sqrt_double(d23 * d23 + d25 * d25) * 0.6);
                this.distanceWalkedOnStepModified = (float)((double)this.distanceWalkedOnStepModified + (double)MathHelper.sqrt_double(d23 * d23 + d24 * d24 + d25 * d25) * 0.6);
                if (this.executeServersideAction() && this.distanceWalkedOnStepModified > (float)this.nextStepDistance && block2.getMaterial() != Material.air) {
                    this.nextStepDistance = (int)this.distanceWalkedOnStepModified + 1;
                    if (this.isInWater()) {
                        float f2 = MathHelper.sqrt_double(this.motionX * this.motionX * (double)0.2f + this.motionY * this.motionY + this.motionZ * this.motionZ * (double)0.2f) * 0.35f;
                        if (f2 > 1.0f) {
                            f2 = 1.0f;
                        }
                        this.playSound(this.getSwimSound(), f2, 1.0f + (this.rand.nextFloat() - this.rand.nextFloat()) * 0.4f);
                    }
                    this.playStepSound(mutableBlockPos, block2);
                }
            }
            try {
                this.doBlockCollisions();
            }
            catch (Throwable throwable) {
                object2 = CrashReport.makeCrashReport(throwable, "Checking entity block collision");
                object = ((CrashReport)object2).makeCategory("Entity being checked for collision");
                this.addEntityCrashInfo((CrashReportCategory)object);
                throw new ReportedException((CrashReport)object2);
            }
            boolean bl3 = this.isWet();
            if (this.worldObj.isFlammableWithin(this.getBoundingBoxMirror().contractThis(0.001, 0.001, 0.001))) {
                this.dealFireDamage(1);
                if (!bl3) {
                    ++this.fire;
                    if (this.fire == 0) {
                        this.setFire(8);
                    }
                }
            } else if (this.fire <= 0) {
                this.fire = -this.fireResistance;
            }
            if (bl3 && this.fire > 0) {
                if (this.executeServersideAction()) {
                    this.playSound("random.fizz", 0.7f, 1.6f + (this.rand.nextFloat() - this.rand.nextFloat()) * 0.4f);
                }
                this.fire = -this.fireResistance;
            }
            this.worldObj.theProfiler.endSection();
        }
    }

    private void resetPositionToBB() {
        this.posX = (this.getEntityBoundingBox().minX + this.getEntityBoundingBox().maxX) / 2.0;
        this.posY = this.getEntityBoundingBox().minY;
        this.posZ = (this.getEntityBoundingBox().minZ + this.getEntityBoundingBox().maxZ) / 2.0;
    }

    public void badlionResetPositionToBB() {
        this.resetPositionToBB();
    }

    protected String getSwimSound() {
        return "game.neutral.swim";
    }

    protected void doBlockCollisions() {
        AxisAlignedBB axisAlignedBB = this.getEntityBoundingBox();
        int n = MathHelper.floor_double(axisAlignedBB.minX + 0.001);
        int n2 = MathHelper.floor_double(axisAlignedBB.minY + 0.001);
        int n3 = MathHelper.floor_double(axisAlignedBB.minZ + 0.001);
        int n4 = MathHelper.floor_double(axisAlignedBB.maxX - 0.001);
        int n5 = MathHelper.floor_double(axisAlignedBB.maxY - 0.001);
        int n6 = MathHelper.floor_double(axisAlignedBB.maxZ - 0.001);
        if (this.worldObj.isRemote || this.worldObj.isAreaLoaded(n, n2, n3, n4, n5, n6, true)) {
            BlockPos.MutableBlockPos mutableBlockPos = this.mutablePos;
            for (int i = n; i <= n4; ++i) {
                for (int j = n2; j <= n5; ++j) {
                    for (int k = n3; k <= n6; ++k) {
                        IBlockState iBlockState = this.worldObj.getBlockState(i, j, k);
                        mutableBlockPos.set(i, j, k);
                        try {
                            iBlockState.getBlock().onEntityCollidedWithBlock(this.worldObj, mutableBlockPos, iBlockState, this);
                            continue;
                        }
                        catch (Throwable throwable) {
                            CrashReport crashReport = CrashReport.makeCrashReport(throwable, "Colliding entity with block");
                            CrashReportCategory crashReportCategory = crashReport.makeCategory("Block being collided with");
                            CrashReportCategory.addBlockInfo(crashReportCategory, mutableBlockPos, iBlockState);
                            throw new ReportedException(crashReport);
                        }
                    }
                }
            }
        }
    }

    protected void playStepSound(BlockPos blockPos, Block block) {
        Block.SoundType soundType = block.stepSound;
        if (this.worldObj.getBlockState(blockPos.up()).getBlock() == Blocks.snow_layer) {
            soundType = Blocks.snow_layer.stepSound;
            this.playSound(soundType.getStepSound(), soundType.getVolume() * 0.15f, soundType.getFrequency());
        } else if (!block.getMaterial().isLiquid()) {
            this.playSound(soundType.getStepSound(), soundType.getVolume() * 0.15f, soundType.getFrequency());
        }
    }

    public void playSound(String string, float f2, float f3) {
        if (!this.isSilent()) {
            this.worldObj.playSoundAtEntity(this, string, f2, f3);
        }
    }

    public boolean isSilent() {
        return this.dataWatcher.getWatchableObjectByte(4) == 1;
    }

    public void setSilent(boolean bl) {
        this.dataWatcher.updateObject(4, (byte)(bl ? 1 : 0));
    }

    protected boolean canTriggerWalking() {
        return true;
    }

    protected void updateFallState(double d2, boolean bl, Block block, BlockPos blockPos) {
        if (bl) {
            if (this.fallDistance > 0.0f) {
                if (block != null) {
                    block.onFallenUpon(this.worldObj, blockPos, this, this.fallDistance);
                } else {
                    this.fall(this.fallDistance, 1.0f);
                }
                this.fallDistance = 0.0f;
            }
        } else if (d2 < 0.0) {
            this.fallDistance = (float)((double)this.fallDistance - d2);
        }
    }

    public AxisAlignedBB getCollisionBoundingBox() {
        return null;
    }

    protected void dealFireDamage(int n) {
        if (!this.isImmuneToFire) {
            this.attackEntityFrom(DamageSource.inFire, n);
        }
    }

    public final boolean isImmuneToFire() {
        return this.isImmuneToFire;
    }

    public void fall(float f2, float f3) {
        if (this.riddenByEntity != null) {
            this.riddenByEntity.fall(f2, f3);
        }
    }

    public boolean isWet() {
        if (this.inWater) {
            return true;
        }
        int n = MathHelper.floor_double(this.posX);
        int n2 = MathHelper.floor_double(this.posZ);
        BlockPos.MutableBlockPos mutableBlockPos = this.mutablePos;
        double d2 = this.posY;
        return this.worldObj.isRainingAt(mutableBlockPos.set(n, MathHelper.floor_double(d2), n2)) || this.worldObj.isRainingAt(mutableBlockPos.set(n, MathHelper.floor_double(d2 + (double)this.height), n2));
    }

    public boolean isInWater() {
        return this.inWater;
    }

    public boolean handleWaterMovement() {
        if (this.worldObj.handleMaterialAcceleration(this.getBoundingBoxMirror().expandThis(0.0, -0.4f, 0.0).contractThis(0.001, 0.001, 0.001), Material.water, this)) {
            if (!this.inWater && !this.firstUpdate) {
                this.resetHeight();
            }
            this.fallDistance = 0.0f;
            this.inWater = true;
            this.fire = 0;
        } else {
            this.inWater = false;
        }
        return this.inWater;
    }

    protected void resetHeight() {
        float f2;
        float f3;
        float f4 = MathHelper.sqrt_double(this.motionX * this.motionX * (double)0.2f + this.motionY * this.motionY + this.motionZ * this.motionZ * (double)0.2f) * 0.2f;
        if (f4 > 1.0f) {
            f4 = 1.0f;
        }
        this.playSound(this.getSplashSound(), f4, 1.0f + (this.rand.nextFloat() - this.rand.nextFloat()) * 0.4f);
        float f5 = MathHelper.floor_double(this.getEntityBoundingBox().minY);
        int n = 0;
        while ((float)n < 1.0f + this.width * 20.0f) {
            f3 = (this.rand.nextFloat() * 2.0f - 1.0f) * this.width;
            f2 = (this.rand.nextFloat() * 2.0f - 1.0f) * this.width;
            this.worldObj.spawnParticle(EnumParticleTypes.WATER_BUBBLE, this.posX + (double)f3, (double)(f5 + 1.0f), this.posZ + (double)f2, this.motionX, this.motionY - (double)(this.rand.nextFloat() * 0.2f), this.motionZ, new int[0]);
            ++n;
        }
        n = 0;
        while ((float)n < 1.0f + this.width * 20.0f) {
            f3 = (this.rand.nextFloat() * 2.0f - 1.0f) * this.width;
            f2 = (this.rand.nextFloat() * 2.0f - 1.0f) * this.width;
            this.worldObj.spawnParticle(EnumParticleTypes.WATER_SPLASH, this.posX + (double)f3, (double)(f5 + 1.0f), this.posZ + (double)f2, this.motionX, this.motionY, this.motionZ, new int[0]);
            ++n;
        }
    }

    public void spawnRunningParticles() {
        if (this.isSprinting() && !this.isInWater()) {
            this.createRunningParticles();
        }
    }

    protected void createRunningParticles() {
        int n;
        int n2;
        int n3 = MathHelper.floor_double(this.posX);
        IBlockState iBlockState = this.worldObj.getBlockState(n3, n2 = MathHelper.floor_double(this.posY - (double)0.2f), n = MathHelper.floor_double(this.posZ));
        Block block = iBlockState.getBlock();
        if (block.getRenderType() != -1) {
            this.worldObj.spawnParticle(EnumParticleTypes.BLOCK_CRACK, this.posX + ((double)this.rand.nextFloat() - 0.5) * (double)this.width, this.getEntityBoundingBox().minY + 0.1, this.posZ + ((double)this.rand.nextFloat() - 0.5) * (double)this.width, -this.motionX * 4.0, 1.5, -this.motionZ * 4.0, Block.getStateId(iBlockState));
        }
    }

    protected String getSplashSound() {
        return "game.neutral.swim.splash";
    }

    public boolean isInsideOfMaterial(Material material) {
        double d2 = this.posY + (double)this.getEyeHeight();
        int n = MathHelper.floor_double(d2);
        IBlockState iBlockState = this.worldObj.getBlockState(MathHelper.floor_double(this.posX), n, MathHelper.floor_double(this.posZ));
        Block block = iBlockState.getBlock();
        if (block.getMaterial() == material) {
            float f2 = BlockLiquid.getLiquidHeightPercent(iBlockState.getBlock().getMetaFromState(iBlockState)) - 0.11111111f;
            float f3 = (float)(n + 1) - f2;
            boolean bl = d2 < (double)f3;
            return !bl && this instanceof EntityPlayer ? false : bl;
        }
        return false;
    }

    public boolean isInLava() {
        return this.worldObj.isMaterialInBB(this.getBoundingBoxMirror().expandThis(-0.1f, -0.4f, -0.1f), Material.lava);
    }

    public void moveFlying(float f2, float f3, float f4) {
        float f5 = f2 * f2 + f3 * f3;
        if (f5 >= 1.0E-4f) {
            if ((f5 = MathHelper.sqrt_float(f5)) < 1.0f) {
                f5 = 1.0f;
            }
            f5 = f4 / f5;
            float f6 = MathHelper.sin(this.rotationYaw * (float)Math.PI / 180.0f);
            float f7 = MathHelper.cos(this.rotationYaw * (float)Math.PI / 180.0f);
            this.motionX += (double)((f2 *= f5) * f7 - (f3 *= f5) * f6);
            this.motionZ += (double)(f3 * f7 + f2 * f6);
        }
    }

    public int getBrightnessForRender(float f2) {
        int n;
        if (this instanceof EntityFX && Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getDisableParticleLighting().booleanValue()) {
            return 0xF000F0;
        }
        if (Wrapper.getInstance().getActiveModProfile().getFullbright().useFullbright()) {
            return 0xF000F0;
        }
        int n2 = MathHelper.floor_double(this.posX);
        int n3 = MathHelper.floor_double(this.posY + (double)this.getEyeHeight());
        int n4 = MathHelper.floor_double(this.posZ);
        if (this.lightCacheBrightnessRender != null) {
            if (this.lightCacheBrightnessRender.G(n2, n3, n4)) {
                n = this.worldObj.isBlockLoaded(n2, n3, n4) ? this.worldObj.getCombinedLight(n2, n3, n4, 0) : 0;
                this.lightCacheBrightnessRender.b(n2, n3, n4, n);
            } else {
                return this.lightCacheBrightnessRender.Or();
            }
        }
        int n5 = n = this.worldObj.isBlockLoaded(n2, n3, n4) ? this.worldObj.getCombinedLight(n2, n3, n4, 0) : 0;
        if (this.lightCacheBrightnessRender == null) {
            this.lightCacheBrightnessRender = new C01934_MA<Integer>(n2, n3, n4, n);
        }
        return n;
    }

    public float getBrightness(float f2) {
        float f3;
        int n = MathHelper.floor_double(this.posX);
        int n2 = MathHelper.floor_double(this.posY + (double)this.getEyeHeight());
        int n3 = MathHelper.floor_double(this.posZ);
        if (this.lightCacheBrightness != null) {
            if (this.lightCacheBrightness.G(n, n2, n3)) {
                f3 = this.worldObj.isBlockLoaded(n, n2, n3) ? this.worldObj.getLightBrightness(n, n2, n3) : 0.0f;
                this.lightCacheBrightness.b(n, n2, n3, Float.valueOf(f3));
            } else {
                return this.lightCacheBrightness.Or().floatValue();
            }
        }
        float f4 = f3 = this.worldObj.isBlockLoaded(n, n2, n3) ? this.worldObj.getLightBrightness(n, n2, n3) : 0.0f;
        if (this.lightCacheBrightness == null) {
            this.lightCacheBrightness = new C01934_MA<Float>(n, n2, n3, Float.valueOf(f3));
        }
        return f3;
    }

    public void setWorld(World world) {
        this.worldObj = world;
    }

    public void setPositionAndRotation(double d2, double d3, double d4, float f2, float f3) {
        this.prevPosX = this.posX = d2;
        this.prevPosY = this.posY = d3;
        this.prevPosZ = this.posZ = d4;
        this.prevRotationYaw = this.rotationYaw = f2;
        this.prevRotationPitch = this.rotationPitch = f3;
        double d5 = this.prevRotationYaw - f2;
        if (d5 < -180.0) {
            this.prevRotationYaw += 360.0f;
        }
        if (d5 >= 180.0) {
            this.prevRotationYaw -= 360.0f;
        }
        this.setPosition(this.posX, this.posY, this.posZ);
        this.setRotation(f2, f3);
    }

    public void moveToBlockPosAndAngles(BlockPos blockPos, float f2, float f3) {
        this.setLocationAndAngles((double)blockPos.getX() + 0.5, blockPos.getY(), (double)blockPos.getZ() + 0.5, f2, f3);
    }

    public void setLocationAndAngles(double d2, double d3, double d4, float f2, float f3) {
        this.prevPosX = this.posX = d2;
        this.lastTickPosX = this.posX;
        this.prevPosY = this.posY = d3;
        this.lastTickPosY = this.posY;
        this.prevPosZ = this.posZ = d4;
        this.lastTickPosZ = this.posZ;
        this.rotationYaw = f2;
        this.rotationPitch = f3;
        this.setPosition(this.posX, this.posY, this.posZ);
    }

    public float getDistanceToEntity(Entity entity) {
        float f2 = (float)(this.posX - entity.posX);
        float f3 = (float)(this.posY - entity.posY);
        float f4 = (float)(this.posZ - entity.posZ);
        return MathHelper.sqrt_float(f2 * f2 + f3 * f3 + f4 * f4);
    }

    public double getDistanceSq(double d2, double d3, double d4) {
        double d5 = this.posX - d2;
        double d6 = this.posY - d3;
        double d7 = this.posZ - d4;
        return d5 * d5 + d6 * d6 + d7 * d7;
    }

    public double getDistanceSq(BlockPos blockPos) {
        return blockPos.distanceSq(this.posX, this.posY, this.posZ);
    }

    public double getDistanceSqToCenter(BlockPos blockPos) {
        return blockPos.distanceSqToCenter(this.posX, this.posY, this.posZ);
    }

    public double getDistance(double d2, double d3, double d4) {
        double d5 = this.posX - d2;
        double d6 = this.posY - d3;
        double d7 = this.posZ - d4;
        return MathHelper.sqrt_double(d5 * d5 + d6 * d6 + d7 * d7);
    }

    public double getDistanceSqToEntity(Entity entity) {
        double d2 = this.posX - entity.posX;
        double d3 = this.posY - entity.posY;
        double d4 = this.posZ - entity.posZ;
        return d2 * d2 + d3 * d3 + d4 * d4;
    }

    public void onCollideWithPlayer(EntityPlayer entityPlayer) {
    }

    public void applyEntityCollision(Entity entity) {
        double d2;
        double d3;
        double d4;
        if (entity.riddenByEntity != this && entity.ridingEntity != this && !entity.noClip && !this.noClip && (d4 = MathHelper.abs_max(d3 = entity.posX - this.posX, d2 = entity.posZ - this.posZ)) >= (double)0.01f) {
            d4 = MathHelper.sqrt_double(d4);
            d3 /= d4;
            d2 /= d4;
            double d5 = 1.0 / d4;
            if (d5 > 1.0) {
                d5 = 1.0;
            }
            d3 *= d5;
            d2 *= d5;
            d3 *= (double)0.05f;
            d2 *= (double)0.05f;
            d3 *= (double)(1.0f - this.entityCollisionReduction);
            d2 *= (double)(1.0f - this.entityCollisionReduction);
            if (this.riddenByEntity == null) {
                this.addVelocity(-d3, 0.0, -d2);
            }
            if (entity.riddenByEntity == null) {
                entity.addVelocity(d3, 0.0, d2);
            }
        }
    }

    public void addVelocity(double d2, double d3, double d4) {
        this.motionX += d2;
        this.motionY += d3;
        this.motionZ += d4;
        this.isAirBorne = true;
    }

    protected void setBeenAttacked() {
        this.velocityChanged = true;
    }

    public boolean attackEntityFrom(DamageSource damageSource, float f2) {
        if (this.isEntityInvulnerable(damageSource)) {
            return false;
        }
        this.setBeenAttacked();
        return false;
    }

    public Vec3 getLook(float f2) {
        if (f2 == 1.0f) {
            return this.getVectorForRotation(this.rotationPitch, this.rotationYaw);
        }
        float f3 = this.prevRotationPitch + (this.rotationPitch - this.prevRotationPitch) * f2;
        float f4 = this.prevRotationYaw + (this.rotationYaw - this.prevRotationYaw) * f2;
        return this.getVectorForRotation(f3, f4);
    }

    protected final Vec3 getVectorForRotation(float f2, float f3) {
        float f4 = MathHelper.cos(-f3 * ((float)Math.PI / 180) - (float)Math.PI);
        float f5 = MathHelper.sin(-f3 * ((float)Math.PI / 180) - (float)Math.PI);
        float f6 = -MathHelper.cos(-f2 * ((float)Math.PI / 180));
        float f7 = MathHelper.sin(-f2 * ((float)Math.PI / 180));
        Vec3 vec3 = this.lookVec;
        vec3.xCoord = f5 * f6;
        vec3.yCoord = f7;
        vec3.zCoord = f4 * f6;
        return vec3;
    }

    public Vec3 getPositionEyes(float f2) {
        if (f2 == 1.0f) {
            return this.positionVec.set(this.posX, this.posY + (double)this.getEyeHeight(), this.posZ);
        }
        double d2 = this.prevPosX + (this.posX - this.prevPosX) * (double)f2;
        double d3 = this.prevPosY + (this.posY - this.prevPosY) * (double)f2 + (double)this.getEyeHeight();
        double d4 = this.prevPosZ + (this.posZ - this.prevPosZ) * (double)f2;
        return this.positionVec.set(d2, d3, d4);
    }

    public MovingObjectPosition rayTrace(double d2, float f2) {
        Vec3 vec3 = this.getPositionEyes(f2);
        Vec3 vec32 = this.getLook(f2);
        Vec3 vec33 = vec3.addVector(vec32.xCoord * d2, vec32.yCoord * d2, vec32.zCoord * d2);
        return this.worldObj.rayTraceBlocks(vec3, vec33, false, false, true);
    }

    public boolean canBeCollidedWith() {
        return false;
    }

    public boolean canBePushed() {
        return false;
    }

    public void addToPlayerScore(Entity entity, int n) {
    }

    public boolean isInRangeToRender3d(double d2, double d3, double d4) {
        double d5 = this.posX - d2;
        double d6 = this.posY - d3;
        double d7 = this.posZ - d4;
        double d8 = d5 * d5 + d6 * d6 + d7 * d7;
        return this.isInRangeToRenderDist(d8);
    }

    public boolean isInRangeToRenderDist(double d2) {
        double d3 = this.getEntityBoundingBox().getAverageEdgeLength();
        if (Double.isNaN(d3)) {
            d3 = 1.0;
        }
        return d2 < (d3 = d3 * 64.0 * this.renderDistanceWeight * C06957_aq.aj(this.getBadlionEntity())) * d3;
    }

    public boolean writeMountToNBT(NBTTagCompound nBTTagCompound) {
        String string = this.getEntityString();
        if (!this.isDead && string != null) {
            nBTTagCompound.setString("id", string);
            this.writeToNBT(nBTTagCompound);
            return true;
        }
        return false;
    }

    public boolean writeToNBTOptional(NBTTagCompound nBTTagCompound) {
        String string = this.getEntityString();
        if (!this.isDead && string != null && this.riddenByEntity == null) {
            nBTTagCompound.setString("id", string);
            this.writeToNBT(nBTTagCompound);
            return true;
        }
        return false;
    }

    public void writeToNBT(NBTTagCompound nBTTagCompound) {
        try {
            NBTTagCompound nBTTagCompound2;
            nBTTagCompound.setTag("Pos", this.newDoubleNBTList(this.posX, this.posY, this.posZ));
            nBTTagCompound.setTag("Motion", this.newDoubleNBTList(this.motionX, this.motionY, this.motionZ));
            nBTTagCompound.setTag("Rotation", this.newFloatNBTList(this.rotationYaw, this.rotationPitch));
            nBTTagCompound.setFloat("FallDistance", this.fallDistance);
            nBTTagCompound.setShort("Fire", (short)this.fire);
            nBTTagCompound.setShort("Air", (short)this.getAir());
            nBTTagCompound.setBoolean("OnGround", this.onGround);
            nBTTagCompound.setInteger("Dimension", this.dimension);
            nBTTagCompound.setBoolean("Invulnerable", this.invulnerable);
            nBTTagCompound.setInteger("PortalCooldown", this.timeUntilPortal);
            nBTTagCompound.setLong("UUIDMost", this.getUniqueID().getMostSignificantBits());
            nBTTagCompound.setLong("UUIDLeast", this.getUniqueID().getLeastSignificantBits());
            if (this.getCustomNameTag() != null && this.getCustomNameTag().length() > 0) {
                nBTTagCompound.setString("CustomName", this.getCustomNameTag());
                nBTTagCompound.setBoolean("CustomNameVisible", this.getAlwaysRenderNameTag());
            }
            this.cmdResultStats.writeStatsToNBT(nBTTagCompound);
            if (this.isSilent()) {
                nBTTagCompound.setBoolean("Silent", this.isSilent());
            }
            this.writeEntityToNBT(nBTTagCompound);
            if (this.ridingEntity != null && this.ridingEntity.writeMountToNBT(nBTTagCompound2 = new NBTTagCompound())) {
                nBTTagCompound.setTag("Riding", nBTTagCompound2);
            }
        }
        catch (Throwable throwable) {
            CrashReport crashReport = CrashReport.makeCrashReport(throwable, "Saving entity NBT");
            CrashReportCategory crashReportCategory = crashReport.makeCategory("Entity being saved");
            this.addEntityCrashInfo(crashReportCategory);
            throw new ReportedException(crashReport);
        }
    }

    public void readFromNBT(NBTTagCompound nBTTagCompound) {
        try {
            NBTTagList nBTTagList = nBTTagCompound.getTagList("Pos", 6);
            NBTTagList nBTTagList2 = nBTTagCompound.getTagList("Motion", 6);
            NBTTagList nBTTagList3 = nBTTagCompound.getTagList("Rotation", 5);
            this.motionX = nBTTagList2.getDoubleAt(0);
            this.motionY = nBTTagList2.getDoubleAt(1);
            this.motionZ = nBTTagList2.getDoubleAt(2);
            if (Math.abs(this.motionX) > 10.0) {
                this.motionX = 0.0;
            }
            if (Math.abs(this.motionY) > 10.0) {
                this.motionY = 0.0;
            }
            if (Math.abs(this.motionZ) > 10.0) {
                this.motionZ = 0.0;
            }
            this.lastTickPosX = this.posX = nBTTagList.getDoubleAt(0);
            this.prevPosX = this.posX;
            this.lastTickPosY = this.posY = nBTTagList.getDoubleAt(1);
            this.prevPosY = this.posY;
            this.lastTickPosZ = this.posZ = nBTTagList.getDoubleAt(2);
            this.prevPosZ = this.posZ;
            this.prevRotationYaw = this.rotationYaw = nBTTagList3.getFloatAt(0);
            this.prevRotationPitch = this.rotationPitch = nBTTagList3.getFloatAt(1);
            this.setRotationYawHead(this.rotationYaw);
            this.setRenderYawOffset(this.rotationYaw);
            this.fallDistance = nBTTagCompound.getFloat("FallDistance");
            this.fire = nBTTagCompound.getShort("Fire");
            this.setAir(nBTTagCompound.getShort("Air"));
            this.onGround = nBTTagCompound.getBoolean("OnGround");
            this.dimension = nBTTagCompound.getInteger("Dimension");
            this.invulnerable = nBTTagCompound.getBoolean("Invulnerable");
            this.timeUntilPortal = nBTTagCompound.getInteger("PortalCooldown");
            if (nBTTagCompound.hasKey("UUIDMost", 4) && nBTTagCompound.hasKey("UUIDLeast", 4)) {
                this.entityUniqueID = new UUID(nBTTagCompound.getLong("UUIDMost"), nBTTagCompound.getLong("UUIDLeast"));
            } else if (nBTTagCompound.hasKey("UUID", 8)) {
                this.entityUniqueID = UUID.fromString(nBTTagCompound.getString("UUID"));
            }
            this.uuidAsString = null;
            this.setPosition(this.posX, this.posY, this.posZ);
            this.setRotation(this.rotationYaw, this.rotationPitch);
            if (nBTTagCompound.hasKey("CustomName", 8) && nBTTagCompound.getString("CustomName").length() > 0) {
                this.setCustomNameTag(nBTTagCompound.getString("CustomName"));
            }
            this.setAlwaysRenderNameTag(nBTTagCompound.getBoolean("CustomNameVisible"));
            this.cmdResultStats.readStatsFromNBT(nBTTagCompound);
            this.setSilent(nBTTagCompound.getBoolean("Silent"));
            this.readEntityFromNBT(nBTTagCompound);
            if (this.shouldSetPosAfterLoading()) {
                this.setPosition(this.posX, this.posY, this.posZ);
            }
        }
        catch (Throwable throwable) {
            CrashReport crashReport = CrashReport.makeCrashReport(throwable, "Loading entity NBT");
            CrashReportCategory crashReportCategory = crashReport.makeCategory("Entity being loaded");
            this.addEntityCrashInfo(crashReportCategory);
            throw new ReportedException(crashReport);
        }
    }

    protected boolean shouldSetPosAfterLoading() {
        return true;
    }

    protected final String getEntityString() {
        return EntityList.getEntityString(this);
    }

    protected abstract void readEntityFromNBT(NBTTagCompound var1);

    protected abstract void writeEntityToNBT(NBTTagCompound var1);

    public void onChunkLoad() {
    }

    protected NBTTagList newDoubleNBTList(double ... dArray) {
        NBTTagList nBTTagList = new NBTTagList();
        for (double d2 : dArray) {
            nBTTagList.appendTag(new NBTTagDouble(d2));
        }
        return nBTTagList;
    }

    protected NBTTagList newFloatNBTList(float ... fArray) {
        NBTTagList nBTTagList = new NBTTagList();
        for (float f2 : fArray) {
            nBTTagList.appendTag(new NBTTagFloat(f2));
        }
        return nBTTagList;
    }

    public EntityItem dropItem(Item item, int n) {
        return this.dropItemWithOffset(item, n, 0.0f);
    }

    public EntityItem dropItemWithOffset(Item item, int n, float f2) {
        return this.entityDropItem(new ItemStack(item, n, 0), f2);
    }

    public EntityItem entityDropItem(ItemStack itemStack, float f2) {
        if (itemStack.stackSize != 0 && itemStack.getItem() != null) {
            EntityItem entityItem = new EntityItem(this.worldObj, this.posX, this.posY + (double)f2, this.posZ, itemStack);
            entityItem.setDefaultPickupDelay();
            this.worldObj.spawnEntityInWorld(entityItem);
            return entityItem;
        }
        return null;
    }

    public boolean isEntityAlive() {
        return !this.isDead;
    }

    public boolean isEntityInsideOpaqueBlock() {
        if (this.noClip) {
            return false;
        }
        int n = Integer.MIN_VALUE;
        int n2 = Integer.MIN_VALUE;
        int n3 = Integer.MIN_VALUE;
        double d2 = this.getEyeHeight();
        for (int i = 0; i < 8; ++i) {
            int n4 = MathHelper.floor_double(this.posY + (double)(((float)((i >> 0) % 2) - 0.5f) * 0.1f) + d2);
            int n5 = MathHelper.floor_double(this.posX + (double)(((float)((i >> 1) % 2) - 0.5f) * this.width * 0.8f));
            int n6 = MathHelper.floor_double(this.posZ + (double)(((float)((i >> 2) % 2) - 0.5f) * this.width * 0.8f));
            if (n == n5 && n2 == n4 && n3 == n6 || !this.worldObj.getBlockState(n = n5, n2 = n4, n3 = n6).getBlock().isVisuallyOpaque()) continue;
            return true;
        }
        return false;
    }

    public boolean interactFirst(EntityPlayer entityPlayer) {
        return false;
    }

    public AxisAlignedBB getCollisionBox(Entity entity) {
        return null;
    }

    public void updateRidden() {
        if (this.ridingEntity.isDead) {
            this.ridingEntity = null;
        } else {
            this.motionX = 0.0;
            this.motionY = 0.0;
            this.motionZ = 0.0;
            this.onUpdate();
            if (this.ridingEntity != null) {
                this.ridingEntity.updateRiderPosition();
                this.entityRiderYawDelta += (double)(this.ridingEntity.rotationYaw - this.ridingEntity.prevRotationYaw);
                this.entityRiderPitchDelta += (double)(this.ridingEntity.rotationPitch - this.ridingEntity.prevRotationPitch);
                while (this.entityRiderYawDelta >= 180.0) {
                    this.entityRiderYawDelta -= 360.0;
                }
                while (this.entityRiderYawDelta < -180.0) {
                    this.entityRiderYawDelta += 360.0;
                }
                while (this.entityRiderPitchDelta >= 180.0) {
                    this.entityRiderPitchDelta -= 360.0;
                }
                while (this.entityRiderPitchDelta < -180.0) {
                    this.entityRiderPitchDelta += 360.0;
                }
                double d2 = this.entityRiderYawDelta * 0.5;
                double d3 = this.entityRiderPitchDelta * 0.5;
                float f2 = 10.0f;
                if (d2 > (double)f2) {
                    d2 = f2;
                }
                if (d2 < (double)(-f2)) {
                    d2 = -f2;
                }
                if (d3 > (double)f2) {
                    d3 = f2;
                }
                if (d3 < (double)(-f2)) {
                    d3 = -f2;
                }
                this.entityRiderYawDelta -= d2;
                this.entityRiderPitchDelta -= d3;
            }
        }
    }

    public void updateRiderPosition() {
        if (this.riddenByEntity != null) {
            this.riddenByEntity.setPosition(this.posX, this.posY + this.getMountedYOffset() + this.riddenByEntity.getYOffset(), this.posZ);
        }
    }

    public double getYOffset() {
        return 0.0;
    }

    public double getMountedYOffset() {
        return (double)this.height * 0.75;
    }

    public void mountEntity(Entity entity) {
        this.entityRiderPitchDelta = 0.0;
        this.entityRiderYawDelta = 0.0;
        if (entity == null) {
            if (this.ridingEntity != null) {
                this.setLocationAndAngles(this.ridingEntity.posX, this.ridingEntity.getEntityBoundingBox().minY + (double)this.ridingEntity.height, this.ridingEntity.posZ, this.rotationYaw, this.rotationPitch);
                this.ridingEntity.riddenByEntity = null;
            }
            this.ridingEntity = null;
        } else {
            if (this.ridingEntity != null) {
                this.ridingEntity.riddenByEntity = null;
            }
            if (entity != null) {
                Entity entity2 = entity.ridingEntity;
                while (entity2 != null) {
                    if (entity2 == this) {
                        return;
                    }
                    entity2 = entity2.ridingEntity;
                }
            }
            this.ridingEntity = entity;
            entity.riddenByEntity = this;
        }
    }

    public void setPositionAndRotation2(double d2, double d3, double d4, float f2, float f3, int n, boolean bl) {
        this.setPosition(d2, d3, d4);
        this.setRotation(f2, f3);
        List<AxisAlignedBB> list = this.worldObj.getCollidingBoundingBoxes(this, this.getBoundingBoxMirror().contractThis(0.03125, 0.0, 0.03125));
        if (!list.isEmpty()) {
            double d5 = 0.0;
            for (AxisAlignedBB axisAlignedBB : list) {
                if (!(axisAlignedBB.maxY > d5)) continue;
                d5 = axisAlignedBB.maxY;
            }
            this.setPosition(d2, d3 += d5 - this.getEntityBoundingBox().minY, d4);
        }
    }

    public float getCollisionBorderSize() {
        return 0.1f;
    }

    public Vec3 getLookVec() {
        return null;
    }

    public void setPortal(BlockPos blockPos) {
        if (this.timeUntilPortal > 0) {
            this.timeUntilPortal = this.getPortalCooldown();
        } else {
            if (!this.worldObj.isRemote && !blockPos.equals(this.lastPortalPos)) {
                this.lastPortalPos = blockPos;
                BlockPattern.PatternHelper patternHelper = Blocks.portal.func_181089_f(this.worldObj, blockPos);
                double d2 = patternHelper.getFinger().getAxis() == EnumFacing.Axis.X ? (double)patternHelper.getPos().getZ() : (double)patternHelper.getPos().getX();
                double d3 = patternHelper.getFinger().getAxis() == EnumFacing.Axis.X ? this.posZ : this.posX;
                d3 = Math.abs(MathHelper.func_181160_c(d3 - (double)(patternHelper.getFinger().rotateY().getAxisDirection() == EnumFacing.AxisDirection.NEGATIVE ? 1 : 0), d2, d2 - (double)patternHelper.func_181118_d()));
                double d4 = MathHelper.func_181160_c(this.posY - 1.0, patternHelper.getPos().getY(), patternHelper.getPos().getY() - patternHelper.func_181119_e());
                this.lastPortalVec = new Vec3(d3, d4, 0.0);
                this.teleportDirection = patternHelper.getFinger();
            }
            this.inPortal = true;
        }
    }

    public int getPortalCooldown() {
        return 300;
    }

    public void setVelocity(double d2, double d3, double d4) {
        this.motionX = d2;
        this.motionY = d3;
        this.motionZ = d4;
    }

    public void handleStatusUpdate(byte by) {
    }

    public void performHurtAnimation() {
    }

    public ItemStack[] getInventory() {
        return null;
    }

    public void setCurrentItemOrArmor(int n, ItemStack itemStack) {
    }

    public boolean isBurning() {
        boolean bl = this.worldObj != null && this.worldObj.isRemote;
        return !this.isImmuneToFire && (this.fire > 0 || bl && this.getFlag(0));
    }

    public boolean isRiding() {
        return this.ridingEntity != null;
    }

    public boolean isSneaking() {
        return this.getFlag(1);
    }

    public void setSneaking(boolean bl) {
        this.setFlag(1, bl);
    }

    public boolean isSprinting() {
        return this.getFlag(3);
    }

    public void setSprinting(boolean bl) {
        this.setFlag(3, bl);
    }

    public boolean isInvisible() {
        if (this.dataWatcher.hasObjectChanged() || this.visible == null) {
            this.visible = this.getFlag(5);
        }
        return this.visible;
    }

    public boolean isInvisibleToPlayer(EntityPlayer entityPlayer) {
        return entityPlayer.isSpectator() ? false : this.isInvisible();
    }

    public void setInvisible(boolean bl) {
        this.visible = bl;
        this.setFlag(5, bl);
    }

    public boolean isEating() {
        return this.getFlag(4);
    }

    public void setEating(boolean bl) {
        this.setFlag(4, bl);
    }

    protected boolean getFlag(int n) {
        return (this.dataWatcher.getWatchableObjectByte(0) & 1 << n) != 0;
    }

    protected void setFlag(int n, boolean bl) {
        byte by = this.dataWatcher.getWatchableObjectByte(0);
        if (bl) {
            this.dataWatcher.updateObject(0, (byte)(by | 1 << n));
        } else {
            this.dataWatcher.updateObject(0, (byte)(by & ~(1 << n)));
        }
    }

    public int getAir() {
        return this.dataWatcher.getWatchableObjectShort(1);
    }

    public void setAir(int n) {
        Short s = (Short)this.dataWatcher.getWatchedObject(1).getObject();
        short s2 = (short)n;
        if (s != s2) {
            this.dataWatcher.updateObject(1, s2);
        }
    }

    public void onStruckByLightning(EntityLightningBolt entityLightningBolt) {
        this.attackEntityFrom(DamageSource.lightningBolt, 5.0f);
        ++this.fire;
        if (this.fire == 0) {
            this.setFire(8);
        }
    }

    public void onKillEntity(EntityLivingBase entityLivingBase) {
    }

    protected boolean pushOutOfBlocks(double d2, double d3, double d4) {
        int n = MathHelper.floor_double(d2);
        int n2 = MathHelper.floor_double(d3);
        int n3 = MathHelper.floor_double(d4);
        double d5 = d2 - (double)n;
        double d6 = d3 - (double)n2;
        double d7 = d4 - (double)n3;
        BlockPos.MutableBlockPos mutableBlockPos = this.mutablePos.set(n, n2, n3);
        if (!this.worldObj.isBlockFullCube(mutableBlockPos) && !this.worldObj.hasCollisionBoxes(this.getEntityBoundingBox())) {
            return false;
        }
        int n4 = 3;
        double d8 = 9999.0;
        if (!this.worldObj.isBlockFullCube(mutableBlockPos.set(n - 1, n2, n3)) && d5 < d8) {
            d8 = d5;
            n4 = 0;
        }
        if (!this.worldObj.isBlockFullCube(mutableBlockPos.set(n + 1, n2, n3)) && 1.0 - d5 < d8) {
            d8 = 1.0 - d5;
            n4 = 1;
        }
        if (!this.worldObj.isBlockFullCube(mutableBlockPos.set(n, n2 + 1, n3)) && 1.0 - d6 < d8) {
            d8 = 1.0 - d6;
            n4 = 3;
        }
        if (!this.worldObj.isBlockFullCube(mutableBlockPos.set(n, n2, n3 - 1)) && d7 < d8) {
            d8 = d7;
            n4 = 4;
        }
        if (!this.worldObj.isBlockFullCube(mutableBlockPos.set(n, n2, n3 + 1)) && 1.0 - d7 < d8) {
            d8 = 1.0 - d7;
            n4 = 5;
        }
        float f2 = this.rand.nextFloat() * 0.2f + 0.1f;
        if (n4 == 0) {
            this.motionX = -f2;
        }
        if (n4 == 1) {
            this.motionX = f2;
        }
        if (n4 == 3) {
            this.motionY = f2;
        }
        if (n4 == 4) {
            this.motionZ = -f2;
        }
        if (n4 == 5) {
            this.motionZ = f2;
        }
        return true;
    }

    public void setInWeb() {
        this.isInWeb = true;
        this.fallDistance = 0.0f;
    }

    @Override
    public String getName() {
        if (this.hasCustomName()) {
            return this.getCustomNameTag();
        }
        String string = EntityList.getEntityString(this);
        if (string == null) {
            string = "generic";
        }
        return StatCollector.translateToLocal("entity." + string + ".name");
    }

    public Entity[] getParts() {
        return null;
    }

    public boolean isEntityEqual(Entity entity) {
        return this == entity;
    }

    public float getRotationYawHead() {
        return 0.0f;
    }

    public void setRotationYawHead(float f2) {
    }

    public void setRenderYawOffset(float f2) {
    }

    public boolean canAttackWithItem() {
        return true;
    }

    public boolean hitByEntity(Entity entity) {
        return false;
    }

    public String toString() {
        return String.format("%s['%s'/%d, l='%s', x=%.2f, y=%.2f, z=%.2f]", this.getClass().getSimpleName(), this.getName(), this.entityId, this.worldObj == null ? "~NULL~" : this.worldObj.getWorldInfo().getWorldName(), this.posX, this.posY, this.posZ);
    }

    public boolean isEntityInvulnerable(DamageSource damageSource) {
        return this.invulnerable && damageSource != DamageSource.outOfWorld && !damageSource.isCreativePlayer();
    }

    public void copyLocationAndAnglesFrom(Entity entity) {
        this.setLocationAndAngles(entity.posX, entity.posY, entity.posZ, entity.rotationYaw, entity.rotationPitch);
    }

    public void copyDataFromOld(Entity entity) {
        NBTTagCompound nBTTagCompound = new NBTTagCompound();
        entity.writeToNBT(nBTTagCompound);
        this.readFromNBT(nBTTagCompound);
        this.timeUntilPortal = entity.timeUntilPortal;
        this.lastPortalPos = entity.lastPortalPos;
        this.lastPortalVec = entity.lastPortalVec;
        this.teleportDirection = entity.teleportDirection;
    }

    public void travelToDimension(int n) {
        if (!this.worldObj.isRemote && !this.isDead) {
            this.worldObj.theProfiler.startSection("changeDimension");
            MinecraftServer minecraftServer = MinecraftServer.getServer();
            int n2 = this.dimension;
            WorldServer worldServer = minecraftServer.worldServerForDimension(n2);
            WorldServer worldServer2 = minecraftServer.worldServerForDimension(n);
            this.dimension = n;
            if (n2 == 1 && n == 1) {
                worldServer2 = minecraftServer.worldServerForDimension(0);
                this.dimension = 0;
            }
            this.worldObj.removeEntity(this);
            this.isDead = false;
            this.worldObj.theProfiler.startSection("reposition");
            minecraftServer.getConfigurationManager().transferEntityToWorld(this, n2, worldServer, worldServer2);
            this.worldObj.theProfiler.endStartSection("reloading");
            Entity entity = EntityList.createEntityByName(EntityList.getEntityString(this), worldServer2);
            if (entity != null) {
                entity.copyDataFromOld(this);
                if (n2 == 1 && n == 1) {
                    BlockPos blockPos = this.worldObj.getTopSolidOrLiquidBlock(worldServer2.getSpawnPoint());
                    entity.moveToBlockPosAndAngles(blockPos, entity.rotationYaw, entity.rotationPitch);
                }
                worldServer2.spawnEntityInWorld(entity);
            }
            this.isDead = true;
            this.worldObj.theProfiler.endSection();
            worldServer.resetUpdateEntityTick();
            worldServer2.resetUpdateEntityTick();
            this.worldObj.theProfiler.endSection();
        }
    }

    public float getExplosionResistance(Explosion explosion, World world, BlockPos blockPos, IBlockState iBlockState) {
        return iBlockState.getBlock().getExplosionResistance(this);
    }

    public boolean verifyExplosion(Explosion explosion, World world, BlockPos blockPos, IBlockState iBlockState, float f2) {
        return true;
    }

    public int getMaxFallHeight() {
        return 3;
    }

    public Vec3 func_181014_aG() {
        return this.lastPortalVec;
    }

    public EnumFacing getTeleportDirection() {
        return this.teleportDirection;
    }

    public boolean doesEntityNotTriggerPressurePlate() {
        return false;
    }

    public void addEntityCrashInfo(CrashReportCategory crashReportCategory) {
        crashReportCategory.addCrashSectionCallable("Entity Type", new Callable<String>(){

            @Override
            public String call() {
                return EntityList.getEntityString(Entity.this) + " (" + Entity.this.getClass().getCanonicalName() + ")";
            }

            @Override
            public /* synthetic */ Object call() {
                return this.call();
            }
        });
        crashReportCategory.addCrashSection("Entity ID", this.entityId);
        crashReportCategory.addCrashSectionCallable("Entity Name", new Callable<String>(){

            @Override
            public String call() {
                return Entity.this.getName();
            }

            @Override
            public /* synthetic */ Object call() {
                return this.call();
            }
        });
        crashReportCategory.addCrashSection("Entity's Exact location", String.format("%.2f, %.2f, %.2f", this.posX, this.posY, this.posZ));
        crashReportCategory.addCrashSection("Entity's Block location", CrashReportCategory.getCoordinateInfo(MathHelper.floor_double(this.posX), MathHelper.floor_double(this.posY), MathHelper.floor_double(this.posZ)));
        crashReportCategory.addCrashSection("Entity's Momentum", String.format("%.2f, %.2f, %.2f", this.motionX, this.motionY, this.motionZ));
        crashReportCategory.addCrashSectionCallable("Entity's Rider", new Callable<String>(){

            @Override
            public String call() {
                return Entity.this.riddenByEntity.toString();
            }

            @Override
            public /* synthetic */ Object call() {
                return this.call();
            }
        });
        crashReportCategory.addCrashSectionCallable("Entity's Vehicle", new Callable<String>(){

            @Override
            public String call() {
                return Entity.this.ridingEntity.toString();
            }

            @Override
            public /* synthetic */ Object call() {
                return this.call();
            }
        });
    }

    public boolean canRenderOnFire() {
        return this.isBurning();
    }

    public UUID getUniqueID() {
        return this.entityUniqueID;
    }

    public boolean isPushedByWater() {
        return true;
    }

    @Override
    public IChatComponent getDisplayName() {
        if (this.shouldResetNameCache()) {
            this.refreshDisplayNameCache();
            this.cachedFormattedName = null;
        }
        return this.cachedName;
    }

    public String getCachedFormattedName() {
        String string = this.cachedFormattedName;
        if (string == null) {
            this.cachedFormattedName = this.getDisplayName().getFormattedText();
            return this.cachedFormattedName;
        }
        return string;
    }

    protected boolean shouldResetNameCache() {
        return this.cachedName == null;
    }

    public void refreshDisplayNameCache() {
        this.cachedName = ((C03572_aQv)C02489_WZ.getComponentWithFormattingCodesFromParagraph(this.getName())).bJI();
        this.hoverEvent = null;
        this.cachedName.getChatStyle().setChatHoverEvent(this.getHoverEvent());
        this.cachedName.getChatStyle().setInsertion(this.getUuidAsString());
    }

    public void setCustomNameTag(String string) {
        this.dataWatcher.updateObject(2, string);
    }

    public String getCustomNameTag() {
        return this.dataWatcher.getWatchableObjectString(2);
    }

    public boolean hasCustomName() {
        return this.dataWatcher.getWatchableObjectString(2).length() > 0;
    }

    public void setAlwaysRenderNameTag(boolean bl) {
        this.dataWatcher.updateObject(3, (byte)(bl ? 1 : 0));
    }

    public boolean getAlwaysRenderNameTag() {
        return this.dataWatcher.getWatchableObjectByte(3) == 1;
    }

    public void setPositionAndUpdate(double d2, double d3, double d4) {
        this.setLocationAndAngles(d2, d3, d4, this.rotationYaw, this.rotationPitch);
    }

    public boolean getAlwaysRenderNameTagForRender() {
        return this.getAlwaysRenderNameTag();
    }

    public void onDataWatcherUpdate(int n) {
        if (n == 2) {
            this.cachedName = null;
            this.cachedFormattedName = null;
        }
    }

    public EnumFacing getHorizontalFacing() {
        return EnumFacing.getHorizontal(MathHelper.floor_double((double)(this.rotationYaw * 4.0f / 360.0f) + 0.5) & 3);
    }

    protected HoverEvent getHoverEvent() {
        HoverEvent hoverEvent = this.hoverEvent;
        if (hoverEvent != null) {
            return hoverEvent;
        }
        NBTTagCompound nBTTagCompound = new NBTTagCompound();
        String string = EntityList.getEntityString(this);
        nBTTagCompound.setString("id", this.getUuidAsString());
        if (string != null) {
            nBTTagCompound.setString("type", string);
        }
        nBTTagCompound.setString("name", this.getName());
        this.hoverEvent = new HoverEvent(HoverEvent.Action.SHOW_ENTITY, new ChatComponentText(nBTTagCompound.toString()));
        return this.hoverEvent;
    }

    public boolean isSpectatedByPlayer(EntityPlayerMP entityPlayerMP) {
        return true;
    }

    public AxisAlignedBB getEntityBoundingBox() {
        return this.boundingBox;
    }

    public void setEntityBoundingBox(AxisAlignedBB axisAlignedBB) {
        this.boundingBox = axisAlignedBB;
    }

    public float getEyeHeight() {
        return this.height * 0.85f;
    }

    public boolean isOutsideBorder() {
        return this.isOutsideBorder;
    }

    public void setOutsideBorder(boolean bl) {
        this.isOutsideBorder = bl;
    }

    public boolean replaceItemInInventory(int n, ItemStack itemStack) {
        return false;
    }

    @Override
    public void addChatMessage(IChatComponent iChatComponent) {
    }

    @Override
    public boolean canCommandSenderUseCommand(int n, String string) {
        return true;
    }

    @Override
    public BlockPos getPosition() {
        return new BlockPos(this.posX, this.posY + 0.5, this.posZ);
    }

    @Override
    public Vec3 getPositionVector() {
        return new Vec3(this.posX, this.posY, this.posZ);
    }

    @Override
    public World getEntityWorld() {
        return this.worldObj;
    }

    @Override
    public Entity getCommandSenderEntity() {
        return this;
    }

    @Override
    public boolean sendCommandFeedback() {
        return false;
    }

    @Override
    public void setCommandStat(CommandResultStats.Type type, int n) {
        this.cmdResultStats.setCommandStatScore(this, type, n);
    }

    public CommandResultStats getCommandStats() {
        return this.cmdResultStats;
    }

    public void setCommandStats(Entity entity) {
        this.cmdResultStats.addAllStats(entity.getCommandStats());
    }

    public NBTTagCompound getNBTTagCompound() {
        return null;
    }

    public void clientUpdateEntityNBT(NBTTagCompound nBTTagCompound) {
    }

    public boolean interactAt(EntityPlayer entityPlayer, Vec3 vec3) {
        return false;
    }

    public boolean isImmuneToExplosions() {
        return false;
    }

    protected void applyEnchantments(EntityLivingBase entityLivingBase, Entity entity) {
        if (entity instanceof EntityLivingBase) {
            EnchantmentHelper.applyThornEnchantments((EntityLivingBase)entity, entityLivingBase);
        }
        EnchantmentHelper.applyArthropodEnchantments(entityLivingBase, entity);
    }

    public C02367_UJ getBadlionEntity() {
        C02367_UJ c02367_UJ = this.badlionEntity;
        if (c02367_UJ == null) {
            this.setBadlionEntity();
            return this.badlionEntity;
        }
        return c02367_UJ;
    }

    private void setBadlionEntity() {
        C03462_aOr c03462_aOr = this instanceof EntityPlayer ? new C03466_aOv((EntityPlayer)this) : (this instanceof EntityLivingBase ? new C03465_aOu((EntityLivingBase)this) : (this instanceof EntityFX ? new C03463_aOs((EntityFX)this) : (this instanceof EntityArrow ? new C03461_aOq((EntityArrow)this) : (this instanceof EntityFishHook ? new C03464_aOt((EntityFishHook)this) : (this instanceof EntityPotion ? new C03469_aOy((EntityPotion)this) : new C03462_aOr(this))))));
        this.badlionEntity = c03462_aOr;
    }

    public AxisAlignedBB getBoundingBoxMirror() {
        return this.boundingBoxMirror.copyFrom(this.boundingBox);
    }

    public AxisAlignedBB getRawBoundingBoxMirror() {
        return this.boundingBoxMirror;
    }

    public boolean executeServersideAction() {
        return !this.worldObj.isRemote;
    }

    public String getUuidAsString() {
        String string = this.uuidAsString;
        if (string == null) {
            this.uuidAsString = this.entityUniqueID.toString();
            return this.uuidAsString;
        }
        return string;
    }
}

