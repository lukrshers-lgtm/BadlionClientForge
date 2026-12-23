/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonPrimitive
 *  org.apache.commons.lang3.SystemUtils
 *  org.apache.logging.log4j.Level
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.apache.logging.log4j.core.Logger
 *  org.lwjgl.opengl.ContextCapabilities
 *  org.lwjgl.opengl.Display
 *  org.lwjgl.opengl.DisplayMode
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GLContext
 *  oshi.SystemInfo
 *  oshi.hardware.Processor
 */
package net.badlion.client;

import com.google.common.collect.Lists;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.badlion.a.BetterFramesConfig;
import net.badlion.a.C01509_E;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01933_M;
import net.badlion.a.C01961_Mb;
import net.badlion.a.C02029_Nq;
import net.badlion.a.C02402_Us;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02499_Wj;
import net.badlion.a.C02501_Wl;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02573_YD;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02741_aBL;
import net.badlion.a.C02742_aBM;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02764_aBi;
import net.badlion.a.C02997_aGC;
import net.badlion.a.C03001_aGG;
import net.badlion.a.C03257_aKy;
import net.badlion.a.C03474_aPC;
import net.badlion.a.C03475_aPD;
import net.badlion.a.C03476_aPE;
import net.badlion.a.C03483_aPL;
import net.badlion.a.C03485_aPN;
import net.badlion.a.C03517_aPt;
import net.badlion.a.C03534_aQJ;
import net.badlion.a.C03560_aQj;
import net.badlion.a.C03563_aQm;
import net.badlion.a.C03572_aQv;
import net.badlion.a.C03630_aaQ;
import net.badlion.a.C03632_aaS;
import net.badlion.a.C04302_an;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05058_cN;
import net.badlion.a.C05061_cQ;
import net.badlion.a.C05125_db;
import net.badlion.a.C05131_dh;
import net.badlion.a.C05136_dm;
import net.badlion.a.C05743_pJ;
import net.badlion.a.C05945_t;
import net.badlion.client.C06317_a;
import net.badlion.client.C06318_b;
import net.badlion.client.C06319_c;
import net.badlion.client.mods.misc.C06324_a;
import net.badlion.clientcommon.hooks.C06396_d;
import net.badlion.clientcommon.main.Launch;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.type.cosmetics.load.AVIFInfo;
import net.badlion.clientcommon.util.AWTUtils;
import net.badlion.clientcommon.util.C06933_aS;
import net.badlion.clientcommon.util.C07027_cb;
import net.badlion.clientcommon.util.C07074_z;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.block.BlockFence;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockFlower;
import net.minecraft.block.BlockSkull;
import net.minecraft.block.BlockTallGrass;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.GuiIngame;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.multiplayer.GuiConnecting;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.entity.boss.BossStatus;
import net.minecraft.init.Blocks;
import net.minecraft.network.NetworkManager;
import net.minecraft.stats.Achievement;
import net.minecraft.stats.StatBase;
import net.minecraft.stats.StatList;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.IBlockAccess;
import org.apache.commons.lang3.SystemUtils;
import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.Logger;
import org.lwjgl.opengl.ContextCapabilities;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.DisplayMode;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GLContext;
import oshi.SystemInfo;
import oshi.hardware.Processor;

