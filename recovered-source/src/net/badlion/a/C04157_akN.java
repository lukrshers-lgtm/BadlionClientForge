/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Cache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  org.apache.commons.io.IOUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.net.URI;
import java.net.URL;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.zip.InflaterInputStream;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04158_akO;
import net.badlion.a.C04159_akP;
import net.badlion.a.C04161_akR;
import net.badlion.a.C04199_alC;
import net.badlion.a.C04205_alI;
import net.badlion.a.C04208_alL;
import net.badlion.a.C04209_alM;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C04157_akN {
    public static boolean btz = false;
    public static Lock btA = new ReentrantLock();
    private static final Logger LOGGER = LogManager.getLogger(C04157_akN.class);
    private static final Cache<C04208_alL, Map<String, long[]>> btB = Caffeine.newBuilder().expireAfterWrite(12L, TimeUnit.MINUTES).build();
    private static final String btC = "blc/skyblock/catacombs/";
    private final C04161_akR btD = new C04161_akR();
    private final C04159_akP btE = new C04159_akP();

    public static Map<C04208_alL, Map<String, long[]>> aKf() {
        return btB.asMap();
    }

    public void a(boolean bl, C04205_alI c04205_alI, C04199_alC c04199_alC) {
        if (btz || this.b(c04205_alI)) {
            if (bl) {
                btz = false;
                this.btD.a(c04199_alC, c04205_alI, bl);
            } else if (C04083_ait.bhE.aJB().isPresent()) {
                this.btE.a(C04083_ait.bhE.aJB().get(), C04209_alM.NORMAL);
            }
        }
    }

    public void a(C04205_alI c04205_alI) {
        if (c04205_alI.aLB() == C04209_alM.PUZZLE) {
            this.btD.a(c04205_alI);
        }
    }

    private boolean b(C04205_alI c04205_alI) {
        return c04205_alI != null && !c04205_alI.aLT() && this.btD.btK < System.currentTimeMillis();
    }

    public Map<C04208_alL, Map<String, long[]>> aKg() {
        long l = System.currentTimeMillis();
        List<Path> list = this.aKh();
        for (C04208_alL c04208_alL : C04208_alL.values()) {
            btB.put((Object)c04208_alL, this.c(c04208_alL.name, list));
        }
        LOGGER.info("Loading dungeon room detection data took " + (System.currentTimeMillis() - l) + " ms");
        return btB.asMap();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private List<Path> aKh() {
        ArrayList<Path> arrayList = new ArrayList<Path>();
        btA.lock();
        try {
            Enumeration<URL> enumeration = this.getClass().getClassLoader().getResources(btC);
            while (enumeration.hasMoreElements()) {
                Object object;
                URL uRL = enumeration.nextElement();
                if (uRL == null) {
                    object = arrayList;
                    return object;
                }
                object = null;
                try {
                    Path path;
                    URI uRI = uRL.toURI();
                    if (uRI.getScheme().equals("jar")) {
                        object = FileSystems.newFileSystem(uRI, Collections.emptyMap());
                        path = ((FileSystem)object).getPath(btC, new String[0]);
                    } else {
                        path = Paths.get(uRI);
                    }
                    Files.walkFileTree(path, new C04158_akO(this, arrayList));
                }
                catch (Throwable throwable) {
                    try {
                        LOGGER.throwing(throwable);
                        continue;
                    }
                    catch (Throwable throwable2) {
                        throw throwable2;
                    }
                    finally {
                        IOUtils.closeQuietly(object);
                        continue;
                    }
                }
                IOUtils.closeQuietly((Closeable)object);
            }
        }
        catch (IOException iOException) {
            LOGGER.throwing((Throwable)iOException);
        }
        finally {
            btA.unlock();
        }
        return arrayList;
    }

    private HashMap<String, long[]> c(String string, List<Path> list) {
        HashMap<String, long[]> hashMap = new HashMap<String, long[]>();
        try {
            for (Path path : list) {
                long[] lArray;
                if (!path.getParent().getFileName().toString().equals(string)) continue;
                String string2 = path.getFileName().toString();
                try (InputStream inputStream = C07072_x.getResourceAsStream(btC + string + "/" + path.getFileName());){
                    ObjectInputStream objectInputStream = new ObjectInputStream(new InflaterInputStream(inputStream));
                    lArray = (long[])objectInputStream.readObject();
                }
                hashMap.put(string2.substring(0, string2.length() - 5), lArray);
            }
        }
        catch (Exception exception) {
            LOGGER.error("Failed to load dungeon rooms data: " + exception.getMessage(), (Throwable)exception);
        }
        return hashMap;
    }

    public C04161_akR aKi() {
        return this.btD;
    }

    public C04159_akP aKj() {
        return this.btE;
    }
}

