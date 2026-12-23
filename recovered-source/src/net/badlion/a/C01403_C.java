/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01803_Jc;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.hooks.C06405_m;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;

public class C01403_C
extends GuiButton {
    private final String identifier;
    private C01803_Jc dd;

    public C01403_C(String string, C01803_Jc c01803_Jc, int n, int n2, int n3, int n4, int n5, String string2) {
        super(n, n2, n3, n4, n5, string2);
        this.identifier = string;
        this.dd = c01803_Jc;
    }

    @Override
    public void drawButton(Minecraft minecraft, int n, int n2) {
        super.drawButton(minecraft, n, n2);
        if (this.visible && this.dd != null && C05125_db.getInstance().fu().R(this.identifier)) {
            C06405_m.a(this.dd, this.xPosition, this.yPosition, this.width, this.height);
        }
    }

    @Override
    public boolean mousePressed(Minecraft minecraft, int n, int n2) {
        boolean bl = super.mousePressed(minecraft, n, n2);
        if (bl && this.dd != null && this.dd.Ii()) {
            C05125_db.getInstance().fu().S(this.identifier);
            this.dd = null;
        }
        return bl;
    }
}

