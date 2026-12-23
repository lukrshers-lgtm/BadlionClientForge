/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06910_W;

public enum C04498_aqk {
    DEFAULT_LIGHT(-3750202),
    DEFAULT_DARK(-12566464),
    DARK_BLUE(-13617840);

    public final int mainColor;
    public final int searchNoMatchOverlay;
    public final int panelBackground;
    public final int panelBorderRight;
    public final int panelBorderLeft;
    public final int panelBorderOut;
    public final int insetBackground;
    public final int insetBorderRight;
    public final int insetBorderLeft;

    private C04498_aqk(int n2) {
        C06908_U c06908_U = new C06908_U(n2);
        this.mainColor = n2;
        this.searchNoMatchOverlay = -1728053248;
        this.panelBorderOut = -16777216;
        this.panelBackground = C06910_W.c(c06908_U);
        this.panelBorderLeft = C06910_W.c(c06908_U.bAV());
        this.panelBorderRight = C06910_W.c(c06908_U.bAW().bAW().bAW());
        this.insetBackground = C06910_W.c(c06908_U.bAW());
        this.insetBorderLeft = C06910_W.c(c06908_U.bAW().bAW().bAW());
        this.insetBorderRight = C06910_W.c(c06908_U.bAV());
    }
}

