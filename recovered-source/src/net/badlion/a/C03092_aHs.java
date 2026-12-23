/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 *  org.joml.Quaternionf
 *  org.joml.Quaternionfc
 *  org.joml.Vector2f
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 *  org.joml.Vector3i
 *  org.lwjgl.opengl.GL20
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C02055_OP;
import net.badlion.a.C02470_WG;
import net.badlion.a.C03094_aHu;
import net.badlion.a.C03095_aHv;
import net.badlion.a.C03368_aNC;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06925_aK;
import net.badlion.clientcommon.util.C07002_bi;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.joml.Vector2f;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector3i;
import org.lwjgl.opengl.GL20;

public class C03092_aHs {
    private static boolean cvg;
    public static C02055_OP dS;
    public static int amQ;
    public static int cre;
    public static int cwE;
    public static int cvj;
    public static int cvk;
    public static int crg;
    public static int crh;
    public static int cvl;
    public static int cvm;
    public static int cvq;
    public static int color;
    public static int cAD;
    public static int time;
    public static int cvr;
    public static final C06925_aK cAE;
    private final int cAg;
    private final int cAF;
    private final List<N04059_a> cAG;
    private final List<N04060_b> cAH;

    public C03092_aHs(int n, int n2, List<N04059_a> list, List<N04060_b> list2) {
        this.cAg = n;
        this.cAF = n2;
        this.cAG = list;
        this.cAH = list2;
    }

    public static boolean buO() {
        if (!cvg && C05125_db.iW.aeD()) {
            dS = new C02055_OP(C03092_aHs.getVertexShader(), C03092_aHs.getFragmentShader(), false, false);
            if (dS.getProgram() == -1) {
                dS = null;
            } else {
                GL20.glBindAttribLocation((int)dS.getProgram(), (int)0, (CharSequence)"position");
                GL20.glBindAttribLocation((int)dS.getProgram(), (int)1, (CharSequence)"normal");
                GL20.glBindAttribLocation((int)dS.getProgram(), (int)2, (CharSequence)"texCoord");
                GL20.glBindAttribLocation((int)dS.getProgram(), (int)3, (CharSequence)"weightValues1");
                GL20.glBindAttribLocation((int)dS.getProgram(), (int)4, (CharSequence)"weightValues2");
                GL20.glBindAttribLocation((int)dS.getProgram(), (int)5, (CharSequence)"jointIndexes1");
                GL20.glBindAttribLocation((int)dS.getProgram(), (int)6, (CharSequence)"jointIndexes2");
                dS.RF();
                if (dS.getProgram() == -1) {
                    dS = null;
                } else {
                    dS.enable();
                    int n = dS.getProgram();
                    amQ = GL20.glGetUniformLocation((int)n, (CharSequence)"projectionMatrix");
                    cre = GL20.glGetUniformLocation((int)n, (CharSequence)"modelViewMatrix");
                    cwE = GL20.glGetUniformLocation((int)n, (CharSequence)"textureMatrix");
                    cvj = GL20.glGetUniformLocation((int)n, (CharSequence)"textureSampler");
                    cvk = GL20.glGetUniformLocation((int)n, (CharSequence)"lightSampler");
                    crg = GL20.glGetUniformLocation((int)n, (CharSequence)"lightDirection0");
                    crh = GL20.glGetUniformLocation((int)n, (CharSequence)"lightDirection1");
                    cvl = GL20.glGetUniformLocation((int)n, (CharSequence)"lightMapCoords");
                    cvm = GL20.glGetUniformLocation((int)n, (CharSequence)"previewMode");
                    cvq = GL20.glGetUniformLocation((int)n, (CharSequence)"colorize");
                    color = GL20.glGetUniformLocation((int)n, (CharSequence)"color");
                    cAD = GL20.glGetUniformLocation((int)n, (CharSequence)"skeleton");
                    time = GL20.glGetUniformLocation((int)n, (CharSequence)"time");
                    cvr = GL20.glGetUniformLocation((int)n, (CharSequence)"saturation");
                    dS.dp("fogStart");
                    dS.dp("fogEnd");
                    dS.dp("fogColor");
                    if (!C05125_db.getInstance().fr().is1_17AndUp()) {
                        dS.dp("fogDensity");
                        dS.dp("fogType");
                    }
                    dS.disable();
                }
            }
            cvg = true;
        }
        return dS != null;
    }

