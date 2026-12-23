/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.util.Locale;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C03751_acf;
import net.badlion.a.C03753_ach;
import net.badlion.a.C03771_acz;

@C02744_aBO
public class C03755_acj
extends C03753_ach {
    private Locale lang;
    private JsonObject locale;

    public C03755_acj() {
    }

    public C03755_acj(boolean bl) {
        super(bl);
    }

    public C03771_acz asF() {
        return new C03771_acz(this.lang, this.locale);
    }

    @Override
    public C03751_acf asE() {
        return C03751_acf.LOCALE;
    }
}

