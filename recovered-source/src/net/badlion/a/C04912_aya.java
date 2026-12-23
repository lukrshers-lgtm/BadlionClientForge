/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.IOException;
import java.util.Collection;
import java.util.Collections;
import net.badlion.a.C04851_axS;
import net.badlion.a.C04852_axT;
import net.badlion.a.C04853_axU;
import net.badlion.a.C04934_ayw;

public class C04912_aya
extends C04853_axU {
    public C04912_aya(String string) {
        super(string);
    }

    @Override
    public Collection<C04852_axT> bmB() {
        String[] stringArray = this.data.split("\n");
        if (stringArray.length == 0) {
            throw new IOException();
        }
        C04852_axT c04852_axT = new C04852_axT();
        c04852_axT.lc("CSV Import");
        c04852_axT.bmy().b(C04934_ayw.TYPE).setValue(false);
        for (String string : stringArray) {
            String[] stringArray2 = string.split("[, ]");
            if (stringArray2.length != 3) {
                throw new IOException();
            }
            double d2 = Double.parseDouble(stringArray2[0]);
            double d3 = Double.parseDouble(stringArray2[1]);
            double d4 = Double.parseDouble(stringArray2[2]);
            C04851_axS c04851_axS = new C04851_axS();
            c04851_axS.B(d2);
            c04851_axS.C(d3);
            c04851_axS.D(d4);
            c04852_axT.a(c04851_axS);
        }
        return Collections.singletonList(c04852_axT);
    }
}

