/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import net.badlion.a.C02555_Xm;

class C02558_Xp
implements C02555_Xm.N03442_b {
    final /* synthetic */ char aNP;
    final /* synthetic */ char aNQ;
    final /* synthetic */ C02555_Xm aNL;

    C02558_Xp(C02555_Xm c02555_Xm, char c, char c2) {
        this.aNL = c02555_Xm;
        this.aNP = c;
        this.aNQ = c2;
    }

    @Override
    public List<C02555_Xm.N03441_a> apply(C02555_Xm.N03441_a n03441_a) {
        if (n03441_a.text != null && Objects.equals(Character.valueOf(n03441_a.text.charAt(0)), Character.valueOf(this.aNP))) {
            n03441_a.text = this.aNQ == '\u0000' ? null : Character.toString(this.aNQ);
        }
        return Collections.singletonList(n03441_a);
    }
}

