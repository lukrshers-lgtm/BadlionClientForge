/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import java.util.Map;
import java.util.Objects;
import net.badlion.a.C02438_Vb;
import net.badlion.a.C02448_Vl;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02490_Wa;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05234_fe;
import org.lwjgl.opengl.GL11;

public class C06476_r
extends C04054_aiQ {
    public static final C02474_WK bln = C05125_db.jd.n("skyblockaddons", "lock.png");
    private int blo = -1;
    private int blp = -1;
    private boolean blq;
    private int blr = -1;
    private int bls = -1;

    public boolean aFa() {
        return this.blq;
    }

    public void fg(boolean bl) {
        C02438_Vb c02438_Vb = C05125_db.minecraft.UQ().Zi();
        this.blq = c02438_Vb == null || !c02438_Vb.ZU() ? false : bl;
        if (!this.blq) {
            this.blp = -1;
        }
    }

    public int aFb() {
        return this.blp;
    }

    public int aFc() {
        return this.blo;
    }

    public void fn(int n) {
        this.blo = n;
    }

    public void a(C02448_Vl c02448_Vl) {
        C02438_Vb c02438_Vb = C05125_db.minecraft.UQ().Zi();
        if (this.blp != -1) {
            c02448_Vl = c02438_Vb.cK(this.blp);
        }
        this.blr = c02448_Vl != null ? c02448_Vl.getX() + 8 : -1;
        this.bls = c02448_Vl != null ? c02448_Vl.getY() + 8 : -1;
    }

    public Integer a(int n, C04083_ait c04083_ait) {
        if (!C06476_r.aFd()) {
            return null;
        }
        return c04083_ait.aDC().get(n);
    }

    public void b(int n, C04083_ait c04083_ait) {
        if (!(c04083_ait.aCG() && C04617_asx.isOnSkyblock() && C06476_r.aFd())) {
            return;
        }
        if (this.a(n, c04083_ait) != null) {
            C02448_Vl c02448_Vl = C05125_db.minecraft.UQ().Zi().cK(n);
            if (c02448_Vl == null) {
                return;
            }
            float f2 = c02448_Vl.getX();
            float f3 = c02448_Vl.getY();
            float f4 = f2 + 16.0f;
            float f5 = f3 + 16.0f;
            C05125_db.iW.aet();
            C05125_db.iW.aeb();
            C05125_db.iW.aeo();
            C05125_db.iW.adX();
            GL11.glEnable((int)2848);
            C02490_Wa c02490_Wa = C05125_db.jb;
            c02490_Wa.p(1.5);
            c02490_Wa.m(1, false);
            c02490_Wa.a(f2, f3, 0.0f, f4, f3, 0.0f, 0.0f, 0.5f, 1.0f, 1.0f);
            c02490_Wa.a(f4, f3, 0.0f, f4, f5, 0.0f, 0.0f, 0.5f, 1.0f, 1.0f);
            c02490_Wa.a(f4, f5, 0.0f, f2, f5, 0.0f, 0.0f, 0.5f, 1.0f, 1.0f);
            c02490_Wa.a(f2, f5, 0.0f, f2, f3, 0.0f, 0.0f, 0.5f, 1.0f, 1.0f);
            c02490_Wa.RI();
            c02490_Wa.p(1.0);
            GL11.glDisable((int)2848);
            C05125_db.iW.adW();
            C05125_db.iW.aen();
            C05125_db.iW.aea();
            C05125_db.iW.aeu();
        }
    }

    @C04045_aiH
    private void a(C05234_fe c05234_fe) {
        if (!C06476_r.aFd()) {
            return;
        }
        if (this.blo == -1 || this.blr == -1 || this.bls == -1) {
            return;
        }
        C02438_Vb c02438_Vb = C05125_db.minecraft.UQ().Zi();
        if (C04054_aiQ.getSkyblockAddons().aCG()) {
            C02448_Vl c02448_Vl;
            boolean bl;
            Integer n = this.a(this.blo, C04054_aiQ.getSkyblockAddons());
            boolean bl2 = n != null;
            boolean bl3 = bl = this.blp != -1 && this.blq;
            if (!bl2 && !bl) {
                return;
            }
            C02448_Vl c02448_Vl2 = bl2 ? c02438_Vb.cK(this.blo) : null;
            C02448_Vl c02448_Vl3 = c02448_Vl = bl2 ? c02438_Vb.cK(n - c02438_Vb.ZV()) : null;
            if (bl2 && c02448_Vl != null && c02448_Vl2 != null || bl) {
                float f2;
                float f3;
                C02508_Ws c02508_Ws = C05125_db.minecraft.UT();
                float f4 = this.blr;
                float f5 = this.bls;
                if (bl2 && (!this.blq || this.blp == -1)) {
                    f3 = c02448_Vl.getX() + 8;
                    f2 = c02448_Vl.getY() + 8;
                } else {
                    int n2 = C05125_db.minecraft.kY() * C05125_db.minecraft.UK() / C05125_db.minecraft.UI();
                    int n3 = C05125_db.minecraft.UL() - C05125_db.minecraft.kZ() * C05125_db.minecraft.UL() / C05125_db.minecraft.UJ() - 1;
                    f3 = n2 - c02508_Ws.getGuiLeft();
                    f2 = n3 - c02508_Ws.afU();
                }
                C05125_db.iW.aet();
                if (C05125_db.getInstance().fr().is1_16()) {
                    C05125_db.iW.s(-c02508_Ws.getGuiLeft(), -c02508_Ws.afU(), 0.0f);
                } else if (C05125_db.getInstance().fr() != C02749_aBT.v1_12) {
                    C05125_db.iW.s(c02508_Ws.getGuiLeft(), c02508_Ws.afU(), 0.0f);
                }
                C05125_db.iW.adY();
                C05125_db.iW.aeo();
                GL11.glEnable((int)2848);
                C02490_Wa c02490_Wa = C05125_db.jb;
                c02490_Wa.p(2.5);
                c02490_Wa.m(1, false);
                if (bl2 && this.aFa()) {
                    c02490_Wa.a(f4, f5, 0.0f, f3, f2, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f);
                } else {
                    c02490_Wa.a(f4, f5, 0.0f, f3, f2, 0.0f, 0.0f, 0.5f, 1.0f, 1.0f);
                }
                c02490_Wa.RI();
                c02490_Wa.p(1.0);
                GL11.glDisable((int)2848);
                C05125_db.iW.aen();
                C05125_db.iW.adZ();
                C05125_db.iW.aeu();
            }
        }
    }

    public void a(C04083_ait c04083_ait) {
        if (!C04617_asx.isOnSkyblock() || !C06476_r.aFd()) {
            return;
        }
        if (c04083_ait.aCE() && c04083_ait.aDB().contains(this.blo)) {
            return;
        }
        if (this.blp == -1 && this.a(this.blo, c04083_ait) != null) {
            this.c(this.blo, c04083_ait);
        } else if (this.blp == -1) {
            this.blp = this.blo;
        } else {
            if (this.blp != this.blo) {
                boolean bl = this.blp - 36 >= 0;
                boolean bl2 = this.blo - 36 >= 0;
                int n = bl ? this.blo : this.blp;
                int n2 = (bl ? this.blp : this.blo) - 36;
                if (this.a(n, c04083_ait) == null && (bl || bl2)) {
                    this.a(n, n2, c04083_ait);
                }
            }
            this.blp = -1;
        }
    }

    private void a(int n, int n2, C04083_ait c04083_ait) {
        int n3 = n2 + 36;
        c04083_ait.aDC().put(n, n3);
        c04083_ait.aDC().put(n3, n);
    }

    private void c(int n, C04083_ait c04083_ait) {
        Integer n2 = c04083_ait.aDC().remove(n);
        if (n2 != null) {
            c04083_ait.aDC().remove(n2);
            for (Map.Entry<Integer, Integer> entry : c04083_ait.aDC().entrySet()) {
                if (!Objects.equals(entry.getValue(), n2)) continue;
                c04083_ait.aDC().put(entry.getValue(), entry.getKey());
                return;
            }
        }
    }

    private static boolean aFd() {
        C02438_Vb c02438_Vb = C05125_db.minecraft.UQ().Zi();
        return c02438_Vb != null && c02438_Vb.ZU();
    }
}

