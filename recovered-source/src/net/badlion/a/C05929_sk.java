/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.File;
import java.io.IOException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import net.badlion.a.C05925_sg;
import net.badlion.clientcommon.util.C07049_cx;

class C05929_sk
implements C07049_cx<String> {
    final /* synthetic */ C05925_sg MT;

    C05929_sk(C05925_sg c05925_sg) {
        this.MT = c05925_sg;
    }

    public void av(String string) {
        if (string.isEmpty()) {
            return;
        }
        C05925_sg.N07312_a n07312_a = C05925_sg.a(this.MT);
        if (!string.endsWith(".mcpr")) {
            string = string + ".mcpr";
        }
        if (n07312_a != null) {
            try {
                File file = new File(n07312_a.file.getParentFile(), string);
                if (file.exists()) {
                    String[] stringArray = string.split(".mcpr");
                    int n = 0;
                    while ((file = new File(n07312_a.file.getParentFile(), stringArray[0] + " (" + ++n + ").mcpr")).exists()) {
                    }
                }
                n07312_a.file = Files.move(n07312_a.file.toPath(), file.toPath(), new CopyOption[0]).toFile();
                C05925_sg.a(this.MT, true);
            }
            catch (IOException iOException) {
                C05925_sg.qI().error("Failed to move file {}", (Object)n07312_a);
            }
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

