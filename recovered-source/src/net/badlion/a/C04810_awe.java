/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Cache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.EnumMap;
import java.util.Optional;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import net.badlion.a.C02484_WU;
import net.badlion.a.C02537_XU;
import net.badlion.a.C02777_aBv;
import net.badlion.a.C04809_awd;
import net.badlion.a.C04812_awg;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class C04810_awe {
    private static final Logger LOGGER = LogManager.getLogger((String)"MapManager");
    public static final int cjA = 48;
    private final ExecutorService cjB = C02777_aBv.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("Map Manager Save Thread").build());
    private final EnumMap<C02537_XU, Cache<C02484_WU, C04809_awd>> cjC = new EnumMap(C02537_XU.class);
    private final ThreadLocal<ByteBuffer> cjD = ThreadLocal.withInitial(() -> ByteBuffer.allocate(9216));
    private final ThreadLocal<ByteBuffer> cjE = ThreadLocal.withInitial(() -> ByteBuffer.allocate(9216));
    private final C04812_awg cjF;

    public C04810_awe(C04812_awg c04812_awg) {
        this.cjF = c04812_awg;
    }

    public void a(C02537_XU c02537_XU, int n, int n2, int[] nArray) {
        Cache<C02484_WU, C04809_awd> cache = this.c(c02537_XU);
        cache.put((Object)new C02484_WU(n, n2), (Object)new C04809_awd(nArray));
        if (this.cjF.bjU()) {
            this.cjB.execute(() -> {
                ByteBuffer byteBuffer = this.cjD.get();
                byteBuffer.rewind();
                byteBuffer.asIntBuffer().put(nArray);
                Path path = this.cjF.d(c02537_XU, n, n2);
                try (GZIPOutputStream gZIPOutputStream = new GZIPOutputStream((OutputStream)new BufferedOutputStream(Files.newOutputStream(path, new OpenOption[0])), byteBuffer.capacity());){
                    ((OutputStream)gZIPOutputStream).write(byteBuffer.array(), 0, byteBuffer.capacity());
                }
                catch (IOException iOException) {
                    LOGGER.warn("Failed to save map image ", (Throwable)iOException);
                }
            });
        }
    }

    public Optional<C04809_awd> a(C02537_XU c02537_XU, int n, int n2) {
        Cache<C02484_WU, C04809_awd> cache = this.c(c02537_XU);
        C02484_WU c02484_WU = new C02484_WU(n, n2);
        return Optional.ofNullable(cache.getIfPresent((Object)c02484_WU));
    }

    public Optional<C04809_awd> b(C02537_XU c02537_XU, int n, int n2) {
        Optional<C04809_awd> optional = this.a(c02537_XU, n, n2);
        if (optional.isPresent()) {
            return optional;
        }
        if (!this.cjF.bjU()) {
            return Optional.empty();
        }
        Optional<C04809_awd> optional2 = this.c(c02537_XU, n, n2);
        Cache<C02484_WU, C04809_awd> cache = this.c(c02537_XU);
        if (optional2.isPresent()) {
            C02484_WU c02484_WU = new C02484_WU(n, n2);
            cache.put((Object)c02484_WU, (Object)optional2.get());
        }
        return optional2;
    }

    public void bjP() {
        this.cjC.clear();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @NotNull
    private Optional<C04809_awd> c(C02537_XU c02537_XU, int n, int n2) {
        Path path = this.cjF.d(c02537_XU, n, n2);
        if (!Files.exists(path, new LinkOption[0])) {
            return Optional.empty();
        }
        int[] nArray = new int[2304];
        ByteBuffer byteBuffer = this.cjE.get();
        byteBuffer.rewind();
        try (GZIPInputStream gZIPInputStream = new GZIPInputStream((InputStream)new BufferedInputStream(Files.newInputStream(path, new OpenOption[0])), byteBuffer.capacity());){
            int n3 = gZIPInputStream.read(byteBuffer.array(), 0, byteBuffer.capacity());
            if (n3 == -1) return Optional.empty();
            byteBuffer.asIntBuffer().get(nArray);
            Optional<C04809_awd> optional = Optional.of(new C04809_awd(nArray));
            return optional;
        }
        catch (IOException iOException) {
            LOGGER.warn("Invalid cached map image {}, deleting it...", (Object)path, (Object)iOException);
            try {
                Files.delete(path);
                return Optional.empty();
            }
            catch (IOException iOException2) {
                LOGGER.warn("Failed to delete invalid cached map image {}", (Object)path);
            }
        }
        return Optional.empty();
    }

    @NotNull
    private Cache<C02484_WU, C04809_awd> c(C02537_XU c02537_XU) {
        Cache cache;
        if (this.cjC.containsKey((Object)c02537_XU)) {
            cache = this.cjC.get((Object)c02537_XU);
        } else {
            cache = Caffeine.newBuilder().maximumSize(8192L).expireAfterAccess(5L, TimeUnit.MINUTES).build();
            this.cjC.put(c02537_XU, (Cache<C02484_WU, C04809_awd>)cache);
        }
        return cache;
    }
}

