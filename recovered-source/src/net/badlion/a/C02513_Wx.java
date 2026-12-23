/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public interface C02513_Wx {
    public String getPlayerName();

    default public String agi() {
        return this.getPlayerName();
    }

    public int getValue();

    public void setValue(int var1);
}

