/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02108_PP;
import net.badlion.a.C02201_RC;
import net.badlion.a.C02396_Um;
import org.jetbrains.annotations.Nullable;

class C02222_RX
implements C02396_Um<Integer> {
    final /* synthetic */ String aIP;
    final /* synthetic */ C02201_RC aIO;

    C02222_RX(C02201_RC c02201_RC, String string) {
        this.aIO = c02201_RC;
        this.aIP = string;
    }

    public String i(@Nullable Integer n) {
        String string;
        switch (n) {
            case 1: {
                string = C02108_PP.aGB.translate("options.graphics.fast", new Object[0]);
                break;
            }
            case 2: {
                string = C02108_PP.aGB.translate("options.graphics.fancy", new Object[0]);
                break;
            }
            default: {
                string = C02108_PP.aGB.translate("options.off", new Object[0]);
            }
        }
        return C02108_PP.aGB.c(C02108_PP.aGB.translate(this.aIP, new Object[0]), string);
    }

    @Override
    public /* synthetic */ String format(@Nullable Object object) {
        return this.i((Integer)object);
    }
}

