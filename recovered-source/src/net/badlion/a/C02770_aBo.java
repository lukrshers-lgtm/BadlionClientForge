/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import net.badlion.a.C02771_aBp;

public class C02770_aBo
implements C02771_aBp {
    private final BufferedImage cqk;

    public C02770_aBo(BufferedImage bufferedImage) {
        this.cqk = bufferedImage;
    }

    @Override
    public int getWidth() {
        return this.cqk.getWidth();
    }

    @Override
    public int getHeight() {
        return this.cqk.getHeight();
    }

    @Override
    public int bN(int n, int n2) {
        return this.cqk.getRGB(n, n2);
    }

    @Override
    public void cleanUp() {
    }
}

