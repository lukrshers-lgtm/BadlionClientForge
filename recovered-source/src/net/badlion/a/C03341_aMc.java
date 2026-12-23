/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import com.google.common.base.Predicate;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import net.badlion.a.C02473_WJ;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02475_WL;
import net.badlion.a.C03210_aKD;
import net.badlion.a.C03230_aKX;
import net.badlion.a.C03342_aMd;
import net.badlion.a.C03343_aMe;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;

public class C03341_aMc {
    private static final Logger LOGGER = LogManager.getLogger(C03341_aMc.class);
    private static final Map<String, N04384_a> cQc = new ConcurrentHashMap<String, N04384_a>();
    private static final Map<String, C03343_aMe> cQd = new ConcurrentHashMap<String, C03343_aMe>();

    public static <W extends C03343_aMe> W b(String string, Class<W> clazz) {
        N04384_a n04384_a = cQc.get(string);
        if (n04384_a == null) {
            return null;
        }
        C03343_aMe c03343_aMe = cQd.get(string);
        if (c03343_aMe == null) {
            try {
                c03343_aMe = (C03343_aMe)clazz.getConstructor(new Class[0]).newInstance(new Object[0]);
                c03343_aMe.c(n04384_a);
                c03343_aMe.bED();
                c03343_aMe.bGn();
                cQd.put(string, c03343_aMe);
            }
            catch (Exception exception) {
                LOGGER.throwing((Throwable)exception);
                return null;
            }
        }
        return (W)c03343_aMe;
    }

    public static <W extends C03343_aMe> W a(N04384_a n04384_a, Class<W> clazz) {
        return C03341_aMc.b(n04384_a.bGq() + n04384_a.getFileName() + ".properties", clazz);
    }

    public static N04384_a mV(String string) {
        return cQc.get(string);
    }

    public static List<N04384_a> a(String string, boolean bl, @Nullable Predicate<String> predicate) {
        ArrayList<N04384_a> arrayList = new ArrayList<N04384_a>();
        for (Map.Entry<String, N04384_a> entry : cQc.entrySet()) {
            String string2 = entry.getKey();
            if (!string2.startsWith(string)) continue;
            if (!bl) {
                String string3 = string2.replace(string, "").trim();
                while (string3.startsWith("/")) {
                    string3 = string3.substring(1);
                }
                while (string3.endsWith("/")) {
                    string3 = string3.substring(0, string3.length() - 1);
                }
                String[] stringArray = string3.split("/");
                if (!stringArray[0].endsWith(".properties")) continue;
            }
            if (predicate != null && !predicate.apply((Object)string2)) continue;
            arrayList.add(entry.getValue());
        }
        return arrayList;
    }

    public static List<Pair<Path, Path>> mW(String string) {
        ArrayList<Pair<Path, Path>> arrayList = new ArrayList<Pair<Path, Path>>();
        for (C02475_WL c02475_WL : C05125_db.minecraft.Va().acD()) {
            Object object;
            File file = c02475_WL.getResourcePackFile();
            if (file == null) continue;
            if (file.isDirectory()) {
                object = new File(file, "assets" + File.separator + "minecraft" + File.separator + "optifine" + File.separator + string);
                if (!((File)object).exists() || !((File)object).isDirectory()) continue;
                C03341_aMc.a((File)object, (File)object, arrayList);
                continue;
            }
            if (!file.getName().toLowerCase(Locale.ROOT).endsWith(".zip")) continue;
            try {
                object = new ZipFile(file);
                Throwable throwable = null;
                try {
                    Enumeration<? extends ZipEntry> enumeration = ((ZipFile)object).entries();
                    while (enumeration.hasMoreElements()) {
                        ZipEntry zipEntry = enumeration.nextElement();
                        String string2 = zipEntry.getName();
                        if (!(string2 = string2.replace(File.separator, "/")).startsWith("assets/minecraft/optifine/" + string)) continue;
                        Path path = Paths.get("assets/minecraft/optifine/" + string, new String[0]);
                        Path path2 = Paths.get(string2, new String[0]);
                        arrayList.add(Pair.of(path, path2));
                    }
                }
                catch (Throwable throwable2) {
                    throwable = throwable2;
                    throw throwable2;
                }
                finally {
                    if (object == null) continue;
                    if (throwable != null) {
                        try {
                            ((ZipFile)object).close();
                        }
                        catch (Throwable throwable3) {
                            throwable.addSuppressed(throwable3);
                        }
                        continue;
                    }
                    ((ZipFile)object).close();
                }
            }
            catch (Exception exception) {
                LOGGER.throwing((Throwable)exception);
            }
        }
        return arrayList;
    }

