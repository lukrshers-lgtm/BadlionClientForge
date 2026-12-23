/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 *  org.joml.Vector3f
 *  org.joml.Vector4f
 */
package net.badlion.a;

import java.util.Objects;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02989_aFv;
import net.badlion.a.C02993_aFz;
import net.badlion.a.C05125_db;
import net.badlion.a.C05151_eA;
import net.badlion.a.C05152_eB;
import net.badlion.a.C05188_el;
import net.badlion.a.C05189_em;
import net.badlion.a.C05193_eq;
import net.badlion.a.C05199_ew;
import net.badlion.a.C05200_ex;
import net.badlion.a.C05202_ez;
import net.badlion.clientcommon.emotes.emotes.Emote;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06967_b;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class C02988_aFu {
    private final C02993_aFz cyl;
    private final C02989_aFv cym;
    private final Vector4f cA = new Vector4f();
    private final Matrix4f cB = new Matrix4f();
    public final C05200_ex cr;
    public final C05188_el cm;
    public Emote co;
    public C05199_ew cn;
    public final Vector3f position = new Vector3f();

    public C02988_aFu(C05188_el c05188_el, C05200_ex c05200_ex) {
        this.cm = c05188_el;
        this.cr = new C05200_ex();
        this.cr.a(c05200_ex);
        this.cyl = new C02993_aFz(this);
        this.cym = new C02989_aFv(this);
        C05193_eq c05193_eq = this.cr.meshes.get("body");
        if (c05193_eq != null) {
            C06967_b c06967_b = C05125_db.getInstance().fo();
            C02474_WK c02474_WK = c06967_b.Q(C05125_db.minecraft.lT().getPlayerUUID());
            C05193_eq c05193_eq2 = this.cr.meshes.get("headwear");
            C05193_eq c05193_eq3 = this.cr.meshes.get("bodywear");
            C05193_eq c05193_eq4 = this.cr.meshes.get("left_armwear");
            C05193_eq c05193_eq5 = this.cr.meshes.get("left_legwear");
            C05193_eq c05193_eq6 = this.cr.meshes.get("right_armwear");
            C05193_eq c05193_eq7 = this.cr.meshes.get("right_legwear");
            if (c05193_eq.texture == null || c02474_WK != null && !Objects.equals(c05193_eq.texture, c02474_WK)) {
                c05193_eq2.texture = c05193_eq.texture = c02474_WK;
                c05193_eq3.texture = c05193_eq.texture;
                c05193_eq4.texture = c05193_eq.texture;
                c05193_eq5.texture = c05193_eq.texture;
                c05193_eq6.texture = c05193_eq.texture;
                c05193_eq7.texture = c05193_eq.texture;
            }
            c05193_eq2.visible = true;
            c05193_eq3.visible = true;
            c05193_eq4.visible = true;
            c05193_eq5.visible = true;
            c05193_eq6.visible = true;
            c05193_eq7.visible = true;
            c05193_eq.visible = true;
        }
    }

    public void a(C05152_eB c05152_eB) {
        Matrix4f matrix4f = c05152_eB.pM;
        C06920_aF.multMatrix(matrix4f);
    }

    public Vector4f a(C05152_eB c05152_eB, float f2, float f3, float f4, float f5) {
        float f6 = (float)Math.PI;
        this.cA.set(f2, f3, f4, 1.0f);
        c05152_eB.pM.transform(this.cA);
        this.cB.identity();
        this.cB.rotateY((float)Math.PI * 2);
        this.cB.transform(this.cA);
        this.cA.mul(this.cr.scale);
        this.cA.x += this.position.x();
        this.cA.y += this.position.y();
        this.cA.z += this.position.z();
        return this.cA;
    }

    public void ab(float f2, float f3) {
        C05151_eA c05151_eA = this.cm.oY.qb.get("Armature");
        if (this.cm != null && this.cm.oZ.size() > 0) {
            float f4 = C05125_db.minecraft.US().akf();
            C06920_aF.glPushMatrix();
            C06920_aF.glTranslated(this.position.x(), this.position.y(), this.position.z() - 200.0f);
            C06920_aF.glScalef(140.0f * f2, 140.0f * f2, 100.0f);
            C06920_aF.glRotatef(180.0f, 1.0f, 0.0f, 0.0f);
            C06920_aF.glRotatef(-f3 % 360.0f, 0.0f, 1.0f, 0.0f);
            this.dU(f4);
            if (this.co != null && this.cn != null) {
                int n = (int)this.cn.u(f4);
                this.co.progressAnimation(this.cyl, c05151_eA, n, f4);
            }
            C06920_aF.glPopMatrix();
        }
    }

    private void dU(float f2) {
        Object object;
        for (C05151_eA object2 : this.cm.oY.qb.values()) {
            if (!object2.enabled) continue;
            for (C05152_eB c05152_eB : object2.pG) {
                c05152_eB.reset();
            }
            object = object2.pF.get(this.cr.head);
            if (this.cn != null) {
                this.cn.a(object2, f2);
            }
            for (C05152_eB c05152_eB : object2.pG) {
                object2.pH[c05152_eB.index] = c05152_eB.kh();
            }
        }
        for (C05189_em c05189_em : this.cm.oZ) {
            if (!c05189_em.pc.enabled || (object = this.cr.meshes.get(c05189_em.name)) != null && !((C05193_eq)object).visible) continue;
            c05189_em.jX();
        }
        for (C05189_em c05189_em : this.cm.oZ) {
            if (!c05189_em.pc.enabled) continue;
            object = this.cr.meshes.get(c05189_em.name);
            c05189_em.a((C05193_eq)object, c05189_em.name, null);
        }
    }

    public void bwd() {
        if (this.cn == null) {
            return;
        }
        this.cn.update();
    }

    public void e(Emote emote) {
        if (emote == null) {
            return;
        }
        C05202_ez c05202_ez = this.cm.oY.qa.get(emote.getActionName());
        C05199_ew c05199_ew = new C05199_ew(c05202_ez);
        c05199_ew.pw = true;
        if (this.co != null) {
            this.co.stopAnimation(this.cyl);
        }
        this.co = emote;
        this.cn = c05199_ew;
        this.co.startAnimation(this.cyl);
    }
}

