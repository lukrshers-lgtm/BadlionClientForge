/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.input.Keyboard
 *  org.lwjgl.input.Mouse
 */
package net.minecraft.client.gui.inventory;

import net.badlion.a.C03637_aaX;
import net.badlion.a.C04083_ait;
import net.badlion.a.C05125_db;
import net.badlion.a.C06227_yQ;
import net.badlion.clientcommon.util.C07056_h;
import net.minecraft.block.Block;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.resources.I18n;
import net.minecraft.init.Blocks;
import net.minecraft.network.play.client.C12PacketUpdateSign;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.util.ChatAllowedCharacters;
import net.minecraft.util.ChatComponentText;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public class GuiEditSign
extends GuiScreen {
    public TileEntitySign tileSign;
    private int updateCounter;
    private int editLine;
    private GuiButton doneBtn;

    public GuiEditSign(TileEntitySign tileEntitySign) {
        this.tileSign = tileEntitySign;
    }

    @Override
    public void initGui() {
        C06227_yQ.bc(true);
        this.buttonList.clear();
        Keyboard.enableRepeatEvents((boolean)true);
        this.doneBtn = new GuiButton(0, this.width / 2 - 100, this.height / 4 + 120, I18n.format("gui.done", new Object[0]));
        this.buttonList.add(this.doneBtn);
        this.tileSign.setEditable(false);
    }

    @Override
    public void onGuiClosed() {
        Keyboard.enableRepeatEvents((boolean)false);
        NetHandlerPlayClient netHandlerPlayClient = this.mc.getNetHandler();
        if (netHandlerPlayClient != null) {
            C04083_ait.bie.aOu();
            netHandlerPlayClient.addToSendQueue(new C12PacketUpdateSign(this.tileSign.getPos(), this.tileSign.signText));
        }
        this.tileSign.setEditable(true);
        C06227_yQ.bc(false);
    }

    @Override
    public void updateScreen() {
        ++this.updateCounter;
    }

    @Override
    protected void actionPerformed(GuiButton guiButton) {
        if (guiButton.enabled && guiButton.id == 0) {
            this.tileSign.markDirty();
            for (int i = 0; i < 4; ++i) {
                this.tileSign.formattedText[i] = null;
                this.tileSign.unformattedText[i] = null;
            }
            this.mc.displayGuiScreen(null);
        }
    }

    @Override
    protected void keyTyped(char c2, int n) {
        if (n == 200) {
            this.editLine = this.editLine - 1 & 3;
        }
        if (n == 208 || n == 28 || n == 156) {
            this.editLine = this.editLine + 1 & 3;
        }
        String string = this.tileSign.signText[this.editLine].getUnformattedText();
        if (n == 14 && string.length() > 0) {
            string = string.substring(0, string.length() - 1);
        }
        boolean bl = C07056_h.cCy;
        C07056_h.cCy = C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().hasSignOptimizations();
        if (ChatAllowedCharacters.isAllowedCharacter(c2) && this.fontRendererObj.getStringWidth(string + c2) <= 90) {
            string = string + c2;
        }
        C07056_h.cCy = bl;
        this.tileSign.signText[this.editLine] = new ChatComponentText(string);
        this.tileSign.formattedText[this.editLine] = null;
        this.tileSign.unformattedText[this.editLine] = null;
        if (n == 1) {
            this.actionPerformed(this.doneBtn);
        }
    }

    @Override
    public void drawScreen(int n, int n2, float f2) {
        if (C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().bgW.aHv()) {
            return;
        }
        boolean bl = C03637_aaX.a(C03637_aaX.N04710_c.MISC_INVENTORY);
        if (bl) {
            n = Mouse.getX() * this.width / this.mc.displayWidth;
            n2 = this.height - Mouse.getY() * this.height / this.mc.displayHeight - 1;
        }
        this.drawDefaultBackground();
        this.drawCenteredString(this.fontRendererObj, I18n.format("sign.edit", new Object[0]), this.width / 2, 40, 0xFFFFFF);
        C04083_ait.bie.bs(this.width / 2, 55);
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.pushMatrix();
        GlStateManager.translate(this.width / 2, 0.0f, 50.0f);
        float f3 = 93.75f;
        GlStateManager.scale(-f3, -f3, -f3);
        GlStateManager.rotate(180.0f, 0.0f, 1.0f, 0.0f);
        Block block = this.tileSign.getBlockType();
        if (block == Blocks.standing_sign) {
            float f4 = (float)(this.tileSign.getBlockMetadata() * 360) / 16.0f;
            GlStateManager.rotate(f4, 0.0f, 1.0f, 0.0f);
            GlStateManager.translate(0.0f, -1.0625f, 0.0f);
        } else {
            int n3 = this.tileSign.getBlockMetadata();
            float f5 = 0.0f;
            if (n3 == 2) {
                f5 = 180.0f;
            }
            if (n3 == 4) {
                f5 = 90.0f;
            }
            if (n3 == 5) {
                f5 = -90.0f;
            }
            GlStateManager.rotate(f5, 0.0f, 1.0f, 0.0f);
            GlStateManager.translate(0.0f, -1.0625f, 0.0f);
        }
        if (this.updateCounter / 6 % 2 == 0) {
            this.tileSign.lineBeingEdited = this.editLine;
        }
        TileEntityRendererDispatcher.instance.renderTileEntityAt(this.tileSign, -0.5, -0.75, -0.5, 0.0f);
        this.tileSign.lineBeingEdited = -1;
        GlStateManager.popMatrix();
        super.drawScreen(n, n2, f2);
        C03637_aaX.eG(bl);
    }
}