    private static void a(File file, File file2, List<Pair<Path, Path>> list) {
        if (!file2.isDirectory()) {
            Path path = file.toPath();
            Path path2 = file2.toPath();
            list.add(Pair.of(path, path2));
            return;
        }
        File[] fileArray = file2.listFiles();
        if (fileArray != null) {
            for (File file3 : fileArray) {
                C03341_aMc.a(file, file3, list);
            }
        }
    }

    public static void reload() {
        if (!C03210_aKD.bEz()) {
            return;
        }
        HashMap<String, N04384_a> hashMap = new HashMap<String, N04384_a>();
        List<C02475_WL> list = C05125_db.minecraft.Va().acD();
        for (N04384_a object : C03341_aMc.hH(!list.isEmpty())) {
            hashMap.put(C03341_aMc.mX(object.bGq() + object.getFileName()) + ".properties", object);
        }
        for (C02475_WL c02475_WL : list) {
            File file = c02475_WL.getResourcePackFile();
            if (file.isDirectory()) {
                File file2 = new File(file, "assets" + File.separator + "minecraft" + File.separator + "optifine");
                if (!file2.exists() || !file2.isDirectory()) continue;
                for (N04384_a n04384_a : C03341_aMc.b(file2, file2)) {
                    hashMap.put(C03341_aMc.mX(n04384_a.bGq() + n04384_a.getFileName()) + ".properties", n04384_a);
                }
                continue;
            }
            if (!file.getName().toLowerCase(Locale.ROOT).endsWith(".zip")) continue;
            for (N04384_a n04384_a : C03341_aMc.D(file)) {
                hashMap.put(C03341_aMc.mX(n04384_a.bGq() + n04384_a.getFileName()) + ".properties", n04384_a);
            }
        }
        cQc.clear();
        cQd.clear();
        cQc.putAll(hashMap);
    }

    private static List<N04384_a> hH(boolean bl) {
        ArrayList<String> arrayList = new ArrayList<String>();
        arrayList.add("bettergrass.properties");
        arrayList.add("natural.properties");
        if (!bl) {
            for (int i = 0; i < C03230_aKX.cMC.size(); ++i) {
                String string = C03230_aKX.cMC.get(i);
                String string2 = "ctm/default/";
                if (i != 17 && C05125_db.minecraft.Va().acK()) {
                    string2 = string2 + "programmer_art/";
                }
                arrayList.add(string2 + (String)string + "/" + string.substring(3) + ".properties");
                if (i > 16) continue;
                arrayList.add(string2 + (String)string + "/" + string.substring(3).replace("glass_", "glass_pane_") + ".properties");
            }
        }
        ArrayList<N04384_a> arrayList2 = new ArrayList<N04384_a>();
        for (String string2 : arrayList) {
            C02474_WK c02474_WK = C05125_db.jd.n("minecraft", "optifine/" + string2);
            C02473_WJ c02473_WJ = C05125_db.minecraft.UO().o(c02474_WK);
            if (c02473_WJ == null) continue;
            try {
                InputStreamReader inputStreamReader = new InputStreamReader(c02473_WJ.getInputStream(), StandardCharsets.UTF_8);
                Throwable throwable = null;
                try {
                    N04384_a n04384_a = C03341_aMc.a(string2.toLowerCase(Locale.ROOT), inputStreamReader);
                    arrayList2.add(n04384_a);
                }
                catch (Throwable throwable2) {
                    throwable = throwable2;
                    throw throwable2;
                }
                finally {
                    if (inputStreamReader == null) continue;
                    if (throwable != null) {
                        try {
                            inputStreamReader.close();
                        }
                        catch (Throwable throwable3) {
                            throwable.addSuppressed(throwable3);
                        }
                        continue;
                    }
                    inputStreamReader.close();
                }
            }
            catch (IOException iOException) {
                LOGGER.catching((Throwable)iOException);
            }
        }
        return arrayList2;
    }

