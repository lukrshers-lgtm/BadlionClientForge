/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.tileentity;

import com.google.common.collect.Lists;
import java.util.List;
import net.badlion.a.C05125_db;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.StringUtils;
import net.minecraft.util.WeightedRandom;
import net.minecraft.world.World;

public abstract class MobSpawnerBaseLogic {
    private int spawnDelay = 20;
    private String mobID = "Pig";
    private final List<WeightedRandomMinecart> minecartToSpawn = Lists.newArrayList();
    private WeightedRandomMinecart randomEntity;
    private double mobRotation;
    private double prevMobRotation;
    private int minSpawnDelay = 200;
    private int maxSpawnDelay = 800;
    private int spawnCount = 4;
    private Entity cachedEntity;
    private int maxNearbyEntities = 6;
    private int activatingRangeFromPlayer = 16;
    private int spawnRange = 4;

    private String getEntityNameToSpawn() {
        if (this.getRandomEntity() == null) {
            if (this.mobID != null && this.mobID.equals("Minecart")) {
                this.mobID = "MinecartRideable";
            }
            return this.mobID;
        }
        return this.getRandomEntity().entityType;
    }

    public void setEntityName(String string) {
        this.mobID = string;
    }

    private boolean isActivated() {
        BlockPos blockPos = this.getSpawnerPosition();
        return this.getSpawnerWorld().isAnyPlayerWithinRangeAt((double)blockPos.getX() + 0.5, (double)blockPos.getY() + 0.5, (double)blockPos.getZ() + 0.5, this.activatingRangeFromPlayer);
    }

