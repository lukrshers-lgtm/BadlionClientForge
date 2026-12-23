/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 */
package net.badlion.a;

import net.badlion.a.C01788_JN;
import net.badlion.a.C02130_Pl;
import net.badlion.a.C02131_Pm;
import net.badlion.a.C02139_Pu;
import net.badlion.a.C05125_db;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public class C01795_JU
extends C01788_JN {
    private static final String anb = C01788_JN.anq + "\n" + C01788_JN.anu + "\n" + C01788_JN.ant + "vec2 fragmentUv;\nuniform vec2 iResolution;\nuniform float time;\nuniform float GRID_SIZE;\nuniform float FOG;\nuniform vec3 COLOR;\nuniform float SPEED;uniform bool PAUSED;\nfloat circle(vec2 uv, float r){\n\treturn 1.0-smoothstep(r-(r*0.01), r+(r*0.01), dot(uv,uv)*4.0);\n}\nfloat grid(vec2 uv)\n{\n    uv.y = 3.0 / (abs(uv.y) + 0.2);\n    uv.x *= uv.y * 1.0;\n    vec2 size = vec2(uv.y, uv.y * uv.y * 0.3) * 0.005;if (!PAUSED) {\n\n    uv += vec2(0.0, -time * SPEED);\n}\n    uv = abs(fract(uv * GRID_SIZE) - 0.5);\n    vec2 lines = smoothstep(size, vec2(0.0), uv);\n    lines += smoothstep(size, vec2(0.0), uv);\n    lines += circle(uv, 0.06);\n    return clamp(lines.x + lines.y, 0.0, 1.0);\n}\nvoid main()\n{\n    vec4 fragColor = vec4(0.0);\n    vec2 uv = fragmentUv - 0.5;\n    uv.x *= iResolution.x / iResolution.y;\n    float fog = 1.0 - smoothstep(FOG, 0.0, abs(uv.y));\n    float vignette = smoothstep(1.1, 0.65, length(uv));\n    fragColor = vec4(mix(fragColor.rgb, COLOR, grid(uv)), 1.0);\n    fragColor *= fog;\n" + C01788_JN.anv + " = fragColor;\n}";
    private float anO = 2.1f;
    private float anS = 0.4f;
    private float pv = 0.5f;
    private final Vector3f anK = new Vector3f(0.0f, 0.48235294f, 0.92156863f);
    private boolean cx = false;

    public C01795_JU() {
        super(anb);
    }

    @Override
    protected void JW() {
        this.a(new C02131_Pm("GRID_SIZE"));
        this.a(new C02131_Pm("FOG"));
        this.a(new C02131_Pm("SPEED"));
        this.a(new C02139_Pu("COLOR"));
        this.a(new C02131_Pm("time"));
        this.a(new C02130_Pl("PAUSED"));
    }

    @Override
    protected void updateUniforms() {
        this.dr("time").r(Float.valueOf((float)C05125_db.getInstance().eW().bAq()));
        this.dr("GRID_SIZE").r(Float.valueOf(this.anO));
        this.dr("FOG").r(Float.valueOf(this.anS));
        this.dr("SPEED").r(Float.valueOf(this.pv));
        this.dr("COLOR").r(this.anK);
        this.dr("PAUSED").r(this.cx);
    }

    public void bh(float f2) {
        this.anO = f2;
    }

    public void bm(float f2) {
        this.anS = f2;
    }

    public void bn(float f2) {
        this.pv = f2;
    }

    public void a(Vector3f vector3f) {
        this.anK.set((Vector3fc)vector3f);
    }

    public void cT(boolean bl) {
        this.cx = bl;
    }
}

