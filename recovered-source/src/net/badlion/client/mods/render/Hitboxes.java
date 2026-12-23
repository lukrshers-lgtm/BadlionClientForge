/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableFloat
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.client.mods.render;

import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.mods.render.C06675_b;
import net.badlion.clientcommon.mods.render.C06804_f;
import net.badlion.clientcommon.util.C06908_U;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IProjectile;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.entity.item.EntityEnderEye;
import net.minecraft.entity.item.EntityFireworkRocket;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.monster.EntityGhast;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.entity.projectile.EntityFishHook;
import net.minecraft.entity.projectile.EntitySnowball;
import net.minecraft.entity.projectile.EntityWitherSkull;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;
import org.apache.commons.lang3.mutable.MutableFloat;
import org.lwjgl.opengl.GL11;

@C02746_aBQ
public class Hitboxes
extends C06675_b {
    public static boolean isHitBoxesEnabledForEntity(Entity entity) {
        C06675_b c06675_b = Wrapper.getInstance().getActiveModProfile().getHitboxes();
        if (c06675_b.getRequireMaxDistanceForRendering().booleanValue() && C06675_b.getDistanceToEntity(entity.getBadlionEntity()) > c06675_b.getMaxDistanceForRendering().doubleValue()) {
            return false;
        }
        if (entity instanceof EntityPlayer) {
            return c06675_b.isPlayerHitboxesEnabled();
        }
        if (entity instanceof EntityItemFrame) {
            return c06675_b.isItemFrameHitboxesEnabled();
        }
        if (entity instanceof EntityItem) {
            return c06675_b.isItemDropHitboxesEnabled();
        }
        if (entity instanceof IProjectile || entity instanceof EntityFishHook) {
            if (!c06675_b.isProjectileHitboxesEnabled()) {
                return false;
            }
            if (entity instanceof EntityArrow) {
                if (!c06675_b.isArrowHitboxesEnabled()) {
                    return false;
                }
                if ((Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getHideGroundArrows().isTrue() || c06675_b.isHideStuckArrows()) && ((EntityArrow)entity).isStuck() || C06675_b.arrows.contains(((entity.posX * 7.0 + entity.posY) * 13.0 + entity.posZ) * 17.0)) {
                    if (C06675_b.arrows.size() > 1000) {
                        C06675_b.arrows.clear();
                    }
                    C06675_b.arrows.add(((entity.posX * 7.0 + entity.posY) * 13.0 + entity.posZ) * 17.0);
                    return false;
                }
            } else if (entity instanceof EntityFireball) {
                if (!(entity instanceof EntityWitherSkull) && !c06675_b.isFireballHitboxesEnabled()) {
                    return false;
                }
                if (entity instanceof EntityWitherSkull) {
                    return c06675_b.isWitherskullHitboxesEnabled();
                }
            } else if (entity instanceof EntitySnowball) {
                return c06675_b.isSnowballHitboxesEnabled();
            }
        } else {
            if (entity instanceof EntityFireworkRocket) {
                return c06675_b.isFireworkrocketHitboxesEnabled();
            }
            if (entity instanceof EntityXPOrb) {
                return c06675_b.isXporbHitboxesEnabled();
            }
            if (entity instanceof EntityMob || Hitboxes.isMonster(entity)) {
                return c06675_b.isMonsterHitboxesEnabled();
            }
            if (entity instanceof EntityLiving) {
                if (!c06675_b.isAnimalHitBoxesEnabled()) {
                    return false;
                }
                if (entity instanceof EntityHorse) {
                    EntityHorse entityHorse = (EntityHorse)entity;
                    return entityHorse.getGrowingAge() >= -1000;
                }
            }
        }
        return true;
    }

    public static C06908_U getHitboxColorForEntity(Entity entity) {
        C02797_aCO c02797_aCO;
        C06675_b c06675_b = Wrapper.getInstance().getActiveModProfile().getHitboxes();
        if (entity instanceof EntityPlayer) {
            c02797_aCO = c06675_b.getPlayerHitboxColor();
        } else if (entity instanceof EntityItem) {
            c02797_aCO = c06675_b.getItemDropHitboxColor();
        } else if (entity instanceof EntityItemFrame) {
            c02797_aCO = c06675_b.getItemFrameHitboxColor();
        } else if (entity instanceof IProjectile || entity instanceof EntityFishHook) {
            c02797_aCO = c06675_b.getProjectileHitboxColor();
            if (entity instanceof EntityArrow) {
                c02797_aCO = c06675_b.getArrowHitboxColor();
            } else if (entity instanceof EntityFireball) {
                c02797_aCO = c06675_b.getFireballHitboxColor();
                if (entity instanceof EntityWitherSkull) {
                    c02797_aCO = c06675_b.getWitherskullHitboxColor();
                }
            } else if (entity instanceof EntitySnowball) {
                c02797_aCO = c06675_b.getSnowballHitboxColor();
            }
        } else {
            c02797_aCO = entity instanceof EntityFireworkRocket ? c06675_b.getFireworkrocketHitboxColor() : (entity instanceof EntityXPOrb ? c06675_b.getXporbHitboxColor() : (entity instanceof EntityMob || Hitboxes.isMonster(entity) ? c06675_b.getMonsterHitboxColor() : (entity instanceof EntityLiving ? c06675_b.getAnimalHitboxColor() : c06675_b.getMainHitboxColor())));
        }
        return c02797_aCO.Ay();
    }

    public static float getHitboxSize(Entity entity) {
        MutableFloat mutableFloat;
        C06675_b c06675_b = Wrapper.getInstance().getActiveModProfile().getHitboxes();
        if (entity instanceof EntityPlayer) {
            mutableFloat = c06675_b.getPlayerHitboxSize();
        } else if (entity instanceof EntityItem) {
            mutableFloat = c06675_b.getItemDropHitboxSize();
        } else if (entity instanceof EntityItemFrame) {
            mutableFloat = c06675_b.getItemFrameHitboxSize();
        } else if (entity instanceof IProjectile || entity instanceof EntityFishHook) {
            mutableFloat = c06675_b.getProjectileHitboxSize();
            if (entity instanceof EntityArrow) {
                mutableFloat = c06675_b.getArrowHitboxSize();
            } else if (entity instanceof EntityFireball) {
                mutableFloat = c06675_b.getFireballHitboxSize();
                if (entity instanceof EntityWitherSkull) {
                    mutableFloat = c06675_b.getWitherSkullHitboxSize();
                }
            } else if (entity instanceof EntitySnowball) {
                mutableFloat = c06675_b.getSnowballHitboxSize();
            }
        } else {
            mutableFloat = entity instanceof EntityFireworkRocket ? c06675_b.getFireworkHitboxSize() : (entity instanceof EntityXPOrb ? c06675_b.getXpOrbHitboxSize() : (entity instanceof EntityMob || Hitboxes.isMonster(entity) ? c06675_b.getMonsterHitboxSize() : (entity instanceof EntityLiving ? c06675_b.getAnimalHitboxSize() : c06675_b.getMainHitboxSize())));
        }
        return mutableFloat.floatValue();
    }

    @C02746_aBQ
    public static void renderHitbox(Entity entity, double d2, double d3, double d4, float f2, float f3) {
        if (!Hitboxes.isHitBoxesEnabledForEntity(entity)) {
            return;
        }
        C06908_U c06908_U = Hitboxes.getHitboxColorForEntity(entity);
        C05125_db.iW.dM(false);
        C05125_db.iW.aeo();
        C05125_db.iW.adX();
        C05125_db.iW.aek();
        C05125_db.iW.aeb();
        GL11.glLineWidth((float)Hitboxes.getHitboxSize(entity));
        AxisAlignedBB axisAlignedBB = entity.getEntityBoundingBox();
        if (entity instanceof EntityEnderEye) {
            double d5 = axisAlignedBB.maxX - axisAlignedBB.minX;
            double d6 = axisAlignedBB.maxY - axisAlignedBB.minY;
            double d7 = axisAlignedBB.maxZ - axisAlignedBB.minZ;
            AxisAlignedBB axisAlignedBB2 = new AxisAlignedBB(d5 / -2.0 + d2, d6 / -2.0 + d3, d7 / -2.0 + d4, d5 / 2.0 + d2, d6 / 2.0 + d3, d7 / 2.0 + d4);
            RenderGlobal.drawOutlinedBoundingBox(axisAlignedBB2, c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha());
        } else {
            AxisAlignedBB axisAlignedBB3 = new AxisAlignedBB(axisAlignedBB.minX - entity.posX + d2, axisAlignedBB.minY - entity.posY + d3, axisAlignedBB.minZ - entity.posZ + d4, axisAlignedBB.maxX - entity.posX + d2, axisAlignedBB.maxY - entity.posY + d3, axisAlignedBB.maxZ - entity.posZ + d4);
            RenderGlobal.drawOutlinedBoundingBox(axisAlignedBB3, c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha());
        }
        GL11.glLineWidth((float)1.0f);
        C06804_f c06804_f = Wrapper.getInstance().getActiveModProfile().getAnimations();
        if (!c06804_f.isEnabled() || c06804_f.bcP().isFalse()) {
            if (entity instanceof EntityLivingBase) {
                float f4 = entity.width / 2.0f;
                RenderGlobal.drawOutlinedBoundingBox(new AxisAlignedBB(d2 - (double)f4, d3 + (double)entity.getEyeHeight() - (double)0.01f, d4 - (double)f4, d2 + (double)f4, d3 + (double)entity.getEyeHeight() + (double)0.01f, d4 + (double)f4), 255, 0, 0, 255);
            }
            Tessellator tessellator = Tessellator.getInstance();
            WorldRenderer worldRenderer = tessellator.getWorldRenderer();
            Vec3 vec3 = entity.getLook(f3);
            worldRenderer.begin(3, DefaultVertexFormats.POSITION_COLOR);
            worldRenderer.pos(d2, d3 + (double)entity.getEyeHeight(), d4).color(0, 0, 255, 255).endVertex();
            worldRenderer.pos(d2 + vec3.xCoord * 2.0, d3 + (double)entity.getEyeHeight() + vec3.yCoord * 2.0, d4 + vec3.zCoord * 2.0).color(0, 0, 255, 255).endVertex();
            tessellator.draw();
        }
        C05125_db.iW.aen();
        C05125_db.iW.adW();
        C05125_db.iW.aej();
        C05125_db.iW.aeb();
        C05125_db.iW.dM(true);
    }

    private static boolean isMonster(Entity entity) {
        return entity instanceof EntitySlime || entity instanceof EntityGhast || entity instanceof EntityDragon;
    }
}

