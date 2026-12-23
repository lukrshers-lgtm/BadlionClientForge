/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public enum C03414_aNw {
    NONE("none"),
    SHADOW("shadow"),
    SHADOW_COMP("shadowcomp"),
    PREPARE("prepare"),
    GBUFFERS("gbuffers"),
    COMPOSITE("composite"),
    DEFERRED("deferred"),
    FINAL("final");

    public final String key;

    private C03414_aNw(String string2) {
        this.key = string2;
    }

    public String toString() {
        return this.key;
    }
}

