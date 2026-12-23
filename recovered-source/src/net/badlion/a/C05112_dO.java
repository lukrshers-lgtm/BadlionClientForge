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
import net.badlion.clientcommon.util.C06950_aj;
import net.badlion.clientcommon.util.C06951_ak;
import net.badlion.clientcommon.util.C06952_al;
import org.apache.commons.lang3.mutable.MutableBoolean;

@C02744_aBO
public class C05112_dO {
    private C06950_aj backgroundColor = new C06950_aj(Integer.MIN_VALUE);
    private C06950_aj backgroundBorderColor = new C06950_aj(-1);
    private C06950_aj textColor;
    private C06950_aj brackets;
    private C06951_ak showColon;
    private C06951_ak textShadow;
    private C06951_ak fancyFont;
    private C06951_ak vanillaFont;
    private C06951_ak rescale;
    private C06951_ak roundedCorners;
    private C06952_al<Float> textSize;
    private int borderWidth;

    public C05112_dO() {
        this.backgroundBorderColor.setEnabled(false);
        this.textColor = new C06950_aj(-1);
        this.brackets = new C06950_aj(-1, false);
        this.brackets.P(new C02797_aCO(-1, false));
        this.showColon = new C06951_ak(true);
        this.textShadow = new C06951_ak(true);
        this.fancyFont = new C06951_ak(false);
        this.vanillaFont = new C06951_ak(false);
        this.rescale = new C06951_ak(false);
        this.textSize = new C06952_al<Float>(Float.valueOf(1.0f));
        this.roundedCorners = new C06951_ak(false);
        this.borderWidth = 1;
    }

    public C06950_aj jg() {
        return this.backgroundColor;
    }

    public C06950_aj jh() {
        return this.backgroundBorderColor;
    }

    public C06950_aj ji() {
        return this.textColor;
    }

    public C06950_aj jj() {
        return this.brackets;
    }

    public C06951_ak jk() {
        return this.showColon;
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

    public C06951_ak jo() {
        return this.roundedCorners;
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

    public C06951_ak jr() {
        return this.rescale;
    }

    public C06952_al<Float> js() {
        return this.textSize;
    }

    public int jt() {
        return this.borderWidth;
    }

    public void V(int n) {
        this.borderWidth = n;
    }

    public C05112_dO ju() {
        C05112_dO c05112_dO = new C05112_dO();
        c05112_dO.backgroundColor.P(this.backgroundColor);
        c05112_dO.backgroundBorderColor.P(this.backgroundBorderColor);
        c05112_dO.textColor.P(this.textColor);
        c05112_dO.brackets.P(this.brackets);
        c05112_dO.showColon.ao(this.showColon);
        c05112_dO.textShadow.ao(this.textShadow);
        c05112_dO.fancyFont.ao(this.fancyFont);
        c05112_dO.vanillaFont.ao(this.vanillaFont);
        c05112_dO.rescale.ao(this.rescale);
        c05112_dO.borderWidth = this.borderWidth;
        c05112_dO.roundedCorners.ao(this.roundedCorners);
        return c05112_dO;
    }

    public C05112_dO B(boolean bl) {
        this.backgroundBorderColor.setEnabled(bl);
        return this;
    }
}

