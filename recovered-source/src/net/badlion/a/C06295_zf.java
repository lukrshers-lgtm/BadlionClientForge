/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C05125_db;
import net.badlion.a.C06294_ze;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06910_W;

public class C06295_zf {
    private final List<C06908_U> Vj = Arrays.asList(new C06908_U(255, 0, 0), new C06908_U(0, 255, 0), new C06908_U(0, 0, 255), new C06908_U(255, 255, 0), new C06908_U(0, 255, 255), new C06908_U(255, 0, 255));
    private final List<C06294_ze> Vk = new ArrayList<C06294_ze>();
    private float x = 0.0f;
    private float y = 0.0f;
    private float width = 1.0f;
    private float height = -0.1f;
    private long Vl = System.nanoTime();
    private int Vm;
    private float Vn;
    private float Vo = 0.98f;
    private float Vp = 0.0f;
    private float Vq = 30.0f;
    private boolean Vr = false;

    public void tick() {
        if (this.Vr) {
            this.Vm = 0;
            this.Vk.clear();
            this.Vr = false;
            return;
        }
        float f2 = C05125_db.minecraft.UI();
        float f3 = C05125_db.minecraft.UJ();
        float f4 = this.x * f2;
        float f5 = this.y * f3;
        float f6 = this.width * f2;
        float f7 = this.height * f3;
        Iterator<C06294_ze> iterator = this.Vk.iterator();
        while (iterator.hasNext()) {
            C06294_ze c06294_ze = iterator.next();
            if (c06294_ze.getY() - c06294_ze.Aw() - c06294_ze.Av() > f3) {
                iterator.remove();
            }
            c06294_ze.ag(c06294_ze.At() * this.Vo);
            c06294_ze.ah(c06294_ze.Au() + this.Vp);
        }
        int n = 0;
        while ((double)n < Math.random() * (double)this.Vn && this.Vm != 0) {
            C06908_U c06908_U = this.Vj.get((int)Math.round(Math.random() * (double)(this.Vj.size() - 1)));
            this.Vk.add(new C06294_ze(f4 + (float)Math.random() * f6, f5 + (float)Math.random() * f7, this.Vq, c06908_U));
            --this.Vm;
            ++n;
        }
    }

    public void render() {
        long l = System.nanoTime();
        long l2 = l - this.Vl;
        float f2 = (float)l2 / 1.0E9f;
        for (C06294_ze c06294_ze : this.Vk) {
            c06294_ze.setX(c06294_ze.getX() + c06294_ze.At() * f2);
            c06294_ze.setY(c06294_ze.getY() + c06294_ze.Au() * f2);
            c06294_ze.ai(c06294_ze.getRotation() + c06294_ze.Ax() * f2);
            C05125_db.iW.aet();
            C05125_db.iW.s(c06294_ze.getX() + c06294_ze.Av() / 2.0f, c06294_ze.getY() + c06294_ze.Aw() / 2.0f, 0.0f);
            C05125_db.iW.A(c06294_ze.getRotation(), 0.0f, 0.0f, 1.0f);
            C06910_W.a(c06294_ze.Ay());
            float f3 = -c06294_ze.Av() / 2.0f;
            float f4 = -c06294_ze.Aw() / 2.0f;
            float f5 = c06294_ze.Av();
            float f6 = c06294_ze.Aw();
            C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION);
            C05125_db.ja.A(f3, f4, 0.0).endVertex();
            C05125_db.ja.A(f3, f4 + f6, 0.0).endVertex();
            C05125_db.ja.A(f3 + f5, f4 + f6, 0.0).endVertex();
            C05125_db.ja.A(f3 + f5, f4, 0.0).endVertex();
            C05125_db.ja.RI();
            C05125_db.iW.aeu();
        }
        this.Vl = l;
    }

    public void no() {
    }

    public void c(int n, float f2) {
        this.Vm = n;
        this.Vn = f2;
    }

    public void aj(float f2) {
        this.Vq = f2;
    }

    public void ak(float f2) {
        this.Vo = f2;
    }

    public void al(float f2) {
        this.Vp = f2;
    }

    public void l(float f2, float f3, float f4, float f5) {
        this.x = f2;
        this.y = f3;
        this.width = f4;
        this.height = f5;
    }

    public List<C06908_U> Az() {
        return this.Vj;
    }

    public void AA() {
        this.Vr = true;
    }
}

