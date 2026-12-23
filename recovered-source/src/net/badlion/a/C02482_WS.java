/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.EnumSet;
import net.badlion.a.C02489_WZ;

public class C02482_WS {
    private final EnumSet<C02489_WZ> aNq;

    public C02482_WS() {
        this.aNq = EnumSet.noneOf(C02489_WZ.class);
    }

    private C02482_WS(C02482_WS c02482_WS) {
        this.aNq = EnumSet.copyOf(c02482_WS.aNq);
    }

    public void j(char c2) {
        C02489_WZ c02489_WZ = C02489_WZ.getValueByCode(c2);
        if (c02489_WZ == null) {
            return;
        }
        if (!c02489_WZ.isFancyStyling()) {
            this.aNq.clear();
            if (c02489_WZ == C02489_WZ.RESET) {
                return;
            }
        }
        this.aNq.add(c02489_WZ);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        for (C02489_WZ c02489_WZ : this.aNq) {
            if (c02489_WZ == C02489_WZ.RESET) {
                stringBuilder.insert(0, '\u00a7').insert(1, c02489_WZ.getCode());
                continue;
            }
            stringBuilder.append('\u00a7').append(c02489_WZ.getCode());
        }
        return stringBuilder.toString();
    }

    public C02482_WS aiH() {
        return new C02482_WS(this);
    }

    public /* synthetic */ Object clone() {
        return this.aiH();
    }
}

