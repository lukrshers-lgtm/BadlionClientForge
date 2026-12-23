/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02184_Qm;
import net.badlion.a.C02396_Um;
import org.jetbrains.annotations.Nullable;

class C02185_Qn
implements C02396_Um<Integer> {
    final /* synthetic */ C02184_Qm.N03036_a aHE;
    final /* synthetic */ C02184_Qm aHF;

    C02185_Qn(C02184_Qm c02184_Qm, C02184_Qm.N03036_a n03036_a) {
        this.aHF = c02184_Qm;
        this.aHE = n03036_a;
    }

    public String i(@Nullable Integer n) {
        int n2 = n == null ? 0 : n;
        return (Object)((Object)this.aHE) + ": " + this.aHE.getSettings()[n2];
    }

    @Override
    public /* synthetic */ String format(@Nullable Object object) {
        return this.i((Integer)object);
    }
}

