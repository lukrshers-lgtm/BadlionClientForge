/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import net.badlion.a.C02358_UA;
import net.badlion.a.C02552_Xj;
import net.badlion.a.C03795_adW;
import net.badlion.a.C03827_aeB;
import net.badlion.a.C03829_aeD;
import net.badlion.a.C03830_aeE;
import net.badlion.a.C03876_aey;
import net.badlion.a.C03877_aez;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.manager.buffer.C06416_g;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class C03828_aeC {
    private final List<C03827_aeB> children = new ArrayList<C03827_aeB>();
    private final C03795_adW aZK;
    private C02552_Xj aZv = C05125_db.minecraft.Vs().f(0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
    private boolean aZN = false;
    private int aZO = 0;
    private final IntBuffer[] aZP = new IntBuffer[C02358_UA.VALUES.length];
    private final IntBuffer[] aZQ = new IntBuffer[C02358_UA.VALUES.length];
    private int hash;

    public C03828_aeC(C03795_adW c03795_adW) {
        this.aZK = c03795_adW;
    }

    public void b(C03827_aeB c03827_aeB) {
        this.children.add(c03827_aeB);
        c03827_aeB.A(this::avz);
        this.avz();
    }

    private void avz() {
        C05125_db.jp.m(() -> {
            this.aZv = this.avB();
            this.aZO = this.children.stream().mapToInt(C03827_aeB::avr).max().orElse(0);
            for (int i = 0; i < C02358_UA.VALUES.length; ++i) {
                this.aZP[i] = null;
                this.aZQ[i] = null;
            }
        });
        this.aZN = true;
    }

    public boolean b(C06416_g c06416_g) {
        if (!this.aZN) {
            return false;
        }
        boolean bl = false;
        for (C03827_aeB c03827_aeB : this.children) {
            if (!c03827_aeB.b(c06416_g)) continue;
            bl = true;
        }
        return bl;
    }

    public void delete() {
        this.children.forEach(C03827_aeB::delete);
    }

    /*
     * WARNING - void declaration
     */
    public void a(C03877_aez c03877_aez, Vector3dc vector3dc) {
        boolean bl;
        if (this.aZO == 0) {
            return;
        }
        if (!this.avq()) {
            return;
        }
        double d2 = C05125_db.minecraft.getGameSettings().agr() * 16;
        d2 *= d2;
        boolean bl2 = bl = (C03828_aeC.a(vector3dc, this.aZv) > d2 || Math.pow(vector3dc.y() - this.aZv.ajg(), 2.0) > d2 || Math.pow(vector3dc.y() - this.aZv.ajj(), 2.0) > d2) && this.avA();
        if (this.hash != C03829_aeD.aZR) {
            for (int i = 0; i < C02358_UA.VALUES.length; ++i) {
                this.aZP[i] = null;
                this.aZQ[i] = null;
            }
            this.hash = C03829_aeD.aZR;
        }
        C03830_aeE c03830_aeE = c03877_aez.avs();
        C03830_aeE c03830_aeE2 = c03877_aez.avt();
        for (int i = 0; i < C02358_UA.VALUES.length; ++i) {
            if (!C03876_aey.N04982_a.a(i, vector3dc, this.aZv)) continue;
            boolean bl3 = C03876_aey.N04982_a.b(i, vector3dc, this.aZv);
            if (bl && bl3 && C03830_aeE.baf) {
                void var11_14;
                Object object = this.aZP[i];
                IntBuffer intBuffer = this.aZQ[i];
                if (object == null) {
                    object = this.q(i, c03830_aeE.auK());
                    IntBuffer intBuffer2 = this.r(i, c03830_aeE2.auK());
                    this.aZP[i] = object;
                    this.aZQ[i] = intBuffer2;
                }
                c03830_aeE.g(((IntBuffer)object).array());
                c03830_aeE2.g(var11_14.array());
                continue;
            }
            for (C03827_aeB c03827_aeB : this.children) {
                if (!bl && !c03827_aeB.a(vector3dc, d2) || !bl3 && !c03827_aeB.a(i, vector3dc)) continue;
                c03827_aeB.a(i, c03830_aeE);
                c03827_aeB.b(i, c03830_aeE2);
            }
        }
    }

    private IntBuffer q(int n, boolean bl) {
        IntBuffer intBuffer = IntBuffer.wrap(new int[this.children.size() * (bl ? 4 : 5)]);
        for (C03827_aeB c03827_aeB : this.children) {
            c03827_aeB.a(n, intBuffer, bl);
        }
        intBuffer.flip();
        return intBuffer;
    }

    private IntBuffer r(int n, boolean bl) {
        IntBuffer intBuffer = IntBuffer.wrap(new int[this.children.size() * (bl ? 4 : 5)]);
        for (C03827_aeB c03827_aeB : this.children) {
            c03827_aeB.b(n, intBuffer, bl);
        }
        intBuffer.flip();
        return intBuffer;
    }

    private boolean avA() {
        return C05125_db.minecraft.getRenderManager().d((float)this.aZv.ajf(), (float)this.aZv.ajg(), (float)this.aZv.ajh(), (float)this.aZv.aji(), (float)this.aZv.ajj(), (float)this.aZv.ajk());
    }

    private boolean avq() {
        return C05125_db.minecraft.getRenderManager().c((float)this.aZv.ajf(), (float)this.aZv.ajg(), (float)this.aZv.ajh(), (float)this.aZv.aji(), (float)this.aZv.ajj(), (float)this.aZv.ajk());
    }

    public double f(Vector3dc vector3dc) {
        double d2 = vector3dc.x() - (this.aZv.ajf() / 2.0 + this.aZv.aji() / 2.0);
        double d3 = vector3dc.z() - (this.aZv.ajh() / 2.0 + this.aZv.ajk() / 2.0);
        return d2 * d2 + d3 * d3;
    }

    public static double a(Vector3dc vector3dc, C02552_Xj c02552_Xj) {
        return C03828_aeC.max(vector3dc.distanceSquared(c02552_Xj.ajf(), vector3dc.y(), c02552_Xj.ajh()), vector3dc.distanceSquared(c02552_Xj.aji(), vector3dc.y(), c02552_Xj.ajh()), vector3dc.distanceSquared(c02552_Xj.ajf(), vector3dc.y(), c02552_Xj.ajk()), vector3dc.distanceSquared(c02552_Xj.aji(), vector3dc.y(), c02552_Xj.ajk()));
    }

    private static double max(double ... dArray) {
        double d2 = Double.MIN_VALUE;
        for (double d3 : dArray) {
            d2 = Math.max(d2, d3);
        }
        return d2;
    }

    private C02552_Xj avB() {
        List list = this.children.stream().filter(Objects::nonNull).map(C03827_aeB::avx).filter(Objects::nonNull).filter(c03876_aey -> c03876_aey.avp() > 0).map(C03876_aey::avo).collect(Collectors.toList());
        if (list.isEmpty()) {
            return C05125_db.minecraft.Vs().f(0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
        }
        C02552_Xj c02552_Xj = (C02552_Xj)list.get(0);
        Vector3d vector3d = new Vector3d(c02552_Xj.ajf(), c02552_Xj.ajg(), c02552_Xj.ajh());
        Vector3d vector3d2 = new Vector3d(c02552_Xj.aji(), c02552_Xj.ajj(), c02552_Xj.ajk());
        for (C02552_Xj c02552_Xj2 : list) {
            vector3d.x = Math.min(vector3d.x(), c02552_Xj2.ajf());
            vector3d.y = Math.min(vector3d.y(), c02552_Xj2.ajg());
            vector3d.z = Math.min(vector3d.z(), c02552_Xj2.ajk());
            vector3d2.x = Math.max(vector3d2.x(), c02552_Xj2.aji());
            vector3d2.y = Math.max(vector3d2.y(), c02552_Xj2.ajj());
            vector3d2.z = Math.max(vector3d2.z(), c02552_Xj2.ajk());
        }
        return C05125_db.minecraft.Vs().f(vector3d.x, vector3d.y, vector3d.z, vector3d2.x, vector3d2.y, vector3d2.z);
    }

    public int avr() {
        return this.aZO;
    }

    public void c(C03827_aeB c03827_aeB) {
        this.children.remove(c03827_aeB);
        this.avz();
    }

    public boolean avC() {
        return this.children.isEmpty();
    }

    public C03795_adW avD() {
        return this.aZK;
    }
}

