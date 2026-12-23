/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.lang.reflect.Constructor;
import java.util.List;
import net.badlion.a.C05538_lQ;
import net.badlion.a.C06110_wF;
import net.badlion.a.C06154_wx;
import net.badlion.a.C06285_zV;

final class C05541_lT
implements Runnable {
    final /* synthetic */ List Ee;

    C05541_lT(List list) {
        this.Ee = list;
    }

    @Override
    public void run() {
        try {
            Class<? extends C06154_wx> clazz = C06154_wx.rb();
            Constructor<? extends C06154_wx> constructor = clazz.getConstructor(new Class[0]);
            C06154_wx c06154_wx = constructor.newInstance(new Object[0]);
            for (C06110_wF c06110_wF : C06110_wF.settings()) {
                if (c06110_wF == C06110_wF.NONE) continue;
                this.Ee.add(new C05538_lQ.N06911_d(c06110_wF));
                for (C06285_zV.N07683_a n07683_a : c06154_wx.c(c06110_wF)) {
                    if (n07683_a == null || n07683_a.BO() == null || n07683_a.BO().size() <= 0 || n07683_a.BO().get(0).isEmpty()) continue;
                    this.Ee.add(new C05538_lQ.N06911_d(c06110_wF, n07683_a.BO().get(0)));
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }
}

