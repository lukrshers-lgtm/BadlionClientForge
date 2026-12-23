/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.input.Cursor
 *  org.lwjgl.input.Mouse
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import java.nio.IntBuffer;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import javax.imageio.ImageIO;
import net.badlion.a.C05263_gG;
import org.apache.logging.log4j.LogManager;
import org.lwjgl.BufferUtils;
import org.lwjgl.input.Cursor;
import org.lwjgl.input.Mouse;

public class C01562_F
implements C05263_gG {
    private Map<C05263_gG.N06624_a, Cursor> dg = new HashMap<C05263_gG.N06624_a, Cursor>();
    private C05263_gG.N06624_a dh = C05263_gG.N06624_a.NORMAL;
    private boolean di = false;

    public C01562_F() {
        int n = Cursor.getMinCursorSize();
        int n2 = Cursor.getMaxCursorSize();
        LogManager.getLogger().info("Min Cursor Size: " + n + " max: " + n2);
        if (n2 < 24) {
            this.di = true;
            return;
        }
        this.a(C05263_gG.N06624_a.MOVE);
        this.a(C05263_gG.N06624_a.NWSE_RESIZE);
        this.a(C05263_gG.N06624_a.NESW_RESIZE);
        this.a(C05263_gG.N06624_a.EDIT_TEXT);
        this.a(C05263_gG.N06624_a.HAND);
    }

    @Override
    public void a(C05263_gG.N06624_a n06624_a) {
        try {
            BufferedImage bufferedImage = ImageIO.read(this.getClass().getResourceAsStream("/assets/minecraft/blc/textures/mouse/" + n06624_a.name().toLowerCase(Locale.US) + ".png"));
            Cursor cursor = this.b(bufferedImage);
            this.dg.put(n06624_a, cursor);
        }
        catch (Exception exception) {
            LogManager.getLogger().catching((Throwable)exception);
        }
    }

    private Cursor b(BufferedImage bufferedImage) {
        int n = bufferedImage.getWidth();
        int n2 = bufferedImage.getHeight();
        int n3 = Math.min(Math.max(n, Cursor.getMinCursorSize()), Cursor.getMaxCursorSize());
        int[] nArray = new int[n3 * n3];
        int n4 = 0;
        for (int i = 0; i < n3; ++i) {
            for (int j = 0; j < n3; ++j) {
                int n5 = 0;
                try {
                    n5 = bufferedImage.getRGB(i, j);
                }
                catch (Exception exception) {
                    // empty catch block
                }
                nArray[n4++] = n5;
            }
        }
        IntBuffer intBuffer = BufferUtils.createIntBuffer((int)(n3 * n3));
        intBuffer.put(nArray);
        intBuffer.rewind();
        LogManager.getLogger().info("Loading cursor: w: " + n + " h: " + n2);
        return new Cursor(n3, n3, n / 2, n2 / 2, 1, intBuffer, null);
    }

    @Override
    public boolean b(C05263_gG.N06624_a n06624_a) {
        if (this.di) {
            return false;
        }
        if (this.dh.equals((Object)n06624_a)) {
            return true;
        }
        if (n06624_a.equals((Object)C05263_gG.N06624_a.NORMAL)) {
            this.cL();
            return true;
        }
        try {
            Cursor cursor = this.dg.get((Object)n06624_a);
            if (cursor != null) {
                Mouse.setNativeCursor((Cursor)cursor);
                this.dh = n06624_a;
                return true;
            }
        }
        catch (Exception exception) {
            LogManager.getLogger().catching((Throwable)exception);
        }
        return false;
    }

    @Override
    public void cL() {
        if (this.di) {
            return;
        }
        if (this.dh != C05263_gG.N06624_a.NORMAL) {
            try {
                Mouse.setNativeCursor(null);
                this.dh = C05263_gG.N06624_a.NORMAL;
            }
            catch (Exception exception) {
                LogManager.getLogger().catching((Throwable)exception);
            }
        }
    }
}

