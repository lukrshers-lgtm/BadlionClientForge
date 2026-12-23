/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 *  org.joml.Vector4f
 *  org.joml.Vector4i
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C01936_MC;
import net.badlion.a.C01938_ME;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C05125_db;
import net.badlion.a.ModelBatchRenderer;
import net.badlion.clientcommon.util.C06906_S;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C07043_cr;
import net.badlion.clientcommon.util.C07048_cw;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.joml.Vector4i;

public class C01937_MD {
    private C01936_MC ayo;
    private C01936_MC ayp;
    private final List<C01936_MC> ayq = new ArrayList<C01936_MC>();
    private final List<C01936_MC> ayr = new ArrayList<C01936_MC>();
    private final Map<Class<?>, Map<String, List<C01936_MC>>> ays = new LinkedHashMap();
    private List<C01936_MC> ayt = new ArrayList<C01936_MC>();
    private List<C01936_MC> ayu = new ArrayList<C01936_MC>();
    private boolean ayv = false;
    private boolean ayw = false;
    private boolean ayx = false;
    private boolean ayy = false;
    private final C06906_S ayz;
    private final C06906_S ayA;
    private final C06906_S ayB;
    private final ModelBatchRenderer awJ;
    private int ayC = 0;

    public C01937_MD(ModelBatchRenderer modelBatchRenderer) {
        this.awJ = modelBatchRenderer;
        C05125_db.iW.dh(33986);
        this.ayz = new C06906_S(new C07043_cr(64, 64, 64));
        C05125_db.iW.dh(33986);
        this.ayB = new C06906_S(new C07043_cr(32, 64, 64), new Vector4i(0, 0, 64, 16));
        C05125_db.iW.dh(33989);
        this.ayA = new C06906_S(new C07043_cr(32, 64, 32));
        C05125_db.iW.dh(33984);
    }

    public C01936_MC a(Class<?> clazz, C02367_UJ c02367_UJ, String string, boolean bl, int n, Vector4f vector4f, boolean bl2, float f2) {
        Object object;
        Object object2;
        C01936_MC c01936_MC;
        this.OZ();
        if (this.ayw) {
            c01936_MC = this.ayo.OE();
            if (c01936_MC == null) {
                object2 = this.awJ.Ol();
                object = object2.get(clazz).get(string);
                c01936_MC = this.ayo.b((ModelBatchRenderer.N02818_b)object, string);
            }
        } else if (this.ayx) {
            c01936_MC = this.ayo.OF();
            if (c01936_MC == null) {
                object2 = this.awJ.Ol();
                object = object2.get(clazz).get(string);
                c01936_MC = this.ayo.c((ModelBatchRenderer.N02818_b)object, string);
            }
        } else if (bl) {
            c01936_MC = this.ayo.bS(n);
            if (c01936_MC == null) {
                object2 = this.awJ.Ol();
                object = object2.get(clazz).get(string);
                c01936_MC = this.ayo.a(n, (ModelBatchRenderer.N02818_b)object, string);
            }
        } else {
            c01936_MC = this.c(c02367_UJ);
            if (c01936_MC == null) {
                object2 = this.awJ.Ol();
                object = object2.get(clazz).get(string);
                c01936_MC = new C01936_MC((ModelBatchRenderer.N02818_b)object, c02367_UJ, string);
                c02367_UJ.b(c01936_MC);
            }
        }
        if (c01936_MC.Oz().axi != clazz || c01936_MC.getTexture() != string) {
            object = this.awJ.Ol();
            object2 = object.get(clazz).get(string);
        } else {
            object2 = c01936_MC.Oz();
        }
        if (c02367_UJ != null) {
            this.ayo = c01936_MC;
        }
        this.ayp = c01936_MC;
        c01936_MC.a((ModelBatchRenderer.N02818_b)object2, string);
        c01936_MC.a(vector4f, bl2, f2);
        return c01936_MC;
    }

    public void OY() {
        this.OZ();
        this.ayo.finish();
        if (!this.ayo.OB()) {
            return;
        }
        boolean bl = true;
        if (this.ayo.kw() instanceof C02374_UQ) {
            int n = this.de(this.ayo.OM());
            bl = n != -1;
            this.ayo.bY(n);
        }
        if (bl) {
            this.a(this.ayo);
        }
    }

    public void OZ() {
        if (this.ayp != null && this.ayp.kw() == null) {
            C01936_MC c01936_MC = this.ayp;
            this.ayp = null;
            c01936_MC.finish();
            if (!c01936_MC.OB()) {
                return;
            }
            String string = c01936_MC.ON();
            boolean bl = true;
            if (string != null) {
                int n = this.dg(c01936_MC.ON());
                bl = n != -1;
                c01936_MC.bY(n);
            }
            if (bl) {
                this.a(c01936_MC);
            }
        }
    }

    public void ca(int n) {
        Matrix4f matrix4f = C06920_aF.getMatrix(5888);
        C01936_MC c01936_MC = this.ayv ? this.ayo : this.ayp;
        ModelBatchRenderer.N02818_b n02818_b = c01936_MC.Oz();
        int n2 = n - n02818_b.axb;
        if (n2 < 0 || n2 >= n02818_b.On()) {
            ModelBatchRenderer.N02818_b n02818_b2 = this.awJ.bN(n);
            throw new C07048_cw("Render instance is using incorrect model currentModel=" + n02818_b + " wantedModel=" + n02818_b2 + " renderinstance=" + c01936_MC);
        }
        c01936_MC.a(n2, matrix4f);
    }

