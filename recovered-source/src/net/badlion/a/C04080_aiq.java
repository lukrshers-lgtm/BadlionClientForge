/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.InputStream;
import java.io.OutputStream;
import net.badlion.a.C03934_agC;
import net.badlion.a.C04068_aie;
import net.badlion.a.C04081_air;
import net.badlion.a.C05125_db;

public class C04080_aiq {
    public static int readInt(InputStream inputStream) {
        int n;
        int n2;
        int n3;
        int n4 = inputStream.read();
        if ((n4 | (n3 = inputStream.read()) | (n2 = inputStream.read()) | (n = inputStream.read())) < 0) {
            return -1;
        }
        return n4 << 24 | n3 << 16 | n2 << 8 | n;
    }

    public static void a(OutputStream outputStream, int n) {
        outputStream.write(n >>> 24 & 0xFF);
        outputStream.write(n >>> 16 & 0xFF);
        outputStream.write(n >>> 8 & 0xFF);
        outputStream.write(n & 0xFF);
    }

    public static boolean j(Object[] objectArray) {
        for (Object object : objectArray) {
            if (object == null) continue;
            return false;
        }
        return true;
    }

    public static long b(long l, long l2, long l3) {
        if (l > l3) {
            return l3;
        }
        if (l < l2) {
            return l2;
        }
        return l;
    }

    public static InputStream g(InputStream inputStream) {
        return new C04081_air(inputStream);
    }

    public static void a(InputStream inputStream, OutputStream outputStream) {
        int n;
        byte[] byArray = new byte[1024];
        while ((n = inputStream.read(byArray)) > -1) {
            outputStream.write(byArray, 0, n);
        }
        inputStream.close();
    }

    public static void aCu() {
        C03934_agC c03934_agC = C05125_db.getInstance().getWrapper().getActiveModProfile().getReplay().azo();
        C04068_aie c04068_aie = C05125_db.getInstance().getWrapper().getActiveModProfile().getReplay().azp();
        if (c04068_aie != null && c03934_agC != null && c04068_aie.isRecording()) {
            int n = c03934_agC.frames;
            int n2 = n % c03934_agC.bdT;
            C05125_db.minecraft.US().cw((float)n2 / (float)c03934_agC.bdT);
        }
    }

    public static float cW(float f2) {
        C03934_agC c03934_agC = C05125_db.getInstance().getWrapper().getActiveModProfile().getReplay().azo();
        C04068_aie c04068_aie = C05125_db.getInstance().getWrapper().getActiveModProfile().getReplay().azp();
        if (c04068_aie != null && c03934_agC != null && c04068_aie.isRecording()) {
            int n = c03934_agC.frames;
            int n2 = n % c03934_agC.bdT;
            return (float)n2 / (float)c03934_agC.bdT;
        }
        return f2;
    }
}

