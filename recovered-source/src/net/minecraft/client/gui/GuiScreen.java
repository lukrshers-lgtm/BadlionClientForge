/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Splitter
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Sets
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.input.Keyboard
 *  org.lwjgl.input.Mouse
 *  tv.twitch.chat.ChatUserInfo
 */
package net.minecraft.client.gui;

import com.google.common.base.Splitter;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.awt.Toolkit;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.Transferable;
import java.io.File;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import net.badlion.a.C01297_A;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C03491_aPT;
import net.badlion.a.C03637_aaX;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04499_aql;
import net.badlion.a.C04831_awz;
import net.badlion.a.C05125_db;
import net.badlion.a.C05166_eP;
import net.badlion.a.C05230_fa;
import net.badlion.a.C05232_fc;
import net.badlion.a.C05247_fr;
import net.badlion.a.C05401_im;
import net.badlion.a.C05650_nW;
import net.badlion.a.C06223_yM;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06501_P;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiConfirmOpenLink;
import net.minecraft.client.gui.GuiLabel;
import net.minecraft.client.gui.GuiScreenBook;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.gui.GuiYesNoCallback;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.gui.inventory.GuiContainerCreative;
import net.minecraft.client.gui.inventory.GuiCrafting;
import net.minecraft.client.gui.inventory.GuiEditSign;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.gui.stream.GuiTwitchUserMode;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.EntityList;
import net.minecraft.event.ClickEvent;
import net.minecraft.event.HoverEvent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTException;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.stats.Achievement;
import net.minecraft.stats.StatBase;
import net.minecraft.stats.StatList;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import tv.twitch.chat.ChatUserInfo;

