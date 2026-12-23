/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.io.File;
import java.util.zip.Adler32;

public class C06953_am {
    public static long y(File file) {
        if (!file.isDirectory()) {
            return 0L;
        }
        Adler32 adler32 = new Adler32();
        StringBuilder stringBuilder = new StringBuilder();
        C06953_am.a(adler32, stringBuilder, file);
        adler32.reset();
        adler32.update(stringBuilder.toString().getBytes());
        return adler32.getValue();
    }

    private static void a(Adler32 adler32, StringBuilder stringBuilder, File file) {
        if (!file.exists() || file.listFiles() == null) {
            return;
        }
        for (File file2 : file.listFiles()) {
            String string;
            if (file2.isFile()) {
                string = file2.getName() + ':' + file2.lastModified();
                adler32.reset();
                adler32.update(string.getBytes());
                stringBuilder.append(adler32.getValue());
                continue;
            }
            if (file2.isDirectory() && !new File(file2, "pack.mcmeta").exists()) {
                C06953_am.a(adler32, stringBuilder, file2);
                continue;
            }
            if (!file2.isDirectory()) continue;
            string = file2.getName() + ':' + file2.lastModified();
            adler32.reset();
            adler32.update(string.getBytes());
            stringBuilder.append(adler32.getValue());
        }
    }
}

