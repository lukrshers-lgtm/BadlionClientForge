/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02277_SZ;
import net.badlion.a.C02342_Tl;
import net.badlion.a.C02396_Um;
import org.jetbrains.annotations.Nullable;

class C02344_Tn
implements C02396_Um<String> {
    final /* synthetic */ C02342_Tl aJW;

    C02344_Tn(C02342_Tl c02342_Tl) {
        this.aJW = c02342_Tl;
    }

    @Override
    public String format(@Nullable String string) {
        return "Profile: " + C02277_SZ.a(this.aJW.aJL, "profile." + string, string, this.aJW.aHH);
    }
}

