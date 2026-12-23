/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02476_WM;
import net.minecraft.client.shader.Shader;

public class C03565_aQo
implements C02476_WM {
    private Shader cXe;

    public C03565_aQo(Shader shader) {
        this.cXe = shader;
    }

    @Override
    public String getProgramFilename() {
        return this.cXe.getShaderManager().getProgramFilename();
    }

    @Override
    public boolean ew(String string) {
        return this.cXe.getShaderManager().getShaderUniform(string) != null;
    }

    @Override
    public void a(String string, float f2, float f3, float f4) {
        this.cXe.getShaderManager().getShaderUniform(string).set(f2, f3, f4);
    }

    @Override
    public void c(String string, float f2, float f3) {
        this.cXe.getShaderManager().getShaderUniform(string).set(f2, f3);
    }

    @Override
    public void d(String string, float f2) {
        this.cXe.getShaderManager().getShaderUniform(string).set(f2);
    }
}

