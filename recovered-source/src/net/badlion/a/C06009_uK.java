/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C01299_AB;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01660_Gs;
import net.badlion.a.C05125_db;
import net.badlion.a.C06010_uL;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06310_zu;

public class C06009_uK
extends C06223_yM {
    public C06009_uK(List<String> list) {
        C01660_Gs c01660_Gs = (C01660_Gs)new C01660_Gs().bT("resource-pack-preview-menu-image");
        c01660_Gs.Fa().y((C06310_zu<?>)new C01299_AB("resource-pack-preview-menu").f(new C06010_uL(this)));
        c01660_Gs.p(list);
        Object t = ((C01325_Ab)new C01325_Ab().bT("resource-pack-preview-menu")).y(c01660_Gs);
        this.p((C06310_zu<?>)t);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }
}

