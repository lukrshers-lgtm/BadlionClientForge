/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.BiMap
 *  com.google.common.collect.HashBiMap
 *  com.google.common.collect.HashMultimap
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Multimap
 *  io.netty.util.internal.ThreadLocalRandom
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.apache.logging.log4j.Marker
 *  org.apache.logging.log4j.MarkerManager
 *  paulscode.sound.SoundSystem
 *  paulscode.sound.SoundSystemConfig
 *  paulscode.sound.SoundSystemException
 *  paulscode.sound.SoundSystemLogger
 *  paulscode.sound.Source
 *  paulscode.sound.codecs.CodecJOrbis
 *  paulscode.sound.libraries.LibraryLWJGLOpenAL
 */
package net.minecraft.client.audio;

import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Multimap;
import io.netty.util.internal.ThreadLocalRandom;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandler;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C04083_ait;
import net.badlion.a.C05125_db;
import net.badlion.a.C05221_fR;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.ITickableSound;
import net.minecraft.client.audio.SoundCategory;
import net.minecraft.client.audio.SoundEventAccessorComposite;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.client.audio.SoundPoolEntry;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.Marker;
import org.apache.logging.log4j.MarkerManager;
import paulscode.sound.SoundSystem;
import paulscode.sound.SoundSystemConfig;
import paulscode.sound.SoundSystemException;
import paulscode.sound.SoundSystemLogger;
import paulscode.sound.Source;
import paulscode.sound.codecs.CodecJOrbis;
import paulscode.sound.libraries.LibraryLWJGLOpenAL;

public class SoundManager {
    private static final Marker LOG_MARKER = MarkerManager.getMarker((String)"SOUNDS");
    private static final Logger logger = LogManager.getLogger();
    private final SoundHandler sndHandler;
    private final GameSettings options;
    private SoundSystemStarterThread sndSystem;
    private boolean loaded;
    private int playTime = 0;
    private final Map<String, ISound> playingSounds = HashBiMap.create();
    private final Map<ISound, String> invPlayingSounds = ((BiMap)this.playingSounds).inverse();
    private Map<ISound, SoundPoolEntry> playingSoundPoolEntries = Maps.newHashMap();
    private final Multimap<SoundCategory, String> categorySounds = HashMultimap.create();
    private final List<ITickableSound> tickableSounds = Lists.newArrayList();
    private final Map<ISound, Integer> delayedSounds = Maps.newHashMap();
    private final Map<String, Integer> playingSoundsStopTime = Maps.newHashMap();

    public SoundManager(SoundHandler soundHandler, GameSettings gameSettings) {
        this.sndHandler = soundHandler;
        this.options = gameSettings;
        try {
            SoundSystemConfig.addLibrary(LibraryLWJGLOpenAL.class);
            SoundSystemConfig.setCodec((String)"ogg", CodecJOrbis.class);
        }
        catch (SoundSystemException soundSystemException) {
            logger.error(LOG_MARKER, "Error linking with the LibraryJavaSound plug-in", (Throwable)soundSystemException);
        }
    }

    public void reloadSoundSystem() {
        this.unloadSoundSystem();
        this.loadSoundSystem();
    }

    private synchronized void loadSoundSystem() {
        if (!this.loaded) {
            try {
                new Thread(new Runnable(){

                    @Override
                    public void run() {
                        SoundSystemConfig.setLogger((SoundSystemLogger)new SoundSystemLogger(){

                            public void message(String string, int n) {
                                if (!string.isEmpty()) {
                                    logger.info(string);
                                }
                            }

                            public void importantMessage(String string, int n) {
                                if (!string.isEmpty()) {
                                    logger.warn(string);
                                }
                            }

                            public void errorMessage(String string, String string2, int n) {
                                if (!string2.isEmpty()) {
                                    logger.error("Error in class '" + string + "'");
                                    logger.error(string2);
                                }
                            }
                        });
                        SoundManager soundManager = SoundManager.this;
                        soundManager.getClass();
                        SoundManager.this.sndSystem = soundManager.new SoundSystemStarterThread();
                        SoundManager.this.loaded = true;
                        SoundManager.this.sndSystem.setMasterVolume(SoundManager.this.options.getSoundLevel(SoundCategory.MASTER));
                        logger.info(LOG_MARKER, "Sound engine started");
                    }
                }, "Sound Library Loader").start();
            }
            catch (RuntimeException runtimeException) {
                logger.error(LOG_MARKER, "Error starting SoundSystem. Turning off sounds & music", (Throwable)runtimeException);
                this.options.setSoundLevel(SoundCategory.MASTER, 0.0f);
                this.options.saveOptions();
            }
        }
    }

