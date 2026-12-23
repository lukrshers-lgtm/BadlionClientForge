/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.opengl.GL20
 */
package net.badlion.a;

import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01781_JG;
import net.badlion.a.C01784_JJ;
import net.badlion.a.C02055_OP;
import net.badlion.a.C03253_aKu;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06925_aK;
import net.badlion.clientcommon.util.C07028_cc;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;

public class C01783_JI {
    public static int amK = 54;
    private boolean amL = true;
    private int amM;
    private int amN;
    private FloatBuffer amO;
    private C06925_aK amP;
    private final C02055_OP dS;
    private int amQ;
    private int amR;
    private int amS;
    private int thickness;
    private int amT;
    private int amU;
    private int amV;
    private int amW;
    private int amX;
    private final List<C01781_JG> amY = new ArrayList<C01781_JG>();

    public C01783_JI() {
        this.dS = new C02055_OP(C01784_JJ.lK, C01784_JJ.anb, false, false);
        if (this.dS.getProgram() == 0) {
            this.amL = false;
            return;
        }
        GL20.glBindAttribLocation((int)this.dS.getProgram(), (int)0, (CharSequence)"position");
        GL20.glBindAttribLocation((int)this.dS.getProgram(), (int)1, (CharSequence)"texCoord");
        GL20.glBindAttribLocation((int)this.dS.getProgram(), (int)2, (CharSequence)"color");
        this.dS.RF();
        if (this.dS.getProgram() == -1) {
            this.amL = false;
            return;
        }
        this.amO = BufferUtils.createFloatBuffer((int)amK);
        this.amO.flip();
        this.amP = new C06925_aK();
        this.amN = GL15.glGenBuffers();
        this.amM = C03253_aKu.bDZ();
        C03253_aKu.iO(this.amM);
        GL15.glBindBuffer((int)34962, (int)this.amN);
        GL15.glBufferData((int)34962, (FloatBuffer)this.amO, (int)35048);
        GL20.glEnableVertexAttribArray((int)0);
        GL20.glVertexAttribPointer((int)0, (int)3, (int)5126, (boolean)false, (int)36, (long)0L);
        GL20.glEnableVertexAttribArray((int)1);
        GL20.glVertexAttribPointer((int)1, (int)2, (int)5126, (boolean)false, (int)36, (long)12L);
        GL20.glEnableVertexAttribArray((int)2);
        GL20.glVertexAttribPointer((int)2, (int)4, (int)5126, (boolean)false, (int)36, (long)20L);
        C03253_aKu.iO(C05125_db.iW.aeJ());
        this.dS.enable();
        this.amQ = GL20.glGetUniformLocation((int)this.dS.getProgram(), (CharSequence)"projectionMatrix");
        this.amR = GL20.glGetUniformLocation((int)this.dS.getProgram(), (CharSequence)"windowSize");
        this.amS = GL20.glGetUniformLocation((int)this.dS.getProgram(), (CharSequence)"rounding");
        this.thickness = GL20.glGetUniformLocation((int)this.dS.getProgram(), (CharSequence)"thickness");
        this.amT = GL20.glGetUniformLocation((int)this.dS.getProgram(), (CharSequence)"gradientColor");
        this.amU = GL20.glGetUniformLocation((int)this.dS.getProgram(), (CharSequence)"topColor");
        this.amV = GL20.glGetUniformLocation((int)this.dS.getProgram(), (CharSequence)"bottomColor");
        this.amW = GL20.glGetUniformLocation((int)this.dS.getProgram(), (CharSequence)"leftColor");
        this.amX = GL20.glGetUniformLocation((int)this.dS.getProgram(), (CharSequence)"rightColor");
        this.dS.disable();
        GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
    }

    public void a(C01781_JG c01781_JG) {
        if (this.JS()) {
            this.amY.add(c01781_JG);
            return;
        }
        this.dS.enable();
        this.b(c01781_JG);
        C06920_aF.matrixToBuffer(5889);
        C05125_db.jh.glUniformMatrix4(this.amQ, false, C06920_aF.getMatrixBuffer(5889));
        this.a(c01781_JG, true);
        boolean bl = C05125_db.getInstance().fr().is1_17AndUp();
        if (!bl) {
            C05125_db.iW.aet();
            GL11.glLoadIdentity();
            C05125_db.iW.aek();
            C05125_db.iW.adU();
            C05125_db.iW.i(516, 0.0f);
        }
        C05125_db.iW.aea();
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C03253_aKu.iO(this.amM);
        GL20.glEnableVertexAttribArray((int)0);
        GL20.glEnableVertexAttribArray((int)1);
        GL20.glEnableVertexAttribArray((int)2);
        GL11.glDrawArrays((int)4, (int)0, (int)6);
        GL20.glDisableVertexAttribArray((int)0);
        GL20.glDisableVertexAttribArray((int)1);
        GL20.glDisableVertexAttribArray((int)2);
        C03253_aKu.iO(C05125_db.iW.aeJ());
        GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
        GL15.glBindBuffer((int)34963, (int)C05125_db.iW.aeL());
        if (!bl) {
            C05125_db.iW.aeu();
        }
        this.dS.disable();
    }

