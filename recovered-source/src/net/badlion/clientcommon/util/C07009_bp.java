/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.opengl.GL20
 */
package net.badlion.clientcommon.util;

import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C02055_OP;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03250_aKr;
import net.badlion.a.C03253_aKu;
import net.badlion.a.C03368_aNC;
import net.badlion.a.C04708_aui;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06925_aK;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;

public class C07009_bp {
    private List<C04708_aui> aAw = new ArrayList<C04708_aui>();
    private List<C04708_aui> aqk = new ArrayList<C04708_aui>();
    private final int lG;
    private final int amN;
    private final C02055_OP dS = new C02055_OP(N08597_a.lK, N08597_a.anb, false, false);
    private final C06925_aK aqg;
    private boolean aql = false;

    public C07009_bp() {
        GL20.glBindAttribLocation((int)this.dS.getProgram(), (int)0, (CharSequence)"position");
        GL20.glBindAttribLocation((int)this.dS.getProgram(), (int)1, (CharSequence)"texCoord");
        GL20.glBindAttribLocation((int)this.dS.getProgram(), (int)2, (CharSequence)"color");
        GL20.glBindAttribLocation((int)this.dS.getProgram(), (int)3, (CharSequence)"outlineColor");
        this.dS.RF();
        this.dS.dp("projectionMatrix");
        this.dS.dp("windowSize");
        this.dS.dp("outlineSize");
        this.dS.dp("rounded");
        this.dS.dp("roundFlags");
        this.aqg = new C06925_aK();
        this.aqg.flip();
        this.lG = C03253_aKu.bDZ();
        C03253_aKu.iO(this.lG);
        this.amN = GL15.glGenBuffers();
        GL15.glBindBuffer((int)34962, (int)this.amN);
        GL15.glBufferData((int)34962, (FloatBuffer)this.aqg.bBA(), (int)35048);
        GL20.glEnableVertexAttribArray((int)0);
        GL20.glVertexAttribPointer((int)0, (int)3, (int)5126, (boolean)false, (int)52, (long)0L);
        GL20.glEnableVertexAttribArray((int)1);
        GL20.glVertexAttribPointer((int)1, (int)2, (int)5126, (boolean)false, (int)52, (long)12L);
        GL20.glEnableVertexAttribArray((int)2);
        GL20.glVertexAttribPointer((int)2, (int)4, (int)5126, (boolean)false, (int)52, (long)20L);
        GL20.glEnableVertexAttribArray((int)3);
        GL20.glVertexAttribPointer((int)3, (int)4, (int)5126, (boolean)false, (int)52, (long)36L);
        C03253_aKu.iO(C05125_db.iW.aeJ());
        GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
    }

    public void bCr() {
        Object object;
        if (this.aAw.isEmpty()) {
            return;
        }
        if (this.aql || !this.aqk.isEmpty()) {
            this.Qk();
            this.aql = false;
        }
        C05125_db.iW.aeo();
        C05125_db.iW.aea();
        this.dS.enable();
        this.updateUniforms();
        C03253_aKu.iO(this.lG);
        for (int i = 0; i < this.aAw.size(); ++i) {
            object = this.aAw.get(i);
            ((C04708_aui)object).aF(this.aAw);
            if (!((C04708_aui)object).bik() && !((C04708_aui)object).bil()) continue;
            GL20.glUniform1i((int)this.dS.dq("rounded"), (int)(((C04708_aui)object).bio() ? 1 : 0));
            GL20.glUniform2f((int)this.dS.dq("windowSize"), (float)((C04708_aui)object).getWidth(), (float)((C04708_aui)object).getHeight());
            GL20.glUniform1f((int)this.dS.dq("outlineSize"), (float)(((C04708_aui)object).bil() ? ((C04708_aui)object).biq() : 0.0f));
            GL20.glUniform1f((int)this.dS.dq("roundFlags"), (float)((C04708_aui)object).bip());
            GL11.glDrawArrays((int)4, (int)(i * 6), (int)6);
        }
        C03253_aKu.iO(C05125_db.iW.aeJ());
        this.dS.disable();
        C05125_db.iW.aen();
        List<C04708_aui> list = this.aAw;
        object = this.aqk;
        this.aqk = list;
        object.clear();
        this.aAw = object;
    }

    public void a(C04708_aui c04708_aui, float f2, float f3, float f4, float f5, C02797_aCO c02797_aCO) {
        boolean bl;
        this.aAw.add(c04708_aui);
        boolean bl2 = c04708_aui.b(f2, f3, f4, f5, c02797_aCO);
        if (bl2) {
            this.aql = true;
        }
        if (!(bl = this.aqk.remove(c04708_aui))) {
            this.aql = true;
        }
    }