    public void updateSpawner() {
        if (this.isActivated()) {
            BlockPos blockPos = this.getSpawnerPosition();
            if (this.getSpawnerWorld().isRemote) {
                if (!C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getDisableSpawnerParticles().booleanValue()) {
                    double d2 = (float)blockPos.getX() + this.getSpawnerWorld().rand.nextFloat();
                    double d3 = (float)blockPos.getY() + this.getSpawnerWorld().rand.nextFloat();
                    double d4 = (float)blockPos.getZ() + this.getSpawnerWorld().rand.nextFloat();
                    this.getSpawnerWorld().spawnParticle(EnumParticleTypes.SMOKE_NORMAL, d2, d3, d4, 0.0, 0.0, 0.0, new int[0]);
                    this.getSpawnerWorld().spawnParticle(EnumParticleTypes.FLAME, d2, d3, d4, 0.0, 0.0, 0.0, new int[0]);
                }
                if (this.spawnDelay > 0) {
                    --this.spawnDelay;
                }
                this.prevMobRotation = this.mobRotation;
                this.mobRotation = (this.mobRotation + (double)(1000.0f / ((float)this.spawnDelay + 200.0f))) % 360.0;
            } else {
                if (this.spawnDelay == -1) {
                    this.resetTimer();
                }
                if (this.spawnDelay > 0) {
                    --this.spawnDelay;
                    return;
                }
                boolean bl = false;
                for (int i = 0; i < this.spawnCount; ++i) {
                    Entity entity = EntityList.createEntityByName(this.getEntityNameToSpawn(), this.getSpawnerWorld());
                    if (entity == null) {
                        return;
                    }
                    int n = this.getSpawnerWorld().getEntitiesWithinAABB(entity.getClass(), new AxisAlignedBB(blockPos.getX(), blockPos.getY(), blockPos.getZ(), blockPos.getX() + 1, blockPos.getY() + 1, blockPos.getZ() + 1).expand(this.spawnRange, this.spawnRange, this.spawnRange)).size();
                    if (n >= this.maxNearbyEntities) {
                        this.resetTimer();
                        return;
                    }
                    double d5 = (double)blockPos.getX() + (this.getSpawnerWorld().rand.nextDouble() - this.getSpawnerWorld().rand.nextDouble()) * (double)this.spawnRange + 0.5;
                    double d6 = blockPos.getY() + this.getSpawnerWorld().rand.nextInt(3) - 1;
                    double d7 = (double)blockPos.getZ() + (this.getSpawnerWorld().rand.nextDouble() - this.getSpawnerWorld().rand.nextDouble()) * (double)this.spawnRange + 0.5;
                    EntityLiving entityLiving = entity instanceof EntityLiving ? (EntityLiving)entity : null;
                    entity.setLocationAndAngles(d5, d6, d7, this.getSpawnerWorld().rand.nextFloat() * 360.0f, 0.0f);
                    if (entityLiving != null && (!entityLiving.getCanSpawnHere() || !entityLiving.isNotColliding())) continue;
                    this.spawnNewEntity(entity, true);
                    if (!C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getDisableSpawnerParticles().booleanValue()) {
                        this.getSpawnerWorld().playAuxSFX(2004, blockPos, 0);
                    }
                    if (entityLiving != null) {
                        entityLiving.spawnExplosionParticle();
                    }
                    bl = true;
                }
                if (bl) {
                    this.resetTimer();
                }
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    private Entity spawnNewEntity(Entity entity, boolean bl) {
        if (this.getRandomEntity() != null) {
            Object object;
            Object object3 = new NBTTagCompound();
            entity.writeToNBTOptional((NBTTagCompound)object3);
            for (String object22 : this.getRandomEntity().nbtData.getKeySet()) {
                object = this.getRandomEntity().nbtData.getTag(object22);
                ((NBTTagCompound)object3).setTag(object22, ((NBTBase)object).copy());
            }
            entity.readFromNBT((NBTTagCompound)object3);
            if (entity.worldObj != null && bl) {
                entity.worldObj.spawnEntityInWorld(entity);
            }
            Entity entity2 = entity;
            while (((NBTTagCompound)object3).hasKey("Riding", 10)) {
                NBTTagCompound nBTTagCompound = ((NBTTagCompound)object3).getCompoundTag("Riding");
                object = EntityList.createEntityByName(nBTTagCompound.getString("id"), entity.worldObj);
                if (object != null) {
                    void var5_7;
                    NBTTagCompound nBTTagCompound2 = new NBTTagCompound();
                    ((Entity)object).writeToNBTOptional(nBTTagCompound2);
                    for (String string : nBTTagCompound.getKeySet()) {
                        NBTBase nBTBase = nBTTagCompound.getTag(string);
                        nBTTagCompound2.setTag(string, nBTBase.copy());
                    }
                    ((Entity)object).readFromNBT(nBTTagCompound2);
                    ((Entity)object).setLocationAndAngles(var5_7.posX, var5_7.posY, var5_7.posZ, var5_7.rotationYaw, var5_7.rotationPitch);
                    if (entity.worldObj != null && bl) {
                        entity.worldObj.spawnEntityInWorld((Entity)object);
                    }
                    var5_7.mountEntity((Entity)object);
                }
                Object object2 = object;
                object3 = nBTTagCompound;
            }
        } else if (entity instanceof EntityLivingBase && entity.worldObj != null && bl) {
            if (entity instanceof EntityLiving) {
                ((EntityLiving)entity).onInitialSpawn(entity.worldObj.getDifficultyForLocation(new BlockPos(entity)), null);
            }
            entity.worldObj.spawnEntityInWorld(entity);
        }
        return entity;
    }

    private void resetTimer() {
        if (this.maxSpawnDelay <= this.minSpawnDelay) {
            this.spawnDelay = this.minSpawnDelay;
        } else {
            int n = this.maxSpawnDelay - this.minSpawnDelay;
            this.spawnDelay = this.minSpawnDelay + this.getSpawnerWorld().rand.nextInt(n);
        }
        if (this.minecartToSpawn.size() > 0) {
            this.setRandomEntity(WeightedRandom.getRandomItem(this.getSpawnerWorld().rand, this.minecartToSpawn));
        }
        this.func_98267_a(1);
    }

    public void readFromNBT(NBTTagCompound nBTTagCompound) {
        this.mobID = nBTTagCompound.getString("EntityId");
        this.spawnDelay = nBTTagCompound.getShort("Delay");
        this.minecartToSpawn.clear();
        if (nBTTagCompound.hasKey("SpawnPotentials", 9)) {
            NBTTagList nBTTagList = nBTTagCompound.getTagList("SpawnPotentials", 10);
            for (int i = 0; i < nBTTagList.tagCount(); ++i) {
                this.minecartToSpawn.add(new WeightedRandomMinecart(nBTTagList.getCompoundTagAt(i)));
            }
        }
        if (nBTTagCompound.hasKey("SpawnData", 10)) {
            this.setRandomEntity(new WeightedRandomMinecart(nBTTagCompound.getCompoundTag("SpawnData"), this.mobID));
        } else {
            this.setRandomEntity(null);
        }
        if (nBTTagCompound.hasKey("MinSpawnDelay", 99)) {
            this.minSpawnDelay = nBTTagCompound.getShort("MinSpawnDelay");
            this.maxSpawnDelay = nBTTagCompound.getShort("MaxSpawnDelay");
            this.spawnCount = nBTTagCompound.getShort("SpawnCount");
        }
        if (nBTTagCompound.hasKey("MaxNearbyEntities", 99)) {
            this.maxNearbyEntities = nBTTagCompound.getShort("MaxNearbyEntities");
            this.activatingRangeFromPlayer = nBTTagCompound.getShort("RequiredPlayerRange");
        }
        if (nBTTagCompound.hasKey("SpawnRange", 99)) {
            this.spawnRange = nBTTagCompound.getShort("SpawnRange");
        }
        if (this.getSpawnerWorld() != null) {
            this.cachedEntity = null;
        }
    }

    public void writeToNBT(NBTTagCompound nBTTagCompound) {
        String string = this.getEntityNameToSpawn();
        if (!StringUtils.isNullOrEmpty(string)) {
            nBTTagCompound.setString("EntityId", string);
            nBTTagCompound.setShort("Delay", (short)this.spawnDelay);
            nBTTagCompound.setShort("MinSpawnDelay", (short)this.minSpawnDelay);
            nBTTagCompound.setShort("MaxSpawnDelay", (short)this.maxSpawnDelay);
            nBTTagCompound.setShort("SpawnCount", (short)this.spawnCount);
            nBTTagCompound.setShort("MaxNearbyEntities", (short)this.maxNearbyEntities);
            nBTTagCompound.setShort("RequiredPlayerRange", (short)this.activatingRangeFromPlayer);
            nBTTagCompound.setShort("SpawnRange", (short)this.spawnRange);
            if (this.getRandomEntity() != null) {
                nBTTagCompound.setTag("SpawnData", this.getRandomEntity().nbtData.copy());
            }
            if (this.getRandomEntity() != null || this.minecartToSpawn.size() > 0) {
                NBTTagList nBTTagList = new NBTTagList();
                if (this.minecartToSpawn.size() > 0) {
                    for (WeightedRandomMinecart weightedRandomMinecart : this.minecartToSpawn) {
                        nBTTagList.appendTag(weightedRandomMinecart.toNBT());
                    }
                } else {
                    nBTTagList.appendTag(this.getRandomEntity().toNBT());
                }
                nBTTagCompound.setTag("SpawnPotentials", nBTTagList);
            }
        }
    }

    public Entity func_180612_a(World world) {
        Entity entity;
        if (this.cachedEntity == null && (entity = EntityList.createEntityByName(this.getEntityNameToSpawn(), world)) != null) {
            this.cachedEntity = entity = this.spawnNewEntity(entity, false);
        }
        return this.cachedEntity;
    }

    public boolean setDelayToMin(int n) {
        if (n == 1 && this.getSpawnerWorld().isRemote) {
            this.spawnDelay = this.minSpawnDelay;
            return true;
        }
        return false;
    }

    private WeightedRandomMinecart getRandomEntity() {
        return this.randomEntity;
    }

    public void setRandomEntity(WeightedRandomMinecart weightedRandomMinecart) {
        this.randomEntity = weightedRandomMinecart;
    }

    public abstract void func_98267_a(int var1);

    public abstract World getSpawnerWorld();

    public abstract BlockPos getSpawnerPosition();

    public double getMobRotation() {
        return this.mobRotation;
    }

    public double getPrevMobRotation() {
        return this.prevMobRotation;
    }

    public class WeightedRandomMinecart
    extends WeightedRandom.Item {
        private final NBTTagCompound nbtData;
        private final String entityType;

        public WeightedRandomMinecart(NBTTagCompound nBTTagCompound) {
            this(nBTTagCompound.getCompoundTag("Properties"), nBTTagCompound.getString("Type"), nBTTagCompound.getInteger("Weight"));
        }

        public WeightedRandomMinecart(NBTTagCompound nBTTagCompound, String string) {
            this(nBTTagCompound, string, 1);
        }

        private WeightedRandomMinecart(NBTTagCompound nBTTagCompound, String string, int n) {
            super(n);
            if (string.equals("Minecart")) {
                string = nBTTagCompound != null ? EntityMinecart.EnumMinecartType.byNetworkID(nBTTagCompound.getInteger("Type")).getName() : "MinecartRideable";
            }
            this.nbtData = nBTTagCompound;
            this.entityType = string;
        }

        public NBTTagCompound toNBT() {
            NBTTagCompound nBTTagCompound = new NBTTagCompound();
            nBTTagCompound.setTag("Properties", this.nbtData);
            nBTTagCompound.setString("Type", this.entityType);
            nBTTagCompound.setInteger("Weight", this.itemWeight);
            return nBTTagCompound;
        }
    }
}

