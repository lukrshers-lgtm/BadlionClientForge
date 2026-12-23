/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.File;
import net.badlion.a.C01343_At;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C05125_db;
import net.badlion.a.C06121_wQ;

class C06128_wX
implements C01343_At.N02094_a {
    final /* synthetic */ C06121_wQ RF;

    C06128_wX(C06121_wQ c06121_wQ) {
        this.RF = c06121_wQ;
    }

    @Override
    public void onClick() {
        if (C05125_db.getInstance().fa().bpa().get()) {
            return;
        }
        String string = C06121_wQ.c(this.RF).Eg().DU();
        if (string == null || string.trim().isEmpty()) {
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Error", new Object[0])).lN(C01883_LC.b("Please enter a name when uploading a skin.", new Object[0])).a(C03056_aHI.N04018_a.ERROR).aC(3000L).byT());
            return;
        }
        if ((string = string.trim()).length() > 32) {
            string = string.substring(0, 32);
        }
        try {
            C05125_db.getInstance().fa().c(string, new File(C06121_wQ.a(this.RF).DD().Eg().DU()));
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }
}

