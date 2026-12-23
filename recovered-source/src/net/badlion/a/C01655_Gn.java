/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Objects;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C06284_zU;

public class C01655_Gn
extends C06284_zU<C01655_Gn> {
    private final C01730_II ahN;
    private String ahO;

    public C01655_Gn(String string, String string2) {
        super(3, 30, 5, string);
        this.ahO = string2;
        this.cr(string2);
        this.ahN = (C01730_II)new C01730_II(string2, new String[0]).cC(true).a(C01731_IJ.N02504_a.MOUSE_BOTTOM);
        this.y(this.ahN);
    }

    public boolean cr(String string) {
        if (this.AQ() && string != null && !string.isEmpty() && !Objects.equals(this.ahO, string)) {
            this.ahO = string;
            this.ahN.cA(string);
            this.ahN.Bl();
        }
        return false;
    }
}

