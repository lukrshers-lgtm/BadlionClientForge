/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.UUID;

public class C03069_aHV {
    private final UUID cBp;
    private final UUID cBq;
    private final String senderName;
    private final UUID cBr;
    private final String receiverName;

    public C03069_aHV(UUID uUID, UUID uUID2, String string, UUID uUID3, String string2) {
        this.cBp = uUID;
        this.cBq = uUID2;
        this.senderName = string;
        this.cBr = uUID3;
        this.receiverName = string2;
    }

    public UUID bzd() {
        return this.cBp;
    }

    public UUID bze() {
        return this.cBq;
    }

    public String bzf() {
        return this.senderName;
    }

    public UUID bzg() {
        return this.cBr;
    }

    public String bzh() {
        return this.receiverName;
    }
}

