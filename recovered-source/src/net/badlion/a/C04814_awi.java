/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 */
package net.badlion.a;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.HashSet;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import net.badlion.a.C02537_XU;
import net.badlion.a.C02777_aBv;
import net.badlion.a.C04809_awd;
import net.badlion.a.C04810_awe;
import net.badlion.a.C04813_awh;
import net.badlion.a.C04815_awj;
import net.badlion.a.C04816_awk;
import net.badlion.a.C04819_awn;
import net.badlion.a.C04821_awp;
import net.badlion.a.C04822_awq;

public class C04814_awi {
    private static final int cjR = 5;
    private final ExecutorService cjS = C02777_aBv.newFixedThreadPool(4, new ThreadFactoryBuilder().setNameFormat("map-grid-compiler-thread").build());
    private final C04822_awq cjT = new C04822_awq();
    private final Set<C04816_awk> cjU = new HashSet<C04816_awk>();
    private final Queue<N06113_b> cjV = new ConcurrentLinkedQueue<N06113_b>();
    private final Queue<C04816_awk> cjW = new ConcurrentLinkedQueue<C04816_awk>();
    private final C04813_awh cjX;
    private final C04810_awe cje;
    private C02537_XU cjY = C02537_XU.OVERWORLD;

    public C04814_awi(C04813_awh c04813_awh, C04810_awe c04810_awe) {
        this.cjX = c04813_awh;
        this.cje = c04810_awe;
    }

    public void update() {
        N06113_b n06113_b;
        C04816_awk c04816_awk;
        while ((c04816_awk = this.cjW.poll()) != null) {
            this.cjX.a(c04816_awk, C04819_awn.cki);
            this.cjU.remove(c04816_awk);
        }
        for (int i = 0; i <= 5 && (n06113_b = this.cjV.poll()) != null; ++i) {
            this.a(n06113_b);
            this.cjU.remove(n06113_b.cjZ);
        }
    }

    private void b(C04816_awk c04816_awk) {
        int n = c04816_awk.auN();
        int n2 = c04816_awk.auO();
        N06113_b n06113_b = new N06113_b(c04816_awk, null);
        boolean bl = false;
        for (int i = 0; i < 16; ++i) {
            for (int j = 0; j < 16; ++j) {
                int n3 = j + n;
                int n4 = i + n2;
                C04809_awd c04809_awd = this.cje.b(this.cjY, n3, n4).orElse(C04809_awd.cjy);
                n06113_b.a(j, i, new N06112_a(j, i, c04809_awd.bjO(), null));
                bl |= c04809_awd != C04809_awd.cjy;
            }
        }
        if (bl) {
            this.cjV.add(n06113_b);
        } else {
            this.cjW.add(c04816_awk);
        }
    }

    private void a(N06113_b n06113_b) {
        C04821_awp c04821_awp = this.cjT.bkc();
        for (N06112_a n06112_a : n06113_b.cka) {
            c04821_awp.b(n06112_a.x, n06112_a.z, n06112_a.data);
            N06112_a.a(n06112_a, null);
        }
        this.cjX.a(n06113_b.cjZ, c04821_awp);
    }

    public void c(C04816_awk c04816_awk) {
        if (this.cjU.add(c04816_awk)) {
            this.cjS.execute(() -> this.b(c04816_awk));
        }
    }

    public void d(C02537_XU c02537_XU) {
        if (this.cjY != c02537_XU) {
            this.clear();
            this.cjY = c02537_XU;
        }
    }

    public void clear() {
        this.cjV.clear();
        this.cjW.clear();
        this.cjU.clear();
    }

    private static class N06112_a {
        private final int x;
        private final int z;
        private int[] data;

        private N06112_a(int n, int n2, int[] nArray) {
            this.x = n;
            this.z = n2;
            this.data = nArray;
        }

        /* synthetic */ N06112_a(int n, int n2, int[] nArray, C04815_awj c04815_awj) {
            this(n, n2, nArray);
        }

        static /* synthetic */ int[] a(N06112_a n06112_a, int[] nArray) {
            n06112_a.data = nArray;
            return nArray;
        }
    }

    private static class N06113_b {
        private final C04816_awk cjZ;
        private final N06112_a[] cka = new N06112_a[256];

        private N06113_b(C04816_awk c04816_awk) {
            this.cjZ = c04816_awk;
        }

        private void a(int n, int n2, N06112_a n06112_a) {
            int n3 = n + n2 * 16;
            this.cka[n3] = n06112_a;
        }

        /* synthetic */ N06113_b(C04816_awk c04816_awk, C04815_awj c04815_awj) {
            this(c04816_awk);
        }
    }
}

