/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public enum C03590_aRl {
    COMMON("Common"),
    UNCOMMON("Uncommon"),
    RARE("Rare"),
    EPIC("Epic"),
    LEGENDARY("Legendary"),
    MYTHIC("Mythic"),
    DIVINE("Divine"),
    SUPREME("Supreme"),
    SPECIAL("Special"),
    VERY_SPECIAL("Very Special"),
    ULTIMATE("ULTIMATE"),
    UNOBTAINABLE("Unobtainable");

    private final String prettyName;

    private C03590_aRl(String string2) {
        this.prettyName = string2;
    }

    public String getPrettyName() {
        return this.prettyName;
    }

    public C03590_aRl commoner() {
        switch (this) {
            case COMMON: 
            case UNCOMMON: {
                return COMMON;
            }
            case RARE: {
                return UNCOMMON;
            }
            case EPIC: {
                return RARE;
            }
            case LEGENDARY: {
                return EPIC;
            }
            case MYTHIC: {
                return LEGENDARY;
            }
            case DIVINE: {
                return MYTHIC;
            }
            case SUPREME: {
                return DIVINE;
            }
            case SPECIAL: {
                return SUPREME;
            }
            case VERY_SPECIAL: {
                return SPECIAL;
            }
            case ULTIMATE: {
                return VERY_SPECIAL;
            }
            case UNOBTAINABLE: {
                return ULTIMATE;
            }
        }
        throw new IllegalStateException("Switch should cover all cases!");
    }

    public C03590_aRl rarer() {
        switch (this) {
            case COMMON: {
                return UNCOMMON;
            }
            case UNCOMMON: {
                return RARE;
            }
            case RARE: {
                return EPIC;
            }
            case EPIC: {
                return LEGENDARY;
            }
            case LEGENDARY: {
                return MYTHIC;
            }
            case MYTHIC: {
                return DIVINE;
            }
            case DIVINE: {
                return SUPREME;
            }
            case SUPREME: {
                return SPECIAL;
            }
            case SPECIAL: {
                return VERY_SPECIAL;
            }
            case VERY_SPECIAL: {
                return ULTIMATE;
            }
            case ULTIMATE: 
            case UNOBTAINABLE: {
                return UNOBTAINABLE;
            }
        }
        throw new IllegalStateException("Switch should cover all cases!");
    }
}

