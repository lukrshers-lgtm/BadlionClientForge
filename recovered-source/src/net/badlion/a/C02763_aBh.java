/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03368_aNC;
import net.badlion.a.C05125_db;

public final class C02763_aBh {
    public static String C(boolean bl) {
        if (bl) {
            return C02763_aBh.bpL();
        }
        return C02763_aBh.bpJ();
    }

    public static String D(boolean bl) {
        if (bl) {
            return C02763_aBh.bpM();
        }
        return C02763_aBh.bpK();
    }

    public static String bpJ() {
        return "#version 120\n" + C03368_aNC.bHj() + "\nvarying vec4 vertexColor;\nuniform mat4 projectionMatrix;\nuniform mat4 modelViewMatrix;\nuniform sampler2D lightTexture;\nuniform vec2 lightCoords;\nuniform vec3 lightDirection0;\nuniform vec3 lightDirection1;\nuniform vec4 colorModulator;\nuniform float fogStart;\nuniform float fogEnd;\nuniform vec4 fogColor;\n" + (C05125_db.getInstance().fr().is1_17AndUp() ? "\n" : "uniform float fogDensity;\nuniform int fogType;\n") + "\n" + (C05125_db.getInstance().fr().is1_17AndUp() ? C03368_aNC.bHd() : C03368_aNC.bHc()) + "\n" + C03368_aNC.bHg() + "\n" + C03368_aNC.bHf() + "\nvoid main() {\n\tgl_Position = projectionMatrix * modelViewMatrix * vec4(gl_Vertex.xyz, 1.0);\n   float vertexDistance = length((modelViewMatrix * vec4(gl_Vertex.xyz, 1.0)).xyz);\n\tvec4 color = " + C02763_aBh.c("lightDirection0", "lightDirection1", "gl_NormalMatrix * gl_Normal", "gl_Color") + "\tvec4 lightColor = texture2D(lightTexture, (lightCoords + vec2(8.0)) / 256.0);\n\tcolor = vec4(colorModulator.rgb * colorModulator.a + color.rgb * (1 - colorModulator.a), color.a);\n\tvertexColor = color * lightColor;\n" + (C05125_db.getInstance().fr().is1_17AndUp() ? " vertexColor = " + C03368_aNC.ao("vertexColor", "vertexDistance") : "  vertexColor = " + C03368_aNC.an("vertexColor", "vertexDistance")) + "}";
    }

    public static String bpK() {
        return "#version 120\nvarying vec4 vertexColor;\nvoid main() {\n\tgl_FragColor = vertexColor;\n}";
    }

    public static String bpL() {
        return "#version 150 " + (C05125_db.getInstance().fr().is1_17AndUp() ? "" : "compatibility") + "\n" + C03368_aNC.bHj() + "\nin vec3 position;\nin vec4 color;\nin vec4 normal;\nout vec4 vertexColor;\nuniform mat4 projectionMatrix;\nuniform mat4 modelViewMatrix;\nuniform sampler2D lightTexture;\nuniform vec2 lightCoords;\nuniform vec3 lightDirection0;\nuniform vec3 lightDirection1;\nuniform vec4 colorModulator;\nuniform float fogStart;\nuniform float fogEnd;\nuniform vec4 fogColor;\n" + (C05125_db.getInstance().fr().is1_17AndUp() ? "\n" : "uniform float fogDensity;\nuniform int fogType;\n") + "\n" + (C05125_db.getInstance().fr().is1_17AndUp() ? C03368_aNC.bHd() : C03368_aNC.bHc()) + "\n" + C03368_aNC.bHg() + "\n" + (C05125_db.getInstance().fr().is1_17AndUp() ? "" : C03368_aNC.bHf() + "\n") + "void main() {\n\tgl_Position = projectionMatrix * modelViewMatrix * vec4(position.xyz, 1.0);\n   float vertexDistance = length((modelViewMatrix * vec4(position.xyz, 1.0)).xyz);\n\tvec4 color = " + C02763_aBh.c("lightDirection0", "lightDirection1", "normalize(transpose(inverse(mat3(modelViewMatrix))) * normal.xyz)", "color") + "\tvec4 lightColor = texelFetch(lightTexture, ivec2(lightCoords / 16.0), 0);\n\tcolor = vec4(colorModulator.rgb * colorModulator.a + color.rgb * (1 - colorModulator.a), color.a);\n\tvertexColor = color * lightColor;\n" + (C05125_db.getInstance().fr().is1_17AndUp() ? " vertexColor = " + C03368_aNC.ao("vertexColor", "vertexDistance") : "  vertexColor = " + C03368_aNC.an("vertexColor", "vertexDistance")) + "}";
    }

    public static String bpM() {
        return "#version 150\nin vec4 vertexColor;\nout vec4 fragColor;\nvoid main() {\n\tfragColor = vertexColor;\n}";
    }

    private static String c(String string, String string2, String string3, String string4) {
        if (C05125_db.getInstance().fr().is1_17AndUp()) {
            return C03368_aNC.d(string, string2, string3, string4);
        }
        return C03368_aNC.aq(string3, string4);
    }
}

