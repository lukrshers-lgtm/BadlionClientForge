/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.badlion.a;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.badlion.a.C01831_KD;
import net.badlion.a.C01832_KE;
import net.badlion.a.C01833_KF;
import net.badlion.a.C01834_KG;
import net.badlion.a.C01836_KI;
import net.badlion.a.C01837_KJ;
import net.badlion.a.C01878_Ky;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02437_Va;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03584_aRf;
import net.badlion.a.C03586_aRh;
import net.badlion.a.C03587_aRi;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04569_asB;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05097_d;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05214_fK;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05233_fd;
import net.badlion.a.C05234_fe;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C07015_bv;

public class C04556_arp
extends C04084_aiu {
    private static final C02797_aCO bSC = new C02797_aCO(1.0f, 0.0f, 0.0f, 1.0f);
    private static final C02797_aCO bSD = new C02797_aCO(Integer.MIN_VALUE);
    private static final C03584_aRf bSE = new C03584_aRf().id(true).ie(false);
    private final transient List<N05774_a> bSF = new ArrayList<N05774_a>();
    private final transient List<N05774_a> bSG = new ArrayList<N05774_a>();
    private final transient C01834_KG bSH;
    private final transient C01837_KJ bSI;
    private final transient C01837_KJ bSJ = new C01837_KJ().c(C02489_WZ.GRAY);
    private final transient C01837_KJ bSK = new C01837_KJ().c(C02489_WZ.GOLD);
    private final transient C01878_Ky bHE;
    private transient N05774_a bSL = null;
    private transient boolean aql;
    private transient boolean bSM = false;

    public C04556_arp() {
        super("Chest Worth", "", true, new C02618_Yw[0]);
        this.bSI = new C01837_KJ("[Price Descending]").c(C02489_WZ.AQUA);
        this.bSH = new C01834_KG(true);
        this.bHE = new C01834_KG(true).b(new C01834_KG().b(new C01837_KJ("Estimated Chest Value ")).b(this.bSJ).b(new C01837_KJ(": ").c(C02489_WZ.GRAY)).b(this.bSK)).b(new C01834_KG().b(new C01837_KJ("Sorted By: ")).b(new C01832_KE(this.bSI).cI("Click to edit!").h(() -> {
            this.bSM = !this.bSM;
            this.aql = true;
            this.bSI.cL(this.bSM ? "[Price Ascending]" : "[Price Descending]");
        }))).b(this.bSH);
        this.setShowInModslist(false);
        this.h(new C05097_d(C05521_l.MIDDLE_LEFT, 0.1f, 0.5f, 2.0f));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(C06391_a.TICK_EVENT);
        this.registerEvent(C06391_a.GUI_CONTAINER_POST_RENDER);
        this.registerEvent(C06391_a.SERVER_SET_SLOT);
        this.registerEvent(C06391_a.GUI_OPEN_CONTAINER);
        this.bSF.clear();
        this.bSF.addAll(this.aZf());
    }

    private List<N05774_a> aZf() {
        C03587_aRi c03587_aRi = new C03587_aRi(null, false, bSE);
        c03587_aRi.ceK = 1000000.0;
        return Lists.newArrayList((Object[])new N05774_a[]{new N05774_a(C05125_db.minecraft.UX().b(C02449_Vm.IRON_SWORD), c03587_aRi, 0), new N05774_a(C05125_db.minecraft.UX().b(C02449_Vm.ENDER_PEARL), c03587_aRi, 0), new N05774_a(C05125_db.minecraft.UX().b(C02449_Vm.ENDER_PEARL), c03587_aRi, 0), new N05774_a(C05125_db.minecraft.UX().b(C02449_Vm.ENDER_PEARL), c03587_aRi, 0), new N05774_a(C05125_db.minecraft.UX().b(C02449_Vm.ENDER_PEARL), c03587_aRi, 0)});
    }

    @Override
    public void onEvent(Event event) {
        boolean bl = C05125_db.getInstance().fD().isOpen();
        if (event instanceof C05206_fC && bl) {
            this.a(this.bHE, false);
        }
        if (event instanceof C05234_fe && !this.bSG.isEmpty()) {
            this.a(this.bHE, true);
            C01832_KE.Lf();
        }
        if (event instanceof C05214_fK || event instanceof C05233_fd) {
            this.aql = true;
        }
        if (event instanceof C05223_fT) {
            this.KO();
        }
        super.onEvent(event);
    }

    private void KO() {
        boolean bl = C05125_db.getInstance().fD().isOpen();
        if (bl) {
            this.aql = true;
            this.bSH.Lh();
            this.bSF.forEach(n05774_a -> this.bSH.b(n05774_a.aZh()));
            this.bSJ.cL("(" + this.bSF.size() + " items)");
            double d2 = this.bSF.stream().mapToDouble(N05774_a::aZi).sum();
            this.bSK.cL(C07015_bv.ax(d2));
            return;
        }
        if (C05125_db.minecraft.UQ() == null || !(C05125_db.minecraft.UQ().Zi() instanceof C02437_Va)) {
            this.bSL = null;
            this.aql = true;
            this.bSG.clear();
            return;
        }
        C02437_Va c02437_Va = (C02437_Va)C05125_db.minecraft.UQ().Zi();
        N05775_b n05775_b = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons().enableChestWorthWhere;
        if (n05775_b == N05775_b.CHESTS && c02437_Va.ZR() != null && !C02489_WZ.getTextWithoutFormattingCodes(c02437_Va.ZR()).equals("Chest") && !C02489_WZ.getTextWithoutFormattingCodes(c02437_Va.ZR()).equals("Large Chest")) {
            this.bSL = null;
            this.aql = true;
            this.bSG.clear();
            return;
        }
        if (n05775_b == N05775_b.WHITELIST && c02437_Va.ZR() != null && !this.jR(C02489_WZ.getTextWithoutFormattingCodes(c02437_Va.ZR()))) {
            this.bSL = null;
            this.aql = true;
            this.bSG.clear();
            return;
        }
        if (!this.aql) {
            return;
        }
        this.aql = false;
        this.bSG.clear();
        block0: for (int i = 0; i < c02437_Va.ZS(); ++i) {
            C03587_aRi c03587_aRi;
            C02444_Vh c02444_Vh = c02437_Va.cJ(i);
            if (c02444_Vh.isEmpty() || (c03587_aRi = C04083_ait.bgY.a(c02444_Vh.aaO(), bSE)) == null) continue;
            for (N05774_a n05774_a2 : this.bSG) {
                if (!n05774_a2.a(c02444_Vh, c03587_aRi)) continue;
                n05774_a2.a(c02444_Vh, i);
                continue block0;
            }
            this.bSG.add(new N05774_a(c02444_Vh, c03587_aRi, i));
        }
        this.bSG.sort(Comparator.comparingDouble(N05774_a::aZi));
        if (!this.bSM) {
            Collections.reverse(this.bSG);
        }
        this.bSH.Lh();
        this.bSG.stream().limit(15L).forEach(n05774_a -> this.bSH.b(n05774_a.aZh()));
        if (this.bSG.size() > 15) {
            this.bSJ.cL("(15/" + this.bSG.size() + " items)");
        } else {
            this.bSJ.cL("(" + this.bSG.size() + " items)");
        }
        double d3 = this.bSG.stream().mapToDouble(N05774_a::aZi).sum();
        this.bSK.cL(C07015_bv.ax(d3));
    }

    private boolean jR(String string) {
        return string.equals("Chest") || string.equals("Large Chest") || string.contains("(Slot #") || string.startsWith("Ender Chest") || string.equals("Manage Auctions") || string.startsWith("Pets") || string.startsWith("Wardrobe") || string.startsWith("Accessory Bag") && !string.equals("Accessory Bag Thaumaturgy") || string.equals("Fishing Bag") || string.equals("Quiver") || string.equals("Sack of Sacks") || string.equals("Potion Bag") || string.equals("Salvage Items") || string.equals("View Stash") || string.equals("Your Equipment and Stats");
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.enableChestWorth.isTrue() && C04617_asx.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.enableChestWorth.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Chest Value", new Object[0]);
    }

    public void a(int n, float f2, float f3, C02444_Vh c02444_Vh) {
        if (this.bSL != null) {
            if (this.bSL.gH(n)) {
                C05265_gI.c(f2, f3, 16.0f, 16.0f, 0.0f, 0.0f, 0.0f, 0.0f, bSC);
            } else {
                C05265_gI.c(f2, f3, 16.0f, 16.0f, 0.0f, 0.0f, 0.0f, 0.0f, bSD);
            }
        }
    }

    public static enum N05775_b {
        CHESTS(C01883_LC.cW("Chests Only")),
        WHITELIST(C01883_LC.cW("Whitelisted Guis Only")),
        EVERYWHERE(C01883_LC.cW("Everywhere"));

        private final String where;

        private N05775_b(String string2) {
            this.where = string2;
        }

        public String getText() {
            return C01883_LC.translate(this.where, new Object[0]);
        }
    }

    private class N05774_a {
        private final Set<Integer> bSN = new HashSet<Integer>();
        private final C01833_KF bSO = new C01833_KF();
        private final C01837_KJ bSP = new C01837_KJ();
        private final C01831_KD bSQ = new C01831_KD(new C01836_KI(new C01834_KG(C01834_KG.N02625_a.CENTER).b(new C01837_KJ(" - ").c(C02489_WZ.GRAY)).b(this.bSO).b(this.bSP))).z(new C02797_aCO(0));
        private final C01832_KE bSR = new C01832_KE(this.bSQ).j(() -> {
            this.bSQ.z(new C02797_aCO(-2130706433));
            C04556_arp.this.bSL = this;
        }).k(() -> {
            if (C04556_arp.this.bSL == this) {
                C04556_arp.this.bSL = null;
            }
            this.bSQ.z(new C02797_aCO(0));
        });
        private final C02444_Vh item;
        private final C03587_aRi bSS;
        private int count;

        public N05774_a(C02444_Vh c02444_Vh, C03587_aRi c03587_aRi, int n) {
            this.count = c02444_Vh.getStackSize();
            this.item = c02444_Vh;
            this.bSS = c03587_aRi;
            this.bSO.d(c02444_Vh);
            this.bSP.cL(this.getText());
            this.bSR.cI(this.aZg());
            this.bSN.add(n);
        }

        private String getText() {
            return " " + this.item.getDisplayName() + (Object)((Object)C02489_WZ.GRAY) + " x" + this.count + ": " + (Object)((Object)C02489_WZ.GOLD) + C07015_bv.ax(this.aZi());
        }

        private String aZg() {
            StringBuilder stringBuilder = new StringBuilder();
            ArrayList<C03586_aRh> arrayList = new ArrayList<C03586_aRh>(this.bSS.cZf.keySet());
            EnumMap<C03586_aRh, Double> enumMap = new EnumMap<C03586_aRh, Double>(C03586_aRh.class);
            for (C03586_aRh c03586_aRh3 : arrayList) {
                double d2 = 0.0;
                for (C03587_aRi.N04641_a n04641_a3 : this.bSS.cZf.get((Object)c03586_aRh3)) {
                    d2 += n04641_a3.cZi;
                }
                enumMap.put(c03586_aRh3, d2);
            }
            arrayList.sort((c03586_aRh, c03586_aRh2) -> {
                double d2 = (Double)enumMap.get(c03586_aRh);
                double d3 = (Double)enumMap.get(c03586_aRh2);
                return Double.compare(d3, d2);
            });
            for (C03586_aRh c03586_aRh3 : arrayList) {
                stringBuilder.append("\n");
                stringBuilder.append((Object)C02489_WZ.LIGHT_PURPLE);
                stringBuilder.append(C04569_asB.kg(c03586_aRh3.name()));
                stringBuilder.append((Object)C02489_WZ.GRAY);
                stringBuilder.append(": $");
                stringBuilder.append((Object)C02489_WZ.GOLD);
                stringBuilder.append(String.format(Locale.ROOT, "%,.0f", enumMap.get((Object)c03586_aRh3)));
                List<C03587_aRi.N04641_a> list = this.bSS.cZf.get((Object)c03586_aRh3);
                list.sort((n04641_a, n04641_a2) -> Double.compare(n04641_a2.cZi, n04641_a.cZi));
                double d3 = 0.0;
                int n = 0;
                for (C03587_aRi.N04641_a n04641_a4 : list) {
                    if (n++ >= 3) {
                        d3 += n04641_a4.cZi;
                        continue;
                    }
                    stringBuilder.append("\n");
                    stringBuilder.append((Object)C02489_WZ.GRAY);
                    stringBuilder.append(" - ");
                    stringBuilder.append((Object)C02489_WZ.WHITE);
                    stringBuilder.append(C04569_asB.kg(n04641_a4.cZh));
                    stringBuilder.append((Object)C02489_WZ.GRAY);
                    if (n04641_a4.count != 1) {
                        stringBuilder.append(" x");
                        stringBuilder.append(n04641_a4.count);
                    }
                    stringBuilder.append(": $");
                    stringBuilder.append((Object)C02489_WZ.GOLD);
                    stringBuilder.append(String.format(Locale.ROOT, "%,.0f", n04641_a4.cZi));
                }
                if (!(d3 >= 1.0)) continue;
                stringBuilder.append("\n");
                stringBuilder.append((Object)C02489_WZ.GRAY);
                stringBuilder.append(" - ");
                stringBuilder.append("... (other): $");
                stringBuilder.append((Object)C02489_WZ.GOLD);
                stringBuilder.append(String.format(Locale.ROOT, "%,.0f", d3));
            }
            return stringBuilder.toString().trim();
        }

        public boolean a(C02444_Vh c02444_Vh, C03587_aRi c03587_aRi) {
            return this.item.l(c02444_Vh) && this.bSS.equals(c03587_aRi);
        }

        public void a(C02444_Vh c02444_Vh, int n) {
            this.bSN.add(n);
            this.count += c02444_Vh.getStackSize();
            this.bSP.cL(this.getText());
            this.bSR.cI(this.aZg());
        }

        public C01878_Ky aZh() {
            return this.bSR;
        }

        public boolean gH(int n) {
            return this.bSN.contains(n);
        }

        public double aZi() {
            return (double)this.count * this.bSS.ceK;
        }
    }
}

