/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04448_apn;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06993_bZ;

public class C04449_apo {
    private static final Pattern bFv = Pattern.compile("(?:(?<potion>[a-zA-Z ]+ (?:I[XV]|V?I{0,3}) )|(?<powerup>[a-zA-Z ]+ ))(?<timer>\\d{0,2}:?\\d{1,2}:\\d{2})");
    private static final Pattern bFw = Pattern.compile("You have (?<effectCount>[0-9]+) active effects\\. Use \"/effects\" to see them!");
    private List<C04448_apn> bFx = new ArrayList<C04448_apn>();
    private List<C04448_apn> bFy = new ArrayList<C04448_apn>();
    private int bFz;
    private static final List<C04448_apn> bFA = Arrays.asList(new C04448_apn("\u00a7r\u00a7ePotion Effect II", "12:34"), new C04448_apn("\u00a7r\u00a7aEnchanting XP Boost III", "1:23:45"));
    private static final List<C04448_apn> bFB = Collections.singletonList(new C04448_apn("\u00a7r\u00a7bHoming Snowballs", "1:39"));

    public void N(String string, String string2) {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (c04083_ait.hideNightVisionFromTimers.isTrue() && string.startsWith("\u00a7r\u00a75Night Vision")) {
            return;
        }
        this.a(new C04448_apn(string, string2), this.bFx);
    }

    public void O(String string, String string2) {
        this.a(new C04448_apn(string, string2), this.bFy);
    }

    private void a(C04448_apn c04448_apn, List<C04448_apn> list) {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (c04083_ait.replaceRomanNumerals.isTrue()) {
            c04448_apn.iH(C06993_bZ.parseString(c04448_apn.aSN()));
        }
        list.add(c04448_apn);
    }

    public void aSQ() {
        this.bFx.clear();
        this.bFy.clear();
        C02555_Xm c02555_Xm = C05125_db.minecraft.UU().afw().afC();
        StringBuilder stringBuilder = new StringBuilder();
        if (c02555_Xm != null) {
            for (C02555_Xm object2 : c02555_Xm.ajs()) {
                stringBuilder.append(object2.ajr());
            }
        }
        String string = stringBuilder.toString();
        String string2 = C02489_WZ.getTextWithoutFormattingCodes(string);
        Matcher matcher = bFv.matcher(string2);
        while (matcher.find()) {
            String string3 = matcher.group("potion");
            if (string3 != null) {
                this.N(string3, matcher.group("timer"));
                continue;
            }
            string3 = matcher.group("powerup");
            if (string3 == null) continue;
            this.O(string3, matcher.group("timer"));
        }
        boolean bl = false;
        matcher = bFw.matcher(string2);
        while (!bl && matcher.find()) {
            try {
                this.bFz = Integer.parseInt(matcher.group("effectCount"));
                bl = true;
            }
            catch (NumberFormatException numberFormatException) {
                this.bFz = 0;
            }
        }
        if (!bl) {
            this.bFz = 0;
        }
        Collections.sort(this.bFx);
        Collections.sort(this.bFy);
    }

    public List<C04448_apn> aSR() {
        return this.bFx;
    }

    public List<C04448_apn> aSS() {
        return this.bFy;
    }

    public static List<C04448_apn> aST() {
        return bFA;
    }

    public static List<C04448_apn> aSU() {
        return bFB;
    }

    public boolean aSV() {
        return !C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aDk().fO(false).isEmpty();
    }

    public int aSW() {
        return this.bFz;
    }
}

