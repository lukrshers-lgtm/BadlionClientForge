/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.clientcommon.util;

import java.awt.Rectangle;
import java.nio.ByteBuffer;
import net.badlion.a.C01737_IP;
import net.badlion.a.C05125_db;
import org.lwjgl.opengl.GL11;

public class C06892_G {
    public static void a(Rectangle[] rectangleArray, ByteBuffer byteBuffer, int n, int n2, C01737_IP c01737_IP) {
        int n3 = c01737_IP.Da();
        if (n3 == -1) {
            return;
        }
        int n4 = c01737_IP.getWidth();
        int n5 = c01737_IP.getHeight();
        C05125_db.iW.cw(n3);
        if (n4 != n || n5 != n2) {
            GL11.glPixelStorei((int)3315, (int)0);
            GL11.glPixelStorei((int)3316, (int)0);
            GL11.glPixelStorei((int)3314, (int)0);
            n4 = n;
            n5 = n2;
            c01737_IP.setWidth(n);
            c01737_IP.setHeight(n2);
            GL11.glTexImage2D((int)3553, (int)0, (int)32856, (int)n4, (int)n5, (int)0, (int)32993, (int)33639, (ByteBuffer)byteBuffer);
        } else {
            GL11.glPixelStorei((int)3314, (int)n);
            for (Rectangle rectangle : rectangleArray) {
                GL11.glPixelStorei((int)3315, (int)rectangle.y);
                GL11.glPixelStorei((int)3316, (int)rectangle.x);
                GL11.glTexSubImage2D((int)3553, (int)0, (int)rectangle.x, (int)rectangle.y, (int)rectangle.width, (int)rectangle.height, (int)32993, (int)33639, (ByteBuffer)byteBuffer);
            }
            GL11.glPixelStorei((int)3315, (int)0);
            GL11.glPixelStorei((int)3316, (int)0);
            GL11.glPixelStorei((int)3314, (int)0);
        }
        C05125_db.iW.cw(0);
    }
}

