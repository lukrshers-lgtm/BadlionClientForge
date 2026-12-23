/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import net.badlion.a.C01831_KD;
import net.badlion.a.C01832_KE;
import net.badlion.a.C01833_KF;
import net.badlion.a.C01834_KG;
import net.badlion.a.C01836_KI;
import net.badlion.a.C01837_KJ;
import net.badlion.a.C01838_KK;
import net.badlion.a.C01878_Ky;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02536_XT;
import net.badlion.a.C02540_XX;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04049_aiL;
import net.badlion.a.C04051_aiN;
import net.badlion.a.C04053_aiP;
import net.badlion.a.C04055_aiR;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04238_alp;
import net.badlion.a.C04364_aoI;
import net.badlion.a.C04375_aoT;
import net.badlion.a.C04569_asB;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05097_d;
import net.badlion.a.C05125_db;
import net.badlion.a.C05203_f;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05219_fP;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05521_l;
import net.badlion.a.C05652_nY;
import net.badlion.clientcommon.mods.render.C06697_bV;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C04548_arh
extends C04055_aiR {
    @C02746_aBQ
    @C04051_aiN
    private MutableBoolean showTracker = new MutableBoolean(false);
    @C02746_aBQ
    @C04051_aiN
    private N05765_b priceType = N05765_b.BAZAAR_SELL_OFFER;
    @C02746_aBQ
    @C04051_aiN
    private MutableBoolean showProfit = new MutableBoolean(true);
    @C02746_aBQ
    @C04051_aiN
    private MutableBoolean showProfitPerHour = new MutableBoolean(true);
    @C02746_aBQ
    @C04051_aiN
    private MutableBoolean showBlocksPerSecond = new MutableBoolean(true);
    @C02746_aBQ
    @C04051_aiN
    private MutableBoolean showFortune = new MutableBoolean(true);
    @C02746_aBQ
    @C04051_aiN
    private MutableBoolean showYaw = new MutableBoolean(true);
    @C02746_aBQ
    @C04051_aiN
    private MutableBoolean showTime = new MutableBoolean(true);
    private transient C02444_Vh bSg;
    private final transient C01878_Ky apf = new C01831_KD(new C01834_KG().b(new C01836_KI(new C01834_KG(true).bw(2.0f).b(new C01834_KG().b(new C01837_KJ().r(() -> C01883_LC.b("{0}Farming Tracker!", new Object[]{C02489_WZ.BOLD})).c(C02489_WZ.GOLD)).b(new C01838_KK(new C01832_KE(new C01837_KJ().r(() -> C01883_LC.b(" [RESET]", new Object[0])).c(C02489_WZ.RED)).h(() -> C01883_LC.b("Click to reset the tracker!", new Object[0])).h(this::axJ)).v(C06697_bV::bfH))).b(new C01838_KK(new C01832_KE(new C01834_KG().b(new C01837_KJ().r(() -> C01883_LC.translate("Profit:", new Object[0])).c(C02489_WZ.GRAY)).b(new C01837_KJ(" ")).b(new C01838_KK(new C01837_KJ().r(() -> String.format("$%,.0f", this.bSi)).c(C02489_WZ.YELLOW)).v(() -> this.bSl)).b(new C01838_KK(new C01832_KE(new C01837_KJ("NO PROFIT INFO [HOVER]").c(C02489_WZ.RED)).h(() -> C01883_LC.b("This needs to load the info from chat sack update messages or inventory changes!{0}Enable in Skyblock Menu > Settings > Personal > Chat Feedback > Sack Notifications", "\n"))).v(() -> !this.bSl))).h(this::aYv)).v(() -> this.showProfit.isFalse())).b(new C01838_KK(new C01834_KG().b(new C01837_KJ().r(() -> C01883_LC.translate("$/h:", new Object[0])).c(C02489_WZ.GRAY)).b(new C01837_KJ(" ")).b(new C01838_KK(new C01837_KJ().r(() -> this.bSp).c(C02489_WZ.YELLOW)).v(() -> this.bSl)).b(new C01838_KK(new C01832_KE(new C01837_KJ("NO PROFIT INFO [HOVER]").c(C02489_WZ.RED)).h(() -> C01883_LC.b("This needs to load the info from chat sack update messages or inventory changes!{0}Enable in Skyblock Menu > Settings > Personal > Chat Feedback > Sack Notifications", "\n"))).v(() -> !this.bSl))).v(() -> this.showProfitPerHour.isFalse())).b(new C01838_KK(new C01834_KG().b(new C01837_KJ().r(() -> C01883_LC.translate("Blocks/s:", new Object[0])).c(C02489_WZ.GRAY)).b(new C01837_KJ(" ")).b(new C01837_KJ().r(() -> this.bSq).c(C02489_WZ.YELLOW))).v(() -> this.showBlocksPerSecond.isFalse())).b(new C01838_KK(new C01834_KG(C01834_KG.N02625_a.CENTER).b(new C01837_KJ().r(() -> C01883_LC.translate("Fortune:", new Object[0])).c(C02489_WZ.GRAY)).b(new C01837_KJ(" ")).b(new C01838_KK(new C01834_KG(C01834_KG.N02625_a.CENTER).b(new C01837_KJ().r(() -> String.format("%,d", this.bSn)).c(C02489_WZ.YELLOW)).b(new C01837_KJ("\u2618").c(C02489_WZ.YELLOW)).b(new C01837_KJ(" + ").c(C02489_WZ.GRAY)).b(new C01837_KJ().r(() -> String.format("%,d", this.bSo)).c(C02489_WZ.YELLOW)).b(new C01833_KF().i(() -> this.bSg).j(1.3)).b(new C01837_KJ("\u2618").c(C02489_WZ.YELLOW)).b(new C01837_KJ(" = ").c(C02489_WZ.GRAY)).b(new C01837_KJ().r(() -> String.format("%,d", this.bSn + this.bSo)).c(C02489_WZ.YELLOW)).b(new C01837_KJ("\u2618").c(C02489_WZ.YELLOW))).v(() -> !this.bSm)).b(new C01838_KK(new C01832_KE(new C01837_KJ("NO INFO [HOVER]").c(C02489_WZ.RED)).h(() -> C01883_LC.b("This needs to load the info from the Stats tablist widget!{0}Enable in Skyblock Menu > Settings > Tablist Widgets > Widgets in Garden > Left-click Stats Widget", "\n"))).v(() -> this.bSm))).v(() -> this.showFortune.isFalse())).b(new C01838_KK(new C01834_KG().b(new C01837_KJ().r(() -> C01883_LC.translate("Yaw:", new Object[0])).c(C02489_WZ.GRAY)).b(new C01837_KJ(" ")).b(new C01837_KJ().r(() -> String.format("%.3f", Float.valueOf(C02524_XH.cz(C05125_db.minecraft.UQ().WK())))).c(C02489_WZ.YELLOW))).v(() -> this.showYaw.isFalse())).b(new C01838_KK(new C01834_KG().b(new C01837_KJ().r(() -> C01883_LC.translate("Time Tracked:", new Object[0])).c(C02489_WZ.GRAY)).b(new C01837_KJ(" ")).b(new C01837_KJ().r(this::aYx).c(C02489_WZ.AQUA))).v(() -> this.showTime.isFalse()))).bx(2.0f)).bv(170.0f));
    private transient long bJX;
    private transient long bSh;
    private transient double bSi;
    private final transient Map<String, Integer> bSj = new HashMap<String, Integer>();
    private final transient Map<String, N05764_a> bSk = new HashMap<String, N05764_a>();
    private transient int byb;
    private transient boolean bSl;
    private transient boolean bSm;
    private transient int bSn;
    private transient int bSo;
    private transient String bSp = "$0";
    private transient String bSq = this.aYw();

    private String aYv() {
        StringBuilder stringBuilder = new StringBuilder();
        this.bSk.forEach((string, n05764_a) -> {
            if (!n05764_a.c(this.priceType)) {
                return;
            }
            if (stringBuilder.length() > 0) {
                stringBuilder.append("\n");
            }
            stringBuilder.append((Object)C02489_WZ.GRAY);
            stringBuilder.append("- ");
            stringBuilder.append((Object)C02489_WZ.WHITE);
            stringBuilder.append(((N05764_a)n05764_a).itemName);
            stringBuilder.append((Object)C02489_WZ.GRAY);
            stringBuilder.append(" x");
            stringBuilder.append(String.format("%,d", n05764_a.count));
            stringBuilder.append(": ");
            stringBuilder.append((Object)C02489_WZ.GOLD);
            stringBuilder.append(String.format("$%,.0f", n05764_a.b(this.priceType)));
        });
        if (stringBuilder.length() > 0) {
            stringBuilder.append("\n");
            stringBuilder.append((Object)C02489_WZ.GRAY);
            stringBuilder.append("(");
            stringBuilder.append(this.priceType.getName());
            stringBuilder.append(")");
        }
        return stringBuilder.toString();
    }

    private String aYw() {
        if (this.byb == 0) {
            return (Object)((Object)C02489_WZ.RED) + "N/A";
        }
        double d2 = Math.min(20.0, (double)this.byb / this.a(TimeUnit.SECONDS));
        return String.format("%.2f", d2);
    }

    private String aYx() {
        if (this.bJX == 0L) {
            return (Object)((Object)C02489_WZ.RED) + "N/A";
        }
        return C04569_asB.an(this.b(TimeUnit.MILLISECONDS));
    }

    private double a(TimeUnit timeUnit) {
        if (this.bJX == 0L) {
            return 0.0;
        }
        return (double)(System.currentTimeMillis() - this.bJX) / (double)timeUnit.toMillis(1L);
    }

    private long b(TimeUnit timeUnit) {
        if (this.bJX == 0L) {
            return 0L;
        }
        return timeUnit.convert(System.currentTimeMillis() - this.bJX, TimeUnit.MILLISECONDS);
    }

    public C04548_arh() {
        super("FarmingTracker", C04053_aiP.FARMING);
    }

    @Override
    public C02584_YO<?, ?> B(Runnable runnable) {
        return new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Farming Tracker", new Object[0]), this.showTracker, mutableBoolean -> runnable.run()), this.aDW(), runnable).b(this.showTracker.isTrue(), new C02654_Zf<N05765_b>(C01883_LC.b("Price Type", new Object[0]), this.priceType, N05765_b.values(), n05765_b -> {
            this.priceType = n05765_b;
        }, N05765_b::getName), new C02657_Zi(C01883_LC.b("Show Profit", new Object[0]), this.showProfit), new C02657_Zi(C01883_LC.b("Show Profit Per Hour", new Object[0]), this.showProfitPerHour), new C02657_Zi(C01883_LC.b("Show Blocks Per Second", new Object[0]), this.showBlocksPerSecond), new C02657_Zi(C01883_LC.b("Show Fortune", new Object[0]), this.showFortune), new C02657_Zi(C01883_LC.b("Show Yaw", new Object[0]), this.showYaw), new C02657_Zi(C01883_LC.b("Show Time", new Object[0]), this.showTime));
    }

    @C04045_aiH
    private void a(C05206_fC c05206_fC) {
        this.e(this.apf);
    }

    @C04045_aiH(aDS=true)
    private void e(C05223_fT c05223_fT) {
        if (this.bJX == 0L) {
            return;
        }
        this.aYy();
        if (System.currentTimeMillis() - this.bSh > TimeUnit.MINUTES.toMillis(3L)) {
            this.axJ();
        } else if (!this.isEnabled()) {
            this.axJ();
        }
    }

    private void aYy() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return;
        }
        HashMap<String, Integer> hashMap = new HashMap<String, Integer>();
        for (C02444_Vh object2 : c02374_UQ.YN().getContents()) {
            String string2 = C04569_asB.ad(object2);
            if (string2 == null) continue;
            hashMap.merge(string2, object2.getStackSize(), Integer::sum);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if (Objects.equals(this.bSj.get(entry.getKey()), entry.getValue())) continue;
            int n = this.bSj.computeIfAbsent((String)entry.getKey(), string -> 0);
            this.bSj.put((String)entry.getKey(), (Integer)entry.getValue());
            this.z((String)entry.getKey(), (Integer)entry.getValue() - n);
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, Integer> entry : this.bSj.entrySet()) {
            if (hashMap.containsKey(entry.getKey())) continue;
            this.z(entry.getKey(), -entry.getValue().intValue());
            arrayList.add(entry.getKey());
        }
        Iterator iterator = arrayList.iterator();
        while (iterator.hasNext()) {
            String string3 = (String)iterator.next();
            this.bSj.remove(string3);
        }
    }

    @C04049_aiL(aDU=20)
    private void aNl() {
        this.bSm = false;
        C04083_ait.bhB.iA("Stats").ifPresent(c04447_apm -> {
            c04447_apm.iF("Farming Fortune").ifPresent(string -> {
                try {
                    this.bSn = Integer.parseInt(string.replaceAll("\\D", ""));
                    this.bSm = true;
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
            });
            c04447_apm.entrySet().forEach(entry -> {
                if (!((String)entry.getKey()).endsWith(" Fortune") || ((String)entry.getKey()).equals("Farming Fortune")) {
                    return;
                }
                try {
                    this.bSo = Integer.parseInt(((String)entry.getValue()).replaceAll("\\D", ""));
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
                String string = ((String)entry.getKey()).replace(" Fortune", "");
                C02536_XT c02536_XT = C02536_XT.getTypeByName(string);
                if (c02536_XT != null) {
                    this.bSg = c02536_XT.getCropItem();
                }
            });
        });
        double d2 = this.bSi / Math.max(this.a(TimeUnit.HOURS), Double.MIN_VALUE);
        this.bSp = String.format("$%,.0f", d2);
        this.bSq = this.aYw();
        this.bSl = this.a(TimeUnit.MINUTES) >= 1.0 && this.bSi == 0.0;
    }

    @C04045_aiH
    private void a(C05219_fP c05219_fP) {
        this.z(c05219_fP.lK(), c05219_fP.lG());
    }

    private void z(String string, int n) {
        C04364_aoI c04364_aoI = C04083_ait.bhy.aFL().get(string);
        if (c04364_aoI == null || this.bJX == 0L) {
            return;
        }
        this.bSk.merge(string, new N05764_a(c04364_aoI.BB().getDisplayName(), string, n), N05764_a::a);
        this.bSi = this.bSk.values().stream().mapToDouble(n05764_a -> n05764_a.b(this.priceType)).sum();
    }

    private void axJ() {
        this.bJX = 0L;
        this.bSh = 0L;
        this.bSi = 0.0;
        this.bSk.clear();
        this.bSl = false;
        this.byb = 0;
        this.bSp = "$0";
        this.bSq = this.aYw();
    }

    public void d(C02540_XX c02540_XX) {
        C02536_XT c02536_XT = c02540_XX.alL();
        if (c02536_XT == C02536_XT.CACTUS) {
            this.f(c02540_XX);
        }
    }

    public void f(C02540_XX c02540_XX) {
        long l;
        if (!this.isEnabled()) {
            return;
        }
        C02536_XT c02536_XT = c02540_XX.alL();
        if (c02536_XT == C02536_XT.NONE) {
            return;
        }
        ++this.byb;
        this.bSh = l = System.currentTimeMillis();
        if (this.bJX == 0L) {
            this.aYy();
            this.bJX = l;
        }
    }

    @Override
    protected C05203_f aDY() {
        return new C05097_d(C05521_l.TOP_LEFT, 0.7f, 0.2f, 2.0f);
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Farming Tracker", new Object[0]);
    }

    @Override
    public void disable() {
        this.showTracker.setFalse();
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && this.showTracker.getValue() != false && (C04617_asx.getCurrentLocation() == C04617_asx.THE_GARDEN && !C04617_asx.isGuesting() || C05125_db.getInstance().fD().isOpen());
    }

    private static enum N05765_b {
        BAZAAR_INSTA_SELL(C01883_LC.cW("Bazaar Insta-Sell")),
        BAZAAR_SELL_OFFER(C01883_LC.cW("Bazaar Sell Offer")),
        NPC_SELL(C01883_LC.cW("Npc Sell"));

        private final String name;

        private N05765_b(String string2) {
            this.name = string2;
        }

        public String getName() {
            return C01883_LC.translate(this.name, new Object[0]);
        }
    }

    private static class N05764_a {
        private final String itemName;
        private final String rA;
        public final int count;

        public N05764_a(String string, String string2, int n) {
            this.itemName = string;
            this.rA = string2;
            this.count = n;
        }

        public static N05764_a a(N05764_a n05764_a, N05764_a n05764_a2) {
            return new N05764_a(n05764_a.itemName, n05764_a.rA, n05764_a.count + n05764_a2.count);
        }

        public double b(N05765_b n05765_b) {
            switch (n05765_b) {
                case BAZAAR_INSTA_SELL: 
                case BAZAAR_SELL_OFFER: {
                    C04364_aoI c04364_aoI = C04083_ait.bhy.aFL().get(this.rA);
                    if (c04364_aoI == null) {
                        return 0.0;
                    }
                    return c04364_aoI.c(n05765_b == N05765_b.BAZAAR_INSTA_SELL ? C05652_nY.BAZAAR_SELL : C05652_nY.BAZAAR_BUY) * (double)this.count;
                }
                case NPC_SELL: {
                    C04375_aoT c04375_aoT = C04083_ait.bhy.aGk().get(this.rA);
                    if (c04375_aoT == null) {
                        return 0.0;
                    }
                    return c04375_aoT.aSk() * (float)this.count;
                }
            }
            return 0.0;
        }

        public boolean c(N05765_b n05765_b) {
            return this.b(n05765_b) != 0.0;
        }

        public String toString() {
            return String.valueOf(this.count);
        }
    }
}