    private static List<N04384_a> b(File file, File file2) {
        ArrayList<N04384_a> arrayList = new ArrayList<N04384_a>();
        if (!file2.isDirectory()) {
            String string = file2.getName();
            if ((string = string.replace(File.separator, "/")).endsWith(".properties")) {
                try (InputStreamReader inputStreamReader = new InputStreamReader(Files.newInputStream(file2.toPath(), new OpenOption[0]), StandardCharsets.UTF_8);){
                    Path path = file2.toPath();
                    Path path2 = file.toPath();
                    arrayList.add(C03341_aMc.a(path2.relativize(path).toString().toLowerCase(Locale.ROOT).replace(File.separator, "/"), inputStreamReader));
                }
                catch (Exception exception) {
                    LOGGER.throwing((Throwable)exception);
                }
            }
            return arrayList;
        }
        File[] fileArray = file2.listFiles();
        if (fileArray != null) {
            for (File file3 : fileArray) {
                arrayList.addAll(C03341_aMc.b(file, file3));
            }
        }
        return arrayList;
    }

    private static List<N04384_a> D(File file) {
        ArrayList<N04384_a> arrayList = new ArrayList<N04384_a>();
        try (ZipFile zipFile = new ZipFile(file);){
            Enumeration<? extends ZipEntry> enumeration = zipFile.entries();
            while (enumeration.hasMoreElements()) {
                ZipEntry zipEntry = enumeration.nextElement();
                String string = zipEntry.getName();
                if (!(string = string.replace(File.separator, "/")).startsWith("assets/minecraft/optifine/") || !string.endsWith(".properties")) continue;
                try {
                    InputStreamReader inputStreamReader = new InputStreamReader(zipFile.getInputStream(zipEntry), StandardCharsets.UTF_8);
                    Throwable throwable = null;
                    try {
                        Path path = Paths.get(string, new String[0]);
                        Path path2 = Paths.get("assets/minecraft/optifine/", new String[0]);
                        arrayList.add(C03341_aMc.a(path2.relativize(path).toString().replace(File.separator, "/").toLowerCase(Locale.ROOT), inputStreamReader));
                    }
                    catch (Throwable throwable2) {
                        throwable = throwable2;
                        throw throwable2;
                    }
                    finally {
                        if (inputStreamReader == null) continue;
                        if (throwable != null) {
                            try {
                                inputStreamReader.close();
                            }
                            catch (Throwable throwable3) {
                                throwable.addSuppressed(throwable3);
                            }
                            continue;
                        }
                        inputStreamReader.close();
                    }
                }
                catch (Exception exception) {
                    LOGGER.throwing((Throwable)exception);
                }
            }
        }
        catch (Exception exception) {
            LOGGER.throwing((Throwable)exception);
        }
        return arrayList;
    }

    private static N04384_a a(String string, Reader reader) {
        string = string.replace(File.separator, "/");
        Properties properties = new Properties();
        properties.load(reader);
        HashMap<String, String> hashMap = new HashMap<String, String>();
        for (Map.Entry entry : properties.entrySet()) {
            hashMap.put(String.valueOf(entry.getKey()).trim(), String.valueOf(entry.getValue()).trim());
        }
        return new N04384_a(string, hashMap, null);
    }

