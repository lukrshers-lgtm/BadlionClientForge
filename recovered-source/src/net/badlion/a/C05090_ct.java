/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C05612_ml;
import net.minecraft.client.gui.GuiScreen;

public class C05090_ct
extends GuiScreen {
    private long guiOpenedAt;
    private String message = C01883_LC.b("Loading Replay", new Object[0]);

    public C05090_ct() {
        this.guiOpenedAt = System.currentTimeMillis();
    }

    @Override
    public void drawScreen(int n, int n2, float f2) {
        if (this.message != null) {
            StringBuilder stringBuilder = new StringBuilder();
            int n3 = (int)((System.currentTimeMillis() - this.guiOpenedAt) / 333L % 4L);
            for (int i = 0; i < n3; ++i) {
                stringBuilder.append(".");
            }
            this.mc.getLoadingScreenManager().a(this, this.message + stringBuilder.toString(), C05612_ml.REPLAY_LOADING);
        }
        super.drawScreen(n, n2, f2);
    }
}

