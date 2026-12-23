/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.io.Files
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import com.google.common.io.Files;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.imageio.ImageIO;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02433_VW;
import net.badlion.a.C02460_Vx;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C02614_Ys;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02665_Zq;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C03897_afS;
import net.badlion.a.C03903_afY;
import net.badlion.a.C03934_agC;
import net.badlion.a.C03935_agD;
import net.badlion.a.C03936_agE;
import net.badlion.a.C03963_agf;
import net.badlion.a.C03965_agh;
import net.badlion.a.C03966_agi;
import net.badlion.a.C03967_agj;
import net.badlion.a.C03968_agk;
import net.badlion.a.C03969_agl;
import net.badlion.a.C03970_agm;
import net.badlion.a.C03971_agn;
import net.badlion.a.C03972_ago;
import net.badlion.a.C03973_agp;
import net.badlion.a.C03974_agq;
import net.badlion.a.C03975_agr;
import net.badlion.a.C03976_ags;
import net.badlion.a.C03977_agt;
import net.badlion.a.C03978_agu;
import net.badlion.a.C03982_agy;
import net.badlion.a.C03989_ahE;
import net.badlion.a.C03990_ahF;
import net.badlion.a.C03997_ahM;
import net.badlion.a.C04006_ahV;
import net.badlion.a.C04009_ahY;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04067_aid;
import net.badlion.a.C04068_aie;
import net.badlion.a.C04074_aik;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05143_dt;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05228_fY;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05295_gm;
import net.badlion.a.C05296_gn;
import net.badlion.a.C05521_l;
import net.badlion.a.C05995_tx;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C07040_co;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.lwjgl.opengl.GL11;

