/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import java.util.LinkedList;
import java.util.List;
import net.badlion.a.C02432_VV;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02476_WM;
import net.badlion.a.C03563_aQm;
import net.badlion.a.C03565_aQo;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.shader.Shader;
import org.lwjgl.opengl.GL11;

public class C03472_aPA
implements C02432_VV {
    private EntityRenderer cVG;

    public C03472_aPA(EntityRenderer entityRenderer) {
        this.cVG = entityRenderer;
    }

    @Override
    public void adI() {
        this.cVG.stopUseShader();
    }

    @Override
    public int getShaderIndex() {
        return this.cVG.shaderIndex;
    }

    @Override
    public void setShaderIndex(int n) {
        this.cVG.shaderIndex = n;
    }

    @Override
    public void loadShader(C02474_WK c02474_WK) {
        this.cVG.loadShader(((C03563_aQm)c02474_WK).getResourceLocation());
    }

    @Override
    public List<C02476_WM> adJ() {
        LinkedList<C02476_WM> linkedList = new LinkedList<C02476_WM>();
        if (this.cVG.getShaderGroup() == null) {
            return linkedList;
        }
        for (Shader shader : this.cVG.getShaderGroup().getListShaders()) {
            linkedList.add(new C03565_aQo(shader));
        }
        return linkedList;
    }

    @Override
    public void adK() {
        this.cVG.setupOverlayRendering();
    }

    @Override
    public void ch(float f2) {
        this.cVG.updateCameraAndRender(f2, System.nanoTime());
    }

    @Override
    public void adL() {
        GL11.glClearColor((float)this.cVG.fogColorRed, (float)this.cVG.fogColorGreen, (float)this.cVG.fogColorBlue, (float)0.0f);
    }

    @Override
    public void adM() {
        this.cVG.lightmapUpdateNeeded = true;
    }

    @Override
    public void dK(boolean bl) {
        if (bl) {
            this.cVG.enableLightmap();
        } else {
            this.cVG.disableLightmap();
        }
    }

    @Override
    public boolean adN() {
        return this.cVG.lightmap;
    }
}

