/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01331_Ah;
import net.badlion.a.C01348_Ay;

public class C01312_AO<T extends C01312_AO<?>>
extends C01348_Ay<T> {
    private final C01331_Ah<?> CG;

    public C01312_AO(String string) {
        this("", string);
    }

    public C01312_AO(String string, String string2) {
        this.CG = (C01331_Ah)new C01331_Ah(string2).bT("transparent-text-button-text");
        ((C01312_AO)this.bT("transparent-text-button-btn")).y(this.CG);
        if (string != null && !string.isEmpty()) {
            this.bT(string + "-btn");
            this.CG.bT(string + "-btn-text");
        }
    }

    public void setLabel(String string) {
        this.CG.ca(string);
    }

    public C01331_Ah<?> Ce() {
        return this.CG;
    }
}

