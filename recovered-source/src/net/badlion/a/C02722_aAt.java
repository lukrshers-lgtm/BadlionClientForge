/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferInt;
import org.jetbrains.annotations.NotNull;

public class C02722_aAt {
    private int[] cqt;
    private int width;
    private int height;

    @NotNull
    public BufferedImage o(BufferedImage bufferedImage) {
        boolean bl;
        this.width = 64;
        this.height = 64;
        BufferedImage bufferedImage2 = new BufferedImage(this.width, this.height, 2);
        Graphics graphics = bufferedImage2.getGraphics();
        graphics.drawImage(bufferedImage, 0, 0, null);
        boolean bl2 = bl = bufferedImage.getHeight() == 32;
        if (bl) {
            graphics.setColor(new Color(0, 0, 0, 0));
            graphics.fillRect(0, 32, 64, 32);
            graphics.drawImage(bufferedImage2, 24, 48, 20, 52, 4, 16, 8, 20, null);
            graphics.drawImage(bufferedImage2, 28, 48, 24, 52, 8, 16, 12, 20, null);
            graphics.drawImage(bufferedImage2, 20, 52, 16, 64, 8, 20, 12, 32, null);
            graphics.drawImage(bufferedImage2, 24, 52, 20, 64, 4, 20, 8, 32, null);
            graphics.drawImage(bufferedImage2, 28, 52, 24, 64, 0, 20, 4, 32, null);
            graphics.drawImage(bufferedImage2, 32, 52, 28, 64, 12, 20, 16, 32, null);
            graphics.drawImage(bufferedImage2, 40, 48, 36, 52, 44, 16, 48, 20, null);
            graphics.drawImage(bufferedImage2, 44, 48, 40, 52, 48, 16, 52, 20, null);
            graphics.drawImage(bufferedImage2, 36, 52, 32, 64, 48, 20, 52, 32, null);
            graphics.drawImage(bufferedImage2, 40, 52, 36, 64, 44, 20, 48, 32, null);
            graphics.drawImage(bufferedImage2, 44, 52, 40, 64, 40, 20, 44, 32, null);
            graphics.drawImage(bufferedImage2, 48, 52, 44, 64, 52, 20, 56, 32, null);
        }
        graphics.dispose();
        this.cqt = ((DataBufferInt)bufferedImage2.getRaster().getDataBuffer()).getData();
        this.Q(0, 0, 32, 16);
        if (bl) {
            this.P(32, 0, 64, 32);
        }
        this.Q(0, 16, 64, 32);
        this.Q(16, 48, 48, 64);
        return bufferedImage2;
    }

    private void P(int n, int n2, int n3, int n4) {
        int n5;
        int n6;
        for (n6 = n; n6 < n3; ++n6) {
            for (n5 = n2; n5 < n4; ++n5) {
                int n7 = this.cqt[n6 + n5 * this.width];
                if ((n7 >> 24 & 0xFF) >= 128) continue;
                return;
            }
        }
        for (n6 = n; n6 < n3; ++n6) {
            for (n5 = n2; n5 < n4; ++n5) {
                int n8;
                int[] nArray = this.cqt;
                int n9 = n8 = n6 + n5 * this.width;
                nArray[n9] = nArray[n9] & 0xFFFFFF;
            }
        }
    }

    private void Q(int n, int n2, int n3, int n4) {
        for (int i = n; i < n3; ++i) {
            for (int j = n2; j < n4; ++j) {
                int n5;
                int[] nArray = this.cqt;
                int n6 = n5 = i + j * this.width;
                nArray[n6] = nArray[n6] | 0xFF000000;
            }
        }
    }
}

