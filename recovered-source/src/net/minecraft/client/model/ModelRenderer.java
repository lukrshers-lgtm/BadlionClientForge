/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 */
package net.minecraft.client.model;

import com.google.common.collect.Lists;
import java.nio.ByteBuffer;
import java.util.List;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.manager.buffer.C06412_c;
import net.badlion.clientcommon.manager.buffer.C06414_e;
import net.badlion.clientcommon.manager.buffer.C06417_h;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.TextureOffset;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public class ModelRenderer {
    public float textureWidth = 64.0f;
    public float textureHeight = 32.0f;
    private int textureOffsetX;
    private int textureOffsetY;
    public float rotationPointX;
    public float rotationPointY;
    public float rotationPointZ;
    public float rotateAngleX;
    public float rotateAngleY;
    public float rotateAngleZ;
    private boolean compiled;
    private int displayList;
    public boolean mirror;
    public boolean showModel = true;
    public boolean isHidden;
    public List<ModelBox> cubeList = Lists.newArrayList();
    public List<ModelRenderer> childModels;
    public final String boxName;
    public ModelBase baseModel;
    public float offsetX;
    public float offsetY;
    public float offsetZ;
    C06417_h subBufferIndexData;

    public ModelRenderer(ModelBase modelBase, String string) {
        this.baseModel = modelBase;
        modelBase.boxList.add(this);
        this.boxName = string;
        this.setTextureSize(modelBase.textureWidth, modelBase.textureHeight);
    }

    public ModelRenderer(ModelBase modelBase) {
        this(modelBase, null);
    }

    public ModelRenderer(ModelBase modelBase, int n, int n2) {
        this(modelBase);
        this.setTextureOffset(n, n2);
    }

    public void addChild(ModelRenderer modelRenderer) {
        if (this.childModels == null) {
            this.childModels = Lists.newArrayList();
        }
        this.childModels.add(modelRenderer);
    }

    public ModelRenderer setTextureOffset(int n, int n2) {
        this.textureOffsetX = n;
        this.textureOffsetY = n2;
        return this;
    }

    public ModelRenderer addBox(String string, float f2, float f3, float f4, int n, int n2, int n3) {
        string = this.boxName + "." + string;
        TextureOffset textureOffset = this.baseModel.getTextureOffset(string);
        this.setTextureOffset(textureOffset.textureOffsetX, textureOffset.textureOffsetY);
        this.cubeList.add(new ModelBox(this, this.textureOffsetX, this.textureOffsetY, f2, f3, f4, n, n2, n3, 0.0f).setBoxName(string));
        return this;
    }

    public ModelRenderer addBox(float f2, float f3, float f4, int n, int n2, int n3) {
        this.cubeList.add(new ModelBox(this, this.textureOffsetX, this.textureOffsetY, f2, f3, f4, n, n2, n3, 0.0f));
        return this;
    }

    public ModelRenderer addBox(float f2, float f3, float f4, int n, int n2, int n3, boolean bl) {
        this.cubeList.add(new ModelBox(this, this.textureOffsetX, this.textureOffsetY, f2, f3, f4, n, n2, n3, 0.0f, bl));
        return this;
    }

    public void addBox(float f2, float f3, float f4, int n, int n2, int n3, float f5) {
        this.cubeList.add(new ModelBox(this, this.textureOffsetX, this.textureOffsetY, f2, f3, f4, n, n2, n3, f5));
    }

    public void setRotationPoint(float f2, float f3, float f4) {
        this.rotationPointX = f2;
        this.rotationPointY = f3;
        this.rotationPointZ = f4;
    }

    public void render(float f2) {
        if (!this.isHidden && this.showModel) {
            if (!this.compiled) {
                this.compileDisplayList(f2);
            }
            GlStateManager.translate(this.offsetX, this.offsetY, this.offsetZ);
            if (this.rotateAngleX == 0.0f && this.rotateAngleY == 0.0f && this.rotateAngleZ == 0.0f) {
                if (this.rotationPointX == 0.0f && this.rotationPointY == 0.0f && this.rotationPointZ == 0.0f) {
                    this.render();
                    if (this.childModels != null) {
                        for (int i = 0; i < this.childModels.size(); ++i) {
                            this.childModels.get(i).render(f2);
                        }
                    }
                } else {
                    GlStateManager.translate(this.rotationPointX * f2, this.rotationPointY * f2, this.rotationPointZ * f2);
                    this.render();
                    if (this.childModels != null) {
                        for (int i = 0; i < this.childModels.size(); ++i) {
                            this.childModels.get(i).render(f2);
                        }
                    }
                    GlStateManager.translate(-this.rotationPointX * f2, -this.rotationPointY * f2, -this.rotationPointZ * f2);
                }
            } else {
                GlStateManager.pushMatrix();
                GlStateManager.translate(this.rotationPointX * f2, this.rotationPointY * f2, this.rotationPointZ * f2);
                if (this.rotateAngleZ != 0.0f) {
                    GlStateManager.rotate(this.rotateAngleZ * 57.295776f, 0.0f, 0.0f, 1.0f);
                }
                if (this.rotateAngleY != 0.0f) {
                    GlStateManager.rotate(this.rotateAngleY * 57.295776f, 0.0f, 1.0f, 0.0f);
                }
                if (this.rotateAngleX != 0.0f) {
                    GlStateManager.rotate(this.rotateAngleX * 57.295776f, 1.0f, 0.0f, 0.0f);
                }
                this.render();
                if (this.childModels != null) {
                    for (int i = 0; i < this.childModels.size(); ++i) {
                        this.childModels.get(i).render(f2);
                    }
                }
                GlStateManager.popMatrix();
            }
            GlStateManager.translate(-this.offsetX, -this.offsetY, -this.offsetZ);
        }
    }

    public void renderWithRotation(float f2) {
        if (!this.isHidden && this.showModel) {
            if (!this.compiled) {
                this.compileDisplayList(f2);
            }
            GlStateManager.pushMatrix();
            GlStateManager.translate(this.rotationPointX * f2, this.rotationPointY * f2, this.rotationPointZ * f2);
            if (this.rotateAngleY != 0.0f) {
                GlStateManager.rotate(this.rotateAngleY * 57.295776f, 0.0f, 1.0f, 0.0f);
            }
            if (this.rotateAngleX != 0.0f) {
                GlStateManager.rotate(this.rotateAngleX * 57.295776f, 1.0f, 0.0f, 0.0f);
            }
            if (this.rotateAngleZ != 0.0f) {
                GlStateManager.rotate(this.rotateAngleZ * 57.295776f, 0.0f, 0.0f, 1.0f);
            }
            this.render();
            GlStateManager.popMatrix();
        }
    }

    public void postRender(float f2) {
        if (!this.isHidden && this.showModel) {
            if (!this.compiled) {
                this.compileDisplayList(f2);
            }
            if (this.rotateAngleX == 0.0f && this.rotateAngleY == 0.0f && this.rotateAngleZ == 0.0f) {
                if (this.rotationPointX != 0.0f || this.rotationPointY != 0.0f || this.rotationPointZ != 0.0f) {
                    GlStateManager.translate(this.rotationPointX * f2, this.rotationPointY * f2, this.rotationPointZ * f2);
                }
            } else {
                GlStateManager.translate(this.rotationPointX * f2, this.rotationPointY * f2, this.rotationPointZ * f2);
                if (this.rotateAngleZ != 0.0f) {
                    GlStateManager.rotate(this.rotateAngleZ * 57.295776f, 0.0f, 0.0f, 1.0f);
                }
                if (this.rotateAngleY != 0.0f) {
                    GlStateManager.rotate(this.rotateAngleY * 57.295776f, 0.0f, 1.0f, 0.0f);
                }
                if (this.rotateAngleX != 0.0f) {
                    GlStateManager.rotate(this.rotateAngleX * 57.295776f, 1.0f, 0.0f, 0.0f);
                }
            }
        }
    }

    private void compileDisplayList(float f2) {
        int n;
        boolean bl = Minecraft.getMinecraft().renderGlobal.renderingTileEntities;
        if (bl) {
            Minecraft.getMinecraft().renderGlobal.finishTileEntities();
        }
        this.displayList = GLAllocation.generateDisplayLists(1);
        GL11.glNewList((int)this.displayList, (int)4864);
        WorldRenderer worldRenderer = Tessellator.getInstance().getWorldRenderer();
        for (n = 0; n < this.cubeList.size(); ++n) {
            this.cubeList.get(n).render(worldRenderer, f2);
        }
        GL11.glEndList();
        if (bl) {
            Minecraft.getMinecraft().renderGlobal.startTileEntities();
            n = 576 * this.cubeList.size();
            ByteBuffer byteBuffer = BufferUtils.createByteBuffer((int)n);
            for (int i = 0; i < this.cubeList.size(); ++i) {
                this.cubeList.get(i).draw(byteBuffer, f2);
            }
            byteBuffer.flip();
            C06412_c c06412_c = Minecraft.getMinecraft().renderGlobal.tileEntityData;
            if (c06412_c != null) {
                C06414_e c06414_e = c06412_c.b(byteBuffer);
                this.subBufferIndexData = c06414_e.asU;
            }
        }
        this.compiled = true;
    }

    public ModelRenderer setTextureSize(int n, int n2) {
        this.textureWidth = n;
        this.textureHeight = n2;
        return this;
    }

    public void render() {
        if (this.subBufferIndexData == null || !C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getTileEntityBatching().getValue().booleanValue() || !Minecraft.getMinecraft().renderGlobal.renderingTileEntities) {
            GlStateManager.callList(this.displayList);
        } else {
            GL11.glDrawArrays((int)7, (int)(this.subBufferIndexData.start / 24), (int)(this.subBufferIndexData.length / 24));
        }
    }
}

