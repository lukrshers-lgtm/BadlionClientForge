/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01739_IR;
import net.badlion.a.C01813_Jm;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;

public class C01776_JB
extends C01739_IR {
    public C01776_JB() {
        super("Transparent");
    }

    @Override
    public void h(C01739_IR c01739_IR) {
        super.h(c01739_IR);
        if (C05125_db.eX()) {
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
        }
    }
}

