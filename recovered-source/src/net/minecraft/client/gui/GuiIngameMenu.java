/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.input.Keyboard
 */
package net.minecraft.client.gui;

import net.badlion.a.C01403_C;
import net.badlion.a.C01803_Jc;
import net.badlion.a.C01804_Jd;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C05125_db;
import net.badlion.a.C05321_hL;
import net.badlion.clientcommon.hooks.C06400_h;
import net.badlion.clientcommon.util.C06999_bf;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.resources.I18n;
import org.lwjgl.input.Keyboard;

public class GuiIngameMenu
extends GuiScreen {
    private boolean confirmDisconnect;
    private int field_146445_a;
    private int field_146444_f;
    private GuiButton pauseReplayButton = null;
    private C06999_bf searchContainer = null;

    @Override
    public void initGui() {
        this.field_146445_a = 0;
        this.buttonList.clear();
        int n = -16;
        boolean bl = true;
        this.buttonList.add(new GuiButton(4, this.width / 2 - 100, this.height / 4 + 24 + n, I18n.format("menu.returnToGame", new Object[0])));
        this.buttonList.add(new GuiButton(5, this.width / 2 - 100, this.height / 4 + 48 + n, 98, 20, C01883_LC.b("Emotes", new Object[0])));
        this.buttonList.add(new C01403_C("MC_cosmeticEscBtn", C05125_db.getInstance().eY().bsQ() ? new C01803_Jc() : null, 6, this.width / 2 + 2, this.height / 4 + 48 + n, 98, 20, C01883_LC.b("Cosmetics", new Object[0])));
        this.buttonList.add(new GuiButton(8, this.width / 2 - 100, this.height / 4 + 72 + n, C01883_LC.b("Mods", new Object[0])));
        this.buttonList.add(new GuiButton(9, this.width / 2 - 100, this.height / 4 + 96 + n, 98, 20, C01883_LC.b("Server List", new Object[0])));
        this.buttonList.add(new C01403_C("MC_premiumEscMenuBtn", new C01803_Jc().a(C01804_Jd.NEW_USER), 10, this.width / 2 + 2, this.height / 4 + 96 + n, 98, 20, C01883_LC.b("Premium", new Object[0])));
        this.buttonList.add(new GuiButton(0, this.width / 2 - 100, this.height / 4 + 120 + n, 98, 20, C01883_LC.b("MC Options", new Object[0])));
        this.buttonList.add(new GuiButton(7, this.width / 2 + 2, this.height / 4 + 120 + n, 98, 20, C01883_LC.b("BLC Options", new Object[0])));
        this.pauseReplayButton = new GuiButton(15, this.width / 2 - 100, this.height / 4 + 144 + n, 98, 20, C05125_db.getInstance().getActiveModProfile().getReplay().isPaused() ? C01883_LC.b("Resume Recording", new Object[0]) : C01883_LC.b("Pause Recording", new Object[0]));
        if (C05125_db.getInstance().getActiveModProfile() != null && C05125_db.getInstance().getActiveModProfile().getReplay().isEnabled()) {
            if (C05125_db.getInstance().fC().isRecording() || C05125_db.getInstance().getActiveModProfile().getReplay().isPaused()) {
                this.buttonList.add(new GuiButton(14, this.width / 2 + 2, this.height / 4 + 144 + n, 98, 20, C01883_LC.b("Stop Recording", new Object[0])));
                this.buttonList.add(this.pauseReplayButton);
            } else {
                this.buttonList.add(new GuiButton(14, this.width / 2 - 100, this.height / 4 + 144 + n, C01883_LC.b("Start Recording", new Object[0])));
            }
            n = (byte)(n + 24);
        }
        GuiButton guiButton = new GuiButton(1, this.width / 2 - 100, this.height / 4 + 144 + n, I18n.format("menu.returnToMenu", new Object[0]));
        this.buttonList.add(guiButton);
        if (!this.mc.isIntegratedServerRunning()) {
            guiButton.displayString = I18n.format("menu.disconnect", new Object[0]);
        }
        this.buttonList.add(new GuiButton(11, 5, this.height - 25, 98, 20, C01883_LC.b("Reload Resources", new Object[0])));
        this.searchContainer = new C06999_bf(this.width - 98 - 5, this.height - 25, 98, 20);
    }

    @Override
    protected void mouseClicked(int n, int n2, int n3) {
        if (!C06999_bf.hP || !this.searchContainer.ar(n, n2, n3)) {
            super.mouseClicked(n, n2, n3);
        }
    }

    @Override
    protected void keyTyped(char c2, int n) {
        Keyboard.enableRepeatEvents((boolean)true);
        if (C06999_bf.hP && this.searchContainer.isFocused()) {
            this.searchContainer.f(c2, n);
        } else {
            super.keyTyped(c2, n);
        }
    }

    @Override
    public void onResize(Minecraft minecraft, int n, int n2) {
        super.onResize(minecraft, n, n2);
        C05125_db.getInstance().fI().m(C05321_hL.class);
    }

    @Override
    protected void actionPerformed(GuiButton guiButton) {
        switch (guiButton.id) {
            case 0: {
                C05125_db.jg.cQ();
                break;
            }
            case 1: {
                if (C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getSmartDisconnect().booleanValue() && !this.confirmDisconnect) {
                    guiButton.displayString = C01883_LC.b((Object)((Object)C02489_WZ.RED) + "Confirm Disconnect", new Object[0]);
                    this.confirmDisconnect = true;
                    break;
                }
                C05125_db.jg.cS();
            }
            default: {
                break;
            }
            case 4: {
                this.mc.displayGuiScreen(null);
                this.mc.setIngameFocus();
                break;
            }
            case 5: {
                C05125_db.jg.abw();
                break;
            }
            case 6: {
                C05125_db.jg.abz();
                break;
            }
            case 7: {
                C05125_db.jg.aby();
                break;
            }
            case 8: {
                C05125_db.jg.abB();
                break;
            }
            case 9: {
                C05125_db.jg.abx();
                break;
            }
            case 10: {
                C05125_db.jg.abA();
                break;
            }
            case 11: {
                C05125_db.jg.cT();
                break;
            }
            case 12: {
                C05125_db.jg.cO();
                break;
            }
            case 13: {
                C05125_db.jg.cN();
                break;
            }
            case 14: {
                if (C05125_db.getInstance().fC().isRecording() || C05125_db.getInstance().getActiveModProfile().getReplay().isPaused()) {
                    if (C05125_db.getInstance().getActiveModProfile().getReplay().isPaused()) {
                        C05125_db.getInstance().getActiveModProfile().getReplay().azZ();
                    }
                    C05125_db.getInstance().fC().stopRecording();
                    guiButton.displayString = C01883_LC.b("Start Recording", new Object[0]);
                    guiButton.width = 200;
                    guiButton.xPosition = this.width / 2 - 100;
                    this.buttonList.remove(this.pauseReplayButton);
                    break;
                }
                C05125_db.getInstance().fC().startRecording();
                guiButton.displayString = C01883_LC.b("Stop Recording", new Object[0]);
                guiButton.width = 98;
                guiButton.xPosition = this.width / 2 + 2;
                this.buttonList.add(this.pauseReplayButton);
                this.pauseReplayButton.displayString = C05125_db.getInstance().getActiveModProfile().getReplay().isPaused() ? C01883_LC.b("Resume Recording", new Object[0]) : C01883_LC.b("Pause Recording", new Object[0]);
                break;
            }
            case 15: {
                C05125_db.getInstance().getActiveModProfile().getReplay().azZ();
                guiButton.displayString = C05125_db.getInstance().getActiveModProfile().getReplay().isPaused() ? C01883_LC.b("Resume Recording", new Object[0]) : C01883_LC.b("Pause Recording", new Object[0]);
            }
        }
    }

    @Override
    public void updateScreen() {
        super.updateScreen();
        ++this.field_146444_f;
    }

    @Override
    public void drawScreen(int n, int n2, float f2) {
        if (!C06400_h.KT()) {
            this.drawDefaultBackground();
        }
        super.drawScreen(n, n2, f2);
        if (C06999_bf.hP) {
            this.searchContainer.render(n, n2);
        }
    }
}

