/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02426_VP;
import net.badlion.a.C02437_Va;
import net.badlion.a.C02438_Vb;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02501_Wl;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04364_aoI;
import net.badlion.a.C04423_apO;
import net.badlion.a.C04424_apP;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05233_fd;
import net.badlion.a.C05234_fe;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06481_w;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C07004_bk;
import net.badlion.clientcommon.util.C07056_h;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C04421_apM
extends C04084_aiu {
    private static final int bMh = 3000;
    private static final Logger LOGGER = LogManager.getLogger(C04421_apM.class);
    private static final C02489_WZ bMi = C02489_WZ.GREEN;
    private static final C02489_WZ bMj = C02489_WZ.RED;
    private static final C02489_WZ bMk = C02489_WZ.AQUA;
    private static final C02489_WZ bMl = C02489_WZ.GOLD;
    public static final int bMm = 31;
    private final transient ArrayList<N05614_a> bMn = new ArrayList();
    private final transient ArrayList<N05614_a> bMo = new ArrayList();
    private final transient boolean bMp;
    private final transient List<Integer> bMq = new LinkedList<Integer>(Arrays.asList(0, 526, 480, 360, 160, 262, 399, 410, 575));
    private final transient List<MutableInt> XI = new ArrayList<MutableInt>();
    private transient Map<String, String> bMr;
    private final transient int bMs = 0;
    private transient long bMt = 0L;

    public C04421_apM() {
        super("Bazaar Helper", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.MIDDLE_RIGHT, 1.0f, 0.5f, 547.0f, 235.0f, 1920, 1080));
        this.bMp = C05125_db.getInstance().fr().is1_14AndUp();
        for (int i = 0; i < 10; ++i) {
            this.XI.add(new MutableInt(-1));
        }
    }

    private void aVi() {
        this.bMo.add(new N05614_a("Enchanted Lion", "ENCHANTED_LION", 321, 7000.5, 2247160.5, 70, true));
        this.bMo.add(new N05614_a("Superior Lion", "ENCHANTED_LION", 123, 7000.5, 2247160.5, 70, false));
        this.bMo.add(new N05614_a("Small Lion", "ENCHANTED_LION", 321, 7000.5, 2247160.5, 70, true));
        this.bMo.add(new N05614_a("Aspect of the Bad Lion", "ENCHANTED_LION", 123, 7000.5, 2247160.5, 70, false));
        this.bMo.add(new N05614_a("Enchanted Lion", "ENCHANTED_LION", 999, 7000.5, 2247160.5, 70, true));
        this.bMo.add(new N05614_a("Enchanted Lion", "ENCHANTED_LION", 123, 7000.5, 2247160.5, 70, false));
        this.bMo.add(new N05614_a("Aspect of the Bad Lion", "ENCHANTED_LION", 321, 7000.5, 2247160.5, 70, true));
        this.bMo.add(new N05614_a("Enchanted Lion", "ENCHANTED_LION", 123, 7000.5, 2247160.5, 70, false));
        this.bMo.add(new N05614_a("Enchanted Lion", "ENCHANTED_LION", 12336, 7000.5, 2247160.5, 70, true));
        this.bMo.add(new N05614_a("Aspect of the Bad Lion", "ENCHANTED_LION", 321, 7000.5, 2247160.5, 70, true));
        this.bMo.get(1).fR(true);
        this.bMo.get(4).fR(true);
        this.bMo.get(7).fR(true);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void o(boolean bl, boolean bl2) {
        boolean bl3;
        C07004_bk.N08588_b n08588_b = null;
        if (!bl2) {
            long l = System.currentTimeMillis();
            if (l <= this.bMt + 3000L) return;
            this.bMt = l;
        } else {
            this.aDZ();
            n08588_b = bl ? C07004_bk.N08588_b.GUI_INGAME : C07004_bk.N08588_b.CONTAINER;
            C06920_aF.glScaled(2.0, 2.0, 1.0);
        }
        boolean bl4 = bl3 = bl || this.bMn.size() > 0;
        if (bl3) {
            boolean bl5 = false;
            for (int i = this.bMs; i < Math.min(bl ? this.bMo.size() : this.bMn.size(), 10 + this.bMs); ++i) {
                C04423_apO c04423_apO;
                C04424_apP c04424_apP;
                N05614_a n05614_a;
                N05614_a n05614_a2 = n05614_a = bl ? this.bMo.get(i) : this.bMn.get(i);
                if (!bl && (c04424_apP = C04083_ait.bhF.aFJ()) != null && (c04423_apO = c04424_apP.products.get(n05614_a.apiName)) != null && c04423_apO.sellSummary != null && c04423_apO.sellSummary.size() > 0) {
                    if (n05614_a.aVp() && n05614_a.aVm() < c04423_apO.sellSummary.get((int)0).pricePerUnit) {
                        this.b(n05614_a);
                    } else if (!n05614_a.aVp() && c04423_apO.buySummary != null && !c04423_apO.buySummary.isEmpty() && n05614_a.aVm() > c04423_apO.buySummary.get((int)0).pricePerUnit) {
                        this.b(n05614_a);
                    }
                }
                if (!bl2) continue;
                this.a(n08588_b, n05614_a, i, bl);
            }
        }
        if (!bl2) return;
        if (!bl3) {
            this.a(n08588_b);
        }
        this.aEa();
    }

    private void a(C07004_bk.N08588_b n08588_b) {
        C02555_Xm c02555_Xm = C06942_ab.a(C01883_LC.b("No current orders set", new Object[0]), C02489_WZ.RED);
        this.a(c02555_Xm, n08588_b, this.XI.get(0), 0, 1);
    }

    private void a(C07004_bk.N08588_b n08588_b, N05614_a n05614_a, int n, boolean bl) {
        C02555_Xm c02555_Xm = n05614_a.aVk() ? C06942_ab.a("OUTDATED", bMj) : C06942_ab.a("OK", bMi);
        C02555_Xm c02555_Xm2 = C06942_ab.a(C06942_ab.a(n05614_a.aVp() ? "Buy - " : "Sell - ", bMk), c02555_Xm, C06942_ab.a(" (" + n05614_a.aVl() + "x " + n05614_a.getProduct() + ", " + String.format(Locale.ROOT, "%(,.2f", n05614_a.aVm()) + ")", bMk));
        this.a(c02555_Xm2, n08588_b, this.XI.get(n), 0, (int)((double)(3 * n) / 0.25));
    }

    private void a(C02555_Xm c02555_Xm, C07004_bk.N08588_b n08588_b, MutableInt mutableInt, int n, int n2) {
        if (C04054_aiQ.getSkyblockAddons().fancyFont.isTrue()) {
            C05125_db.badlionFontRenderer.a((float)n, (float)n2, c02555_Xm, 9.0f, C07056_h.N08647_a.TEXT, false, C02797_aCO.afV);
            return;
        }
        if (C05125_db.jn.Mm()) {
            C05125_db.jn.a(n08588_b, mutableInt, c02555_Xm, n, n2, -1, false);
        } else {
            C05125_db.minecraft.UP().a(c02555_Xm, n, n2, -1);
        }
    }

    private void b(N05614_a n05614_a) {
        if (!n05614_a.aVk()) {
            n05614_a.fR(true);
            C02555_Xm c02555_Xm = C06942_ab.a(C06942_ab.a("[BazaarHelper] Your " + (n05614_a.bMx ? "buy" : "sell") + " order for ", bMl), C06942_ab.a(n05614_a.aVl() + "x " + n05614_a.getProduct(), bMk), C06942_ab.a(" got ", bMl), C06942_ab.a("OUTDATED", bMj));
            C05125_db.minecraft.UQ().f(c02555_Xm);
        }
    }

    private void a(C02437_Va c02437_Va) {
        C02444_Vh c02444_Vh = c02437_Va.cJ(13);
        if (!c02444_Vh.isEmpty()) {
            Object object;
            Object object2;
            C02426_VP c02426_VP = c02444_Vh.aaO().en("display").n("Lore", 8);
            double d2 = 0.0;
            String string = "";
            if (this.bMp && c02426_VP.adB() > 1 && c02426_VP.cZ(2) != null) {
                object2 = C05125_db.jd.dW(c02426_VP.cZ(2));
                if (object2 != null) {
                    string = C02489_WZ.getTextWithoutFormattingCodes(((C02555_Xm)object2).ajp()).replace("Price per unit: ", "").replace(" coins", "").replace(",", "");
                }
            } else {
                string = C02489_WZ.getTextWithoutFormattingCodes(c02426_VP.cZ(2)).replace("Price per unit: ", "").replace(" coins", "").replace(",", "");
            }
            try {
                if (!string.isEmpty()) {
                    d2 = Double.parseDouble(string);
                }
            }
            catch (NumberFormatException numberFormatException) {
                d2 = -1.0;
            }
            if (!this.bMp && c02426_VP.cZ(4).split("x ").length < 2) {
                LOGGER.warn("The following string tag does not contain the splittable character:");
                LOGGER.warn(c02426_VP.cZ(4));
                return;
            }
            object2 = "";
            if (this.bMp) {
                object = c02426_VP.cZ(4);
                if (object != null && !object.isEmpty()) {
                    object2 = C02489_WZ.getTextWithoutFormattingCodes(C05125_db.jd.dW((String)object).ajp());
                }
            } else {
                object2 = C02489_WZ.getTextWithoutFormattingCodes(c02426_VP.cZ(4));
            }
            if (!((String)object2).isEmpty() && ((String[])(object = ((String)object2).split("x "))).length > 1) {
                object2 = object[1];
            }
            object = null;
            if (this.bMr != null && this.bMr.containsKey(object2)) {
                object = this.bMr.get(object2);
            } else {
                C04364_aoI c04364_aoI = C04083_ait.bhy.hc((String)object2);
                if (c04364_aoI != null) {
                    object = c04364_aoI.getInternalName();
                }
            }
            if (object != null) {
                int n = Integer.parseInt(C02489_WZ.getTextWithoutFormattingCodes(this.bMp ? C05125_db.jd.dW(c02426_VP.cZ(4)).ajp() : c02426_VP.cZ(4)).split(": ")[1].split("x ")[0].replace(",", ""));
                C04083_ait.bhF.a(new N05614_a((String)object2, (String)object, n, d2, (double)n * d2, n, !C02489_WZ.getTextWithoutFormattingCodes(c02437_Va.ZR()).equalsIgnoreCase("Confirm Sell Offer")));
            }
        }
    }

    public void b(C02437_Va c02437_Va) {
        for (int i = 0; i < c02437_Va.ZS(); ++i) {
            C02444_Vh c02444_Vh = c02437_Va.getContents().get(i);
            if (c02444_Vh.isEmpty() || c02444_Vh.kC() == null || c02444_Vh.aaO() == null || this.bMq.contains(c02444_Vh.kC().aaq()) || i == 31) continue;
            C02426_VP c02426_VP = c02444_Vh.aaO().en("display").n("Lore", 8);
            ArrayList<String> arrayList = new ArrayList<String>();
            for (int j = 0; j < c02426_VP.adB(); ++j) {
                arrayList.add(this.bMp ? C05125_db.jd.dW(c02426_VP.cZ(j)).ajp() : C02489_WZ.getTextWithoutFormattingCodes(c02426_VP.cZ(j)));
            }
            String string = C02489_WZ.getTextWithoutFormattingCodes(c02444_Vh.getDisplayName());
            String[] stringArray = string.split(" ");
            if (stringArray.length < 2) {
                this.bMq.add(c02444_Vh.kC().aaq());
                continue;
            }
            string = string.replace(stringArray[0], "").trim();
            String string2 = C02489_WZ.getTextWithoutFormattingCodes(c02444_Vh.getDisplayName().split(" ")[0].toLowerCase(Locale.ROOT));
            String string3 = null;
            if (this.bMr.containsKey(string)) {
                string3 = this.bMr.get(string);
            } else {
                C04364_aoI c04364_aoI = C04083_ait.bhy.hc(string);
                if (c04364_aoI != null) {
                    string3 = c04364_aoI.getInternalName();
                }
            }
            if (string3 != null) {
                int n;
                String string4;
                String[] stringArray2;
                int n2 = -1;
                double d2 = 0.0;
                if (arrayList.size() <= 5) continue;
                if (((String)arrayList.get(4)).toLowerCase(Locale.ROOT).contains("expire")) {
                    if (arrayList.size() <= 6 || (stringArray2 = ((String)arrayList.get(6)).replaceAll(",", "").split(" ")).length <= 3) continue;
                    string4 = stringArray2[3];
                    if (!string4.isEmpty()) {
                        try {
                            d2 = Double.parseDouble(string4);
                        }
                        catch (NumberFormatException numberFormatException) {
                            continue;
                        }
                    }
                } else if (((String)arrayList.get(5)).toLowerCase(Locale.ROOT).contains("expire")) {
                    if (arrayList.size() <= 7 || (stringArray2 = ((String)arrayList.get(7)).replaceAll(",", "").split(" ")).length <= 3) continue;
                    string4 = stringArray2[3];
                    if (!string4.isEmpty()) {
                        try {
                            d2 = Double.parseDouble(string4);
                        }
                        catch (NumberFormatException numberFormatException) {
                            continue;
                        }
                    }
                } else {
                    stringArray2 = ((String)arrayList.get(C02489_WZ.getTextWithoutFormattingCodes((String)arrayList.get(3)).startsWith("Filled:") ? 5 : 4)).replaceAll(",", "").split(" ");
                    if (stringArray2.length <= 3) continue;
                    string4 = stringArray2[3];
                    if (!string4.isEmpty()) {
                        try {
                            d2 = Double.parseDouble(string4);
                        }
                        catch (NumberFormatException numberFormatException) {
                            continue;
                        }
                    }
                }
                int n3 = -1;
                for (n = 0; n < this.bMn.size(); ++n) {
                    N05614_a n05614_a = this.bMn.get(n);
                    if (Double.compare(n05614_a.aVm(), d2) != 0 || (!string2.equalsIgnoreCase("buy") || !n05614_a.aVp()) && (!string2.equalsIgnoreCase("sell") || n05614_a.aVp())) continue;
                    n3 = n;
                    break;
                }
                if (n3 == -1) continue;
                n = 0;
                int n4 = this.bMn.get(n3).aVl();
                if (((String)arrayList.get(3)).startsWith("Filled:")) {
                    if (((String)arrayList.get(3)).split(" ")[2].equals("100%!")) {
                        n2 = 0;
                    } else {
                        int n5 = 0;
                        for (int j = 8; j < arrayList.size() && !((String)arrayList.get(j)).isEmpty(); ++j) {
                            if (((String)arrayList.get(j)).startsWith(" + ") && ((String)arrayList.get(j)).endsWith("others")) {
                                n = 1;
                                break;
                            }
                            n5 += Integer.parseInt(((String)arrayList.get(j)).replaceAll(",", "").split("x ")[0].substring(2));
                        }
                        n2 = n4 - n5;
                    }
                }
                if (n != 0) {
                    this.bMn.remove(n3);
                    continue;
                }
                if (n2 <= 0) continue;
                this.bMn.get(n3).gA(n2);
                this.bMn.get(n3).ah(d2 * (double)n2);
                continue;
            }
            LOGGER.info("Some orders weren't found " + string);
            return;
        }
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(C06391_a.GUI_OPEN_CONTAINER);
        this.registerEvent(C06391_a.GUI_CONTAINER_POST_RENDER);
        if (this.isEnabled()) {
            this.bMr = C04083_ait.bhF.aFM();
        }
        this.aVi();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05233_fd) {
            C02438_Vb c02438_Vb;
            if (C04617_asx.isOnSkyblock() && this.isEnabled() && C05125_db.minecraft.UT().afO() && (c02438_Vb = C05125_db.minecraft.UQ().Zi()) instanceof C02437_Va) {
                C02437_Va c02437_Va = (C02437_Va)c02438_Vb;
                String string = C02489_WZ.getTextWithoutFormattingCodes(c02437_Va.ZR());
                if (string == null) {
                    return;
                }
                if (string.startsWith("Bazaar") || string.contains("Bazaar Orders") || string.contains("Confirm Buy Order") || string.contains("Confirm Sell Order")) {
                    C06481_w.bmu = true;
                }
            }
        } else if (event instanceof C05206_fC || event instanceof C05234_fe) {
            if (C06481_w.bmu) {
                C02508_Ws c02508_Ws = C05125_db.minecraft.UT();
                if (C05125_db.minecraft.UQ().Zi() == null || c02508_Ws == null || c02508_Ws.afK() != C02501_Wl.CONTAINER && c02508_Ws.afK() != C02501_Wl.CHEST && c02508_Ws.afK() != C02501_Wl.EDIT_SIGN) {
                    C06481_w.bmu = false;
                }
            }
            if (C04617_asx.isOnSkyblock() && this.isEnabled()) {
                this.bfD();
                boolean bl = C05125_db.getInstance().fD().isOpen();
                if (bl) {
                    this.o(true, true);
                } else {
                    boolean bl2 = C04617_asx.isOnSkyblock() && C06481_w.bmu;
                    this.o(false, bl2);
                    if (bl2) {
                        C02438_Vb c02438_Vb = C05125_db.minecraft.UQ().Zi();
                        if (c02438_Vb instanceof C02437_Va && ((C02437_Va)c02438_Vb).ZR() != null) {
                            C02437_Va c02437_Va = (C02437_Va)c02438_Vb;
                            String string = C02489_WZ.getTextWithoutFormattingCodes(c02437_Va.ZR());
                            if (string.contains("Bazaar Orders")) {
                                this.b(c02437_Va);
                            } else if (string.equalsIgnoreCase("confirm buy order") || string.equalsIgnoreCase("confirm sell offer")) {
                                this.a(c02437_Va);
                            }
                        } else if (C05125_db.minecraft.UT() != null && !C05125_db.minecraft.UT().afK().equals((Object)C02501_Wl.EDIT_SIGN)) {
                            C06481_w.bmu = false;
                        }
                    }
                }
            }
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.enableBazaarHelper.isTrue() && C04617_asx.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.enableBazaarHelper.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Bazaar Helper", new Object[0]);
    }

    @Override
    public void setEnabled(boolean bl) {
        if (bl) {
            this.bMr = C04083_ait.bhF.aFM();
        }
        super.setEnabled(bl);
    }

    public ArrayList<N05614_a> aVj() {
        return this.bMn;
    }

    public static class N05614_a {
        private final String product;
        private final String apiName;
        private final int bMu;
        private final double pricePerUnit;
        private double bMv;
        private int bMw;
        private final boolean bMx;
        private boolean bMy = false;

        public N05614_a(String string, String string2, int n, double d2, double d3, int n2, boolean bl) {
            this.product = string;
            this.apiName = string2;
            this.bMu = n;
            this.pricePerUnit = d2;
            this.bMv = d3;
            this.bMw = n2;
            this.bMx = bl;
        }

        public boolean aVk() {
            return this.bMy;
        }

        public void fR(boolean bl) {
            this.bMy = bl;
        }

        public String getProduct() {
            return this.product;
        }

        public String getApiName() {
            return this.apiName;
        }

        public int aVl() {
            return this.bMu;
        }

        public double aVm() {
            return this.pricePerUnit;
        }

        public double aVn() {
            return this.bMv;
        }

        public void ah(double d2) {
            this.bMv = d2;
        }

        public int aVo() {
            return this.bMw;
        }

        public void gA(int n) {
            this.bMw = n;
        }

        public boolean aVp() {
            return this.bMx;
        }
    }
}