    public void init() {
        for (N04060_b n04060_b : this.cAH) {
            n04060_b.aM(this.cAG);
        }
    }

    public List<N04060_b> byo() {
        return this.cAH;
    }

    public static void a(C03094_aHu c03094_aHu, List<N04059_a> list) {
        List<Vector3f> list2 = c03094_aHu.byI();
        list2.clear();
        List<Vector2f> list3 = c03094_aHu.byJ();
        list3.clear();
        N04060_b n04060_b = c03094_aHu.byH();
        Vector3f vector3f = C07002_bi.bBR();
        Vector3f vector3f2 = C07002_bi.bBR();
        for (C03095_aHv c03095_aHv : c03094_aHu.byt()) {
            N04062_d n04062_d = c03095_aHv.cBh;
            c03095_aHv.position.zero();
            c03095_aHv.awk.zero();
            for (int i = 0; i < n04062_d.cAP; ++i) {
                N04063_e n04063_e = (N04063_e)n04060_b.qp.get(n04062_d.cAO + i);
                N04059_a n04059_a = list.get(n04063_e.cAQ);
                vector3f.zero();
                vector3f2.zero();
                Vector3f vector3f3 = n04063_e.position.rotate((Quaternionfc)n04059_a.cAI, vector3f);
                c03095_aHv.position.add((Vector3fc)n04059_a.position.add((Vector3fc)vector3f3, vector3f2).mul(n04063_e.cAR));
            }
            list2.add(c03095_aHv.position);
            list3.add(n04062_d.cAN);
        }
    }

    public List<N04059_a> byp() {
        return this.cAG;
    }

    public boolean byq() {
        return dS != null && (!C02470_WG.aig() || C05125_db.getInstance().fr().is1_17AndUp());
    }

    public static String getVertexShader() {
        boolean bl = !C05125_db.getInstance().fr().is1_17AndUp();
        return "#version 150" + (bl ? " compatibility\n" : "\n") + "\nin vec3 position;\nin vec3 normal;\nin vec2 texCoord;\nin vec4 weightValues1;\nin vec4 weightValues2;\nin ivec4 jointIndexes1;\nin ivec4 jointIndexes2;\n\nout vec3 outNormal;\nout vec2 outTexCoord;\nout float vertexDistance;\nout vec4 chroma;\n\nuniform mat4 projectionMatrix;\nuniform mat4 modelViewMatrix;\nuniform mat4 textureMatrix;\nuniform mat4 skeleton[50];\nuniform float time;\nuniform float saturation;\n\nvec3 hsv2rgb(vec3 c)\n{\n    vec4 K = vec4(1.0, 2.0 / 3.0, 1.0 / 3.0, 3.0);\n    vec3 p = abs(fract(c.xxx + K.xyz) * 6.0 - K.www);\n    return c.z * mix(K.xxx, clamp(p - K.xxx, 0.0, 1.0), c.y);\n}\n\nvoid main() {\n    outTexCoord = (textureMatrix * vec4(texCoord.x, texCoord.y, 0.0, 1.0)).xy;\n\n    vec4 resultVertex = vec4(0.0);\n    vec3 resultNormal = vec3(0.0);\n    int count = 0;\n\n    for (int i = 0; i < 4; i++) {\n        float weight = weightValues1[i];\n        if (weight > -1.0) {\n            int jointIndex = jointIndexes1[i];\n            mat4 bonetransform = skeleton[jointIndex];\n            resultVertex += bonetransform * vec4(position, 1.0) * weight;\n            resultNormal += mat3(bonetransform) * normal * weight;\n            count++;\n        } else {\n            break;\n        }\n    }\n    for (int i = 0; i < 4; i++) {\n        float weight = weightValues2[i];\n        if (weight > -1.0) {\n            int jointIndex = jointIndexes2[i];\n            mat4 bonetransform = skeleton[jointIndex];\n            resultVertex += bonetransform * vec4(position, 1.0) * weight;\n            resultNormal += mat3(bonetransform) * normal * weight;\n            count++;\n        } else {\n            break;\n        }\n    }\n    if (count == 0) {\n        resultVertex = vec4(position, 1.0);\n        resultNormal = normal;\n    }\n\n" + (bl ? "      vertexDistance = length((gl_ModelViewMatrix * resultVertex).xyz);\n        gl_Position = gl_ModelViewProjectionMatrix * resultVertex;\n        outNormal = resultNormal;" : "        vertexDistance = length((modelViewMatrix * resultVertex).xyz);\n        gl_Position = projectionMatrix * modelViewMatrix * resultVertex;\n        outNormal = resultNormal;") + "    if (saturation != -1.0) {\n        float hue = mod(length(gl_Position) + time, 1.0);\n        chroma = vec4(hsv2rgb(vec3(hue, saturation, 1.0)), 1.0);\n     } else {       chroma = vec4(1.0, 1.0, 1.0, 1.0);\n     }\n}";
    }

