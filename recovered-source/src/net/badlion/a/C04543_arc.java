/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C02437_Va;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04486_aqY;
import net.badlion.a.C04569_asB;
import net.badlion.a.C05125_db;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05234_fe;

public class C04543_arc
extends C04054_aiQ {
    private static final Pattern bQV = Pattern.compile("[A-Z]{2,}");
    private final transient List<Integer> bQW = new ArrayList<Integer>();

    @C04045_aiH
    private void l(C05223_fT c05223_fT) {
        this.bQW.clear();
        if (!this.aXL()) {
            return;
        }
        C02437_Va c02437_Va = (C02437_Va)C05125_db.minecraft.UQ().Zi();
        Matcher matcher = bQV.matcher(C04569_asB.bbc().orElse(""));
        StringBuilder stringBuilder = new StringBuilder();
        while (matcher.find()) {
            stringBuilder.append(matcher.group()).append(" ");
        }
        if (stringBuilder.length() == 0) {
            return;
        }
        String string = stringBuilder.deleteCharAt(stringBuilder.length() - 1).toString();
        for (int i = 0; i < c02437_Va.ZS(); ++i) {
            String string2;
            C02444_Vh c02444_Vh = c02437_Va.getContents().get(i);
            if (c02444_Vh == null || c02444_Vh.isEmpty() || c02444_Vh.getDisplayName() == null || c02444_Vh.getDisplayName().isEmpty() || !this.W(string, string2 = C02489_WZ.getTextWithoutFormattingCodes(c02444_Vh.getDisplayName().toUpperCase(Locale.ROOT))) || c02444_Vh.aaS()) continue;
            this.bQW.add(i);
        }
    }

    private boolean W(String string, String string2) {
        return string2.contains(string) || string.equals("SILVER") && string2.contains("LIGHT GRAY") || string.equals("WHITE") && (string2.contains("WHITE") || string2.equals("WOOL") || string2.equals("BONE MEAL")) || string.equals("BLACK") && string2.contains("INK SAC") || string.equals("BLUE") && string2.equals("LAPIS LAZULI") || string.equals("BROWN") && string2.contains("COCOA");
    }

    @C04045_aiH
    private void d(C05234_fe c05234_fe) {
        if (!this.aXL()) {
            return;
        }
        C02437_Va c02437_Va = (C02437_Va)C05125_db.minecraft.UQ().Zi();
        for (int n : this.bQW) {
            C04486_aqY.a(c02437_Va.cK(n), C04054_aiQ.getSkyblockAddons().terminalSolverIndicatorColor, 0);
        }
    }

    @Override
    public boolean isEnabled() {
        if (!super.isEnabled() || !this.aXL()) {
            this.bQW.clear();
            return false;
        }
        return true;
    }

    private boolean aXL() {
        return C04569_asB.bbc().filter(string -> string.startsWith("Select all the ")).isPresent();
    }

    public boolean aUL() {
        return this.aXL();
    }
}

