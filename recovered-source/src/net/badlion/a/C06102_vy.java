/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Comparator;
import net.badlion.a.C02475_WL;
import net.badlion.a.C05125_db;

final class C06102_vy
implements Comparator<C02475_WL> {
    C06102_vy() {
    }

    public int a(C02475_WL c02475_WL, C02475_WL c02475_WL2) {
        return C05125_db.getInstance().fu().M(c02475_WL.aiy()) ? -1 : (C05125_db.getInstance().fu().M(c02475_WL2.aiy()) ? 1 : 0);
    }

    @Override
    public /* synthetic */ int compare(Object object, Object object2) {
        return this.a((C02475_WL)object, (C02475_WL)object2);
    }
}

