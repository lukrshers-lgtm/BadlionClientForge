/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL13
 *  org.lwjgl.opengl.GL20
 */
package net.badlion.a;

import net.badlion.a.C02055_OP;
import net.badlion.a.C02056_OQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03250_aKr;
import net.badlion.a.C05125_db;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL20;

public class C02094_PB {
    private final C02055_OP Vx = this.SI();
    private int resolution;
    private int aFM;
    private int aFN;
    private int aFO;
    private int aFP;
    private C02056_OQ VE;

    public C02094_PB() {
        if (this.Vx.getProgram() == -1) {
            return;
        }
        this.VE = new C02056_OQ();
        this.SK();
    }

    public void a(int n, int n2, float f2, C02797_aCO c02797_aCO) {
        int n3 = C05125_db.minecraft.UI();
        int n4 = C05125_db.minecraft.UJ();
        this.Vx.enable();
        GL11.glBindTexture((int)3553, (int)n);
        GL13.glActiveTexture((int)33989);
        GL11.glBindTexture((int)3553, (int)n2);
        GL13.glActiveTexture((int)33984);
        GL20.glUniform2f((int)this.resolution, (float)n3, (float)n4);
        GL20.glUniform1i((int)this.aFM, (int)0);
        GL20.glUniform1i((int)this.aFN, (int)5);
        GL20.glUniform1f((int)this.aFO, (float)f2);
        GL20.glUniform4f((int)this.aFP, (float)c02797_aCO.bra(), (float)c02797_aCO.brb(), (float)c02797_aCO.brc(), (float)c02797_aCO.getAlpha());
        C05125_db.iW.aek();
        C05125_db.iW.aea();
        C05125_db.iW.o(770, 771, 770, 771);
        C05125_db.iW.adU();
        this.VE.RI();
        this.Vx.disable();
    }

    private void SK() {
        this.Vx.enable();
        this.resolution = GL20.glGetUniformLocation((int)this.Vx.getProgram(), (CharSequence)"resolution");
        this.aFM = GL20.glGetUniformLocation((int)this.Vx.getProgram(), (CharSequence)"texture0");
        this.aFN = GL20.glGetUniformLocation((int)this.Vx.getProgram(), (CharSequence)"texture1");
        this.aFO = GL20.glGetUniformLocation((int)this.Vx.getProgram(), (CharSequence)"combine");
        this.aFP = GL20.glGetUniformLocation((int)this.Vx.getProgram(), (CharSequence)"glowColor");
        this.Vx.disable();
    }

    private C02055_OP SI() {
        if (C03250_aKr.bDV()) {
            return new C02055_OP("#version 120\n\nattribute vec3 position;\n\nvoid main()\n{\n    gl_Position = vec4(position, 1.0);\n}", "#version 120\n\nuniform vec2 resolution;\nuniform sampler2D texture0;\nuniform sampler2D texture1;\nuniform float combine;\nuniform vec4 glowColor;\n\nvoid main() {\n    vec2 uv = vec2(gl_FragCoord.xy / resolution);\n    vec4 texture0Color = texture2D(texture0, uv);\n    vec4 texture1Color = texture2D(texture1, uv);\n    if (glowColor.a == 1.0)\n    {\n        gl_FragColor = texture0Color + texture1Color * combine * glowColor;\n    }\n    else\n    {\n        gl_FragColor = texture0Color + texture1Color * combine;\n    }\n}", false);
        }
        return new C02055_OP("#version 150\n\nin vec3 position;\n\nvoid main()\n{\n    gl_Position = vec4(position, 1.0);\n}", "#version 150\n\nout vec4 FragColor;\n\nuniform vec2 resolution;\nuniform sampler2D texture0;\nuniform sampler2D texture1;\nuniform float combine;\nuniform vec4 glowColor;\n\nvoid main() {\n    vec2 uv = vec2(gl_FragCoord.xy / resolution);\n    vec4 texture0Color = texture(texture0, uv);\n    vec4 texture1Color = texture(texture1, uv);\n    if (glowColor.a == 1.0)\n    {\n        FragColor = texture0Color + texture1Color * combine * glowColor;\n    }\n    else\n    {\n        FragColor = texture0Color + texture1Color * combine;\n    }\n}", false);
    }
}

