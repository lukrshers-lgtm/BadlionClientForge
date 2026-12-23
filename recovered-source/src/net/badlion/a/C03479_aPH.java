/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02492_Wc;
import net.minecraft.client.model.ModelRenderer;

public class C03479_aPH
implements C02492_Wc {
    private final ModelRenderer cVK;

    public C03479_aPH(ModelRenderer modelRenderer) {
        this.cVK = modelRenderer;
    }

    @Override
    public C02492_Wc aZ(int n, int n2) {
        this.cVK.setTextureSize(n, n2);
        return this;
    }

    @Override
    public C02492_Wc b(float f2, float f3, float f4, int n, int n2, int n3) {
        this.cVK.addBox(f2, f3, f4, n, n2, n3);
        return this;
    }

    @Override
    public void b(float f2, float f3, float f4, int n, int n2, int n3, float f5) {
        this.cVK.addBox(f2, f3, f4, n, n2, n3, f5);
    }

    @Override
    public C02492_Wc b(String string, float f2, float f3, float f4, int n, int n2, int n3) {
        this.cVK.addBox(string, f2, f3, f4, n, n2, n3);
        return this;
    }

    @Override
    public C02492_Wc a(String string, float f2, float f3, float f4, int n, int n2, int n3, int n4, int n5) {
        return this.b(string, f2, f3, f4, n, n2, n3);
    }

    @Override
    public void t(float f2, float f3, float f4) {
        this.cVK.setRotationPoint(f2, f3, f4);
    }

    @Override
    public void cj(float f2) {
        this.cVK.rotateAngleX = f2;
    }

    @Override
    public void ck(float f2) {
        this.cVK.rotateAngleY = f2;
    }

    @Override
    public void cl(float f2) {
        this.cVK.rotateAngleZ = f2;
    }

    @Override
    public float aeX() {
        return this.cVK.rotateAngleX;
    }

    @Override
    public float aeY() {
        return this.cVK.rotateAngleY;
    }

    @Override
    public float aeZ() {
        return this.cVK.rotateAngleZ;
    }

    @Override
    public void a(String string, C02492_Wc c02492_Wc) {
        this.cVK.addChild(((C03479_aPH)c02492_Wc).cVK);
    }

    @Override
    public void d(float f2, boolean bl) {
        this.cVK.render(f2);
    }

    @Override
    public boolean JV() {
        return this.cVK.showModel && !this.cVK.isHidden;
    }

    public ModelRenderer bJu() {
        return this.cVK;
    }

    @Override
    public float afa() {
        return this.cVK.rotationPointX;
    }

    @Override
    public float afb() {
        return this.cVK.rotationPointY;
    }

    @Override
    public float afc() {
        return this.cVK.rotationPointZ;
    }
}

