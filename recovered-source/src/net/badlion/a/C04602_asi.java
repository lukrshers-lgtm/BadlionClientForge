/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C04041_aiD;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04115_ajY;
import net.badlion.a.C04170_aka;
import net.badlion.a.C04171_akb;
import net.badlion.a.C04175_akf;
import net.badlion.a.C04603_asj;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05218_fO;
import net.badlion.a.C05223_fT;
import net.badlion.clientcommon.util.C06993_bZ;
import net.badlion.clientcommon.util.Pair;
import org.jetbrains.annotations.NotNull;

public class C04602_asi
extends C04054_aiQ {
    private static final float[] bWf = new float[]{0.0f, 50.0f, 175.0f, 375.0f, 675.0f, 1175.0f, 1925.0f, 2925.0f, 4425.0f, 6425.0f, 9925.0f, 14925.0f, 22425.0f, 32425.0f, 47425.0f, 67425.0f, 97425.0f, 147425.0f, 222425.0f, 322425.0f, 522425.0f, 822425.0f, 1222425.0f, 1722425.0f, 2322425.0f, 3022425.0f, 3822425.0f, 4722425.0f, 5722425.0f, 6822425.0f, 8022425.0f, 9322425.0f, 1.0722425E7f, 1.2222425E7f, 1.3822425E7f, 1.5522425E7f, 1.7322424E7f, 1.9222424E7f, 2.1222424E7f, 2.3322424E7f, 2.5522424E7f, 2.7822424E7f, 3.0222424E7f, 3.2722424E7f, 3.5322424E7f, 3.8072424E7f, 4.0972424E7f, 4.4072424E7f, 4.7472424E7f, 5.1172424E7f, 5.5172424E7f, 5.9472424E7f, 6.4072424E7f, 6.8972424E7f, 7.4172424E7f, 7.9672424E7f, 8.5472424E7f, 9.1572424E7f, 9.7972424E7f, 1.04672424E8f, 1.11672424E8f};
    private static final Pattern bWg = Pattern.compile(" (?<skill>[\\w ]+) (?<level>\\d+): (?<percent>\\d+(?:.\\d+)?%|MAX)");
    private static final Pattern bWh = Pattern.compile(" (?<skill>[\\w ]+) (?<level>\\d+): (?<exp>[\\d,]+)/[\\d.,]+[kMBT]?");
    private static final Pattern bWi = Pattern.compile(".* (?<initialExp>(\u00a7e([0-9.,]+))\u00a76/\u00a7e([0-9.,]+)([kMBT])?)");
    private static final Pattern bWj = Pattern.compile(".* (?<initialExp>(\u00a76([0-9.,]+))) XP");
    private static final Pattern bWk = Pattern.compile("\\s*SKILL LEVEL UP (?<skill>\\w+) [^\u279c]+\u279c(?<level>.+)");
    private static final Pattern bWl = Pattern.compile("\\s*SKILL LEVEL UP (?<skill>\\w+) [I1]]");
    private N05845_b bWm = null;
    private double bWn = 0.0;
    private int bWo = 0;
    private long bWp = 0L;
    @C04045_aiH
    private final C04170_aka.N05315_a bWq = new C04170_aka.N05315_a().aHX().a(C04175_akf.CONTAINS, "SKILL LEVEL UP").a((C04171_akb c04171_akb, Matcher matcher) -> {
        String string = C02489_WZ.getTextWithoutFormattingCodes(c04171_akb.bqA);
        Matcher matcher2 = bWk.matcher(string);
        Matcher matcher3 = bWl.matcher(string);
        if (matcher2.matches() || matcher3.matches()) {
            String string2 = matcher2.matches() ? matcher2.group("skill") : matcher3.group("skill");
            String string3 = matcher2.matches() ? matcher2.group("level") : "1";
            C04115_ajY c04115_ajY = C04115_ajY.getFromString(string2);
            if (c04115_ajY != null) {
                int n;
                try {
                    n = Integer.parseInt(string3);
                }
                catch (NumberFormatException numberFormatException) {
                    n = C06993_bZ.mF(string3);
                }
                if (n != -1) {
                    C04083_ait.bhg.g(c04115_ajY).a(C04602_asi.gM(n), (double)C04602_asi.gM(n + 1) - 0.1, N05846_c.CHAT_LEVELUP);
                }
            }
        }
    });

    @C04045_aiH
    private void e(C05223_fT c05223_fT) {
        Object object;
        Object object2;
        C02444_Vh c02444_Vh;
        Object object3;
        if (C04617_asx.getProfileName() == null) {
            return;
        }
        C02508_Ws c02508_Ws = C05125_db.minecraft.UT();
        if (c02508_Ws != null && c02508_Ws.afO() && c02508_Ws.afQ().ZR().equals("Your Skills")) {
            object3 = c02508_Ws.afQ().cJ(19);
            C02444_Vh c02444_Vh2 = c02508_Ws.afQ().cJ(20);
            C02444_Vh c02444_Vh3 = c02508_Ws.afQ().cJ(21);
            C02444_Vh c02444_Vh4 = c02508_Ws.afQ().cJ(22);
            C02444_Vh c02444_Vh5 = c02508_Ws.afQ().cJ(23);
            c02444_Vh = c02508_Ws.afQ().cJ(24);
            object2 = c02508_Ws.afQ().cJ(25);
            object = c02508_Ws.afQ().cJ(29);
            C02444_Vh c02444_Vh6 = c02508_Ws.afQ().cJ(30);
            C02444_Vh c02444_Vh7 = c02508_Ws.afQ().cJ(31);
            C02444_Vh c02444_Vh8 = c02508_Ws.afQ().cJ(32);
            this.g(C04115_ajY.TAMING).a(this.ab(c02444_Vh7), N05846_c.SKILLS_GUI);
            this.g(C04115_ajY.FARMING).a(this.ab(c02444_Vh2), N05846_c.SKILLS_GUI);
            this.g(C04115_ajY.MINING).a(this.ab(c02444_Vh4), N05846_c.SKILLS_GUI);
            this.g(C04115_ajY.COMBAT).a(this.ab((C02444_Vh)object3), N05846_c.SKILLS_GUI);
            this.g(C04115_ajY.FORAGING).a(this.ab(c02444_Vh5), N05846_c.SKILLS_GUI);
            this.g(C04115_ajY.FISHING).a(this.ab(c02444_Vh3), N05846_c.SKILLS_GUI);
            this.g(C04115_ajY.ENCHANTING).a(this.ab(c02444_Vh), N05846_c.SKILLS_GUI);
            this.g(C04115_ajY.ALCHEMY).a(this.ab((C02444_Vh)object2), N05846_c.SKILLS_GUI);
            this.g(C04115_ajY.RUNECRAFTING).a(this.ab(c02444_Vh6), N05846_c.SKILLS_GUI);
            this.g(C04115_ajY.CARPENTRY).a(this.ab((C02444_Vh)object), N05846_c.SKILLS_GUI);
            this.g(C04115_ajY.SOCIAL).a(this.ab(c02444_Vh8), N05846_c.SKILLS_GUI);
        }
        C04083_ait.bhB.iA("Skills").ifPresent(c04447_apm -> {
            for (String string : c04447_apm.aSL()) {
                double d2;
                double d3;
                int n;
                C04115_ajY c04115_ajY;
                String string2;
                String string3;
                String string4;
                Matcher matcher = bWg.matcher(string);
                if (matcher.matches()) {
                    string4 = matcher.group("skill");
                    string3 = matcher.group("level");
                    string2 = matcher.group("percent");
                    c04115_ajY = C04115_ajY.getFromString(string4);
                    if (c04115_ajY == null) continue;
                    try {
                        n = Integer.parseInt(string3);
                        if ("MAX".equals(string2)) {
                            d3 = C04602_asi.gM(n);
                            this.g(c04115_ajY).a(d3, Double.POSITIVE_INFINITY, N05846_c.TABLIST);
                        } else {
                            d3 = Double.parseDouble(string2.replace("%", "")) / 100.0;
                            d2 = C04602_asi.gM(n);
                            double d4 = C04602_asi.gM(n + 1) - C04602_asi.gM(n);
                            this.g(c04115_ajY).a(d2 + d4 * (d3 - 5.0E-4), d2 + d4 * (d3 + 5.0E-4), N05846_c.TABLIST);
                        }
                    }
                    catch (NumberFormatException numberFormatException) {
                        // empty catch block
                    }
                }
                if (!(matcher = bWh.matcher(string)).matches()) continue;
                string4 = matcher.group("skill");
                string3 = matcher.group("level");
                string2 = matcher.group("exp");
                c04115_ajY = C04115_ajY.getFromString(string4);
                if (c04115_ajY == null) continue;
                try {
                    n = Integer.parseInt(string3);
                    d3 = Double.parseDouble(string2.replace(",", ""));
                    d2 = C04602_asi.gM(n);
                    this.g(c04115_ajY).a(d3 + d2, d3 + d2 + 1.0, N05846_c.TABLIST);
                }
                catch (NumberFormatException numberFormatException) {}
            }
        });
        if (C05125_db.minecraft == null || C05125_db.minecraft.UQ() == null) {
            return;
        }
        object3 = C05125_db.minecraft.UQ().YN().getContents();
        double d2 = 0.0;
        int n = 0;
        for (int i = 0; i < 9; ++i) {
            c02444_Vh = (C02444_Vh)object3.get(i);
            if (c02444_Vh.isEmpty() || !((Optional)(object2 = c02444_Vh.aaP())).isPresent() || !(object = ((Optional)object2).get()).ej("champion_combat_xp")) continue;
            double d3 = object.getDouble("champion_combat_xp");
            d2 += d3;
            ++n;
        }
        if (n != this.bWo) {
            this.bWo = n;
        } else if (d2 > this.bWn) {
            double d4 = d2 - this.bWn;
            this.bWp = System.currentTimeMillis();
            this.g(C04115_ajY.COMBAT).b(d4, N05846_c.CHAMPION);
        }
        this.bWn = d2;
    }

    public void a(C04041_aiD.N05164_a n05164_a) {
        this.g(C04115_ajY.TAMING).a(n05164_a.tamingExp, N05846_c.API);
        this.g(C04115_ajY.FARMING).a(n05164_a.farmingExp, N05846_c.API);
        this.g(C04115_ajY.MINING).a(n05164_a.miningExp, N05846_c.API);
        this.g(C04115_ajY.COMBAT).a(n05164_a.combatExp, N05846_c.API);
        this.g(C04115_ajY.FORAGING).a(n05164_a.foragingExp, N05846_c.API);
        this.g(C04115_ajY.FISHING).a(n05164_a.fishingExp, N05846_c.API);
        this.g(C04115_ajY.ENCHANTING).a(n05164_a.enchantingExp, N05846_c.API);
        this.g(C04115_ajY.ALCHEMY).a(n05164_a.alchemyExp, N05846_c.API);
        this.g(C04115_ajY.RUNECRAFTING).a(n05164_a.runeCraftingExp, N05846_c.API);
        this.g(C04115_ajY.CARPENTRY).a(n05164_a.carpentryExp, N05846_c.API);
    }

    public N05844_a g(C04115_ajY c04115_ajY2) {
        return C04083_ait.bhr.aFf().aFg().aRD().computeIfAbsent(c04115_ajY2, c04115_ajY -> new N05844_a((C04115_ajY)((Object)c04115_ajY), null));
    }

    private double ab(@NotNull C02444_Vh c02444_Vh) {
        int n;
        double d2;
        block8: {
            d2 = 0.0;
            if (c02444_Vh.isEmpty() || c02444_Vh.aaO() == null) {
                return d2;
            }
            String[] stringArray = C02489_WZ.getTextWithoutFormattingCodes(c02444_Vh.getDisplayName()).split(" ");
            if (stringArray.length < 2) {
                return d2;
            }
            try {
                n = Integer.parseInt(stringArray[1]);
            }
            catch (NumberFormatException numberFormatException) {
                n = C06993_bZ.mF(stringArray[1]);
                if (n != -1) break block8;
                return d2;
            }
        }
        d2 += (double)C04602_asi.gM(n);
        boolean bl = C05125_db.getInstance().fr().is1_14AndUp();
        for (int i = 0; i <= 5; ++i) {
            Matcher matcher;
            String string = c02444_Vh.aaO().en("display").n("Lore", 8).cZ(i);
            if (bl) {
                string = C05125_db.jd.dW(string).ajp().replace("\u00a7r", "");
            }
            if (!string.isEmpty()) continue;
            String string2 = c02444_Vh.aaO().en("display").n("Lore", 8).cZ(i + 2);
            if (bl) {
                string2 = C05125_db.jd.dW(string2).ajr().replace("\u00a7r", "");
            }
            if (!(matcher = bWi.matcher(string2)).matches()) {
                matcher = bWj.matcher(string2);
            }
            if (!matcher.matches()) break;
            d2 += Double.parseDouble(C02489_WZ.getTextWithoutFormattingCodes(matcher.group("initialExp")).split("/")[0].replaceAll(",", ""));
            break;
        }
        return d2;
    }

    public static float gM(int n) {
        if (n < 1) {
            return 0.0f;
        }
        int n2 = bWf.length - 1;
        if (n > n2) {
            n = n2;
        }
        return bWf[n];
    }

    public static int an(double d2) {
        int n = bWf.length - 1;
        for (int i = 1; i <= n; ++i) {
            float f2 = C04602_asi.gM(i);
            if (!(d2 < (double)f2)) continue;
            return i - 1;
        }
        return n;
    }

    public static int ao(double d2) {
        int n = bWf.length;
        for (int i = 1; i <= n; ++i) {
            float f2 = C04602_asi.gM(i);
            float f3 = C04602_asi.gM(i + 1);
            if (!C02524_XH.F(d2, f3 - f2, 1.0)) continue;
            return i - 1;
        }
        return n - 1;
    }

    public Optional<N05845_b> bau() {
        return Optional.ofNullable(this.bWm);
    }

    public static class N05845_b {
        private final C04115_ajY type;
        private double amount;
        private final long timestamp;

        public N05845_b(C04115_ajY c04115_ajY, double d2, long l) {
            this.type = c04115_ajY;
            this.amount = d2;
            this.timestamp = l;
        }

        public C04115_ajY bav() {
            return this.type;
        }

        public double baD() {
            return this.amount;
        }

        public long getTimestamp() {
            return this.timestamp;
        }
    }

    public static enum N05846_c {
        SKILLS_GUI,
        TABLIST,
        CHAT_LEVELUP,
        ACTIONBAR,
        CHAMPION,
        TAMING,
        API;

    }

    @C02744_aBO
    public static class N05844_a {
        private final C04115_ajY type;
        private double minXp;
        private double maxXp;
        private double estimatedXp;
        private boolean dataKnown;
        private transient Deque<Pair<Long, Double>> expGainedPast5Minute = new ArrayDeque<Pair<Long, Double>>();
        private transient double expGainedPastMinuteTotal = 0.0;
        private transient boolean loadedYet = false;

        private N05844_a(C04115_ajY c04115_ajY) {
            this.type = c04115_ajY;
            this.minXp = 0.0;
            this.maxXp = Double.POSITIVE_INFINITY;
            this.estimatedXp = 0.0;
            this.dataKnown = false;
        }

        public C04115_ajY bav() {
            return this.type;
        }

        public int getLevel() {
            return Math.min(this.bav().getMaxLevelCap(), C04602_asi.an(this.bay()));
        }

        public double baw() {
            return this.minXp;
        }

        public double bax() {
            return this.maxXp;
        }

        public double bay() {
            return this.estimatedXp;
        }

        public boolean isKnown() {
            return this.dataKnown;
        }

        public void a(double d2, N05846_c n05846_c) {
            this.a(d2, d2, n05846_c);
        }

        public void a(double d2, double d3, N05846_c n05846_c) {
            double d4 = this.minXp;
            double d5 = this.maxXp;
            if (!this.loadedYet) {
                boolean bl;
                boolean bl2 = bl = C04602_asi.an(d2) == C04602_asi.an(d3);
                if (bl) {
                    this.loadedYet = true;
                }
            }
            this.minXp = Math.max(this.minXp, d2);
            this.minXp = Math.min(this.minXp, d3);
            double d6 = 0.0;
            double d7 = this.estimatedXp;
            this.estimatedXp = Math.max(this.estimatedXp, this.minXp);
            if (this.isKnown() && this.estimatedXp > d7 && n05846_c != N05846_c.API && this.loadedYet) {
                this.maxXp += this.estimatedXp - d7;
                this.maxXp = Math.min(this.maxXp, (double)C04602_asi.gM(C04602_asi.an(this.minXp) + 1) - 0.1);
                d6 = this.estimatedXp - d7;
            }
            this.maxXp = Math.min(this.maxXp, d3);
            this.maxXp = Math.max(this.maxXp, this.minXp);
            if (this.minXp == d4 && this.maxXp == d5) {
                return;
            }
            this.dataKnown = this.dataKnown || C04602_asi.an(d2) == C04602_asi.an(d3);
            this.ap(d6);
            C05125_db.getInstance().getActiveModProfile().passEvent(new C05218_fO(this, d6));
        }

        public void b(double d2, N05846_c n05846_c) {
            if (n05846_c == N05846_c.ACTIONBAR || n05846_c == N05846_c.CHAMPION) {
                C04083_ait.bhg.bWm = new N05845_b(this.type, d2, System.currentTimeMillis());
            }
            if (n05846_c == N05846_c.ACTIONBAR && this.bav() == C04115_ajY.COMBAT && System.currentTimeMillis() - C04083_ait.bhg.bWp < 500L) {
                return;
            }
            double d3 = this.estimatedXp;
            this.estimatedXp += d2;
            this.maxXp += d2;
            int n = this.getLevel();
            if (n < this.bav().getDefaultLevelCap()) {
                this.maxXp = Math.min(this.maxXp, (double)C04602_asi.gM(n + 1));
            }
            this.estimatedXp = C02524_XH.E(this.estimatedXp, this.minXp, this.maxXp);
            double d4 = this.estimatedXp - d3;
            this.ap(d4);
            C05125_db.getInstance().getActiveModProfile().passEvent(new C05218_fO(this, d4));
        }

        public double baz() {
            int n = this.getLevel();
            return this.bay() - (double)C04602_asi.gM(n);
        }

        public double baA() {
            int n = this.getLevel();
            return C04602_asi.gM(n + 1) - C04602_asi.gM(n);
        }

        public double baB() {
            this.baC();
            if (this.expGainedPast5Minute.isEmpty()) {
                return 0.0;
            }
            int n = (int)((System.currentTimeMillis() - this.expGainedPast5Minute.getLast().getA()) / 1000L);
            if (n > 290) {
                n = 300;
            } else if (n > 280) {
                n += n - 280;
            }
            return Math.max(0.0, this.expGainedPastMinuteTotal / (double)n);
        }

        private void baC() {
            if (this.expGainedPast5Minute == null) {
                this.expGainedPast5Minute = new ArrayDeque<Pair<Long, Double>>();
            }
            long l = System.currentTimeMillis();
            boolean bl = true;
            while (!this.expGainedPast5Minute.isEmpty() && bl) {
                long l2 = this.expGainedPast5Minute.getLast().getA();
                if (l - l2 > 300000L) {
                    this.expGainedPastMinuteTotal -= this.expGainedPast5Minute.removeLast().getB().doubleValue();
                    continue;
                }
                bl = false;
            }
        }

        private void ap(double d2) {
            this.baC();
            long l = System.currentTimeMillis();
            this.expGainedPast5Minute.addFirst(Pair.of(l, d2));
            this.expGainedPastMinuteTotal += d2;
        }

        /* synthetic */ N05844_a(C04115_ajY c04115_ajY, C04603_asj c04603_asj) {
            this(c04115_ajY);
        }
    }
}

