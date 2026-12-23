/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.manager.buffer;

import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import net.badlion.clientcommon.manager.buffer.C06413_d;
import net.badlion.clientcommon.manager.buffer.C06414_e;
import net.badlion.clientcommon.manager.buffer.C06417_h;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class C06410_a {
    private static final Logger LOGGER = LogManager.getLogger(C06410_a.class);
    public final Map<Integer, C06417_h> asI = new HashMap<Integer, C06417_h>();
    public int id = 0;
    public int asJ;
    public C06413_d asK = new C06413_d();

    public void b(int n, ByteBuffer byteBuffer) {
        int n2;
        C06417_h c06417_h = this.asI.get(n);
        if (c06417_h == null) {
            return;
        }
        int n3 = byteBuffer.limit();
        int n4 = Integer.compare(n3, c06417_h.length);
        this.asK.ao(c06417_h.start, n3);
        if (n4 < 1) {
            this.a(byteBuffer, c06417_h.start);
            if (n4 != 0) {
                n2 = c06417_h.start + c06417_h.length;
                this.r(n2, this.asJ, c06417_h.start + n3);
            }
        } else {
            n2 = c06417_h.start + c06417_h.length;
            this.r(n2, this.asJ, c06417_h.start + n3);
            this.a(byteBuffer, c06417_h.start);
        }
        byteBuffer.flip();
        this.asJ -= c06417_h.length;
        this.asJ += n3;
        n2 = n3 - c06417_h.length;
        c06417_h.length = n3;
        for (Map.Entry<Integer, C06417_h> entry : this.asI.entrySet()) {
            C06417_h c06417_h2 = entry.getValue();
            if (c06417_h2.index <= c06417_h.index) continue;
            c06417_h2.start += n2;
        }
    }

    public final C06414_e b(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() == 0) {
            LOGGER.error((Object)new Throwable("Uploading zero data to abstractBufferManager"));
        }
        int n = byteBuffer.limit();
        this.asK.ao(this.asJ, n);
        this.a(byteBuffer, this.asJ);
        byteBuffer.flip();
        C06417_h c06417_h = new C06417_h(this.asJ, n, this.asI.size());
        this.asJ += n;
        int n2 = this.id++;
        this.asI.put(n2, c06417_h);
        return new C06414_e(n2, c06417_h);
    }

    public final boolean bD(int n) {
        C06417_h c06417_h = this.asI.remove(n);
        if (c06417_h == null) {
            return false;
        }
        int n2 = c06417_h.start + c06417_h.length;
        this.r(n2, this.asJ, c06417_h.start);
        this.asJ -= c06417_h.length;
        for (Map.Entry<Integer, C06417_h> entry : this.asI.entrySet()) {
            C06417_h c06417_h2 = entry.getValue();
            if (c06417_h2.index <= c06417_h.index) continue;
            c06417_h2.start -= c06417_h.length;
            --c06417_h2.index;
        }
        return true;
    }

    public void reset() {
        this.id = 0;
        this.asJ = 0;
        this.asK.reset();
        this.asI.clear();
    }

    public C06413_d Ms() {
        return this.asK;
    }

    public abstract void a(ByteBuffer var1, int var2);

    public abstract void r(int var1, int var2, int var3);

    public Map<Integer, C06417_h> Mt() {
        return this.asI;
    }
}

