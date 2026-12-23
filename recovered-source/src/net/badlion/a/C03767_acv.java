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
import net.badlion.a.C03759_acn;
import net.badlion.a.C03761_acp;
import org.apache.http.client.methods.HttpUriRequest;

public class C03767_acv
implements C03761_acp<C03759_acn> {
    @C02746_aBQ
    private final C03752_acg sessionKey;

    private C03767_acv(C03752_acg c03752_acg) {
        this.sessionKey = c03752_acg;
    }

    public static C03767_acv c(C03752_acg c03752_acg) {
        return new C03767_acv(c03752_acg);
    }

    public C03759_acn asX() {
        HttpUriRequest httpUriRequest = C03749_acd.a(this).f("key", this.sessionKey).build();
        C03753_ach c03753_ach = C03750_ace.a(this, httpUriRequest.getURI());
        return c03753_ach == null ? C03759_acn.asL() : (C03759_acn)c03753_ach;
    }

    @Override
    public C03751_acf asQ() {
        return C03751_acf.TIP;
    }

    @Override
    public /* synthetic */ C03753_ach asP() {
        return this.asX();
    }
}

