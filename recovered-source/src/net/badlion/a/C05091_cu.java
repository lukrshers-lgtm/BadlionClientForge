/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.input.Mouse
 */
package net.badlion.a;

import net.badlion.a.C03492_aPU;
import net.badlion.a.C03563_aQm;
import net.badlion.a.C05125_db;
import net.badlion.a.C06227_yQ;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C07056_h;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.multiplayer.GuiConnecting;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.MathHelper;
import org.lwjgl.input.Mouse;

public abstract class C05091_cu {
    protected final Minecraft mc;
    protected int width;
    protected int height;
    protected int top;
    protected int bottom;
    protected int right;
    protected int left;
    protected final int hk;
    private int hl;
    private int hm;
    protected int hn;
    protected int ho;
    protected boolean hp = true;
    protected int hq = -2;
    protected float hr;
    protected float hs;
    protected int ht = -1;
    protected long hu;
    protected boolean hv = true;
    protected boolean hw = true;
    protected boolean hx;
    private boolean hy;
    protected int hz = 11;
    protected int hA;
    private boolean enabled = true;
    private static final C03563_aQm hB = new C03563_aQm("blc/textures/menu/serverlist/server-list-header.svg_large.png");
    private static final C03563_aQm hC = new C03563_aQm("blc/textures/menu/serverlist/vertical-scroller.svg_large.png");
    private static final C03563_aQm hD = new C03563_aQm("blc/textures/menu/serverlist/back-button.svg_large.png");
    private GuiScreen hE;

    public C05091_cu(Minecraft minecraft, int n, int n2, int n3, int n4, int n5, GuiScreen guiScreen) {
        this.mc = minecraft;
        this.width = n;
        this.height = n2;
        this.top = n3;
        this.bottom = n4;
        this.hk = n5;
        this.left = 0;
        this.right = n;
        this.hE = guiScreen;
    }

    public void e(int n, int n2, int n3, int n4) {
        this.width = n;
        this.height = n2;
        this.top = n3;
        this.bottom = n4;
        this.left = 0;
        this.right = n;
    }

    public void n(boolean bl) {
        this.hw = bl;
    }

    protected void c(boolean bl, int n) {
        this.hx = bl;
        this.hA = n;
        if (!bl) {
            this.hA = 0;
        }
    }

    protected abstract int er();

    protected abstract void b(int var1, boolean var2, int var3, int var4);

    protected abstract boolean I(int var1);

    protected int es() {
        return this.er() * (this.hk + this.hA + this.hz);
    }

    protected abstract void et();

    protected void i(int n, int n2, int n3) {
    }

    protected abstract void d(int var1, int var2, int var3, int var4, int var5, int var6);

    protected void b(int n, int n2, Tessellator tessellator) {
    }

    protected void l(int n, int n2) {
    }

    protected void m(int n, int n2) {
    }

    public int n(int n, int n2) {
        int n3 = this.left + this.width / 2 - this.ez() / 2;
        int n4 = this.left + this.width / 2 + this.ez() / 2;
        int n5 = n2 - this.top - this.hA + (int)this.hs - 4;
        int n6 = n5 / (this.hk + this.hz);
        return n < this.eA() && n >= n3 && n <= n4 && n6 >= 0 && n5 >= 0 && n6 < this.er() ? n6 : -1;
    }

    public void o(int n, int n2) {
        this.hl = n;
        this.hm = n2;
    }

    protected void eu() {
        this.hs = MathHelper.clamp_float(this.hs, 0.0f, this.ev());
    }

    public int ev() {
        return Math.max(0, this.es() - (this.bottom - this.top - 4));
    }

    public int ew() {
        return (int)this.hs;
    }

    public boolean J(int n) {
        return n >= this.top && n <= this.bottom && this.hn >= this.left && this.hn <= this.right;
    }

    public void K(int n) {
        this.hs += (float)n;
        this.eu();
        this.hq = -2;
    }

    public void b(GuiButton guiButton) {
        if (guiButton.enabled) {
            if (guiButton.id == this.hl) {
                this.hs -= (float)(this.hk * 2 / 3);
                this.hq = -2;
                this.eu();
            } else if (guiButton.id == this.hm) {
                this.hs += (float)(this.hk * 2 / 3);
                this.hq = -2;
                this.eu();
            }
        }
    }

