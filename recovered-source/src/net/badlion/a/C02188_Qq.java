/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02184_Qm;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C05125_db;
import org.jetbrains.annotations.Nullable;

class C02188_Qq
implements C02392_Ui<String> {
    final /* synthetic */ String[] aHI;
    final /* synthetic */ C02184_Qm aHF;

    C02188_Qq(C02184_Qm c02184_Qm, String[] stringArray) {
        this.aHF = c02184_Qm;
        this.aHI = stringArray;
    }

    public void dx(@Nullable String string) {
        for (int i = 0; i < this.aHI.length; ++i) {
            if (!this.aHI[i].equals(string)) continue;
            C05125_db.minecraft.getGameSettings().dx(i);
            break;
        }
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.dx((String)object);
    }
}

