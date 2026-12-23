/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C02426_VP;
import net.badlion.a.C02437_Va;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02448_Vl;
import net.badlion.a.C02501_Wl;
import net.badlion.a.C02507_Wr;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C03434_aOP;
import net.badlion.a.C03490_aPS;
import net.badlion.a.C03492_aPU;
import net.badlion.a.C03523_aPz;
import net.badlion.a.C04499_aql;
import net.badlion.a.C05089_cs;
import net.badlion.a.C05090_ct;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.GuiCommandBlock;
import net.minecraft.client.gui.GuiControls;
import net.minecraft.client.gui.GuiCreateFlatWorld;
import net.minecraft.client.gui.GuiCreateWorld;
import net.minecraft.client.gui.GuiCustomizeSkin;
import net.minecraft.client.gui.GuiCustomizeWorldScreen;
import net.minecraft.client.gui.GuiDisconnected;
import net.minecraft.client.gui.GuiDownloadTerrain;
import net.minecraft.client.gui.GuiEnchantment;
import net.minecraft.client.gui.GuiErrorScreen;
import net.minecraft.client.gui.GuiFlatPresets;
import net.minecraft.client.gui.GuiGameOver;
import net.minecraft.client.gui.GuiIngameMenu;
import net.minecraft.client.gui.GuiLanguage;
import net.minecraft.client.gui.GuiMainMenu;
import net.minecraft.client.gui.GuiMemoryErrorScreen;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.gui.GuiOptions;
import net.minecraft.client.gui.GuiRenameWorld;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiScreenAddServer;
import net.minecraft.client.gui.GuiScreenBook;
import net.minecraft.client.gui.GuiScreenCustomizePresets;
import net.minecraft.client.gui.GuiScreenDemo;
import net.minecraft.client.gui.GuiScreenOptionsSounds;
import net.minecraft.client.gui.GuiScreenRealmsProxy;
import net.minecraft.client.gui.GuiScreenResourcePacks;
import net.minecraft.client.gui.GuiScreenServerList;
import net.minecraft.client.gui.GuiScreenWorking;
import net.minecraft.client.gui.GuiSelectWorld;
import net.minecraft.client.gui.GuiShareToLan;
import net.minecraft.client.gui.GuiSnooper;
import net.minecraft.client.gui.GuiVideoSettings;
import net.minecraft.client.gui.GuiWinGame;
import net.minecraft.client.gui.GuiYesNo;
import net.minecraft.client.gui.ScreenChatOptions;
import net.minecraft.client.gui.achievement.GuiAchievements;
import net.minecraft.client.gui.achievement.GuiStats;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.gui.inventory.GuiContainerCreative;
import net.minecraft.client.gui.inventory.GuiEditSign;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.gui.stream.GuiIngestServers;
import net.minecraft.client.gui.stream.GuiStreamOptions;
import net.minecraft.client.gui.stream.GuiStreamUnavailable;
import net.minecraft.client.gui.stream.GuiTwitchUserMode;
import net.minecraft.client.multiplayer.GuiConnecting;
import net.minecraft.inventory.Slot;
import net.minecraft.nbt.NBTTagList;

