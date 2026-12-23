/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.nio.ByteBuffer;
import net.badlion.a.C03202_aJw;
import net.badlion.clientcommon.util.Internals;

public class C01968_Mi {
    public final ByteBuffer auX;
    public final ByteBuffer auY;
    private boolean auZ = false;

    public C01968_Mi(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        this.auX = byteBuffer;
        this.auY = byteBuffer2;
    }

    public void free() {
        if (this.auZ) {
            return;
        }
        this.auZ = true;
        Internals.UNSAFE.freeMemory(C03202_aJw.getAddress0(this.auX));
        if (this.auY != null) {
            Internals.UNSAFE.freeMemory(C03202_aJw.getAddress0(this.auY));
        }
    }
}

