/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 *  org.lwjgl.input.Keyboard
 *  org.lwjgl.input.Mouse
 */
package net.minecraft.client.gui.inventory;

import com.google.common.collect.Sets;
import java.util.Set;
import net.badlion.a.C02021_Ni;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02448_Vl;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03424_aOF;
import net.badlion.a.C03480_aPI;
import net.badlion.a.C03637_aaX;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04471_aqJ;
import net.badlion.a.C04557_arq;
import net.badlion.a.C04573_asF;
import net.badlion.a.C04609_asp;
import net.badlion.a.C04616_asw;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05231_fb;
import net.badlion.a.C05233_fd;
import net.badlion.a.C05234_fe;
import net.badlion.a.C05235_ff;
import net.badlion.a.C05243_fn;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05650_nW;
import net.badlion.a.C05651_nX;
import net.badlion.a.C05679_nz;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06476_r;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06590_v;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C07004_bk;
import net.badlion.clientcommon.util.C07036_ck;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiHopper;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.gui.inventory.GuiBeacon;
import net.minecraft.client.gui.inventory.GuiBrewingStand;
import net.minecraft.client.gui.inventory.GuiContainerCreative;
import net.minecraft.client.gui.inventory.GuiCrafting;
import net.minecraft.client.gui.inventory.GuiDispenser;
import net.minecraft.client.gui.inventory.GuiFurnace;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ContainerPlayer;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public abstract class GuiContainer
extends GuiScreen {
    protected static final ResourceLocation inventoryBackground = new ResourceLocation("textures/gui/container/inventory.png");
    protected int xSize = 176;
    protected int ySize = 166;
    public Container inventorySlots;
    public int guiLeft;
    public int guiTop;
    public Slot theSlot;
    private Slot clickedSlot;
    private boolean isRightMouseClick;
    private ItemStack draggedStack;
    private int touchUpX;
    private int touchUpY;
    private Slot returningStackDestSlot;
    private long returningStackTime;
    private ItemStack returningStack;
    private Slot currentDragTargetSlot;
    private long dragItemDropDelay;
    protected final Set<Slot> dragSplittingSlots = Sets.newHashSet();
    protected boolean dragSplitting;
    private int dragSplittingLimit;
    private int dragSplittingButton;
    private boolean ignoreMouseUp;
    private int dragSplittingRemnant;
    private long lastClickTime;
    private Slot lastClickSlot;
    private int lastClickButton;
    private boolean doubleClick;
    private ItemStack shiftClickedSlot;
    private float oldMouseX;
    private float oldMouseY;
    private GuiTextField searchBox;

    public GuiContainer(Container container) {
        this.inventorySlots = container;
        this.ignoreMouseUp = true;
    }

    @Override
    public void initGui() {
        super.initGui();
        this.mc.thePlayer.openContainer = this.inventorySlots;
        this.guiLeft = (this.width - this.xSize) / 2;
        this.guiTop = (this.height - this.ySize) / 2;
        C05233_fd c05233_fd = new C05233_fd();
        Wrapper.getInstance().getActiveModProfile().passEvent(c05233_fd);
        this.searchBox = new GuiTextField(42069, this.fontRendererObj, this.width / 2 - 60, this.height - 20, 120, 12);
        this.searchBox.setText(C04616_asw.baQ());
        this.searchBox.setVisible(C04616_asw.baS());
    }

    @Override
    public void drawScreen(int n, int n2, float f2) {
        int n3;
        int n4;
        Object object;
        Object object2;
        if (C05125_db.getInstance().fI().p(C05651_nX.class) && C04617_asx.isOnSkyblock()) {
            return;
        }
        C03637_aaX.N04710_c n04710_c = null;
        boolean bl = false;
        if (this instanceof GuiBeacon || this instanceof GuiBrewingStand || this instanceof GuiFurnace || this instanceof GuiDispenser || this instanceof GuiHopper) {
            n04710_c = C03637_aaX.N04710_c.MISC_INVENTORY;
        } else if (this instanceof GuiCrafting) {
            n04710_c = C03637_aaX.N04710_c.CRAFTING_TABLE;
        }
        if (n04710_c != null && (bl = C03637_aaX.a(n04710_c))) {
            n = Mouse.getX() * this.width / this.mc.displayWidth;
            n2 = this.height - Mouse.getY() * this.height / this.mc.displayHeight - 1;
        }
        this.drawDefaultBackground();
        int n5 = this.guiLeft;
        int n6 = this.guiTop;
        this.drawGuiContainerBackgroundLayer(f2, n, n2);
        GlStateManager.disableRescaleNormal();
        RenderHelper.disableStandardItemLighting();
        GlStateManager.disableLighting();
        GlStateManager.disableDepth();
        super.drawScreen(n, n2, f2);
        C06920_aF.glPushMatrix();
        C06920_aF.glTranslatef(n5, n6, 0.0f);
        RenderHelper.enableGUIStandardItemLighting();
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.enableRescaleNormal();
        this.theSlot = null;
        int n7 = 240;
        int n8 = 240;
        C04083_ait.bhl.fn(-1);
        if (!C04083_ait.bhl.aFa()) {
            C04083_ait.bhl.a((C02448_Vl)null);
        }
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        boolean bl2 = c04083_ait.partyFinderInfo.booleanValue();
        boolean bl3 = c04083_ait.partyShowPlayers.booleanValue();
        OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, (float)n7 / 1.0f, (float)n8 / 1.0f);
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        for (int i = 0; i < this.inventorySlots.inventorySlots.size(); ++i) {
            object2 = this.inventorySlots.inventorySlots.get(i);
            C04573_asF.b(((Slot)object2).xDisplayPosition, ((Slot)object2).yDisplayPosition, ((Slot)object2).getStack() != null ? ((Slot)object2).getStack().getBadlionItemStack() : null);
            C04609_asp.a(((Slot)object2).xDisplayPosition, ((Slot)object2).yDisplayPosition, ((Slot)object2).getStack() != null ? ((Slot)object2).getBadlionSlot() : null);
            C04083_ait.bhl.b(i, c04083_ait);
            C06590_v.a(((Slot)object2).xDisplayPosition, ((Slot)object2).yDisplayPosition, ((Slot)object2).getStack() != null ? ((Slot)object2).getStack().getBadlionItemStack() : null);
            C04083_ait.bij.a(i, ((Slot)object2).xDisplayPosition, ((Slot)object2).yDisplayPosition, ((Slot)object2).getStack() != null ? ((Slot)object2).getStack().getBadlionItemStack() : null);
            C04616_asw.a(this.searchBox.getText(), ((Slot)object2).getStack() != null ? ((Slot)object2).getStack().getBadlionItemStack() : null, ((Slot)object2).xDisplayPosition, ((Slot)object2).yDisplayPosition);
            C04471_aqJ.N05670_a n05670_a = C04083_ait.bhQ.gE(i);
            if (n05670_a != null) {
                if (bl2) {
                    if (n05670_a.aXh()) {
                        C05265_gI.a((float)((Slot)object2).xDisplayPosition, (float)((Slot)object2).yDisplayPosition, 16.0f, 16.0f, new C02797_aCO(0x6000FF00));
                    } else {
                        C05265_gI.a((float)((Slot)object2).xDisplayPosition, (float)((Slot)object2).yDisplayPosition, 16.0f, 16.0f, new C02797_aCO(0x60FF0000));
                    }
                }
                if (bl3 && ((Slot)object2).getHasStack()) {
                    ((Slot)object2).getStack().stackSize = n05670_a.aXi();
                    C03480_aPI.cVL = true;
                }
            }
            if (((Slot)object2).getStack() == null || !c04083_ait.aCN().gL(((Slot)object2).slotIndex) || !((Slot)object2).getStack().getBadlionItemStack().aaZ()) {
                this.drawSlot((Slot)object2);
            }
            C03480_aPI.cVL = false;
            C04083_ait.bhq.b(((Slot)object2).inventory.getDisplayName().getUnformattedText(), ((Slot)object2).slotIndex, ((Slot)object2).xDisplayPosition, ((Slot)object2).yDisplayPosition, ((Slot)object2).getHasStack());
            Container container = this.mc.thePlayer.openContainer;
            object = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            if (((C04083_ait)object).aCE() && C04617_asx.isOnSkyblock()) {
                n4 = ((Slot)object2).slotNumber + container.getBadlionContainer().ZV();
                if (((C04083_ait)object).aDB().contains(n4) && (n4 >= 9 || container instanceof ContainerPlayer && n4 >= 5)) {
                    GlStateManager.disableLighting();
                    GlStateManager.disableDepth();
                    GlStateManager.color(1.0f, 1.0f, 1.0f, 0.5f);
                    GlStateManager.enableBlend();
                    C05125_db.minecraft.UN().q(C06476_r.bln);
                    C05125_db.iY.c(((Slot)object2).xDisplayPosition, ((Slot)object2).yDisplayPosition, 0.0f, 0.0f, 16, 16, 16.0f, 16.0f);
                    GlStateManager.enableLighting();
                    GlStateManager.enableDepth();
                }
            }
            if (this.isMouseOverSlot((Slot)object2, n, n2) && ((Slot)object2).canBeHovered()) {
                boolean bl4;
                this.theSlot = object2;
                GlStateManager.disableLighting();
                GlStateManager.disableDepth();
                n4 = ((Slot)object2).xDisplayPosition;
                n3 = ((Slot)object2).yDisplayPosition;
                GlStateManager.colorMask(true, true, true, false);
                int n9 = this.theSlot.slotNumber + container.getBadlionContainer().ZV();
                C04083_ait.bhl.fn(n9);
                C04083_ait.bhl.a(((Slot)object2).getBadlionSlot());
                boolean bl5 = ((C04083_ait)object).aCE() && ((C04083_ait)object).aDB().contains(n9);
                boolean bl6 = bl4 = C04083_ait.bhl.aFa() && ((C04083_ait)object).aCG();
                if (this.theSlot != null && (bl5 || bl4) && C04617_asx.isOnSkyblock() && (n9 >= 9 || container instanceof ContainerPlayer && n9 >= 5)) {
                    int n10 = 0x7FFF5555;
                    if (!bl5) {
                        boolean bl7;
                        boolean bl8 = C04083_ait.bhl.aFb() != -1;
                        boolean bl9 = bl7 = C04083_ait.bhl.a(n9, (C04083_ait)object) != null;
                        n10 = bl8 && !bl7 && this.theSlot.getHasStack() && C04083_ait.bhl.aFb() != n9 ? 884861781 : (bl7 ? 0x7FFF5555 : -2130706433);
                    }
                    this.drawGradientRect(n4, n3, n4 + 16, n3 + 16, n10, n10);
                } else {
                    this.drawGradientRect(n4, n3, n4 + 16, n3 + 16, -2130706433, -2130706433);
                }
                C05125_db.jK.bA(this.theSlot.slotNumber);
                GlStateManager.colorMask(true, true, true, true);
                GlStateManager.enableLighting();
                GlStateManager.enableDepth();
                C05243_fn c05243_fn = new C05243_fn(((Slot)object2).slotNumber, n, n2, ((Slot)object2).getStack() == null ? C03424_aOF.cUq : ((Slot)object2).getStack().getBadlionItemStack());
                Wrapper.getInstance().getActiveModProfile().passEvent(c05243_fn);
            }
            this.oldMouseX = n;
            this.oldMouseY = n2;
        }
        RenderHelper.disableStandardItemLighting();
        this.drawGuiContainerForegroundLayer(n, n2);
        RenderHelper.enableGUIStandardItemLighting();
        InventoryPlayer inventoryPlayer = this.mc.thePlayer.inventory;
        Object object3 = object2 = this.draggedStack == null ? inventoryPlayer.getItemStack() : this.draggedStack;
        if (object2 != null) {
            int n11 = 8;
            int n12 = this.draggedStack == null ? 8 : 16;
            object = null;
            if (this.draggedStack != null && this.isRightMouseClick) {
                object2 = ((ItemStack)object2).copy();
                ((ItemStack)object2).stackSize = MathHelper.ceiling_float_int((float)((ItemStack)object2).stackSize / 2.0f);
            } else if (this.dragSplitting && this.dragSplittingSlots.size() > 1) {
                object2 = ((ItemStack)object2).copy();
                ((ItemStack)object2).stackSize = this.dragSplittingRemnant;
                if (((ItemStack)object2).stackSize == 0) {
                    object = "" + (Object)((Object)EnumChatFormatting.YELLOW) + "0";
                }
            }
            this.drawItemStack((ItemStack)object2, n - n5 - n11, n2 - n6 - n12, (String)object);
        }
        if (this.returningStack != null) {
            float f3 = (float)(Minecraft.getSystemTime() - this.returningStackTime) / 100.0f;
            if (f3 >= 1.0f) {
                f3 = 1.0f;
                this.returningStack = null;
            }
            int n13 = this.returningStackDestSlot.xDisplayPosition - this.touchUpX;
            int n14 = this.returningStackDestSlot.yDisplayPosition - this.touchUpY;
            n4 = this.touchUpX + (int)((float)n13 * f3);
            n3 = this.touchUpY + (int)((float)n14 * f3);
            this.drawItemStack(this.returningStack, n4, n3, null);
        }
        Wrapper.getInstance().getActiveModProfile().passEvent(new C05235_ff());
        C06920_aF.glPopMatrix();
        Wrapper.getInstance().getActiveModProfile().passEvent(new C05234_fe());
        boolean bl10 = C03637_aaX.aUz != null && C03637_aaX.e(C03637_aaX.aUz);
        C03637_aaX.N04710_c n04710_c2 = C03637_aaX.aUz;
        if (bl10) {
            C03637_aaX.eG(true);
        }
        RenderHelper.disableStandardItemLighting();
        C05125_db.jo.a(C02021_Ni.N02865_b.CONTAINER);
        C05125_db.jn.b(C07004_bk.N08588_b.CONTAINER);
        if (bl10) {
            C03637_aaX.a(n04710_c2);
        }
        this.searchBox.drawTextBox();
        C05125_db.iW.aea();
        if (inventoryPlayer.getItemStack() == null && this.theSlot != null && this.theSlot.getHasStack()) {
            ItemStack itemStack = this.theSlot.getStack();
            this.renderToolTip(itemStack, n, n2);
        }
        GlStateManager.enableLighting();
        GlStateManager.enableDepth();
        RenderHelper.enableStandardItemLighting();
        C04083_ait.bhd.aEm();
        C03637_aaX.eG(bl);
    }

    private void drawItemStack(ItemStack itemStack, int n, int n2, String string) {
        GlStateManager.translate(0.0f, 0.0f, 32.0f);
        this.zLevel = 200.0f;
        this.itemRender.zLevel = 200.0f;
        this.itemRender.renderItemAndEffectIntoGUI(itemStack, n, n2);
        this.itemRender.renderItemOverlayIntoGUI(this.fontRendererObj, itemStack, n, n2 - (this.draggedStack == null ? 0 : 8), string);
        this.zLevel = 0.0f;
        this.itemRender.zLevel = 0.0f;
    }

    protected void drawGuiContainerForegroundLayer(int n, int n2) {
    }

    protected abstract void drawGuiContainerBackgroundLayer(float var1, int var2, int var3);

    private void drawSlot(Slot slot) {
        String string;
        int n = slot.xDisplayPosition;
        int n2 = slot.yDisplayPosition;
        ItemStack itemStack = slot.getStack();
        boolean bl = false;
        boolean bl2 = slot == this.clickedSlot && this.draggedStack != null && !this.isRightMouseClick;
        ItemStack itemStack2 = this.mc.thePlayer.inventory.getItemStack();
        String string2 = null;
        if (slot == this.clickedSlot && this.draggedStack != null && this.isRightMouseClick && itemStack != null) {
            itemStack = itemStack.copy();
            itemStack.stackSize /= 2;
        } else if (this.dragSplitting && this.dragSplittingSlots.contains(slot) && itemStack2 != null) {
            if (this.dragSplittingSlots.size() == 1) {
                return;
            }
            if (Container.canAddItemToSlot(slot, itemStack2, true) && this.inventorySlots.canDragIntoSlot(slot)) {
                itemStack = itemStack2.copy();
                bl = true;
                Container.computeStackSize(this.dragSplittingSlots, this.dragSplittingLimit, itemStack, slot.getStack() == null ? 0 : slot.getStack().stackSize);
                if (itemStack.stackSize > itemStack.getMaxStackSize()) {
                    string2 = (Object)((Object)EnumChatFormatting.YELLOW) + "" + itemStack.getMaxStackSize();
                    itemStack.stackSize = itemStack.getMaxStackSize();
                }
                if (itemStack.stackSize > slot.getItemStackLimit(itemStack)) {
                    string2 = (Object)((Object)EnumChatFormatting.YELLOW) + "" + slot.getItemStackLimit(itemStack);
                    itemStack.stackSize = slot.getItemStackLimit(itemStack);
                }
            } else {
                this.dragSplittingSlots.remove(slot);
                this.updateDragSplitting();
            }
        }
        this.zLevel = 100.0f;
        this.itemRender.zLevel = 100.0f;
        if (itemStack == null && (string = slot.getSlotTexture()) != null) {
            TextureAtlasSprite textureAtlasSprite = this.mc.getTextureMapBlocks().getAtlasSprite(string);
            GlStateManager.disableLighting();
            this.mc.getTextureManager().bindTexture(TextureMap.locationBlocksTexture);
            this.drawTexturedModalRect(n, n2, textureAtlasSprite, 16, 16);
            GlStateManager.enableLighting();
            bl2 = true;
        }
        if (!bl2) {
            if (bl) {
                GuiContainer.drawRect(n, n2, n + 16, n2 + 16, -2130706433);
            }
            GlStateManager.enableDepth();
            this.itemRender.renderItemAndEffectIntoGUI(itemStack, n, n2);
            C04083_ait.bhk.a(slot.inventory.getDisplayName().getUnformattedText(), n, n2, slot.slotNumber, itemStack == null ? null : itemStack.getBadlionItemStack());
            this.itemRender.renderItemOverlayIntoGUI(this.fontRendererObj, itemStack, n, n2, string2);
        }
        this.itemRender.zLevel = 0.0f;
        this.zLevel = 0.0f;
    }

    private void updateDragSplitting() {
        ItemStack itemStack = this.mc.thePlayer.inventory.getItemStack();
        if (itemStack != null && this.dragSplitting) {
            this.dragSplittingRemnant = itemStack.stackSize;
            for (Slot slot : this.dragSplittingSlots) {
                ItemStack itemStack2 = itemStack.copy();
                int n = slot.getStack() == null ? 0 : slot.getStack().stackSize;
                Container.computeStackSize(this.dragSplittingSlots, this.dragSplittingLimit, itemStack2, n);
                if (itemStack2.stackSize > itemStack2.getMaxStackSize()) {
                    itemStack2.stackSize = itemStack2.getMaxStackSize();
                }
                if (itemStack2.stackSize > slot.getItemStackLimit(itemStack2)) {
                    itemStack2.stackSize = slot.getItemStackLimit(itemStack2);
                }
                this.dragSplittingRemnant -= itemStack2.stackSize - n;
            }
        }
    }

    public Slot getSlotAtPosition(int n, int n2) {
        for (int i = 0; i < this.inventorySlots.inventorySlots.size(); ++i) {
            Slot slot = this.inventorySlots.inventorySlots.get(i);
            if (!this.isMouseOverSlot(slot, n, n2)) continue;
            return slot;
        }
        return null;
    }

    @Override
    protected void mouseClicked(int n, int n2, int n3) {
        super.mouseClicked(n, n2, n3);
        if (C05125_db.getInstance().fI().p(C05651_nX.class) && C04617_asx.isOnSkyblock()) {
            return;
        }
        boolean bl = n3 == this.mc.gameSettings.keyBindPickBlock.getKeyCode() + 100;
        Slot slot = this.getSlotAtPosition(n, n2);
        long l = Minecraft.getSystemTime();
        this.doubleClick = this.lastClickSlot == slot && l - this.lastClickTime < 250L && this.lastClickButton == n3;
        this.ignoreMouseUp = false;
        if (n3 == 0 || n3 == 1 || bl) {
            int n4 = this.guiLeft;
            int n5 = this.guiTop;
            boolean bl2 = n < n4 || n2 < n5 || n >= n4 + this.xSize || n2 >= n5 + this.ySize;
            int n6 = -1;
            if (slot != null) {
                n6 = slot.slotNumber;
            }
            if (bl2) {
                n6 = -999;
            }
            if (this.mc.gameSettings.touchscreen && bl2 && this.mc.thePlayer.inventory.getItemStack() == null) {
                this.mc.displayGuiScreen(null);
                return;
            }
            if (n6 != -1) {
                if (this.mc.gameSettings.touchscreen) {
                    if (slot != null && slot.getHasStack()) {
                        this.clickedSlot = slot;
                        this.draggedStack = null;
                        this.isRightMouseClick = n3 == 1;
                    } else {
                        this.clickedSlot = null;
                    }
                } else if (!this.dragSplitting) {
                    if (this.mc.thePlayer.inventory.getItemStack() == null) {
                        if (n3 == this.mc.gameSettings.keyBindPickBlock.getKeyCode() + 100) {
                            this.handleMouseClick(slot, n6, n3, 3);
                        } else {
                            boolean bl3 = n6 != -999 && (Keyboard.isKeyDown((int)42) || Keyboard.isKeyDown((int)54));
                            int n7 = 0;
                            if (bl3) {
                                this.shiftClickedSlot = slot != null && slot.getHasStack() ? slot.getStack() : null;
                                n7 = 1;
                            } else if (n6 == -999) {
                                n7 = 4;
                            }
                            if (n7 == 0 && n3 == 0 && C04557_arq.c(slot.getBadlionSlot())) {
                                this.handleMouseClick(slot, n6, n3, 3);
                            } else {
                                this.handleMouseClick(slot, n6, n3, n7);
                            }
                        }
                        this.ignoreMouseUp = true;
                    } else {
                        this.dragSplitting = true;
                        this.dragSplittingButton = n3;
                        this.dragSplittingSlots.clear();
                        if (n3 == 0) {
                            this.dragSplittingLimit = 0;
                        } else if (n3 == 1) {
                            this.dragSplittingLimit = 1;
                        } else if (n3 == this.mc.gameSettings.keyBindPickBlock.getKeyCode() + 100) {
                            this.dragSplittingLimit = 2;
                        }
                    }
                }
            }
        }
        this.lastClickSlot = slot;
        this.lastClickTime = l;
        this.lastClickButton = n3;
        this.checkHotbarKeys(n3 - 100);
        this.searchBox.mouseClicked(n, n2, n3);
        if (this.searchBox.getVisible()) {
            Keyboard.enableRepeatEvents((boolean)this.searchBox.isFocused());
        }
    }

    @Override
    protected void mouseClickMove(int n, int n2, int n3, long l) {
        Slot slot = this.getSlotAtPosition(n, n2);
        ItemStack itemStack = this.mc.thePlayer.inventory.getItemStack();
        if (this.clickedSlot != null && this.mc.gameSettings.touchscreen) {
            if (n3 == 0 || n3 == 1) {
                if (this.draggedStack == null) {
                    if (slot != this.clickedSlot && this.clickedSlot.getStack() != null) {
                        this.draggedStack = this.clickedSlot.getStack().copy();
                    }
                } else if (this.draggedStack.stackSize > 1 && slot != null && Container.canAddItemToSlot(slot, this.draggedStack, false)) {
                    long l2 = Minecraft.getSystemTime();
                    if (this.currentDragTargetSlot == slot) {
                        if (l2 - this.dragItemDropDelay > 500L) {
                            this.handleMouseClick(this.clickedSlot, this.clickedSlot.slotNumber, 0, 0);
                            this.handleMouseClick(slot, slot.slotNumber, 1, 0);
                            this.handleMouseClick(this.clickedSlot, this.clickedSlot.slotNumber, 0, 0);
                            this.dragItemDropDelay = l2 + 750L;
                            --this.draggedStack.stackSize;
                        }
                    } else {
                        this.currentDragTargetSlot = slot;
                        this.dragItemDropDelay = l2;
                    }
                }
            }
        } else if (this.dragSplitting && slot != null && itemStack != null && itemStack.stackSize > this.dragSplittingSlots.size() && Container.canAddItemToSlot(slot, itemStack, true) && slot.isItemValid(itemStack) && this.inventorySlots.canDragIntoSlot(slot)) {
            this.dragSplittingSlots.add(slot);
            this.updateDragSplitting();
        }
    }

    @Override
    protected void mouseReleased(int n, int n2, int n3) {
        Slot slot = this.getSlotAtPosition(n, n2);
        int n4 = this.guiLeft;
        int n5 = this.guiTop;
        boolean bl = n < n4 || n2 < n5 || n >= n4 + this.xSize || n2 >= n5 + this.ySize;
        int n6 = -1;
        if (slot != null) {
            n6 = slot.slotNumber;
        }
        if (bl) {
            n6 = -999;
        }
        if (this.doubleClick && slot != null && n3 == 0 && this.inventorySlots.canMergeSlot(null, slot)) {
            if (GuiContainer.isShiftKeyDown()) {
                if (slot != null && slot.inventory != null && this.shiftClickedSlot != null) {
                    for (Slot slot2 : this.inventorySlots.inventorySlots) {
                        if (slot2 == null || !slot2.canTakeStack(this.mc.thePlayer) || !slot2.getHasStack() || slot2.inventory != slot.inventory || !Container.canAddItemToSlot(slot2, this.shiftClickedSlot, true)) continue;
                        this.handleMouseClick(slot2, slot2.slotNumber, n3, 1);
                    }
                }
            } else {
                this.handleMouseClick(slot, n6, n3, 6);
            }
            this.doubleClick = false;
            this.lastClickTime = 0L;
        } else {
            if (this.dragSplitting && this.dragSplittingButton != n3) {
                this.dragSplitting = false;
                this.dragSplittingSlots.clear();
                this.ignoreMouseUp = true;
                return;
            }
            if (this.ignoreMouseUp) {
                this.ignoreMouseUp = false;
                return;
            }
            if (this.clickedSlot != null && this.mc.gameSettings.touchscreen) {
                if (n3 == 0 || n3 == 1) {
                    if (this.draggedStack == null && slot != this.clickedSlot) {
                        this.draggedStack = this.clickedSlot.getStack();
                    }
                    boolean bl2 = Container.canAddItemToSlot(slot, this.draggedStack, false);
                    if (n6 != -1 && this.draggedStack != null && bl2) {
                        this.handleMouseClick(this.clickedSlot, this.clickedSlot.slotNumber, n3, 0);
                        this.handleMouseClick(slot, n6, 0, 0);
                        if (this.mc.thePlayer.inventory.getItemStack() != null) {
                            this.handleMouseClick(this.clickedSlot, this.clickedSlot.slotNumber, n3, 0);
                            this.touchUpX = n - n4;
                            this.touchUpY = n2 - n5;
                            this.returningStackDestSlot = this.clickedSlot;
                            this.returningStack = this.draggedStack;
                            this.returningStackTime = Minecraft.getSystemTime();
                        } else {
                            this.returningStack = null;
                        }
                    } else if (this.draggedStack != null) {
                        this.touchUpX = n - n4;
                        this.touchUpY = n2 - n5;
                        this.returningStackDestSlot = this.clickedSlot;
                        this.returningStack = this.draggedStack;
                        this.returningStackTime = Minecraft.getSystemTime();
                    }
                    this.draggedStack = null;
                    this.clickedSlot = null;
                }
            } else if (this.dragSplitting && !this.dragSplittingSlots.isEmpty()) {
                this.handleMouseClick(null, -999, Container.func_94534_d(0, this.dragSplittingLimit), 5);
                for (Slot slot3 : this.dragSplittingSlots) {
                    this.handleMouseClick(slot3, slot3.slotNumber, Container.func_94534_d(1, this.dragSplittingLimit), 5);
                }
                this.handleMouseClick(null, -999, Container.func_94534_d(2, this.dragSplittingLimit), 5);
            } else if (this.mc.thePlayer.inventory.getItemStack() != null) {
                if (n3 == this.mc.gameSettings.keyBindPickBlock.getKeyCode() + 100) {
                    this.handleMouseClick(slot, n6, n3, 3);
                } else {
                    boolean bl3;
                    boolean bl4 = bl3 = n6 != -999 && (Keyboard.isKeyDown((int)42) || Keyboard.isKeyDown((int)54));
                    if (bl3) {
                        this.shiftClickedSlot = slot != null && slot.getHasStack() ? slot.getStack() : null;
                    }
                    this.handleMouseClick(slot, n6, n3, bl3 ? 1 : 0);
                }
            }
        }
        if (this.mc.thePlayer.inventory.getItemStack() == null) {
            this.lastClickTime = 0L;
        }
        this.dragSplitting = false;
    }

    private boolean isMouseOverSlot(Slot slot, int n, int n2) {
        return this.isPointInRegion(slot.xDisplayPosition, slot.yDisplayPosition, 16, 16, n, n2);
    }

    protected boolean isPointInRegion(int n, int n2, int n3, int n4, int n5, int n6) {
        int n7 = this.guiLeft;
        int n8 = this.guiTop;
        return (n5 -= n7) >= n - 1 && n5 < n + n3 + 1 && (n6 -= n8) >= n2 - 1 && n6 < n2 + n4 + 1;
    }

    protected void handleMouseClick(Slot slot, int n, int n2, int n3) {
        ItemStack itemStack = this.mc.thePlayer.inventory.getItemStack();
        if (C04083_ait.bhj.a(itemStack == null ? null : itemStack.getBadlionItemStack(), this.guiLeft, this.guiTop, this.oldMouseX, this.oldMouseY, this.xSize, this.ySize)) {
            return;
        }
        if (slot != null) {
            n = slot.slotNumber;
            C06476_r c06476_r = C04083_ait.bhl;
            C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
            if (c06476_r.aFa() && c04083_ait.aCG()) {
                c06476_r.a(c04083_ait);
                return;
            }
        }
        this.mc.playerController.windowClick(this.inventorySlots.windowId, n, n2, n3, this.mc.thePlayer);
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    protected void keyTyped(char c2, int n) {
        if (C05125_db.getInstance().fI().p(C05651_nX.class) && C04617_asx.isOnSkyblock()) {
            return;
        }
        C05650_nW c05650_nW = C05125_db.getInstance().fI().r(C05650_nW.class);
        C05679_nz c05679_nz = C05125_db.getInstance().fI().r(C05679_nz.class);
        if (c05679_nz != null && c05679_nz.rr()) {
            return;
        }
        if (c05650_nW != null && c05650_nW.rr()) {
            return;
        }
        if (this.searchBox.textboxKeyTyped(c2, n)) {
            return;
        }
        if (n == 1 || n == this.mc.gameSettings.keyBindInventory.getKeyCode()) {
            this.mc.thePlayer.closeScreen();
            return;
        }
        if (C04617_asx.isOnSkyblock()) {
            C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            if (c04083_ait.isEnabled()) {
                C04083_ait.biv.gv(n);
            }
            if (c04083_ait.aCE() && n != 1 && n != this.mc.gameSettings.keyBindSprint.getKeyCode()) {
                int n2;
                int n3 = C04083_ait.bhl.aFc();
                if (this.mc.thePlayer.inventory.getItemStack() == null && this.theSlot != null) {
                    for (n2 = 0; n2 < 9; ++n2) {
                        if (n != this.mc.gameSettings.keyBindsHotbar[n2].getKeyCode()) continue;
                        n3 = n2 + 36;
                    }
                }
                if (n3 >= 9 || this.mc.thePlayer.openContainer instanceof ContainerPlayer && n3 >= 5) {
                    n2 = c04083_ait.aCH().aa(n) ? 1 : 0;
                    if (c04083_ait.aDB().contains(n3)) {
                        if (n2 == 0) {
                            C05125_db.minecraft.a(C07036_ck.BASS, 0.5f);
                            return;
                        }
                        C05125_db.minecraft.a(C07036_ck.XP_ORB, 1.0f);
                        c04083_ait.aDB().remove(n3);
                        C05125_db.getInstance().getWrapper().getModProfileManager().aof();
                    } else if (n2 != 0) {
                        C05125_db.minecraft.a(C07036_ck.XP_ORB, 0.1f);
                        c04083_ait.aDB().add(n3);
                        C05125_db.getInstance().getWrapper().getModProfileManager().aof();
                    }
                }
            }
            if (this.mc.gameSettings.keyBindDrop.getKeyCode() == n && c04083_ait.aCD()) {
                C02444_Vh c02444_Vh = C03424_aOF.cUq;
                if (this.theSlot != null && this.theSlot.getHasStack()) {
                    c02444_Vh = this.theSlot.getStack().getBadlionItemStack();
                }
                if (C04083_ait.bhj.F(c02444_Vh)) {
                    return;
                }
            }
        }
        this.checkHotbarKeys(n);
        if (this.theSlot == null) return;
        if (!this.theSlot.getHasStack()) return;
        if (n == this.mc.gameSettings.keyBindPickBlock.getKeyCode()) {
            this.handleMouseClick(this.theSlot, this.theSlot.slotNumber, 0, 3);
            return;
        }
        if (n != this.mc.gameSettings.keyBindDrop.getKeyCode()) return;
        this.handleMouseClick(this.theSlot, this.theSlot.slotNumber, GuiContainer.isCtrlKeyDown() ? 1 : 0, 4);
    }

    protected boolean checkHotbarKeys(int n) {
        if (!C04083_ait.bib.aVQ()) {
            return false;
        }
        if (this.mc.thePlayer.inventory.getItemStack() == null && this.theSlot != null) {
            for (int i = 0; i < 9; ++i) {
                C04083_ait c04083_ait;
                if (n != this.mc.gameSettings.keyBindsHotbar[i].getKeyCode()) continue;
                if (C04617_asx.isOnSkyblock() && !(this instanceof GuiContainerCreative) && (c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons()).aCE() && c04083_ait.aDB().contains(i + 36)) {
                    C05125_db.minecraft.a(C07036_ck.BASS, 0.5f);
                    return false;
                }
                this.handleMouseClick(this.theSlot, this.theSlot.slotNumber, i, 2);
                C05125_db.jK.bz(0);
                return true;
            }
        }
        return false;
    }

    @Override
    public void onGuiClosed() {
        if (this.mc.thePlayer != null) {
            this.inventorySlots.onContainerClosed(this.mc.thePlayer);
        }
        C05231_fb c05231_fb = new C05231_fb();
        Wrapper.getInstance().getActiveModProfile().passEvent(c05231_fb);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }

    @Override
    public void updateScreen() {
        super.updateScreen();
        if (!this.mc.thePlayer.isEntityAlive() || this.mc.thePlayer.isDead) {
            this.mc.thePlayer.closeScreen();
        }
    }

    @Override
    public void setHoveredSlot(int n) {
        this.theSlot = this.inventorySlots.getSlot(n);
    }
}