    private float getSoundCategoryVolume(SoundCategory soundCategory) {
        return soundCategory != null && soundCategory != SoundCategory.MASTER ? this.options.getSoundLevel(soundCategory) : 1.0f;
    }

    public void setSoundCategoryVolume(SoundCategory soundCategory, float f2) {
        if (this.loaded) {
            if (soundCategory == SoundCategory.MASTER) {
                this.sndSystem.setMasterVolume(f2);
            } else {
                for (String string : this.categorySounds.get((Object)soundCategory)) {
                    ISound iSound = this.playingSounds.get(string);
                    float f3 = this.getNormalizedVolume(iSound, this.playingSoundPoolEntries.get(iSound), soundCategory);
                    if (f3 <= 0.0f) {
                        this.stopSound(iSound);
                        continue;
                    }
                    this.sndSystem.setVolume(string, f3);
                }
            }
        }
    }

    public void unloadSoundSystem() {
        if (this.loaded) {
            this.stopAllSounds();
            boolean bl = false;
            if (Minecraft.getMinecraft().running) {
                try {
                    bl = this.sndSystem.switchLibrary(LibraryLWJGLOpenAL.class);
                    if (bl) {
                        this.sndSystem.setMasterVolume(this.options.getSoundLevel(SoundCategory.MASTER));
                    }
                }
                catch (SoundSystemException soundSystemException) {
                    logger.error("Unable to re-initialize sound library", (Throwable)soundSystemException);
                }
            }
            if (!bl) {
                this.loaded = false;
                this.sndSystem.cleanup();
            }
        }
    }

    public void stopAllSounds() {
        if (this.loaded) {
            for (String string : this.playingSounds.keySet()) {
                this.sndSystem.stop(string);
            }
            this.playingSounds.clear();
            this.delayedSounds.clear();
            this.tickableSounds.clear();
            this.categorySounds.clear();
            this.playingSoundPoolEntries.clear();
            this.playingSoundsStopTime.clear();
        }
    }

    public void updateAllSounds() {
        ISound iSound;
        Map.Entry<ISound, Integer> entry;
        ++this.playTime;
        for (ITickableSound iterator2 : this.tickableSounds) {
            iterator2.update();
            if (iterator2.isDonePlaying()) {
                this.stopSound(iterator2);
                continue;
            }
            entry = this.invPlayingSounds.get(iterator2);
            this.sndSystem.setVolume((String)((Object)entry), this.getNormalizedVolume(iterator2, this.playingSoundPoolEntries.get(iterator2), this.sndHandler.getSound(iterator2.getSoundLocation()).getSoundCategory()));
            this.sndSystem.setPitch((String)((Object)entry), this.getNormalizedPitch(iterator2, this.playingSoundPoolEntries.get(iterator2)));
            this.sndSystem.setPosition((String)((Object)entry), iterator2.getXPosF(), iterator2.getYPosF(), iterator2.getZPosF());
        }
        Iterator<Object> iterator3 = this.playingSounds.entrySet().iterator();
        while (iterator3.hasNext()) {
            int n;
            Map.Entry entry2 = (Map.Entry)iterator3.next();
            entry = (String)entry2.getKey();
            iSound = (ISound)entry2.getValue();
            if (this.sndSystem.playing((String)((Object)entry)) || (n = this.playingSoundsStopTime.get(entry).intValue()) > this.playTime) continue;
            int n2 = iSound.getRepeatDelay();
            if (iSound.canRepeat() && n2 > 0) {
                this.delayedSounds.put(iSound, this.playTime + n2);
            }
            iterator3.remove();
            logger.debug(LOG_MARKER, "Removed channel {} because it's not playing anymore", new Object[]{entry});
            this.sndSystem.removeSource((String)((Object)entry));
            this.playingSoundsStopTime.remove(entry);
            this.playingSoundPoolEntries.remove(iSound);
            try {
                this.categorySounds.remove((Object)this.sndHandler.getSound(iSound.getSoundLocation()).getSoundCategory(), (Object)entry);
            }
            catch (RuntimeException runtimeException) {
                // empty catch block
            }
            if (!(iSound instanceof ITickableSound)) continue;
            this.tickableSounds.remove(iSound);
        }
        Iterator<Map.Entry<ISound, Integer>> iterator = this.delayedSounds.entrySet().iterator();
        while (iterator.hasNext()) {
            entry = iterator.next();
            if (this.playTime < (Integer)entry.getValue()) continue;
            iSound = (ISound)entry.getKey();
            if (iSound instanceof ITickableSound) {
                ((ITickableSound)iSound).update();
            }
            this.playSound(iSound);
            iterator.remove();
        }
    }