public abstract class GuiScreen
extends Gui
implements GuiYesNoCallback {
    private static final Logger LOGGER = LogManager.getLogger();
    private static final Set<String> PROTOCOLS = Sets.newHashSet((Object[])new String[]{"http", "https"});
    private static final Splitter NEWLINE_SPLITTER = Splitter.on((char)'\n');
    protected Minecraft mc;
    protected RenderItem itemRender;
    public int width;
    public int height;
    protected List<GuiButton> buttonList = Lists.newArrayList();
    protected List<GuiLabel> labelList = Lists.newArrayList();
    public boolean allowUserInput;
    public FontRenderer fontRendererObj;
    private GuiButton selectedButton;
    private int eventButton;
    private long lastMouseEvent;
    private int touchValue;
    public URI clickedLinkURI;
    private GuiTextField textField;

    public void drawScreen(int n, int n2, float f2) {
        int n3;
        for (n3 = 0; n3 < this.buttonList.size(); ++n3) {
            this.buttonList.get(n3).drawButton(this.mc, n, n2);
        }
        for (n3 = 0; n3 < this.labelList.size(); ++n3) {
            this.labelList.get(n3).drawLabel(this.mc, n, n2);
        }
    }

    protected void keyTyped(char c2, int n) {
        if (!(this instanceof GuiScreenBook) && !(this instanceof GuiEditSign)) {
            C05232_fc c05232_fc = new C05232_fc(c2, n);
            Wrapper.getInstance().getActiveModProfile().passEvent(c05232_fc);
        }
        if (n == 1) {
            this.mc.displayGuiScreen(null);
            if (this.mc.currentScreen == null) {
                this.mc.setIngameFocus();
            }
        }
    }

    public static String getClipboardString() {
        try {
            Transferable transferable = Toolkit.getDefaultToolkit().getSystemClipboard().getContents(null);
            if (transferable != null && transferable.isDataFlavorSupported(DataFlavor.stringFlavor)) {
                return (String)transferable.getTransferData(DataFlavor.stringFlavor);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        return "";
    }

    public static void setClipboardString(String string) {
        if (!StringUtils.isEmpty((CharSequence)string)) {
            try {
                StringSelection stringSelection = new StringSelection(string);
                Toolkit.getDefaultToolkit().getSystemClipboard().setContents(stringSelection, null);
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
    }

    protected void renderToolTip(ItemStack itemStack, int n, int n2) {
        if (C04083_ait.bhd.b(itemStack.getBadlionItemStack(), n, n2)) {
            return;
        }
        List<String> list = itemStack.getTooltip(this.mc.thePlayer, this.mc.gameSettings.advancedItemTooltips);
        C04083_ait.bhn.a(itemStack.getBadlionItemStack(), list);
        for (int i = 0; i < list.size(); ++i) {
            if (i == 0) {
                list.set(i, (Object)((Object)itemStack.getRarity().rarityColor) + list.get(i));
                continue;
            }
            list.set(i, (Object)((Object)EnumChatFormatting.GRAY) + list.get(i));
        }
        this.drawHoveringText(list, n, n2);
        C04083_ait.bhn.aHg();
    }

    protected void drawCreativeTabHoveringText(String string, int n, int n2) {
        this.drawHoveringText(Arrays.asList(string), n, n2);
    }

    public void drawHoveringText(List<String> list, int n, int n2) {
        if (C05125_db.getInstance().getActiveModProfile().getChat().b(list, n, n2)) {
            return;
        }
        if (!(list = C05125_db.jK.t(list)).isEmpty()) {
            int n3;
            boolean bl;
            GlStateManager.disableRescaleNormal();
            RenderHelper.disableStandardItemLighting();
            GlStateManager.disableLighting();
            boolean bl2 = bl = C05125_db.getInstance().fI().q(C05650_nW.class) || C05125_db.getInstance().fI().q(C06501_P.class);
            if (bl) {
                GlStateManager.enableDepth();
                GlStateManager.pushMatrix();
                GlStateManager.translate(0.0f, 0.0f, 420.0f);
            } else {
                GlStateManager.disableDepth();
            }
            int n4 = 0;
            C04083_ait.bhn.Z(list);
            for (String string : list) {
                n3 = this.fontRendererObj.getStringWidth(string);
                if (n3 <= n4) continue;
                n4 = n3;
            }
            int n5 = n + 12;
            int n6 = n2 - 12;
            n3 = 8;
            if (list.size() > 1) {
                n3 += 2 + (list.size() - 1) * 10;
            }
            if (n5 + n4 > this.width) {
                n5 -= 28 + n4;
            }
            if (n6 + n3 + 6 > this.height) {
                n6 = this.height - n3 - 6;
            }
            if (C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getScrollableTooltip().isTrue()) {
                n6 = Math.max(n6, 4);
                if (C05125_db.jK.Mg() && list.size() != 1) {
                    n3 -= 2;
                }
                C05125_db.getInstance();
                n6 += C05125_db.jK.bB(list.size());
            }
            int n7 = -1;
            float f2 = -1.0f;
            if (this instanceof GuiContainer && C04831_awz.bkK().bkL()) {
                Item item;
                ItemStack itemStack;
                GuiContainer guiContainer = (GuiContainer)this;
                if (guiContainer.theSlot != null && guiContainer.theSlot.getHasStack() && (itemStack = guiContainer.theSlot.getStack()) != null && (item = itemStack.getItem()) instanceof ItemFood) {
                    ItemFood itemFood = (ItemFood)itemStack.getItem();
                    n7 = itemFood.getHealAmount(itemStack);
                    f2 = itemFood.getSaturationModifier(itemStack) * (float)n7 * 2.0f;
                    n3 += 11;
                    int n8 = C04831_awz.bkK().dD(f2);
                    if (n8 > 0) {
                        n3 += 11;
                    }
                    int n9 = Math.max(n7, n8);
                    n4 = Math.max(n4, 1 + n9 * 8);
                }
            }
            this.zLevel = 300.0f;
            this.itemRender.zLevel = 300.0f;
            int n10 = -267386864;
            this.drawGradientRect(n5 - 3, n6 - 4, n5 + n4 + 3, n6 - 3, n10, n10);
            this.drawGradientRect(n5 - 3, n6 + n3 + 3, n5 + n4 + 3, n6 + n3 + 4, n10, n10);
            this.drawGradientRect(n5 - 3, n6 - 3, n5 + n4 + 3, n6 + n3 + 3, n10, n10);
            this.drawGradientRect(n5 - 4, n6 - 3, n5 - 3, n6 + n3 + 3, n10, n10);
            this.drawGradientRect(n5 + n4 + 3, n6 - 3, n5 + n4 + 4, n6 + n3 + 3, n10, n10);
            int n11 = 0x505000FF;
            int n12 = (n11 & 0xFEFEFE) >> 1 | n11 & 0xFF000000;
            this.drawGradientRect(n5 - 3, n6 - 3 + 1, n5 - 3 + 1, n6 + n3 + 3 - 1, n11, n12);
            this.drawGradientRect(n5 + n4 + 2, n6 - 3 + 1, n5 + n4 + 3, n6 + n3 + 3 - 1, n11, n12);
            this.drawGradientRect(n5 - 3, n6 - 3, n5 + n4 + 3, n6 - 3 + 1, n11, n11);
            this.drawGradientRect(n5 - 3, n6 + n3 + 2, n5 + n4 + 3, n6 + n3 + 3, n12, n12);
            if (bl) {
                GlStateManager.translate(0.0f, 0.0f, 421.0f);
            }
            for (int i = 0; i < list.size(); ++i) {
                String string = list.get(i);
                this.fontRendererObj.drawStringWithShadow(string, n5, n6, -1);
                if (i == 0 && C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getScrollableTooltip().isTrue() && !C05125_db.jK.Mg()) {
                    n6 += 2;
                }
                n6 += 10;
            }
            if (n7 != -1) {
                C04831_awz.bkK().a(n5, ++n6, n7, f2);
            }
            this.zLevel = 0.0f;
            this.itemRender.zLevel = 0.0f;
            if (bl) {
                GlStateManager.popMatrix();
            }
            GlStateManager.enableLighting();
            GlStateManager.enableDepth();
            RenderHelper.enableStandardItemLighting();
            GlStateManager.enableRescaleNormal();
        }
    }

    protected void handleComponentHover(IChatComponent iChatComponent, int n, int n2) {
        if (iChatComponent != null && iChatComponent.getChatStyle().getChatHoverEvent() != null) {
            block21: {
                HoverEvent hoverEvent = iChatComponent.getChatStyle().getChatHoverEvent();
                if (hoverEvent.getAction() == HoverEvent.Action.SHOW_ITEM) {
                    ItemStack itemStack = null;
                    try {
                        NBTTagCompound nBTTagCompound = JsonToNBT.getTagFromJson(hoverEvent.getValue().getUnformattedText());
                        if (nBTTagCompound instanceof NBTTagCompound) {
                            itemStack = ItemStack.loadItemStackFromNBT(nBTTagCompound);
                        }
                    }
                    catch (NBTException nBTException) {
                        // empty catch block
                    }
                    if (itemStack != null) {
                        this.renderToolTip(itemStack, n, n2);
                    } else {
                        this.drawCreativeTabHoveringText((Object)((Object)EnumChatFormatting.RED) + "Invalid Item!", n, n2);
                    }
                } else if (hoverEvent.getAction() == HoverEvent.Action.SHOW_ENTITY) {
                    if (this.mc.gameSettings.advancedItemTooltips) {
                        try {
                            NBTTagCompound nBTTagCompound = JsonToNBT.getTagFromJson(hoverEvent.getValue().getUnformattedText());
                            if (nBTTagCompound instanceof NBTTagCompound) {
                                ArrayList arrayList = Lists.newArrayList();
                                NBTTagCompound nBTTagCompound2 = nBTTagCompound;
                                arrayList.add(nBTTagCompound2.getString("name"));
                                if (nBTTagCompound2.hasKey("type", 8)) {
                                    String string = nBTTagCompound2.getString("type");
                                    arrayList.add("Type: " + string + " (" + EntityList.getIDFromString(string) + ")");
                                }
                                arrayList.add(nBTTagCompound2.getString("id"));
                                this.drawHoveringText(arrayList, n, n2);
                                break block21;
                            }
                            this.drawCreativeTabHoveringText((Object)((Object)EnumChatFormatting.RED) + "Invalid Entity!", n, n2);
                        }
                        catch (NBTException nBTException) {
                            this.drawCreativeTabHoveringText((Object)((Object)EnumChatFormatting.RED) + "Invalid Entity!", n, n2);
                        }
                    }
                } else if (hoverEvent.getAction() == HoverEvent.Action.SHOW_TEXT) {
                    ArrayList<String> arrayList = new ArrayList<String>(NEWLINE_SPLITTER.splitToList((CharSequence)hoverEvent.getValue().getFormattedText()));
                    this.drawHoveringText(arrayList, n, n2);
                    C04083_ait.bhn.aHg();
                } else if (hoverEvent.getAction() == HoverEvent.Action.SHOW_ACHIEVEMENT) {
                    StatBase statBase = StatList.getOneShotStat(hoverEvent.getValue().getUnformattedText());
                    if (statBase != null) {
                        IChatComponent iChatComponent2 = statBase.getStatName();
                        ChatComponentTranslation chatComponentTranslation = new ChatComponentTranslation("stats.tooltip.type." + (statBase.isAchievement() ? "achievement" : "statistic"), new Object[0]);
                        chatComponentTranslation.getChatStyle().setItalic(true);
                        String string = statBase instanceof Achievement ? ((Achievement)statBase).getDescription() : null;
                        ArrayList arrayList = Lists.newArrayList((Object[])new String[]{iChatComponent2.getFormattedText(), chatComponentTranslation.getFormattedText()});
                        if (string != null) {
                            arrayList.addAll(this.fontRendererObj.listFormattedStringToWidth(string, 150));
                        }
                        this.drawHoveringText(arrayList, n, n2);
                    } else {
                        this.drawCreativeTabHoveringText((Object)((Object)EnumChatFormatting.RED) + "Invalid statistic/achievement!", n, n2);
                    }
                }
            }
            GlStateManager.disableLighting();
        }
    }

    protected void setText(String string, boolean bl) {
    }

    protected boolean handleComponentClick(IChatComponent iChatComponent) {
        if (iChatComponent == null) {
            return false;
        }
        ClickEvent clickEvent = iChatComponent.getChatStyle().getChatClickEvent();
        if (GuiScreen.isShiftKeyDown()) {
            if (iChatComponent.getChatStyle().getInsertion() != null) {
                this.setText(iChatComponent.getChatStyle().getInsertion(), false);
            }
        } else if (clickEvent != null) {
            block23: {
                if (clickEvent.getAction() == ClickEvent.Action.OPEN_URL) {
                    if (!this.mc.gameSettings.chatLinks) {
                        return false;
                    }
                    try {
                        URI uRI = new URI(clickEvent.getValue());
                        String string = uRI.getScheme();
                        if (string == null) {
                            throw new URISyntaxException(clickEvent.getValue(), "Missing protocol");
                        }
                        if (!PROTOCOLS.contains(string.toLowerCase())) {
                            throw new URISyntaxException(clickEvent.getValue(), "Unsupported protocol: " + string.toLowerCase());
                        }
                        if (this.mc.gameSettings.chatLinksPrompt) {
                            this.clickedLinkURI = uRI;
                            this.mc.displayGuiScreen(new GuiConfirmOpenLink((GuiYesNoCallback)this, clickEvent.getValue(), 31102009, false));
                            break block23;
                        }
                        this.openWebLink(uRI);
                    }
                    catch (URISyntaxException uRISyntaxException) {
                        LOGGER.error("Can't open url for " + clickEvent, (Throwable)uRISyntaxException);
                    }
                } else if (clickEvent.getAction() == ClickEvent.Action.OPEN_FILE) {
                    URI uRI = new File(clickEvent.getValue()).toURI();
                    this.openWebLink(uRI);
                } else if (clickEvent.getAction() == ClickEvent.Action.SUGGEST_COMMAND) {
                    this.setText(clickEvent.getValue(), true);
                } else if (clickEvent.getAction() == ClickEvent.Action.RUN_COMMAND) {
                    this.sendChatMessage(clickEvent.getValue(), false);
                } else if (clickEvent.getAction() == ClickEvent.Action.TWITCH_USER_INFO) {
                    ChatUserInfo chatUserInfo = this.mc.getTwitchStream().func_152926_a(clickEvent.getValue());
                    if (chatUserInfo != null) {
                        this.mc.displayGuiScreen(new GuiTwitchUserMode(this.mc.getTwitchStream(), chatUserInfo));
                    } else {
                        LOGGER.error("Tried to handle twitch user but couldn't find them!");
                    }
                } else {
                    LOGGER.error("Don't know how to handle " + clickEvent);
                }
            }
            return true;
        }
        return false;
    }

    public void sendChatMessage(String string) {
        this.sendChatMessage(string, true);
    }

    public void sendChatMessage(String string, boolean bl) {
        C05166_eP c05166_eP = new C05166_eP(string);
        Wrapper.getInstance().getActiveModProfile().passEvent(c05166_eP);
        if (c05166_eP.ku()) {
            return;
        }
        string = c05166_eP.kH();
        if (bl) {
            this.mc.ingameGUI.getChatGUI().addToSentMessages(string);
        }
        this.mc.thePlayer.sendChatMessage(string);
    }

    protected void mouseClicked(int n, int n2, int n3) {
        C05230_fa c05230_fa = new C05230_fa(n3);
        Wrapper.getInstance().getActiveModProfile().passEvent(c05230_fa);
        if (n3 == 0) {
            for (int i = 0; i < this.buttonList.size(); ++i) {
                GuiButton guiButton = this.buttonList.get(i);
                if (!guiButton.mousePressed(this.mc, n, n2)) continue;
                this.selectedButton = guiButton;
                this.actionPerformed(guiButton);
                guiButton.playPressSound(this.mc.getSoundHandler());
            }
        }
    }

    protected void mouseReleased(int n, int n2, int n3) {
        if (this.selectedButton != null && n3 == 0) {
            this.selectedButton.mouseReleased(n, n2);
            this.selectedButton = null;
        }
    }

    protected void mouseClickMove(int n, int n2, int n3, long l) {
    }

    protected void actionPerformed(GuiButton guiButton) {
    }

    public void setWorldAndResolution(Minecraft minecraft, int n, int n2) {
        this.mc = minecraft;
        this.itemRender = minecraft.getRenderItem();
        this.fontRendererObj = minecraft.fontRendererObj;
        this.width = n;
        this.height = n2;
        C03637_aaX c03637_aaX = C05125_db.getInstance().getWrapper().getActiveModProfile().getGuiMod();
        if (c03637_aaX.isEnabled()) {
            C03637_aaX.N04710_c n04710_c = null;
            if (this instanceof GuiInventory || this instanceof GuiContainerCreative) {
                n04710_c = C03637_aaX.N04710_c.INVENTORY;
            } else if (this instanceof GuiChest) {
                n04710_c = C03637_aaX.N04710_c.CHEST;
            } else if (this instanceof GuiContainer && !(this instanceof GuiCrafting) || this instanceof GuiEditSign || this instanceof GuiScreenBook) {
                n04710_c = C03637_aaX.N04710_c.MISC_INVENTORY;
            } else if (this instanceof GuiCrafting) {
                n04710_c = C03637_aaX.N04710_c.CRAFTING_TABLE;
            }
            if (n04710_c != null) {
                C03637_aaX.N04709_b n04709_b = C03637_aaX.d(n04710_c);
                double d2 = n04709_b.aUD;
                int n3 = n04709_b.scale;
                C01297_A c01297_A = new C01297_A(d2, n3);
                this.height = c01297_A.getScaledHeight();
                this.width = c01297_A.getScaledWidth();
            }
        }
        this.buttonList.clear();
        this.initGui();
    }

    public void setGuiSize(int n, int n2) {
        this.width = n;
        this.height = n2;
    }

    public void initGui() {
    }

    public void handleInput() {
        if (Mouse.isCreated()) {
            while (Mouse.next()) {
                this.handleMouseInput();
                if (Mouse.getEventButtonState() && this.selectedButton == null) {
                    C05125_db.getInstance().fI().p(Mouse.getX(), this.mc.displayHeight - Mouse.getY(), Mouse.getEventButton());
                }
                C05125_db.getInstance().fI().G(Mouse.getX(), this.mc.displayHeight - Mouse.getY());
                int n = C05125_db.minecraft.Vp();
                if (n == 0) continue;
                C05125_db.getInstance().fI().aC(n);
                if (!C04083_ait.bib.aVV()) continue;
                C04083_ait.bib.aVW().a(new C03491_aPT(this.mc.currentScreen), n);
            }
        }
        if (Keyboard.isCreated()) {
            while (Keyboard.next()) {
                if (!(this instanceof GuiScreenBook) && !(this instanceof GuiEditSign)) {
                    if (C05125_db.jI.e(Keyboard.getEventKey(), Keyboard.getEventKeyState())) continue;
                    this.handleKeyboardInput();
                    continue;
                }
                this.handleKeyboardInput();
            }
        }
    }

    public void handleMouseInput() {
        int n = Mouse.getEventX() * this.width / this.mc.displayWidth;
        int n2 = this.height - Mouse.getEventY() * this.height / this.mc.displayHeight - 1;
        int n3 = Mouse.getEventButton();
        if (Mouse.getEventButtonState()) {
            if (this.mc.gameSettings.touchscreen && this.touchValue++ > 0) {
                return;
            }
            this.eventButton = n3;
            this.lastMouseEvent = Minecraft.getSystemTime();
            if (C04083_ait.bib.aVV()) {
                C04083_ait.bib.aVW().a((C02508_Ws)new C03491_aPT(this.mc.currentScreen), n, n2, n3);
            } else {
                this.mouseClicked(n, n2, this.eventButton);
            }
        } else if (n3 != -1) {
            if (this.mc.gameSettings.touchscreen && --this.touchValue > 0) {
                return;
            }
            this.eventButton = -1;
            if (C04083_ait.bib.aVV()) {
                C04083_ait.bib.aVW().b(new C03491_aPT(this.mc.currentScreen), n, n2, n3);
            } else {
                this.mouseReleased(n, n2, n3);
            }
        } else if (this.eventButton != -1 && this.lastMouseEvent > 0L) {
            long l = Minecraft.getSystemTime() - this.lastMouseEvent;
            if (C04083_ait.bib.aVV()) {
                C04083_ait.bib.aVW().a(new C03491_aPT(this.mc.currentScreen), n, n2, this.eventButton, l);
            } else {
                this.mouseClickMove(n, n2, this.eventButton, l);
            }
        }
        C05125_db.getInstance().getWrapper().getActiveModProfile().passEvent(new C05247_fr());
    }

    public void handleKeyboardInput() {
        boolean bl = false;
        if (!C05125_db.getInstance().fC().ayw()) {
            for (C06223_yM c06223_yM : C05125_db.getInstance().fI().zZ()) {
                if (!c06223_yM.zu() && !(c06223_yM instanceof C05401_im)) continue;
                bl = true;
                break;
            }
        }
        char c2 = Keyboard.getEventCharacter();
        if (C04083_ait.bib.aVV() && C04083_ait.bib.aVW().a((C02508_Ws)new C03491_aPT(this.mc.currentScreen), Keyboard.getEventKey(), Keyboard.getEventCharacter(), Keyboard.getEventKeyState())) {
            return;
        }
        if (Keyboard.getEventKey() == 0 && c2 >= ' ' || Keyboard.getEventKeyState()) {
            if (!(this instanceof GuiScreenBook) && !(this instanceof GuiEditSign)) {
                boolean bl2 = C05125_db.getInstance().fI().a(Keyboard.getEventKey(), Keyboard.getEventCharacter(), true);
                if (bl2 && bl) {
                    return;
                }
                this.keyTyped(Keyboard.getEventCharacter(), Keyboard.getEventKey());
            } else {
                this.keyTyped(Keyboard.getEventCharacter(), Keyboard.getEventKey());
            }
        } else {
            boolean bl3 = C05125_db.getInstance().fI().a(Keyboard.getEventKey(), Keyboard.getEventCharacter(), false);
            if (bl3 && bl) {
                return;
            }
        }
        this.mc.dispatchKeypresses();
    }

    public void updateScreen() {
    }

    public void onGuiClosed() {
        C05125_db.getInstance().fI().zV();
    }

    public void drawDefaultBackground() {
        this.drawWorldBackground(0);
    }

    public void handleKeyPressOnState(C04499_aql c04499_aql, char c2, int n) {
        if (this.textField == null) {
            this.textField = new GuiTextField(0, this.fontRendererObj, 0, 0, 0, 0);
        }
        this.textField.height = 10;
        this.textField.width = c04499_aql.width * 10 / c04499_aql.height;
        this.textField.text = c04499_aql.text;
        this.textField.maxStringLength = c04499_aql.bOf;
        this.textField.lineScrollOffset = c04499_aql.bOg;
        this.textField.cursorPosition = c04499_aql.bOh;
        this.textField.selectionEnd = c04499_aql.bOi;
        this.textField.setFocused(true);
        this.textField.textboxKeyTyped(c2, n);
        c04499_aql.text = this.textField.text;
        c04499_aql.bOg = this.textField.lineScrollOffset;
        c04499_aql.bOh = this.textField.cursorPosition;
        c04499_aql.bOi = this.textField.selectionEnd;
    }

    public void handleMousePressOnState(C04499_aql c04499_aql, int n, int n2, int n3) {
        if (this.textField == null) {
            this.textField = new GuiTextField(0, this.fontRendererObj, 0, 0, 0, 0);
        }
        this.textField.height = 10;
        this.textField.width = c04499_aql.width * 10 / c04499_aql.height;
        this.textField.text = c04499_aql.text;
        this.textField.maxStringLength = c04499_aql.bOf;
        this.textField.lineScrollOffset = c04499_aql.bOg;
        this.textField.cursorPosition = c04499_aql.bOh;
        this.textField.selectionEnd = c04499_aql.bOi;
        this.textField.setFocused(true);
        this.textField.mouseClicked(n2 * 10 / c04499_aql.height, n3, n);
        c04499_aql.text = this.textField.text;
        c04499_aql.bOg = this.textField.lineScrollOffset;
        c04499_aql.bOh = this.textField.cursorPosition;
        c04499_aql.bOi = this.textField.selectionEnd;
    }

    public void setHoveredSlot(int n) {
    }

    public void drawWorldBackground(int n) {
        if (this.mc.theWorld != null) {
            if (!C05125_db.getInstance().getWrapper().getActiveModProfile().getInventoryBlur().isEnabled() || C05125_db.getInstance().getWrapper().getActiveModProfile().getInventoryBlur().beX()) {
                this.drawGradientRect(0, 0, this.width, this.height, -1072689136, -804253680);
            }
        } else {
            this.drawBackground(n);
        }
    }

    public void drawBackground(int n) {
        GlStateManager.disableLighting();
        GlStateManager.disableFog();
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        this.mc.getTextureManager().bindTexture(optionsBackground);
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        float f2 = 32.0f;
        worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
        worldRenderer.pos(0.0, this.height, 0.0).tex(0.0, (float)this.height / 32.0f + (float)n).color(64, 64, 64, 255).endVertex();
        worldRenderer.pos(this.width, this.height, 0.0).tex((float)this.width / 32.0f, (float)this.height / 32.0f + (float)n).color(64, 64, 64, 255).endVertex();
        worldRenderer.pos(this.width, 0.0, 0.0).tex((float)this.width / 32.0f, n).color(64, 64, 64, 255).endVertex();
        worldRenderer.pos(0.0, 0.0, 0.0).tex(0.0, n).color(64, 64, 64, 255).endVertex();
        tessellator.draw();
    }

    public boolean doesGuiPauseGame() {
        return true;
    }

    @Override
    public void confirmClicked(boolean bl, int n) {
        if (n == 31102009) {
            if (bl) {
                this.openWebLink(this.clickedLinkURI);
            }
            this.clickedLinkURI = null;
            this.mc.displayGuiScreen(this);
        }
    }

    public void openWebLink(URI uRI) {
        try {
            Class<?> clazz = Class.forName("java.awt.Desktop");
            Object object = clazz.getMethod("getDesktop", new Class[0]).invoke(null, new Object[0]);
            clazz.getMethod("browse", URI.class).invoke(object, uRI);
        }
        catch (Throwable throwable) {
            LOGGER.error("Couldn't open link", throwable);
        }
    }

    public static boolean isCtrlKeyDown() {
        return Minecraft.isRunningOnMac && (Keyboard.isKeyDown((int)219) || Keyboard.isKeyDown((int)220)) || Keyboard.isKeyDown((int)29) || Keyboard.isKeyDown((int)157);
    }

    public static boolean isShiftKeyDown() {
        return Keyboard.isKeyDown((int)42) || Keyboard.isKeyDown((int)54);
    }

    public static boolean isAltKeyDown() {
        return Keyboard.isKeyDown((int)56) || Keyboard.isKeyDown((int)184);
    }

    public static boolean isKeyComboCtrlX(int n) {
        return n == 45 && GuiScreen.isCtrlKeyDown() && !GuiScreen.isShiftKeyDown() && !GuiScreen.isAltKeyDown();
    }

    public static boolean isKeyComboCtrlV(int n) {
        return n == 47 && GuiScreen.isCtrlKeyDown() && !GuiScreen.isShiftKeyDown() && !GuiScreen.isAltKeyDown();
    }

    public static boolean isKeyComboCtrlC(int n) {
        return n == 46 && GuiScreen.isCtrlKeyDown() && !GuiScreen.isShiftKeyDown() && !GuiScreen.isAltKeyDown();
    }

    public static boolean isKeyComboCtrlA(int n) {
        return n == 30 && GuiScreen.isCtrlKeyDown() && !GuiScreen.isShiftKeyDown() && !GuiScreen.isAltKeyDown();
    }

    public void onResize(Minecraft minecraft, int n, int n2) {
        this.setWorldAndResolution(minecraft, n, n2);
    }
}

