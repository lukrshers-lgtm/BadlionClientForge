/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Locale;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C03654_aao;
import net.badlion.a.C03837_aeL;
import net.badlion.clientcommon.util.C06937_aW;
import net.badlion.clientcommon.util.C07049_cx;

class C03655_aap
implements C07049_cx<String> {
    final /* synthetic */ C03837_aeL aSZ;
    final /* synthetic */ C03654_aao aTa;

    C03655_aap(C03654_aao c03654_aao, C03837_aeL c03837_aeL) {
        this.aTa = c03654_aao;
        this.aSZ = c03837_aeL;
    }

    public void av(String string) {
        try {
            String string2 = string.replace(" ", "_");
            C02444_Vh c02444_Vh = C06937_aW.H(string2.toLowerCase(Locale.ROOT), 0);
            if (!c02444_Vh.isEmpty()) {
                this.aSZ.w(c02444_Vh);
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

