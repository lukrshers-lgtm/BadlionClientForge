/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.io.FileUtils
 */
package net.badlion.a;

import java.io.File;
import net.badlion.a.C01428_CY;
import net.badlion.a.C01483_Da;
import net.badlion.a.C01670_HB;
import net.badlion.a.C02475_WL;
import net.badlion.a.C06018_uT;
import org.apache.commons.io.FileUtils;

class C06089_vl
implements C01428_CY.N02183_a {
    final /* synthetic */ C06018_uT PZ;

    C06089_vl(C06018_uT c06018_uT) {
        this.PZ = c06018_uT;
    }

    @Override
    public boolean onMove(C01483_Da c01483_Da, C01483_Da c01483_Da2, C01428_CY c01428_CY) {
        C02475_WL c02475_WL = ((C01670_HB)c01483_Da.BP()).FT();
        if (C06018_uT.b(this.PZ).equals(c01428_CY)) {
            File file;
            if (c02475_WL.getResourcePackFile() != null && !(file = new File(this.PZ.PK, c02475_WL.getResourcePackFile().getName())).equals(c02475_WL.getResourcePackFile())) {
                try {
                    if (c02475_WL.getResourcePackFile().isDirectory()) {
                        FileUtils.moveDirectory((File)c02475_WL.getResourcePackFile(), (File)file);
                    } else {
                        FileUtils.moveFile((File)c02475_WL.getResourcePackFile(), (File)file);
                    }
                    C06018_uT.c(this.PZ);
                }
                catch (Exception exception) {
                    C06018_uT.access$500().error("An error occurred while attempting to move a resource pack!", (Throwable)exception);
                }
            }
            this.PZ.a(c02475_WL, -1);
        } else {
            C06018_uT.d(this.PZ).remove(c02475_WL.aiy());
            int n = 0;
            if (c01483_Da2 != null) {
                n = C06018_uT.d(this.PZ).indexOf(((C01670_HB)c01483_Da2.BP()).FT().aiy()) + 1;
            }
            C06018_uT.d(this.PZ).add(n, c02475_WL.aiy());
        }
        return true;
    }
}

