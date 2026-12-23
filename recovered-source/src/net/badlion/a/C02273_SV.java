/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02271_ST;
import net.badlion.a.C02396_Um;
import org.jetbrains.annotations.Nullable;

class C02273_SV
implements C02396_Um<Float> {
    final /* synthetic */ C02396_Um aJE;
    final /* synthetic */ String aJF;
    final /* synthetic */ C02271_ST aJD;

    C02273_SV(C02271_ST c02271_ST, C02396_Um c02396_Um, String string) {
        this.aJD = c02271_ST;
        this.aJE = c02396_Um;
        this.aJF = string;
    }

    public String b(@Nullable Float f) {
        if (this.aJE != null) {
            return this.aJE.format(f);
        }
        return this.aJF.toString() + ": " + f;
    }

    @Override
    public /* synthetic */ String format(@Nullable Object object) {
        return this.b((Float)object);
    }
}

