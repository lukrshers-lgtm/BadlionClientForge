/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.EnumMap;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04209_alM;

final class C04235_alm
extends EnumMap<C04209_alM, C02797_aCO> {
    C04235_alm(Class clazz) {
        super(clazz);
        this.put(C04209_alM.NORMAL, new C02797_aCO(-9749999));
        this.put(C04209_alM.SPAWN, new C02797_aCO(-15432448));
        this.put(C04209_alM.PUZZLE, new C02797_aCO(-9109371));
        this.put(C04209_alM.MINIBOSS, new C02797_aCO(-73984));
        this.put(C04209_alM.FAIRY, new C02797_aCO(-2096897));
        this.put(C04209_alM.BLOOD, new C02797_aCO(-65536));
        this.put(C04209_alM.TRAP, new C02797_aCO(-2588877));
        this.put(C04209_alM.UNKNOWN, new C02797_aCO(-12500671));
        this.put(C04209_alM.WITHER, new C02797_aCO(-16777216));
    }
}