@C02746_aBQ
public class Wrapper
implements C05131_dh {
    private static final org.apache.logging.log4j.Logger LOGGER = LogManager.getLogger(Wrapper.class);
    private boolean disableDebug = true;
    private boolean wasConnected;
    private boolean globalMouseButtonHandle;
    public String currentPremiumConnection;
    public NetworkManager networkManager;
    private String connectIpAddress;
    private boolean loadedSettings;
    private boolean connecting;
    private int connectPort;
    public int mouse_wheel;
    private boolean loaded;
    private int tabTipBACTicks;
    private boolean fancyGraphics;
    public String currentIp;
    public String connectingHostname;
    private C02742_aBM buildType;
    private String currentConnection;
    private boolean edit;
    private C06681_bF editMod;
    public static String key;
    private static String version;
    private static int jsonVersion;
    public boolean premium;
    private boolean connected;
    private int failSafe;
    public boolean flags;
    private int lastDisplayX;
    private int lastDisplayY;
    private List<C02741_aBL> bacServers = new ArrayList<C02741_aBL>();
    private final List<String> permissions = new ArrayList<String>();
    private C05125_db badlionClient;
    private C03257_aKy hypixelModAPILoader;
    @C02746_aBQ
    private static Wrapper instance;
    private boolean displayResourcePackWarning;
    private boolean displayedResourcePackWarning;

    public boolean shouldDisableDebug() {
        return this.disableDebug;
    }

    public Wrapper(C02402_Us c02402_Us) {
        LOGGER.info("WRAPPER INIT");
        instance = this;
        C05061_cQ.init();
        C05125_db.minecraft = c02402_Us;
        C05125_db.iW = new C03476_aPE();
        C05125_db.iY = new C03485_aPN();
        C05125_db.iZ = new C03534_aQJ();
        C05125_db.ja = new C03483_aPL();
        C05125_db.jb = new C02499_Wj(C05125_db.ja);
        C05125_db.je = new C03474_aPC();
        C05125_db.jI = new C01509_E();
        C05125_db.jf = new C03517_aPt();
        C05125_db.jg = new C01933_M();
        C05125_db.jh = new C03475_aPD();
        C05125_db.ji = new C05945_t();
        C05125_db.jj = new C03560_aQj();
        C01961_Mb.atZ = n -> {
            Minecraft minecraft = Minecraft.getMinecraft();
            minecraft.getTextureMapBlocks().setMipmapLevels((int)n);
            minecraft.getTextureManager().bindTexture(TextureMap.locationBlocksTexture);
            minecraft.getTextureMapBlocks().setBlurMipmapDirect(false, n > 0);
            minecraft.scheduleResourcesRefresh();
        };
        C02764_aBi.lt("WRAPPER_SET_FIELDS");
        LOGGER.info("Badlion Client INIT");
        this.badlionClient = new C05125_db(this, C02749_aBT.v1_8, Launch.OPTIFINE_LOADED);
        C02764_aBi.lt("WRAPPER_CREATE_CLIENT");
        LOGGER.info("Badlion Client POST INIT");
        this.badlionClient.a(new C04302_an());
        LOGGER.info("Badlion Client 1");
        this.badlionClient.a(new C06324_a());
        LOGGER.info("Badlion Client 3");
        ((Logger)LogManager.getLogger()).setLevel(Level.INFO);
        LOGGER.info("LogManager Set Level");
        try {
            this.buildType = C02742_aBM.valueOf(version.split("-")[2]);
        }
        catch (Exception exception) {
            this.buildType = C02742_aBM.TEST;
        }
        LOGGER.info("Build type");
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("key", (JsonElement)new JsonPrimitive(Launch.TOKEN));
        jsonObject.add("port", (JsonElement)new JsonPrimitive((Number)Launch.BADLION_PORT));
        jsonObject.add("path", (JsonElement)new JsonPrimitive(Launch.BADLION_PATH));
        Launch.TOKEN = jsonObject.toString();
        C02764_aBi.bpN();
        LOGGER.info("[DEBUG] Loading Lib Start");
        while (!this.load()) {
            LOGGER.info("[DEBUG] Load failed, trying again");
            try {
                Thread.sleep(1000L);
            }
            catch (InterruptedException interruptedException) {
                interruptedException.printStackTrace();
            }
        }
        C02764_aBi.lt("WRAPPER_LOAD_NATIVES");
    }

    public void loadModProfile() {
        this.badlionClient.a(new C06317_a());
    }

    public void init() {
        C07074_z.doStart();
        C02764_aBi.lt("watchdog");
        if (!GLContext.getCapabilities().OpenGL15) {
            AWTUtils.lU(C01883_LC.b("Your OpenGL version is outdated. Please update your graphic card drivers to use Badlion Client.", new Object[0]));
            System.exit(0);
        }
        this.badlionClient.b(new C06317_a());
    }

    @Override
    public List<C02741_aBL> getBacServers() {
        return this.bacServers;
    }

    public void releaseMouse() {
        this.globalMouseButtonHandle = false;
    }

    public boolean getGlobalMouseState() {
        return this.globalMouseButtonHandle;
    }

    public void toggleButtonStatus() {
        this.globalMouseButtonHandle = true;
    }

    @Override
    public C02573_YD getModProfileManager() {
        return this.badlionClient.getModProfileManager();
    }

    @Override
    public void setBacServers(List<C02741_aBL> list) {
        this.bacServers = list;
    }

    @Override
    public C02608_Ym getActiveModProfile() {
        C02573_YD c02573_YD = this.getModProfileManager();
        if (c02573_YD == null || c02573_YD.getActiveModProfile() == null) {
            return null;
        }
        return c02573_YD.getActiveModProfile();
    }

    @Override
    public boolean hasLoadedSettings() {
        return this.loadedSettings;
    }

    public void setCurrentConnection(String string) {
        this.currentConnection = string;
    }

    @Override
    public String getCurrentConnection() {
        return this.currentConnection;
    }

    @Override
    public boolean shouldDisplayResourcePackWarning() {
        return this.displayResourcePackWarning;
    }

    private void displayResourcePackWarning() {
        this.displayResourcePackWarning = true;
    }

    @Override
    public void hideResourcePackWarning() {
        this.displayResourcePackWarning = false;
        this.displayedResourcePackWarning = false;
    }

    @Override
    public boolean hasDisplayedResourcePackWarning() {
        return this.displayedResourcePackWarning;
    }

    @Override
    public void setDisplayedResourcePackWarning(boolean bl) {
        this.displayedResourcePackWarning = bl;
    }

    @Override
    public void checkResourcePacks() {
    }

    public void showBACTabTip() {
        this.tabTipBACTicks += 3;
        if ((double)this.tabTipBACTicks > (double)C05125_db.minecraft.UM() * 0.5) {
            this.tabTipBACTicks = (int)((double)C05125_db.minecraft.UM() * 0.5);
        }
    }

    public int getRealScaleFactor() {
        return Math.max(2, C07027_cb.bCU());
    }

    public static int getJsonVersion() {
        return jsonVersion;
    }

    public static String getVersion() {
        return version;
    }

    public void sendClientToServer(String string, int n) {
        this.badlionClient.fW().a(new C06933_aS(string, n));
    }

    public void sendServerToClient(String string, int n) {
        this.badlionClient.fV().a(new C06933_aS(string, n));
    }

    public void updateConnection(boolean bl) {
        new C02029_Nq().send();
        if (!bl) {
            this.connected = false;
            this.getModProfileManager().aoi();
        }
        String string = C05125_db.iR.toJson((Object)new C02997_aGC(bl ? 2 : 1));
        LOGGER.info("Update connection state: '" + string + "'");
        this.updateConnectionStatus(string);
    }

    public void updateConnection(int n, String string) {
        String string2;
        new C02029_Nq().send();
        if (Minecraft.getMinecraft().isIntegratedServerRunning()) {
            LOGGER.info("Update Connection State: 4");
            string2 = C05125_db.iR.toJson((Object)new C02997_aGC(4));
        } else {
            LOGGER.info("Update Connection State: 3");
            LOGGER.info("Update Connection Server: " + string);
            C02997_aGC c02997_aGC = new C02997_aGC(3);
            c02997_aGC.a(new C03001_aGG(string));
            string2 = C05125_db.iR.toJson((Object)c02997_aGC);
        }
        LOGGER.info("Update connection status json2: '" + string2 + "'");
        this.updateConnectionStatus(string2);
    }

    public boolean frameTick() {
        GuiConnecting guiConnecting;
        boolean bl;
        C05125_db.getInstance().fy();
        if (C05125_db.minecraft.getGameSettings().agu() != this.fancyGraphics) {
            this.fancyGraphics = !this.fancyGraphics;
            C05125_db.minecraft.Vh();
        }
        this.badlionClient.eW().tick();
        if (!(C05125_db.minecraft.kA() != null || C05125_db.minecraft.UT() != null && C05125_db.minecraft.UT().afK().equals((Object)C02501_Wl.CONNECTING))) {
            this.currentConnection = null;
        }
        C05125_db.minecraft.getRenderManager().dG(this.getActiveModProfile().getHitboxes().isEnabled());
        if (C05125_db.minecraft.UI() != this.lastDisplayX || C05125_db.minecraft.UJ() != this.lastDisplayY) {
            this.lastDisplayX = C05125_db.minecraft.UI();
            this.lastDisplayY = C05125_db.minecraft.UJ();
        }
        boolean bl2 = bl = this.connected && this.premium && C05125_db.minecraft.UZ() != null;
        if (bl != this.wasConnected) {
            this.wasConnected = bl;
            if (bl) {
                this.updateConnection(true);
            }
        }
        if (this.connected && C05125_db.minecraft.UZ() == null) {
            this.updateConnection(false);
        }
        if (!this.connected && C05125_db.minecraft.UZ() != null && C05125_db.minecraft.UQ() != null && C05125_db.minecraft.kA() != null) {
            this.connected = true;
            if (!this.premium) {
                this.updateConnection(3, this.connectingHostname);
            }
        }
        if (C05125_db.minecraft.UT() != null && C05125_db.minecraft.UT().afK().equals((Object)C02501_Wl.CONNECTING) && (guiConnecting = (GuiConnecting)Minecraft.getMinecraft().currentScreen).getIP() != null && guiConnecting.getPort() != 0 && !guiConnecting.isConnecting()) {
            guiConnecting.connect(guiConnecting.getIP(), guiConnecting.getPort());
        }
        C05125_db.getInstance().fp().tick();
        C05125_db.getInstance().fq().tick();
        return true;
    }

    public boolean load() {
        if (this.loaded) {
            return true;
        }
        try {
            LOGGER.info("Loading BLC START...............");
            System.loadLibrary("badlion_electron");
            if (SystemUtils.IS_OS_MAC_OSX || SystemUtils.IS_OS_LINUX) {
                LOGGER.info("Loading MAC/LINUX........");
                this.Init();
            }
            LOGGER.info("Loading BLC END...............");
            boolean bl = this.Unlock(Launch.TOKEN);
            if (!bl) {
                LOGGER.info("Unlock failed shutting down.");
                System.exit(-1);
                return false;
            }
            this.loaded = true;
            return true;
        }
        catch (UnsatisfiedLinkError unsatisfiedLinkError) {
            LOGGER.catching((Throwable)unsatisfiedLinkError);
            AWTUtils.lU(C01883_LC.b("Please use the Badlion launcher!  If you are seeing this error constantly, please fully restart the Badlion Client and launcher.", new Object[0]));
            System.exit(0);
            LOGGER.info("[DEBUG] Loading failed loaded: " + this.loaded);
            return false;
        }
    }

    @C02746_aBQ
    public static boolean checkClearglassBlock(IBlockState iBlockState, IBlockAccess iBlockAccess, BlockPos blockPos) {
        Block block = iBlockState.getBlock();
        return Wrapper.checkClearglassBlock(block, iBlockAccess, blockPos);
    }

    @C02746_aBQ
    public static boolean checkClearglassBlock(Block block, IBlockAccess iBlockAccess, BlockPos blockPos) {
        Object object;
        BetterFramesConfig betterFramesConfig = C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
        if (block instanceof BlockTallGrass && betterFramesConfig.getDisableTallGrass().booleanValue()) {
            return true;
        }
        if (block instanceof BlockFlower && betterFramesConfig.getDisableFlowers().booleanValue()) {
            return true;
        }
        boolean bl = betterFramesConfig.getDisableDoubleTallGrass().booleanValue();
        boolean bl2 = betterFramesConfig.getDisableDoubleTallFlowers().booleanValue();
        if (block instanceof BlockDoublePlant && (bl2 || bl) && ((object = ((BlockDoublePlant)block).getVariant(iBlockAccess, blockPos)) == BlockDoublePlant.EnumPlantType.FERN || object == BlockDoublePlant.EnumPlantType.GRASS ? bl : bl2)) {
            return true;
        }
        if (block instanceof BlockFence && betterFramesConfig.getDisableFences().isTrue()) {
            return true;
        }
        if (block instanceof BlockFenceGate && betterFramesConfig.getDisableFenceGates().isTrue()) {
            return true;
        }
        if (block instanceof BlockSkull && betterFramesConfig.getDisableSkulls().isTrue()) {
            return true;
        }
        object = C03632_aaS.apP();
        if (object != null && ((C02615_Yt)object).isEnabled() && ((C03632_aaS)object).apQ().isFalse()) {
            if (((C03632_aaS)object).apR().isTrue() && (block == Blocks.glass || block == Blocks.glass_pane)) {
                return true;
            }
            return ((C03632_aaS)object).apS().isTrue() && (block == Blocks.stained_glass || block == Blocks.stained_glass_pane);
        }
        return false;
    }

    @Override
    public void handleFullScreen() {
        if (SystemUtils.IS_OS_MAC_OSX) {
            return;
        }
        if (this.getActiveModProfile().getBetterframesConfig().getBorderlessWindow().isTrue()) {
            if (Minecraft.getMinecraft().isFullScreen()) {
                System.setProperty("org.lwjgl.opengl.Window.undecorated", "true");
                Display.setDisplayMode((DisplayMode)Display.getDesktopDisplayMode());
                Display.setLocation((int)0, (int)0);
                Display.setFullscreen((boolean)false);
                Display.setResizable((boolean)false);
            } else {
                System.setProperty("org.lwjgl.opengl.Window.undecorated", "false");
                Display.setDisplayMode((DisplayMode)new DisplayMode(Minecraft.getMinecraft().displayWidth, Minecraft.getMinecraft().displayHeight));
                Display.setResizable((boolean)false);
                Display.setResizable((boolean)true);
            }
        } else {
            Display.setFullscreen((boolean)Minecraft.getMinecraft().isFullScreen());
            System.setProperty("org.lwjgl.opengl.Window.undecorated", "false");
            Display.setResizable((boolean)false);
            Display.setResizable((boolean)true);
        }
    }

    @Override
    public int getShaderIndex() {
        if (Launch.OPTIFINE_LOADED) {
            try {
                Field field = EntityRenderer.class.getDeclaredField("ac");
                field.setAccessible(true);
                return field.getInt(Minecraft.getMinecraft().entityRenderer);
            }
            catch (IllegalAccessException | NoSuchFieldException reflectiveOperationException) {
                try {
                    Field field = EntityRenderer.class.getDeclaredField("shaderIndex");
                    field.setAccessible(true);
                    return field.getInt(Minecraft.getMinecraft().entityRenderer);
                }
                catch (Exception exception) {
                    reflectiveOperationException.printStackTrace();
                    exception.printStackTrace();
                    LOGGER.info("Error getting field ac: " + reflectiveOperationException.getMessage());
                    LOGGER.info("Error getting field ac: " + reflectiveOperationException.getMessage());
                    return 0;
                }
            }
        }
        return C05125_db.minecraft.Vb().getShaderIndex();
    }

    @Override
    public void setShaderIndex(int n) {
        if (Launch.OPTIFINE_LOADED) {
            try {
                Field field = EntityRenderer.class.getDeclaredField("ac");
                field.setAccessible(true);
                field.set(Minecraft.getMinecraft().entityRenderer, n);
            }
            catch (IllegalAccessException | NoSuchFieldException reflectiveOperationException) {
                try {
                    Field field = EntityRenderer.class.getDeclaredField("shaderIndex");
                    field.setAccessible(true);
                    field.set(Minecraft.getMinecraft().entityRenderer, n);
                }
                catch (Exception exception) {
                    reflectiveOperationException.printStackTrace();
                    exception.printStackTrace();
                    LOGGER.info("Error setting field ac: " + reflectiveOperationException.getMessage());
                }
            }
        } else {
            C05125_db.minecraft.Vb().setShaderIndex(n);
        }
    }

    @Override
    public void loadShader(C02474_WK c02474_WK) {
        if (Launch.OPTIFINE_LOADED) {
            try {
                Method method = EntityRenderer.class.getDeclaredMethod("a", ResourceLocation.class);
                method.setAccessible(true);
                method.invoke(Minecraft.getMinecraft().entityRenderer, ((C03563_aQm)c02474_WK).getResourceLocation());
            }
            catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException reflectiveOperationException) {
                try {
                    Method method = EntityRenderer.class.getDeclaredMethod("loadShader", ResourceLocation.class);
                    method.setAccessible(true);
                    method.invoke(Minecraft.getMinecraft().entityRenderer, ((C03563_aQm)c02474_WK).getResourceLocation());
                }
                catch (Exception exception) {
                    LOGGER.info("Error invoking method load shader: " + reflectiveOperationException.getMessage());
                    reflectiveOperationException.printStackTrace();
                    exception.printStackTrace();
                }
            }
        } else {
            C05125_db.minecraft.Vb().loadShader(c02474_WK);
        }
    }

    public boolean shouldRenderChunk(RenderChunk renderChunk) {
        if (!C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getFpsBoost().isTrue()) {
            return true;
        }
        BlockPos blockPos = renderChunk.getPosition();
        int n = Math.abs(((int)Minecraft.getMinecraft().thePlayer.posX >> 4) - (blockPos.getX() >> 4));
        int n2 = Math.abs(((int)Minecraft.getMinecraft().thePlayer.posZ >> 4) - (blockPos.getZ() >> 4));
        return C06396_d.SERVER_VIEW_DISTANCE == -1 || n <= C06396_d.SERVER_VIEW_DISTANCE && n2 <= C06396_d.SERVER_VIEW_DISTANCE;
    }

    @Override
    public String getBlcVersion() {
        return version;
    }

    public void hideBACTooltip() {
        this.tabTipBACTicks = 0;
    }

    public boolean isBACTooltipShowing() {
        if (this.tabTipBACTicks-- < 0) {
            this.tabTipBACTicks = 0;
        }
        return (double)this.tabTipBACTicks > 0.25 * (double)C05125_db.minecraft.UM();
    }

    @Override
    public C02742_aBM getBuildType() {
        return this.buildType;
    }

    @Override
    public List<String> getPermissions() {
        return this.permissions;
    }

    @Override
    public boolean hasPerm(String string) {
        return this.permissions.contains(string);
    }

    @Override
    public void sortMods() {
        this.getActiveModProfile().sortMods();
    }

    @Override
    public String getBadlionUsername() {
        return Launch.BADLION_USERNAME;
    }

    @Override
    public UUID getBadlionUUID() {
        return Launch.BADLION_UUID;
    }

    @Override
    public String getBadlionPath() {
        return Launch.BADLION_PATH;
    }

    @Override
    public boolean isOneShotStat(C02555_Xm c02555_Xm) {
        return StatList.getOneShotStat(c02555_Xm.ajp()) != null;
    }

    @Override
    public ArrayList oneShotStatFormattedStringList(C02555_Xm c02555_Xm) {
        StatBase statBase = StatList.getOneShotStat(c02555_Xm.ajp());
        C03572_aQv c03572_aQv = new C03572_aQv(statBase.getStatName());
        C02555_Xm c02555_Xm2 = C05125_db.jd.e("stats.tooltip.type." + (statBase.isAchievement() ? "achievement" : "statistic"), new Object[0]);
        c02555_Xm2.ajx().es(true);
        String string = statBase instanceof Achievement ? ((Achievement)statBase).getDescription() : null;
        ArrayList arrayList = Lists.newArrayList((Object[])new String[]{((C02555_Xm)c03572_aQv).ajr(), c02555_Xm2.ajr()});
        if (string != null) {
            arrayList.addAll(C05125_db.minecraft.UP().l(string, 150));
        }
        return arrayList;
    }

    @Override
    public String minecraftVersionString() {
        return "1.8";
    }

    @Override
    public void openRealmsMenu() {
    }

    public static void bossBarRender(GuiIngame guiIngame) {
        if (C03630_aaQ.apO()) {
            if (BossStatus.bossName != null && BossStatus.statusBarTime > 0) {
                --BossStatus.statusBarTime;
            }
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            Minecraft.getMinecraft().getTextureManager().bindTexture(GuiIngame.icons);
            return;
        }
        if (BossStatus.bossName != null && BossStatus.statusBarTime > 0) {
            --BossStatus.statusBarTime;
            ScaledResolution scaledResolution = new ScaledResolution(Minecraft.getMinecraft());
            int n = scaledResolution.getScaledWidth();
            int n2 = 182;
            int n3 = n / 2 - n2 / 2;
            int n4 = (int)(BossStatus.healthScale * (float)(n2 + 1));
            int n5 = 12;
            if (Wrapper.getInstance().getActiveModProfile().getBossBar().apL()) {
                guiIngame.drawTexturedModalRect(n3, n5, 0, 74, n2, 5);
                guiIngame.drawTexturedModalRect(n3, n5, 0, 74, n2, 5);
                if (n4 > 0) {
                    guiIngame.drawTexturedModalRect(n3, n5, 0, 79, n4, 5);
                }
            }
            String string = BossStatus.bossName;
            if (Wrapper.getInstance().getActiveModProfile().getSkyblockAddons().aDc().isEnabled() && C04617_asx.getCurrentLocation() != null && (C04617_asx.getCurrentLocation().isDwarvenMines() || C04617_asx.getCurrentLocation() == C04617_asx.GLACITE_MINESHAFT)) {
                Wrapper.getInstance().getActiveModProfile().getSkyblockAddons().aDc().jI(string);
            }
            if (Wrapper.getInstance().getActiveModProfile().getBossBar().apM()) {
                if (C05125_db.jn.Mm()) {
                    C05125_db.jn.a(BossStatus.stringRenderId, string, n / 2 - guiIngame.getFontRenderer().getStringWidth(string) / 2, n5 - 10, 0xFFFFFF, true);
                } else {
                    guiIngame.getFontRenderer().drawStringWithShadow(string, (float)n / 2.0f - (float)guiIngame.getFontRenderer().getStringWidth(string) / 2.0f, n5 - 10, 0xFFFFFF);
                }
            }
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            Minecraft.getMinecraft().getTextureManager().bindTexture(GuiIngame.icons);
        }
    }

    @Override
    public String getCurrentPremiumConnection() {
        return this.currentPremiumConnection;
    }

    @Override
    public void setCurrentPremiumConnection(String string) {
        this.currentPremiumConnection = string;
    }

    @Override
    public String getCurrentIp() {
        return this.currentIp;
    }

    @Override
    public void setCurrentIp(String string) {
        this.currentIp = string;
    }

    @Override
    public String getConnectingHostname() {
        return this.connectingHostname;
    }

    @Override
    public void setConnectingHostname(String string) {
        this.connectingHostname = string;
    }

    @Override
    public boolean isPremium() {
        return this.premium;
    }

    @Override
    public void setPremium(boolean bl) {
        this.premium = bl;
    }

    @Override
    public C05136_dm getGlData() {
        ContextCapabilities contextCapabilities = GLContext.getCapabilities();
        C05136_dm c05136_dm = new C05136_dm();
        c05136_dm.c(C05136_dm.lL, contextCapabilities.OpenGL11);
        c05136_dm.c(C05136_dm.lM, contextCapabilities.OpenGL12);
        c05136_dm.c(C05136_dm.lN, contextCapabilities.OpenGL13);
        c05136_dm.c(C05136_dm.lO, contextCapabilities.OpenGL14);
        c05136_dm.c(C05136_dm.lP, contextCapabilities.OpenGL15);
        c05136_dm.c(C05136_dm.lQ, contextCapabilities.OpenGL20);
        c05136_dm.c(C05136_dm.lR, contextCapabilities.OpenGL21);
        c05136_dm.c(C05136_dm.lS, contextCapabilities.OpenGL30);
        c05136_dm.c(C05136_dm.lT, contextCapabilities.OpenGL31);
        c05136_dm.c(C05136_dm.lU, contextCapabilities.OpenGL32);
        c05136_dm.c(C05136_dm.lV, contextCapabilities.OpenGL33);
        c05136_dm.c(C05136_dm.lW, contextCapabilities.OpenGL40);
        c05136_dm.c(C05136_dm.lX, contextCapabilities.OpenGL41);
        c05136_dm.c(C05136_dm.lY, contextCapabilities.OpenGL42);
        c05136_dm.c(C05136_dm.lZ, contextCapabilities.OpenGL43);
        c05136_dm.c(C05136_dm.ma, contextCapabilities.OpenGL44);
        c05136_dm.c(C05136_dm.mb, contextCapabilities.OpenGL45);
        c05136_dm.c(C05136_dm.me, contextCapabilities.GL_ARB_vertex_shader);
        c05136_dm.c(C05136_dm.mf, contextCapabilities.GL_ARB_fragment_shader);
        c05136_dm.c(C05136_dm.mg, contextCapabilities.GL_ARB_shader_objects);
        c05136_dm.c(C05136_dm.mh, contextCapabilities.GL_ARB_framebuffer_object);
        c05136_dm.c(C05136_dm.mi, contextCapabilities.GL_EXT_framebuffer_object);
        try {
            Processor processor = new SystemInfo().getHardware().getProcessors()[0];
            c05136_dm.cpu = processor.getName();
            c05136_dm.cpuVendor = processor.getVendor();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        c05136_dm.glRenderer = GL11.glGetString((int)7937);
        c05136_dm.glVer = GL11.glGetString((int)7938);
        c05136_dm.glVendor = GL11.glGetString((int)7936);
        return c05136_dm;
    }

    @Override
    public void closeLoginPopup(boolean bl) {
        if (bl) {
            GuiScreen guiScreen = Minecraft.getMinecraft().currentScreen;
            if (guiScreen instanceof GuiConnecting) {
                ((GuiConnecting)guiScreen).networkManager.closeChannel(new ChatComponentText("~~MAGIC~~RETRY~~"));
            }
        } else {
            C05125_db.getInstance().fI().l(C05743_pJ.class);
        }
    }

    @Override
    public void suggestCommand(String string) {
        if (!(Minecraft.getMinecraft().currentScreen instanceof GuiChat)) {
            Minecraft.getMinecraft().displayGuiScreen(new GuiChat());
        }
        ((GuiChat)Minecraft.getMinecraft().currentScreen).inputField.setText(string);
    }

    @Override
    public String getVersionName() {
        return version;
    }

    @Override
    public C03257_aKy getHypixelApiLoader() {
        if (this.hypixelModAPILoader == null) {
            this.hypixelModAPILoader = new C05058_cN();
        }
        return this.hypixelModAPILoader;
    }

    public static void loadBootstrap() {
        C05125_db.jp.a((Runnable)new C06318_b(), "bootstrap");
        C05125_db.jp.l(new C06319_c());
        boolean bl = false;
        if (bl) {
            Thread thread = new Thread((Runnable)C05125_db.jQ, "Badlion Allocation Rate");
            thread.setDaemon(true);
            thread.start();
        }
    }

    @C02746_aBQ
    public static Wrapper getInstance() {
        return instance;
    }

    @C02746_aBQ
    public String getPlayerUUID() {
        if (C05125_db.minecraft.lT() == null || C05125_db.minecraft.lT().adv() == null) {
            return "Error";
        }
        return C05125_db.minecraft.lT().adv();
    }

    @C02746_aBQ
    public void killMinecraft() {
        System.exit(0);
    }

    @Override
    public native String getAvailableProfiles(String var1);

    @Override
    public native String refreshProfile(String var1, String var2);

    @Override
    public native String loginProfile(String var1, String var2, String var3);

    @Override
    public native String saveProfile(String var1, String var2, String var3, String var4, String var5);

    @Override
    public native String deleteProfile(String var1, String var2);

    @Override
    public native String disableCosmetic(String var1);

    @Override
    public native String enableCosmetic(String var1);

    @Override
    public native String disableCosmeticBulk(String var1);

    @Override
    public native String enableCosmeticsBulk(String var1);

    @Override
    public native String getAvailableCosmetics(String var1);

    @Override
    public native String checkCosmeticsBulk(String var1);

    @Override
    public native String getStoreItems();

    @Override
    public native String updateCosmetic(String var1);

    @Override
    public native boolean Unlock(String var1);

    @Override
    public native void verifyLogin(String var1);

    @Override
    public native String chatChangeColor(String var1);

    @Override
    public native String chatGetPendingMessages();

    @Override
    public native String chatSendMessage(String var1);

    @Override
    public native String chatModifyMessage(String var1);

    @Override
    public native String chatFetchMessage(String var1);

    @Override
    public native String chatSelectChannels(String var1);

    @Override
    public native String chatMuteUser(String var1);

    @Override
    public native String friendsGetPendingUpdates();

    @Override
    public native String friendsList(String var1);

    @Override
    public native String friendsCheck(String var1);

    @Override
    public native String friendsSettingsUpdate(String var1);

    @Override
    public native String friendsStateChange(String var1);

    @Override
    public native String getBACServers();

    @Override
    public native String getWebPermissions();

    @Override
    public native String getMenu();

    @Override
    public native void sendClientToServerComparisonHash(String var1, int var2);

    @Override
    public native void sendServerToClientComparisonHash(String var1, int var2);

    @Override
    public native int doesServerHaveBACEnabled(String var1, int var2);

    @Override
    public native String isServerBACEnabled(String var1, int var2);

    @Override
    public native String sendInitialHeartbeat(String var1, int var2, String var3);

    @Override
    public native boolean submitHash(String var1, String var2);

    @Override
    public native String uploadImage(String var1);

    @Override
    public native void updateConnectionStatus(String var1);

    @Override
    public native void sendClientAnalytics(String var1);

    @Override
    public native String getLevelHeadBulk(String var1);

    @Override
    public native String getHypixelData(String var1);

    @Override
    public native String getPendingSpotifyUpdate();

    @Override
    public native String spotifyRequest(String var1);

    @Override
    public native String playCosmetic(String var1);

    @Override
    public native String sendPlayerUpdate(String var1);

    @Override
    public native String getPendingPlayerUpdate();

    @Override
    public native int initMumble();

    @Override
    public native int updateMumbleContext(String var1, String var2);

    @Override
    public native int updateMumblePosition(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11, float var12, float var13, float var14, float var15, float var16, float var17, float var18);

    public native void Init();

    @Override
    public native String createOrUpdateModProfile(String var1);

    @Override
    public native String getModProfiles(String var1);

    @Override
    public native String trackModProfileDownload(String var1);

    @Override
    public native String browseModProfiles(String var1);

    @Override
    public native String openFileSelector(int var1);

    @Override
    public native String contactOnlineResourcePacks(String var1);

    @Override
    public native String getSkins(String var1);

    @Override
    public native String setCursor(String var1);

    @Override
    public native void crashData(String var1);

    @Override
    public native String copyImage(String var1);

    @Override
    public native String loginMicrosoftProfile();

    @Override
    public native void cancelLoginMicrosoftProfile();

    @Override
    public native ByteBuffer[] loadResource(ByteBuffer var1, AVIFInfo var2);

    @Override
    public native void deleteResource(ByteBuffer var1);

    @Override
    public native String searchDataPacks(String var1);

    @Override
    public native String incrementPackStat(String var1);

    @Override
    public native String sendStreamsMessage(String var1);

    @Override
    public native String getStreamsMessage();

    static {
        version = "v4.4.4-f8775e4-PRODUCTION4";
        jsonVersion = 15;
    }
}