public class C03491_aPT
implements C02508_Ws {
    private static final Map<Class<? extends Gui>, C02501_Wl> cWc = new HashMap<Class<? extends Gui>, C02501_Wl>();
    private final GuiScreen cWd;
    private final C02501_Wl guiType;

    public C03491_aPT(GuiScreen guiScreen) {
        this.cWd = guiScreen;
        this.guiType = cWc.containsKey(guiScreen.getClass()) ? cWc.get(guiScreen.getClass()) : (guiScreen instanceof GuiContainer ? C02501_Wl.CONTAINER : C02501_Wl.UNKNOWN);
    }

    @Override
    public int getWidth() {
        return this.cWd.width;
    }

    @Override
    public int getHeight() {
        return this.cWd.height;
    }

    @Override
    public C02501_Wl afK() {
        return this.guiType;
    }

    @Override
    public boolean isButtonOccludedByOtherGui(int n, int n2) {
        return this.cWd.isButtonOccludedByOtherGui(n, n2);
    }

    @Override
    public boolean afL() {
        return this.cWd instanceof GuiScreenBook;
    }

    @Override
    public C02426_VP afM() {
        NBTTagList nBTTagList;
        if (this.cWd instanceof GuiScreenBook && (nBTTagList = ((GuiScreenBook)this.cWd).bookPages) != null) {
            return new C03523_aPz(nBTTagList);
        }
        return null;
    }

    @Override
    public int afN() {
        return this.cWd instanceof GuiScreenBook ? ((GuiScreenBook)this.cWd).currPage : 0;
    }

    @Override
    public boolean afO() {
        return this.cWd instanceof GuiChest;
    }

    @Override
    public boolean afP() {
        return false;
    }

    @Override
    public C02437_Va afQ() {
        return this.cWd instanceof GuiChest ? (C02437_Va)((GuiChest)this.cWd).inventorySlots.getBadlionContainer() : null;
    }

    @Override
    public C02507_Wr afR() {
        return this.cWd instanceof GuiEditSign ? new C03490_aPS((GuiEditSign)this.cWd) : null;
    }

    @Override
    public boolean afS() {
        return this.cWd instanceof GuiContainer;
    }

    public GuiScreen bJx() {
        return this.cWd;
    }

    @Override
    public void dp(int n) {
        if (this.afO()) {
            GuiChest guiChest = (GuiChest)this.cWd;
            guiChest.handleMouseClick(guiChest.inventorySlots.getSlot(n), n, 0, 0);
        }
    }

    @Override
    public void L(int n, int n2, int n3) {
        if (this.afO()) {
            GuiChest guiChest = (GuiChest)this.cWd;
            guiChest.handleMouseClick(guiChest.inventorySlots.getSlot(n), n, n2, n3);
        }
    }

    @Override
    public C02444_Vh bb(int n, int n2) {
        if (!this.afS()) {
            return null;
        }
        GuiContainer guiContainer = (GuiContainer)this.cWd;
        Slot slot = guiContainer.getSlotAtPosition(n, n2);
        if (slot != null && slot.getHasStack()) {
            return new C03434_aOP(slot.getStack());
        }
        return null;
    }

    @Override
    public C02448_Vl afT() {
        if (!(this.cWd instanceof GuiContainer)) {
            return null;
        }
        GuiContainer guiContainer = (GuiContainer)this.cWd;
        if (guiContainer.theSlot == null) {
            return null;
        }
        return guiContainer.theSlot.getBadlionSlot();
    }

    @Override
    public void a(int n, int n2, List<String> list) {
        this.cWd.drawHoveringText(list, n, n2);
    }

    @Override
    public int getGuiLeft() {
        if (this.cWd instanceof GuiContainer) {
            return ((GuiContainer)this.cWd).guiLeft;
        }
        return -1;
    }

    @Override
    public int afU() {
        if (this.cWd instanceof GuiContainer) {
            return ((GuiContainer)this.cWd).guiTop;
        }
        return -1;
    }

    @Override
    public boolean afV() {
        return this.cWd instanceof GuiChat;
    }

    @Override
    public void afW() {
        this.cWd.drawDefaultBackground();
    }

    @Override
    public void handleKeyPressOnState(C04499_aql c04499_aql, char c2, int n) {
        this.cWd.handleKeyPressOnState(c04499_aql, c2, n);
    }

    @Override
    public void handleMousePressOnState(C04499_aql c04499_aql, int n, int n2, int n3) {
        this.cWd.handleMousePressOnState(c04499_aql, n, n2, n3);
    }

    @Override
    public void setHoveredSlot(int n) {
        this.cWd.setHoveredSlot(n);
    }

    @Override
    public boolean afX() {
        return this.cWd instanceof GuiContainer;
    }

    @Override
    public String afY() {
        return null;
    }

    @Override
    public Object afZ() {
        return this.cWd;
    }

    @Override
    public int dq(int n) {
        GuiEnchantment guiEnchantment = (GuiEnchantment)this.cWd;
        return guiEnchantment.container.enchantLevels[n];
    }

    static {
        cWc.put(C03492_aPU.class, C02501_Wl.BADLION_OVERLAY);
        cWc.put(GuiChat.class, C02501_Wl.CHAT);
        cWc.put(GuiCommandBlock.class, C02501_Wl.COMMAND_BLOCK);
        cWc.put(GuiControls.class, C02501_Wl.CONTROLS);
        cWc.put(GuiCreateFlatWorld.class, C02501_Wl.CREATE_FLAT_WORLD);
        cWc.put(GuiCreateWorld.class, C02501_Wl.CREATE_WORLD);
        cWc.put(GuiCustomizeSkin.class, C02501_Wl.CUSTOMIZE_SKIN);
        cWc.put(GuiCustomizeWorldScreen.class, C02501_Wl.CUSTOMIZE_WORLD_SCREEN);
        cWc.put(GuiDisconnected.class, C02501_Wl.DISCONNECTED);
        cWc.put(GuiDownloadTerrain.class, C02501_Wl.DOWNLOAD_TERRAIN);
        cWc.put(GuiErrorScreen.class, C02501_Wl.ERROR_SCREEN);
        cWc.put(GuiFlatPresets.class, C02501_Wl.FLAT_PRESETS);
        cWc.put(GuiGameOver.class, C02501_Wl.GAME_OVER);
        cWc.put(GuiIngameMenu.class, C02501_Wl.INGAME_MENU);
        cWc.put(GuiInventory.class, C02501_Wl.INVENTORY);
        cWc.put(GuiContainerCreative.class, C02501_Wl.INVENTORY);
        cWc.put(GuiLanguage.class, C02501_Wl.LANGUAGE);
        cWc.put(GuiMainMenu.class, C02501_Wl.MAIN_MENU);
        cWc.put(GuiMemoryErrorScreen.class, C02501_Wl.MEMORY_ERROR_SCREEN);
        cWc.put(GuiMultiplayer.class, C02501_Wl.MULTIPLAYER);
        cWc.put(GuiOptions.class, C02501_Wl.OPTIONS);
        cWc.put(GuiRenameWorld.class, C02501_Wl.RENAME_WORLD);
        cWc.put(GuiScreenAddServer.class, C02501_Wl.SCREEN_ADD_SERVER);
        cWc.put(GuiScreenBook.class, C02501_Wl.SCREEN_BOOK);
        cWc.put(GuiScreenCustomizePresets.class, C02501_Wl.SCREEN_CUSTOMIZE_PRESETS);
        cWc.put(GuiScreenDemo.class, C02501_Wl.SCREEN_DEMO);
        cWc.put(GuiScreenOptionsSounds.class, C02501_Wl.SCREEN_OPTIONS_SOUNDS);
        cWc.put(GuiScreenRealmsProxy.class, C02501_Wl.SCREEN_REALMS_PROXY);
        cWc.put(GuiScreenResourcePacks.class, C02501_Wl.SCREEN_RESOURCE_PACKS);
        cWc.put(GuiScreenServerList.class, C02501_Wl.SCREEN_SERVER_LIST);
        cWc.put(GuiScreenWorking.class, C02501_Wl.SCREEN_WORKING);
        cWc.put(GuiSelectWorld.class, C02501_Wl.SELECT_WORLD);
        cWc.put(GuiShareToLan.class, C02501_Wl.SHARE_TO_LAN);
        cWc.put(GuiSnooper.class, C02501_Wl.SNOOPER);
        cWc.put(GuiVideoSettings.class, C02501_Wl.VIDEO_SETTINGS);
        cWc.put(GuiWinGame.class, C02501_Wl.WIN_GAME);
        cWc.put(GuiYesNo.class, C02501_Wl.YES_NO);
        cWc.put(ScreenChatOptions.class, C02501_Wl.SCREEN_CHAT_OPTIONS);
        cWc.put(GuiAchievements.class, C02501_Wl.ACHIEVEMENTS);
        cWc.put(GuiStats.class, C02501_Wl.STATS);
        cWc.put(GuiContainer.class, C02501_Wl.CONTAINER);
        cWc.put(GuiEditSign.class, C02501_Wl.EDIT_SIGN);
        cWc.put(GuiIngestServers.class, C02501_Wl.INGEST_SERVERS);
        cWc.put(GuiStreamOptions.class, C02501_Wl.STREAM_OPTIONS);
        cWc.put(GuiStreamUnavailable.class, C02501_Wl.STREAM_UNAVAILABLE);
        cWc.put(GuiTwitchUserMode.class, C02501_Wl.TWITCH_USER_MODE);
        cWc.put(GuiConnecting.class, C02501_Wl.CONNECTING);
        cWc.put(C05089_cs.class, C02501_Wl.REPLAY_EMPTY_MENU);
        cWc.put(C05090_ct.class, C02501_Wl.REPLAY_LOADING);
    }
}

