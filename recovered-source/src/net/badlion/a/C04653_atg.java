/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C01883_LC;
import net.badlion.a.C04593_asZ;
import net.badlion.a.C04647_ata$N05913_a;
import net.badlion.a.C06273_zJ;

class C04653_atg
implements C06273_zJ.N07670_b {
    final /* synthetic */ C06273_zJ.N07670_b bYy;
    final /* synthetic */ C04593_asZ bYt;
    final /* synthetic */ C04647_ata$N05913_a bYw;

    C04653_atg(C04647_ata$N05913_a c04647_ata$N05913_a, C06273_zJ.N07670_b n07670_b, C04593_asZ c04593_asZ) {
        this.bYw = c04647_ata$N05913_a;
        this.bYy = n07670_b;
        this.bYt = c04593_asZ;
    }

    @Override
    public List<String> get() {
        List list = (List)this.bYy.get();
        list.add("");
        int n = this.bYt.aSl();
        list.add(C01883_LC.b("Current Durability: {0}", n));
        list.add(C01883_LC.b("Right Click to set Minimum Durability", new Object[0]));
        return list;
    }
}

