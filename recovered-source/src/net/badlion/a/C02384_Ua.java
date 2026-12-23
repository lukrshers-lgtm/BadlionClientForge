/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C02108_PP;
import net.badlion.a.C02321_TQ;
import net.badlion.a.C02322_TR;

final class C02384_Ua
implements C02322_TR {
    C02384_Ua() {
    }

    @Override
    public boolean b(List<C02321_TQ> list, int n) {
        C02321_TQ c02321_TQ = list.get(n);
        if (c02321_TQ.text != null && c02321_TQ.aKv == C02321_TQ.N03179_a.SLIDER) {
            return c02321_TQ.text.startsWith(C02108_PP.aGB.translate("options.chat.width", new Object[0])) && c02321_TQ.text.contains(": ");
        }
        return false;
    }
}

