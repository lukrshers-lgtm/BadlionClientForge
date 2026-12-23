/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.List;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05798_qL;
import net.badlion.a.C05823_qk;
import net.badlion.a.C06310_zu;

public class C05797_qK
extends C05823_qk {
    public C05797_qK() {
        super(C01883_LC.b("Upgrade Today!", new Object[0]), C01883_LC.b("Come check out the store and see what being a member of Badlion's Premium is all about!", new Object[0]), C01883_LC.b("Purchase", new Object[0]), C01883_LC.b("Cancel", new Object[0]), new C05798_qL());
    }

    @Override
    protected List<C06310_zu<?>> h(String string, String string2) {
        return Arrays.asList(((C01328_Ae)new C01328_Ae(C05272_gP.zK).bT("premium-popup-banner")).bx(true), ((C01331_Ah)new C01331_Ah(string2).bT("popup-menu-label")).bT(string + "-popup-menu-label"));
    }
}

