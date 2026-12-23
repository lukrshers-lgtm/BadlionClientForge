/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01312_AO;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05269_gM;

public class C01347_Ax<T extends C01347_Ax<?>>
extends C01312_AO<T> {
    private boolean active = false;

    public C01347_Ax(String string) {
        super(string);
    }

    public C01347_Ax(String string, String string2) {
        super(string, string2);
    }

    @Override
    protected C02797_aCO d(C05269_gM<?> c05269_gM) {
        if (!this.active) {
            return c05269_gM.ok();
        }
        return super.d(c05269_gM);
    }

    @Override
    public void onClick() {
        if (this.active) {
            super.onClick();
        }
    }

    public T bD(boolean bl) {
        this.active = bl;
        return (T)this;
    }
}

