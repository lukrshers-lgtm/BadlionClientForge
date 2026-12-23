/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 *  org.joml.Vector4fc
 */
package net.badlion.clientcommon.emotes.emotes.newyear;

import net.badlion.a.C02425_VO;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C03456_aOl;
import net.badlion.a.C03980_agw;
import net.badlion.a.C05125_db;
import net.badlion.a.C05151_eA;
import net.badlion.a.C05152_eB;
import net.badlion.a.C05158_eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import net.badlion.clientcommon.util.C07002_bi;
import org.joml.Vector4f;
import org.joml.Vector4fc;

@C02746_aBQ
public class FireworksEmote
extends PropEmote {
    private transient C02444_Vh lighter;
    private transient C02425_VO firework;

    public FireworksEmote() {
        this.props("prop_rocket", "prop_rocket_base");
        if (C05125_db.getInstance() != null) {
            this.lighter = C05125_db.minecraft.UX().b(C02449_Vm.FLINT_AND_STEEL);
            this.firework = this.version().ordinal() >= C02749_aBT.v1_20_5.ordinal() ? C05125_db.jd.dX("{explosions:[{colors:[I;14602026,2437522],shape:\"small_ball\"}],flight_duration:1b}") : (this.version().ordinal() >= C02749_aBT.v1_12.ordinal() ? C05125_db.jd.dX("{Explosions:[{Colors:[I;14602026,2437522],Type:0b}],Flight:1b}") : C05125_db.jd.dX("{Flight:1b,Explosions:[0:{Type:0b,Colors:[2437522,14602026,]}]}"));
        }
    }

    @Override
    public void startAnimation(C05158_eH c05158_eH) {
        super.startAnimation(c05158_eH);
        c05158_eH.a(this.lighter);
        c05158_eH.o(0.0f);
    }

    @Override
    public void stopAnimation(C05158_eH c05158_eH) {
        super.stopAnimation(c05158_eH);
        c05158_eH.a((C02444_Vh)null);
        c05158_eH.o(0.0f);
    }

    @Override
    public void progressAnimation(C05158_eH c05158_eH, C05151_eA c05151_eA, int n, float f2) {
        int n2;
        Vector4f vector4f;
        C05152_eB c05152_eB = c05151_eA.pF.get("misc_bone_3");
        c05158_eH.o(C03980_agw.f((float)n + f2, this.tick(74), this.tick(84), this.tick(101), this.tick(115)));
        if (n >= this.tick(115) && n < this.tick(155) && n % 3 == 0) {
            vector4f = c05158_eH.a(c05151_eA.pF.get("misc_bone_2"), 0.0f, 0.0f, 0.0f, f2);
            for (n2 = 0; n2 < 2; ++n2) {
                c05158_eH.a(C03456_aOl.EXPLODE, (double)vector4f.x, (double)vector4f.y, (double)vector4f.z, (double)this.rand(0.5f), 0.0, (double)this.rand(0.5f));
            }
        }
        if (n >= this.tick(101) && n < this.tick(153) && n % 5 == 0) {
            vector4f = c05158_eH.a(c05152_eB, 0.0f, -0.1f, 0.0f, f2);
            c05158_eH.a(C03456_aOl.FLAME, (double)vector4f.x, (double)vector4f.y, (double)vector4f.z, 0.0, (double)-0.1f, 0.0);
        }
        if (n >= this.tick(153) && n < this.tick(165)) {
            vector4f = c05158_eH.a(c05152_eB, 0.0f, -0.1f, 0.0f, f2);
            c05158_eH.a(C03456_aOl.END_ROD, (double)vector4f.x, (double)vector4f.y, (double)vector4f.z, (double)this.rand(0.1f), (double)this.rand(0.1f), (double)this.rand(0.1f));
        }
        if (n == this.tick(160)) {
            vector4f = c05158_eH.a(c05152_eB, 0.0f, 0.0f, 0.0f, f2);
            for (n2 = 0; n2 < 15; ++n2) {
                this.spawnParticle(c05158_eH, C03456_aOl.EXPLODE, vector4f.x, vector4f.y, vector4f.z, 0.01f);
            }
            c05158_eH.a(vector4f.x, (double)vector4f.y, (double)vector4f.z, 0.0, 0.0, 0.0, this.firework);
            float f3 = 0.75f;
            Vector4f vector4f2 = C07002_bi.bBU();
            Vector4f vector4f3 = C07002_bi.bBU();
            Vector4f vector4f4 = C07002_bi.bBU();
            Vector4f vector4f5 = C07002_bi.bBU();
            Vector4f vector4f6 = C07002_bi.bBU();
            Vector4f vector4f7 = C07002_bi.bBU();
            this.drawParticleLine(c05158_eH, C03456_aOl.END_ROD, 40, (Vector4fc[])new Vector4f[]{vector4f2.set((Vector4fc)c05158_eH.a(c05152_eB, 2.75f * f3, 0.5f * f3, 0.0f, f2)), vector4f3.set((Vector4fc)c05158_eH.a(c05152_eB, 1.75f * f3, 0.5f * f3, 0.0f, f2)), vector4f4.set((Vector4fc)c05158_eH.a(c05152_eB, 1.75f * f3, 0.0f * f3, 0.0f, f2)), vector4f5.set((Vector4fc)c05158_eH.a(c05152_eB, 2.75f * f3, 0.0f * f3, 0.0f, f2)), vector4f6.set((Vector4fc)c05158_eH.a(c05152_eB, 2.75f * f3, -0.5f * f3, 0.0f, f2)), vector4f7.set((Vector4fc)c05158_eH.a(c05152_eB, 1.75f * f3, -0.5f * f3, 0.0f, f2))});
            this.drawParticleLine(c05158_eH, C03456_aOl.END_ROD, 40, (Vector4fc[])new Vector4f[]{vector4f2.set((Vector4fc)c05158_eH.a(c05152_eB, 1.25f * f3, 0.5f * f3, 0.0f, f2)), vector4f3.set((Vector4fc)c05158_eH.a(c05152_eB, 0.25f * f3, 0.5f * f3, 0.0f, f2)), vector4f4.set((Vector4fc)c05158_eH.a(c05152_eB, 0.25f * f3, -0.5f * f3, 0.0f, f2)), vector4f5.set((Vector4fc)c05158_eH.a(c05152_eB, 1.25f * f3, -0.5f * f3, 0.0f, f2)), vector4f6.set((Vector4fc)c05158_eH.a(c05152_eB, 1.25f * f3, 0.5f * f3, 0.0f, f2))});
            this.drawParticleLine(c05158_eH, C03456_aOl.END_ROD, 40, (Vector4fc[])new Vector4f[]{vector4f2.set((Vector4fc)c05158_eH.a(c05152_eB, -0.25f * f3, 0.5f * f3, 0.0f, f2)), vector4f3.set((Vector4fc)c05158_eH.a(c05152_eB, -1.25f * f3, 0.5f * f3, 0.0f, f2)), vector4f4.set((Vector4fc)c05158_eH.a(c05152_eB, -1.25f * f3, 0.0f * f3, 0.0f, f2)), vector4f5.set((Vector4fc)c05158_eH.a(c05152_eB, -0.25f * f3, 0.0f * f3, 0.0f, f2)), vector4f6.set((Vector4fc)c05158_eH.a(c05152_eB, -0.25f * f3, -0.5f * f3, 0.0f, f2)), vector4f7.set((Vector4fc)c05158_eH.a(c05152_eB, -1.25f * f3, -0.5f * f3, 0.0f, f2))});
            this.drawParticleLine(c05158_eH, C03456_aOl.END_ROD, 40, (Vector4fc[])new Vector4f[]{vector4f2.set((Vector4fc)c05158_eH.a(c05152_eB, -1.75f * f3, 0.5f * f3, 0.0f, f2)), vector4f3.set((Vector4fc)c05158_eH.a(c05152_eB, -2.75f * f3, 0.5f * f3, 0.0f, f2)), vector4f4.set((Vector4fc)c05158_eH.a(c05152_eB, -2.75f * f3, -0.5f * f3, 0.0f, f2)), vector4f5.set((Vector4fc)c05158_eH.a(c05152_eB, -1.75f * f3, -0.5f * f3, 0.0f, f2)), vector4f6.set((Vector4fc)c05158_eH.a(c05152_eB, -1.75f * f3, 0.5f * f3, 0.0f, f2))});
        }
    }

    private void drawParticleLine(C05158_eH c05158_eH, C03456_aOl c03456_aOl, int n, Vector4fc[] vector4fcArray) {
        int n2 = n / vector4fcArray.length;
        if (n2 <= 0) {
            return;
        }
        Vector4fc vector4fc = vector4fcArray[0];
        for (int i = 0; i < vector4fcArray.length; ++i) {
            Vector4fc vector4fc2 = vector4fcArray[i];
            for (int j = 0; j < n2; ++j) {
                float f2 = C03980_agw.e(vector4fc.x(), vector4fc2.x(), (float)j / (float)n2);
                float f3 = C03980_agw.e(vector4fc.y(), vector4fc2.y(), (float)j / (float)n2);
                float f4 = C03980_agw.e(vector4fc.z(), vector4fc2.z(), (float)j / (float)n2);
                c05158_eH.a(c03456_aOl, (double)(f2 + this.rand(0.05f)), (double)(f3 + this.rand(0.05f)), (double)(f4 + this.rand(0.05f)), 0.0, 0.0, 0.0);
            }
            vector4fc = vector4fc2;
        }
        c05158_eH.a(c03456_aOl, (double)vector4fc.x(), (double)vector4fc.y(), (double)vector4fc.z(), 0.0, 0.0, 0.0);
    }
}

