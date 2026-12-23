/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02454_Vr;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C04607_asn;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06942_ab;
import org.jetbrains.annotations.NotNull;

public class C04060_aiW
implements C02454_Vr.N03326_a {
    @Override
    public String getCommandName() {
        return "blccalc";
    }

    @Override
    public int abL() {
        return 0;
    }

    @Override
    public String abM() {
        return "/" + this.getCommandName();
    }

    @Override
    public List<String> abN() {
        return new ArrayList<String>();
    }

    @Override
    public void i(String[] stringArray) {
        StringBuilder stringBuilder = new StringBuilder();
        for (String string : stringArray) {
            if (stringBuilder.length() != 0) {
                stringBuilder.append(" ");
            }
            stringBuilder.append(string);
        }
        String string = stringBuilder.toString();
        String string2 = C04607_asn.aq(C04607_asn.jX(string));
        C02555_Xm c02555_Xm = C06942_ab.a(C01883_LC.b((Object)((Object)C02489_WZ.AQUA) + "[BLC] " + (Object)((Object)C02489_WZ.WHITE) + string + (Object)((Object)C02489_WZ.GRAY) + " = " + (Object)((Object)C02489_WZ.WHITE) + string2, new Object[0]), C02489_WZ.WHITE);
        C05125_db.minecraft.UQ().f(c02555_Xm);
    }

    @Override
    @NotNull
    public List<String> j(String[] stringArray) {
        return new ArrayList<String>();
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}

