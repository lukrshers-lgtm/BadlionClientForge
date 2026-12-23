/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02454_Vr;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C03704_abl;
import net.badlion.a.C03851_aeZ;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06942_ab;
import org.jetbrains.annotations.NotNull;

public class C03850_aeY
implements C02454_Vr.N03326_a {
    public final C03704_abl nameHistory;

    public C03850_aeY(C03704_abl c03704_abl) {
        this.nameHistory = c03704_abl;
    }

    @Override
    public String getCommandName() {
        return "namehistory";
    }

    @Override
    public int abL() {
        return 0;
    }

    @Override
    public String abM() {
        return C01883_LC.b("{0} <Player Name>", "/" + this.getCommandName());
    }

    @Override
    public List<String> abN() {
        return Arrays.asList("namehist", "nickhist", "nh");
    }

    @Override
    public void i(String[] stringArray) {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (stringArray.length == 0) {
            C02555_Xm c02555_Xm = C06942_ab.a(C01883_LC.b("Usage: {0}", this.abM()), C02489_WZ.RED);
            c02374_UQ.f(c02555_Xm);
            C02555_Xm c02555_Xm2 = C06942_ab.a(C01883_LC.b("Aliases: {0}", this.abN().toString().replace("[", "").replace("]", "")), C02489_WZ.RED);
            c02374_UQ.f(c02555_Xm2);
            return;
        }
        C05125_db.jp.l(new C03851_aeZ(this, stringArray));
    }

    @Override
    @NotNull
    public List<String> j(String[] stringArray) {
        return Collections.emptyList();
    }

    @Override
    public boolean isEnabled() {
        return this.nameHistory.isEnabled() && this.nameHistory.aqS().getValue() != false;
    }
}

