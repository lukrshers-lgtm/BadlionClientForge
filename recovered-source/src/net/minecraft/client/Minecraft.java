/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Multimap
 *  com.google.common.collect.Queues
 *  com.google.common.collect.Sets
 *  com.google.common.util.concurrent.Futures
 *  com.google.common.util.concurrent.ListenableFuture
 *  com.google.common.util.concurrent.ListenableFutureTask
 *  com.mojang.authlib.GameProfile
 *  com.mojang.authlib.minecraft.MinecraftSessionService
 *  com.mojang.authlib.properties.PropertyMap
 *  com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService
 *  org.apache.commons.io.IOUtils
 *  org.apache.commons.lang3.SystemUtils
 *  org.apache.commons.lang3.Validate
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.LWJGLException
 *  org.lwjgl.Sys
 *  org.lwjgl.input.Keyboard
 *  org.lwjgl.input.Mouse
 *  org.lwjgl.opengl.ContextCapabilities
 *  org.lwjgl.opengl.Display
 *  org.lwjgl.opengl.DisplayMode
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GLContext
 *  org.lwjgl.opengl.OpenGLException
 *  org.lwjgl.opengl.PixelFormat
 *  org.lwjgl.util.glu.GLU
 */
package net.minecraft.client;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Multimap;
import com.google.common.collect.Queues;
import com.google.common.collect.Sets;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListenableFutureTask;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.minecraft.MinecraftSessionService;
import com.mojang.authlib.properties.PropertyMap;
import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.lang.management.ManagementFactory;
import java.lang.reflect.Constructor;
import java.net.JarURLConnection;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.URL;
import java.net.URLConnection;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.jar.JarFile;
import javax.imageio.ImageIO;
import net.badlion.a.BetterFramesConfig;
import net.badlion.a.C01615_G;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02145_Q;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02764_aBi;
import net.badlion.a.C02861_aDZ;
import net.badlion.a.C03244_aKl;
import net.badlion.a.C03418_aO;
import net.badlion.a.C03441_aOW;
import net.badlion.a.C03443_aOY;
import net.badlion.a.C03457_aOm;
import net.badlion.a.C03492_aPU;
import net.badlion.a.C03520_aPw;
import net.badlion.a.C03772_ad;
import net.badlion.a.C03897_afS;
import net.badlion.a.C03959_agb;
import net.badlion.a.C04006_ahV;
import net.badlion.a.C04009_ahY;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04577_asJ;
import net.badlion.a.C04826_awu;
import net.badlion.a.C04997_bF;
import net.badlion.a.C05062_cR;
import net.badlion.a.C05063_cS;
import net.badlion.a.C05066_cV;
import net.badlion.a.C05067_cW;
import net.badlion.a.C05089_cs;
import net.badlion.a.C05125_db;
import net.badlion.a.C05143_dt;
import net.badlion.a.C05164_eN;
import net.badlion.a.C05169_eS;
import net.badlion.a.C05215_fL;
import net.badlion.a.C05216_fM;
import net.badlion.a.C05252_fw;
import net.badlion.a.C05321_hL;
import net.badlion.a.C05328_hS;
import net.badlion.a.C05348_hm;
import net.badlion.a.C05401_im;
import net.badlion.a.C05611_mk;
import net.badlion.a.C05612_ml;
import net.badlion.a.C05651_nX;
import net.badlion.a.C05678_ny;
import net.badlion.a.C05940_sv;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06227_yQ;
import net.badlion.a.EntityVisibilityHooks;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.hooks.C06397_e;
import net.badlion.clientcommon.hooks.C06398_f;
import net.badlion.clientcommon.hooks.C06405_m;
import net.badlion.clientcommon.hooks.C06406_n;
import net.badlion.clientcommon.main.Launch;
import net.badlion.clientcommon.util.C06890_E;
import net.badlion.clientcommon.util.C06979_bL;
import net.minecraft.block.Block;
import net.minecraft.block.BlockRedstoneTorch;
import net.minecraft.block.material.Material;
import net.minecraft.client.ClientBrandRetriever;
import net.minecraft.client.LoadingScreenRenderer;
import net.minecraft.client.audio.MusicTicker;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.GuiControls;
import net.minecraft.client.gui.GuiDisconnected;
import net.minecraft.client.gui.GuiGameOver;
import net.minecraft.client.gui.GuiIngame;
import net.minecraft.client.gui.GuiMainMenu;
import net.minecraft.client.gui.GuiMemoryErrorScreen;
import net.minecraft.client.gui.GuiOptions;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiSleepMP;
import net.minecraft.client.gui.GuiVideoSettings;
import net.minecraft.client.gui.GuiYesNo;
import net.minecraft.client.gui.GuiYesNoCallback;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.gui.achievement.GuiAchievement;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.gui.stream.GuiStreamUnavailable;
import net.minecraft.client.main.GameConfiguration;
import net.minecraft.client.multiplayer.GuiConnecting;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.network.NetHandlerLoginClient;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.particle.EffectRenderer;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.ItemRenderer;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.DefaultResourcePack;
import net.minecraft.client.resources.FoliageColorReloadListener;
import net.minecraft.client.resources.GrassColorReloadListener;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.resources.IReloadableResourceManager;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.resources.LanguageManager;
import net.minecraft.client.resources.ResourceIndex;
import net.minecraft.client.resources.ResourcePackRepository;
import net.minecraft.client.resources.SimpleReloadableResourceManager;
import net.minecraft.client.resources.SkinManager;
import net.minecraft.client.resources.data.AnimationMetadataSection;
import net.minecraft.client.resources.data.AnimationMetadataSectionSerializer;
import net.minecraft.client.resources.data.FontMetadataSection;
import net.minecraft.client.resources.data.FontMetadataSectionSerializer;
import net.minecraft.client.resources.data.IMetadataSerializer;
import net.minecraft.client.resources.data.LanguageMetadataSection;
import net.minecraft.client.resources.data.LanguageMetadataSectionSerializer;
import net.minecraft.client.resources.data.PackMetadataSection;
import net.minecraft.client.resources.data.PackMetadataSectionSerializer;
import net.minecraft.client.resources.data.TextureMetadataSection;
import net.minecraft.client.resources.data.TextureMetadataSectionSerializer;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.client.stream.IStream;
import net.minecraft.client.stream.NullStream;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLeashKnot;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.boss.BossStatus;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.item.EntityPainting;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.Bootstrap;
import net.minecraft.init.Items;
import net.minecraft.item.EnumAction;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.network.EnumConnectionState;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.handshake.client.C00Handshake;
import net.minecraft.network.login.client.C00PacketLoginStart;
import net.minecraft.network.play.client.C16PacketClientStatus;
import net.minecraft.potion.Potion;
import net.minecraft.profiler.IPlayerUsage;
import net.minecraft.profiler.PlayerUsageSnooper;
import net.minecraft.profiler.Profiler;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.integrated.IntegratedServer;
import net.minecraft.stats.AchievementList;
import net.minecraft.stats.IStatStringFormat;
import net.minecraft.stats.StatFileWriter;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.FrameTimer;
import net.minecraft.util.IThreadListener;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MinecraftError;
import net.minecraft.util.MouseHelper;
import net.minecraft.util.MovementInputFromOptions;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.ReportedException;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Session;
import net.minecraft.util.Timer;
import net.minecraft.util.Util;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.WorldProviderEnd;
import net.minecraft.world.WorldProviderHell;
import net.minecraft.world.WorldSettings;
import net.minecraft.world.chunk.storage.AnvilSaveConverter;
import net.minecraft.world.storage.ISaveFormat;
import net.minecraft.world.storage.ISaveHandler;
import net.minecraft.world.storage.WorldInfo;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.SystemUtils;
import org.apache.commons.lang3.Validate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.LWJGLException;
import org.lwjgl.Sys;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.ContextCapabilities;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.DisplayMode;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GLContext;
import org.lwjgl.opengl.OpenGLException;
import org.lwjgl.opengl.PixelFormat;
import org.lwjgl.util.glu.GLU;

