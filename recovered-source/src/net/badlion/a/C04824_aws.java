/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL20
 */
package net.badlion.a;

import java.util.Collections;
import net.badlion.a.C02055_OP;
import net.badlion.a.C03368_aNC;
import org.lwjgl.opengl.GL20;

public class C04824_aws {
    private static C02055_OP Vx;

    private static String bkh() {
        return "#version " + C03368_aNC.VERSION + "\n\n" + C03368_aNC.cHd + "vec2 pos;\n\n" + C03368_aNC.cTm + "vec2 uv;\n\nvoid main() {\n\tgl_Position = vec4(pos.x, pos.y, 0.0, 1.0);\n\tuv = (pos + 1.0) / 2.0;\n}\n";
    }

    private static String bki() {
        return "#version " + C03368_aNC.VERSION + "\n\nuniform sampler2D accumulationTexture;\nuniform sampler2D entityTexture;\nuniform float dim;\n\n" + (C03368_aNC.cTk ? "out vec4 fragColor;\n" : "") + C03368_aNC.cTl + "vec2 uv;\n\nvoid main() {\n\tvec4 accumulationColor = " + C03368_aNC.anw + "(accumulationTexture, uv);\n\tvec4 entityColor = " + C03368_aNC.anw + "(entityTexture, uv);\n\tif (entityColor.a > 0.0) {\n" + (C03368_aNC.cTk ? "fragColor" : "gl_FragColor") + " = vec4(entityColor.rgb, 1.0);\n\t} else {\n" + (C03368_aNC.cTk ? "fragColor" : "gl_FragColor") + " = vec4(accumulationColor.rgb, accumulationColor.a * dim);\n\t}\n}\n";
    }

    public static C02055_OP bkj() {
        if (Vx == null) {
            C02055_OP c02055_OP = new C02055_OP(C04824_aws.bkh(), C04824_aws.bki(), Collections.singletonList("pos"));
            c02055_OP.dp("accumulationTexture");
            c02055_OP.dp("entityTexture");
            c02055_OP.dp("dim");
            c02055_OP.enable();
            GL20.glUniform1i((int)c02055_OP.dq("accumulationTexture"), (int)5);
            GL20.glUniform1i((int)c02055_OP.dq("entityTexture"), (int)6);
            c02055_OP.disable();
            Vx = c02055_OP;
        }
        return Vx;
    }
}

