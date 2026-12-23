/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

import java.util.Date;
import net.minecraft.util.ChatComponentStyle;
import net.minecraft.util.IChatComponent;

public class ChatComponentSelector
extends ChatComponentStyle {
    private final String selector;
    private Date date = new Date();

    public ChatComponentSelector(String string) {
        this.selector = string;
    }

    public String getSelector() {
        return this.selector;
    }

    @Override
    public String getUnformattedTextForChat() {
        return this.selector;
    }

    @Override
    public Date getDate() {
        return this.date;
    }

    @Override
    public void setDate(Date date) {
        this.date = date;
    }

    @Override
    public ChatComponentSelector createCopy() {
        ChatComponentSelector chatComponentSelector = new ChatComponentSelector(this.selector);
        chatComponentSelector.setDate(this.date);
        chatComponentSelector.setChatStyle(this.getChatStyle().createShallowCopy());
        for (IChatComponent iChatComponent : this.getSiblings()) {
            chatComponentSelector.appendSibling(iChatComponent.createCopy());
        }
        return chatComponentSelector;
    }

    @Override
    public IChatComponent createShallowCopy() {
        ChatComponentSelector chatComponentSelector = new ChatComponentSelector(this.selector);
        chatComponentSelector.setDate(this.date);
        chatComponentSelector.setChatStyle(this.getChatStyle().createShallowCopy());
        return chatComponentSelector;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof ChatComponentSelector)) {
            return false;
        }
        ChatComponentSelector chatComponentSelector = (ChatComponentSelector)object;
        return this.selector.equals(chatComponentSelector.selector) && super.equals(object);
    }

    @Override
    public String toString() {
        return "SelectorComponent{pattern='" + this.selector + '\'' + ", siblings=" + this.siblings + ", style=" + this.getChatStyle() + '}';
    }

    @Override
    public /* synthetic */ IChatComponent createCopy() {
        return this.createCopy();
    }
}

