/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2f
 */
package net.badlion.a;

import net.badlion.a.C01788_JN;
import net.badlion.a.C01790_JP;
import net.badlion.a.C02016_Nd;
import net.badlion.a.C02018_Nf;
import net.badlion.a.C02129_Pk;
import net.badlion.a.C02133_Po;
import net.badlion.a.C02138_Pt;
import net.badlion.a.C05125_db;
import org.joml.Vector2f;

public class C01789_JO
extends C01788_JN {
    private static final String anb = C01788_JN.anq + "\n" + C01788_JN.anu + "\n" + C01788_JN.ant + "vec2 fragmentUv;\nuniform sampler2D image;\nuniform vec2 iResolution;\nuniform vec2 direction;vec4 blur(vec2 uv) {\n  vec4 color = vec4(0.0);\n  vec2 off1 = vec2(1.411764705882353) * direction;\n  vec2 off2 = vec2(3.2941176470588234) * direction;\n  vec2 off3 = vec2(5.176470588235294) * direction;\n  color += " + C01788_JN.anw + " (image, uv) * 0.1964825501511404;\n  color += " + C01788_JN.anw + " (image, uv + (off1 / iResolution)) * 0.2969069646728344;\n  color += " + C01788_JN.anw + " (image, uv - (off1 / iResolution)) * 0.2969069646728344;\n  color += " + C01788_JN.anw + " (image, uv + (off2 / iResolution)) * 0.09447039785044732;\n  color += " + C01788_JN.anw + " (image, uv - (off2 / iResolution)) * 0.09447039785044732;\n  color += " + C01788_JN.anw + " (image, uv + (off3 / iResolution)) * 0.010381362401148057;\n  color += " + C01788_JN.anw + " (image, uv - (off3 / iResolution)) * 0.010381362401148057;\n  return color;\n}\nvoid main() {\n" + C01788_JN.anv + " = blur(fragmentUv);\n}\n";
    private C02016_Nd anG;
    private C02016_Nd anH;

    public C01789_JO() {
        super(anb);
    }

    @Override
    public void r(float f2, float f3, float f4, float f5) {
        if (!this.isSupported()) {
            return;
        }
        this.al((int)f4, (int)f5);
        int n = C05125_db.minecraft.Vw().getId();
        int n2 = C05125_db.minecraft.UJ();
        C02016_Nd c02016_Nd = this.anG;
        C02016_Nd c02016_Nd2 = this.anH;
        C02018_Nf.at(C02018_Nf.GL_READ_FRAMEBUFFER, n);
        C02018_Nf.at(C02018_Nf.GL_DRAW_FRAMEBUFFER, c02016_Nd2.getId());
        C02018_Nf.b((int)f2, (int)((float)n2 - (f3 + f5)), (int)(f2 + f4), (int)((float)n2 - f3), 0, 0, (int)f4, (int)f5, 16384, 9729);
        int n3 = c02016_Nd2.cd(0).getId();
        int n4 = 8;
        C02129_Pk<Vector2f> c02129_Pk = this.dr("direction");
        for (int i = 0; i < n4; ++i) {
            this.enable();
            int n5 = n4 - i - 1;
            C02018_Nf.at(C02018_Nf.GL_FRAMEBUFFER, c02016_Nd.getId());
            if (i == 0) {
                C05125_db.iW.cw(n3);
            } else {
                C05125_db.iW.cw(c02016_Nd2.cd(0).getId());
            }
            c02129_Pk.r(i % 2 == 0 ? new Vector2f((float)n5, 0.0f) : new Vector2f(0.0f, (float)n5));
            super.r(f2, f3, f4, f5);
            C02016_Nd c02016_Nd3 = c02016_Nd;
            c02016_Nd = c02016_Nd2;
            c02016_Nd2 = c02016_Nd3;
        }
        C02018_Nf.at(C02018_Nf.GL_FRAMEBUFFER, n);
        C05125_db.iW.cw(c02016_Nd.cd(0).getId());
        this.enable();
        c02129_Pk.r(new Vector2f(0.0f, 0.0f));
        super.r(f2, f3, f4, f5);
    }

    private void al(int n, int n2) {
        if (this.anG == null || this.anG.getWidth() != n || this.anG.getHeight() != n2) {
            if (this.anG != null) {
                this.anG.Qd();
                this.anH.Qd();
                C05125_db.jm.c(this.anG);
                C05125_db.jm.c(this.anH);
            }
            C01790_JP c01790_JP = new C01790_JP(this);
            this.anG = C05125_db.jm.a(n, n2, c01790_JP);
            this.anH = C05125_db.jm.a(n, n2, c01790_JP);
        }
    }

    @Override
    protected void updateUniforms() {
        this.dr("image").r(0);
    }

    @Override
    protected void JW() {
        this.a(new C02138_Pt("direction"));
        this.a(new C02133_Po("image"));
    }

    @Override
    public void destroy() {
        super.destroy();
        if (this.anG != null) {
            C05125_db.jm.c(this.anG);
            this.anG = null;
        }
        if (this.anH != null) {
            C05125_db.jm.c(this.anH);
            this.anH = null;
        }
    }

    private boolean isSupported() {
        return C02018_Nf.isSupported();
    }
}

