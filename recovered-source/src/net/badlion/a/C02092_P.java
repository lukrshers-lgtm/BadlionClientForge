/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL15
 */
package net.badlion.a;

import java.nio.FloatBuffer;
import java.util.LinkedList;
import java.util.List;
import net.badlion.a.C05125_db;
import net.badlion.client.Wrapper;
import net.badlion.client.mods.render.Hitboxes;
import net.badlion.clientcommon.mods.render.C06804_f;
import net.badlion.clientcommon.util.C06908_U;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.AxisAlignedBB;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;

public class C02092_P {
    private static C02092_P dE;
    private final List<N02938_a> dF = new LinkedList<N02938_a>();
    private final List<N02938_a> dG = new LinkedList<N02938_a>();
    private final List<N02939_b> dH = new LinkedList<N02939_b>();
    private final int dI = GL15.glGenBuffers();

    public C02092_P() {
        GL15.glBindBuffer((int)34962, (int)this.dI);
        float[] fArray = new float[]{0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 0.0f};
        FloatBuffer floatBuffer = BufferUtils.createFloatBuffer((int)fArray.length);
        floatBuffer.put(fArray);
        floatBuffer.flip();
        GL15.glBufferData((int)34962, (FloatBuffer)floatBuffer, (int)35044);
        GL15.glBindBuffer((int)34962, (int)0);
    }

    public void b(EntityLivingBase entityLivingBase, double d2, double d3, double d4, float f2, float f3) {
        if (!Hitboxes.isHitBoxesEnabledForEntity(entityLivingBase)) {
            return;
        }
        C06908_U c06908_U = Hitboxes.getHitboxColorForEntity(entityLivingBase);
        N02938_a n02938_a = new N02938_a(Hitboxes.getHitboxSize(entityLivingBase), c06908_U);
        AxisAlignedBB axisAlignedBB = entityLivingBase.getEntityBoundingBox();
        n02938_a.a(axisAlignedBB, entityLivingBase, d2, d3, d4);
        this.dF.add(n02938_a);
        C06804_f c06804_f = Wrapper.getInstance().getActiveModProfile().getAnimations();
        if (!c06804_f.isEnabled() || c06804_f.bcP().isFalse()) {
            float f4 = entityLivingBase.width / 2.0f;
            AxisAlignedBB axisAlignedBB2 = new AxisAlignedBB(-f4, (double)entityLivingBase.getEyeHeight() - (double)0.01f, -f4, f4, (double)entityLivingBase.getEyeHeight() + (double)0.01f, f4);
            axisAlignedBB2 = axisAlignedBB2.offset(entityLivingBase.posX, entityLivingBase.posY, entityLivingBase.posZ);
            N02938_a n02938_a2 = new N02938_a();
            n02938_a2.a(axisAlignedBB2, entityLivingBase, d2, d3, d4);
            this.dG.add(n02938_a2);
            float f5 = entityLivingBase.prevRotationPitch + (entityLivingBase.rotationPitch - entityLivingBase.prevRotationPitch) * f3;
            float f6 = entityLivingBase.prevRotationYawHead + (entityLivingBase.rotationYawHead - entityLivingBase.prevRotationYawHead) * f3;
            N02939_b n02939_b = new N02939_b(f6, f5, 2.0f, (float)d2, (float)d3 + entityLivingBase.getEyeHeight(), (float)d4);
            this.dH.add(n02939_b);
        }
    }

