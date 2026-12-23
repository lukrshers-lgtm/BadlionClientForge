/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.Unpooled
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.logging.log4j.LogManager
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  org.lwjgl.Sys
 *  org.lwjgl.input.Keyboard
 *  org.lwjgl.input.Mouse
 *  org.lwjgl.opengl.Display
 *  org.lwjgl.opengl.DisplayMode
 */
package net.badlion.a;

import io.netty.buffer.Unpooled;
import java.io.File;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02360_UC;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02368_UK;
import net.badlion.a.C02370_UM;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02402_Us;
import net.badlion.a.C02412_VB;
import net.badlion.a.C02413_VC;
import net.badlion.a.C02414_VD;
import net.badlion.a.C02417_VG;
import net.badlion.a.C02420_VJ;
import net.badlion.a.C02423_VM;
import net.badlion.a.C02424_VN;
import net.badlion.a.C02431_VU;
import net.badlion.a.C02432_VV;
import net.badlion.a.C02433_VW;
import net.badlion.a.C02440_Vd;
import net.badlion.a.C02443_Vg;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02453_Vq;
import net.badlion.a.C02454_Vr;
import net.badlion.a.C02457_Vu;
import net.badlion.a.C02458_Vv;
import net.badlion.a.C02459_Vw;
import net.badlion.a.C02460_Vx;
import net.badlion.a.C02461_Vy;
import net.badlion.a.C02462_Vz;
import net.badlion.a.C02466_WC;
import net.badlion.a.C02467_WD;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02477_WN;
import net.badlion.a.C02494_We;
import net.badlion.a.C02503_Wn;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C02519_XC;
import net.badlion.a.C02528_XL;
import net.badlion.a.C02535_XS;
import net.badlion.a.C02538_XV;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02551_Xi;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C02566_Xx;
import net.badlion.a.C02598_Yc;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02601_Yf;
import net.badlion.a.C02602_Yg;
import net.badlion.a.C02709_aAg;
import net.badlion.a.C02710_aAh;
import net.badlion.a.C02927_aEm;
import net.badlion.a.C03198_aJs;
import net.badlion.a.C03199_aJt;
import net.badlion.a.C03200_aJu;
import net.badlion.a.C03425_aOG;
import net.badlion.a.C03426_aOH;
import net.badlion.a.C03431_aOM;
import net.badlion.a.C03440_aOV;
import net.badlion.a.C03442_aOX;
import net.badlion.a.C03458_aOn;
import net.badlion.a.C03462_aOr;
import net.badlion.a.C03472_aPA;
import net.badlion.a.C03473_aPB;
import net.badlion.a.C03480_aPI;
import net.badlion.a.C03486_aPO;
import net.badlion.a.C03489_aPR;
import net.badlion.a.C03491_aPT;
import net.badlion.a.C03492_aPU;
import net.badlion.a.C03498_aPa;
import net.badlion.a.C03499_aPb;
import net.badlion.a.C03500_aPc;
import net.badlion.a.C03501_aPd;
import net.badlion.a.C03502_aPe;
import net.badlion.a.C03507_aPj;
import net.badlion.a.C03509_aPl;
import net.badlion.a.C03510_aPm;
import net.badlion.a.C03512_aPo;
import net.badlion.a.C03520_aPw;
import net.badlion.a.C03521_aPx;
import net.badlion.a.C03525_aQA;
import net.badlion.a.C03527_aQC;
import net.badlion.a.C03528_aQD;
import net.badlion.a.C03530_aQF;
import net.badlion.a.C03532_aQH;
import net.badlion.a.C03535_aQK;
import net.badlion.a.C03553_aQc;
import net.badlion.a.C03554_aQd;
import net.badlion.a.C03566_aQp;
import net.badlion.a.C03571_aQu;
import net.badlion.a.C03897_afS;
import net.badlion.a.C04009_ahY;
import net.badlion.a.C04577_asJ;
import net.badlion.a.C04583_asP;
import net.badlion.a.C04997_bF;
import net.badlion.a.C05125_db;
import net.badlion.a.C05743_pJ;
import net.badlion.a.C06227_yQ;
import net.badlion.clientcommon.util.C07036_ck;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.gui.GuiCreateWorld;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiYesNo;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.network.OldServerPinger;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.LanguageManager;
import net.minecraft.client.resources.model.ModelBakery;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.client.C17PacketCustomPayload;
import net.minecraft.realms.RealmsBridge;
import net.minecraft.server.integrated.IntegratedServer;
import net.minecraft.util.ChatAllowedCharacters;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Session;
import net.minecraft.world.WorldSettings;
import net.minecraft.world.WorldType;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.Sys;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.DisplayMode;

