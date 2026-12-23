/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.File;
import java.nio.file.Files;
import net.badlion.a.C05125_db;
import net.badlion.a.C06239_yc;
import net.badlion.clientcommon.main.Launch;

class C05128_de
implements Runnable {
    final /* synthetic */ C05125_db kU;

    C05128_de(C05125_db c05125_db) {
        this.kU = c05125_db;
    }

    @Override
    public void run() {
        try {
            File file;
            String string = Launch.BADLION_PATH;
            if (!string.endsWith("/")) {
                string = string + "/";
            }
            if (!(file = new File(string = string + "native-modules/launcher.node")).isFile()) {
                return;
            }
            long l = Files.size(file.toPath());
            if (l == 15295920L) {
                C06239_yc.Sv = true;
            }
        }
        catch (Exception exception) {
            C05125_db.eR().error("Failed to check launcher node size", (Throwable)exception);
        }
    }
}

