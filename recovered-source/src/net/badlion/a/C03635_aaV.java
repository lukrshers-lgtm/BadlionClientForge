/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  com.google.common.base.Strings
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import com.google.common.base.Function;
import com.google.common.base.Strings;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02614_Ys;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02663_Zo;
import net.badlion.a.C02665_Zq;
import net.badlion.a.C02668_Zt;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04238_alp;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05284_gb;
import net.badlion.a.C05295_gm;
import net.badlion.a.C05296_gn;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.crosshair.C06776_b;
import net.badlion.clientcommon.util.C06891_F;
import net.badlion.clientcommon.util.C06920_aF;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableInt;

public class C03635_aaV
extends C02615_Yt {
    @C02746_aBQ
    private final MutableInt scale = new MutableInt(0);
    @C02746_aBQ
    private final MutableDouble bonusScaling = new MutableDouble(0.0);
    @C02746_aBQ
    private final MutableBoolean renderOverMods = new MutableBoolean(false);
    @C02746_aBQ
    private final C05295_gm showKeyBind = new C05295_gm(C02565_Xw.N03455_a.KEY_F3, false, false, false);
    @C02746_aBQ
    private C05295_gm.N06661_a keybindMode = C05295_gm.N06661_a.TOGGLE;
    @C02746_aBQ
    private final Map<N04702_a, N04704_c> sectionOptionsMap = new EnumMap<N04702_a, N04704_c>(N04702_a.class);
    @C02746_aBQ
    private final N04704_c globalOptions = new N04704_c();
    @C02746_aBQ
    private C05284_gb renderMode = C05284_gb.TEXT;
    private static final N04704_c aUb = new N04704_c();
    private final transient Map<Integer, MutableInt> aUc = new HashMap<Integer, MutableInt>();
    private final transient Map<Integer, MutableInt> aUd = new HashMap<Integer, MutableInt>();
    private transient List<String> aUe;
    private transient List<String> aUf;
    private transient boolean aUg;

    public C03635_aaV() {
        super(C01883_LC.cW("F3 Menu"), C01883_LC.cW("Adds configurability to the F3 menu."), false, new C02618_Yw[0]);
        for (N04702_a n04702_a : N04702_a.VALUES) {
            this.sectionOptionsMap.put(n04702_a, new N04704_c());
        }
    }

    @Override
    public void init() {
        super.init();
        this.registerEvent(C06391_a.RENDER_GAME);
    }

    @Override
    public void onEvent(Event event) {
        super.onEvent(event);
        if (event instanceof C05206_fC) {
            if (this.renderMode == C05284_gb.GRAPHICS) {
                for (N04704_c n04704_c : this.sectionOptionsMap.values()) {
                    n04704_c.backgroundColor.awr();
                    n04704_c.textColor.awr();
                }
            } else {
                this.globalOptions.backgroundColor.awr();
                this.globalOptions.textColor.awr();
            }
        }
    }

    @Override
    public void registerKeybinds(C02614_Ys c02614_Ys) {
        super.registerKeybinds(c02614_Ys);
        c02614_Ys.a(new C05296_gn(C01883_LC.b("F3 Menu", new Object[0]), C01883_LC.b("Toggle", new Object[0]), this.showKeyBind, (Function<Boolean, Boolean>)((Function)bl -> {
            if (!this.isEnabled()) {
                return false;
            }
            this.aUg = bl;
            if (this.keybindMode == C05295_gm.N06661_a.HOLD) {
                C05125_db.minecraft.getGameSettings().dZ((boolean)bl);
            } else if (!bl.booleanValue()) {
                C05125_db.minecraft.getGameSettings().dZ(!C05125_db.minecraft.getGameSettings().ahh());
            }
            return true;
        })));
    }

    @Override
    public void reset() {
        this.scale.setValue(0);
        this.bonusScaling.setValue(0.0);
        this.renderOverMods.setValue(false);
        this.showKeyBind.reset();
        this.keybindMode = C05295_gm.N06661_a.TOGGLE;
        for (N04704_c n04704_c : this.sectionOptionsMap.values()) {
            n04704_c.reset();
        }
        this.globalOptions.reset();
    }

    public void apU() {
        this.a(this.aUe, N04703_b.LEFT, true);
        this.a(this.aUf, N04703_b.RIGHT, true);
    }

    public void a(List<String> list, N04703_b n04703_b, boolean bl) {
        if (list == null) {
            return;
        }
        if (this.apV() && !bl) {
            if (n04703_b == N04703_b.LEFT) {
                this.aUe = list;
            } else {
                this.aUf = list;
            }
            return;
        }
        if (this.keybindMode == C05295_gm.N06661_a.HOLD && !this.aUg) {
            return;
        }
        C06891_F c06891_F = new C06891_F(this.bonusScaling.getValue(), this.scale.getValue());
        float f2 = (float)c06891_F.bAH();
        C06920_aF.matrixMode(5889);
        C06920_aF.glPushMatrix();
        C06920_aF.identity();
        C06920_aF.glOrtho(0.0f, (float)c06891_F.bAH(), (float)c06891_F.bAG(), 0.0f, 1000.0f, 3000.0f);
        C06920_aF.matrixMode(5888);
        C06920_aF.glPushMatrix();
        if (C05125_db.getInstance().fr().is1_20AndUp()) {
            C06920_aF.glTranslated(0.0, 0.0, 9000.0);
        }
        if (this.apV()) {
            C06920_aF.identity();
            if (C05125_db.getInstance().fr().legacyGL()) {
                C06920_aF.glTranslated(0.0, 0.0, -1000.0);
            } else if (C05125_db.getInstance().fr().is1_20AndUp()) {
                C06920_aF.glTranslated(0.0, 0.0, 10000.0);
            } else {
                C06920_aF.glTranslated(0.0, 0.0, 1000.0);
            }
        }
        int n = 0;
        for (int i = 0; i < list.size(); ++i) {
            int n2;
            N04704_c n04704_c;
            String string = list.get(i);
            if (Strings.isNullOrEmpty((String)string)) {
                ++n;
                continue;
            }
            N04702_a n04702_a = C03635_aaV.fm(string);
            N04704_c n04704_c2 = n04704_c = this.renderMode == C05284_gb.GRAPHICS ? this.sectionOptionsMap.get((Object)n04702_a) : this.globalOptions;
            if (n04704_c == null) {
                n04704_c = aUb;
            }
            if (!n04704_c.renderSection.getValue().booleanValue()) continue;
            int n3 = C05125_db.minecraft.UP().abV();
            int n4 = C05125_db.minecraft.UP().cq(string);
            int n5 = 2 + n3 * n;
            int n6 = n2 = n04703_b == N04703_b.LEFT ? 1 : (int)f2 - 3 - n4;
            if (n04704_c.renderBackground.getValue().booleanValue()) {
                C05265_gI.a((float)n2, (float)(n5 - 1), (float)(2 + n4 + 1), (float)n3, n04704_c.backgroundColor);
            }
            C05125_db.minecraft.UP().a(string, n2 + 1, n5, n04704_c.textColor, (boolean)n04704_c.textShadow.getValue());
            ++n;
        }
        C06920_aF.glPopMatrix();
        C06920_aF.matrixMode(5889);
        C06920_aF.glPopMatrix();
        if (C05125_db.getInstance().fr() == C02749_aBT.v1_12 || C05125_db.getInstance().fr() == C02749_aBT.v1_16_5) {
            C06920_aF.matrixMode(5888);
        }
        C05125_db.iW.matrixMode(5888);
        if (n04703_b == N04703_b.LEFT) {
            this.aUe = null;
        } else {
            this.aUf = null;
        }
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        c02585_YP.a(C02580_YK.GENERAL).a(new C02663_Zo(C01883_LC.b("Hotbar Scale", new Object[0]), this.bonusScaling, -0.5f, 0.5f, 0.01f).a(C06776_b.values()[this.scale.getValue()]).N(c06776_b -> this.scale.setValue(c06776_b.ordinal())), new C02657_Zi(C01883_LC.b("Render Over Mods", new Object[0]), this.renderOverMods), new C02665_Zq(C01883_LC.b("Show Menu Keybind", new Object[0]), this.showKeyBind), new C02654_Zf<C05295_gm.N06661_a>(C01883_LC.b("Keybind Mode", new Object[0]), this.keybindMode, C05295_gm.N06661_a.values(), n06661_a -> {
            this.keybindMode = n06661_a;
        }, C05295_gm.N06661_a::getNiceName), new C02654_Zf<C05284_gb>(C01883_LC.b("Render Mode", new Object[0]), this.renderMode, C05284_gb.values(), c05284_gb -> {
            this.renderMode = c05284_gb;
            this.refreshSettingsPage();
        }, C05284_gb::getNiceName));
        if (this.renderMode == C05284_gb.GRAPHICS) {
            C02587_YR c02587_YR = c02585_YP.fg("Sections");
            for (Map.Entry<N04702_a, N04704_c> entry : this.sectionOptionsMap.entrySet()) {
                N04704_c n04704_c = entry.getValue();
                N04702_a n04702_a = entry.getKey();
                c02587_YR.a(new C02584_YO[]{new C04238_alp((C02584_YO)new C02657_Zi(n04702_a.niceName, n04704_c.renderSection, this.refreshSettingsPageCallback()), n04702_a.name(), this::refreshSettingsPage).b(new C02668_Zt(C01883_LC.cW("Background Color"), n04704_c.backgroundColor, n04704_c.renderBackground), new C02659_Zk(C01883_LC.cW("Text color"), n04704_c.textColor), new C02657_Zi(C01883_LC.cW("Text Shadow"), n04704_c.textShadow))});
            }
        } else {
            C02587_YR c02587_YR = c02585_YP.fg("Render");
            c02587_YR.a(new C02668_Zt(C01883_LC.cW("Background Color"), this.globalOptions.backgroundColor, this.globalOptions.renderBackground), new C02659_Zk(C01883_LC.cW("Text color"), this.globalOptions.textColor), new C02657_Zi(C01883_LC.cW("Text Shadow"), this.globalOptions.textShadow));
        }
        return c02585_YP.r(this);
    }

    public static N04702_a fm(String string) {
        if (string.contains("fps")) {
            return N04702_a.FPS;
        }
        for (N04702_a n04702_a : N04702_a.NON_EMPTY_VALUES) {
            if (!string.startsWith(n04702_a.start)) continue;
            return n04702_a;
        }
        return null;
    }

    public boolean apV() {
        return this.renderOverMods.getValue();
    }

    public static enum N04702_a {
        VERSION("Minecraft", C01883_LC.cW("Show Minecraft Version")),
        FPS("", C01883_LC.cW("Show FPS")),
        INTEGRATED_SERVER("Integrated server", C01883_LC.cW("Show Integrated Server")),
        C("C:", C01883_LC.cW("Show chunks information (C:)")),
        E("E:", C01883_LC.cW("Show rendered entities information (E:)")),
        P("P:", C01883_LC.cW("Show particle information (P:)")),
        CHUNKS("Chunks", C01883_LC.cW("Show chunk information (Chunks[C/S])")),
        COORDINATES("XYZ:", C01883_LC.cW("Show Coordinates")),
        BLOCK("Block:", C01883_LC.cW("Show block coordinates")),
        CHUNK("Chunk:", C01883_LC.cW("Show chunk location")),
        FACING("Facing:", C01883_LC.cW("Show Facing")),
        CLIENT_LIGHT("Client Light:", C01883_LC.cW("Show client light")),
        CH("CH S:", C01883_LC.cW("Show client heightmaps (CH)")),
        SH("SH S:", C01883_LC.cW("Show server heightmaps (SH)")),
        BIOME("Biome:", C01883_LC.cW("Show current biome")),
        LOCAL_DIFFICULTY("Local Difficulty:", C01883_LC.cW("Show difficulty")),
        BLENDING("Blending:", C01883_LC.cW("Show blending")),
        NOISE_ROUTER("NoiseRouter", C01883_LC.cW("Show noise values")),
        BIOME_BUILDER("Biome builder", C01883_LC.cW("Show categories noise values")),
        SC("SC:", C01883_LC.cW("Show loaded entities information (SC:)")),
        SOUNDS("Sounds", C01883_LC.cW("Show sounds")),
        DEBUG_CHARTS("Debug charts:", C01883_LC.cW("Show debug charts")),
        SKINS_LOADED("Skins Loaded:", C01883_LC.cW("Show skins loaded"));

        public final String start;
        public final String niceName;
        public static final N04702_a[] VALUES;
        public static final N04702_a[] NON_EMPTY_VALUES;

        private N04702_a(String string2, String string3) {
            this.start = string2;
            this.niceName = string3;
        }

        static {
            VALUES = N04702_a.values();
            NON_EMPTY_VALUES = (N04702_a[])Arrays.stream(VALUES).filter(n04702_a -> !n04702_a.start.isEmpty()).toArray(N04702_a[]::new);
        }
    }

    public static enum N04703_b {
        LEFT,
        RIGHT;

    }

    @C02744_aBO
    public static class N04704_c {
        public C02797_aCO backgroundColor = new C02797_aCO(-1873784752);
        public C02797_aCO textColor = new C02797_aCO(C02797_aCO.afV.Ay());
        public MutableBoolean renderSection = new MutableBoolean(true);
        public MutableBoolean renderBackground = new MutableBoolean(true);
        public MutableBoolean textShadow = new MutableBoolean(false);

        public void reset() {
            this.backgroundColor = new C02797_aCO(-1873784752);
            this.textColor = new C02797_aCO(C02797_aCO.afV.Ay());
            this.renderSection.setValue(true);
            this.renderBackground.setValue(true);
            this.textShadow.setValue(false);
        }
    }
}

