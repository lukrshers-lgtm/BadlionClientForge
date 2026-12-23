/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.input.Mouse
 *  org.lwjgl.opengl.Display
 */
package net.minecraft.util;

import net.badlion.a.C04083_ait;
import net.badlion.a.C05125_db;
import net.badlion.a.C05248_fs;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.Display;

public class MouseHelper {
    public int deltaX;
    public int deltaY;

    public void grabMouseCursor() {
        Mouse.setGrabbed((boolean)true);
        this.deltaX = 0;
        this.deltaY = 0;
    }

    public void ungrabMouseCursor() {
        if (C04083_ait.bhe.aEX()) {
            Mouse.setCursorPosition((int)(Display.getWidth() / 2), (int)(Display.getHeight() / 2));
        }
        Mouse.setGrabbed((boolean)false);
    }

    public void mouseXYChange() {
        int n = Mouse.getDX();
        int n2 = Mouse.getDY();
        C05248_fs c05248_fs = new C05248_fs(n, n2);
        C05125_db.getInstance().getWrapper().getActiveModProfile().passEvent(c05248_fs);
        if (c05248_fs.isCancelled()) {
            n2 = 0;
            n = 0;
        }
        this.deltaX = n;
        this.deltaY = n2;
    }
}

