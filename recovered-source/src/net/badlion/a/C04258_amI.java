/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.common.collect.Lists;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04364_aoI;
import net.badlion.a.C04569_asB;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05231_fb;
import net.badlion.a.C05233_fd;
import net.badlion.a.C05234_fe;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06431_C;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C07004_bk;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C04258_amI
extends C04084_aiu {
    private static final Logger LOGGER = LogManager.getLogger(C04258_amI.class);
    private static final String byu = "blc/skyblock/skymartItems.json";
    private transient Map<String, N05414_b> byv;
    private transient boolean byw = false;
    private transient boolean byx = false;
    private final transient List<MutableInt> XI = new ArrayList<MutableInt>();

    public C04258_amI() {
        super("Skymart Copper Values", "", false, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.TOP_LEFT, 0.0f, 0.0f, 350.0f, 650.0f, 1920, 1080));
        for (int i = 0; i < 21; ++i) {
            this.XI.add(new MutableInt(-1));
        }
    }

    private void aNM() {
        InputStream inputStream = C07072_x.getResourceAsStream(byu);
        if (inputStream != null) {
            try (BufferedReader bufferedReader = C07072_x.j(inputStream);){
                Map map = ((N05413_a)C05125_db.iR.fromJson((Reader)bufferedReader, N05413_a.class)).aHE();
                if (map != null) {
                    this.byv = map;
                }
            }
            catch (Exception exception) {
                LOGGER.error("An error occurred while trying to parse the skyblock skymart items file!", (Throwable)exception);
            }
        }
    }

    private Map<String, N05414_b> v(Map<String, N05414_b> map) {
        return map.entrySet().stream().sorted(Collections.reverseOrder(Comparator.comparingDouble(entry -> ((N05414_b)entry.getValue()).aNP()))).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (n05414_b, n05414_b2) -> n05414_b, LinkedHashMap::new));
    }

    private void aNN() {
        for (Map.Entry<String, N05414_b> entry : this.byv.entrySet()) {
            C04364_aoI c04364_aoI;
            if (entry.getValue().copperPrice == 0) continue;
            C06431_C.N07862_a n07862_a = C04083_ait.bhy.aGl().get(entry.getKey());
            if (n07862_a != null) {
                entry.getValue().coinPrice = n07862_a.average;
                if (n07862_a.average > 0.0) {
                    entry.getValue().L(n07862_a.average / (double)entry.getValue().copperPrice);
                }
            }
            if ((c04364_aoI = C04083_ait.bhy.aFL().get(entry.getKey())) == null) continue;
            entry.getValue().i(c04364_aoI);
        }
        this.byv = this.v(this.byv);
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(C06391_a.TICK_EVENT);
        this.registerEvent(C06391_a.GUI_OPEN_CONTAINER);
        this.registerEvent(C06391_a.GUI_CONTAINER_POST_RENDER);
        this.registerEvent(C06391_a.GUI_CLOSE_CONTAINER);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05233_fd) {
            this.byx = this.aNO();
            if (this.byx) {
                this.aNN();
            }
        }
        if (event instanceof C05231_fb && this.byx) {
            this.byx = false;
        }
        if (event instanceof C05223_fT && !this.byw && C04083_ait.bhy.aGj()) {
            this.aNM();
            this.byw = true;
        }
        if ((event instanceof C05234_fe || event instanceof C05206_fC) && this.byw) {
            boolean bl = C05125_db.getInstance().fD().isOpen();
            if (event instanceof C05206_fC && bl) {
                this.fA(true);
            } else if (event instanceof C05234_fe && this.byx) {
                this.fA(false);
            }
        }
    }

    private boolean aNO() {
        return C04569_asB.bbc().map(string -> string.startsWith("SkyMart")).orElse(false);
    }

    private void fA(boolean bl) {
        ArrayList arrayList = Lists.newArrayList(this.byv.values());
        C07004_bk.N08588_b n08588_b = bl ? C07004_bk.N08588_b.GUI_INGAME : C07004_bk.N08588_b.CONTAINER;
        boolean bl2 = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().fancyFont.isTrue();
        int n = bl ? 0 : 100;
        this.aDZ();
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        this.a(n08588_b, this.XI.get(0), 0.0f, 5.0f, (Object)((Object)C02489_WZ.YELLOW) + "Coins per Copper" + (Object)((Object)C02489_WZ.WHITE) + ":", bl2, true, C02797_aCO.afV);
        int n2 = 1;
        for (Map.Entry<String, N05414_b> entry : this.byv.entrySet()) {
            if (n2 >= 20) break;
            C04364_aoI c04364_aoI = entry.getValue().aNQ();
            if (c04364_aoI != null) {
                C06920_aF.glPushMatrix();
                C06920_aF.glScaled(2.0, 2.0, 1.0);
                C05125_db.iW.s(0.0f, 0.0f, n);
                this.a(c04364_aoI.BB(), 0, (int)((double)(4 * n2) / 0.25));
                C05125_db.iW.s(0.0f, 0.0f, -n);
                C06920_aF.glPopMatrix();
                N05414_b n05414_b = (N05414_b)arrayList.get(n2);
                if (n05414_b.aNP() > 0.0) {
                    String string = entry.getValue().isEnchant ? (Object)((Object)C02489_WZ.BLUE) + entry.getValue().name : c04364_aoI.BB().getDisplayName();
                    String string2 = string + (Object)((Object)C02489_WZ.RESET) + ": " + (Object)((Object)C02489_WZ.BOLD) + (Object)((Object)C02489_WZ.GOLD) + C06431_C.format(n05414_b.aNP());
                    this.a(n08588_b, this.XI.get(n2), 20.0f, (float)((int)((double)(4 * n2) / 0.25) + 4), string2, bl2, true, C02797_aCO.afV);
                }
            }
            ++n2;
        }
        this.aEa();
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.enableSkymartCopperValues.isTrue() && C04617_asx.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.enableSkymartCopperValues.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Skymart Copper Values", new Object[0]);
    }

    @C02744_aBO
    public class N05413_a {
        private final HashMap<String, N05414_b> items = new HashMap();

        private Map<String, N05414_b> aHE() {
            return this.items;
        }
    }

    @C02744_aBO
    private class N05414_b {
        private final String name;
        private int copperPrice;
        private int gemPrice;
        private double coinPrice;
        private C04364_aoI skyblockItem;
        private boolean isEnchant = false;
        private double bzAhAveragePrice = 0.0;

        public N05414_b(String string, int n) {
            this.name = string;
            this.copperPrice = n;
        }

        public N05414_b(String string, double d2) {
            this.name = string;
            this.coinPrice = d2;
        }

        public double aNP() {
            return this.bzAhAveragePrice;
        }

        public void L(double d2) {
            this.bzAhAveragePrice = d2;
        }

        public void i(C04364_aoI c04364_aoI) {
            this.skyblockItem = c04364_aoI;
        }

        public C04364_aoI aNQ() {
            return this.skyblockItem;
        }

        public String getName() {
            return this.name;
        }

        public int aNR() {
            return this.copperPrice;
        }

        public double aNS() {
            return this.coinPrice;
        }
    }
}

