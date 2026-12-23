/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.io.Files
 */
package net.badlion.a;

import com.google.common.io.Files;
import java.io.File;
import net.badlion.a.C01673_HE;
import net.badlion.clientcommon.util.C07049_cx;

class C01676_HH
implements C07049_cx<String> {
    final /* synthetic */ C01673_HE ajD;

    C01676_HH(C01673_HE c01673_HE) {
        this.ajD = c01673_HE;
    }

    public void av(String string) {
        if (string.isEmpty()) {
            return;
        }
        try {
            File file = new File(C01673_HE.d(this.ajD).getParent(), string);
            if (file.exists()) {
                return;
            }
            this.ajD.aju.xo().remove(this.ajD);
            Files.move((File)C01673_HE.d(this.ajD), (File)file);
        }
        catch (Exception exception) {
            C01673_HE.qI().error("An error occurred while attemping to rename a folder!", (Throwable)exception);
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

