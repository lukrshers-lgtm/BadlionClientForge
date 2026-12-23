/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02438_Vb;
import net.badlion.a.C02448_Vl;
import net.badlion.a.C02606_Yk;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;

public class C05240_fk
extends Event {
    private final C02606_Yk qQ;
    private final C02448_Vl qR;
    private final C02448_Vl qS;

    public C05240_fk(C02606_Yk c02606_Yk, C02448_Vl c02448_Vl, C02448_Vl c02448_Vl2) {
        super(C06391_a.INVENTORY_SLOT_CLICK);
        this.qQ = c02606_Yk;
        this.qR = c02448_Vl;
        this.qS = c02448_Vl2;
    }

    public C02606_Yk kR() {
        return this.qQ;
    }

    public C02448_Vl kS() {
        return this.qR;
    }

    public C02448_Vl kT() {
        return this.qS;
    }

    public int kU() {
        return this.qR != null ? this.qR.kX() : -1;
    }

    public int kV() {
        return this.qS != null ? this.qS.kX() : -1;
    }

    public String toString() {
        return "InventorySlotClickEvent(clickType=" + (Object)((Object)this.qQ) + ", slot=" + this.qR + ", toSlot=" + this.qS + ")";
    }

    public static int a(C02438_Vb c02438_Vb, boolean bl) {
        if (bl) {
            return 36;
        }
        return c02438_Vb.ZW() - 9;
    }
}

