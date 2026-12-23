/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.opengl.GL20
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C02057_OR;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL20;

public abstract class C02129_Pk<T> {
    private static final Logger LOGGER = LogManager.getLogger(C02129_Pk.class);
    private static final int aFA = -1;
    protected final String name;
    protected final List<Integer> aFB = new ArrayList<Integer>();
    protected T aFC;

    public C02129_Pk(String string) {
        this.name = string;
    }

    public void b(C02057_OR c02057_OR) {
        if (!c02057_OR.RK()) {
            return;
        }
        int n = GL20.glGetUniformLocation((int)c02057_OR.RJ(), (CharSequence)this.name);
        if (n == -1) {
            LOGGER.error("Did not find uniform " + this.name + " found in shader: " + GL20.glGetProgramInfoLog((int)c02057_OR.RJ(), (int)1024));
        }
        this.aFB.add(n);
    }

    public void r(T t) {
        this.c(t, true);
    }

    public void c(T t, boolean bl) {
        if (bl || !t.equals(this.aFC)) {
            this.aFC = t;
            for (Integer n : this.aFB) {
                this.d(n, t);
            }
        }
    }

    protected abstract void d(int var1, T var2);

    public String getName() {
        return this.name;
    }
}

