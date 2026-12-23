/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02107_PO;
import net.badlion.a.C02108_PP;
import net.badlion.a.C02117_PY;
import net.badlion.a.C02172_Qa;
import net.badlion.a.C02199_RA;
import net.badlion.a.C02200_RB;
import net.badlion.a.C02242_Rr;
import net.badlion.a.C02243_Rs;
import net.badlion.a.C02244_Rt;
import net.badlion.a.C02245_Ru;
import net.badlion.a.C02246_Rv;
import net.badlion.a.C02247_Rw;
import net.badlion.a.C02248_Rx;
import net.badlion.a.C02249_Ry;
import net.badlion.a.C02250_Rz;
import net.badlion.a.C02271_ST;
import net.badlion.a.C02276_SY;
import net.badlion.a.C02391_Uh;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C04963_azY;
import net.badlion.a.C05125_db;

public class C02241_Rq
extends C02271_ST {
    public C02241_Rq(C02508_Ws c02508_Ws) {
        C04963_azY c04963_azY = C05125_db.getInstance().fK();
        C02391_Uh c02391_Uh = C02108_PP.aGB;
        String string = c02391_Uh.translate("options.on", new Object[0]);
        String string2 = c02391_Uh.translate("options.off", new Object[0]);
        String[] stringArray = new String[]{string, string2};
        C02108_PP c02108_PP = C05125_db.jd.abT().To().dw(c02391_Uh.translate("of.options.performanceTitle", new Object[0]));
        this.a(c02108_PP);
        this.a(N03095_a.RENDER_REGIONS.toString(), N03095_a.RENDER_REGIONS.getDescription(), false, stringArray, string);
        C02117_PY c02117_PY = this.aJC.Tq();
        c02117_PY.setDisabled(true);
        c02117_PY.b(false, C01883_LC.b("Badlion Client accelerates terrain rendering by optimizing the{0}GPU load. This feature is always enabled and cannot be disabled.", "\n").split("\n"));
        this.a(N03095_a.FAST_RENDER.toString(), N03095_a.FAST_RENDER.getDescription(), false, new C02242_Rr(this, c04963_azY, string), stringArray, C05125_db.getInstance().fK().q(N03095_a.FAST_RENDER.optionName, false) != false ? string : string2);
        this.a(N03095_a.SMART_ANIMATIONS.toString(), N03095_a.SMART_ANIMATIONS.getDescription(), false, new C02245_Ru(this, string, c04963_azY), stringArray, C05125_db.getInstance().fK().q(N03095_a.SMART_ANIMATIONS.optionName, false) != false ? string : string2);
        this.a(N03095_a.FAST_MATH.toString(), N03095_a.FAST_MATH.getDescription(), false, new C02246_Rv(this, c04963_azY, string), stringArray, C05125_db.getInstance().fK().q(N03095_a.FAST_MATH.optionName, false) != false ? string : string2);
        this.a(N03095_a.SMOOTH_FPS.toString(), N03095_a.SMOOTH_FPS.getDescription(), false, stringArray, string);
        C02117_PY c02117_PY2 = this.aJC.Tq();
        c02117_PY2.setDisabled(true);
        c02117_PY2.b(false, C01883_LC.b("This optimization is already active and cannot be disabled{0}as Badlion Client natively stabilizes your framerate.", "\n").split("\n"));
        this.a(N03095_a.SMOOTH_WORLD.toString(), N03095_a.SMOOTH_WORLD.getDescription(), false, new C02247_Rw(this, c04963_azY, string), stringArray, c04963_azY.q(N03095_a.SMOOTH_WORLD.optionName, false) != false ? string : string2);
        this.a(N03095_a.CHUNK_UPDATES.toString(), N03095_a.CHUNK_UPDATES.getDescription(), false, new C02248_Rx(this), new C02249_Ry(this, c04963_azY), new Integer[]{1, 2, 3, 4, 5}, c04963_azY.C(N03095_a.CHUNK_UPDATES.optionName, 1));
        this.a(N03095_a.DYNAMIC_UPDATES.toString(), N03095_a.DYNAMIC_UPDATES.getDescription(), false, new C02250_Rz(this, c04963_azY, string), stringArray, c04963_azY.q(N03095_a.DYNAMIC_UPDATES.optionName, false) != false ? string : string2);
        this.a(N03095_a.LAZY_CHUNK_LOADING.toString(), N03095_a.LAZY_CHUNK_LOADING.getDescription(), false, new C02199_RA(this, string, c04963_azY), stringArray, c04963_azY.q(N03095_a.LAZY_CHUNK_LOADING.optionName, false) != false ? string : string2);
        String[] stringArray2 = new String[]{c02391_Uh.translate("options.prioritizeChunkUpdates.none", new Object[0]), c02391_Uh.translate("options.prioritizeChunkUpdates.byPlayer", new Object[0]), c02391_Uh.translate("options.prioritizeChunkUpdates.nearby", new Object[0])};
        int n = C05125_db.minecraft.getGameSettings().ahI();
        if (n >= stringArray2.length) {
            n = 0;
        }
        String string3 = stringArray2[n];
        this.a(N03095_a.CHUNK_BUILDER.toString(), N03095_a.CHUNK_BUILDER.getDescription(), false, new C02200_RB(this, stringArray2), stringArray2, string3);
        c02108_PP.a(c02391_Uh.translate("gui.done", new Object[0]), new C02172_Qa(new C02276_SY(-100, 179)), C02108_PP.N02956_a.aGJ, new C02244_Rt(this, c02108_PP, c02508_Ws)).b(new C02243_Rs(this));
        C02107_PO c02107_PO = c02108_PP.Tr();
        C05125_db.minecraft.k(c02107_PO.dd());
    }

    public static enum N03095_a {
        RENDER_REGIONS(C02108_PP.aGB.translate("of.options.RENDER_REGIONS", new Object[0]), "ofRenderRegions", C02108_PP.h("of.options.RENDER_REGIONS", 6)),
        FAST_RENDER(C02108_PP.aGB.translate("of.options.FAST_RENDER", new Object[0]), "ofFastRender", C02108_PP.h("of.options.FAST_RENDER", 6)),
        SMART_ANIMATIONS(C02108_PP.aGB.translate("of.options.SMART_ANIMATIONS", new Object[0]), "ofSmartAnimations", C02108_PP.h("of.options.SMART_ANIMATIONS", 7)),
        FAST_MATH(C02108_PP.aGB.translate("of.options.FAST_MATH", new Object[0]), "ofFastMath", C02108_PP.h("of.options.FAST_MATH", 6)),
        SMOOTH_FPS(C02108_PP.aGB.translate("of.options.SMOOTH_FPS", new Object[0]), "ofSmoothFps", C02108_PP.h("of.options.SMOOTH_FPS", 5)),
        SMOOTH_WORLD(C02108_PP.aGB.translate("of.options.SMOOTH_WORLD", new Object[0]), "ofSmoothWorld", C02108_PP.h("of.options.SMOOTH_WORLD", 5)),
        CHUNK_UPDATES(C02108_PP.aGB.translate("of.options.CHUNK_UPDATES", new Object[0]), "ofChunkUpdates", C02108_PP.h("of.options.CHUNK_UPDATES", 6)),
        DYNAMIC_UPDATES(C02108_PP.aGB.translate("of.options.CHUNK_UPDATES_DYNAMIC", new Object[0]), "ofChunkUpdatesDynamic", C02108_PP.h("of.options.CHUNK_UPDATES_DYNAMIC", 5)),
        LAZY_CHUNK_LOADING(C02108_PP.aGB.translate("of.options.LAZY_CHUNK_LOADING", new Object[0]), "ofLazyChunkLoading", C02108_PP.h("of.options.LAZY_CHUNK_LOADING", 7)),
        CHUNK_BUILDER(C02108_PP.aGB.translate("options.prioritizeChunkUpdates", new Object[0]), null, C02108_PP.h("options.prioritizeChunkUpdates", 5));

        private final String name;
        private final String optionName;
        private final String[] description;

        private N03095_a(String string2, String string3, String ... stringArray) {
            this.name = string2;
            this.optionName = string3;
            this.description = stringArray;
        }

        public String[] getDescription() {
            return this.description;
        }

        public String toString() {
            return this.name;
        }
    }
}

