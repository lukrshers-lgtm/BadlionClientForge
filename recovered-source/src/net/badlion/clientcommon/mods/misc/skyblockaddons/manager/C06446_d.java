/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.codec.binary.Base64
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02382_UY;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02426_VP;
import net.badlion.a.C02437_Va;
import net.badlion.a.C02442_Vf;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C02450_Vn;
import net.badlion.a.C02457_Vu;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02480_WQ;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02494_We;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C03119_aIS;
import net.badlion.a.C03207_aKA;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04110_ajT;
import net.badlion.a.C04111_ajU;
import net.badlion.a.C04252_amC;
import net.badlion.a.C04267_amR;
import net.badlion.a.C04364_aoI;
import net.badlion.a.C04468_aqG;
import net.badlion.a.C04491_aqd;
import net.badlion.a.C04610_asq;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06930_aP;
import net.badlion.clientcommon.util.C07027_cb;
import org.apache.commons.codec.binary.Base64;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class C06446_d {
    private static final Logger LOGGER = LogManager.getLogger(C06446_d.class);
    private static final C02474_WK aME = C05125_db.jd.dY("textures/gui/container/generic_54.png");
    private static final Pattern bjF = Pattern.compile("([A-Z]+)_BACKPACK");
    private static final Pattern bjG = Pattern.compile("(\u00a7r)*\u00a7[0-9a-f]Ender Chest Page (?<pageNum>[0-9]+)(\u00a7r)?");
    private static final C02444_Vh bjH = C05125_db.minecraft.UX().a(C05125_db.getInstance().fr().is1_14AndUp() ? C02382_UY.BLACK_STAINED_GLASS_PANE : C02382_UY.STAINED_GLASS_PANE, 1, 15);
    private static final C02444_Vh bjI = C05125_db.minecraft.UX().a(C05125_db.getInstance().fr().is1_14AndUp() ? C02382_UY.GREEN_STAINED_GLASS_PANE : C02382_UY.STAINED_GLASS_PANE, 1, 5);
    private static final int bjJ = 45;
    private C04110_ajT bjK = null;
    private C04110_ajT bjL = null;

    public boolean b(C02444_Vh c02444_Vh, int n, int n2) {
        C04083_ait c04083_ait;
        C02442_Vf c02442_Vf = c02444_Vh.kC();
        if (c02442_Vf != null && (c02442_Vf.aae() || c02442_Vf.aat() || c02442_Vf.aau() || c02444_Vh.aaH() && bjG.matcher(c02444_Vh.getDisplayName()).matches()) && C04617_asx.isOnSkyblock() && (c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons()).isEnabled()) {
            Object object;
            C02444_Vh[] c02444_VhArray;
            if (c04083_ait.showBackpackPreview.isTrue()) {
                if (c04083_ait.showBackpackPreviewShift.isTrue() && !C06930_aP.bBG()) {
                    return false;
                }
                c02444_VhArray = C05125_db.minecraft.UQ().Zi();
                if (c02444_VhArray instanceof C02437_Va && (object = ((C02437_Va)c02444_VhArray).ZR()) != null && (((String)object).equals("Auction") || ((String)object).equals("Your Bids"))) {
                    return false;
                }
                object = this.c(c02444_Vh, n + 5, n2 - 10);
                if (object != null) {
                    if (C06446_d.A(c02444_Vh)) {
                        return false;
                    }
                    this.bjK = object;
                    return true;
                }
            }
            if (c04083_ait.showPersonalCompactorPreview.isTrue()) {
                if (C06446_d.A(c02444_Vh)) {
                    return false;
                }
                c02444_VhArray = this.y(c02444_Vh);
                if (c02444_VhArray != null) {
                    object = C02480_WQ.ey(c02444_Vh.getDisplayName());
                    if (C04083_ait.bhk.G(c02444_Vh) != null) {
                        int n3 = ((String)object).indexOf(32);
                        if (((String)object).length() > n3 + 1) {
                            object = ((String)object).substring(n3 + 1);
                        }
                    }
                    this.bjK = new C04110_ajT(c02444_VhArray, (String)object, n + 5, n2 - 10, C04111_ajU.WHITE);
                    return true;
                }
            }
        }
        return false;
    }

    private C04110_ajT c(@NotNull C02444_Vh c02444_Vh, int n, int n2) {
        if (!c02444_Vh.isEmpty() && c02444_Vh.aaN()) {
            Matcher matcher;
            Optional<C02425_VO> optional = c02444_Vh.aaP();
            if (optional.isPresent()) {
                if (C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().cakeBagPreview.isTrue() && optional.get().ej("new_year_cake_bag_data") && C04252_amC.getCurrentInventoryType() != C04252_amC.BAKER) {
                    C02444_Vh[] c02444_VhArray = this.a(54, optional.get().getByteArray("new_year_cake_bag_data"));
                    if (c02444_VhArray == null) {
                        return null;
                    }
                    return new C04110_ajT(c02444_VhArray, C02489_WZ.getTextWithoutFormattingCodes(c02444_Vh.getDisplayName()), n, n2, C04111_ajU.WHITE);
                }
                C04111_ajU c04111_ajU = C04111_ajU.WHITE;
                if (optional.get().ej("backpack_color")) {
                    try {
                        c04111_ajU = C04111_ajU.valueOf(optional.get().getString("backpack_color"));
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        // empty catch block
                    }
                }
                C04267_amR c04267_amR = C04267_amR.CANDY_BAG;
                int n3 = -1;
                int n4 = -1;
                String string = C04610_asq.ad(c02444_Vh);
                if (string == null || !string.equals("TRICK_OR_TREAT_BAG")) {
                    List<String> list = c02444_Vh.dB(false);
                    if (list.isEmpty()) {
                        return null;
                    }
                    if (!list.get(0).contains("Backpack") && !list.get(0).contains("Ender Chest Page")) {
                        return null;
                    }
                    String[] stringArray = C02489_WZ.getTextWithoutFormattingCodes(list.get(0)).split(" ");
                    try {
                        C02374_UQ c02374_UQ;
                        n3 = Integer.parseInt(stringArray[stringArray.length - 1]);
                        if (list.get(0).contains("Backpack")) {
                            n3 += 7;
                        }
                        if ((c02374_UQ = C05125_db.minecraft.UQ()) == null) {
                            return null;
                        }
                        List<C04468_aqG> list2 = C04083_ait.bhr.aFf().storageGuiInventories.get(c02374_UQ.WM() + " - " + C04491_aqd.bNk.blK);
                        if (list2.size() < n3) {
                            return null;
                        }
                        C04468_aqG c04468_aqG = list2.get(n3 + 1);
                        if (c04468_aqG == null || !c04468_aqG.aWR()) {
                            return null;
                        }
                        C02444_Vh[] c02444_VhArray = c04468_aqG.aWI().toArray(new C02444_Vh[0]);
                        return new C04110_ajT(c02444_VhArray, C02489_WZ.getTextWithoutFormattingCodes(c02444_Vh.getDisplayName()), n, n2, c04111_ajU);
                    }
                    catch (Exception exception) {
                        return null;
                    }
                }
                n4 = 27;
                try {
                    Map<C04267_amR, C03119_aIS.N04122_t> map = C04083_ait.bhc.a(c04267_amR);
                    if (map == null) {
                        return null;
                    }
                    C03119_aIS.N04122_t n04122_t = map.get((Object)c04267_amR);
                    if (n04122_t == null) {
                        return null;
                    }
                    C03119_aIS.N04114_l n04114_l = n3 > 0 ? n04122_t.inventories.get(n3 - 1) : n04122_t.inventories.get(0);
                    C02444_Vh[] c02444_VhArray = this.a(n4, Base64.decodeBase64((String)n04114_l.data));
                    if (c02444_VhArray == null) {
                        return null;
                    }
                    return new C04110_ajT(c02444_VhArray, C02489_WZ.getTextWithoutFormattingCodes(c02444_Vh.getDisplayName()), n, n2, c04111_ajU);
                }
                catch (Exception exception) {
                    LOGGER.warn("Failed to parse bag: " + exception.getMessage(), (Throwable)exception);
                }
            } else if (c02444_Vh.aaH() && (matcher = bjG.matcher(c02444_Vh.getDisplayName())).matches()) {
                try {
                    int n5 = Integer.parseInt(matcher.group("pageNum"));
                    C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
                    if (c02374_UQ == null) {
                        return null;
                    }
                    List<C04468_aqG> list = C04083_ait.bhr.aFf().storageGuiInventories.get(c02374_UQ.WM() + " - " + C04491_aqd.bNk.blK);
                    if (list.size() < n5) {
                        return null;
                    }
                    C04468_aqG c04468_aqG = list.get(n5 - 1);
                    if (c04468_aqG == null || !c04468_aqG.aWR()) {
                        return null;
                    }
                    C02444_Vh[] c02444_VhArray = c04468_aqG.aWI().toArray(new C02444_Vh[0]);
                    return new C04110_ajT(c02444_VhArray, C02489_WZ.getTextWithoutFormattingCodes(c02444_Vh.getDisplayName()), n, n2, C04111_ajU.WHITE);
                }
                catch (Exception exception) {
                    LOGGER.warn("Failed to parse bag: " + exception.getMessage(), (Throwable)exception);
                }
            }
        }
        return null;
    }

    private C02444_Vh[] a(int n, byte[] byArray) {
        try {
            C02425_VO c02425_VO = C05125_db.minecraft.Vq().f(new ByteArrayInputStream(byArray));
            C02426_VP c02426_VP = c02425_VO.n("i", 10);
            C02444_Vh[] c02444_VhArray = C02450_Vn.cT(n);
            for (int i = 0; i < n; ++i) {
                Object object;
                C02425_VO c02425_VO2 = c02426_VP.cY(i);
                short s = c02425_VO2.getShort("id");
                if (s == 142 && c02425_VO2.ej("tag") && (c02425_VO = c02425_VO2.en("tag")).ej("ExtraAttributes") && ((String)(object = c02425_VO.en("ExtraAttributes").getString("id"))).equals("ENCHANTED_POTATO")) {
                    c02425_VO2.setShort("id", (short)392);
                }
                C03207_aKA.x(c02425_VO2);
                object = C05125_db.minecraft.UX().a(c02425_VO2);
                if (C05125_db.getInstance().fr().is1_14AndUp() && "player_head".equals(object.aaG())) {
                    C03207_aKA.ay((C02444_Vh)object);
                }
                if (object.isEmpty()) continue;
                c02444_VhArray[i] = object;
            }
            return c02444_VhArray;
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return null;
        }
    }

    private C02444_Vh[] y(C02444_Vh c02444_Vh) {
        Optional<C02425_VO> optional;
        if (c02444_Vh != null && c02444_Vh.aaN() && (optional = c02444_Vh.aaP()).isPresent()) {
            N07894_a n07894_a;
            C02425_VO c02425_VO = optional.get();
            String string = c02425_VO.getString("id");
            if (string == null || !string.startsWith("PERSONAL_COMPACTOR") && !string.startsWith("PERSONAL_DELETOR")) {
                return null;
            }
            boolean bl = false;
            C02442_Vf c02442_Vf = c02444_Vh.kC();
            if (c02442_Vf != null && c02442_Vf.aau()) {
                bl = true;
            }
            if ((n07894_a = N07894_a.getCompactorFromID(string)) == null) {
                return null;
            }
            int n = (n07894_a.size / 9 + 1) * 9;
            C02444_Vh[] c02444_VhArray = C02450_Vn.cT(n);
            int n2 = n07894_a.shift;
            for (int i = 0; i < c02444_VhArray.length; ++i) {
                String string2;
                if (i > 0 && i % 7 == 0) {
                    n2 += 3;
                }
                if (!n07894_a.slotNumbers.contains(i)) {
                    c02444_VhArray[i] = bjH;
                }
                if (!c02425_VO.ej("personal_compact_" + i) && !c02425_VO.ej("personal_deletor_" + i)) {
                    if (i + n2 >= c02444_VhArray.length || !c02444_VhArray[i + n2].isEmpty()) continue;
                    c02444_VhArray[i + n2] = bjI;
                    continue;
                }
                String string3 = string2 = bl ? c02425_VO.getString("personal_deletor_" + i) : c02425_VO.getString("personal_compact_" + i);
                if (bl) {
                    string2 = string2.replace(":", "-");
                }
                C04364_aoI c04364_aoI = C04083_ait.bhy.aFL().get(string2);
                boolean bl2 = string2.contains("ENCHANTED");
                string2 = string2.replaceFirst("ENCHANTED_", "").replaceFirst("RAW_", "").toLowerCase(Locale.ROOT);
                C02444_Vh c02444_Vh2 = C02450_Vn.aLm;
                if (string2.contains("log")) {
                    if (C05125_db.getInstance().fr().is1_14AndUp()) {
                        switch (string2) {
                            case "oak_log": {
                                c02444_Vh2 = C05125_db.minecraft.UX().b(C02382_UY.OAK_LOG);
                                break;
                            }
                            case "birch_log": {
                                c02444_Vh2 = C05125_db.minecraft.UX().b(C02382_UY.BIRCH_LOG);
                                break;
                            }
                            case "spruce_log": {
                                c02444_Vh2 = C05125_db.minecraft.UX().b(C02382_UY.SPRUCE_LOG);
                                break;
                            }
                            case "jungle_log": {
                                c02444_Vh2 = C05125_db.minecraft.UX().b(C02382_UY.JUNGLE_LOG);
                                break;
                            }
                            case "acacia_log": {
                                c02444_Vh2 = C05125_db.minecraft.UX().b(C02382_UY.ACACIA_LOG);
                                break;
                            }
                            case "dark_oak_log": {
                                c02444_Vh2 = C05125_db.minecraft.UX().b(C02382_UY.DARK_OAK_LOG);
                            }
                        }
                    } else {
                        switch (string2) {
                            case "oak_log": {
                                c02444_Vh2 = C05125_db.minecraft.UX().b(C02382_UY.LOG);
                                break;
                            }
                            case "birch_log": {
                                c02444_Vh2 = C05125_db.minecraft.UX().a(C02382_UY.LOG, 1, 2);
                                break;
                            }
                            case "spruce_log": {
                                c02444_Vh2 = C05125_db.minecraft.UX().a(C02382_UY.LOG, 1, 1);
                                break;
                            }
                            case "jungle_log": {
                                c02444_Vh2 = C05125_db.minecraft.UX().a(C02382_UY.LOG, 1, 3);
                                break;
                            }
                            case "acacia_log": {
                                c02444_Vh2 = C05125_db.minecraft.UX().b(C02382_UY.LOG2);
                                break;
                            }
                            case "dark_oak_log": {
                                c02444_Vh2 = C05125_db.minecraft.UX().a(C02382_UY.LOG2, 1, 1);
                            }
                        }
                    }
                }
                if (c02444_Vh2.isEmpty()) {
                    switch (string2) {
                        case "pork": {
                            c02444_Vh2 = C05125_db.minecraft.UX().b(C02449_Vm.PORKCHOP);
                            break;
                        }
                        case "seeds": {
                            c02444_Vh2 = C05125_db.minecraft.UX().b(C02449_Vm.WHEAT_SEEDS);
                            break;
                        }
                        case "dandelion": {
                            if (C05125_db.getInstance().fr().ordinal() > C02749_aBT.v1_12.ordinal()) break;
                            c02444_Vh2 = C05125_db.minecraft.UX().b(C02382_UY.YELLOW_FLOWER);
                        }
                    }
                }
                if (c02444_Vh2.isEmpty() && c04364_aoI != null) {
                    c02444_Vh2 = c04364_aoI.BB().aaM();
                }
                if (c02444_Vh2.isEmpty() && (c02444_Vh2 = C05125_db.minecraft.UX().j(string2, false)).isEmpty()) {
                    c02444_Vh2 = C05125_db.minecraft.UX().j(string2, true);
                }
                if (!c02444_Vh2.isEmpty() && bl2) {
                    c02444_Vh2.k("protection", 1);
                }
                c02444_VhArray[i + n2] = !c02444_Vh2.isEmpty() ? c02444_Vh2 : C02450_Vn.aLm;
            }
            return c02444_VhArray;
        }
        return null;
    }

    public void gE(String string) {
        if (C04617_asx.isOnSkyblock() && string.contains("Backpack")) {
            C04110_ajT c04110_ajT;
            C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            if (c04083_ait.showBackpackPreview.isTrue() && c04083_ait.makeBackpackInventoriesColored.isTrue() && (c04110_ajT = this.c(C05125_db.minecraft.UQ().YL(), 0, 0)) != null) {
                C04111_ajU c04111_ajU = c04110_ajT.aHH();
                C05125_db.iW.aea();
                C05125_db.iW.color(c04111_ajU.getR(), c04111_ajU.getG(), c04111_ajU.getB(), C05125_db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().arh());
                this.bjL = c04110_ajT;
                return;
            }
        }
        C05125_db.iW.aea();
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, C05125_db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().arh());
        this.bjL = null;
    }

    public int ff(int n) {
        C04110_ajT c04110_ajT = this.bjL;
        if (c04110_ajT == null) {
            return n;
        }
        return c04110_ajT.aHH().getTextColor();
    }

    public void aEm() {
        C04110_ajT c04110_ajT = this.bjK;
        if (c04110_ajT == null) {
            return;
        }
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        int n = 0;
        int n2 = 0;
        if (c04083_ait.makeBackpackInventoriesColored.isTrue()) {
            n2 = c04110_ajT.aHH().getHexColor();
            n = c04110_ajT.aHH().getTextColor();
        }
        C06446_d.a(c04110_ajT.aHG(), c04110_ajT.aHF(), c04110_ajT.getX(), c04110_ajT.getY(), n2, n);
        this.bjK = null;
    }

    public static void a(String string, C02444_Vh[] c02444_VhArray, int n, int n2, int n3, int n4) {
        int n5;
        int n6;
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C05125_db.minecraft.UN().q(aME);
        int n7 = c02444_VhArray.length;
        int n8 = n7 / 9;
        C05125_db.iW.aet();
        C05125_db.iW.s(0.0f, 0.0f, 500.0f);
        if (n3 != 0) {
            C06910_W.bindHexColorRGBA(n3);
        }
        if (n4 == 0) {
            n4 = 0x404040;
        }
        if (n + (n6 = 290) > C07027_cb.bCV()) {
            n -= n6 - 256 + 5;
        }
        if (n2 + (n5 = n8 * 18 + 17 + 7) > C07027_cb.bCX()) {
            n2 = C07027_cb.bCX() - n5;
        }
        C05125_db.iY.b(n, n2, 0.0f, 0.0f, 176, n8 * 18 + 17, 256.0f, 256.0f);
        C05125_db.minecraft.UN().q(aME);
        C05125_db.iY.b(n, n2 + n8 * 18 + 17, 0.0f, 215.0f, 176, 7, 256.0f, 256.0f);
        C05125_db.minecraft.UP().c(string, n + 8, n2 + 6, n4, false);
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C02494_We c02494_We = C05125_db.minecraft.UW();
        C02457_Vu c02457_Vu = C05125_db.minecraft.UP();
        C05125_db.iW.s(0.0f, 0.0f, 30.0f);
        for (int i = 0; i < n7; ++i) {
            C02444_Vh c02444_Vh = c02444_VhArray[i];
            if (c02444_Vh.kC() == null || c02444_Vh.isEmpty()) continue;
            int n9 = n + 8 + i % 9 * 18;
            int n10 = n2 + 18 + i / 9 * 18;
            c02494_We.a(c02444_Vh, n9, n10);
            C06920_aF.glTranslatef(0.0f, 0.0f, 1.0f, false);
            c02494_We.a(c02457_Vu, c02444_Vh, n9, n10, null);
            C06920_aF.glTranslatef(0.0f, 0.0f, -1.0f, false);
        }
        C05125_db.iW.aeu();
    }

    public static boolean z(@NotNull C02444_Vh c02444_Vh) {
        if (c02444_Vh.isEmpty()) {
            return false;
        }
        String string = C04610_asq.ad(c02444_Vh);
        if (string == null) {
            return false;
        }
        return bjF.matcher(string).matches();
    }

    public static boolean A(@NotNull C02444_Vh c02444_Vh) {
        if (!C06446_d.z(c02444_Vh)) {
            return false;
        }
        Optional<C02425_VO> optional = c02444_Vh.aaP();
        return optional.filter(c02425_VO -> !c02425_VO.ej("uuid")).isPresent();
    }

    public static enum N07894_a {
        COMPACTOR_4000("4000", 1, 4, Collections.singletonList(4)),
        COMPACTOR_5000("5000", 3, 3, Arrays.asList(3, 4, 5)),
        COMPACTOR_6000("6000", 7, 1, Arrays.asList(1, 2, 3, 4, 5, 6, 7)),
        COMPACTOR_7000("7000", 12, 1, Arrays.asList(1, 2, 3, 4, 5, 6, 7, 11, 12, 13, 14, 15));

        private final String type;
        private final int size;
        private final int shift;
        private final List<Integer> slotNumbers;

        private N07894_a(String string2, int n2, int n3, List<Integer> list) {
            this.type = string2;
            this.size = n2;
            this.shift = n3;
            this.slotNumbers = list;
        }

        public static N07894_a getCompactorFromID(String string) {
            for (N07894_a n07894_a : N07894_a.values()) {
                if (!string.contains(n07894_a.type)) continue;
                return n07894_a;
            }
            return null;
        }
    }
}

