/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.input.Mouse
 */
package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C03572_aQv;
import net.badlion.a.C03574_aQx;
import net.badlion.a.C03919_afo;
import net.badlion.a.C05125_db;
import net.badlion.a.C05165_eO;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.mods.render.C06604_I;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C07004_bk;
import net.badlion.clientcommon.util.C07056_h;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ChatLine;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.GuiUtilRenderComponents;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.event.HoverEvent;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatStyle;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Mouse;

public class GuiNewChat
extends Gui {
    private static final Logger logger = LogManager.getLogger();
    private final Minecraft mc;
    private final List<String> sentMessages = Lists.newArrayList();
    public final List<ChatLine> chatLines = Lists.newArrayList();
    private final List<ChatLine> drawnChatLines = Lists.newArrayList();
    private final Map<ChatLine, IChatComponent> drawnChatLineToText = new HashMap<ChatLine, IChatComponent>();
    private int scrollPos;
    private boolean isScrolled;

    public GuiNewChat(Minecraft minecraft) {
        this.mc = minecraft;
    }

    public void drawChat(int n) {
        if (C05125_db.getInstance().getWrapper().getActiveModProfile().getChat().bdE()) {
            return;
        }
        if (this.mc.gameSettings.chatVisibility != EntityPlayer.EnumChatVisibility.HIDDEN) {
            C06604_I c06604_I = Wrapper.getInstance().getActiveModProfile().getChat();
            int n2 = this.getLineCount();
            boolean bl = false;
            int n3 = 0;
            int n4 = this.drawnChatLines.size();
            float f2 = this.mc.gameSettings.chatOpacity * 0.9f + 0.1f;
            boolean bl2 = C05125_db.getInstance().fD().shouldRender();
            if (n4 > 0 || bl2) {
                int n5;
                int n6;
                int n7;
                int n8;
                if (this.getChatOpen() || bl2) {
                    bl = true;
                }
                float f3 = this.getChatScale();
                int n9 = MathHelper.ceiling_float_int((float)this.getChatWidth() / f3);
                C06920_aF.glPushMatrix();
                C06920_aF.glTranslatef(2.0f, 20.0f, 0.0f);
                C06920_aF.glScalef(f3, f3, 1.0f);
                int n10 = c06604_I.bdv() + 9;
                for (n8 = 0; n8 + this.scrollPos < this.drawnChatLines.size() && n8 < n2; ++n8) {
                    boolean bl3;
                    ChatLine chatLine = this.drawnChatLines.get(n8 + this.scrollPos);
                    if (chatLine == null || (n7 = n - chatLine.getUpdatedCounter()) >= 200 && !bl) continue;
                    double d2 = (double)n7 / 200.0;
                    d2 = 1.0 - d2;
                    d2 *= 10.0;
                    d2 = MathHelper.clamp_double(d2, 0.0, 1.0);
                    d2 *= d2;
                    n6 = (int)(255.0 * d2);
                    if (bl) {
                        n6 = 255;
                    }
                    n6 = (int)((float)n6 * f2);
                    ++n3;
                    if (n6 <= 3) continue;
                    n5 = c06604_I.bdu();
                    if (n8 == 0 && c06604_I.isEnabled() && c06604_I.bdG().booleanValue()) {
                        float f4 = System.currentTimeMillis() - chatLine.getChatComponent().getDate().getTime();
                        float f5 = c06604_I.bdH().floatValue() * 1000.0f;
                        n10 = f4 >= 0.0f && f4 <= f5 ? (int)((float)n10 - f4 / f5 * 9.0f) : (n10 -= 9);
                    } else {
                        n10 -= 9;
                    }
                    GuiNewChat.drawRect(n5, n10 - 9, n5 + n9 + 4, n10, c06604_I.isEnabled() ? c06604_I.bdy().brd() : n6 / 2 << 24);
                    IChatComponent iChatComponent = chatLine.getChatComponent();
                    String string = c06604_I.a(iChatComponent.getDate());
                    if (string != null) {
                        iChatComponent = new ChatComponentText(string).appendSibling(iChatComponent);
                    }
                    if (C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().triviaAskerSolver.aVa()) {
                        iChatComponent = (IChatComponent)C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().triviaAskerSolver.a(new C03572_aQv(iChatComponent), true).aju();
                    }
                    if (!(bl3 = C05125_db.jn.Mm())) {
                        GlStateManager.enableBlend();
                    }
                    if (bl3) {
                        C05125_db.jn.a(C07004_bk.N08588_b.GUI_INGAME_BLUR, chatLine.getRenderStringId(), (C02555_Xm)new C03572_aQv(iChatComponent), n5, n10 - 8, 0xFFFFFF + (n6 << 24), true);
                    } else {
                        this.mc.fontRendererObj.drawStringWithShadow(iChatComponent.getFormattedText(), n5, n10 - 8, 0xFFFFFF + (n6 << 24));
                    }
                    if (bl3) continue;
                    GlStateManager.disableAlpha();
                    GlStateManager.disableBlend();
                }
                if (bl && n4 != 0) {
                    n8 = this.mc.fontRendererObj.FONT_HEIGHT;
                    C06920_aF.glTranslatef(-3.0f, 0.0f, 0.0f);
                    int n11 = n4 * n8 + n4;
                    n7 = n3 * n8 + n3;
                    int n12 = this.scrollPos * n7 / n4;
                    int n13 = n7 * n7 / n11;
                    if (n11 != n7) {
                        n6 = n12 > 0 ? 170 : 96;
                        n5 = this.isScrolled ? 0xCC3333 : 0x3333AA;
                        GuiNewChat.drawRect(c06604_I.bdu(), -n12 + c06604_I.bdv(), 2 + c06604_I.bdu(), -n12 - n13 + c06604_I.bdv(), n5 + (n6 << 24));
                        GuiNewChat.drawRect(2 + c06604_I.bdu(), -n12 + c06604_I.bdv(), 1 + c06604_I.bdu(), -n12 - n13 + c06604_I.bdv(), 0xCCCCCC + (n6 << 24));
                    }
                }
                C06920_aF.glPopMatrix();
            }
        }
    }

    public void clearChatMessages() {
        this.drawnChatLines.clear();
        this.chatLines.clear();
        this.sentMessages.clear();
        this.drawnChatLineToText.clear();
    }

    public void printChatMessage(IChatComponent iChatComponent) {
        this.printChatMessageWithOptionalDeletion(iChatComponent, 0);
    }

    public void printChatMessageWithOptionalDeletion(IChatComponent iChatComponent, int n) {
        C03572_aQv c03572_aQv = new C03572_aQv(iChatComponent.createCopy());
        ArrayList<C02555_Xm> arrayList = new ArrayList<C02555_Xm>();
        for (IChatComponent iChatComponent2 : this.splitForRender(iChatComponent)) {
            arrayList.add(new C03572_aQv(iChatComponent2));
        }
        C05165_eO c05165_eO = new C05165_eO(c03572_aQv, arrayList, () -> new C03574_aQx(this.drawnChatLines));
        Wrapper.getInstance().getActiveModProfile().passEvent(c05165_eO);
        if (c05165_eO.isCancelled()) {
            return;
        }
        c03572_aQv = (C03572_aQv)c05165_eO.kE();
        c03572_aQv = (C03572_aQv)C05125_db.getInstance().getWrapper().getActiveModProfile().getChat().B(c03572_aQv);
        iChatComponent = c03572_aQv.bJI();
        this.setChatLine(iChatComponent, n, this.mc.ingameGUI.getUpdateCounter(), false);
        logger.info("[CHAT] " + iChatComponent.getUnformattedText());
    }

    private List<IChatComponent> splitForRender(IChatComponent iChatComponent) {
        C06604_I c06604_I = Wrapper.getInstance().getActiveModProfile().getChat();
        int n = MathHelper.floor_float((float)this.getChatWidth() / this.getChatScale());
        int n2 = this.mc.fontRendererObj.getStringWidth(c06604_I.a(iChatComponent.getDate()));
        return GuiUtilRenderComponents.splitText(iChatComponent, n - n2, this.mc.fontRendererObj, false, false);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setChatLine(IChatComponent iChatComponent, int n, int n2, boolean bl) {
        boolean bl2 = C07056_h.cCy;
        C07056_h.cCy = C05125_db.jn.Mm();
        iChatComponent = (IChatComponent)C03919_afo.nickManager.apply(new C03572_aQv(iChatComponent)).aju();
        try {
            if (n != 0) {
                this.deleteChatLine(n);
            }
            List<IChatComponent> list = this.splitForRender(iChatComponent);
            boolean bl3 = this.getChatOpen();
            for (IChatComponent object : list) {
                if (bl3 && this.scrollPos > 0) {
                    this.isScrolled = true;
                    this.scroll(1);
                }
                this.drawnChatLines.add(0, new ChatLine(n2, object, n));
                this.drawnChatLineToText.put(this.drawnChatLines.get(0), iChatComponent);
            }
            C06604_I c06604_I = C05125_db.getInstance().getWrapper().getActiveModProfile().getChat();
            if (!c06604_I.bdw().getValue().booleanValue()) {
                while (this.drawnChatLines.size() > c06604_I.bdx().getValue().intValue()) {
                    ChatLine chatLine = this.drawnChatLines.remove(this.drawnChatLines.size() - 1);
                    this.drawnChatLineToText.remove(chatLine);
                }
            }
            if (!bl) {
                this.chatLines.add(0, new ChatLine(n2, iChatComponent, n));
                if (!c06604_I.bdw().getValue().booleanValue()) {
                    while (this.chatLines.size() > c06604_I.bdx().getValue().intValue()) {
                        this.chatLines.remove(this.chatLines.size() - 1);
                    }
                }
            }
        }
        finally {
            C07056_h.cCy = bl2;
        }
    }

    public void refreshChat() {
        this.drawnChatLines.clear();
        this.drawnChatLineToText.clear();
        this.resetScroll();
        for (int i = this.chatLines.size() - 1; i >= 0; --i) {
            ChatLine chatLine = this.chatLines.get(i);
            this.setChatLine(chatLine.getChatComponent(), chatLine.getChatLineID(), chatLine.getUpdatedCounter(), true);
        }
    }

    public List<String> getSentMessages() {
        return this.sentMessages;
    }

    public void addToSentMessages(String string) {
        if (this.sentMessages.isEmpty() || !this.sentMessages.get(this.sentMessages.size() - 1).equals(string)) {
            this.sentMessages.add(string);
        }
    }

    public void resetScroll() {
        this.scrollPos = 0;
        this.isScrolled = false;
    }

    public void scroll(int n) {
        HoverEvent hoverEvent;
        ChatStyle chatStyle;
        IChatComponent iChatComponent = this.getChatComponent(Mouse.getX(), Mouse.getY());
        if (iChatComponent != null && !(chatStyle = iChatComponent.getChatStyle()).isEmpty() && (hoverEvent = chatStyle.getChatHoverEvent()) != null && hoverEvent.getAction() == HoverEvent.Action.SHOW_TEXT) {
            return;
        }
        this.scrollPos += n;
        int n2 = this.drawnChatLines.size();
        if (this.scrollPos > n2 - this.getLineCount()) {
            this.scrollPos = n2 - this.getLineCount();
        }
        if (this.scrollPos <= 0) {
            this.scrollPos = 0;
            this.isScrolled = false;
        }
        C05125_db.jK.bz(0);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public IChatComponent getChatComponent(int n, int n2) {
        boolean bl = C07056_h.cCy;
        C07056_h.cCy = C05125_db.jn.Mm();
        C06604_I c06604_I = Wrapper.getInstance().getActiveModProfile().getChat();
        try {
            ChatLine chatLine;
            if (!this.getChatOpen()) {
                IChatComponent iChatComponent = null;
                return iChatComponent;
            }
            ScaledResolution scaledResolution = new ScaledResolution(this.mc);
            int n3 = scaledResolution.getScaleFactor();
            float f2 = this.getChatScale();
            int n4 = n / n3 - 3;
            int n5 = n2 / n3 - 27;
            n4 = MathHelper.floor_float((float)n4 / f2);
            n5 = MathHelper.floor_float((float)n5 / f2);
            n4 += c06604_I.bdu();
            n5 += c06604_I.bdv();
            if (this.drawnChatLines.size() > 0) {
                chatLine = this.drawnChatLines.get(0);
                float f3 = System.currentTimeMillis() - chatLine.getChatComponent().getDate().getTime();
                float f4 = c06604_I.bdH().floatValue() * 1000.0f;
                if (f3 >= 0.0f && f3 <= f4) {
                    n4 = (int)((float)n4 + f3 / f4 * 9.0f);
                }
            }
            if (n4 >= 0 && n5 >= 0) {
                int n6 = Math.min(this.getLineCount(), this.drawnChatLines.size());
                if (n4 <= MathHelper.floor_float((float)this.getChatWidth() / this.getChatScale()) && n5 < this.mc.fontRendererObj.FONT_HEIGHT * n6 + n6 && n5 < this.getChatHeight()) {
                    int n7 = n5 / this.mc.fontRendererObj.FONT_HEIGHT + this.scrollPos;
                    if (n7 >= 0 && n7 < this.drawnChatLines.size()) {
                        ChatLine chatLine2 = this.drawnChatLines.get(n7);
                        String string = EnumChatFormatting.getTextWithoutFormattingCodes(this.drawnChatLineToText.get(chatLine2).getUnformattedText());
                        c06604_I.kw(string);
                        int n8 = 0;
                        n8 += this.mc.fontRendererObj.getStringWidth(c06604_I.a(chatLine2.getChatComponent().getDate()));
                        for (IChatComponent iChatComponent : chatLine2.getChatComponent()) {
                            if (!(iChatComponent instanceof ChatComponentText) || (n8 += this.mc.fontRendererObj.getStringWidth(GuiUtilRenderComponents.func_178909_a(((ChatComponentText)iChatComponent).getChatComponentText_TextValue(), false))) <= n4) continue;
                            IChatComponent iChatComponent2 = iChatComponent;
                            return iChatComponent2;
                        }
                    }
                    IChatComponent iChatComponent = null;
                    return iChatComponent;
                }
                IChatComponent iChatComponent = null;
                return iChatComponent;
            }
            c06604_I.kw(null);
            chatLine = null;
            return chatLine;
        }
        finally {
            C07056_h.cCy = bl;
        }
    }

    public boolean getChatOpen() {
        return this.mc.currentScreen instanceof GuiChat;
    }

    public void deleteChatLine(int n) {
        ChatLine chatLine;
        Iterator<ChatLine> iterator = this.drawnChatLines.iterator();
        while (iterator.hasNext()) {
            chatLine = iterator.next();
            if (chatLine.getChatLineID() != n) continue;
            iterator.remove();
            this.drawnChatLineToText.remove(chatLine);
        }
        iterator = this.chatLines.iterator();
        while (iterator.hasNext()) {
            chatLine = iterator.next();
            if (chatLine.getChatLineID() != n) continue;
            iterator.remove();
            break;
        }
    }

    public int getChatWidth() {
        return GuiNewChat.calculateChatboxWidth(this.mc.gameSettings.chatWidth);
    }

    public int getChatHeight() {
        return GuiNewChat.calculateChatboxHeight(this.getChatOpen() || C05125_db.getInstance().fD().shouldRender() ? this.mc.gameSettings.chatHeightFocused : this.mc.gameSettings.chatHeightUnfocused);
    }

    public float getChatScale() {
        return this.mc.gameSettings.chatScale;
    }

    public static int calculateChatboxWidth(float f2) {
        int n = 320;
        int n2 = 40;
        return MathHelper.floor_float(f2 * (float)(n - n2) + (float)n2);
    }

    public static int calculateChatboxHeight(float f2) {
        int n = 180;
        int n2 = 20;
        return MathHelper.floor_float(f2 * (float)(n - n2) + (float)n2);
    }

    public int getLineCount() {
        return this.getChatHeight() / 9;
    }
}

