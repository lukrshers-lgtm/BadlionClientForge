/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01739_IR;
import net.badlion.a.C01807_Jg;
import net.badlion.a.C01813_Jm;
import net.badlion.a.C01822_Jv;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02797_aCO;

public class C01775_JA
extends C01739_IR {
    public C01775_JA() {
        super("Default");
    }

    @Override
    public void h(C01739_IR c01739_IR) {
        super.h(c01739_IR);
        c01739_IR.backgroundLightColor = new C02797_aCO(-1305596370);
        c01739_IR.backgroundMediumColor = new C02797_aCO(-1172365537);
        c01739_IR.backgroundDarkColor = new C02797_aCO(-1038082016);
        c01739_IR.backgroundSuperDarkColor = new C02797_aCO(-904916976);
        c01739_IR.backgroundExtremeDarkColor = new C02797_aCO(-16514044);
        c01739_IR.textData = new C01813_Jm(new C02797_aCO(-16777216), C01953_MT.ROBOTO_REGULAR, C01739_IR.N02514_a.alL);
        c01739_IR.subTitleTextData = new C01813_Jm(C01739_IR.N02514_a.alN, C01953_MT.ROBOTO_REGULAR);
        c01739_IR.headerTextData = new C01813_Jm(new C02797_aCO(-1), C01953_MT.ROBOTO_REGULAR, C01739_IR.N02514_a.SMALL);
        c01739_IR.subHeaderTextData = new C01813_Jm(C01739_IR.N02514_a.SMALL, C01953_MT.ROBOTO_REGULAR);
        c01739_IR.fancyFont = new C01813_Jm(new C02797_aCO(-1), C01953_MT.ROBOTO_REGULAR, C01739_IR.N02514_a.alL);
        c01739_IR.oldFont = new C01813_Jm(new C02797_aCO(-1), C01953_MT.MINECRAFT, C01739_IR.N02514_a.alL);
        c01739_IR.boldFont = new C01813_Jm(new C02797_aCO(-1), C01953_MT.ROBOTO_REGULAR, C01739_IR.N02514_a.alL);
        c01739_IR.placeholderTextData = new C01813_Jm(new C02797_aCO(0x33000000), C01953_MT.ROBOTO_REGULAR, C01739_IR.N02514_a.alL);
        c01739_IR.unselectedTextData = new C01813_Jm(new C02797_aCO(Integer.MIN_VALUE), C01953_MT.ROBOTO_REGULAR, C01739_IR.N02514_a.alL);
        c01739_IR.successTextData = new C01813_Jm(new C02797_aCO(-16725194), C01953_MT.ROBOTO_REGULAR, C01739_IR.N02514_a.alL);
        c01739_IR.dropdownSubColor = new C02797_aCO(-1172365537);
        c01739_IR.dropdownHoverColor = new C02797_aCO(-1038082016);
        c01739_IR.tooltipData = new C01822_Jv(new C02797_aCO(-803266785), this.normalRoundingData, new C01807_Jg(1.0f, new C02797_aCO(1292832527), 5.0f));
    }
}

