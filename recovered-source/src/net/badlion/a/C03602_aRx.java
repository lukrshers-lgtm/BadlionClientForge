/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.src.Config
 *  net.optifine.SmartAnimations
 *  net.optifine.shaders.Shaders
 */
package net.badlion.a;

import net.badlion.a.C02469_WF;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.src.Config;
import net.optifine.SmartAnimations;
import net.optifine.shaders.Shaders;

public class C03602_aRx
implements C02469_WF {
    GameSettings a;
    private final boolean b;

    public C03602_aRx() {
        this.a = Minecraft.getMinecraft().gameSettings;
        this.b = this.a.ofAaLevel > 0;
    }

    @Override
    public boolean aic() {
        return this.a.ofAnimatedTextures;
    }

    @Override
    public boolean aid() {
        return this.a.ofFastRender;
    }

    @Override
    public boolean aie() {
        return this.a.ofRenderRegions;
    }

    @Override
    public boolean aif() {
        return this.b;
    }

    @Override
    public boolean aig() {
        return Config.isShaders();
    }

    @Override
    public void aih() {
        Shaders.setShaderPack((String)"OFF");
    }

    @Override
    public boolean aii() {
        return Config.isAnisotropicFiltering();
    }

    @Override
    public boolean aij() {
        return SmartAnimations.isActive();
    }

    @Override
    public boolean ail() {
        return this.a.ofSmoothFps;
    }

    @Override
    public int aim() {
        return this.a.ofFogType;
    }

    @Override
    public C02469_WF.N03343_a aik() {
        return C02469_WF.N03343_a.VALUES[this.a.guiScale];
    }
}

