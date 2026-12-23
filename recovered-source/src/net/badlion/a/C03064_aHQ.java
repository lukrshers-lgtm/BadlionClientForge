/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02744_aBO;
import net.badlion.a.C03055_aHH;

@C02744_aBO
public class C03064_aHQ {
    private final String text;
    private final C03055_aHH action;
    private final String clickInfo;

    public C03064_aHQ(String string, C03055_aHH c03055_aHH, String string2) {
        this.text = string;
        this.action = c03055_aHH;
        this.clickInfo = string2;
    }

    public String getText() {
        return this.text;
    }

    public C03055_aHH byU() {
        return this.action;
    }

    public String byV() {
        return this.clickInfo;
    }
}

