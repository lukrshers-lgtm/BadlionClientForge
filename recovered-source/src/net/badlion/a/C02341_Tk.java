/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.util.Map;
import net.badlion.a.C02277_SZ;
import net.badlion.a.C02340_Tj;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C03410_aNs;
import org.jetbrains.annotations.Nullable;

class C02341_Tk
implements C02392_Ui<String> {
    final /* synthetic */ Map.Entry aJS;
    final /* synthetic */ C02340_Tj aJT;

    C02341_Tk(C02340_Tj c02340_Tj, Map.Entry entry) {
        this.aJT = c02340_Tj;
        this.aJS = entry;
    }

    public void dx(@Nullable String string) {
        new C02277_SZ(C02277_SZ.c(this.aJT.aJL), (C02508_Ws)C02277_SZ.d(this.aJT.aJL).get(), (C03410_aNs)this.aJS.getValue(), C02277_SZ.a(this.aJT.aJL));
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.dx((String)object);
    }
}

