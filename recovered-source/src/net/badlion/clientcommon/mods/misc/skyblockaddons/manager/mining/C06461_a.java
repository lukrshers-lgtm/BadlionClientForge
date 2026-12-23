/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04569_asB;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05165_eO;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.C06462_b;
import net.badlion.clientcommon.util.C07042_cq;
import net.badlion.clientcommon.util.C07045_ct;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C06461_a
extends C04084_aiu {
    private static final Logger LOGGER = LogManager.getLogger(C06461_a.class);
    private final transient MutableInt[] bzH = new MutableInt[]{new MutableInt(-1), new MutableInt(-1), new MutableInt(-1)};
    private transient String[] bzI = new String[]{"", "", ""};
    private transient double bzJ = 0.0;
    private transient long bzK = 0L;
    private transient long bzL = 0L;
    private transient long bzM = 0L;
    private transient boolean bzN = false;
    private transient HashMap<String, Integer> bzO = new HashMap();
    private transient HashMap<String, Double> bzP = new HashMap();
    private static Pattern bzQ = Pattern.compile("^PRISTINE! You found .{0,5} Flawed (?<type>\\w+) Gemstone x(?<count>\\d+).+$");
    private static final String[] bzR = new String[]{"JADE", "AMBER", "TOPAZ", "SAPPHIRE", "AMETHYST", "JASPER", "RUBY", "OPAL", "ONYX", "CITRINE", "PERIDOT"};
    private static final String[] bzS = new String[]{"ROUGH", "FLAWED", "FINE", "FLAWLESS", "PERFECT"};

    public C06461_a() {
        super("GemstoneMiningProfit", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.TOP_RIGHT, 0.05f, 0.07f, 168.0f, 60.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(C06391_a.CHAT_RECEIVED);
        this.registerEvent(C06391_a.TICK_EVENT);
    }

    @Override
    public void onEvent(Event event) {
        C05165_eO c05165_eO;
        String string;
        Matcher matcher;
        if (!this.isEnabled()) {
            return;
        }
        if (event instanceof C05206_fC) {
            C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            boolean bl = C05125_db.getInstance().fD().isOpen();
            String[] stringArray = this.bzI;
            if (bl) {
                stringArray = new String[]{(Object)((Object)c04083_ait.gemstoneMiningProfitKeyColor) + "$/h: " + (Object)((Object)c04083_ait.gemstoneMiningProfitValueColor) + "$12,345,678", (Object)((Object)c04083_ait.gemstoneMiningProfitKeyColor) + "$ profit: " + (Object)((Object)c04083_ait.gemstoneMiningProfitValueColor) + "$120,345,678", (Object)((Object)c04083_ait.gemstoneMiningProfitKeyColor) + "Time Tracked: " + (Object)((Object)c04083_ait.gemstoneMiningProfitValueColor) + "30m 20s"};
            }
            this.aDZ();
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            this.b(0, -10, c04083_ait.fancyFont.isTrue(), new C07042_cq(this.bzH[0], stringArray[0], 1.0f));
            this.b(0, 0, c04083_ait.fancyFont.isTrue(), new C07042_cq(this.bzH[1], stringArray[1], 1.0f));
            this.b(0, 10, c04083_ait.fancyFont.isTrue(), new C07042_cq(this.bzH[2], stringArray[2], 1.0f));
            this.aEa();
        } else if (event instanceof C05223_fT) {
            C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
            if (c02374_UQ != null) {
                this.k(c02374_UQ);
            }
            if (System.currentTimeMillis() - this.bzL > 300000L) {
                this.bzL = 0L;
                this.bzK = 0L;
                this.bzJ = 0.0;
                this.bzN = false;
                this.bzI[0] = "";
                this.bzI[1] = "";
                this.bzI[2] = "";
            }
        } else if (event instanceof C05165_eO && System.currentTimeMillis() - this.bzM > 5000L && (matcher = bzQ.matcher(string = C02489_WZ.getTextWithoutFormattingCodes((c05165_eO = (C05165_eO)event).kE().ajp()))).matches()) {
            int n = Integer.parseInt(matcher.group("count"));
            if (this.aPa()) {
                this.R(240 * n);
            } else {
                this.aOZ();
                String string2 = matcher.group("type").toUpperCase();
                Double d2 = this.bzP.get(string2);
                if (d2 != null) {
                    double d3 = (double)n * d2 / 80.0;
                    this.R(d3);
                }
            }
        }
    }

    private void R(double d2) {
        this.bzL = System.currentTimeMillis();
        if (this.bzJ == 0.0) {
            this.bzK = System.currentTimeMillis();
            this.bzJ += d2;
            return;
        }
        this.bzJ += d2;
        double d3 = Math.floor(this.bzJ / ((double)(System.currentTimeMillis() - this.bzK) / 3600000.0));
        double d4 = this.bzJ;
        String string = C07045_ct.formatTime(System.currentTimeMillis() - this.bzK);
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        this.bzI[0] = String.format((Object)((Object)c04083_ait.gemstoneMiningProfitKeyColor) + "$/h: " + (Object)((Object)c04083_ait.gemstoneMiningProfitValueColor) + "$%,.0f", d3);
        this.bzI[1] = String.format((Object)((Object)c04083_ait.gemstoneMiningProfitKeyColor) + "$ profit: " + (Object)((Object)c04083_ait.gemstoneMiningProfitValueColor) + "$%,.0f", d4);
        this.bzI[2] = (Object)((Object)c04083_ait.gemstoneMiningProfitKeyColor) + "Time Tracked: " + (Object)((Object)c04083_ait.gemstoneMiningProfitValueColor) + string;
    }

    private void k(C02374_UQ c02374_UQ) {
        HashMap<String, Integer> hashMap = new HashMap<String, Integer>();
        for (C02444_Vh object : c02374_UQ.YN().getContents()) {
            String string = C04569_asB.ad(object);
            if (string == null || !string.endsWith("_GEM")) continue;
            for (String string2 : bzR) {
                int n = 1;
                for (String string3 : bzS) {
                    String string4 = string3 + "_" + string2 + "_GEM";
                    if (string.equals(string4)) {
                        Integer n2 = (Integer)hashMap.get(string2);
                        if (n2 == null) {
                            n2 = 0;
                        }
                        hashMap.put(string2, n2 + n * object.getStackSize());
                    }
                    n *= 80;
                }
            }
        }
        if (C05125_db.minecraft.Vj()) {
            for (Map.Entry entry : hashMap.entrySet()) {
                int n = 0;
                if (this.bzO.containsKey(entry.getKey())) {
                    n = this.bzO.get(entry.getKey());
                }
                if ((Integer)entry.getValue() <= n) continue;
                this.bzM = System.currentTimeMillis();
                if (this.aPa()) {
                    this.R(3 * ((Integer)entry.getValue() - n));
                    continue;
                }
                this.aOZ();
                String string = (String)entry.getKey();
                Double d2 = this.bzP.get(string);
                if (d2 == null) continue;
                double d3 = (double)((Integer)entry.getValue() - n) * d2 / 80.0 / 80.0;
                this.R(d3);
            }
        }
        this.bzO = hashMap;
    }

    private void aOZ() {
        if (!this.bzN && !this.aPa()) {
            this.bzN = true;
            this.aPb();
        }
    }

    private boolean aPa() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.gemstoneMiningProfitUseNpcPrice.isTrue();
    }

    private void aPb() {
        C05125_db.jp.l(new C06462_b(this));
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.showGemstoneMiningProfit.isTrue() && C04617_asx.getCurrentLocation() != null && (C04617_asx.getCurrentLocation().isInCrystalHollows() || C04617_asx.getCurrentLocation().isInNether() || C04617_asx.getCurrentLocation().isGlaciteMineshaftsArea());
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.showGemstoneMiningProfit.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Show gemstone mining profit", new Object[0]);
    }

    public void aPc() {
        this.R(0.0);
    }

    static /* synthetic */ Logger access$000() {
        return LOGGER;
    }

    static /* synthetic */ String[] aPd() {
        return bzR;
    }

    static /* synthetic */ HashMap a(C06461_a c06461_a) {
        return c06461_a.bzP;
    }
}

