/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.EnumMap;
import java.util.Map;
import net.badlion.a.C02491_Wb;
import net.badlion.a.C02685_aAI;

public class C02724_aAv {
    private static final int cqy = 20;
    private final Map<C02491_Wb.N03367_a, C02685_aAI> cqz = new EnumMap<C02491_Wb.N03367_a, C02685_aAI>(C02491_Wb.N03367_a.class);
    private volatile boolean completed = false;
    private int cqA;

    public boolean c(C02491_Wb.N03367_a n03367_a) {
        return this.cqz.containsKey((Object)n03367_a);
    }

    public C02685_aAI d(C02491_Wb.N03367_a n03367_a) {
        return this.cqz.get((Object)n03367_a);
    }

    public C02685_aAI e(C02491_Wb.N03367_a n03367_a) {
        C02685_aAI c02685_aAI = new C02685_aAI();
        this.cqz.put(n03367_a, c02685_aAI);
        return c02685_aAI;
    }

    public boolean isCompleted() {
        return this.completed;
    }

    public void finish() {
        this.completed = true;
    }

    public boolean bpl() {
        return this.cqA > 400;
    }

    public boolean bpm() {
        ++this.cqA;
        return this.bpl();
    }

    public void bpn() {
        this.cqA = 0;
    }

    public void clearIdentifiers() {
        for (C02491_Wb.N03367_a n03367_a : C02491_Wb.N03367_a.BODY_PARTS) {
            C02685_aAI c02685_aAI = this.d(n03367_a);
            if (c02685_aAI == null) continue;
            c02685_aAI.clearIdentifiers();
        }
    }
}

