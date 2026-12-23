/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.http.client.methods.HttpUriRequest
 */
package net.badlion.a;

import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03749_acd;
import net.badlion.a.C03750_ace;
import net.badlion.a.C03751_acf;
import net.badlion.a.C03752_acg;
import net.badlion.a.C03753_ach;
import net.badlion.a.C03754_aci;
import net.badlion.a.C03761_acp;
import org.apache.http.client.methods.HttpUriRequest;

public class C03762_acq
implements C03761_acp<C03754_aci> {
    @C02746_aBQ
    private final C03752_acg sessionKey;

    private C03762_acq(C03752_acg c03752_acg) {
        this.sessionKey = c03752_acg;
    }

    public static C03762_acq a(C03752_acg c03752_acg) {
        return new C03762_acq(c03752_acg);
    }

    public C03754_aci asR() {
        HttpUriRequest httpUriRequest = C03749_acd.a(this).f("key", this.sessionKey).build();
        C03753_ach c03753_ach = C03750_ace.a(this, httpUriRequest.getURI());
        return c03753_ach == null ? new C03754_aci(false) : (C03754_aci)c03753_ach;
    }

    @Override
    public C03751_acf asQ() {
        return C03751_acf.KEEP_ALIVE;
    }

    @Override
    public /* synthetic */ C03753_ach asP() {
        return this.asR();
    }
}

