/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven;

import com.google.common.base.Predicate;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.Reader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Matcher;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02426_VP;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02446_Vj;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03123_aIW;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04361_aoF;
import net.badlion.a.C04459_apy;
import net.badlion.a.C04600_asg;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04708_aui;
import net.badlion.a.C05097_d;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.C06468_h;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.DwarvenMinesData;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06500_O;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.C06561_i;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.C06562_j;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.util.C06988_bU;
import net.badlion.clientcommon.util.C07015_bv;
import net.badlion.clientcommon.util.C07068_t;
import net.badlion.clientcommon.util.C07072_x;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@C02754_aBY(bpX="3.5")
public class DwarvenMinesScoreboard
extends C06681_bF {
    private static final Logger LOGGER = LogManager.getLogger(DwarvenMinesScoreboard.class);
    private static final C02797_aCO bIr = new C02797_aCO(-1);
    private static final String bRm = "https://assets.badlion.net/mods/mining_commissions.json";
    private static final String bRn = "blc/skyblock/mining_commissions.json";
    private static boolean bRo = false;
    private final transient C06988_bU bRp = new C06988_bU(50);
    private final transient C04708_aui bFN = new C04708_aui(this);
    private transient Map<String, Map<String, Integer>> bRq = new HashMap<String, Map<String, Integer>>();
    private transient int bGH;
    private transient int bGI;
    private transient double bRr = 0.0;
    private transient double bRs = 0.0;
    private transient double bRt = 0.0;
    private transient List<String> bRu = new ArrayList<String>();
    private transient List<String> bRv = new ArrayList<String>();
    private transient String bNe;
    private transient String bRw;
    private transient String bRx;
    private transient long bRy = -1L;
    private transient List<Pair<String, String>> dH = new ArrayList<Pair<String, String>>();
    @C02746_aBQ
    @C02754_aBY(bpX="3.5")
    private final MutableBoolean showDwarvenMinesScoreboard = new MutableBoolean(false);
    @C02746_aBQ
    private DrillDisplayMode drillDisplayMode = DrillDisplayMode.PROGRESS_BAR;
    @C02746_aBQ
    private ProgressDisplayType progressDisplayType = ProgressDisplayType.PROGRESS_AND_TOTAL;
    @C02746_aBQ
    public final MutableBoolean showCommissions = new MutableBoolean(true);
    @C02746_aBQ
    public final MutableBoolean showDrill = new MutableBoolean(true);
    @C02746_aBQ
    public final MutableBoolean showEvent = new MutableBoolean(true);
    @C02746_aBQ
    public final MutableBoolean showForges = new MutableBoolean(true);
    @C02746_aBQ
    public final MutableBoolean showPowders = new MutableBoolean(true);
    private transient double bRz = 0.0;
    private transient double bRA = 0.0;
    private transient double bRB = 0.0;

    public DwarvenMinesScoreboard() {
        super("Dwarven Mines Scoreboard", C01883_LC.cW("Mining Islands Scoreboard"), true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C05097_d(C05521_l.TOP_RIGHT, 0.1f, 0.1f, 0.75f));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.aXU();
        this.registerEvent(C06391_a.TICK_EVENT);
    }

    @Override
    public boolean isEnabled() {
        C04617_asx.N05870_b n05870_b = C04617_asx.getCurrentIsland();
        return this.getActiveModProfile().getSkyblockAddons().isEnabled() && this.showDwarvenMinesScoreboard.isTrue() && (n05870_b == C04617_asx.N05870_b.DWARVEN_MINES || n05870_b == C04617_asx.N05870_b.GLACIAL_MINESHAFT || n05870_b == C04617_asx.N05870_b.CRYSTAL_HOLLOWS);
    }

    @Override
    public void setDisabled() {
        this.showDwarvenMinesScoreboard.setValue(false);
        super.setDisabled();
    }

    @Override
    public C02615_Yt getParentMod() {
        return C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
    }

    @Override
    public void reset() {
        super.reset();
        this.showDwarvenMinesScoreboard.setValue(false);
        this.drillDisplayMode = DrillDisplayMode.PROGRESS_BAR;
        this.progressDisplayType = ProgressDisplayType.PROGRESS_AND_TOTAL;
        this.showCommissions.setValue(true);
        this.showDrill.setValue(true);
        this.showForges.setValue(true);
        this.showEvent.setValue(true);
        this.showPowders.setValue(true);
    }

    public void hB(String string) {
        if (this.bNe != null && (string = C02489_WZ.getTextWithoutFormattingCodes(string).trim().toLowerCase(Locale.ROOT)).startsWith(C02489_WZ.getTextWithoutFormattingCodes(this.bNe.toLowerCase(Locale.ROOT)) + " ended")) {
            this.aXZ();
        }
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05223_fT) {
            if (!this.isEnabled()) {
                return;
            }
            this.aTk();
            if (!bRo) {
                bRo = true;
                C05125_db.jp.l(() -> {
                    C03123_aIW c03123_aIW = C06500_O.i(C05125_db.minecraft.UQ().WM(), C05125_db.minecraft.UQ().getName());
                    if (!c03123_aIW.success) {
                        return;
                    }
                    C04361_aoF.aRU().aRS().fE(c03123_aIW.data.currentLevel == 0);
                });
            }
        } else if (event instanceof C05206_fC) {
            if (!this.isEnabled()) {
                return;
            }
            List<Pair<String, String>> list = this.dH;
            this.bn(this.bGH, this.bGI);
            int n = 3;
            int n2 = 3;
            double d2 = 0.0;
            double d3 = 0.0;
            int n3 = 0;
            C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
            boolean bl = this.graphicModeSettings.jp().booleanValue();
            boolean bl2 = c04083_ait.fancyFont.isTrue();
            int n4 = 0;
            for (Pair<String, String> pair : list) {
                int n5 = 0;
                String string = pair.getA();
                String string2 = pair.getB();
                double d4 = 0.0;
                if (!string.isEmpty()) {
                    this.a(this.bRp.iC(n4++), (float)n2, (float)n, string, bl2, bl, bIr);
                    n5 = (int)((double)n5 + (d4 += this.iJ(string)));
                    if (!string2.isEmpty() && d4 > d2) {
                        d2 = d4;
                    }
                }
                if (!string2.isEmpty()) {
                    float f2 = (float)((double)n2 + d2 + 5.0);
                    n5 = (int)((float)n5 + (f2 - (float)n5));
                    this.a(this.bRp.iC(n4++), f2, (float)n, string2, bl2, bl, bIr);
                    n5 = (int)((double)n5 + this.iJ(string2));
                    double d5 = n5;
                    if (d5 > d3) {
                        d3 = d5;
                    }
                }
                if (n5 > n3) {
                    n3 = n5;
                }
                n += 10;
            }
            this.bFN.c(0.0f, 0.0f, this.bGH, this.bGI, this.graphicModeSettings.jg());
            this.aEa();
        }
    }

    public void aQl() {
        C04083_ait.bhB.iA("Powders").ifPresent(c04447_apm -> {
            c04447_apm.iF("Mithril").ifPresent(string -> {
                try {
                    double d2;
                    this.bRr = d2 = Double.parseDouble(string.replace(",", ""));
                    if (d2 == this.bRz) {
                        return;
                    }
                    if (d2 > this.bRz) {
                        double d3 = d2 - this.bRz;
                        if (d3 < 0.0) {
                            return;
                        }
                        DwarvenMinesData dwarvenMinesData = C04600_asg.aRU().aRS();
                        dwarvenMinesData.fR((int)((double)dwarvenMinesData.aOU() + d3));
                        if (C04600_asg.bat()) {
                            DwarvenMinesData dwarvenMinesData2 = C04600_asg.aRU().fM(true);
                            dwarvenMinesData2.fR((int)((double)dwarvenMinesData2.aOU() + d3));
                        }
                    }
                    this.bRz = d2;
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
            });
            c04447_apm.iF("Gemstone").ifPresent(string -> {
                try {
                    double d2;
                    this.bRs = d2 = Double.parseDouble(string.replace(",", ""));
                    if (d2 == this.bRA) {
                        return;
                    }
                    if (d2 > this.bRA) {
                        double d3 = d2 - this.bRA;
                        if (d3 < 0.0) {
                            return;
                        }
                        DwarvenMinesData dwarvenMinesData = C04600_asg.aRU().aRS();
                        dwarvenMinesData.fQ((int)((double)dwarvenMinesData.aOT() + d3));
                        if (C04600_asg.bat()) {
                            DwarvenMinesData dwarvenMinesData2 = C04600_asg.aRU().fM(true);
                            dwarvenMinesData2.fQ((int)((double)dwarvenMinesData2.aOT() + d3));
                        }
                    }
                    this.bRA = d2;
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
            });
            c04447_apm.iF("Glacite").ifPresent(string -> {
                try {
                    double d2;
                    this.bRt = d2 = Double.parseDouble(string.replace(",", ""));
                    if (d2 == this.bRB) {
                        return;
                    }
                    if (d2 > this.bRB) {
                        double d3 = d2 - this.bRB;
                        if (d3 < 0.0) {
                            return;
                        }
                        DwarvenMinesData dwarvenMinesData = C04600_asg.aRU().aRS();
                        dwarvenMinesData.fP((int)((double)dwarvenMinesData.aOS() + d3));
                        if (C04600_asg.bat()) {
                            DwarvenMinesData dwarvenMinesData2 = C04600_asg.aRU().fM(true);
                            dwarvenMinesData2.fP((int)((double)dwarvenMinesData2.aOS() + d3));
                        }
                    }
                    this.bRB = d2;
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
            });
        });
        C04083_ait.bhB.iA("Commissions").ifPresent(c04447_apm -> {
            this.bRu = new ArrayList<String>(c04447_apm.aSM());
        });
        C04083_ait.bhB.iA("Forges").ifPresent(c04447_apm -> {
            ArrayList<String> arrayList = new ArrayList<String>();
            for (String string : c04447_apm.aSM()) {
                String[] stringArray = string.split("\\) ");
                if (stringArray.length < 2) continue;
                arrayList.add(stringArray[1]);
            }
            this.bRv = arrayList;
        });
    }

    private void aTk() {
        boolean bl = C05125_db.getInstance().fD().isOpen();
        List<Pair<String, String>> list = this.gc(bl);
        int n = 3;
        int n2 = 3;
        double d2 = 0.0;
        double d3 = 0.0;
        int n3 = 0;
        for (Pair<String, String> pair : list) {
            int n4 = 0;
            String string = pair.getA();
            String string2 = pair.getB();
            double d4 = 0.0;
            if (!string.isEmpty()) {
                n4 = (int)((double)n4 + (d4 += this.iJ(string)));
                if (!string2.isEmpty() && d4 > d2) {
                    d2 = d4;
                }
            }
            if (!string2.isEmpty()) {
                float f2 = (float)((double)n2 + d2 + 5.0);
                n4 = (int)((float)n4 + (f2 - (float)n4));
                double d5 = n4 = (int)((double)n4 + this.iJ(string2));
                if (d5 > d3) {
                    d3 = d5;
                }
            }
            if (n4 > n3) {
                n3 = n4;
            }
            n += 10;
        }
        this.bGH = n3 * 2 + 6;
        this.bGI = n * 2 + 10;
        this.dH = list;
    }

    public double iJ(String string) {
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        if (c04083_ait.fancyFont.isTrue()) {
            float f2 = this.getGraphicModeSettings().js().getValue().floatValue() * 11.0f;
            return (int)C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, f2, string);
        }
        return C05125_db.minecraft.UP().cq(string);
    }

    public List<Pair<String, String>> gc(boolean bl) {
        if (this.bNe != null && !C05125_db.minecraft.UU().afx() && this.bRy + 5000L <= System.currentTimeMillis()) {
            this.aXZ();
        }
        ArrayList<Pair<String, String>> arrayList = new ArrayList<Pair<String, String>>();
        List<a> list = this.gd(bl);
        for (int i = 0; i < list.size(); ++i) {
            a a2 = list.get(i);
            this.a(arrayList, a2, bl);
            if (i >= list.size() - 1) continue;
            this.ax(arrayList);
        }
        return arrayList;
    }

    private List<a> gd(boolean bl) {
        ArrayList<a> arrayList = new ArrayList<a>();
        for (a a2 : a.values()) {
            if (a2 == a.DRILL) {
                if (!a2.canDisplay(this) || !bl && this.aXT() == null) continue;
                arrayList.add(a2);
                continue;
            }
            if (!a2.canDisplay(this)) continue;
            arrayList.add(a2);
        }
        return arrayList;
    }

    private void a(List<Pair<String, String>> list, a a2, boolean bl) {
        switch (a2) {
            case COMMISSIONS: {
                this.d(list, bl);
                break;
            }
            case DRILL: {
                this.e(list, bl);
                break;
            }
            case POWDERS: {
                this.f(list, bl);
                break;
            }
            case FORGES: {
                this.g(list, bl);
                break;
            }
            case EVENT: {
                this.h(list, bl);
            }
        }
    }

    private void d(List<Pair<String, String>> list, boolean bl) {
        this.a(list, (Object)((Object)C02489_WZ.LIGHT_PURPLE) + C02489_WZ.BOLD.toString() + "Commissions", "");
        if (bl) {
            this.b(list, "Example Commission", (Object)((Object)C02489_WZ.RED) + "0/99");
            this.b(list, "Example Commission", (Object)((Object)C02489_WZ.RED) + "0/99");
            this.b(list, "Example Commission", (Object)((Object)C02489_WZ.RED) + "0/99");
            return;
        }
        for (String string : this.bRu) {
            String string2;
            String[] stringArray = string.trim().split(": ");
            String string3 = stringArray[1];
            if (string3.contains("DONE")) {
                string3 = (Object)((Object)C02489_WZ.GREEN) + C02489_WZ.BOLD.toString() + C01883_LC.b("Done!", new Object[0]);
            }
            if ((string2 = stringArray[0].trim().replaceAll("\u00a7r", "")).startsWith(" ")) {
                string2 = string2.substring(1);
            }
            this.b(list, string2, string3);
        }
    }

    private void e(List<Pair<String, String>> list, boolean bl) {
        Object object;
        if (bl) {
            this.a(list, (Object)((Object)C02489_WZ.BLUE) + C02489_WZ.BOLD.toString() + "Example Drill", "");
            this.a(list, (Object)((Object)C02489_WZ.GRAY) + "- " + (Object)((Object)C02489_WZ.GREEN) + C01883_LC.b("Fuel Remaining", new Object[0]) + ":", this.ak(1500, 1500, 15));
            this.a(list, (Object)((Object)C02489_WZ.GRAY) + "- " + (Object)((Object)C02489_WZ.GOLD) + C01883_LC.b("Compact {0}", 1) + ": ", (Object)((Object)C02489_WZ.GOLD) + "" + C07015_bv.aJ(9999L) + "/" + C07015_bv.aJ(9999L));
            return;
        }
        Pair<String, C02444_Vh> pair = this.aXT();
        if (pair == null) {
            return;
        }
        String string = pair.getA();
        C02444_Vh c02444_Vh = pair.getB();
        String string2 = string.split(": ")[1];
        if (!string2.contains("/")) {
            return;
        }
        String[] stringArray = string2.split("/");
        if (stringArray.length != 2) {
            return;
        }
        String string3 = stringArray[1];
        int n = Integer.parseInt(stringArray[0].replace(",", ""));
        String string4 = string3.replaceAll(",", "");
        String string5 = string4.substring(string4.length() - 1).toLowerCase(Locale.ROOT);
        boolean bl2 = false;
        if (string4.contains(".")) {
            bl2 = true;
            string4 = string4.replace(".", "");
        }
        switch (string5) {
            case "k": {
                string4 = string4.replace(string5, "00" + (bl2 ? "" : "0"));
                break;
            }
            case "m": {
                string4 = string4.replace(string5, "00000" + (bl2 ? "" : "0"));
            }
        }
        int n2 = Integer.parseInt(string4);
        String string6 = null;
        if (this.drillDisplayMode == DrillDisplayMode.PROGRESS_BAR) {
            string6 = this.ak(n, n2, 20);
        } else if (this.drillDisplayMode == DrillDisplayMode.NUMBERS) {
            string6 = string.split(": ")[1];
        } else {
            object = this.getActiveModProfile().getSkyblockAddons().aDd();
            ((C04459_apy)object).gx(n);
            ((C04459_apy)object).gy(n2);
        }
        if (string6 != null && c02444_Vh.getDisplayName().contains("Drill ")) {
            int n3;
            Integer n4;
            C02425_VO c02425_VO;
            object = c02444_Vh.getDisplayName().replaceAll("\u00a7r", "");
            object = new StringBuffer((String)object).insert(2, "\u00a7l").toString();
            object = C02489_WZ.getLastColors((String)object) + ((String)object).split("Drill ")[1];
            this.a(list, (String)object, "");
            this.a(list, (Object)((Object)C02489_WZ.GRAY) + "- " + (Object)((Object)C02489_WZ.GREEN) + C01883_LC.b("Fuel Remaining", new Object[0]) + ":", string6);
            Optional<C02425_VO> optional = c02444_Vh.aaP();
            if (optional.isPresent() && (c02425_VO = optional.get()).m("compact_blocks", 3) && (n4 = C06468_h.bAd.higher(n3 = c02425_VO.ek("compact_blocks"))) != null) {
                String string7 = n4 == 0 ? "1" : (n4 == 100 ? "2" : (n4 == 500 ? "3" : (n4 == 1500 ? "4" : (n4 == 5000 ? "5" : (n4 == 15000 ? "6" : (n4 == 50000 ? "7" : (n4 == 150000 ? "8" : (n4 == 500000 ? "9" : (n4 == 1000000 ? "10" : "0")))))))));
                this.a(list, (Object)((Object)C02489_WZ.GRAY) + "- " + (Object)((Object)C02489_WZ.GOLD) + C01883_LC.b("Compact {0}", string7) + ": ", (Object)((Object)C02489_WZ.GOLD) + "" + C07015_bv.aJ(n3) + "/" + C07015_bv.aJ(n4.intValue()));
            }
        }
    }

    private String ak(int n, int n2, int n3) {
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        boolean bl = c04083_ait.fancyFont.isTrue();
        StringBuilder stringBuilder = new StringBuilder();
        if (n <= 0) {
            stringBuilder.append((Object)C02489_WZ.RED).append((Object)C02489_WZ.BOLD).append(C01883_LC.b("EMPTY!", new Object[0]));
        } else {
            stringBuilder.append((Object)C02489_WZ.DARK_GRAY).append("[");
            double d2 = (double)n / (double)n2;
            int n4 = (int)(d2 * (double)n3);
            boolean bl2 = false;
            char c2 = bl ? (char)'l' : '|';
            for (int i = 0; i < n3; ++i) {
                if (i == n4 || bl2) {
                    bl2 = true;
                    stringBuilder.append("\u00a7c");
                } else {
                    stringBuilder.append("\u00a7a");
                }
                stringBuilder.append(c2);
            }
            stringBuilder.append("\u00a78]");
        }
        return stringBuilder.toString();
    }

    private void f(List<Pair<String, String>> list, boolean bl) {
        this.a(list, (Object)((Object)C02489_WZ.WHITE) + "\u2756" + (Object)((Object)C02489_WZ.BOLD) + " Powders", "");
        this.a(list, "\u00a77- " + (Object)((Object)C02489_WZ.DARK_GREEN) + C01883_LC.b("Mithril", new Object[0]) + ":", (Object)((Object)C02489_WZ.DARK_GREEN) + (bl ? "99999999" : String.valueOf((int)this.bRr)));
        this.a(list, "\u00a77- " + (Object)((Object)C02489_WZ.LIGHT_PURPLE) + C01883_LC.b("Gemstone", new Object[0]) + ":", (Object)((Object)C02489_WZ.LIGHT_PURPLE) + (bl ? "99999999" : String.valueOf((int)this.bRs)));
        this.a(list, "\u00a77- " + (Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("Glacite", new Object[0]) + ":", (Object)((Object)C02489_WZ.AQUA) + (bl ? "99999999" : String.valueOf((int)this.bRt)));
    }

    private void g(List<Pair<String, String>> list, boolean bl) {
        this.a(list, (Object)((Object)C02489_WZ.RED) + C02489_WZ.BOLD.toString() + "Forges", "");
        if (bl) {
            this.a(list, "\u00a77- \u00a7dExample Forge:", (Object)((Object)C02489_WZ.GREEN) + C02489_WZ.BOLD.toString() + C01883_LC.b("Ready!", new Object[0]));
            this.a(list, "\u00a77- \u00a7dExample Forge:", (Object)((Object)C02489_WZ.GREEN) + C02489_WZ.BOLD.toString() + C01883_LC.b("Ready!", new Object[0]));
            this.a(list, "\u00a77- Usable Forges:", (Object)((Object)C02489_WZ.GREEN) + "2");
            return;
        }
        int n = 0;
        for (String string : this.bRv) {
            if (string.contains("EMPTY")) {
                ++n;
                continue;
            }
            if (!string.contains(": ")) continue;
            String[] stringArray = string.split(": ");
            String string2 = stringArray[1];
            string2 = string2.contains("Ready") ? (Object)((Object)C02489_WZ.GREEN) + C02489_WZ.BOLD.toString() + C01883_LC.b("Ready!", new Object[0]) : string2.replace(" ", "");
            this.a(list, "\u00a77- " + stringArray[0] + ":", string2);
        }
        this.a(list, (Object)((Object)C02489_WZ.GRAY) + "- " + C01883_LC.b("Usable Forges", new Object[0]) + ":", n == 0 ? (Object)((Object)C02489_WZ.RED) + C01883_LC.b("None", new Object[0]) : (Object)((Object)C02489_WZ.GREEN) + String.valueOf(n));
    }

    private void h(List<Pair<String, String>> list, boolean bl) {
        this.a(list, (Object)((Object)C02489_WZ.GOLD) + C01883_LC.b("Active Event", new Object[0]) + ":", bl ? "Example" : this.bNe);
        StringBuilder stringBuilder = new StringBuilder();
        if (bl || this.bRw != null) {
            stringBuilder.append(bl ? "Example Location" : C02489_WZ.getTextWithoutFormattingCodes(this.bRw));
        }
        if (bl || this.bRx != null) {
            String string;
            if (bl || this.bRw != null) {
                stringBuilder.append(", ");
            }
            String string2 = string = bl ? "04:59" : C02489_WZ.getTextWithoutFormattingCodes(this.bRx);
            if (string.startsWith("00:") && (string = (Object)((Object)C02489_WZ.RED) + string).equals("00:00")) {
                this.aXZ();
            }
            stringBuilder.append(string);
        }
        this.a(list, (Object)((Object)C02489_WZ.YELLOW) + stringBuilder.toString(), "");
    }

    private void a(List<Pair<String, String>> list, String string, String string2) {
        list.add(Pair.of(string, string2));
    }

    private void ax(List<Pair<String, String>> list) {
        list.add(Pair.of("", ""));
    }

    private void b(List<Pair<String, String>> list, String string, String string2) {
        Object object;
        if (string2.contains(C01883_LC.b("Done!", new Object[0]))) {
            this.a(list, "\u00a77- \u00a7r" + string + ":", string2);
            return;
        }
        if (this.progressDisplayType == ProgressDisplayType.PERCENTAGE || this.bRq == null || this.bRq.isEmpty()) {
            this.a(list, "\u00a77- \u00a7r" + string + ":", string2);
            return;
        }
        String string3 = null;
        C04617_asx c04617_asx = C04617_asx.getCurrentLocation();
        if (c04617_asx == null) {
            return;
        }
        if (C04361_aoF.aRU().aRS().aOY()) {
            string3 = "TUTORIAL";
        } else if (c04617_asx.isCrystalHollows()) {
            string3 = "CRYSTAL_HOLLOWS";
        } else if (c04617_asx.isGlaciteMineshaftsArea()) {
            string3 = "GLACITE";
        } else if (c04617_asx.isDwarvenMines()) {
            string3 = "DWARVEN_MINES";
        }
        if (string3 == null || !this.bRq.containsKey(string3)) {
            this.a(list, "\u00a77- \u00a7r" + string + ":", string2);
            return;
        }
        string = C02489_WZ.getTextWithoutFormattingCodes(string.trim());
        Map.Entry<String, Integer> entry = null;
        int n = 0;
        for (Map.Entry<String, Integer> entry2 : this.bRq.get(string3).entrySet()) {
            object = entry2.getKey();
            if (n == 1 && object.startsWith("Tutorial 1 Mithril") && string.endsWith("Mithril Miner")) {
                entry = entry2;
                break;
            }
            if (n == 2 && object.startsWith("Tutorial Titanium") && string.endsWith("Titanium Miner")) {
                entry = entry2;
                break;
            }
            if (n == 4 && object.startsWith("Tutorial 2 Mithril") && string.endsWith("Mithril Miner")) {
                entry = entry2;
                break;
            }
            if (object.startsWith("{area}") && C06468_h.hT(string) && (object.endsWith("Mithril") && string.endsWith("Mithril") || object.endsWith("Titanium") && string.endsWith("Titanium"))) {
                entry = entry2;
                break;
            }
            if (object.startsWith("{type}") && C06468_h.hU(string) && (object.endsWith("Gemstone Collector") && string.endsWith("Gemstone Collector") || object.endsWith("Crystal Hunter") && string.endsWith("Crystal Hunter") || object.endsWith("Collector") && string.endsWith("Collector"))) {
                entry = entry2;
                break;
            }
            if (!object.equalsIgnoreCase(string)) continue;
            entry = entry2;
            break;
        }
        if (entry == null) {
            this.a(list, "\u00a77- \u00a7r" + string + ":", string2);
            return;
        }
        double d2 = Double.parseDouble(C02489_WZ.getTextWithoutFormattingCodes(string2).replace("%", "")) / 100.0;
        object = (d2 = C02524_XH.E(d2, 0.0, 1.0)) >= 0.9 ? C02489_WZ.DARK_GREEN : (d2 >= 0.75 ? C02489_WZ.GREEN : (d2 >= 0.5 ? C02489_WZ.GOLD : (d2 > 0.0 ? C02489_WZ.YELLOW : C02489_WZ.RED)));
        this.a(list, "\u00a77- \u00a7r" + string + ":", object + "" + Math.round(d2 * (double)entry.getValue().intValue()) + "/" + entry.getValue());
    }

    private Pair<String, C02444_Vh> aXT() {
        if (this.showDrill.isFalse()) {
            return null;
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return null;
        }
        C02446_Vj c02446_Vj = c02374_UQ.YN();
        C02444_Vh c02444_Vh = c02446_Vj.abn();
        if (!c02444_Vh.isEmpty()) {
            C02425_VO c02425_VO = c02444_Vh.aaO();
            if (c02425_VO == null) {
                return null;
            }
            C02425_VO c02425_VO2 = c02425_VO.en("display");
            if (c02425_VO2 == null) {
                return null;
            }
            C02426_VP c02426_VP = c02425_VO2.n("Lore", 8);
            if (c02426_VP == null) {
                return null;
            }
            for (int i = 0; i < c02426_VP.adB(); ++i) {
                String string;
                if (C05125_db.getInstance().fr().is1_14AndUp()) {
                    C02555_Xm c02555_Xm = C05125_db.jd.dW(c02426_VP.cZ(i));
                    if (c02555_Xm == null) continue;
                    string = C02489_WZ.getTextWithoutFormattingCodes(c02555_Xm.ajr());
                } else {
                    string = C02489_WZ.getTextWithoutFormattingCodes(c02426_VP.cZ(i));
                }
                if (!string.contains("Fuel: ")) continue;
                return Pair.of(string, c02444_Vh);
            }
        }
        return null;
    }

    public void jI(String string) {
        Matcher matcher = C06468_h.bAb.matcher(string);
        Matcher matcher2 = C06468_h.bAc.matcher(string);
        if (matcher.matches()) {
            String string2 = matcher.group("name").toLowerCase(Locale.ROOT);
            this.bNe = string2 = C02489_WZ.getLastColors(string2) + DwarvenMinesScoreboard.jJ(C02489_WZ.getTextWithoutFormattingCodes(string2));
            this.bRx = C02489_WZ.getTextWithoutFormattingCodes(matcher.group("time"));
            this.bRy = System.currentTimeMillis();
        } else if (matcher2.matches()) {
            String string3 = matcher2.group("name").toLowerCase(Locale.ROOT);
            this.bNe = string3 = C02489_WZ.getLastColors(string3) + DwarvenMinesScoreboard.jJ(C02489_WZ.getTextWithoutFormattingCodes(string3));
            String string4 = matcher2.group("location").toLowerCase(Locale.ROOT);
            this.bRw = string4 = C02489_WZ.getLastColors(string4) + DwarvenMinesScoreboard.jJ(C02489_WZ.getTextWithoutFormattingCodes(string4));
            this.bRx = C02489_WZ.getTextWithoutFormattingCodes(matcher2.group("time"));
            this.bRy = System.currentTimeMillis();
        } else if (this.bRy + 5000L <= System.currentTimeMillis()) {
            this.aXZ();
        }
    }

    public void aXU() {
        C07068_t.c(bRm, n08665_a -> {
            if (!n08665_a.isSuccess()) {
                this.aXV();
                return;
            }
            this.bRq = (Map)C05125_db.iQ.fromJson(n08665_a.getContent(), new C06561_i(this).getType());
        });
    }

    private void aXV() {
        InputStream inputStream = C07072_x.getResourceAsStream(bRn);
        if (inputStream != null) {
            try (BufferedReader bufferedReader = C07072_x.j(inputStream);){
                this.bRq = (Map)C05125_db.iQ.fromJson((Reader)bufferedReader, new C06562_j(this).getType());
            }
            catch (Exception exception) {
                LOGGER.error("An error occurred while trying to load the mining commissions data file!", (Throwable)exception);
            }
        } else {
            LOGGER.error("Unable to load the mining commissions data file!");
        }
    }

    public MutableBoolean aXW() {
        return this.showDwarvenMinesScoreboard;
    }

    public DrillDisplayMode aXX() {
        return this.drillDisplayMode;
    }

    public void b(DrillDisplayMode drillDisplayMode) {
        this.drillDisplayMode = drillDisplayMode;
    }

    public ProgressDisplayType aXY() {
        return this.progressDisplayType;
    }

    public void b(ProgressDisplayType progressDisplayType) {
        this.progressDisplayType = progressDisplayType;
    }

    public void ay(List<String> list) {
        this.bRu = list;
    }

    public void aXZ() {
        this.bNe = null;
        this.bRw = null;
        this.bRx = null;
    }

    public static String jJ(String string) {
        char[] cArray = new char[string.length()];
        char c2 = ' ';
        boolean bl = false;
        int n = 0;
        for (char c3 : string.toCharArray()) {
            if (c3 == ' ' || c3 == '_' || c3 == '-') {
                bl = c3 == '-';
                c3 = ' ';
            } else if (Character.isLetter(c3)) {
                if (c2 == ' ') {
                    c3 = Character.toUpperCase(c3);
                } else if (!bl) {
                    c3 = Character.toLowerCase(c3);
                }
            }
            c2 = c3;
            cArray[n] = c3;
            ++n;
        }
        return new String(cArray);
    }

    public static enum a {
        COMMISSIONS(C01883_LC.cW("Commissions"), (Predicate<DwarvenMinesScoreboard>)((Predicate)dwarvenMinesScoreboard -> dwarvenMinesScoreboard.showCommissions.isTrue() && !((DwarvenMinesScoreboard)dwarvenMinesScoreboard).bRu.isEmpty())),
        DRILL(C01883_LC.cW("Drill"), (Predicate<DwarvenMinesScoreboard>)((Predicate)dwarvenMinesScoreboard -> dwarvenMinesScoreboard.showDrill.isTrue() && ((DwarvenMinesScoreboard)dwarvenMinesScoreboard).drillDisplayMode != DrillDisplayMode.MOVEABLE_BAR)),
        POWDERS(C01883_LC.cW("Powders"), (Predicate<DwarvenMinesScoreboard>)((Predicate)dwarvenMinesScoreboard -> dwarvenMinesScoreboard.showPowders.isTrue())),
        FORGES(C01883_LC.cW("Forges"), (Predicate<DwarvenMinesScoreboard>)((Predicate)dwarvenMinesScoreboard -> dwarvenMinesScoreboard.showForges.isTrue())),
        EVENT(C01883_LC.cW("Active Event"), (Predicate<DwarvenMinesScoreboard>)((Predicate)dwarvenMinesScoreboard -> dwarvenMinesScoreboard.showEvent.isTrue() && (((DwarvenMinesScoreboard)dwarvenMinesScoreboard).bNe != null || C05125_db.getInstance().fD().isOpen())));

        private final String name;
        private final Predicate<DwarvenMinesScoreboard> displayPredicate;

        private a(String string2, Predicate<DwarvenMinesScoreboard> predicate) {
            this.name = string2;
            this.displayPredicate = predicate;
        }

        public String getName() {
            return C01883_LC.translate(this.name, new Object[0]);
        }

        public boolean canDisplay(DwarvenMinesScoreboard dwarvenMinesScoreboard) {
            return this.displayPredicate.apply((Object)dwarvenMinesScoreboard);
        }
    }

    @C02746_aBQ
    public static enum ProgressDisplayType {
        PROGRESS_AND_TOTAL(C01883_LC.cW("Number")),
        PERCENTAGE(C01883_LC.cW("Percentage"));

        private final String name;

        private ProgressDisplayType(String string2) {
            this.name = string2;
        }

        public String getName() {
            return C01883_LC.translate(this.name, new Object[0]);
        }
    }

    @C02746_aBQ
    public static enum DrillDisplayMode {
        PROGRESS_BAR(C01883_LC.cW("Progress Bar")),
        NUMBERS(C01883_LC.cW("Numbers")),
        MOVEABLE_BAR(C01883_LC.cW("Moveable Bar"));

        private final String name;

        private DrillDisplayMode(String string2) {
            this.name = string2;
        }

        public String getName() {
            return C01883_LC.translate(this.name, new Object[0]);
        }
    }
}

