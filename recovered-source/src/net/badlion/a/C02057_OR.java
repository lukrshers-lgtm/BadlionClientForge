/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.SystemUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.opengl.GL20
 */
package net.badlion.a;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C02129_Pk;
import net.badlion.a.C02473_WJ;
import net.badlion.a.C02474_WK;
import net.badlion.a.C03368_aNC;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.commons.lang3.SystemUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL20;

public class C02057_OR {
    private static final Logger LOGGER = LogManager.getLogger(C02057_OR.class);
    private final Map<String, C02129_Pk<?>> aEm = new HashMap();
    private final String aEp;
    private final String aEq;
    private final boolean aEr;
    private int aEs;
    private boolean aEt = false;

    public C02057_OR(String string, String string2) {
        this(string, string2, true);
    }

    public C02057_OR(String string, String string2, boolean bl) {
        this.aEp = string;
        this.aEq = string2;
        this.aEr = bl;
        this.b(string, string2, bl);
    }

    public void enable() {
        GL20.glUseProgram((int)this.aEs);
    }

    public void disable() {
        GL20.glUseProgram((int)C05125_db.iW.aeM());
    }

    protected void b(String string, String string2, boolean bl) {
        this.aEs = GL20.glCreateProgram();
        int n = this.a(35633, string, bl);
        int n2 = this.a(35632, string2, bl);
        if (n != 0) {
            GL20.glAttachShader((int)this.aEs, (int)n);
        }
        if (n2 != 0) {
            GL20.glAttachShader((int)this.aEs, (int)n2);
        }
    }

    public void RF() {
        GL20.glLinkProgram((int)this.aEs);
        if (GL20.glGetProgrami((int)this.aEs, (int)35714) == 0) {
            this.RH();
            LOGGER.error("Could not link shader: {}", (Object)GL20.glGetProgramInfoLog((int)this.aEs, (int)1024));
            this.RH();
            GL20.glDeleteProgram((int)this.aEs);
            this.aEs = -1;
            return;
        }
        this.aEt = true;
    }

    public void validate() {
        if (!SystemUtils.IS_OS_MAC_OSX) {
            GL20.glValidateProgram((int)this.aEs);
            if (GL20.glGetProgrami((int)this.aEs, (int)35715) == 0) {
                this.RH();
                LOGGER.error("Could not validate shader: {}", (Object)GL20.glGetProgramInfoLog((int)this.aEs, (int)1024));
                this.RH();
                GL20.glDeleteProgram((int)this.aEs);
                this.aEs = -1;
            }
        }
    }

    public void e(int n, String string) {
        if (this.aEt) {
            throw new IllegalStateException("Can not add attributes to the shader after linking the program!");
        }
        GL20.glBindAttribLocation((int)this.aEs, (int)n, (CharSequence)string);
    }

    private int a(int n, String string, boolean bl) {
        String string2;
        if (string == null) {
            return 0;
        }
        int n2 = GL20.glCreateShader((int)n);
        if (n2 == 0) {
            this.RH();
            LOGGER.error("Could not create shader of type {}: {} {}", (Object)n, (Object)(bl ? string : ""), (Object)GL20.glGetProgramInfoLog((int)this.aEs, (int)1024));
            this.RH();
            return 0;
        }
        String string3 = string2 = bl ? this.j(C05125_db.jd.dY(string)) : string;
        if (string2 == null) {
            GL20.glDeleteShader((int)n2);
            return 0;
        }
        C03368_aNC.g(n2, string2);
        GL20.glCompileShader((int)n2);
        if (GL20.glGetShaderi((int)n2, (int)35713) == 0) {
            this.RH();
            LOGGER.error("Could not compile shader {}: {}", (Object)(bl ? string : ""), (Object)GL20.glGetShaderInfoLog((int)n2, (int)1024));
            this.RH();
            GL20.glDeleteShader((int)n2);
            return 0;
        }
        return n2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private String j(C02474_WK c02474_WK) {
        StringBuilder stringBuilder = new StringBuilder();
        C02473_WJ c02473_WJ = C05125_db.minecraft.UO().o(c02474_WK);
        if (c02473_WJ == null) {
            LOGGER.error("Could not find shader file: {}", (Object)c02474_WK);
            return null;
        }
        try (BufferedReader bufferedReader = C07072_x.j(c02473_WJ.getInputStream());){
            String string2;
            while ((string2 = bufferedReader.readLine()) != null) {
                stringBuilder.append(string2);
                stringBuilder.append('\n');
            }
            String string = stringBuilder.toString();
            return string;
        }
        catch (IOException iOException) {
            this.RH();
            LOGGER.error("Could not load shader file: {}", (Object)c02474_WK, (Object)iOException);
            this.RH();
            return null;
        }
    }

    private void RH() {
        for (int i = 0; i < 5; ++i) {
            LOGGER.info("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
        }
    }

    public <T> void a(C02129_Pk<T> c02129_Pk) {
        c02129_Pk.b(this);
        this.aEm.put(c02129_Pk.getName(), c02129_Pk);
    }

    public <T> C02129_Pk<T> dr(String string) {
        return this.aEm.get(string);
    }

    public int RJ() {
        return this.aEs;
    }

    public boolean RK() {
        return this.aEt;
    }

    public void reload() {
        this.cleanup();
        this.b(this.aEp, this.aEq, this.aEr);
    }

    public void cleanup() {
        GL20.glDeleteProgram((int)this.aEs);
        this.aEs = -1;
        this.aEt = false;
    }
}