    public static String getFragmentShader() {
        return "#version 150\n\n#define MINECRAFT_LIGHT_POWER   (0.2)\n#define MINECRAFT_AMBIENT_LIGHT (0.8)\n\nin vec3 outNormal;\nin vec2 outTexCoord;\nin float vertexDistance;\nin vec4 chroma;\n\nout vec4 fragColor;\n\nuniform sampler2D textureSampler;\nuniform sampler2D lightSampler;\nuniform vec3 lightDirection0;\nuniform vec3 lightDirection1;\nuniform ivec2 lightMapCoords;\nuniform bool enchantOverlay;\nuniform vec2 enchantOffsets;\nuniform vec4 enchantColor;\nuniform bool previewMode;\nuniform bool colorize;\nuniform vec4 color;\nuniform float fogStart;\nuniform float fogEnd;\nuniform vec4 fogColor;\n" + (C05125_db.getInstance().fr().is1_17AndUp() ? "\n" : "uniform float fogDensity;\nuniform int fogType;\n") + "\n" + (C05125_db.getInstance().fr().is1_17AndUp() ? C03368_aNC.bHd() : C03368_aNC.bHc()) + "\nvec4 minecraft_sample_lightmap(sampler2D lightMap, ivec2 uv) {\n    return texture(lightMap, clamp(uv / 256.0, vec2(0.5 / 16.0), vec2(15.5 / 16.0)));\n}\n\nvec4 minecraft_mix_light(vec3 lightDir0, vec3 lightDir1, vec3 normal, vec4 color) {\n    lightDir0 = normalize(lightDir0);\n    lightDir1 = normalize(lightDir1);\n    float light0 = max(0.0, dot(lightDir0, normal));\n    float light1 = max(0.0, dot(lightDir1, normal));\n    float lightAccum = min(1.0, (light0 + light1) * MINECRAFT_LIGHT_POWER + MINECRAFT_AMBIENT_LIGHT);\n    return vec4(color.rgb * lightAccum, color.a);\n}\n\nvoid main()\n{\n    vec4 c = enchantOverlay ? texture(textureSampler, (outTexCoord + enchantOffsets)) : texture(textureSampler, outTexCoord);\n\n    if (c.a < 0.1) {\n        discard;\n    }\n\n    if (enchantOverlay) {\n        vec4 color = c * enchantColor;\n        fragColor = color;\n" + (C05125_db.getInstance().fr().is1_17AndUp() ? " fragColor = " + C03368_aNC.ao("fragColor", "vertexDistance") : "  fragColor = " + C03368_aNC.an("fragColor", "vertexDistance")) + "    } else {\n        if (colorize) {\n            c *= color;\n        }\n\n        if (!previewMode) {\n            vec4 lightMapColor = minecraft_sample_lightmap(lightSampler, lightMapCoords);\n            vec4 color = lightMapColor * minecraft_mix_light(lightDirection0, lightDirection1, outNormal, c);\n            fragColor = color;\n" + (C05125_db.getInstance().fr().is1_17AndUp() ? "  fragColor = " + C03368_aNC.ao("fragColor", "vertexDistance") : "  fragColor = " + C03368_aNC.an("fragColor", "vertexDistance")) + "        } else {\n            fragColor = minecraft_mix_light(vec3(-1, -1, -1), vec3(1, -1, 1), outNormal, c);\n        }\n    }\n    fragColor = fragColor * chroma;\n}";
    }

    static {
        cAE = new C06925_aK();
    }

    public static class N04063_e {
        private final int index;
        private final int cAQ;
        private final float cAR;
        private final Vector3f position;

