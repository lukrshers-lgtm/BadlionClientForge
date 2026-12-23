/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.concurrent.atomic.AtomicReference;
import net.badlion.a.C02107_PO;
import net.badlion.a.C02108_PP;
import net.badlion.a.C02117_PY;
import net.badlion.a.C02170_QY;
import net.badlion.a.C02171_QZ;
import net.badlion.a.C02172_Qa;
import net.badlion.a.C02175_Qd;
import net.badlion.a.C02179_Qh;
import net.badlion.a.C02226_Rb;
import net.badlion.a.C02227_Rc;
import net.badlion.a.C02228_Rd;
import net.badlion.a.C02229_Re;
import net.badlion.a.C02230_Rf;
import net.badlion.a.C02231_Rg;
import net.badlion.a.C02233_Ri;
import net.badlion.a.C02234_Rj;
import net.badlion.a.C02235_Rk;
import net.badlion.a.C02236_Rl;
import net.badlion.a.C02237_Rm;
import net.badlion.a.C02238_Rn;
import net.badlion.a.C02239_Ro;
import net.badlion.a.C02240_Rp;
import net.badlion.a.C02276_SY;
import net.badlion.a.C02283_Sf;
import net.badlion.a.C02391_Uh;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C02396_Um;
import net.badlion.a.C02399_Up;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C04963_azY;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07067_s;

public class C02169_QX {
    private static final C02396_Um<Boolean> aId = new C02228_Rd();
    private static final C02392_Ui<Boolean> aIe = new C02229_Re();
    private static final C02396_Um<String> aIf = new C02230_Rf();
    private static final C02392_Ui<String> aIg = new C02231_Rg();

