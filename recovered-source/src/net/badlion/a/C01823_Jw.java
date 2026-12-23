/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C01346_Aw;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01764_Iq;
import net.badlion.a.C01801_Ja;
import net.badlion.a.C01802_Jb;
import net.badlion.a.C01806_Jf;
import net.badlion.a.C01807_Jg;
import net.badlion.a.C01808_Jh;
import net.badlion.a.C01809_Ji;
import net.badlion.a.C01810_Jj;
import net.badlion.a.C01811_Jk;
import net.badlion.a.C01812_Jl;
import net.badlion.a.C01813_Jm;
import net.badlion.a.C01815_Jo;
import net.badlion.a.C01821_Ju;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C01823_Jw
extends C01739_IR {
    public C01823_Jw() {
        super("Classic");
        this.inputQuad = new C01808_Jh(new C02797_aCO(Integer.MIN_VALUE));
        this.elementQuad = new C01808_Jh(new C02797_aCO(0x4D000000));
        this.containerQuad = new C01808_Jh(new C02797_aCO(Integer.MIN_VALUE));
        this.footerQuad = new C01808_Jh(new C02797_aCO(0x66000000));
        this.headerQuad = new C01808_Jh(new C02797_aCO(-1308622848));
        this.backgroundQuad = new C01808_Jh(new C02797_aCO(-1));
        this.bannerQuad = new C01808_Jh(new C02797_aCO(-1308622848));
        this.bannerDividerQuad = new C01808_Jh(new C02797_aCO(-1304609475));
        this.horizontalDividerQuad = new C01808_Jh(new C02797_aCO(-5592406));
        this.sectionQuad = new C01808_Jh(new C02797_aCO(-1308622848));
        this.innerHeaderQuad = new C01808_Jh(new C02797_aCO(Integer.MIN_VALUE));
        this.borderColorQuad = new C01808_Jh(new C02797_aCO(-1));
        this.outlineData = new C01807_Jg(false);
        this.roundingData = new C01809_Ji(3.0f);
        this.shadowData = new C01811_Jk();
        this.selectedPillsData = new C01808_Jh(new C02797_aCO(-13948117));
        this.hoverPillsData = new C01808_Jh(new C02797_aCO(0x662B2B2B));
        this.placeholderTextData = new C01813_Jm(new C02797_aCO(0x33F6F6F6));
        this.textData = new C01813_Jm(new C02797_aCO(-1), C01953_MT.MINECRAFT);
        this.headerTextData = new C01813_Jm(new C02797_aCO(-1), C01953_MT.FJALLA_ONE);
        this.unselectedTextData = new C01813_Jm(new C02797_aCO(-2130706433));
        this.scrollbarData = new C01810_Jj(new C02797_aCO(-14671840), new C02797_aCO(-4144960), C01810_Jj.N02600_a.CLASSIC, false);
        C02474_WK c02474_WK = C05125_db.jd.dY("blc/textures/gui/icon/classic-background.png");
        this.toggleSwitchData = new C01815_Jo(C01346_Aw.N02098_a.SQUARE, null, c02474_WK, new C02797_aCO(-1), new C02797_aCO(-2130706433), new C02797_aCO(-9145228), new C02797_aCO(-14826497));
        this.sliderData = new C01812_Jl(C01764_Iq.N02552_b.SQUARE, c02474_WK, new C02797_aCO(-9145228), new C02797_aCO(-1));
        this.dropdownData = new C01802_Jb(new C02797_aCO(-15461356), new C02797_aCO(0x33000000), new MutableBoolean(true), new C02797_aCO(0x332B2B2B), new C01807_Jg());
        this.buttonRenderer = C01801_Ja.N02590_a.CLASSIC;
        this.primaryButtonData = new C01801_Ja(new C02797_aCO(-9342607), new C02797_aCO(-8023860), new C02797_aCO(-1));
        this.keybindData = new C01806_Jf(new C02797_aCO(-1241513984), new C02797_aCO(-592138));
        this.rightClickData = new C01821_Ju(new C02797_aCO(-1090519040), new C02797_aCO(435615478), new C02797_aCO(-7368817));
    }
}