    public void b(int n, int n2, float f2) {
        if (this.hv) {
            this.hn = n;
            this.ho = n2;
            int n3 = this.eA();
            int n4 = n3 + 6;
            this.eu();
            GlStateManager.disableLighting();
            GlStateManager.disableFog();
            Tessellator tessellator = Tessellator.getInstance();
            WorldRenderer worldRenderer = tessellator.getWorldRenderer();
            int n5 = this.width / 2 - this.ez() / 2 - 10;
            int n6 = this.width / 2 + this.ez() / 2 + 10;
            Gui.drawRect(n5, 0, n6, this.height, -685233615);
            int n7 = this.left + this.width / 2 - this.ez() / 2 + 2;
            int n8 = this.top + 4 - (int)this.hs;
            if (this.hx) {
                this.b(n7, n8, tessellator);
            }
            this.f(n7, n8, n, n2);
            Gui.drawRect(n5, this.top, n6, this.top - 24, -12170409);
            boolean bl = false;
            if (this.ho > 40 && this.ho < 56 && this.hn > n5 + 4 && this.hn < n5 + 16 + 4) {
                bl = true;
                if (Mouse.isButtonDown((int)0)) {
                    if (this.hE != null) {
                        this.mc.displayGuiScreen(this.hE);
                    } else {
                        this.mc.displayGuiScreen(new C03492_aPU(C06227_yQ.Aj()));
                    }
                    this.mc.getSoundHandler().playSound(PositionedSoundRecord.create(new C03563_aQm("gui.button.press").getResourceLocation(), 1.0f));
                }
            }
            C05125_db.minecraft.UN().q(hD);
            if (bl) {
                GlStateManager.color(0.5f, 0.5f, 0.5f, 1.0f);
            } else {
                GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            }
            Gui.drawModalRectWithCustomSizedTexture(n5 + 4, 40, 0.0f, 0.0f, 16, 16, 16.0f, 16.0f);
            int n9 = 36;
            GlStateManager.disableDepth();
            int n10 = 4;
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(770, 771, 0, 1);
            GlStateManager.disableAlpha();
            GlStateManager.shadeModel(7425);
            GlStateManager.disableTexture2D();
            worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
            worldRenderer.pos(n5, n9 + n10, 0.0).tex(0.0, 1.0).color(0, 0, 0, 0).endVertex();
            worldRenderer.pos(n6, n9 + n10, 0.0).tex(1.0, 1.0).color(0, 0, 0, 0).endVertex();
            worldRenderer.pos(n6, n9, 0.0).tex(1.0, 0.0).color(0, 0, 0, 255).endVertex();
            worldRenderer.pos(n5, n9, 0.0).tex(0.0, 0.0).color(0, 0, 0, 255).endVertex();
            tessellator.draw();
            int n11 = this.ev();
            if (n11 > 0) {
                int n12 = (this.bottom - this.top) * (this.bottom - this.top) / this.es();
                int n13 = (int)this.hs * (this.bottom - this.top - (n12 = MathHelper.clamp_int(n12, 32, this.bottom - this.top - 8))) / n11 + this.top;
                if (n13 < this.top) {
                    n13 = this.top;
                }
                GlStateManager.enableTexture2D();
                C05125_db.minecraft.UN().q(hC);
                GlStateManager.color(1.0f, 1.0f, 1.0f);
                Gui.drawModalRectWithCustomSizedTexture(n3 + 2, n13, 0.0f, 0.0f, 3, n12, 3.0f, n12);
                GlStateManager.disableTexture2D();
            }
            this.m(n, n2);
            GlStateManager.enableTexture2D();
            GlStateManager.shadeModel(7424);
            GlStateManager.enableAlpha();
            GlStateManager.disableBlend();
            C05125_db.jl.a(hB);
            GlStateManager.color(1.0f, 1.0f, 1.0f);
            Gui.drawModalRectWithCustomSizedTexture(n5, 0, 0.0f, 0.0f, n6 - n5, 36, n6 - n5, 36.0f);
            Gui.drawRect(n5, this.bottom, n6, this.height, -14144975);
            Gui.drawRect(n5, this.bottom + 1, n6, this.bottom, -683259049);
            GlStateManager.color(1.0f, 1.0f, 1.0f);
        }
    }