    private void updateUniforms() {
        int n = Math.max(1, C05125_db.minecraft.UI());
        int n2 = Math.max(1, C05125_db.minecraft.UJ());
        float f2 = C05125_db.getInstance().fD().isOpen() ? 3000.0f : 0.0f;
        C06920_aF.glPushMatrix(false);
        C06920_aF.identity(false);
        C06920_aF.glOrtho(0.0f, n, 0.0f, n2, 1000.0f, C05125_db.getInstance().fr().is1_20AndUp() ? 25000.0f : 3500.0f + f2, false);
        C06920_aF.glTranslatef(0.0f, 0.0f, -1900.0f, false);
        C06920_aF.matrixToBuffer(C06920_aF.cFW);
        C06920_aF.glPopMatrix(false);
        C05125_db.jh.glUniformMatrix4(this.dS.dq("projectionMatrix"), false, C06920_aF.getMatrixBuffer(C06920_aF.cFW));
    }

    private void Qk() {
        this.aqg.clear();
        for (C04708_aui c04708_aui : this.aAw) {
            this.aqg.d(c04708_aui.PF());
        }
        this.aqg.flip();
        GL15.glBindBuffer((int)34962, (int)this.amN);
        GL15.glBufferData((int)34962, (FloatBuffer)this.aqg.bBA(), (int)35048);
        GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
    }

    private static class N08597_a {
        private static final String VERSION = C03250_aKr.bDV() ? "#version 120\n" : "#version 150\n";
        private static final String cHd = C03250_aKr.bDV() ? "attribute" : "in";
        private static final String cHe = C03250_aKr.bDV() ? "varying" : "out";
        private static final String cHf = C03250_aKr.bDV() ? "varying" : "in";
        public static String lK = VERSION + "\n" + cHd + " vec3 position;\n" + cHd + " vec2 texCoord;\n" + cHd + " vec4 color;\n" + cHd + " vec4 outlineColor;\n\n" + cHe + " vec4 vertexColor;\n" + cHe + " vec2 outTexCoord;\n" + cHe + " vec4 ooutlineColor;\n\nuniform mat4 projectionMatrix;\n\nvoid main() {\n    vertexColor = color;\n    outTexCoord = texCoord;\n    ooutlineColor = outlineColor;\n\n    vec4 glPos = projectionMatrix * vec4(position.x, position.y, position.z, 1.0);\n    glPos.y = -glPos.y; // Flipped y coordinates\n\n    gl_Position = glPos;\n}\n";
        public static String anb = VERSION + "\n" + cHf + " vec4 vertexColor;\n" + cHf + " vec2 outTexCoord;\n" + cHf + " vec4 ooutlineColor;\n\n" + (C03250_aKr.bDV() ? "" : "out vec4 fragColor;\n") + "\nuniform vec2 windowSize;\nuniform float outlineSize;\nuniform bool rounded;\nuniform float roundFlags;\n\nfloat roundedBox(in vec2 centerCoord, in vec2 halfSize, in float radius) {\n    return length(max(abs(centerCoord) - halfSize + radius, 0.0)) - radius;\n}\n\nvoid main() {\n\t float smallerEdge = min(windowSize.x, windowSize.y);\n    float radius = min(8.0, smallerEdge * 0.4);\n    vec2 coords = outTexCoord * windowSize;\n    vec2 halfSize = 0.5 * windowSize.xy;\n    vec2 center = coords - halfSize;\n    vec2 dirVector = normalize(center);\n    float angle = atan(dirVector.y, dirVector.x) + radians(180.0);\n    angle = floor(angle / radians(360.0) * 4.0);\n    vec4 c = vertexColor;\n\n    if (rounded && " + C03368_aNC.am("roundFlags", "angle") + " == 1.0) {\n        float box = roundedBox(center, halfSize - outlineSize, radius);\n        c = c * smoothstep(0.0, -1.0, box);\n\n        if (outlineSize > 0.0 && box > 0.0) {\n            vec4 col = mix(c, ooutlineColor, smoothstep(-1.0, 0.0, box));\n            box = roundedBox(center, halfSize, radius);\n            c = col * smoothstep(1.0, 0.0, box);\n        }\n    } else {\n        if (coords.x < outlineSize || coords.x > windowSize.x - outlineSize || coords.y < outlineSize || coords.y > windowSize.y - outlineSize) {\n            c = ooutlineColor;\n        } else {\n            c = vertexColor;\n        }\n    }\n\n    if (c.a == 0) discard;\n" + (C03250_aKr.bDV() ? "gl_FragColor = c;\n" : "fragColor = c;\n") + "}";

        private N08597_a() {
        }
    }
}