public class C03964_agg
extends C06681_bF {
    public static final String bdw = C01883_LC.cW("ReplayMod");
    private static final C02474_WK bdx = C05125_db.jd.dY("blc/textures/slideout/replay/world-marker.png");
    private static final C02474_WK bdy = C05125_db.jd.dY("blc/textures/slideout/replay/recording.png");
    private static final C02474_WK bdz = C05125_db.jd.dY("blc/textures/slideout/replay/recording-paused.png");
    public static final Logger LOGGER = LogManager.getLogger(C03964_agg.class);
    public static final C03936_agE bdA = new C03936_agE();
    private final transient C03982_agy bdB = new C03982_agy();
    private final transient C03934_agC Np;
    private static final List<C05296_gn> bdC = new LinkedList<C05296_gn>();
    public static HashMap<C05995_tx, List<C07040_co<C02613_Yr>>> bdD = new HashMap();
    public static boolean bdE;
    @C02746_aBQ
    private MutableBoolean showWhenRecording = new MutableBoolean(true);
    @C02746_aBQ
    private MutableBoolean rememberHiddenPlayers = new MutableBoolean(true);
    @C02746_aBQ
    private MutableBoolean autoStartRecording = new MutableBoolean(false);
    @C02746_aBQ
    private MutableBoolean showPath = new MutableBoolean(true);
    @C02746_aBQ
    private MutableBoolean showPathDirection = new MutableBoolean(true);
    @C02746_aBQ
    private MutableBoolean dontShowVideoRendered = new MutableBoolean(false);
    @C02746_aBQ
    private MutableBoolean showNameTags = new MutableBoolean(true);
    @C02746_aBQ
    private C02797_aCO recordingIconColor = new C02797_aCO(-16777216);
    @C02746_aBQ
    private C04067_aid.N05198_a videoEncoderPreset = C04067_aid.N05198_a.MP4_HIGH;
    @C02746_aBQ
    private MutableInt videoHeight = new MutableInt(-1);
    @C02746_aBQ
    private MutableInt videoWidth = new MutableInt(-1);
    @C02746_aBQ
    private MutableInt videoBitrate = new MutableInt(10000);
    @C02746_aBQ
    private MutableInt videoFrameRate = new MutableInt(60);
    @C02746_aBQ
    private String videoOutputDir = new File(C05125_db.minecraft.UF(), "replay_videos/").getAbsolutePath();
    @C02746_aBQ
    private MutableBoolean useCustomCommand = new MutableBoolean(false);
    @C02746_aBQ
    private MutableBoolean forceChunkLoading = new MutableBoolean(false);
    @C02746_aBQ
    private String customCommand = "Enter custom command";
    @C02746_aBQ
    private C02565_Xw.N03455_a startStopRecordingKeybind = C02565_Xw.N03455_a.KEY_P;
    @C02746_aBQ
    private C02565_Xw.N03455_a eventMarkerKeybind = C02565_Xw.N03455_a.KEY_M;
    @C02746_aBQ
    private C02565_Xw.N03455_a thumbnailKeybind = C02565_Xw.N03455_a.KEY_N;
    @C02746_aBQ
    private C02565_Xw.N03455_a clearKeyframesKeybind = C02565_Xw.N03455_a.KEY_C;
    @C02746_aBQ
    private C02565_Xw.N03455_a openKeyframePresetsKeybind = C02565_Xw.N03455_a.KEY_X;
    @C02746_aBQ
    private C02565_Xw.N03455_a pauseKeybind = C02565_Xw.N03455_a.KEY_P;
    @C02746_aBQ
    private C02565_Xw.N03455_a playerOverviewKeybind = C02565_Xw.N03455_a.KEY_B;
    @C02746_aBQ
    private C02565_Xw.N03455_a quickModeKeybind = C02565_Xw.N03455_a.KEY_Q;
    @C02746_aBQ
    private C02565_Xw.N03455_a settingsKeybind = C02565_Xw.N03455_a.KEY_UNKNOWN;
    @C02746_aBQ
    private C02565_Xw.N03455_a resetCameraTiltKeybind = C02565_Xw.N03455_a.KEY_K;
    @C02746_aBQ
    private C02565_Xw.N03455_a rollClockwiseKeybind = C02565_Xw.N03455_a.KEY_L;
    @C02746_aBQ
    private C02565_Xw.N03455_a rollCounterclockwiseKeybind = C02565_Xw.N03455_a.KEY_J;
    @C02746_aBQ
    private C02565_Xw.N03455_a timelineSyncKeybind = C02565_Xw.N03455_a.KEY_V;
    @C02746_aBQ
    private C02565_Xw.N03455_a lightingToggleKeybind = C02565_Xw.N03455_a.KEY_Z;
    @C02746_aBQ
    private C02565_Xw.N03455_a pathToggleKeybind = C02565_Xw.N03455_a.KEY_H;
    @C02746_aBQ
    private C02565_Xw.N03455_a pathDirectionToggleKeybind = C02565_Xw.N03455_a.KEY_I;
    @C02746_aBQ
    private boolean migratedKeys = false;
    @C02746_aBQ
    private C05295_gm startStopRecordingKeybinding = new C05295_gm(C02565_Xw.N03455_a.KEY_P, false, false, false);
    @C02746_aBQ
    private C05295_gm eventMarkerKeybinding = new C05295_gm(C02565_Xw.N03455_a.KEY_M, false, false, false);
    @C02746_aBQ
    private C05295_gm thumbnailKeybinding = new C05295_gm(C02565_Xw.N03455_a.KEY_N, false, false, false);
    @C02746_aBQ
    private C05295_gm clearKeyframesKeybinding = new C05295_gm(C02565_Xw.N03455_a.KEY_C, false, false, false);
    @C02746_aBQ
    private C05295_gm openKeyframePresetsKeybinding = new C05295_gm(C02565_Xw.N03455_a.KEY_X, false, false, false);
    @C02746_aBQ
    private C05295_gm pauseKeybinding = new C05295_gm(C02565_Xw.N03455_a.KEY_P, false, false, false);
    @C02746_aBQ
    private C05295_gm playerOverviewKeybinding = new C05295_gm(C02565_Xw.N03455_a.KEY_B, false, false, false);
    @C02746_aBQ
    private C05295_gm quickModeKeybinding = new C05295_gm(C02565_Xw.N03455_a.KEY_Q, false, false, false);
    @C02746_aBQ
    private C05295_gm settingsKeybinding = new C05295_gm();
    @C02746_aBQ
    private C05295_gm effectsKeyBinding = new C05295_gm(C02565_Xw.N03455_a.KEY_SEMICOLON, false, false, false);
    @C02746_aBQ
    private C05295_gm resetCameraTiltKeybinding = new C05295_gm(C02565_Xw.N03455_a.KEY_K, false, false, false);
    @C02746_aBQ
    private C05295_gm rollClockwiseKeybinding = new C05295_gm(C02565_Xw.N03455_a.KEY_L, false, false, false);
    @C02746_aBQ
    private C05295_gm rollCounterclockwiseKeybinding = new C05295_gm(C02565_Xw.N03455_a.KEY_J, false, false, false);
    @C02746_aBQ
    private C05295_gm timelineSyncKeybinding = new C05295_gm(C02565_Xw.N03455_a.KEY_V, false, false, false);
    @C02746_aBQ
    private C05295_gm lightingToggleKeybinding = new C05295_gm(C02565_Xw.N03455_a.KEY_Z, false, false, false);
    @C02746_aBQ
    private C05295_gm pathToggleKeybinding = new C05295_gm(C02565_Xw.N03455_a.KEY_H, false, false, false);
    @C02746_aBQ
    private C05295_gm pathDirectionToggleKeybinding = new C05295_gm(C02565_Xw.N03455_a.KEY_I, false, false, false);
    @C02746_aBQ
    private C05295_gm pauseRecordingKeybind = new C05295_gm(C02565_Xw.N03455_a.KEY_N, false, false, false);
    @C02746_aBQ
    private C05295_gm deleteKeyframesKeybind = new C05295_gm(C02565_Xw.N03455_a.KEY_DELETE, false, false, false);
    private final transient List<C05295_gm> bdF = new ArrayList<C05295_gm>();
    private transient boolean cx;
    private transient boolean bdG;

    public C03964_agg() {
        super(C01883_LC.cW("Replay"), C01883_LC.cW("Allows you to record your game from a third-person perspective"), false, C02618_Yw.POPULAR);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013916260-Replay-Mod");
        this.iconDimension = new C06935_aU(104, 59);
        this.names.add("Camera");
        this.h(new C04991_b(C05521_l.TOP_LEFT, 0.0203f, 0.0861f, 60.0f, 34.0f, 1920, 1080));
        this.Np = new C03934_agC(new C04068_aie());
        this.forceAddMod = true;
    }

    @Override
    public void registerKeybinds(C02614_Ys c02614_Ys) {
        if (!this.migratedKeys) {
            this.startStopRecordingKeybinding.b(this.startStopRecordingKeybind);
            this.eventMarkerKeybinding.b(this.eventMarkerKeybind);
            this.thumbnailKeybinding.b(this.thumbnailKeybind);
            this.clearKeyframesKeybinding.b(this.clearKeyframesKeybind);
            this.openKeyframePresetsKeybinding.b(this.openKeyframePresetsKeybind);
            this.pauseKeybinding.b(this.pauseKeybind);
            this.playerOverviewKeybinding.b(this.playerOverviewKeybind);
            this.quickModeKeybinding.b(this.quickModeKeybind);
            this.settingsKeybinding.b(this.settingsKeybind);
            this.resetCameraTiltKeybinding.b(this.resetCameraTiltKeybind);
            this.rollClockwiseKeybinding.b(this.rollClockwiseKeybind);
            this.rollCounterclockwiseKeybinding.b(this.rollCounterclockwiseKeybind);
            this.timelineSyncKeybinding.b(this.timelineSyncKeybind);
            this.lightingToggleKeybinding.b(this.lightingToggleKeybind);
            this.pathToggleKeybinding.b(this.pathToggleKeybind);
            this.pathDirectionToggleKeybinding.b(this.pathDirectionToggleKeybind);
            this.migratedKeys = true;
        }
        this.startStopRecordingKeybinding.c(C02565_Xw.N03455_a.KEY_P);
        this.eventMarkerKeybinding.c(C02565_Xw.N03455_a.KEY_M);
        this.thumbnailKeybinding.c(C02565_Xw.N03455_a.KEY_N);
        this.clearKeyframesKeybinding.c(C02565_Xw.N03455_a.KEY_C);
        this.openKeyframePresetsKeybinding.c(C02565_Xw.N03455_a.KEY_X);
        this.pauseKeybinding.c(C02565_Xw.N03455_a.KEY_P);
        this.playerOverviewKeybinding.c(C02565_Xw.N03455_a.KEY_B);
        this.quickModeKeybinding.c(C02565_Xw.N03455_a.KEY_Q);
        this.resetCameraTiltKeybinding.c(C02565_Xw.N03455_a.KEY_K);
        this.rollClockwiseKeybinding.c(C02565_Xw.N03455_a.KEY_L);
        this.rollCounterclockwiseKeybinding.c(C02565_Xw.N03455_a.KEY_J);
        this.timelineSyncKeybinding.c(C02565_Xw.N03455_a.KEY_V);
        this.lightingToggleKeybinding.c(C02565_Xw.N03455_a.KEY_Z);
        this.pathToggleKeybinding.c(C02565_Xw.N03455_a.KEY_H);
        this.pathDirectionToggleKeybinding.c(C02565_Xw.N03455_a.KEY_I);
        this.effectsKeyBinding.c(C02565_Xw.N03455_a.KEY_SEMICOLON);
        this.pauseRecordingKeybind.c(C02565_Xw.N03455_a.KEY_N);
        this.deleteKeyframesKeybind.c(C02565_Xw.N03455_a.KEY_DELETE);
        super.registerKeybinds(c02614_Ys);
        c02614_Ys.a(new C05296_gn(C01883_LC.b("Replay", new Object[0]), C01883_LC.b("Start / Stop Recording", new Object[0]), this.startStopRecordingKeybinding, new C03965_agh(this)));
        c02614_Ys.a(new C05296_gn(C01883_LC.b("ReplayMod", new Object[0]), C01883_LC.b("Pause Recording", new Object[0]), this.pauseRecordingKeybind, new C03971_agn(this)));
        c02614_Ys.a(new C05296_gn(C01883_LC.b("ReplayMod", new Object[0]), C01883_LC.b("Delete Keyframes", new Object[0]), this.deleteKeyframesKeybind, new C03972_ago(this)));
    }

    public C03934_agC azo() {
        return this.Np;
    }

    public C04068_aie azp() {
        return this.Np.azp();
    }

    public void x(long l) {
        if (this.Np.running) {
            this.Np.stop();
        } else {
            this.Np.y(l);
        }
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.WORLD_RENDER);
        this.registerEvent(C06391_a.TICK_EVENT);
        C02608_Ym c02608_Ym = C05125_db.getInstance().getWrapper().getActiveModProfile();
        bdD.clear();
        ArrayList arrayList = new ArrayList(5);
        ArrayList arrayList2 = new ArrayList(5);
        ArrayList arrayList3 = new ArrayList(4);
        this.a(arrayList, c02608_Ym.getTimeChanger());
        this.a(arrayList, c02608_Ym.getWeatherChanger());
        this.a(arrayList, c02608_Ym.getPackTweaks());
        this.a(arrayList, c02608_Ym.getClearGlass());
        this.a(arrayList, c02608_Ym.getFullbright());
        bdD.put(C05995_tx.ENVIRONMENT, arrayList);
        this.a(arrayList2, c02608_Ym.getBedColorChanger());
        this.a(arrayList2, c02608_Ym.getHeightLimitBlockOverlay());
        this.a(arrayList2, c02608_Ym.getHitboxes());
        this.a(arrayList2, c02608_Ym.getParticles());
        this.a(arrayList2, c02608_Ym.getColorSaturation());
        this.a(arrayList2, c02608_Ym.getChunkBorders());
        bdD.put(C05995_tx.VISUAL, arrayList2);
        this.a(arrayList3, c02608_Ym.getNameTags());
        this.a(arrayList3, c02608_Ym.getEnchantGlint());
        this.a(arrayList3, c02608_Ym.getHitColor());
        this.a(arrayList3, c02608_Ym.getItemPhysic());
        bdD.put(C05995_tx.PLAYER, arrayList3);
        if (C05125_db.getInstance().fC() != null && C05125_db.getInstance().fC().ayw()) {
            this.azr();
        }
        this.bdF.addAll(Arrays.asList(this.startStopRecordingKeybinding, this.eventMarkerKeybinding, this.thumbnailKeybinding, this.clearKeyframesKeybinding, this.openKeyframePresetsKeybinding, this.pauseKeybinding, this.playerOverviewKeybinding, this.quickModeKeybinding, this.resetCameraTiltKeybinding, this.rollClockwiseKeybinding, this.rollCounterclockwiseKeybinding, this.timelineSyncKeybinding, this.lightingToggleKeybinding, this.pathToggleKeybinding, this.pathDirectionToggleKeybinding, this.effectsKeyBinding, this.deleteKeyframesKeybind));
        for (C05295_gm c05295_gm : this.bdF) {
            if (c05295_gm == this.startStopRecordingKeybinding) continue;
            c05295_gm.H(true);
        }
        super.init();
    }

    @Override
    public void reset() {
        this.showWhenRecording.setValue(true);
        this.rememberHiddenPlayers.setValue(true);
        this.autoStartRecording.setValue(false);
        this.showPath.setValue(true);
        this.showPathDirection.setValue(true);
        this.dontShowVideoRendered.setValue(false);
        this.showNameTags.setValue(true);
        this.recordingIconColor.setColor(-16777216);
        this.azq();
        for (C05295_gm c05295_gm : this.bdF) {
            c05295_gm.reset();
        }
        this.pauseRecordingKeybind.reset();
        super.reset();
    }

    public void azq() {
        this.videoEncoderPreset = C04067_aid.N05198_a.MP4_HIGH;
        this.videoHeight.setValue(C05125_db.minecraft.UJ());
        this.videoWidth.setValue(C05125_db.minecraft.UI());
        this.videoBitrate.setValue(10000);
        this.videoFrameRate.setValue((Number)60.0);
        this.videoOutputDir = new File(C05125_db.minecraft.UF(), "replay_videos/").getAbsolutePath();
        this.useCustomCommand.setValue(false);
        this.gd("");
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        c02585_YP.a(C02580_YK.GENERAL).a(new C02665_Zq(C01883_LC.b("Start / Stop Recording", new Object[0]), this.startStopRecordingKeybinding), new C02665_Zq(C01883_LC.b("Pause Recording", new Object[0]), this.pauseRecordingKeybind), new C02657_Zi(C01883_LC.b("Auto Recording Start", new Object[0]), C01883_LC.b("Start recording every time you join a server.", new Object[0]), this.autoStartRecording), new C02657_Zi(C01883_LC.b("Show Recording Icon", new Object[0]), C01883_LC.b("Show the in-game camera icon when recording.", new Object[0]), this.showWhenRecording), new C02657_Zi(C01883_LC.b("Remember Hidden Players", new Object[0]), this.rememberHiddenPlayers), new C02657_Zi(C01883_LC.b("Don't Show \"Video Rendered\" Dialog", new Object[0]), this.dontShowVideoRendered), new C02657_Zi(C01883_LC.b("Show Name Tags", new Object[0]), this.showNameTags));
        c02585_YP.a(C02580_YK.COLOR).a(new C02584_YO[]{new C02659_Zk(C01883_LC.b("Recording Icon", new Object[0]), this.recordingIconColor).aoL()});
        return c02585_YP.r(this);
    }

    @Override
    public void onEvent(Event event) {
        Object object;
        C03897_afS c03897_afS = C05125_db.getInstance().fC();
        if (c03897_afS.ayw() && c03897_afS.dH()) {
            object = bdD.values().iterator();
            while (object.hasNext()) {
                List<C07040_co<C02613_Yr>> list = object.next();
                for (C07040_co<C02613_Yr> c07040_co : list) {
                    C02613_Yr c02613_Yr = c07040_co.get();
                    if (c02613_Yr == null || !c02613_Yr.isEnabled() || c02613_Yr.isForceDisabled() || !c02613_Yr.isEventRegistered(event.getEventType())) continue;
                    C05143_dt.w("mod-" + c02613_Yr.getDescriptor() + "_replay");
                    for (C04045_aiH.N05172_a n05172_a : C04045_aiH.N05172_a.VALUES) {
                        c02613_Yr.onEvent(event, n05172_a);
                    }
                    C05143_dt.x("mod-" + c02613_Yr.getDescriptor() + "_replay");
                }
            }
        }
        if (event instanceof C05228_fY) {
            if (this.showPath.isTrue() && !this.azo().running) {
                this.azt();
            }
            if ((object = c03897_afS.wr().aBP()) != null && c03897_afS.ayv() == C04074_aik.PLAYBACK) {
                ((C04006_ahV)object).aBH();
            }
        } else if (event instanceof C05206_fC) {
            this.recordingIconColor.awr();
            if ((C05125_db.getInstance().fC().isRecording() || this.isPaused()) && this.showWhenRecording.isTrue() || ((C05206_fC)event).lw()) {
                this.aDZ();
                C05125_db.iW.adU();
                C05125_db.iW.aea();
                C05125_db.iW.aen();
                C05125_db.jl.a(this.isPaused() ? bdz : bdy);
                C05125_db.iW.dg(7425);
                C05265_gI.a(0.0f, 0.0f, 0.0f, 0.0f, 60.0f, 34.0f, this.recordingIconColor);
                C05125_db.iW.dg(7424);
                this.aEa();
            }
        } else if (event instanceof C05223_fT) {
            if (!C05125_db.minecraft.Vt() && c03897_afS.isRecording()) {
                c03897_afS.ays().tick();
            }
            if ((object = c03897_afS.wr().aBP()) != null && c03897_afS.ayv() == C04074_aik.PLAYBACK) {
                ((C04006_ahV)object).tick();
            }
            C03903_afY.a(C05125_db.minecraft);
        }
    }

    public void azr() {
        this.azs();
        C05296_gn c05296_gn = new C05296_gn(C01883_LC.b("ReplayMod", new Object[0]), C01883_LC.b("Roll Counterclockwise", new Object[0]), this.rollCounterclockwiseKeybinding, new C03973_agp(this));
        C05125_db.jI.a(c05296_gn);
        bdC.add(c05296_gn);
        C05296_gn c05296_gn2 = new C05296_gn(C01883_LC.b("ReplayMod", new Object[0]), C01883_LC.b("Roll Clockwise", new Object[0]), this.rollClockwiseKeybinding, new C03974_agq(this));
        C05125_db.jI.a(c05296_gn2);
        bdC.add(c05296_gn2);
        C05296_gn c05296_gn3 = new C05296_gn(C01883_LC.b("ReplayMod", new Object[0]), C01883_LC.b("Reset Camera Tilt", new Object[0]), this.resetCameraTiltKeybinding, new C03975_agr(this));
        C05125_db.jI.a(c05296_gn3);
        bdC.add(c05296_gn3);
        C05296_gn c05296_gn4 = new C05296_gn(C01883_LC.b("ReplayMod", new Object[0]), C01883_LC.b("Capture Thumbnail", new Object[0]), this.thumbnailKeybinding, new C03976_ags(this));
        C05125_db.jI.a(c05296_gn4);
        bdC.add(c05296_gn4);
        C05296_gn c05296_gn5 = new C05296_gn(C01883_LC.b("ReplayMod", new Object[0]), C01883_LC.b("Replay Mod Settings", new Object[0]), this.settingsKeybinding, new C03977_agt(this));
        C05125_db.jI.a(c05296_gn5);
        bdC.add(c05296_gn5);
        C05296_gn c05296_gn6 = new C05296_gn(C01883_LC.b("ReplayMod", new Object[0]), C01883_LC.b("Replay Effects Menu", new Object[0]), this.effectsKeyBinding, new C03978_agu(this));
        C05125_db.jI.a(c05296_gn6);
        bdC.add(c05296_gn6);
        C05296_gn c05296_gn7 = new C05296_gn(C01883_LC.b("ReplayMod", new Object[0]), C01883_LC.b("Toggle Lighting", new Object[0]), this.lightingToggleKeybinding, new C03966_agi(this));
        C05125_db.jI.a(c05296_gn7);
        bdC.add(c05296_gn7);
        C05296_gn c05296_gn8 = new C05296_gn(C01883_LC.b("ReplayMod", new Object[0]), C01883_LC.b("Play/Pause Replay", new Object[0]), this.pauseKeybinding, new C03967_agj(this));
        C05125_db.jI.a(c05296_gn8);
        bdC.add(c05296_gn8);
        C05296_gn c05296_gn9 = new C05296_gn(C01883_LC.b("ReplayMod", new Object[0]), C01883_LC.b("Toggle Path Preview", new Object[0]), this.pathToggleKeybinding, new C03968_agk(this));
        C05125_db.jI.a(c05296_gn9);
        bdC.add(c05296_gn9);
        C05296_gn c05296_gn10 = new C05296_gn(C01883_LC.b("ReplayMod", new Object[0]), C01883_LC.b("Toggle Path Directions", new Object[0]), this.pathDirectionToggleKeybinding, new C03969_agl(this));
        C05125_db.jI.a(c05296_gn10);
        bdC.add(c05296_gn10);
        C05296_gn c05296_gn11 = new C05296_gn(C01883_LC.b("ReplayMod", new Object[0]), C01883_LC.cW("Synchronize Timeline"), this.timelineSyncKeybinding, null);
        C05125_db.jI.a(c05296_gn11);
        bdC.add(c05296_gn11);
    }

    public void azs() {
        if (!bdC.isEmpty()) {
            C05125_db.jI.e(bdC);
            bdC.clear();
        }
    }

    private void azt() {
        C03963_agf c03963_agf = C05125_db.getInstance().fC().ayk();
        if (c03963_agf == null) {
            return;
        }
        C03935_agD c03935_agD = c03963_agf.azm();
        C03990_ahF c03990_ahF = c03935_agD.aAp();
        if (c03990_ahF.aAY().isEmpty()) {
            return;
        }
        C02460_Vx c02460_Vx = C05125_db.minecraft.getRenderManager();
        C02496_Wg c02496_Wg = C05125_db.ja;
        double d2 = c02460_Vx.act();
        double d3 = c02460_Vx.acu();
        double d4 = c02460_Vx.acv();
        C05125_db.iW.aeo();
        C05125_db.iW.aea();
        GL11.glLineWidth((float)3.0f);
        GL11.glEnable((int)2848);
        c02496_Wg.a(1, C02496_Wg.N03373_a.POSITION_COLOR);
        C03989_ahE c03989_ahE = null;
        for (C03989_ahE c03989_ahE2 : c03990_ahF.aAY()) {
            if (c03989_ahE != null) {
                int n;
                int n2 = c03989_ahE.d(C03936_agE.bea).orElse(0);
                if (n2 != (n = c03989_ahE2.d(C03936_agE.bea).orElse(0).intValue())) {
                    c03989_ahE = c03989_ahE2;
                    continue;
                }
                double d5 = 0.0;
                double d6 = 0.0;
                double d7 = 0.0;
                for (int i = 0; i <= 20; ++i) {
                    float f2 = (float)c03989_ahE.getTime() + (float)(c03989_ahE2.getTime() - c03989_ahE.getTime()) * ((float)i / 20.0f);
                    c03935_agD.a((long)f2, this.bdB);
                    double d8 = this.bdB.bdL.bdJ.x - d2;
                    double d9 = this.bdB.bdL.bdJ.y - d3;
                    double d10 = this.bdB.bdL.bdJ.z - d4;
                    if (i > 0) {
                        c02496_Wg.A(d5, d6, d7);
                        c02496_Wg.B(1.0f, 0.0f, 0.0f, 0.6f).endVertex();
                        c02496_Wg.A(d8, d9, d10);
                        c02496_Wg.B(1.0f, 0.0f, 0.0f, 0.6f).endVertex();
                    }
                    if (this.showPathDirection.isTrue() && i > 0 && i % 2 == 0) {
                        Vector3d vector3d = new Vector3d(d8 - d5, d9 - d6, d10 - d7);
                        Vector3d vector3d2 = vector3d.normalize(new Vector3d());
                        Vector3d vector3d3 = vector3d2.cross(d8, d9 - 1.65, d10, new Vector3d()).normalize();
                        Vector3d vector3d4 = new Vector3d(d8 - vector3d.x() / 2.0, d9 - vector3d.y() / 2.0, d10 - vector3d.z() / 2.0);
                        Vector3d vector3d5 = vector3d4.sub((Vector3dc)vector3d2.mul(0.25));
                        Vector3d vector3d6 = vector3d5.add((Vector3dc)vector3d3.mul(0.15));
                        Vector3d vector3d7 = vector3d5.sub((Vector3dc)vector3d3.mul(0.15));
                        c02496_Wg.A(vector3d4.x, vector3d4.y, vector3d4.z).B(1.0f, 0.0f, 0.0f, 0.6f).endVertex();
                        c02496_Wg.A(vector3d7.x, vector3d7.y, vector3d7.z).B(1.0f, 0.0f, 0.0f, 0.6f).endVertex();
                        c02496_Wg.A(vector3d4.x, vector3d4.y, vector3d4.z).B(1.0f, 0.0f, 0.0f, 0.6f).endVertex();
                        c02496_Wg.A(vector3d6.x, vector3d6.y, vector3d6.z).B(1.0f, 0.0f, 0.0f, 0.6f).endVertex();
                    }
                    d5 = d8;
                    d6 = d9;
                    d7 = d10;
                }
            }
            c03989_ahE = c03989_ahE2;
            if (!this.showPathDirection.isTrue() || c03989_ahE2.d(C03936_agE.bdW) == null || !c03989_ahE2.d(C03936_agE.bdW).isPresent() || c03989_ahE2.d(C03936_agE.bdX) == null || !c03989_ahE2.d(C03936_agE.bdX).isPresent()) continue;
            float f3 = c03989_ahE2.d(C03936_agE.bdX).get().aAd();
            float f4 = c03989_ahE2.d(C03936_agE.bdX).get().aAe();
            Vector3dc vector3dc = C02524_XH.M(f4, f3);
            double d11 = c03989_ahE2.d(C03936_agE.bdW).get().x - d2;
            double d12 = c03989_ahE2.d(C03936_agE.bdW).get().y - d3;
            double d13 = c03989_ahE2.d(C03936_agE.bdW).get().z - d4;
            c02496_Wg.A(d11, d12, d13);
            c02496_Wg.B(0.0f, 0.0f, 1.0f, 0.6f).endVertex();
            c02496_Wg.A(d11 + vector3dc.x(), d12 + vector3dc.y(), d13 + vector3dc.z());
            c02496_Wg.B(0.0f, 0.0f, 1.0f, 0.6f).endVertex();
        }
        c02496_Wg.RI();
        C05125_db.iW.aen();
        GL11.glLineWidth((float)1.0f);
        C05125_db.iW.aea();
        for (C03989_ahE c03989_ahE2 : c03990_ahF.aAY()) {
            Set<C03997_ahM> set = c03989_ahE2.aAW();
            if (!set.contains(C03936_agE.bdX) || !set.contains(C03936_agE.bdW)) continue;
            Vector3d vector3d = c03989_ahE2.d(C03936_agE.bdW).get();
            C05125_db.iW.aet();
            C05125_db.iW.z(vector3d.x - d2, vector3d.y - d3, vector3d.z - d4);
            C05125_db.iW.A(-c02460_Vx.getPlayerViewY(), 0.0f, 1.0f, 0.0f);
            C05125_db.iW.A(c02460_Vx.getPlayerViewX(), 1.0f, 0.0f, 0.0f);
            C05125_db.iW.A(180.0f, 0.0f, 0.0f, 1.0f);
            C05125_db.iW.r(0.027777778f, 0.027777778f, 0.027777778f);
            C05125_db.jl.a(bdx);
            C05125_db.iY.c(-9, -9, 0.0f, 0.0f, 18, 18, 18.0f, 18.0f);
            C05125_db.iW.aeu();
        }
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glDisable((int)2848);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void azu() {
        boolean bl = C05125_db.minecraft.getGameSettings().isHideGUI();
        try {
            BufferedImage bufferedImage;
            int n = C05125_db.minecraft.UI();
            int n2 = C05125_db.minecraft.UJ();
            C05125_db.minecraft.getGameSettings().dY(true);
            C05125_db.iW.aet();
            C05125_db.iW.clear(16640);
            C02433_VW c02433_VW = C05125_db.minecraft.Vw();
            c02433_VW.dL(true);
            C05125_db.iW.aen();
            C05125_db.minecraft.Vb().ch(C05125_db.minecraft.US().akf());
            c02433_VW.LN();
            C05125_db.iW.aeu();
            C05125_db.iW.aet();
            c02433_VW.aV(n, n2);
            C05125_db.iW.aeu();
            File file = Files.createTempDir();
            try {
                bdE = true;
                C05125_db.minecraft.Vx().a(file, "replay_mod_tmp_screen", n, n2, c02433_VW, false);
                bufferedImage = ImageIO.read(new File(new File(file, "screenshots"), "replay_mod_tmp_screen"));
            }
            finally {
                file.delete();
                bdE = false;
            }
            int n3 = bufferedImage.getWidth();
            int n4 = bufferedImage.getHeight();
            double d2 = Math.max((double)n / (double)n3, (double)n2 / (double)n4);
            int n5 = Math.min(Math.max(0, (int)((double)n / d2)), n3);
            int n6 = Math.min(Math.max(0, (int)((double)n2 / d2)), n4);
            int n7 = (n3 - n5) / 2;
            int n8 = (n4 - n6) / 2;
            BufferedImage bufferedImage2 = new BufferedImage(1280, 720, 5);
            Graphics2D graphics2D = bufferedImage2.createGraphics();
            graphics2D.drawImage(bufferedImage, 0, 0, 1280, 720, n7, n8, n7 + n5, n8 + n6, null);
            graphics2D.dispose();
            C05125_db.getInstance().fC().bcq.aAE().j(bufferedImage2);
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Screenshot", new Object[0])).lN(C01883_LC.b("Thumbnail has been successfully saved", new Object[0])).a(C03056_aHI.N04018_a.SUCCESS).aC(3000L).byT());
        }
        catch (Throwable throwable) {
            LOGGER.warn("Failed to save thumbnail : " + throwable.getMessage(), throwable);
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Screenshot", new Object[0])).lN(C01883_LC.b("Thumbnail could not be saved", new Object[0])).a(C03056_aHI.N04018_a.ERROR).aC(3000L).byT());
        }
        finally {
            C05125_db.minecraft.getGameSettings().dY(bl);
        }
    }

    private void a(List list, C02613_Yr c02613_Yr) {
        list.add(new C03970_agm(this, c02613_Yr));
    }

    public MutableBoolean azv() {
        return this.rememberHiddenPlayers;
    }

    public MutableBoolean azw() {
        return this.autoStartRecording;
    }

    public MutableBoolean azx() {
        return this.dontShowVideoRendered;
    }

    public MutableBoolean azy() {
        return this.showNameTags;
    }

    public MutableBoolean azz() {
        return this.useCustomCommand;
    }

    public MutableBoolean azA() {
        return this.forceChunkLoading;
    }

    public String azB() {
        return this.customCommand;
    }

    public void gd(String string) {
        this.customCommand = string;
    }

    public C04067_aid.N05198_a azC() {
        return this.videoEncoderPreset;
    }

    public void c(C04067_aid.N05198_a n05198_a) {
        this.videoEncoderPreset = n05198_a;
    }

    public MutableInt azD() {
        if (this.videoHeight.getValue() == -1) {
            this.videoHeight.setValue(C05125_db.minecraft.UJ());
        }
        this.videoHeight.setValue(this.videoHeight.getValue() - this.videoHeight.getValue() % 2);
        return this.videoHeight;
    }

    public MutableInt azE() {
        if (this.videoWidth.getValue() == -1) {
            this.videoWidth.setValue(C05125_db.minecraft.UI());
        }
        this.videoWidth.setValue(this.videoWidth.getValue() - this.videoWidth.getValue() % 2);
        return this.videoWidth;
    }

    public MutableInt azF() {
        return this.videoBitrate;
    }

    public MutableInt azG() {
        return this.videoFrameRate;
    }

    public String azH() {
        return this.videoOutputDir;
    }

    public void ge(String string) {
        this.videoOutputDir = string;
    }

    public C05295_gm azI() {
        return this.eventMarkerKeybinding;
    }

    public C05295_gm azJ() {
        return this.thumbnailKeybinding;
    }

    public C05295_gm azK() {
        return this.clearKeyframesKeybinding;
    }

    public C05295_gm azL() {
        return this.openKeyframePresetsKeybinding;
    }

    public C05295_gm azM() {
        return this.pauseKeybinding;
    }

    public C05295_gm azN() {
        return this.playerOverviewKeybinding;
    }

    public C05295_gm azO() {
        return this.quickModeKeybinding;
    }

    public C05295_gm azP() {
        return this.settingsKeybinding;
    }

    public C05295_gm azQ() {
        return this.effectsKeyBinding;
    }

    public C05295_gm azR() {
        return this.resetCameraTiltKeybinding;
    }

    public C05295_gm azS() {
        return this.rollClockwiseKeybinding;
    }

    public C05295_gm azT() {
        return this.rollCounterclockwiseKeybinding;
    }

    public C05295_gm azU() {
        return this.timelineSyncKeybinding;
    }

    public C05295_gm azV() {
        return this.lightingToggleKeybinding;
    }

    public C05295_gm azW() {
        return this.pathToggleKeybinding;
    }

    public C05295_gm azX() {
        return this.pathDirectionToggleKeybinding;
    }

    public C05295_gm azY() {
        return this.deleteKeyframesKeybind;
    }

    @C02746_aBQ
    public static boolean shouldRenderNameTags() {
        if (!C05125_db.getInstance().getWrapper().getActiveModProfile().getReplay().isEnabled()) {
            return true;
        }
        if (C05125_db.getInstance().fC().ayw()) {
            return C05125_db.getInstance().getWrapper().getActiveModProfile().getReplay().showNameTags.isTrue();
        }
        return true;
    }

    public static boolean D(Object object) {
        return object instanceof C04009_ahY && !((C04009_ahY)object).dK();
    }

    @Override
    public boolean isForceDisabled() {
        return super.isForceDisabled();
    }

    public boolean azZ() {
        C03897_afS c03897_afS = C05125_db.getInstance().fC();
        if (this.isEnabled() && !c03897_afS.ayw()) {
            if (!this.isPaused() && !c03897_afS.isRecording()) {
                return false;
            }
            this.bdG = this.cx;
            boolean bl = this.cx = !this.bdG;
            if (c03897_afS.isRecording() && this.cx && C05125_db.minecraft.kA() != null) {
                c03897_afS.stopRecording();
            } else {
                c03897_afS.startRecording();
            }
            return true;
        }
        return false;
    }

    public boolean isPaused() {
        return this.cx;
    }

    public boolean aAa() {
        return this.bdG;
    }

    public static boolean aAb() {
        C02608_Ym c02608_Ym = C05125_db.getInstance().getActiveModProfile();
        if (c02608_Ym == null) {
            return false;
        }
        C03964_agg c03964_agg = c02608_Ym.getReplay();
        C03934_agC c03934_agC = c03964_agg.azo();
        if (!c03934_agC.bdM.isRecording()) {
            return false;
        }
        if (c03964_agg.azA().isTrue()) {
            return true;
        }
        return c03934_agC.frames == 0;
    }

    static /* synthetic */ void a(C03964_agg c03964_agg) {
        c03964_agg.azu();
    }

    static /* synthetic */ MutableBoolean b(C03964_agg c03964_agg) {
        return c03964_agg.showPath;
    }

    static /* synthetic */ MutableBoolean c(C03964_agg c03964_agg) {
        return c03964_agg.showPathDirection;
    }
}

