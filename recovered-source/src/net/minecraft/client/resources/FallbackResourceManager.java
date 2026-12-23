/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.client.resources;

import com.google.common.collect.Lists;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import net.minecraft.client.renderer.block.model.ModelBlock;
import net.minecraft.client.renderer.block.model.ModelBlockDefinition;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.resources.SimpleResource;
import net.minecraft.client.resources.data.IMetadataSerializer;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class FallbackResourceManager
implements IResourceManager {
    private static final Logger logger = LogManager.getLogger();
    protected final List<IResourcePack> resourcePacks = Lists.newArrayList();
    private final IMetadataSerializer frmMetadataSerializer;

    public FallbackResourceManager(IMetadataSerializer iMetadataSerializer) {
        this.frmMetadataSerializer = iMetadataSerializer;
    }

    public void addResourcePack(IResourcePack iResourcePack) {
        this.resourcePacks.add(iResourcePack);
    }

    @Override
    public Set<String> getResourceDomains() {
        return null;
    }

    @Override
    public IResource getResourceIfExists(ResourceLocation resourceLocation) {
        ResourceLocation resourceLocation2 = FallbackResourceManager.getLocationMcmeta(resourceLocation);
        InputStream inputStream = null;
        for (int i = this.resourcePacks.size() - 1; i >= 0; --i) {
            InputStream inputStream2;
            IResourcePack iResourcePack = this.resourcePacks.get(i);
            if (inputStream == null) {
                inputStream = iResourcePack.getInputStreamIfExists(resourceLocation2);
            }
            if ((inputStream2 = iResourcePack.getInputStreamIfExists(resourceLocation)) == null) continue;
            SimpleResource simpleResource = new SimpleResource(iResourcePack.getPackName(), resourceLocation, inputStream2, inputStream, this.frmMetadataSerializer);
            simpleResource.packPos = i;
            simpleResource.resourcePack = iResourcePack;
            return simpleResource;
        }
        return null;
    }

    @Override
    public IResource getResource(ResourceLocation resourceLocation) {
        IResource iResource = this.getResourceIfExists(resourceLocation);
        if (iResource == null) {
            throw new FileNotFoundException(resourceLocation.toString());
        }
        return iResource;
    }

    @Override
    public IResource getResourceImage(ResourceLocation resourceLocation) {
        ResourceLocation resourceLocation2 = FallbackResourceManager.getLocationMcmeta(resourceLocation);
        InputStream inputStream = null;
        for (int i = this.resourcePacks.size() - 1; i >= 0; --i) {
            IResourcePack iResourcePack = this.resourcePacks.get(i);
            if (inputStream == null) {
                inputStream = iResourcePack.getInputStreamIfExists(resourceLocation2);
            }
            if (!iResourcePack.resourceExists(resourceLocation)) continue;
            SimpleResource simpleResource = new SimpleResource(iResourcePack.getPackName(), resourceLocation, null, inputStream, this.frmMetadataSerializer);
            simpleResource.packPos = i;
            simpleResource.resourcePack = iResourcePack;
            return simpleResource;
        }
        throw new FileNotFoundException(resourceLocation.toString());
    }

    @Override
    public InputStream openStreamIfExists(ResourceLocation resourceLocation) {
        List<IResourcePack> list = this.resourcePacks;
        for (int i = list.size() - 1; i >= 0; --i) {
            IResourcePack iResourcePack = list.get(i);
            InputStream inputStream = iResourcePack.getInputStreamIfExists(resourceLocation);
            if (inputStream == null) continue;
            return inputStream;
        }
        return null;
    }

    @Override
    public List<InputStream> getAllStreams(ResourceLocation resourceLocation) {
        ArrayList<InputStream> arrayList = new ArrayList<InputStream>(this.resourcePacks.size());
        int n = this.resourcePacks.size();
        for (int i = 0; i < n; ++i) {
            IResourcePack iResourcePack = this.resourcePacks.get(i);
            InputStream inputStream = iResourcePack.getInputStreamIfExists(resourceLocation);
            if (inputStream == null) continue;
            arrayList.add(inputStream);
        }
        if (arrayList.isEmpty()) {
            throw new FileNotFoundException(resourceLocation.toString());
        }
        return arrayList;
    }

    @Override
    public List<ModelBlockDefinition> getAllBlockDefinitions(ResourceLocation resourceLocation) {
        ArrayList arrayList = Lists.newArrayList();
        for (int i = 0; i < this.resourcePacks.size(); ++i) {
            IResourcePack iResourcePack = this.resourcePacks.get(i);
            ModelBlockDefinition modelBlockDefinition = iResourcePack.getBlockDefinitionIfExists(resourceLocation);
            if (modelBlockDefinition == null) continue;
            arrayList.add(modelBlockDefinition);
        }
        if (arrayList.isEmpty()) {
            throw new FileNotFoundException(resourceLocation.toString());
        }
        return arrayList;
    }

    @Override
    public ModelBlock getModelBlock(ResourceLocation resourceLocation) {
        List<IResourcePack> list = this.resourcePacks;
        for (int i = list.size() - 1; i >= 0; --i) {
            IResourcePack iResourcePack = list.get(i);
            ModelBlock modelBlock = iResourcePack.getModelBlockIfExists(resourceLocation);
            if (modelBlock == null) continue;
            return modelBlock;
        }
        throw new FileNotFoundException(resourceLocation.toString());
    }

    protected InputStream getInputStream(ResourceLocation resourceLocation, IResourcePack iResourcePack) {
        InputStream inputStream = iResourcePack.getInputStream(resourceLocation);
        return logger.isDebugEnabled() ? new InputStreamLeakedResourceLogger(inputStream, resourceLocation, iResourcePack.getPackName()) : inputStream;
    }

    @Override
    public List<IResource> getAllResources(ResourceLocation resourceLocation) {
        ArrayList arrayList = Lists.newArrayList();
        ResourceLocation resourceLocation2 = FallbackResourceManager.getLocationMcmeta(resourceLocation);
        for (int i = 0; i < this.resourcePacks.size(); ++i) {
            IResourcePack iResourcePack = this.resourcePacks.get(i);
            InputStream inputStream = iResourcePack.getInputStreamIfExists(resourceLocation);
            if (inputStream == null) continue;
            InputStream inputStream2 = iResourcePack.getInputStreamIfExists(resourceLocation2);
            SimpleResource simpleResource = new SimpleResource(iResourcePack.getPackName(), resourceLocation, inputStream, inputStream2, this.frmMetadataSerializer);
            simpleResource.packPos = i;
            simpleResource.resourcePack = iResourcePack;
            arrayList.add(simpleResource);
        }
        if (arrayList.isEmpty()) {
            throw new FileNotFoundException(resourceLocation.toString());
        }
        return arrayList;
    }

    static ResourceLocation getLocationMcmeta(ResourceLocation resourceLocation) {
        return new ResourceLocation(resourceLocation.getResourceDomain(), resourceLocation.getResourcePath() + ".mcmeta");
    }

    static class InputStreamLeakedResourceLogger
    extends InputStream {
        private final InputStream inputStream;
        private final String message;
        private boolean isClosed = false;

        public InputStreamLeakedResourceLogger(InputStream inputStream, ResourceLocation resourceLocation, String string) {
            this.inputStream = inputStream;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            new Exception().printStackTrace(new PrintStream(byteArrayOutputStream));
            this.message = "Leaked resource: '" + resourceLocation + "' loaded from pack: '" + string + "'\n" + byteArrayOutputStream.toString();
        }

        @Override
        public void close() {
            this.inputStream.close();
            this.isClosed = true;
        }

        protected void finalize() {
            if (!this.isClosed) {
                logger.warn(this.message);
            }
            super.finalize();
        }

        @Override
        public int read() {
            return this.inputStream.read();
        }
    }
}

