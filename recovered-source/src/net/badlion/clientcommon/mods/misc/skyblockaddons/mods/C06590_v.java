/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02437_Va;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05231_fb;
import net.badlion.a.C05233_fd;
import net.badlion.a.C05234_fe;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06431_C;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C07004_bk;
import net.badlion.clientcommon.util.C07056_h;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C06590_v
extends C04084_aiu {
    private static final Logger LOGGER = LogManager.getLogger(C06590_v.class);
    private static final Set<String> bGM = new HashSet<String>();
    private static final Pattern bGN = Pattern.compile("^(?<item>.+?)(?: x(?<count>\\d+))?(?: \\((?<enchant>[\\w ]+)\\))?$");
    private static final Pattern bGO = Pattern.compile("^(?<coins>[\\d,]+) Coins");
    private static final List<String> bGP = new ArrayList<String>();
    private static boolean bGQ;
    private static String bGR;
    private final transient List<MutableInt> XI = new ArrayList<MutableInt>();
    private final transient List<String> bGS = new ArrayList<String>();
    private transient C02437_Va bGT;
    private transient boolean bmA = false;
    private transient boolean bGU = false;
    private transient int axv = 0;
    private transient boolean bGV = false;
    private transient boolean bGW = false;

    public C06590_v() {
        super("Dungeon Profit Calculator", "", false, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.TOP_LEFT, 0.5f, 0.5f, 164.0f, 66.0f, 1920, 1080));
        for (int i = 0; i < 3; ++i) {
            this.XI.add(new MutableInt(-1));
        }
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(C06391_a.TICK_EVENT);
        this.registerEvent(C06391_a.GUI_OPEN_CONTAINER);
        this.registerEvent(C06391_a.GUI_CLOSE_CONTAINER);
        this.registerEvent(C06391_a.GUI_CONTAINER_POST_RENDER);
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return C04617_asx.isOnSkyblock() && c04083_ait.isEnabled() && c04083_ait.enableDungeonProfitCalculator.isTrue();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.enableDungeonProfitCalculator.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Enable Dungeon Profit Calculator", new Object[0]);
    }

    private void aTn() {
        Object object;
        Object object2;
        if (!C04083_ait.bhy.aGj()) {
            return;
        }
        double d2 = 0.0;
        double d3 = 0.0;
        double d4 = 0.0;
        if (this.bGT.ZS() > 31 && !(object2 = this.bGT.cJ(31)).isEmpty() && object2.aaH() && C02489_WZ.getTextWithoutFormattingCodes(object2.getDisplayName()).equals("Open Reward Chest")) {
            Object object3;
            object = object2.dB(false);
            Iterator iterator = object.iterator();
            while (iterator.hasNext()) {
                object3 = (String)iterator.next();
                if (((String)object3).contains("FREE")) {
                    d4 = 0.0;
                    break;
                }
                if (!((String)object3).contains(" Coins")) continue;
                try {
                    d4 = Double.parseDouble(C02489_WZ.getTextWithoutFormattingCodes(((String)object3).split(" Coins")[0].trim()).replace(",", ""));
                }
                catch (NumberFormatException numberFormatException) {
                    LOGGER.warn("Failed to parse dungeon profit calculator price for line '" + (String)object3 + "': " + numberFormatException.getMessage(), (Throwable)numberFormatException);
                }
                break;
            }
            for (int i = 10; i <= 16; ++i) {
                object3 = this.bGT.cJ(i);
                if (!object3.isEmpty()) {
                    Object object4;
                    this.bmA = true;
                    String string = C04083_ait.bhy.K((C02444_Vh)object3);
                    Optional<C02425_VO> optional = object3.aaP();
                    ArrayList<String> arrayList = new ArrayList<String>();
                    if (optional.isPresent()) {
                        int n;
                        object4 = optional.get();
                        if (object4.ej("dungeon_item_level") && (n = object4.ek("dungeon_item_level")) > 0) {
                            string = string + ":" + n;
                        }
                        if (object4.ej("attributes")) {
                            C02425_VO c02425_VO = object4.en("attributes");
                            for (String string2 : c02425_VO.adz()) {
                                int n2 = c02425_VO.ek(string2);
                                arrayList.add(string2.toUpperCase() + "_" + n2);
                            }
                        }
                    }
                    object4 = C04083_ait.bhy.aGl().get(string);
                    if (!arrayList.isEmpty()) {
                        Collections.sort(arrayList);
                        C06431_C.N07862_a n07862_a = C04083_ait.bhy.aGl().get(string + "_" + String.join((CharSequence)"_", arrayList));
                        if (n07862_a != null) {
                            object4 = n07862_a;
                        }
                    }
                    if (object4 == null) continue;
                    d3 += ((C06431_C.N07862_a)object4).lowestBinAverage > 0.0 && !((C06431_C.N07862_a)object4).bazaar ? ((C06431_C.N07862_a)object4).lowestBinAverage : ((C06431_C.N07862_a)object4).lowestBin;
                    d2 += ((C06431_C.N07862_a)object4).average;
                    continue;
                }
                this.bmA = false;
            }
            this.bGU = true;
        }
        if (this.bGU && this.bGT != null) {
            object2 = "Chest Cost: ";
            object = "Chest Value: ";
            String string = "Chest Value: ";
            switch (C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().dungeonProfitCalculatorType) {
                case LOWEST_BIN: {
                    string = C06431_C.format(d3 - d4);
                    object = (String)object + C06431_C.format(d3);
                    break;
                }
                case AVERAGE: {
                    string = C06431_C.format(d2 - d4);
                    object = (String)object + C06431_C.format(d2);
                }
            }
            string = d3 - d4 < 0.0 ? "Loss: " + (Object)((Object)C02489_WZ.RED) + string : "Profit: " + (Object)((Object)C02489_WZ.GREEN) + string;
            object2 = (String)object2 + C06431_C.format(d4);
            this.bGS.clear();
            this.bGS.add((String)object2);
            this.bGS.add((String)object);
            this.bGS.add(string);
        }
    }

    @Override
    public void reset() {
        this.bGT = null;
        this.bmA = false;
        this.bGU = false;
        bGR = null;
        this.bGS.clear();
    }

    @Override
    public void onEvent(Event event) {
        String string;
        if (event instanceof C05223_fT) {
            bGQ = false;
            if (C05125_db.minecraft.UT() != null && C05125_db.minecraft.UT().afO()) {
                this.bGT = (C02437_Va)C05125_db.minecraft.UQ().Zi();
                if (this.bGT.ZR() != null) {
                    string = C02489_WZ.getTextWithoutFormattingCodes(this.bGT.ZR());
                    bGQ = string.equals("Croesus");
                }
                if (++this.axv % 20 == 0 || this.bGV) {
                    if (this.bGW) {
                        this.bGW = false;
                        if (this.bGT.ZR() != null && ((string = C02489_WZ.getTextWithoutFormattingCodes(this.bGT.ZR())).startsWith("The Catacombs -") || string.startsWith("Master Mode The Catacombs - ")) && this.bGT.ZS() == 36) {
                            this.bGW = true;
                        }
                    }
                    if (this.bGW && !this.bmA) {
                        this.aTo();
                    } else if (this.bGT != null && !this.bmA && !this.bGU) {
                        this.aTn();
                    } else {
                        this.bGV = false;
                    }
                }
            } else {
                this.bGS.clear();
                this.bGV = false;
                this.bGW = false;
            }
        }
        if (event instanceof C05231_fb) {
            this.reset();
            this.bGW = false;
        }
        if (event instanceof C05233_fd && C04083_ait.bhy.aGj()) {
            if (C04083_ait.bhy.aFL() == null || C04083_ait.bhy.aFL().isEmpty()) {
                return;
            }
            if (C05125_db.minecraft.UT() != null && C05125_db.minecraft.UT().afO()) {
                this.bGT = (C02437_Va)C05125_db.minecraft.UQ().Zi();
                if (this.bGT.ZR() != null) {
                    string = C02489_WZ.getTextWithoutFormattingCodes(this.bGT.ZR());
                    if (bGM.contains(string)) {
                        this.bGV = true;
                    }
                    if (string.startsWith("The Catacombs") || string.startsWith("Master Mode The Catacombs")) {
                        this.bGW = true;
                        this.bGV = true;
                    }
                    return;
                }
            }
        }
        if (event instanceof C05206_fC || event instanceof C05234_fe && !C05125_db.jn.Mm()) {
            boolean bl = C05125_db.getInstance().fD().isOpen();
            C07004_bk.N08588_b n08588_b = bl ? C07004_bk.N08588_b.GUI_INGAME : C07004_bk.N08588_b.CONTAINER;
            List<String> list = this.bGS;
            if (bl) {
                list = bGP;
            }
            this.aDZ();
            if (bl || list.size() > 0) {
                C06920_aF.glScaled(2.0, 2.0, 1.0);
                for (int i = 0; i < list.size(); ++i) {
                    int n = i * 12;
                    String string2 = list.get(i);
                    MutableInt mutableInt = this.XI.get(i);
                    if (C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().fancyFont.isTrue()) {
                        C05125_db.badlionFontRenderer.a(0.0f, n, string2, 12.0f, C07056_h.N08647_a.TEXT);
                        continue;
                    }
                    if (C05125_db.jn.Mm()) {
                        C05125_db.jn.a(n08588_b, mutableInt, string2, 0, n, -1, false);
                        continue;
                    }
                    C05125_db.minecraft.UP().c(string2, 0.0f, n, -1, false);
                }
            }
            this.aEa();
        }
    }

    private void aTo() {
        Object object;
        if (!C04083_ait.bhy.aGj()) {
            return;
        }
        this.bGV = false;
        String string = "";
        double d2 = 0.0;
        double d3 = 0.0;
        for (int i = 9; i <= 18; ++i) {
            object = this.bGT.cJ(i);
            if (object.isEmpty()) {
                this.bGV = true;
            }
            if (object.isEmpty() || C02489_WZ.getTextWithoutFormattingCodes(object.getDisplayName()).trim().equals("")) continue;
            String string2 = object.getDisplayName();
            List<String> list = object.dB(false);
            boolean bl = false;
            double d4 = 0.0;
            double d5 = 0.0;
            for (String string3 : list) {
                Matcher matcher;
                String string4 = C02489_WZ.getTextWithoutFormattingCodes(string3);
                if (bl) {
                    if (string4.equals("")) {
                        bl = false;
                    } else {
                        double d6 = this.iK(string4);
                        d4 += d6;
                        d5 += d6;
                    }
                }
                if (string4.trim().equals("Contents")) {
                    bl = true;
                }
                if (!string4.trim().endsWith("Coins") || !(matcher = bGO.matcher(string4)).matches()) continue;
                String string5 = matcher.group("coins").replace(",", "");
                try {
                    int n = Integer.parseInt(string5);
                    d4 -= (double)n;
                }
                catch (NumberFormatException numberFormatException) {
                    d4 = 0.0;
                }
            }
            if (!(d4 >= d2)) continue;
            string = string2;
            d2 = d4;
            d3 = d5;
        }
        bGR = string;
        String string6 = C06431_C.format(d3);
        object = C06431_C.format(d2);
        this.bGS.clear();
        this.bGS.add(string);
        this.bGS.add("Chest Value: " + string6);
        this.bGS.add((Object)((Object)C02489_WZ.GREEN) + "Profit: " + (String)object);
    }

    public static void a(float f2, float f3, C02444_Vh c02444_Vh) {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (!(c04083_ait.isEnabled() && C04617_asx.isOnSkyblock() && c02444_Vh != null && c02444_Vh.aaH())) {
            return;
        }
        String string = c02444_Vh.getDisplayName();
        if (bGR != null && bGR.equals(string)) {
            C05265_gI.c(f2, f3, 16.0f, 16.0f, 0.0f, 0.0f, 0.0f, 0.0f, C02489_WZ.RED.getModColor());
        }
        String string2 = C02489_WZ.getTextWithoutFormattingCodes(string);
        if (c04083_ait.highlightUnopenedCroesusChests.isTrue() && bGQ && (string2.startsWith("The Catacombs") || string2.startsWith("Master Mode The Catacombs"))) {
            int n = 0;
            List<String> list = c02444_Vh.dB(false);
            for (String string3 : list) {
                if (C02489_WZ.getTextWithoutFormattingCodes(string3).trim().equals("No Chests Opened")) {
                    n = 0;
                }
                if (C02489_WZ.getTextWithoutFormattingCodes(string3).trim().startsWith("Opened Chest: ")) {
                    n = 1;
                }
                if (!C02489_WZ.getTextWithoutFormattingCodes(string3).trim().equals("No more Chests to open!")) continue;
                n = 2;
            }
            if (n != 0) {
                Object object = C02489_WZ.RED.getModColor();
                if (n == 1) {
                    object = C02489_WZ.YELLOW.getModColor();
                }
                C05265_gI.c(f2, f3, 16.0f, 16.0f, 0.0f, 0.0f, 0.0f, 0.0f, (C02797_aCO)object);
            }
        }
    }

    private double iK(String string) {
        String string2;
        Matcher matcher = bGN.matcher(string);
        if (!matcher.matches()) {
            return 0.0;
        }
        String string3 = matcher.group("item");
        String string4 = matcher.group("count");
        String string5 = matcher.group("enchant");
        int n = 1;
        if (string4 != null) {
            try {
                n = Integer.parseInt(string4);
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }
        String string6 = string3;
        if (string3.equals("Enchanted Book")) {
            string6 = string6 + ";" + string5;
        }
        if ((string2 = C04083_ait.bhy.hb(string6)) == null || string2.startsWith("ESSENCE_")) {
            return 0.0;
        }
        double d2 = 0.0;
        C06431_C.N07862_a n07862_a = C04083_ait.bhy.aGl().get(string2);
        if (n07862_a != null) {
            switch (C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().dungeonProfitCalculatorType) {
                case LOWEST_BIN: {
                    d2 += n07862_a.lowestBinAverage > 0.0 && !n07862_a.bazaar ? n07862_a.lowestBinAverage : n07862_a.lowestBin;
                    break;
                }
                case AVERAGE: {
                    d2 += n07862_a.average;
                }
            }
        }
        return d2 * (double)n;
    }

    static {
        bGP.add("Chest Cost: 10k");
        bGP.add("Chest Value: 10k");
        bGP.add((Object)((Object)C02489_WZ.GREEN) + "Profit/Loss: 10k");
        bGM.add("Wood Chest");
        bGM.add("Gold Chest");
        bGM.add("Diamond Chest");
        bGM.add("Emerald Chest");
        bGM.add("Obsidian Chest");
        bGM.add("Bedrock Chest");
        bGQ = false;
        bGR = null;
    }

    public static enum N08099_a {
        LOWEST_BIN(C01883_LC.cW("Lowest")),
        AVERAGE(C01883_LC.cW("Average"));

        private final String name;

        private N08099_a(String string2) {
            this.name = string2;
        }

        public String getName() {
            return C01883_LC.b(this.name, new Object[0]);
        }
    }
}

