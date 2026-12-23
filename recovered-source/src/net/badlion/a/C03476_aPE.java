/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.SystemUtils
 *  org.joml.Matrix4f
 *  org.joml.Vector3dc
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL32
 *  org.lwjgl.opengl.GLContext
 *  org.lwjgl.opengl.GLSync
 *  org.lwjgl.util.glu.Project
 */
package net.badlion.a;

import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C02428_VR;
import net.badlion.a.C02429_VS;
import net.badlion.a.C02436_VZ;
import net.badlion.a.C02500_Wk;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06909_V;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import org.apache.commons.lang3.SystemUtils;
import org.joml.Matrix4f;
import org.joml.Vector3dc;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL32;
import org.lwjgl.opengl.GLContext;
import org.lwjgl.opengl.GLSync;
import org.lwjgl.util.glu.Project;

public class C03476_aPE
implements C02436_VZ {
    private final Map<Long, GLSync> cVI = new HashMap<Long, GLSync>();

    @Override
    public void adT() {
        GlStateManager.disableAlpha();
    }

    @Override
    public void adU() {
        GlStateManager.enableAlpha();
    }

    @Override
    public void i(int n, float f2) {
        GlStateManager.alphaFunc(n, f2);
    }

    @Override
    public boolean adV() {
        return GlStateManager.lightingState.currentState;
    }

    @Override
    public void adW() {
        GlStateManager.enableLighting();
    }

    @Override
    public void adX() {
        GlStateManager.disableLighting();
    }

    @Override
    public void adY() {
        GlStateManager.disableDepth();
    }

    @Override
    public void adZ() {
        GlStateManager.enableDepth();
    }

    @Override
    public void dd(int n) {
        GlStateManager.depthFunc(n);
    }

    @Override
    public void dM(boolean bl) {
        GlStateManager.depthMask(bl);
    }

    @Override
    public void aea() {
        GlStateManager.enableBlend();
    }

    @Override
    public void aeb() {
        GlStateManager.disableBlend();
    }

    @Override
    public void aW(int n, int n2) {
        GlStateManager.blendFunc(n, n2);
    }

    @Override
    public void n(int n, int n2, int n3, int n4) {
        GlStateManager.tryBlendFuncSeparate(n, n2, n3, n4);
    }

    @Override
    public void aec() {
        GlStateManager.enableFog();
    }

    @Override
    public void aed() {
        GlStateManager.disableFog();
    }

    @Override
    public boolean adD() {
        return GlStateManager.fogState.fog.currentState;
    }

    @Override
    public C02429_VS aee() {
        return C02429_VS.fromCapabilityId(GlStateManager.fogState.mode);
    }

    @Override
    public float aef() {
        return GlStateManager.fogState.start;
    }

    @Override
    public float aeg() {
        return GlStateManager.fogState.end;
    }

    @Override
    public float aeh() {
        return GlStateManager.fogState.density;
    }

    @Override
    public int aei() {
        return C06909_V.RGBA.asFormat(C02428_VR.adH(), C02428_VR.adE(), C02428_VR.adF(), C02428_VR.adG());
    }

    @Override
    public void aej() {
        GlStateManager.enableCull();
    }

    @Override
    public void aek() {
        GlStateManager.disableCull();
    }

    @Override
    public void de(int n) {
        GlStateManager.cullFace(n);
    }

    @Override
    public void ael() {
        GlStateManager.enablePolygonOffset();
    }

    @Override
    public void aem() {
        GlStateManager.disablePolygonOffset();
    }

    @Override
    public void L(float f2, float f3) {
        GlStateManager.doPolygonOffset(f2, f3);
    }

    @Override
    public void aen() {
        GlStateManager.enableTexture2D();
    }

    @Override
    public void aeo() {
        GlStateManager.disableTexture2D();
    }

    @Override
    public void df(int n) {
        GlStateManager.deleteTexture(n);
    }

    @Override
    public void cw(int n) {
        GlStateManager.bindTexture(n);
    }

    @Override
    public void aep() {
        GlStateManager.enableRescaleNormal();
    }

    @Override
    public void aeq() {
        GlStateManager.disableRescaleNormal();
    }

    @Override
    public void color(float f2, float f3, float f4, float f5) {
        GlStateManager.color(f2, f3, f4, f5);
    }

    @Override
    public void q(float f2, float f3, float f4) {
        GlStateManager.color(f2, f3, f4);
    }

    @Override
    public void b(boolean bl, boolean bl2, boolean bl3, boolean bl4) {
        GlStateManager.colorMask(bl, bl2, bl3, bl4);
    }

    @Override
    public void z(float f2, float f3, float f4, float f5) {
        GlStateManager.clearColor(f2, f3, f4, f5);
    }

    @Override
    public void aer() {
        GlStateManager.resetColor();
    }

    @Override
    public void matrixMode(int n) {
        GlStateManager.matrixMode(n);
    }

    @Override
    public void aes() {
        GlStateManager.loadIdentity();
    }

    @Override
    public void c(double d2, double d3, double d4, double d5, double d6, double d7) {
        GlStateManager.ortho(d2, d3, d4, d5, d6, d7);
    }

    @Override
    public void viewport(int n, int n2, int n3, int n4) {
        GlStateManager.viewport(n, n2, n3, n4);
    }

    @Override
    public void aet() {
        GlStateManager.pushMatrix();
    }

    @Override
    public void aeu() {
        GlStateManager.popMatrix();
    }

    @Override
    public void A(float f2, float f3, float f4, float f5) {
        GlStateManager.rotate(f2, f3, f4, f5);
    }

    @Override
    public void r(float f2, float f3, float f4) {
        GlStateManager.scale(f2, f3, f4);
    }

    @Override
    public void y(double d2, double d3, double d4) {
        GlStateManager.scale(d2, d3, d4);
    }

    @Override
    public void s(float f2, float f3, float f4) {
        GlStateManager.translate(f2, f3, f4);
    }

    @Override
    public void z(double d2, double d3, double d4) {
        GlStateManager.translate(d2, d3, d4);
    }

    @Override
    public void b(Vector3dc vector3dc) {
        GlStateManager.translate(vector3dc.x(), vector3dc.y(), vector3dc.z());
    }

    @Override
    public void o(int n, int n2, int n3, int n4) {
        OpenGlHelper.glBlendFunc(n, n2, n3, n4);
    }

    @Override
    public boolean aev() {
        return OpenGlHelper.areShadersSupported();
    }

    @Override
    public void aew() {
        RenderHelper.enableStandardItemLighting();
    }

    @Override
    public void aex() {
        RenderHelper.disableStandardItemLighting();
    }

    @Override
    public void aey() {
        RenderHelper.enableGUIStandardItemLighting();
    }

    @Override
    public void dg(int n) {
        GlStateManager.shadeModel(n);
    }

    @Override
    public boolean aez() {
        return GLContext.getCapabilities().OpenGL15;
    }

    @Override
    public boolean aeA() {
        return GLContext.getCapabilities().OpenGL21;
    }

    @Override
    public boolean aeB() {
        return GLContext.getCapabilities().OpenGL30;
    }

    @Override
    public boolean aeC() {
        return GLContext.getCapabilities().OpenGL31;
    }

    @Override
    public boolean aeD() {
        return GLContext.getCapabilities().OpenGL32;
    }

    @Override
    public boolean aeE() {
        return GLContext.getCapabilities().OpenGL33;
    }

    @Override
    public boolean aeF() {
        return GLContext.getCapabilities().OpenGL40;
    }

    @Override
    public boolean aeG() {
        return GLContext.getCapabilities().OpenGL43;
    }

    @Override
    public boolean aeH() {
        return GLContext.getCapabilities().OpenGL45;
    }

    @Override
    public boolean aeI() {
        return GLContext.getCapabilities().GL_ARB_framebuffer_object;
    }

    @Override
    public void e(int n, IntBuffer intBuffer) {
        GL11.glGetInteger((int)n, (IntBuffer)intBuffer);
    }

    @Override
    public void g(int n, FloatBuffer floatBuffer) {
        GL11.glGetFloat((int)n, (FloatBuffer)floatBuffer);
    }

    @Override
    public void clear(int n) {
        GlStateManager.clear(n);
    }

    @Override
    public int aeJ() {
        return 0;
    }

    @Override
    public int aeK() {
        return 0;
    }

    @Override
    public int aeL() {
        return 0;
    }

    @Override
    public int aeM() {
        return 0;
    }

    @Override
    public int aeN() {
        return C05125_db.minecraft.Vw().getId();
    }

    @Override
    public int aeO() {
        return C05125_db.minecraft.Vw().getId();
    }

    @Override
    public void aeP() {
        C05125_db.minecraft.Vw().dL(false);
    }

    @Override
    public void ci(float f2) {
        GL11.glLineWidth((float)f2);
    }

    @Override
    public void dh(int n) {
        GlStateManager.setActiveTexture(n);
    }

    @Override
    public void c(FloatBuffer floatBuffer) {
        GL11.glLoadMatrix((FloatBuffer)floatBuffer);
    }

    @Override
    public int aeQ() {
        return GlStateManager.getBoundTexture();
    }

    @Override
    public void c(Matrix4f matrix4f) {
    }

    @Override
    public void b(Matrix4f matrix4f) {
    }

    @Override
    public void gluPerspective(float f2, float f3, float f4, float f5) {
        Project.gluPerspective((float)f2, (float)f3, (float)f4, (float)f5);
    }

    @Override
    public void aeR() {
    }

    @Override
    public void aeS() {
    }

    @Override
    public long aX(int n, int n2) {
        GLSync gLSync = GL32.glFenceSync((int)n, (int)n2);
        long l = gLSync.getPointer();
        this.cVI.put(l, gLSync);
        return l;
    }

    @Override
    public void a(long l, int n, long l2) {
        GLSync gLSync = this.cVI.get(l);
        if (gLSync != null) {
            GL32.glClientWaitSync((GLSync)gLSync, (int)n, (long)l2);
        }
    }

    @Override
    public void q(long l) {
        GLSync gLSync = this.cVI.remove(l);
        if (gLSync != null) {
            GL32.glDeleteSync((GLSync)gLSync);
        }
    }

    @Override
    public boolean aeT() {
        if (SystemUtils.IS_OS_MAC || SystemUtils.IS_OS_MAC_OSX) {
            return GLContext.getCapabilities().GL_APPLE_vertex_array_object;
        }
        return GLContext.getCapabilities().GL_ARB_vertex_array_object;
    }

    @Override
    public String aeU() {
        return null;
    }

    @Override
    public boolean aeV() {
        return GLContext.getCapabilities().GL_ARB_sync;
    }

    @Override
    public boolean aeW() {
        return GLContext.getCapabilities().GL_ARB_copy_buffer;
    }

    @Override
    public void a(C02500_Wk c02500_Wk) {
        Object object;
        if (c02500_Wk.afh()) {
            c02500_Wk.aMk = GlStateManager.blendState.blend.currentState;
        }
        if (c02500_Wk.afi()) {
            object = GlStateManager.blendState;
            c02500_Wk.aMl = ((GlStateManager.BlendState)object).srcFactor;
            c02500_Wk.aMm = ((GlStateManager.BlendState)object).dstFactor;
            c02500_Wk.aMn = ((GlStateManager.BlendState)object).srcFactorAlpha;
            c02500_Wk.aMo = ((GlStateManager.BlendState)object).dstFactorAlpha;
        }
        if (c02500_Wk.afj()) {
            c02500_Wk.aMp = GlStateManager.depthState.maskEnabled;
        }
        if (c02500_Wk.afk()) {
            c02500_Wk.aMq = GlStateManager.depthState.depthTest.currentState;
        }
        if (c02500_Wk.afm()) {
            c02500_Wk.aMv = GlStateManager.depthState.depthFunc;
        }
        if (c02500_Wk.afl()) {
            object = GlStateManager.colorMaskState;
            c02500_Wk.aMr = ((GlStateManager.ColorMask)object).red;
            c02500_Wk.aMs = ((GlStateManager.ColorMask)object).green;
            c02500_Wk.aMt = ((GlStateManager.ColorMask)object).blue;
            c02500_Wk.aMu = ((GlStateManager.ColorMask)object).alpha;
        }
        if (c02500_Wk.afn()) {
            c02500_Wk.aMw = GlStateManager.alphaState.alphaTest.currentState;
        }
        if (c02500_Wk.afo()) {
            c02500_Wk.aMx = GlStateManager.lightingState.currentState;
        }
    }

    @Override
    public Object aY(int n, int n2) {
        return GL32.glFenceSync((int)n, (int)n2);
    }

    @Override
    public int a(Object object, int n, long l) {
        return GL32.glClientWaitSync((GLSync)((GLSync)object), (int)n, (long)l);
    }
}

