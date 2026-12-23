/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.joml.Vector3i
 */
package net.badlion.a;

import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3i;

public class C01978_Ms<T>
implements Iterable<T> {
    private int aws;
    private int awt;
    private int awu;
    private int awv = 1;
    private boolean init = false;
    private Object[] aww = new Object[1];

    public void clear() {
        this.init = false;
        if (this.aww != null) {
            Object[] objectArray = this.aww;
            int n = objectArray.length;
            for (int i = 0; i < n; ++i) {
                objectArray[i] = null;
            }
        }
    }

    public T F(int n, int n2, int n3) {
        if (!this.init || this.aww == null) {
            return null;
        }
        int n4 = n - this.aws;
        int n5 = n2 - this.awt;
        int n6 = n3 - this.awu;
        int n7 = this.awv;
        if (n4 < 0 || n5 < 0 || n6 < 0 || n4 > n7 - 1 || n5 > n7 - 1 || n6 > n7 - 1) {
            return null;
        }
        int n8 = this.awv;
        int n9 = n5 * (n8 * n8) + n6 * n8 + n4;
        return (T)this.aww[n9];
    }

    public void a(int n, int n2, int n3, T t) {
        if (!this.init) {
            this.init = true;
            this.aws = n;
            this.awt = n2;
            this.awu = n3;
        }
        int n4 = this.aws;
        int n5 = this.awt;
        int n6 = this.awu;
        int n7 = n - n4;
        int n8 = n2 - n5;
        int n9 = n3 - n6;
        int n10 = this.awv;
        boolean bl = n7 < 0 || n8 < 0 || n9 < 0 || n7 > n10 - 1 || n8 > n10 - 1 || n9 > n10 - 1;
        int n11 = n10 * n10;
        int n12 = n8 * n11 + n9 * n10 + n7;
        Object[] objectArray = this.aww;
        if (bl || n12 >= objectArray.length) {
            int n13 = n7 < 0 ? -n7 : n7 - (n10 - 1);
            int n14 = n8 < 0 ? -n8 : n8 - (n10 - 1);
            int n15 = n9 < 0 ? -n9 : n9 - (n10 - 1);
            int n16 = Math.max(n13, Math.max(n14, n15));
            int n17 = n16 + n10;
            Object[] objectArray2 = new Object[n17 * n17 * n17];
            int n18 = Math.min(n, n4);
            int n19 = Math.min(n2, n5);
            int n20 = Math.min(n3, n6);
            n7 = n - n18;
            n8 = n2 - n19;
            n9 = n3 - n20;
            n12 = n8 * (n17 * n17) + n9 * n17 + n7;
            objectArray2[n12] = t;
            int n21 = objectArray.length;
            for (int i = 0; i < n21; ++i) {
                int n22 = i % n10;
                int n23 = i / n11;
                int n24 = i % n11 / n10;
                int n25 = n4 + n22;
                int n26 = n5 + n23;
                int n27 = n6 + n24;
                n7 = n25 - n18;
                n8 = n26 - n19;
                n9 = n27 - n20;
                n12 = n8 * (n17 * n17) + n9 * n17 + n7;
                objectArray2[n12] = objectArray[i];
            }
            this.aww = objectArray2;
            this.awv = n17;
            this.aws = n18;
            this.awt = n19;
            this.awu = n20;
        } else {
            objectArray[n12] = t;
        }
    }

    public T[] NV() {
        return this.aww;
    }

    @NotNull
    public N02811_a NW() {
        return new N02811_a();
    }

    @Override
    @NotNull
    public /* synthetic */ Iterator iterator() {
        return this.NW();
    }

    public class N02811_a
    implements Iterator<T> {
        private int index = 0;
        private int currentIndex = 0;
        private final Vector3i awx = new Vector3i();

        @Override
        public boolean hasNext() {
            int n = C01978_Ms.this.aww.length;
            Object[] objectArray = C01978_Ms.this.aww;
            for (int i = this.index; i < n; ++i) {
                if (objectArray[i] == null) continue;
                this.currentIndex = i;
                this.index = i + 1;
                return true;
            }
            return false;
        }

        @Override
        public T next() {
            return C01978_Ms.this.aww[this.currentIndex];
        }

        public Vector3i NX() {
            int n = this.currentIndex;
            int n2 = C01978_Ms.this.awv;
            int n3 = n2 * n2;
            int n4 = n % n2;
            int n5 = n / n3;
            int n6 = n % n3 / n2;
            return this.awx.set(n4 + C01978_Ms.this.aws, n5 + C01978_Ms.this.awt, n6 + C01978_Ms.this.awu);
        }
    }
}

