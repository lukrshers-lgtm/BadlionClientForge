/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL20
 */
package net.badlion.a;

import java.nio.ByteBuffer;
import net.badlion.a.C02016_Nd;
import net.badlion.a.C02018_Nf;
import net.badlion.a.C02055_OP;
import net.badlion.a.C02056_OQ;
import net.badlion.a.C02470_WG;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C03250_aKr;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07028_cc;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;

public class C06297_zh {
    private Integer Vw;
    private C02016_Nd lC;
    private C02055_OP Vx;
    private int resolution;
    private int Vy;
    private int direction;
    private boolean Vz = false;
    private boolean VA = false;
    private int VB = -1;
    private int VC = -1;
    private int VD = -1;
    private C02056_OQ VE;

    public C06297_zh() {
        this(null);
    }

    public C06297_zh(Integer n) {
        this.Vw = n;
        if (C03250_aKr.bDT() || C03250_aKr.bDU()) {
            this.Vx = this.AF();
            if (this.Vx.getProgram() == -1) {
                return;
            }
            this.Vz = true;
            this.resolution = GL20.glGetUniformLocation((int)this.Vx.getProgram(), (CharSequence)"resolution");
            int n2 = GL20.glGetUniformLocation((int)this.Vx.getProgram(), (CharSequence)"image");
            this.Vy = GL20.glGetUniformLocation((int)this.Vx.getProgram(), (CharSequence)"radius");
            this.direction = GL20.glGetUniformLocation((int)this.Vx.getProgram(), (CharSequence)"direction");
            this.Vx.enable();
            GL20.glUniform1i((int)n2, (int)0);
            this.Vx.disable();
            boolean bl = this.VA = C05125_db.iW.aeB() || C05125_db.iW.aeI();
            if (this.VA) {
                this.lC = C05125_db.jm.ax(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
                if (C05125_db.getInstance().fr().is1_17AndUp()) {
                    this.VE = new C02056_OQ();
                }
            }
        }
    }

    public void an(float f2) {
        if (!this.Vz || !this.VA) {
            return;
        }
        int n = C05125_db.minecraft.UI();
        int n2 = C05125_db.minecraft.UJ();
        if (this.lC.getWidth() != n || this.lC.getHeight() != n2) {
            this.lC.as(n, n2);
        }
        this.Vx.enable();
        C05125_db.iW.aek();
        C05125_db.iW.aea();
        C05125_db.iW.o(770, 771, 770, 771);
        C05125_db.iW.adU();
        GL20.glUniform2f((int)this.resolution, (float)n, (float)n2);
        GL20.glUniform2f((int)this.resolution, (float)n, (float)n2);
        GL20.glUniform1f((int)this.Vy, (float)f2);
        for (int i = 0; i < 2; ++i) {
            this.aF(C02018_Nf.GL_READ_FRAMEBUFFER);
            C05125_db.jm.aA(C02018_Nf.GL_DRAW_FRAMEBUFFER, this.lC.getId());
            GL11.glClear((int)16640);
            C05125_db.jm.b(0, 0, n, n2, 0, 0, n, n2, 16384, 9728);
            this.aF(C02018_Nf.GL_DRAW_FRAMEBUFFER);
            GL20.glUniform2f((int)this.direction, (float)(1 - i), (float)i);
            C05125_db.iW.aet();
            C05125_db.iW.cw(this.lC.cd(0).getId());
            this.AE();
            C05125_db.iW.aeu();
        }
        this.Vx.disable();
    }

    public void a(float f2, int n, int n2, int n3, int n4) {
        if (!this.Vz) {
            return;
        }
        int n5 = C05125_db.minecraft.UI();
        int n6 = C05125_db.minecraft.UJ();
        if (this.VC != n5 || this.VD != n6 || this.VB == -1) {
            if (this.VB != -1) {
                GL11.glDeleteTextures((int)this.VB);
            }
            this.VB = GL11.glGenTextures();
            this.VC = n5;
            this.VD = n6;
            C05125_db.iW.cw(this.VB);
            GL11.glTexImage2D((int)3553, (int)0, (int)32856, (int)n5, (int)n6, (int)0, (int)6408, (int)5121, (ByteBuffer)null);
            GL11.glTexParameteri((int)3553, (int)10241, (int)9728);
            GL11.glTexParameteri((int)3553, (int)10240, (int)9728);
            GL11.glTexParameteri((int)3553, (int)10242, (int)33071);
            GL11.glTexParameteri((int)3553, (int)10243, (int)33071);
        } else {
            C05125_db.iW.cw(this.VB);
        }
        C05125_db.iW.aek();
        C05125_db.iW.aea();
        C05125_db.iW.o(770, 771, 770, 771);
        C05125_db.iW.adU();
        GL11.glCopyTexImage2D((int)3553, (int)0, (int)6408, (int)0, (int)0, (int)n5, (int)n6, (int)0);
        GL11.glClear((int)256);
        C07028_cc.V(n, n2, n3, n4);
        this.Vx.enable();
        GL20.glUniform2f((int)this.resolution, (float)n5, (float)n6);
        GL20.glUniform1f((int)this.Vy, (float)f2);
        for (int i = 0; i < 2; ++i) {
            GL20.glUniform2f((int)this.direction, (float)(1 - i), (float)i);
            C05125_db.iW.cw(this.VB);
            this.AE();
            GL11.glCopyTexImage2D((int)3553, (int)0, (int)6408, (int)0, (int)0, (int)n5, (int)n6, (int)0);
        }
        this.Vx.disable();
        C07028_cc.bCZ();
        C05125_db.iW.cw(0);
    }

    private void aF(int n) {
        int n2 = C05125_db.minecraft.Vw().getId();
        if (C02470_WG.aid() && C05125_db.getInstance().fr().is1_8AndUp() && !C05125_db.getInstance().fr().is1_14AndUp()) {
            n2 = 0;
        }
        C05125_db.jm.aA(n, this.Vw == null ? n2 : this.Vw);
    }

    public void b(int n, int n2, int n3, int n4, int n5) {
        if (!this.Vz || n == -1 || C02470_WG.aid()) {
            return;
        }
        C05125_db.jm.aA(C02018_Nf.GL_READ_FRAMEBUFFER, n);
        this.aF(C02018_Nf.GL_DRAW_FRAMEBUFFER);
        GL11.glClear((int)16640);
        C05125_db.jm.b(n2, n3, n2 + n4, n3 + n5, n2, n3, n2 + n4, n3 + n5, 16384, 9728);
        C05125_db.jm.aA(C02018_Nf.GL_FRAMEBUFFER, n);
    }

    public void c(int n, int n2, int n3, int n4, int n5) {
        if (!this.Vz || n == -1 || C02470_WG.aid()) {
            return;
        }
        this.aF(C02018_Nf.GL_READ_FRAMEBUFFER);
        C05125_db.jm.aA(C02018_Nf.GL_DRAW_FRAMEBUFFER, n);
        C05125_db.jm.b(n2, n3, n2 + n4, n3 + n5, n2, n3, n2 + n4, n3 + n5, 16384, 9728);
        C05125_db.jm.aA(C02018_Nf.GL_FRAMEBUFFER, n);
    }

    public void j(int n, int n2) {
        this.lC.as(n, n2);
    }

    public boolean AD() {
        return this.Vz && this.VA;
    }

    public void f(Integer n) {
        this.Vw = n;
    }

    private void AE() {
        if (this.VE != null) {
            this.VE.RI();
        } else {
            C02496_Wg c02496_Wg = C05125_db.ja;
            c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION);
            c02496_Wg.A(-1.0, 1.0, 0.0).endVertex();
            c02496_Wg.A(1.0, 1.0, 0.0).endVertex();
            c02496_Wg.A(1.0, -1.0, 0.0).endVertex();
            c02496_Wg.A(-1.0, -1.0, 0.0).endVertex();
            c02496_Wg.RI();
        }
    }

