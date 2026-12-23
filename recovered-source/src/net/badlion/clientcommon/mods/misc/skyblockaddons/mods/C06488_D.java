/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.Reader;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02437_Va;
import net.badlion.a.C02438_Vb;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02457_Vu;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02505_Wp;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04317_anO;
import net.badlion.a.C04318_anP;
import net.badlion.a.C04448_apn;
import net.badlion.a.C04516_arB;
import net.badlion.a.C04574_asG;
import net.badlion.a.C04610_asq;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05234_fe;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06431_C;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06489_E;
import net.badlion.clientcommon.util.C07004_bk;
import net.badlion.clientcommon.util.C07027_cb;
import net.badlion.clientcommon.util.C07038_cm;
import net.badlion.clientcommon.util.C07068_t;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C06488_D
extends C02615_Yt {
    private static final Logger LOGGER = LogManager.getLogger(C06488_D.class);
    private static final String bHI = "blc/skyblock/skyblockMinions.json";
    private final transient AtomicReference<C04516_arB> bHJ;
    private transient C04083_ait skyblockAddons;
    private transient boolean bHK = false;
    private transient int axv = 0;
    private final transient String[] bHL = new String[7];
    private final transient MutableInt[] bHM = new MutableInt[]{new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1)};

    public C06488_D() {
        super("EnhancedMinionMenu", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.bHJ = new AtomicReference<Object>(null);
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.skyblockAddons = this.getActiveModProfile().getSkyblockAddons();
        this.registerEvent(C06391_a.TICK_EVENT);
        this.registerEvent(C06391_a.GUI_CONTAINER_POST_RENDER);
        this.registerEvent(C06391_a.RENDER_GAME);
        this.aTM();
    }

    @Override
    public boolean isEnabled() {
        return this.skyblockAddons.isEnabled() && this.skyblockAddons.enhancedMinionMenu.isTrue() && C04617_asx.isOnSkyblock() && C04617_asx.getCurrentLocation() == C04617_asx.ISLAND;
    }

    @Override
    public void onEvent(Event event) {
        block11: {
            block10: {
                if (!(event instanceof C05223_fT)) break block10;
                this.axv = (this.axv + 1) % 10;
                if (this.axv != 0) break block11;
                this.bHK = false;
                C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
                if (c02374_UQ == null) {
                    return;
                }
                C02438_Vb c02438_Vb = c02374_UQ.Zi();
                if (!(c02438_Vb instanceof C02437_Va)) {
                    return;
                }
                String string = ((C02437_Va)c02438_Vb).ZR();
                if (string == null || !string.contains(" Minion ")) {
                    return;
                }
                C04516_arB c04516_arB = this.bHJ.get();
                if (c04516_arB == null) {
                    return;
                }
                List<C02444_Vh> list = c02438_Vb.getContents();
                if (list.size() != 90) {
                    return;
                }
                C02444_Vh c02444_Vh = list.get(4);
                if (c02444_Vh.isEmpty()) {
                    return;
                }
                String string2 = C04610_asq.ad(c02444_Vh);
                if (string2 == null || !string2.contains("_GENERATOR_")) break block11;
                this.a(string2, list, c04516_arB);
                break block11;
            }
            if ((event instanceof C05234_fe || event instanceof C05206_fC) && this.bHK) {
                C02457_Vu c02457_Vu = C05125_db.minecraft.UP();
                int n = C07027_cb.bCU();
                int n2 = C05125_db.minecraft.UI() / 2 / n + 93;
                int n3 = C05125_db.minecraft.UJ() / 2 / n - 105;
                boolean bl = C05125_db.jn.Mm();
                int n4 = this.bHL.length;
                for (int i = 0; i < n4; ++i) {
                    String string = this.bHL[i];
                    if (bl) {
                        C05125_db.jn.a(C07004_bk.N08588_b.CONTAINER, this.bHM[i], string, n2, n3, -1, true);
                    } else {
                        c02457_Vu.c(string, n2, n3, -1, true);
                    }
                    n3 += 20;
                }
            }
        }
    }

    private void a(String string, List<C02444_Vh> list, C04516_arB c04516_arB) {
        String string2;
        String[] stringArray = string.split("_");
        if (stringArray.length < 3) {
            return;
        }
        String string3 = stringArray[0];
        if (stringArray.length > 3) {
            string3 = string3 + "_" + stringArray[1];
        }
        if ((string2 = c04516_arB.minionCategories.get(string3)) == null) {
            return;
        }
        double d2 = this.iM(string2);
        int n = this.iN(string2);
        int n2 = this.aTL();
        double d3 = this.a(list, c04516_arB);
        double d4 = this.a(d3, d2, n, n2);
        double d5 = this.at(list);
        this.bHL[0] = C01883_LC.b("Cookie Booster: {0}", this.aTK() ? (Object)((Object)C02489_WZ.GREEN) + "\u2713" : (Object)((Object)C02489_WZ.RED) + "\u2716");
        this.bHL[1] = C01883_LC.b("Pet Skill Boost: {0}", d2 != 0.0 ? C02489_WZ.GREEN.toString() + d2 + "%" : (Object)((Object)C02489_WZ.RED) + "\u2716");
        this.bHL[2] = C01883_LC.b("Potion Skill Boost: {0}", n != 0 ? C02489_WZ.GREEN.toString() + n + "%" : (Object)((Object)C02489_WZ.RED) + "\u2716");
        this.bHL[3] = C01883_LC.b("Extra Skill Boost: {0}", n2 != 0 ? C02489_WZ.GREEN.toString() + n2 + "%" : (Object)((Object)C02489_WZ.RED) + "\u2716");
        this.bHL[4] = C01883_LC.b("Items Exp: {0}", (Object)((Object)(d3 != 0.0 ? C02489_WZ.GREEN : C02489_WZ.RED)) + C07038_cm.format(d3));
        this.bHL[5] = C01883_LC.b("Total Exp: {0}", (Object)((Object)(d4 != 0.0 ? C02489_WZ.GREEN : C02489_WZ.RED)) + C07038_cm.format(d4));
        this.bHL[6] = C01883_LC.b("Profit: {0}", d5 == -1.0 ? (Object)((Object)C02489_WZ.RED) + C01883_LC.b("Unknown", new Object[0]) : (Object)((Object)(d5 != 0.0 ? C02489_WZ.GREEN : C02489_WZ.RED)) + C07038_cm.format(d5));
        this.bHK = true;
    }

    private boolean aTK() {
        String string;
        C02505_Wp c02505_Wp = C05125_db.minecraft.UU().afw();
        C02555_Xm c02555_Xm = c02505_Wp.afC();
        String string2 = string = c02555_Xm == null ? "" : C02489_WZ.getTextWithFormattingCodesFromAmpersand(c02555_Xm.ajp());
        if (string.isEmpty()) {
            return false;
        }
        String[] stringArray = string.split("Cookie Buff");
        if (stringArray.length > 1) {
            return !stringArray[1].toLowerCase(Locale.ROOT).contains("not active! ");
        }
        return false;
    }

    private double iM(String string) {
        C04318_anP c04318_anP = C04083_ait.bhK.aQg().orElse(null);
        if (c04318_anP == null) {
            return 0.0;
        }
        String string2 = null;
        C04317_anO c04317_anO = c04318_anP.aQC();
        switch (c04317_anO.getId()) {
            case "RABBIT": {
                string2 = "FARMING";
                break;
            }
            case "SILVERFISH": {
                string2 = "MINING";
                break;
            }
            case "WOLF": {
                string2 = "COMBAT";
                break;
            }
            case "OCELOT": {
                string2 = "FORAGING";
                break;
            }
            case "SQUID": {
                string2 = "FISHING";
                break;
            }
            case "GUARDIAN": {
                string2 = "ENCHANTING";
                break;
            }
        }
        if (string2 != null && string2.equals(string)) {
            Object object = c04318_anP.aQz();
            switch (c04317_anO.getId()) {
                case "WOLF": 
                case "SQUID": {
                    if (object != C04574_asG.LEGENDARY) break;
                    return 0.3 * (double)c04318_anP.aQA();
                }
                case "OCELOT": {
                    if (((Enum)object).ordinal() < C04574_asG.EPIC.ordinal()) {
                        return 0.2 * (double)c04318_anP.aQA();
                    }
                    return 0.3 * (double)c04318_anP.aQA();
                }
                default: {
                    if (object == C04574_asG.RARE) {
                        return 0.2 * (double)c04318_anP.aQA();
                    }
                    if (((Enum)object).ordinal() < C04574_asG.EPIC.ordinal()) break;
                    return 0.3 * (double)c04318_anP.aQA();
                }
            }
        }
        return 0.0;
    }

    private int iN(String string) {
        Object object;
        C02555_Xm c02555_Xm = C05125_db.minecraft.UU().afw().afC();
        StringBuilder stringBuilder = new StringBuilder();
        if (c02555_Xm != null) {
            object = c02555_Xm.ajs().iterator();
            while (object.hasNext()) {
                C02555_Xm c02555_Xm2 = (C02555_Xm)object.next();
                stringBuilder.append(c02555_Xm2.ajr());
            }
        }
        if (((String)(object = C02489_WZ.getTextWithoutFormattingCodes(stringBuilder.toString()))).contains("God Potion")) {
            return 20;
        }
        for (C04448_apn c04448_apn : C04083_ait.bht.aSR()) {
            String string2;
            if (!c04448_apn.aSN().toUpperCase(Locale.ROOT).contains(string)) continue;
            String[] stringArray = c04448_apn.aSN().split(" ");
            switch (string2 = stringArray[stringArray.length - 1]) {
                case "I": {
                    return 5;
                }
                case "II": {
                    return 10;
                }
                case "III": {
                    return 20;
                }
            }
        }
        return 0;
    }

    private int aTL() {
        String string = C04083_ait.bhM.aNh();
        if ("derp".equals(string)) {
            return 50;
        }
        String string2 = C04083_ait.bhM.aNi();
        if ("Technoblade".equals(string2)) {
            return 50;
        }
        return 0;
    }

    private double a(List<C02444_Vh> list, C04516_arB c04516_arB) {
        double d2 = 0.0;
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 5; ++j) {
                Double d3;
                String string;
                int n = 21 + i * 9 + j;
                C02444_Vh c02444_Vh = list.get(n);
                if (c02444_Vh == null || c02444_Vh.isEmpty() || (string = C04610_asq.ad(c02444_Vh)) == null || (d3 = c04516_arB.items.get(string)) == null) continue;
                d2 += d3 * (double)c02444_Vh.getStackSize();
            }
        }
        return d2;
    }

    private double a(double d2, double ... dArray) {
        for (double d3 : dArray) {
            d2 *= 1.0 + d3 / 100.0;
        }
        return d2;
    }

    private double at(List<C02444_Vh> list) {
        Object object;
        Object object2;
        Object object3;
        Map<String, C06431_C.N07862_a> map = C04083_ait.bhy.aGl();
        if (map.isEmpty()) {
            return -1.0;
        }
        double d2 = 0.0;
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 5; ++j) {
                int n = 21 + i * 9 + j;
                object3 = list.get(n);
                if (object3 == null || object3.isEmpty() || (object2 = C04610_asq.ad((C02444_Vh)object3)) == null || (object = map.get(object2)) == null) continue;
                d2 += ((C06431_C.N07862_a)object).lowestBin * (double)object3.getStackSize();
            }
        }
        for (C02444_Vh c02444_Vh : list) {
            Optional<C02425_VO> optional = c02444_Vh.aaP();
            if (c02444_Vh.isEmpty() || c02444_Vh.aaO() == null || !optional.isPresent() || !optional.get().ej("shipping_item") || optional.get().getByte("shipping_item") != 1) continue;
            object3 = c02444_Vh.dB(false);
            object2 = object3.iterator();
            while (object2.hasNext()) {
                object = (String)object2.next();
                String string = C02489_WZ.getTextWithoutFormattingCodes((String)object);
                if (!string.startsWith("Held Coins: ")) continue;
                String string2 = string.split(": ")[1].replace(",", "");
                try {
                    double d3 = Double.parseDouble(string2);
                    d2 += d3;
                }
                catch (NumberFormatException numberFormatException) {}
            }
        }
        return d2;
    }

    private void aTM() {
        C07068_t.c("https://assets.badlion.net/mods/skyblockMinions.json", new C06489_E(this));
    }

    private void axv() {
        InputStream inputStream = C07072_x.getResourceAsStream(bHI);
        if (inputStream != null) {
            try (BufferedReader bufferedReader = C07072_x.j(inputStream);){
                this.bHJ.set((C04516_arB)C05125_db.iR.fromJson((Reader)bufferedReader, C04516_arB.class));
            }
            catch (Exception exception) {
                LOGGER.error("An error occured while trying to load the skyblock minions default file: " + exception.getMessage(), (Throwable)exception);
            }
        } else {
            LOGGER.error("Unable to load load the skyblock minions default file!");
        }
    }

    static /* synthetic */ AtomicReference a(C06488_D c06488_D) {
        return c06488_D.bHJ;
    }

    static /* synthetic */ void b(C06488_D c06488_D) {
        c06488_D.axv();
    }
}