    public void a(int n, int n2, int n3, int n4, boolean bl, String string) {
        int n5 = n4 * 5;
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        if (bl) {
            this.mc.getTextureManager().bindTexture(GuiButton.newButtonHover);
        } else {
            this.mc.getTextureManager().bindTexture(GuiButton.backToGameButton);
        }
        GlStateManager.enableBlend();
        OpenGlHelper.glBlendFunc(770, 771, 1, 0);
        GlStateManager.blendFunc(770, 771);
        Gui.drawModalRectWithCustomSizedTexture(n, n2, 0.0f, 0.0f, 5, n4, n5, n4);
        Gui.drawModalRectWithCustomSizedTexture(n + 5, n2, 5.0f, 0.0f, n3 - 10, n4, n5, n4);
        Gui.drawModalRectWithCustomSizedTexture(n + n3 - 5, n2, n5 - 5, 0.0f, 5, n4, n5, n4);
        GlStateManager.disableBlend();
        C06910_W.bindHexColorRGBA(-15274);
        C05125_db.badlionFontRenderer.a((float)(n + 12), n2 - 1, string, 12.0f, C07056_h.N08647_a.TITLE);
    }

    public void ex() {
        if (this.J(this.ho)) {
            int n;
            int n2;
            int n3;
            int n4;
            if (Mouse.getEventButton() == 0 && Mouse.getEventButtonState() && this.ho >= this.top && this.ho <= this.bottom) {
                n4 = (this.width - this.ez()) / 2;
                n3 = (this.width + this.ez()) / 2;
                n2 = this.ho - this.top - this.hA + (int)this.hs - 4;
                n = n2 / this.hk;
                if (n < this.er() && this.hn >= n4 && this.hn <= n3 && n >= 0 && n2 >= 0) {
                    this.b(n, false, this.hn, this.ho);
                    this.ht = n;
                } else if (this.hn >= n4 && this.hn <= n3 && n2 < 0) {
                    this.l(this.hn - n4, this.ho - this.top + (int)this.hs - 4);
                }
            }
            if (Mouse.isButtonDown((int)0) && this.ey()) {
                if (this.hq == -1) {
                    n4 = 1;
                    if (this.ho >= this.top && this.ho <= this.bottom) {
                        int n5;
                        n3 = (this.width - this.ez()) / 2;
                        n2 = (this.width + this.ez()) / 2;
                        n = this.ho - this.top - this.hA + (int)this.hs - 4;
                        int n6 = n / this.hk;
                        if (n6 < this.er() && this.hn >= n3 && this.hn <= n2 && n6 >= 0 && n >= 0) {
                            n5 = n6 == this.ht && Minecraft.getSystemTime() - this.hu < 250L ? 1 : 0;
                            this.b(n6, n5 != 0, this.hn, this.ho);
                            this.ht = n6;
                            this.hu = Minecraft.getSystemTime();
                        } else if (this.hn >= n3 && this.hn <= n2 && n < 0) {
                            this.l(this.hn - n3, this.ho - this.top + (int)this.hs - 4);
                            n4 = 0;
                        }
                        n5 = this.eA();
                        int n7 = n5 + 6;
                        if (this.hn >= n5 && this.hn <= n7) {
                            this.hr = -1.0f;
                            int n8 = this.ev();
                            if (n8 < 1) {
                                n8 = 1;
                            }
                            int n9 = (int)((float)((this.bottom - this.top) * (this.bottom - this.top)) / (float)this.es());
                            n9 = MathHelper.clamp_int(n9, 32, this.bottom - this.top - 8);
                            this.hr /= (float)(this.bottom - this.top - n9) / (float)n8;
                        } else {
                            this.hr = 1.0f;
                        }
                        this.hq = n4 != 0 ? this.ho : -2;
                    } else {
                        this.hq = -2;
                    }
                } else if (this.hq >= 0) {
                    this.hs -= (float)(this.ho - this.hq) * this.hr;
                    this.hq = this.ho;
                }
            } else {
                this.hq = -1;
            }
            n4 = Mouse.getEventDWheel();
            if (n4 != 0) {
                if (n4 > 0) {
                    n4 = -1;
                } else if (n4 < 0) {
                    n4 = 1;
                }
                this.hs += (float)(n4 * this.hk / 2);
            }
        }
    }

