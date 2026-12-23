/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import java.util.EnumMap;
import java.util.Map;
import net.badlion.a.C02682_aAF;
import net.badlion.a.C02683_aAG;
import net.badlion.a.C02686_aAJ;
import net.badlion.clientcommon.manager.buffer.C06412_c;

public class C02685_aAI {
    private final Map<C02682_aAF, C02686_aAJ> cqX = new EnumMap<C02682_aAF, C02686_aAJ>(C02682_aAF.class);
    private volatile boolean completed = false;

    public void a(C02682_aAF c02682_aAF, C02683_aAG c02683_aAG) {
        this.b(c02682_aAF).a(c02683_aAG);
    }

    public void finish() {
        this.completed = true;
    }

    public Collection<C02683_aAG> a(C02682_aAF c02682_aAF) {
        if (!this.completed) {
            throw new IllegalStateException("Mesh is not completed yet!");
        }
        return this.b(c02682_aAF).bpC();
    }

    public C02686_aAJ b(C02682_aAF c02682_aAF2) {
        return this.cqX.computeIfAbsent(c02682_aAF2, c02682_aAF -> new C02686_aAJ());
    }

    public void clearIdentifiers() {
        for (C02682_aAF c02682_aAF : C02682_aAF.values()) {
            this.b(c02682_aAF).bpB();
        }
    }

    public void a(C06412_c c06412_c) {
        if (!this.completed) {
            throw new IllegalStateException("Mesh is not completed yet!");
        }
        for (C02682_aAF c02682_aAF : C02682_aAF.types()) {
            C02686_aAJ c02686_aAJ = this.b(c02682_aAF);
            c02686_aAJ.a(c06412_c);
        }
    }

    public boolean isCompleted() {
        return this.completed;
    }
}

