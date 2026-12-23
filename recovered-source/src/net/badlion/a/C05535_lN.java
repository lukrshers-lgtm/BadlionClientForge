/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05535_lN
extends C06223_yM {
    public C05535_lN() {
        Object t = ((C06309_zt)new C06309_zt().bT("lite-editing-popup")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("lite-editing-tutorial-anchor")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("lite-editing-tutorial")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Gui Editing Explained", new Object[0])).bT("lite-editing-tutorial-title"), new C01331_Ah(C01883_LC.b("Mouse 1 - Hold | drag mod(s) or select multiple mods", new Object[0])).bT("lite-editing-tutorial-info"), new C01331_Ah(C01883_LC.b("Mouse 1 - Click | select mod", new Object[0])).bT("lite-editing-tutorial-info"), new C01331_Ah(C01883_LC.b("CTRL + Mouse 1 - Click | select multiple mods", new Object[0])).bT("lite-editing-tutorial-info"), new C01331_Ah(C01883_LC.b("Arrow keys to move selected mod(s) with precision", new Object[0])).bT("lite-editing-tutorial-info"), new C01331_Ah(C01883_LC.b("Select multiple mods to lock them together", new Object[0])).bT("lite-editing-tutorial-info"), new C01331_Ah(C01883_LC.b("Click anywhere to close", new Object[0])).bT("lite-editing-tutorial-info-bottom")})})});
        this.zy().be(true).bf(true);
        this.p((C06310_zu<?>)t);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    @Override
    public boolean p(int n, int n2, int n3) {
        boolean bl = super.p(n, n2, n3);
        if (!bl) {
            this.close();
        }
        return bl;
    }
}

