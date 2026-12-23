/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.cef.CefBrowserSettings
 *  org.cef.CefClient
 *  org.cef.browser.CefBrowser
 *  org.cef.browser.CefBrowser_N
 *  org.cef.browser.CefRequestContext
 *  org.cef.handler.CefClientHandler
 *  org.cef.handler.CefRenderHandler
 *  org.cef.handler.CefScreenInfo
 */
package org.cef.browser;

import java.awt.Component;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.cef.CefBrowserSettings;
import org.cef.CefClient;
import org.cef.browser.BLBrowserRenderer;
import org.cef.browser.CefBrowser;
import org.cef.browser.CefBrowser_N;
import org.cef.browser.CefRequestContext;
import org.cef.handler.CefClientHandler;
import org.cef.handler.CefRenderHandler;
import org.cef.handler.CefScreenInfo;

public class BLBrowser
extends CefBrowser_N {
    private static final Logger LOGGER = LogManager.getLogger(BLBrowser.class);
    private final BLBrowserRenderer customBrowserRenderer;
    private String currentURL;
    private boolean deleted = false;
    private boolean awaitingPaintDomainChange;
    private boolean settingFocus = false;
    private final List<Runnable> closeListeners = new ArrayList<Runnable>();
    private final List<Consumer<String>> addressChangeListeners = new ArrayList<Consumer<String>>();
    private boolean willClose = false;

    public static CefBrowserSettings getDefaultBrowserSettings() {
        CefBrowserSettings cefBrowserSettings = new CefBrowserSettings();
        cefBrowserSettings.windowless_frame_rate = 120;
        return cefBrowserSettings;
    }

    public BLBrowser(CefClient cefClient, String string, int n, int n2) {
        super(cefClient, string, null, null, null, BLBrowser.getDefaultBrowserSettings());
        this.currentURL = string;
        this.customBrowserRenderer = new BLBrowserRenderer(n, n2);
        this.createImmediately();
        this.setCloseAllowed();
    }

    public void setWidthHeight(int n, int n2) {
        this.customBrowserRenderer.setWidthHeight(n, n2);
        Rectangle rectangle = this.customBrowserRenderer.getViewRect((CefBrowser)this);
        this.wasResized(rectangle.width, rectangle.height);
    }

    public void loadURL(String string) {
        this.currentURL = string;
        super.loadURL(string);
    }

    public CefRenderHandler getRenderHandler() {
        return this.customBrowserRenderer;
    }

    public BLBrowserRenderer getCustomBrowserRenderer() {
        return this.customBrowserRenderer;
    }

    protected CefBrowser_N createDevToolsBrowser(CefClient cefClient, String string, CefRequestContext cefRequestContext, CefBrowser_N cefBrowser_N, Point point) {
        return null;
    }

    public void createImmediately() {
        this.createBrowser((CefClientHandler)this.getClient(), 0L, this.currentURL, true, true, null, null);
    }

    public Component getUIComponent() {
        return null;
    }

    public CompletableFuture<BufferedImage> createScreenshot(boolean bl) {
        return null;
    }

    public void fireMouseEvent(MouseEvent mouseEvent) {
        this.sendMouseEvent(mouseEvent);
    }

    public void fireKeyboardEvent(KeyEvent keyEvent) {
        this.sendKeyEvent(keyEvent);
    }

    public void fireMouseWheelEvent(MouseWheelEvent mouseWheelEvent) {
        this.sendMouseWheelEvent(mouseWheelEvent);
    }

    public boolean getScreenInfo(CefBrowser cefBrowser, CefScreenInfo cefScreenInfo) {
        return this.customBrowserRenderer.getScreenInfo(cefBrowser, cefScreenInfo);
    }

    public boolean getAwaitingPaintDomainChange() {
        return this.awaitingPaintDomainChange;
    }

    public void setAwaitingPaintDomainChange(boolean bl) {
        LOGGER.info("Setting awaitingPaintDomainChange {}", (Object)bl);
        this.awaitingPaintDomainChange = bl;
    }

    public String getCurrentURL() {
        return this.currentURL;
    }

    public void setFocus(boolean bl) {
        if (this.settingFocus) {
            LOGGER.info("Set focus caught recursion");
            return;
        }
        try {
            this.settingFocus = true;
            super.setFocus(bl);
        }
        finally {
            this.settingFocus = false;
        }
    }

    public boolean isClosed() {
        return super.isClosed();
    }

    public synchronized boolean doClose() {
        this.willClose = true;
        for (Runnable runnable : this.closeListeners) {
            runnable.run();
        }
        return super.doClose();
    }

    public boolean willClose() {
        return this.willClose;
    }

    public void addBrowserCloseListener(Runnable runnable) {
        this.closeListeners.add(runnable);
    }

    public void addAddressChangeListener(Consumer<String> consumer) {
        this.addressChangeListeners.add(consumer);
    }

    public void addressChanged(String string) {
        for (Consumer<String> consumer : this.addressChangeListeners) {
            consumer.accept(string);
        }
    }

    public void close(boolean bl) {
        if (!this.deleted) {
            LOGGER.info("Cleaning up browser resources");
            this.deleted = true;
            this.customBrowserRenderer.free();
        }
        super.close(bl);
    }
}

