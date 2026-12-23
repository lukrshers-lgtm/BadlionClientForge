/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C03795_adW;
import net.badlion.a.C03874_aew;
import net.badlion.a.C03877_aez;

public class C03826_aeA {
    private final Map<C03795_adW, C03877_aez> map = new HashMap<C03795_adW, C03877_aez>();
    private final List<C03795_adW> aZF = new ArrayList<C03795_adW>();
    private boolean aZG;

    public void eO(boolean bl) {
        this.map.values().forEach(c03877_aez -> c03877_aez.eO(bl));
    }

    public void eP(boolean bl) {
        this.aZG = bl;
    }

    public boolean auK() {
        return this.aZG;
    }

    public C03877_aez c(C03795_adW c03795_adW) {
        return this.map.computeIfAbsent(c03795_adW, C03877_aez::new);
    }

    public void a(int n, C03874_aew c03874_aew) {
        this.map.values().forEach(c03877_aez -> c03877_aez.a(n, c03874_aew));
    }

    public void b(int n, C03874_aew c03874_aew) {
        this.map.values().forEach(c03877_aez -> c03877_aez.b(n, c03874_aew));
    }

    public void avv() {
        for (C03877_aez c03877_aez : this.map.values()) {
            if (!c03877_aez.avu()) {
                this.aZF.add(c03877_aez.auW());
                continue;
            }
            c03877_aez.avv();
        }
        this.aZF.forEach(c03795_adW -> this.map.remove(c03795_adW).delete());
        this.aZF.clear();
    }

    public void delete() {
        this.map.values().forEach(C03877_aez::delete);
        this.map.clear();
    }
}

