/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.cef;

public enum C06350_o {
    INITIALIZATION("initialization"),
    OPEN_MENU("openMenu"),
    INVOKE_TUTORIAL("invokeTutorial");

    private final String eventName;

    private C06350_o(String string2) {
        this.eventName = string2;
    }

    public String getEventName() {
        return this.eventName;
    }
}

