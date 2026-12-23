/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.input.Keyboard
 *  org.lwjgl.input.Mouse
 */
package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import java.util.List;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C02809_aCa;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05367_iE;
import net.badlion.a.C05656_nc;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06227_yQ;
import net.badlion.clientcommon.hooks.C06405_m;
import net.badlion.clientcommon.mods.render.C06604_I;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.network.play.client.C14PacketTabComplete;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public class GuiChat
extends GuiScreen {
    private static final Logger logger = LogManager.getLogger();
    private String historyBuffer = "";
    private int sentHistoryCursor = -1;
    private boolean playerNamesFound;
    private boolean waitingOnAutocomplete;
    private int autocompleteIndex;
    private List<String> foundPlayerNames = Lists.newArrayList();
    public GuiTextField inputField;
    private String defaultInputFieldText = "";

    public GuiChat() {
    }

    public GuiChat(String string) {
        this.defaultInputFieldText = string;
    }

    @Override
    public void initGui() {
        Keyboard.enableRepeatEvents((boolean)true);
        this.sentHistoryCursor = this.mc.ingameGUI.getChatGUI().getSentMessages().size();
        this.inputField = new GuiTextField(0, this.fontRendererObj, 4, this.height - 12, this.width - 37, 12);
        this.inputField.setMaxStringLength(C05125_db.getInstance().getActiveModProfile().getChat().bdJ());
        this.inputField.setEnableBackgroundDrawing(false);
        this.inputField.setFocused(true);
        this.inputField.setText(this.defaultInputFieldText);
        this.inputField.setCanLoseFocus(false);
    }

    @Override
    public void onGuiClosed() {
        Keyboard.enableRepeatEvents((boolean)false);
        this.mc.ingameGUI.getChatGUI().resetScroll();
    }

    @Override
    public void updateScreen() {
        this.inputField.updateCursorCounter();
    }

    @Override
    protected void keyTyped(char c2, int n) {
        this.waitingOnAutocomplete = false;
        if (n == 15) {
            this.autocompletePlayerNames();
        } else {
            this.playerNamesFound = false;
        }
        if (n == 1) {
            this.mc.displayGuiScreen(null);
            C06227_yQ.bc(false);
        } else if (n != 28 && n != 156) {
            if (n == 200) {
                this.getSentHistory(-1);
            } else if (n == 208) {
                this.getSentHistory(1);
            } else if (n == 201) {
                this.mc.ingameGUI.getChatGUI().scroll(this.mc.ingameGUI.getChatGUI().getLineCount() - 1);
            } else if (n == 209) {
                this.mc.ingameGUI.getChatGUI().scroll(-this.mc.ingameGUI.getChatGUI().getLineCount() + 1);
            } else {
                this.inputField.textboxKeyTyped(c2, n);
            }
        } else {
            String string = this.inputField.getText().trim();
            if (string.length() > 0) {
                this.sendChatMessage(string);
            }
            this.mc.displayGuiScreen(null);
            C06227_yQ.bc(false);
        }
    }

    @Override
    public void handleMouseInput() {
        super.handleMouseInput();
        int n = Mouse.getEventDWheel();
        if (n != 0) {
            if (n > 1) {
                n = 1;
            }
            if (n < -1) {
                n = -1;
            }
            if (!GuiChat.isShiftKeyDown()) {
                n *= 7;
            }
            this.mc.ingameGUI.getChatGUI().scroll(n);
        }
    }

    @Override
    protected void mouseClicked(int n, int n2, int n3) {
        if (n3 == 0) {
            IChatComponent iChatComponent = this.mc.ingameGUI.getChatGUI().getChatComponent(Mouse.getX(), Mouse.getY());
            if (this.handleComponentClick(iChatComponent)) {
                return;
            }
            if (n > this.width - 29 && n < this.width - 17 && n2 > this.height - 14 && n2 < this.height - 2) {
                C05125_db.minecraft.k(C05125_db.jd.abQ().acN());
                C05125_db.jF.b(C02809_aCa.BLC);
                C05125_db.getInstance().fI().k(C05367_iE.class);
            }
            if (n > this.width - 14 && n < this.width - 2 && n2 > this.height - 14 && n2 < this.height - 2) {
                C05125_db.minecraft.k(C05125_db.jd.abQ().acN());
                C06223_yM c06223_yM = C05125_db.getInstance().fI().k(C05656_nc.rb());
                if (c06223_yM != null) {
                    ((C05656_nc)c06223_yM).d(C05125_db.getInstance().getWrapper().getActiveModProfile().getChat());
                }
            }
        }
        this.inputField.mouseClicked(n, n2, n3);
        super.mouseClicked(n, n2, n3);
    }

    @Override
    protected void setText(String string, boolean bl) {
        if (bl) {
            this.inputField.setText(string);
        } else {
            this.inputField.writeText(string);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void autocompletePlayerNames() {
        if (this.playerNamesFound) {
            this.inputField.deleteFromCursor(this.inputField.func_146197_a(-1, this.inputField.getCursorPosition(), false) - this.inputField.getCursorPosition());
            if (this.autocompleteIndex >= this.foundPlayerNames.size()) {
                this.autocompleteIndex = 0;
            }
        } else {
            int n = this.inputField.func_146197_a(-1, this.inputField.getCursorPosition(), false);
            this.foundPlayerNames.clear();
            this.autocompleteIndex = 0;
            String string = this.inputField.getText().substring(n).toLowerCase();
            String string2 = this.inputField.getText().substring(0, this.inputField.getCursorPosition());
            this.sendAutocompleteRequest(string2, string);
            if (this.foundPlayerNames.isEmpty()) {
                return;
            }
            this.playerNamesFound = true;
            this.inputField.deleteFromCursor(n - this.inputField.getCursorPosition());
        }
        if (this.foundPlayerNames.size() > 1) {
            StringBuilder stringBuilder = new StringBuilder();
            for (String string2 : this.foundPlayerNames) {
                if (stringBuilder.length() > 0) {
                    stringBuilder.append(", ");
                }
                stringBuilder.append(string2);
            }
            try {
                C06604_I.can = true;
                this.mc.ingameGUI.getChatGUI().printChatMessageWithOptionalDeletion(new ChatComponentText(stringBuilder.toString()), 1);
            }
            finally {
                C06604_I.can = false;
            }
        }
        this.inputField.writeText(this.foundPlayerNames.get(this.autocompleteIndex++));
    }

    private void sendAutocompleteRequest(String string, String string2) {
        if (string.length() >= 1) {
            List<String> list = C05125_db.minecraft.Vm().dT(string);
            if (!list.isEmpty()) {
                this.waitingOnAutocomplete = true;
                this.onAutocompleteResponse(list.toArray(new String[0]));
                return;
            }
            BlockPos blockPos = null;
            if (this.mc.objectMouseOver != null && this.mc.objectMouseOver.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK) {
                blockPos = this.mc.objectMouseOver.getBlockPos();
            }
            this.mc.thePlayer.sendQueue.addToSendQueue(new C14PacketTabComplete(string, blockPos));
            this.waitingOnAutocomplete = true;
        }
    }

    public void getSentHistory(int n) {
        int n2 = this.sentHistoryCursor + n;
        int n3 = this.mc.ingameGUI.getChatGUI().getSentMessages().size();
        if ((n2 = MathHelper.clamp_int(n2, 0, n3)) != this.sentHistoryCursor) {
            if (n2 == n3) {
                this.sentHistoryCursor = n3;
                this.inputField.setText(this.historyBuffer);
            } else {
                if (this.sentHistoryCursor == n3) {
                    this.historyBuffer = this.inputField.getText();
                }
                this.inputField.setText(this.mc.ingameGUI.getChatGUI().getSentMessages().get(n2));
                this.sentHistoryCursor = n2;
            }
        }
    }

    @Override
    public void drawScreen(int n, int n2, float f2) {
        boolean bl;
        GuiChat.drawRect(2, this.height - 14, this.width - 32, this.height - 2, Integer.MIN_VALUE);
        this.inputField.drawTextBox();
        IChatComponent iChatComponent = this.mc.ingameGUI.getChatGUI().getChatComponent(Mouse.getX(), Mouse.getY());
        if (iChatComponent != null && iChatComponent.getChatStyle().getChatHoverEvent() != null) {
            this.handleComponentHover(iChatComponent, n, n2);
        }
        GuiChat.drawRect(this.width - 29, this.height - 14, this.width - 17, this.height - 2, Integer.MIN_VALUE);
        C05125_db.jl.c(C05272_gP.ys);
        boolean bl2 = bl = n > this.width - 29 && n < this.width - 17 && n2 > this.height - 14 && n2 < this.height - 2;
        if (bl) {
            C05125_db.iW.color(0.17f, 0.68f, 0.86f, 1.0f);
        } else {
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        }
        GuiChat.drawModalRectWithCustomSizedTexture(this.width - 27, this.height - 12, 0.0f, 0.0f, 8, 8, 8.0f, 8.0f);
        if (C05125_db.jF.MK()) {
            C05265_gI.b((float)(this.width - 27 + 8), (float)(this.height - 16), 4.0f, 4.0f, 2.0f, new C02797_aCO(-65536));
        }
        GuiChat.drawRect(this.width - 14, this.height - 14, this.width - 2, this.height - 2, Integer.MIN_VALUE);
        C05125_db.jl.c(C05272_gP.vv);
        boolean bl3 = bl = n > this.width - 14 && n < this.width - 2 && n2 > this.height - 14 && n2 < this.height - 2;
        if (bl) {
            C05125_db.iW.color(0.17f, 0.68f, 0.86f, 1.0f);
        } else {
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        }
        GuiChat.drawModalRectWithCustomSizedTexture(this.width - 12, this.height - 12, 0.0f, 0.0f, 8, 8, 8.0f, 8.0f);
        super.drawScreen(n, n2, f2);
    }

    public void onAutocompleteResponse(String[] stringArray) {
        stringArray = C06405_m.a(stringArray, this.inputField.getText());
        if (this.waitingOnAutocomplete) {
            this.playerNamesFound = false;
            this.foundPlayerNames.clear();
            for (String string : stringArray) {
                if (string.length() <= 0) continue;
                this.foundPlayerNames.add(string);
            }
            String string = this.inputField.getText().substring(this.inputField.func_146197_a(-1, this.inputField.getCursorPosition(), false));
            String string2 = StringUtils.getCommonPrefix((String[])stringArray);
            if (string2.length() > 0 && !string.equalsIgnoreCase(string2)) {
                this.inputField.deleteFromCursor(this.inputField.func_146197_a(-1, this.inputField.getCursorPosition(), false) - this.inputField.getCursorPosition());
                this.inputField.writeText(string2);
            } else if (this.foundPlayerNames.size() > 0) {
                this.playerNamesFound = true;
                this.autocompletePlayerNames();
                this.autocompleteIndex = 0;
            }
        }
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }
}

