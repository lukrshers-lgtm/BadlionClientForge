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

public class C04825_awt {
    private static C02055_OP Vx;

    private static String bkh() {
        return "#version " + C03368_aNC.VERSION + "\n\n" + C03368_aNC.cHd + "vec2 pos;\n\n" + C03368_aNC.cTm + "vec2 uv;\n\nvoid main() {\n\tgl_Position = vec4(pos.x, pos.y, 0.0, 1.0);\n\tuv = (pos + 1.0) / 2.0;\n}\n";
    }

    private static String bki() {
        return "#version " + C03368_aNC.VERSION + "\n\nuniform sampler2D baseTexture;\nuniform sampler2D newTexture;\n\n" + (C03368_aNC.cTk ? "out vec4 fragColor;\n" : "") + C03368_aNC.cTl + "vec2 uv;\n\nvoid main() {\n\tvec4 baseColor = " + C03368_aNC.anw + "(baseTexture, uv);\n\tvec4 newColor = " + C03368_aNC.anw + "(newTexture, uv);\n\tif (all(equal(baseColor, newColor))) {\n" + (C03368_aNC.cTk ? "fragColor" : "gl_FragColor") + "= vec4(0.0);\n\t} else {\n" + (C03368_aNC.cTk ? "fragColor" : "gl_FragColor") + "= newColor;\n\t}\n}\n";
    }

    public static C02055_OP bkj() {
        if (Vx == null) {
            Vx = new C02055_OP(C04825_awt.bkh(), C04825_awt.bki(), Collections.singletonList("pos"));
            Vx.dp("baseTexture");
            Vx.dp("newTexture");
            Vx.enable();
            GL20.glUniform1i((int)Vx.dq("baseTexture"), (int)5);
            GL20.glUniform1i((int)Vx.dq("newTexture"), (int)6);
            Vx.disable();
        }
        return Vx;
    }
}

