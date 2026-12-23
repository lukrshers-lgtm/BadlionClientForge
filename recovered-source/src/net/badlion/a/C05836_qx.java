/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02797_aCO;
import net.badlion.a.C05832_qt;
import net.badlion.clientcommon.util.C07040_co;

class C05836_qx
implements C07040_co<C02797_aCO> {
    private final C02797_aCO LA = new C02797_aCO(-2130706433);
    final /* synthetic */ C05832_qt LB;

    C05836_qx(C05832_qt c05832_qt) {
        this.LB = c05832_qt;
    }

    public C02797_aCO rH() {
        if (!C05832_qt.d(this.LB).tl()) {
            return C02797_aCO.afV;
        }
        return this.LA;
    }

    @Override
    public /* synthetic */ Object get() {
        return this.rH();
    }
}

