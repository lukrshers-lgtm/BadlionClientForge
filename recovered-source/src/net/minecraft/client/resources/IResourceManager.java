/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.resources;

import java.io.InputStream;
import java.util.List;
import java.util.Set;
import net.minecraft.client.renderer.block.model.ModelBlock;
import net.minecraft.client.renderer.block.model.ModelBlockDefinition;
import net.minecraft.client.resources.IResource;
import net.minecraft.util.ResourceLocation;

public interface IResourceManager {
    public Set<String> getResourceDomains();

    public IResource getResource(ResourceLocation var1);

    public List<IResource> getAllResources(ResourceLocation var1);

    public IResource getResourceImage(ResourceLocation var1);

    public IResource getResourceIfExists(ResourceLocation var1);

    public InputStream openStreamIfExists(ResourceLocation var1);

    public List<InputStream> getAllStreams(ResourceLocation var1);

    public List<ModelBlockDefinition> getAllBlockDefinitions(ResourceLocation var1);

    public ModelBlock getModelBlock(ResourceLocation var1);
}

