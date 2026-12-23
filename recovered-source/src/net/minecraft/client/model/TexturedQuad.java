/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import java.nio.ByteBuffer;
import net.minecraft.client.model.PositionTextureVertex;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.Vec3;

public class TexturedQuad {
    public PositionTextureVertex[] vertexPositions;
    public int nVertices;
    private boolean invertNormal;

    public TexturedQuad(PositionTextureVertex[] positionTextureVertexArray) {
        this.vertexPositions = positionTextureVertexArray;
        this.nVertices = positionTextureVertexArray.length;
    }

    public TexturedQuad(PositionTextureVertex[] positionTextureVertexArray, int n, int n2, int n3, int n4, float f2, float f3) {
        this(positionTextureVertexArray);
        float f4 = 0.0f / f2;
        float f5 = 0.0f / f3;
        positionTextureVertexArray[0] = positionTextureVertexArray[0].setTexturePosition((float)n3 / f2 - f4, (float)n2 / f3 + f5);
        positionTextureVertexArray[1] = positionTextureVertexArray[1].setTexturePosition((float)n / f2 + f4, (float)n2 / f3 + f5);
        positionTextureVertexArray[2] = positionTextureVertexArray[2].setTexturePosition((float)n / f2 + f4, (float)n4 / f3 - f5);
        positionTextureVertexArray[3] = positionTextureVertexArray[3].setTexturePosition((float)n3 / f2 - f4, (float)n4 / f3 - f5);
    }

    public void flipFace() {
        PositionTextureVertex[] positionTextureVertexArray = new PositionTextureVertex[this.vertexPositions.length];
        for (int i = 0; i < this.vertexPositions.length; ++i) {
            positionTextureVertexArray[i] = this.vertexPositions[this.vertexPositions.length - i - 1];
        }
        this.vertexPositions = positionTextureVertexArray;
    }

    public void draw(WorldRenderer worldRenderer, float f2) {
        Vec3 vec3 = this.vertexPositions[1].vector3D.subtractReverse(this.vertexPositions[0].vector3D);
        Vec3 vec32 = this.vertexPositions[1].vector3D.subtractReverse(this.vertexPositions[2].vector3D);
        Vec3 vec33 = vec32.crossProduct(vec3).normalize();
        float f3 = (float)vec33.xCoord;
        float f4 = (float)vec33.yCoord;
        float f5 = (float)vec33.zCoord;
        if (this.invertNormal) {
            f3 = -f3;
            f4 = -f4;
            f5 = -f5;
        }
        worldRenderer.begin(7, DefaultVertexFormats.OLDMODEL_POSITION_TEX_NORMAL);
        for (int i = 0; i < 4; ++i) {
            PositionTextureVertex positionTextureVertex = this.vertexPositions[i];
            worldRenderer.pos(positionTextureVertex.vector3D.xCoord * (double)f2, positionTextureVertex.vector3D.yCoord * (double)f2, positionTextureVertex.vector3D.zCoord * (double)f2).tex(positionTextureVertex.texturePositionX, positionTextureVertex.texturePositionY).normal(f3, f4, f5).endVertex();
        }
        Tessellator.getInstance().draw();
    }

    public void addVertexData(ByteBuffer byteBuffer, float f2) {
        Vec3 vec3 = this.vertexPositions[1].vector3D.subtractReverse(this.vertexPositions[0].vector3D);
        Vec3 vec32 = this.vertexPositions[1].vector3D.subtractReverse(this.vertexPositions[2].vector3D);
        Vec3 vec33 = vec32.crossProduct(vec3).normalize();
        float f3 = (float)vec33.xCoord;
        float f4 = (float)vec33.yCoord;
        float f5 = (float)vec33.zCoord;
        if (this.invertNormal) {
            f3 = -f3;
            f4 = -f4;
            f5 = -f5;
        }
        for (int i = 0; i < 4; ++i) {
            PositionTextureVertex positionTextureVertex = this.vertexPositions[i];
            byteBuffer.putFloat((float)(positionTextureVertex.vector3D.xCoord * (double)f2));
            byteBuffer.putFloat((float)(positionTextureVertex.vector3D.yCoord * (double)f2));
            byteBuffer.putFloat((float)(positionTextureVertex.vector3D.zCoord * (double)f2));
            byteBuffer.putFloat(positionTextureVertex.texturePositionX);
            byteBuffer.putFloat(positionTextureVertex.texturePositionY);
            byteBuffer.put((byte)((int)f3 * 127 & 0xFF));
            byteBuffer.put((byte)((int)f4 * 127 & 0xFF));
            byteBuffer.put((byte)((int)f5 * 127 & 0xFF));
            byteBuffer.put((byte)0);
        }
    }
}

