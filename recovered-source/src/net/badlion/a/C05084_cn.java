/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.InputStream;
import java.io.Reader;
import net.minecraft.client.renderer.block.model.ModelBlock;
import net.minecraft.client.renderer.block.model.ModelBlockDefinition;
import net.minecraft.client.resources.DefaultResourcePack;
import net.minecraft.util.ResourceLocation;

public class C05084_cn {
    private final DefaultResourcePack hg;

    public C05084_cn(DefaultResourcePack defaultResourcePack) {
        this.hg = defaultResourcePack;
    }

    public InputStream e(Object object) {
        return this.hg.getInputStreamIfExists((ResourceLocation)object);
    }

    public Object b(Reader reader) {
        return ModelBlockDefinition.parseFromReader(reader);
    }

    public Object c(Reader reader) {
        return ModelBlock.deserialize(reader);
    }
}

