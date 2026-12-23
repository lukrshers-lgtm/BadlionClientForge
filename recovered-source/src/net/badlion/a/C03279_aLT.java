/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.EnumMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02501_Wl;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C02525_XI;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C03210_aKD;
import net.badlion.a.C03275_aLP;
import net.badlion.a.C03341_aMc;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class C03279_aLT {
    private static final Logger LOGGER = LogManager.getLogger(C03279_aLT.class);
    private static final Map<C02501_Wl, N04317_a> cPD = new EnumMap<C02501_Wl, N04317_a>(C02501_Wl.class);
    static final boolean cPE;
    @NotNull
    private final Map<N04317_a, List<C03275_aLP>> cPF = new EnumMap<N04317_a, List<C03275_aLP>>(N04317_a.class);
    public C02367_UJ cPG;
    public C02554_Xl cPH;

    public C02474_WK C(C02474_WK c02474_WK) {
        if (this.cPF.isEmpty()) {
            return c02474_WK;
        }
        C02508_Ws c02508_Ws = C05125_db.minecraft.UT();
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02508_Ws == null || !c02508_Ws.afX() || c02599_Yd == null) {
            return c02474_WK;
        }
        C02501_Wl c02501_Wl = c02508_Ws.afK();
        if (c02474_WK.aiu().equals("minecraft") && c02474_WK.ait().startsWith("textures/gui/")) {
            C02367_UJ c02367_UJ;
            C02525_XI c02525_XI = new C02525_XI((int)c02374_UQ.lO(), (int)c02374_UQ.lP(), (int)c02374_UQ.lQ());
            if (c02501_Wl == C02501_Wl.CREATIVE_INVENTORY) {
                return this.a(N04317_a.CREATIVE, c02508_Ws, c02474_WK, c02525_XI, c02599_Yd);
            }
            if (c02501_Wl == C02501_Wl.INVENTORY) {
                return this.a(N04317_a.INVENTORY, c02508_Ws, c02474_WK, c02525_XI, c02599_Yd);
            }
            C02554_Xl c02554_Xl = this.cPH;
            N04317_a n04317_a = cPD.get((Object)c02501_Wl);
            if (n04317_a == null) {
                return c02474_WK;
            }
            if (c02554_Xl != null) {
                switch (c02501_Wl) {
                    case ANVIL: 
                    case BEACON: 
                    case BREWING_STAND: 
                    case CHEST: 
                    case CRAFTING: 
                    case DISPENSER: 
                    case ENCHANTMENT: 
                    case FURNACE: 
                    case HOPPER: 
                    case SHULKER_BOX: {
                        return this.a(n04317_a, c02508_Ws, c02474_WK, c02554_Xl, c02599_Yd);
                    }
                }
            }
            if ((c02367_UJ = this.cPG) != null && (c02501_Wl == C02501_Wl.HORSE || c02501_Wl == C02501_Wl.VILLAGER)) {
                return this.a(n04317_a, c02367_UJ, c02599_Yd, c02474_WK);
            }
        }
        return c02474_WK;
    }

    public void bFB() {
        this.cPF.clear();
        LOGGER.info("Updating custom guis");
        if (C03210_aKD.bEz() && C05125_db.getInstance().fK().q("ofCustomGuis", true).booleanValue()) {
            List<C03341_aMc.N04384_a> list = C03341_aMc.a("gui", true, null);
            for (C03341_aMc.N04384_a n04384_a : list) {
                N04317_a n04317_a;
                String string = n04384_a.getProperties().get("container");
                if (string == null) {
                    LOGGER.warn("Missing container type for {}", (Object)n04384_a);
                    continue;
                }
                try {
                    n04317_a = N04317_a.valueOf(string.toUpperCase(Locale.ROOT));
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    LOGGER.warn("Unknown container type: {}", (Object)string);
                    continue;
                }
                List<C03275_aLP> list2 = this.cPF.get((Object)n04317_a);
                C03275_aLP c03275_aLP = C03341_aMc.a(n04384_a, C03275_aLP.class);
                if (list2 != null) {
                    list2.add(c03275_aLP);
                    continue;
                }
                ArrayList<C03275_aLP> arrayList = new ArrayList<C03275_aLP>();
                arrayList.add(c03275_aLP);
                this.cPF.put(n04317_a, arrayList);
            }
            LOGGER.info("Loaded {} custom guis", (Object)this.cPF.size());
        }
    }

    private C02474_WK a(N04317_a n04317_a, C02367_UJ c02367_UJ, C02599_Yd c02599_Yd, C02474_WK c02474_WK) {
        List<C03275_aLP> list = this.cPF.get((Object)n04317_a);
        if (list == null) {
            return c02474_WK;
        }
        for (C03275_aLP c03275_aLP : list) {
            if (!c03275_aLP.a(n04317_a, c02367_UJ, c02599_Yd)) continue;
            return c03275_aLP.C(c02474_WK);
        }
        return c02474_WK;
    }

    private C02474_WK a(N04317_a n04317_a, C02508_Ws c02508_Ws, C02474_WK c02474_WK, C02554_Xl c02554_Xl, C02599_Yd c02599_Yd) {
        List<C03275_aLP> list = this.cPF.get((Object)n04317_a);
        if (list == null) {
            return c02474_WK;
        }
        for (C03275_aLP c03275_aLP : list) {
            if (!c03275_aLP.a(n04317_a, c02554_Xl, c02599_Yd, c02508_Ws)) continue;
            return c03275_aLP.C(c02474_WK);
        }
        return c02474_WK;
    }

    static {
        Calendar calendar = Calendar.getInstance();
        cPE = calendar.get(2) + 1 == 12 && calendar.get(5) >= 24 && calendar.get(5) <= 26;
        for (N04317_a n04317_a : N04317_a.values()) {
            cPD.put(n04317_a.guiType, n04317_a);
        }
    }

    static enum N04318_b {
        HORSE,
        DONKEY,
        MULE,
        LLAMA,
        DISPENSER,
        DROPPER;

    }

    static enum N04317_a {
        ANVIL(C02501_Wl.ANVIL),
        BEACON(C02501_Wl.BEACON),
        BREWING_STAND(C02501_Wl.BREWING_STAND),
        CHEST(C02501_Wl.CHEST),
        CRAFTING(C02501_Wl.CRAFTING),
        DISPENSER(C02501_Wl.DISPENSER),
        ENCHANTMENT(C02501_Wl.ENCHANTMENT),
        FURNACE(C02501_Wl.FURNACE),
        HOPPER(C02501_Wl.HOPPER),
        HORSE(C02501_Wl.HORSE),
        VILLAGER(C02501_Wl.VILLAGER),
        SHULKER_BOX(C02501_Wl.SHULKER_BOX),
        CREATIVE(C02501_Wl.CREATIVE_INVENTORY),
        INVENTORY(C02501_Wl.INVENTORY);

        private final C02501_Wl guiType;

        private N04317_a(C02501_Wl c02501_Wl) {
            this.guiType = c02501_Wl;
        }
    }
}

