/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.http.client.methods.HttpUriRequest
 */
package net.badlion.a;

import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03628_aaO;
import net.badlion.a.C03749_acd;
import net.badlion.a.C03750_ace;
import net.badlion.a.C03751_acf;
import net.badlion.a.C03753_ach;
import net.badlion.a.C03758_acm;
import net.badlion.a.C03761_acp;
import net.badlion.a.C03790_adR;
import org.apache.http.client.methods.HttpUriRequest;

public class C03766_acu
implements C03761_acp<C03758_acm> {
    @C02746_aBQ
    private final C03790_adR version = C03628_aaO.aTy;

    private C03766_acu() {
    }

    public static C03766_acu asV() {
        return new C03766_acu();
    }

    public C03758_acm asW() {
        HttpUriRequest httpUriRequest = C03749_acd.a(this).f("v", this.version.get()).build();
        C03753_ach c03753_ach = C03750_ace.a(this, httpUriRequest.getURI());
        return c03753_ach == null ? new C03758_acm(false) : (C03758_acm)c03753_ach;
    }

    @Override
    public C03751_acf asQ() {
        return C03751_acf.SETTINGS;
    }

    @Override
    public /* synthetic */ C03753_ach asP() {
        return this.asW();
    }
}