    public C02169_QX(C02283_Sf c02283_Sf) {
        C02391_Uh c02391_Uh = C02108_PP.aGB;
        C02108_PP c02108_PP = C05125_db.jd.abT().To().dw(c02391_Uh.translate("of.options.otherTitle", new Object[0]));
        AtomicReference<C02508_Ws> atomicReference = new AtomicReference<C02508_Ws>();
        C04963_azY c04963_azY = C05125_db.getInstance().fK();
        String string = c02391_Uh.translate("options.on", new Object[0]);
        String string2 = c02391_Uh.translate("options.off", new Object[0]);
        String string3 = c02391_Uh.translate("options.inactivityFpsLimit.afk", new Object[0]);
        String[] stringArray = new String[]{string, string2};
        N03018_a[] n03018_aArray = new N03018_a[]{N03018_a.LAGOMETER, N03018_a.PROFILER, N03018_a.SHOW_FPS, N03018_a.ADVANCED_TOOLTIPS, N03018_a.WEATHER, N03018_a.TIME, N03018_a.FULLSCREEN, N03018_a.AUTOSAVE_TICKS, N03018_a.SCREENSHOT_SIZE, N03018_a.SHOW_GL_ERRORS, N03018_a.TELEMETRY, null, N03018_a.FULLSCREEN_RESOLUTION, null};
        if (C05125_db.getInstance().fr().is1_21_2AndUp()) {
            n03018_aArray[11] = N03018_a.REDUCE_FPS_WHEN_AFK;
        }
        for (int i = 0; i < n03018_aArray.length; ++i) {
            N03018_a n03018_a = n03018_aArray[i];
            if (n03018_a == null) continue;
            C02117_PY c02117_PY = null;
            switch (n03018_a) {
                case FULLSCREEN_RESOLUTION: {
                    c02117_PY = c02108_PP.a(new C02172_Qa(new C02276_SY(-155 + i % 2 * 160, 21 * (i / 2) - 12)), C02108_PP.N02956_a.aGH, C02169_QX.Ub(), aIf, aIg).Tq();
                    ((C02179_Qh)c02117_PY).u(C05125_db.minecraft.VP());
                    break;
                }
                case ADVANCED_TOOLTIPS: {
                    c02117_PY = c02108_PP.b(new C02172_Qa(new C02276_SY(-155 + i % 2 * 160, 21 * (i / 2) - 12)), C02108_PP.N02956_a.aGI, stringArray, new C02170_QY(this, n03018_a), new C02233_Ri(this, string)).Tq();
                    ((C02175_Qd)c02117_PY).cB(C05125_db.minecraft.getGameSettings().ahr() ? 0 : 1);
                    break;
                }
                case AUTOSAVE_TICKS: {
                    c02117_PY = c02108_PP.b(new C02172_Qa(new C02276_SY(-155 + i % 2 * 160, 21 * (i / 2) - 12)), C02108_PP.N02956_a.aGI, C07067_s.bU(0, n03018_a.getSettings().length), new C02234_Rj(this, n03018_a), new C02235_Rk(this, c04963_azY, n03018_a)).Tq();
                    int n3 = c04963_azY.C(n03018_a.optionName, (Integer)n03018_a.defaultValue) / 900 - 1;
                    ((C02175_Qd)c02117_PY).cB(n3);
                    break;
                }
                case TIME: 
                case TELEMETRY: 
                case SCREENSHOT_SIZE: {
                    c02117_PY = c02108_PP.b(new C02172_Qa(new C02276_SY(-155 + i % 2 * 160, 21 * (i / 2) - 12)), C02108_PP.N02956_a.aGI, C07067_s.bU(0, n03018_a.getSettings().length), new C02236_Rl(this, n03018_a), new C02237_Rm(this, c04963_azY, n03018_a)).Tq();
                    ((C02175_Qd)c02117_PY).cB(c04963_azY.C(n03018_a.optionName, (Integer)n03018_a.defaultValue));
                    break;
                }
                case FULLSCREEN: {
                    c02117_PY = c02108_PP.b((Object)((Object)n03018_a) + ": ", new C02172_Qa(new C02276_SY(-155 + i % 2 * 160, 21 * (i / 2) - 12)), C02108_PP.N02956_a.aGI, n03018_a.getSettings(), new C02238_Rn(this, string)).Tq();
                    C02175_Qd c02175_Qd = (C02175_Qd)c02117_PY;
                    Runnable runnable = () -> {
                        int n = C05125_db.minecraft.getGameSettings().UD() ? 0 : 1;
                        c02175_Qd.cB(n);
                        C05125_db.minecraft.k((C02508_Ws)atomicReference.get());
                    };
                    runnable.run();
                    c02108_PP.b((c02107_PO, n, n2) -> runnable.run());
                    break;
                }
                case REDUCE_FPS_WHEN_AFK: {
                    c02117_PY = c02108_PP.b((Object)((Object)n03018_a) + ": ", new C02172_Qa(new C02276_SY(-155 + i % 2 * 160, 21 * (i / 2) - 12)), C02108_PP.N02956_a.aGI, n03018_a.getSettings(), new C02239_Ro(this, string3)).Tq();
                    ((C02175_Qd)c02117_PY).cB(C05125_db.minecraft.getGameSettings().ahW() ? 1 : 0);
                    c02117_PY.b(C02399_Up.t(() -> C05125_db.minecraft.getGameSettings().ahW() ? c02391_Uh.translate("options.inactivityFpsLimit.afk.tooltip", new Object[0]) : c02391_Uh.translate("options.inactivityFpsLimit.minimized.tooltip", new Object[0])));
                    break;
                }
                default: {
                    c02117_PY = c02108_PP.b((Object)((Object)n03018_a) + ": ", new C02172_Qa(new C02276_SY(-155 + i % 2 * 160, 21 * (i / 2) - 12)), C02108_PP.N02956_a.aGI, n03018_a.getSettings(), new C02240_Rp(this, c04963_azY, n03018_a, string)).Tq();
                    ((C02175_Qd)c02117_PY).cB(c04963_azY.q(n03018_a.optionName, n03018_a.defaultValue instanceof Boolean ? (Boolean)n03018_a.defaultValue : false) != false ? 0 : 1);
                }
            }
            if (c02117_PY == null || n03018_a.tooltip == null) continue;
            c02117_PY.b(false, n03018_a.tooltip);
        }
        c02108_PP.a(c02391_Uh.translate("of.options.other.reset", new Object[0]), new C02172_Qa(new C02276_SY(-100, 135)), C02108_PP.N02956_a.aGJ, new C02171_QZ(this, c02283_Sf, atomicReference, c02391_Uh));
        c02108_PP.a(c02391_Uh.translate("gui.done", new Object[0]), new C02172_Qa(new C02276_SY(-100, 179)), C02108_PP.N02956_a.aGJ, new C02227_Rc(this, c02108_PP, c02283_Sf)).b(new C02226_Rb(this));
        C02107_PO c02107_PO2 = c02108_PP.Tr();
        atomicReference.set(c02107_PO2.dd());
        C05125_db.minecraft.k((C02508_Ws)atomicReference.get());
    }

