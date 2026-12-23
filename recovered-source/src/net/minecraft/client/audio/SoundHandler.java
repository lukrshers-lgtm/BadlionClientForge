/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  org.apache.commons.io.IOUtils
 *  org.apache.commons.lang3.ArrayUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.client.audio;

import com.google.common.collect.Lists;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;
import java.util.Random;
import net.badlion.a.C05086_cp;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.ISoundEventAccessor;
import net.minecraft.client.audio.SoundCategory;
import net.minecraft.client.audio.SoundEventAccessor;
import net.minecraft.client.audio.SoundEventAccessorComposite;
import net.minecraft.client.audio.SoundList;
import net.minecraft.client.audio.SoundManager;
import net.minecraft.client.audio.SoundPoolEntry;
import net.minecraft.client.audio.SoundRegistry;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ITickable;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class SoundHandler
implements IResourceManagerReloadListener,
ITickable {
    private static final Logger logger = LogManager.getLogger();
    private static final Gson GSON = new GsonBuilder().registerTypeAdapter(SoundList.class, (Object)new C05086_cp()).create();
    private static final ParameterizedType TYPE = new ParameterizedType(){

        @Override
        public Type[] getActualTypeArguments() {
            return new Type[]{String.class, SoundList.class};
        }

        @Override
        public Type getRawType() {
            return Map.class;
        }

        @Override
        public Type getOwnerType() {
            return null;
        }
    };
    public static final SoundPoolEntry missing_sound = new SoundPoolEntry(new ResourceLocation("meta:missing_sound"), 0.0, 0.0, false);
    public final SoundRegistry sndRegistry = new SoundRegistry();
    private final SoundManager sndManager;
    private final IResourceManager mcResourceManager;

    public SoundHandler(IResourceManager iResourceManager, GameSettings gameSettings) {
        this.mcResourceManager = iResourceManager;
        this.sndManager = new SoundManager(this, gameSettings);
    }

    @Override
    public void onResourceManagerReload(IResourceManager iResourceManager) {
        this.sndManager.reloadSoundSystem();
        this.sndRegistry.clearMap();
        for (String string : iResourceManager.getResourceDomains()) {
            try {
                for (InputStream inputStream : iResourceManager.getAllStreams(new ResourceLocation(string, "sounds.json"))) {
                    try {
                        Map<String, SoundList> map = this.getSoundMap(inputStream);
                        for (Map.Entry<String, SoundList> entry : map.entrySet()) {
                            this.loadSoundResource(new ResourceLocation(string, entry.getKey()), entry.getValue());
                        }
                    }
                    catch (RuntimeException runtimeException) {
                        logger.warn("Invalid sounds.json", (Throwable)runtimeException);
                    }
                }
            }
            catch (IOException iOException) {
            }
        }
    }

    protected Map<String, SoundList> getSoundMap(InputStream inputStream) {
        Map map;
        try {
            map = (Map)GSON.fromJson((Reader)new InputStreamReader(inputStream), (Type)TYPE);
        }
        finally {
            IOUtils.closeQuietly((InputStream)inputStream);
        }
        return map;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    private void loadSoundResource(ResourceLocation resourceLocation, SoundList soundList) {
        SoundEventAccessorComposite soundEventAccessorComposite;
        boolean bl;
        boolean bl2 = bl = !this.sndRegistry.containsKey(resourceLocation);
        if (!bl && !soundList.canReplaceExisting()) {
            soundEventAccessorComposite = (SoundEventAccessorComposite)this.sndRegistry.getObject(resourceLocation);
        } else {
            if (!bl) {
                logger.debug("Replaced sound event location {}", new Object[]{resourceLocation});
            }
            soundEventAccessorComposite = new SoundEventAccessorComposite(resourceLocation, 1.0, 1.0, soundList.getSoundCategory());
            this.sndRegistry.registerSound(soundEventAccessorComposite);
        }
        block10: for (final SoundList.SoundEntry soundEntry : soundList.getSoundList()) {
            ISoundEventAccessor<SoundPoolEntry> iSoundEventAccessor;
            String string = soundEntry.getSoundEntryName();
            ResourceLocation resourceLocation2 = new ResourceLocation(string);
            final String string2 = string.contains(":") ? resourceLocation2.getResourceDomain() : resourceLocation.getResourceDomain();
            switch (soundEntry.getSoundEntryType()) {
                case FILE: {
                    ResourceLocation resourceLocation3 = new ResourceLocation(string2, "sounds/" + resourceLocation2.getResourcePath() + ".ogg");
                    InputStream inputStream = null;
                    try {
                        inputStream = this.mcResourceManager.getResource(resourceLocation3).getInputStream();
                    }
                    catch (FileNotFoundException fileNotFoundException) {
                        logger.warn("File {} does not exist, cannot add it to event {}", new Object[]{resourceLocation3, resourceLocation});
                        IOUtils.closeQuietly((InputStream)inputStream);
                        continue block10;
                    }
                    catch (IOException iOException) {
                        logger.warn("Could not load sound file " + resourceLocation3 + ", cannot add it to event " + resourceLocation, (Throwable)iOException);
                        {
                            catch (Throwable throwable) {
                                IOUtils.closeQuietly(inputStream);
                                throw throwable;
                            }
                        }
                        IOUtils.closeQuietly((InputStream)inputStream);
                        continue block10;
                    }
                    IOUtils.closeQuietly((InputStream)inputStream);
                    iSoundEventAccessor = new SoundEventAccessor(new SoundPoolEntry(resourceLocation3, soundEntry.getSoundEntryPitch(), soundEntry.getSoundEntryVolume(), soundEntry.isStreaming()), soundEntry.getSoundEntryWeight());
                    break;
                }
                case SOUND_EVENT: {
                    iSoundEventAccessor = new ISoundEventAccessor<SoundPoolEntry>(){
                        final ResourceLocation field_148726_a;
                        {
                            this.field_148726_a = new ResourceLocation(string2, soundEntry.getSoundEntryName());
                        }

                        @Override
                        public int getWeight() {
                            SoundEventAccessorComposite soundEventAccessorComposite = (SoundEventAccessorComposite)SoundHandler.this.sndRegistry.getObject(this.field_148726_a);
                            return soundEventAccessorComposite == null ? 0 : soundEventAccessorComposite.getWeight();
                        }

                        @Override
                        public SoundPoolEntry cloneEntry() {
                            SoundEventAccessorComposite soundEventAccessorComposite = (SoundEventAccessorComposite)SoundHandler.this.sndRegistry.getObject(this.field_148726_a);
                            return soundEventAccessorComposite == null ? missing_sound : soundEventAccessorComposite.cloneEntry();
                        }

                        @Override
                        public /* synthetic */ Object cloneEntry() {
                            return this.cloneEntry();
                        }
                    };
                    break;
                }
                default: {
                    throw new IllegalStateException("IN YOU FACE");
                }
            }
            soundEventAccessorComposite.addSoundToEventPool(iSoundEventAccessor);
        }
    }

    public SoundEventAccessorComposite getSound(ResourceLocation resourceLocation) {
        return (SoundEventAccessorComposite)this.sndRegistry.getObject(resourceLocation);
    }

    public void playSound(ISound iSound) {
        this.sndManager.playSound(iSound);
    }

    public void playDelayedSound(ISound iSound, int n) {
        this.sndManager.playDelayedSound(iSound, n);
    }

    public void setListener(EntityPlayer entityPlayer, float f2) {
        this.sndManager.setListener(entityPlayer, f2);
    }

    public void pauseSounds() {
        this.sndManager.pauseAllSounds();
    }

    public void stopSounds() {
        this.sndManager.stopAllSounds();
    }

    public void unloadSounds() {
        this.sndManager.unloadSoundSystem();
    }

    @Override
    public void update() {
        this.sndManager.updateAllSounds();
    }

    public void resumeSounds() {
        this.sndManager.resumeAllSounds();
    }

    public void setSoundLevel(SoundCategory soundCategory, float f2) {
        if (soundCategory == SoundCategory.MASTER && f2 <= 0.0f) {
            this.stopSounds();
        }
        this.sndManager.setSoundCategoryVolume(soundCategory, f2);
    }

    public void stopSound(ISound iSound) {
        this.sndManager.stopSound(iSound);
    }

    public SoundEventAccessorComposite getRandomSoundFromCategories(SoundCategory ... soundCategoryArray) {
        ArrayList arrayList = Lists.newArrayList();
        for (ResourceLocation resourceLocation : this.sndRegistry.getKeys()) {
            SoundEventAccessorComposite soundEventAccessorComposite = (SoundEventAccessorComposite)this.sndRegistry.getObject(resourceLocation);
            if (!ArrayUtils.contains((Object[])soundCategoryArray, (Object)((Object)soundEventAccessorComposite.getSoundCategory()))) continue;
            arrayList.add(soundEventAccessorComposite);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return (SoundEventAccessorComposite)arrayList.get(new Random().nextInt(arrayList.size()));
    }

    public boolean isSoundPlaying(ISound iSound) {
        return this.sndManager.isSoundPlaying(iSound);
    }
}

