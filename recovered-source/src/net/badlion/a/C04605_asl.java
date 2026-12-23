/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04606_asm;
import net.badlion.a.C05125_db;
import net.badlion.a.C05165_eO;
import net.badlion.a.C05217_fN;
import net.badlion.a.C05223_fT;

public class C04605_asl
extends C04054_aiQ {
    private static final Pattern bWu = Pattern.compile("(\\d+) (\\w+) Essence");
    private static final Pattern bWv = Pattern.compile("^(\\w+) found a (\\w+) Essence");
    private static final Pattern[] bWw = new Pattern[]{Pattern.compile("\\[Bazaar\\] Sold (?<amt>[\\d,]+)x (?<type>\\w+) Essence for [\\d,.]+ coins!"), Pattern.compile("\\[Bazaar\\] Sell Offer Setup! (?<amt>[\\d,]+)x (?<type>\\w+) Essence for [\\d,.]+ coins\\.")};
    private static final Pattern[] bWx = new Pattern[]{Pattern.compile("\\[Bazaar\\] Bought (?<amt>[\\d,]+)x (?<type>\\w+) Essence for [\\d,.]+ coins!"), Pattern.compile("\\[Bazaar\\] Cancelled! Refunded (?<amt>[\\d,]+)x (?<type>\\w+) Essence from cancelling Sell Offer!"), Pattern.compile("\\[Bazaar\\] Claimed (?<amt>[\\d,]+)x (?<type>\\w+) Essence worth [\\d,.]+ coins bought for [\\d,.]+ each!")};
    private int bWy;
    private C04606_asm bWz;
    private int bWA;
    private long bWB = 0L;

    public int b(C04606_asm c04606_asm) {
        return C04083_ait.bhr.aFf().aFi().getOrDefault((Object)c04606_asm, 0);
    }

    @C04045_aiH
    private void e(C05223_fT c05223_fT) {
        C02444_Vh c02444_Vh;
        Object object;
        Object object2;
        if (!C04083_ait.aCw()) {
            return;
        }
        C04083_ait.bhB.iA("Essence").ifPresent(c04447_apm -> {
            for (Map.Entry<String, String> entry : c04447_apm.entrySet()) {
                try {
                    C04606_asm c04606_asm = C04606_asm.fromName(entry.getKey());
                    int n = Integer.parseInt(entry.getValue().replace(",", ""));
                    this.b(c04606_asm, n);
                }
                catch (NumberFormatException numberFormatException) {}
            }
        });
        C02508_Ws c02508_Ws = C05125_db.minecraft.UT();
        if (c02508_Ws != null && c02508_Ws.afO() && c02508_Ws.afQ().ZR().equals("Your Essence")) {
            object2 = c02508_Ws.afQ().cJ(10);
            object = c02508_Ws.afQ().cJ(12);
            c02444_Vh = c02508_Ws.afQ().cJ(14);
            C02444_Vh c02444_Vh2 = c02508_Ws.afQ().cJ(16);
            C02444_Vh c02444_Vh3 = c02508_Ws.afQ().cJ(28);
            C02444_Vh c02444_Vh4 = c02508_Ws.afQ().cJ(30);
            C02444_Vh c02444_Vh5 = c02508_Ws.afQ().cJ(32);
            C02444_Vh c02444_Vh6 = c02508_Ws.afQ().cJ(34);
            this.b(C04606_asm.WITHER, this.ac((C02444_Vh)object2));
            this.b(C04606_asm.SPIDER, this.ac((C02444_Vh)object));
            this.b(C04606_asm.UNDEAD, this.ac(c02444_Vh));
            this.b(C04606_asm.DRAGON, this.ac(c02444_Vh2));
            this.b(C04606_asm.GOLD, this.ac(c02444_Vh3));
            this.b(C04606_asm.DIAMOND, this.ac(c02444_Vh4));
            this.b(C04606_asm.ICE, this.ac(c02444_Vh5));
            this.b(C04606_asm.CRIMSON, this.ac(c02444_Vh6));
        }
        if (c02508_Ws != null && c02508_Ws.afO() && c02508_Ws.afQ().ZR().endsWith("Essence Shop")) {
            object2 = c02508_Ws.afQ().ZR().replace("Essence Shop", "").trim();
            object = C04606_asm.fromName((String)object2);
            c02444_Vh = c02508_Ws.afQ().cJ(4);
            this.b((C04606_asm)((Object)object), this.b(c02444_Vh, (String)object2));
        }
        if (c02508_Ws != null && c02508_Ws.afO() && c02508_Ws.afQ().ZR().startsWith("Essence \u279c ")) {
            object2 = c02508_Ws.afQ().ZR().replace("Essence \u279c ", "").split(" ")[0];
            object = C04606_asm.fromName((String)object2);
            c02444_Vh = c02508_Ws.afQ().cJ(11);
            this.b((C04606_asm)((Object)object), this.b(c02444_Vh, (String)object2));
        }
    }

    @C04045_aiH
    private void g(C05165_eO c05165_eO) {
        String[] stringArray;
        int n;
        C04606_asm c04606_asm;
        Matcher matcher;
        String object;
        String string = C02489_WZ.getTextWithoutFormattingCodes(c05165_eO.kE().ajp());
        Matcher matcher2 = bWv.matcher(string);
        if (matcher2.matches() && !"You".equals(object = matcher2.group(1))) {
            C04606_asm numberFormatException = C04606_asm.fromName(matcher2.group(2));
            this.a(numberFormatException, 1);
        }
        for (Pattern pattern : bWw) {
            matcher = pattern.matcher(string);
            if (!matcher.matches()) continue;
            try {
                c04606_asm = C04606_asm.fromName(matcher.group("type"));
                n = Integer.parseInt(matcher.group("amt"));
                this.a(c04606_asm, -n);
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }
        for (Pattern pattern : bWx) {
            matcher = pattern.matcher(string);
            if (!matcher.matches()) continue;
            try {
                c04606_asm = C04606_asm.fromName(matcher.group("type"));
                n = Integer.parseInt(matcher.group("amt"));
                this.a(c04606_asm, n);
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }
        if (string.equals("You salvaged 1 item for:") || string.startsWith("You salvaged ") && string.endsWith(" items for:")) {
            this.bWB = System.currentTimeMillis();
        }
        if (string.endsWith(" Essence!") && System.currentTimeMillis() - this.bWB < 100L && (stringArray = string.trim().split(" ")).length == 3) {
            try {
                C04606_asm c04606_asm2 = C04606_asm.fromName(stringArray[1]);
                int n2 = Integer.parseInt(stringArray[0].replace("x", ""));
                this.a(c04606_asm2, n2);
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }
    }

    private int b(C02444_Vh c02444_Vh, String string) {
        if (c02444_Vh.isEmpty()) {
            return -1;
        }
        List<String> list = c02444_Vh.dB(false);
        for (String string2 : list) {
            String string3 = C02489_WZ.getTextWithoutFormattingCodes(string2);
            if (!string3.startsWith("Your " + string + " Essence: ")) continue;
            String string4 = string3.split(":")[1].trim().replace(",", "");
            try {
                return Integer.parseInt(string4);
            }
            catch (NumberFormatException numberFormatException) {
            }
        }
        return -1;
    }

    private int ac(C02444_Vh c02444_Vh) {
        if (c02444_Vh.isEmpty()) {
            return -1;
        }
        List<String> list = c02444_Vh.dB(false);
        if (list.size() < 2) {
            return -1;
        }
        String string = C02489_WZ.getTextWithoutFormattingCodes(list.get(1));
        if (!string.startsWith("You currently own ")) {
            return -1;
        }
        String string2 = string.replace("You currently own ", "").split(" ")[0].replace(",", "");
        try {
            return Integer.parseInt(string2);
        }
        catch (NumberFormatException numberFormatException) {
            return -1;
        }
    }

    public void jW(String string) {
        Matcher matcher = bWu.matcher(string);
        while (matcher.find()) {
            try {
                int n = Integer.parseInt(matcher.group(1));
                C04606_asm c04606_asm = C04606_asm.fromName(matcher.group(2));
                if (this.bWz != null && this.bWy == n && this.bWz == c04606_asm) {
                    ++this.bWA;
                    if (this.bWA != 3) continue;
                    this.bWz = null;
                    continue;
                }
                this.bWz = c04606_asm;
                this.bWy = n;
                this.bWA = 1;
                this.a(c04606_asm, n);
            }
            catch (NumberFormatException numberFormatException) {}
        }
    }

    private void a(C04606_asm c04606_asm, int n) {
        if (c04606_asm == null) {
            return;
        }
        Map<C04606_asm, Integer> map = C04083_ait.bhr.aFf().aFi();
        if (map.containsKey((Object)c04606_asm)) {
            map.put(c04606_asm, map.get((Object)c04606_asm) + n);
        } else {
            map.put(c04606_asm, n);
        }
        int n2 = map.get((Object)c04606_asm);
        C05125_db.getInstance().getActiveModProfile().passEvent(new C05217_fN(c04606_asm, n2, n));
    }

    private void b(C04606_asm c04606_asm, int n) {
        if (c04606_asm == null || n == -1) {
            return;
        }
        Map<C04606_asm, Integer> map = C04083_ait.bhr.aFf().aFi();
        Integer n2 = map.get((Object)c04606_asm);
        map.put(c04606_asm, n);
        if (n2 != null) {
            int n3 = n - n2;
            C05125_db.getInstance().getActiveModProfile().passEvent(new C05217_fN(c04606_asm, n, n3));
        } else {
            C05125_db.getInstance().getActiveModProfile().passEvent(new C05217_fN(c04606_asm, n, 0));
        }
    }
}