    public boolean isSoundPlaying(ISound iSound) {
        if (!this.loaded) {
            return false;
        }
        String string = this.invPlayingSounds.get(iSound);
        return string == null ? false : this.sndSystem.playing(string) || this.playingSoundsStopTime.containsKey(string) && this.playingSoundsStopTime.get(string) <= this.playTime;
    }

    public void stopSound(ISound iSound) {
        String string;
        if (this.loaded && (string = this.invPlayingSounds.get(iSound)) != null) {
            this.sndSystem.stop(string);
        }
    }

    public void playSound(ISound iSound) {
        if (this.loaded) {
            if (this.sndSystem.getMasterVolume() <= 0.0f) {
                logger.debug(LOG_MARKER, "Skipped playing soundEvent: {}, master volume was zero", new Object[]{iSound.getSoundLocation()});
            } else {
                SoundEventAccessorComposite soundEventAccessorComposite = this.sndHandler.getSound(iSound.getSoundLocation());
                if (soundEventAccessorComposite == null) {
                    logger.warn(LOG_MARKER, "Unable to play unknown soundEvent: {}", new Object[]{iSound.getSoundLocation()});
                } else {
                    SoundPoolEntry soundPoolEntry = soundEventAccessorComposite.cloneEntry();
                    if (soundPoolEntry == SoundHandler.missing_sound) {
                        logger.warn(LOG_MARKER, "Unable to play empty soundEvent: {}", new Object[]{soundEventAccessorComposite.getSoundEventLocation()});
                    } else {
                        boolean bl;
                        C02608_Ym c02608_Ym = C05125_db.getInstance().getActiveModProfile();
                        C05221_fR c05221_fR = new C05221_fR(iSound.getSoundLocation().getResourcePath(), iSound.getXPosF(), iSound.getYPosF(), iSound.getZPosF(), iSound.getVolume(), iSound.getPitch());
                        c02608_Ym.passEvent(c05221_fR);
                        boolean bl2 = bl = c05221_fR.lR() != 1.0f && c02608_Ym.getSoundsMod().isEnabled();
                        if (C04083_ait.bhz.hd(iSound.getSoundLocation().getResourcePath())) {
                            return;
                        }
                        if (!C04083_ait.bhD.a(iSound.getSoundLocation().getResourcePath(), (double)iSound.getXPosF(), (double)iSound.getYPosF(), (double)iSound.getZPosF())) {
                            return;
                        }
                        float f2 = iSound.getVolume();
                        float f3 = 16.0f;
                        if (f2 > 1.0f) {
                            f3 *= f2;
                        }
                        SoundCategory soundCategory = soundEventAccessorComposite.getSoundCategory();
                        float f4 = !bl ? this.getNormalizedVolume(iSound, soundPoolEntry, soundCategory) : c05221_fR.lR();
                        double d2 = this.getNormalizedPitch(iSound, soundPoolEntry);
                        ResourceLocation resourceLocation = soundPoolEntry.getSoundPoolEntryLocation();
                        if (f4 == 0.0f) {
                            logger.debug(LOG_MARKER, "Skipped playing sound {}, volume was zero.", new Object[]{resourceLocation});
                        } else {
                            boolean bl3 = iSound.canRepeat() && iSound.getRepeatDelay() == 0;
                            String string = MathHelper.getRandomUuid((Random)ThreadLocalRandom.current()).toString();
                            if (soundPoolEntry.isStreamingSound()) {
                                this.sndSystem.newStreamingSource(false, string, SoundManager.getURLForSoundResource(resourceLocation), resourceLocation.toString(), bl3, iSound.getXPosF(), iSound.getYPosF(), iSound.getZPosF(), iSound.getAttenuationType().getTypeInt(), f3);
                            } else {
                                this.sndSystem.newSource(false, string, SoundManager.getURLForSoundResource(resourceLocation), resourceLocation.toString(), bl3, iSound.getXPosF(), iSound.getYPosF(), iSound.getZPosF(), iSound.getAttenuationType().getTypeInt(), f3);
                            }
                            logger.debug(LOG_MARKER, "Playing sound {} for event {} as channel {}", new Object[]{soundPoolEntry.getSoundPoolEntryLocation(), soundEventAccessorComposite.getSoundEventLocation(), string});
                            this.sndSystem.setPitch(string, (float)d2);
                            this.sndSystem.setVolume(string, f4);
                            this.sndSystem.play(string);
                            this.playingSoundsStopTime.put(string, this.playTime + 20);
                            this.playingSounds.put(string, iSound);
                            this.playingSoundPoolEntries.put(iSound, soundPoolEntry);
                            if (soundCategory != SoundCategory.MASTER) {
                                this.categorySounds.put((Object)soundCategory, (Object)string);
                            }
                            if (iSound instanceof ITickableSound) {
                                this.tickableSounds.add((ITickableSound)iSound);
                            }
                        }
                    }
                }
            }
        }
    }

