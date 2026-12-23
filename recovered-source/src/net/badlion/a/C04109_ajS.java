/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C04099_ajI;

public class C04109_ajS {
    @C02746_aBQ
    public Map<String, C04099_ajI> auctions = new HashMap<String, C04099_ajI>();

    public C04109_ajS(Map<String, C04099_ajI> map) {
        this.auctions = map;
    }

    public Map<String, C04099_ajI> aHE() {
        return this.auctions;
    }
}

