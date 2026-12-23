/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.List;
import java.util.zip.GZIPInputStream;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C04852_axT;
import net.badlion.a.C04853_axU;
import net.badlion.a.C04919_ayh;
import net.badlion.a.C05125_db;

public class C04917_ayf
extends C04853_axU {
    public C04917_ayf(String string) {
        super(string);
    }

    @Override
    protected Collection<C04852_axT> bmB() {
        Object object;
        if (!this.data.startsWith("<Skytils-Waypoint-Data>(V1):")) {
            throw new IOException();
        }
        String string = this.data.replaceFirst("<Skytils-Waypoint-Data>\\(V1\\):", "");
        byte[] byArray = Base64.getDecoder().decode(string);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Object object2 = new GZIPInputStream(new ByteArrayInputStream(byArray));
        Object object3 = null;
        try {
            int n;
            object = new byte[1024];
            while ((n = ((FilterInputStream)object2).read((byte[])object)) > 0) {
                byteArrayOutputStream.write((byte[])object, 0, n);
            }
        }
        catch (Throwable throwable) {
            object3 = throwable;
            throw throwable;
        }
        finally {
            if (object2 != null) {
                if (object3 != null) {
                    try {
                        ((GZIPInputStream)object2).close();
                    }
                    catch (Throwable throwable) {
                        ((Throwable)object3).addSuppressed(throwable);
                    }
                } else {
                    ((GZIPInputStream)object2).close();
                }
            }
        }
        object2 = byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
        object3 = (N06230_a)C05125_db.iR.fromJson((String)object2, N06230_a.class);
        object = new ArrayList();
        for (C04919_ayh c04919_ayh : ((N06230_a)object3).categories) {
            object.add(c04919_ayh.bmK());
        }
        return object;
    }

    @C02744_aBO
    private static class N06230_a {
        public List<C04919_ayh> categories;

        private N06230_a() {
        }
    }
}

