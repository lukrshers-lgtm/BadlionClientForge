/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import net.badlion.a.C01788_JN;
import net.badlion.a.C01793_JS;
import net.badlion.a.C02016_Nd;
import net.badlion.a.C02018_Nf;
import net.badlion.a.C02133_Po;
import net.badlion.a.C05125_db;
import org.lwjgl.opengl.GL11;

public class C01792_JR
extends C01788_JN {
    private C02016_Nd lC;

    public C01792_JR() {
        super(C01788_JN.anq + "\n" + C01788_JN.anu + "\n" + C01788_JN.ant + "vec2 fragmentUv;\nuniform sampler2D image;\nvoid main()\n{\n    vec4 col = " + C01788_JN.anw + "(image, fragmentUv);\n    if (col.a <= 0.2) {\n        discard;\n    }\n    float lum = dot(col.rgb, vec3(0.2126, 0.7152, 0.0722));\n    " + C01788_JN.anv + " = vec4(vec3(lum), col.a);\n}\n");
    }

    @Override
    public void r(float f2, float f3, float f4, float f5) {
        if (this.JZ()) {
            return;
        }
        int n = C05125_db.minecraft.UJ();
        int n2 = C05125_db.minecraft.UI();
        this.am((int)f4, (int)f5);
        C02018_Nf.at(C02018_Nf.GL_READ_FRAMEBUFFER, C05125_db.minecraft.Vw().getId());
        C02018_Nf.at(C02018_Nf.GL_DRAW_FRAMEBUFFER, this.lC.getId());
        GL11.glClear((int)16640);
        C02018_Nf.b(0, 0, n2, n, 0, 0, n2, n, 16384, 9729);
        C02018_Nf.b((int)f2, (int)((float)n - (f3 + f5)), (int)(f2 + f4), (int)((float)n - f3), 0, (int)f5, (int)f4, 0, 16384, 9729);
        C02018_Nf.at(C02018_Nf.GL_DRAW_FRAMEBUFFER, C05125_db.minecraft.Vw().getId());
        C05125_db.iW.cw(this.lC.cd(0).getId());
        super.r(f2, f3, f4, f5);
    }

    private void am(int n, int n2) {
        if (this.lC == null || this.lC.getWidth() != n || this.lC.getHeight() != n2) {
            if (this.lC != null) {
                C05125_db.jm.c(this.lC);
            }
            C01793_JS c01793_JS = new C01793_JS(this);
            this.lC = C05125_db.jm.a(n, n2, c01793_JS);
        }
    }

    @Override
    protected void JW() {
        this.a(new C02133_Po("image"));
    }

    @Override
    protected void updateUniforms() {
        this.dr("image").r(0);
    }

    private boolean JZ() {
        return !C05125_db.minecraft.Vw().isEnabled() || !C02018_Nf.isSupported();
    }
}

