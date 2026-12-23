/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2f
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL20
 */
package net.badlion.a;

import net.badlion.a.C02016_Nd;
import net.badlion.a.C02018_Nf;
import net.badlion.a.C02055_OP;
import net.badlion.a.C02056_OQ;
import net.badlion.a.C02093_PA;
import net.badlion.a.C03250_aKr;
import net.badlion.a.C05125_db;
import org.joml.Vector2f;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;

public class C02144_Pz {
    private C02016_Nd aFJ;
    private C02055_OP Vx = this.SI();
    private int resolution;
    private int alI;
    private int Vy;
    private int direction;
    private float aFK;
    private C02056_OQ VE;

    public C02144_Pz(float f2, Vector2f vector2f) {
        if (this.Vx.getProgram() == -1) {
            return;
        }
        this.resolution = GL20.glGetUniformLocation((int)this.Vx.getProgram(), (CharSequence)"resolution");
        this.alI = GL20.glGetUniformLocation((int)this.Vx.getProgram(), (CharSequence)"image");
        this.Vy = GL20.glGetUniformLocation((int)this.Vx.getProgram(), (CharSequence)"radius");
        this.direction = GL20.glGetUniformLocation((int)this.Vx.getProgram(), (CharSequence)"direction");
        int n = (int)((float)C05125_db.minecraft.UI() / f2);
        int n2 = (int)((float)C05125_db.minecraft.UJ() / f2);
        this.aFJ = C05125_db.jm.a(n, n2, new C02093_PA(this));
        C02018_Nf.at(C02018_Nf.GL_FRAMEBUFFER, 0);
        this.Vx.enable();
        GL20.glUniform2f((int)this.resolution, (float)n, (float)n2);
        GL20.glUniform1i((int)this.alI, (int)0);
        GL20.glUniform1f((int)this.Vy, (float)1.0f);
        GL20.glUniform2f((int)this.direction, (float)vector2f.x, (float)vector2f.y);
        this.Vx.disable();
        this.aFK = f2;
        this.VE = new C02056_OQ();
    }

    public void d(int n, float f2) {
        this.Vx.enable();
        int n2 = (int)((float)C05125_db.minecraft.UI() / this.aFK);
        int n3 = (int)((float)C05125_db.minecraft.UJ() / this.aFK);
        if (this.aFJ.getWidth() != n2 || this.aFJ.getHeight() != n3) {
            this.aFJ.as(n2, n3);
            GL20.glUniform2f((int)this.resolution, (float)n2, (float)n3);
        }
        C05125_db.iW.aek();
        C05125_db.iW.aea();
        C05125_db.iW.o(770, 771, 770, 771);
        C05125_db.iW.adU();
        C02018_Nf.at(C02018_Nf.GL_FRAMEBUFFER, this.aFJ.getId());
        GL11.glViewport((int)0, (int)0, (int)this.aFJ.getWidth(), (int)this.aFJ.getHeight());
        GL11.glClear((int)16384);
        C05125_db.iW.cw(n);
        GL20.glUniform1f((int)this.Vy, (float)f2);
        this.VE.RI();
        this.Vx.disable();
    }

    public void bR(float f2) {
        this.aFK = f2;
    }

    public int SJ() {
        return this.aFJ.cd(0).getId();
    }

    private C02055_OP SI() {
        if (C03250_aKr.bDV()) {
            return new C02055_OP("#version 120\n\nattribute vec3 position;\n\nvoid main()\n{\n    gl_Position = vec4(position, 1.0);\n}", "#version 120\n\nuniform vec2 resolution;\nuniform vec2 direction;\nuniform float radius;\nuniform sampler2D image;\n\nfloat gaussian(float x, float sigma) {\n    return 0.39894 * exp(-0.5 * x * x / (sigma * sigma)) / sigma;\n}\n\nvoid main() {\n    vec2 uv = gl_FragCoord.xy / resolution;\n    vec2 pixelSize = direction / resolution;\n    float sigma = radius * 0.5;\n    vec3 sum = vec3(0.0);\n    vec3 accumulation = vec3(0.0);\n    for (float i = -radius; i <= radius; i++){\n        float weight = gaussian(i, sigma);\n        accumulation += texture2D(image, uv + pixelSize * i).xyz * weight;\n        sum += weight;\n    }\n    vec3 color = accumulation / sum;\n    gl_FragColor = vec4(color, 1.0);\n}", false);
        }
        return new C02055_OP("#version 150\n\nin vec3 position;\n\nvoid main()\n{\n    gl_Position = vec4(position, 1.0);\n}", "#version 150\n\nuniform vec2 resolution;\nuniform vec2 direction;\nuniform float radius;\nuniform sampler2D image;\n\nout vec4 FragColor;\n\nfloat gaussian(float x, float sigma) {\n    return 0.39894 * exp(-0.5 * x * x / (sigma * sigma)) / sigma;\n}\n\nvoid main() {\n    vec2 uv = gl_FragCoord.xy / resolution;\n    vec2 pixelSize = direction / resolution;\n    float sigma = radius * 0.5;\n    vec3 sum = vec3(0.0);\n    vec3 accumulation = vec3(0.0);\n    for (float i = -radius; i <= radius; i++){\n        float weight = gaussian(i, sigma);\n        accumulation += texture(image, uv + pixelSize * i).xyz * weight;\n        sum += weight;\n    }\n    vec3 color = accumulation / sum;\n    FragColor = vec4(color, 1.0);\n}", false);
    }
}

