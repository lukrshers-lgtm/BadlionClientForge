/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03754_aci;
import net.badlion.a.C03755_acj;
import net.badlion.a.C03756_ack;
import net.badlion.a.C03757_acl;
import net.badlion.a.C03758_acm;
import net.badlion.a.C03759_acn;

public enum C03751_acf {
    SETTINGS("settings", C03758_acm.class),
    LOCALE("locale", C03755_acj.class),
    LOGIN("login", C03756_ack.class),
    KEEP_ALIVE("keepalive", C03754_aci.class),
    TIP("tip", C03759_acn.class),
    LOGOUT("logout", C03757_acl.class);

    private final String endpoint;
    private final Class<?> replyClass;

    private C03751_acf(String string2, Class<?> clazz) {
        this.endpoint = string2;
        this.replyClass = clazz;
    }

    public String getEndpoint() {
        return this.endpoint;
    }

    public Class<?> getReplyClass() {
        return this.replyClass;
    }
}

