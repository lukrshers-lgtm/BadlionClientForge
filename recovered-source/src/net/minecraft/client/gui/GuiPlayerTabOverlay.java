/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ComparisonChain
 *  com.google.common.collect.Ordering
 *  com.mojang.authlib.GameProfile
 */
package net.minecraft.client.gui;

import com.google.common.collect.ComparisonChain;
import com.google.common.collect.Ordering;
import com.mojang.authlib.GameProfile;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.regex.Matcher;
import net.badlion.a.C01841_KN;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03514_aPq;
import net.badlion.a.C03673_abG;
import net.badlion.a.C04083_ait;
import net.badlion.a.C05125_db;
import net.badlion.a.C05143_dt;
import net.badlion.a.C05265_gI;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.mods.render.C06738_cJ;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C07004_bk;
import net.badlion.clientcommon.util.C07056_h;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiIngame;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EnumPlayerModelParts;
import net.minecraft.scoreboard.IScoreObjectiveCriteria;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.world.WorldSettings;

public class GuiPlayerTabOverlay
extends Gui {
    public static final Ordering<NetworkPlayerInfo> field_175252_a = Ordering.from((Comparator)new PlayerComparator());
    private final Minecraft mc;
    private final GuiIngame guiIngame;
    public IChatComponent footer;
    public IChatComponent header;
    private HashMap<UUID, C03514_aPq> playerInfoCache = new HashMap();
    private List<NetworkPlayerInfo> previousEntries;
    private long lastTimeOpened;
    private boolean isBeingRendered;

    public GuiPlayerTabOverlay(Minecraft minecraft, GuiIngame guiIngame) {
        this.mc = minecraft;
        this.guiIngame = guiIngame;
    }

    public String getPlayerName(NetworkPlayerInfo networkPlayerInfo) {
        return networkPlayerInfo.getPlayerName();
    }

    public void updatePlayerList(boolean bl) {
        if (bl && !this.isBeingRendered) {
            this.lastTimeOpened = Minecraft.getSystemTime();
        }
        if (!this.isBeingRendered) {
            C05125_db.getInstance().eY().bsg();
            if (bl) {
                this.playerInfoCache.clear();
            }
        }
        this.isBeingRendered = bl;
    }

    /*
     * WARNING - void declaration
     */
    public void renderPlayerlist(int n, Scoreboard scoreboard, ScoreObjective scoreObjective) {
        void var27_40;
        int n2;
        boolean bl;
        int n3;
        int n32;
        int n4;
        if (C04083_ait.bhC.apO()) {
            return;
        }
        NetHandlerPlayClient netHandlerPlayClient = this.mc.thePlayer.sendQueue;
        List<Object> list = field_175252_a.sortedCopy(netHandlerPlayClient.getPlayerInfoMap());
        int n5 = 0;
        int n6 = 0;
        C03673_abG c03673_abG = Wrapper.getInstance().getActiveModProfile().getPlayerList();
        C01841_KN c01841_KN = C05125_db.customFontManager;
        C03673_abG.N04753_b n04753_b = c03673_abG.arT();
        boolean bl2 = c03673_abG.arS();
        boolean bl3 = C05125_db.getInstance().eY().bsf();
        Iterator iterator = list.iterator();
        NetworkPlayerInfo networkPlayerInfo = null;
        while (iterator.hasNext()) {
            NetworkPlayerInfo networkPlayerInfo2 = (NetworkPlayerInfo)iterator.next();
            if (c03673_abG.arY() && !c03673_abG.g(networkPlayerInfo2.getGameProfile().getId(), this.getPlayerName(networkPlayerInfo2))) {
                iterator.remove();
                continue;
            }
            if (!c03673_abG.arI() || !Minecraft.getMinecraft().thePlayer.getUniqueID().equals(networkPlayerInfo2.getGameProfile().getId())) continue;
            networkPlayerInfo = networkPlayerInfo2;
        }
        if (networkPlayerInfo != null) {
            list.remove(networkPlayerInfo);
            list.add(0, networkPlayerInfo);
        }
        for (NetworkPlayerInfo networkPlayerInfo3 : list) {
            n4 = c03673_abG.arK() ? (int)((float)((int)c01841_KN.a(C01953_MT.OPEN_SANS_SEMIBOLD, 32.0f, this.getPlayerName(networkPlayerInfo3))) * 0.25f) : this.mc.fontRendererObj.getStringWidth(this.getPlayerName(networkPlayerInfo3));
            n5 = Math.max(n5, n4);
            if (scoreObjective == null || scoreObjective.getRenderType() == IScoreObjectiveCriteria.EnumRenderType.HEARTS) continue;
            String bl4 = " " + scoreboard.getValueFromObjective(networkPlayerInfo3.getGameProfile().getName(), scoreObjective).getScorePoints();
            n4 = c03673_abG.arK() ? (int)((float)((int)c01841_KN.a(C01953_MT.OPEN_SANS_SEMIBOLD, 32.0f, bl4)) * 0.25f) : this.mc.fontRendererObj.getStringWidth(bl4);
            n6 = Math.max(n6, n4);
        }
        if (!list.equals(this.previousEntries)) {
            this.playerInfoCache.clear();
        }
        if (this.previousEntries != null) {
            this.previousEntries.clear();
        }
        this.previousEntries = list;
        list = list.subList(0, Math.min(list.size(), 80));
        int n7 = n32 = list.size();
        n4 = 1;
        while (n3 > 20) {
            n3 = (n32 + ++n4 - 1) / n4;
        }
        boolean bl5 = bl = this.mc.isIntegratedServerRunning() || this.mc.getNetHandler().getNetworkManager().getIsencrypted();
        int n8 = scoreObjective != null ? (scoreObjective.getRenderType() == IScoreObjectiveCriteria.EnumRenderType.HEARTS ? 90 : n6) : 0;
        if (c03673_abG.arJ() != C03673_abG.N04752_a.AUTO) {
            n = Minecraft.getMinecraft().displayWidth / c03673_abG.arJ().getScaleFactor();
            float n9 = 1.0f / (float)new ScaledResolution(Minecraft.getMinecraft()).getScaleFactor() * (float)c03673_abG.arJ().getScaleFactor();
            C06920_aF.glPushMatrix();
            C06920_aF.glScalef(n9, n9, 1.0f);
        }
        int n9 = Math.min(n4 * ((bl ? 9 : 0) + n5 + n8 + 13), n - 50) / n4 + (bl3 ? (n04753_b == C03673_abG.N04753_b.BEFORE_PING ? 9 : 12) : 0);
        int n10 = n / 2 - (n9 * n4 + (n4 - 1) * 5) / 2;
        int n11 = 10;
        int n12 = n9 * n4 + (n4 - 1) * 5;
        List<String> list2 = null;
        List<String> list3 = null;
        if (this.header != null) {
            list2 = this.mc.fontRendererObj.listFormattedStringToWidth(this.header.getFormattedText(), n - 50);
            for (String n14 : list2) {
                n12 = (int)Math.max((float)n12, c03673_abG.arK() ? c01841_KN.a(C01953_MT.OPEN_SANS_SEMIBOLD, 32.0f, n14) * 0.25f : (float)this.mc.fontRendererObj.getStringWidth(n14));
            }
        }
        if (this.footer != null) {
            list3 = this.mc.fontRendererObj.listFormattedStringToWidth(this.footer.getFormattedText(), n - 50);
            for (String string : list3) {
                n12 = (int)Math.max((float)n12, c03673_abG.arK() ? c01841_KN.a(C01953_MT.OPEN_SANS_SEMIBOLD, 32.0f, string) * 0.25f : (float)this.mc.fontRendererObj.getStringWidth(string));
            }
        }
        int n13 = n11;
        if (list2 != null && !c03673_abG.arM()) {
            if (c03673_abG.asb()) {
                C05265_gI.b(n / 2 - n12 / 2 - 1, n11 - 1, n / 2 + n12 / 2 + 1, n11 + list2.size() * (c03673_abG.arK() ? 8 : this.mc.fontRendererObj.FONT_HEIGHT), 4.0f, 0.0f, 4.0f, 0.0f, c03673_abG.arD());
                C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            } else {
                GuiPlayerTabOverlay.drawRect(n / 2 - n12 / 2 - 1, n11 - 1, n / 2 + n12 / 2 + 1, n11 + list2.size() * (c03673_abG.arK() ? 8 : this.mc.fontRendererObj.FONT_HEIGHT), c03673_abG.arC());
            }
            for (String string : list2) {
                if (c03673_abG.arK()) {
                    n2 = (int)((float)((int)C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 32.0f, string)) * 0.25f);
                    C06920_aF.glPushMatrix();
                    C06920_aF.glTranslated(n / 2 - n2 / 2, (float)n11 - 2.0f, 0.0);
                    C06920_aF.glScalef(0.25f, 0.25f, 1.0f);
                    C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 0.0f, 0.0f, 32.0f, string, C02797_aCO.afV, c03673_abG.arW());
                    C06920_aF.glPopMatrix();
                } else {
                    n2 = this.mc.fontRendererObj.getStringWidth(string);
                    this.mc.fontRendererObj.drawString(string, n / 2 - n2 / 2, n11, -1, c03673_abG.arW());
                }
                n11 += c03673_abG.arK() ? 8 : this.mc.fontRendererObj.FONT_HEIGHT;
            }
            ++n11;
        }
        if (c03673_abG.isEnabled() && c03673_abG.arE().isEnabled()) {
            int n14 = c03673_abG.arF().intValue();
            int n15 = list3 != null && !c03673_abG.arN() ? list3.size() * this.mc.fontRendererObj.FONT_HEIGHT : 0;
            C05125_db.iY.e((float)(n / 2 - n12 / 2) - 2.0f, (float)n13 - 2.0f, (float)(n / 2 + n12 / 2) + 2.0f, (float)(n11 + n3 * 9) + 2.0f + (float)n15, (float)n14 / 10.0f, c03673_abG.arE());
        }
        if (c03673_abG.r(n / 2 - n12 / 2 - 1, n11 - 1, n / 2 + n12 / 2 + 1, n11 + n3 * 9)) {
            GuiPlayerTabOverlay.drawRect(n / 2 - n12 / 2 - 1, n11 - 1, n / 2 + n12 / 2 + 1, n11 + n3 * 9, c03673_abG.arC());
        }
        boolean bl6 = false;
        while (var27_40 < n32) {
            boolean bl7;
            void var28_44 = var27_40 / n3;
            n2 = var27_40 % n3;
            int n16 = n10 + var28_44 * n9 + var28_44 * 5;
            int n17 = n11 + n2 * 9;
            UUID uUID = var27_40 < list.size() ? ((NetworkPlayerInfo)list.get((int)var27_40)).getGameProfile().getId() : null;
            boolean bl8 = bl7 = c03673_abG.arZ() && Minecraft.getMinecraft().thePlayer.getUniqueID().equals(uUID);
            if (!c03673_abG.arH() || bl7) {
                GuiPlayerTabOverlay.drawRect(n16, n17, n16 + n9, n17 + 8, bl7 ? c03673_abG.asa() : c03673_abG.arG());
            }
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.enableAlpha();
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            if (var27_40 < list.size()) {
                int n18;
                int n19;
                NetworkPlayerInfo networkPlayerInfo2 = (NetworkPlayerInfo)list.get((int)var27_40);
                boolean bl9 = false;
                if (bl2 && n04753_b != C03673_abG.N04753_b.BEFORE_PING) {
                    bl9 = this.renderBadlionIcon(networkPlayerInfo2, n16, n17);
                    if (n04753_b == C03673_abG.N04753_b.BEFORE_HEAD || n04753_b == C03673_abG.N04753_b.BEFORE_HEAD_COMPACT && bl9) {
                        n16 += 9;
                    }
                }
                String string = this.getPlayerName(networkPlayerInfo2);
                GameProfile gameProfile = networkPlayerInfo2.getGameProfile();
                if (bl && !c03673_abG.arO()) {
                    EntityPlayer entityPlayer = this.mc.theWorld.getPlayerEntityByUUID(gameProfile.getId());
                    n19 = entityPlayer != null && entityPlayer.isWearing(EnumPlayerModelParts.CAPE) && (gameProfile.getName().equals("Dinnerbone") || gameProfile.getName().equals("Grumm")) ? 1 : 0;
                    this.mc.getTextureManager().bindTexture(networkPlayerInfo2.getLocationSkin());
                    int n20 = 8 + (n19 != 0 ? 8 : 0);
                    int n21 = 8 * (n19 != 0 ? -1 : 1);
                    Gui.drawScaledCustomSizeModalRect(n16, n17, 8.0f, (float)n20, 8, n21, 8, 8, 64.0f, 64.0f);
                    if (entityPlayer != null && entityPlayer.isWearing(EnumPlayerModelParts.HAT)) {
                        int n22 = 8 + (n19 != 0 ? 8 : 0);
                        int n23 = 8 * (n19 != 0 ? -1 : 1);
                        Gui.drawScaledCustomSizeModalRect(n16, n17, 40.0f, (float)n22, 8, n23, 8, 8, 64.0f, 64.0f);
                    }
                    n16 += 9;
                }
                string = c03673_abG.fr(string);
                if (networkPlayerInfo2.getGameType() == WorldSettings.GameType.SPECTATOR) {
                    string = (Object)((Object)EnumChatFormatting.ITALIC) + string;
                    if (c03673_abG.arK()) {
                        C06920_aF.glPushMatrix();
                        C06920_aF.glTranslated(n16, (float)n17 - 1.0f, 0.0);
                        C06920_aF.glScalef(0.25f, 0.25f, 1.0f);
                        C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 0.0f, 0.0f, 32.0f, string, C02797_aCO.afV, c03673_abG.arU());
                        C06920_aF.glPopMatrix();
                    } else if (C05125_db.jn.Mm()) {
                        C05125_db.jn.a(C07004_bk.N08588_b.POST_HUD, networkPlayerInfo2.renderStringId, string, n16, n17, -1862270977, c03673_abG.arU());
                    } else {
                        this.mc.fontRendererObj.drawString(string, n16, n17, -1862270977, c03673_abG.arU());
                    }
                } else if (c03673_abG.arK()) {
                    C06920_aF.glPushMatrix();
                    C06920_aF.glTranslated(n16, (float)n17 - 1.0f, 0.0);
                    C06920_aF.glScalef(0.25f, 0.25f, 1.0f);
                    C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 0.0f, 0.0f, 32.0f, string, C02797_aCO.afV, c03673_abG.arU());
                    C06920_aF.glPopMatrix();
                } else if (C05125_db.jn.Mm()) {
                    C05125_db.jn.a(C07004_bk.N08588_b.POST_HUD, networkPlayerInfo2.renderStringId, string, n16, n17, -1, c03673_abG.arU());
                } else {
                    this.mc.fontRendererObj.drawString(string, n16, n17, -1, c03673_abG.arU());
                }
                if (bl2 && !bl9 && n04753_b == C03673_abG.N04753_b.BEFORE_HEAD_COMPACT || c03673_abG.arO()) {
                    n16 += 9;
                }
                if (scoreObjective != null && networkPlayerInfo2.getGameType() != WorldSettings.GameType.SPECTATOR && (n19 = (n18 = n16 + n5 + 1) + n8) - n18 > 5) {
                    this.drawScoreboardValues(scoreObjective, n17, gameProfile.getName(), n18, n19, networkPlayerInfo2);
                }
                int n24 = 0;
                if (bl) {
                    n24 += 9;
                }
                if (n04753_b == C03673_abG.N04753_b.BEFORE_HEAD || n04753_b == C03673_abG.N04753_b.BEFORE_HEAD_COMPACT) {
                    n24 += 9;
                }
                this.drawPing(n9, n16 - n24, n17, networkPlayerInfo2);
            }
            ++var27_40;
        }
        if (list3 != null && !c03673_abG.arN()) {
            n11 = n11 + n3 * 9 + 1;
            if (c03673_abG.asb()) {
                C05265_gI.b(n / 2 - n12 / 2 - 1, n11 - 1, n / 2 + n12 / 2 + 1, n11 + list3.size() * this.mc.fontRendererObj.FONT_HEIGHT, 0.0f, 4.0f, 0.0f, 4.0f, new C02797_aCO(c03673_abG.arC()));
                C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            } else {
                GuiPlayerTabOverlay.drawRect(n / 2 - n12 / 2 - 1, n11 - 1, n / 2 + n12 / 2 + 1, n11 + list3.size() * this.mc.fontRendererObj.FONT_HEIGHT, c03673_abG.arC());
            }
            for (String string : list3) {
                if (c03673_abG.arK()) {
                    n2 = (int)((float)((int)C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 32.0f, string)) * 0.25f);
                    C06920_aF.glPushMatrix();
                    C06920_aF.glTranslated(n / 2 - n2 / 2, (float)n11 - 2.0f, 0.0);
                    C06920_aF.glScalef(0.25f, 0.25f, 1.0f);
                    C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 0.0f, 0.0f, 32.0f, string, C02797_aCO.afV, c03673_abG.arW());
                    C06920_aF.glPopMatrix();
                } else {
                    n2 = this.mc.fontRendererObj.getStringWidth(string);
                    this.mc.fontRendererObj.drawString(string, n / 2 - n2 / 2, n11, -1, c03673_abG.arW());
                }
                n11 += c03673_abG.arK() ? 8 : this.mc.fontRendererObj.FONT_HEIGHT;
            }
        }
        if (c03673_abG.arJ() != C03673_abG.N04752_a.AUTO) {
            C06920_aF.glPopMatrix();
        }
    }

    protected void drawPing(int n, int n2, int n3, NetworkPlayerInfo networkPlayerInfo) {
        C03673_abG c03673_abG = Wrapper.getInstance().getActiveModProfile().getPlayerList();
        C03673_abG.N04753_b n04753_b = c03673_abG.arT();
        FontRenderer fontRenderer = Minecraft.getMinecraft().fontRendererObj;
        boolean bl = C05125_db.jn.Mm();
        if (c03673_abG.arP()) {
            C05143_dt.w("tab-draw-ping-string");
            int n4 = networkPlayerInfo.getResponseTime();
            String string = c03673_abG.arR() ? (n4 < 0 ? "\u00a7cN/A" : (n4 < 150 ? "\u00a7a" + n4 : (n4 < 300 ? "\u00a72" + n4 : "\u00a7c" + n4))) : (n4 < 0 ? "\u00a7cN/A" : "\u00a7f" + n4);
            int n5 = (int)(11.0f - (c03673_abG.arK() ? C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 24.0f, string) * 0.25f : (float)fontRenderer.getStringWidth(string)));
            n5 /= 2;
            if (!c03673_abG.arQ()) {
                if (c03673_abG.arK()) {
                    C06920_aF.glPushMatrix();
                    C06920_aF.glTranslated(n2 + n - 11 + n5, n3, 0.0);
                    C06920_aF.glScalef(0.25f, 0.25f, 1.0f);
                    C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 0.0f, 0.0f, 24.0f, string, C02797_aCO.afV, c03673_abG.arV());
                    C06920_aF.glPopMatrix();
                } else {
                    C06920_aF.glPushMatrix();
                    C06920_aF.glScalef(0.7f, 0.7f, 1.0f);
                    if (bl) {
                        C05125_db.jn.a(C07004_bk.N08588_b.POST_HUD, networkPlayerInfo.renderStringIdPing, string, (int)((float)(n2 + n - 11 + n5 + 1) * 1.4285715f), (int)((float)n3 * 1.0f / 0.7f + 2.0f), C02797_aCO.afV, c03673_abG.arV());
                    } else {
                        fontRenderer.drawString(string, (float)(n2 + n - 11 + n5 + 1) * 1.4285715f, (float)n3 * 1.0f / 0.7f + 2.0f, -1, c03673_abG.arV());
                    }
                    C06920_aF.glPopMatrix();
                }
            }
            C05143_dt.x("tab-draw-ping-string");
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.enableBlend();
            if (n04753_b == C03673_abG.N04753_b.BEFORE_PING && c03673_abG.arS()) {
                if (!c03673_abG.arQ()) {
                    if (n4 < 100) {
                        n5 = 11 - C05125_db.badlionFontRenderer.a("999", 8.0f, C07056_h.N08647_a.TITLE);
                        n5 /= 2;
                    }
                } else {
                    n5 = 11;
                }
                this.renderBadlionIcon(networkPlayerInfo, n2 + n - 19 + n5, n3);
            }
            return;
        }
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        this.zLevel += 100.0f;
        if (!c03673_abG.arQ()) {
            int n6;
            if (c03673_abG.arR()) {
                n6 = networkPlayerInfo.getResponseTime();
                if (n6 < 0) {
                    C06910_W.bindHexColorRGBA(-65536);
                } else if (n6 < 150) {
                    C06910_W.bindHexColorRGBA(-16711936);
                } else if (n6 < 300) {
                    C06910_W.bindHexColorRGBA(-256);
                } else {
                    C06910_W.bindHexColorRGBA(-65536);
                }
                C05125_db.minecraft.UN().q(C06738_cJ.ceq);
            } else {
                this.mc.getTextureManager().bindTexture(icons);
            }
            n6 = 0;
            int n7 = 0;
            n7 = networkPlayerInfo.getResponseTime() < 0 ? 5 : (networkPlayerInfo.getResponseTime() < 150 ? 0 : (networkPlayerInfo.getResponseTime() < 300 ? 1 : (networkPlayerInfo.getResponseTime() < 600 ? 2 : (networkPlayerInfo.getResponseTime() < 1000 ? 3 : 4))));
            if (c03673_abG.arR()) {
                C05125_db.iY.b(n2 + n - 11, n3, n6 * 10, n7 * 8, 10, 8, 10.0f, 40.0f);
            } else {
                this.drawTexturedModalRect(n2 + n - 11, n3, 0 + n6 * 10, 176 + n7 * 8, 10, 8);
            }
        }
        if (n04753_b == C03673_abG.N04753_b.BEFORE_PING && Wrapper.getInstance().getActiveModProfile().getPlayerList().arS()) {
            this.renderBadlionIcon(networkPlayerInfo, n2 + n - (c03673_abG.arQ() ? 8 : 19), n3);
        }
        this.zLevel -= 100.0f;
    }

    private boolean renderBadlionIcon(NetworkPlayerInfo networkPlayerInfo, int n, int n2) {
        return C05125_db.getInstance().eY().a(this.getBlcPlayerInfo(networkPlayerInfo), n, n2);
    }

    private C03514_aPq getBlcPlayerInfo(NetworkPlayerInfo networkPlayerInfo) {
        C03514_aPq c03514_aPq = this.playerInfoCache.get(networkPlayerInfo.getGameProfile().getId());
        if (c03514_aPq != null) {
            return c03514_aPq;
        }
        if (networkPlayerInfo.getGameProfile().getId().version() != 4) {
            String[] stringArray;
            String string = C02489_WZ.stripColorCodesIncludingInvalid(this.getPlayerName(networkPlayerInfo));
            for (String string2 : stringArray = string.split(" ")) {
                Matcher matcher = C04083_ait.TD.matcher(string2);
                if (!matcher.matches()) continue;
                UUID uUID = Minecraft.getMinecraft().theWorld.getPlayerUUIDByName(string2);
                if (uUID != null) {
                    c03514_aPq = new C03514_aPq(new NetworkPlayerInfo(new GameProfile(uUID, string2)));
                }
                break;
            }
        } else {
            c03514_aPq = new C03514_aPq(networkPlayerInfo);
        }
        this.playerInfoCache.put(networkPlayerInfo.getGameProfile().getId(), c03514_aPq);
        return c03514_aPq;
    }

    private void drawScoreboardValues(ScoreObjective scoreObjective, int n, String string, int n2, int n3, NetworkPlayerInfo networkPlayerInfo) {
        int n4 = scoreObjective.getScoreboard().getValueFromObjective(string, scoreObjective).getScorePoints();
        if (scoreObjective.getRenderType() == IScoreObjectiveCriteria.EnumRenderType.HEARTS) {
            boolean bl;
            this.mc.getTextureManager().bindTexture(icons);
            if (this.lastTimeOpened == networkPlayerInfo.func_178855_p()) {
                if (n4 < networkPlayerInfo.func_178835_l()) {
                    networkPlayerInfo.func_178846_a(Minecraft.getSystemTime());
                    networkPlayerInfo.func_178844_b(this.guiIngame.getUpdateCounter() + 20);
                } else if (n4 > networkPlayerInfo.func_178835_l()) {
                    networkPlayerInfo.func_178846_a(Minecraft.getSystemTime());
                    networkPlayerInfo.func_178844_b(this.guiIngame.getUpdateCounter() + 10);
                }
            }
            if (Minecraft.getSystemTime() - networkPlayerInfo.func_178847_n() > 1000L || this.lastTimeOpened != networkPlayerInfo.func_178855_p()) {
                networkPlayerInfo.func_178836_b(n4);
                networkPlayerInfo.func_178857_c(n4);
                networkPlayerInfo.func_178846_a(Minecraft.getSystemTime());
            }
            networkPlayerInfo.func_178843_c(this.lastTimeOpened);
            networkPlayerInfo.func_178836_b(n4);
            int n5 = MathHelper.ceiling_float_int((float)Math.max(n4, networkPlayerInfo.func_178860_m()) / 2.0f);
            int n6 = Math.max(MathHelper.ceiling_float_int(n4 / 2), Math.max(MathHelper.ceiling_float_int(networkPlayerInfo.func_178860_m() / 2), 10));
            boolean bl2 = bl = networkPlayerInfo.func_178858_o() > (long)this.guiIngame.getUpdateCounter() && (networkPlayerInfo.func_178858_o() - (long)this.guiIngame.getUpdateCounter()) / 3L % 2L == 1L;
            if (n5 > 0) {
                float f2 = Math.min((float)(n3 - n2 - 4) / (float)n6, 9.0f);
                if (f2 > 3.0f) {
                    int n7;
                    for (n7 = n5; n7 < n6; ++n7) {
                        this.drawTexturedModalRect((float)n2 + (float)n7 * f2, (float)n, bl ? 25 : 16, 0, 9, 9);
                    }
                    for (n7 = 0; n7 < n5; ++n7) {
                        this.drawTexturedModalRect((float)n2 + (float)n7 * f2, (float)n, bl ? 25 : 16, 0, 9, 9);
                        if (bl) {
                            if (n7 * 2 + 1 < networkPlayerInfo.func_178860_m()) {
                                this.drawTexturedModalRect((float)n2 + (float)n7 * f2, (float)n, 70, 0, 9, 9);
                            }
                            if (n7 * 2 + 1 == networkPlayerInfo.func_178860_m()) {
                                this.drawTexturedModalRect((float)n2 + (float)n7 * f2, (float)n, 79, 0, 9, 9);
                            }
                        }
                        if (n7 * 2 + 1 < n4) {
                            this.drawTexturedModalRect((float)n2 + (float)n7 * f2, (float)n, n7 >= 10 ? 160 : 52, 0, 9, 9);
                        }
                        if (n7 * 2 + 1 != n4) continue;
                        this.drawTexturedModalRect((float)n2 + (float)n7 * f2, (float)n, n7 >= 10 ? 169 : 61, 0, 9, 9);
                    }
                } else {
                    float f3 = MathHelper.clamp_float((float)n4 / 20.0f, 0.0f, 1.0f);
                    int n8 = (int)((1.0f - f3) * 255.0f) << 16 | (int)(f3 * 255.0f) << 8;
                    String string2 = "" + (float)n4 / 2.0f;
                    boolean bl3 = Wrapper.getInstance().getActiveModProfile().getPlayerList().arK();
                    C01841_KN c01841_KN = C05125_db.customFontManager;
                    float f4 = n3;
                    float f5 = bl3 ? c01841_KN.a(C01953_MT.OPEN_SANS_SEMIBOLD, 32.0f, string2 + "hp") * 0.25f : (float)this.mc.fontRendererObj.getStringWidth(string2 + "hp");
                    if (f4 - f5 >= (float)n2) {
                        string2 = string2 + "hp";
                    }
                    if (bl3) {
                        C06920_aF.glPushMatrix();
                        C06920_aF.glTranslatef((float)((n3 + n2) / 2) - c01841_KN.a(C01953_MT.OPEN_SANS_SEMIBOLD, 32.0f, string2 + "hp") * 0.25f / 2.0f, n, 0.0f);
                        C06920_aF.glScalef(0.25f, 0.25f, 1.0f);
                        c01841_KN.a(C01953_MT.OPEN_SANS_SEMIBOLD, 0.0f, 0.0f, 32.0f, string2, new C02797_aCO(n8), Wrapper.getInstance().getActiveModProfile().getPlayerList().arU());
                        C06920_aF.glPopMatrix();
                    } else {
                        this.mc.fontRendererObj.drawString(string2, (n3 + n2) / 2 - this.mc.fontRendererObj.getStringWidth(string2) / 2, n, n8, Wrapper.getInstance().getActiveModProfile().getPlayerList().arU());
                    }
                }
            }
        } else {
            String string3 = (Object)((Object)EnumChatFormatting.YELLOW) + "" + n4;
            if (Wrapper.getInstance().getActiveModProfile().getPlayerList().arK()) {
                C06920_aF.glPushMatrix();
                C06920_aF.glTranslatef((float)n3 - C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 32.0f, string3) * 0.25f, (float)n - 0.5f, 0.0f);
                C06920_aF.glScalef(0.25f, 0.25f, 1.0f);
                C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 0.0f, 0.0f, 32.0f, string3, C02797_aCO.afV, Wrapper.getInstance().getActiveModProfile().getPlayerList().arU());
                C06920_aF.glPopMatrix();
            } else {
                this.mc.fontRendererObj.drawString(string3, n3 - this.mc.fontRendererObj.getStringWidth(string3), n, 0xFFFFFF, Wrapper.getInstance().getActiveModProfile().getPlayerList().arU());
            }
        }
    }

    public void setFooter(IChatComponent iChatComponent) {
        this.footer = iChatComponent;
    }

    public void setHeader(IChatComponent iChatComponent) {
        this.header = iChatComponent;
    }

    public void resetFooterHeader() {
        this.header = null;
        this.footer = null;
    }

    static class PlayerComparator
    implements Comparator<NetworkPlayerInfo> {
        private PlayerComparator() {
        }

        @Override
        public int compare(NetworkPlayerInfo networkPlayerInfo, NetworkPlayerInfo networkPlayerInfo2) {
            ScorePlayerTeam scorePlayerTeam = networkPlayerInfo.getPlayerTeam();
            ScorePlayerTeam scorePlayerTeam2 = networkPlayerInfo2.getPlayerTeam();
            return ComparisonChain.start().compareTrueFirst(networkPlayerInfo.getGameType() != WorldSettings.GameType.SPECTATOR, networkPlayerInfo2.getGameType() != WorldSettings.GameType.SPECTATOR).compare((Comparable)((Object)(scorePlayerTeam != null ? scorePlayerTeam.getRegisteredName() : "")), (Comparable)((Object)(scorePlayerTeam2 != null ? scorePlayerTeam2.getRegisteredName() : ""))).compare((Comparable)((Object)networkPlayerInfo.getGameProfile().getName()), (Comparable)((Object)networkPlayerInfo2.getGameProfile().getName())).result();
        }

        @Override
        public /* synthetic */ int compare(Object object, Object object2) {
            return this.compare((NetworkPlayerInfo)object, (NetworkPlayerInfo)object2);
        }
    }
}

