/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.src.Config
 *  net.optifine.shaders.Shaders
 */
package net.badlion.a;

import java.util.BitSet;
import net.badlion.a.C02403_Ut;
import net.badlion.a.C02469_WF;
import net.badlion.a.C03602_aRx;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.src.Config;
import net.minecraft.util.EnumWorldBlockLayer;
import net.optifine.shaders.Shaders;

public class C03601_aRw
implements C02403_Ut {
    C03602_aRx a = new C03602_aRx();

    @Override
    public void Wa() {
        Minecraft.getMinecraft().gameSettings.setOptionValue(GameSettings.Options.FAST_RENDER, 0);
    }

    @Override
    public boolean Wb() {
        return Shaders.isShadowPass;
    }

    @Override
    public void Wc() {
        if (Config.isShaders()) {
            Shaders.disableTexture2D();
        }
    }

    @Override
    public void Wd() {
        if (Config.isShaders()) {
            Shaders.enableTexture2D();
        }
    }

    @Override
    public void We() {
    }

    @Override
    public void Wf() {
    }

    @Override
    public void Wg() {
    }

    @Override
    public void a(Thread thread) {
        throw new UnsupportedOperationException("Method needs implementation");
    }

    @Override
    public String Wi() {
        return Shaders.getShaderPackName();
    }

    @Override
    public BitSet a(Object object, Object object2) {
        RenderChunk renderChunk = (RenderChunk)object;
        EnumWorldBlockLayer enumWorldBlockLayer = (EnumWorldBlockLayer)((Object)object2);
        return renderChunk.compiledChunk.getAnimatedSprites(enumWorldBlockLayer);
    }

    @Override
    public void Wj() {
        Minecraft.getMinecraft().gameSettings.ofRenderRegions = false;
        Minecraft.getMinecraft().renderGlobal.loadRenderers();
    }

    @Override
    public Object Wk() {
        return Config.getTextureMap();
    }

    public C03602_aRx a() {
        return this.a;
    }

    @Override
    public /* synthetic */ C02469_WF Wh() {
        return this.a();
    }
}

