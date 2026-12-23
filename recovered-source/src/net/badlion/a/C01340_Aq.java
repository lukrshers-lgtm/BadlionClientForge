/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01803_Jc;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C05125_db;
import net.badlion.a.C05263_gG;
import net.badlion.a.C06310_zu;

public abstract class C01340_Aq<T extends C01340_Aq<?>>
extends C06310_zu<T>
implements C01343_At {
    private boolean Yd = true;

    protected C01340_Aq() {
        this.a(C01856_Kc.RENDER, C01856_Kc.MOUSE_CLICK, C01856_Kc.CURSOR_TYPE);
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        if (n3 == 0 && this.H(n, n2)) {
            if (this.Yd && C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getButtonSounds().getValue().booleanValue()) {
                C05125_db.minecraft.VG();
            }
            this.onClick();
            if (this.dd != null && this.dd.Ii()) {
                C05125_db.getInstance().fu().S(this.Bp());
                this.a((C01803_Jc)null);
            }
            return true;
        }
        return false;
    }

    @Override
    public C05263_gG.N06624_a B(int n, int n2) {
        if (this.H(n, n2)) {
            return C05263_gG.N06624_a.HAND;
        }
        return super.B(n, n2);
    }

    @Override
    public abstract void onClick();

    public T bB(boolean bl) {
        this.Yd = bl;
        return (T)this;
    }
}