    private float getNormalizedPitch(ISound iSound, SoundPoolEntry soundPoolEntry) {
        return (float)MathHelper.clamp_double((double)iSound.getPitch() * soundPoolEntry.getPitch(), 0.5, 2.0);
    }

    private float getNormalizedVolume(ISound iSound, SoundPoolEntry soundPoolEntry, SoundCategory soundCategory) {
        return (float)MathHelper.clamp_double((double)iSound.getVolume() * soundPoolEntry.getVolume(), 0.0, 1.0) * this.getSoundCategoryVolume(soundCategory);
    }

    public void pauseAllSounds() {
        for (String string : this.playingSounds.keySet()) {
            logger.debug(LOG_MARKER, "Pausing channel {}", new Object[]{string});
            this.sndSystem.pause(string);
        }
    }

    public void resumeAllSounds() {
        for (String string : this.playingSounds.keySet()) {
            logger.debug(LOG_MARKER, "Resuming channel {}", new Object[]{string});
            this.sndSystem.play(string);
        }
    }

    public void playDelayedSound(ISound iSound, int n) {
        this.delayedSounds.put(iSound, this.playTime + n);
    }

    private static URL getURLForSoundResource(final ResourceLocation resourceLocation) {
        String string = String.format("%s:%s:%s", "mcsounddomain", resourceLocation.getResourceDomain(), resourceLocation.getResourcePath());
        URLStreamHandler uRLStreamHandler = new URLStreamHandler(){

            @Override
            protected URLConnection openConnection(URL uRL) {
                return new URLConnection(uRL){

                    @Override
                    public void connect() {
                    }

                    @Override
                    public InputStream getInputStream() {
                        return Minecraft.getMinecraft().getResourceManager().getResource(resourceLocation).getInputStream();
                    }
                };
            }
        };
        try {
            return new URL((URL)null, string, uRLStreamHandler);
        }
        catch (MalformedURLException malformedURLException) {
            throw new Error("TODO: Sanely handle url exception! :D");
        }
    }

    public void setListener(EntityPlayer entityPlayer, float f2) {
        if (this.loaded && entityPlayer != null) {
            float f3 = entityPlayer.prevRotationPitch + (entityPlayer.rotationPitch - entityPlayer.prevRotationPitch) * f2;
            float f4 = entityPlayer.prevRotationYaw + (entityPlayer.rotationYaw - entityPlayer.prevRotationYaw) * f2;
            double d2 = entityPlayer.prevPosX + (entityPlayer.posX - entityPlayer.prevPosX) * (double)f2;
            double d3 = entityPlayer.prevPosY + (entityPlayer.posY - entityPlayer.prevPosY) * (double)f2 + (double)entityPlayer.getEyeHeight();
            double d4 = entityPlayer.prevPosZ + (entityPlayer.posZ - entityPlayer.prevPosZ) * (double)f2;
            float f5 = MathHelper.cos((f4 + 90.0f) * ((float)Math.PI / 180));
            float f6 = MathHelper.sin((f4 + 90.0f) * ((float)Math.PI / 180));
            float f7 = MathHelper.cos(-f3 * ((float)Math.PI / 180));
            float f8 = MathHelper.sin(-f3 * ((float)Math.PI / 180));
            float f9 = MathHelper.cos((-f3 + 90.0f) * ((float)Math.PI / 180));
            float f10 = MathHelper.sin((-f3 + 90.0f) * ((float)Math.PI / 180));
            float f11 = f5 * f7;
            float f12 = f6 * f7;
            float f13 = f5 * f9;
            float f14 = f6 * f9;
            this.sndSystem.setListenerPosition((float)d2, (float)d3, (float)d4);
            this.sndSystem.setListenerOrientation(f11, f8, f12, f13, f10, f14);
        }
    }

    class SoundSystemStarterThread
    extends SoundSystem {
        private SoundSystemStarterThread() {
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public boolean playing(String string) {
            Object object = SoundSystemConfig.THREAD_SYNC;
            synchronized (object) {
                if (this.soundLibrary == null) {
                    return false;
                }
                Source source = (Source)this.soundLibrary.getSources().get(string);
                boolean bl = source == null ? false : source.playing() || source.paused() || source.preLoad;
                return bl;
            }
        }
    }
}

