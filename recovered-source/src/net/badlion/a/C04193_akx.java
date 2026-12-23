/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.EnumMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C04144_akA;
import net.badlion.a.C04195_akz;

@C02744_aBO
public class C04193_akx {
    private List<C04195_akz> recentDragons = new LinkedList<C04195_akz>();
    private Map<C04144_akA, Integer> dragonsSince = new EnumMap<C04144_akA, Integer>(C04144_akA.class);
    private int eyesPlaced = 0;

    public List<C04195_akz> aIB() {
        return this.recentDragons;
    }

    public Map<C04144_akA, Integer> aIC() {
        return this.dragonsSince;
    }

    public int aID() {
        return this.eyesPlaced;
    }

    public void fu(int n) {
        this.eyesPlaced = n;
    }
}

