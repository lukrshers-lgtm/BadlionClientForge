/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.opengl.GL20
 */
package net.badlion.a;

import java.nio.FloatBuffer;
import net.badlion.a.C03253_aKu;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;

public class C02056_OQ {
    private static final Logger LOGGER = LogManager.getLogger(C02056_OQ.class);
    private int amM = -1;

    public C02056_OQ() {
        if (C03253_aKu.isSupported()) {
            FloatBuffer floatBuffer = BufferUtils.createFloatBuffer((int)18);
            float[] fArray = new float[]{-1.0f, -1.0f, 0.0f, 1.0f, -1.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.0f, -1.0f, 1.0f, 0.0f, -1.0f, -1.0f, 0.0f};
            floatBuffer.put(fArray);
            floatBuffer.flip();
            int n = GL15.glGenBuffers();
            this.amM = C03253_aKu.bDZ();
            C03253_aKu.iO(this.amM);
            GL15.glBindBuffer((int)34962, (int)n);
            GL15.glBufferData((int)34962, (FloatBuffer)floatBuffer, (int)35044);
            GL20.glEnableVertexAttribArray((int)0);
            GL20.glVertexAttribPointer((int)0, (int)3, (int)5126, (boolean)false, (int)12, (long)0L);
            GL15.glBindBuffer((int)34962, (int)C05125_db.iW.aeK());
            C03253_aKu.iO(C05125_db.iW.aeJ());
        } else {
            LOGGER.error("Cannot create a vertex array object for initialization!");
        }
    }

    public void RI() {
        C03253_aKu.iO(this.amM);
        GL11.glDrawArrays((int)4, (int)0, (int)6);
        C03253_aKu.iO(C05125_db.iW.aeJ());
    }
}

