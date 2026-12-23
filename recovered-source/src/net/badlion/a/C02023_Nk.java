/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL20
 */
package net.badlion.a;

import java.nio.FloatBuffer;
import net.badlion.a.C02055_OP;
import net.badlion.a.C05125_db;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL20;

public class C02023_Nk {
    private static C02023_Nk aAA;
    private final FloatBuffer aAB = BufferUtils.createFloatBuffer((int)16);
    private final FloatBuffer aAC = BufferUtils.createFloatBuffer((int)16);
    private final C02055_OP dS = new C02055_OP("blc/shaders/c/hud.glsl", "blc/shaders/c/hudf.glsl");

    public static C02023_Nk Ql() {
        if (aAA == null) {
            aAA = new C02023_Nk();
        }
        return aAA;
    }

    private C02023_Nk() {
        this.dS.dp("projectionMatrix");
        this.dS.dp("modelViewMatrix");
        this.dS.dp("defaultSampler");
    }

    private void updateUniforms() {
        C05125_db.jh.glUniformMatrix4(this.dS.dq("projectionMatrix"), false, this.aAC);
        C05125_db.jh.glUniformMatrix4(this.dS.dq("modelViewMatrix"), false, this.aAB);
        this.aAC.rewind();
        this.aAB.rewind();
        GL20.glUniform1i((int)this.dS.dq("defaultSampler"), (int)0);
    }

    public void bind() {
        this.dS.enable();
        this.updateUniforms();
    }

    public void My() {
        GL20.glUseProgram((int)C05125_db.iW.aeM());
    }

    public FloatBuffer Qm() {
        return this.aAC;
    }

    public FloatBuffer Qn() {
        return this.aAB;
    }
}