    private C02055_OP AF() {
        if (C03250_aKr.bDV()) {
            return new C02055_OP("#version 120\n\nattribute vec3 position;\n\nvarying vec2 blurTextureCoords[11];\n\nuniform vec2 resolution;\nuniform vec2 direction;\nuniform float radius;\n\nvoid main()\n{\n    gl_Position = vec4(position, 1.0);\n    vec2 centerTextureCoords = position.xy * 0.5 + 0.5;\n\n    float pixelSizeX = (1.0 / resolution.x) * direction.x;\n    float pixelSizeY = (1.0 / resolution.y) * direction.y;\n\n    for (int i=-5; i<=5; i++){\n        vec2 texCoord = centerTextureCoords + vec2(pixelSizeX * i * radius, pixelSizeY * i * radius);\n        blurTextureCoords[i+5] = texCoord;\n    }\n}", "#version 120\n\nvarying vec2 blurTextureCoords[11];\n\nuniform sampler2D image;\n\nvoid main() {\n    vec4 color = vec4(0.0);\n    color += texture2D(image, blurTextureCoords[0]) * 0.0093;\n    color += texture2D(image, blurTextureCoords[1]) * 0.028002;\n    color += texture2D(image, blurTextureCoords[2]) * 0.065984;\n    color += texture2D(image, blurTextureCoords[3]) * 0.121703;\n    color += texture2D(image, blurTextureCoords[4]) * 0.175713;\n    color += texture2D(image, blurTextureCoords[5]) * 0.198596;\n    color += texture2D(image, blurTextureCoords[6]) * 0.175713;\n    color += texture2D(image, blurTextureCoords[7]) * 0.121703;\n    color += texture2D(image, blurTextureCoords[8]) * 0.065984;\n    color += texture2D(image, blurTextureCoords[9]) * 0.028002;\n    color += texture2D(image, blurTextureCoords[10]) * 0.0093;\n    gl_FragColor = vec4(color.rgb, 1.0);\n}", false);
        }
        return new C02055_OP("#version 150\n\nin vec3 position;\n\nout vec2 blurTextureCoords[11];\n\nuniform vec2 resolution;\nuniform vec2 direction;\nuniform float radius;\n\nvoid main()\n{\n    gl_Position = vec4(position, 1.0);\n    vec2 centerTextureCoords = position.xy * 0.5 + 0.5;\n\n    float pixelSizeX = (1.0 / resolution.x) * direction.x;\n    float pixelSizeY = (1.0 / resolution.y) * direction.y;\n\n    for (int i=-5; i<=5; i++){\n        vec2 texCoord = centerTextureCoords + vec2(pixelSizeX * i * radius, pixelSizeY * i * radius);\n        blurTextureCoords[i+5] = texCoord;\n    }\n}", "#version 150\n\nin vec2 blurTextureCoords[11];\n\nout vec4 FragColor;\n\nuniform sampler2D image;\n\nvoid main() {\n    vec4 color = vec4(0.0);\n    color += texture(image, blurTextureCoords[0]) * 0.0093;\n    color += texture(image, blurTextureCoords[1]) * 0.028002;\n    color += texture(image, blurTextureCoords[2]) * 0.065984;\n    color += texture(image, blurTextureCoords[3]) * 0.121703;\n    color += texture(image, blurTextureCoords[4]) * 0.175713;\n    color += texture(image, blurTextureCoords[5]) * 0.198596;\n    color += texture(image, blurTextureCoords[6]) * 0.175713;\n    color += texture(image, blurTextureCoords[7]) * 0.121703;\n    color += texture(image, blurTextureCoords[8]) * 0.065984;\n    color += texture(image, blurTextureCoords[9]) * 0.028002;\n    color += texture(image, blurTextureCoords[10]) * 0.0093;\n    FragColor = vec4(color.rgb, 1.0);\n}", false);
    }
}

