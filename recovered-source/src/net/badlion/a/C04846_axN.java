/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.Collections;
import java.util.List;
import net.badlion.a.C02454_Vr;
import net.badlion.a.C04937_ayz;
import net.badlion.a.C05125_db;
import net.badlion.a.C06223_yM;
import org.jetbrains.annotations.NotNull;

public class C04846_axN
implements C02454_Vr.N03326_a {
    @Override
    public String getCommandName() {
        return "blcparsedwp";
    }

    @Override
    public int abL() {
        return 0;
    }

    @Override
    public String abM() {
        return "";
    }

    @Override
    public List<String> abN() {
        return Collections.emptyList();
    }

    @Override
    public void i(String[] stringArray) {
        try {
            double d2 = Double.parseDouble(stringArray[0]);
            double d3 = Double.parseDouble(stringArray[1]);
            double d4 = Double.parseDouble(stringArray[2]);
            C05125_db.getInstance().fI().o(C04937_ayz.class);
            C05125_db.getInstance().fI().a((C06223_yM)new C04937_ayz(d2, d3, d4), true);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    @Override
    @NotNull
    public List<String> j(String[] stringArray) {
        return Collections.emptyList();
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}

