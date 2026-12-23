/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01570_FH;
import net.badlion.a.C01764_Iq;
import net.badlion.a.C01769_Iv;
import net.badlion.clientcommon.util.C07049_cx;

class C01572_FJ
implements C07049_cx<String> {
    final /* synthetic */ C01769_Iv agF;
    final /* synthetic */ C01570_FH agG;

    C01572_FJ(C01570_FH c01570_FH, C01769_Iv c01769_Iv) {
        this.agG = c01570_FH;
        this.agF = c01769_Iv;
    }

    public void av(String string) {
        if (!string.isEmpty()) {
            try {
                float f = Float.parseFloat(string);
                this.agF.aO(f);
                this.agF.Go().slide((C01764_Iq)((Object)this.agF), f);
            }
            catch (Exception exception) {
                // empty catch block
            }
            if (this.agF.Gv() != null) {
                this.agF.Gv().ck(this.agG.a(this.agF));
            }
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

