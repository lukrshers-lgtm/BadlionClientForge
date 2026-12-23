/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.opengl.GL20
 *  org.lwjgl.opengl.GL30
 */
package net.badlion.a;

import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C01841_KN;
import net.badlion.a.C01948_MO;
import net.badlion.a.C01949_MP;
import net.badlion.a.C01953_MT;
import net.badlion.a.C01954_MU;
import net.badlion.a.C01958_MY;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06925_aK;
import org.apache.commons.lang3.mutable.MutableInt;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public class C01957_MX {
    private final Map<MutableInt, C01954_MU> aqs = new HashMap<MutableInt, C01954_MU>();
    private final List<MutableInt> aqt = new ArrayList<MutableInt>();
    private final List<MutableInt> aqu = new ArrayList<MutableInt>();
    private final boolean aqx;
    private boolean aqv = false;
    private int aqy;
    private final int aqp;
    private final C06925_aK aqq;
    private int aqr;
    private boolean azY = false;

    public C01957_MX(boolean bl) {
        this.aqx = bl;
        this.aqq = new C06925_aK();
        if (this.aqx) {
            this.aqy = GL30.glGenVertexArrays();
            GL30.glBindVertexArray((int)this.aqy);
        }
        this.aqp = GL15.glGenBuffers();
        GL15.glBindBuffer((int)34962, (int)this.aqp);
        GL15.glBufferData((int)34962, (FloatBuffer)this.aqq.bBA(), (int)35048);
        if (this.aqx) {
            GL20.glEnableVertexAttribArray((int)0);
            GL20.glVertexAttribPointer((int)0, (int)3, (int)5126, (boolean)false, (int)36, (long)0L);
            GL20.glEnableVertexAttribArray((int)1);
            GL20.glVertexAttribPointer((int)1, (int)2, (int)5126, (boolean)false, (int)36, (long)12L);
            GL20.glEnableVertexAttribArray((int)2);
            GL20.glVertexAttribPointer((int)2, (int)4, (int)5126, (boolean)false, (int)36, (long)20L);
            GL30.glBindVertexArray((int)C05125_db.iW.aeJ());
        }
        GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
    }

    public float a(C01841_KN c01841_KN, C01949_MP c01949_MP, MutableInt mutableInt, C01953_MT c01953_MT, float f2, float f3, float f4, C02555_Xm c02555_Xm, C01948_MO c01948_MO, C01948_MO c01948_MO2, int n, int n2, int n3, int n4, boolean bl) {
        boolean bl2;
        C01954_MU c01954_MU = this.aqs.get(mutableInt);
        if (mutableInt.intValue() == -1 || c01954_MU == null) {
            if (mutableInt.intValue() == -1) {
                mutableInt.setValue(C05125_db.jn.bCb());
            }
            c01954_MU = new C01954_MU(c01841_KN);
            this.aqt.add(mutableInt);
            this.aqs.put(mutableInt, c01954_MU);
            c01954_MU.a(c01949_MP, c01953_MT, f2, f3, f4, c02555_Xm, c01948_MO, c01948_MO2, n, n2, n3, n4, bl, true);
            this.aqv = true;
            return c01954_MU.getWidth();
        }
        this.aqt.add(mutableInt);
        boolean bl3 = c01954_MU.a(c01949_MP, c01953_MT, f2, f3, f4, c02555_Xm, c01948_MO, c01948_MO2, n, n2, n3, n4, bl, c01954_MU.PI());
        if (bl3) {
            this.aqv = true;
        }
        if (!(bl2 = this.aqu.remove(mutableInt))) {
            this.aqv = true;
        }
        return c01954_MU.getWidth();
    }

    public boolean shouldRender() {
        this.validate();
        if (this.aqv || !this.aqu.isEmpty()) {
            this.Lt();
            this.aqv = false;
            this.aqu.clear();
        }
        return !this.aqt.isEmpty();
    }

    private void Lt() {
        this.validate();
        this.aqq.clear();
        this.aqr = 0;
        for (MutableInt mutableInt : this.aqt) {
            C01954_MU c01954_MU = this.aqs.get(mutableInt);
            if (c01954_MU == null) continue;
            float[] fArray = c01954_MU.PH();
            if (this.aqx) {
                this.aqr += c01954_MU.PE() * 6;
                this.aqq.a(c01954_MU.PF(), 0, c01954_MU.PE() * 54);
                if (fArray == null) continue;
                this.aqr += c01954_MU.PG() * 6;
                this.aqq.a(fArray, 0, c01954_MU.PG() * 54);
                continue;
            }
            this.aqr += c01954_MU.PE() * 4;
            this.aqq.a(c01954_MU.PF(), 0, c01954_MU.PE() * 36);
            if (fArray == null) continue;
            this.aqr += c01954_MU.PG() * 4;
            this.aqq.a(fArray, 0, c01954_MU.PG() * 36);
        }
        this.aqq.flip();
        GL15.glBindBuffer((int)34962, (int)this.aqp);
        GL15.glBufferData((int)34962, (FloatBuffer)this.aqq.bBA(), (int)35048);
        GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
    }

    public void PK() {
        this.validate();
        for (MutableInt mutableInt : this.aqt) {
            C01954_MU c01954_MU = this.aqs.get(mutableInt);
            if (c01954_MU == null) continue;
            c01954_MU.PJ();
        }
    }

    public void finish() {
        this.validate();
        this.aqu.addAll(this.aqt);
        this.aqt.clear();
    }

    public void destroy() {
        this.azY = true;
        this.aqq.clear();
        C05125_db.jp.m(new C01958_MY(this));
    }

    public void ar(int n, int n2) {
        for (C01954_MU c01954_MU : this.aqs.values()) {
            c01954_MU.aq(n, n2);
        }
        this.aqv = true;
    }

    private void validate() {
        if (this.azY) {
            throw new IllegalStateException("Destroyed menu font buffer is still being used!");
        }
    }

    public C06925_aK PL() {
        return this.aqq;
    }

    public int PM() {
        return this.aqy;
    }

    public int PN() {
        return this.aqp;
    }

    public int PO() {
        return this.aqr;
    }

    public List<MutableInt> PP() {
        return this.aqu;
    }

    public List<MutableInt> PQ() {
        return this.aqt;
    }

    public Map<MutableInt, C01954_MU> PR() {
        return this.aqs;
    }

    static /* synthetic */ int b(C01957_MX c01957_MX) {
        return c01957_MX.aqp;
    }

    static /* synthetic */ boolean c(C01957_MX c01957_MX) {
        return c01957_MX.aqx;
    }

    static /* synthetic */ int d(C01957_MX c01957_MX) {
        return c01957_MX.aqy;
    }
}

