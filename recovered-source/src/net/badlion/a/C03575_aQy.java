/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Objects;
import net.badlion.a.C02380_UW;
import net.badlion.a.C02381_UX;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02564_Xv;
import net.badlion.a.C03419_aOA;
import net.badlion.a.C03420_aOB;
import net.badlion.a.C03572_aQv;
import net.badlion.clientcommon.util.C06942_ab;
import net.minecraft.event.ClickEvent;
import net.minecraft.event.HoverEvent;
import net.minecraft.util.ChatStyle;
import net.minecraft.util.EnumChatFormatting;

public class C03575_aQy
implements C02564_Xv {
    private static final EnumChatFormatting[] cXo = EnumChatFormatting.values();
    private ChatStyle cXp;

    public static int b(EnumChatFormatting enumChatFormatting) {
        switch (enumChatFormatting) {
            case BLACK: {
                return 0;
            }
            case DARK_BLUE: {
                return 170;
            }
            case DARK_GREEN: {
                return 43520;
            }
            case DARK_AQUA: {
                return 43690;
            }
            case DARK_RED: {
                return 0xAA0000;
            }
            case DARK_PURPLE: {
                return 0xAA00AA;
            }
            case GOLD: {
                return 0xFFAA00;
            }
            case GRAY: {
                return 0xAAAAAA;
            }
            case DARK_GRAY: {
                return 0x555555;
            }
            case BLUE: {
                return 0x5555FF;
            }
            case GREEN: {
                return 0x55FF55;
            }
            case AQUA: {
                return 0x55FFFF;
            }
            case RED: {
                return 0xFF5555;
            }
            case LIGHT_PURPLE: {
                return 0xFF55FF;
            }
            case YELLOW: {
                return 0xFFFF55;
            }
        }
        return 0xFFFFFF;
    }

    public C03575_aQy(ChatStyle chatStyle) {
        this.cXp = chatStyle;
    }

    @Override
    public C02564_Xv ajL() {
        if (this.cXp == null) {
            return new C03575_aQy(null);
        }
        return new C03575_aQy(this.cXp.createShallowCopy());
    }

    @Override
    public C02564_Xv es(boolean bl) {
        this.bJK();
        this.cXp.setItalic(bl);
        return this;
    }

    @Override
    public C02564_Xv et(boolean bl) {
        this.bJK();
        this.cXp.setBold(bl);
        return this;
    }

    @Override
    public C02564_Xv eu(boolean bl) {
        this.bJK();
        this.cXp.setUnderlined(bl);
        return this;
    }

    @Override
    public C02564_Xv ev(boolean bl) {
        this.bJK();
        this.cXp.setObfuscated(bl);
        return this;
    }

    @Override
    public C02564_Xv ew(boolean bl) {
        this.bJK();
        this.cXp.setStrikethrough(bl);
        return this;
    }

    @Override
    public C02564_Xv f(C02489_WZ c02489_WZ) {
        this.bJK();
        this.cXp.setColor((EnumChatFormatting)c02489_WZ.toMinecraftEnum(cXo, EnumChatFormatting.RESET));
        return this;
    }

    @Override
    public C02564_Xv dK(int n) {
        this.bJK();
        this.cXp.setColor((EnumChatFormatting)C02489_WZ.getNearestMinecraftColor((int)n, (Enum[])cXo, (Enum)EnumChatFormatting.RESET));
        return this;
    }

    @Override
    public C02381_UX ajM() {
        if (this.cXp == null) {
            return null;
        }
        HoverEvent hoverEvent = this.cXp.getChatHoverEvent();
        if (hoverEvent == null) {
            return null;
        }
        return new C03420_aOB(hoverEvent);
    }

    @Override
    public C02380_UW ajN() {
        if (this.cXp == null) {
            return null;
        }
        ClickEvent clickEvent = this.cXp.getChatClickEvent();
        if (clickEvent == null) {
            return null;
        }
        return new C03419_aOA(clickEvent);
    }

    @Override
    public C02564_Xv c(C02380_UW.N03246_a n03246_a, String string) {
        this.bJK();
        this.cXp.setChatClickEvent(new ClickEvent(ClickEvent.Action.values()[n03246_a.ordinal()], string));
        return this;
    }

    @Override
    public C02564_Xv c(C02381_UX.N03248_a n03248_a, C02555_Xm c02555_Xm) {
        this.bJK();
        this.cXp.setChatHoverEvent(new HoverEvent(HoverEvent.Action.values()[n03248_a.ordinal()], ((C03572_aQv)c02555_Xm).bJI()));
        return this;
    }

    @Override
    public C02564_Xv d(C02564_Xv c02564_Xv) {
        this.bJK();
        if (this == c02564_Xv) {
            throw new IllegalArgumentException("Parent style can not be equal to current style");
        }
        this.cXp.setParentStyle(c02564_Xv == null ? null : ((C03575_aQy)c02564_Xv).bJJ());
        return this;
    }

    @Override
    public C02564_Xv ajO() {
        this.bJK();
        ChatStyle chatStyle = this.cXp;
        chatStyle.setObfuscated(false);
        chatStyle.setBold(false);
        chatStyle.setStrikethrough(false);
        chatStyle.setUnderlined(false);
        chatStyle.setItalic(false);
        chatStyle.setColor(EnumChatFormatting.RESET);
        return this;
    }

    @Override
    public String ajP() {
        if (this.cXp == null) {
            return "";
        }
        return this.cXp.getFormattingCode();
    }

    @Override
    public int getColor() {
        if (this.cXp == null || this.cXp.getColor() == null) {
            return -1;
        }
        return C03575_aQy.b(this.cXp.getColor());
    }

    @Override
    public boolean hasColor() {
        ChatStyle chatStyle = this.cXp;
        if (chatStyle == null) {
            return false;
        }
        EnumChatFormatting enumChatFormatting = chatStyle.getColor();
        return enumChatFormatting != null && enumChatFormatting != EnumChatFormatting.RESET;
    }

    @Override
    public boolean isBold() {
        if (this.cXp == null) {
            return false;
        }
        return this.cXp.getBold();
    }

    @Override
    public boolean isItalic() {
        if (this.cXp == null) {
            return false;
        }
        return this.cXp.getItalic();
    }

    @Override
    public boolean ajQ() {
        if (this.cXp == null) {
            return false;
        }
        return this.cXp.getUnderlined();
    }

    @Override
    public boolean ajR() {
        if (this.cXp == null) {
            return false;
        }
        return this.cXp.getStrikethrough();
    }

    @Override
    public boolean ajS() {
        if (this.cXp == null) {
            return false;
        }
        return this.cXp.getObfuscated();
    }

    public ChatStyle bJJ() {
        return this.cXp;
    }

    @Override
    public boolean isPresent() {
        return this.cXp != null;
    }

    @Override
    public C02564_Xv g(C02489_WZ c02489_WZ) {
        if (c02489_WZ == C02489_WZ.RESET) {
            return C06942_ab.bBd();
        }
        ChatStyle chatStyle = this.cXp;
        if (chatStyle == null) {
            chatStyle = new ChatStyle();
        }
        EnumChatFormatting enumChatFormatting = chatStyle.getColor();
        boolean bl = chatStyle.getBold();
        boolean bl2 = chatStyle.getItalic();
        boolean bl3 = chatStyle.getStrikethrough();
        boolean bl4 = chatStyle.getUnderlined();
        boolean bl5 = chatStyle.getObfuscated();
        switch (c02489_WZ) {
            case OBFUSCATED: {
                bl5 = true;
                break;
            }
            case BOLD: {
                bl = true;
                break;
            }
            case STRIKETHROUGH: {
                bl3 = true;
                break;
            }
            case UNDERLINE: {
                bl4 = true;
                break;
            }
            case ITALIC: {
                bl2 = true;
                break;
            }
            default: {
                bl5 = false;
                bl = false;
                bl3 = false;
                bl4 = false;
                bl2 = false;
                enumChatFormatting = (EnumChatFormatting)c02489_WZ.toMinecraftEnum(cXo, EnumChatFormatting.RESET);
            }
        }
        ChatStyle chatStyle2 = new ChatStyle();
        chatStyle2.setColor(enumChatFormatting).setBold(bl).setItalic(bl2).setUnderlined(bl4).setStrikethrough(bl3).setObfuscated(bl5).setChatClickEvent(chatStyle.getChatClickEvent()).setChatHoverEvent(chatStyle.getChatHoverEvent());
        return new C03575_aQy(chatStyle2);
    }

    @Override
    public C02474_WK ajU() {
        return null;
    }

    @Override
    public boolean ajF() {
        return false;
    }

    private void bJK() {
        if (this.cXp == null) {
            this.cXp = new ChatStyle();
        }
    }

    public int hashCode() {
        if (this.bJJ() == null) {
            return 0;
        }
        return this.bJJ().hashCode();
    }

    public boolean equals(Object object) {
        if (!(object instanceof C02564_Xv)) {
            return false;
        }
        return Objects.equals(this.bJJ(), ((C02564_Xv)object).ajT());
    }

    @Override
    public /* synthetic */ Object ajT() {
        return this.bJJ();
    }
}

