/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.input.Keyboard
 *  org.lwjgl.input.Mouse
 */
package net.minecraft.client.gui.inventory;

import java.awt.Color;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;
import net.badlion.a.C03424_aOF;
import net.badlion.a.C03607_aU;
import net.badlion.a.C03637_aaX;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04182_akm;
import net.badlion.a.C04252_amC;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07051_cz;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ContainerChest;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.InventoryBasic;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public class GuiChest
extends GuiContainer {
    private static final ResourceLocation CHEST_GUI_TEXTURE = new ResourceLocation("textures/gui/container/generic_54.png");
    private IInventory upperChestInventory;
    private IInventory lowerChestInventory;
    private int inventoryRows;
    private GuiTextField textFieldMatch = null;
    private GuiTextField textFieldExclusions = null;
    private C04182_akm craftingPatternSelection = null;

    public GuiChest(IInventory iInventory, IInventory iInventory2) {
        super(new ContainerChest(iInventory, iInventory2, Minecraft.getMinecraft().thePlayer));
        this.upperChestInventory = iInventory;
        this.lowerChestInventory = iInventory2;
        this.allowUserInput = false;
        int n = 222;
        int n2 = n - 108;
        this.inventoryRows = iInventory2.getSizeInventory() / 9;
        this.ySize = n2 + this.inventoryRows * 18;
        if (this.lowerChestInventory.getDisplayName().getUnformattedText().equals("Party Finder") && (C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().partyFinderInfo.isTrue() || C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().partyShowPlayers.isTrue())) {
            ((InventoryBasic)this.lowerChestInventory).addInventoryChangeListener(new C03607_aU());
        }
    }

    @Override
    protected void drawGuiContainerForegroundLayer(int n, int n2) {
        int n3 = C04083_ait.bhd.ff(0x404040);
        this.fontRendererObj.drawString(this.lowerChestInventory.getDisplayName().getUnformattedText(), 8, 6, n3);
        this.fontRendererObj.drawString(this.upperChestInventory.getDisplayName().getUnformattedText(), 8, this.ySize - 96 + 2, n3);
    }

    @Override
    protected void drawGuiContainerBackgroundLayer(float f2, int n, int n2) {
        if (C04252_amC.getCurrentInventoryType() == C04252_amC.CRAFTING_TABLE && this.craftingPatternSelection != null) {
            this.craftingPatternSelection.RI();
        }
        C04083_ait.bhd.gE(this.lowerChestInventory.getDisplayName().getUnformattedText());
        this.mc.getTextureManager().bindTexture(CHEST_GUI_TEXTURE);
        int n3 = (this.width - this.xSize) / 2;
        int n4 = (this.height - this.ySize) / 2;
        this.drawTexturedModalRect(n3, n4, 0, 0, this.xSize, this.inventoryRows * 18 + 17);
        this.drawTexturedModalRect(n3, n4 + this.inventoryRows * 18 + 17, 0, 126, this.xSize, 96);
        C07051_cz.m(n3, n4, this.xSize, this.ySize, this.width, this.height);
    }

    @Override
    public void initGui() {
        super.initGui();
        if (!C04617_asx.isOnSkyblock()) {
            return;
        }
        C04252_amC c04252_amC = C04252_amC.getCurrentInventoryType(this.inventorySlots.getBadlionContainer());
        if (c04252_amC != null) {
            C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            if (c04252_amC == C04252_amC.CRAFTING_TABLE && c04083_ait.craftingPatterns.isTrue()) {
                this.craftingPatternSelection = new C04182_akm(Math.max(this.guiLeft - 32 - 2, 10), this.guiTop + 1);
            } else if ((c04252_amC == C04252_amC.ENCHANTMENT_TABLE || c04252_amC == C04252_amC.BASIC_REFORGING || c04252_amC == C04252_amC.BASIC_ACCESSORY_BAG_REFORGING) && c04083_ait.showEnchantmentsReforges.isTrue()) {
                int n = this.guiLeft - 160;
                if (n < 0) {
                    n = 20;
                }
                int n2 = this.guiTop + 80;
                this.textFieldMatch = new GuiTextField(2, this.fontRendererObj, n, n2, 120, 20);
                this.textFieldMatch.setMaxStringLength(500);
                List<String> list = C04083_ait.bhk.aEJ();
                StringBuilder stringBuilder = new StringBuilder();
                int n3 = 1;
                for (String object : list) {
                    stringBuilder.append(object);
                    if (n3 < list.size()) {
                        stringBuilder.append(",");
                    }
                    ++n3;
                }
                Object object = stringBuilder.toString();
                if (((String)object).length() > 0) {
                    this.textFieldMatch.setText((String)object);
                }
                this.textFieldExclusions = new GuiTextField(2, this.fontRendererObj, n, n2 += 40, 120, 20);
                this.textFieldExclusions.setMaxStringLength(500);
                list = C04083_ait.bhk.aEK();
                stringBuilder = new StringBuilder();
                n3 = 1;
                for (String string : list) {
                    stringBuilder.append(string);
                    if (n3 < list.size()) {
                        stringBuilder.append(",");
                    }
                    ++n3;
                }
                object = stringBuilder.toString();
                if (((String)object).length() > 0) {
                    this.textFieldExclusions.setText((String)object);
                }
                Keyboard.enableRepeatEvents((boolean)true);
            }
        }
    }

    @Override
    public void drawScreen(int n, int n2, float f2) {
        int n3;
        int n4;
        if (C04083_ait.bhw.aSX()) {
            return;
        }
        if (C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().bgW.aHv()) {
            return;
        }
        boolean bl = C03637_aaX.a(C03637_aaX.N04710_c.CHEST);
        if (bl) {
            n = Mouse.getX() * this.width / this.mc.displayWidth;
            n2 = this.height - Mouse.getY() * this.height / this.mc.displayHeight - 1;
        }
        super.drawScreen(n, n2, f2);
        C04252_amC c04252_amC = C04252_amC.getCurrentInventoryType(this.inventorySlots.getBadlionContainer());
        if (c04252_amC == C04252_amC.SALVAGING) {
            int n5 = 222;
            n4 = this.guiLeft - 69 - 5;
            n3 = this.guiTop + n5 / 2 - 36;
            C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aCO().a(n4, n3, false, false);
        }
        if (this.textFieldMatch != null && (c04252_amC == C04252_amC.ENCHANTMENT_TABLE || c04252_amC == C04252_amC.BASIC_REFORGING || c04252_amC == C04252_amC.BASIC_ACCESSORY_BAG_REFORGING)) {
            String string;
            String string2;
            GlStateManager.color(1.0f, 1.0f, 1.0f);
            String string3 = c04252_amC == C04252_amC.ENCHANTMENT_TABLE ? "Enchants" : "Reforges";
            n4 = new Color(160, 225, 229, 255).getRGB();
            n3 = this.guiLeft - 160;
            if (n3 < 0) {
                n3 = 20;
            }
            if (c04252_amC == C04252_amC.ENCHANTMENT_TABLE) {
                string2 = "e.g. \"prot, feather\"";
                string = "e.g. \"proj, blast\"";
            } else {
                string2 = "e.g. \"godly, strong\"";
                string = "e.g. \"odd, clean\"";
            }
            this.mc.ingameGUI.drawString(this.fontRendererObj, "Type " + string3 + " Here!", n3, this.guiTop + 40, n4);
            this.mc.ingameGUI.drawString(this.fontRendererObj, "Separate Multiple With Commas.", n3, this.guiTop + 50, n4);
            this.mc.ingameGUI.drawString(this.fontRendererObj, string3 + " To Match:", n3, this.guiTop + 70, n4);
            this.mc.ingameGUI.drawString(this.fontRendererObj, string3 + " To Exclude:", n3, this.guiTop + 110, n4);
            this.textFieldMatch.drawTextBox();
            if (this.textFieldMatch.getText().equals("")) {
                this.mc.ingameGUI.drawString(this.fontRendererObj, string2, n3 + 4, this.guiTop + 86, new Color(85, 85, 85, 255).getRGB());
            }
            this.textFieldExclusions.drawTextBox();
            if (this.textFieldExclusions.getText().equals("")) {
                this.mc.ingameGUI.drawString(this.fontRendererObj, string, n3 + 4, this.guiTop + 126, new Color(85, 85, 85, 255).getRGB());
            }
        }
        C03637_aaX.eG(bl);
    }

    @Override
    protected void keyTyped(char c2, int n) {
        if (C04617_asx.isOnSkyblock()) {
            C04252_amC c04252_amC = C04252_amC.getCurrentInventoryType();
            C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            if ((c04252_amC == C04252_amC.ENCHANTMENT_TABLE || c04252_amC == C04252_amC.BASIC_REFORGING || c04252_amC == C04252_amC.BASIC_ACCESSORY_BAG_REFORGING) && c04083_ait.showEnchantmentsReforges.isTrue() && this.textFieldMatch != null && (this.textFieldMatch.isFocused() || this.textFieldExclusions.isFocused())) {
                this.textFieldMatch.textboxKeyTyped(c2, n);
                this.textFieldExclusions.textboxKeyTyped(c2, n);
                LinkedList<String> linkedList = new LinkedList<String>(Arrays.asList(this.textFieldMatch.getText().split(",")));
                C04083_ait.bhk.R(linkedList);
                linkedList = new LinkedList<String>(Arrays.asList(this.textFieldExclusions.getText().split(",")));
                C04083_ait.bhk.S(linkedList);
                if (n == this.mc.gameSettings.keyBindInventory.getKeyCode()) {
                    return;
                }
            }
        }
        super.keyTyped(c2, n);
    }

    @Override
    public void handleMouseClick(Slot slot, int n, int n2, int n3) {
        Object object;
        if (slot != null && slot.inventory instanceof InventoryPlayer) {
            object = slot.getStack();
            if (C04083_ait.bhj.a(this.inventorySlots.getBadlionContainer(), object == null ? C03424_aOF.cUq : ((ItemStack)object).getBadlionItemStack())) {
                return;
            }
        }
        if (C04083_ait.bhk.aEJ().size() > 0 && slot != null && !slot.inventory.equals(this.mc.thePlayer.inventory) && slot.getHasStack()) {
            Slot slot2;
            object = this.inventorySlots;
            C04252_amC c04252_amC = C04252_amC.getCurrentInventoryType();
            if (slot.slotIndex == 13 && c04252_amC == C04252_amC.ENCHANTMENT_TABLE) {
                ItemStack[] itemStackArray;
                for (ItemStack itemStack : itemStackArray = new ItemStack[]{((Container)object).getSlot(29).getStack(), ((Container)object).getSlot(31).getStack(), ((Container)object).getSlot(33).getStack()}) {
                    if (itemStack == null || !itemStack.hasDisplayName()) continue;
                    if (itemStack.getDisplayName().startsWith((Object)((Object)EnumChatFormatting.GREEN) + "Enchant Item")) {
                        String string;
                        List<String> list = itemStack.getTooltip(this.mc.thePlayer, false);
                        if (list.size() <= 2 || !C04083_ait.bhk.gH(string = list.get(2).split(Pattern.quote("* "))[1])) continue;
                        C05125_db.minecraft.UQ().b("random.orb", 1.0f, 0.1f);
                        return;
                    }
                    if (!itemStack.getDisplayName().startsWith((Object)((Object)EnumChatFormatting.RED) + "Enchant Item")) continue;
                    return;
                }
            } else if (slot.slotIndex == 22 && (c04252_amC == C04252_amC.BASIC_REFORGING || c04252_amC == C04252_amC.BASIC_ACCESSORY_BAG_REFORGING) && (slot2 = ((Container)object).getSlot(13)) != null && slot2.getHasStack()) {
                if (c04252_amC == C04252_amC.BASIC_REFORGING) {
                    String string;
                    ItemStack itemStack = slot2.getStack();
                    if (itemStack.hasDisplayName() && (string = C04083_ait.bhk.G(itemStack.getBadlionItemStack())) != null && C04083_ait.bhk.gH(string)) {
                        C05125_db.minecraft.UQ().b("random.orb", 1.0f, 0.1f);
                        return;
                    }
                } else {
                    String string = C04083_ait.bhk.aEL();
                    if (string != null && C04083_ait.bhk.gH(string)) {
                        C05125_db.minecraft.UQ().b("random.orb", 1.0f, 0.1f);
                        return;
                    }
                }
            }
        }
        super.handleMouseClick(slot, n, n2, n3);
    }

    @Override
    protected void mouseClicked(int n, int n2, int n3) {
        if (C04083_ait.bhw.aSY()) {
            return;
        }
        if (this.textFieldMatch != null) {
            this.textFieldMatch.mouseClicked(n, n2, n3);
            this.textFieldExclusions.mouseClicked(n, n2, n3);
        }
        if (this.craftingPatternSelection != null) {
            this.craftingPatternSelection.mouseClicked(n, n2, n3);
        }
        super.mouseClicked(n, n2, n3);
    }

    @Override
    public void updateScreen() {
        super.updateScreen();
        if (this.textFieldMatch != null && this.textFieldExclusions != null) {
            this.textFieldMatch.updateCursorCounter();
            this.textFieldExclusions.updateCursorCounter();
        }
    }

    @Override
    public void onGuiClosed() {
        super.onGuiClosed();
        C04252_amC.resetCurrentInventoryType();
        if (this.craftingPatternSelection != null) {
            this.craftingPatternSelection.aIo();
        }
        if (this.textFieldMatch != null && this.textFieldExclusions != null) {
            Keyboard.enableRepeatEvents((boolean)false);
        }
        C04083_ait.bhw.aIo();
        if (this.lowerChestInventory.getDisplayName().getUnformattedText().equals("Party Finder")) {
            C04083_ait.bhQ.aqW();
        }
    }
}

