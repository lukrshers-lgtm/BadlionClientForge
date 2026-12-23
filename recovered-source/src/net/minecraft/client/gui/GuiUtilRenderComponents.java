/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;

public class GuiUtilRenderComponents {
    public static String func_178909_a(String string, boolean bl) {
        return !bl && !Minecraft.getMinecraft().gameSettings.chatColours ? EnumChatFormatting.getTextWithoutFormattingCodes(string) : string;
    }

    public static List<IChatComponent> splitText(IChatComponent iChatComponent, int n, FontRenderer fontRenderer, boolean bl, boolean bl2) {
        int n2 = 0;
        ChatComponentText chatComponentText = new ChatComponentText("");
        chatComponentText.setDate(iChatComponent.getDate());
        ArrayList arrayList = Lists.newArrayList();
        ArrayList arrayList2 = Lists.newArrayList((Iterable)iChatComponent);
        for (int i = 0; i < arrayList2.size(); ++i) {
            String string;
            String string2;
            IChatComponent iChatComponent2 = (IChatComponent)arrayList2.get(i);
            String string3 = iChatComponent2.getUnformattedTextForChat();
            boolean bl3 = false;
            if (string3.contains("\n")) {
                int n3 = string3.indexOf(10);
                string2 = string3.substring(n3 + 1);
                string3 = string3.substring(0, n3 + 1);
                ChatComponentText chatComponentText2 = new ChatComponentText(string2);
                chatComponentText2.setChatStyle(iChatComponent2.getChatStyle().createShallowCopy());
                chatComponentText2.setDate(iChatComponent.getDate());
                arrayList2.add(i + 1, chatComponentText2);
                bl3 = true;
            }
            string2 = (string = GuiUtilRenderComponents.func_178909_a(iChatComponent2.getChatStyle().getFormattingCode() + string3, bl2)).endsWith("\n") ? string.substring(0, string.length() - 1) : string;
            int n4 = fontRenderer.getStringWidth(string2);
            ChatComponentText chatComponentText3 = new ChatComponentText(string2);
            chatComponentText3.setChatStyle(iChatComponent2.getChatStyle().createShallowCopy());
            chatComponentText3.setDate(iChatComponent.getDate());
            if (n2 + n4 > n) {
                String string4;
                String string5 = fontRenderer.trimStringToWidth(string, n - n2, false);
                String string6 = string4 = string5.length() < string.length() ? string.substring(string5.length()) : null;
                if (string4 != null && string4.length() > 0) {
                    int n5 = string5.lastIndexOf(" ");
                    if (n5 >= 0 && fontRenderer.getStringWidth(string.substring(0, n5)) > 0) {
                        string5 = string.substring(0, n5);
                        if (bl) {
                            ++n5;
                        }
                        string4 = string.substring(n5);
                    } else if (n2 > 0 && !string.contains(" ")) {
                        string5 = "";
                        string4 = string;
                    }
                    ChatComponentText chatComponentText4 = new ChatComponentText(string4);
                    chatComponentText4.setChatStyle(iChatComponent2.getChatStyle().createShallowCopy());
                    chatComponentText4.setDate(iChatComponent2.getDate());
                    arrayList2.add(i + 1, chatComponentText4);
                }
                n4 = fontRenderer.getStringWidth(string5);
                chatComponentText3 = new ChatComponentText(string5);
                chatComponentText3.setChatStyle(iChatComponent2.getChatStyle().createShallowCopy());
                chatComponentText3.setDate(iChatComponent.getDate());
                bl3 = true;
            }
            if (n2 + n4 <= n) {
                n2 += n4;
                chatComponentText.appendSibling(chatComponentText3);
            } else {
                bl3 = true;
            }
            if (!bl3) continue;
            arrayList.add(chatComponentText);
            n2 = 0;
            chatComponentText = new ChatComponentText("");
            chatComponentText.setDate(iChatComponent.getDate());
        }
        arrayList.add(chatComponentText);
        return arrayList;
    }
}

