/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL20
 */
package net.badlion.a;

import net.badlion.a.C02016_Nd;
import net.badlion.a.C02055_OP;
import net.badlion.a.C02056_OQ;
import net.badlion.a.C03250_aKr;
import net.badlion.a.C05125_db;
import org.lwjgl.opengl.GL20;

public class C02143_Py {
    private final C02055_OP Vx = this.SI();
    private final C02056_OQ VE = new C02056_OQ();

    public C02143_Py() {
        if (this.Vx.getProgram() == -1) {
            return;
        }
        this.Vx.dp("resolution");
        this.Vx.dp("colorTexture");
        this.Vx.dp("depthTexture");
        this.Vx.enable();
        GL20.glUniform2f((int)this.Vx.dq("resolution"), (float)C05125_db.minecraft.UI(), (float)C05125_db.minecraft.UJ());
        GL20.glUniform1i((int)this.Vx.dq("colorTexture"), (int)0);
        GL20.glUniform1i((int)this.Vx.dq("depthTexture"), (int)1);
        this.Vx.disable();
    }

    public void d(C02016_Nd c02016_Nd) {
        int n = c02016_Nd.cd(0).getId();
        int n2 = c02016_Nd.cd(1).getId();
        this.render(n, n2);
    }

    public void render(int n, int n2) {
        this.Vx.enable();
        GL20.glUniform2f((int)this.Vx.dq("resolution"), (float)C05125_db.minecraft.UI(), (float)C05125_db.minecraft.UJ());
        C05125_db.iW.cw(n);
        C05125_db.iW.dh(33985);
        C05125_db.iW.cw(n2);
        C05125_db.iW.dh(33984);
        this.VE.RI();
        this.Vx.disable();
    }

    private C02055_OP SI() {
        if (C03250_aKr.bDV()) {
            return new C02055_OP("#version 120\n\nattribute vec3 position;\n\nvoid main()\n{\n    gl_Position = vec4(position, 1.0);\n}", "#version 120\n\nuniform vec2 resolution;\nuniform sampler2D colorTexture;\nuniform sampler2D depthTexture;\n\nvoid main() {\n    vec2 uv = vec2(gl_FragCoord.xy / resolution);\n    vec4 color = texture2D(colorTexture, uv);\n    if (color != vec4(0.0)) {\n        float depth = texture2D(depthTexture, uv).r;\n        gl_FragColor = color;\n        gl_FragDepth = depth;\n    } else {\n        discard;\n    }\n}", false);
        }
        return new C02055_OP("#version 150\n\nin vec3 position;\n\nvoid main()\n{\n    gl_Position = vec4(position, 1.0);\n}", "#version 150\n\nout vec4 FragColor;\n\nuniform vec2 resolution;\nuniform sampler2D colorTexture;\nuniform sampler2D depthTexture;\n\nvoid main() {\n    vec2 uv = vec2(gl_FragCoord.xy / resolution);\n    vec4 color = texture(colorTexture, uv);\n    if (color != vec4(0.0)) {\n        float depth = texture(depthTexture, uv).r;\n        FragColor = color;\n        gl_FragDepth = depth;\n    } else {\n        discard;\n    }\n}", false);
    }
}

