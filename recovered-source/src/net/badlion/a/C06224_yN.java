/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Set;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05823_qk;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06239_yc;
import net.badlion.a.C06310_zu;

class C06224_yN
implements Runnable {
    final /* synthetic */ Set Uo;
    final /* synthetic */ C06223_yM Up;

    C06224_yN(C06223_yM c06223_yM, Set set) {
        this.Up = c06223_yM;
        this.Uo = set;
    }

    @Override
    public void run() {
        if (C05125_db.minecraft.kA() == null) {
            C05125_db.getInstance().fI().l(C06239_yc.class);
        } else {
            C05125_db.getInstance().fI().zW();
        }
        C05125_db.getInstance().fI().a((C06223_yM)new C05823_qk(C01883_LC.b("Something is broken!", new Object[0]), C01883_LC.b("A developer made a mistake and this menu isn't openable!", new Object[0]), C01883_LC.b("Confirm", new Object[0]), null, null), true);
        for (C06310_zu c06310_zu : this.Uo) {
            StringBuilder stringBuilder = new StringBuilder();
            for (String string : c06310_zu.getClasses()) {
                stringBuilder.append(string).append(" ");
            }
            C06223_yM.access$000().error("Element: " + c06310_zu.getClass().getSimpleName() + " is stuck in state: " + c06310_zu.ns().name() + " with classes: " + stringBuilder);
        }
    }
}

