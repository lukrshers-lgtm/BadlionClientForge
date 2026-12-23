/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C02504_Wo;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02563_Xu;
import net.badlion.a.C02564_Xv;
import net.badlion.a.C03572_aQv;
import net.badlion.a.C03574_aQx;
import net.badlion.a.C03575_aQy;
import net.minecraft.client.gui.ChatLine;
import net.minecraft.client.gui.GuiNewChat;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;

public class C03487_aPP
implements C02504_Wo {
    private final GuiNewChat cVZ;

    public C03487_aPP(GuiNewChat guiNewChat) {
        this.cVZ = guiNewChat;
    }

    public GuiNewChat bJw() {
        return this.cVZ;
    }

    @Override
    public void j(C02555_Xm c02555_Xm) {
        this.cVZ.printChatMessage((IChatComponent)c02555_Xm.aju());
    }

    @Override
    public void p(String string, int n) {
        this.cVZ.printChatMessageWithOptionalDeletion(new ChatComponentText(string), n);
    }

    @Override
    public void afy() {
        this.cVZ.refreshChat();
    }

    @Override
    public List<C02555_Xm> dn(int n) {
        ArrayList<C02555_Xm> arrayList = new ArrayList<C02555_Xm>();
        List<ChatLine> list = this.cVZ.chatLines;
        for (int i = 0; i < n; ++i) {
            try {
                ChatLine chatLine = list.get(i);
                arrayList.add(new C03572_aQv(chatLine.getChatComponent()));
                continue;
            }
            catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                break;
            }
        }
        return arrayList;
    }

    @Override
    public boolean afz() {
        return this.cVZ.getChatOpen();
    }

    @Override
    public C02563_Xu afA() {
        return new C03574_aQx(this.cVZ.chatLines);
    }

    @Override
    public C02564_Xv ba(int n, int n2) {
        IChatComponent iChatComponent = this.cVZ.getChatComponent(n, n2);
        if (iChatComponent == null) {
            return null;
        }
        return new C03575_aQy(iChatComponent.getChatStyle());
    }

    @Override
    public void ep(String string) {
        this.cVZ.addToSentMessages(string);
    }
}

