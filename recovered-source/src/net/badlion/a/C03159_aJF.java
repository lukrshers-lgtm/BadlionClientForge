/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.nio.ByteBuffer;
import net.badlion.a.C03154_aJA;
import net.badlion.a.C03155_aJB;
import net.badlion.a.C03158_aJE;
import net.badlion.a.C03202_aJw;
import net.badlion.clientcommon.util.Internals;

public class C03159_aJF
implements C03155_aJB {
    public static final C03159_aJF cJX = new C03159_aJF();

    private C03159_aJF() {
    }

    @Override
    public C03154_aJA iL(int n) {
        ByteBuffer byteBuffer = C03202_aJw.iJ(n);
        return new C03158_aJE(byteBuffer);
    }

    @Override
    public void b(C03154_aJA c03154_aJA) {
        Internals.UNSAFE.freeMemory(c03154_aJA.bDo());
    }

    @Override
    public C03154_aJA a(C03154_aJA c03154_aJA, int n) {
        long l = Internals.UNSAFE.reallocateMemory(c03154_aJA.bDo(), n);
        return this.f(l, n);
    }

    @Override
    public C03154_aJA j(ByteBuffer byteBuffer) {
        return new C03158_aJE(byteBuffer);
    }

    @Override
    public C03154_aJA f(long l, int n) {
        ByteBuffer byteBuffer = C03202_aJw.e(l, n);
        return new C03158_aJE(byteBuffer);
    }

    @Override
    public C03154_aJA c(C03154_aJA c03154_aJA) {
        ByteBuffer byteBuffer = C03202_aJw.a(c03154_aJA.bDo(), c03154_aJA.bDp(), c03154_aJA.position(), c03154_aJA.limit(), c03154_aJA.capacity());
        return new C03158_aJE(byteBuffer);
    }
}

