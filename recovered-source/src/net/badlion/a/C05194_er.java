/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.SystemUtils
 *  org.lwjgl.opengl.GL20
 */
package net.badlion.a;

import net.badlion.a.C02055_OP;
import net.badlion.a.C02428_VR;
import net.badlion.a.C03368_aNC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05189_em;
import net.badlion.a.C05193_eq;
import net.badlion.clientcommon.util.C06920_aF;
import org.apache.commons.lang3.SystemUtils;
import org.lwjgl.opengl.GL20;

public class C05194_er {
    private final C02055_OP dS;

    public C05194_er() {
        boolean bl = !SystemUtils.IS_OS_MAC_OSX || C05125_db.getInstance().fr().is1_17AndUp();
        boolean bl2 = C05125_db.iW.aeD() && bl;
        this.dS = new C02055_OP(this.C(bl2), this.D(bl2), false, false);
        int n = this.dS.getProgram();
        GL20.glBindAttribLocation((int)n, (int)0, (CharSequence)"position");
        GL20.glBindAttribLocation((int)n, (int)1, (CharSequence)"normal");
        GL20.glBindAttribLocation((int)n, (int)2, (CharSequence)"texCoord");
        GL20.glBindAttribLocation((int)n, (int)3, (CharSequence)"jointIndices");
        GL20.glBindAttribLocation((int)n, (int)4, (CharSequence)"jointWeights");
        this.dS.RF();
        this.dS.dp("projectionMatrix");
        this.dS.dp("modelViewMatrix");
        this.dS.dp("jointMatrix");
        this.dS.dp("FogStart");
        this.dS.dp("FogEnd");
        this.dS.dp("FogColor");
        this.dS.dp("lightDirection0");
        this.dS.dp("lightDirection1");
        this.dS.dp("lightMapCoords");
        this.dS.dp("enchantOverlay");
        this.dS.dp("enchantOffsets");
        this.dS.dp("ArmorColor");
        this.dS.dp("HasOverlay");
        this.dS.dp("textureSampler");
        this.dS.dp("lightSampler");
        this.dS.dp("OverlayTexture");
        this.dS.enable();
        GL20.glUniform1i((int)this.dS.dq("textureSampler"), (int)0);
        GL20.glUniform1i((int)this.dS.dq("lightSampler"), (int)1);
        GL20.glUniform1i((int)this.dS.dq("OverlayTexture"), (int)4);
        this.dS.disable();
    }

    public void a(C05193_eq c05193_eq, C05189_em c05189_em) {
        int n;
        c05189_em.pg.clear();
        for (n = 0; n < c05189_em.pc.pH.length; ++n) {
            c05189_em.pc.pH[n].get(n * 16, c05189_em.pg);
        }
        C06920_aF.matrixToBuffer(5889);
        C05125_db.jh.glUniformMatrix4(this.dS.dq("projectionMatrix"), false, C06920_aF.getMatrixBuffer(5889));
        C06920_aF.matrixToBuffer(5888);
        C05125_db.jh.glUniformMatrix4(this.dS.dq("modelViewMatrix"), false, C06920_aF.getMatrixBuffer(5888));
        C05125_db.jh.glUniformMatrix4(this.dS.dq("jointMatrix"), false, c05189_em.pg);
        GL20.glUniform1f((int)this.dS.dq("FogStart"), (float)(C02428_VR.adD() ? C05125_db.iW.aef() : 20000.0f));
        GL20.glUniform1f((int)this.dS.dq("FogEnd"), (float)C05125_db.iW.aeg());
        GL20.glUniform4f((int)this.dS.dq("FogColor"), (float)C02428_VR.adE(), (float)C02428_VR.adF(), (float)C02428_VR.adG(), (float)C02428_VR.adH());
        GL20.glUniform3f((int)this.dS.dq("lightDirection0"), (float)C06920_aF.cGa.x, (float)C06920_aF.cGa.y, (float)C06920_aF.cGa.z);
        GL20.glUniform3f((int)this.dS.dq("lightDirection1"), (float)C06920_aF.cGb.x, (float)C06920_aF.cGb.y, (float)C06920_aF.cGb.z);
        GL20.glUniform2i((int)this.dS.dq("lightMapCoords"), (int)C06920_aF.cGe.x, (int)C06920_aF.cGe.y);
        GL20.glUniform1i((int)this.dS.dq("HasOverlay"), (int)(c05193_eq != null && c05193_eq.po == null ? 0 : 1));
        if (c05193_eq != null) {
            n = c05193_eq.color;
            float f2 = (float)(n >> 16 & 0xFF) / 255.0f;
            float f3 = (float)(n >> 8 & 0xFF) / 255.0f;
            float f4 = (float)(n & 0xFF) / 255.0f;
            GL20.glUniform4f((int)this.dS.dq("ArmorColor"), (float)f2, (float)f3, (float)f4, (float)c05193_eq.alpha);
            GL20.glUniform1i((int)this.dS.dq("enchantOverlay"), (int)(c05193_eq.pq ? 1 : 0));
            GL20.glUniform2f((int)this.dS.dq("enchantOffsets"), (float)c05193_eq.cH, (float)c05193_eq.cI);
        } else {
            GL20.glUniform1i((int)this.dS.dq("enchantOverlay"), (int)0);
            GL20.glUniform2f((int)this.dS.dq("enchantOffsets"), (float)0.0f, (float)0.0f);
        }
    }

    public C02055_OP getShaderProgram() {
        return this.dS;
    }

