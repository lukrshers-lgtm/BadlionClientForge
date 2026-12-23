/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02426_VP;
import net.badlion.a.C02437_Va;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C03119_aIS;
import net.badlion.a.C04049_aiL;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04267_amR;
import net.badlion.a.C04569_asB;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C06447_e
extends C04054_aiQ {
    public Map<N07896_a, Integer> bjM = new HashMap<N07896_a, Integer>();
    public static final Map<N07896_a, Integer> bjN = new HashMap<N07896_a, Integer>();
    private static final Logger LOGGER;
    private static C03119_aIS.N04114_l bjO;
    private final transient List<Pair<N07896_a, Integer>> bjP = new ArrayList<Pair<N07896_a, Integer>>();
    private transient boolean bjQ = false;
    public transient boolean bjR = false;

    public boolean aEn() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ != null) {
            C02444_Vh c02444_Vh = c02374_UQ.YL();
            if (c02444_Vh.isEmpty() || !c02444_Vh.kC().aad()) {
                return false;
            }
            String string = C04569_asB.ad(c02444_Vh);
            if (string == null) {
                return false;
            }
            switch (string) {
                case "GRAPPLING_HOOK": 
                case "SOUL_WHIP": {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    @C04049_aiL(aDU=5)
    private void aEo() {
        Object object;
        Iterator<Pair<N07896_a, Integer>> iterator;
        C02374_UQ c02374_UQ;
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (!this.bjQ && bjO != null) {
            this.aEr();
            this.bjQ = true;
        }
        if ((c02374_UQ = C05125_db.minecraft.UQ()) == null) {
            return;
        }
        if (!this.bjR && (iterator = c02374_UQ.Zi()) instanceof C02437_Va && ((C02437_Va)((Object)iterator)).ZR() != null && C02489_WZ.getTextWithoutFormattingCodes(((C02437_Va)((Object)iterator)).ZR()).equals("Fishing Bag")) {
            this.bjP.clear();
            for (int i = 0; i < ((C02437_Va)((Object)iterator)).ZS(); ++i) {
                N07896_a n07896_a;
                object = iterator.getContents().get(i);
                if (object.isEmpty() || !object.aaH() || object.getDisplayName().equals(" ") || (n07896_a = N07896_a.getByDisplayName(object.getDisplayName())) == null) continue;
                this.bjP.add(Pair.of(n07896_a, object.getStackSize()));
                this.bjR = true;
            }
        }
        if (c04083_ait.enableBaitList.isFalse() || !this.aEn()) {
            return;
        }
        this.bjM.clear();
        for (C02444_Vh c02444_Vh : c02374_UQ.YN().getContents()) {
            if (c02444_Vh.isEmpty() || !c02444_Vh.aaH() || (object = N07896_a.getByDisplayName(c02444_Vh.getDisplayName())) == null) continue;
            int n = 0;
            if (this.bjM.containsKey(object)) {
                n = this.bjM.get(object);
            }
            this.bjM.put((N07896_a)((Object)object), n + c02444_Vh.getStackSize());
        }
        for (Pair<N07896_a, Integer> pair : this.bjP) {
            int n = 0;
            Integer n2 = this.bjM.get((Object)pair.getA());
            if (n2 != null) {
                n += n2.intValue();
            }
            this.bjM.put(pair.getA(), n + pair.getB());
            this.bjR = false;
        }
    }

    public void aEp() {
        this.bjQ = false;
        this.aEq();
    }

    private void aEq() {
        C04083_ait.bhc.a(map -> {
            if (map == null || !map.containsKey((Object)C04267_amR.FISHING_BAG)) {
                return;
            }
            C03119_aIS.N04122_t n04122_t = (C03119_aIS.N04122_t)map.get((Object)C04267_amR.FISHING_BAG);
            if (n04122_t == null || n04122_t.inventories.isEmpty()) {
                LOGGER.warn("Found no fishing bag inventory from player!");
                return;
            }
            bjO = n04122_t.inventories.get(0);
        }, C04267_amR.FISHING_BAG);
    }

    private void aEr() {
        C03119_aIS.N04114_l n04114_l;
        if (!this.bjQ && (n04114_l = bjO) != null) {
            this.bjQ = true;
            if (n04114_l.bzD() != null && n04114_l.bzD().ej("i")) {
                C02426_VP c02426_VP = n04114_l.bzD().n("i", 10);
                int n = c02426_VP.adB();
                for (int i = 0; i < n; ++i) {
                    N07896_a n07896_a;
                    C02425_VO c02425_VO = c02426_VP.cY(i);
                    if (!c02425_VO.ej("tag") || !c02425_VO.en("tag").ej("display")) continue;
                    String string = c02425_VO.en("tag").en("display").getString("Name");
                    if (!c02425_VO.en("tag").ej("display") || !c02425_VO.en("tag").en("display").ej("Name") || (n07896_a = N07896_a.getByDisplayName(string)) == null) continue;
                    this.bjP.add(Pair.of(n07896_a, c02425_VO.ek("Count")));
                }
            }
        }
    }

    public Map<N07896_a, Integer> aEs() {
        return this.bjM;
    }

    public void aEt() {
        if (!this.bjP.isEmpty()) {
            if (this.bjP.get(0).getB() == 1) {
                this.bjP.remove(0);
            } else {
                this.bjP.get(0).setB(this.bjP.get(0).getB() - 1);
            }
        }
    }

    static {
        bjN.put(N07896_a.CARROT, 1);
        bjN.put(N07896_a.MINNOW, 2);
        bjN.put(N07896_a.WHALE, 3);
        LOGGER = LogManager.getLogger(C06447_e.class);
    }

    public static enum N07896_a {
        MINNOW("\u00a7fMinnow Bait"),
        FISH("\u00a7fFish Bait"),
        LIGHT("\u00a7fLight Bait"),
        DARK("\u00a7fDark Bait"),
        SPIKED("\u00a7fSpiked Bait"),
        SPOOKY("\u00a7fSpooky Bait"),
        CARROT("\u00a7fCarrot Bait"),
        BLESSED("\u00a7aBlessed Bait"),
        WHALE("\u00a79Whale Bait"),
        ICE("\u00a7aIce Bait"),
        SHARK("\u00a7aShark Bait"),
        HOT("\u00a7aHot Bait"),
        CORRUPTED("\u00a7fCorrupted Bait"),
        GLOWY_CHUM("\u00a7aGlowy Chum Bait"),
        OBFUSCATED_ONE("\u00a7fObfuscated 1 Bait"),
        OBFUSCATED_TWO("\u00a7fObfuscated 2 Bait"),
        FROZEN("\u00a79Frozen Bait"),
        WORM("\u00a7aWorm Bait");

        private final String displayName;
        private final C02474_WK resourceLocation;

        private N07896_a(String string2) {
            this.displayName = string2;
            this.resourceLocation = C05125_db.jd.n("skyblockaddons", "baits/" + this.name().toLowerCase(Locale.US) + ".png");
        }

        public static N07896_a getByDisplayName(String string) {
            string = string.replace("\u00a7r", "");
            for (N07896_a n07896_a : N07896_a.values()) {
                if (!string.startsWith(n07896_a.displayName)) continue;
                return n07896_a;
            }
            return null;
        }

        public C02474_WK getResourceLocation() {
            return this.resourceLocation;
        }
    }
}

