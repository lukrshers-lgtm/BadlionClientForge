/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C03354_aMp;
import net.badlion.a.C03362_aMx;

public class C03361_aMw {
    public static final C03354_aMp<C03361_aMw> cNy = new C03362_aMx();
    public final List<String> names = new ArrayList<String>();

    public boolean az(C02444_Vh c02444_Vh) {
        String string = c02444_Vh.aaG();
        for (String string2 : this.names) {
            if (!string2.equals(string)) continue;
            return true;
        }
        return false;
    }
}

