/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02381_UX;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C03572_aQv;
import net.minecraft.event.HoverEvent;

public class C03420_aOB
implements C02381_UX {
    private HoverEvent cUm;

    public C03420_aOB(HoverEvent hoverEvent) {
        this.cUm = hoverEvent;
    }

    @Override
    public boolean ZN() {
        return this.cUm.getAction() == HoverEvent.Action.SHOW_TEXT;
    }

    @Override
    public boolean ZO() {
        return this.cUm.getAction() == HoverEvent.Action.SHOW_ITEM;
    }

    @Override
    public boolean ZP() {
        return this.cUm.getAction() == HoverEvent.Action.SHOW_ACHIEVEMENT;
    }

    @Override
    public C02555_Xm ZQ() {
        return new C03572_aQv(this.cUm.getValue());
    }
}

