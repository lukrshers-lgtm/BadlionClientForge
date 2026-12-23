/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C02480_WQ;
import net.badlion.a.C02809_aCa;
import net.badlion.a.C02813_aCe;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.Pair;

public class C02817_aCi
extends C02813_aCe {
    private Boolean csi;
    private static final List<Pair<String, String>> csj = new ArrayList<Pair<String, String>>();
    private static final List<Pattern> csk = new ArrayList<Pattern>();

    public C02817_aCi(C02809_aCa c02809_aCa, String string, Boolean bl) {
        super(c02809_aCa, string, string);
        this.csi = bl;
    }

    public static Boolean lv(String string) {
        if (!C05125_db.getInstance().getWrapper().getActiveModProfile().getChatSettings().iH().booleanValue()) {
            return false;
        }
        for (Pair<String, String> pair : csj) {
            Pattern pattern = Pattern.compile(String.format(Locale.ROOT, "(?:%s|%s)", pair.getA(), pair.getB()));
            Matcher matcher = pattern.matcher(C02480_WQ.ey(string));
            if (!matcher.find()) continue;
            boolean bl = true;
            String string2 = matcher.group(1);
            if (string2 == null) {
                string2 = matcher.group(2);
                bl = false;
            }
            for (Pattern object2 : csk) {
                Matcher matcher2 = object2.matcher(string2);
                if (!matcher2.find()) continue;
                string2 = matcher2.replaceAll("");
            }
            string2 = string2.replace(" ", "");
            String string3 = matcher.replaceAll("");
            C02817_aCi c02817_aCi = (C02817_aCi)C05125_db.jF.a(C02809_aCa.IN_GAME, string2);
            if (c02817_aCi == null) {
                C02817_aCi c02817_aCi2 = new C02817_aCi(C02809_aCa.IN_GAME, string2, bl);
                C05125_db.jF.a(C02809_aCa.IN_GAME, c02817_aCi2);
            }
            return true;
        }
        return false;
    }

    static {
        csj.add(Pair.of(String.format(Locale.ROOT, "^\\[%s[ ]?-\\>[ ]?me\\]\\s", "(.{3,30})"), String.format(Locale.ROOT, "^\\[me[ ]?-\\>[ ]?%s\\]\\s", "(.{3,30})")));
        csj.add(Pair.of(String.format(Locale.ROOT, "^From %s ?:\\s", "(.{3,30})"), String.format(Locale.ROOT, "^To %s ?:\\s", "(.{3,30})")));
        csj.add(Pair.of(String.format(Locale.ROOT, "^%s whispers to you:\\s", "(.{3,30})"), String.format(Locale.ROOT, "^You whisper to %s\\s", "(.{3,30})")));
        csk.add(Pattern.compile("\\[[\\S]*\\]"));
        csk.add(Pattern.compile("\\<[\\S]*\\>"));
        csk.add(Pattern.compile("\\([\\S]*\\)"));
    }
}

