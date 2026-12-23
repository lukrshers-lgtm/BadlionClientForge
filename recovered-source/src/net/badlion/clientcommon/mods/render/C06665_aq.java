/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.clientcommon.mods.render;

import com.google.common.collect.ImmutableList;
import java.io.File;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01409_CF;
import net.badlion.a.C01412_CI;
import net.badlion.a.C01448_Cs;
import net.badlion.a.C01449_Ct;
import net.badlion.a.C01450_Cu;
import net.badlion.a.C01453_Cx;
import net.badlion.a.C01455_Cz;
import net.badlion.a.C01606_Fr;
import net.badlion.a.C01730_II;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01796_JV;
import net.badlion.a.C01869_Kp;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02467_WD;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02566_Xx;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02583_YN;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02663_Zo;
import net.badlion.a.C02668_Zt;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C03637_aaX;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05657_nd;
import net.badlion.a.C05823_qk;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.a.C06312_zw;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.crosshair.C06775_a;
import net.badlion.clientcommon.mods.render.crosshair.C06776_b;
import net.badlion.clientcommon.mods.render.crosshair.Preset;
import net.badlion.clientcommon.mods.render.crosshair.PresetSnapshot;
import net.badlion.clientcommon.util.C06891_F;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C06956_ap;
import net.badlion.clientcommon.util.C06966_az;
import net.badlion.clientcommon.util.C07027_cb;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.lwjgl.opengl.GL11;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class C06665_aq
extends C02615_Yt {
    public static final int cbd = 16;
    public static final int cbe = 64;
    private static final Preset cbf = new Preset("blc/crosshair/crosshair1.png");
    private static final ImmutableList<Preset> cbg = ImmutableList.builder().add((Object)cbf).addAll(C06665_aq.bdZ()).build();
    private static final long cbh = TimeUnit.SECONDS.toMillis(20L);
    @C02746_aBQ
    private final MutableDouble widthS = new MutableDouble(5.0);
    @C02746_aBQ
    public float width;
    @C02746_aBQ
    private final MutableDouble heightS = new MutableDouble(5.0);
    @C02746_aBQ
    public float height;
    @C02746_aBQ
    private final MutableDouble gapS = new MutableDouble(0.0);
    @C02746_aBQ
    public float gap;
    @C02746_aBQ
    private final MutableDouble thicknessS = new MutableDouble(2.0);
    @C02746_aBQ
    public float thickness;
    @C02746_aBQ
    public final MutableDouble outlineThickness = new MutableDouble(1.0);
    @C02746_aBQ
    public final MutableDouble dotSize = new MutableDouble(1.0);
    @C02746_aBQ
    public final MutableDouble multiplier = new MutableDouble(1.0);
    @C02746_aBQ
    private final C06966_az visibleHideGui = new C06966_az(true);
    @C02746_aBQ
    private final C06966_az visibleDebugScreen = new C06966_az(true);
    @C02746_aBQ
    private final C06966_az visibleSpectatorMode = new C06966_az(true);
    @C02746_aBQ
    private final C06966_az visibleThirdPerson = new C06966_az(false);
    @C02746_aBQ
    private final C06966_az highlightPlayer = new C06966_az(false);
    @C02746_aBQ
    private final C06966_az highlightHostile = new C06966_az(false);
    @C02746_aBQ
    private final C06966_az highlightPassive = new C06966_az(false);
    @C02746_aBQ
    private final C06966_az dynamicBow = new C06966_az(false);
    @C02746_aBQ
    private final C06966_az dynamicAttack = new C06966_az(false);
    @C02746_aBQ
    public final C06966_az outline = new C06966_az(true);
    @C02746_aBQ
    public final C06966_az dotOutline = new C06966_az(false);
    @C02746_aBQ
    public final C06966_az dot = new C06966_az(false);
    @C02746_aBQ
    public final C06966_az vanillaBlendering = new C06966_az(false);
    @C02746_aBQ
    public C02797_aCO crosshairColor = new C02797_aCO(-15732736);
    @C02746_aBQ
    private C02797_aCO playerColor = new C02797_aCO(-16777216);
    @C02746_aBQ
    private C02797_aCO hostileColor = new C02797_aCO(-16777216);
    @C02746_aBQ
    private C02797_aCO passiveColor = new C02797_aCO(-16777216);
    @C02746_aBQ
    public C02797_aCO outlineColor = new C02797_aCO(-16777216);
    @C02746_aBQ
    public C02797_aCO dotColor = new C02797_aCO(-16777216);
    @C02746_aBQ
    private C02797_aCO shiftColor = new C02797_aCO(-261373, false);
    @C02746_aBQ
    private final MutableDouble shiftThreshold = new MutableDouble(4.5);
    @C02746_aBQ
    public N08190_b selected = N08190_b.CROSS;
    @C02746_aBQ
    public N08189_a dotType = N08189_a.CIRCLE;
    @C02746_aBQ
    public final MutableBoolean useGuiModScale = new MutableBoolean(false);
    @C02754_aBY(bpX="3.10")
    @C02746_aBQ
    private C06775_a mode = C06775_a.CUSTOM;
    @C02754_aBY(bpX="3.10")
    @C02746_aBQ
    private final C02797_aCO presetColor = new C02797_aCO(-1);
    @C02754_aBY(bpX="3.10")
    @C02746_aBQ
    private Preset preset = cbf;
    @C02746_aBQ
    private final List<Preset> savedPresets = new ArrayList<Preset>();
    @C02746_aBQ
    private final Set<Preset> favourites = new HashSet<Preset>();
    @C02746_aBQ
    private final Set<Preset> favouritesSaved = new HashSet<Preset>();
    @C02754_aBY(bpX="3.10")
    @C02746_aBQ
    private C06776_b scale = C06776_b.AUTO;
    @C02754_aBY(bpX="3.10")
    @C02746_aBQ
    private final MutableDouble bonusScale = new MutableDouble(0.0);
    @C02754_aBY(bpX="3.10")
    @C02746_aBQ
    private final MutableBoolean presetVanillaBlending = new MutableBoolean(false);
    @C02754_aBY(bpX="4.0")
    @C02746_aBQ
    private String currentCanvasCrosshair;
    @C02754_aBY(bpX="4.0")
    @C02746_aBQ
    private int canvasSize = 16;
    @C02754_aBY(bpX="4.0")
    @C02746_aBQ
    private C02797_aCO pencilColor = new C02797_aCO(-1);
    @C02754_aBY(bpX="4.0")
    @C02746_aBQ
    private C01448_Cs.N02205_a mirrorType = C01448_Cs.N02205_a.NONE;
    private transient C01449_Ct aaN;
    private transient C01449_Ct.N02207_a cbi;
    @C02746_aBQ
    private boolean migratedBlending = false;
    private transient C02797_aCO caC;
    private final transient C02797_aCO cbj = new C02797_aCO(-1, false);
    private transient long cbk = -1L;
    public transient boolean cbl = false;

    private static List<Preset> bdZ() {
        ArrayList<Preset> arrayList = new ArrayList<Preset>();
        int n = 2;
        while (C06665_aq.class.getResource("/assets/minecraft/blc/crosshair/crosshair" + n + ".png") != null) {
            arrayList.add(new Preset("blc/crosshair/crosshair" + n + ".png"));
            ++n;
        }
        return arrayList;
    }

    public C06665_aq() {
        super(C01883_LC.cW("Crosshair"), C01883_LC.cW("Customize your in-game crosshair"), false, C02618_Yw.POPULAR, C02618_Yw.PVP);
        this.iconDimension = new C06935_aU(76, 76);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931700-Crosshair-Mod");
        this.names.addAll(Arrays.asList("Reticle", "+", "Aim"));
        this.forceAddMod = true;
    }

    @Override
    public void init() {
        if (this.selected == null) {
            this.selected = N08190_b.CROSS;
        }
        if (this.mode == null) {
            this.mode = C06775_a.CUSTOM;
        }
        this.registerEvent(C06391_a.RENDER_GAME);
        this.registerEvent(C06391_a.TICK_EVENT);
        super.init();
        this.width = this.widthS.floatValue();
        this.height = this.heightS.floatValue();
        this.gap = this.gapS.floatValue();
        this.thickness = this.thicknessS.floatValue();
        if (!this.migratedBlending) {
            this.migratedBlending = true;
            this.presetColor.setEnabled(!this.presetVanillaBlending.booleanValue());
            this.crosshairColor.setEnabled(!this.vanillaBlendering.booleanValue());
        }
        C06966_az c06966_az = C05125_db.getInstance().getActiveModProfile().getBetterframesConfig().getCrosshairInF5();
        if (this.visibleThirdPerson.getValue() != c06966_az.getValue()) {
            c06966_az.setValue(this.visibleThirdPerson.getValue());
        }
        this.aaN = new C01449_Ct(this);
        this.aaN.CV();
        if (this.currentCanvasCrosshair != null) {
            this.cbi = this.aaN.CZ().get(this.currentCanvasCrosshair);
        }
        if (this.cbi == null) {
            this.currentCanvasCrosshair = null;
        }
    }

    @Override
    public void reset() {
        this.crosshairColor = new C02797_aCO(-16711936);
        this.playerColor = new C02797_aCO(-16777216);
        this.hostileColor = new C02797_aCO(-16777216);
        this.passiveColor = new C02797_aCO(-16777216);
        this.outlineColor = new C02797_aCO(-16777216);
        this.dotColor = new C02797_aCO(-16777216);
        this.shiftColor = new C02797_aCO(-261373, false);
        this.selected = N08190_b.CROSS;
        this.visibleDebugScreen.setValue(true);
        this.visibleSpectatorMode.setValue(true);
        this.visibleThirdPerson.setValue(false);
        C05125_db.getInstance().getActiveModProfile().getBetterframesConfig().getCrosshairInF5().setValue(false);
        this.highlightPlayer.setValue(false);
        this.highlightHostile.setValue(false);
        this.highlightPassive.setValue(false);
        this.dynamicBow.setValue(false);
        this.dynamicAttack.setValue(false);
        this.outline.setValue(true);
        this.dotOutline.setValue(false);
        this.dot.setValue(false);
        this.vanillaBlendering.setValue(false);
        this.dotType = N08189_a.CIRCLE;
        this.dotSize.setValue(1.0);
        this.width = 5.0f;
        this.widthS.setValue(5.0);
        this.height = 5.0f;
        this.heightS.setValue(5.0);
        this.gap = 0.0f;
        this.gapS.setValue(0.0);
        this.thickness = 2.0f;
        this.thicknessS.setValue(2.0);
        this.outlineThickness.setValue(1.0);
        this.multiplier.setValue(1.0);
        this.shiftThreshold.setValue(4.5);
        this.useGuiModScale.setValue(false);
        this.mode = C06775_a.CUSTOM;
        this.presetColor.setEnabled(true);
        this.presetColor.setColor(-1);
        this.presetColor.d(C02797_aCO.N03726_a.STATIC);
        this.preset = cbf;
        this.scale = C06776_b.AUTO;
        this.bonusScale.setValue(0.0);
        this.favourites.clear();
        this.favouritesSaved.clear();
        this.savedPresets.clear();
        this.presetVanillaBlending.setValue(false);
        this.cbk = -1L;
        this.visibleHideGui.setValue(true);
        super.reset();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        if (this.mode.isPreset()) {
            return this.do(f2);
        }
        switch (this.mode) {
            case CUSTOM: {
                return this.dp(f2);
            }
            case PRESET: {
                return this.do(f2);
            }
            case CANVAS: {
                return this.dn(f2);
            }
        }
        throw new UnsupportedOperationException("Unsupported mode " + (Object)((Object)this.mode));
    }

    private void a(float f2, C02587_YR c02587_YR) {
        c02587_YR.b(C01883_LC.b("Mode", new Object[0]), new C01453_Cx(f2, this.mode, c06775_a -> {
            this.mode = c06775_a;
            this.refreshSettingsPage();
        }));
    }

    public Map<String, Map<C06310_zu<?>, String>> dn(float f2) {
        boolean bl;
        Object object;
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        this.a(f2, c02585_YP.a(C02580_YK.NONE));
        C02587_YR c02587_YR = c02585_YP.a(C02580_YK.NONE);
        int[] nArray = null;
        if (this.cbi != null) {
            this.canvasSize = this.cbi.getWidth();
            object = this.cbi.Db();
            nArray = new int[((int[])object).length];
            System.arraycopy(object, 0, nArray, 0, ((int[])object).length);
        }
        object = (C01448_Cs)new C01448_Cs(this.canvasSize, this.canvasSize, nArray, this.pencilColor, this.aaN, this::bem, this).R(18.0f);
        C01455_Cz c01455_Cz = new C01455_Cz(() -> this.c((C01448_Cs)object));
        ((C06310_zu)object).d(c01455_Cz);
        c02587_YR.K((C06310_zu<?>)object);
        float f3 = f2;
        float f4 = -32.0f;
        boolean bl2 = bl = C05125_db.getInstance().fu().hl() != C05657_nd.CENTER;
        if (bl) {
            f3 += 295.0f;
            f4 = -24.0f;
        }
        C01606_Fr c01606_Fr = new C01606_Fr(f3 - 295.0f);
        c01606_Fr.d(new C06310_zu[]{(C06310_zu)new C02654_Zf<Integer>(C01883_LC.b("Canvas size", new Object[0]), Integer.valueOf(this.canvasSize), this.bea(), arg_0 -> this.a((C01448_Cs)object, arg_0), n -> n + "x").a(this, f3 - 295.0f).getValue(), (C06310_zu)new C02654_Zf<C01448_Cs.N02205_a>(C01883_LC.b("Mirror", new Object[0]), this.mirrorType, C01448_Cs.N02205_a.VALUES, n02205_a -> {
            this.mirrorType = n02205_a;
        }, C01448_Cs.N02205_a::getNameName).a(this, f3 - 295.0f).getValue(), (C06310_zu)new C02659_Zk(C01883_LC.b("Pencil Color", new Object[0]), this.pencilColor).aoL().a(this, f3 - 295.0f).getValue(), ((C06309_zt)((C06309_zt)((C06309_zt)((C06309_zt)new C06309_zt().R(8.0f)).a(new C01869_Kp(f3 - 295.0f + f4), new C01869_Kp(40.0f))).a(new C01796_JV(C06312_zw.N07716_b.ROW, C06312_zw.N07717_c.FLEX_END))).Bb()).d(new C06310_zu[]{nArray != null ? ((C01348_Ay)((C01348_Ay)((C01348_Ay)new C01348_Ay().p(40.0f, 40.0f)).R(8.0f)).d((C06310_zu)((C01328_Ae)new C01328_Ae(C05272_gP.vt).p(24.0f, 24.0f)).m(8.0f, 8.0f), new C01730_II(C01883_LC.b("New", new Object[0]), new String[0]))).f(() -> this.b((C01448_Cs)object)) : null, ((C01348_Ay)((C01348_Ay)((C01348_Ay)new C01348_Ay().p(40.0f, 40.0f)).R(8.0f)).d((C06310_zu)((C01328_Ae)new C01328_Ae(C05272_gP.vJ).p(24.0f, 24.0f)).m(8.0f, 8.0f), new C01730_II(C01883_LC.b("Save", new Object[0]), new String[0]))).f(() -> this.a((C01448_Cs)object)), nArray != null ? ((C01348_Ay)((C01348_Ay)((C01348_Ay)new C01348_Ay().p(40.0f, 40.0f)).R(8.0f)).d((C06310_zu)((C01328_Ae)new C01328_Ae(C05272_gP.vk).p(24.0f, 24.0f)).m(8.0f, 8.0f), new C01730_II(C01883_LC.b("Delete", new Object[0]), new String[0]))).f(() -> {
            this.aaN.a(this.cbi);
            this.bed();
        }) : null, ((C01348_Ay)((C01348_Ay)((C01348_Ay)new C01348_Ay().p(40.0f, 40.0f)).R(8.0f)).d((C06310_zu)((C01328_Ae)new C01328_Ae(C05272_gP.vd).p(24.0f, 24.0f)).m(8.0f, 8.0f), new C01730_II(C01883_LC.b("Open Folder", new Object[0]), new String[0]))).f(() -> {
            File file = this.aaN.CY();
            if (file != null) {
                C05125_db.minecraft.k(file);
            }
        })})});
        c02587_YR.K(c01606_Fr);
        Map<String, C01449_Ct.N02207_a> map = this.aaN.CZ();
        if (!map.isEmpty()) {
            C02587_YR c02587_YR2 = c02585_YP.fg(C01883_LC.cW("Saved Crosshairs"));
            C06309_zt c06309_zt = (C06309_zt)((C06309_zt)new C06309_zt().a(new C01796_JV(C06312_zw.N07716_b.ROW, C06312_zw.N07717_c.FLEX_START))).h(f2 - 20.0f, 1.0f, f2, Float.MAX_VALUE);
            c02587_YR2.K(c06309_zt);
            for (C01449_Ct.N02207_a n02207_a : map.values()) {
                c06309_zt.y((C06310_zu<?>)((C01348_Ay)((C01348_Ay)((C01348_Ay)new C01348_Ay().y((C06310_zu)((C01328_Ae)new C01328_Ae(n02207_a.getKey()).p(64.0f, 64.0f)).m(4.0f, 4.0f))).p(72.0f, 72.0f)).i(8.0f, 2.0f, 8.0f, 8.0f)).f(() -> this.a(n02207_a, (C01448_Cs)object)));
            }
        }
        return c02585_YP.r(this);
    }

    private Integer[] bea() {
        int n = (int)(1.0 + C02524_XH.log2(64.0) - C02524_XH.log2(16.0));
        Integer[] integerArray = new Integer[n];
        for (int i = 0; i < n; ++i) {
            integerArray[i] = (int)Math.pow(2.0, (double)i + C02524_XH.log2(16.0));
        }
        return integerArray;
    }

    public Map<String, Map<C06310_zu<?>, String>> do(float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        this.a(f2, c02585_YP.a(C02580_YK.NONE));
        if (C05125_db.eX()) {
            c02585_YP.a(C02580_YK.NONE).K(new C01450_Cu(false, false));
        }
        if (this.preset != null && this.preset.getSnapshot() == null) {
            c02585_YP.a(C02580_YK.GENERAL).a(new C02659_Zk(C01883_LC.b("Color", new Object[0]), this.presetColor).aoL().a(new MutableBoolean(this.presetColor.isEnabled()), (Boolean bl) -> this.presetVanillaBlending.setValue(!this.presetColor.isEnabled())), new C02663_Zo(C01883_LC.b("Scale", new Object[0]), C01883_LC.b("Use slider for extra scaling", new Object[0]), this.bonusScale, -0.5f, 0.5f, 0.01f).a(this.scale).N((C06776_b c06776_b) -> {
                this.scale = c06776_b;
            }));
        }
        c02585_YP.fg(C01883_LC.cW("Presets")).b(C01883_LC.b("Presets", new Object[0]), new C01409_CF(this, f2, this.favourites, (List<Preset>)cbg, preset -> {
            this.preset = preset;
        }));
        if (!this.savedPresets.isEmpty()) {
            c02585_YP.fg(C01883_LC.cW("Saved Presets")).K(new C01409_CF(this, f2, this.favouritesSaved, this.savedPresets, preset -> {
                this.preset = preset;
            }));
        }
        return c02585_YP.r(this);
    }

    public Map<String, Map<C06310_zu<?>, String>> dp(float f3) {
        C02585_YP c02585_YP = new C02585_YP(this, f3);
        this.a(f3, c02585_YP.a(C02580_YK.NONE));
        C02587_YR c02587_YR = c02585_YP.a(C05125_db.eX() ? C02580_YK.NONE : C02580_YK.GENERAL);
        boolean bl2 = C05125_db.eX();
        if (bl2) {
            c02587_YR.K(new C01450_Cu(true, true));
        }
        C02587_YR c02587_YR2 = c02585_YP.a(C02580_YK.ADVANCED);
        c02587_YR.a(bl2 ? null : new C02657_Zi(C01883_LC.b("Gui Mod Crosshair Scale", new Object[0]), this.useGuiModScale), bl2 ? null : new C02657_Zi(C01883_LC.b("Crosshair Dot Outline", new Object[0]), this.dotOutline), new C02654_Zf<N08190_b>(C01883_LC.b("Crosshair Type", new Object[0]), this.selected, N08190_b.values(), n08190_b -> {
            this.selected = n08190_b;
        }), bl2 ? null : new C02654_Zf<N08189_a>(C01883_LC.b("Dot Type", new Object[0]), this.dotType, N08189_a.values(), n08189_a -> {
            this.dotType = n08189_a;
        }), new C02661_Zm(C01883_LC.b("Width", new Object[0]), (c01764_Iq, f2) -> {
            this.width = f2;
            this.widthS.setValue((double)f2);
        }, this.widthS.floatValue(), 1.0f, 40.0f, 1.0f), new C02661_Zm(C01883_LC.b("Height", new Object[0]), (c01764_Iq, f2) -> {
            this.height = f2;
            this.heightS.setValue((double)f2);
        }, this.heightS.floatValue(), 1.0f, 40.0f, 1.0f), new C02661_Zm(C01883_LC.b("Gap", new Object[0]), (c01764_Iq, f2) -> {
            this.gap = f2;
            this.gapS.setValue((double)f2);
        }, this.gapS.floatValue(), 0.0f, 40.0f, 1.0f), new C02661_Zm(C01883_LC.b("Thickness", new Object[0]), (c01764_Iq, f2) -> {
            this.thickness = f2;
            this.thicknessS.setValue((double)f2);
        }, this.thicknessS.floatValue(), 1.0f, 10.0f, 1.0f));
        if (!bl2) {
            c02587_YR.a(new C02584_YO[]{new C02661_Zm(C01883_LC.b("Dot Size", new Object[0]), this.dotSize, 1.0f, 10.0f, 1.0f)});
            c02585_YP.a(C02580_YK.COLOR).a(new C02659_Zk(C01883_LC.b("Crosshair", new Object[0]), this.crosshairColor).aoL().a(new MutableBoolean(this.crosshairColor.isEnabled()), (Boolean bl) -> this.vanillaBlendering.setValue(!this.crosshairColor.isEnabled())), new C02668_Zt(C01883_LC.b("Outline", new Object[0]), this.outlineColor, this.outline).aoL(), new C02668_Zt(C01883_LC.b("Dot", new Object[0]), this.dotColor, this.dot).aoL());
        }
        if (bl2) {
            c02587_YR.a(new C02659_Zk(C01883_LC.b("Color", new Object[0]), this.crosshairColor).aoL().a(new MutableBoolean(this.crosshairColor.isEnabled()), (Boolean bl) -> this.vanillaBlendering.setValue(!this.crosshairColor.isEnabled())), new C02668_Zt(C01883_LC.b("Outline", new Object[0]), this.outlineColor).aoL().a(this.outline, (Boolean bl) -> this.refreshSettingsPage()), !this.outlineColor.isEnabled() ? null : new C02661_Zm(C01883_LC.b("Outline Size", new Object[0]), this.outlineThickness, 1.0f, 10.0f, 1.0f), new C02668_Zt(C01883_LC.b("Dot", new Object[0]), this.dotColor).aoL().a(this.dot, (Boolean bl) -> this.refreshSettingsPage()), !this.dotColor.isEnabled() ? null : new C02661_Zm(C01883_LC.b("Dot Size", new Object[0]), this.dotSize, 1.0f, 10.0f, 1.0f));
            C05657_nd c05657_nd = C05125_db.getInstance().fu().hl();
            float f4 = c05657_nd != C05657_nd.CENTER ? f3 : f3 / 2.0f - 36.0f;
            C01606_Fr c01606_Fr = new C01606_Fr(f4);
            Iterator<C02583_YN> iterator = c02587_YR.getElements().iterator();
            while (iterator.hasNext()) {
                C02583_YN c02583_YN = iterator.next();
                if (!(c02583_YN instanceof C02584_YO)) continue;
                iterator.remove();
                C06310_zu c06310_zu = (C06310_zu)c02583_YN.a(this, f4).getValue();
                c01606_Fr.G(c06310_zu);
            }
            c02587_YR.K(c01606_Fr);
        }
        c02587_YR2.a(!bl2 ? null : new C02654_Zf<N08189_a>(C01883_LC.b("Dot Type", new Object[0]), this.dotType, N08189_a.values(), n08189_a -> {
            this.dotType = n08189_a;
        }), !bl2 ? null : new C02657_Zi(C01883_LC.b("Gui Mod Crosshair Scale", new Object[0]), this.useGuiModScale), !bl2 ? null : new C02657_Zi(C01883_LC.b("Crosshair Dot Outline", new Object[0]), this.dotOutline), new C02657_Zi(C01883_LC.b("Show in Third Person", new Object[0]), this.visibleThirdPerson, mutableBoolean -> C05125_db.getInstance().getActiveModProfile().getBetterframesConfig().getCrosshairInF5().setValue(mutableBoolean.getValue())), new C02657_Zi(C01883_LC.b("Highlight Hostile Mobs", new Object[0]), this.highlightHostile), new C02657_Zi(C01883_LC.b("Highlight Passive Mobs", new Object[0]), this.highlightPassive), new C02657_Zi(C01883_LC.b("Highlight Players", new Object[0]), this.highlightPlayer), new C02657_Zi(C01883_LC.b("Visible in Debug Screen", new Object[0]), this.visibleDebugScreen), new C02657_Zi(C01883_LC.b("Visible in Spectator Mode", new Object[0]), this.visibleSpectatorMode), new C02657_Zi(C01883_LC.b("Visible in Hide GUI", new Object[0]), this.visibleHideGui), new C02657_Zi(C01883_LC.b("Dynamic Bow Animation", new Object[0]), this.dynamicBow), new C02657_Zi(C01883_LC.b("Dynamic Attack Animation", new Object[0]), this.dynamicAttack), bl2 ? null : new C02657_Zi(C01883_LC.b("Vanilla Blending", new Object[0]), C01883_LC.b("Makes the crosshair color change depending on what you are looking at.", new Object[0]), this.vanillaBlendering), new C02668_Zt(C01883_LC.b("Health Color Shift", new Object[0]), this.shiftColor).aoL(), new C02659_Zk(C01883_LC.b("Player Color", new Object[0]), this.playerColor).aoL(), new C02659_Zk(C01883_LC.b("Hostile Color", new Object[0]), this.hostileColor).aoL(), new C02659_Zk(C01883_LC.b("Passive Color", new Object[0]), this.passiveColor).aoL(), bl2 ? null : new C02661_Zm(C01883_LC.b("Outline Thickness", new Object[0]), this.outlineThickness, 1.0f, 10.0f, 1.0f), new C02661_Zm(C01883_LC.b("Size Multiplier", new Object[0]), this.multiplier, 1.0f, 4.0f, 1.0f), new C02661_Zm(C01883_LC.b("Health Color Shift Threshold", new Object[0]), this.shiftThreshold, 0.5f, 9.5f, 1.0f));
        this.crosshairColor.init();
        this.playerColor.init();
        this.hostileColor.init();
        this.passiveColor.init();
        this.outlineColor.init();
        this.dotColor.init();
        this.shiftColor.init();
        return c02585_YP.r(this);
    }

    public void beb() {
        C05823_qk c05823_qk = new C05823_qk(C01883_LC.b("Save to Presets", new Object[0]), C01883_LC.b("Are you sure you want to save this crosshair to Presets?", new Object[0]), C01883_LC.b("Yes", new Object[0]), C01883_LC.b("No", new Object[0]), bl -> {
            if (bl.booleanValue()) {
                long l = System.currentTimeMillis() - this.cbk;
                if (l < cbh) {
                    l = (long)Math.ceil((double)(cbh - l) / 1000.0);
                    C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Crosshair", new Object[0])).lN(C01883_LC.b("Please wait {0} seconds before saving another crosshair to Presets", l)).a(C03056_aHI.N04018_a.ERROR).byT());
                    return;
                }
                PresetSnapshot presetSnapshot = new PresetSnapshot(this.selected, this.dotType, this.widthS.floatValue(), this.heightS.floatValue(), this.gapS.floatValue(), this.thicknessS.floatValue(), this.outlineThickness.floatValue(), this.dotSize.floatValue(), this.multiplier.floatValue(), this.outline.booleanValue(), this.dot.booleanValue(), this.dotOutline.booleanValue(), this.useGuiModScale.booleanValue(), this.crosshairColor.brl(), this.outlineColor.brl(), this.dotColor.brl());
                Preset preset = new Preset(String.valueOf(presetSnapshot.hashCode()), presetSnapshot);
                if (this.savedPresets.contains(preset)) {
                    C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Crosshair", new Object[0])).lN(C01883_LC.b("You already have that crosshair saved in Presets!", new Object[0])).a(C03056_aHI.N04018_a.ERROR).byT());
                    return;
                }
                this.savedPresets.add(preset);
                this.cbk = System.currentTimeMillis();
            }
        });
        C05125_db.getInstance().fI().a((C06223_yM)c05823_qk, true);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05206_fC) {
            if (this.isEnabled()) {
                if (C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getCrosshairInF5().isFalse() && C05125_db.minecraft.getGameSettings().ahg() > 0) {
                    return;
                }
                this.a(false, false, null);
                C05125_db.iW.ci(1.0f);
            }
        } else if (event instanceof C05223_fT) {
            this.crosshairColor.awr();
            if (this.shiftColor.isEnabled()) {
                this.shiftColor.awr();
            }
            this.playerColor.awr();
            this.hostileColor.awr();
            this.passiveColor.awr();
            this.outlineColor.awr();
            this.dotColor.awr();
            this.presetColor.awr();
            for (Preset preset : this.savedPresets) {
                if (preset.getSnapshot() == null) continue;
                preset.getSnapshot().tickColors();
            }
        }
        super.onEvent(event);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a(boolean bl, boolean bl2, PresetSnapshot presetSnapshot) {
        boolean bl3;
        if (this.mode == C06775_a.CANVAS && this.currentCanvasCrosshair != null) {
            this.bec();
            return;
        }
        boolean bl4 = bl3 = this.mode.isPreset() && this.preset != null;
        if (bl3 && presetSnapshot == null && this.preset.getSnapshot() == null) {
            this.gm(bl && !bl2);
            return;
        }
        PresetSnapshot presetSnapshot2 = presetSnapshot != null ? presetSnapshot : (bl3 ? this.preset.getSnapshot() : null);
        boolean bl5 = this.vanillaBlendering.booleanValue();
        if (presetSnapshot2 != null) {
            presetSnapshot2.apply(this);
            if (bl && bl2) {
                this.thickness /= 2.0f;
                this.thickness = Math.max(2.0f, this.thickness);
                this.outlineThickness.setValue((double)(this.outlineThickness.floatValue() / 2.0f));
                this.vanillaBlendering.setValue(false);
            } else {
                this.vanillaBlendering.setValue(this.presetVanillaBlending.booleanValue());
            }
        }
        double d2 = this.multiplier.doubleValue();
        try {
            if (bl && !bl2) {
                this.multiplier.setValue(1.0);
            }
            this.gl(bl);
        }
        finally {
            this.multiplier.setValue(d2);
            if (presetSnapshot2 != null) {
                presetSnapshot2.restore(this);
                this.vanillaBlendering.setValue(bl5);
            }
        }
    }

    public void gl(boolean bl) {
        boolean bl2;
        boolean bl3;
        C03637_aaX c03637_aaX;
        C07027_cb c07027_cb = new C07027_cb();
        float f2 = this.multiplier.floatValue();
        if (C05125_db.getInstance().fr().is1_17AndUp()) {
            f2 /= (float)c07027_cb.getScaleFactor();
        }
        if (this.useGuiModScale.booleanValue() && (c03637_aaX = C05125_db.getInstance().getWrapper().getActiveModProfile().getGuiMod()).isEnabled()) {
            f2 *= (float)C06891_F.ig(c03637_aaX.aqh());
            if (c03637_aaX.aqi() != 0.0) {
                f2 = (float)((double)f2 + (double)f2 * c03637_aaX.aqi());
            }
        }
        float f3 = (float)C05125_db.minecraft.UI() / 2.0f;
        float f4 = (float)C05125_db.minecraft.UJ() / 2.0f;
        if (this.thickness % 2.0f != 0.0f) {
            if (f3 % 2.0f == 0.0f) {
                f3 += 1.0f;
            }
            if (f4 % 2.0f == 0.0f) {
                f4 -= 1.0f;
            }
        }
        if (bl) {
            f3 = 0.0f;
            f4 = 0.0f;
            f2 = 1.0f;
        }
        C05125_db.iW.aet();
        boolean bl4 = bl3 = C05125_db.minecraft.getGameSettings().ahg() > 0;
        if (this.vanillaBlendering.isTrue() && (!bl3 || this.visibleThirdPerson.getValue().booleanValue())) {
            C05125_db.iW.aea();
            C05125_db.iW.o(775, 769, 1, 0);
        }
        boolean bl5 = bl2 = this.isEnabled() && (bl3 && this.visibleThirdPerson.getValue() != false || !bl3 && (!C05125_db.minecraft.getGameSettings().isHideGUI() || this.visibleHideGui.getValue() != false));
        if (bl || bl2) {
            float f5;
            Object object;
            Object object2;
            float f6 = 1.0f / (float)C07027_cb.bCU();
            if (!bl && !C05125_db.getInstance().fr().is1_17AndUp()) {
                C06920_aF.glPushMatrix();
                C06920_aF.identity();
                C06920_aF.glScaled(f6, f6, 1.0);
                C06920_aF.glTranslatef(0.0f, 0.0f, -2000.0f);
            } else if (bl) {
                C06920_aF.glPushMatrix();
            }
            if (!bl && C05125_db.minecraft.getGameSettings().isHideGUI()) {
                object2 = C06956_ap.bBn();
                GL11.glClear((int)256);
                C06920_aF.matrixMode(5889);
                C06920_aF.identity();
                C06920_aF.glOrtho(0.0f, (float)object2[0], (float)object2[1], 0.0f, 1000.0f, 3000.0f);
                C06920_aF.matrixMode(5888);
                C06920_aF.identity();
                C05125_db.iW.s(0.0f, 0.0f, -2000.0f);
            }
            this.caC = this.shiftColor.isEnabled() && this.gameInstance.UQ().Xw() < this.shiftThreshold.floatValue() * 2.0f ? this.shiftColor : this.crosshairColor;
            object2 = this.caC.Ay();
            float f7 = this.gap;
            C02566_Xx c02566_Xx = C05125_db.minecraft.UV();
            if (!bl && c02566_Xx != null && c02566_Xx.ajV() == C02566_Xx.N03457_a.ENTITY) {
                object = c02566_Xx.ajW();
                if (object.WD() && this.highlightPlayer.getValue().booleanValue() && !object.zM()) {
                    object2 = this.playerColor.Ay();
                } else if (object.WE()) {
                    if (this.highlightHostile.getValue().booleanValue() && object.WG() && !object.zM()) {
                        object2 = this.hostileColor.Ay();
                    } else if (this.highlightPassive.getValue().booleanValue() && !object.zM()) {
                        object2 = this.passiveColor.Ay();
                    }
                }
            }
            if (!bl) {
                float f8;
                if (!C05125_db.minecraft.UQ().YL().isEmpty() && this.dynamicBow.getValue().booleanValue() && C05125_db.minecraft.UQ().YL().kC().aab() && C05125_db.minecraft.UQ().YP() > 0) {
                    object = C05125_db.minecraft.UQ().YL();
                    f5 = C05125_db.minecraft.UQ().YP();
                    if (!C05125_db.getInstance().fr().is1_14AndUp()) {
                        f5 = (float)object.kC().a((C02444_Vh)object, C05125_db.minecraft.UQ()) - f5;
                    }
                    if ((f5 /= 20.0f) > 1.0f) {
                        f5 = 1.0f;
                    }
                    f7 = this.gap + (float)((int)((1.0f - f5) * (this.gap + 5.0f) * 2.0f));
                } else if (this.dynamicAttack.getValue().booleanValue() && (f8 = C05125_db.minecraft.UQ().cf(C05125_db.minecraft.US().akf())) != 0.0f) {
                    f7 = this.gap + (float)((int)((1.0f - f8) * (this.gap + 5.0f) * 2.0f));
                }
            }
            if (bl || !C05125_db.minecraft.getGameSettings().ahh() || C05125_db.minecraft.getGameSettings().ahh() && this.visibleDebugScreen.getValue().booleanValue()) {
                if (!bl && C05125_db.getInstance().fr().is1_17AndUp()) {
                    f3 = (float)c07027_cb.bCP() / 2.0f;
                    f4 = (float)c07027_cb.bCQ() / 2.0f;
                }
                if (this.dot.getValue().booleanValue() && this.selected != N08190_b.DOT && this.selected != N08190_b.CIRCLE_DOT) {
                    C06908_U c06908_U = this.dotColor.Ay();
                    if (this.vanillaBlendering.isTrue()) {
                        c06908_U = C06910_W.ij(-1);
                        C05125_db.iW.aea();
                        C05125_db.iW.o(775, 769, 1, 0);
                    }
                    f5 = f2 * this.dotSize.floatValue();
                    float f9 = f3 - f5 / 2.0f;
                    float f10 = f4 - f5 / 2.0f;
                    float f11 = f3 + f5 / 2.0f;
                    float f12 = f4 + f5 / 2.0f;
                    if (this.dotType == N08189_a.SQUARE) {
                        if (this.dotOutline.booleanValue()) {
                            C06956_ap.e(f9 - this.outlineThickness.floatValue(), f10 - this.outlineThickness.floatValue(), f11 + this.outlineThickness.floatValue(), f12 + this.outlineThickness.floatValue(), this.outlineColor.Ay(), this.vanillaBlendering.isTrue());
                        }
                        C06956_ap.e(f9, f10, f11, f12, c06908_U, this.vanillaBlendering.isTrue());
                    } else {
                        C05125_db.iW.aea();
                        if (bl) {
                            f5 *= this.multiplier.floatValue();
                        }
                        if (C05125_db.getInstance().fr().is1_17AndUp()) {
                            float f13;
                            float f14;
                            int n;
                            float f15 = f9 + (f11 - f9) / 2.0f;
                            float f16 = f10 + (f12 - f10) / 2.0f;
                            if (!bl && this.thickness % 2.0f != 0.0f && this.multiplier.intValue() == 1) {
                                f15 -= 0.25f * f2;
                                f16 += 0.25f * f2;
                            }
                            int n2 = 30;
                            if (this.dotOutline.booleanValue()) {
                                C05125_db.ja.a(6, C02496_Wg.N03373_a.POSITION_COLOR);
                                C05125_db.ja.A(f15, f4, -1.0).p(this.outlineColor.Ay().getRed(), this.outlineColor.Ay().getGreen(), this.outlineColor.Ay().getBlue(), this.outlineColor.Ay().getAlpha()).endVertex();
                                for (n = 0; n <= n2; ++n) {
                                    f14 = (float)((double)f15 + (double)((f5 + this.outlineThickness.floatValue() * 2.0f) / 2.0f) * C02524_XH.sin((double)(n * 2) * Math.PI / (double)n2));
                                    f13 = (float)((double)f16 + (double)((f5 + this.outlineThickness.floatValue() * 2.0f) / 2.0f) * C02524_XH.cos((double)(n * 2) * Math.PI / (double)n2));
                                    C05125_db.ja.A(f14, f13, -1.0).p(this.outlineColor.Ay().getRed(), this.outlineColor.Ay().getGreen(), this.outlineColor.Ay().getBlue(), this.outlineColor.Ay().getAlpha()).endVertex();
                                }
                                C05125_db.ja.RI();
                            }
                            C05125_db.ja.a(6, C02496_Wg.N03373_a.POSITION_COLOR);
                            C05125_db.ja.A(f15, f4, 0.0).p(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha()).endVertex();
                            for (n = 0; n <= n2; ++n) {
                                f14 = (float)((double)f15 + (double)(f5 / 2.0f) * C02524_XH.sin((double)(n * 2) * Math.PI / (double)n2));
                                f13 = (float)((double)f16 + (double)(f5 / 2.0f) * C02524_XH.cos((double)(n * 2) * Math.PI / (double)n2));
                                C05125_db.ja.A(f14, f13, 0.0).p(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha()).endVertex();
                            }
                            C05125_db.ja.RI();
                        } else {
                            float f17 = 0.0f;
                            if (!bl && this.thickness % 2.0f != 0.0f) {
                                f17 = -0.5f / f2;
                            }
                            float[] fArray = new float[]{f9 + (f11 - f9) / 2.0f + f17, f10 + (f12 - f10) / 2.0f};
                            if (this.dotOutline.booleanValue()) {
                                C06956_ap.b(fArray, f5 + this.outlineThickness.floatValue() * 3.14f, this.outlineColor.Ay(), false, this.vanillaBlendering.isTrue());
                            }
                            C06956_ap.b(fArray, f5, c06908_U, false, this.vanillaBlendering.isTrue());
                        }
                    }
                }
                switch (this.selected) {
                    case CIRCLE: {
                        this.b(f3, f4, f2, f7, (C06908_U)object2, this.vanillaBlendering.isTrue());
                        break;
                    }
                    case SQUARE: {
                        this.c(f3, f4, f2, f7, (C06908_U)object2, this.vanillaBlendering.isTrue());
                        break;
                    }
                    case ARROW: {
                        this.d(f3, f4, f2, f7, (C06908_U)object2, this.vanillaBlendering.isTrue());
                        break;
                    }
                    case CROSS: {
                        this.a(f3, f4, f2, f7, (C06908_U)object2, false, this.vanillaBlendering.isTrue());
                        break;
                    }
                    case X: {
                        this.a(f3, f4, f2, f7, (C06908_U)object2, true, this.vanillaBlendering.isTrue());
                        break;
                    }
                    case DOT: {
                        this.a(f3, f4, f2, (C06908_U)object2, this.vanillaBlendering.isTrue(), false);
                        break;
                    }
                    case CIRCLE_DOT: {
                        this.a(f3, f4, f2, (C06908_U)object2, this.vanillaBlendering.isTrue(), true);
                        break;
                    }
                    case TRIANGLE: {
                        this.a(f3, f4, f2, f7, (C06908_U)object2, this.vanillaBlendering.isTrue());
                    }
                }
            }
            if (bl || !C05125_db.getInstance().fr().is1_17AndUp()) {
                C06920_aF.glPopMatrix();
            }
        }
        if (this.vanillaBlendering.isTrue()) {
            C05125_db.iW.aeb();
        }
        C05125_db.iW.aeu();
    }

    private void a(float f2, float f3, float f4, float f5, C06908_U c06908_U, boolean bl) {
        C06908_U c06908_U2 = this.outlineColor.Ay();
        if (this.vanillaBlendering.booleanValue()) {
            c06908_U = C06910_W.ij(-1);
            c06908_U2 = C06910_W.ij(-1);
        }
        FloatBuffer floatBuffer = C05125_db.je.createDirectFloatBuffer(16);
        C05125_db.iW.g(2850, floatBuffer);
        int n = (int)floatBuffer.get(1);
        float f6 = this.width * f4;
        float f7 = this.height * f4;
        float f8 = Math.min((float)n, this.thickness * f4 * 2.0f);
        float f9 = Math.min((float)n, this.outlineThickness.floatValue() * f4 * 2.0f);
        float f10 = (f5 *= f4) / 2.0f + f6 / 2.0f;
        float f11 = f5 + f7;
        float f12 = (float)Math.atan(f11 / f10);
        float f13 = (float)Math.cos(f12 / 2.0f) * f8 / 2.0f;
        float f14 = (float)Math.cos(f12 / 2.0f) * f9 / 2.0f;
        float f15 = f13 + f14;
        float f16 = f8 / 2.0f + f9 / 2.0f;
        float f17 = f8 / 4.0f + f9 / 4.0f;
        float[] fArray = new float[]{f2, f3 - f5 - f7 / 2.0f, f2 - f5 - f6 / 2.0f, f3 + f5 + f7 / 2.0f, f2 - f5 - f6 / 2.0f, f3 + f5 + f7 / 2.0f, f2 + f5 + f6 / 2.0f, f3 + f5 + f7 / 2.0f, f2 + f5 + f6 / 2.0f, f3 + f5 + f7 / 2.0f, f2, f3 - f5 - f7 / 2.0f};
        if (this.bef()) {
            C06956_ap.b(fArray, f8, this.caC);
        } else {
            C06956_ap.a(fArray, f8, c06908_U, true, bl);
        }
        if (f8 - 1.0f > 0.0f && !this.bef()) {
            C06956_ap.b(new float[]{f2, f3 - f5 - f7 / 2.0f, f2 - f5 - f6 / 2.0f, f3 + f5 + f7 / 2.0f, f2 + f5 + f6 / 2.0f, f3 + f5 + f7 / 2.0f}, f8 - 1.0f, c06908_U, true, bl);
        }
        if (this.outline.getValue().booleanValue()) {
            C06956_ap.a(new float[]{f2 - f5 - f6 / 2.0f - f15, f3 + f5 + f7 / 2.0f + f17, f2 + f5 + f6 / 2.0f + f15, f3 + f5 + f7 / 2.0f + f17, f2 + f5 + f6 / 2.0f + f15, f3 + f5 + f7 / 2.0f + f17, f2, f3 - f5 - f7 / 2.0f - f16, f2 - f5 - f6 / 2.0f - f15, f3 + f5 + f7 / 2.0f + f17, f2, f3 - f5 - f7 / 2.0f - f16}, f9, c06908_U2, true, bl);
            C06956_ap.a(new float[]{f2 - f5 - f6 / 2.0f + f15, f3 + f5 + f7 / 2.0f - f17, f2 + f5 + f6 / 2.0f - f15, f3 + f5 + f7 / 2.0f - f17, f2 + f5 + f6 / 2.0f - f15, f3 + f5 + f7 / 2.0f - f17, f2, f3 - f5 - f7 / 2.0f + f16, f2 - f5 - f6 / 2.0f + f15, f3 + f5 + f7 / 2.0f - f17, f2, f3 - f5 - f7 / 2.0f + f16}, f9, c06908_U2, true, bl);
            if (f9 - 1.0f > 0.0f) {
                C06956_ap.b(new float[]{f2 - f5 - f6 / 2.0f - f15, f3 + f5 + f7 / 2.0f + f17, f2 + f5 + f6 / 2.0f + f15, f3 + f5 + f7 / 2.0f + f17, f2, f3 - f5 - f7 / 2.0f - f16}, f9 - 1.0f, c06908_U2, true, bl);
                C06956_ap.b(new float[]{f2 - f5 - f6 / 2.0f + f15, f3 + f5 + f7 / 2.0f - f17, f2 + f5 + f6 / 2.0f - f15, f3 + f5 + f7 / 2.0f - f17, f2, f3 - f5 - f7 / 2.0f + f16}, f9 - 1.0f, c06908_U2, true, bl);
            }
        }
    }

    private void a(float f2, float f3, float f4, C06908_U c06908_U, boolean bl, boolean bl2) {
        C06908_U c06908_U2 = this.outlineColor.Ay();
        if (this.vanillaBlendering.booleanValue()) {
            c06908_U = C06910_W.ij(-1);
            c06908_U2 = C06910_W.ij(-1);
        }
        if (bl2) {
            float f5 = 4.0f + 3.0f * this.multiplier.floatValue() + (this.width + this.height) / 2.0f;
            if (this.outline.booleanValue()) {
                C06956_ap.b(new float[]{f2, f3}, f5 + this.outlineThickness.floatValue(), c06908_U2, true, bl);
            }
            if (this.bef()) {
                float f6 = 1.0f;
                if (C05125_db.getInstance().fr().is1_17AndUp()) {
                    f6 = C07027_cb.bCU();
                }
                float f7 = f5 / 2.0f / f6;
                C06956_ap.e(f2, f3, f7, f7 - 0.01f, this.caC);
            } else if (C05125_db.getInstance().fr().is1_17AndUp()) {
                float f8 = f5 / 2.0f / (float)C07027_cb.bCU();
                C05265_gI.b(f2 - f8, f3 - f8, f8 * 2.0f, f8 * 2.0f, f8, this.caC);
            } else {
                C06956_ap.b(new float[]{f2, f3}, f5, c06908_U, true, bl);
            }
        } else {
            float f9 = this.width / 2.0f * f4;
            float f10 = this.height / 2.0f * f4;
            if (this.bef()) {
                C06956_ap.d(f2 - f9, f3 - f10, f2 + f9 + 1.0f, f3 + f10 + 1.0f, this.caC);
            } else {
                C06956_ap.e(f2 - f9, f3 - f10, f2 + f9 + 1.0f, f3 + f10 + 1.0f, c06908_U, bl);
            }
            if (this.outline.booleanValue()) {
                C06956_ap.b(f2 - f9 - 1.0f, f3 - f10 - 1.0f, f2 + f9 + 1.0f, f3 + f10 + 1.0f, c06908_U2, this.outlineThickness.floatValue() * f4, bl);
            }
        }
    }

    private void a(float f2, float f3, float f4, float f5, C06908_U c06908_U, boolean bl, boolean bl2) {
        C06908_U c06908_U2 = this.outlineColor.Ay();
        if (this.vanillaBlendering.booleanValue()) {
            c06908_U = C06910_W.ij(-1);
            c06908_U2 = C06910_W.ij(-1);
        }
        if (bl) {
            C05125_db.iW.aet();
            C05125_db.iW.s(f2 - 0.5f, f3, 0.0f);
            C05125_db.iW.A(45.0f, 0.0f, 0.0f, 1.0f);
            f2 = 0.0f;
            f3 = 0.0f;
        }
        float f6 = this.thickness / 2.0f * f4;
        float f7 = (this.outline.booleanValue() ? this.outlineThickness.floatValue() : 0.0f) * f4;
        float f8 = f5 * f4 + f6 + f7;
        float f9 = this.width * f4;
        float f10 = this.height * f4;
        this.a(f8 + f2, -f6 + f3, f8 + f9 + f2, f6 + f3, c06908_U, bl2, f7, c06908_U2);
        this.a(-f8 - f9 + f2, -f6 + f3, -f8 + f2, f6 + f3, c06908_U, bl2, f7, c06908_U2);
        this.a(-f6 + f2, f8 + f3, f6 + f2, f8 + f10 + f3, c06908_U, bl2, f7, c06908_U2);
        this.a(-f6 + f2, -f8 - f10 + f3, f6 + f2, -f8 + f3, c06908_U, bl2, f7, c06908_U2);
        if (bl) {
            C05125_db.iW.aeu();
        }
    }

    private void a(float f2, float f3, float f4, float f5, C06908_U c06908_U, boolean bl, float f6, C06908_U c06908_U2) {
        if (this.bef()) {
            C06956_ap.d(f2, f3, f4, f5, this.caC);
        } else {
            C06956_ap.e(f2, f3, f4, f5, c06908_U, bl);
        }
        if (f6 > 0.0f) {
            C06956_ap.e(f2 - f6, f3 - f6, f2, f5 + f6, c06908_U2, bl);
            C06956_ap.e(f4 + f6, f3 - f6, f4, f5 + f6, c06908_U2, bl);
            C06956_ap.e(f2, f5 + f6, f4, f5, c06908_U2, bl);
            C06956_ap.e(f2, f3 - f6, f4, f3, c06908_U2, bl);
        }
    }

    private void b(float f2, float f3, float f4, float f5, C06908_U c06908_U, boolean bl) {
        float f6 = this.thickness * f4;
        float f7 = this.outlineThickness.floatValue() * f4;
        f5 *= f4;
        C06908_U c06908_U2 = this.outlineColor.Ay();
        if (this.vanillaBlendering.booleanValue()) {
            c06908_U = C06910_W.ij(-1);
            c06908_U2 = C06910_W.ij(-1);
        }
        FloatBuffer floatBuffer = C05125_db.je.createDirectFloatBuffer(16);
        C05125_db.iW.g(2850, floatBuffer);
        int n = (int)floatBuffer.get(1);
        if (f6 > (float)n) {
            f6 = n;
        }
        if (f7 > (float)n) {
            f7 = n;
        }
        if (this.bef()) {
            f6 = this.thickness * f4;
            C06956_ap.e(f2, f3, f5, f6, this.caC);
        } else {
            C06956_ap.b(f2, f3, f5, f6, c06908_U, true, bl);
        }
        if (this.outline.getValue().booleanValue()) {
            float f8 = (f6 + f7) / 3.0f;
            C06956_ap.b(f2, f3, f5 + f8, f7, c06908_U2, true, bl);
            C06956_ap.b(f2, f3, f5 - f8, f7, c06908_U2, true, bl);
        }
    }

    private void c(float f2, float f3, float f4, float f5, C06908_U c06908_U, boolean bl) {
        C06908_U c06908_U2 = this.outlineColor.Ay();
        f2 -= 0.5f;
        f3 -= 0.5f;
        float f6 = f4 * this.thickness;
        float f7 = f4 * this.outlineThickness.floatValue();
        f5 *= f4;
        if (this.vanillaBlendering.booleanValue()) {
            c06908_U = C06910_W.ij(-1);
            c06908_U2 = C06910_W.ij(-1);
        }
        if (this.outline.getValue().booleanValue()) {
            C06956_ap.a(f2 - f5 + 1.0f, f3 - f5 + 1.0f, f2 + f5 - 1.0f, f3 + f5 - 1.0f, c06908_U2, f7, bl);
            C06956_ap.b(f2 - f5 - f6, f3 - f5 - f6, f2 + f5 + f6, f3 + f5 + f6, c06908_U2, f7, bl);
        }
        if (this.bef()) {
            C06956_ap.d(f2 - f5 - f6 + 1.0f, f3 - f5 - f6 + 1.0f, f2 + f5 + f6, f3 - f5 + 1.0f, this.caC);
            C06956_ap.d(f2 - f5 - f6 + 1.0f, f3 + f5, f2 + f5 + f6, f3 + f5 + f6, this.caC);
            C06956_ap.d(f2 - f5 - f6 + 1.0f, f3 - f5 + 1.0f, f2 - f5 + 1.0f, f3 + f5, this.caC);
            C06956_ap.d(f2 + f5, f3 - f5 + 1.0f, f2 + f5 + f6, f3 + f5, this.caC);
        } else {
            C06956_ap.e(f2 - f5 - f6 + 1.0f, f3 - f5 - f6 + 1.0f, f2 + f5 + f6, f3 - f5 + 1.0f, c06908_U, bl);
            C06956_ap.e(f2 - f5 - f6 + 1.0f, f3 + f5, f2 + f5 + f6, f3 + f5 + f6, c06908_U, bl);
            C06956_ap.e(f2 - f5 - f6 + 1.0f, f3 - f5 + 1.0f, f2 - f5 + 1.0f, f3 + f5, c06908_U, bl);
            C06956_ap.e(f2 + f5, f3 - f5 + 1.0f, f2 + f5 + f6, f3 + f5, c06908_U, bl);
        }
        C05125_db.iW.ci(2.0f);
    }

    private void d(float f2, float f3, float f4, float f5, C06908_U c06908_U, boolean bl) {
        f5 = Math.max(1.0f, f5);
        int n = (int)(this.width * f4);
        int n2 = (int)(this.height * 2.0f * f4);
        C06908_U c06908_U2 = this.outlineColor.Ay();
        if (this.vanillaBlendering.booleanValue()) {
            c06908_U = C06910_W.ij(-1);
            c06908_U2 = C06910_W.ij(-1);
        }
        float f6 = this.thickness * f4 * 2.0f;
        float f7 = this.outlineThickness.floatValue() * f4 * 2.0f;
        float f8 = f6 / 2.0f;
        float f9 = f7 / 2.0f;
        if (this.outline.getValue().booleanValue()) {
            C06956_ap.a(f2 - (float)n - f5, f3 + (float)n2 + f9, f2, f3 + f9, c06908_U2, bl, f7);
            C06956_ap.a(f2, f3 + f9, f2 + (float)n + f5, f3 + (float)n2 + f9, c06908_U2, bl, f7);
            C06956_ap.a(f2 - (float)n - f5, (f3 += f7 + f6) + (float)n2 + f9, f2, f3 + f9, c06908_U2, bl, f7);
            C06956_ap.a(f2, f3 + f9, f2 + (float)n + f5, f3 + (float)n2 + f9, c06908_U2, bl, f7);
            float f10 = (float)Math.atan2((f3 -= f6) + f9 - (f3 + (float)n2 + f9), f2 - (f2 - (float)n - f5));
            float f11 = (float)((double)f9 * Math.tan(f10));
            C06956_ap.a(f2 - (float)n - f5 - f9, f3 + (float)n2 + f8 - f11, f2 - (float)n - f5, f3 + (float)n2 + f8, c06908_U2, bl, f7 * 2.0f + f6);
            C06956_ap.a(f2 + (float)n + f5, f3 + (float)n2 + f8, f2 + (float)n + f5 + f9, f3 + (float)n2 + f8 - f11, c06908_U2, bl, f7 * 2.0f + f6);
        }
        C06956_ap.a(f2 - (float)n - f5, f3 + (float)n2 + f8, f2, f3 + f8, c06908_U, bl, f6);
        C06956_ap.a(f2, f3 + f8, f2 + (float)n + f5, f3 + (float)n2 + f8, c06908_U, bl, f6);
    }

    @C02746_aBQ
    public static void renderDefaultCrosshair(int n, int n2) {
        C02467_WD c02467_WD = C05125_db.minecraft.getGameSettings();
        if (C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getCrosshairInF5().isFalse() && c02467_WD.ahg() > 0) {
            return;
        }
        if (C05125_db.getInstance().getWrapper().getActiveModProfile().getCrosshair().isEnabled()) {
            return;
        }
        C03637_aaX.N04709_b n04709_b = C03637_aaX.d(C03637_aaX.N04710_c.CROSSHAIR);
        boolean bl = C03637_aaX.b(n04709_b);
        if (bl) {
            n = C03637_aaX.b(C03637_aaX.N04710_c.CROSSHAIR);
            n2 = C03637_aaX.c(C03637_aaX.N04710_c.CROSSHAIR);
            C06920_aF.glPushMatrix();
            C03637_aaX.a(C03637_aaX.N04710_c.CROSSHAIR);
        }
        C05125_db.minecraft.UU().k(n / 2 - 7, n2 / 2 - 7, 0, 0, 16, 16);
        if (bl) {
            C03637_aaX.eG(true);
            C06920_aF.glPopMatrix();
        }
    }

    @C02746_aBQ
    public static void renderDefaultCrosshair(int n, int n2, BiConsumer<Integer, Integer> biConsumer) {
        C02467_WD c02467_WD = C05125_db.minecraft.getGameSettings();
        if (C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getCrosshairInF5().isFalse() && c02467_WD.ahg() > 0) {
            return;
        }
        if (C05125_db.getInstance().getWrapper().getActiveModProfile().getCrosshair().isEnabled()) {
            return;
        }
        C03637_aaX.N04709_b n04709_b = C03637_aaX.d(C03637_aaX.N04710_c.CROSSHAIR);
        boolean bl = C03637_aaX.b(n04709_b);
        if (bl) {
            n = C03637_aaX.b(C03637_aaX.N04710_c.CROSSHAIR);
            n2 = C03637_aaX.c(C03637_aaX.N04710_c.CROSSHAIR);
            C06920_aF.glPushMatrix();
            C03637_aaX.a(C03637_aaX.N04710_c.CROSSHAIR);
        }
        biConsumer.accept(n, n2);
        if (bl) {
            C03637_aaX.eG(true);
            C06920_aF.glPopMatrix();
        }
    }

    private void bec() {
        C06920_aF.glPushMatrix();
        int n = C07027_cb.bCV();
        int n2 = C07027_cb.bCX();
        int n3 = n / 2 - 7;
        int n4 = n2 / 2 - 7;
        boolean bl = this.presetVanillaBlending.booleanValue();
        C05125_db.iW.aen();
        C05125_db.jl.lZ(this.currentCanvasCrosshair);
        C05125_db.iW.adU();
        C05125_db.iW.aea();
        if (bl) {
            C05125_db.iW.o(775, 769, 1, 0);
        }
        C06910_W.a(C06908_U.cEg);
        C05125_db.iY.c(n3, n4, 0.0f, 0.0f, 16, 16, 16.0f, 16.0f);
        C06910_W.a(C06908_U.cEg);
        C05125_db.iW.o(770, 771, 1, 0);
        C05125_db.iW.aeb();
        C06920_aF.glPopMatrix();
    }

    private void gm(boolean bl) {
        C06920_aF.glPushMatrix();
        double d2 = C07027_cb.bCW();
        double d3 = C07027_cb.bCY();
        double d4 = 1.0;
        double d5 = 0.0;
        double d6 = 0.0;
        if (!bl) {
            switch (this.scale) {
                case AUTO: {
                    d4 = C05125_db.minecraft.getGameSettings().ahp();
                    if (d4 != 0.0) break;
                    d4 = 4.0;
                    break;
                }
                case SMALL: {
                    d4 = 1.5;
                    break;
                }
                case MEDIUM: {
                    d4 = 2.0;
                    break;
                }
                case LARGE: {
                    d4 = 3.0;
                }
            }
            d4 += this.bonusScale.doubleValue() * d4;
            d5 = d2 / 2.0 - 8.0 * d4;
            d6 = d3 / 2.0 - 8.0 * d4;
        }
        boolean bl2 = this.presetVanillaBlending.booleanValue();
        C06908_U c06908_U = this.presetColor.Ay();
        C05125_db.iW.aen();
        C05125_db.minecraft.UN().q(this.preset.getTexture());
        C05125_db.iW.adU();
        C05125_db.iW.aea();
        if (bl2) {
            c06908_U = C06908_U.cEg;
            C05125_db.iW.o(775, 769, 1, 0);
        }
        if (this.presetColor.brk() && !bl2) {
            C05125_db.iW.dg(7425);
            C05125_db.iW.z(d5, d6, 0.0);
            C05125_db.iW.y(d4, d4, 1.0);
            C05265_gI.a(0.0f, 0.0f, 0.0f, 0.0f, 16.0f, 16.0f, 16.0f, 16.0f, this.presetColor);
            C05125_db.iW.dg(7424);
        } else {
            C06910_W.a(c06908_U);
            C05125_db.iW.z(d5, d6, 0.0);
            C05125_db.iW.y(d4, d4, 1.0);
            C05125_db.iY.c(0, 0, 0.0f, 0.0f, 16, 16, 16.0f, 16.0f);
            C06910_W.a(C06908_U.cEg);
        }
        C05125_db.iW.o(770, 771, 1, 0);
        C05125_db.iW.aeb();
        C06920_aF.glPopMatrix();
    }

    public void b(Preset preset) {
        C05823_qk c05823_qk = new C05823_qk(C01883_LC.b("Delete Preset", new Object[0]), C01883_LC.b("Are you sure you want to delete this preset?", new Object[0]), C01883_LC.b("Yes", new Object[0]), C01883_LC.b("No", new Object[0]), bl -> {
            if (bl.booleanValue()) {
                this.savedPresets.remove(preset);
                this.favouritesSaved.remove(preset);
                this.preset = (Preset)(this.savedPresets.isEmpty() ? cbg : this.savedPresets).get(0);
                C05125_db.getInstance().fI().e(C05125_db.getInstance().fI().Ac());
            }
        });
        C05125_db.getInstance().fI().a((C06223_yM)c05823_qk, true);
    }

    public void bed() {
        this.currentCanvasCrosshair = null;
        this.cbi = null;
    }

    public void d(C01449_Ct.N02207_a n02207_a) {
        this.currentCanvasCrosshair = n02207_a.getKey();
        this.cbi = n02207_a;
    }

    public Preset bee() {
        return this.preset;
    }

    public boolean bef() {
        return this.caC.bqV() == C02797_aCO.N03726_a.CHROMA && this.vanillaBlendering.isFalse();
    }

    public C06775_a beg() {
        return this.mode;
    }

    public C06776_b beh() {
        return this.scale;
    }

    public float getWidth() {
        return this.width;
    }

    public float getHeight() {
        return this.height;
    }

    public float bei() {
        return this.gap;
    }

    public MutableDouble bej() {
        return this.bonusScale;
    }

    public C06966_az bek() {
        return this.visibleThirdPerson;
    }

    public String bel() {
        return this.currentCanvasCrosshair;
    }

    public C01448_Cs.N02205_a bem() {
        return this.mirrorType;
    }

    private /* synthetic */ void a(C01449_Ct.N02207_a n02207_a, C01448_Cs c01448_Cs) {
        String string = n02207_a.getKey();
        C01449_Ct.N02207_a n02207_a2 = this.aaN.CZ().get(string);
        if (n02207_a2 != null) {
            this.d(n02207_a2);
            this.cbl = true;
            C05125_db.getInstance().fI().e(c01448_Cs.CU());
        }
    }

    private /* synthetic */ void a(C01448_Cs c01448_Cs) {
        try {
            if (this.cbi == null) {
                C01449_Ct.N02207_a n02207_a = this.aaN.c(c01448_Cs.CR(), c01448_Cs.CS(), c01448_Cs.CT());
                this.d(n02207_a);
            } else {
                this.aaN.a(c01448_Cs.CR(), c01448_Cs.CS(), c01448_Cs.CT(), this.cbi);
            }
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    private /* synthetic */ void b(C01448_Cs c01448_Cs) {
        this.bed();
        this.cbl = true;
        C05125_db.getInstance().fI().e(c01448_Cs.CU());
    }

    private /* synthetic */ void a(C01448_Cs c01448_Cs, Integer n) {
        c01448_Cs.V(n, n);
        this.canvasSize = n;
    }

    private /* synthetic */ void c(C01448_Cs c01448_Cs) {
        if (this.cbl) {
            this.cbl = false;
            return;
        }
        if (this.cbi != null && Arrays.equals(this.cbi.Db(), c01448_Cs.CR())) {
            return;
        }
        if (Arrays.stream(c01448_Cs.CR()).allMatch(n -> n == 0)) {
            return;
        }
        C05125_db.getInstance().fI().a((C06223_yM)new C01412_CI(() -> {
            try {
                if (this.cbi == null) {
                    C01449_Ct.N02207_a n02207_a = this.aaN.c(c01448_Cs.CR(), c01448_Cs.CS(), c01448_Cs.CT());
                    this.d(n02207_a);
                } else {
                    this.aaN.a(c01448_Cs.CR(), c01448_Cs.CS(), c01448_Cs.CT(), this.cbi);
                }
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }, () -> {}), true);
    }

    public static enum N08189_a {
        CIRCLE(C01883_LC.cW("Circle")),
        SQUARE(C01883_LC.cW("Square"));

        private final String displayName;

        private N08189_a(String string2) {
            this.displayName = string2;
        }

        public String toString() {
            return C01883_LC.translate(this.displayName, new Object[0]);
        }
    }

    public static enum N08190_b {
        CROSS(C01883_LC.cW("Cross")),
        CIRCLE(C01883_LC.cW("Circle")),
        ARROW(C01883_LC.cW("Arrow")),
        TRIANGLE(C01883_LC.cW("Triangle")),
        SQUARE(C01883_LC.cW("Square")),
        DOT(C01883_LC.cW("Dot")),
        CIRCLE_DOT(C01883_LC.cW("Circle Dot")),
        X("X"),
        NONE(C01883_LC.cW("None"));

        private final String displayName;

        private N08190_b(String string2) {
            this.displayName = string2;
        }

        public String toString() {
            return C01883_LC.translate(this.displayName, new Object[0]);
        }
    }
}

