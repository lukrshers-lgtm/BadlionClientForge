/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.BufferUtils
 */
package net.badlion.clientcommon.util;

import java.nio.LongBuffer;
import org.lwjgl.BufferUtils;

public class C06928_aN {
    private LongBuffer cGp;

    public C06928_aN(int n) {
        this.cGp = BufferUtils.createLongBuffer((int)Math.max(1, n));
    }

    public void aH(long l) {
        if (this.cGp.remaining() == 0) {
            LongBuffer longBuffer = BufferUtils.createLongBuffer((int)(this.cGp.capacity() + (int)Math.round((double)this.cGp.capacity() * 0.75)));
            this.cGp.flip();
            longBuffer.put(this.cGp);
            this.cGp = longBuffer;
        }
        this.cGp.put(l);
    }

    public void clear() {
        this.cGp.clear();
    }

    public void flip() {
        this.cGp.flip();
    }

    public LongBuffer slice() {
        return this.cGp.slice();
    }

    public LongBuffer bBC() {
        return this.cGp;
    }
}

