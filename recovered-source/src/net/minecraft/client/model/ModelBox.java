/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import java.nio.ByteBuffer;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.PositionTextureVertex;
import net.minecraft.client.model.TexturedQuad;
import net.minecraft.client.renderer.WorldRenderer;

public class ModelBox {
    private PositionTextureVertex[] vertexPositions;
    private TexturedQuad[] quadList;
    public final float posX1;
    public final float posY1;
    public final float posZ1;
    public final float posX2;
    public final float posY2;
    public final float posZ2;
    public String boxName;
    public int boxID = -1;

    public ModelBox(ModelRenderer modelRenderer, int n, int n2, float f2, float f3, float f4, int n3, int n4, int n5, float f5) {
        this(modelRenderer, n, n2, f2, f3, f4, n3, n4, n5, f5, modelRenderer.mirror);
    }

    public ModelBox(ModelRenderer modelRenderer, int n, int n2, float f2, float f3, float f4, int n3, int n4, int n5, float f5, boolean bl) {
        this.posX1 = f2;
        this.posY1 = f3;
        this.posZ1 = f4;
        this.posX2 = f2 + (float)n3;
        this.posY2 = f3 + (float)n4;
        this.posZ2 = f4 + (float)n5;
        this.vertexPositions = new PositionTextureVertex[8];
        this.quadList = new TexturedQuad[6];
        float f6 = f2 + (float)n3;
        float f7 = f3 + (float)n4;
        float f8 = f4 + (float)n5;
        f2 -= f5;
        f3 -= f5;
        f4 -= f5;
        f6 += f5;
        f7 += f5;
        f8 += f5;
        if (bl) {
            float f9 = f6;
            f6 = f2;
            f2 = f9;
        }
        PositionTextureVertex positionTextureVertex = new PositionTextureVertex(f2, f3, f4, 0.0f, 0.0f);
        PositionTextureVertex positionTextureVertex2 = new PositionTextureVertex(f6, f3, f4, 0.0f, 8.0f);
        PositionTextureVertex positionTextureVertex3 = new PositionTextureVertex(f6, f7, f4, 8.0f, 8.0f);
        PositionTextureVertex positionTextureVertex4 = new PositionTextureVertex(f2, f7, f4, 8.0f, 0.0f);
        PositionTextureVertex positionTextureVertex5 = new PositionTextureVertex(f2, f3, f8, 0.0f, 0.0f);
        PositionTextureVertex positionTextureVertex6 = new PositionTextureVertex(f6, f3, f8, 0.0f, 8.0f);
        PositionTextureVertex positionTextureVertex7 = new PositionTextureVertex(f6, f7, f8, 8.0f, 8.0f);
        PositionTextureVertex positionTextureVertex8 = new PositionTextureVertex(f2, f7, f8, 8.0f, 0.0f);
        this.vertexPositions[0] = positionTextureVertex;
        this.vertexPositions[1] = positionTextureVertex2;
        this.vertexPositions[2] = positionTextureVertex3;
        this.vertexPositions[3] = positionTextureVertex4;
        this.vertexPositions[4] = positionTextureVertex5;
        this.vertexPositions[5] = positionTextureVertex6;
        this.vertexPositions[6] = positionTextureVertex7;
        this.vertexPositions[7] = positionTextureVertex8;
        this.quadList[0] = new TexturedQuad(new PositionTextureVertex[]{positionTextureVertex6, positionTextureVertex2, positionTextureVertex3, positionTextureVertex7}, n + n5 + n3, n2 + n5, n + n5 + n3 + n5, n2 + n5 + n4, modelRenderer.textureWidth, modelRenderer.textureHeight);
        this.quadList[1] = new TexturedQuad(new PositionTextureVertex[]{positionTextureVertex, positionTextureVertex5, positionTextureVertex8, positionTextureVertex4}, n, n2 + n5, n + n5, n2 + n5 + n4, modelRenderer.textureWidth, modelRenderer.textureHeight);
        this.quadList[2] = new TexturedQuad(new PositionTextureVertex[]{positionTextureVertex6, positionTextureVertex5, positionTextureVertex, positionTextureVertex2}, n + n5, n2, n + n5 + n3, n2 + n5, modelRenderer.textureWidth, modelRenderer.textureHeight);
        this.quadList[3] = new TexturedQuad(new PositionTextureVertex[]{positionTextureVertex3, positionTextureVertex4, positionTextureVertex8, positionTextureVertex7}, n + n5 + n3, n2 + n5, n + n5 + n3 + n3, n2, modelRenderer.textureWidth, modelRenderer.textureHeight);
        this.quadList[4] = new TexturedQuad(new PositionTextureVertex[]{positionTextureVertex2, positionTextureVertex, positionTextureVertex4, positionTextureVertex3}, n + n5, n2 + n5, n + n5 + n3, n2 + n5 + n4, modelRenderer.textureWidth, modelRenderer.textureHeight);
        this.quadList[5] = new TexturedQuad(new PositionTextureVertex[]{positionTextureVertex5, positionTextureVertex6, positionTextureVertex7, positionTextureVertex8}, n + n5 + n3 + n5, n2 + n5, n + n5 + n3 + n5 + n3, n2 + n5 + n4, modelRenderer.textureWidth, modelRenderer.textureHeight);
        if (bl) {
            for (int i = 0; i < this.quadList.length; ++i) {
                this.quadList[i].flipFace();
            }
        }
    }

    public void render(WorldRenderer worldRenderer, float f2) {
        for (int i = 0; i < this.quadList.length; ++i) {
            this.quadList[i].draw(worldRenderer, f2);
        }
    }

    public ModelBox setBoxName(String string) {
        this.boxName = string;
        return this;
    }

    public void draw(ByteBuffer byteBuffer, float f2) {
        for (int i = 0; i < this.quadList.length; ++i) {
            this.quadList[i].addVertexData(byteBuffer, f2);
        }
    }
}