    public void setEnabled(boolean bl) {
        this.enabled = bl;
    }

    public boolean ey() {
        return this.enabled;
    }

    public int ez() {
        return 220;
    }

    protected void f(int n, int n2, int n3, int n4) {
        int n5 = this.er();
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        for (int i = 0; i < n5; ++i) {
            int n6 = n2 + i * (this.hk + this.hz) + this.hA;
            int n7 = this.hk - 4;
            if (n6 > this.bottom || n6 + n7 < this.top) {
                this.i(i, n, n6);
            }
            if (this.hw && this.I(i)) {
                int n8 = this.left + (this.width / 2 - this.ez() / 2);
                int n9 = this.left + this.width / 2 + this.ez() / 2;
                GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
                GlStateManager.disableTexture2D();
                worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
                worldRenderer.pos(n8, n6 + n7 + 2, 0.0).tex(0.0, 1.0).color(128, 128, 128, 255).endVertex();
                worldRenderer.pos(n9, n6 + n7 + 2, 0.0).tex(1.0, 1.0).color(128, 128, 128, 255).endVertex();
                worldRenderer.pos(n9, n6 - 2, 0.0).tex(1.0, 0.0).color(128, 128, 128, 255).endVertex();
                worldRenderer.pos(n8, n6 - 2, 0.0).tex(0.0, 0.0).color(128, 128, 128, 255).endVertex();
                worldRenderer.pos(n8 + 1, n6 + n7 + 1, 0.0).tex(0.0, 1.0).color(0, 0, 0, 255).endVertex();
                worldRenderer.pos(n9 - 1, n6 + n7 + 1, 0.0).tex(1.0, 1.0).color(0, 0, 0, 255).endVertex();
                worldRenderer.pos(n9 - 1, n6 - 1, 0.0).tex(1.0, 0.0).color(0, 0, 0, 255).endVertex();
                worldRenderer.pos(n8 + 1, n6 - 1, 0.0).tex(0.0, 0.0).color(0, 0, 0, 255).endVertex();
                tessellator.draw();
                GlStateManager.enableTexture2D();
            }
            this.d(i, n, n6, n7, n3, n4);
        }
    }

    public void connect(String string, int n) {
        if (this.mc.theWorld != null) {
            this.mc.theWorld.sendQuittingDisconnectingPacket();
            this.mc.loadWorld(null);
            this.mc.displayGuiScreen(null);
        }
        this.mc.displayGuiScreen(new GuiConnecting(this.mc.currentScreen, this.mc, string, n));
    }

    protected int eA() {
        return this.width / 2 + 124;
    }

    protected void g(int n, int n2, int n3, int n4) {
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        float f2 = 32.0f;
        worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
        worldRenderer.pos(this.left, n2, 0.0).tex(0.0, (float)n2 / 32.0f).color(64, 64, 64, n4).endVertex();
        worldRenderer.pos(this.left + this.width, n2, 0.0).tex((float)this.width / 32.0f, (float)n2 / 32.0f).color(64, 64, 64, n4).endVertex();
        worldRenderer.pos(this.left + this.width, n, 0.0).tex((float)this.width / 32.0f, (float)n / 32.0f).color(64, 64, 64, n3).endVertex();
        worldRenderer.pos(this.left, n, 0.0).tex(0.0, (float)n / 32.0f).color(64, 64, 64, n3).endVertex();
        tessellator.draw();
    }

    public void L(int n) {
        this.left = n;
        this.right = n + this.width;
    }

    public int eB() {
        return this.hk;
    }

    public int eC() {
        return this.hz;
    }
}

