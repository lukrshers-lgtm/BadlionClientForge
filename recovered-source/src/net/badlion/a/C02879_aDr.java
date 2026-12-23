/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02746_aBQ;
import net.badlion.clientcommon.emotes.emotes.Emote;

public class C02879_aDr {
    @C02746_aBQ
    private int cosmeticId;
    @C02746_aBQ
    private Emote emote;

    public C02879_aDr(int n, String string, Emote emote) {
        this.cosmeticId = n;
        this.emote = emote;
        this.emote.setClassImpl(string);
    }

    public int brv() {
        return this.cosmeticId;
    }

    public Emote bcj() {
        return this.emote;
    }

    public void e(Emote emote) {
        this.emote = emote;
    }
}