public class C03457_aOm
implements C02402_Us {
    private Minecraft minecraft;
    private C02461_Vy cTq;
    private C02413_VC cTr;
    public C02467_WD cTs;
    private C02423_VM rI;
    private C02519_XC cTt;
    private GuiScreen cTu = null;
    private C02508_Ws cTv = null;
    private C02503_Wn cTw;
    private C03442_aOX cTx;
    private C03480_aPI cTy;
    private C03431_aOM cTz;
    private C03426_aOH cTA;
    private C03512_aPo cTB = null;
    private C02462_Vz cTC;
    private C02432_VV cTD;
    private C02599_Yd qA;
    private C02460_Vx cTE;
    private C02458_Vv cTF;
    private C03440_aOV cTG;
    private C02927_aEm ctd;
    private C02424_VN cTH;
    private C02601_Yf bKM;
    private C02433_VW cTI;
    private C02528_XL cTJ;
    private C02412_VB cTK;
    private C02459_Vw cTL;
    private final OldServerPinger cTM = new OldServerPinger();
    private ResourceLocation cTN = new ResourceLocation("badlion.spray");
    private ResourceLocation cTO = new ResourceLocation("badlion.marker");
    private ResourceLocation cTP = new ResourceLocation("note.bass");
    private ResourceLocation cTQ = new ResourceLocation("random.orb");
    private ResourceLocation cTR = new ResourceLocation("random.levelup");
    private ResourceLocation cTS = new ResourceLocation("liquid.lavapop");

    public C03457_aOm(Minecraft minecraft) {
        this.minecraft = minecraft;
        this.rI = new C03520_aPw(this.minecraft.getSession());
        this.cTt = new C03528_aQD(this.minecraft.getTimer());
        this.cTJ = new C03527_aQC();
        this.cTL = new C03499_aPb();
    }

    @Override
    public boolean UD() {
        return this.minecraft.isFullScreen();
    }

    @Override
    public File UF() {
        return this.minecraft.mcDataDir;
    }

    @Override
    public int UG() {
        return this.minecraft.displayWidth;
    }

    @Override
    public int UH() {
        return this.minecraft.displayHeight;
    }

    @Override
    public int UI() {
        return this.minecraft.displayWidth;
    }

    @Override
    public int UJ() {
        return this.minecraft.displayHeight;
    }

    @Override
    public int UK() {
        return new ScaledResolution(this.minecraft).getScaledWidth();
    }

    @Override
    public int UL() {
        return new ScaledResolution(this.minecraft).getScaledHeight();
    }

    @Override
    public C02467_WD getGameSettings() {
        if (this.cTs == null) {
            this.cTs = new C03554_aQd(this.minecraft.gameSettings);
        }
        return this.cTs;
    }

    @Override
    public C02423_VM lT() {
        return this.rI;
    }

    @Override
    public void e(C02423_VM c02423_VM) {
        this.rI = c02423_VM;
        this.minecraft.setSession((Session)c02423_VM.adw());
    }

    @Override
    public int UM() {
        return Minecraft.getDebugFPS();
    }

    @Override
    public C02413_VC UN() {
        if (this.cTr == null) {
            this.cTr = new C03509_aPl(this.minecraft.getTextureManager());
        }
        return this.cTr;
    }

    @Override
    public C02477_WN dG(String string) {
        return new C03566_aQp(string);
    }

    @Override
    public C02461_Vy UO() {
        if (this.cTq == null) {
            this.cTq = new C03501_aPd(this.minecraft.getResourceManager());
        }
        return this.cTq;
    }

    @Override
    public C02457_Vu UP() {
        if (this.cTx == null) {
            this.cTx = new C03442_aOX(this.minecraft.fontRendererObj);
        }
        return this.cTx;
    }

    @Override
    public C02374_UQ UQ() {
        if (this.minecraft.thePlayer == null) {
            return null;
        }
        return this.minecraft.thePlayer.getBadlionEntity();
    }

    @Override
    public C02374_UQ UR() {
        IntegratedServer integratedServer = this.minecraft.getIntegratedServer();
        if (integratedServer == null) {
            return null;
        }
        if (this.minecraft.thePlayer == null) {
            return null;
        }
        EntityPlayerMP entityPlayerMP = integratedServer.getConfigurationManager().getPlayerByUUID(this.minecraft.thePlayer.getUniqueID());
        return entityPlayerMP == null ? null : entityPlayerMP.getBadlionEntity();
    }

    @Override
    public C02519_XC US() {
        return this.cTt;
    }

    @Override
    public C02508_Ws UT() {
        if (this.minecraft.currentScreen == null) {
            return null;
        }
        if (!this.minecraft.currentScreen.equals(this.cTu)) {
            this.cTu = this.minecraft.currentScreen;
            this.cTv = this.minecraft.currentScreen instanceof C03489_aPR ? (C02508_Ws)((Object)this.minecraft.currentScreen) : new C03491_aPT(this.minecraft.currentScreen);
        }
        return this.cTv;
    }

    @Override
    public void k(C02508_Ws c02508_Ws) {
        if (c02508_Ws == null) {
            this.minecraft.displayGuiScreen(null);
        } else if (c02508_Ws instanceof C03489_aPR) {
            this.minecraft.displayGuiScreen((GuiScreen)((Object)c02508_Ws));
        } else {
            this.minecraft.displayGuiScreen(((C03491_aPT)c02508_Ws).bJx());
        }
    }

    @Override
    public boolean isUnicode() {
        return this.minecraft.isUnicode();
    }

    @Override
    public C02566_Xx UV() {
        if (this.minecraft.objectMouseOver == null) {
            return null;
        }
        return new C03525_aQA(this.minecraft.objectMouseOver);
    }

    @Override
    public C02503_Wn UU() {
        if (this.cTw == null) {
            this.cTw = new C03486_aPO(this.minecraft.ingameGUI);
        }
        return this.cTw;
    }

    public C03480_aPI bJd() {
        if (this.cTy == null) {
            this.cTy = new C03480_aPI(this.minecraft.getRenderItem());
        }
        return this.cTy;
    }

    public C03431_aOM bJe() {
        if (this.cTz == null) {
            this.cTz = new C03431_aOM(this.minecraft);
        }
        return this.cTz;
    }

    @Override
    public C02440_Vd UY() {
        if (this.cTA == null) {
            this.cTA = new C03426_aOH(this.minecraft);
        }
        return this.cTA;
    }

    @Override
    public C02417_VG UZ() {
        if (this.minecraft.getNetHandler() == null) {
            return null;
        }
        if (this.cTB == null || !this.minecraft.getNetHandler().equals(this.cTB.bJo())) {
            this.cTB = new C03512_aPo(this.minecraft.getNetHandler());
        }
        return this.cTB;
    }

    @Override
    public C02462_Vz Va() {
        if (this.cTC == null) {
            this.cTC = new C03502_aPe(this.minecraft.getResourcePackRepository());
        }
        return this.cTC;
    }

    @Override
    public C02432_VV Vb() {
        if (this.cTD == null) {
            this.cTD = new C03472_aPA(this.minecraft.entityRenderer);
        }
        return this.cTD;
    }

    @Override
    public String d(String string, Object ... objectArray) {
        return I18n.format(string, objectArray);
    }

    @Override
    public boolean dH(String string) {
        return LanguageManager.currentLocale.has(string);
    }

    @Override
    public C02599_Yd kA() {
        return this.qA;
    }

    @Override
    public void Vc() {
        WorldClient worldClient = this.minecraft.theWorld;
        if (worldClient == null) {
            this.qA = null;
        } else {
            this.qA = new C03532_aQH(worldClient);
            C04997_bF.onLoad(worldClient);
        }
    }

    @Override
    public C02460_Vx getRenderManager() {
        if (this.cTE == null) {
            this.cTE = new C03500_aPc(this.minecraft.getRenderManager());
        }
        return this.cTE;
    }

    @Override
    public C02431_VU Vd() {
        throw new IllegalStateException("BlockRenderDispatcher not yet implemented in 1.8.9!");
    }

    @Override
    public long Ve() {
        return Minecraft.getSystemTime();
    }

    @Override
    public C02458_Vv Vf() {
        if (this.cTF == null) {
            this.cTF = new C03498_aPa();
        }
        return this.cTF;
    }

    @Override
    public boolean Vg() {
        return this.minecraft.getRenderViewEntity() instanceof EntityPlayer;
    }

    @Override
    public void Vh() {
        this.minecraft.renderGlobal.loadRenderers();
    }

    @Override
    public void Vi() {
        this.minecraft.refreshResources();
    }

    @Override
    public void a(C02710_aAh c02710_aAh) {
        try {
            IResourceManager iResourceManager = this.minecraft.getResourceManager();
            if (c02710_aAh.a(C02709_aAg.MODEL_BAKERY)) {
                this.minecraft.modelManager.onResourceManagerReload(iResourceManager);
            } else if (c02710_aAh.a(C02709_aAg.TEXTURE_MAP)) {
                ModelBakery modelBakery = this.minecraft.modelManager.modelBakery;
                modelBakery.loadSprites();
                modelBakery.bakeItemModels();
                modelBakery.bakeBlockModels();
            }
        }
        catch (Exception exception) {
            LogManager.getLogger().error("Caught exception while reloading resources", (Throwable)exception);
            this.minecraft.refreshResources();
        }
    }

    @Override
    public void shutdown() {
        this.minecraft.shutdown();
    }

    @Override
    public boolean Vj() {
        return this.minecraft.inGameHasFocus;
    }

    @Override
    public C02367_UJ Vk() {
        return this.minecraft.getRenderViewEntity().getBadlionEntity();
    }

    @Override
    public void d(C02367_UJ c02367_UJ) {
        this.minecraft.setRenderViewEntity(((C03462_aOr)c02367_UJ).bJf());
        C03897_afS c03897_afS = C05125_db.getInstance().fC();
        if (c03897_afS.ayw()) {
            for (Entity entity : this.minecraft.theWorld.loadedEntityList) {
                if (!(entity instanceof C04009_ahY)) continue;
                entity.getDataWatcher().updateObject(10, ((C03462_aOr)c02367_UJ).bJf().getDataWatcher().getWatchableObjectByte(10));
                break;
            }
        }
    }

    @Override
    public void Vl() {
        this.minecraft.renderGlobal.setDisplayListEntitiesDirty();
    }

    @Override
    public C02454_Vr Vm() {
        if (this.cTG == null) {
            this.cTG = new C03440_aOV();
        }
        return this.cTG;
    }

    @Override
    public void UE() {
        this.minecraft.toggleFullscreen();
    }

    @Override
    public String Vn() {
        return this.minecraft.renderGlobal.getDebugInfoRenders().split("D:")[0];
    }

    @Override
    public File Vo() {
        return this.minecraft.fileAssets;
    }

    @Override
    public int kY() {
        return Mouse.getX();
    }

    @Override
    public int kZ() {
        return Mouse.getY();
    }

    @Override
    public boolean cG(int n) {
        return Mouse.isButtonDown((int)n);
    }

    @Override
    public boolean isKeyDown(int n) {
        if (n > 255) {
            return false;
        }
        return n < 0 ? Mouse.isButtonDown((int)(n + 100)) : Keyboard.isKeyDown((int)n);
    }

    @Override
    public String getKeyName(int n) {
        if (n < 0) {
            if ((n += 100) == 0) {
                return C01883_LC.b("Left Click", new Object[0]);
            }
            if (n == 1) {
                return C01883_LC.b("Right Click", new Object[0]);
            }
            if (n == 2) {
                return C01883_LC.b("Middle Click", new Object[0]);
            }
            return C01883_LC.b("Mouse {0}", n + 1);
        }
        if (n > 255) {
            return "Invalid Key";
        }
        String string = Keyboard.getKeyName((int)n);
        String string2 = C02565_Xw.KEYNAME_TO_KEYCHAR.get(string);
        return string2 == null ? string : string2;
    }

    @Override
    public void dw(boolean bl) {
        Keyboard.enableRepeatEvents((boolean)bl);
    }

    @Override
    public void setCursorPosition(int n, int n2) {
        Mouse.setCursorPosition((int)n, (int)n2);
    }

    @Override
    public int Vp() {
        return Mouse.getEventDWheel();
    }

    @Override
    public void dI(String string) {
        try {
            Class<?> clazz = Class.forName("java.awt.Desktop");
            Object object = clazz.getMethod("getDesktop", new Class[0]).invoke(null, new Object[0]);
            clazz.getMethod("browse", URI.class).invoke(object, new URI(string));
        }
        catch (Throwable throwable) {
            LogManager.getLogger().info("Error:" + throwable.getMessage());
        }
    }

    @Override
    public void b(URI uRI) {
        try {
            Class<?> clazz = Class.forName("java.awt.Desktop");
            Object object = clazz.getMethod("getDesktop", new Class[0]).invoke(null, new Object[0]);
            clazz.getMethod("browse", URI.class).invoke(object, uRI);
        }
        catch (Throwable throwable) {
            LogManager.getLogger().info("Error:" + throwable.getMessage());
        }
    }

    @Override
    public void k(File file) {
        String string = file.getAbsolutePath();
        if (C02535_XS.akl() == C02535_XS.N03415_a.OSX) {
            try {
                LogManager.getLogger().info(string);
                Runtime.getRuntime().exec(new String[]{"/usr/bin/open", string});
                return;
            }
            catch (IOException iOException) {
                LogManager.getLogger().error("Couldn't open file", (Throwable)iOException);
            }
        } else if (C02535_XS.akl() == C02535_XS.N03415_a.WINDOWS) {
            String string2 = String.format(Locale.ROOT, "cmd.exe /C start \"Open file\" \"%s\"", string);
            try {
                Runtime.getRuntime().exec(string2);
                return;
            }
            catch (IOException iOException) {
                LogManager.getLogger().error("Couldn't open file", (Throwable)iOException);
            }
        }
        boolean bl = false;
        try {
            Class<?> clazz = Class.forName("java.awt.Desktop");
            Object object = clazz.getMethod("getDesktop", new Class[0]).invoke(null, new Object[0]);
            clazz.getMethod("browse", URI.class).invoke(object, file.toURI());
        }
        catch (Throwable throwable) {
            LogManager.getLogger().error("Couldn't open link", throwable);
            bl = true;
        }
        if (bl) {
            LogManager.getLogger().info("Opening via system class!");
            Sys.openURL((String)("file://" + string));
        }
    }

    @Override
    public C02424_VN Vq() {
        if (this.cTH == null) {
            this.cTH = new C03521_aPx();
        }
        return this.cTH;
    }

    @Override
    public C02598_Yc Vr() {
        throw new UnsupportedOperationException("Templates are a 1.12+ feature");
    }

    @Override
    public C02601_Yf Vs() {
        if (this.bKM == null) {
            this.bKM = new C03535_aQK();
        }
        return this.bKM;
    }

    @Override
    public boolean Vt() {
        return this.minecraft.isGamePaused();
    }

    @Override
    public boolean Vu() {
        return this.minecraft.isSingleplayer();
    }

    @Override
    public boolean Vv() {
        return this.Vu() && this.minecraft.getIntegratedServer().getPublic();
    }

    @Override
    public void a(String string, String string2, String string3, String string4, C02551_Xi c02551_Xi) {
        this.minecraft.displayGuiScreen(new GuiYesNo(new C03458_aOn(this, c02551_Xi), string, "", string3, string4, 0));
    }

    @Override
    public C02433_VW Vw() {
        if (this.cTI == null) {
            this.cTI = new C03473_aPB(this.minecraft.getFramebuffer());
        }
        return this.cTI;
    }

    @Override
    public C02528_XL Vx() {
        return this.cTJ;
    }

    @Override
    public void frameResize(int n, int n2) {
        this.minecraft.frameResize(n, n2);
    }

    @Override
    public void frameReset() {
        this.minecraft.frameReset();
    }

    @Override
    public void tick() {
        try {
            this.minecraft.runTick();
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    @Override
    public void cT(boolean bl) {
        this.minecraft.isGamePaused = bl;
    }

    @Override
    public C02412_VB Vy() {
        if (this.cTK == null) {
            this.cTK = new C03507_aPj(this.minecraft.getSkinManager());
        }
        return this.cTK;
    }

    @Override
    public void n(float f2, float f3, float f4) {
        this.minecraft.getSoundHandler().playSound(new PositionedSoundRecord(this.cTN, 1.0f, 1.0f, f2, f3, f4));
    }

    @Override
    public void o(float f2, float f3, float f4) {
        this.minecraft.getSoundHandler().playSound(new PositionedSoundRecord(this.cTO, 1.0f, 1.0f, f2, f3, f4));
    }

    @Override
    public void a(C02474_WK c02474_WK, float f2) {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        PositionedSoundRecord positionedSoundRecord = new PositionedSoundRecord((ResourceLocation)c02474_WK.getResourceLocation(), f2, 1.0f, (float)c02374_UQ.lO(), (float)c02374_UQ.lP(), (float)c02374_UQ.lQ());
        this.minecraft.getSoundHandler().playSound(positionedSoundRecord);
        if (C04577_asJ.bXB) {
            C04577_asJ.bXA.put((Object)c02474_WK, (Object)positionedSoundRecord);
            C04577_asJ.bXB = false;
        }
    }

    @Override
    public void a(C02474_WK c02474_WK, float f2, float f3, float f4, float f5, float f6) {
        PositionedSoundRecord positionedSoundRecord = new PositionedSoundRecord((ResourceLocation)c02474_WK.getResourceLocation(), f2, f3, f4, f5, f6);
        this.minecraft.getSoundHandler().playSound(positionedSoundRecord);
    }

    @Override
    public boolean b(C02474_WK c02474_WK, float f2) {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        Object object = C04577_asJ.bXA.getIfPresent((Object)c02474_WK);
        ISound iSound = null;
        iSound = object instanceof ISound ? (ISound)object : new PositionedSoundRecord((ResourceLocation)c02474_WK.getResourceLocation(), f2, 1.0f, (float)c02374_UQ.lO(), (float)c02374_UQ.lP(), (float)c02374_UQ.lQ());
        return this.minecraft.getSoundHandler().isSoundPlaying(iSound);
    }

    @Override
    public void c(C02474_WK c02474_WK, float f2) {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        Object object = C04577_asJ.bXA.getIfPresent((Object)c02474_WK);
        ISound iSound = null;
        if (object instanceof ISound) {
            iSound = (ISound)object;
            try {
                C04577_asJ.bXA.invalidate((Object)c02474_WK);
            }
            catch (Exception exception) {}
        } else {
            iSound = new PositionedSoundRecord((ResourceLocation)c02474_WK.getResourceLocation(), f2, 1.0f, (float)c02374_UQ.lO(), (float)c02374_UQ.lP(), (float)c02374_UQ.lQ());
        }
        this.minecraft.getSoundHandler().stopSound(iSound);
    }

    @Override
    public void a(C07036_ck c07036_ck, float f2) {
        ResourceLocation resourceLocation = null;
        switch (c07036_ck) {
            case BASS: {
                resourceLocation = this.cTP;
                break;
            }
            case XP_ORB: {
                resourceLocation = this.cTQ;
                break;
            }
            case LAVADROP: {
                resourceLocation = this.cTS;
                break;
            }
            case LVLUP: {
                resourceLocation = this.cTR;
                break;
            }
            case CREEPER_PRIMED: {
                resourceLocation = new ResourceLocation("creeper.primed");
            }
        }
        if (resourceLocation != null) {
            this.minecraft.getSoundHandler().playSound(PositionedSoundRecord.create(resourceLocation, f2));
        }
    }

    @Override
    public void q(Runnable runnable) {
        if (this.minecraft.isCallingFromMinecraftThread()) {
            runnable.run();
        } else {
            C05125_db.jp.m(runnable);
        }
    }

    @Override
    public String Vz() {
        NetHandlerPlayClient netHandlerPlayClient = this.minecraft.getNetHandler();
        if (netHandlerPlayClient != null && netHandlerPlayClient.getNetworkManager().isChannelOpen()) {
            IntegratedServer integratedServer = this.minecraft.getIntegratedServer();
            if (integratedServer != null && !integratedServer.getPublic()) {
                return C01883_LC.b("Singleplayer", new Object[0]);
            }
            if (this.minecraft.isConnectedToRealms()) {
                return C01883_LC.b("Realms", new Object[0]);
            }
            ServerData serverData = this.minecraft.getCurrentServerData();
            if (!(integratedServer != null || serverData != null && serverData.isOnLAN())) {
                return serverData == null ? C01883_LC.b("Unknown", new Object[0]) : serverData.serverIP;
            }
            return C01883_LC.b("LAN", new Object[0]);
        }
        return C01883_LC.b("Not Connected", new Object[0]);
    }

    @Override
    public int VA() {
        NetHandlerPlayClient netHandlerPlayClient = this.minecraft.getNetHandler();
        if (netHandlerPlayClient != null && netHandlerPlayClient.getNetworkManager().isChannelOpen()) {
            IntegratedServer integratedServer = this.minecraft.getIntegratedServer();
            if (integratedServer != null && !integratedServer.getPublic()) {
                return 1;
            }
            if (this.minecraft.isConnectedToRealms()) {
                return 0;
            }
            ServerData serverData = this.minecraft.getCurrentServerData();
            if (!(integratedServer != null || serverData != null && serverData.isOnLAN())) {
                try {
                    this.cTM.ping(serverData);
                }
                catch (UnknownHostException unknownHostException) {
                    unknownHostException.printStackTrace();
                }
                int n = Integer.parseInt(EnumChatFormatting.getTextWithoutFormattingCodes(serverData.populationInfo).split("/")[0]);
                return serverData == null ? 0 : n;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public void dx(boolean bl) {
    }

    @Override
    public boolean isMainThread() {
        return this.minecraft.isCallingFromMinecraftThread();
    }

    @Override
    public C02414_VD a(C02541_XY c02541_XY, C02599_Yd c02599_Yd, C02554_Xl c02554_Xl) {
        return new C03510_aPm(this.minecraft.getBlockRendererDispatcher().getModelFromBlockState(((C03530_aQF)c02541_XY).bJM(), ((C03532_aQH)c02599_Yd).bJO(), ((C03571_aQu)c02554_Xl).bJH()));
    }

    @Override
    public C02459_Vw VB() {
        return this.cTL;
    }

    @Override
    public void a(String string, String string2, Object object, C03199_aJt c03199_aJt, C03200_aJu c03200_aJu, C03198_aJs c03198_aJs, boolean bl, boolean bl2, boolean bl3) {
        Minecraft minecraft = Minecraft.getMinecraft();
        boolean bl4 = c03199_aJt == C03199_aJt.HARDCORE;
        long l = new Random().nextLong();
        String string3 = string2;
        if (!StringUtils.isEmpty((CharSequence)string3)) {
            try {
                long l2 = Long.parseLong(string3);
                if (l2 != 0L) {
                    l = l2;
                }
            }
            catch (NumberFormatException numberFormatException) {
                l = string3.hashCode();
            }
        }
        WorldSettings.GameType gameType = c03199_aJt == C03199_aJt.HARDCORE ? WorldSettings.GameType.SURVIVAL : WorldSettings.GameType.valueOf(c03199_aJt.name());
        WorldSettings worldSettings = new WorldSettings(l, gameType, bl, c03199_aJt == C03199_aJt.HARDCORE, WorldType.parseWorldType(c03200_aJu.getMcName()));
        worldSettings.setWorldName(object == null ? string : (String)object);
        if (bl2 && !bl4) {
            worldSettings.enableBonusChest();
        }
        if (bl3 && !bl4) {
            worldSettings.enableCommands();
        }
        minecraft.displayGuiScreen(null);
        minecraft.launchIntegratedServer(this.dJ(string), string.trim(), worldSettings);
    }

    @Override
    public String dJ(String string) {
        String string2 = string.trim();
        for (char c2 : ChatAllowedCharacters.allowedCharactersArray) {
            string2 = string2.replace(c2, '_');
        }
        if (StringUtils.isEmpty((CharSequence)string2)) {
            string2 = "World";
        }
        string2 = GuiCreateWorld.getUncollidingSaveDirName(Minecraft.getMinecraft().getSaveLoader(), string2);
        return string2;
    }

    @Override
    public void VC() {
        Minecraft minecraft = Minecraft.getMinecraft();
        boolean bl = minecraft.isIntegratedServerRunning();
        boolean bl2 = minecraft.isConnectedToRealms();
        minecraft.theWorld.sendQuittingDisconnectingPacket();
        minecraft.loadWorld(null);
        if (bl) {
            minecraft.displayGuiScreen(new C03492_aPU(C06227_yQ.Aj()));
        } else if (bl2) {
            RealmsBridge realmsBridge = new RealmsBridge();
            realmsBridge.switchToRealms(new C03492_aPU(C06227_yQ.Aj()));
        } else {
            minecraft.displayGuiScreen(new C03492_aPU(C05743_pJ.class));
        }
    }

    @Override
    public boolean VD() {
        return false;
    }

    @Override
    public void cH(int n) {
        this.minecraft.playerController.windowClick(this.minecraft.thePlayer.openContainer.windowId, n, 0, 0, this.minecraft.thePlayer);
    }

    @Override
    public void b(String string, byte[] byArray) {
        NetHandlerPlayClient netHandlerPlayClient = this.minecraft.getNetHandler();
        if (netHandlerPlayClient != null) {
            PacketBuffer packetBuffer = new PacketBuffer(Unpooled.buffer());
            packetBuffer.writeBytes(byArray);
            netHandlerPlayClient.addToSendQueue(new C17PacketCustomPayload(string, packetBuffer));
        }
    }

    @Override
    public void k(String string, String string2) {
        this.b(string, string2.getBytes(StandardCharsets.UTF_8));
    }

    @Override
    public C02370_UM VE() {
        return null;
    }

    @Override
    public C02453_Vq<GuiScreen> VF() {
        return this.minecraft.getLoadingScreenManager();
    }

    @Override
    public void VG() {
        this.minecraft.getSoundHandler().playSound(PositionedSoundRecord.create(new ResourceLocation("gui.button.press"), 1.0f));
    }

    @Override
    public Collection<C02368_UK> VH() {
        ArrayList<C02368_UK> arrayList = new ArrayList<C02368_UK>();
        List<EntityFX>[][] listArray = this.minecraft.effectRenderer.fxLayers;
        int n = listArray.length;
        for (int i = 0; i < n; ++i) {
            List<EntityFX>[] listArray2;
            for (List<EntityFX> list : listArray2 = listArray[i]) {
                for (int j = 0; j < list.size(); ++j) {
                    EntityFX entityFX = list.get(j);
                    if (entityFX == null) continue;
                    arrayList.add(entityFX.getBadlionEntity());
                }
            }
        }
        return arrayList;
    }

    @Override
    public boolean VI() {
        return this.minecraft.playerController.getCurrentGameType() == WorldSettings.GameType.SURVIVAL;
    }

    @Override
    public int VJ() {
        return this.minecraft.mouseHelper.deltaX;
    }

    @Override
    public int VK() {
        return this.minecraft.mouseHelper.deltaY;
    }

    @Override
    public int getProtocolVersion() {
        return 47;
    }

    @Override
    public String getVersionName() {
        return "1.8.9";
    }

    @Override
    public InetSocketAddress j(String string, int n) {
        return null;
    }

    @Override
    public String VL() {
        IntegratedServer integratedServer = this.minecraft.getIntegratedServer();
        if (integratedServer == null) {
            return null;
        }
        return integratedServer.getFolderName();
    }

    @Override
    public C02420_VJ VM() {
        PlayerControllerMP playerControllerMP = this.minecraft.playerController;
        return playerControllerMP == null ? null : playerControllerMP.badlionController;
    }

    @Override
    public C02360_UC VN() {
        throw new IllegalStateException("Datapack manager is not implemented in this version.");
    }

    @Override
    public void dK(String string) {
        Display.setTitle((String)string);
    }

    @Override
    public String[] VO() {
        try {
            DisplayMode[] displayModeArray = Display.getAvailableDisplayModes();
            String[] stringArray = new String[displayModeArray.length];
            for (int i = 0; i < displayModeArray.length; ++i) {
                stringArray[i] = displayModeArray[i].toString();
            }
            return stringArray;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return new String[]{"Unknown"};
        }
    }

    @Override
    public String VP() {
        return Display.getDisplayMode().toString();
    }

    @Override
    public boolean dL(String string) {
        return false;
    }

    @Override
    public void VQ() {
    }

    @Override
    public void VR() {
        if (this.minecraft.currentScreen != null) {
            ScaledResolution scaledResolution = new ScaledResolution(this.minecraft);
            this.minecraft.currentScreen.setWorldAndResolution(this.minecraft, scaledResolution.getScaledWidth(), scaledResolution.getScaledHeight());
        }
    }

    @Override
    public boolean VS() {
        return this.minecraft.renderGlobal.chunksToUpdate.isEmpty();
    }

    @Override
    @NotNull
    public int[] VT() {
        return new int[0];
    }

    @Override
    public void aQ(int n, int n2) {
    }

    @Override
    public void a(@Nullable C02555_Xm c02555_Xm, @Nullable C02555_Xm c02555_Xm2, int n, int n2, int n3) {
        String string = null;
        String string2 = c02555_Xm != null ? c02555_Xm.ajr() : "";
        if (c02555_Xm2 != null) {
            string = c02555_Xm2.ajr();
        }
        this.minecraft.ingameGUI.displayTitle(string2, string, n, n2, n3);
    }

    @Override
    public int k(C02474_WK c02474_WK) {
        return 0;
    }

    @Override
    public C02538_XV e(C02367_UJ c02367_UJ) {
        return null;
    }

    @Override
    public void a(C02602_Yg c02602_Yg, int n) {
    }

    @Override
    public void a(C02538_XV c02538_XV, @Nullable float[] fArray) {
    }

    @Override
    public float VU() {
        return this.minecraft.getTimer().renderPartialTicks;
    }

    @Override
    public int VV() {
        int n = 0;
        for (int i = 0; i < 4; ++i) {
            for (int j = 0; j < 2; ++j) {
                n += this.minecraft.effectRenderer.fxLayers[i][j].size();
            }
        }
        return n;
    }

    @Override
    public List<String> VW() {
        return this.minecraft.getSoundHandler().sndRegistry.soundRegistry.keySet().stream().map(ResourceLocation::getResourcePath).collect(Collectors.toList());
    }

    @Override
    public Optional<C02554_Xl> VX() {
        return Optional.empty();
    }

    @Override
    public List<C04583_asP.N05818_a> a(int n, C02444_Vh c02444_Vh, boolean bl) {
        return EnchantmentHelper.getEnchantments((ItemStack)c02444_Vh.aaW()).entrySet().stream().map(entry -> new C04583_asP.N05818_a(new C03425_aOG(Enchantment.getEnchantmentById((Integer)entry.getKey())), (Integer)entry.getValue())).collect(Collectors.toList());
    }

    @Override
    public C02466_WC VY() {
        IntegratedServer integratedServer = this.minecraft.getIntegratedServer();
        if (integratedServer != null) {
            return C03553_aQc.cWq;
        }
        return null;
    }

    @Override
    public /* synthetic */ C02443_Vg UX() {
        return this.bJe();
    }

    @Override
    public /* synthetic */ C02494_We UW() {
        return this.bJd();
    }
}

