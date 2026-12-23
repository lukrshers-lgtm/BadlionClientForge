/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

public enum C06936_aV {
    NONE,
    THIRD_PERSON_LEFT_HAND,
    THIRD_PERSON_RIGHT_HAND,
    FIRST_PERSON_LEFT_HAND,
    FIRST_PERSON_RIGHT_HAND,
    HEAD,
    GUI,
    GROUND,
    FIXED,
    PREVIEW;


    public boolean isFirstPerson() {
        return this == FIRST_PERSON_RIGHT_HAND || this == FIRST_PERSON_LEFT_HAND;
    }

    public boolean isThirdPerson() {
        return this == THIRD_PERSON_RIGHT_HAND || this == THIRD_PERSON_LEFT_HAND;
    }
}

