/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02744_aBO;

@C02744_aBO
public class C03035_aGo {
    private String friendUuid;
    private int stateChange;
    private String serverIP;

    public C03035_aGo(String string, int n, String string2) {
        this.friendUuid = string;
        this.stateChange = n;
        this.serverIP = string2;
    }

    public C03035_aGo(String string, int n) {
        this(string, n, null);
    }

    public String bxH() {
        return this.friendUuid;
    }

    public int getStateChange() {
        return this.stateChange;
    }

    public String bfX() {
        return this.serverIP;
    }
}

