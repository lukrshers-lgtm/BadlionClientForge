/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector2f
 *  org.joml.Vector4f
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.opengl.GL20
 */
package net.badlion.a;

import java.nio.FloatBuffer;
import java.util.ArrayDeque;
import java.util.Queue;
import net.badlion.a.C01782_JH;
import net.badlion.a.C01786_JL;
import net.badlion.a.C02055_OP;
import net.badlion.a.C02524_XH;
import net.badlion.a.C03253_aKu;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06925_aK;
import net.badlion.clientcommon.util.C07028_cc;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector2f;
import org.joml.Vector4f;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;

public class C01785_JK {
    private static final Logger LOGGER = LogManager.getLogger(C01785_JK.class);
    public static final int amK = 54;
    private boolean amL = true;
    private int amM;
    private int amN;
    private FloatBuffer amO;
    private C06925_aK amP;
    private final C02055_OP dS;
    private int amQ;
    private int amR;
    private int amS;
    private int anc;
    private int and;
    private int ane;
    private final Vector2f anf = new Vector2f();
    private final Vector4f ang = new Vector4f();
    private float anh;
    private boolean ani;
    private final Vector4f anj = new Vector4f();
    private final Queue<C01782_JH> ank = new ArrayDeque<C01782_JH>();

    public C01785_JK() {
        this.dS = new C02055_OP(C01786_JL.lK, C01786_JL.anb, false, false);
        if (this.dS.getProgram() == 0) {
            this.amL = false;
            LOGGER.error("Quad Renderer Failed to create program");
            return;
        }
        GL20.glBindAttribLocation((int)this.dS.getProgram(), (int)0, (CharSequence)"position");
        GL20.glBindAttribLocation((int)this.dS.getProgram(), (int)1, (CharSequence)"texCoord");
        GL20.glBindAttribLocation((int)this.dS.getProgram(), (int)2, (CharSequence)"color");
        this.dS.RF();
        if (this.dS.getProgram() == -1) {
            this.amL = false;
            LOGGER.error("Quad Renderer Failed to link Shader oh no");
            return;
        }
        this.amO = BufferUtils.createFloatBuffer((int)54);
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
        this.anc = GL20.glGetUniformLocation((int)this.dS.getProgram(), (CharSequence)"blur");
        this.and = GL20.glGetUniformLocation((int)this.dS.getProgram(), (CharSequence)"textured");
        this.ane = GL20.glGetUniformLocation((int)this.dS.getProgram(), (CharSequence)"texOffsets");
        this.dS.disable();
        GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
    }

    public void a(C01782_JH c01782_JH) {
        if (this.JS()) {
            this.ank.add(c01782_JH);
            return;
        }
        this.dS.enable();
        this.b(c01782_JH);
        C06920_aF.matrixToBuffer(5889);
        C05125_db.jh.glUniformMatrix4(this.amQ, false, C06920_aF.getMatrixBuffer(5889));
        this.a(c01782_JH, true);
        boolean bl = C05125_db.getInstance().fr().is1_17AndUp();
        if (!bl) {
            C05125_db.iW.aet();
            GL11.glLoadIdentity();
            C05125_db.iW.i(516, 0.0f);
        }
        C05125_db.iW.aea();
        C05125_db.iW.adZ();
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        if (c01782_JH.amE) {
            C05125_db.iW.aen();
            if (c01782_JH.amF != null) {
                C05125_db.minecraft.UN().q(c01782_JH.amF);
            } else if (c01782_JH.textureKey != null) {
                C05125_db.jl.lZ(c01782_JH.textureKey);
            }
        }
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

    public void JU() {
        if (!this.JS() || this.ank.isEmpty()) {
            return;
        }
        this.dS.enable();
        this.amP.clear();
        for (C01782_JH c01782_JH : this.ank) {
            this.amP.d(c01782_JH.getData());
        }
        this.amP.flip();
        GL15.glBindBuffer((int)34962, (int)this.amN);
        GL15.glBufferData((int)34962, (FloatBuffer)this.amP.bBA(), (int)35048);
        boolean bl = C05125_db.getInstance().fr().is1_17AndUp();
        if (!bl) {
            C05125_db.iW.aet();
            GL11.glLoadIdentity();
            C05125_db.iW.i(516, 0.0f);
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
        int n = 0;
        boolean bl2 = true;
        for (C01782_JH c01782_JH : this.ank) {
            this.a(c01782_JH, bl2);
            if (c01782_JH.amy != null) {
                C07028_cc.V(c01782_JH.amy.getX(), c01782_JH.amy.getY(), c01782_JH.amy.getWidth(), c01782_JH.amy.getHeight());
            }
            if (c01782_JH.amE) {
                C05125_db.iW.aen();
                if (c01782_JH.amF != null) {
                    C05125_db.minecraft.UN().q(c01782_JH.amF);
                } else if (c01782_JH.textureKey != null) {
                    C05125_db.jl.lZ(c01782_JH.textureKey);
                }
            }
            GL11.glDrawArrays((int)4, (int)(n * 6), (int)6);
            if (c01782_JH.amy != null) {
                C07028_cc.bCZ();
            }
            bl2 = false;
            ++n;
        }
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
        this.ank.clear();
    }

    private void b(C01782_JH c01782_JH) {
        this.amO.clear();
        this.amO.put(c01782_JH.getData());
        this.amO.flip();
        GL15.glBindBuffer((int)34962, (int)this.amN);
        GL15.glBufferData((int)34962, (FloatBuffer)this.amO, (int)35048);
    }

    private void a(C01782_JH c01782_JH, boolean bl) {
        if (bl || !C02524_XH.a(this.anf, c01782_JH.width, c01782_JH.height)) {
            this.anf.set(c01782_JH.width, c01782_JH.height);
            GL20.glUniform2f((int)this.amR, (float)c01782_JH.width, (float)c01782_JH.height);
        }
        if (bl || !C02524_XH.a(this.ang, c01782_JH.amo, c01782_JH.amp, c01782_JH.amq, c01782_JH.amr)) {
            this.ang.set(c01782_JH.amo, c01782_JH.amp, c01782_JH.amq, c01782_JH.amr);
            GL20.glUniform4f((int)this.amS, (float)c01782_JH.amo, (float)c01782_JH.amp, (float)c01782_JH.amq, (float)c01782_JH.amr);
        }
        if (bl || this.anh != c01782_JH.amD) {
            this.anh = c01782_JH.amD;
            GL20.glUniform1f((int)this.anc, (float)c01782_JH.amD);
        }
        if (bl || this.ani != c01782_JH.amE) {
            this.ani = c01782_JH.amE;
            GL20.glUniform1i((int)this.and, (int)(c01782_JH.amE ? 1 : 0));
        }
        if (bl || !C02524_XH.a(this.anj, c01782_JH.amG, c01782_JH.amH, c01782_JH.amI, c01782_JH.amJ)) {
            this.anj.set(c01782_JH.amG, c01782_JH.amH, c01782_JH.amI, c01782_JH.amJ);
            GL20.glUniform4f((int)this.ane, (float)c01782_JH.amG, (float)c01782_JH.amH, (float)c01782_JH.amI, (float)c01782_JH.amJ);
        }
    }

    private boolean JS() {
        return this.amL && C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getFpsBoost().isTrue();
    }

    public boolean JV() {
        return C05265_gI.tb && this.amO != null;
    }

    public void cS(boolean bl) {
        if (this.dS != null && this.dS.getProgram() != -1) {
            this.amL = bl;
        }
    }
}