public class Minecraft
implements IThreadListener,
IPlayerUsage {
    private static final Logger logger = LogManager.getLogger();
    private static final ResourceLocation locationMojangPng = new ResourceLocation("textures/gui/title/mojang.png");
    public static final boolean isRunningOnMac = Util.getOSType() == Util.EnumOS.OSX;
    public static byte[] memoryReserve = new byte[0xA00000];
    private static final List<DisplayMode> macDisplayModes = Lists.newArrayList((Object[])new DisplayMode[]{new DisplayMode(2560, 1600), new DisplayMode(2880, 1800)});
    private final File fileResourcepacks;
    private final PropertyMap twitchDetails;
    private final PropertyMap profileProperties;
    private ServerData currentServerData;
    private TextureManager renderEngine;
    private static Minecraft theMinecraft;
    public PlayerControllerMP playerController;
    private boolean fullscreen;
    private boolean enableGLErrorChecking = true;
    private long lastGlError = System.currentTimeMillis();
    private boolean hasCrashed;
    private CrashReport crashReporter;
    public int displayWidth;
    public int displayHeight;
    private boolean connectedToRealms = false;
    private Timer timer = new Timer(20.0f);
    private Timer normalSpeedTimer = new Timer(20.0f);
    private PlayerUsageSnooper usageSnooper = new PlayerUsageSnooper("client", this, MinecraftServer.getCurrentTimeMillis());
    public WorldClient theWorld;
    public RenderGlobal renderGlobal;
    private RenderManager renderManager;
    private RenderItem renderItem;
    private ItemRenderer itemRenderer;
    public EntityPlayerSP thePlayer;
    private Entity renderViewEntity;
    public Entity pointedEntity;
    public EffectRenderer effectRenderer;
    private Session session;
    public boolean isGamePaused;
    public FontRenderer fontRendererObj;
    public FontRenderer standardGalacticFontRenderer;
    public GuiScreen currentScreen;
    public LoadingScreenRenderer loadingScreen;
    public EntityRenderer entityRenderer;
    private int leftClickCounter;
    private int tempDisplayWidth;
    private int tempDisplayHeight;
    private IntegratedServer theIntegratedServer;
    public GuiAchievement guiAchievement;
    public GuiIngame ingameGUI;
    public boolean skipRenderWorld;
    public MovingObjectPosition objectMouseOver;
    public GameSettings gameSettings;
    public MouseHelper mouseHelper;
    public final File mcDataDir;
    public final File fileAssets;
    private final String launchedVersion;
    private final Proxy proxy;
    private ISaveFormat saveLoader;
    private static int debugFPS;
    private int rightClickDelayTimer;
    private String serverName;
    private int serverPort;
    public boolean inGameHasFocus;
    long systemTime = Minecraft.getSystemTime();
    private int joinPlayerCounter;
    public final FrameTimer frameTimer = new FrameTimer();
    long startNanoTime = System.nanoTime();
    private final boolean jvm64bit;
    private final boolean isDemo;
    private NetworkManager myNetworkManager;
    private boolean integratedServerIsRunning;
    public final Profiler mcProfiler = new Profiler();
    private long debugCrashKeyPressTime = -1L;
    private IReloadableResourceManager mcResourceManager;
    private final IMetadataSerializer metadataSerializer_ = new IMetadataSerializer();
    private final List<IResourcePack> defaultResourcePacks = Lists.newArrayList();
    private final DefaultResourcePack mcDefaultResourcePack;
    private ResourcePackRepository mcResourcePackRepository;
    private LanguageManager mcLanguageManager;
    private IStream stream;
    private Framebuffer framebufferMc;
    private TextureMap textureMapBlocks;
    private SoundHandler mcSoundHandler;
    private MusicTicker mcMusicTicker;
    private ResourceLocation mojangLogo;
    private final MinecraftSessionService sessionService;
    private SkinManager skinManager;
    private final Queue<FutureTask<?>> scheduledTasks = Queues.newArrayDeque();
    private long field_175615_aJ = 0L;
    private final Thread mcThread = Thread.currentThread();
    public ModelManager modelManager;
    private BlockRendererDispatcher blockRenderDispatcher;
    public volatile boolean running = true;
    public String debug = "";
    public boolean field_175613_B = false;
    public boolean field_175614_C = false;
    public boolean field_175611_D = false;
    public boolean renderChunksMany = true;
    long debugUpdateTime = Minecraft.getSystemTime();
    int fpsCounter;
    long prevFrameTime = -1L;
    private String debugProfilerName = "root";
    public int windowWidth;
    public int windowHeight;
    public boolean customFrameBufferSize = false;
    public AtomicBoolean finishedStarting = new AtomicBoolean(false);
    private final C03443_aOY loadingScreenManager = new C03443_aOY();
    private boolean simSwinging;
    private boolean legacyUsing;
    private boolean forceRemoveReset;
    public static int SERVER_VIEW_DISTANCE;
    public boolean gameLoadFinished = false;

    public DefaultResourcePack getMcDefaultResourcePack() {
        return this.mcDefaultResourcePack;
    }

    public Minecraft(GameConfiguration gameConfiguration) {
        C02764_aBi.lt("start");
        theMinecraft = this;
        this.mcDataDir = gameConfiguration.folderInfo.mcDataDir;
        this.fileAssets = gameConfiguration.folderInfo.assetsDir;
        this.fileResourcepacks = gameConfiguration.folderInfo.resourcePacksDir;
        this.launchedVersion = gameConfiguration.gameInfo.version;
        this.twitchDetails = gameConfiguration.userInfo.userProperties;
        this.profileProperties = gameConfiguration.userInfo.profileProperties;
        JarFile jarFile = null;
        URL uRL = this.getClass().getClassLoader().getResource("pack.png");
        if (uRL != null) {
            try {
                URLConnection uRLConnection = uRL.openConnection();
                if (uRLConnection instanceof JarURLConnection) {
                    jarFile = ((JarURLConnection)uRLConnection).getJarFile();
                }
            }
            catch (IOException iOException) {
                // empty catch block
            }
        }
        this.mcDefaultResourcePack = new DefaultResourcePack(new ResourceIndex(gameConfiguration.folderInfo.assetsDir, gameConfiguration.folderInfo.assetIndex).getResourceMap(), jarFile);
        this.proxy = gameConfiguration.userInfo.proxy == null ? Proxy.NO_PROXY : gameConfiguration.userInfo.proxy;
        this.sessionService = new YggdrasilAuthenticationService(gameConfiguration.userInfo.proxy, UUID.randomUUID().toString()).createMinecraftSessionService();
        this.session = gameConfiguration.userInfo.session;
        C02764_aBi.lt("pre-optifine");
        Launch.recordOptifineVersion();
        logger.info("Setting user: " + this.session.getUsername());
        logger.info("---------[ Badlion Client Loading Start ]---------");
        logger.info("MC Version: 1.8");
        logger.info("BLC Version: " + Wrapper.getVersion());
        logger.info("OF: " + Launch.OPTIFINE_LOADED);
        logger.info("OF VER: " + Launch.OPTIFINE_VERSION);
        logger.info("Width: " + gameConfiguration.displayInfo.width);
        logger.info("Height: " + gameConfiguration.displayInfo.height);
        logger.info("FullScreen: " + gameConfiguration.displayInfo.fullscreen);
        logger.info("-------------------------------------------------");
        C05125_db.u("WRAPPER_PRE_INIT");
        C02764_aBi.lt("blc-debug");
        C05125_db.jd = new C03441_aOW();
        logger.info("PRE WRAPPER INIT");
        new Wrapper(new C03457_aOm(this));
        Wrapper.getInstance().loadModProfile();
        C02764_aBi.lt("blc-wrapper");
        C05125_db.u("WRAPPER_POST_INIT");
        this.isDemo = gameConfiguration.gameInfo.isDemo;
        this.displayWidth = gameConfiguration.displayInfo.width > 0 ? gameConfiguration.displayInfo.width : 1;
        this.displayHeight = gameConfiguration.displayInfo.height > 0 ? gameConfiguration.displayInfo.height : 1;
        this.tempDisplayWidth = gameConfiguration.displayInfo.width;
        this.tempDisplayHeight = gameConfiguration.displayInfo.height;
        this.fullscreen = gameConfiguration.displayInfo.fullscreen;
        this.jvm64bit = Minecraft.isJvm64bit();
        this.theIntegratedServer = new IntegratedServer(this);
        if (gameConfiguration.serverInfo.serverName != null) {
            this.serverName = gameConfiguration.serverInfo.serverName;
            this.serverPort = gameConfiguration.serverInfo.serverPort;
        }
        ImageIO.setUseCache(false);
    }

    public void run() {
        block15: {
            this.running = true;
            C05125_db.u("PRE_START");
            try {
                this.startGame();
            }
            catch (Throwable throwable) {
                CrashReport crashReport = CrashReport.makeCrashReport(throwable, "Initializing game");
                crashReport.makeCategory("Initialization");
                this.displayCrashReport(this.addGraphicsAndWorldToCrashReport(crashReport));
                return;
            }
            C05125_db.u("POST_START");
            C05125_db.getInstance().fx();
            try {
                while (this.running) {
                    if (!this.hasCrashed || this.crashReporter == null) {
                        try {
                            C05143_dt.gm();
                            this.runGameLoop();
                            C05143_dt.gn();
                        }
                        catch (OutOfMemoryError outOfMemoryError) {
                            this.freeMemory();
                            this.displayGuiScreen(new GuiMemoryErrorScreen());
                            System.gc();
                        }
                        this.finishedStarting.set(true);
                        continue;
                    }
                    this.displayCrashReport(this.crashReporter);
                }
            }
            catch (MinecraftError minecraftError) {
                break block15;
            }
            catch (ReportedException reportedException) {
                this.addGraphicsAndWorldToCrashReport(reportedException.getCrashReport());
                this.freeMemory();
                logger.fatal("Reported exception thrown!", (Throwable)reportedException);
                this.displayCrashReport(reportedException.getCrashReport());
                break block15;
            }
            catch (Throwable throwable) {
                CrashReport crashReport = this.addGraphicsAndWorldToCrashReport(new CrashReport("Unexpected error", throwable));
                this.freeMemory();
                logger.fatal("Unreported exception thrown!", throwable);
                this.displayCrashReport(crashReport);
                break block15;
            }
            finally {
                this.shutdownMinecraftApplet();
            }
            return;
        }
    }

    private void startGame() {
        PrintStream printStream;
        C05063_cS c05063_cS;
        block16: {
            C02764_aBi.lt("start-game");
            C05125_db.vanillaSettings.e(new File(this.mcDataDir, "options.txt"));
            C02764_aBi.lt("vanilla-settings");
            C05125_db.jp.cU("bootstrap");
            this.gameSettings = new GameSettings(this, this.mcDataDir);
            this.gameSettings.updateOF();
            C02764_aBi.lt("game-settings");
            C05066_cV.a(this.gameSettings);
            this.defaultResourcePacks.add(this.mcDefaultResourcePack);
            this.defaultResourcePacks.add(new C05067_cW());
            if (this.gameSettings.overrideHeight > 0 && this.gameSettings.overrideWidth > 0) {
                this.displayWidth = this.gameSettings.overrideWidth;
                this.displayHeight = this.gameSettings.overrideHeight;
            }
            C02764_aBi.lt("resource-packs");
            Display.setTitle((String)("Badlion Minecraft Client " + Wrapper.getVersion() + " (1.8.9)"));
            logger.info("LWJGL Version: " + Sys.getVersion());
            this.setWindowIcon();
            C02764_aBi.lt("window-icon");
            this.setInitialDisplayMode();
            C02764_aBi.lt("initial-display-mode");
            this.createDisplay();
            C02764_aBi.lt("create-display");
            OpenGlHelper.initializeTextures();
            C02764_aBi.lt("texture-init");
            this.framebufferMc = new Framebuffer(this.displayWidth, this.displayHeight, true);
            this.framebufferMc.setFramebufferColor(0.0f, 0.0f, 0.0f, 0.0f);
            this.registerMetadataSerializers();
            C02764_aBi.lt("framebuffer");
            this.mcResourcePackRepository = new ResourcePackRepository(this.fileResourcepacks, new File(this.mcDataDir, "server-resource-packs"), this.mcDefaultResourcePack, this.metadataSerializer_, this.gameSettings);
            this.mcResourceManager = new SimpleReloadableResourceManager(this.metadataSerializer_);
            this.mcLanguageManager = new LanguageManager(this.metadataSerializer_, this.gameSettings.language);
            C02764_aBi.lt("managers");
            this.mcResourceManager.registerReloadListener(this.mcLanguageManager);
            this.refreshResources();
            C02764_aBi.lt("resource-reload");
            this.renderEngine = new TextureManager(this.mcResourceManager);
            this.mcResourceManager.registerReloadListener(this.renderEngine);
            C02764_aBi.lt("texture-manager");
            this.drawSplashScreen(this.renderEngine);
            C02764_aBi.lt("splash-screen");
            this.initStream();
            C02764_aBi.lt("stream-stub");
            this.skinManager = new SkinManager(this.renderEngine, new File(this.fileAssets, "skins"), this.sessionService);
            C02764_aBi.lt("skin-manager");
            this.saveLoader = new AnvilSaveConverter(new File(this.mcDataDir, "saves"));
            this.mcSoundHandler = new SoundHandler(this.mcResourceManager, this.gameSettings);
            this.mcResourceManager.registerReloadListener(this.mcSoundHandler);
            this.mcMusicTicker = new MusicTicker(this);
            this.fontRendererObj = new FontRenderer(this.gameSettings, new ResourceLocation("textures/font/ascii.png"), this.renderEngine, false);
            if (this.gameSettings.language != null) {
                this.fontRendererObj.setUnicodeFlag(this.isUnicode());
                this.fontRendererObj.setBidiFlag(this.mcLanguageManager.isCurrentLanguageBidirectional());
            }
            C02764_aBi.lt("font-manager");
            Wrapper.getInstance().init();
            C02764_aBi.lt("wrapper-init");
            C05125_db.getInstance().fo().f(new C03520_aPw(this.session));
            c05063_cS = null;
            printStream = System.err;
            try {
                c05063_cS = new C05063_cS();
                System.setErr(new PrintStream(c05063_cS, true));
            }
            catch (Exception exception) {
                exception.printStackTrace();
                C05125_db.jZ = C05125_db.jZ + "DEBUG field override failed! (exception: " + exception.getMessage() + ", err: " + System.err.getClass() + ")\n";
                if (c05063_cS == null) break block16;
                c05063_cS.close();
            }
        }
        int n = Display.getDisplayMode().getFrequency();
        C05125_db.jZ = C05125_db.jZ + String.format("(PRE) Display dimensions: %sx%s (actual: %sx%s), fullscreen: %s (actual: %s, setting: %s, capability: %s, hz: %s), vsync setting: %s, undecorated: %s, borderless toggled: %s, resizable: %s, currentScreen: %s\n", this.displayWidth, this.displayHeight, Display.getWidth(), Display.getHeight(), this.fullscreen, Display.isFullscreen(), this.gameSettings.fullScreen, Display.getDisplayMode().isFullscreenCapable(), n, this.gameSettings.enableVsync, System.getProperty("org.lwjgl.opengl.Window.undecorated"), C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getBorderlessWindow().isTrue(), Display.isResizable(), this.currentScreen == null ? null : this.currentScreen.getClass().getName());
        if (this.gameSettings.fullScreen && !SystemUtils.IS_OS_MAC_OSX && C05125_db.getInstance().getActiveModProfile().getBetterframesConfig().getBorderlessWindow().isTrue()) {
            this.fullscreen = true;
            System.setProperty("org.lwjgl.opengl.Window.undecorated", "true");
            Display.setLocation((int)0, (int)0);
            Display.setResizable((boolean)false);
            this.updateDisplayMode();
            if (this.currentScreen != null) {
                this.resize(this.displayWidth, this.displayHeight);
            } else {
                this.updateFramebufferSize();
                C06397_e.MinecraftHandleDisplayResize(this.displayWidth, this.displayHeight);
            }
            this.mcProfiler.startSection("display_update");
            Display.update();
            this.mcProfiler.endSection();
        } else if (this.gameSettings.fullScreen && !this.fullscreen && !SystemUtils.IS_OS_MAC_OSX) {
            this.toggleFullscreen();
        }
        C02764_aBi.lt("fullscreen");
        try {
            Display.setVSyncEnabled((boolean)this.gameSettings.enableVsync);
        }
        catch (OpenGLException openGLException) {
            this.gameSettings.enableVsync = false;
            this.gameSettings.saveOptions();
        }
        try {
            System.setErr(printStream);
            if (c05063_cS != null) {
                c05063_cS.flush();
                c05063_cS.close();
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        try {
            Keyboard.next();
        }
        catch (IllegalStateException illegalStateException) {
            Minecraft.findBestDisplayMode();
        }
        this.standardGalacticFontRenderer = new FontRenderer(this.gameSettings, new ResourceLocation("textures/font/ascii_sga.png"), this.renderEngine, false);
        this.mcResourceManager.registerReloadListener(this.fontRendererObj);
        this.mcResourceManager.registerReloadListener(this.standardGalacticFontRenderer);
        this.mcResourceManager.registerReloadListener(new GrassColorReloadListener());
        this.mcResourceManager.registerReloadListener(new FoliageColorReloadListener());
        AchievementList.openInventory.setStatStringFormatter(new IStatStringFormat(){

            @Override
            public String formatString(String string) {
                try {
                    return String.format(string, GameSettings.getKeyDisplayString(Minecraft.this.gameSettings.keyBindInventory.getKeyCode()));
                }
                catch (Exception exception) {
                    return "Error: " + exception.getLocalizedMessage();
                }
            }
        });
        C02764_aBi.lt("font");
        this.mouseHelper = new MouseHelper();
        this.checkGLError("Pre startup");
        GlStateManager.enableTexture2D();
        GlStateManager.shadeModel(7425);
        GlStateManager.clearDepth(1.0);
        GlStateManager.enableDepth();
        GlStateManager.depthFunc(515);
        GlStateManager.enableAlpha();
        GlStateManager.alphaFunc(516, 0.1f);
        GlStateManager.cullFace(1029);
        GlStateManager.matrixMode(5889);
        GlStateManager.loadIdentity();
        GlStateManager.matrixMode(5888);
        this.checkGLError("Startup");
        C02764_aBi.lt("gl-setup");
        this.textureMapBlocks = new TextureMap("textures");
        C02764_aBi.lt("texture-map");
        this.modelManager = new ModelManager(this.textureMapBlocks);
        C03772_ad.a(this.modelManager);
        C02764_aBi.lt("model-manager");
        this.textureMapBlocks.setMipmapLevels(this.gameSettings.mipmapLevels);
        this.renderEngine.loadTickableTexture(TextureMap.locationBlocksTexture, this.textureMapBlocks);
        this.renderEngine.bindTexture(TextureMap.locationBlocksTexture);
        C02764_aBi.lt("startup-texture");
        this.textureMapBlocks.setBlurMipmapDirect(false, this.gameSettings.mipmapLevels > 0);
        this.mcResourceManager.registerReloadListener(this.modelManager);
        C02764_aBi.lt("vanilla-model-manager");
        this.renderItem = new RenderItem(this.renderEngine, this.modelManager);
        this.renderManager = new RenderManager(this.renderEngine, this.renderItem);
        this.itemRenderer = new ItemRenderer(this);
        this.mcResourceManager.registerReloadListener(this.renderItem);
        this.entityRenderer = new EntityRenderer(this, this.mcResourceManager);
        this.mcResourceManager.registerReloadListener(this.entityRenderer);
        C02764_aBi.lt("entity-renderer");
        this.blockRenderDispatcher = new BlockRendererDispatcher(this.modelManager.getBlockModelShapes(), this.gameSettings);
        this.mcResourceManager.registerReloadListener(this.blockRenderDispatcher);
        C02764_aBi.lt("block-render-dispatcher");
        this.renderGlobal = new RenderGlobal(this);
        this.mcResourceManager.registerReloadListener(this.renderGlobal);
        C02764_aBi.lt("render-global");
        this.mcResourceManager.registerReloadListener(new C02145_Q());
        this.guiAchievement = new GuiAchievement(this);
        GlStateManager.viewport(0, 0, this.displayWidth, this.displayHeight);
        this.effectRenderer = new EffectRenderer(this.theWorld, this.renderEngine);
        this.checkGLError("Post startup");
        this.ingameGUI = new GuiIngame(this);
        this.loadingScreen = new LoadingScreenRenderer(this);
        C05611_mk c05611_mk = new C05062_cR().a(C01883_LC.b("Loading Badlion Client {0}", "4.4"), this.finishedStarting, C05612_ml.GAME_INIT);
        C05125_db.getInstance().fI().a((C06223_yM)c05611_mk, false);
        this.renderGlobal.makeEntityOutlineShader();
        C02764_aBi.lt("finish-start-game");
        C05125_db.jZ = "";
    }

    private static void findBestDisplayMode() {
        ArrayList<DisplayMode> arrayList = new ArrayList<DisplayMode>();
        Minecraft minecraft = Minecraft.getMinecraft();
        try {
            for (DisplayMode displayMode2 : Display.getAvailableDisplayModes()) {
                if (displayMode2.getWidth() != minecraft.displayWidth || displayMode2.getHeight() != minecraft.displayHeight || !displayMode2.isFullscreenCapable()) continue;
                arrayList.add(displayMode2);
            }
            arrayList.sort(Comparator.comparing(displayMode -> displayMode.getFrequency()));
            Collections.reverse(arrayList);
        }
        catch (Exception exception) {
            // empty catch block
        }
        boolean bl = false;
        for (DisplayMode displayMode3 : arrayList) {
            try {
                Display.setDisplayMode((DisplayMode)displayMode3);
                Keyboard.next();
            }
            catch (Throwable throwable) {
                continue;
            }
            minecraft.displayWidth = Math.max(1, displayMode3.getWidth());
            minecraft.displayHeight = Math.max(1, displayMode3.getHeight());
            bl = true;
            break;
        }
        if (!bl) {
            C05125_db.jZ = String.format("Current Mode %s, fullscreen %b, valid modes %s", Display.getDisplayMode(), Minecraft.getMinecraft().fullscreen, Arrays.toString(arrayList.toArray()));
            Keyboard.next();
        }
    }

    public void onResourceLoadFinished() {
        if (!this.gameLoadFinished) {
            this.gameLoadFinished = true;
            if (Launch.quickLaunchWorld != null) {
                WorldInfo worldInfo;
                File file = new File(this.mcDataDir, "saves");
                File file2 = new File(file, Launch.quickLaunchWorld);
                if (file2.exists() && file2.isDirectory() && (worldInfo = this.saveLoader.getWorldInfo(file2.getName())) != null) {
                    this.launchIntegratedServer(file2.getName(), worldInfo.getWorldName(), null);
                    return;
                }
            } else if (Launch.quickLaunchServerIp != null) {
                this.displayGuiScreen(new GuiConnecting(new C03492_aPU(C06227_yQ.Aj()), this, new ServerData("Minecraft Server", Launch.FULL_ADDRESS, false)));
                return;
            }
            logger.info("Loading Main Menu");
            this.displayGuiScreen(new C03492_aPU(C06227_yQ.Aj()));
            logger.info("Main Menu Loaded");
        }
    }

    private void registerMetadataSerializers() {
        this.metadataSerializer_.registerMetadataSectionType(new TextureMetadataSectionSerializer(), TextureMetadataSection.class);
        this.metadataSerializer_.registerMetadataSectionType(new FontMetadataSectionSerializer(), FontMetadataSection.class);
        this.metadataSerializer_.registerMetadataSectionType(new AnimationMetadataSectionSerializer(), AnimationMetadataSection.class);
        this.metadataSerializer_.registerMetadataSectionType(new PackMetadataSectionSerializer(), PackMetadataSection.class);
        this.metadataSerializer_.registerMetadataSectionType(new LanguageMetadataSectionSerializer(), LanguageMetadataSection.class);
    }

    private void initStream() {
        this.stream = new NullStream(new C06979_bL("Twitch streams are no longer supported"));
    }

    private void createDisplay() {
        Display.setResizable((boolean)true);
        try {
            Display.create((PixelFormat)new PixelFormat().withDepthBits(24));
        }
        catch (LWJGLException lWJGLException) {
            logger.error("Couldn't set pixel format", (Throwable)lWJGLException);
            try {
                Thread.sleep(1000L);
            }
            catch (InterruptedException interruptedException) {
                // empty catch block
            }
            if (this.fullscreen && !SystemUtils.IS_OS_MAC_OSX) {
                this.updateDisplayMode();
            }
            Display.create();
        }
    }

    private void setInitialDisplayMode() {
        if (this.fullscreen && !SystemUtils.IS_OS_MAC_OSX) {
            Display.setFullscreen((boolean)true);
            DisplayMode displayMode = Display.getDisplayMode();
            this.displayWidth = Math.max(1, displayMode.getWidth());
            this.displayHeight = Math.max(1, displayMode.getHeight());
        } else {
            Display.setDisplayMode((DisplayMode)new DisplayMode(this.displayWidth, this.displayHeight));
        }
    }

    public Timer getTimer() {
        return this.timer;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void setWindowIcon() {
        Util.EnumOS enumOS = Util.getOSType();
        if (enumOS != Util.EnumOS.OSX) {
            InputStream inputStream;
            InputStream inputStream2;
            block5: {
                inputStream2 = null;
                inputStream = null;
                try {
                    inputStream2 = this.mcDefaultResourcePack.getInputStreamAssets(new ResourceLocation("icons/icon_16x16.png"));
                    inputStream = this.mcDefaultResourcePack.getInputStreamAssets(new ResourceLocation("icons/icon_32x32.png"));
                    if (inputStream2 == null || inputStream == null) break block5;
                    Display.setIcon((ByteBuffer[])new ByteBuffer[]{this.readImageToBuffer(inputStream2), this.readImageToBuffer(inputStream)});
                }
                catch (IOException iOException) {
                    try {
                        logger.error("Couldn't set icon", (Throwable)iOException);
                    }
                    catch (Throwable throwable) {
                        IOUtils.closeQuietly(inputStream2);
                        IOUtils.closeQuietly(inputStream);
                        throw throwable;
                    }
                    IOUtils.closeQuietly((InputStream)inputStream2);
                    IOUtils.closeQuietly(inputStream);
                }
            }
            IOUtils.closeQuietly((InputStream)inputStream2);
            IOUtils.closeQuietly((InputStream)inputStream);
        }
    }

    private static boolean isJvm64bit() {
        String[] stringArray;
        for (String string : stringArray = new String[]{"sun.arch.data.model", "com.ibm.vm.bitmode", "os.arch"}) {
            String string2 = System.getProperty(string);
            if (string2 == null || !string2.contains("64")) continue;
            return true;
        }
        return false;
    }

    public Framebuffer getFramebuffer() {
        return this.framebufferMc;
    }

    public String getVersion() {
        return this.launchedVersion;
    }

    private void startTimerHackThread() {
        Thread thread = new Thread("Timer hack thread"){

            @Override
            public void run() {
                while (Minecraft.this.running) {
                    try {
                        Thread.sleep(Integer.MAX_VALUE);
                    }
                    catch (InterruptedException interruptedException) {}
                }
            }
        };
        thread.setDaemon(true);
        thread.start();
    }

    public void crashed(CrashReport crashReport) {
        this.hasCrashed = true;
        this.crashReporter = crashReport;
    }

    public void displayCrashReport(CrashReport crashReport) {
        File file = new File(Minecraft.getMinecraft().mcDataDir, "logs/blclient/crash-reports");
        File file2 = new File(file, "crash-" + ManagementFactory.getRuntimeMXBean().getName().split("@")[0] + "-client.txt");
        Bootstrap.printToSYSOUT(crashReport.getCompleteReport());
        C05125_db.v(crashReport.getCauseStackTraceOrString());
        if (crashReport.getFile() != null) {
            Bootstrap.printToSYSOUT("#@!@# Game crashed! Crash report saved to: #@!@# " + crashReport.getFile());
            System.exit(-1);
        } else if (crashReport.saveToFile(file2)) {
            Bootstrap.printToSYSOUT("#@!@# Game crashed! Crash report saved to: #@!@# " + file2.getAbsolutePath());
            System.exit(-1);
        } else {
            Bootstrap.printToSYSOUT("#@?@# Game crashed! Crash report could not be saved. #@?@#");
            System.exit(-2);
        }
    }

    public boolean isUnicode() {
        return this.mcLanguageManager.isCurrentLocaleUnicode() || this.gameSettings.forceUnicodeFont;
    }

    public void refreshResources() {
        ArrayList arrayList = Lists.newArrayList(this.defaultResourcePacks);
        Object object = this.mcResourcePackRepository.getRepositoryEntries().iterator();
        while (object.hasNext()) {
            ResourcePackRepository.Entry entry = object.next();
            arrayList.add(entry.getResourcePack());
        }
        if (this.mcResourcePackRepository.getResourcePackInstance() != null) {
            arrayList.add(this.mcResourcePackRepository.getResourcePackInstance());
        }
        try {
            this.mcResourceManager.reloadResources(arrayList);
        }
        catch (RuntimeException runtimeException) {
            logger.info("Caught error stitching, removing all assigned resourcepacks", (Throwable)runtimeException);
            arrayList.clear();
            arrayList.addAll(this.defaultResourcePacks);
            this.mcResourcePackRepository.setRepositories(Collections.emptyList());
            this.mcResourceManager.reloadResources(arrayList);
            this.gameSettings.resourcePacks.clear();
            this.gameSettings.incompatibleResourcePacks.clear();
            this.gameSettings.saveOptions();
        }
        this.mcLanguageManager.parseLanguageMetadata(arrayList);
        if (this.renderGlobal != null) {
            this.renderGlobal.loadRenderers();
        }
        if (C05125_db.getInstance().getActiveModProfile() != null && ((C04826_awu)(object = C05125_db.getInstance().getActiveModProfile().getMotionBlur())).bks()) {
            ((C04826_awu)object).bdR();
        }
        C01615_G.resetCustomItems();
        C06406_n.Lc();
    }

    private ByteBuffer readImageToBuffer(InputStream inputStream) {
        BufferedImage bufferedImage = ImageIO.read(inputStream);
        int[] nArray = bufferedImage.getRGB(0, 0, bufferedImage.getWidth(), bufferedImage.getHeight(), null, 0, bufferedImage.getWidth());
        ByteBuffer byteBuffer = ByteBuffer.allocate(4 * nArray.length);
        for (int n : nArray) {
            byteBuffer.putInt(n << 8 | n >> 24 & 0xFF);
        }
        byteBuffer.flip();
        return byteBuffer;
    }

    private void updateDisplayMode() {
        HashSet hashSet = Sets.newHashSet();
        Collections.addAll(hashSet, Display.getAvailableDisplayModes());
        DisplayMode displayMode = Display.getDesktopDisplayMode();
        if (!hashSet.contains(displayMode) && Util.getOSType() == Util.EnumOS.OSX) {
            block2: for (DisplayMode displayMode2 : macDisplayModes) {
                boolean bl = true;
                for (DisplayMode displayMode3 : hashSet) {
                    if (displayMode3.getBitsPerPixel() != 32 || displayMode3.getWidth() != displayMode2.getWidth() || displayMode3.getHeight() != displayMode2.getHeight()) continue;
                    bl = false;
                    break;
                }
                if (bl) continue;
                for (DisplayMode displayMode3 : hashSet) {
                    if (displayMode3.getBitsPerPixel() != 32 || displayMode3.getWidth() != displayMode2.getWidth() / 2 || displayMode3.getHeight() != displayMode2.getHeight() / 2) continue;
                    displayMode = displayMode3;
                    continue block2;
                }
            }
        }
        if (SystemUtils.IS_OS_WINDOWS) {
            try {
                Constructor constructor = DisplayMode.class.getDeclaredConstructor(Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Boolean.TYPE);
                constructor.setAccessible(true);
                displayMode = (DisplayMode)constructor.newInstance(displayMode.getWidth(), displayMode.getHeight(), displayMode.getBitsPerPixel(), 0, displayMode.isFullscreenCapable());
            }
            catch (Exception exception) {
                logger.warn("Failed to inject into display mode: " + exception.getMessage(), (Throwable)exception);
            }
        }
        Display.setDisplayMode((DisplayMode)displayMode);
        this.displayWidth = Math.max(1, displayMode.getWidth());
        this.displayHeight = Math.max(1, displayMode.getHeight());
    }

    private void drawSplashScreen(TextureManager textureManager) {
        ScaledResolution scaledResolution = new ScaledResolution(this);
        int n = scaledResolution.getScaleFactor();
        Framebuffer framebuffer = new Framebuffer(scaledResolution.getScaledWidth() * n, scaledResolution.getScaledHeight() * n, true);
        framebuffer.bindFramebuffer(false);
        GlStateManager.matrixMode(5889);
        GlStateManager.loadIdentity();
        GlStateManager.ortho(0.0, scaledResolution.getScaledWidth(), scaledResolution.getScaledHeight(), 0.0, 1000.0, 3000.0);
        GlStateManager.matrixMode(5888);
        GlStateManager.loadIdentity();
        GlStateManager.translate(0.0f, 0.0f, -2000.0f);
        GlStateManager.disableLighting();
        GlStateManager.disableFog();
        GlStateManager.disableDepth();
        GlStateManager.disableTexture2D();
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        worldRenderer.begin(7, DefaultVertexFormats.POSITION_COLOR);
        worldRenderer.pos(0.0, this.displayHeight, 0.0).color(15, 15, 15, 255).endVertex();
        worldRenderer.pos(this.displayWidth, this.displayHeight, 0.0).color(15, 15, 15, 255).endVertex();
        worldRenderer.pos(this.displayWidth, 0.0, 0.0).color(15, 15, 15, 255).endVertex();
        worldRenderer.pos(0.0, 0.0, 0.0).color(15, 15, 15, 255).endVertex();
        tessellator.draw();
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.enableTexture2D();
        GlStateManager.enableBlend();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        int n2 = 232;
        int n3 = 64;
        int n4 = (scaledResolution.getScaledWidth() - n2) / 2;
        int n5 = (scaledResolution.getScaledHeight() - n3) / 2;
        ResourceLocation resourceLocation = new ResourceLocation("blc/textures/gui/badlion-client-30-logo.png");
        textureManager.bindTexture(resourceLocation);
        worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
        worldRenderer.pos(n4, n5 + n3, 0.0).tex(0.0, 1.0).color(255, 255, 255, 255).endVertex();
        worldRenderer.pos(n4 + n2, n5 + n3, 0.0).tex(1.0, 1.0).color(255, 255, 255, 255).endVertex();
        worldRenderer.pos(n4 + n2, n5, 0.0).tex(1.0, 0.0).color(255, 255, 255, 255).endVertex();
        worldRenderer.pos(n4, n5, 0.0).tex(0.0, 0.0).color(255, 255, 255, 255).endVertex();
        tessellator.draw();
        GlStateManager.disableBlend();
        GlStateManager.disableLighting();
        GlStateManager.disableFog();
        framebuffer.unbindFramebuffer();
        framebuffer.framebufferRender(scaledResolution.getScaledWidth() * n, scaledResolution.getScaledHeight() * n);
        GlStateManager.enableAlpha();
        GlStateManager.alphaFunc(516, 0.1f);
        this.updateDisplay();
    }

    public void draw(int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9, int n10) {
        float f2 = 0.00390625f;
        float f3 = 0.00390625f;
        WorldRenderer worldRenderer = Tessellator.getInstance().getWorldRenderer();
        worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
        worldRenderer.pos(n, n2 + n6, 0.0).tex((float)n3 * f2, (float)(n4 + n6) * f3).color(n7, n8, n9, n10).endVertex();
        worldRenderer.pos(n + n5, n2 + n6, 0.0).tex((float)(n3 + n5) * f2, (float)(n4 + n6) * f3).color(n7, n8, n9, n10).endVertex();
        worldRenderer.pos(n + n5, n2, 0.0).tex((float)(n3 + n5) * f2, (float)n4 * f3).color(n7, n8, n9, n10).endVertex();
        worldRenderer.pos(n, n2, 0.0).tex((float)n3 * f2, (float)n4 * f3).color(n7, n8, n9, n10).endVertex();
        Tessellator.getInstance().draw();
    }

    public ISaveFormat getSaveLoader() {
        return this.saveLoader;
    }

    public void displayGuiScreen(GuiScreen guiScreen) {
        boolean bl;
        C06227_yQ.bc(false);
        if (guiScreen instanceof GuiMainMenu) {
            this.currentScreen = null;
            if (!this.loadingScreenManager.isFinished()) {
                this.loadingScreenManager.abK();
            }
            C05125_db.getInstance().fI().l(C06227_yQ.Aj());
            return;
        }
        if (this.currentScreen != null && !C05125_db.getInstance().getActiveModProfile().getSkyblockAddons().bgW.aHv()) {
            this.currentScreen.onGuiClosed();
            if (guiScreen != null && this.currentScreen instanceof C03492_aPU) {
                ((C03492_aPU)this.currentScreen).bJz();
            }
        }
        if (Wrapper.getInstance().isPremium() && guiScreen instanceof GuiDisconnected) {
            Wrapper.getInstance().updateConnection(false);
        }
        if (!(guiScreen == null || !C05125_db.getInstance().fC().ayw() || guiScreen instanceof C05089_cs || guiScreen instanceof GuiOptions || guiScreen instanceof C03492_aPU || this.currentScreen instanceof GuiOptions || this.currentScreen instanceof GuiVideoSettings || guiScreen instanceof GuiVideoSettings)) {
            return;
        }
        if (this.loadingScreenManager.b(guiScreen) && !this.loadingScreenManager.isFinished()) {
            this.loadingScreenManager.abK();
        }
        if (guiScreen == null && this.theWorld == null) {
            guiScreen = new C03492_aPU(C06227_yQ.Aj());
        } else if (guiScreen == null && this.thePlayer.getHealth() <= 0.0f) {
            Wrapper.getInstance().getActiveModProfile().passEvent(C05252_fw.rk);
            guiScreen = new GuiGameOver();
        }
        C04083_ait.bhe.n(guiScreen == null, guiScreen instanceof GuiChest);
        if (guiScreen instanceof GuiMainMenu) {
            this.gameSettings.showDebugInfo = false;
            this.ingameGUI.getChatGUI().clearChatMessages();
        }
        boolean bl2 = bl = C05125_db.getInstance().fI().zZ().size() > 1;
        if (guiScreen == null && bl && C05125_db.getInstance().getActiveModProfile().getSkyblockAddons().bgW.aHv()) {
            guiScreen = new C03492_aPU();
        }
        if (guiScreen == null && bl && (C05125_db.getInstance().fI().r(C05678_ny.class) != null || C05125_db.getInstance().fI().r(C05651_nX.class) != null)) {
            guiScreen = new C03492_aPU();
        }
        this.currentScreen = guiScreen;
        if (guiScreen != null) {
            if (guiScreen instanceof C03492_aPU) {
                ((C03492_aPU)guiScreen).bJy();
            }
            this.setIngameNotInFocus();
            while (Mouse.next()) {
            }
            while (Keyboard.next()) {
            }
            KeyBinding.unPressAllKeys();
            ScaledResolution scaledResolution = new ScaledResolution(this);
            int n = scaledResolution.getScaledWidth();
            int n2 = scaledResolution.getScaledHeight();
            guiScreen.setWorldAndResolution(this, n, n2);
            this.skipRenderWorld = false;
        } else {
            if (!C05125_db.getInstance().fC().wr().aBQ()) {
                this.mcSoundHandler.resumeSounds();
            }
            this.setIngameFocus();
            C05066_cV.eT();
        }
    }

    public void checkGLError(String string) {
        int n;
        if (this.enableGLErrorChecking && C05125_db.getInstance().getActiveModProfile().getBetterframesConfig().getCheckGlError().isTrue() && (n = GL11.glGetError()) != 0 && this.lastGlError < System.currentTimeMillis() - 3000L) {
            this.lastGlError = System.currentTimeMillis();
            String string2 = GLU.gluErrorString((int)n);
            logger.error("########## GL ERROR ##########");
            logger.error("@ " + string);
            logger.error(n + ": " + string2);
        }
    }

    public void shutdownMinecraftApplet() {
        try {
            if (C05125_db.getInstance() != null) {
                C05125_db.getInstance().destroy();
            }
            this.stream.shutdownStream();
            logger.info("Stopping!");
            try {
                this.loadWorld(null);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            this.mcSoundHandler.unloadSounds();
        }
        finally {
            Display.destroy();
            if (!this.hasCrashed) {
                System.exit(0);
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void runGameLoop() {
        int n;
        long l = System.nanoTime();
        this.mcProfiler.startSection("root");
        C05143_dt.w("frametick");
        C02861_aDZ.ay(l);
        if (Display.isCreated() && Display.isCloseRequested()) {
            this.shutdown();
        }
        boolean bl = false;
        C03897_afS c03897_afS = C05125_db.getInstance().fC();
        boolean bl2 = c03897_afS.ayw();
        if (bl2) {
            if (c03897_afS.ayu().isPaused() && !c03897_afS.ayu().ayU()) {
                this.isGamePaused = true;
                bl = true;
            }
            C04009_ahY c04009_ahY = c03897_afS.wr().aBM();
            C03959_agb c03959_agb = c03897_afS.ayu();
            if ((c03959_agb.ayZ() != null || c03959_agb.ayY() != null) && this.theWorld != null && c04009_ahY != null) {
                this.theWorld.updateEntityWithOptionalForce((Entity)((Object)c04009_ahY), true);
            }
        }
        if (this.isGamePaused && this.theWorld != null) {
            float f2 = this.timer.renderPartialTicks;
            this.normalSpeedTimer.updateTimer();
            this.timer.updateTimer();
            if (bl) {
                C04006_ahV.cU(this.timer.renderPartialTicks);
            }
            this.timer.renderPartialTicks = f2;
        } else {
            this.normalSpeedTimer.updateTimer();
            this.timer.updateTimer();
            if (C05125_db.getInstance().fC().ayu().ayV()) {
                this.timer.renderPartialTicks = C04006_ahV.lY();
            }
        }
        this.mcProfiler.startSection("scheduledExecutables");
        C05143_dt.w("scheduledTasks");
        C05143_dt.w("sync");
        Queue<FutureTask<?>> queue = this.scheduledTasks;
        synchronized (queue) {
            C05143_dt.x("sync");
            C05143_dt.w("process");
            while (!this.scheduledTasks.isEmpty()) {
                Util.runTask(this.scheduledTasks.poll(), logger);
            }
            C05143_dt.x("process");
        }
        C05143_dt.x("scheduledTasks");
        this.mcProfiler.endSection();
        long l2 = System.nanoTime();
        this.mcProfiler.startSection("tick");
        if (!Wrapper.getInstance().frameTick()) {
            C05143_dt.x("frametick");
            return;
        }
        C05143_dt.x("frametick");
        C05143_dt.w("tick");
        Iterator<KeyBinding> iterator = KeyBinding.getKeybindArray().iterator();
        while (iterator.hasNext()) {
            KeyBinding keyBinding;
            KeyBinding keyBinding2 = keyBinding = iterator.next();
            KeyBinding keyBinding3 = KeyBinding.getHash().lookup(keyBinding2.getKeyCode());
            KeyBinding keyBinding4 = keyBinding3;
            if (keyBinding4 == null) {
                KeyBinding.resetKeyBindingArrayAndHash();
                continue;
            }
            if (keyBinding4.getKeyCode() == keyBinding2.getKeyCode()) continue;
            KeyBinding.resetKeyBindingArrayAndHash();
        }
        C05125_db.getInstance().fI().zS();
        if (bl2 && (double)this.timer.timerSpeed != 1.0) {
            for (int i = 0; i < this.normalSpeedTimer.elapsedTicks; ++i) {
                C05143_dt.w("input-tick");
                this.runInputTick();
                C05143_dt.x("input-tick");
            }
        }
        if (!C05125_db.getInstance().fC().ayu().ayV()) {
            for (n = 0; n < this.timer.elapsedTicks; ++n) {
                C05143_dt.w("run-tick");
                this.runTick();
                C05125_db.getInstance().postTick();
                C05143_dt.x("run-tick");
            }
        } else {
            n = this.isGamePaused;
            this.isGamePaused = true;
            for (int i = 0; i < this.timer.elapsedTicks; ++i) {
                C05143_dt.w("run-tick");
                this.runTick();
                C05125_db.getInstance().postTick();
                C05143_dt.x("run-tick");
            }
            this.isGamePaused = n;
        }
        C05143_dt.x("tick");
        C05143_dt.w("render");
        this.mcProfiler.endStartSection("preRenderErrors");
        long l3 = System.nanoTime() - l2;
        this.checkGLError("Pre render");
        this.mcProfiler.endStartSection("sound");
        this.mcSoundHandler.setListener(this.thePlayer, this.timer.renderPartialTicks);
        this.mcProfiler.endSection();
        this.mcProfiler.startSection("render");
        GlStateManager.pushMatrix();
        GlStateManager.clear(16640);
        this.framebufferMc.bindFramebuffer(true);
        this.mcProfiler.startSection("display");
        GlStateManager.enableTexture2D();
        if (this.thePlayer != null && this.thePlayer.isEntityInsideOpaqueBlock()) {
            this.gameSettings.thirdPersonView = 0;
        }
        this.mcProfiler.endSection();
        if (!this.skipRenderWorld) {
            this.mcProfiler.endStartSection("gameRenderer");
            C05143_dt.w("entityrenderer");
            this.entityRenderer.updateCameraAndRender(this.timer.renderPartialTicks, l);
            C05143_dt.x("entityrenderer");
            this.mcProfiler.endSection();
            C05143_dt.w("menus");
            C05125_db.getInstance().fI().render();
            C05143_dt.x("menus");
        }
        this.mcProfiler.endSection();
        if (this.gameSettings.showDebugInfo && this.gameSettings.showDebugProfilerChart && !this.gameSettings.hideGUI) {
            if (!this.mcProfiler.profilingEnabled) {
                this.mcProfiler.clearProfiling();
            }
            this.mcProfiler.profilingEnabled = true;
            this.displayDebugInfo(l3);
        } else {
            this.mcProfiler.profilingEnabled = false;
            this.prevFrameTime = System.nanoTime();
        }
        if (!C05940_sv.No) {
            this.framebufferMc.unbindFramebuffer();
            GlStateManager.popMatrix();
            GlStateManager.pushMatrix();
            this.framebufferMc.framebufferRender(this.displayWidth, this.displayHeight);
            GlStateManager.popMatrix();
            GlStateManager.pushMatrix();
        }
        C05143_dt.x("render");
        C05143_dt.w("end-render");
        C05143_dt.w("Render stream");
        this.entityRenderer.renderStreamIndicator(this.timer.renderPartialTicks);
        C05143_dt.x("Render stream");
        GlStateManager.popMatrix();
        this.mcProfiler.startSection("root");
        C05143_dt.w("Update display");
        this.updateDisplay();
        C05143_dt.x("Update display");
        this.mcProfiler.startSection("stream");
        this.mcProfiler.startSection("update");
        this.stream.func_152935_j();
        this.mcProfiler.endStartSection("submit");
        this.stream.func_152922_k();
        this.mcProfiler.endSection();
        this.mcProfiler.endSection();
        C05143_dt.w("glError");
        this.checkGLError("Post render");
        C05143_dt.x("glError");
        C05143_dt.w("Debug Loop");
        ++this.fpsCounter;
        this.isGamePaused = this.isSingleplayer() && this.currentScreen != null && this.currentScreen.doesGuiPauseGame() && !this.theIntegratedServer.getPublic();
        long l4 = System.nanoTime();
        this.frameTimer.addFrame(l4 - this.startNanoTime);
        this.startNanoTime = l4;
        while (Minecraft.getSystemTime() >= this.debugUpdateTime + 1000L) {
            debugFPS = this.fpsCounter;
            Object[] objectArray = new Object[8];
            objectArray[0] = debugFPS;
            objectArray[1] = RenderChunk.renderChunksUpdated;
            objectArray[2] = RenderChunk.renderChunksUpdated != 1 ? "s" : "";
            objectArray[3] = (float)this.gameSettings.limitFramerate == GameSettings.Options.FRAMERATE_LIMIT.getValueMax() ? "inf" : Integer.valueOf(this.gameSettings.limitFramerate);
            objectArray[4] = this.gameSettings.enableVsync ? " vsync" : "";
            Object object = objectArray[5] = this.gameSettings.fancyGraphics ? "" : " fast";
            objectArray[6] = this.gameSettings.clouds == 0 ? "" : (this.gameSettings.clouds == 1 ? " fast-clouds" : " fancy-clouds");
            objectArray[7] = OpenGlHelper.useVbo() ? " vbo" : "";
            this.debug = String.format("%d fps (%d chunk update%s) T: %s%s%s%s%s", objectArray);
            RenderChunk.renderChunksUpdated = 0;
            this.debugUpdateTime += 1000L;
            this.fpsCounter = 0;
            this.usageSnooper.addMemoryStatsToSnooper();
            if (this.usageSnooper.isSnooperRunning()) continue;
            this.usageSnooper.startSnooper();
        }
        C05143_dt.x("Debug loop");
        C05143_dt.x("end-render");
        C05143_dt.w("fps-limit");
        if (this.isFramerateLimitBelowMax()) {
            this.mcProfiler.startSection("fpslimit_wait");
            Display.sync((int)this.getLimitFramerate());
            this.mcProfiler.endSection();
        }
        C05143_dt.x("fps-limit");
        this.mcProfiler.endSection();
    }

    public void updateDisplay() {
        this.mcProfiler.startSection("display_update");
        Display.update();
        this.mcProfiler.endSection();
        this.checkWindowResize();
    }

    protected void checkWindowResize() {
        if (!this.fullscreen && Display.wasResized()) {
            int n = this.displayWidth;
            int n2 = this.displayHeight;
            this.displayWidth = Display.getWidth();
            this.displayHeight = Display.getHeight();
            if (this.displayWidth != n || this.displayHeight != n2) {
                if (this.displayWidth <= 0) {
                    this.displayWidth = 1;
                }
                if (this.displayHeight <= 0) {
                    this.displayHeight = 1;
                }
                this.resize(this.displayWidth, this.displayHeight);
            }
        }
    }

    public int getLimitFramerate() {
        int n = BetterFramesConfig.getUnfocusedFPSLimit();
        if (n != -1 && !Display.isActive()) {
            return Math.min(this.gameSettings.limitFramerate, n);
        }
        if (this.theWorld == null && this.currentScreen != null) {
            return 120;
        }
        return this.gameSettings.limitFramerate;
    }

    public boolean isFramerateLimitBelowMax() {
        return (float)this.getLimitFramerate() < GameSettings.Options.FRAMERATE_LIMIT.getValueMax();
    }

    public void freeMemory() {
        try {
            memoryReserve = new byte[0];
            this.renderGlobal.deleteAllDisplayLists();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            System.gc();
            if (this.theWorld != null) {
                this.theWorld.sendQuittingDisconnectingPacket();
            }
            this.loadWorld(null);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        System.gc();
    }

    private void updateDebugProfilerName(int n) {
        List<Profiler.Result> list = this.mcProfiler.getProfilingData(this.debugProfilerName);
        if (list != null && !list.isEmpty()) {
            Profiler.Result result = list.remove(0);
            if (n == 0) {
                int n2;
                if (result.field_76331_c.length() > 0 && (n2 = this.debugProfilerName.lastIndexOf(".")) >= 0) {
                    this.debugProfilerName = this.debugProfilerName.substring(0, n2);
                }
            } else if (--n < list.size() && !list.get((int)n).field_76331_c.equals("unspecified")) {
                if (this.debugProfilerName.length() > 0) {
                    this.debugProfilerName = this.debugProfilerName + ".";
                }
                this.debugProfilerName = this.debugProfilerName + list.get((int)n).field_76331_c;
            }
        }
    }

    private void displayDebugInfo(long l) {
        if (this.mcProfiler.profilingEnabled) {
            int n;
            int n2;
            Object object;
            List<Profiler.Result> list = this.mcProfiler.getProfilingData(this.debugProfilerName);
            Profiler.Result result = list.remove(0);
            GlStateManager.clear(256);
            GlStateManager.matrixMode(5889);
            GlStateManager.enableColorMaterial();
            GlStateManager.loadIdentity();
            GlStateManager.ortho(0.0, this.displayWidth, this.displayHeight, 0.0, 1000.0, 3000.0);
            GlStateManager.matrixMode(5888);
            GlStateManager.loadIdentity();
            GlStateManager.translate(0.0f, 0.0f, -2000.0f);
            GL11.glLineWidth((float)1.0f);
            GlStateManager.disableTexture2D();
            Tessellator tessellator = Tessellator.getInstance();
            WorldRenderer worldRenderer = tessellator.getWorldRenderer();
            int n3 = 160;
            int n4 = this.displayWidth - n3 - 10;
            int n5 = this.displayHeight - n3 * 2;
            GlStateManager.enableBlend();
            worldRenderer.begin(7, DefaultVertexFormats.POSITION_COLOR);
            worldRenderer.pos((float)n4 - (float)n3 * 1.1f, (float)n5 - (float)n3 * 0.6f - 16.0f, 0.0).color(200, 0, 0, 0).endVertex();
            worldRenderer.pos((float)n4 - (float)n3 * 1.1f, n5 + n3 * 2, 0.0).color(200, 0, 0, 0).endVertex();
            worldRenderer.pos((float)n4 + (float)n3 * 1.1f, n5 + n3 * 2, 0.0).color(200, 0, 0, 0).endVertex();
            worldRenderer.pos((float)n4 + (float)n3 * 1.1f, (float)n5 - (float)n3 * 0.6f - 16.0f, 0.0).color(200, 0, 0, 0).endVertex();
            tessellator.draw();
            GlStateManager.disableBlend();
            double d2 = 0.0;
            for (int i = 0; i < list.size(); ++i) {
                float f2;
                float f3;
                float f4;
                int n6;
                object = list.get(i);
                n2 = MathHelper.floor_double(((Profiler.Result)object).field_76332_a / 4.0) + 1;
                worldRenderer.begin(6, DefaultVertexFormats.POSITION_COLOR);
                n = ((Profiler.Result)object).getColor();
                int n7 = n >> 16 & 0xFF;
                int n8 = n >> 8 & 0xFF;
                int n9 = n & 0xFF;
                worldRenderer.pos(n4, n5, 0.0).color(n7, n8, n9, 255).endVertex();
                for (n6 = n2; n6 >= 0; --n6) {
                    f4 = (float)((d2 + ((Profiler.Result)object).field_76332_a * (double)n6 / (double)n2) * Math.PI * 2.0 / 100.0);
                    f3 = MathHelper.sin(f4) * (float)n3;
                    f2 = MathHelper.cos(f4) * (float)n3 * 0.5f;
                    worldRenderer.pos((float)n4 + f3, (float)n5 - f2, 0.0).color(n7, n8, n9, 255).endVertex();
                }
                tessellator.draw();
                worldRenderer.begin(5, DefaultVertexFormats.POSITION_COLOR);
                for (n6 = n2; n6 >= 0; --n6) {
                    f4 = (float)((d2 + ((Profiler.Result)object).field_76332_a * (double)n6 / (double)n2) * Math.PI * 2.0 / 100.0);
                    f3 = MathHelper.sin(f4) * (float)n3;
                    f2 = MathHelper.cos(f4) * (float)n3 * 0.5f;
                    worldRenderer.pos((float)n4 + f3, (float)n5 - f2, 0.0).color(n7 >> 1, n8 >> 1, n9 >> 1, 255).endVertex();
                    worldRenderer.pos((float)n4 + f3, (float)n5 - f2 + 10.0f, 0.0).color(n7 >> 1, n8 >> 1, n9 >> 1, 255).endVertex();
                }
                tessellator.draw();
                d2 += ((Profiler.Result)object).field_76332_a;
            }
            DecimalFormat decimalFormat = new DecimalFormat("##0.00");
            GlStateManager.enableTexture2D();
            object = "";
            if (!result.field_76331_c.equals("unspecified")) {
                object = (String)object + "[0] ";
            }
            object = result.field_76331_c.length() == 0 ? (String)object + "ROOT " : (String)object + result.field_76331_c + " ";
            n2 = 0xFFFFFF;
            this.fontRendererObj.drawStringWithShadow((String)object, n4 - n3, n5 - n3 / 2 - 16, n2);
            object = decimalFormat.format(result.field_76330_b) + "%";
            this.fontRendererObj.drawStringWithShadow((String)object, n4 + n3 - this.fontRendererObj.getStringWidth((String)object), n5 - n3 / 2 - 16, n2);
            for (n = 0; n < list.size(); ++n) {
                Profiler.Result result2 = list.get(n);
                String string = "";
                string = result2.field_76331_c.equals("unspecified") ? string + "[?] " : string + "[" + (n + 1) + "] ";
                string = string + result2.field_76331_c;
                this.fontRendererObj.drawStringWithShadow(string, n4 - n3, n5 + n3 / 2 + n * 8 + 20, result2.getColor());
                string = decimalFormat.format(result2.field_76332_a) + "%";
                this.fontRendererObj.drawStringWithShadow(string, n4 + n3 - 50 - this.fontRendererObj.getStringWidth(string), n5 + n3 / 2 + n * 8 + 20, result2.getColor());
                string = decimalFormat.format(result2.field_76330_b) + "%";
                this.fontRendererObj.drawStringWithShadow(string, n4 + n3 - this.fontRendererObj.getStringWidth(string), n5 + n3 / 2 + n * 8 + 20, result2.getColor());
            }
        }
    }

    public void shutdown() {
        this.running = false;
    }

    public void setIngameFocus() {
        if (Display.isActive() && !this.inGameHasFocus) {
            this.inGameHasFocus = true;
            this.mouseHelper.grabMouseCursor();
            this.displayGuiScreen(null);
            this.leftClickCounter = 10000;
        }
    }

    public void setIngameNotInFocus() {
        if (this.inGameHasFocus) {
            KeyBinding.unPressAllKeys();
            this.inGameHasFocus = false;
            this.mouseHelper.ungrabMouseCursor();
        }
    }

    public void displayInGameMenu() {
        if (this.currentScreen == null) {
            if (C05125_db.getInstance().fC().wr().aBQ()) {
                C05125_db.getInstance().fI().l(C05328_hS.class);
                return;
            }
            boolean bl = C05125_db.eX() && C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getLiteShowVanillaEscapeMenu().booleanValue();
            Class clazz = bl ? C05321_hL.class : C05348_hm.class;
            C05125_db.getInstance().fI().k(clazz);
            if (this.isSingleplayer() && !this.theIntegratedServer.getPublic()) {
                this.mcSoundHandler.pauseSounds();
            }
        }
    }

    private void sendClickBlockToController(boolean bl) {
        if (!bl) {
            this.leftClickCounter = 0;
        }
        if (this.leftClickCounter <= 0 && !this.thePlayer.isUsingItem()) {
            if (!this.forceRemoveReset && bl && this.objectMouseOver != null && this.objectMouseOver.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK) {
                BlockPos blockPos = this.objectMouseOver.getBlockPos();
                if (this.theWorld.getBlockState(blockPos).getBlock().getMaterial() != Material.air && this.playerController.onPlayerDamageBlock(blockPos, this.objectMouseOver.sideHit)) {
                    this.effectRenderer.addBlockHitEffects(blockPos, this.objectMouseOver.sideHit);
                    this.thePlayer.swingItem();
                }
            } else {
                this.playerController.resetBlockRemoving();
            }
        }
        this.forceRemoveReset = false;
    }

    private void clickMouse() {
        block11: {
            block9: {
                block10: {
                    boolean bl;
                    if (!C05125_db.jE.hz(true)) {
                        return;
                    }
                    C05169_eS c05169_eS = new C05169_eS(this.gameSettings.keyBindAttack.getKeyCode() + 100);
                    C02608_Ym c02608_Ym = C05125_db.getInstance().getActiveModProfile();
                    c02608_Ym.passEvent(c05169_eS);
                    if (c05169_eS.isCancelled()) {
                        return;
                    }
                    boolean bl2 = bl = this.leftClickCounter > 0 && this.objectMouseOver != null && this.objectMouseOver.typeOfHit != MovingObjectPosition.MovingObjectType.BLOCK && c02608_Ym.getAnimations().bcY().isTrue();
                    if (this.leftClickCounter > 0 && !bl) break block9;
                    this.thePlayer.swingItem();
                    if (this.objectMouseOver != null) break block10;
                    logger.error("Null returned as 'hitResult', this shouldn't happen!");
                    if (this.playerController.isNotCreative()) {
                        this.leftClickCounter = 10;
                    }
                    break block11;
                }
                switch (this.objectMouseOver.typeOfHit) {
                    case ENTITY: {
                        this.playerController.attackEntity(this.thePlayer, this.objectMouseOver.entityHit);
                        break;
                    }
                    case BLOCK: {
                        BlockPos blockPos = this.objectMouseOver.getBlockPos();
                        if (!this.legacyUsing && this.theWorld.getBlockState(blockPos).getBlock().getMaterial() != Material.air) {
                            this.playerController.clickBlock(blockPos, this.objectMouseOver.sideHit);
                            break;
                        }
                    }
                    default: {
                        if (this.playerController.isNotCreative()) {
                            this.leftClickCounter = 10;
                            break;
                        }
                        break block11;
                    }
                }
                break block11;
            }
            EntityVisibilityHooks.fakeSwingItem(this.thePlayer);
        }
    }

    private void rightClickMouse() {
        if (!this.playerController.getIsHittingBlock() || this.forceRemoveReset) {
            Object object;
            if (C04083_ait.bhe.aEV()) {
                return;
            }
            this.rightClickDelayTimer = 4;
            boolean bl = true;
            ItemStack itemStack = this.thePlayer.inventory.getCurrentItem();
            if (this.objectMouseOver == null) {
                logger.warn("Null returned as 'hitResult', this shouldn't happen!");
            } else {
                switch (this.objectMouseOver.typeOfHit) {
                    case ENTITY: {
                        if (this.playerController.isPlayerRightClickingOnEntity(this.thePlayer, this.objectMouseOver.entityHit, this.objectMouseOver)) {
                            bl = false;
                            break;
                        }
                        if (!this.playerController.interactWithEntitySendPacket(this.thePlayer, this.objectMouseOver.entityHit)) break;
                        bl = false;
                        break;
                    }
                    case BLOCK: {
                        int n;
                        object = this.objectMouseOver.getBlockPos();
                        if (this.theWorld.getBlockState((BlockPos)object).getBlock().getMaterial() == Material.air) break;
                        int n2 = n = itemStack != null ? itemStack.stackSize : 0;
                        if (this.playerController.onPlayerRightClick(this.thePlayer, this.theWorld, itemStack, (BlockPos)object, this.objectMouseOver.sideHit, this.objectMouseOver.hitVec)) {
                            bl = false;
                            this.thePlayer.swingItem();
                        }
                        if (itemStack == null) {
                            return;
                        }
                        if (itemStack.stackSize == 0) {
                            this.thePlayer.inventory.mainInventory[this.thePlayer.inventory.currentItem] = null;
                            break;
                        }
                        if (itemStack.stackSize == n && !this.playerController.isInCreativeMode()) break;
                        this.entityRenderer.itemRenderer.resetEquippedProgress();
                    }
                }
            }
            if (bl && (object = this.thePlayer.inventory.getCurrentItem()) != null && this.playerController.sendUseItem(this.thePlayer, this.theWorld, (ItemStack)object)) {
                this.entityRenderer.itemRenderer.resetEquippedProgress2();
            }
        }
    }

    public void toggleFullscreen() {
        try {
            this.gameSettings.fullScreen = this.fullscreen = !this.fullscreen;
            logger.info("Toggling fullscreen: " + this.fullscreen);
            if (SystemUtils.IS_OS_MAC_OSX) {
                return;
            }
            if (this.fullscreen) {
                Display.setDisplayMode((DisplayMode)new DisplayMode(this.displayWidth + 10, this.displayHeight + 10));
                this.updateDisplayMode();
                this.displayWidth = Display.getDisplayMode().getWidth();
                this.displayHeight = Display.getDisplayMode().getHeight();
                if (this.displayWidth <= 0) {
                    this.displayWidth = 1;
                }
                if (this.displayHeight <= 0) {
                    this.displayHeight = 1;
                }
            } else {
                Display.setDisplayMode((DisplayMode)new DisplayMode(this.tempDisplayWidth, this.tempDisplayHeight));
                this.displayWidth = this.tempDisplayWidth;
                this.displayHeight = this.tempDisplayHeight;
                if (this.displayWidth <= 0) {
                    this.displayWidth = 1;
                }
                if (this.displayHeight <= 0) {
                    this.displayHeight = 1;
                }
            }
            C05125_db.jZ = C05125_db.jZ + "Fullscreen update: (" + this.fullscreen + ", " + Display.getDesktopDisplayMode() + ", " + Display.getDisplayMode() + ')';
            if (this.currentScreen != null) {
                this.resize(this.displayWidth, this.displayHeight);
            } else {
                this.updateFramebufferSize();
                C06397_e.MinecraftHandleDisplayResize(this.displayWidth, this.displayHeight);
            }
            Display.setFullscreen((boolean)this.fullscreen);
            if (!this.fullscreen) {
                Display.setResizable((boolean)false);
                Display.setResizable((boolean)true);
            }
            Display.setVSyncEnabled((boolean)this.gameSettings.enableVsync);
            this.updateDisplay();
        }
        catch (Exception exception) {
            logger.error("Couldn't toggle fullscreen", (Throwable)exception);
        }
        try {
            Wrapper.getInstance().handleFullScreen();
        }
        catch (LWJGLException lWJGLException) {
            lWJGLException.printStackTrace();
        }
    }

    public void frameResize(int n, int n2) {
        if (!OpenGlHelper.isFramebufferEnabled()) {
            return;
        }
        if (!this.customFrameBufferSize) {
            this.windowWidth = this.displayWidth;
            this.windowHeight = this.displayHeight;
        }
        this.resize(n, n2);
        this.customFrameBufferSize = true;
    }

    public void privateResize(int n, int n2) {
        Object object;
        this.displayWidth = Math.max(1, n);
        this.displayHeight = Math.max(1, n2);
        if (this.currentScreen != null) {
            object = new ScaledResolution(this);
            this.currentScreen.onResize(this, ((ScaledResolution)object).getScaledWidth(), ((ScaledResolution)object).getScaledHeight());
        }
        if ((object = C05125_db.getInstance().fI().r(C05940_sv.class)) != null) {
            ((C06223_yM)object).I(n, n2);
        }
    }

    public void frameReset() {
        if (!OpenGlHelper.isFramebufferEnabled()) {
            return;
        }
        if (this.customFrameBufferSize) {
            this.resize(this.windowWidth, this.windowHeight);
        }
    }

    private void resize(int n, int n2) {
        this.customFrameBufferSize = false;
        this.displayWidth = Math.max(1, n);
        this.displayHeight = Math.max(1, n2);
        if (this.currentScreen != null) {
            ScaledResolution scaledResolution = new ScaledResolution(this);
            this.currentScreen.onResize(this, scaledResolution.getScaledWidth(), scaledResolution.getScaledHeight());
        }
        C06397_e.MinecraftHandleDisplayResize(this.displayWidth, this.displayHeight);
        this.loadingScreen = new LoadingScreenRenderer(this);
        this.loadingScreen.displaySavingString(I18n.format("menu.loadingLevel", new Object[0]));
        this.updateFramebufferSize();
    }

    private void updateFramebufferSize() {
        this.framebufferMc.createBindFramebuffer(this.displayWidth, this.displayHeight);
        if (this.entityRenderer != null) {
            this.entityRenderer.updateShaderGroupSize(this.displayWidth, this.displayHeight);
        }
    }

    public MusicTicker getMusicTicker() {
        return this.mcMusicTicker;
    }

    public void runInputTick() {
        if (this.currentScreen != null) {
            this.leftClickCounter = 10000;
        }
        if (this.currentScreen != null) {
            try {
                this.currentScreen.handleInput();
            }
            catch (Throwable throwable) {
                CrashReport crashReport = CrashReport.makeCrashReport(throwable, "Updating screen events");
                CrashReportCategory crashReportCategory = crashReport.makeCategory("Affected screen");
                crashReportCategory.addCrashSectionCallable("Screen name", new Callable<String>(){

                    @Override
                    public String call() {
                        return Minecraft.this.currentScreen.getClass().getCanonicalName();
                    }

                    @Override
                    public /* synthetic */ Object call() {
                        return this.call();
                    }
                });
                throw new ReportedException(crashReport);
            }
            if (this.currentScreen != null) {
                try {
                    this.currentScreen.updateScreen();
                }
                catch (Throwable throwable) {
                    CrashReport crashReport = CrashReport.makeCrashReport(throwable, "Ticking screen");
                    CrashReportCategory crashReportCategory = crashReport.makeCategory("Affected screen");
                    crashReportCategory.addCrashSectionCallable("Screen name", new Callable<String>(){

                        @Override
                        public String call() {
                            return Minecraft.this.currentScreen.getClass().getCanonicalName();
                        }

                        @Override
                        public /* synthetic */ Object call() {
                            return this.call();
                        }
                    });
                    throw new ReportedException(crashReport);
                }
            }
        }
        if (this.currentScreen == null || this.currentScreen.allowUserInput) {
            int n;
            int n2;
            this.mcProfiler.endStartSection("mouse");
            C05143_dt.w("mouse");
            while (Mouse.next()) {
                long l;
                C05143_dt.w("menu-mouse");
                if (Mouse.getEventButtonState()) {
                    C05125_db.getInstance().fI().p(Mouse.getX(), this.displayHeight - Mouse.getY(), Mouse.getEventButton());
                }
                C05125_db.getInstance().fI().G(Mouse.getX(), this.displayHeight - Mouse.getY());
                n2 = C05125_db.minecraft.Vp();
                if (n2 != 0) {
                    C05125_db.getInstance().fI().aC(n2);
                }
                C05143_dt.x("menu-mouse");
                int n3 = Mouse.getEventButton();
                KeyBinding.setKeyBindState(n3 - 100, Mouse.getEventButtonState());
                if (Mouse.getEventButtonState()) {
                    if (this.thePlayer != null && this.thePlayer.isSpectator() && n3 == 2) {
                        this.ingameGUI.getSpectatorGui().func_175261_b();
                    } else {
                        KeyBinding.onTick(n3 - 100);
                    }
                }
                if ((l = Minecraft.getSystemTime() - this.systemTime) > 200L) continue;
                n = Mouse.getEventDWheel();
                if (n != 0) {
                    if (this.thePlayer != null && this.thePlayer.isSpectator()) {
                        int n4 = n = n < 0 ? -1 : 1;
                        if (this.ingameGUI.getSpectatorGui().func_175262_a()) {
                            this.ingameGUI.getSpectatorGui().func_175259_b(-n);
                        } else if (C05125_db.getInstance().getActiveModProfile().getZoom().A(n)) {
                            float f2 = MathHelper.clamp_float(this.thePlayer.capabilities.getFlySpeed() + (float)n * 0.005f, 0.0f, 0.2f);
                            this.thePlayer.capabilities.setFlySpeed(f2);
                        }
                    } else if (C05125_db.getInstance().getActiveModProfile().getZoom().A(n) && !BetterFramesConfig.isScrollingDisabled()) {
                        this.thePlayer.inventory.changeCurrentItem(n);
                    }
                }
                if (this.currentScreen == null) {
                    if (this.inGameHasFocus || !Mouse.getEventButtonState()) continue;
                    this.setIngameFocus();
                    continue;
                }
                if (this.currentScreen == null) continue;
                this.currentScreen.handleMouseInput();
            }
            if (this.leftClickCounter > 0) {
                --this.leftClickCounter;
            }
            C05143_dt.x("mouse");
            this.mcProfiler.endStartSection("keyboard");
            C05143_dt.w("keyboard");
            block5: while (Keyboard.next()) {
                C05143_dt.w("blc-keyboard");
                n2 = C05125_db.getInstance().fI().a(Keyboard.getEventKey(), Keyboard.getEventCharacter(), Keyboard.getEventKeyState()) ? 1 : 0;
                if (n2 != 0 && !C05125_db.getInstance().fC().ayw()) {
                    for (C06223_yM c06223_yM : C05125_db.getInstance().fI().zZ()) {
                        if (!c06223_yM.zu() && !(c06223_yM instanceof C05401_im)) continue;
                        continue block5;
                    }
                }
                C05143_dt.x("blc-keyboard");
                int n5 = Keyboard.getEventKey() == 0 ? Keyboard.getEventCharacter() + 256 : Keyboard.getEventKey();
                KeyBinding.setKeyBindState(n5, Keyboard.getEventKeyState());
                if (C05125_db.jI.mf()) {
                    C05125_db.jI.mg();
                    continue;
                }
                if (Keyboard.getEventKeyState()) {
                    KeyBinding.onTick(n5);
                }
                if (this.debugCrashKeyPressTime > 0L) {
                    if (Minecraft.getSystemTime() - this.debugCrashKeyPressTime >= 6000L) {
                        throw new ReportedException(new CrashReport("Manually triggered debug crash", new Throwable()));
                    }
                    if (!Keyboard.isKeyDown((int)46) || !Keyboard.isKeyDown((int)61)) {
                        this.debugCrashKeyPressTime = -1L;
                    }
                } else if (Keyboard.isKeyDown((int)46) && Keyboard.isKeyDown((int)61)) {
                    this.debugCrashKeyPressTime = Minecraft.getSystemTime();
                }
                this.dispatchKeypresses();
                if (!Keyboard.getEventKeyState()) continue;
                if (n5 == 62 && this.entityRenderer != null) {
                    this.entityRenderer.switchUseShader();
                }
                if (this.currentScreen != null) {
                    this.currentScreen.handleKeyboardInput();
                } else {
                    if (n5 == 1 && !C05125_db.getInstance().eY().bsF().aA(500L)) {
                        this.displayInGameMenu();
                    }
                    if (n5 == 32 && Keyboard.isKeyDown((int)61) && this.ingameGUI != null) {
                        this.ingameGUI.getChatGUI().clearChatMessages();
                    }
                    if (n5 == 31 && Keyboard.isKeyDown((int)61)) {
                        C05125_db.jg.cT();
                    }
                    if (n5 != 17 || Keyboard.isKeyDown((int)61)) {
                        // empty if block
                    }
                    if (n5 != 18 || Keyboard.isKeyDown((int)61)) {
                        // empty if block
                    }
                    if (n5 != 47 || Keyboard.isKeyDown((int)61)) {
                        // empty if block
                    }
                    if (n5 != 38 || Keyboard.isKeyDown((int)61)) {
                        // empty if block
                    }
                    if (n5 != 22 || Keyboard.isKeyDown((int)61)) {
                        // empty if block
                    }
                    if (n5 == 20 && Keyboard.isKeyDown((int)61)) {
                        C05125_db.jg.cT();
                    }
                    if (n5 == 33 && Keyboard.isKeyDown((int)61)) {
                        this.gameSettings.setOptionValue(GameSettings.Options.RENDER_DISTANCE, GuiScreen.isShiftKeyDown() ? -1 : 1);
                    }
                    if (n5 == 30 && Keyboard.isKeyDown((int)61)) {
                        this.renderGlobal.loadRenderers();
                    }
                    if (n5 == 35 && Keyboard.isKeyDown((int)61)) {
                        this.gameSettings.advancedItemTooltips = !this.gameSettings.advancedItemTooltips;
                        this.gameSettings.saveOptions();
                    }
                    if (n5 == 48 && Keyboard.isKeyDown((int)61)) {
                        C05125_db.getInstance().getActiveModProfile().getHitboxes().toggle();
                    }
                    if (n5 == 34 && Keyboard.isKeyDown((int)61)) {
                        C05125_db.getInstance().getActiveModProfile().getChunkBorders().toggle();
                    }
                    if (n5 == 25 && Keyboard.isKeyDown((int)61)) {
                        this.gameSettings.pauseOnLostFocus = !this.gameSettings.pauseOnLostFocus;
                        this.gameSettings.saveOptions();
                    }
                    if (n5 == 59) {
                        boolean bl = this.gameSettings.hideGUI = !this.gameSettings.hideGUI;
                    }
                    if (n5 == 61) {
                        this.gameSettings.showDebugInfo = !this.gameSettings.showDebugInfo;
                        this.gameSettings.showDebugProfilerChart = GuiScreen.isShiftKeyDown();
                        this.gameSettings.showLagometer = GuiScreen.isAltKeyDown();
                    }
                }
                if (!this.gameSettings.showDebugInfo || !this.gameSettings.showDebugProfilerChart) continue;
                if (n5 == 11) {
                    this.updateDebugProfilerName(0);
                }
                for (int i = 0; i < 9; ++i) {
                    if (n5 != 2 + i) continue;
                    this.updateDebugProfilerName(i + 1);
                }
            }
            C05143_dt.x("keyboard");
            KeyBinding keyBinding = this.gameSettings.keyBindAttack;
            KeyBinding keyBinding2 = this.gameSettings.keyBindUseItem;
            if (this.simSwinging) {
                int n6;
                int n7 = this.thePlayer.isPotionActive(Potion.digSpeed) ? 6 - (1 + this.thePlayer.getActivePotionEffect(Potion.digSpeed).getAmplifier()) : (n6 = this.thePlayer.isPotionActive(Potion.digSlowdown) ? 6 + (1 + this.thePlayer.getActivePotionEffect(Potion.digSlowdown).getAmplifier()) * 2 : 6);
                if (!this.thePlayer.isSwingInProgress || this.thePlayer.swingProgressInt >= n6 / 2 || this.thePlayer.swingProgressInt < 0) {
                    this.thePlayer.swingProgressInt = -1;
                    this.thePlayer.isSwingInProgress = true;
                }
            }
            boolean bl = keyBinding.getKeyCode() < 0 ? Mouse.isButtonDown((int)(100 + keyBinding.getKeyCode())) : Keyboard.isKeyDown((int)keyBinding.getKeyCode());
            boolean bl2 = keyBinding2.getKeyCode() < 0 ? Mouse.isButtonDown((int)(100 + keyBinding2.getKeyCode())) : Keyboard.isKeyDown((int)keyBinding2.getKeyCode());
            if (bl && bl2 && this.playerController.getIsHittingBlock() && C01615_G.hasLegacyBlockAnimation()) {
                this.forceRemoveReset = true;
            }
            if (this.objectMouseOver == null || !this.objectMouseOver.typeOfHit.equals((Object)MovingObjectPosition.MovingObjectType.BLOCK)) {
                bl = false;
            }
            if (!bl || !this.thePlayer.isUsingItem()) {
                this.simSwinging = false;
            }
            if (bl && this.thePlayer.isUsingItem() && this.objectMouseOver != null && this.objectMouseOver.typeOfHit.equals((Object)MovingObjectPosition.MovingObjectType.BLOCK) && !this.thePlayer.getItemInUse().getItemUseAction().equals((Object)EnumAction.NONE) && C01615_G.hasLegacyBlockAnimation()) {
                this.simSwinging = true;
            }
            for (n = 0; n < 9; ++n) {
                if (!this.gameSettings.keyBindsHotbar[n].isPressed()) continue;
                if (this.thePlayer.isSpectator()) {
                    this.ingameGUI.getSpectatorGui().func_175260_a(n);
                    continue;
                }
                this.thePlayer.inventory.currentItem = n;
            }
            while (this.gameSettings.keyBindTogglePerspective.isPressed()) {
                if (C05125_db.getInstance().getActiveModProfile().getPerspective().isEnabled() && C05125_db.getInstance().getActiveModProfile().getPerspective().getToggleKeybind().a(this.gameSettings.keyBindTogglePerspective.getKeyCode(), false, false, false)) continue;
                ++this.gameSettings.thirdPersonView;
                if (this.gameSettings.thirdPersonView > 2) {
                    if (C05125_db.getInstance().getActiveModProfile().getPerspective().isEnabled() && C05125_db.getInstance().getActiveModProfile().getPerspective().isF5MenuOption()) {
                        if (this.gameSettings.thirdPersonView > 3) {
                            this.gameSettings.thirdPersonView = 0;
                        }
                    } else {
                        this.gameSettings.thirdPersonView = 0;
                    }
                }
                if (!C06890_E.isRunning()) {
                    if (this.gameSettings.thirdPersonView == 0) {
                        this.entityRenderer.loadEntityShader(this.getRenderViewEntity());
                    } else if (this.gameSettings.thirdPersonView == 1) {
                        this.entityRenderer.loadEntityShader(null);
                    }
                }
                this.renderGlobal.setDisplayListEntitiesDirty();
            }
            while (this.gameSettings.keyBindSmoothCamera.isPressed()) {
                this.gameSettings.smoothCamera = !this.gameSettings.smoothCamera;
            }
            int n8 = n = this.gameSettings.chatVisibility != EntityPlayer.EnumChatVisibility.HIDDEN ? 1 : 0;
            while (this.gameSettings.keyBindInventory.isPressed()) {
                if (this.playerController.isRidingHorse()) {
                    this.thePlayer.sendHorseInventory();
                    continue;
                }
                this.getNetHandler().addToSendQueue(new C16PacketClientStatus(C16PacketClientStatus.EnumState.OPEN_INVENTORY_ACHIEVEMENT));
                this.displayGuiScreen(new GuiInventory(this.thePlayer));
            }
            while (this.gameSettings.keyBindDrop.isPressed()) {
                if (this.thePlayer.isSpectator()) continue;
                this.thePlayer.dropOneItem(GuiScreen.isCtrlKeyDown());
            }
            while (this.gameSettings.keyBindChat.isPressed() && n != 0) {
                if (C05125_db.getInstance().fC().ayw()) {
                    this.displayGuiScreen(new C05089_cs());
                    continue;
                }
                this.displayGuiScreen(new GuiChat());
            }
            if (this.currentScreen == null && this.gameSettings.keyBindCommand.isPressed() && n != 0) {
                this.displayGuiScreen(new GuiChat("/"));
            }
            if (this.thePlayer.isUsingItem()) {
                if (!this.gameSettings.keyBindUseItem.isKeyDown()) {
                    this.playerController.onStoppedUsingItem(this.thePlayer);
                }
                while (this.gameSettings.keyBindAttack.isPressed()) {
                    if (!C05125_db.jE.hz(true)) continue;
                    C05164_eN c05164_eN = new C05164_eN(0);
                    C05125_db.getInstance().getActiveModProfile().passEvent(c05164_eN);
                }
                while (this.gameSettings.keyBindUseItem.isPressed()) {
                    if (!C05125_db.jE.hz(false)) continue;
                    C05164_eN c05164_eN = new C05164_eN(1);
                    C05125_db.getInstance().getActiveModProfile().passEvent(c05164_eN);
                }
                while (this.gameSettings.keyBindPickBlock.isPressed()) {
                    C05164_eN c05164_eN = new C05164_eN(2);
                    C05125_db.getInstance().getActiveModProfile().passEvent(c05164_eN);
                }
            } else {
                boolean bl3 = this.legacyUsing = C01615_G.hasLegacyBlockAnimation() && bl2 && !this.playerController.getIsHittingBlock();
                while (this.gameSettings.keyBindAttack.isPressed()) {
                    this.clickMouse();
                }
                while (this.gameSettings.keyBindUseItem.isPressed()) {
                    if (!C05125_db.jE.hz(false)) continue;
                    C05169_eS c05169_eS = new C05169_eS(this.gameSettings.keyBindUseItem.getKeyCode() + 100);
                    C05125_db.getInstance().getActiveModProfile().passEvent(c05169_eS);
                    int n9 = this.thePlayer.inventory.currentItem;
                    if (n9 >= 0 && n9 < 9 && this.thePlayer.inventory.mainInventory[n9] != null) {
                        this.thePlayer.controller.v(0);
                    }
                    this.rightClickMouse();
                }
                while (this.gameSettings.keyBindPickBlock.isPressed()) {
                    this.middleClickMouse();
                }
            }
            if (this.gameSettings.keyBindUseItem.isKeyDown() && this.rightClickDelayTimer == 0 && !this.thePlayer.isUsingItem()) {
                this.rightClickMouse();
            }
            this.sendClickBlockToController(this.currentScreen == null && this.gameSettings.keyBindAttack.isKeyDown() && this.inGameHasFocus && !C05125_db.getInstance().eY().bsF().aA(500L));
        }
    }

    public void runTick() {
        C05125_db.getInstance().fz();
        if (this.rightClickDelayTimer > 0) {
            --this.rightClickDelayTimer;
        }
        this.mcProfiler.startSection("gui");
        C05143_dt.w("gui-tick");
        if (!this.isGamePaused) {
            this.ingameGUI.updateTick();
        }
        C05143_dt.x("gui-tick");
        this.mcProfiler.endSection();
        this.entityRenderer.getMouseOver(1.0f);
        this.mcProfiler.startSection("gameMode");
        if (!this.isGamePaused && this.theWorld != null) {
            this.playerController.updateController();
        }
        this.mcProfiler.endStartSection("textures");
        C05143_dt.w("texture-tick");
        if (!this.isGamePaused) {
            this.renderEngine.tick();
        }
        C05143_dt.x("texture-tick");
        if (this.currentScreen == null && this.thePlayer != null) {
            if (this.thePlayer.getHealth() <= 0.0f) {
                this.displayGuiScreen(null);
            } else if (this.thePlayer.isPlayerSleeping() && this.theWorld != null) {
                this.displayGuiScreen(new GuiSleepMP());
            }
        } else if (this.currentScreen != null && this.currentScreen instanceof GuiSleepMP && !this.thePlayer.isPlayerSleeping()) {
            this.displayGuiScreen(null);
            C06227_yQ.bc(false);
        }
        if (!C05125_db.getInstance().fC().ayw() || (double)this.timer.timerSpeed == 1.0) {
            C05143_dt.w("input-tick");
            this.runInputTick();
            C05143_dt.x("input-tick");
        }
        if (this.theWorld != null) {
            if (this.thePlayer != null) {
                ++this.joinPlayerCounter;
                if (this.joinPlayerCounter == 30) {
                    this.joinPlayerCounter = 0;
                    this.theWorld.joinEntityInSurroundings(this.thePlayer);
                }
            }
            this.mcProfiler.endStartSection("gameRenderer");
            if (!this.isGamePaused) {
                C05143_dt.w("mc-update-gamerender");
                this.entityRenderer.updateRenderer();
                C05143_dt.x("mc-update-gamerender");
            }
            this.mcProfiler.endStartSection("levelRenderer");
            if (!this.isGamePaused) {
                C05143_dt.w("mc-clouds");
                this.renderGlobal.updateClouds();
                C05143_dt.x("mc-clouds");
            }
            this.mcProfiler.endStartSection("level");
            if (!this.isGamePaused) {
                C05143_dt.w("mc-update-entities");
                if (this.theWorld.getLastLightningBolt() > 0) {
                    this.theWorld.setLastLightningBolt(this.theWorld.getLastLightningBolt() - 1);
                }
                this.theWorld.updateEntities();
                C05143_dt.x("mc-update-entities");
            }
        } else if (this.entityRenderer.isShaderActive()) {
            this.entityRenderer.stopUseShader();
        }
        if (!this.isGamePaused || C04577_asJ.bbm()) {
            C05143_dt.w("mc-sound");
            this.mcMusicTicker.update();
            this.mcSoundHandler.update();
            C05143_dt.x("mc-sound");
        }
        if (this.theWorld != null) {
            if (!this.isGamePaused) {
                this.theWorld.setAllowedSpawnTypes(this.theWorld.getDifficulty() != EnumDifficulty.PEACEFUL, true);
                try {
                    C05143_dt.w("mc-world-tick");
                    this.theWorld.tick();
                    C05143_dt.x("mc-world-tick");
                }
                catch (Throwable throwable) {
                    CrashReport crashReport = CrashReport.makeCrashReport(throwable, "Exception in world tick");
                    if (this.theWorld == null) {
                        CrashReportCategory crashReportCategory = crashReport.makeCategory("Affected level");
                        crashReportCategory.addCrashSection("Problem", "Level is null!");
                    } else {
                        this.theWorld.addWorldInfoToCrashReport(crashReport);
                    }
                    throw new ReportedException(crashReport);
                }
            }
            this.mcProfiler.endStartSection("animateTick");
            if (!this.isGamePaused && this.theWorld != null) {
                C05143_dt.w("mc-void-fog");
                this.theWorld.doVoidFogParticles(MathHelper.floor_double(this.thePlayer.posX), MathHelper.floor_double(this.thePlayer.posY), MathHelper.floor_double(this.thePlayer.posZ));
                C05143_dt.x("mc-void-fog");
            }
            this.mcProfiler.endStartSection("particles");
            if (!this.isGamePaused) {
                C05143_dt.w("mc-particles");
                this.effectRenderer.updateEffects();
                C05143_dt.x("mc-particles");
            }
        } else if (this.myNetworkManager != null) {
            this.mcProfiler.endStartSection("pendingConnection");
            C05143_dt.w("mc-packets");
            this.myNetworkManager.processReceivedPackets();
            C05143_dt.x("mc-packets");
        }
        this.mcProfiler.endSection();
        this.systemTime = Minecraft.getSystemTime();
    }

    public void launchIntegratedServer(String string, String string2, WorldSettings worldSettings) {
        Object object;
        C05125_db.jE.reset();
        this.loadWorld(null);
        System.gc();
        ISaveHandler iSaveHandler = this.saveLoader.getSaveLoader(string, false);
        WorldInfo worldInfo = iSaveHandler.loadWorldInfo();
        if (worldInfo == null && worldSettings != null) {
            worldInfo = new WorldInfo(worldSettings, string);
            iSaveHandler.saveWorldInfo(worldInfo);
        }
        if (worldSettings == null) {
            worldSettings = new WorldSettings(worldInfo);
        }
        try {
            this.theIntegratedServer = new IntegratedServer(this, string, string2, worldSettings);
            this.theIntegratedServer.startServerThread();
            this.integratedServerIsRunning = true;
        }
        catch (Throwable throwable) {
            CrashReport crashReport = CrashReport.makeCrashReport(throwable, "Starting integrated server");
            CrashReportCategory crashReportCategory = crashReport.makeCategory("Starting integrated server");
            crashReportCategory.addCrashSection("Level ID", string);
            crashReportCategory.addCrashSection("Level Name", string2);
            throw new ReportedException(crashReport);
        }
        this.loadingScreen.displaySavingString(I18n.format("menu.loadingLevel", new Object[0]));
        while (!this.theIntegratedServer.serverIsInRunLoop()) {
            object = this.theIntegratedServer.getUserMessage();
            if (object != null) {
                this.loadingScreen.displayLoadingString(I18n.format((String)object, new Object[0]));
            } else {
                this.loadingScreen.displayLoadingString("");
            }
            try {
                Thread.sleep(200L);
            }
            catch (InterruptedException interruptedException) {}
        }
        C05125_db.getInstance().getActiveModProfile().passEvent(new C05216_fM());
        object = this.theIntegratedServer.getNetworkSystem().addLocalEndpoint();
        NetworkManager networkManager = NetworkManager.provideLocalClient((SocketAddress)object);
        ((C03418_aO)C05125_db.getInstance().fC().ays()).a(networkManager);
        if (C05125_db.getInstance().getActiveModProfile().getReplay().isEnabled() && C05125_db.getInstance().getActiveModProfile().getReplay().azw().booleanValue()) {
            C05125_db.getInstance().fC().stopRecording();
            C05125_db.getInstance().fC().startRecording();
        }
        networkManager.setNetHandler(new NetHandlerLoginClient(networkManager, this, null));
        networkManager.sendPacket(new C00Handshake(47, object.toString(), 0, EnumConnectionState.LOGIN));
        networkManager.sendPacket(new C00PacketLoginStart(this.getSession().getProfile()));
        this.myNetworkManager = networkManager;
    }

    public void loadWorld(WorldClient worldClient) {
        this.loadWorld(worldClient, "");
    }

    public void loadWorld(WorldClient worldClient, String string) {
        Object object;
        if (this.theWorld != null) {
            C04997_bF.d(this.theWorld);
        }
        if (this.theWorld != null) {
            BlockRedstoneTorch.toggles.remove(this.theWorld);
        }
        if (this.theWorld != null) {
            for (Entity entity : this.theWorld.loadedEntityList) {
                C06405_m.b(entity.getBadlionEntity());
            }
        }
        EntityVisibilityHooks.unloadTextures();
        C06398_f.cU(worldClient == null);
        if (worldClient == null) {
            object = this.getNetHandler();
            if (object != null) {
                ((NetHandlerPlayClient)object).cleanup();
            }
            if (this.theIntegratedServer != null && this.theIntegratedServer.isAnvilFileSet()) {
                Minecraft.reclaimMemory();
                C05125_db.getInstance().getActiveModProfile().passEvent(new C05215_fL());
                this.theIntegratedServer.setStaticInstance();
            }
            this.theIntegratedServer = null;
            this.guiAchievement.clearAchievements();
            this.entityRenderer.getMapItemRenderer().clearLoadedMaps();
        }
        if (this.loadingScreen != null) {
            this.loadingScreen.resetProgressAndMessage(string);
            this.loadingScreen.displayLoadingString("");
        }
        this.renderViewEntity = null;
        this.myNetworkManager = null;
        if (worldClient == null && this.theWorld != null) {
            this.mcResourcePackRepository.clearResourcePack();
            this.ingameGUI.resetPlayersOverlayFooterHeader();
            this.setServerData(null);
            this.integratedServerIsRunning = false;
        }
        this.mcSoundHandler.stopSounds();
        this.theWorld = worldClient;
        C05125_db.minecraft.Vc();
        if (worldClient != null) {
            this.modelManager.setAntiXray(!this.integratedServerIsRunning);
            if (this.renderGlobal != null) {
                this.renderGlobal.setWorldAndLoadRenderers(worldClient);
            }
            if (this.effectRenderer != null) {
                this.effectRenderer.clearEffects(worldClient);
            }
            if (this.thePlayer == null) {
                this.thePlayer = this.playerController.func_178892_a(worldClient, new StatFileWriter());
                this.playerController.flipPlayer(this.thePlayer);
            }
            this.thePlayer.preparePlayerToSpawn();
            worldClient.spawnEntityInWorld(this.thePlayer);
            this.thePlayer.movementInput = new MovementInputFromOptions(this.gameSettings);
            this.playerController.setPlayerCapabilities(this.thePlayer);
            this.renderViewEntity = this.thePlayer;
            C05125_db.getInstance().getActiveModProfile().getWorldEditCUI().bcc();
        } else {
            this.saveLoader.flushCache();
            object = this.thePlayer;
            if (object != null) {
                C06405_m.b(((EntityPlayer)object).getBadlionEntity());
            }
            this.thePlayer = null;
        }
        this.systemTime = 0L;
    }

    public void setDimensionAndSpawnPlayer(int n) {
        this.theWorld.setInitialSpawnLocation();
        this.theWorld.removeAllEntities();
        int n2 = 0;
        String string = null;
        if (this.thePlayer != null) {
            n2 = this.thePlayer.getEntityId();
            this.theWorld.removeEntity(this.thePlayer);
            string = this.thePlayer.getClientBrand();
        }
        this.renderViewEntity = null;
        EntityPlayerSP entityPlayerSP = this.thePlayer;
        this.thePlayer = this.playerController.func_178892_a(this.theWorld, this.thePlayer == null ? new StatFileWriter() : this.thePlayer.getStatFileWriter());
        this.thePlayer.getDataWatcher().updateWatchedObjectsFromList(entityPlayerSP.getDataWatcher().getAllWatched());
        this.thePlayer.dimension = n;
        this.renderViewEntity = this.thePlayer;
        this.thePlayer.preparePlayerToSpawn();
        this.thePlayer.setClientBrand(string);
        this.theWorld.spawnEntityInWorld(this.thePlayer);
        this.playerController.flipPlayer(this.thePlayer);
        this.thePlayer.movementInput = new MovementInputFromOptions(this.gameSettings);
        this.thePlayer.setEntityId(n2);
        this.playerController.setPlayerCapabilities(this.thePlayer);
        this.thePlayer.setReducedDebug(entityPlayerSP.hasReducedDebug());
        if (this.currentScreen instanceof GuiGameOver) {
            this.displayGuiScreen(null);
        }
    }

    public final boolean isDemo() {
        return this.isDemo;
    }

    public NetHandlerPlayClient getNetHandler() {
        return this.thePlayer != null ? this.thePlayer.sendQueue : null;
    }

    public static boolean isGuiEnabled() {
        return theMinecraft == null || !Minecraft.theMinecraft.gameSettings.hideGUI;
    }

    public static boolean isFancyGraphicsEnabled() {
        return theMinecraft != null && Minecraft.theMinecraft.gameSettings.fancyGraphics;
    }

    public static boolean isAmbientOcclusionEnabled() {
        return theMinecraft != null && Minecraft.theMinecraft.gameSettings.ambientOcclusion != 0;
    }

    private void middleClickMouse() {
        C05169_eS c05169_eS = new C05169_eS(this.gameSettings.keyBindPickBlock.getKeyCode() + 100);
        C05125_db.getInstance().getActiveModProfile().passEvent(c05169_eS);
        if (this.objectMouseOver != null) {
            Item item;
            Object object;
            Object object2;
            boolean bl = this.thePlayer.capabilities.isCreativeMode;
            int n = 0;
            boolean bl2 = false;
            TileEntity tileEntity = null;
            if (this.objectMouseOver.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK) {
                object2 = this.objectMouseOver.getBlockPos();
                object = this.theWorld.getBlockState((BlockPos)object2).getBlock();
                if (((Block)object).getMaterial() == Material.air) {
                    return;
                }
                item = ((Block)object).getItem(this.theWorld, (BlockPos)object2);
                if (item == null) {
                    return;
                }
                if (bl && GuiScreen.isCtrlKeyDown()) {
                    tileEntity = this.theWorld.getTileEntity((BlockPos)object2);
                }
                Block block = item instanceof ItemBlock && !((Block)object).isFlowerPot() ? Block.getBlockFromItem(item) : object;
                n = block.getDamageValue(this.theWorld, (BlockPos)object2);
                bl2 = item.getHasSubtypes();
            } else {
                if (this.objectMouseOver.typeOfHit != MovingObjectPosition.MovingObjectType.ENTITY || this.objectMouseOver.entityHit == null || !bl) {
                    return;
                }
                if (this.objectMouseOver.entityHit instanceof EntityPainting) {
                    item = Items.painting;
                } else if (this.objectMouseOver.entityHit instanceof EntityLeashKnot) {
                    item = Items.lead;
                } else if (this.objectMouseOver.entityHit instanceof EntityItemFrame) {
                    object2 = (EntityItemFrame)this.objectMouseOver.entityHit;
                    object = ((EntityItemFrame)object2).getDisplayedItem();
                    if (object == null) {
                        item = Items.item_frame;
                    } else {
                        item = ((ItemStack)object).getItem();
                        n = ((ItemStack)object).getMetadata();
                        bl2 = true;
                    }
                } else if (this.objectMouseOver.entityHit instanceof EntityMinecart) {
                    object2 = (EntityMinecart)this.objectMouseOver.entityHit;
                    switch (((EntityMinecart)object2).getMinecartType()) {
                        case FURNACE: {
                            item = Items.furnace_minecart;
                            break;
                        }
                        case CHEST: {
                            item = Items.chest_minecart;
                            break;
                        }
                        case TNT: {
                            item = Items.tnt_minecart;
                            break;
                        }
                        case HOPPER: {
                            item = Items.hopper_minecart;
                            break;
                        }
                        case COMMAND_BLOCK: {
                            item = Items.command_block_minecart;
                            break;
                        }
                        default: {
                            item = Items.minecart;
                            break;
                        }
                    }
                } else if (this.objectMouseOver.entityHit instanceof EntityBoat) {
                    item = Items.boat;
                } else if (this.objectMouseOver.entityHit instanceof EntityArmorStand) {
                    item = Items.armor_stand;
                } else {
                    item = Items.spawn_egg;
                    n = EntityList.getEntityID(this.objectMouseOver.entityHit);
                    bl2 = true;
                    if (!EntityList.entityEggs.containsKey(n)) {
                        return;
                    }
                }
            }
            object2 = this.thePlayer.inventory;
            if (tileEntity == null) {
                ((InventoryPlayer)object2).setCurrentItem(item, n, bl2, bl);
            } else {
                object = this.pickBlockWithNBT(item, n, tileEntity);
                ((InventoryPlayer)object2).setInventorySlotContents(((InventoryPlayer)object2).currentItem, (ItemStack)object);
            }
            if (bl) {
                int n2 = this.thePlayer.inventoryContainer.inventorySlots.size() - 9 + ((InventoryPlayer)object2).currentItem;
                this.playerController.sendSlotPacket(((InventoryPlayer)object2).getStackInSlot(((InventoryPlayer)object2).currentItem), n2);
            }
        }
    }

    private ItemStack pickBlockWithNBT(Item item, int n, TileEntity tileEntity) {
        ItemStack itemStack = new ItemStack(item, 1, n);
        NBTTagCompound nBTTagCompound = new NBTTagCompound();
        tileEntity.writeToNBT(nBTTagCompound);
        if (item == Items.skull && nBTTagCompound.hasKey("Owner")) {
            NBTTagCompound nBTTagCompound2 = nBTTagCompound.getCompoundTag("Owner");
            NBTTagCompound nBTTagCompound3 = new NBTTagCompound();
            nBTTagCompound3.setTag("SkullOwner", nBTTagCompound2);
            itemStack.setTagCompound(nBTTagCompound3);
            return itemStack;
        }
        itemStack.setTagInfo("BlockEntityTag", nBTTagCompound);
        NBTTagCompound nBTTagCompound4 = new NBTTagCompound();
        NBTTagList nBTTagList = new NBTTagList();
        nBTTagList.appendTag(new NBTTagString("(+NBT)"));
        nBTTagCompound4.setTag("Lore", nBTTagList);
        itemStack.setTagInfo("display", nBTTagCompound4);
        return itemStack;
    }

    public CrashReport addGraphicsAndWorldToCrashReport(CrashReport crashReport) {
        crashReport.getCategory().addCrashSectionCallable("Launched Version", new Callable<String>(){

            @Override
            public String call() {
                return Minecraft.this.launchedVersion;
            }

            @Override
            public /* synthetic */ Object call() {
                return this.call();
            }
        });
        crashReport.getCategory().addCrashSectionCallable("LWJGL", new Callable<String>(){

            @Override
            public String call() {
                return Sys.getVersion();
            }

            @Override
            public /* synthetic */ Object call() {
                return this.call();
            }
        });
        crashReport.getCategory().addCrashSectionCallable("OpenGL", new Callable<String>(){

            @Override
            public String call() {
                return GL11.glGetString((int)7937) + " GL version " + GL11.glGetString((int)7938) + ", " + GL11.glGetString((int)7936);
            }

            @Override
            public /* synthetic */ Object call() {
                return this.call();
            }
        });
        crashReport.getCategory().addCrashSectionCallable("GL Caps", new Callable<String>(){

            @Override
            public String call() {
                return OpenGlHelper.getLogText();
            }

            @Override
            public /* synthetic */ Object call() {
                return this.call();
            }
        });
        crashReport.getCategory().addCrashSectionCallable("Using VBOs", new Callable<String>(){

            @Override
            public String call() {
                return Minecraft.this.gameSettings.useVbo ? "Yes" : "No";
            }

            @Override
            public /* synthetic */ Object call() {
                return this.call();
            }
        });
        crashReport.getCategory().addCrashSectionCallable("Is Modded", new Callable<String>(){

            @Override
            public String call() {
                String string = ClientBrandRetriever.getClientModName();
                return !string.equals("vanilla") ? "Definitely; Client brand changed to '" + string + "'" : (Minecraft.class.getSigners() == null ? "Very likely; Jar signature invalidated" : "Probably not. Jar signature remains and client brand is untouched.");
            }

            @Override
            public /* synthetic */ Object call() {
                return this.call();
            }
        });
        crashReport.getCategory().addCrashSectionCallable("Type", new Callable<String>(){

            @Override
            public String call() {
                return "Client (map_client.txt)";
            }

            @Override
            public /* synthetic */ Object call() {
                return this.call();
            }
        });
        crashReport.getCategory().addCrashSectionCallable("Resource Packs", new Callable<String>(){

            @Override
            public String call() {
                StringBuilder stringBuilder = new StringBuilder();
                for (String string : Minecraft.this.gameSettings.resourcePacks) {
                    if (stringBuilder.length() > 0) {
                        stringBuilder.append(", ");
                    }
                    stringBuilder.append(string);
                    if (!Minecraft.this.gameSettings.incompatibleResourcePacks.contains(string)) continue;
                    stringBuilder.append(" (incompatible)");
                }
                return stringBuilder.toString();
            }

            @Override
            public /* synthetic */ Object call() {
                return this.call();
            }
        });
        crashReport.getCategory().addCrashSectionCallable("Current Language", new Callable<String>(){

            @Override
            public String call() {
                return Minecraft.this.mcLanguageManager.getCurrentLanguage().toString();
            }

            @Override
            public /* synthetic */ Object call() {
                return this.call();
            }
        });
        crashReport.getCategory().addCrashSectionCallable("Profiler Position", new Callable<String>(){

            @Override
            public String call() {
                return Minecraft.this.mcProfiler.profilingEnabled ? Minecraft.this.mcProfiler.getNameOfLastSection() : "N/A (disabled)";
            }

            @Override
            public /* synthetic */ Object call() {
                return this.call();
            }
        });
        crashReport.getCategory().addCrashSectionCallable("CPU", new Callable<String>(){

            @Override
            public String call() {
                return OpenGlHelper.getCpu();
            }

            @Override
            public /* synthetic */ Object call() {
                return this.call();
            }
        });
        if (this.theWorld != null) {
            this.theWorld.addWorldInfoToCrashReport(crashReport);
        }
        return crashReport;
    }

    public static Minecraft getMinecraft() {
        return theMinecraft;
    }

    public ListenableFuture<Object> scheduleResourcesRefresh() {
        return this.addScheduledTask(new Runnable(){

            @Override
            public void run() {
                Minecraft.this.refreshResources();
            }
        });
    }

    @Override
    public void addServerStatsToSnooper(PlayerUsageSnooper playerUsageSnooper) {
        playerUsageSnooper.addClientStat("fps", debugFPS);
        playerUsageSnooper.addClientStat("vsync_enabled", this.gameSettings.enableVsync);
        playerUsageSnooper.addClientStat("display_frequency", Display.getDisplayMode().getFrequency());
        playerUsageSnooper.addClientStat("display_type", this.fullscreen ? "fullscreen" : "windowed");
        playerUsageSnooper.addClientStat("run_time", (MinecraftServer.getCurrentTimeMillis() - playerUsageSnooper.getMinecraftStartTimeMillis()) / 60L * 1000L);
        playerUsageSnooper.addClientStat("current_action", this.getCurrentAction());
        String string = ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN ? "little" : "big";
        playerUsageSnooper.addClientStat("endianness", string);
        playerUsageSnooper.addClientStat("resource_packs", this.mcResourcePackRepository.getRepositoryEntries().size());
        int n = 0;
        for (ResourcePackRepository.Entry entry : this.mcResourcePackRepository.getRepositoryEntries()) {
            playerUsageSnooper.addClientStat("resource_pack[" + n++ + "]", entry.getResourcePackName());
        }
        if (this.theIntegratedServer != null && this.theIntegratedServer.getPlayerUsageSnooper() != null) {
            playerUsageSnooper.addClientStat("snooper_partner", this.theIntegratedServer.getPlayerUsageSnooper().getUniqueID());
        }
    }

    private String getCurrentAction() {
        return this.theIntegratedServer != null ? (this.theIntegratedServer.getPublic() ? "hosting_lan" : "singleplayer") : (this.currentServerData != null ? (this.currentServerData.isOnLAN() ? "playing_lan" : "multiplayer") : "out_of_game");
    }

    @Override
    public void addServerTypeToSnooper(PlayerUsageSnooper playerUsageSnooper) {
        playerUsageSnooper.addStatToSnooper("opengl_version", GL11.glGetString((int)7938));
        playerUsageSnooper.addStatToSnooper("opengl_vendor", GL11.glGetString((int)7936));
        playerUsageSnooper.addStatToSnooper("client_brand", ClientBrandRetriever.getClientModName());
        playerUsageSnooper.addStatToSnooper("launched_version", this.launchedVersion);
        ContextCapabilities contextCapabilities = GLContext.getCapabilities();
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_arrays_of_arrays]", contextCapabilities.GL_ARB_arrays_of_arrays);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_base_instance]", contextCapabilities.GL_ARB_base_instance);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_blend_func_extended]", contextCapabilities.GL_ARB_blend_func_extended);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_clear_buffer_object]", contextCapabilities.GL_ARB_clear_buffer_object);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_color_buffer_float]", contextCapabilities.GL_ARB_color_buffer_float);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_compatibility]", contextCapabilities.GL_ARB_compatibility);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_compressed_texture_pixel_storage]", contextCapabilities.GL_ARB_compressed_texture_pixel_storage);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_compute_shader]", contextCapabilities.GL_ARB_compute_shader);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_copy_buffer]", contextCapabilities.GL_ARB_copy_buffer);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_copy_image]", contextCapabilities.GL_ARB_copy_image);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_depth_buffer_float]", contextCapabilities.GL_ARB_depth_buffer_float);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_compute_shader]", contextCapabilities.GL_ARB_compute_shader);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_copy_buffer]", contextCapabilities.GL_ARB_copy_buffer);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_copy_image]", contextCapabilities.GL_ARB_copy_image);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_depth_buffer_float]", contextCapabilities.GL_ARB_depth_buffer_float);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_depth_clamp]", contextCapabilities.GL_ARB_depth_clamp);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_depth_texture]", contextCapabilities.GL_ARB_depth_texture);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_draw_buffers]", contextCapabilities.GL_ARB_draw_buffers);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_draw_buffers_blend]", contextCapabilities.GL_ARB_draw_buffers_blend);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_draw_elements_base_vertex]", contextCapabilities.GL_ARB_draw_elements_base_vertex);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_draw_indirect]", contextCapabilities.GL_ARB_draw_indirect);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_draw_instanced]", contextCapabilities.GL_ARB_draw_instanced);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_explicit_attrib_location]", contextCapabilities.GL_ARB_explicit_attrib_location);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_explicit_uniform_location]", contextCapabilities.GL_ARB_explicit_uniform_location);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_fragment_layer_viewport]", contextCapabilities.GL_ARB_fragment_layer_viewport);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_fragment_program]", contextCapabilities.GL_ARB_fragment_program);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_fragment_shader]", contextCapabilities.GL_ARB_fragment_shader);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_fragment_program_shadow]", contextCapabilities.GL_ARB_fragment_program_shadow);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_framebuffer_object]", contextCapabilities.GL_ARB_framebuffer_object);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_framebuffer_sRGB]", contextCapabilities.GL_ARB_framebuffer_sRGB);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_geometry_shader4]", contextCapabilities.GL_ARB_geometry_shader4);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_gpu_shader5]", contextCapabilities.GL_ARB_gpu_shader5);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_half_float_pixel]", contextCapabilities.GL_ARB_half_float_pixel);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_half_float_vertex]", contextCapabilities.GL_ARB_half_float_vertex);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_instanced_arrays]", contextCapabilities.GL_ARB_instanced_arrays);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_map_buffer_alignment]", contextCapabilities.GL_ARB_map_buffer_alignment);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_map_buffer_range]", contextCapabilities.GL_ARB_map_buffer_range);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_multisample]", contextCapabilities.GL_ARB_multisample);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_multitexture]", contextCapabilities.GL_ARB_multitexture);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_occlusion_query2]", contextCapabilities.GL_ARB_occlusion_query2);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_pixel_buffer_object]", contextCapabilities.GL_ARB_pixel_buffer_object);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_seamless_cube_map]", contextCapabilities.GL_ARB_seamless_cube_map);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_shader_objects]", contextCapabilities.GL_ARB_shader_objects);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_shader_stencil_export]", contextCapabilities.GL_ARB_shader_stencil_export);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_shader_texture_lod]", contextCapabilities.GL_ARB_shader_texture_lod);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_shadow]", contextCapabilities.GL_ARB_shadow);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_shadow_ambient]", contextCapabilities.GL_ARB_shadow_ambient);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_stencil_texturing]", contextCapabilities.GL_ARB_stencil_texturing);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_sync]", contextCapabilities.GL_ARB_sync);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_tessellation_shader]", contextCapabilities.GL_ARB_tessellation_shader);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_texture_border_clamp]", contextCapabilities.GL_ARB_texture_border_clamp);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_texture_buffer_object]", contextCapabilities.GL_ARB_texture_buffer_object);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_texture_cube_map]", contextCapabilities.GL_ARB_texture_cube_map);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_texture_cube_map_array]", contextCapabilities.GL_ARB_texture_cube_map_array);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_texture_non_power_of_two]", contextCapabilities.GL_ARB_texture_non_power_of_two);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_uniform_buffer_object]", contextCapabilities.GL_ARB_uniform_buffer_object);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_vertex_blend]", contextCapabilities.GL_ARB_vertex_blend);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_vertex_buffer_object]", contextCapabilities.GL_ARB_vertex_buffer_object);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_vertex_program]", contextCapabilities.GL_ARB_vertex_program);
        playerUsageSnooper.addStatToSnooper("gl_caps[ARB_vertex_shader]", contextCapabilities.GL_ARB_vertex_shader);
        playerUsageSnooper.addStatToSnooper("gl_caps[EXT_bindable_uniform]", contextCapabilities.GL_EXT_bindable_uniform);
        playerUsageSnooper.addStatToSnooper("gl_caps[EXT_blend_equation_separate]", contextCapabilities.GL_EXT_blend_equation_separate);
        playerUsageSnooper.addStatToSnooper("gl_caps[EXT_blend_func_separate]", contextCapabilities.GL_EXT_blend_func_separate);
        playerUsageSnooper.addStatToSnooper("gl_caps[EXT_blend_minmax]", contextCapabilities.GL_EXT_blend_minmax);
        playerUsageSnooper.addStatToSnooper("gl_caps[EXT_blend_subtract]", contextCapabilities.GL_EXT_blend_subtract);
        playerUsageSnooper.addStatToSnooper("gl_caps[EXT_draw_instanced]", contextCapabilities.GL_EXT_draw_instanced);
        playerUsageSnooper.addStatToSnooper("gl_caps[EXT_framebuffer_multisample]", contextCapabilities.GL_EXT_framebuffer_multisample);
        playerUsageSnooper.addStatToSnooper("gl_caps[EXT_framebuffer_object]", contextCapabilities.GL_EXT_framebuffer_object);
        playerUsageSnooper.addStatToSnooper("gl_caps[EXT_framebuffer_sRGB]", contextCapabilities.GL_EXT_framebuffer_sRGB);
        playerUsageSnooper.addStatToSnooper("gl_caps[EXT_geometry_shader4]", contextCapabilities.GL_EXT_geometry_shader4);
        playerUsageSnooper.addStatToSnooper("gl_caps[EXT_gpu_program_parameters]", contextCapabilities.GL_EXT_gpu_program_parameters);
        playerUsageSnooper.addStatToSnooper("gl_caps[EXT_gpu_shader4]", contextCapabilities.GL_EXT_gpu_shader4);
        playerUsageSnooper.addStatToSnooper("gl_caps[EXT_multi_draw_arrays]", contextCapabilities.GL_EXT_multi_draw_arrays);
        playerUsageSnooper.addStatToSnooper("gl_caps[EXT_packed_depth_stencil]", contextCapabilities.GL_EXT_packed_depth_stencil);
        playerUsageSnooper.addStatToSnooper("gl_caps[EXT_paletted_texture]", contextCapabilities.GL_EXT_paletted_texture);
        playerUsageSnooper.addStatToSnooper("gl_caps[EXT_rescale_normal]", contextCapabilities.GL_EXT_rescale_normal);
        playerUsageSnooper.addStatToSnooper("gl_caps[EXT_separate_shader_objects]", contextCapabilities.GL_EXT_separate_shader_objects);
        playerUsageSnooper.addStatToSnooper("gl_caps[EXT_shader_image_load_store]", contextCapabilities.GL_EXT_shader_image_load_store);
        playerUsageSnooper.addStatToSnooper("gl_caps[EXT_shadow_funcs]", contextCapabilities.GL_EXT_shadow_funcs);
        playerUsageSnooper.addStatToSnooper("gl_caps[EXT_shared_texture_palette]", contextCapabilities.GL_EXT_shared_texture_palette);
        playerUsageSnooper.addStatToSnooper("gl_caps[EXT_stencil_clear_tag]", contextCapabilities.GL_EXT_stencil_clear_tag);
        playerUsageSnooper.addStatToSnooper("gl_caps[EXT_stencil_two_side]", contextCapabilities.GL_EXT_stencil_two_side);
        playerUsageSnooper.addStatToSnooper("gl_caps[EXT_stencil_wrap]", contextCapabilities.GL_EXT_stencil_wrap);
        playerUsageSnooper.addStatToSnooper("gl_caps[EXT_texture_3d]", contextCapabilities.GL_EXT_texture_3d);
        playerUsageSnooper.addStatToSnooper("gl_caps[EXT_texture_array]", contextCapabilities.GL_EXT_texture_array);
        playerUsageSnooper.addStatToSnooper("gl_caps[EXT_texture_buffer_object]", contextCapabilities.GL_EXT_texture_buffer_object);
        playerUsageSnooper.addStatToSnooper("gl_caps[EXT_texture_integer]", contextCapabilities.GL_EXT_texture_integer);
        playerUsageSnooper.addStatToSnooper("gl_caps[EXT_texture_lod_bias]", contextCapabilities.GL_EXT_texture_lod_bias);
        playerUsageSnooper.addStatToSnooper("gl_caps[EXT_texture_sRGB]", contextCapabilities.GL_EXT_texture_sRGB);
        playerUsageSnooper.addStatToSnooper("gl_caps[EXT_vertex_shader]", contextCapabilities.GL_EXT_vertex_shader);
        playerUsageSnooper.addStatToSnooper("gl_caps[EXT_vertex_weighting]", contextCapabilities.GL_EXT_vertex_weighting);
        playerUsageSnooper.addStatToSnooper("gl_caps[gl_max_vertex_uniforms]", GL11.glGetInteger((int)35658));
        GL11.glGetError();
        playerUsageSnooper.addStatToSnooper("gl_caps[gl_max_fragment_uniforms]", GL11.glGetInteger((int)35657));
        GL11.glGetError();
        playerUsageSnooper.addStatToSnooper("gl_caps[gl_max_vertex_attribs]", GL11.glGetInteger((int)34921));
        GL11.glGetError();
        playerUsageSnooper.addStatToSnooper("gl_caps[gl_max_vertex_texture_image_units]", GL11.glGetInteger((int)35660));
        GL11.glGetError();
        playerUsageSnooper.addStatToSnooper("gl_caps[gl_max_texture_image_units]", GL11.glGetInteger((int)34930));
        GL11.glGetError();
        playerUsageSnooper.addStatToSnooper("gl_caps[gl_max_texture_image_units]", GL11.glGetInteger((int)35071));
        GL11.glGetError();
        playerUsageSnooper.addStatToSnooper("gl_max_texture_size", Minecraft.getGLMaximumTextureSize());
    }

    public static int getGLMaximumTextureSize() {
        for (int i = 16384; i > 0; i >>= 1) {
            GL11.glTexImage2D((int)32868, (int)0, (int)6408, (int)i, (int)i, (int)0, (int)6408, (int)5121, (ByteBuffer)null);
            int n = GL11.glGetTexLevelParameteri((int)32868, (int)0, (int)4096);
            if (n == 0) continue;
            return i;
        }
        return -1;
    }

    @Override
    public boolean isSnooperEnabled() {
        return this.gameSettings.snooperEnabled;
    }

    public void setServerData(ServerData serverData) {
        this.currentServerData = serverData;
    }

    public ServerData getCurrentServerData() {
        return this.currentServerData;
    }

    public boolean isIntegratedServerRunning() {
        return this.integratedServerIsRunning;
    }

    public boolean isSingleplayer() {
        return this.integratedServerIsRunning && this.theIntegratedServer != null;
    }

    public IntegratedServer getIntegratedServer() {
        return this.theIntegratedServer;
    }

    public static void stopIntegratedServer() {
        IntegratedServer integratedServer;
        if (theMinecraft != null && (integratedServer = theMinecraft.getIntegratedServer()) != null) {
            integratedServer.stopServer();
        }
    }

    public PlayerUsageSnooper getPlayerUsageSnooper() {
        return this.usageSnooper;
    }

    public static long getSystemTime() {
        return Sys.getTime() * 1000L / Sys.getTimerResolution();
    }

    public boolean isFullScreen() {
        return this.fullscreen;
    }

    public Session getSession() {
        return this.session;
    }

    public void setSession(Session session) {
        this.session = session;
    }

    public PropertyMap getTwitchDetails() {
        return this.twitchDetails;
    }

    public PropertyMap getProfileProperties() {
        if (this.profileProperties.isEmpty()) {
            GameProfile gameProfile = this.getSessionService().fillProfileProperties(this.session.getProfile(), false);
            this.profileProperties.putAll((Multimap)gameProfile.getProperties());
        }
        return this.profileProperties;
    }

    public Proxy getProxy() {
        return this.proxy;
    }

    public TextureManager getTextureManager() {
        return this.renderEngine;
    }

    public IResourceManager getResourceManager() {
        return this.mcResourceManager;
    }

    public ResourcePackRepository getResourcePackRepository() {
        return this.mcResourcePackRepository;
    }

    public LanguageManager getLanguageManager() {
        return this.mcLanguageManager;
    }

    public TextureMap getTextureMapBlocks() {
        return this.textureMapBlocks;
    }

    public boolean isJava64bit() {
        return this.jvm64bit;
    }

    public boolean isGamePaused() {
        return this.isGamePaused;
    }

    public SoundHandler getSoundHandler() {
        return this.mcSoundHandler;
    }

    public MusicTicker.MusicType getAmbientMusicType() {
        return this.thePlayer != null ? (this.thePlayer.worldObj.provider instanceof WorldProviderHell ? MusicTicker.MusicType.NETHER : (this.thePlayer.worldObj.provider instanceof WorldProviderEnd ? (BossStatus.bossName != null && BossStatus.statusBarTime > 0 ? MusicTicker.MusicType.END_BOSS : MusicTicker.MusicType.END) : (this.thePlayer.capabilities.isCreativeMode && this.thePlayer.capabilities.allowFlying ? MusicTicker.MusicType.CREATIVE : MusicTicker.MusicType.GAME))) : MusicTicker.MusicType.MENU;
    }

    public IStream getTwitchStream() {
        return this.stream;
    }

    public void dispatchKeypresses() {
        int n;
        int n2 = n = Keyboard.getEventKey() == 0 ? Keyboard.getEventCharacter() + 256 : Keyboard.getEventKey();
        if (!(n == 0 || Keyboard.isRepeatEvent() || this.currentScreen instanceof GuiControls && ((GuiControls)this.currentScreen).time > Minecraft.getSystemTime() - 20L)) {
            if (Keyboard.getEventKeyState()) {
                if (n == this.gameSettings.keyBindStreamStartStop.getKeyCode()) {
                    if (this.getTwitchStream().isBroadcasting()) {
                        this.getTwitchStream().stopBroadcasting();
                    } else if (this.getTwitchStream().isReadyToBroadcast()) {
                        this.displayGuiScreen(new GuiYesNo(new GuiYesNoCallback(){

                            @Override
                            public void confirmClicked(boolean bl, int n) {
                                if (bl) {
                                    Minecraft.this.getTwitchStream().func_152930_t();
                                }
                                Minecraft.this.displayGuiScreen(null);
                            }
                        }, I18n.format("stream.confirm_start", new Object[0]), "", 0));
                    } else if (this.getTwitchStream().func_152928_D() && this.getTwitchStream().func_152936_l()) {
                        if (this.theWorld != null) {
                            this.ingameGUI.getChatGUI().printChatMessage(new ChatComponentText("Not ready to start streaming yet!"));
                        }
                    } else {
                        GuiStreamUnavailable.func_152321_a(this.currentScreen);
                    }
                } else if (n == this.gameSettings.keyBindStreamPauseUnpause.getKeyCode()) {
                    if (this.getTwitchStream().isBroadcasting()) {
                        if (this.getTwitchStream().isPaused()) {
                            this.getTwitchStream().unpause();
                        } else {
                            this.getTwitchStream().pause();
                        }
                    }
                } else if (n == this.gameSettings.keyBindStreamCommercials.getKeyCode()) {
                    if (this.getTwitchStream().isBroadcasting()) {
                        this.getTwitchStream().requestCommercial();
                    }
                } else if (n == this.gameSettings.keyBindStreamToggleMic.getKeyCode()) {
                    this.stream.muteMicrophone(true);
                } else if (n == this.gameSettings.keyBindFullscreen.getKeyCode()) {
                    this.toggleFullscreen();
                    this.gameSettings.saveOptions();
                } else if (n == this.gameSettings.keyBindScreenshot.getKeyCode()) {
                    C03244_aKl.bDR();
                }
            } else if (n == this.gameSettings.keyBindStreamToggleMic.getKeyCode()) {
                this.stream.muteMicrophone(false);
            }
        }
    }

    public MinecraftSessionService getSessionService() {
        return this.sessionService;
    }

    public SkinManager getSkinManager() {
        return this.skinManager;
    }

    public Entity getRenderViewEntity() {
        return this.renderViewEntity;
    }

    public void setRenderViewEntity(Entity entity) {
        this.renderViewEntity = entity;
        this.entityRenderer.loadEntityShader(entity);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void clearScheduledTasks() {
        Queue<FutureTask<?>> queue = this.scheduledTasks;
        synchronized (queue) {
            this.scheduledTasks.clear();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public <V> ListenableFuture<V> addScheduledTask(Callable<V> callable) {
        Validate.notNull(callable);
        if (!this.isCallingFromMinecraftThread()) {
            ListenableFutureTask listenableFutureTask = ListenableFutureTask.create(callable);
            Queue<FutureTask<?>> queue = this.scheduledTasks;
            synchronized (queue) {
                this.scheduledTasks.add((FutureTask<?>)listenableFutureTask);
                return listenableFutureTask;
            }
        }
        try {
            return Futures.immediateFuture(callable.call());
        }
        catch (Exception exception) {
            return Futures.immediateFailedCheckedFuture((Exception)exception);
        }
    }

    @Override
    public ListenableFuture<Object> addScheduledTask(Runnable runnable) {
        Validate.notNull((Object)runnable);
        return this.addScheduledTask(Executors.callable(runnable));
    }

    @Override
    public boolean isCallingFromMinecraftThread() {
        return Thread.currentThread() == this.mcThread;
    }

    public BlockRendererDispatcher getBlockRendererDispatcher() {
        return this.blockRenderDispatcher;
    }

    public RenderManager getRenderManager() {
        return this.renderManager;
    }

    public RenderItem getRenderItem() {
        return this.renderItem;
    }

    public ItemRenderer getItemRenderer() {
        return this.itemRenderer;
    }

    public static int getDebugFPS() {
        return debugFPS;
    }

    public FrameTimer getFrameTimer() {
        return this.frameTimer;
    }

    public static Map<String, String> getSessionInfo() {
        HashMap hashMap = Maps.newHashMap();
        hashMap.put("X-Minecraft-Username", Minecraft.getMinecraft().getSession().getUsername());
        hashMap.put("X-Minecraft-UUID", Minecraft.getMinecraft().getSession().getPlayerID());
        hashMap.put("X-Minecraft-Version", "1.8.9");
        return hashMap;
    }

    public boolean isConnectedToRealms() {
        return this.connectedToRealms;
    }

    public void setConnectedToRealms(boolean bl) {
        this.connectedToRealms = bl;
    }

    public C03443_aOY getLoadingScreenManager() {
        return this.loadingScreenManager;
    }

    public static void reclaimMemory() {
        for (RenderChunk renderChunk : Minecraft.getMinecraft().renderGlobal.viewFrustum.renderChunks) {
            renderChunk.deleteGlResources();
        }
    }

    static {
        SERVER_VIEW_DISTANCE = -1;
    }
}

