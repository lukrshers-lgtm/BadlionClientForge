/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.AxisAngle4f
 *  org.joml.Matrix4f
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 *  org.joml.Vector4f
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL13
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import java.nio.IntBuffer;
import java.util.Properties;
import net.badlion.a.C02524_XH;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.hooks.C06407_o;
import org.joml.AxisAngle4f;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector4f;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;

public class C02127_Pi {
    private static final int aFp = 86400;
    private static final int aFq = 24000;
    private static final double aFr = -0.25;
    private String source;
    private boolean fade;
    private double aFs;
    private double aFt;
    private double aFu;
    private String aFv;
    private boolean aFw;
    private float pv;
    private Vector3f aFx;
    private int aaS = -1;

    public C02127_Pi(String string, String string2, Properties properties) {
        int n;
        this.source = properties.getProperty("source", "./" + string2 + ".png").replace("./", string + "/");
        this.fade = Boolean.parseBoolean(properties.getProperty("fade", "true"));
        int n2 = this.a(properties, "startFadeIn");
        int n3 = this.a(properties, "endFadeOut");
        for (n = this.a(properties, "endFadeIn"); n <= n2; n += 86400) {
        }
        while (n3 <= n) {
            n3 += 86400;
        }
        if (n3 - n2 >= 86400) {
            throw new IllegalStateException("Fade times must fall within a 24 hour period");
        }
        this.aFv = properties.getProperty("blend", "add");
        this.aFw = Boolean.parseBoolean(properties.getProperty("rotate", "true"));
        this.pv = Float.parseFloat(properties.getProperty("speed", "1.0"));
        this.aFx = this.ds(properties.getProperty("axis", "0.0 0.0 1.0"));
        double d2 = this.a(n2, 86400, -0.25);
        double d3 = this.a(n, 86400, -0.25);
        double d4 = this.a(n3, 86400, -0.25);
        double d5 = Math.cos(d2) * Math.sin(d3) + Math.cos(d4) * Math.sin(d2) + Math.cos(d3) * Math.sin(d4) - Math.cos(d2) * Math.sin(d4) - Math.cos(d3) * Math.sin(d2) - Math.cos(d4) * Math.sin(d3);
        if (d5 == 0.0) {
            throw new IllegalStateException("Determinant of 0 between fade phases!");
        }
        this.aFs = (Math.sin(d4) - Math.sin(d2)) / d5;
        this.aFt = (Math.cos(d2) - Math.cos(d4)) / d5;
        this.aFu = (Math.cos(d4) * Math.sin(d2) - Math.cos(d2) * Math.sin(d4)) / d5;
    }

