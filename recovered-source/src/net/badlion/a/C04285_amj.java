/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.compress.utils.IOUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.Reader;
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
import net.badlion.a.C04157_akN;
import net.badlion.a.C04278_amc;
import net.badlion.a.C04280_ame;
import net.badlion.a.C04286_amk;
import net.badlion.a.C04287_aml;
import net.badlion.a.C04290_amo;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.commons.compress.utils.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C04285_amj {
    private static final Logger LOGGER = LogManager.getLogger(C04280_ame.class);
    private static final String bxo = "blc/skyblock/dungeon-routes/";
    private final File bxp = new File(C05125_db.minecraft.UF(), "BLClient-Skyblock" + File.separator + "Dungeon-Routes" + File.separator);

    public Map<String, List<C04278_amc>> aMZ() {
        HashMap<String, List<C04278_amc>> hashMap = new HashMap<String, List<C04278_amc>>();
        try {
            List<Path> list = this.aNa();
            for (Path path : list) {
                List list2 = hashMap.computeIfAbsent(path.getParent().getFileName().toString(), string -> new ArrayList());
                String string2 = path.getFileName().toString().replaceFirst("\\.blcroute$", "");
                InputStream inputStream = C07072_x.getResourceAsStream(bxo + path.getParent().getFileName() + "/" + path.getFileName());
                Throwable throwable = null;
                try {
                    C04278_amc c04278_amc = this.a(inputStream, string2);
                    if (c04278_amc == null) continue;
                    list2.add(c04278_amc);
                }
                catch (Throwable throwable2) {
                    throwable = throwable2;
                    throw throwable2;
                }
                finally {
                    if (inputStream == null) continue;
                    if (throwable != null) {
                        try {
                            inputStream.close();
                        }
                        catch (Throwable throwable3) {
                            throwable.addSuppressed(throwable3);
                        }
                        continue;
                    }
                    inputStream.close();
                }
            }
        }
        catch (Exception exception) {
            LOGGER.throwing((Throwable)exception);
        }
        return hashMap;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private List<Path> aNa() {
        ArrayList<Path> arrayList = new ArrayList<Path>();
        C04157_akN.btA.lock();
        try {
            Enumeration<URL> enumeration = this.getClass().getClassLoader().getResources(bxo);
            while (enumeration.hasMoreElements()) {
                URL uRL = enumeration.nextElement();
                FileSystem fileSystem = null;
                try {
                    Path path;
                    URI uRI = uRL.toURI();
                    if (uRI.getScheme().equals("jar")) {
                        fileSystem = FileSystems.newFileSystem(uRI, Collections.emptyMap());
                        path = fileSystem.getPath(bxo, new String[0]);
                    } else {
                        path = Paths.get(uRI);
                    }
                    Files.walkFileTree(path, new C04286_amk(this, arrayList));
                    IOUtils.closeQuietly((Closeable)fileSystem);
                }
                catch (Exception exception) {
                    LOGGER.throwing((Throwable)exception);
                }
                finally {
                    IOUtils.closeQuietly(fileSystem);
                }
            }
        }
        catch (Exception exception) {
            LOGGER.throwing((Throwable)exception);
        }
        finally {
            C04157_akN.btA.unlock();
        }
        return arrayList;
    }

    public Map<String, List<C04278_amc>> aNb() {
        HashMap<String, List<C04278_amc>> hashMap = new HashMap<String, List<C04278_amc>>();
        String[] stringArray = this.bxp.list();
        if (stringArray == null) {
            return hashMap;
        }
        for (String string : stringArray) {
            File file = new File(C05125_db.minecraft.UF(), "BLClient-Skyblock" + File.separator + "Dungeon-Routes" + File.separator + string + File.separator);
            String[] stringArray2 = file.list();
            if (stringArray2 == null) continue;
            ArrayList<C04278_amc> arrayList = new ArrayList<C04278_amc>();
            for (String string2 : stringArray2) {
                File file2 = new File(C05125_db.minecraft.UF(), "BLClient-Skyblock" + File.separator + "Dungeon-Routes" + File.separator + string + File.separator + string2);
                String string3 = string2.replaceFirst("\\.blcroute$", "");
                try (FileInputStream fileInputStream = new FileInputStream(file2);){
                    C04278_amc c04278_amc = this.a(fileInputStream, string3);
                    if (c04278_amc == null) continue;
                    arrayList.add(c04278_amc);
                }
                catch (Exception exception) {
                    LOGGER.error("An error occurred while trying to load the route file: " + string3, (Throwable)exception);
                }
            }
            hashMap.put(string, arrayList);
        }
        return hashMap;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private C04278_amc a(InputStream inputStream, String string) {
        try (BufferedReader bufferedReader = C07072_x.j(inputStream);){
            C04290_amo c04290_amo = (C04290_amo)C05125_db.iQ.fromJson((Reader)bufferedReader, new C04287_aml(this).getType());
            C04278_amc c04278_amc = c04290_amo.hM(string);
            return c04278_amc;
        }
        catch (Exception exception) {
            LOGGER.error("An error occurred while trying to load the route file: " + string, (Throwable)exception);
            return null;
        }
    }
}

