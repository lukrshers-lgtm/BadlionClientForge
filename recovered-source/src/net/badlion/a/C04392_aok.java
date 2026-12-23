/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.io.DataInputStream;
import java.io.EOFException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C04393_aol;
import net.badlion.a.C04394_aom;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C04392_aok {
    private static final Logger LOGGER = LogManager.getLogger(C04392_aok.class);
    private static final int[] bDJ = new int[]{3, 2, 4, 1, 5, 0, 6};
    private static final Map<Long, Integer> bDK = C04392_aok.aRh();
    private static final int bDL = 7;
    private final int[][] bDM = C04392_aok.ge(86);
    private int bDN;
    private final C04393_aol[] bDO = C04392_aok.gf(43);
    private int bDP;
    private final C04394_aom bDQ = new C04394_aom(10000000);

    public int b(C04393_aol c04393_aol) {
        for (int i = 0; i < 7; ++i) {
            if (!c04393_aol.gi(i)) continue;
            return i;
        }
        C04393_aol c04393_aol2 = new C04393_aol();
        c04393_aol2.e(c04393_aol);
        c04393_aol2.aRi();
        for (int i = 0; i < 7; ++i) {
            if (!c04393_aol2.gi(i)) continue;
            return i;
        }
        return this.c(c04393_aol);
    }

    private int c(C04393_aol c04393_aol) {
        int n = 0;
        int n2 = Integer.MIN_VALUE;
        C04393_aol c04393_aol2 = new C04393_aol();
        for (int i = 0; i < 7; ++i) {
            if (!c04393_aol.gg(i)) continue;
            c04393_aol2.e(c04393_aol);
            c04393_aol2.gh(i);
            int n3 = -this.d(c04393_aol2);
            if (n3 <= n2) continue;
            n2 = n3;
            n = i;
        }
        return n;
    }

    public int d(C04393_aol c04393_aol) {
        return this.a(c04393_aol, Integer.MAX_VALUE);
    }

    public int a(C04393_aol c04393_aol, int n) {
        if (c04393_aol.aRm()) {
            return (43 - c04393_aol.aRk()) / 2;
        }
        int n2 = -(42 - c04393_aol.aRk()) / 2;
        int n3 = (43 - c04393_aol.aRk()) / 2;
        while (n2 < n3) {
            int n4 = n2 + (n3 - n2) / 2;
            if (n4 <= 0 && n2 / 2 < n4) {
                n4 = n2 / 2;
            } else if (n4 >= 0 && n3 / 2 > n4) {
                n4 = n3 / 2;
            }
            int n5 = this.a(c04393_aol, n4, n4 + 1, n);
            if (n5 <= n4) {
                n3 = n5;
                continue;
            }
            n2 = n5;
        }
        return n2;
    }

    private int a(C04393_aol c04393_aol, int n, int n2, int n3) {
        int n4;
        Integer n5;
        if (n3 == 0 || c04393_aol.aRl()) {
            return 0;
        }
        long l = c04393_aol.aRo();
        if (l == 0L) {
            return -(42 - c04393_aol.aRk()) / 2;
        }
        if (c04393_aol.aRk() == 7 && (n5 = bDK.get(c04393_aol.aRj())) != null) {
            return n5;
        }
        int n6 = (41 - c04393_aol.aRk()) / 2;
        int n7 = this.bDQ.get(c04393_aol.aRj());
        if (n7 != Integer.MIN_VALUE) {
            n6 = n7 - 19;
        }
        if (n2 > n6) {
            n2 = n6;
            if (n >= n6) {
                return n6;
            }
        }
        int n8 = 0;
        int[] nArray = this.bDM[this.bDN++];
        int[] nArray2 = this.bDM[this.bDN++];
        for (int i = bDJ.length - 1; i >= 0; --i) {
            long l2 = l & C04393_aol.gl(bDJ[i]);
            if (l2 == 0L) continue;
            n4 = bDJ[i];
            nArray[n8] = 0;
            nArray2[n8] = 0;
            ++n8;
            int n9 = c04393_aol.S(l2);
            for (int j = 0; j < n8; ++j) {
                if (n9 < nArray2[j]) continue;
                int n10 = nArray2[j];
                nArray2[j] = n9;
                n9 = n10;
                n10 = nArray[j];
                nArray[j] = n4;
                n4 = n10;
            }
        }
        C04393_aol c04393_aol2 = this.bDO[this.bDP++];
        for (int i = 0; i < n8; ++i) {
            int n11 = nArray[i];
            c04393_aol2.e(c04393_aol);
            c04393_aol2.gh(n11);
            n4 = -this.a(c04393_aol2, -n2, -n, n3 - 1);
            if (n4 >= n2) {
                this.bDN -= 2;
                --this.bDP;
                return n4;
            }
            if (n4 <= n) continue;
            n = n4;
        }
        this.bDN -= 2;
        --this.bDP;
        this.bDQ.d(c04393_aol.aRj(), n + 19);
        return n;
    }

    private static int[][] ge(int n) {
        int[][] nArrayArray = new int[n][];
        for (int i = 0; i < n; ++i) {
            nArrayArray[i] = new int[bDJ.length];
        }
        return nArrayArray;
    }

    private static C04393_aol[] gf(int n) {
        C04393_aol[] c04393_aolArray = new C04393_aol[n];
        for (int i = 0; i < n; ++i) {
            c04393_aolArray[i] = new C04393_aol();
        }
        return c04393_aolArray;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Map<Long, Integer> aRh() {
        try (InputStream inputStream = C07072_x.getResourceAsStream("blc/skyblock/fourinarowEval7.dat");){
            if (inputStream != null) {
                DataInputStream dataInputStream = new DataInputStream(inputStream);
                HashMap<Long, Integer> hashMap = new HashMap<Long, Integer>();
                try {
                    while (true) {
                        long l = dataInputStream.readLong();
                        int n = dataInputStream.readInt();
                        hashMap.put(l, n);
                    }
                }
                catch (EOFException eOFException) {
                    HashMap<Long, Integer> hashMap2 = hashMap;
                    if (inputStream == null) return hashMap2;
                    if (var1_2 == null) {
                        inputStream.close();
                        return hashMap2;
                    }
                    try {
                        inputStream.close();
                        return hashMap2;
                    }
                    catch (Throwable throwable) {
                        var1_2.addSuppressed(throwable);
                        return hashMap2;
                    }
                }
            }
            LOGGER.error("Failed to load precomputed four in a row solver data");
            return new HashMap<Long, Integer>();
        }
        catch (Exception exception) {
            LOGGER.error("Failed to load precomputed four in a row solver data: " + exception.getMessage(), (Throwable)exception);
        }
        return new HashMap<Long, Integer>();
    }
}

