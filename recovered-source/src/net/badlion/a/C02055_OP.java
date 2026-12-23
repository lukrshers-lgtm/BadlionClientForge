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
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.badlion.a.C02473_WJ;
import net.badlion.a.C02474_WK;
import net.badlion.a.C03368_aNC;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.commons.lang3.SystemUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL20;

public class C02055_OP {
    private static final Logger LOGGER = LogManager.getLogger(C02055_OP.class);
    public static boolean aEl = false;
    private final Map<String, Integer> aEm = new HashMap<String, Integer>();
    private final ArrayList<String> aEn = new ArrayList();
    private int program;
    private boolean aEo = true;
    private boolean validate = true;
    private List<String> attributes;

    public C02055_OP(String string, String string2, String ... stringArray) {
        Collections.addAll(this.aEn, stringArray);
        this.b(string, string2, true);
    }

    public C02055_OP(String string, String string2) {
        this(string, string2, true);
    }

    public C02055_OP(String string, String string2, boolean bl) {
        this.b(string, string2, bl);
    }

    public C02055_OP(String string, String string2, boolean bl, boolean bl2) {
        this(string, string2, bl, bl2, true);
    }

    public C02055_OP(String string, String string2, boolean bl, boolean bl2, boolean bl3) {
        this.aEo = bl2;
        this.validate = bl3;
        this.b(string, string2, bl);
    }

    public C02055_OP(String string, String string2, List<String> list) {
        this.validate = false;
        this.attributes = list;
        this.b(string, string2, false);
    }

    public void enable() {
        GL20.glUseProgram((int)this.program);
    }

    public void disable() {
        GL20.glUseProgram((int)C05125_db.iW.aeM());
    }

    public int getProgram() {
        return this.program;
    }

    private void b(String string, String string2, boolean bl) {
        this.program = GL20.glCreateProgram();
        int n = this.a(35633, string, bl);
        int n2 = this.a(35632, string2, bl);
        if (n != 0) {
            GL20.glAttachShader((int)this.program, (int)n);
        }
        if (n2 != 0) {
            GL20.glAttachShader((int)this.program, (int)n2);
        }
        if (this.attributes != null) {
            int n3 = 0;
            for (String string3 : this.attributes) {
                GL20.glBindAttribLocation((int)this.program, (int)n3, (CharSequence)string3);
                ++n3;
            }
        }
        if (this.aEo) {
            this.RF();
        }
    }

    public void RF() {
        GL20.glLinkProgram((int)this.program);
        if (GL20.glGetProgrami((int)this.program, (int)35714) == 0) {
            this.RH();
            String string = GL20.glGetProgramInfoLog((int)this.program, (int)1024);
            LOGGER.error("Could not link shader: {}", (Object)string);
            C05125_db.jZ = "\nLinking " + string;
            this.RH();
            GL20.glDeleteProgram((int)this.program);
            this.program = -1;
            return;
        }
        if (!SystemUtils.IS_OS_MAC_OSX && this.validate) {
            this.RG();
        }
    }

    public void RG() {
        GL20.glValidateProgram((int)this.program);
        if (GL20.glGetProgrami((int)this.program, (int)35715) == 0) {
            this.RH();
            String string = GL20.glGetProgramInfoLog((int)this.program, (int)1024);
            LOGGER.error("Could not validate shader: {}", (Object)string);
            C05125_db.jZ = C05125_db.jZ + "\nValidation " + string;
            this.RH();
            GL20.glDeleteProgram((int)this.program);
            this.program = -1;
        }
    }

    private int a(int n, String string, boolean bl) {
        String string2;
        if (string == null) {
            return 0;
        }
        int n2 = GL20.glCreateShader((int)n);
        if (n2 == 0) {
            this.RH();
            String string3 = GL20.glGetProgramInfoLog((int)this.program, (int)1024);
            LOGGER.error("Could not create shader of type {}: {}, {}", (Object)n, (Object)(bl ? string : ""), (Object)string3);
            C05125_db.jZ = "\nCreate " + string + "\n" + string3;
            this.RH();
            return 0;
        }
        String string4 = string2 = bl ? this.j(C05125_db.jd.dY(string)) : string;
        if (string2 == null) {
            GL20.glDeleteShader((int)n2);
            return 0;
        }
        C03368_aNC.g(n2, string2);
        GL20.glCompileShader((int)n2);
        if (GL20.glGetShaderi((int)n2, (int)35713) == 0) {
            this.RH();
            String string5 = GL20.glGetShaderInfoLog((int)n2, (int)1024);
            LOGGER.error("Could not compile shader {}: {}", (Object)(bl ? string : ""), (Object)string5);
            C05125_db.jZ = "\nCompile " + string + "\n" + string5;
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
                if (this.aEn.isEmpty() || !string2.contains("#version ")) continue;
                for (String string3 : this.aEn) {
                    stringBuilder.append(string3).append("\n");
                }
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

    public void dp(String string) {
        int n = GL20.glGetUniformLocation((int)this.getProgram(), (CharSequence)string);
        this.aEm.put(string, n);
    }

    public void delete() {
        GL20.glDeleteProgram((int)this.program);
    }

    public Integer dq(String string) {
        return this.aEm.get(string);
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        C02055_OP c02055_OP = (C02055_OP)object;
        return this.program == c02055_OP.program;
    }

    public int hashCode() {
        return Objects.hash(this.program);
    }
}

