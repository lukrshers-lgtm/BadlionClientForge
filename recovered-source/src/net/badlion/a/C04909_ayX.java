/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.badlion.odin.settings.OdinCaptureType
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.odin.settings.OdinCaptureType;

public enum C04909_ayX {
    PUSH_TO_TALK(C01883_LC.cW("Push to Talk")),
    ALWAYS_ON(C01883_LC.cW("Always On")),
    VOICE_ACTIVITY(C01883_LC.cW("Voice Activity"));

    private final String display;

    private C04909_ayX(String string2) {
        this.display = string2;
    }

    public String toString() {
        return C01883_LC.translate(this.display, new Object[0]);
    }

    public OdinCaptureType toOdin() {
        switch (this) {
            case PUSH_TO_TALK: {
                return OdinCaptureType.PUSH_TO_TALK;
            }
            case ALWAYS_ON: {
                return OdinCaptureType.ALWAYS_ON;
            }
            case VOICE_ACTIVITY: {
                return OdinCaptureType.VOICE_ACTIVATION;
            }
        }
        return null;
    }
}

