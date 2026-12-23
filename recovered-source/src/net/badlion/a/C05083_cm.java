/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Cache
 *  com.github.benmanes.caffeine.cache.Caffeine
 */
package net.badlion.a;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.InputStream;
import java.net.URL;
import java.util.concurrent.TimeUnit;
import net.badlion.a.C05084_cn;
import net.badlion.clientcommon.hooks.C06407_o;
import net.badlion.clientcommon.util.C06934_aT;
import net.badlion.clientcommon.util.C07072_x;

public class C05083_cm {
    private static final Object gZ = new Object();
    private final Cache<Object, Object> ha = C05083_cm.en();
    private final Cache<Object, Object> hc = C05083_cm.en();
    private final Cache<Object, Object> hd = C05083_cm.en();
    private final Cache<String, Object> he = C05083_cm.en();
    private final C05084_cn hf;

    public C05083_cm(C05084_cn c05084_cn) {
        this.hf = c05084_cn;
    }

    public Object b(Object object) {
        Cache<Object, Object> cache = this.ha;
        Object object2 = cache.getIfPresent(object);
        if (object2 == gZ) {
            return null;
        }
        if (object2 == null) {
            InputStream inputStream = this.hf.e(object);
            if (inputStream == null) {
                cache.put(object, gZ);
                return null;
            }
            try (BufferedReader bufferedReader = C05083_cm.b(inputStream);){
                object2 = this.hf.b(bufferedReader);
            }
            cache.put(object, object2);
        }
        return object2;
    }

    public Object c(Object object) {
        Cache<Object, Object> cache = this.hc;
        Object object2 = cache.getIfPresent(object);
        if (object2 == gZ) {
            return null;
        }
        if (object2 == null) {
            InputStream inputStream = this.hf.e(object);
            if (inputStream == null) {
                cache.put(object, gZ);
                return null;
            }
            try (BufferedReader bufferedReader = C05083_cm.b(inputStream);){
                object2 = this.hf.c(bufferedReader);
            }
            cache.put(object, object2);
        }
        return object2;
    }

    public C06934_aT d(Object object) {
        Cache<Object, Object> cache = this.hd;
        Object object2 = cache.getIfPresent(object);
        if (object2 == gZ) {
            return null;
        }
        if (object2 == null) {
            InputStream inputStream = this.hf.e(object);
            if (inputStream == null) {
                cache.put(object, gZ);
                return null;
            }
            BufferedImage bufferedImage = C06407_o.readBufferedImage(inputStream);
            if (bufferedImage == null) {
                cache.put(object, gZ);
                return null;
            }
            object2 = new C06934_aT(bufferedImage);
            cache.put(object, object2);
        }
        return (C06934_aT)object2;
    }

    public InputStream getResourceAsStream(String string) {
        Cache<String, Object> cache = this.he;
        Object object = cache.getIfPresent((Object)string);
        if (object == gZ) {
            return null;
        }
        if (object != null) {
            return C07072_x.a((URL)object);
        }
        URL uRL = C07072_x.getResource(string);
        if (uRL == null) {
            cache.put((Object)string, gZ);
            return null;
        }
        cache.put((Object)string, (Object)uRL);
        return C07072_x.a(uRL);
    }

    private static <K, V> Cache<K, V> en() {
        return Caffeine.newBuilder().expireAfterAccess(10L, TimeUnit.MINUTES).softValues().build();
    }

    private static BufferedReader b(InputStream inputStream) {
        return C07072_x.j(inputStream);
    }
}

