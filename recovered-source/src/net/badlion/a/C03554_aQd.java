/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.Display
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02379_UV;
import net.badlion.a.C02467_WD;
import net.badlion.a.C02468_WE;
import net.badlion.a.C03555_aQe;
import net.badlion.a.C03556_aQf;
import net.badlion.a.C03557_aQg;
import net.badlion.a.C03558_aQh;
import net.badlion.a.C03559_aQi;
import net.badlion.a.C05125_db;
import net.badlion.a.C05823_qk;
import net.badlion.a.C06223_yM;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.player.EnumPlayerModelParts;
import org.lwjgl.opengl.Display;

public class C03554_aQd
implements C02467_WD {
    private final GameSettings cWr;
    private final C02468_WE cWs;
    private final C02468_WE cWt;
    private final C02468_WE cWu;
    private final C02468_WE cWv;
    private final C02468_WE cWw;
    private final C02468_WE cWx;
    private final C02468_WE cWy;
    private final C02468_WE[] cWz;
    private final C02468_WE cWA;
    private final C02468_WE cWB;
    private final C02468_WE cWC;
    private final C02468_WE cWD;
    private final C02468_WE cWE;
    private final C02468_WE cWF;
    private final C02468_WE cWG;
    private final C02468_WE cWH;
    private final C02468_WE cWI;
    private final C02468_WE cWJ;
    private final C02468_WE cWK;
    private final C02468_WE cWL;
    private final C02468_WE cWM;
    private final C02468_WE cWN;
    private final C02468_WE cWO;
    private final C02468_WE cWP;
    private final C02468_WE cWQ;
    private final Collection<C02468_WE> cWR;
    private boolean cWS = false;
    private boolean cWT = false;
    private boolean ofRenderRegions = false;
    private boolean cWU = false;
    private boolean cWV = false;

    public C03554_aQd(GameSettings gameSettings) {
        this.cWr = gameSettings;
        this.cWs = this.cWr.keyBindForward.getBadlionKeyBinding();
        this.cWt = this.cWr.keyBindLeft.getBadlionKeyBinding();
        this.cWu = this.cWr.keyBindBack.getBadlionKeyBinding();
        this.cWv = this.cWr.keyBindRight.getBadlionKeyBinding();
        this.cWw = this.cWr.keyBindJump.getBadlionKeyBinding();
        this.cWx = this.cWr.keyBindSneak.getBadlionKeyBinding();
        this.cWy = this.cWr.keyBindSprint.getBadlionKeyBinding();
        this.cWA = this.cWr.keyBindInventory.getBadlionKeyBinding();
        this.cWB = this.cWr.keyBindUseItem.getBadlionKeyBinding();
        this.cWC = this.cWr.keyBindDrop.getBadlionKeyBinding();
        this.cWD = this.cWr.keyBindAttack.getBadlionKeyBinding();
        this.cWE = this.cWr.keyBindPickBlock.getBadlionKeyBinding();
        this.cWF = this.cWr.keyBindChat.getBadlionKeyBinding();
        this.cWG = this.cWr.keyBindPlayerList.getBadlionKeyBinding();
        this.cWH = this.cWr.keyBindCommand.getBadlionKeyBinding();
        this.cWI = this.cWr.keyBindScreenshot.getBadlionKeyBinding();
        this.cWJ = this.cWr.keyBindTogglePerspective.getBadlionKeyBinding();
        this.cWK = this.cWr.keyBindSmoothCamera.getBadlionKeyBinding();
        this.cWL = this.cWr.keyBindFullscreen.getBadlionKeyBinding();
        this.cWM = this.cWr.keyBindSpectatorOutlines.getBadlionKeyBinding();
        this.cWN = this.cWr.keyBindStreamStartStop.getBadlionKeyBinding();
        this.cWP = this.cWr.keyBindStreamPauseUnpause.getBadlionKeyBinding();
        this.cWO = this.cWr.keyBindStreamCommercials.getBadlionKeyBinding();
        this.cWQ = this.cWr.keyBindStreamToggleMic.getBadlionKeyBinding();
        this.cWz = new C03559_aQi[gameSettings.keyBindsHotbar.length];
        int n = 0;
        for (KeyBinding keyBinding : gameSettings.keyBindsHotbar) {
            this.cWz[n] = keyBinding.getBadlionKeyBinding();
            ++n;
        }
        this.cWR = new ArrayList<C02468_WE>();
        for (KeyBinding keyBinding : gameSettings.keyBindings) {
            this.cWR.add(keyBinding.getBadlionKeyBinding());
        }
    }

    @Override
    public void agp() {
        this.cWr.saveOptions();
    }

    @Override
    public int agq() {
        return this.cWr.limitFramerate;
    }

    @Override
    public void ds(int n) {
        this.cWr.setOptionFloatValue(GameSettings.Options.FRAMERATE_LIMIT, n);
    }

    @Override
    public int agr() {
        return this.cWr.renderDistanceChunks;
    }

    @Override
    public void dt(int n) {
        this.cWr.renderDistanceChunks = n;
    }

    @Override
    public int ags() {
        return 0;
    }

    @Override
    public void du(int n) {
    }

    @Override
    public boolean agt() {
        return this.cWr.anaglyph;
    }

    @Override
    public void dS(boolean bl) {
        this.cWr.anaglyph = bl;
    }

    @Override
    public boolean agu() {
        return this.cWr.fancyGraphics;
    }

    @Override
    public boolean agv() {
        return false;
    }

    @Override
    public void dT(boolean bl) {
        this.cWr.fancyGraphics = bl;
    }

    @Override
    public List<String> agw() {
        return this.cWr.resourcePacks;
    }

    @Override
    public void F(List<String> list) {
        this.cWr.resourcePacks = list;
    }

    @Override
    public List<String> agx() {
        return this.cWr.incompatibleResourcePacks;
    }

    @Override
    public void G(List<String> list) {
        this.cWr.incompatibleResourcePacks = list;
    }

    @Override
    public boolean agy() {
        return this.cWr.chatColours;
    }

    @Override
    public void dU(boolean bl) {
        this.cWr.chatColours = bl;
    }

    @Override
    public boolean agz() {
        return this.cWr.chatLinks;
    }

    @Override
    public void dV(boolean bl) {
        this.cWr.chatLinks = bl;
    }

    @Override
    public boolean agA() {
        return this.cWr.chatLinksPrompt;
    }

    @Override
    public void dW(boolean bl) {
        this.cWr.chatLinksPrompt = bl;
    }

    @Override
    public float agB() {
        return this.cWr.chatOpacity;
    }

    @Override
    public void cm(float f2) {
        this.cWr.chatOpacity = f2;
    }

    @Override
    public boolean agC() {
        return this.cWr.heldItemTooltips;
    }

    @Override
    public void dX(boolean bl) {
        this.cWr.heldItemTooltips = bl;
    }

    @Override
    public float agD() {
        return this.cWr.chatScale;
    }

    @Override
    public void cn(float f2) {
        this.cWr.chatScale = f2;
    }

    @Override
    public float agE() {
        return this.cWr.chatWidth;
    }

    @Override
    public void co(float f2) {
        this.cWr.chatWidth = f2;
    }

    @Override
    public float agF() {
        return this.cWr.chatHeightUnfocused;
    }

    @Override
    public void cp(float f2) {
        this.cWr.chatHeightUnfocused = f2;
    }

    @Override
    public float agG() {
        return this.cWr.chatHeightFocused;
    }

    @Override
    public void cq(float f2) {
        this.cWr.chatHeightFocused = f2;
    }

    @Override
    public C02468_WE agH() {
        return this.cWs;
    }

    @Override
    public C02468_WE agI() {
        return this.cWt;
    }

    @Override
    public C02468_WE agJ() {
        return this.cWu;
    }

    @Override
    public C02468_WE agK() {
        return this.cWv;
    }

    @Override
    public C02468_WE agL() {
        return this.cWw;
    }

    @Override
    public C02468_WE agM() {
        return this.cWx;
    }

    @Override
    public C02468_WE agN() {
        return this.cWy;
    }

    @Override
    public C02468_WE[] agO() {
        return this.cWz;
    }

    @Override
    public C02468_WE agP() {
        return this.cWA;
    }

    @Override
    public C02468_WE agQ() {
        return this.cWB;
    }

    @Override
    public C02468_WE agR() {
        return this.cWC;
    }

    @Override
    public C02468_WE agS() {
        return this.cWD;
    }

    @Override
    public C02468_WE agT() {
        return this.cWE;
    }

    @Override
    public C02468_WE agU() {
        return this.cWF;
    }

    @Override
    public C02468_WE agV() {
        return this.cWG;
    }

    @Override
    public C02468_WE agW() {
        return this.cWH;
    }

    @Override
    public C02468_WE agX() {
        return this.cWI;
    }

    @Override
    public C02468_WE agY() {
        return this.cWJ;
    }

    @Override
    public C02468_WE agZ() {
        return this.cWK;
    }

    @Override
    public C02468_WE aha() {
        return this.cWL;
    }

    @Override
    public C02468_WE ahb() {
        return this.cWM;
    }

    @Override
    public C02468_WE ahc() {
        return this.cWN;
    }

    @Override
    public C02468_WE ahd() {
        return this.cWO;
    }

    @Override
    public C02468_WE ahe() {
        return this.cWQ;
    }

    @Override
    public C02468_WE ahf() {
        return this.cWP;
    }

    @Override
    public void a(C02468_WE c02468_WE, int n, boolean bl) {
        c02468_WE.n(n, bl);
        this.agp();
        KeyBinding.resetKeyBindingArrayAndHash();
    }

    @Override
    public void b(C02468_WE c02468_WE) {
        C05823_qk c05823_qk = new C05823_qk(C01883_LC.b("Resetting Keybinds", new Object[0]), C01883_LC.b("Are you sure you want to reset your keybind?", new Object[0]), C01883_LC.b("Yes", new Object[0]), C01883_LC.b("No", new Object[0]), new C03555_aQe(this, c02468_WE));
        C05125_db.getInstance().fI().a((C06223_yM)c05823_qk, true);
    }

    @Override
    public void y(Object object) {
        this.d(object, true);
    }

    @Override
    public void d(Object object, boolean bl) {
        KeyBinding keyBinding = (KeyBinding)object;
        if (bl) {
            C05823_qk c05823_qk = new C05823_qk(C01883_LC.b("Resetting Keybinds", new Object[0]), C01883_LC.b("Are you sure you want to reset your keybind?", new Object[0]), C01883_LC.b("Yes", new Object[0]), C01883_LC.b("No", new Object[0]), new C03556_aQf(this, keyBinding));
            C05125_db.getInstance().fI().a((C06223_yM)c05823_qk, true);
        } else {
            Minecraft.getMinecraft().gameSettings.setOptionKeyBinding(keyBinding, keyBinding.getKeyCodeDefault());
            KeyBinding.resetKeyBindingArrayAndHash();
        }
    }

    @Override
    public void md() {
        C05823_qk c05823_qk = new C05823_qk(C01883_LC.b("Resetting Keybinds", new Object[0]), C01883_LC.b("Are you sure you want to reset all your controls?", new Object[0]), C01883_LC.b("Yes", new Object[0]), C01883_LC.b("No", new Object[0]), C05823_qk.N07207_a.DELETE, new C03557_aQg(this));
        C05125_db.getInstance().fI().a((C06223_yM)c05823_qk, true);
    }

    @Override
    public boolean isHideGUI() {
        return this.cWr.hideGUI;
    }

    @Override
    public void dY(boolean bl) {
        this.cWr.hideGUI = bl;
    }

    @Override
    public int ahg() {
        return this.cWr.thirdPersonView;
    }

    @Override
    public void dv(int n) {
        this.cWr.thirdPersonView = n;
    }

    @Override
    public boolean ahh() {
        return this.cWr.showDebugInfo;
    }

    @Override
    public void dZ(boolean bl) {
        this.cWr.showDebugInfo = bl;
    }

    @Override
    public boolean ahi() {
        return this.cWr.showDebugProfilerChart;
    }

    @Override
    public void ea(boolean bl) {
        this.cWr.showDebugProfilerChart = bl;
    }

    @Override
    public boolean ahj() {
        return this.cWr.showLagometer;
    }

    @Override
    public void eb(boolean bl) {
        this.cWr.showLagometer = bl;
    }

    @Override
    public String ahk() {
        return this.cWr.lastServer;
    }

    @Override
    public void eu(String string) {
        this.cWr.lastServer = string;
    }

    @Override
    public boolean ahl() {
        return this.cWr.smoothCamera;
    }

    @Override
    public void ec(boolean bl) {
        this.cWr.smoothCamera = bl;
    }

    @Override
    public boolean ahm() {
        return this.cWr.debugCamEnable;
    }

    @Override
    public void ed(boolean bl) {
        this.cWr.debugCamEnable = bl;
    }

    @Override
    public float ahn() {
        return this.cWr.fovSetting;
    }

    @Override
    public void cr(float f2) {
        this.cWr.fovSetting = f2;
    }

    @Override
    public float aho() {
        return this.cWr.gammaSetting;
    }

    @Override
    public void cs(float f2) {
        this.cWr.gammaSetting = f2;
    }

    @Override
    public float Cv() {
        return this.cWr.saturation;
    }

    @Override
    public void av(float f2) {
        this.cWr.saturation = f2;
    }

    @Override
    public int ahp() {
        return this.cWr.guiScale;
    }

    @Override
    public void dw(int n) {
        this.cWr.guiScale = n;
    }

    @Override
    public int ahq() {
        return this.cWr.particleSetting;
    }

    @Override
    public void dx(int n) {
        this.cWr.particleSetting = n;
    }

    @Override
    public String getLanguage() {
        return this.cWr.language;
    }

    @Override
    public void ev(String string) {
        this.cWr.language = string;
    }

    @Override
    public boolean ahr() {
        return this.cWr.advancedItemTooltips;
    }

    @Override
    public void ee(boolean bl) {
        this.cWr.advancedItemTooltips = bl;
    }

    @Override
    public boolean UD() {
        return this.cWr.fullScreen;
    }

    @Override
    public void setFullscreen(boolean bl) {
        this.cWr.fullScreen = bl;
    }

    @Override
    public int ahs() {
        return this.cWr.clouds;
    }

    @Override
    public void dy(int n) {
    }

    @Override
    public String aht() {
        return null;
    }

    @Override
    public void ahu() {
    }

    @Override
    public void ef(boolean bl) {
        this.cWr.useVbo = bl;
    }

    @Override
    public boolean ahv() {
        return this.cWr.useVbo;
    }

    @Override
    public boolean ahw() {
        return this.cWr.invertMouse;
    }

    @Override
    public void eg(boolean bl) {
        this.cWr.invertMouse = bl;
    }

    @Override
    public boolean ahx() {
        return this.cWr.touchscreen;
    }

    @Override
    public void eh(boolean bl) {
        this.cWr.touchscreen = bl;
    }

    @Override
    public float ahy() {
        return this.cWr.mouseSensitivity;
    }

    @Override
    public void ct(float f2) {
        this.cWr.mouseSensitivity = f2;
    }

    @Override
    public boolean ahz() {
        return false;
    }

    @Override
    public void ei(boolean bl) {
    }

    @Override
    public boolean ahA() {
        return false;
    }

    @Override
    public void ej(boolean bl) {
    }

    @Override
    public double ahB() {
        return 0.0;
    }

    @Override
    public void q(double d2) {
    }

    @Override
    public boolean ahC() {
        return false;
    }

    @Override
    public void ek(boolean bl) {
    }

    @Override
    public C02468_WE et(String string) {
        GameSettings gameSettings = this.cWr;
        for (int i = 0; i < gameSettings.keyBindings.length; ++i) {
            KeyBinding keyBinding = gameSettings.keyBindings[i];
            if (!keyBinding.getKeyDescription().equals(string)) continue;
            return keyBinding.getBadlionKeyBinding();
        }
        return null;
    }

    @Override
    public Collection<C02468_WE> ahD() {
        return this.cWR;
    }

    @Override
    public Map<String, ArrayList<C02468_WE>> ahE() {
        TreeMap<String, ArrayList<C02468_WE>> treeMap = new TreeMap<String, ArrayList<C02468_WE>>(new C03558_aQh(this));
        for (C02468_WE c02468_WE : this.cWR) {
            String string = I18n.format(c02468_WE.mq(), new Object[0]);
            ArrayList<C02468_WE> arrayList = (ArrayList<C02468_WE>)treeMap.get(string);
            if (arrayList == null) {
                arrayList = new ArrayList<C02468_WE>();
                treeMap.put(string, arrayList);
            }
            arrayList.add(c02468_WE);
        }
        return treeMap;
    }

    @Override
    public Set<C02379_UV> ahF() {
        EnumSet<C02379_UV> enumSet = EnumSet.noneOf(C02379_UV.class);
        C02379_UV[] c02379_UVArray = C02379_UV.values();
        for (EnumPlayerModelParts enumPlayerModelParts : this.cWr.getModelParts()) {
            enumSet.add(c02379_UVArray[enumPlayerModelParts.getPartId()]);
        }
        return enumSet;
    }

    @Override
    public int ahG() {
        return 0;
    }

    @Override
    public void dz(int n) {
    }

    @Override
    public int ahH() {
        return this.cWr.fancyGraphics ? 1 : 0;
    }

    @Override
    public void dA(int n) {
        this.cWr.fancyGraphics = n >= 1;
    }

    @Override
    public int ahI() {
        return 0;
    }

    @Override
    public void dB(int n) {
    }

    @Override
    public void dC(int n) {
        this.cWr.ambientOcclusion = n;
    }

    @Override
    public int ahJ() {
        return this.cWr.ambientOcclusion;
    }

    @Override
    public boolean ahK() {
        return this.cWr.enableVsync;
    }

    @Override
    public void el(boolean bl) {
        this.cWr.enableVsync = bl;
        Display.setVSyncEnabled((boolean)bl);
    }

    @Override
    public boolean ahL() {
        return this.cWr.viewBobbing;
    }

    @Override
    public void em(boolean bl) {
        this.cWr.viewBobbing = bl;
    }

    @Override
    public int ahM() {
        return 0;
    }

    @Override
    public void dD(int n) {
    }

    @Override
    public void r(double d2) {
    }

    @Override
    public double ahN() {
        return 0.0;
    }

    @Override
    public int ahO() {
        return this.cWr.mipmapLevels;
    }

    @Override
    public void dE(int n) {
        this.cWr.mipmapLevels = n;
    }

    @Override
    public boolean ahP() {
        return this.cWr.entityShadows;
    }

    @Override
    public void en(boolean bl) {
        this.cWr.entityShadows = bl;
    }

    @Override
    public double ahQ() {
        return 0.0;
    }

    @Override
    public void s(double d2) {
    }

    @Override
    public double ahR() {
        return 0.0;
    }

    @Override
    public void t(double d2) {
    }

    @Override
    public boolean ahS() {
        return false;
    }

    @Override
    public void eo(boolean bl) {
    }

    @Override
    public void ep(boolean bl) {
    }

    @Override
    public boolean ahT() {
        return false;
    }

    @Override
    public boolean ahU() {
        return this.cWr.getOptionOrdinalValue(GameSettings.Options.FORCE_UNICODE_FONT);
    }

    @Override
    public void ahV() {
    }

    @Override
    public void updateVSync() {
    }

    @Override
    public boolean ahW() {
        return false;
    }

    @Override
    public void eq(boolean bl) {
    }
}

