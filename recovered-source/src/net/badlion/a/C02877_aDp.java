/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C03374_aNI;

public class C02877_aDp {
    private final Map<C03374_aNI, List<C02804_aCV>> cuQ = new EnumMap<C03374_aNI, List<C02804_aCV>>(C03374_aNI.class);
    private final List<C02804_aCV> cuR;

    public C02877_aDp(List<C02804_aCV> list) {
        for (C02804_aCV c02804_aCV : list) {
            List list2 = this.cuQ.computeIfAbsent(c02804_aCV.brw(), c03374_aNI -> new ArrayList());
            if (!c02804_aCV.isActive()) continue;
            list2.add(c02804_aCV);
        }
        this.cuR = this.cuQ.values().stream().flatMap(Collection::stream).filter(C02804_aCV::isActive).collect(Collectors.toList());
    }

    public List<C02804_aCV> f(C03374_aNI c03374_aNI) {
        return this.cuQ.get((Object)c03374_aNI);
    }

    public List<C02804_aCV> buF() {
        return this.cuR;
    }
}

