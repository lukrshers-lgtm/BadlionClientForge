/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.cef.browser.CefBrowser
 *  org.cef.browser.CefPaintEvent
 *  org.cef.callback.CefDragData
 *  org.cef.handler.CefRenderHandler
 *  org.cef.handler.CefScreenInfo
 *  org.lwjgl.BufferUtils
 */
package org.cef.browser;

import java.awt.Point;
import java.awt.Rectangle;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.ByteBuffer;
import java.util.function.Consumer;
import net.badlion.a.C01737_IP;
import net.badlion.a.C01738_IQ;
import net.badlion.a.C01855_Kb;
import net.badlion.a.C05125_db;
import net.badlion.a.C05263_gG;
import net.badlion.clientcommon.util.C06892_G;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.cef.browser.BLBrowser;
import org.cef.browser.CefBrowser;
import org.cef.browser.CefPaintEvent;
import org.cef.callback.CefDragData;
import org.cef.handler.CefRenderHandler;
import org.cef.handler.CefScreenInfo;
import org.lwjgl.BufferUtils;

public class BLBrowserRenderer
implements CefRenderHandler {
    private static final Logger LOGGER = LogManager.getLogger(BLBrowserRenderer.class);
    private final Rectangle viewRect;
    private final C01737_IP baseTexture;
    private C01737_IP popupTexture;
    private int bufferWidth;
    private int bufferHeight;
    private ByteBuffer buffer;
    private String lastPaintDomain;
    private int popupX;
    private int popupY;
    private C05263_gG.N06624_a cursorType = C05263_gG.N06624_a.NORMAL;

    public BLBrowserRenderer(int n, int n2) {
        n = Math.round((float)n / C01855_Kb.DISPLAY_MULTIPLIER);
        n2 = Math.round((float)n2 / C01855_Kb.DISPLAY_MULTIPLIER);
        this.viewRect = new Rectangle(0, 0, n, n2);
        this.baseTexture = new C01737_IP();
    }

    public void setWidthHeight(int n, int n2) {
        n = Math.round((float)n / C01855_Kb.DISPLAY_MULTIPLIER);
        n2 = Math.round((float)n2 / C01855_Kb.DISPLAY_MULTIPLIER);
        this.viewRect.setBounds(0, 0, n, n2);
    }

    public Rectangle getViewRect(CefBrowser cefBrowser) {
        return this.viewRect;
    }

    public boolean getScreenInfo(CefBrowser cefBrowser, CefScreenInfo cefScreenInfo) {
        cefScreenInfo.Set((double)C01855_Kb.DISPLAY_MULTIPLIER, 8, 24, false, this.viewRect, this.viewRect);
        return true;
    }

    public Point getScreenPoint(CefBrowser cefBrowser, Point point) {
        return null;
    }

    public void onPopupShow(CefBrowser cefBrowser, boolean bl) {
        if (!bl && this.popupTexture != null) {
            LOGGER.info("Freeing popup texture");
            this.popupTexture.free();
            this.popupTexture = null;
        }
    }

    public void onPopupSize(CefBrowser cefBrowser, Rectangle rectangle) {
        this.popupX = rectangle.x;
        this.popupY = rectangle.y;
    }

    /*
     * WARNING - void declaration
     */
    public void onPaint(CefBrowser cefBrowser, boolean bl, Rectangle[] rectangleArray, ByteBuffer byteBuffer, int n, int n2) {
        if (!(cefBrowser instanceof BLBrowser)) {
            return;
        }
        try {
            void var7_9;
            String object = new URI(cefBrowser.getURL()).getHost();
            if (object == null) {
                String uRISyntaxException = "";
            }
            if (!var7_9.equals(this.lastPaintDomain)) {
                LOGGER.info("Paint domain changed old {} new {}", (Object)this.lastPaintDomain, (Object)var7_9);
                BLBrowser bLBrowser = (BLBrowser)cefBrowser;
                if (bLBrowser.getAwaitingPaintDomainChange()) {
                    bLBrowser.setAwaitingPaintDomainChange(false);
                }
                this.lastPaintDomain = var7_9;
            }
        }
        catch (URISyntaxException uRISyntaxException) {
            return;
        }
        if (C05125_db.minecraft.isMainThread()) {
            if (bl && this.popupTexture == null) {
                LOGGER.info("Creating popup texture");
                this.popupTexture = new C01737_IP();
            }
            C06892_G.a(rectangleArray, byteBuffer, n, n2, bl ? this.popupTexture : this.baseTexture);
        } else {
            if (this.bufferWidth != n || this.bufferHeight != n2) {
                this.bufferWidth = n;
                this.bufferHeight = n2;
                this.buffer = BufferUtils.createByteBuffer((int)(n * n2 * 4));
            }
            for (Rectangle rectangle : rectangleArray) {
                int n3;
                int n4;
                if (rectangle.width == n) {
                    n4 = (rectangle.y * n + rectangle.x) * 4;
                    n3 = rectangle.width * rectangle.height * 4;
                    byteBuffer.limit(n4 + n3);
                    byteBuffer.position(n4);
                    this.buffer.position(n4);
                    this.buffer.put(byteBuffer);
                    continue;
                }
                n4 = rectangle.width * 4;
                int n5 = rectangle.height;
                for (n3 = 0; n3 < n5; ++n3) {
                    int n6 = ((n3 + rectangle.y) * n + rectangle.x) * 4;
                    byteBuffer.limit(n6 + n4);
                    byteBuffer.position(n6);
                    this.buffer.position(n6);
                    this.buffer.put(byteBuffer);
                }
            }
            this.buffer.clear();
            byteBuffer.clear();
            ByteBuffer byteBuffer2 = this.buffer.slice();
            C05125_db.minecraft.q(() -> {
                if (bl && this.popupTexture == null) {
                    LOGGER.info("Creating popup texture");
                    this.popupTexture = new C01737_IP();
                }
                C06892_G.a(rectangleArray, byteBuffer2, n, n2, bl ? this.popupTexture : this.baseTexture);
            });
        }
    }

    public void addOnPaintListener(Consumer<CefPaintEvent> consumer) {
    }

    public void setOnPaintListener(Consumer<CefPaintEvent> consumer) {
    }

    public void removeOnPaintListener(Consumer<CefPaintEvent> consumer) {
    }

    public boolean onCursorChange(CefBrowser cefBrowser, int n) {
        C05263_gG.N06624_a n06624_a = C01738_IQ.bw(n);
        LOGGER.info("Change cursor {} {}", (Object)n06624_a.name(), (Object)n);
        this.cursorType = n06624_a;
        return true;
    }

    public C05263_gG.N06624_a getCursorType() {
        return this.cursorType;
    }

    public boolean startDragging(CefBrowser cefBrowser, CefDragData cefDragData, int n, int n2, int n3) {
        return false;
    }

    public void updateDragCursor(CefBrowser cefBrowser, int n) {
    }

    public C01737_IP getBaseTexture() {
        return this.baseTexture;
    }

    public C01737_IP getPopupTexture() {
        return this.popupTexture;
    }

    public int getPopupX() {
        return this.popupX;
    }

    public int getPopupY() {
        return this.popupY;
    }

    public void free() {
        this.baseTexture.free();
        if (this.popupTexture != null) {
            this.popupTexture.free();
        }
    }
}

