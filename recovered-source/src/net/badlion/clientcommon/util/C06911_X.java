/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.PriorityQueue;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06912_Y;

public class C06911_X {
    private final int cEi;
    private final int cEj;
    private final int cEk;
    private final int cEl;
    private long cEm = 0L;
    private long cEn = 0L;
    private int cEo = 0;
    private boolean running = false;
    private final PriorityQueue<N08475_a> cEp = new PriorityQueue();

    public C06911_X(int n) {
        this(n, 0, 0, 0);
    }

    public C06911_X(int n, int n2, int n3, int n4) {
        if (n < 0) {
            throw new IllegalArgumentException("frequencyMs must be greater than or equal to 0.");
        }
        if (n2 < 0) {
            throw new IllegalArgumentException("burstFrequency must be greater than or equal to 0.");
        }
        if (n4 < 0) {
            throw new IllegalArgumentException("burstResetFrequency must be greater than or equal to 0.");
        }
        this.cEi = n;
        this.cEj = n2;
        this.cEk = n3;
        this.cEl = n4;
    }

    public void push(String string) {
        this.E(string, 0);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void E(String string, int n) {
        if (string == null) {
            return;
        }
        if (!string.startsWith("/")) {
            string = "/" + string;
        }
        C06911_X c06911_X = this;
        synchronized (c06911_X) {
            this.cEp.add(new N08475_a(string, n));
            if (!this.running) {
                this.running = true;
                C05125_db.jp.l(new C06912_Y(this));
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void clear() {
        C06911_X c06911_X = this;
        synchronized (c06911_X) {
            this.cEp.clear();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public int size() {
        C06911_X c06911_X = this;
        synchronized (c06911_X) {
            return this.cEp.size();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public List<N08475_a> getAll() {
        C06911_X c06911_X = this;
        synchronized (c06911_X) {
            return Arrays.asList(this.cEp.toArray(new N08475_a[0]));
        }
    }

    private boolean bAY() {
        return this.cEk - this.cEo > 0;
    }

    private int bAZ() {
        long l = new Date().getTime();
        if ((long)this.cEl - (l - this.cEn) <= 0L) {
            this.cEn = l;
            this.cEo = 0;
        }
        if (this.bAY()) {
            return (int)Math.max(0L, (long)this.cEj - (l - this.cEm));
        }
        return (int)Math.max(0L, (long)this.cEi - (l - this.cEm));
    }

    static /* synthetic */ PriorityQueue a(C06911_X c06911_X) {
        return c06911_X.cEp;
    }

    static /* synthetic */ int b(C06911_X c06911_X) {
        return c06911_X.bAZ();
    }

    static /* synthetic */ long a(C06911_X c06911_X, long l) {
        c06911_X.cEm = l;
        return c06911_X.cEm;
    }

    static /* synthetic */ int c(C06911_X c06911_X) {
        return c06911_X.cEo++;
    }

    static /* synthetic */ boolean a(C06911_X c06911_X, boolean bl) {
        c06911_X.running = bl;
        return c06911_X.running;
    }

    public static class N08475_a
    implements Comparable<N08475_a> {
        final String command;
        final int priority;

        N08475_a(String string, int n) {
            this.command = Objects.requireNonNull(string);
            this.priority = n;
        }

        public boolean equals(Object object) {
            if (!(object instanceof N08475_a)) {
                return false;
            }
            N08475_a n08475_a = (N08475_a)object;
            return n08475_a.command.equals(this.command) && n08475_a.priority == this.priority;
        }

        public int hashCode() {
            return this.command.hashCode() ^ this.priority;
        }

        public int a(N08475_a n08475_a) {
            if (n08475_a.priority - this.priority == 0) {
                return this.command.compareTo(n08475_a.command);
            }
            return n08475_a.priority - this.priority;
        }

        public String getCommand() {
            return this.command;
        }

        @Override
        public /* synthetic */ int compareTo(Object object) {
            return this.a((N08475_a)object);
        }
    }
}