    public void a(C01936_MC c01936_MC) {
        this.ayt.add(c01936_MC);
        ++this.ayC;
        c01936_MC.OD();
        C02367_UJ c02367_UJ = c01936_MC.kw();
        if (c02367_UJ instanceof C02374_UQ) {
            int n;
            long l;
            C02374_UQ c02374_UQ = (C02374_UQ)c02367_UJ;
            if (c02374_UQ.Zx().hashCode() == "slim".hashCode()) {
                this.ayr.add(c01936_MC);
            } else {
                this.ayq.add(c01936_MC);
            }
            String string = c01936_MC.Ow();
            if (string != null && ((l = c01936_MC.OH()) >>> (n = c01936_MC.Oz().axh) & 1L) == 1L) {
                c01936_MC.bX(this.df(string));
            }
        } else {
            List<C01936_MC> list = c01936_MC.OW();
            if (list != null) {
                list.add(c01936_MC);
            } else {
                String string;
                List<C01936_MC> list2;
                ModelBatchRenderer.N02818_b n02818_b = c01936_MC.Oz();
                Class<?> clazz = n02818_b.axi;
                Map<String, List<C01936_MC>> map = this.ays.get(clazz);
                if (map == null) {
                    map = new HashMap<String, List<C01936_MC>>();
                    this.ays.put(clazz, map);
                }
                if ((list2 = map.get(string = c01936_MC.getTexture())) == null) {
                    list2 = new ArrayList<C01936_MC>();
                    map.put(string, list2);
                }
                list2.add(c01936_MC);
                c01936_MC.A(list2);
            }
        }
    }

    public void reset() {
        this.ayu = this.ayt;
        this.ayq.clear();
        this.ayr.clear();
        for (Map<String, List<C01936_MC>> map : this.ays.values()) {
            for (List<C01936_MC> list : map.values()) {
                list.clear();
            }
        }
        this.ayt = new ArrayList<C01936_MC>(this.ayt.size());
        this.ayz.clear();
        this.ayA.clear();
        this.ayB.clear();
        this.ayp = null;
        this.ayo = null;
        this.ayC = 0;
    }

    public void cb(int n) {
        if (this.ayx) {
            this.ayo.bU(n);
        } else if (this.ayw) {
            this.ayo.bT(n);
        }
    }

    public boolean cc(int n) {
        if (this.ayw) {
            return this.ayo.OQ() && this.ayo.OS() == n;
        }
        if (this.ayx) {
            return this.ayo.OR() && this.ayo.OT() == n;
        }
        return false;
    }

    public Matrix4f a(Matrix4f matrix4f) {
        if (this.ayw) {
            if (this.ayo.OQ()) {
                float f2 = C05125_db.minecraft.US().akf();
                this.ayo.c(f2, matrix4f);
                return matrix4f;
            }
        } else if (this.ayx && this.ayo.OR()) {
            float f3 = C05125_db.minecraft.US().akf();
            this.ayo.d(f3, matrix4f);
            return matrix4f;
        }
        return null;
    }

    public void dg(boolean bl) {
        this.ayv = bl;
    }

    public void dh(boolean bl) {
        this.ayw = bl;
    }

    public void di(boolean bl) {
        this.ayx = bl;
    }

    public boolean Pa() {
        return this.ayw;
    }

    public boolean Pb() {
        return this.ayx;
    }

    public void dj(boolean bl) {
        this.ayy = bl;
    }

    public boolean Pc() {
        return this.ayy;
    }

    public C01936_MC c(C02367_UJ c02367_UJ) {
        if (c02367_UJ.XK() != null) {
            return c02367_UJ.XK();
        }
        return null;
    }

    public int de(String string) {
        int n = C05125_db.minecraft.UN().b(C05125_db.jd.dY(string), false);
        if (n == -1) {
            return -1;
        }
        return this.ayz.ih(n);
    }

    public int df(String string) {
        int n = C05125_db.minecraft.UN().b(C05125_db.jd.dY(string), false);
        if (n == -1) {
            return -1;
        }
        return this.ayA.ih(n);
    }

    public int dg(String string) {
        int n = C05125_db.minecraft.UN().b(C05125_db.jd.dY(string), false);
        if (n == -1) {
            return -1;
        }
        return this.ayB.ih(n);
    }

    public void a(C01938_ME c01938_ME) {
        int n = this.ayu.size();
        for (int i = 0; i < n; ++i) {
            C01938_ME.N02748_a n02748_a;
            C01936_MC c01936_MC = this.ayu.get(i);
            if (c01936_MC.OC() || (n02748_a = c01936_MC.OV()) == null) continue;
            c01938_ME.c(n02748_a);
            c01936_MC.a((C01938_ME.N02748_a)null);
        }
    }

    public List<C01936_MC> Pd() {
        return this.ayq;
    }

    public List<C01936_MC> Pe() {
        return this.ayr;
    }

    public Map<Class<?>, Map<String, List<C01936_MC>>> Pf() {
        return this.ays;
    }

    public boolean isEmpty() {
        return this.ayC == 0;
    }

    public C01936_MC Pg() {
        return this.ayp;
    }

    public C01936_MC Ph() {
        return this.ayo;
    }

    public void Pi() {
        this.ayz.Ot().bind();
    }

    public void Pj() {
        this.ayA.Ot().bind();
    }

    public void Pk() {
        this.ayB.Ot().bind();
    }
}

