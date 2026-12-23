/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.List;
import net.minecraft.client.renderer.block.model.BlockPart;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.block.model.ItemTransformVec3f;
import net.minecraft.client.renderer.block.model.ModelBlock;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C05087_cq
extends ModelBlock {
    private static final Logger f = LogManager.getLogger();
    private final ModelBlock hh;
    private final int packPos;
    private C05087_cq hi;

    public C05087_cq(ModelBlock modelBlock, int n) {
        super((ResourceLocation)null, null, false, modelBlock.isGui3d(), null);
        this.hh = modelBlock;
        this.packPos = n;
    }

    public void a(C05087_cq c05087_cq) {
        this.hi = c05087_cq;
    }

    public int eq() {
        return this.packPos;
    }

    @Override
    public List<BlockPart> getElements() {
        return this.hi != null ? this.hi.getElements() : this.hh.elements;
    }

    @Override
    public boolean isAmbientOcclusion() {
        return this.hi != null ? this.hi.isAmbientOcclusion() : this.hh.ambientOcclusion;
    }

    @Override
    public String resolveTextureName(String string, ModelBlock.Bookkeep bookkeep) {
        if (this.d(string)) {
            if (this == bookkeep.modelExt) {
                f.warn("Unable to resolve texture due to upward reference: " + string + " in " + this.hh.name);
                return "missingno";
            }
            String string2 = this.hh.textures.get(string.substring(1));
            if (string2 == null && this.hi != null) {
                string2 = this.hi.resolveTextureName(string, bookkeep);
            }
            bookkeep.modelExt = this;
            if (string2 != null && this.d(string2)) {
                string2 = bookkeep.model.resolveTextureName(string2, bookkeep);
            }
            return string2 != null && !this.d(string2) ? string2 : "missingno";
        }
        return string;
    }

    private boolean d(String string) {
        return string.charAt(0) == '#';
    }

    @Override
    public ResourceLocation getParentLocation() {
        return this.hh.getParentLocation();
    }

    @Override
    public ModelBlock getRootModel() {
        return this.hi != null ? this.hi.getRootModel() : this.hh;
    }

    @Override
    public ItemCameraTransforms getAllTransforms() {
        return new ItemCameraTransforms(this.a(ItemCameraTransforms.TransformType.THIRD_PERSON), this.a(ItemCameraTransforms.TransformType.FIRST_PERSON), this.a(ItemCameraTransforms.TransformType.HEAD), this.a(ItemCameraTransforms.TransformType.GUI), this.a(ItemCameraTransforms.TransformType.GROUND), this.a(ItemCameraTransforms.TransformType.FIXED));
    }

    private ItemTransformVec3f a(ItemCameraTransforms.TransformType transformType) {
        ItemCameraTransforms itemCameraTransforms = this.hh.cameraTransforms;
        if (this.hi != null && !itemCameraTransforms.func_181687_c(transformType)) {
            return this.hi.a(transformType);
        }
        return itemCameraTransforms.getTransform(transformType);
    }
}

