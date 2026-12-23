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

public class C01794_JT
extends C01788_JN {
    private static final String anJ = "" + C01788_JN.anq + "\n" + C01788_JN.anu + "\n" + C01788_JN.ant + "vec2 fragmentUv;\n\nuniform vec2 iResolution;\nuniform float time;\nuniform vec3 fillColor;\nuniform vec3 lineColor;\nuniform float gridSize;\nuniform float fov;\nuniform float animationSpeed;\nuniform float tilt;\nuniform float lineThickness;\n\nvec4 projectGrid (vec4 fragCoord) {\n    vec2 uv = fragmentUv - 0.5;\n    uv.x *= iResolution.x / iResolution.y;\n    float x = uv.x;\n    float y = uv.y;\n    y = abs(y) + tilt;\n    float z = fov / y;\n    x *= z;\n    z += time * animationSpeed;\n    float xGrid = (mod(x * 0.75, gridSize));\n    float yGrid = (mod(z * 0.75, gridSize));\n    xGrid = min(xGrid, gridSize - xGrid) * (1.0 / lineThickness);\n    yGrid = min(yGrid, gridSize - yGrid) * (1.0 / lineThickness);\n    float pixelBrightness = min(xGrid, yGrid);\n    pixelBrightness = 1.0 - clamp(pixelBrightness, 0.0, 1.0);\n    return pixelBrightness == 0.0 ? vec4(fillColor, 1.0) : vec4(lineColor * pixelBrightness, 1.0);\n}\n\nvoid main() {\n    vec4 fragColor = vec4(0);\n    fragColor += projectGrid(gl_FragCoord + vec4(0, 0, 0, 0));\n    //fragColor += projectGrid(gl_FragCoord + vec4(-0.5, -0.5, 0, 0));\n    //fragColor += projectGrid(gl_FragCoord + vec4(-0.5, 0, 0, 0));\n    //fragColor += projectGrid(gl_FragCoord + vec4(0, -0.5, 0, 0));\n    //fragColor /= 4.0;\n    float fog = 1.0 - smoothstep(0.5, 0.0, abs(fragmentUv.y - 0.5));\n    fog *= fog;\n    fog *= fog;\n    fragColor *= fog;\n    float vignette  = 1.0 - length(fragmentUv - 0.5);\n    vignette *= vignette;\n    vignette *= 3.8;\n    fragColor.rgb *= vignette;\n    fragColor.rgb *= 1.5;\n    fragColor.a = 1.0;\n" + C01788_JN.anv + " = fragColor;\n}";
    private final Vector3f anM = new Vector3f(0.0f, 0.01f, 0.1f);
    private final Vector3f anN = new Vector3f(0.5f, 0.7f, 1.0f);
    private float anO = 16.0f;
    private float anP = 32.0f;
    private float anQ = -16.0f;
    private float anR = 0.0f;
    private float abL = 1.0f;

    public C01794_JT() {
        super(anJ);
    }

    @Override
    protected void JW() {
        this.a(new C02131_Pm("time"));
        this.a(new C02139_Pu("fillColor"));
        this.a(new C02139_Pu("lineColor"));
        this.a(new C02131_Pm("gridSize"));
        this.a(new C02131_Pm("fov"));
        this.a(new C02131_Pm("animationSpeed"));
        this.a(new C02131_Pm("tilt"));
        this.a(new C02131_Pm("lineThickness"));
    }

    @Override
    protected void updateUniforms() {
        this.dr("time").r(Float.valueOf((float)C05125_db.getInstance().eW().bAq()));
        this.dr("fillColor").r(this.anM);
        this.dr("lineColor").r(this.anN);
        this.dr("gridSize").r(Float.valueOf(this.anO));
        this.dr("fov").r(Float.valueOf(this.anP));
        this.dr("animationSpeed").r(Float.valueOf(this.anQ));
        this.dr("tilt").r(Float.valueOf(this.anR));
        this.dr("lineThickness").r(Float.valueOf(this.abL));
    }

    public void i(float f2, float f3, float f4) {
        this.anM.set(f2, f3, f4);
    }

    public void j(float f2, float f3, float f4) {
        this.anN.set(f2, f3, f4);
    }

    public void bh(float f2) {
        this.anO = f2;
    }

    public void bi(float f2) {
        this.anP = f2;
    }

    public void bj(float f2) {
        this.anQ = f2;
    }

    public void bk(float f2) {
        this.anR = f2;
    }

    public void bl(float f2) {
        this.abL = f2;
    }
}

