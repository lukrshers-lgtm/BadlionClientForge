/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.concurrent.atomic.AtomicBoolean;
import net.badlion.a.C02402_Us;
import net.badlion.a.C03904_afZ;

public final class C03903_afY {
    private static final N05010_a bcH = new N05010_a(null);
    private static final N05010_a bcI = new N05010_a(null);

    private C03903_afY() {
    }

    public static void a(C02402_Us c02402_Us) {
        boolean bl = c02402_Us.UZ() != null && c02402_Us.UZ().lz() != null;
        bcH.eR(c02402_Us.kA() != null);
        bcI.eR(bl);
    }

    public static void ayC() {
        bcH.ayE();
    }

    public static void ayD() {
        bcI.ayE();
    }

    private static class N05010_a {
        private final AtomicBoolean bcJ = new AtomicBoolean(false);

        private N05010_a() {
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public void eR(boolean bl) {
            boolean bl2 = this.bcJ.getAndSet(bl);
            if (!bl2 && bl) {
                N05010_a n05010_a = this;
                synchronized (n05010_a) {
                    this.notifyAll();
                }
            }
        }

        public boolean isSet() {
            return this.bcJ.get();
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public void eS(boolean bl) {
            while (this.bcJ.get() != bl) {
                N05010_a n05010_a = this;
                synchronized (n05010_a) {
                    this.wait();
                }
            }
        }

        public void ayE() {
            this.eS(true);
        }

        /* synthetic */ N05010_a(C03904_afZ c03904_afZ) {
            this();
        }
    }
}

