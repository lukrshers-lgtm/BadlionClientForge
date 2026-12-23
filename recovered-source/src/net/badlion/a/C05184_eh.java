/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.BetterFramesConfig;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05285_gc;
import net.badlion.clientcommon.util.C06950_aj;
import net.badlion.clientcommon.util.C06951_ak;
import net.badlion.clientcommon.util.C06952_al;
import org.apache.commons.lang3.mutable.MutableBoolean;

@C02744_aBO
public class C05184_eh {
    @Deprecated
    private C06952_al<Float> guiScaling = new C06952_al<Float>(Float.valueOf(100.0f));
    private C06951_ak textShadow = new C06951_ak(true);
    private C06951_ak fancyFont = new C06951_ak(false);
    private C06951_ak vanillaFont = new C06951_ak(false);
    private C06950_aj prefixColor = new C06950_aj(-22016);
    private C06950_aj bracketsColor = new C06950_aj(-5592406);
    private C06950_aj valueColor = new C06950_aj(-1);
    private C06950_aj underlineColor = new C06950_aj(-8882056);
    private C06950_aj italicColor = new C06950_aj(-8882056);
    private C06950_aj boldColor = new C06950_aj(-8882056);
    private C06952_al<C05285_gc> formattingMode = new C06952_al<C05285_gc>(C05285_gc.MODE_1);
    private C06951_ak showPrefix = new C06951_ak(true);
    private C06950_aj textBracketsColor = new C06950_aj(-1, false);

    public C05184_eh() {
        this.textBracketsColor.P(new C02797_aCO(-1, false));
    }

    public C06951_ak jl() {
        return this.textShadow;
    }

    public C06951_ak jm() {
        return this.fancyFont;
    }

    public C06951_ak jn() {
        return this.vanillaFont;
    }

    public MutableBoolean jp() {
        if (C05125_db.eX()) {
            BetterFramesConfig betterFramesConfig = C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
            return betterFramesConfig.getLiteTextShadow();
        }
        return this.textShadow;
    }

    public MutableBoolean iG() {
        if (C05125_db.eX()) {
            BetterFramesConfig betterFramesConfig = C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
            return betterFramesConfig.getLiteFancyFont();
        }
        return this.fancyFont;
    }

    public MutableBoolean jq() {
        if (C05125_db.eX()) {
            BetterFramesConfig betterFramesConfig = C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
            return betterFramesConfig.getLiteVanillaFont();
        }
        return this.vanillaFont;
    }

    public C06950_aj jJ() {
        return this.prefixColor;
    }

    public C06950_aj jj() {
        return this.bracketsColor;
    }

    public C06950_aj jK() {
        return this.valueColor;
    }

    public C06950_aj jL() {
        return this.underlineColor;
    }

    public C06950_aj jM() {
        return this.italicColor;
    }

    public C06950_aj jN() {
        return this.boldColor;
    }

    public C06952_al<C05285_gc> jO() {
        return this.formattingMode;
    }

    public C06951_ak jP() {
        return this.showPrefix;
    }

    public C06950_aj jQ() {
        return this.textBracketsColor;
    }

    public C05184_eh jR() {
        C05184_eh c05184_eh = new C05184_eh();
        c05184_eh.guiScaling.a(this.guiScaling);
        c05184_eh.textShadow.ao(this.textShadow);
        c05184_eh.fancyFont.ao(this.fancyFont);
        c05184_eh.vanillaFont.ao(this.vanillaFont);
        c05184_eh.prefixColor.P(this.prefixColor);
        c05184_eh.bracketsColor.P(this.bracketsColor);
        c05184_eh.valueColor.P(this.valueColor);
        c05184_eh.underlineColor.P(this.underlineColor);
        c05184_eh.italicColor.P(this.italicColor);
        c05184_eh.boldColor.P(this.boldColor);
        c05184_eh.formattingMode.a(this.formattingMode);
        c05184_eh.showPrefix.ao(this.showPrefix);
        c05184_eh.textBracketsColor.P(this.textBracketsColor);
        return c05184_eh;
    }
}

