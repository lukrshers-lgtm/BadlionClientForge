/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C03002_aGH;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C05125_db;
import net.badlion.a.C06121_wQ;
import net.badlion.a.C06123_wS;

class C06124_wT
implements Runnable {
    final /* synthetic */ C06123_wS RG;

    C06124_wT(C06123_wS c06123_wS) {
        this.RG = c06123_wS;
    }

    @Override
    public void run() {
        try {
            String string = C05125_db.getInstance().getWrapper().openFileSelector(0);
            C03002_aGH c03002_aGH = (C03002_aGH)C05125_db.iR.fromJson(string, C03002_aGH.class);
            String string2 = c03002_aGH.getError();
            if (string2 != null && (string2.equalsIgnoreCase("failed") || string2.equalsIgnoreCase("declined"))) {
                C06121_wQ.access$000().warn("Something went wrong trying to select a file: " + string2);
                C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Error", new Object[0])).lN(C01883_LC.b("Error selecting file: {0}", string2)).a(C03056_aHI.N04018_a.ERROR).aC(3000L).byT());
                return;
            }
            C06121_wQ.a(this.RG.RF).DD().Eg().cf(c03002_aGH.getFile());
        }
        catch (Exception exception) {
            C06121_wQ.access$000().warn("Something went wrong selecting a file! " + exception.getMessage(), (Throwable)exception);
        }
    }
}