    private int a(Properties properties, String string) {
        String string2 = properties.getProperty(string, "").trim();
        if ("".equals(string2)) {
            throw new IllegalArgumentException(String.format("Missing value for %s", string));
        }
        String[] stringArray = string2.split(":");
        if (stringArray.length >= 2) {
            try {
                int n = Integer.parseInt(stringArray[0].trim());
                int n2 = Integer.parseInt(stringArray[1].trim());
                int n3 = stringArray.length >= 3 ? Integer.parseInt(stringArray[2].trim()) : 0;
                return (3600 * n + 60 * n2 + n3) % 86400;
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }
        throw new IllegalArgumentException(String.format("Invalid %s time %s", string, string2));
    }

    private Vector3f ds(String string) {
        float[] fArray = new float[3];
        int n = 0;
        for (String string2 : string.split(" ")) {
            fArray[n++] = Float.parseFloat(string2);
        }
        return new Vector3f(fArray[0], fArray[1], fArray[2]);
    }

    private double a(double d2, int n, double d3) {
        return Math.PI * 2 * (d2 / (double)n + d3);
    }

    private double n(double d2) {
        return this.aFs * Math.cos(d2) + this.aFt * Math.sin(d2) + this.aFu;
    }

    private float b(double d2, float f2) {
        float f3 = f2;
        if (this.fade) {
            double d3 = this.a(d2, 24000, 0.0);
            f3 *= (float)this.n(d3);
        }
        return C02524_XH.v(f3, 0.0f, 1.0f);
    }

    private void SG() {
        switch (this.aFv) {
            case "add": {
                C05125_db.iW.adT();
                C05125_db.iW.aea();
                C05125_db.iW.aW(770, 1);
                break;
            }
            case "subtract": {
                C05125_db.iW.adT();
                C05125_db.iW.aea();
                C05125_db.iW.aW(775, 0);
                break;
            }
            case "multiply": {
                C05125_db.iW.adT();
                C05125_db.iW.aea();
                C05125_db.iW.aW(774, 771);
                break;
            }
            case "dodge": {
                C05125_db.iW.adT();
                C05125_db.iW.aea();
                C05125_db.iW.aW(1, 1);
                break;
            }
            case "burn": {
                C05125_db.iW.adT();
                C05125_db.iW.aea();
                C05125_db.iW.aW(0, 769);
                break;
            }
            case "screen": {
                C05125_db.iW.adT();
                C05125_db.iW.aea();
                C05125_db.iW.aW(1, 769);
                break;
            }
            case "replace": {
                C05125_db.iW.adU();
                C05125_db.iW.aeb();
                break;
            }
        }
    }

    public void h(BufferedImage bufferedImage) {
        int n;
        if (this.aaS != -1) {
            GL11.glDeleteTextures((int)this.aaS);
            this.aaS = -1;
        }
        this.aaS = GL11.glGenTextures();
        GL13.glActiveTexture((int)33984);
        GL11.glBindTexture((int)34067, (int)this.aaS);
        int[] nArray = C06407_o.getPixelData(bufferedImage);
        int n2 = 3;
        int n3 = 2;
        int n4 = bufferedImage.getWidth() / n2;
        int n5 = bufferedImage.getHeight() / n3;
        n4 = n = Math.min(n4, n5);
        n5 = n;
        IntBuffer intBuffer = BufferUtils.createIntBuffer((int)(n4 * n5 * 4));
        int[] nArray2 = new int[]{34072, 34071, 34074, 34069, 34073, 34070};
        GL11.glPixelStorei((int)3316, (int)0);
        GL11.glPixelStorei((int)3315, (int)0);
        GL11.glPixelStorei((int)3317, (int)1);
        GL11.glPixelStorei((int)3314, (int)0);
        int n6 = 0;
        for (int i = 0; i < n3; ++i) {
            for (int j = 0; j < n2; ++j) {
                int n7 = j * n4;
                int n8 = i * n5;
                intBuffer.clear();
                for (int k = n8; k < n8 + n5; ++k) {
                    for (int i2 = n7 + n4 - 1; i2 >= n7; --i2) {
                        int n9 = nArray[k * bufferedImage.getWidth() + i2];
                        intBuffer.put(n9);
                    }
                }
                intBuffer.flip();
                GL11.glTexImage2D((int)nArray2[n6], (int)0, (int)32856, (int)n4, (int)n5, (int)0, (int)32993, (int)33639, (IntBuffer)intBuffer);
                ++n6;
            }
        }
        GL11.glTexParameteri((int)34067, (int)10240, (int)9728);
        GL11.glTexParameteri((int)34067, (int)10241, (int)9728);
        GL11.glTexParameteri((int)34067, (int)10242, (int)10496);
        GL11.glTexParameteri((int)34067, (int)10243, (int)10496);
        GL11.glBindTexture((int)34067, (int)0);
    }

    public Vector4f c(double d2, float f2) {
        float f3 = this.b(d2, f2);
        Vector4f vector4f = this.aFv.equals("add") || this.aFv.equals("replace") ? new Vector4f(1.0f, 1.0f, 1.0f, f3) : (this.aFv.equals("multiply") ? new Vector4f(f3, f3, f3, f3) : new Vector4f(f3, f3, f3, 1.0f));
        return vector4f;
    }

    public void a(Matrix4f matrix4f, float f2) {
        if (this.aFw) {
            Vector3f vector3f = this.aFx.normalize(new Vector3f());
            matrix4f.rotate(new AxisAngle4f(f2 * this.pv, (Vector3fc)vector3f));
        }
        this.SG();
        if (this.aaS != -1) {
            GL11.glBindTexture((int)34067, (int)this.aaS);
        }
    }

    public void finish() {
        if (this.aaS != -1) {
            GL11.glBindTexture((int)34067, (int)0);
        }
    }

    public int Da() {
        return this.aaS;
    }

    public String getSource() {
        return this.source;
    }
}

