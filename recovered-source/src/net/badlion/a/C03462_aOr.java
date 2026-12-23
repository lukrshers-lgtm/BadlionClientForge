/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.UUID;
import net.badlion.a.C01936_MC;
import net.badlion.a.C01987_NA;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02442_Vf;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02552_Xj;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03434_aOP;
import net.badlion.a.C03522_aPy;
import net.badlion.a.C03524_aQ;
import net.badlion.a.C03530_aQF;
import net.badlion.a.C03570_aQt;
import net.badlion.a.RenderDirection;
import net.badlion.clientcommon.util.C06978_bK;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IProjectile;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.entity.boss.EntityWither;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.item.EntityEnderPearl;
import net.minecraft.entity.item.EntityExpBottle;
import net.minecraft.entity.item.EntityFallingBlock;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.entity.monster.EntityBlaze;
import net.minecraft.entity.monster.EntityCaveSpider;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.entity.monster.EntityEndermite;
import net.minecraft.entity.monster.EntityGhast;
import net.minecraft.entity.monster.EntityGiantZombie;
import net.minecraft.entity.monster.EntityGuardian;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.monster.EntityMagmaCube;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.entity.monster.EntitySilverfish;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.monster.EntitySpider;
import net.minecraft.entity.monster.EntityWitch;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntityBat;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.entity.projectile.EntityFishHook;
import net.minecraft.entity.projectile.EntityPotion;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class C03462_aOr
implements C02367_UJ {
    private static final Set<Class<? extends Entity>> cTZ = Collections.newSetFromMap(new IdentityHashMap());
    private final Entity cf;
    private Boolean cUa;

    public C03462_aOr(Entity entity) {
        this.cf = entity;
    }

    @Override
    public int WC() {
        return this.cf.getEntityId();
    }

    @Override
    public boolean lb() {
        return this.cf.equals(Minecraft.getMinecraft().thePlayer);
    }

    @Override
    public boolean WD() {
        return this.cf instanceof EntityPlayer;
    }

    @Override
    public boolean WE() {
        return this.cf instanceof EntityLiving;
    }

    @Override
    public boolean WF() {
        return this.cf instanceof EntityFireball || this.cf instanceof EntityThrowable && !(this.cf instanceof EntityPotion) && !(this.cf instanceof EntityExpBottle);
    }

    @Override
    public boolean WG() {
        return this.cUa == null ? (this.cUa = Boolean.valueOf(cTZ.contains(this.cf.getClass()))) : this.cUa;
    }

    @Override
    public double lO() {
        return this.cf.posX;
    }

    @Override
    public double lP() {
        return this.cf.posY;
    }

    @Override
    public double lQ() {
        return this.cf.posZ;
    }

    @Override
    public double WH() {
        return this.cf.prevPosX;
    }

    @Override
    public double WI() {
        return this.cf.prevPosY;
    }

    @Override
    public double WJ() {
        return this.cf.prevPosZ;
    }

    @Override
    public double getMinY() {
        return this.cf.boundingBox.minY;
    }

    @Override
    public void x(double d2, double d3, double d4) {
        this.cf.posX = d2;
        this.cf.posY = d3;
        this.cf.posZ = d4;
    }

    @Override
    public float getHeight() {
        return this.cf.height;
    }

    @Override
    public Vector3dc bU(float f2) {
        Vec3 vec3 = this.cf.getPositionEyes(f2);
        return new Vector3d(vec3.xCoord, vec3.yCoord, vec3.zCoord);
    }

    @Override
    public float WK() {
        return this.cf.rotationYaw;
    }

    @Override
    public float WL() {
        return this.cf.rotationPitch;
    }

    @Override
    public UUID WM() {
        return this.cf.getUniqueID();
    }

    @Override
    public void b(C02425_VO c02425_VO) {
        this.cf.writeToNBTOptional(((C03522_aPy)c02425_VO).bJq());
    }

    @Override
    public Vector3dc WN() {
        Vec3 vec3 = this.cf.getLookVec();
        return new Vector3d(vec3.xCoord, vec3.yCoord, vec3.zCoord);
    }

    @Override
    public Vector3dc WO() {
        float f2 = -this.cf.rotationYaw * ((float)Math.PI / 180) - (float)Math.PI;
        float f3 = (-this.cf.rotationPitch + 90.0f) * ((float)Math.PI / 180);
        float f4 = MathHelper.cos(f2);
        float f5 = MathHelper.sin(f2);
        float f6 = -MathHelper.cos(f3);
        float f7 = MathHelper.sin(f3);
        return new Vector3d((double)(f5 * f6), (double)f7, (double)(f4 * f6));
    }

    @Override
    public void b(String string, float f2, float f3) {
        this.cf.playSound(string, f2, f3);
    }

    @Override
    public boolean WP() {
        return this.cf instanceof EntityArmorStand;
    }

    @Override
    public boolean WQ() {
        return this.cf.hasCustomName();
    }

    @Override
    public String WR() {
        return this.cf.getCustomNameTag();
    }

    @Override
    public String getName() {
        return this.cf.getName();
    }

    @Override
    public void refreshDisplayNameCache() {
        this.cf.refreshDisplayNameCache();
    }

    @Override
    public boolean WS() {
        return this.cf instanceof EntityMagmaCube;
    }

    @Override
    public int WT() {
        return this.cf instanceof EntitySlime ? ((EntitySlime)this.cf).getSlimeSize() : 0;
    }

    @Override
    public boolean WU() {
        return this.cf instanceof EntityBlaze;
    }

    @Override
    public boolean WV() {
        return this.cf instanceof EntitySkeleton;
    }

    @Override
    public boolean WW() {
        return this.cf instanceof EntitySkeleton && ((EntitySkeleton)this.cf).getSkeletonType() == 1;
    }

    @Override
    public boolean WX() {
        return this.cf instanceof EntityPigZombie;
    }

    @Override
    public boolean WY() {
        return this.cf instanceof EntityBat;
    }

    @Override
    public boolean WZ() {
        return this.cf instanceof EntitySilverfish;
    }

    @Override
    public boolean Xa() {
        return this.cf instanceof EntityItem;
    }

    @Override
    public boolean Xe() {
        return this.cf instanceof EntityItemFrame;
    }

    @Override
    public C02442_Vf Xb() {
        if (this.Xa()) {
            return ((EntityItem)this.cf).getEntityItem().getBadlionItemStack().kC();
        }
        return null;
    }

    @Override
    public C02444_Vh Xc() {
        if (this.Xa()) {
            return ((EntityItem)this.cf).getEntityItem().getBadlionItemStack();
        }
        return null;
    }

    @Override
    public int Xd() {
        return this.cf.ticksExisted;
    }

    @Override
    public C02444_Vh Xf() {
        ItemStack itemStack;
        if (this.Xe() && (itemStack = ((EntityItemFrame)this.cf).getDisplayedItem()) != null) {
            return itemStack.getBadlionItemStack();
        }
        return null;
    }

    @Override
    public RenderDirection Xg() {
        if (this.Xe()) {
            return RenderDirection.valueOf(((EntityItemFrame)this.cf).facingDirection.name());
        }
        return null;
    }

    @Override
    public int Xh() {
        if (this.Xe()) {
            return ((EntityItemFrame)this.cf).getRotation();
        }
        return 0;
    }

    @Override
    public C02367_UJ Xi() {
        Entity entity = this.cf.ridingEntity;
        if (entity == null) {
            return null;
        }
        return entity.getBadlionEntity();
    }

    @Override
    public boolean Xj() {
        return this.cf instanceof EntityZombie;
    }

    @Override
    public boolean zM() {
        return this.cf.isInvisible();
    }

    @Override
    public double f(C02367_UJ c02367_UJ) {
        return this.cf.getDistanceSqToEntity(((C03462_aOr)c02367_UJ).cf);
    }

    @Override
    public double a(C02554_Xl c02554_Xl) {
        return this.cf.getDistanceSq((BlockPos)c02554_Xl.ajm());
    }

    @Override
    public boolean Xk() {
        return this.cf.isInWater();
    }

    @Override
    public double Xl() {
        return this.cf.motionX;
    }

    @Override
    public double Xm() {
        return this.cf.motionY;
    }

    @Override
    public double Xn() {
        return this.cf.motionZ;
    }

    @Override
    public boolean Xo() {
        return this.cf instanceof EntityEnderman;
    }

    public Entity bJf() {
        return this.cf;
    }

    public int hashCode() {
        return this.cf.hashCode();
    }

    @Override
    public boolean Xp() {
        return this.cf instanceof EntityWolf;
    }

    @Override
    public boolean Xq() {
        return this.cf instanceof EntitySpider;
    }

    @Override
    public boolean Xr() {
        return this.cf instanceof EntityCaveSpider;
    }

    @Override
    public boolean Xs() {
        return this.cf instanceof IProjectile;
    }

    @Override
    public boolean Xt() {
        return this.cf instanceof EntityIronGolem;
    }

    @Override
    public boolean Xu() {
        return this.cf instanceof EntityGhast;
    }

    @Override
    public boolean Xv() {
        return this.cf instanceof C03524_aQ;
    }

    @Override
    public float Xw() {
        return ((EntityLivingBase)this.cf).getHealth();
    }

    @Override
    public boolean Xx() {
        return ((EntityLivingBase)this.cf).isPlayerSleeping();
    }

    @Override
    public double Xy() {
        return this.cf.lastTickPosX;
    }

    @Override
    public double Xz() {
        return this.cf.lastTickPosY;
    }

    @Override
    public double XA() {
        return this.cf.lastTickPosZ;
    }

    @Override
    public C02599_Yd kA() {
        return this.cf.worldObj.getBadlionWorld();
    }

    @Override
    public int XB() {
        if (this.cf instanceof EntityTNTPrimed) {
            return ((EntityTNTPrimed)this.cf).fuse;
        }
        return -1;
    }

    @Override
    public void dO(String string) {
        this.cf.setCustomNameTag(string);
        this.cf.getDataWatcher().updateObject(3, (byte)1);
    }

    @Override
    public void B(C02797_aCO c02797_aCO) {
        this.cf.nametagTextColor = c02797_aCO;
    }

    @Override
    public boolean XC() {
        return this.cf instanceof EntityCreeper;
    }

    @Override
    public boolean XD() {
        return this.cf instanceof EntityWither;
    }

    @Override
    public boolean XE() {
        return this.cf instanceof EntityDragon;
    }

    @Override
    public boolean isDead() {
        return this.cf.isDead;
    }

    @Override
    public C02444_Vh XF() {
        if (this.cf instanceof EntityArmorStand) {
            return new C03434_aOP(((EntityArmorStand)this.cf).getCurrentArmor(3));
        }
        return null;
    }

    @Override
    public C02552_Xj XG() {
        return new C03570_aQt(this.cf.boundingBox);
    }

    @Override
    public boolean XH() {
        if (this.Xj()) {
            return ((EntityZombie)this.cf).isChild();
        }
        if (this.cf instanceof EntityAgeable) {
            return ((EntityAgeable)this.cf).isChild();
        }
        return false;
    }

    @Override
    public boolean XI() {
        return false;
    }

    @Override
    public C01987_NA XJ() {
        return this.cf.nameTagHolder;
    }

    @Override
    public C01936_MC XK() {
        return this.cf.renderInstance;
    }

    @Override
    public void b(C01936_MC c01936_MC) {
        this.cf.renderInstance = c01936_MC;
    }

    @Override
    public void dz(boolean bl) {
        this.cf.inFrustum = bl;
    }

    @Override
    public boolean XL() {
        return this.cf.inFrustum;
    }

    @Override
    public C06978_bK XM() {
        return this.cf.cullingQuery;
    }

    @Override
    public void a(C06978_bK c06978_bK) {
        this.cf.cullingQuery = c06978_bK;
    }

    @Override
    public boolean XN() {
        return this.cf instanceof EntityFishHook;
    }

    @Override
    public boolean XO() {
        return this.cf instanceof EntityEnderPearl;
    }

    @Override
    public C02367_UJ XP() {
        if (this.XN()) {
            return ((EntityFishHook)this.cf).angler.getBadlionEntity();
        }
        return null;
    }

    @Override
    public boolean XQ() {
        return this.cf.isRiding();
    }

    @Override
    public String XR() {
        return null;
    }

    @Override
    public boolean XS() {
        return this.cf.getAlwaysRenderNameTag();
    }

    @Override
    @Nullable
    public C02541_XY XT() {
        if (this.cf instanceof EntityFallingBlock) {
            return new C03530_aQF(((EntityFallingBlock)this.cf).getBlock());
        }
        return null;
    }

    @Override
    public boolean XU() {
        return this.cf instanceof EntityAnimal;
    }

    @Override
    public int XV() {
        if (this.cf instanceof EntityAnimal) {
            return ((EntityAnimal)this.cf).isInLove() ? 1 : 0;
        }
        return -1;
    }

    @Override
    public int QQ() {
        if (this.cf instanceof EntityAgeable) {
            return ((EntityAgeable)this.cf).getGrowingAge();
        }
        return -1;
    }

    @Override
    public boolean e(C02444_Vh c02444_Vh) {
        if (this.cf instanceof EntityAnimal) {
            ((EntityAnimal)this.cf).isBreedingItem(((C03434_aOP)c02444_Vh).bJj());
        }
        return false;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        C03462_aOr c03462_aOr = (C03462_aOr)object;
        return this.cf.equals(c03462_aOr.cf);
    }

    static {
        cTZ.add(EntitySpider.class);
        cTZ.add(EntityCaveSpider.class);
        cTZ.add(EntityPigZombie.class);
        cTZ.add(EntityEnderman.class);
        cTZ.add(EntityIronGolem.class);
        cTZ.add(EntityBlaze.class);
        cTZ.add(EntityCreeper.class);
        cTZ.add(EntityMagmaCube.class);
        cTZ.add(EntityEndermite.class);
        cTZ.add(EntityGuardian.class);
        cTZ.add(EntityGhast.class);
        cTZ.add(EntitySilverfish.class);
        cTZ.add(EntitySlime.class);
        cTZ.add(EntityWitch.class);
        cTZ.add(EntitySkeleton.class);
        cTZ.add(EntityZombie.class);
        cTZ.add(EntityDragon.class);
        cTZ.add(EntityWither.class);
        cTZ.add(EntityGiantZombie.class);
    }
}

