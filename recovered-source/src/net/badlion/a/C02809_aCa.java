/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02813_aCe;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06956_ap;

public enum C02809_aCa {
    IN_GAME(C01883_LC.cW("In Game"), "blc/textures/gui/icon/controller.png"),
    BLC(C01883_LC.cW("Badlion Client"), "blc/textures/gui/icon/flag.png"),
    BLC_DM(C01883_LC.cW("Badlion DMs"), "blc/textures/gui/icon/enveloppe.png");

    private final String name;
    private final String iconPath;
    private C02813_aCe selectedChat;
    private boolean buttonRendered = false;
    private int buttonWidth;
    private int buttonHeight;
    private int buttonXCoordinate;
    private int buttonYCoordinate;

    private C02809_aCa(String string2, String string3) {
        this.name = string2;
        this.iconPath = string3;
    }

    public String getName() {
        return C01883_LC.translate(this.name, new Object[0]);
    }

    public void setSelectedChat(C02813_aCe c02813_aCe) {
        this.selectedChat = c02813_aCe;
        if (this.selectedChat != null) {
            this.selectedChat.setHidden(false);
            this.selectedChat.bqb();
            if (C05125_db.jF != null) {
                C05125_db.jF.a(this.selectedChat);
            }
        }
    }

    public C02813_aCe getSelectedChat() {
        return this.selectedChat;
    }

    public boolean isMouseOverButton(int n, int n2) {
        return this.buttonRendered && C06956_ap.l(n, n2, this.buttonXCoordinate, this.buttonYCoordinate, this.buttonWidth, this.buttonHeight);
    }

    public void setButtonRendered(boolean bl) {
        this.buttonRendered = bl;
    }

    public void setButtonCoordinates(int n, int n2, int n3, int n4) {
        this.buttonWidth = n;
        this.buttonHeight = n2;
        this.buttonXCoordinate = n3;
        this.buttonYCoordinate = n4;
    }

    public int getNumberOfUnreadMessages() {
        int n = 0;
        for (C02813_aCe c02813_aCe : C05125_db.jF.MM().get((Object)this)) {
            if (c02813_aCe.isHidden()) continue;
            n += c02813_aCe.getNumberOfUnreadMessages();
        }
        return n;
    }

    public String getIcon() {
        return C05125_db.jl.a("category-" + this.name(), this.iconPath, true, true, true);
    }
}

