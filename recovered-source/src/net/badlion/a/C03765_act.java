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
import net.badlion.a.C03757_acl;
import net.badlion.a.C03761_acp;
import org.apache.http.client.methods.HttpUriRequest;

public class C03765_act
implements C03761_acp<C03757_acl> {
    @C02746_aBQ
    private final C03752_acg sessionKey;
    private final int aVY;

    private C03765_act(C03752_acg c03752_acg, int n) {
        this.sessionKey = c03752_acg;
        this.aVY = n;
    }

    public static C03765_act a(C03752_acg c03752_acg, int n) {
        return new C03765_act(c03752_acg, n);
    }

    public static C03765_act b(C03752_acg c03752_acg) {
        return new C03765_act(c03752_acg, -1);
    }

    public C03757_acl asU() {
        HttpUriRequest httpUriRequest = C03749_acd.a(this).f("key", this.sessionKey).build();
        C03753_ach c03753_ach = C03750_ace.a(this, httpUriRequest.getURI());
        return c03753_ach == null ? new C03757_acl(false) : (C03757_acl)c03753_ach;
    }

    @Override
    public C03751_acf asQ() {
        return C03751_acf.LOGOUT;
    }

    @Override
    public /* synthetic */ C03753_ach asP() {
        return this.asU();
    }
}

