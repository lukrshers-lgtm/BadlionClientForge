/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.Lists
 *  com.google.common.hash.Hashing
 *  com.google.common.io.Files
 *  com.google.common.util.concurrent.FutureCallback
 *  com.google.common.util.concurrent.Futures
 *  com.google.common.util.concurrent.ListenableFuture
 *  com.google.common.util.concurrent.SettableFuture
 *  org.apache.commons.io.FileUtils
 *  org.apache.commons.io.IOUtils
 *  org.apache.commons.io.comparator.LastModifiedFileComparator
 *  org.apache.commons.io.filefilter.IOFileFilter
 *  org.apache.commons.io.filefilter.TrueFileFilter
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.client.resources;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.google.common.hash.Hashing;
import com.google.common.io.Files;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.awt.image.BufferedImage;
import java.io.Closeable;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import net.badlion.a.C02050_OK;
import net.badlion.a.C02475_WL;
import net.badlion.a.C03502_aPe;
import net.badlion.a.C03564_aQn;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.hooks.C06405_m;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreenWorking;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.resources.FileResourcePack;
import net.minecraft.client.resources.FolderResourcePack;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.resources.data.IMetadataSerializer;
import net.minecraft.client.resources.data.PackMetadataSection;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.HttpUtil;
import net.minecraft.util.IProgressUpdate;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;
import org.apache.commons.io.comparator.LastModifiedFileComparator;
import org.apache.commons.io.filefilter.IOFileFilter;
import org.apache.commons.io.filefilter.TrueFileFilter;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ResourcePackRepository {
    private static final Logger logger = LogManager.getLogger();
    private static final FileFilter resourcePackFilter = new FileFilter(){

        @Override
        public boolean accept(File file) {
            boolean bl = file.isFile() && file.getName().endsWith(".zip");
            boolean bl2 = file.isDirectory() && new File(file, "pack.mcmeta").isFile();
            return bl || bl2;
        }
    };
    private final File dirResourcepacks;
    public final IResourcePack rprDefaultResourcePack;
    public final File dirServerResourcepacks;
    public final IMetadataSerializer rprMetadataSerializer;
    public IResourcePack resourcePackInstance;
    private final ReentrantLock lock = new ReentrantLock();
    private ListenableFuture<Object> downloadingPacks;
    private List<Entry> repositoryEntriesAll = Lists.newArrayList();
    public List<Entry> repositoryEntries = Lists.newArrayList();

    public ResourcePackRepository(File file, File file2, IResourcePack iResourcePack, IMetadataSerializer iMetadataSerializer, GameSettings gameSettings) {
        this.dirResourcepacks = file;
        this.dirServerResourcepacks = file2;
        this.rprDefaultResourcePack = iResourcePack;
        this.rprMetadataSerializer = iMetadataSerializer;
        this.fixDirResourcepacks();
        this.updateRepositoryEntriesAll();
        Iterator<String> iterator = C02050_OK.B(gameSettings.resourcePacks).iterator();
        if (!this.dirServerResourcepacks.exists()) {
            this.dirServerResourcepacks.mkdirs();
        }
        block0: while (iterator.hasNext()) {
            String string = iterator.next();
            for (Entry entry : this.repositoryEntriesAll) {
                if (!entry.getResourcePackName().equals(string)) continue;
                if (entry.func_183027_f() == 1 || gameSettings.incompatibleResourcePacks.contains(entry.getResourcePackName())) {
                    this.repositoryEntries.add(entry);
                    continue block0;
                }
                iterator.remove();
                logger.warn("Removed selected resource pack {} because it's no longer compatible", new Object[]{entry.getResourcePackName()});
            }
        }
    }

    private void fixDirResourcepacks() {
        if (this.dirResourcepacks.exists()) {
            if (!(this.dirResourcepacks.isDirectory() || this.dirResourcepacks.delete() && this.dirResourcepacks.mkdirs())) {
                logger.warn("Unable to recreate resourcepack folder, it exists but is not a directory: " + this.dirResourcepacks);
            }
        } else if (!this.dirResourcepacks.mkdirs()) {
            logger.warn("Unable to create resourcepack folder: " + this.dirResourcepacks);
        }
    }

    private List getResourcePackFiles() {
        return this.dirResourcepacks.isDirectory() ? Arrays.asList(this.dirResourcepacks.listFiles(resourcePackFilter)) : Collections.emptyList();
    }

    public void updateRepositoryEntriesAll() {
        ArrayList arrayList = Lists.newArrayList();
        for (C02475_WL object : C02050_OK.a(new C03502_aPe(this))) {
            arrayList.add(((C03564_aQn)object).bJE());
        }
        for (Entry entry : this.repositoryEntriesAll) {
            entry.closeResourcePack();
        }
        logger.info("Update Resource Packs Before : " + this.repositoryEntriesAll.size());
        this.repositoryEntriesAll = arrayList;
        logger.info("Update Resource Packs After : " + this.repositoryEntriesAll.size());
    }

    public List<Entry> getRepositoryEntriesAll() {
        return ImmutableList.copyOf(this.repositoryEntriesAll);
    }

    public List getMutableRepositoryEntries() {
        return this.repositoryEntries;
    }

    public List<Entry> getRepositoryEntries() {
        return ImmutableList.copyOf(this.repositoryEntries);
    }

    public void setRepositories(List<Entry> list) {
        this.repositoryEntries.clear();
        this.repositoryEntries.addAll(list);
    }

    public File getDirResourcepacks() {
        return this.dirResourcepacks;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public ListenableFuture<Object> downloadResourcePack(String string, final String string2) {
        String string3 = string2.matches("^[a-f0-9]{40}$") ? string2 : "legacy";
        final File file = new File(this.dirServerResourcepacks, string3);
        this.lock.lock();
        try {
            ListenableFuture<Object> listenableFuture;
            Object object;
            this.clearResourcePack();
            if (file.exists() && string2.length() == 40) {
                block8: {
                    ListenableFuture<Object> listenableFuture2;
                    object = Hashing.sha1().hashBytes(Files.toByteArray((File)file)).toString();
                    if (!((String)object).equals(string2)) break block8;
                    C05125_db.getInstance().fC().b(file, string2);
                    ListenableFuture<Object> listenableFuture3 = listenableFuture2 = this.setResourcePackInstance(file);
                    return listenableFuture3;
                }
                try {
                    logger.warn("File " + file + " had wrong hash (expected " + string2 + ", found " + (String)object + "). Deleting it.");
                    FileUtils.deleteQuietly((File)file);
                }
                catch (IOException iOException) {
                    logger.warn("File " + file + " couldn't be hashed. Deleting it.", (Throwable)iOException);
                    FileUtils.deleteQuietly((File)file);
                }
            }
            this.deleteOldServerResourcesPacks();
            object = new GuiScreenWorking();
            Map<String, String> map = Minecraft.getSessionInfo();
            final Minecraft minecraft = Minecraft.getMinecraft();
            Futures.getUnchecked(minecraft.addScheduledTask(new Runnable((GuiScreenWorking)object){
                final /* synthetic */ GuiScreenWorking val$guiscreenworking;
                {
                    this.val$guiscreenworking = guiScreenWorking;
                }

                @Override
                public void run() {
                    minecraft.displayGuiScreen(this.val$guiscreenworking);
                }
            }));
            final SettableFuture settableFuture = SettableFuture.create();
            this.downloadingPacks = HttpUtil.downloadResourcePack(file, string, map, 0x3200000, (IProgressUpdate)object, minecraft.getProxy());
            Futures.addCallback(this.downloadingPacks, (FutureCallback)new FutureCallback<Object>(){

                public void onSuccess(Object object) {
                    C05125_db.getInstance().fC().b(file, string2);
                    ResourcePackRepository.this.setResourcePackInstance(file);
                    settableFuture.set(null);
                }

                public void onFailure(Throwable throwable) {
                    settableFuture.setException(throwable);
                }
            });
            ListenableFuture<Object> listenableFuture4 = listenableFuture = this.downloadingPacks;
            return listenableFuture4;
        }
        finally {
            this.lock.unlock();
        }
    }

    private void deleteOldServerResourcesPacks() {
        ArrayList arrayList = Lists.newArrayList((Iterable)FileUtils.listFiles((File)this.dirServerResourcepacks, (IOFileFilter)TrueFileFilter.TRUE, (IOFileFilter)null));
        Collections.sort(arrayList, LastModifiedFileComparator.LASTMODIFIED_REVERSE);
        int n = 0;
        for (File file : arrayList) {
            if (n++ < 10) continue;
            logger.info("Deleting old server resource pack " + file.getName());
            FileUtils.deleteQuietly((File)file);
        }
    }

    public ListenableFuture<Object> setResourcePackInstance(File file) {
        this.resourcePackInstance = new FileResourcePack(file);
        return Minecraft.getMinecraft().scheduleResourcesRefresh();
    }

    public IResourcePack getResourcePackInstance() {
        return this.resourcePackInstance;
    }

    public void clearResourcePack() {
        this.lock.lock();
        try {
            if (this.downloadingPacks != null) {
                this.downloadingPacks.cancel(true);
            }
            this.downloadingPacks = null;
            if (this.resourcePackInstance != null) {
                this.resourcePackInstance = null;
                Minecraft.getMinecraft().scheduleResourcesRefresh();
            }
        }
        finally {
            this.lock.unlock();
        }
    }

    public class Entry {
        private final File resourcePackFile;
        private IResourcePack reResourcePack;
        private PackMetadataSection rePackMetadataSection;
        private BufferedImage texturePackIcon;
        public ResourceLocation locationTexturePackIcon;

        public Entry(File file) {
            this.resourcePackFile = file;
        }

        public void updateResourcePack() {
            this.reResourcePack = this.resourcePackFile.isDirectory() ? new FolderResourcePack(this.resourcePackFile) : new FileResourcePack(this.resourcePackFile);
            this.rePackMetadataSection = (PackMetadataSection)this.reResourcePack.getPackMetadata(ResourcePackRepository.this.rprMetadataSerializer, "pack");
            this.closeResourcePack();
        }

        public void bindTexturePackIcon(TextureManager textureManager) {
            if (this.locationTexturePackIcon == null) {
                BufferedImage bufferedImage = null;
                try {
                    bufferedImage = this.reResourcePack.getPackImage();
                }
                catch (Exception exception) {
                    logger.info("Failed to bind texture pack Icon for: " + this.getResourcePackName());
                    logger.catching((Throwable)exception);
                }
                if (bufferedImage == null) {
                    try {
                        bufferedImage = ResourcePackRepository.this.rprDefaultResourcePack.getPackImage();
                    }
                    catch (IOException iOException) {
                        logger.info("Failed to bind default texture pack Icon for: " + this.getResourcePackName());
                        logger.catching((Throwable)iOException);
                    }
                }
                if (bufferedImage != null) {
                    bufferedImage = C06405_m.g(bufferedImage);
                    this.locationTexturePackIcon = textureManager.getDynamicTextureLocation("texturepackicon", new DynamicTexture(bufferedImage));
                }
                this.closeResourcePack();
            }
            if (this.locationTexturePackIcon != null) {
                textureManager.bindTexture(this.locationTexturePackIcon);
            }
        }

        public void unbindTexturePackIcon(TextureManager textureManager) {
            if (this.locationTexturePackIcon != null) {
                textureManager.deleteTexture(this.locationTexturePackIcon);
                this.locationTexturePackIcon = null;
            }
        }

        public void closeResourcePack() {
            if (this.reResourcePack instanceof Closeable) {
                IOUtils.closeQuietly((Closeable)((Closeable)((Object)this.reResourcePack)));
            }
        }

        public IResourcePack getResourcePack() {
            return this.reResourcePack;
        }

        public String getResourcePackName() {
            return this.reResourcePack.getPackName();
        }

        public String getTexturePackDescription() {
            return this.rePackMetadataSection == null ? (Object)((Object)EnumChatFormatting.RED) + "Invalid pack.mcmeta (or missing 'pack' section)" : this.rePackMetadataSection.getPackDescription().getFormattedText();
        }

        public int func_183027_f() {
            return this.rePackMetadataSection == null ? 0 : this.rePackMetadataSection.getPackFormat();
        }

        public File getResourcePackFile() {
            return this.resourcePackFile;
        }

        public boolean equals(Object object) {
            return this == object ? true : (object instanceof Entry ? this.toString().equals(object.toString()) : false);
        }

        public int hashCode() {
            return this.toString().hashCode();
        }

        public String toString() {
            return String.format("%s:%s:%d", this.resourcePackFile.getName(), this.resourcePackFile.isDirectory() ? "folder" : "zip", this.resourcePackFile.lastModified());
        }
    }
}

