/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.UUID;
import net.badlion.a.C02416_VF;
import net.minecraft.util.Session;

public class C03520_aPw
extends C02416_VF {
    private final Session cVD;

    public C03520_aPw(Session session) {
        this.cVD = session;
    }

    public C03520_aPw(String string, String string2, String string3, String string4, String string5) {
        this.cVD = new Session(string, string2, string3, string4, string5);
    }

    @Override
    public void setToken(String string) {
        this.cVD.setToken(string);
    }

    @Override
    public String adu() {
        return this.cVD.getSessionID();
    }

    @Override
    public String adv() {
        return this.cVD.getPlayerID();
    }

    @Override
    public String getUsername() {
        return this.cVD.getUsername();
    }

    @Override
    public String getToken() {
        return this.cVD.getToken();
    }

    @Override
    public Object adw() {
        return this.cVD;
    }

    @Override
    public String getUserId() {
        return this.cVD.getUserId();
    }

    @Override
    public UUID acT() {
        return this.cVD.getPlayerUUID();
    }
}

