/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.minecraft.client.gui;

import net.minecraft.util.IChatComponent;
import org.apache.commons.lang3.mutable.MutableInt;

public class ChatLine {
    private final int updateCounterCreated;
    public IChatComponent lineString;
    private final int chatLineID;
    private MutableInt renderStringId = new MutableInt(-1);

    public ChatLine(int n, IChatComponent iChatComponent, int n2) {
        this.lineString = iChatComponent;
        this.updateCounterCreated = n;
        this.chatLineID = n2;
    }

    public IChatComponent getChatComponent() {
        return this.lineString;
    }

    public int getUpdatedCounter() {
        return this.updateCounterCreated;
    }

    public int getChatLineID() {
        return this.chatLineID;
    }

    public MutableInt getRenderStringId() {
        return this.renderStringId;
    }
}

