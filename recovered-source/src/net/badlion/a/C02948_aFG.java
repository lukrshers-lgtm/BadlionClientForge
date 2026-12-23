/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import java.nio.FloatBuffer;
import net.badlion.a.C02018_Nf;
import net.badlion.a.C02056_OQ;
import net.badlion.a.C02057_OR;
import net.badlion.a.C02131_Pm;
import net.badlion.a.C02133_Po;
import net.badlion.a.C02433_VW;
import net.badlion.a.C02944_aFC;
import net.badlion.a.C02946_aFE;
import net.badlion.a.C03367_aNB;
import net.badlion.a.C03368_aNC;
import net.badlion.a.C05125_db;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public class C02948_aFG
extends C02057_OR
implements C02946_aFE {
    private int cyJ;
    private final C02056_OQ VE;

    public C02948_aFG() {
        super(C02948_aFG.getVertexShader(), C02948_aFG.getFragmentShader(), false);
        this.e(0, "vertexPos");
        this.RF();
        this.cyJ = C02018_Nf.Qe();
        this.VE = new C02056_OQ();
        this.a(new C02133_Po("image"));
        this.a(new C02131_Pm("saturation"));
        this.validate();
    }

    @Override
    public void a(int n, C02944_aFC c02944_aFC) {
        this.b(c02944_aFC);
        this.enable();
        this.dr("image").r(0);
        this.dr("saturation").r(Float.valueOf(c02944_aFC.Cv()));
        C05125_db.iW.cw(n);
        this.VE.RI();
        this.disable();
        this.bwi();
        c02944_aFC.complete();
    }

    @Override
    public void cleanUp() {
        if (this.cyJ != 0) {
            C02018_Nf.cf(this.cyJ);
            this.cyJ = 0;
        }
    }

    private void b(C02944_aFC c02944_aFC) {
        if (this.cyJ == 0) {
            this.cyJ = C02018_Nf.Qe();
        }
        C02018_Nf.at(C02018_Nf.GL_FRAMEBUFFER, this.cyJ);
        C02018_Nf.av(C02018_Nf.GL_COLOR_ATTACHMENT0, c02944_aFC.Da());
        GL11.glViewport((int)0, (int)0, (int)c02944_aFC.getWidth(), (int)c02944_aFC.getHeight());
        GL11.glClear((int)16384);
        C05125_db.iW.adY();
        C05125_db.iW.dM(false);
    }

    private void bwi() {
        C02433_VW c02433_VW = C05125_db.minecraft.Vw();
        C02018_Nf.at(C02018_Nf.GL_FRAMEBUFFER, c02433_VW.getId());
        GL11.glViewport((int)0, (int)0, (int)c02433_VW.getWidth(), (int)c02433_VW.getHeight());
        C05125_db.iW.adZ();
        C05125_db.iW.dM(true);
    }

    private static FloatBuffer bwj() {
        FloatBuffer floatBuffer = BufferUtils.createFloatBuffer((int)30).put(-1.0f).put(-1.0f).put(-1.0f).put(1.0f).put(1.0f).put(1.0f).put(1.0f).put(1.0f).put(1.0f).put(-1.0f).put(-1.0f).put(-1.0f);
        floatBuffer.flip();
        return floatBuffer;
    }

    private static String getVertexShader() {
        return C03367_aNB.anq + "\n" + C03367_aNB.anr + "vec3 vertexPos;\n" + C03367_aNB.ans + "vec2 fragmentUv;\nvoid main()\n{\n    gl_Position = vec4(vertexPos, 1.0);\n    fragmentUv = vertexPos.xy * 0.5 + 0.5;\n}";
    }

    private static String getFragmentShader() {
        return C03367_aNB.anq + "\n" + C03367_aNB.anu + "\n" + C03367_aNB.ant + "vec2 fragmentUv;\nuniform sampler2D image;\nuniform float saturation;\n" + C03368_aNC.bHm() + "\nvoid main() {\n    vec4 color = " + C03367_aNB.anw + "(image, fragmentUv);\n    vec3 hsv = rgb2hsv(color.rgb);\n    hsv[1] *= saturation;\n    color.rgb = hsv2rgb(hsv);\n    " + C03367_aNB.anv + " = color;\n}";
    }
}

