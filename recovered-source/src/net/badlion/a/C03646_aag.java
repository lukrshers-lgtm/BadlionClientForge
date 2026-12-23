/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02489_WZ;
import net.badlion.a.C02643_ZU;
import net.badlion.clientcommon.mods.render.C06604_I;

public class C03646_aag
implements C02643_ZU<C02489_WZ> {
    public C02489_WZ g(Object[] objectArray) {
        if (objectArray.length == 0) {
            return C02489_WZ.WHITE;
        }
        if (!(objectArray[0] instanceof C06604_I.N08123_e)) {
            return C02489_WZ.WHITE;
        }
        return C02489_WZ.valueOf(((C06604_I.N08123_e)((Object)objectArray[0])).name());
    }

    @Override
    public /* synthetic */ Object e(Object[] objectArray) {
        return this.g(objectArray);
    }
}

