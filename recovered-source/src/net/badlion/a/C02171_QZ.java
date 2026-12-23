/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.util.concurrent.atomic.AtomicReference;
import net.badlion.a.C02169_QX;
import net.badlion.a.C02225_Ra;
import net.badlion.a.C02283_Sf;
import net.badlion.a.C02391_Uh;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C05125_db;
import org.jetbrains.annotations.Nullable;

class C02171_QZ
implements C02392_Ui<String> {
    final /* synthetic */ C02283_Sf aIj;
    final /* synthetic */ AtomicReference aIk;
    final /* synthetic */ C02391_Uh aHH;
    final /* synthetic */ C02169_QX aIi;

    C02171_QZ(C02169_QX c02169_QX, C02283_Sf c02283_Sf, AtomicReference atomicReference, C02391_Uh c02391_Uh) {
        this.aIi = c02169_QX;
        this.aIj = c02283_Sf;
        this.aIk = atomicReference;
        this.aHH = c02391_Uh;
    }

    public void dx(@Nullable String string) {
        C05125_db.minecraft.getGameSettings().agp();
        C02508_Ws c02508_Ws = C05125_db.jd.a(new C02225_Ra(this), this.aHH.translate("of.message.other.reset", new Object[0]), "");
        C05125_db.minecraft.k(c02508_Ws);
    }

    @Override
    public /* synthetic */ void onChange(@Nullable Object object) {
        this.dx((String)object);
    }
}

