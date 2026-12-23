/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2f
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.opengl.GL20
 */
package net.badlion.a;

import java.nio.FloatBuffer;
import net.badlion.a.C02057_OR;
import net.badlion.a.C02136_Pr;
import net.badlion.a.C02138_Pt;
import net.badlion.a.C03250_aKr;
import net.badlion.a.C03253_aKu;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.clientcommon.util.C06920_aF;
import org.joml.Vector2f;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;

public abstract class C01788_JN
extends C02057_OR {
    public static final String anq = C03250_aKr.bDV() ? "#version 120" : "#version 150";
    public static final String anr = C03250_aKr.bDV() ? "attribute " : "in ";
    public static final String ans = C03250_aKr.bDV() ? "varying " : "out ";
    public static final String ant = C03250_aKr.bDV() ? "varying " : "in ";
    public static final String anu = C03250_aKr.bDV() ? "" : "out vec4 FragColor;";
    public static final String anv = C03250_aKr.bDV() ? "gl_FragColor" : "FragColor";
    public static final String anw = C03250_aKr.bDV() ? "texture2D" : "texture";
    private static final String lK = anq + "\n" + anr + "vec3 vertexPos;\n" + anr + "vec2 vertexUv;\n" + ans + "vec2 fragmentUv;\nuniform mat4 projectionMatrix;\nvoid main()\n{\n    gl_Position = projectionMatrix * vec4(vertexPos, 1.0);\n    fragmentUv = vertexUv;\n}";
    private int lG;
    private int anx;
    private final FloatBuffer amO = BufferUtils.createFloatBuffer((int)30);
    private final float[] any = new float[30];
    private float anz;
    private float anA;
    private float anB;
    private float anC;
    private float anD;
    private final boolean anE;
    private final Vector2f anF = new Vector2f();

    protected C01788_JN(String string) {
        super(lK, string, false);
        this.anE = string.contains("iResolution");
        if (this.RJ() == 0) {
            return;
        }
        this.e(0, "vertexPos");
        this.e(1, "vertexUv");
        this.RF();
        if (!this.RK()) {
            return;
        }
        this.lG = C03253_aKu.bDZ();
        this.anx = GL15.glGenBuffers();
        C03253_aKu.iO(this.lG);
        GL15.glBindBuffer((int)34962, (int)this.anx);
        GL15.glBufferData((int)34962, (FloatBuffer)this.amO, (int)35048);
        GL20.glEnableVertexAttribArray((int)0);
        GL20.glVertexAttribPointer((int)0, (int)3, (int)5126, (boolean)false, (int)20, (long)0L);
        GL20.glEnableVertexAttribArray((int)1);
        GL20.glVertexAttribPointer((int)1, (int)2, (int)5126, (boolean)false, (int)20, (long)12L);
        C03253_aKu.iO(C05125_db.iW.aeJ());
        GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
        this.a(new C02136_Pr("projectionMatrix"));
        if (this.anE) {
            this.a(new C02138_Pt("iResolution"));
        }
        this.JW();
        this.validate();
    }

    public void r(float f2, float f3, float f4, float f5) {
        this.enable();
        GL15.glBindBuffer((int)34962, (int)this.anx);
        if (this.anz != f2 || this.anA != f3 || this.anB != C05265_gI.tc || this.anC != f4 || this.anD != f5) {
            this.anF.set(f4, f5);
            this.anz = f2;
            this.anA = f3;
            this.anB = C05265_gI.tc;
            this.anC = f4;
            this.anD = f5;
            this.any[0] = f2;
            this.any[1] = f3;
            this.any[2] = C05265_gI.tc;
            this.any[3] = 0.0f;
            this.any[4] = 0.0f;
            this.any[5] = f2;
            this.any[6] = f3 + f5;
            this.any[7] = C05265_gI.tc;
            this.any[8] = 0.0f;
            this.any[9] = 1.0f;
            this.any[10] = f2 + f4;
            this.any[11] = f3 + f5;
            this.any[12] = C05265_gI.tc;
            this.any[13] = 1.0f;
            this.any[14] = 1.0f;
            this.any[15] = f2 + f4;
            this.any[16] = f3 + f5;
            this.any[17] = C05265_gI.tc;
            this.any[18] = 1.0f;
            this.any[19] = 1.0f;
            this.any[20] = f2 + f4;
            this.any[21] = f3;
            this.any[22] = C05265_gI.tc;
            this.any[23] = 1.0f;
            this.any[24] = 0.0f;
            this.any[25] = f2;
            this.any[26] = f3;
            this.any[27] = C05265_gI.tc;
            this.any[28] = 0.0f;
            this.any[29] = 0.0f;
            this.amO.clear();
            this.amO.put(this.any);
            this.amO.flip();
            GL15.glBufferData((int)34962, (FloatBuffer)this.amO, (int)35048);
        }
        this.dr("projectionMatrix").r(C06920_aF.getMatrix(5889));
        if (this.anE) {
            this.dr("iResolution").r(this.anF);
        }
        this.updateUniforms();
        if (!C05125_db.getInstance().fr().is1_17AndUp()) {
            C05125_db.iW.aet();
            C05125_db.iW.aes();
            C05125_db.iW.i(516, 0.0f);
        }
        C05125_db.iW.aea();
        C05125_db.iW.aW(770, 771);
        C05125_db.iW.adZ();
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C03253_aKu.iO(this.lG);
        GL20.glEnableVertexAttribArray((int)0);
        GL20.glEnableVertexAttribArray((int)1);
        GL11.glDrawArrays((int)4, (int)0, (int)6);
        GL20.glDisableVertexAttribArray((int)0);
        GL20.glDisableVertexAttribArray((int)1);
        C03253_aKu.iO(C05125_db.iW.aeJ());
        GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
        if (!C05125_db.getInstance().fr().is1_17AndUp()) {
            C05125_db.iW.aeu();
        }
        this.disable();
    }

    protected abstract void JW();

    protected abstract void updateUniforms();

    public void destroy() {
        this.cleanup();
        C03253_aKu.iP(this.lG);
        this.lG = -1;
        GL15.glDeleteBuffers((int)this.anx);
        this.anx = -1;
    }

    public float JX() {
        return this.anC;
    }

    public float JY() {
        return this.anD;
    }
}