    private static String[] Ub() {
        String[] stringArray = C05125_db.minecraft.VO();
        if (stringArray[0].equals("Unknown")) {
            return stringArray;
        }
        String[] stringArray2 = new String[stringArray.length + 1];
        stringArray2[0] = "Current";
        System.arraycopy(stringArray, 0, stringArray2, 1, stringArray.length);
        return stringArray2;
    }

    public static enum N03018_a {
        PROFILER("ofProfiler", C02108_PP.h("of.options.PROFILER", 5), false),
        SHOW_FPS("ofShowFps", C02108_PP.h("of.options.SHOW_FPS", 7), false),
        ADVANCED_TOOLTIPS(null, null, null),
        WEATHER("ofWeather", C02108_PP.h("of.options.WEATHER", 5), true),
        TIME("ofTime", C02108_PP.h("of.options.TIME", 6), 0),
        FULLSCREEN(null, null, null),
        AUTOSAVE_TICKS("ofAutoSaveTicks", C02108_PP.h("of.options.AUTOSAVE_TICKS", 4), 4000),
        SCREENSHOT_SIZE("ofScreenshotSize", C02108_PP.h("of.options.SCREENSHOT_SIZE", 6), 1),
        SHOW_GL_ERRORS("ofShowGlErrors", C02108_PP.h("of.options.SHOW_GL_ERRORS", 6), true),
        TELEMETRY("ofTelemetry", C02108_PP.h("of.options.TELEMETRY", 8), 0),
        LAGOMETER("ofLagometer", C02108_PP.h("of.options.LAGOMETER", 8), false),
        FULLSCREEN_RESOLUTION(null, null, null),
        REDUCE_FPS_WHEN_AFK(null, null, null);

        private final String name = this.name().equals("FULLSCREEN") ? "options.fullscreen" : (this.name().equals("REDUCE_FPS_WHEN_AFK") ? "options.inactivityFpsLimit" : (this.name().equals("FULLSCREEN_RESOLUTION") ? "options.fullscreen.resolution" : "of.options." + this.name()));
        private final String optionName;
        private final String[] tooltip;
        private final Object defaultValue;

        private N03018_a(String string2, String[] stringArray, Object object) {
            this.optionName = string2;
            this.defaultValue = object;
            this.tooltip = stringArray;
        }

        public String[] getSettings() {
            C02391_Uh c02391_Uh = C02108_PP.aGB;
            String string = c02391_Uh.translate("options.gamma.default", new Object[0]);
            if (this == SCREENSHOT_SIZE) {
                return new String[]{string, "2x", "3x", "4x"};
            }
            if (this == TIME) {
                return new String[]{string, c02391_Uh.translate("of.options.time.dayOnly", new Object[0]), c02391_Uh.translate("of.options.time.nightOnly", new Object[0])};
            }
            if (this == AUTOSAVE_TICKS) {
                return new String[]{c02391_Uh.translate("of.options.save.45s", new Object[0]), c02391_Uh.translate("of.options.save.90s", new Object[0]), c02391_Uh.translate("of.options.save.3min", new Object[0]), c02391_Uh.translate("of.options.save.6min", new Object[0]), c02391_Uh.translate("of.options.save.12min", new Object[0]), c02391_Uh.translate("of.options.save.24min", new Object[0])};
            }
            if (this == TELEMETRY) {
                return new String[]{c02391_Uh.translate("options.on", new Object[0]), c02391_Uh.translate("of.general.anonymous", new Object[0]), c02391_Uh.translate("options.off", new Object[0])};
            }
            if (this == REDUCE_FPS_WHEN_AFK) {
                return new String[]{c02391_Uh.translate("options.inactivityFpsLimit.minimized", new Object[0]), c02391_Uh.translate("options.inactivityFpsLimit.afk", new Object[0])};
            }
            return new String[]{c02391_Uh.translate("options.on", new Object[0]), c02391_Uh.translate("options.off", new Object[0])};
        }

        public String toString() {
            return C02108_PP.aGB.translate(this.name, new Object[0]);
        }
    }
}

