/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import java.nio.FloatBuffer;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;
import net.badlion.a.C03434_aOP;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04574_asG;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.scoreboard.ScorePlayerTeam;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public class C03605_aS {
    private static final Set<C04617_asx> fl = Collections.unmodifiableSet(EnumSet.of(C04617_asx.AUCTION_HOUSE, new C04617_asx[]{C04617_asx.BANK, C04617_asx.BAZAAR, C04617_asx.COAL_MINE, C04617_asx.LIBRARY, C04617_asx.JERRYS_WORKSHOP, C04617_asx.VILLAGE}));
    private static final FloatBuffer fm = BufferUtils.createFloatBuffer((int)4);

    public static void G(int n) {
        fm.put(0, (float)(n >> 16 & 0xFF) / 255.0f);
        fm.put(1, (float)(n >> 8 & 0xFF) / 255.0f);
        fm.put(2, (float)(n & 0xFF) / 255.0f);
        fm.put(3, 1.0f);
        GL11.glTexEnv((int)8960, (int)8705, (FloatBuffer)fm);
        GL11.glTexEnvi((int)8960, (int)8704, (int)34160);
        GL11.glTexEnvi((int)8960, (int)34161, (int)7681);
        GL11.glTexEnvi((int)8960, (int)34176, (int)34166);
        GL11.glTexEnvi((int)8960, (int)34192, (int)768);
        GL11.glTexEnvi((int)8960, (int)34162, (int)7681);
        GL11.glTexEnvi((int)8960, (int)34184, (int)5890);
        GL11.glTexEnvi((int)8960, (int)34200, (int)770);
    }

    public static void dT() {
        GL11.glTexEnvi((int)8960, (int)8704, (int)8448);
        GL11.glTexEnvi((int)8960, (int)34161, (int)8448);
        GL11.glTexEnvi((int)8960, (int)34176, (int)5890);
        GL11.glTexEnvi((int)8960, (int)34192, (int)768);
        GL11.glTexEnvi((int)8960, (int)34162, (int)8448);
        GL11.glTexEnvi((int)8960, (int)34184, (int)5890);
        GL11.glTexEnvi((int)8960, (int)34200, (int)770);
    }

    public static boolean a(Minecraft minecraft, Entity entity) {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (!c04083_ait.isEnabled()) {
            return false;
        }
        C04617_asx c04617_asx = C04617_asx.getCurrentLocation();
        boolean bl = fl.contains((Object)c04617_asx);
        if (entity instanceof EntityItem) {
            if (!c04083_ait.aCz() || c04083_ait.showGlowingItemsOnIsland.isFalse() && c04617_asx == C04617_asx.ISLAND) {
                return false;
            }
            if (bl && C03605_aS.z(entity)) {
                return false;
            }
            C04574_asG c04574_asG = C04574_asG.fromItem(new C03434_aOP(((EntityItem)entity).getEntityItem()));
            if (c04574_asG != null) {
                C03605_aS.G(c04574_asG.getColorCode().getColor());
                return true;
            }
        } else {
            if (entity instanceof EntityPlayer) {
                int n;
                String string;
                ScorePlayerTeam scorePlayerTeam;
                if (!C04617_asx.isInDungeon() || entity == minecraft.thePlayer) {
                    return false;
                }
                if (c04083_ait.glowingDungeonTeammates.isTrue() && (scorePlayerTeam = (ScorePlayerTeam)((EntityPlayer)entity).getTeam()) != null && (string = FontRenderer.getFormatFromString(scorePlayerTeam.getColorPrefix())).length() >= 2) {
                    C03605_aS.G(minecraft.fontRendererObj.getColorCode(string.charAt(1)));
                    return true;
                }
                if (c04083_ait.realLividTracker.isTrue() && (n = C04083_ait.bhE.aIF()) != -1 && n == entity.getEntityId()) {
                    C03605_aS.G(C04083_ait.bhE.aIG());
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    private static boolean z(Entity entity) {
        for (EntityArmorStand entityArmorStand : entity.worldObj.getEntitiesWithinAABB(EntityArmorStand.class, entity.getEntityBoundingBox())) {
            if (!entityArmorStand.isInvisible() || entityArmorStand.getEquipmentInSlot(4) == null || entityArmorStand.getEquipmentInSlot(4).getItem() != Item.getItemFromBlock(Blocks.glass)) continue;
            return true;
        }
        return false;
    }
}

