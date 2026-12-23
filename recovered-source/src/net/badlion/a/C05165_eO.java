/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import java.util.function.Supplier;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02563_Xu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C05165_eO
extends Event {
    private C02555_Xm qE;
    private List<C02555_Xm> qF;
    private Supplier<C02563_Xu> qG;

    public C05165_eO(C02555_Xm c02555_Xm, List<C02555_Xm> list, Supplier<C02563_Xu> supplier) {
        super(C06391_a.CHAT_RECEIVED);
        this.qE = c02555_Xm;
        this.qF = list;
        this.qG = supplier;
    }

    public C02555_Xm kE() {
        return this.qE;
    }

    public List<C02555_Xm> kF() {
        return this.qF;
    }

    public C02563_Xu kG() {
        return this.qG.get();
    }

    public void b(C02555_Xm c02555_Xm) {
        this.qE = c02555_Xm;
    }
}

