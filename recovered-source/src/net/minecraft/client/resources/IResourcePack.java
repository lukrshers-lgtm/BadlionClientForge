/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.resources;

import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.util.Set;
import net.badlion.clientcommon.util.C06934_aT;
import net.minecraft.client.renderer.block.model.ModelBlock;
import net.minecraft.client.renderer.block.model.ModelBlockDefinition;
import net.minecraft.client.resources.data.IMetadataSection;
import net.minecraft.client.resources.data.IMetadataSerializer;
import net.minecraft.util.ResourceLocation;

public interface IResourcePack {
    public InputStream getInputStream(ResourceLocation var1);

    public boolean resourceExists(ResourceLocation var1);

    public Set<String> getResourceDomains();

    public <T extends IMetadataSection> T getPackMetadata(IMetadataSerializer var1, String var2);

    public BufferedImage getPackImage();

    public String getPackName();

    public InputStream getInputStreamIfExists(ResourceLocation var1);

    public ModelBlockDefinition getBlockDefinitionIfExists(ResourceLocation var1);

    public ModelBlock getModelBlockIfExists(ResourceLocation var1);

    public C06934_aT getImageDataIfExists(ResourceLocation var1);
}

