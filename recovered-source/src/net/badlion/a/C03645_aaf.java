/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02643_ZU;
import net.badlion.a.C02797_aCO;

public class C03645_aaf
implements C02643_ZU<C02797_aCO> {
    public C02797_aCO f(Object[] objectArray) {
        if (objectArray.length == 0) {
            return new C02797_aCO();
        }
        if (!(objectArray[0] instanceof Integer)) {
            return new C02797_aCO();
        }
        return new C02797_aCO((Integer)objectArray[0]);
    }

    @Override
    public /* synthetic */ Object e(Object[] objectArray) {
        return this.f(objectArray);
    }
}

