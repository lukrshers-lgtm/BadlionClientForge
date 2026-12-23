/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.SystemUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import java.nio.ByteBuffer;
import net.badlion.a.C05125_db;
import org.apache.commons.lang3.SystemUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;

public class C01946_MM {
    private static final Logger LOGGER = LogManager.getLogger(C01946_MM.class);
    private final int width;
    private final int height;
    private int aaS = -1;
    private final byte[] data;
    private final ByteBuffer ayP;
    private final boolean ayQ = SystemUtils.IS_OS_MAC_OSX || C05125_db.iW.aeD() && !C05125_db.iW.aeE() || C05125_db.getInstance().fr().is1_17AndUp();

    public C01946_MM(int n, int n2) {
        this.data = new byte[n * n2 * (this.ayQ ? 4 : 1)];
        this.ayP = ByteBuffer.allocateDirect(this.data.length);
        this.width = n;
        this.height = n2;
        if (this.ayQ) {
            for (int i = 0; i < this.data.length; ++i) {
                if (i % 4 == 3) continue;
                this.data[i] = -1;
            }
        }
    }

    public C01946_MM(C01946_MM c01946_MM, int n, int n2) {
        this(n, n2);
        int n3 = 0;
        byte[] byArray = c01946_MM.data;
        int n4 = byArray.length;
        for (int i = 0; i < n4; ++i) {
            byte by = byArray[i];
            if (this.ayQ && i % 4 != 3) continue;
            this.a(n3 % c01946_MM.width, n3 / c01946_MM.height, by);
            ++n3;
        }
    }

    public void Pv() {
        if (this.aaS == -1) {
            this.aaS = GL11.glGenTextures();
        }
        C05125_db.iW.cw(this.aaS);
        GL11.glTexParameteri((int)3553, (int)10242, (int)33071);
        GL11.glTexParameteri((int)3553, (int)10243, (int)33071);
        GL11.glTexParameteri((int)3553, (int)10241, (int)9729);
        GL11.glTexParameteri((int)3553, (int)10240, (int)9729);
        GL11.glPixelStorei((int)3314, (int)0);
        GL11.glPixelStorei((int)3316, (int)0);
        GL11.glPixelStorei((int)3315, (int)0);
        GL11.glPixelStorei((int)3317, (int)1);
        this.ayP.clear();
        this.ayP.put(this.data);
        this.ayP.flip();
        if (this.ayQ) {
            GL11.glTexImage2D((int)3553, (int)0, (int)6408, (int)this.width, (int)this.height, (int)0, (int)6408, (int)5121, (ByteBuffer)this.ayP);
        } else if (C05125_db.iW.aeE()) {
            GL11.glTexParameteri((int)3553, (int)36418, (int)1);
            GL11.glTexParameteri((int)3553, (int)36419, (int)1);
            GL11.glTexParameteri((int)3553, (int)36420, (int)1);
            GL11.glTexImage2D((int)3553, (int)0, (int)6406, (int)this.width, (int)this.height, (int)0, (int)6406, (int)5121, (ByteBuffer)this.ayP);
        } else {
            GL11.glTexImage2D((int)3553, (int)0, (int)6406, (int)this.width, (int)this.height, (int)0, (int)6406, (int)5121, (ByteBuffer)this.ayP);
        }
        C05125_db.iW.cw(0);
    }

    public void ka() {
        if (this.aaS != -1) {
            C05125_db.iW.cw(this.aaS);
        }
    }

    public void a(int n, int n2, byte by) {
        if (n >= this.width || n2 >= this.height) {
            LOGGER.info("Pixel Out Of Bounds: x: " + n + " y: " + n2 + " val: " + by + " w: " + this.width + " h: " + this.height);
            return;
        }
        this.data[this.ap((int)n, (int)n2)] = by;
    }

    private int ap(int n, int n2) {
        int n3 = n + n2 * this.height;
        return this.ayQ ? n3 * 4 + 3 : n3;
    }

    public int Da() {
        return this.aaS;
    }
}

