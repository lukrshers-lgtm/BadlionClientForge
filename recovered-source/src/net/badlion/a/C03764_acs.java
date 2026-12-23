/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.http.client.methods.HttpUriRequest
 */
package net.badlion.a;

import java.util.UUID;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C03628_aaO;
import net.badlion.a.C03749_acd;
import net.badlion.a.C03750_ace;
import net.badlion.a.C03751_acf;
import net.badlion.a.C03753_ach;
import net.badlion.a.C03756_ack;
import net.badlion.a.C03761_acp;
import org.apache.http.client.methods.HttpUriRequest;

@C02744_aBO
public class C03764_acs
implements C03761_acp<C03756_ack> {
    private final String profileName;
    private final UUID profileId;
    private final String hash;
    private final int tips;

    private C03764_acs(String string, UUID uUID, String string2, int n) {
        this.profileName = string;
        this.profileId = uUID;
        this.hash = string2;
        this.tips = n;
    }

    public static C03764_acs a(String string, UUID uUID, String string2, int n) {
        return new C03764_acs(string, uUID, string2, n);
    }

    public C03756_ack asT() {
        HttpUriRequest httpUriRequest = C03749_acd.a(this).f("username", this.profileName).f("uuid", this.profileId.toString().replace("-", "")).f("tips", this.tips).f("v", C03628_aaO.aTy).f("mc", C03628_aaO.aTz).f("os", "Badlion").f("hash", this.hash).build();
        C03753_ach c03753_ach = C03750_ace.a(this, httpUriRequest.getURI());
        return c03753_ach == null ? new C03756_ack(false) : (C03756_ack)c03753_ach;
    }

    @Override
    public C03751_acf asQ() {
        return C03751_acf.LOGIN;
    }

    @Override
    public /* synthetic */ C03753_ach asP() {
        return this.asT();
    }
}

