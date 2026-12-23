/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

import java.util.Date;
import java.util.List;
import net.minecraft.util.ChatComponentStyle;
import net.minecraft.util.ChatStyle;
import net.minecraft.util.IChatComponent;

public class ChatComponentText
extends ChatComponentStyle {
    public String text;
    public transient int width = -1;
    public transient String formattedString;
    private Date date = new Date();

    public ChatComponentText(String string) {
        this.text = string;
    }

    public String getChatComponentText_TextValue() {
        return this.text;
    }

    @Override
    public String getUnformattedTextForChat() {
        return this.text;
    }

    @Override
    public Date getDate() {
        return this.date;
    }

    @Override
    public void setDate(Date date) {
        this.date = date;
    }

    public String getCachedFormattedText() {
        if (this.formattedString == null) {
            this.formattedString = this.getFormattedText();
        }
        return this.formattedString;
    }

    @Override
    public IChatComponent appendSibling(IChatComponent iChatComponent) {
        this.formattedString = null;
        return super.appendSibling(iChatComponent);
    }

    @Override
    public List<IChatComponent> getSiblings() {
        this.formattedString = null;
        return super.getSiblings();
    }

    @Override
    public IChatComponent appendText(String string) {
        this.formattedString = null;
        return super.appendText(string);
    }

    @Override
    public IChatComponent setChatStyle(ChatStyle chatStyle) {
        this.formattedString = null;
        return super.setChatStyle(chatStyle);
    }

    @Override
    public ChatStyle getChatStyle() {
        this.formattedString = null;
        return super.getChatStyle();
    }

    @Override
    public ChatComponentText createCopy() {
        ChatComponentText chatComponentText = new ChatComponentText(this.text);
        chatComponentText.setChatStyle(this.getChatStyle().createShallowCopy());
        chatComponentText.setDate(this.date);
        for (IChatComponent iChatComponent : this.getSiblings()) {
            chatComponentText.appendSibling(iChatComponent.createCopy());
        }
        return chatComponentText;
    }

    @Override
    public IChatComponent createShallowCopy() {
        ChatComponentText chatComponentText = new ChatComponentText(this.text);
        chatComponentText.setChatStyle(this.getChatStyle().createShallowCopy());
        chatComponentText.setDate(this.date);
        return chatComponentText;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof ChatComponentText)) {
            return false;
        }
        ChatComponentText chatComponentText = (ChatComponentText)object;
        return this.text.equals(chatComponentText.getChatComponentText_TextValue()) && super.equals(object);
    }

    @Override
    public String toString() {
        return "TextComponent{text='" + this.text + '\'' + ", siblings=" + this.siblings + ", style=" + this.getChatStyle() + '}';
    }

    @Override
    public /* synthetic */ IChatComponent createCopy() {
        return this.createCopy();
    }
}

