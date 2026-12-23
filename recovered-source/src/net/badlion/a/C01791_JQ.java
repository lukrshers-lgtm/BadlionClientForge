/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3f
 */
package net.badlion.a;

import net.badlion.a.C01788_JN;
import net.badlion.a.C02131_Pm;
import net.badlion.a.C02139_Pu;
import net.badlion.a.C05125_db;
import org.joml.Vector3f;

public class C01791_JQ
extends C01788_JN {
    private static final String anJ = C01788_JN.anq + "\n" + C01788_JN.anu + "\n" + C01788_JN.ant + "vec2 fragmentUv;\nuniform vec2 iResolution;\nuniform float time;\nuniform float pulseSpeed;\nuniform float radius;\nuniform vec3 color;\n\nvoid main() {\n    vec2 uv = fragmentUv;\n    vec4 fragColor = vec4(0.0);\n    float aspect = iResolution.x / iResolution.y;\n    float col = smoothstep(0.0, radius, uv.x * aspect);\n    col *= smoothstep(0.0, radius, uv.y);\n    col *= smoothstep(0.0, radius, (1.0 - uv.x) * aspect);\n    col *= smoothstep(0.0, radius, 1.0 - uv.y);\n    col = min(1.0 - col, col);\n    col *= 1.4;\n    float progress = 0.5 + (1.0 + sin(time * pulseSpeed)) / 2.0;\n    col *= progress;\n    fragColor = vec4(color, min(1.0, col));\n" + C01788_JN.anv + " = fragColor;\n}";
    private float amh = 5.0f;
    private float radius = 30.0f;
    private final Vector3f anK = new Vector3f(1.0f, 1.0f, 1.0f);

    public C01791_JQ() {
        super(anJ);
    }

    @Override
    public void r(float f2, float f3, float f4, float f5) {
        float f6 = this.radius / 1.8f;
        super.r(f2 - f6, f3 - f6, f4 + f6 * 2.0f, f5 + f6 * 2.0f);
    }

    @Override
    protected void JW() {
        this.a(new C02131_Pm("time"));
        this.a(new C02131_Pm("pulseSpeed"));
        this.a(new C02131_Pm("radius"));
        this.a(new C02139_Pu("color"));
    }

    @Override
    protected void updateUniforms() {
        this.dr("time").r(Float.valueOf((float)C05125_db.getInstance().eW().bAq()));
        this.dr("pulseSpeed").r(Float.valueOf(this.amh));
        this.dr("radius").r(Float.valueOf(this.radius / this.JY()));
        this.dr("color").r(this.anK);
    }

    public void bf(float f2) {
        this.amh = f2;
    }

    public void setColor(float f2, float f3, float f4) {
        this.anK.set(f2, f3, f4);
    }

    public void a(Vector3f vector3f) {
        this.anK.set(vector3f.x, vector3f.y, vector3f.z);
    }

    public void bg(float f2) {
        this.radius = f2;
    }
}

