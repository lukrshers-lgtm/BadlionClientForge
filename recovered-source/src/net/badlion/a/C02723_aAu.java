/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2i
 *  org.joml.Vector3i
 */
package net.badlion.a;

import net.badlion.a.C02677_aAA;
import net.badlion.a.C02680_aAD;
import net.badlion.a.C02685_aAI;
import net.badlion.a.C02726_aAx;
import net.badlion.a.C02727_aAy;
import net.badlion.a.C02771_aBp;
import org.joml.Vector2i;
import org.joml.Vector3i;

public class C02723_aAu {
    private final C02726_aAx cqu;
    private final C02680_aAD cqv;
    private final Vector2i cqw;
    private final int sizeX;
    private final int sizeY;
    private final C02727_aAy[][] cqx;

    public C02723_aAu(C02726_aAx c02726_aAx, C02680_aAD c02680_aAD, Vector2i vector2i, int n, int n2) {
        this.cqu = c02726_aAx;
        this.cqv = c02680_aAD;
        this.cqw = vector2i;
        this.sizeX = n;
        this.sizeY = n2;
        this.cqx = new C02727_aAy[n][n2];
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < n2; ++j) {
                this.cqx[i][j] = new C02727_aAy(this, new Vector2i(i, j));
            }
        }
    }

    public void a(C02677_aAA c02677_aAA, C02685_aAI c02685_aAI, Vector3i vector3i, C02771_aBp c02771_aBp) {
        C02727_aAy[][] c02727_aAyArray = this.cqx;
        int n = c02727_aAyArray.length;
        for (int i = 0; i < n; ++i) {
            C02727_aAy[] c02727_aAyArray2;
            for (C02727_aAy c02727_aAy : c02727_aAyArray2 = c02727_aAyArray[i]) {
                c02727_aAy.a(c02677_aAA, c02685_aAI, vector3i, c02771_aBp);
            }
        }
    }

    public C02680_aAD bpi() {
        return this.cqv;
    }

    public C02726_aAx bpj() {
        return this.cqu;
    }

    public C02727_aAy b(Vector2i vector2i) {
        return this.cqx[vector2i.x][vector2i.y];
    }

    public Vector2i bpk() {
        return this.cqw;
    }

    public int getSizeX() {
        return this.sizeX;
    }

    public int getSizeY() {
        return this.sizeY;
    }
}

