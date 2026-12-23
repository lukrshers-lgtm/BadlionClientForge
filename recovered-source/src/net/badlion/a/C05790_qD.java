/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import net.badlion.a.C01299_AB;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05791_qE;
import net.badlion.a.C05792_qF;
import net.badlion.a.C05793_qG;
import net.badlion.a.C05794_qH;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06310_zu;
import org.lwjgl.opengl.GL11;

public class C05790_qD
extends C05794_qH {
    public C05790_qD(C06223_yM c06223_yM) {
        this.b(c06223_yM);
        this.aN(true);
        this.aM(true);
        Object t = ((C01325_Ab)new C01325_Ab().bT("product-popup-main")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("product-popup-header")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("NVIDIA Driver Update", new Object[0])).bT("product-popup-header-text"), new C01299_AB("product").f(new C05791_qE(this))}), ((C01325_Ab)new C01325_Ab().bT("product-popup-content")).d(new C06310_zu[]{(C06310_zu)((C01331_Ah)((C01331_Ah)new C01331_Ah(C01883_LC.b("Please update your NVIDIA drivers to the latest version. As this will fix Minecraft related rendering issues present on older drivers.", new Object[0])).N(true)).aa(600.0f)).t(4.0f, 0.0f), new C01331_Ah(C01883_LC.b("You are on {0}, the latest is 535.98", GL11.glGetString((int)7938))).bT("product-popup-content-text")}), ((C01325_Ab)new C01325_Ab().bT("product-popup-footer")).d(new C06310_zu[]{new C01312_AO("product-submit", C01883_LC.b("Download", new Object[0])).f(new C05792_qF(this)), new C01312_AO("product-skip", C01883_LC.b("Skip", new Object[0])).f(new C05793_qG(this))})});
        this.p((C06310_zu<?>)t);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }
}