    public void finish() {
        if (this.dF.isEmpty() && this.dG.isEmpty()) {
            return;
        }
        C05125_db.iW.dM(false);
        C05125_db.iW.aeo();
        C05125_db.iW.adX();
        C05125_db.iW.aek();
        C05125_db.iW.aeb();
        GL15.glBindBuffer((int)34962, (int)this.dI);
        GL11.glEnableClientState((int)32884);
        GL11.glVertexPointer((int)3, (int)5126, (int)12, (long)0L);
        float f2 = -1.0f;
        for (N02938_a object : this.dF) {
            if (f2 == -1.0f || f2 != object.dJ) {
                f2 = object.dJ;
                GL11.glLineWidth((float)f2);
            }
            GL11.glPushMatrix();
            C05125_db.iW.color((float)object.color.getRed() / 255.0f, (float)object.color.getGreen() / 255.0f, (float)object.color.getBlue() / 255.0f, (float)object.color.getAlpha() / 255.0f);
            GL11.glTranslatef((float)object.dN, (float)object.dO, (float)object.dP);
            GL11.glScalef((float)object.dK, (float)object.dL, (float)object.dM);
            GL11.glDrawArrays((int)1, (int)0, (int)24);
            GL11.glPopMatrix();
        }
        if (!this.dG.isEmpty()) {
            C05125_db.iW.color(1.0f, 0.0f, 0.0f, 1.0f);
            GL11.glLineWidth((float)1.0f);
        }
        for (N02938_a n02938_a : this.dG) {
            GL11.glPushMatrix();
            GL11.glTranslatef((float)n02938_a.dN, (float)n02938_a.dO, (float)n02938_a.dP);
            GL11.glScalef((float)n02938_a.dK, (float)n02938_a.dL, (float)n02938_a.dM);
            GL11.glDrawArrays((int)1, (int)0, (int)24);
            GL11.glPopMatrix();
        }
        if (!this.dH.isEmpty()) {
            C05125_db.iW.color(0.0f, 0.0f, 1.0f, 1.0f);
            GL11.glLineWidth((float)1.0f);
        }
        for (N02939_b n02939_b : this.dH) {
            GL11.glPushMatrix();
            GL11.glTranslatef((float)n02939_b.dN, (float)n02939_b.dO, (float)n02939_b.dP);
            GL11.glScalef((float)n02939_b.dR, (float)n02939_b.dR, (float)n02939_b.dR);
            GL11.glRotatef((float)(-n02939_b.dQ), (float)0.0f, (float)1.0f, (float)0.0f);
            GL11.glRotatef((float)n02939_b.pitch, (float)1.0f, (float)0.0f, (float)0.0f);
            GL11.glDrawArrays((int)1, (int)6, (int)2);
            GL11.glPopMatrix();
        }
        GL11.glDisableClientState((int)32884);
        GL15.glBindBuffer((int)34962, (int)0);
        C05125_db.iW.aen();
        C05125_db.iW.adW();
        C05125_db.iW.aej();
        C05125_db.iW.aeb();
        C05125_db.iW.dM(true);
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        this.dF.clear();
        this.dG.clear();
        this.dH.clear();
    }

    public static C02092_P cV() {
        if (dE == null) {
            dE = new C02092_P();
        }
        return dE;
    }

    private static class N02938_a {
        float dJ;
        C06908_U color;
        float dK;
        float dL;
        float dM;
        float dN;
        float dO;
        float dP;

        public N02938_a() {
        }

        public N02938_a(float f2, C06908_U c06908_U) {
            this.dJ = f2;
            this.color = c06908_U;
        }

        public void a(AxisAlignedBB axisAlignedBB, EntityLivingBase entityLivingBase, double d2, double d3, double d4) {
            this.dK = (float)(axisAlignedBB.maxX - axisAlignedBB.minX);
            this.dL = (float)(axisAlignedBB.maxY - axisAlignedBB.minY);
            this.dM = (float)(axisAlignedBB.maxZ - axisAlignedBB.minZ);
            this.dN = (float)(axisAlignedBB.minX - entityLivingBase.posX + d2);
            this.dO = (float)(axisAlignedBB.minY - entityLivingBase.posY + d3);
            this.dP = (float)(axisAlignedBB.minZ - entityLivingBase.posZ + d4);
        }
    }

    private static class N02939_b {
        float dQ;
        float pitch;
        float dR;
        float dN;
        float dO;
        float dP;

        public N02939_b(float f2, float f3, float f4, float f5, float f6, float f7) {
            this.dQ = f2;
            this.pitch = f3;
            this.dR = f4;
            this.dN = f5;
            this.dO = f6;
            this.dP = f7;
        }
    }
}

