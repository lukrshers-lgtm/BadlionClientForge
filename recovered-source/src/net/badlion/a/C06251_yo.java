/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06252_yp;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C06251_yo
extends C06223_yM {
    public C06251_yo() {
        this.aI(false);
        this.aN(true);
        this.aM(true);
        this.c(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("unsupported-menu")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("unsupported-menu-container")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Important Notice!", new Object[0])).bT("unsupported-menu-title"), new C01331_Ah(C01883_LC.b("This version of the launcher is no longer supported.", new Object[0])).bT("unsupported-menu-text"), new C01331_Ah(C01883_LC.b("Please download the launcher again from our website and install the client again.", new Object[0])).bT("unsupported-menu-text"), new C01331_Ah(C01883_LC.b("This process will not reset your settings and is required to continue playing!", new Object[0])).bT("unsupported-menu-text"), ((C01312_AO)new C01312_AO(C01883_LC.b("Download Launcher", new Object[0])).bT("unsupported-menu-button")).f(new C06252_yp(this))})})});
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }
}

