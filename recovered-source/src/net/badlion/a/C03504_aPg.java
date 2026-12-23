/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  tv.twitch.chat.ChatUserInfo
 */
package net.badlion.a;

import net.badlion.a.C02380_UW;
import net.badlion.a.C02411_VA;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C02509_Wt;
import net.badlion.a.C02510_Wu;
import net.badlion.a.C03491_aPT;
import net.badlion.a.C03492_aPU;
import net.badlion.a.C03505_aPh;
import net.badlion.a.C03506_aPi;
import net.badlion.a.C06223_yM;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiConfirmOpenLink;
import net.minecraft.client.gui.GuiIngameMenu;
import net.minecraft.client.gui.GuiLanguage;
import net.minecraft.client.gui.GuiMainMenu;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.gui.GuiOptions;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiSelectWorld;
import net.minecraft.client.gui.GuiYesNo;
import net.minecraft.client.gui.GuiYesNoCallback;
import net.minecraft.client.gui.stream.GuiTwitchUserMode;
import net.minecraft.client.multiplayer.GuiConnecting;
import net.minecraft.client.multiplayer.ServerData;
import tv.twitch.chat.ChatUserInfo;

public class C03504_aPg
implements C02411_VA {
    @Override
    public C02508_Ws a(C02510_Wu c02510_Wu, String string, String string2, int n) {
        return new C03491_aPT(new GuiYesNo(new C03505_aPh(this, c02510_Wu), string, string2, n));
    }

    @Override
    public C02508_Ws l(C02508_Ws c02508_Ws) {
        GuiScreen guiScreen = c02508_Ws instanceof C03491_aPT ? ((C03491_aPT)c02508_Ws).bJx() : (GuiScreen)((Object)c02508_Ws);
        return new C03491_aPT(new GuiLanguage(guiScreen, Minecraft.getMinecraft().gameSettings, Minecraft.getMinecraft().getLanguageManager()));
    }

    @Override
    public C02508_Ws m(C02508_Ws c02508_Ws) {
        GuiScreen guiScreen = c02508_Ws instanceof C03491_aPT ? ((C03491_aPT)c02508_Ws).bJx() : (GuiScreen)((Object)c02508_Ws);
        return new C03491_aPT(new GuiOptions(guiScreen, Minecraft.getMinecraft().gameSettings));
    }

    @Override
    public C02508_Ws n(C02508_Ws c02508_Ws) {
        return new C03491_aPT(new GuiMultiplayer(((C03491_aPT)c02508_Ws).bJx()));
    }

    @Override
    public C02508_Ws a(C02508_Ws c02508_Ws, String string, boolean bl) {
        GuiScreen guiScreen = c02508_Ws instanceof C03491_aPT ? ((C03491_aPT)c02508_Ws).bJx() : (GuiScreen)((Object)c02508_Ws);
        return new C03491_aPT(new GuiConnecting(guiScreen, Minecraft.getMinecraft(), new ServerData("", string, false)));
    }

    @Override
    public C02508_Ws o(C02508_Ws c02508_Ws) {
        GuiScreen guiScreen = c02508_Ws instanceof C03491_aPT ? ((C03491_aPT)c02508_Ws).bJx() : (GuiScreen)((Object)c02508_Ws);
        return new C03491_aPT(new GuiSelectWorld(guiScreen));
    }

    @Override
    public C02508_Ws a(C02510_Wu c02510_Wu, String string, int n, boolean bl) {
        return new C03491_aPT(new GuiConfirmOpenLink((GuiYesNoCallback)new C03506_aPi(this, c02510_Wu), string, n, bl));
    }

    @Override
    public C02508_Ws a(C02380_UW c02380_UW) {
        ChatUserInfo chatUserInfo = Minecraft.getMinecraft().getTwitchStream().func_152926_a(c02380_UW.getValue());
        if (chatUserInfo != null) {
            return new C03491_aPT(new GuiTwitchUserMode(Minecraft.getMinecraft().getTwitchStream(), chatUserInfo));
        }
        return null;
    }

    @Override
    public C02508_Ws acL() {
        return new C03491_aPT(new GuiMainMenu());
    }

    @Override
    public C02508_Ws acM() {
        return new C03491_aPT(new GuiIngameMenu());
    }

    @Override
    public C02509_Wt acN() {
        return new C03492_aPU();
    }

    @Override
    public C02509_Wt u(Class<? extends C06223_yM> clazz) {
        return new C03492_aPU(clazz);
    }
}

