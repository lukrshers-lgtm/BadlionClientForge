/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.awt.image.BufferedImage;
import net.badlion.clientcommon.hooks.C06407_o;

public class C06934_aT {
    private BufferedImage cqk;
    private int[] cqt;

    public C06934_aT(BufferedImage bufferedImage) {
        this.cqk = bufferedImage;
    }

    public BufferedImage bBL() {
        return C06407_o.copyImage(this.cqk);
    }

    public BufferedImage getImage() {
        return this.cqk;
    }

    public void t(BufferedImage bufferedImage) {
        this.cqk = bufferedImage;
        this.cqt = null;
    }

    public int getWidth() {
        return this.cqk.getWidth();
    }

    public int getHeight() {
        return this.cqk.getHeight();
    }

    public int[] bBM() {
        int[] nArray = this.cqt;
        if (nArray == null) {
            this.cqt = C06407_o.getPixelData(this.cqk);
            return this.cqt;
        }
        return nArray;
    }
}

