/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL30
 */
package net.badlion.a;

import java.util.Locale;
import net.badlion.a.C03335_aMW;
import net.badlion.a.C03402_aNk;
import net.badlion.a.C03415_aNx;
import net.badlion.a.C04963_azY;
import net.badlion.a.C05125_db;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;

public class C03393_aNb {
    private final C03335_aMW cRV;

    public C03393_aNb(C03335_aMW c03335_aMW) {
        this.cRV = c03335_aMW;
    }

    public int jf(int n) {
        this.jh(n++);
        String string = GL11.glGetString((int)7938);
        if (string == null) {
            this.c(n++, "MC_GL_VERSION", C05125_db.iW.aeU());
        } else {
            this.c(n++, "MC_GL_VERSION", this.nk(string));
        }
        this.c(n++, "MC_GLSL_VERSION", this.nk(GL11.glGetString((int)35724)));
        this.ji(n++);
        this.jj(n++);
        this.jk(n++);
        n = this.jl(n);
        n = this.jm(n);
        n = this.jg(n);
        for (C03415_aNx c03415_aNx : C03415_aNx.values()) {
            this.c(n++, "MC_RENDER_STAGE_" + c03415_aNx.name(), String.valueOf(c03415_aNx.ordinal()));
        }
        return n;
    }

    private int jg(int n) {
        String string = C03402_aNk.bGV();
        if (string != null) {
            this.c(n++, "MC_TEXTURE_FORMAT_LAB_PBR", null);
            String[] stringArray = string.split("/");
            if (stringArray.length > 1) {
                String string2 = stringArray[1];
                string2 = string2.replace(".", "_");
                this.c(n++, "MC_TEXTURE_FORMAT_LAB_PBR_" + string2, null);
            }
        }
        return n;
    }

    private void c(int n, String string, String string2) {
        String string3 = "#define " + string + (string2 == null ? "" : " " + string2);
        this.cRV.j(n, string3);
    }

    private void jh(int n) {
        int n2 = 0;
        String[] stringArray = C05125_db.getInstance().fr().toFormattedString().split("\\.");
        n2 += Integer.parseInt(stringArray[0]) * 10000;
        n2 += Integer.parseInt(stringArray[1]) * 100;
        if (stringArray.length > 2) {
            n2 += Integer.parseInt(stringArray[2]);
        }
        this.c(n, "MC_VERSION", String.valueOf(n2));
    }

    private String nk(String string) {
        if (string == null) {
            return "110";
        }
        String[] stringArray = string.split(" ");
        return stringArray[0].replace(".", "").trim();
    }

    private void ji(int n) {
        String string = System.getProperty("os.name").toLowerCase(Locale.ROOT);
        if (string.contains("win")) {
            this.c(n, "MC_OS_WINDOWS", null);
        } else if (string.contains("mac")) {
            this.c(n, "MC_OS_MAC", null);
        } else if (string.contains("linux")) {
            this.c(n, "MC_OS_LINUX", null);
        } else {
            this.c(n, "MC_OS_OTHER", null);
        }
    }

    private void jj(int n) {
        String string = GL11.glGetString((int)7938);
        String string2 = GL11.glGetString((int)7936);
        if (string != null && string.toLowerCase(Locale.ROOT).contains("mesa")) {
            this.c(n, "MC_GL_VENDOR_MESA", null);
        } else if (string2 != null) {
            String string3 = (string2 = string2.toLowerCase(Locale.ROOT)).startsWith("amd") ? "MC_GL_VENDOR_AMD" : (string2.startsWith("ati") ? "MC_GL_VENDOR_ATI" : (string2.startsWith("intel") ? "MC_GL_VENDOR_INTEL" : (string2.startsWith("nvidia") ? "MC_GL_VENDOR_NVIDIA" : (string2.startsWith("x.org") ? "MC_GL_VENDOR_XORG" : "MC_GL_VENDOR_OTHER"))));
            this.c(n, string3, null);
        } else {
            this.c(n, "MC_GL_VENDOR_OTHER", null);
        }
    }

    private void jk(int n) {
        String string = GL11.glGetString((int)7937);
        if (string != null) {
            String string2 = (string = string.toLowerCase(Locale.ROOT)).startsWith("amd") || string.startsWith("ati") || string.startsWith("radeon") ? "MC_GL_RENDERER_RADEON" : (string.startsWith("nvidia") || string.startsWith("geforce") ? "MC_GL_RENDERER_GEFORCE" : (string.startsWith("quadro") || string.startsWith("nvs") ? "MC_GL_RENDERER_QUADRO" : (string.startsWith("intel") ? "MC_GL_RENDERER_INTEL" : (string.startsWith("gallium") ? "MC_GL_RENDERER_GALLIUM" : (string.startsWith("mesa") ? "MC_GL_RENDERER_MESA" : "MC_GL_RENDERER_OTHER")))));
            this.c(n, string2, null);
        } else {
            this.c(n, "MC_GL_RENDERER_OTHER", null);
        }
    }

    private int jl(int n) {
        C04963_azY c04963_azY = C05125_db.getInstance().fK();
        C04963_azY c04963_azY2 = C05125_db.getInstance().fM();
        int n2 = c04963_azY.C("ofAaLevel", 0);
        boolean bl = c04963_azY2.q("normalMapEnabled", false);
        boolean bl2 = c04963_azY2.q("specularMapEnabled", false);
        float f2 = c04963_azY2.f("renderResMul", 1.0f).floatValue();
        float f3 = c04963_azY2.f("shadowResMul", 1.0f).floatValue();
        float f4 = c04963_azY2.f("handDepthMul", 1.0f).floatValue();
        boolean bl3 = c04963_azY2.ac("specularMapEnabled", "default").equals("true");
        boolean bl4 = c04963_azY2.ac("oldLighting", "default").equals("true");
        float f5 = c04963_azY.f("ofAfLevel", 1.0f).floatValue();
        if (n2 > 0) {
            this.c(n++, "MC_FXAA_LEVEL", String.valueOf(n2));
        }
        if (bl) {
            this.c(n++, "MC_NORMAL_MAP", null);
        }
        if (bl2) {
            this.c(n++, "MC_SPECULAR_MAP", null);
        }
        this.c(n++, "MC_RENDER_QUALITY", String.valueOf(f2));
        this.c(n++, "MC_SHADOW_QUALITY", String.valueOf(f3));
        this.c(n++, "MC_HAND_DEPTH", String.valueOf(f4));
        if (bl3) {
            this.c(n++, "MC_OLD_HAND_LIGHT", null);
        }
        if (bl4) {
            this.c(n++, "MC_OLD_LIGHTING", null);
        }
        if (f5 > 1.0f) {
            this.c(n++, "MC_ANISOTROPIC_FILTERING", String.valueOf(f5));
        }
        return n;
    }

    private int jm(int n) {
        if (!C05125_db.iW.aeB()) {
            String string = GL11.glGetString((int)7939);
            if (string != null) {
                for (String string2 : string.split(" ")) {
                    this.c(n++, "MC_" + string2, null);
                }
            }
            return n;
        }
        int n2 = GL11.glGetInteger((int)33309);
        for (int i = 0; i < n2; ++i) {
            String string = GL30.glGetStringi((int)7939, (int)i);
            if (string == null) continue;
            this.c(n++, "MC_" + string, null);
        }
        return n;
    }
}

