/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.manager.buffer;

import java.util.Iterator;

public class C06415_f<E>
implements Iterable<N07838_b<E>> {
    private N07838_b<E> asV = null;
    private N07838_b<E> asW = null;
    private int size = 0;

    public void a(N07838_b<E> n07838_b) {
        ++this.size;
        if (this.asV == null) {
            this.asV = n07838_b;
            this.asW = this.asV;
        } else {
            this.asW.d(n07838_b);
            this.asW = n07838_b;
        }
    }

    public void a(N07838_b<E> n07838_b, N07838_b<E> n07838_b2) {
        ++this.size;
        N07838_b n07838_b3 = n07838_b.atb;
        n07838_b2.ata = n07838_b;
        n07838_b2.atb = n07838_b3;
        if (n07838_b == this.asW) {
            this.asW = n07838_b2;
            n07838_b.atb = n07838_b2;
        } else {
            n07838_b.atb = n07838_b2;
            n07838_b3.ata = n07838_b2;
        }
    }

    public void b(N07838_b<E> n07838_b, N07838_b<E> n07838_b2) {
        N07838_b n07838_b3;
        ++this.size;
        n07838_b2.ata = n07838_b3 = n07838_b.ata;
        n07838_b2.atb = n07838_b;
        if (n07838_b == this.asV) {
            this.asV = n07838_b2;
            n07838_b.ata = n07838_b2;
        } else {
            n07838_b.ata = n07838_b2;
            n07838_b3.atb = n07838_b2;
        }
    }

    public void b(N07838_b<E> n07838_b) {
        --this.size;
        if (this.asV == n07838_b) {
            this.asV = n07838_b.atb;
        }
        if (this.asW == n07838_b) {
            this.asW = n07838_b.ata;
        }
        N07838_b n07838_b2 = n07838_b.ata;
        N07838_b n07838_b3 = n07838_b.atb;
        if (n07838_b2 != null) {
            n07838_b2.atb = n07838_b3;
        }
        if (n07838_b3 != null) {
            n07838_b3.ata = n07838_b2;
        }
        this.c(n07838_b);
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    @Override
    public Iterator<N07838_b<E>> iterator() {
        return new N07837_a();
    }

    private void c(N07838_b<E> n07838_b) {
        n07838_b.ata = null;
        n07838_b.atb = null;
    }

    class N07837_a
    implements Iterator<N07838_b<E>> {
        N07838_b<E> asX;
        N07838_b<E> asY;

        N07837_a() {
            this.asX = C06415_f.this.asV;
            this.asY = null;
        }

        @Override
        public boolean hasNext() {
            return this.asX != null;
        }

        public N07838_b<E> MB() {
            N07838_b n07838_b = this.asX;
            this.asY = n07838_b;
            this.asX = this.asX.atb;
            return n07838_b;
        }

        @Override
        public void remove() {
            if (this.asY != null) {
                C06415_f.this.b(this.asY);
            }
        }

        @Override
        public /* synthetic */ Object next() {
            return this.MB();
        }
    }

    public static class N07838_b<E> {
        N07838_b<E> ata = null;
        N07838_b<E> atb = null;
        E atc;

        public N07838_b(E e2) {
            this.atc = e2;
        }

        void d(N07838_b<E> n07838_b) {
            this.atb = n07838_b;
            n07838_b.ata = this;
        }

        public E getItem() {
            return this.atc;
        }
    }
}

