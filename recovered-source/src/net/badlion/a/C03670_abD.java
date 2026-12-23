/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Locale;
import net.badlion.a.C02442_Vf;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C03669_abC;
import net.badlion.a.C03710_abr;
import net.badlion.a.C03710_abr$N04802_a;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06937_aW;
import net.badlion.clientcommon.util.C07049_cx;

class C03670_abD
implements C07049_cx<String> {
    final /* synthetic */ C03710_abr$N04802_a aUV;
    final /* synthetic */ C03669_abC aUW;

    C03670_abD(C03669_abC c03669_abC, C03710_abr$N04802_a c03710_abr$N04802_a) {
        this.aUW = c03669_abC;
        this.aUV = c03710_abr$N04802_a;
    }

    public void av(String string) {
        try {
            String string2;
            String string3;
            C02442_Vf c02442_Vf;
            String string4 = string.toLowerCase(Locale.ROOT).replace(" ", "_");
            C02444_Vh c02444_Vh = C06937_aW.H(string4, 0);
            if (c02444_Vh.isEmpty() && (c02444_Vh = C06937_aW.H(string4 = C03710_abr.a(this.aUW.aUU, string4), 0)).isEmpty()) {
                c02444_Vh = C05125_db.minecraft.UX().c(string4, 1, 0);
            }
            if (!c02444_Vh.isEmpty() && (c02442_Vf = c02444_Vh.kC()) != null && c02442_Vf.aaq() != 0 && !(string3 = this.aUV.aqM()).equals(string2 = C03710_abr.a(this.aUW.aUU, c02444_Vh))) {
                this.aUV.fp(string2);
                this.aUW.aUU.refreshSettingsPage();
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

