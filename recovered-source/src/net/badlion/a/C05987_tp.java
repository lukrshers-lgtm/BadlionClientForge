/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C03002_aGH;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C03964_agg;
import net.badlion.a.C05125_db;
import net.badlion.a.C05918_sZ;
import net.badlion.a.C05986_to;

class C05987_tp
implements Runnable {
    final /* synthetic */ C05986_to Oa;

    C05987_tp(C05986_to c05986_to) {
        this.Oa = c05986_to;
    }

    @Override
    public void run() {
        try {
            String string = C05125_db.getInstance().getWrapper().openFileSelector(2);
            C03002_aGH c03002_aGH = (C03002_aGH)C05125_db.iR.fromJson(string, C03002_aGH.class);
            String string2 = c03002_aGH.getError();
            if (string2 != null && (string2.equalsIgnoreCase("failed") || string2.equalsIgnoreCase("declined"))) {
                C03964_agg.LOGGER.warn("Something went wrong trying to select a file: " + string2);
                C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Error", new Object[0])).lN(C01883_LC.b("Error selecting file: {0}", string2)).a(C03056_aHI.N04018_a.ERROR).aC(3000L).byT());
                return;
            }
            C05918_sZ.a(this.Oa.NY).ge(c03002_aGH.getFile());
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Success", new Object[0])).lN(C01883_LC.b("Path Selected.", new Object[0])).a(C03056_aHI.N04018_a.SUCCESS).aC(3000L).byT());
            C05918_sZ.b(this.Oa.NY).DD().Eg().cf(c03002_aGH.getFile());
        }
        catch (Exception exception) {
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Error", new Object[0])).lN(C01883_LC.b("Could not select output path.", new Object[0])).a(C03056_aHI.N04018_a.ERROR).aC(3000L).byT());
        }
    }
}