        public N04063_e(String string) {
            String[] stringArray = string.split("\\s+");
            this.index = Integer.parseInt(stringArray[2]);
            this.cAQ = Integer.parseInt(stringArray[3]);
            this.cAR = Float.parseFloat(stringArray[4]);
            this.position = new Vector3f(Float.parseFloat(stringArray[6]), Float.parseFloat(stringArray[7]), Float.parseFloat(stringArray[8]));
        }

        public int byA() {
            return this.cAQ;
        }

        public Vector3f getPosition() {
            return this.position;
        }

        public float byB() {
            return this.cAR;
        }
    }

    public static class N04061_c {
        private final int index;
        private final Vector3i cAM;

        public N04061_c(String string) {
            String[] stringArray = string.split("\\s+");
            this.index = Integer.parseInt(stringArray[2]);
            this.cAM = new Vector3i(Integer.parseInt(stringArray[3]), Integer.parseInt(stringArray[4]), Integer.parseInt(stringArray[5]));
        }

        public int getIndex() {
            return this.index;
        }

        public Vector3i byx() {
            return this.cAM;
        }
    }

    public static class N04062_d {
        private final int index;
        private final Vector2f cAN;
        private final int cAO;
        private final int cAP;

        public N04062_d(String string) {
            String[] stringArray = string.split("\\s+");
            this.index = Integer.parseInt(stringArray[2]);
            this.cAN = new Vector2f(Float.parseFloat(stringArray[4]), Float.parseFloat(stringArray[5]));
            this.cAO = Integer.parseInt(stringArray[7]);
            this.cAP = Integer.parseInt(stringArray[8]);
        }

        public int byy() {
            return this.cAP;
        }

        public int byz() {
            return this.cAO;
        }
    }

    public static class N04060_b {
        private final String cAJ;
        private final List<N04062_d> pX;
        private final List<N04061_c> cAK;
        private final List<N04063_e> qp;
        private final List<Matrix4f> cAL = new ArrayList<Matrix4f>();

        public N04060_b(String string, List<N04062_d> list, List<N04061_c> list2, List<N04063_e> list3) {
            this.cAJ = string;
            this.pX = list;
            this.cAK = list2;
            this.qp = list3;
        }

        public int bys() {
            return this.pX.size();
        }

        public List<N04062_d> byt() {
            return this.pX;
        }

        public List<N04063_e> byu() {
            return this.qp;
        }

        public List<Matrix4f> byv() {
            return this.cAL;
        }

        public List<N04061_c> byw() {
            return this.cAK;
        }

        public void aM(List<N04059_a> list) {
            for (N04059_a n04059_a : list) {
                Matrix4f matrix4f = new Matrix4f().translate((Vector3fc)n04059_a.getPosition());
                Matrix4f matrix4f2 = new Matrix4f().rotation((Quaternionfc)n04059_a.byr());
                Matrix4f matrix4f3 = matrix4f.mul((Matrix4fc)matrix4f2).invert();
                this.cAL.add(matrix4f3);
            }
        }
    }

    public static class N04059_a {
        private final String pz;
        private final int cAs;
        private final Vector3f position;
        private final Quaternionf cAI;

        public N04059_a(String string) {
            String[] stringArray = string.split("\\s+");
            this.pz = stringArray[1].replace("\"", "");
            this.cAs = Integer.parseInt(stringArray[2]);
            this.position = new Vector3f(Float.parseFloat(stringArray[4]), Float.parseFloat(stringArray[5]), Float.parseFloat(stringArray[6]));
            float f2 = 1.0f - Float.parseFloat(stringArray[9]) * Float.parseFloat(stringArray[9]) - Float.parseFloat(stringArray[10]) * Float.parseFloat(stringArray[10]) - Float.parseFloat(stringArray[11]) * Float.parseFloat(stringArray[11]);
            f2 = f2 < 0.0f ? 0.0f : (float)(-Math.sqrt(f2));
            this.cAI = new Quaternionf(Float.parseFloat(stringArray[9]), Float.parseFloat(stringArray[10]), Float.parseFloat(stringArray[11]), f2);
        }

        public Vector3f getPosition() {
            return this.position;
        }

        public Quaternionf byr() {
            return this.cAI;
        }
    }
}

