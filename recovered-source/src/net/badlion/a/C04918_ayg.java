/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02744_aBO;
import net.badlion.a.C04851_axS;

@C02744_aBO
public class C04918_ayg {
    private boolean enabled = true;
    private String island;
    private String name;
    private Integer x;
    private Integer y;
    private Integer z;

    public C04851_axS bmI() {
        C04851_axS c04851_axS = new C04851_axS();
        c04851_axS.setName(this.name);
        c04851_axS.setEnabled(this.enabled);
        c04851_axS.B(this.x.intValue());
        c04851_axS.C(this.y.intValue());
        c04851_axS.D(this.z.intValue());
        return c04851_axS;
    }

    public String bmJ() {
        return this.island;
    }
}