    private String C(boolean bl) {
        return (bl ? "#version 150\n" : "#version 120\n") + "const int MAX_JOINTS = 20;\nconst int MAX_WEIGHTS = 4;\n\n" + (bl ? "in" : "attribute") + " vec4 position;\n" + (bl ? "in" : "attribute") + " vec3 normal;\n" + (bl ? "in" : "attribute") + " vec2 texCoord;\n" + (bl ? "in" : "attribute") + " vec4 jointIndices;\n" + (bl ? "in" : "attribute") + " vec4 jointWeights;\n\n" + (bl ? "out" : "varying") + " vec3 outNormal;\n" + (bl ? "out" : "varying") + " vec2 outTexCoord;\n" + (bl ? "out" : "varying") + " float vertexDistance;\n\nuniform mat4 projectionMatrix;\nuniform mat4 modelViewMatrix;\nuniform mat4 jointMatrix[MAX_JOINTS];\n\n" + (!bl ? C03368_aNC.bHi() : "") + "\n\nvoid main()\n{\n\n    vec4 resultVertex = vec4(0.0);\n    vec3 resultNormal = vec3(0.0);\n\n    int count = 0;\n\n    for (int w = 0; w < MAX_WEIGHTS; w++)\n    {\n        float weight = jointWeights[w];\n\n        if (weight > 0)\n        {\n            int index = int(jointIndices[w]);\n            mat4 matrix = jointMatrix[index];\n            resultVertex += matrix * vec4(position.xyz, 1.0) * weight;\n\n            resultNormal += mat3(matrix) * normal * weight;\n            count++;\n        }\n    }\n\n    if (count == 0) {\n        resultVertex = vec4(position.xyz, 1.0);\n        resultNormal = normal;\n    }\n\n    outNormal = transpose(inverse(mat3(modelViewMatrix))) * resultNormal;\n    outTexCoord = texCoord;\n    vertexDistance = length((modelViewMatrix * position).xyz);\n\n    gl_Position = projectionMatrix * modelViewMatrix * resultVertex;\n}";
    }

    private String D(boolean bl) {
        return (bl ? "#version 150\n" : "#version 120\n") + "\n#define MINECRAFT_LIGHT_POWER   (0.6)\n#define MINECRAFT_AMBIENT_LIGHT (0.4)\n\n" + (bl ? "in" : "varying") + " vec3 outNormal;\n" + (bl ? "in" : "varying") + " vec2 outTexCoord;\n" + (bl ? "in" : "varying") + " float vertexDistance;\n\n" + (bl ? "out vec4 fragColor;\n" : "\n") + "\nuniform sampler2D textureSampler;\nuniform sampler2D lightSampler;\nuniform vec3 lightDirection0;\nuniform vec3 lightDirection1;\nuniform ivec2 lightMapCoords;\nuniform bool enchantOverlay;\nuniform vec2 enchantOffsets;\nuniform float FogStart;\nuniform float FogEnd;\nuniform vec4 FogColor;\nuniform vec4 ArmorColor;\nuniform sampler2D OverlayTexture;\nuniform bool HasOverlay;\n\nvec4 linear_fog(vec4 inColor, float vertexDistance, float fogStart, float fogEnd, vec4 fogColor) {\n    if (vertexDistance <= fogStart) {\n        return inColor;\n    }\n\n    float fogValue = vertexDistance < fogEnd ? smoothstep(fogStart, fogEnd, vertexDistance) : 1.0;\n    return vec4(mix(inColor.rgb, fogColor.rgb, fogValue * fogColor.a), inColor.a);\n}\n\n\nvec4 minecraft_sample_lightmap(sampler2D lightMap, ivec2 uv) {\n    return " + (bl ? "texture" : "texture2D") + "(lightMap, clamp(uv / 256.0, vec2(0.5 / 16.0), vec2(15.5 / 16.0)));\n}\n\nvec4 minecraft_mix_light(vec3 lightDir0, vec3 lightDir1, vec3 normal, vec4 color) {\n    lightDir0 = normalize(lightDir0);\n    lightDir1 = normalize(lightDir1);\n    float light0 = max(0.0, dot(lightDir0, normal));\n    float light1 = max(0.0, dot(lightDir1, normal));\n    float lightAccum = min(1.0, (light0 + light1) * MINECRAFT_LIGHT_POWER + MINECRAFT_AMBIENT_LIGHT);\n    return vec4(color.rgb * lightAccum, color.a);\n}\n\nvoid main()\n{\n    if (enchantOverlay) {\n        vec4 color = " + (bl ? "texture" : "texture2D") + "(textureSampler, (outTexCoord + enchantOffsets) / 5.0).rgba;\n        if (color.a == 0.0) {\n            discard;\n        }\n\n        if (HasOverlay) {\n            vec4 overlayTexture = " + (bl ? "texture" : "texture2D") + "(OverlayTexture, outTexCoord);\n            color = mix(color, overlayTexture, overlayTexture.a);\n        }\n\n" + (bl ? "fragColor" : "gl_FragColor") + " = linear_fog(color, vertexDistance, FogStart, FogEnd, FogColor);\n    } else {\n        vec4 color = " + (bl ? "texture" : "texture2D") + "(textureSampler, outTexCoord).rgba * ArmorColor;\n        if (color.a == 0.0) {\n            discard;\n        }\n\n        if (HasOverlay) {\n            vec4 overlayTexture = " + (bl ? "texture" : "texture2D") + "(OverlayTexture, outTexCoord);\n            color = mix(color, overlayTexture, overlayTexture.a);\n        }\n\n        vec4 lightMapColor = minecraft_sample_lightmap(lightSampler, lightMapCoords);\n        color = lightMapColor * minecraft_mix_light(lightDirection0, lightDirection1, normalize(outNormal), color);\n" + (bl ? "fragColor" : "gl_FragColor") + " = linear_fog(color, vertexDistance, FogStart, FogEnd, FogColor);\n    }\n}";
    }
}

