/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import net.badlion.a.C04865_axg;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public abstract class C04875_axq {
    private final C04865_axg clJ;
    private final String name;
    private final Set<C06391_a> clK;
    private long clL = -1L;

    public C04875_axq(C04865_axg c04865_axg, String string, C06391_a ... c06391_aArray) {
        this.clJ = c04865_axg;
        this.name = string;
        this.clK = new HashSet<C06391_a>(Arrays.asList(c06391_aArray));
    }

    protected abstract void f(Event var1);

    public final void onEvent(Event event) {
        if (!this.isCompleted()) {
            this.f(event);
        }
    }

    protected void complete() {
        this.clL = System.currentTimeMillis() - this.clJ.blc();
    }

    public void reset() {
        this.clL = -1L;
    }

    public boolean isCompleted() {
        return this.clL != -1L;
    }

    public long blo() {
        return this.clL;
    }

    public String getName() {
        return this.name;
    }

    public Set<C06391_a> blp() {
        return this.clK;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        C04875_axq c04875_axq = (C04875_axq)object;
        return Objects.equals(this.name, c04875_axq.name);
    }

    public int hashCode() {
        return Objects.hash(this.name);
    }
}

