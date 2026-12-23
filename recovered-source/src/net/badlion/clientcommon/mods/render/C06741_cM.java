/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.render;

import java.util.Map;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02383_UZ;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02447_Vk;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C07027_cb;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06741_cM
extends C02615_Yt {
    private final transient C02474_WK cey = C05125_db.jd.dY("blc/textures/gui/armourprotection.png");
    @C02746_aBQ
    private C02797_aCO labelColor = new C02797_aCO(-1);
    @C02754_aBY(bpX="4.4.1")
    @C02746_aBQ
    private C02797_aCO toughnessColor = new C02797_aCO(-1);
    @C02746_aBQ
    private MutableBoolean fancyFont = new MutableBoolean(false);
    @C02746_aBQ
    private N08274_a selected = N08274_a.BOTTOM_LEFT;
    @C02754_aBY(bpX="4.4.1")
    @C02746_aBQ
    private final MutableBoolean showToughness = new MutableBoolean(false);
    private final transient MutableInt renderStringId = new MutableInt(-1);

    public C06741_cM() {
        super(C01883_LC.cW("Protection"), C01883_LC.cW("Display amount of protection your armor provides"), false, new C02618_Yw[0]);
        this.iconDimension = new C06935_aU(74, 82);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931060-Protection-Mod");
    }

    @Override
    public void reset() {
        this.selected = N08274_a.BOTTOM_LEFT;
        this.labelColor = new C02797_aCO(-1);
        this.toughnessColor = new C02797_aCO(-1);
        this.fancyFont.setValue(false);
        this.showToughness.setFalse();
        super.reset();
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.RENDER_GAME);
        this.offsetX = -2;
        super.init();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        c02585_YP.a(C02580_YK.GENERAL).a(new C02654_Zf<N08274_a>(C01883_LC.b("Location", new Object[0]), this.selected, N08274_a.values(), n08274_a -> {
            this.selected = n08274_a;
        }, N08274_a::getDisplay), C05125_db.eX() ? null : new C02657_Zi(C01883_LC.b("Badlion Font", new Object[0]), this.fancyFont), new C02657_Zi(C01883_LC.b("Show Armor Toughness", new Object[0]), this.showToughness));
        c02585_YP.a(C02580_YK.COLOR).a(new C02659_Zk(C01883_LC.b("Text", new Object[0]), this.labelColor), new C02659_Zk(C01883_LC.b("Toughness", new Object[0]), this.toughnessColor));
        return c02585_YP.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05206_fC) {
            this.labelColor.awr();
            this.toughnessColor.awr();
        }
        super.onEvent(event);
    }

    public void render(int n, int n2) {
        boolean bl;
        if (!this.isEnabled()) {
            return;
        }
        if (this.gameInstance.UT() == null || !this.gameInstance.UT().afK().isInventoryType()) {
            return;
        }
        int n3 = this.selected == N08274_a.BOTTOM_RIGHT ? n - 75 : 15;
        int n4 = n2 - 60;
        C05125_db.iW.aea();
        C05125_db.jl.a(this.cey);
        C05125_db.iY.c(n3, n4, 0.0f, 0.0f, 19, 21, 19.5f, 21.5f);
        String string = this.bgq() + "%";
        float f2 = this.Zz();
        String string2 = "+" + f2;
        boolean bl2 = bl = C05125_db.eX() ? C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getLiteFancyFont().isTrue() : this.fancyFont.isTrue();
        if (!bl) {
            this.gameInstance.UP().a(string, n3 + 23, n4 + 5, this.labelColor, false, false);
            if (this.showToughness.isTrue() && f2 > 0.0f) {
                this.gameInstance.UP().a(string2, n3 + 23, n4 + 15, this.toughnessColor, false, false);
            }
        } else {
            float f3 = 2.0f * (float)new C07027_cb().getScaleFactor();
            C06920_aF.glPushMatrix();
            C06920_aF.glScalef(1.0f / f3, 1.0f / f3, 1.0f);
            int n5 = this.labelColor.Ay().getRed();
            int n6 = this.labelColor.Ay().getGreen();
            int n7 = this.labelColor.Ay().getBlue();
            int n8 = this.labelColor.Ay().getAlpha();
            C05125_db.customFontManager.a(null, C01953_MT.OPEN_SANS_SEMIBOLD, (float)(n3 + 23) * f3, (float)(n4 + 5) * f3, 11.0f * f3, string, n5, n6, n7, n8);
            if (this.showToughness.isTrue() && f2 > 0.0f) {
                n5 = this.toughnessColor.Ay().getRed();
                n6 = this.toughnessColor.Ay().getGreen();
                n7 = this.toughnessColor.Ay().getBlue();
                n8 = this.toughnessColor.Ay().getAlpha();
                C05125_db.customFontManager.a(null, C01953_MT.OPEN_SANS_SEMIBOLD, (float)(n3 + 23) * f3, (float)(n4 + 15) * f3, 9.0f * f3, string2, n5, n6, n7, n8);
            }
            C06920_aF.glPopMatrix();
        }
        C05125_db.iW.aeb();
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
    }

    private float Zz() {
        C02374_UQ c02374_UQ = this.gameInstance.UQ();
        if (c02374_UQ == null) {
            return 0.0f;
        }
        return c02374_UQ.Zz();
    }

    private double bgq() {
        C02374_UQ c02374_UQ = this.gameInstance.UQ();
        if (c02374_UQ == null) {
            return 0.0;
        }
        int n = c02374_UQ.YQ() * 4;
        int n2 = 0;
        C02447_Vk c02447_Vk = this.gameInstance.Vf().acn();
        if (c02374_UQ.a(c02447_Vk)) {
            n2 = Math.min(5, c02374_UQ.b(c02447_Vk).aka() + 1) * 5;
        }
        double d2 = (100.0 - (double)n) * ((double)n2 / 25.0);
        int n3 = 0;
        for (int i = 0; i < 4; ++i) {
            C02444_Vh c02444_Vh = c02374_UQ.YN().cS(i);
            if (c02444_Vh.isEmpty()) continue;
            n3 += c02444_Vh.b(C02383_UZ.PROTECTION);
        }
        double d3 = (100.0 - (double)n - d2) * ((double)n3 / 25.0);
        return (double)Math.round(((double)n + d3 + d2) * 100.0) / 100.0;
    }

    private static enum N08274_a {
        BOTTOM_LEFT(C01883_LC.cW("Bottom Left")),
        BOTTOM_RIGHT(C01883_LC.cW("Bottom Right"));

        private final String display;

        private N08274_a(String string2) {
            this.display = string2;
        }

        public String getDisplay() {
            return C01883_LC.translate(this.display, new Object[0]);
        }
    }
}

