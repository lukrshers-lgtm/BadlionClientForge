/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2f
 *  org.joml.Vector2i
 *  org.joml.Vector2ic
 *  org.joml.Vector3i
 */
package net.badlion.a;

import net.badlion.a.C02677_aAA;
import net.badlion.a.C02679_aAC;
import net.badlion.a.C02680_aAD;
import net.badlion.a.C02682_aAF;
import net.badlion.a.C02683_aAG;
import net.badlion.a.C02685_aAI;
import net.badlion.a.C02723_aAu;
import net.badlion.a.C02726_aAx;
import net.badlion.a.C02771_aBp;
import org.joml.Vector2f;
import org.joml.Vector2i;
import org.joml.Vector2ic;
import org.joml.Vector3i;

public class C02727_aAy {
    private final C02723_aAu cqM;
    private final Vector2i cqN;

    C02727_aAy(C02723_aAu c02723_aAu, Vector2i vector2i) {
        this.cqM = c02723_aAu;
        this.cqN = vector2i;
    }

    public void a(C02677_aAA c02677_aAA, C02685_aAI c02685_aAI, Vector3i vector3i, C02771_aBp c02771_aBp) {
        int n = this.b(c02771_aBp);
        if (C02727_aAy.hA(n)) {
            return;
        }
        boolean bl = C02727_aAy.hB(n);
        Vector3i vector3i2 = this.g(vector3i);
        Vector2f vector2f = this.c(c02771_aBp);
        C02683_aAG c02683_aAG = new C02683_aAG(vector3i2.x, vector3i2.y, vector3i2.z, vector2f.x, vector2f.y, n);
        C02680_aAD c02680_aAD = this.cqM.bpi();
        if (c02677_aAA == C02677_aAA.FANCY) {
            c02683_aAG.c(c02680_aAD);
        }
        boolean bl2 = false;
        for (C02679_aAC c02679_aAC : C02679_aAC.directions()) {
            C02727_aAy c02727_aAy = this.a(c02679_aAC, vector3i);
            C02680_aAD c02680_aAD2 = c02680_aAD.getRelativeFace(c02679_aAC);
            int n2 = c02727_aAy.b(c02771_aBp);
            if ((c02677_aAA != C02677_aAA.FANCY || bl && C02727_aAy.hB(n2)) && (c02677_aAA != C02677_aAA.FAST || !C02727_aAy.hA(n2))) continue;
            c02683_aAG.c(c02680_aAD2);
            bl2 = true;
        }
        if (bl2 && this.bpv()) {
            c02683_aAG.c(c02680_aAD.getOpposite());
        }
        Object object = bl ? C02682_aAF.SOLID : C02682_aAF.TRANSPARENT;
        c02685_aAI.a((C02682_aAF)((Object)object), c02683_aAG);
    }

    private C02727_aAy a(C02679_aAC c02679_aAC, Vector3i vector3i) {
        Vector2i vector2i = this.cqN.add((Vector2ic)c02679_aAC.getVector(), new Vector2i());
        int n = this.cqM.getSizeX();
        int n2 = this.cqM.getSizeY();
        if (vector2i.x < 0 || vector2i.y < 0 || vector2i.x >= n || vector2i.y >= n2) {
            C02680_aAD c02680_aAD = this.cqM.bpi();
            C02680_aAD c02680_aAD2 = c02680_aAD.getRelativeFace(c02679_aAC);
            C02726_aAx c02726_aAx = this.cqM.bpj();
            C02723_aAu c02723_aAu = c02726_aAx.b(c02680_aAD2);
            Vector3i vector3i2 = c02680_aAD.toWorldCoordinates(this.cqN, vector3i);
            Vector2i vector2i2 = c02680_aAD2.fromWorldCoordinates(vector3i2, vector3i);
            return c02723_aAu.b(vector2i2);
        }
        return this.cqM.b(vector2i);
    }

    private int b(C02771_aBp c02771_aBp) {
        Vector2i vector2i = this.bpw();
        return c02771_aBp.bN(vector2i.x, vector2i.y);
    }

    private boolean bpv() {
        return this.cqN.x == 0 || this.cqN.y == 0 || this.cqN.x == this.cqM.getSizeX() - 1 || this.cqN.y == this.cqM.getSizeY() - 1;
    }

    private Vector3i g(Vector3i vector3i) {
        C02680_aAD c02680_aAD = this.cqM.bpi();
        return c02680_aAD.toWorldCoordinates(this.cqN, vector3i);
    }

    private Vector2i bpw() {
        return this.cqM.bpk().add((Vector2ic)this.cqN, new Vector2i());
    }

    private Vector2f c(C02771_aBp c02771_aBp) {
        Vector2i vector2i = this.bpw();
        return new Vector2f(((float)vector2i.x + 0.5f) / (float)c02771_aBp.getWidth(), ((float)vector2i.y + 0.5f) / (float)c02771_aBp.getHeight());
    }

    private static boolean hA(int n) {
        int n2 = n >> 24 & 0xFF;
        return n2 <= 25;
    }

    private static boolean hB(int n) {
        int n2 = n >> 24 & 0xFF;
        return n2 == 255;
    }
}

