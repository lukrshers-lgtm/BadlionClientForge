/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import java.util.List;
import java.util.Map;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01346_Aw;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03080_aHg;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04377_aoV;
import net.badlion.a.C04614_asu;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05284_gb;
import net.badlion.a.C05521_l;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.util.C06920_aF;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

public abstract class C04380_aoY
extends C06681_bF {
    private final transient MutableInt[] bEK;
    private final transient C02474_WK bEL;
    private final transient C04377_aoV bEM;
    private transient boolean bEN;
    private transient int bEO;
    @C02746_aBQ
    private final MutableBoolean renderRarity = new MutableBoolean(true);
    @C02746_aBQ
    protected MutableBoolean hideWhenOOB = new MutableBoolean(false);
    @C02746_aBQ
    private MutableBoolean trackerEnabled = null;

    protected C04380_aoY(String string, C04377_aoV c04377_aoV, C02474_WK c02474_WK) {
        super(string, "", false, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.a(C05284_gb.TEXT, C05284_gb.GRAPHICS);
        this.h(new C04991_b(C05521_l.MIDDLE_CENTER, 0.5f, 0.5f, 251.0f, 118.0f, 1920, 1080));
        this.bEK = new MutableInt[3 + c04377_aoV.getDrops().length * 2];
        this.bEL = c02474_WK;
        this.bEM = c04377_aoV;
        for (int i = 0; i < this.bEK.length; ++i) {
            this.bEK[i] = new MutableInt(-1);
        }
    }

    public N05563_a aSu() {
        return new N05563_a(this);
    }

    @Override
    public void init() {
        super.init();
        if (this.trackerEnabled == null) {
            this.trackerEnabled = new MutableBoolean(this.isCurrentlyEnabled());
        }
        this.setDynamicallyEnabled();
    }

    @Override
    protected void eF(boolean bl) {
        if (!this.isEnabled()) {
            return;
        }
        this.bEO = 0;
        int n = this.ayh();
        boolean bl2 = this.aSw() == C05284_gb.GRAPHICS ? this.getGraphicModeSettings().iG().isTrue() : this.getTextModeSettings().iG().isTrue();
        boolean bl3 = bl2 = bl2 || !C05125_db.jn.Mm() || bl || this.aSw() == C05284_gb.GRAPHICS;
        String string = this.a(C04083_ait.bhr.aFf().slayerData.aSq(), this.bEM);
        Map<C04614_asu, Integer> map = C04083_ait.bhr.aFf().slayerData.aSr();
        this.fd(bl3);
        switch (this.aSw()) {
            case TEXT: {
                int n2 = 1;
                this.a(this.bEM.getDisplayName() + ":", 1.0f, 0.0f, (float)n2, bl, null);
                this.a(C01883_LC.b("Bosses Killed", new Object[0]), 1.0f, 0.0f, (float)(n2 += 12), bl, null);
                this.a(string, (float)(n - 1), -1.0f, (float)n2, bl, null);
                n2 += 12;
                for (C04614_asu c04614_asu : this.bEM.getDrops()) {
                    C02797_aCO c02797_aCO = null;
                    if (this.renderRarity.isTrue()) {
                        c02797_aCO = new C02797_aCO(0xFF000000 | c04614_asu.getRarity().getColorCode().getColor());
                    }
                    this.a(c04614_asu.getDisplayName(), 1.0f, 0.0f, (float)n2, bl, c02797_aCO);
                    this.a(this.a(map, c04614_asu), (float)(n - 1), -1.0f, (float)n2, bl, c02797_aCO);
                    n2 += 9;
                }
                break;
            }
            case GRAPHICS: {
                C06920_aF.glPushMatrix();
                C06920_aF.glScaled(2.0, 2.0, 1.0, bl3);
                C05125_db.iW.aea();
                C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                C05125_db.jl.a(this.bEL);
                C05125_db.iY.b(0, 0, 0.0f, 0.0f, 64, 64, 64.0f, 64.0f);
                C06920_aF.glPopMatrix();
                this.a(C01883_LC.b("{0} Kills", string), 32.0f, -0.5f, 40.0f, bl, null);
                int n3 = 0;
                for (C04614_asu c04614_asu : this.bEM.getDrops()) {
                    C02797_aCO c02797_aCO = null;
                    if (this.renderRarity.isTrue()) {
                        c02797_aCO = new C02797_aCO(0xFF000000 | c04614_asu.getRarity().getColorCode().getColor());
                    }
                    int n4 = n3 % 3 * 20 + 1 + 64;
                    int n5 = n3 / 3 * 20 + 1;
                    C04614_asu.toItem(c04614_asu).ifPresent(c02444_Vh -> {
                        C06920_aF.glPushMatrix();
                        C06920_aF.glScaled(2.0, 2.0, 1.0, bl3);
                        this.a((C02444_Vh)c02444_Vh, n4, n5);
                        C06920_aF.glPopMatrix();
                    });
                    C05125_db.iW.aeb();
                    this.a(this.a(map, c04614_asu), (float)(n4 + 16), -1.0f, (float)(n5 + 9), bl, c02797_aCO);
                    ++n3;
                }
                break;
            }
        }
        this.fe(bl3);
    }

    private void a(String string, float f2, float f3, float f4, boolean bl, C02797_aCO c02797_aCO) {
        boolean bl2;
        boolean bl3;
        if (this.aSw() == C05284_gb.GRAPHICS) {
            bl3 = this.getGraphicModeSettings().iG().isTrue();
            bl2 = this.getGraphicModeSettings().jp().isTrue();
            if (c02797_aCO == null) {
                c02797_aCO = this.getGraphicModeSettings().ji();
            }
        } else {
            bl3 = this.getTextModeSettings().iG().isTrue();
            bl2 = this.getTextModeSettings().jp().isTrue();
            if (c02797_aCO == null) {
                c02797_aCO = this.getTextModeSettings().jK();
            }
        }
        if (f3 != 0.0f) {
            if (bl3) {
                float f5 = 2.0f * (float)this.getScaleY();
                f2 += C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 11.0f * f5, string) / f5 * f3;
            } else {
                f2 += (float)C05125_db.minecraft.UP().cq(string) * f3;
            }
        }
        this.a(this.bEK[this.bEO++], f2, f4, string, bl3, bl2, c02797_aCO);
    }

    private <T> String a(Map<T, Integer> map, T t) {
        Integer n = map.get(t);
        if (n == null) {
            return "0";
        }
        return Integer.toString(n);
    }

    @Override
    public boolean isEnabled() {
        return C04054_aiQ.getSkyblockAddons().isEnabled() && C04617_asx.isOnSkyblock() && this.trackerEnabled != null && this.trackerEnabled.isTrue();
    }

    public abstract String apw();

    @Override
    public void a(C02585_YP c02585_YP, float f2, boolean bl) {
        C02587_YR c02587_YR = c02585_YP.a(C02580_YK.GENERAL);
        String string = C01883_LC.b("Color By Rarity", new Object[0]);
        c02587_YR.b(string, (C06310_zu<?>)((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f2 - 20.0f, 30.0f, f2 - 20.0f, 300.0f)).d(new C06310_zu[]{(C06310_zu)((C01331_Ah)new C01331_Ah(string).bT("mod-list-options-option-sub-option-label")).aa(f2 - 100.0f), new C01346_Aw(this.renderRarity).bT("mod-list-options-option-sub-option-toggle")}));
        MutableBoolean mutableBoolean = this.aSw() == C05284_gb.GRAPHICS ? this.graphicModeSettings.jp() : this.textModeSettings.jp();
        string = C01883_LC.b("Text Shadow", new Object[0]);
        c02587_YR.b(string, (C06310_zu<?>)((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f2 - 20.0f, 30.0f, f2 - 20.0f, 300.0f)).d(new C06310_zu[]{(C06310_zu)((C01331_Ah)new C01331_Ah(string).bT("mod-list-options-option-sub-option-label")).aa(f2 - 100.0f), new C01346_Aw(mutableBoolean).bT("mod-list-options-option-sub-option-toggle")}));
        MutableBoolean mutableBoolean2 = this.aSw() == C05284_gb.GRAPHICS ? this.graphicModeSettings.iG() : this.textModeSettings.iG();
        string = C01883_LC.b("Badlion Font", new Object[0]);
        c02587_YR.b(string, (C06310_zu<?>)((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f2 - 20.0f, 30.0f, f2 - 20.0f, 300.0f)).d(new C06310_zu[]{(C06310_zu)((C01331_Ah)new C01331_Ah(string).bT("mod-list-options-option-sub-option-label")).aa(f2 - 100.0f), new C01346_Aw(mutableBoolean2).bT("mod-list-options-option-sub-option-toggle")}));
    }

    @Override
    public void reset() {
        this.renderRarity.setValue(true);
        this.hideWhenOOB.setValue(false);
        super.reset();
    }

    public static class N05563_a
    implements C03080_aHg {
        private final C04380_aoY bEQ;

        public N05563_a(C04380_aoY c04380_aoY) {
            this.bEQ = c04380_aoY;
        }

        @Override
        public boolean isEnabled() {
            return this.bEQ.trackerEnabled.isTrue();
        }

        @Override
        public void setEnabled(boolean bl) {
            this.bEQ.trackerEnabled.setValue(bl);
        }

        @Override
        public String apw() {
            return this.bEQ.apw();
        }

        @Override
        public String aqJ() {
            return this.apw();
        }

        @Override
        public String getName() {
            return this.bEQ.getName();
        }

        @Override
        public void setName(String string) {
        }

        @Override
        public boolean aqK() {
            return this.bEQ.bEN;
        }

        @Override
        public void eH(boolean bl) {
            this.bEQ.bEN = bl;
        }

        @Override
        public boolean aqL() {
            return false;
        }

        @Override
        public void eI(boolean bl) {
        }

        public List<C05284_gb> aSv() {
            return this.bEQ.aSv();
        }

        public C05284_gb aSw() {
            return this.bEQ.aSw();
        }

        public void b(C05284_gb c05284_gb) {
            this.bEQ.b(c05284_gb);
        }

        public void aSx() {
            this.bEQ.aSx();
        }

        public void aSy() {
            this.bEQ.aSy();
        }

        public void a(C02585_YP c02585_YP, Float f2, boolean bl) {
            this.bEQ.a(c02585_YP, f2.floatValue(), bl);
        }
    }
}

