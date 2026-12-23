/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3i
 *  org.joml.Vector3ic
 */
package net.badlion.a;

import java.util.EnumMap;
import java.util.Map;
import net.badlion.a.C02491_Wb;
import net.badlion.a.C02677_aAA;
import net.badlion.a.C02680_aAD;
import net.badlion.a.C02685_aAI;
import net.badlion.a.C02723_aAu;
import net.badlion.a.C02724_aAv;
import net.badlion.a.C02771_aBp;
import org.joml.Vector3i;
import org.joml.Vector3ic;

public abstract class C02726_aAx {
    private final Map<C02680_aAD, C02723_aAu> cqJ = new EnumMap<C02680_aAD, C02723_aAu>(C02680_aAD.class);
    private final C02491_Wb.N03367_a cqK;
    private final Vector3i cqL = new Vector3i();

    protected C02726_aAx(C02491_Wb.N03367_a n03367_a) {
        this.cqK = n03367_a;
        for (C02680_aAD c02680_aAD : C02680_aAD.SKIN_FACE_TYPES) {
            C02723_aAu c02723_aAu = this.a(c02680_aAD);
            this.cqJ.put(c02680_aAD, c02723_aAu);
            Vector3i vector3i = c02680_aAD.getDirX().mul(c02723_aAu.getSizeX(), new Vector3i()).absolute();
            Vector3i vector3i2 = c02680_aAD.getDirY().mul(c02723_aAu.getSizeY(), new Vector3i()).absolute();
            this.cqL.max((Vector3ic)vector3i.add((Vector3ic)vector3i2));
        }
    }

    public abstract C02723_aAu a(C02680_aAD var1);

    public abstract boolean a(C02771_aBp var1);

    public abstract float bpp();

    public abstract float bpq();

    public abstract float bpr();

    public float bim() {
        return ((float)this.cqL.x + this.bpu()) / (float)this.cqL.x;
    }

    public float bin() {
        return ((float)this.cqL.y + this.bpu()) / (float)this.cqL.y;
    }

    public float bps() {
        return ((float)this.cqL.z + this.bpu()) / (float)this.cqL.z;
    }

    public void a(C02677_aAA c02677_aAA, C02724_aAv c02724_aAv, C02771_aBp c02771_aBp) {
        C02685_aAI c02685_aAI = c02724_aAv.e(this.cqK);
        for (C02680_aAD c02680_aAD : C02680_aAD.SKIN_FACE_TYPES) {
            C02723_aAu c02723_aAu = this.b(c02680_aAD);
            c02723_aAu.a(c02677_aAA, c02685_aAI, this.cqL, c02771_aBp);
        }
        c02685_aAI.finish();
    }

    public C02723_aAu b(C02680_aAD c02680_aAD) {
        return this.cqJ.get((Object)c02680_aAD);
    }

    public C02491_Wb.N03367_a bpt() {
        return this.cqK;
    }

    protected float bpu() {
        return 0.5f;
    }
}

