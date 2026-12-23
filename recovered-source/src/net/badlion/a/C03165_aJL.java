/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import net.badlion.a.C03154_aJA;
import net.badlion.a.C03155_aJB;
import net.badlion.a.C03166_aJM;
import net.badlion.a.C03167_aJN;
import net.badlion.a.C03202_aJw;
import net.badlion.clientcommon.util.Internals;

public class C03165_aJL
implements C03155_aJB {
    public static final C03165_aJL cJY = new C03165_aJL();

    private C03165_aJL() {
    }

    @Override
    public C03154_aJA iL(int n) {
        return this.f(Internals.UNSAFE.allocateMemory(n), n);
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
        return this.f(C03202_aJw.getAddress(byteBuffer), byteBuffer.capacity());
    }

    @Override
    public C03154_aJA f(long l, int n) {
        return ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN ? new C03166_aJM(l, n) : new C03167_aJN(l, n);
    }

    @Override
    public C03154_aJA c(C03154_aJA c03154_aJA) {
        return ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN ? new C03166_aJM(c03154_aJA.bDo(), c03154_aJA.bDp(), c03154_aJA.position(), c03154_aJA.limit(), c03154_aJA.capacity()) : new C03167_aJN(c03154_aJA.bDo(), c03154_aJA.bDp(), c03154_aJA.position(), c03154_aJA.limit(), c03154_aJA.capacity());
    }
}

