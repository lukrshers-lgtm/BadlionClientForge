/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02744_aBO;
import net.badlion.a.C03189_aJj;

@C02744_aBO
public class C03192_aJm {
    private final C03189_aJj action;
    private final String address;
    private final int port;
    private final String nickname;
    private final String password;
    private final String channelId;

    public C03192_aJm(C03189_aJj c03189_aJj) {
        this.action = c03189_aJj;
        this.address = null;
        this.port = 0;
        this.nickname = null;
        this.password = null;
        this.channelId = null;
    }

    public C03192_aJm(String string, int n, String string2, String string3) {
        this.action = C03189_aJj.CONNECT;
        this.address = string;
        this.port = n;
        this.nickname = string2;
        this.password = string3;
        this.channelId = null;
    }

    public C03192_aJm(String string) {
        this.action = C03189_aJj.SWITCH_CHANNEL;
        this.address = null;
        this.port = 0;
        this.nickname = null;
        this.password = null;
        this.channelId = string;
    }
}

