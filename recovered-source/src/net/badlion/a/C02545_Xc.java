/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;

final class C02545_Xc
implements Function<String, C02555_Xm> {
    C02545_Xc() {
    }

    public C02555_Xm eF(String string) {
        return C02489_WZ.getComponentWithFormattingCodesFromParagraph(string);
    }

    public /* synthetic */ Object apply(Object object) {
        return this.eF((String)object);
    }
}

