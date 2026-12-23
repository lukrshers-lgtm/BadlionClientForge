/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03228_aKV;
import net.badlion.a.C03260_aLA;
import net.badlion.a.C03287_aLb;

public class C03296_aLk
implements C03287_aLb {
    @Override
    public void d(C03228_aKV c03228_aKV) {
        C03287_aLb c03287_aLb = null;
        switch (c03228_aKV.bFe()) {
            case OVERLAY_CTM: {
                c03287_aLb = C03260_aLA.CTM.strategyInstance;
                break;
            }
            case OVERLAY_RANDOM: {
                c03287_aLb = C03260_aLA.RANDOM.strategyInstance;
                break;
            }
            case OVERLAY_REPEAT: {
                c03287_aLb = C03260_aLA.REPEAT.strategyInstance;
                break;
            }
            case OVERLAY_FIXED: {
                c03287_aLb = C03260_aLA.FIXED.strategyInstance;
            }
        }
        if (c03287_aLb == null) {
            return;
        }
        c03287_aLb.d(c03228_aKV);
        c03228_aKV.cMl.a(c03228_aKV);
    }

    @Override
    public boolean isOverlay() {
        return true;
    }
}

