/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.EnumMap;
import java.util.Map;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C04377_aoV;
import net.badlion.a.C04614_asu;

public class C04378_aoW {
    @C02746_aBQ
    private Map<C04377_aoV, Integer> slayerKills = new EnumMap<C04377_aoV, Integer>(C04377_aoV.class);
    @C02746_aBQ
    private Map<C04614_asu, Integer> slayerDrops = new EnumMap<C04614_asu, Integer>(C04614_asu.class);
    @C02746_aBQ
    private C04377_aoV lastKilledBoss;

    public Map<C04377_aoV, Integer> aSq() {
        return this.slayerKills;
    }

    public Map<C04614_asu, Integer> aSr() {
        return this.slayerDrops;
    }

    public C04377_aoV aSs() {
        return this.lastKilledBoss;
    }

    public void a(C04377_aoV c04377_aoV) {
        this.lastKilledBoss = c04377_aoV;
    }
}

