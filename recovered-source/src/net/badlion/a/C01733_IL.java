/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.SystemUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.cef.browser.CefBrowser
 */
package net.badlion.a;

import java.awt.Component;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import java.lang.reflect.Field;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.function.Consumer;
import net.badlion.a.C01734_IM;
import net.badlion.a.C01735_IN;
import net.badlion.a.C01737_IP;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01855_Kb;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01857_Kd;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C05099_dB;
import net.badlion.a.C05125_db;
import net.badlion.a.C05263_gG;
import net.badlion.a.C06227_yQ;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.cef.C06336_a;
import net.badlion.clientcommon.cef.C06337_b;
import org.apache.commons.lang3.SystemUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.cef.browser.BLBrowser;
import org.cef.browser.BLBrowserRenderer;
import org.cef.browser.CefBrowser;

public class C01733_IL<T extends C01733_IL<T>>
extends C06310_zu<T> {
    private static final Logger LOGGER = LogManager.getLogger(C01733_IL.class);
    private static final Field alw;
    private final BLBrowser alx;
    private final Component aly = new C01734_IM(this);
    private int alz = -1;
    private int alA = -1;
    private boolean deleted = false;
    private int alB = -1;
    private char alC;
    private final boolean[] alD = new boolean[3];

    public C01733_IL(String string) {
        if (!C06337_b.enabled()) {
            throw new RuntimeException("A developer forgot to check for Web capabilities");
        }
        this.c(C01856_Kc.RENDER);
        this.c(C01856_Kc.MOUSE_MOVE);
        this.c(C01856_Kc.MOUSE_ACTION);
        this.c(C01856_Kc.MOUSE_SCROLL);
        this.c(C01856_Kc.KEY_PRESS);
        this.c(C01856_Kc.KEY_RELEASE);
        this.c(C01856_Kc.CURSOR_TYPE);
        this.alx = C06337_b.gB().z(string);
        String string2 = this.alx.getCurrentURL();
        if (string2 == null || !string2.equals(string)) {
            LOGGER.info("URL changed {}", (Object)string);
            this.alx.loadURL(string);
            if (string2 == null) {
                this.alx.setAwaitingPaintDomainChange(true);
                return;
            }
            try {
                String string3 = new URI(string2).getHost();
                String string4 = new URI(string).getHost();
                if (string3 != null && !string3.equals(string4)) {
                    this.alx.setAwaitingPaintDomainChange(true);
                } else {
                    LOGGER.info("Loading same domain don't wait for paint domain change");
                }
            }
            catch (URISyntaxException uRISyntaxException) {
                throw new RuntimeException(uRISyntaxException);
            }
        }
    }

    @Override
    public void init() {
        super.init();
        C06227_yQ.bc(true);
        C05125_db.minecraft.dw(true);
    }

    @Override
    public boolean a(int n, int n2, int n3, C01857_Kd.N02652_a n02652_a) {
        if (this.alx == null) {
            return false;
        }
        if (!this.ak(n = (int)((float)n - this.x), n2 = (int)((float)n2 - this.y))) {
            return false;
        }
        n = Math.round((float)n / C01855_Kb.DISPLAY_MULTIPLIER);
        n2 = Math.round((float)n2 / C01855_Kb.DISPLAY_MULTIPLIER);
        if (n02652_a == C01857_Kd.N02652_a.PRESS) {
            if (n3 >= 0 && n3 <= 2) {
                this.alD[n3] = true;
            }
            this.alx.fireMouseEvent(new MouseEvent(this.aly, 501, System.currentTimeMillis(), this.GF(), n, n2, 1, false, this.bv(n3)));
            return true;
        }
        if (n02652_a == C01857_Kd.N02652_a.RELEASE) {
            if (n3 >= 0 && n3 <= 2) {
                this.alD[n3] = false;
            }
            this.alx.fireMouseEvent(new MouseEvent(this.aly, 502, System.currentTimeMillis(), this.GF(), n, n2, 1, false, this.bv(n3)));
            return true;
        }
        return false;
    }

    @Override
    public C05263_gG.N06624_a B(int n, int n2) {
        return this.alx.getCustomBrowserRenderer().getCursorType();
    }

    @Override
    public boolean aj(int n) {
        int n2;
        int n3;
        if (this.alx == null) {
            return false;
        }
        int n4 = this.Bm();
        int n5 = n4 - (int)this.x;
        if (!this.ak(n5, n3 = (n2 = this.Bn()) - (int)this.y)) {
            return false;
        }
        n5 = Math.round((float)n5 / C01855_Kb.DISPLAY_MULTIPLIER);
        n3 = Math.round((float)n3 / C01855_Kb.DISPLAY_MULTIPLIER);
        this.alx.fireMouseWheelEvent(new MouseWheelEvent(this.aly, 507, System.currentTimeMillis(), 0, n5, n3, 0, false, 0, 1, n));
        return true;
    }

    private boolean ak(int n, int n2) {
        return n >= 0 && n2 >= 0 && (float)n < this.width && (float)n2 < this.height;
    }

    @Override
    public void G(int n, int n2) {
        if (this.alx == null) {
            return;
        }
        if (!this.ak(n = (int)((float)n - this.x), n2 = (int)((float)n2 - this.y))) {
            return;
        }
        n = Math.round((float)n / C01855_Kb.DISPLAY_MULTIPLIER);
        n2 = Math.round((float)n2 / C01855_Kb.DISPLAY_MULTIPLIER);
        this.alx.fireMouseEvent(new MouseEvent(this.aly, 503, System.currentTimeMillis(), this.GF(), n, n2, 0, false, 0));
    }

    @Override
    public boolean a(char c2, int n, boolean bl) {
        if (this.alx == null) {
            return false;
        }
        if (n < 0) {
            return false;
        }
        if (C05125_db.getInstance().fr().is1_16AndUp()) {
            if (!bl) {
                if (this.alB != -1) {
                    this.b('\u0000', n, true);
                }
                this.alB = n;
            } else {
                this.b(c2, this.alB, true);
                this.alC = c2;
                this.alB = -1;
            }
        } else {
            this.b(c2, n, true);
        }
        return true;
    }

    @Override
    public boolean e(char c2, int n) {
        if (this.alx == null) {
            return false;
        }
        return this.b(c2, n, false);
    }

    public boolean b(char c2, int n, boolean bl) {
        if (n < 0) {
            return false;
        }
        C02565_Xw.N03455_a n03455_a = C05125_db.jG.dL(n);
        if (n03455_a == C02565_Xw.N03455_a.KEY_UNKNOWN) {
            return false;
        }
        C01735_IN.N02509_a n02509_a = new C01735_IN.N02509_a(n03455_a, c2, n);
        if (c2 != '\u0000') {
            C01735_IN.a(n02509_a);
        }
        n03455_a = n02509_a.alF;
        n = n02509_a.alH;
        c2 = n02509_a.alG;
        int n2 = C01735_IN.i(n03455_a);
        int n3 = this.GE();
        if (bl) {
            KeyEvent keyEvent = new KeyEvent(this.aly, 401, System.currentTimeMillis(), n3, n2, c2);
            C01733_IL.a(keyEvent, n);
            this.alx.fireKeyboardEvent(keyEvent);
            if (c2 != '\u0000') {
                keyEvent = new KeyEvent(this.aly, 400, System.currentTimeMillis(), n3, 0, c2);
                C01733_IL.a(keyEvent, n);
                this.alx.fireKeyboardEvent(keyEvent);
            }
        } else {
            if (c2 == '\u0000') {
                c2 = this.alC;
            }
            KeyEvent keyEvent = new KeyEvent(this.aly, 402, System.currentTimeMillis(), n3, n2, c2);
            C01733_IL.a(keyEvent, n);
            this.alx.fireKeyboardEvent(keyEvent);
        }
        return true;
    }

    public int GE() {
        int n = 0;
        if (C05125_db.jG.k(C02565_Xw.N03455_a.KEY_LSHIFT) || C05125_db.jG.k(C02565_Xw.N03455_a.KEY_RSHIFT)) {
            n = 64;
        }
        if (C05125_db.jG.k(C02565_Xw.N03455_a.KEY_LCONTROL) || C05125_db.jG.k(C02565_Xw.N03455_a.KEY_RCONTROL)) {
            n |= 0x80;
        }
        if (C05125_db.jG.k(C02565_Xw.N03455_a.KEY_LALT) || C05125_db.jG.k(C02565_Xw.N03455_a.KEY_RALT)) {
            n |= 0x200;
        }
        return n;
    }

    private int bv(int n) {
        if (n == 0) {
            return 1;
        }
        if (n == 1) {
            return 3;
        }
        if (n == 2) {
            return 2;
        }
        return 0;
    }

    private int GF() {
        int n = 0;
        if (this.alD[0]) {
            n = 1024;
        }
        if (this.alD[1]) {
            n |= 0x1000;
        }
        if (this.alD[2]) {
            n |= 0x800;
        }
        return n;
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        if (this.deleted || this.width == 0.0f || this.height == 0.0f) {
            return;
        }
        if (this.alz == -1 || this.alA == -1 || this.alz != (int)this.width || this.alA != (int)this.height) {
            this.alz = (int)this.width;
            this.alA = (int)this.height;
            this.alx.setWidthHeight(this.alz, this.alA);
        }
        BLBrowserRenderer bLBrowserRenderer = this.alx.getCustomBrowserRenderer();
        C01737_IP c01737_IP = bLBrowserRenderer.getBaseTexture();
        C01737_IP c01737_IP2 = bLBrowserRenderer.getPopupTexture();
        if (c01737_IP.Da() == -1) {
            return;
        }
        if (this.alB != -1) {
            this.b('\u0000', this.alB, true);
            this.alB = -1;
            this.alC = '\u0000';
        }
        if (this.alx.getAwaitingPaintDomainChange()) {
            return;
        }
        float f2 = Math.round(this.x);
        float f3 = Math.round(this.y);
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C05125_db.iW.cw(c01737_IP.Da());
        C05125_db.iY.drawScaledCustomSizeModalRect(f2, f3, 0.0f, 0.0f, 1.0, 1.0, this.width, this.height, 1.0f, 1.0f);
        if (c01737_IP2 != null && c01737_IP2.Da() != -1) {
            C05125_db.iW.cw(c01737_IP2.Da());
            float f4 = f2 + (float)bLBrowserRenderer.getPopupX();
            float f5 = f3 + (float)bLBrowserRenderer.getPopupY();
            int n = c01737_IP2.getWidth();
            int n2 = c01737_IP2.getHeight();
            C05125_db.iY.drawScaledCustomSizeModalRect(f4, f5, 0.0f, 0.0f, 1.0, 1.0, n, n2, 1.0f, 1.0f);
        }
        C05125_db.iW.cw(0);
    }

    @Override
    public void nQ() {
        if (this.alx != null) {
            this.deleted = true;
            C06337_b.gB().a(this.alx);
            C05125_db.minecraft.dw(false);
            C06227_yQ.bc(false);
        }
    }

    public C01733_IL<T> g(Runnable runnable) {
        this.alx.addBrowserCloseListener(runnable);
        return this;
    }

    @Override
    public C01733_IL<T> a(Consumer<String> consumer) {
        this.alx.addAddressChangeListener(consumer);
        return this;
    }

    public void a(C05099_dB c05099_dB) {
        C06336_a.gz().a((CefBrowser)this.alx, c05099_dB);
    }

    public static void a(KeyEvent keyEvent, int n) {
        try {
            if (!SystemUtils.IS_OS_WINDOWS) {
                return;
            }
            alw.setInt(keyEvent, C05125_db.jG.dN(n));
        }
        catch (Throwable throwable) {
            LOGGER.error("Failed to set scan code", throwable);
        }
    }

    static {
        try {
            alw = KeyEvent.class.getDeclaredField("scancode");
            alw.setAccessible(true);
        }
        catch (NoSuchFieldException noSuchFieldException) {
            throw new RuntimeException(noSuchFieldException);
        }
    }
}