    public void JR() {
        int n;
        if (!this.JS() || this.amY.isEmpty()) {
            return;
        }
        this.dS.enable();
        this.amP.clear();
        List<C01781_JG> list = this.amY;
        int n2 = list.size();
        for (n = 0; n < n2; ++n) {
            this.amP.d(list.get(n).getData());
        }
        this.amP.flip();
        GL15.glBindBuffer((int)34962, (int)this.amN);
        GL15.glBufferData((int)34962, (FloatBuffer)this.amP.bBA(), (int)35048);
        n = C05125_db.getInstance().fr().is1_17AndUp() ? '\u0001' : '\u0000';
        if (n == 0) {
            C05125_db.iW.aet();
            GL11.glLoadIdentity();
            C05125_db.iW.i(516, 0.0f);
            C05125_db.iW.adT();
        }
        C05125_db.iW.aea();
        C05125_db.iW.adZ();
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C03253_aKu.iO(this.amM);
        GL20.glEnableVertexAttribArray((int)0);
        GL20.glEnableVertexAttribArray((int)1);
        GL20.glEnableVertexAttribArray((int)2);
        C06920_aF.matrixToBuffer(5889);
        C05125_db.jh.glUniformMatrix4(this.amQ, false, C06920_aF.getMatrixBuffer(5889));
        n2 = 0;
        boolean bl = true;
        List<C01781_JG> list2 = this.amY;
        int n3 = list2.size();
        for (int i = 0; i < n3; ++i) {
            C01781_JG c01781_JG = list2.get(i);
            this.a(c01781_JG, bl);
            if (c01781_JG.amy != null) {
                C07028_cc.V(c01781_JG.amy.getX(), c01781_JG.amy.getY(), c01781_JG.amy.getWidth(), c01781_JG.amy.getHeight());
            }
            GL11.glDrawArrays((int)4, (int)(n2 * 6), (int)6);
            if (c01781_JG.amy != null) {
                C07028_cc.bCZ();
            }
            bl = false;
            ++n2;
        }
        GL20.glDisableVertexAttribArray((int)0);
        GL20.glDisableVertexAttribArray((int)1);
        GL20.glDisableVertexAttribArray((int)2);
        C03253_aKu.iO(C05125_db.iW.aeJ());
        GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
        GL15.glBindBuffer((int)34963, (int)C05125_db.iW.aeL());
        if (n == 0) {
            C05125_db.iW.adU();
            C05125_db.iW.aeu();
        }
        this.dS.disable();
        this.amY.clear();
    }

    private void b(C01781_JG c01781_JG) {
        this.amO.clear();
        this.amO.put(c01781_JG.getData());
        this.amO.flip();
        GL15.glBindBuffer((int)34962, (int)this.amN);
        GL15.glBufferData((int)34962, (FloatBuffer)this.amO, (int)35048);
    }

    private void a(C01781_JG c01781_JG, boolean bl) {
        GL20.glUniform2f((int)this.amR, (float)c01781_JG.width, (float)c01781_JG.height);
        GL20.glUniform4f((int)this.amS, (float)c01781_JG.amo, (float)c01781_JG.amp, (float)c01781_JG.amq, (float)c01781_JG.amr);
        GL20.glUniform1f((int)this.thickness, (float)c01781_JG.thickness);
        GL20.glUniform1i((int)this.amT, (int)(c01781_JG.amx ? 1 : 0));
        if (!c01781_JG.amx) {
            GL20.glUniform4f((int)this.amU, (float)c01781_JG.ams.bra(), (float)c01781_JG.ams.brb(), (float)c01781_JG.ams.brc(), (float)c01781_JG.ams.getAlpha());
            GL20.glUniform4f((int)this.amV, (float)c01781_JG.amu.bra(), (float)c01781_JG.amu.brb(), (float)c01781_JG.amu.brc(), (float)c01781_JG.amu.getAlpha());
            GL20.glUniform4f((int)this.amW, (float)c01781_JG.amv.bra(), (float)c01781_JG.amv.brb(), (float)c01781_JG.amv.brc(), (float)c01781_JG.amv.getAlpha());
            GL20.glUniform4f((int)this.amX, (float)c01781_JG.amw.bra(), (float)c01781_JG.amw.brb(), (float)c01781_JG.amw.brc(), (float)c01781_JG.amw.getAlpha());
        }
    }

    private boolean JS() {
        return this.amL && C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getFpsBoost().isTrue();
    }

    public void cS(boolean bl) {
        if (this.dS != null && this.dS.getProgram() != -1) {
            this.amL = bl;
        }
    }

    public boolean JT() {
        return this.amL;
    }
}

