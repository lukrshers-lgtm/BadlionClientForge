/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01733_IL;
import net.badlion.a.C01871_Kr;
import net.badlion.a.C05125_db;
import net.badlion.a.C05149_dz;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06227_yQ;

public class C06256_yt
extends C06223_yM {
    public C06256_yt(String string) {
        this.g(C06227_yQ.Aj());
        C01733_IL c01733_IL = (C01733_IL)new C01733_IL("http://blcinternal/tutorial.html").a(new C01871_Kr(true, 1.0f), new C01871_Kr(false, 1.0f));
        c01733_IL.a(new C05149_dz(string));
        this.p(c01733_IL);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }
}

