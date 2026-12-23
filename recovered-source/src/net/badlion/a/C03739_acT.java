/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02381_UX;
import net.badlion.a.C03628_aaO;
import net.badlion.a.C03720_acA;
import net.badlion.a.C03726_acG;
import net.badlion.a.C03727_acH;
import net.badlion.a.C03728_acI;
import net.badlion.a.C03768_acw;
import net.badlion.a.C03779_adG;
import net.badlion.a.C03809_adk;
import net.badlion.a.C03810_adl;
import net.badlion.a.C03811_adm;
import net.badlion.a.C03812_adn;
import net.badlion.a.C05165_eO;

public class C03739_acT {
    public void a(C03628_aaO c03628_aaO, C05165_eO c05165_eO) {
        C03809_adk c03809_adk2;
        C03727_acH c03727_acH = c03628_aaO.apC();
        if (!C03628_aaO.aTF.atB()) {
            return;
        }
        String string = C03768_acw.stripFormatting(c05165_eO.kE().ajp());
        C03726_acG c03726_acG = C03628_aaO.aTG;
        if (c03726_acG.ate()) {
            if (string.startsWith("A kick occurred in your connection")) {
                c05165_eO.setCancelled(true);
            } else if (string.startsWith("Illegal characters in chat")) {
                c05165_eO.setCancelled(true);
                c03726_acG.eL(false);
            }
        }
        if (!c03727_acH.isEnabled()) {
            return;
        }
        C03728_acI c03728_acI = C03628_aaO.aTK;
        C03720_acA c03720_acA = c03727_acH.atf();
        if (c03728_acI == null) {
            return;
        }
        for (C03809_adk c03809_adk2 : c03728_acI.atr()) {
            C03810_adl c03810_adl = c03809_adk2.fz(string);
            if (!c03810_adl.matches()) continue;
            c05165_eO.setCancelled(c03809_adk2.c(c03720_acA));
            return;
        }
        C02381_UX c02381_UX = c05165_eO.kE().ajx().ajM();
        c03809_adk2 = c02381_UX == null ? null : C03768_acw.stripFormatting(c02381_UX.ZQ().ajp());
        for (C03811_adm c03811_adm : c03728_acI.ats()) {
            C03812_adn c03812_adn = c03811_adm.fA(string);
            if (!c03812_adn.matches()) continue;
            C03779_adG c03779_adG = C03628_aaO.aTC.atI();
            c03812_adn.c(c03779_adG);
            c03811_adm.a((String)((Object)c03809_adk2), c03779_adG);
            c05165_eO.setCancelled(c03811_adm.c(c03720_acA));
        }
    }
}

