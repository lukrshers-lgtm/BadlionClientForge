/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02744_aBO;
import org.apache.commons.lang3.mutable.MutableInt;

@C02744_aBO
public class C05105_dH {
    private N06446_a colorMode = N06446_a.TRANSPARENT;
    private final MutableInt fontSize = new MutableInt(22);

    public void a(N06446_a n06446_a) {
        this.colorMode = n06446_a;
    }

    public N06446_a iO() {
        return this.colorMode;
    }

    public MutableInt iP() {
        return this.fontSize;
    }

    public static enum N06446_a {
        TRANSPARENT(C01883_LC.cW("Transparent")),
        DARK(C01883_LC.cW("Dark")),
        LIGHT(C01883_LC.cW("Light"));

        private String name;

        private N06446_a(String string2) {
            this.name = string2;
        }

        public String getName() {
            return C01883_LC.translate(this.name, new Object[0]);
        }
    }
}

