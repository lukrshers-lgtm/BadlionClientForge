/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C04356_aoA;

@C02744_aBO
public class FishingData {
    private final Map<Event, a> detailedFishingData = new HashMap<Event, a>();
    private double lastSessionXpGain = 0.0;

    public a a(Event event) {
        a a2 = this.detailedFishingData.get((Object)event);
        if (a2 == null) {
            a2 = new a(event);
            this.detailedFishingData.put(event, a2);
        }
        return a2;
    }

    public double aNW() {
        return this.lastSessionXpGain;
    }

    public void P(double d2) {
        if (d2 > 0.0) {
            this.lastSessionXpGain = d2;
        }
    }

    @C02744_aBO
    public static class a {
        private final Event type;
        private final Map<String, Integer> seaCreaturesCaught = new HashMap<String, Integer>();
        private int creaturesCaught = 0;
        private int fishingMilestones = 0;
        private int goodCatches = 0;
        private int greatCatches = 0;
        private long timeSinceLastBoss = 0L;
        private int creaturesSinceLastBoss = 0;

        public a(Event event) {
            this.type = event;
        }

        public int aNX() {
            return this.creaturesCaught;
        }

        public void fD(int n) {
            this.creaturesCaught = n;
            ++this.creaturesSinceLastBoss;
        }

        public int aNY() {
            return this.fishingMilestones;
        }

        public void fE(int n) {
            this.fishingMilestones = n;
        }

        public int aNZ() {
            return this.goodCatches;
        }

        public void fF(int n) {
            this.goodCatches = n;
        }

        public int aOa() {
            return this.greatCatches;
        }

        public void fG(int n) {
            this.greatCatches = n;
        }

        public Integer a(C04356_aoA c04356_aoA) {
            Integer n = this.seaCreaturesCaught.get(c04356_aoA.getName());
            if (n == null) {
                n = 0;
                this.seaCreaturesCaught.put(c04356_aoA.getName(), n);
            }
            return n;
        }

        public void b(C04356_aoA c04356_aoA) {
            Integer n = this.seaCreaturesCaught.get(c04356_aoA.getName());
            if (n == null) {
                this.seaCreaturesCaught.put(c04356_aoA.getName(), 1);
                return;
            }
            this.seaCreaturesCaught.put(c04356_aoA.getName(), this.seaCreaturesCaught.get(c04356_aoA.getName()) + 1);
        }

        public long aOb() {
            return this.timeSinceLastBoss;
        }

        public void Q(long l) {
            this.timeSinceLastBoss = l;
        }

        public int aOc() {
            return this.creaturesSinceLastBoss;
        }

        public void fH(int n) {
            this.creaturesSinceLastBoss = n;
        }
    }

    @C02746_aBQ
    public static enum Event {
        NORMAL(C01883_LC.cW("Normal"), C02489_WZ.AQUA),
        OASIS(C01883_LC.cW("Oasis"), C02489_WZ.AQUA),
        FESTIVAL(C01883_LC.cW("Festival"), C02489_WZ.GOLD),
        SPOOKY(C01883_LC.cW("Spooky"), C02489_WZ.DARK_GRAY),
        WINTER(C01883_LC.cW("Winter"), C02489_WZ.AQUA),
        CRYSTAL_HOLLOWS(C01883_LC.cW("Crystal Hollows"), C02489_WZ.RED),
        CRIMSON_ISLE(C01883_LC.cW("Crimson Isle"), C02489_WZ.RED);

        private final String name;
        private final C02489_WZ color;
        private final List<C04356_aoA> seaCreatures = new ArrayList<C04356_aoA>();

        private Event(String string2, C02489_WZ c02489_WZ) {
            this.name = string2;
            this.color = c02489_WZ;
        }

        public final String getName() {
            return C01883_LC.translate(this.name, new Object[0]);
        }

        public C02489_WZ getColor() {
            return this.color;
        }

        public List<C04356_aoA> getSeaCreatures() {
            return this.seaCreatures;
        }
    }
}

