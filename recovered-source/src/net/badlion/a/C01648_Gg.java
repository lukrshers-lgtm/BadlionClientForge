/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01331_Ah;
import net.badlion.a.C01646_Ge;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02101_PI;
import net.badlion.a.C05125_db;
import net.badlion.a.C05772_pm;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C01648_Gg
extends C01646_Ge {
    public C01648_Gg(C02101_PI c02101_PI, C05772_pm c05772_pm) {
        super(c02101_PI, c05772_pm);
        this.ahs = false;
    }

    @Override
    protected C06309_zt EQ() {
        C06309_zt c06309_zt = (C06309_zt)new C06309_zt().bT("ts-menu-name-anchor");
        this.a(c06309_zt);
        String string = this.ahn.name;
        int n = string.indexOf(93);
        String string2 = string.substring(0, n + 1);
        string = string.substring(n + 1);
        if (!string.isEmpty()) {
            char c2 = string2.charAt(1);
            if (c2 == 'l' || c2 == 'r' || c2 == 'c') {
                c06309_zt.y((C06310_zu<?>)new C01331_Ah(string).bT("ts-menu-spacer-name"));
            } else if (c2 == '*') {
                float f2 = C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 22.0f, string);
                double d2 = Math.floor(400.0f / f2);
                StringBuilder stringBuilder = new StringBuilder("");
                int n2 = 0;
                while ((double)n2 < d2) {
                    stringBuilder.append(string);
                    ++n2;
                }
                c06309_zt.y((C06310_zu<?>)new C01331_Ah(stringBuilder.toString()).bT("ts-menu-name-channel-name"));
            }
        }
        return c06309_zt;
    }
}

