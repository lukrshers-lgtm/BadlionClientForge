/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02117_PY;
import net.badlion.a.C02172_Qa;
import net.badlion.a.C02392_Ui;
import org.jetbrains.annotations.Nullable;

public class C02181_Qj
extends C02117_PY {
    private String text;
    private final C02392_Ui<String> aHr;

    public C02181_Qj(C02172_Qa c02172_Qa, int n, int n2, @Nullable String string, @Nullable C02392_Ui<String> c02392_Ui) {
        super(c02172_Qa, n, n2);
        if (string == null) {
            string = "";
        }
        this.text = string;
        this.aHr = c02392_Ui;
    }

    public void dx(String string) {
        this.text = string;
        if (this.aHr != null) {
            this.aHr.onChange(string);
        }
    }

    public String getText() {
        return this.text;
    }
}

