/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.a;

import java.text.SimpleDateFormat;
import java.util.Date;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02796_aCN;
import net.badlion.a.C05116_dS;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;

@C02744_aBO
public class C05104_dG {
    private MutableBoolean compactMode = new MutableBoolean(true);
    private MutableBoolean fancyFont = new MutableBoolean(false);
    private MutableBoolean filterDm = new MutableBoolean(false);
    private MutableBoolean dontCloseChat = new MutableBoolean(false);
    private MutableBoolean moveChatRightAboveHearts = new MutableBoolean(false);
    private MutableBoolean textBackgroundShadow = new MutableBoolean(true);
    private MutableBoolean vanillaBackground = new MutableBoolean(false);
    private MutableBoolean timeStamp24h = new MutableBoolean(true);
    private N06444_a timeStampType = N06444_a.NONE;
    private C02796_aCN timeStampColor = C02796_aCN.WHITE;
    private C05116_dS notificationPosition = C05116_dS.BOTTOM_RIGHT;
    private MutableDouble opacityInputField = new MutableDouble(0.3);
    private MutableDouble opacityBackground = new MutableDouble(0.3);
    private MutableDouble opacityIngame = new MutableDouble(0.7);
    public MutableDouble chatWidth = new MutableDouble(0.5);
    public MutableDouble chatHeightUnfocused = new MutableDouble(0.5);
    public MutableDouble chatHeightFocused = new MutableDouble(0.5);
    public MutableDouble chatFontSize = new MutableDouble(15.0);
    private transient SimpleDateFormat timestampFormat;

    public MutableBoolean ix() {
        return this.compactMode;
    }

    public MutableBoolean iy() {
        return this.vanillaBackground;
    }

    public MutableDouble iz() {
        return this.opacityInputField;
    }

    public MutableDouble iA() {
        return this.opacityIngame;
    }

    public MutableDouble iB() {
        return this.opacityBackground;
    }

    public void a(N06444_a n06444_a) {
        this.timeStampType = n06444_a;
        this.timestampFormat = new SimpleDateFormat(this.timeStamp24h.booleanValue() ? this.timeStampType.format24 : this.timeStampType.format12);
    }

    public void a(C02796_aCN c02796_aCN) {
        this.timeStampColor = c02796_aCN;
    }

    public MutableBoolean iC() {
        return this.textBackgroundShadow;
    }

    public MutableBoolean iD() {
        return this.timeStamp24h;
    }

    public N06444_a iE() {
        return this.timeStampType;
    }

    public C02796_aCN iF() {
        return this.timeStampColor;
    }

    public MutableBoolean iG() {
        return this.fancyFont;
    }

    public MutableBoolean iH() {
        return this.filterDm;
    }

    public MutableDouble iI() {
        return this.chatWidth;
    }

    public MutableDouble iJ() {
        return this.chatHeightFocused;
    }

    public MutableDouble iK() {
        return this.chatHeightUnfocused;
    }

    public MutableDouble iL() {
        return this.chatFontSize;
    }

    public MutableBoolean iM() {
        return this.moveChatRightAboveHearts;
    }

    public MutableBoolean iN() {
        return this.dontCloseChat;
    }

    public void a(MutableBoolean mutableBoolean) {
        this.dontCloseChat = mutableBoolean;
    }

    public String a(Date date) {
        if (date == null) {
            return null;
        }
        if (this.timestampFormat == null) {
            this.timestampFormat = new SimpleDateFormat(this.timeStamp24h.booleanValue() ? this.timeStampType.format24 : this.timeStampType.format12);
        }
        if (this.timeStampType != N06444_a.NONE) {
            return this.timeStampColor.getColor() + this.timestampFormat.format(date);
        }
        return null;
    }

    public C05116_dS hF() {
        return this.notificationPosition;
    }

    public void a(C05116_dS c05116_dS) {
        this.notificationPosition = c05116_dS;
    }

    public static enum N06444_a {
        NONE("", ""),
        YEAR_MONTH_DAY_HOUR_MINUTE_SECOND("[MMM d yyyy h:mm:ss a] ", "[MMM d yyyy HH:mm:ss] "),
        YEAR_MONTH_DAY_HOUR_MINUTE("[MMM d yyyy h:mm a] ", "[MMM d yyyy HH:mm] "),
        MONTH_DAY_HOUR_MINUTE_SECOND("[MMM d h:mm:ss a] ", "[MMM d HH:mm:ss] "),
        MONTH_DAY_HOUR_MINUTE("[MMM d h:mm a] ", "[MMM d HH:mm] "),
        DAY_HOUR_MINUTE_SECOND("[E h:mm:ss a] ", "[E HH:mm:ss] "),
        DAY_HOUR_MINUTE("[E h:mm a] ", "[E HH:mm] "),
        HOUR_MINUTE_SECOND("[h:mm:ss a] ", "[HH:mm:ss] "),
        HOUR_MINUTE("[h:mm a] ", "[HH:mm] ");

        private final String format12;
        private final String format24;

        private N06444_a(String string2, String string3) {
            this.format12 = string2;
            this.format24 = string3;
        }

        public String getPreview(boolean bl) {
            if (this != NONE) {
                Date date = new Date();
                return new SimpleDateFormat(bl ? this.format24 : this.format12).format(date);
            }
            return C01883_LC.b("None", new Object[0]);
        }

        public String getFormat12() {
            return this.format12;
        }

        public String getFormat24() {
            return this.format24;
        }
    }
}

