/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.client.renderer.texture;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import net.badlion.clientcommon.util.C06969_bB;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.ITickable;
import net.minecraft.client.renderer.texture.ITickableTextureObject;
import net.minecraft.client.renderer.texture.SimpleTexture;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.util.ReportedException;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class TextureManager
implements ITickable,
IResourceManagerReloadListener {
    private static final Logger logger = LogManager.getLogger();
    public final Map<ResourceLocation, ITextureObject> mapTextureObjects = new ConcurrentHashMap<ResourceLocation, ITextureObject>();
    private final List<ITickable> listTickables = Lists.newArrayList();
    public final Map<String, Integer> mapTextureCounters = Maps.newHashMap();
    private IResourceManager theResourceManager;

    public TextureManager(IResourceManager iResourceManager) {
        this.theResourceManager = iResourceManager;
    }

    public void bindTexture(ResourceLocation resourceLocation) {
        ITextureObject iTextureObject = this.mapTextureObjects.get(resourceLocation);
        if (iTextureObject == null) {
            iTextureObject = new SimpleTexture(resourceLocation);
            this.loadTexture(resourceLocation, iTextureObject);
        }
        TextureUtil.bindTexture(iTextureObject.getGlTextureId());
    }

    public boolean loadTickableTexture(ResourceLocation resourceLocation, ITickableTextureObject iTickableTextureObject) {
        if (this.loadTexture(resourceLocation, iTickableTextureObject)) {
            this.listTickables.add(iTickableTextureObject);
            return true;
        }
        return false;
    }

    public boolean loadTexture(ResourceLocation resourceLocation, ITextureObject iTextureObject) {
        boolean bl = true;
        try {
            if (resourceLocation.getResourcePath().contains("skins/")) {
                ++C06969_bB.cHL;
            }
            iTextureObject.loadTexture(this.theResourceManager);
        }
        catch (IOException iOException) {
            logger.warn("Failed to load texture: " + resourceLocation, (Throwable)iOException);
            iTextureObject = TextureUtil.missingTexture;
            this.mapTextureObjects.put(resourceLocation, iTextureObject);
            bl = false;
        }
        catch (Throwable throwable) {
            CrashReport crashReport = CrashReport.makeCrashReport(throwable, "Registering texture");
            CrashReportCategory crashReportCategory = crashReport.makeCategory("Resource location being registered");
            crashReportCategory.addCrashSection("Resource location", resourceLocation);
            final ITextureObject iTextureObject2 = iTextureObject;
            crashReportCategory.addCrashSectionCallable("Texture object class", new Callable<String>(){

                @Override
                public String call() {
                    return iTextureObject2.getClass().getName();
                }

                @Override
                public /* synthetic */ Object call() {
                    return this.call();
                }
            });
            throw new ReportedException(crashReport);
        }
        this.mapTextureObjects.put(resourceLocation, iTextureObject);
        return bl;
    }

    public ITextureObject getTexture(ResourceLocation resourceLocation) {
        return this.mapTextureObjects.get(resourceLocation);
    }

    public ResourceLocation getDynamicTextureLocation(String string, DynamicTexture dynamicTexture) {
        Integer n = this.mapTextureCounters.get(string);
        n = n == null ? Integer.valueOf(1) : Integer.valueOf(n + 1);
        this.mapTextureCounters.put(string, n);
        ResourceLocation resourceLocation = new ResourceLocation(String.format("dynamic/%s_%d", string, n));
        this.loadTexture(resourceLocation, dynamicTexture);
        return resourceLocation;
    }

    @Override
    public void tick() {
        for (ITickable iTickable : this.listTickables) {
            iTickable.tick();
        }
    }

    public void deleteTexture(ResourceLocation resourceLocation) {
        ITextureObject iTextureObject = this.getTexture(resourceLocation);
        if (iTextureObject != null) {
            TextureUtil.deleteTexture(iTextureObject.getGlTextureId());
            this.mapTextureObjects.remove(resourceLocation);
        }
    }

    @Override
    public void onResourceManagerReload(IResourceManager iResourceManager) {
        for (Map.Entry<ResourceLocation, ITextureObject> entry : this.mapTextureObjects.entrySet()) {
            this.loadTexture(entry.getKey(), entry.getValue());
        }
    }
}