    public static String mX(String string) {
        if (string == null) {
            return null;
        }
        if ((string = string.toLowerCase(Locale.ROOT).trim()).startsWith("~")) {
            string = string.substring(1);
        }
        if (string.startsWith(".")) {
            string = string.substring(1);
        }
        if (string.startsWith("/")) {
            string = string.substring(1);
        }
        if (string.startsWith("assets/")) {
            string = string.substring("assets/".length());
        }
        if (string.startsWith("minecraft/")) {
            string = string.substring("minecraft/".length());
        }
        if (string.startsWith("optifine/")) {
            string = string.substring("optifine/".length());
        }
        while (string.endsWith("/")) {
            string = string.substring(0, string.length() - 1);
        }
        return string.trim();
    }

    public static String aj(String string, String string2) {
        while (string.endsWith("/")) {
            string = string.substring(0, string.length() - 1);
        }
        string = string + "/";
        if (string2.startsWith("~/")) {
            string2 = string2.substring(2);
            string = "minecraft/optifine/";
        } else if (string2.contains(":")) {
            String[] stringArray = string2.split(":");
            if (stringArray.length == 2) {
                string = stringArray[0] + "/";
                string2 = stringArray[1];
            }
        } else if (string2.startsWith("./")) {
            string2 = string2.substring(2);
        } else if (string2.startsWith("../")) {
            while (string2.startsWith("../")) {
                string = C03341_aMc.mY(string);
                string2 = string2.substring(3);
            }
        }
        return string + string2;
    }

    public static C02474_WK ak(String string, String string2) {
        String string3 = C03341_aMc.aj(string, string2);
        String string4 = string3.substring(0, string3.indexOf("/"));
        if ((string3 = string3.substring(string4.length())).startsWith("/")) {
            string3 = string3.substring(1);
        }
        return C05125_db.jd.n(string4, string3);
    }

    public static String mY(String string) {
        if (string.contains(".")) {
            string = string.substring(0, string.lastIndexOf(47) + 1);
        }
        while (string.endsWith("/")) {
            string = string.substring(0, string.length() - 1);
        }
        return string.substring(0, string.lastIndexOf(47) + 1);
    }

    public static class N04384_a {
        private final String fileName;
        private final String cQe;
        private final Map<String, String> properties;

        private N04384_a(String string, Map<String, String> map) {
            this.fileName = string.substring(string.lastIndexOf("/") + 1, string.length() - ".properties".length()).trim();
            this.cQe = string.substring(0, string.length() - this.fileName.length() - ".properties".length()).trim();
            this.properties = Collections.unmodifiableMap(map);
        }

        public static N04384_a mZ(String string) {
            return new N04384_a(string, new HashMap<String, String>());
        }

        public static N04384_a b(String string, Map<String, String> map) {
            return new N04384_a(string, map);
        }

        public static N04384_a d(String string, List<String> list) {
            StringBuilder stringBuilder = new StringBuilder();
            for (String object2 : list) {
                stringBuilder.append(object2).append("\n");
            }
            Throwable throwable = null;
            try (InputStreamReader inputStreamReader = new InputStreamReader((InputStream)new ByteArrayInputStream(stringBuilder.toString().getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);){
                N04384_a n04384_a = C03341_aMc.a(string, inputStreamReader);
                return n04384_a;
            }
            catch (Throwable throwable2) {
                Throwable throwable3 = throwable2;
                throw throwable2;
            }
        }

        public String getFileName() {
            return this.fileName;
        }

        public String bGq() {
            return this.cQe;
        }

        public Map<String, String> getProperties() {
            return this.properties;
        }

        public String toString() {
            return this.cQe + this.fileName;
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (object == null || this.getClass() != object.getClass()) {
                return false;
            }
            N04384_a n04384_a = (N04384_a)object;
            return this.toString().equals(n04384_a.toString());
        }

        public int hashCode() {
            return Objects.hash(this.fileName, this.cQe);
        }

        /* synthetic */ N04384_a(String string, Map map, C03342_aMd c03342_aMd) {
            this(string, map);
        }
    }
}

