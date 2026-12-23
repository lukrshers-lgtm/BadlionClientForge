/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.NotNull
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import com.google.common.base.Function;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.HashSet;
import java.util.Set;
import net.badlion.a.C02015_Nc;
import net.badlion.a.C02016_Nd;
import net.badlion.a.C02018_Nf;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06943_ac;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public class C02019_Ng {
    private static final Logger LOGGER = LogManager.getLogger(C02019_Ng.class);
    private final Set<C02016_Nd> aAp = new HashSet<C02016_Nd>();

    public C02016_Nd a(int n, int n2, Function<C02016_Nd, C02016_Nd> function) {
        int n3 = this.Qh();
        if (n3 == -1) {
            return null;
        }
        C02016_Nd c02016_Nd = new C02016_Nd(n3, n, n2);
        c02016_Nd = (C02016_Nd)function.apply((Object)c02016_Nd);
        this.dl(false);
        this.aAp.add(c02016_Nd);
        return c02016_Nd;
    }

    public C02016_Nd aw(int n, int n2) {
        int n3 = this.Qh();
        if (n3 == -1) {
            return null;
        }
        C02016_Nd c02016_Nd = new C02016_Nd(n3, n, n2);
        this.a(c02016_Nd, C02015_Nc.N02856_b.TEXTURE, C02015_Nc.N02857_c.COLOR, new C02015_Nc.N02855_a(), 0);
        this.dl(false);
        this.aAp.add(c02016_Nd);
        return c02016_Nd;
    }

    public C02016_Nd a(int n, int n2, C06943_ac<C02016_Nd> c06943_ac) {
        int n3 = this.Qh();
        if (n3 == -1) {
            return null;
        }
        C02016_Nd c02016_Nd = new C02016_Nd(n3, n, n2);
        c06943_ac.accept(c02016_Nd);
        this.dl(false);
        this.aAp.add(c02016_Nd);
        return c02016_Nd;
    }

    public C02016_Nd ax(int n, int n2) {
        return this.a(n, n2, C02015_Nc.N02857_c.DEPTH);
    }

    public C02016_Nd a(int n, int n2, C02015_Nc.N02857_c n02857_c) {
        int n3 = this.Qh();
        if (n3 == -1) {
            return null;
        }
        C02016_Nd c02016_Nd = new C02016_Nd(n3, n, n2);
        this.a(c02016_Nd, C02015_Nc.N02856_b.TEXTURE, C02015_Nc.N02857_c.COLOR, new C02015_Nc.N02855_a(), 0);
        this.a(c02016_Nd, C02015_Nc.N02856_b.TEXTURE, n02857_c, new C02015_Nc.N02855_a(), 0);
        this.dl(false);
        this.aAp.add(c02016_Nd);
        return c02016_Nd;
    }

    public C02016_Nd ay(int n, int n2) {
        int n3 = this.Qh();
        if (n3 == -1) {
            return null;
        }
        C02016_Nd c02016_Nd = new C02016_Nd(n3, n, n2);
        this.a(c02016_Nd, C02015_Nc.N02856_b.BUFFER_MULTI_SAMPLE, C02015_Nc.N02857_c.COLOR, new C02015_Nc.N02855_a(), 0);
        this.a(c02016_Nd, C02015_Nc.N02856_b.BUFFER_MULTI_SAMPLE, C02015_Nc.N02857_c.DEPTH, new C02015_Nc.N02855_a(), 0);
        this.dl(false);
        this.aAp.add(c02016_Nd);
        return c02016_Nd;
    }

    public C02016_Nd az(int n, int n2) {
        int n3 = this.Qh();
        if (n3 == -1) {
            return null;
        }
        C02016_Nd c02016_Nd = new C02016_Nd(n3, n, n2);
        this.a(c02016_Nd, C02015_Nc.N02856_b.TEXTURE, C02015_Nc.N02857_c.DEPTH, new C02015_Nc.N02855_a(), 0);
        this.dl(false);
        this.aAp.add(c02016_Nd);
        return c02016_Nd;
    }

    public void aA(int n, int n2) {
        C02018_Nf.at(n, n2);
    }

    public void b(@NotNull C02016_Nd c02016_Nd) {
        this.a(c02016_Nd, true);
    }

    public void a(@NotNull C02016_Nd c02016_Nd, boolean bl) {
        C02018_Nf.at(C02018_Nf.GL_FRAMEBUFFER, c02016_Nd.getId());
        if (bl) {
            GL11.glClear((int)16640);
            C06920_aF.viewport(0, 0, c02016_Nd.getWidth(), c02016_Nd.getHeight());
        }
    }

    public void dl(boolean bl) {
        this.g(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ(), bl);
    }

    public void g(int n, int n2, boolean bl) {
        int n3 = C05125_db.minecraft.Vw().getId();
        if (!C05125_db.minecraft.Vw().isEnabled()) {
            n3 = -1;
        }
        C02018_Nf.at(C02018_Nf.GL_FRAMEBUFFER, n3 == -1 ? 0 : n3);
        if (bl) {
            C06920_aF.viewport(0, 0, n, n2);
        }
    }

    public Set<C02016_Nd> Qg() {
        return this.aAp;
    }

    public void c(C02016_Nd c02016_Nd) {
        if (c02016_Nd == null) {
            return;
        }
        this.aAp.remove(c02016_Nd);
        C02018_Nf.cf(c02016_Nd.getId());
    }

    public void a(C02016_Nd c02016_Nd, C02015_Nc.N02856_b n02856_b, C02015_Nc.N02857_c n02857_c, C02015_Nc.N02855_a n02855_a, int n) {
        int n2;
        int n3;
        int n4;
        int n5;
        int n6 = 5121;
        switch (n02857_c) {
            case COLOR_FLOAT: {
                n5 = C02018_Nf.GL_COLOR_ATTACHMENT0 + n;
                n4 = 34836;
                n3 = 6408;
                n6 = 5126;
                break;
            }
            case COLOR: {
                n5 = C02018_Nf.GL_COLOR_ATTACHMENT0 + n;
                n4 = 32856;
                n3 = 6408;
                break;
            }
            case DEPTH: {
                n5 = C02018_Nf.GL_DEPTH_ATTACHMENT;
                n4 = 33191;
                n3 = 6402;
                break;
            }
            case DEPTH_16: {
                n5 = C02018_Nf.GL_DEPTH_ATTACHMENT;
                n4 = 33189;
                n3 = 6402;
                break;
            }
            case MC_DEPTH: {
                n5 = C02018_Nf.GL_DEPTH_ATTACHMENT;
                n4 = 6402;
                n3 = 6402;
                n6 = 5126;
                break;
            }
            case STENCIL: {
                n5 = C02018_Nf.GL_STENCIL_ATTACHMENT;
                n4 = C02018_Nf.GL_STENCIL_INDEX16;
                n3 = C02018_Nf.GL_DEPTH24_STENCIL8;
                break;
            }
            default: {
                return;
            }
        }
        switch (n02856_b) {
            case BUFFER: {
                n2 = this.a(c02016_Nd, n5, n4, n02855_a, false);
                break;
            }
            case BUFFER_MULTI_SAMPLE: {
                n2 = this.a(c02016_Nd, n5, n4, n02855_a, true);
                break;
            }
            case TEXTURE: {
                n2 = this.a(c02016_Nd, n5, n4, n02855_a, n3, n6);
                break;
            }
            default: {
                return;
            }
        }
        C02015_Nc c02015_Nc = new C02015_Nc(n2, n02856_b, n02857_c, n02855_a, n);
        c02016_Nd.a(c02015_Nc);
    }

    public int Qh() {
        if (!C02018_Nf.isSupported()) {
            LOGGER.error("Framebuffers are not supported!");
            return -1;
        }
        int n = C02018_Nf.Qe();
        C02018_Nf.at(C02018_Nf.GL_FRAMEBUFFER, n);
        GL11.glDrawBuffer((int)C02018_Nf.GL_COLOR_ATTACHMENT0);
        return n;
    }

    public void b(int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9, int n10) {
        C02018_Nf.b(n, n2, n3, n4, n5, n6, n7, n8, n9, n10);
    }

    private int a(C02016_Nd c02016_Nd, int n, int n2, C02015_Nc.N02855_a n02855_a, int n3, int n4) {
        int n5 = GL11.glGenTextures();
        C05125_db.iW.cw(n5);
        GL11.glTexImage2D((int)3553, (int)0, (int)n2, (int)c02016_Nd.getWidth(), (int)c02016_Nd.getHeight(), (int)0, (int)n3, (int)n4, (ByteBuffer)null);
        GL11.glTexParameteri((int)3553, (int)10240, (int)n02855_a.aAm);
        GL11.glTexParameteri((int)3553, (int)10241, (int)n02855_a.aAm);
        if (n02855_a.aAl == 33069) {
            GL11.glTexParameteri((int)3553, (int)10242, (int)33069);
            GL11.glTexParameteri((int)3553, (int)10243, (int)33069);
            FloatBuffer floatBuffer = BufferUtils.createFloatBuffer((int)4);
            floatBuffer.put(1.0f).put(1.0f).put(1.0f).put(1.0f).flip();
            C05125_db.jh.a(3553, 4100, floatBuffer);
        } else {
            GL11.glTexParameteri((int)3553, (int)10242, (int)n02855_a.aAl);
            GL11.glTexParameteri((int)3553, (int)10243, (int)n02855_a.aAl);
        }
        C02018_Nf.av(n, n5);
        C05125_db.iW.cw(0);
        return n5;
    }

    private int a(C02016_Nd c02016_Nd, int n, int n2, C02015_Nc.N02855_a n02855_a, boolean bl) {
        int n3 = C02018_Nf.Qf();
        C02018_Nf.ce(n3);
        C02018_Nf.a(bl, 8, n2, c02016_Nd.getWidth(), c02016_Nd.getHeight());
        C02018_Nf.au(n3, n);
        C02018_Nf.ce(0);
        return n3;
    }
}

