/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.joml.Vector3i
 *  org.joml.Vector3ic
 *  org.lwjgl.opengl.GL20
 *  org.lwjgl.opengl.GL30
 */
package net.badlion.a;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C01901_LU;
import net.badlion.a.C01902_LV;
import net.badlion.a.C01965_Mf;
import net.badlion.a.C01966_Mg;
import net.badlion.a.C02055_OP;
import net.badlion.a.C02428_VR;
import net.badlion.a.C02429_VS;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06920_aF;
import org.apache.commons.lang3.mutable.MutableInt;
import org.joml.Vector3i;
import org.joml.Vector3ic;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public class C01903_LW
implements C01901_LU {
    private final Map<MutableInt, C01966_Mg> atM = new HashMap<MutableInt, C01966_Mg>();
    private final MutableInt atN = new MutableInt();
    private boolean atO;
    private C02429_VS atP;
    private float atQ;
    private float atR = 0.0f;
    private float atS = 0.0f;
    private int atT;
    private final C02055_OP dS;
    public static int atU = 10;

    public C01903_LW() {
        if (!C05125_db.iW.aeE()) {
            this.dS = null;
            return;
        }
        this.dS = new C02055_OP(C01902_LV.MU(), C01902_LV.MV(), false);
        if (this.dS.getProgram() == -1) {
            return;
        }
        this.dS.enable();
        this.dS.dp("projectionMatrix");
        this.dS.dp("modelViewMatrix");
        this.dS.dp("renderView");
        this.dS.dp("defaultSampler");
        this.dS.dp("lightmapSampler");
        this.dS.dp("fogStart");
        this.dS.dp("fogEnd");
        this.dS.dp("fogColor");
        this.dS.dp("fogType");
        this.dS.dp("fogDensity");
        GL20.glUniform1i((int)this.dS.dq("defaultSampler"), (int)0);
        GL20.glUniform1i((int)this.dS.dq("lightmapSampler"), (int)1);
        this.dS.disable();
    }

    @Override
    public void a(Vector3i vector3i, Vector3i vector3i2) {
        Collection<C01966_Mg> collection = this.atM.values();
        for (C01966_Mg c01966_Mg : collection) {
            c01966_Mg.a(vector3i, vector3i2);
        }
    }

    @Override
    public void MT() {
        Collection<C01966_Mg> collection = this.atM.values();
        for (C01966_Mg c01966_Mg : collection) {
            c01966_Mg.MT();
        }
    }

    @Override
    public void a(ByteBuffer byteBuffer, Vector3i vector3i, int n, int[] nArray) {
        MutableInt mutableInt = this.atN;
        mutableInt.setValue(n);
        C01966_Mg c01966_Mg = this.atM.get(mutableInt);
        if (c01966_Mg == null) {
            c01966_Mg = new C01966_Mg();
            this.atM.put(new MutableInt(n), c01966_Mg);
        }
        c01966_Mg.a(byteBuffer, vector3i, n, nArray);
    }

    @Override
    public void a(Vector3i vector3i, int n) {
        MutableInt mutableInt = this.atN;
        mutableInt.setValue(n);
        C01966_Mg c01966_Mg = this.atM.get(mutableInt);
        if (c01966_Mg == null) {
            return;
        }
        c01966_Mg.a(vector3i, n);
    }

    @Override
    public void a(List<Vector3i> list, int n, double d2, double d3, double d4) {
        MutableInt mutableInt = this.atN;
        mutableInt.setValue(n);
        C01966_Mg c01966_Mg = this.atM.get(mutableInt);
        if (c01966_Mg == null) {
            return;
        }
        this.dS.enable();
        if (this.atT != C05125_db.iW.aei()) {
            this.atT = C05125_db.iW.aei();
            GL20.glUniform4f((int)this.dS.dq("fogColor"), (float)C02428_VR.adE(), (float)C02428_VR.adF(), (float)C02428_VR.adG(), (float)C02428_VR.adH());
        }
        if (C05125_db.iW.aef() != this.atR) {
            this.atR = C05125_db.iW.aef();
            GL20.glUniform1f((int)this.dS.dq("fogStart"), (float)this.atR);
        }
        if (C05125_db.iW.aeg() != this.atS) {
            this.atS = C05125_db.iW.aeg();
            GL20.glUniform1f((int)this.dS.dq("fogEnd"), (float)this.atS);
        }
        if (C05125_db.iW.aee() != this.atP || C02428_VR.adD() != this.atO) {
            this.atP = C05125_db.iW.aee();
            this.atO = C02428_VR.adD();
            GL20.glUniform1i((int)this.dS.dq("fogType"), (int)(!this.atO ? 0 : this.atP.ordinal()));
        }
        if (C05125_db.iW.aeh() != this.atQ) {
            this.atQ = C05125_db.iW.aeh();
            GL20.glUniform1f((int)this.dS.dq("fogDensity"), (float)this.atQ);
        }
        C06920_aF.matrixToBuffer(5889);
        C05125_db.jh.glUniformMatrix4(this.dS.dq("projectionMatrix"), false, C06920_aF.getMatrixBuffer(5889));
        C06920_aF.matrixToBuffer(5888);
        C05125_db.jh.glUniformMatrix4(this.dS.dq("modelViewMatrix"), false, C06920_aF.getMatrixBuffer(5888));
        if (n == 3) {
            this.a(list, d2, d3, d4, c01966_Mg);
        } else {
            c01966_Mg.a(list, n, d2, d3, d4);
        }
        this.dS.disable();
    }

    public void a(List<Vector3i> list, double d2, double d3, double d4, C01966_Mg c01966_Mg) {
        C01965_Mf c01965_Mf = null;
        Vector3i vector3i = null;
        ArrayList<Vector3i> arrayList = new ArrayList<Vector3i>();
        C01903_LW c01903_LW = (C01903_LW)C05125_db.jq.Ni();
        int n = c01903_LW.getShaderProgram().dq("renderView");
        Vector3i vector3i2 = new Vector3i();
        for (Vector3i vector3i3 : list) {
            C01965_Mf.a(vector3i3.x, vector3i3.y, vector3i3.z, atU, vector3i2);
            C01965_Mf c01965_Mf2 = c01966_Mg.auW.get(vector3i2);
            if (c01965_Mf2 == null) continue;
            if (c01965_Mf == null) {
                c01965_Mf = c01965_Mf2;
                vector3i = new Vector3i((Vector3ic)vector3i2);
            }
            if (!vector3i.equals((Object)vector3i2)) {
                Vector3i vector3i4 = c01965_Mf.Nz();
                GL20.glUniform3f((int)n, (float)((float)(d2 - (double)(vector3i4.x * 16 * atU))), (float)((float)(d3 - (double)(vector3i4.y * 16 * atU))), (float)((float)(d4 - (double)(vector3i4.z * 16 * atU))));
                c01965_Mf.x(arrayList);
                arrayList.clear();
                c01965_Mf = c01965_Mf2;
                vector3i = new Vector3i((Vector3ic)vector3i2);
            }
            arrayList.add(vector3i3);
        }
        if (!arrayList.isEmpty()) {
            Vector3i vector3i5 = c01965_Mf.Nz();
            GL20.glUniform3f((int)n, (float)((float)(d2 - (double)(vector3i5.x * 16 * atU))), (float)((float)(d3 - (double)(vector3i5.y * 16 * atU))), (float)((float)(d4 - (double)(vector3i5.z * 16 * atU))));
            c01965_Mf.x(arrayList);
        }
    }

    public C02055_OP getShaderProgram() {
        return this.dS;
    }

    public static void MX() {
        if (C05125_db.getInstance().fr().is1_18AndUp()) {
            int n = 32;
            GL20.glEnableVertexAttribArray((int)0);
            GL20.glVertexAttribPointer((int)0, (int)3, (int)5126, (boolean)false, (int)n, (long)0L);
            GL20.glEnableVertexAttribArray((int)1);
            GL20.glVertexAttribPointer((int)1, (int)4, (int)5121, (boolean)true, (int)n, (long)12L);
            GL20.glEnableVertexAttribArray((int)2);
            GL20.glVertexAttribPointer((int)2, (int)2, (int)5126, (boolean)false, (int)n, (long)16L);
            int n2 = 0;
            if (C05125_db.getInstance().ft()) {
                n2 = 1;
            }
            GL20.glEnableVertexAttribArray((int)(3 + n2));
            GL30.glVertexAttribIPointer((int)(3 + n2), (int)2, (int)5122, (int)n, (long)24L);
            GL20.glEnableVertexAttribArray((int)(4 + n2));
            GL20.glVertexAttribPointer((int)(4 + n2), (int)4, (int)5120, (boolean)true, (int)n, (long)28L);
        } else {
            int n = 28;
            GL20.glEnableVertexAttribArray((int)0);
            GL20.glVertexAttribPointer((int)0, (int)3, (int)5126, (boolean)false, (int)n, (long)0L);
            GL20.glEnableVertexAttribArray((int)1);
            GL20.glVertexAttribPointer((int)1, (int)4, (int)5121, (boolean)true, (int)n, (long)12L);
            GL20.glEnableVertexAttribArray((int)2);
            GL20.glVertexAttribPointer((int)2, (int)2, (int)5126, (boolean)false, (int)n, (long)16L);
            GL20.glEnableVertexAttribArray((int)3);
            GL20.glVertexAttribPointer((int)3, (int)2, (int)5122, (boolean)false, (int)n, (long)24L);
        }
    }
}

