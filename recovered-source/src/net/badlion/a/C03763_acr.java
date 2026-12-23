/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.http.client.methods.HttpUriRequest
 */
package net.badlion.a;

import java.util.Locale;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C03628_aaO;
import net.badlion.a.C03749_acd;
import net.badlion.a.C03750_ace;
import net.badlion.a.C03751_acf;
import net.badlion.a.C03753_ach;
import net.badlion.a.C03755_acj;
import net.badlion.a.C03761_acp;
import org.apache.http.client.methods.HttpUriRequest;

@C02744_aBO
public class C03763_acr
implements C03761_acp<C03755_acj> {
    private final Locale locale;

    private C03763_acr(C03628_aaO c03628_aaO) {
        this.locale = c03628_aaO.apC().getLocale();
    }

    public static C03763_acr a(C03628_aaO c03628_aaO) {
        return new C03763_acr(c03628_aaO);
    }

    public C03755_acj asS() {
        HttpUriRequest httpUriRequest = C03749_acd.a(this).f("lang", this.locale.toLanguageTag()).f("v", C03628_aaO.aTy.get()).build();
        C03753_ach c03753_ach = C03750_ace.a(this, httpUriRequest.getURI());
        return c03753_ach == null ? new C03755_acj(false) : (C03755_acj)c03753_ach;
    }

    @Override
    public C03751_acf asQ() {
        return C03751_acf.LOCALE;
    }

    @Override
    public /* synthetic */ C03753_ach asP() {
        return this.asS();
    }
}

