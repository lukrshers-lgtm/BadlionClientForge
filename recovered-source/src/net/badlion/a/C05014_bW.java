/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.lwjgl.opengl.GL20
 */
package net.badlion.a;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.lwjgl.opengl.GL20;

public class C05014_bW {
    private static final Minecraft gG = Minecraft.getMinecraft();
    private int program;

    public C05014_bW(String string, String string2, String string3) {
        try {
            this.a(string, string2, string3);
            if (this.program > 0) {
                GL20.glUseProgram((int)this.program);
                GL20.glUniform1i((int)GL20.glGetUniformLocation((int)this.program, (CharSequence)"texture"), (int)0);
                GL20.glUseProgram((int)0);
            }
        }
        catch (Exception exception) {
            LogManager.getLogger().error("Could not initialize shader program!", (Throwable)exception);
            this.program = 0;
        }
    }

    private void a(String string, String string2, String string3) {
        if (!OpenGlHelper.shadersSupported) {
            this.program = 0;
            return;
        }
        this.program = GL20.glCreateProgram();
        int n = this.a(string, string2, 35633);
        int n2 = this.a(string, string3, 35632);
        if (n != 0) {
            GL20.glAttachShader((int)this.program, (int)n);
        }
        if (n2 != 0) {
            GL20.glAttachShader((int)this.program, (int)n2);
        }
        GL20.glLinkProgram((int)this.program);
        if (GL20.glGetProgrami((int)this.program, (int)35714) == 0) {
            LogManager.getLogger().error("Could not link shader: {}", (Object)GL20.glGetProgramInfoLog((int)this.program, (int)1024));
            GL20.glDeleteProgram((int)this.program);
            this.program = 0;
            return;
        }
        GL20.glValidateProgram((int)this.program);
        if (GL20.glGetProgrami((int)this.program, (int)35715) == 0) {
            LogManager.getLogger().error("Could not validate shader: {}", (Object)GL20.glGetProgramInfoLog((int)this.program, (int)1024));
            GL20.glDeleteProgram((int)this.program);
            this.program = 0;
        }
    }

    private int a(String string, String string2, int n) {
        if (string2 == null) {
            return 0;
        }
        int n2 = GL20.glCreateShader((int)n);
        if (n2 == 0) {
            LogManager.getLogger().error("Could not create shader of type {} for {}: {}", (Object)n, (Object)string2, (Object)GL20.glGetProgramInfoLog((int)this.program, (int)1024));
            return 0;
        }
        String string3 = this.g(new ResourceLocation(string, string2));
        if (string3 == null) {
            GL20.glDeleteShader((int)n2);
            return 0;
        }
        GL20.glShaderSource((int)n2, (CharSequence)string3);
        GL20.glCompileShader((int)n2);
        if (GL20.glGetShaderi((int)n2, (int)35713) == 0) {
            LogManager.getLogger().error("Could not compile shader {}: {}", (Object)string2, (Object)GL20.glGetShaderInfoLog((int)this.program, (int)1024));
            GL20.glDeleteShader((int)n2);
            return 0;
        }
        return n2;
    }

    private String g(ResourceLocation resourceLocation) {
        try {
            String string;
            StringBuilder stringBuilder = new StringBuilder();
            InputStream inputStream = gG.getResourceManager().getResource(resourceLocation).getInputStream();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            while ((string = bufferedReader.readLine()) != null) {
                stringBuilder.append(string);
                stringBuilder.append('\n');
            }
            bufferedReader.close();
            return stringBuilder.toString();
        }
        catch (Exception exception) {
            LogManager.getLogger().error("Could not load shader file!", (Throwable)exception);
            return null;
        }
    }

    public int getProgram() {
        return this.program;
    }
}

