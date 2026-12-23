/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.Reader;
import java.util.Map;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06885_A;
import net.badlion.clientcommon.util.C06888_C;
import net.badlion.clientcommon.util.C06889_D;
import net.badlion.clientcommon.util.C07049_cx;
import net.badlion.clientcommon.util.C07068_t;
import net.badlion.clientcommon.util.C07072_x;

final class C06887_B
implements C07049_cx<C07068_t.N08665_a> {
    C06887_B() {
    }

    public void a(C07068_t.N08665_a n08665_a) {
        String string = n08665_a.getContent();
        if (n08665_a.isSuccess() && !string.isEmpty() && !string.startsWith("<?xml")) {
            C06885_A.B((Map)C05125_db.iR.fromJson(string, new C06888_C(this).getType()));
            return;
        }
        C06885_A.eR().error("An error occurred while trying to load the remote biome colors file! Falling back on local data.");
        InputStream inputStream = C07072_x.getResourceAsStream("blc/biomecolors.json");
        BufferedReader bufferedReader = C07072_x.j(inputStream);
        try {
            C06885_A.B((Map)C05125_db.iR.fromJson((Reader)bufferedReader, new C06889_D(this).getType()));
        }
        catch (Exception exception) {
            C06885_A.eR().error("An error occurred while trying to fall back on the local biome colors file!", (Throwable)exception);
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.a((C07068_t.N08665_a)object);
    }
}

