/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;

public enum C04839_axG {
    TITLE(C01883_LC.cW("This is the title"), 960, 410, 600, 75, 4.0f),
    SUBTITLE(C01883_LC.cW("This is the subtitle"), 960, 630, 372, 40, 2.0f),
    TITLE_TRAP(C01883_LC.cW("TRAP TRIGGERED"), 960, 410, 640, 75, 4.0f),
    SUBTITLE_TRAP(C01883_LC.cW("Your trap has been set off"), 960, 630, 580, 40, 2.0f);

    private final String previewText;
    private final int x;
    private final int y;
    private final int width;
    private final int height;
    private final float scale;

    private C04839_axG(String string2, int n2, int n3, int n4, int n5, float f2) {
        this.previewText = string2;
        this.x = n2;
        this.y = n3;
        this.width = n4;
        this.height = n5;
        this.scale = f2;
    }

    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }

    public float getScale() {
        return this.scale;
    }

    public String getPreviewText() {
        return C01883_LC.translate(this.previewText, new Object[0]);
    }
}

