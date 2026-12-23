/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Charsets
 *  com.google.common.io.ByteStreams
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonIOException
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonSyntaxException
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import com.google.common.base.Charsets;
import com.google.common.io.ByteStreams;
import com.google.gson.JsonElement;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import java.awt.image.BufferedImage;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import javax.imageio.ImageIO;
import net.badlion.a.C03936_agE;
import net.badlion.a.C03947_agP;
import net.badlion.a.C03948_agQ;
import net.badlion.a.C03993_ahI;
import net.badlion.a.C04014_ahd;
import net.badlion.a.C04070_aig;
import net.badlion.a.C04078_aio;
import net.badlion.a.C04079_aip;
import net.badlion.a.C04080_aiq;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class C04011_aha {
    private static final Logger LOGGER = LogManager.getLogger(C04011_aha.class);
    private final ZipFile beN;
    private BufferedInputStream beO;
    private boolean beP = false;

    public C04011_aha(File file) {
        this.beN = new ZipFile(file, StandardCharsets.UTF_8);
        this.beO = new BufferedInputStream(this.beN.getInputStream(this.gg("recording.tmcpr")));
    }

    public ZipEntry gg(String string) {
        return this.beN.getEntry(string);
    }

    public BufferedInputStream gh(String string) {
        ZipEntry zipEntry = this.gg(string);
        return zipEntry == null ? null : new BufferedInputStream(this.beN.getInputStream(zipEntry));
    }

    public C04078_aio aAJ() {
        if (this.beP) {
            return null;
        }
        C04078_aio c04078_aio = null;
        while (c04078_aio == null) {
            try {
                int n = C04080_aiq.readInt(this.beO);
                int n2 = C04080_aiq.readInt(this.beO);
                if (n == -1 || n2 == -1) {
                    this.beP = true;
                    break;
                }
                byte[] byArray = new byte[n2];
                int n3 = this.beO.read(byArray);
                if (n3 == -1) {
                    this.beP = true;
                    break;
                }
                c04078_aio = new C04078_aio(n, byArray);
            }
            catch (IOException iOException) {
                LOGGER.warn("Failed to read packet data", (Throwable)iOException);
            }
        }
        return c04078_aio;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public C04079_aip aAK() {
        try (BufferedInputStream bufferedInputStream = this.gh("metaData.json");){
            if (bufferedInputStream == null) {
                C04079_aip c04079_aip2 = null;
                return c04079_aip2;
            }
            C04079_aip c04079_aip = (C04079_aip)C05125_db.iR.fromJson((Reader)new InputStreamReader(bufferedInputStream), C04079_aip.class);
            return c04079_aip;
        }
        catch (Exception exception) {
            return null;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public BufferedImage aAL() {
        try (BufferedInputStream bufferedInputStream = this.gh("thumb.jpg");){
            if (bufferedInputStream == null) {
                try (BufferedInputStream bufferedInputStream2 = this.gh("thumb");){
                    if (bufferedInputStream2 == null) {
                        BufferedImage bufferedImage = null;
                        return bufferedImage;
                    }
                    BufferedImage bufferedImage = ImageIO.read(bufferedInputStream2);
                    return bufferedImage;
                }
            }
            BufferedImage bufferedImage = ImageIO.read(bufferedInputStream);
            return bufferedImage;
        }
        catch (Exception exception) {
            LOGGER.error("Error loading Replay thumb");
            LOGGER.catching((Throwable)exception);
            return null;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Map<Integer, String> aAM() {
        try (BufferedInputStream bufferedInputStream = this.gh("resourcepack/index.json");){
            if (bufferedInputStream == null) {
                Map<Integer, String> map = null;
                return map;
            }
            HashMap<Integer, String> hashMap2 = new HashMap<Integer, String>();
            JsonObject jsonObject = (JsonObject)C05125_db.iR.fromJson((Reader)new InputStreamReader(bufferedInputStream), JsonObject.class);
            for (Map.Entry entry : jsonObject.entrySet()) {
                try {
                    hashMap2.put(Integer.parseInt((String)entry.getKey()), ((JsonElement)entry.getValue()).getAsString());
                }
                catch (NumberFormatException numberFormatException) {}
            }
            HashMap<Integer, String> hashMap = hashMap2;
            return hashMap;
        }
        catch (Exception exception) {
            return null;
        }
    }

    public InputStream gi(String string) {
        try {
            return this.gh(String.format(Locale.ROOT, "resourcepack/%s.zip", string));
        }
        catch (Exception exception) {
            return null;
        }
    }

    /*
     * Loose catch block
     */
    public List<C03947_agP> aAN() {
        List<C03947_agP> list;
        Throwable throwable;
        BufferedInputStream bufferedInputStream;
        block27: {
            block28: {
                block24: {
                    List<C03947_agP> list2;
                    block25: {
                        block26: {
                            bufferedInputStream = this.gh("markers.json");
                            throwable = null;
                            if (bufferedInputStream != null) break block24;
                            list2 = null;
                            if (bufferedInputStream == null) break block25;
                            if (throwable == null) break block26;
                            try {
                                bufferedInputStream.close();
                            }
                            catch (Throwable throwable2) {
                                throwable.addSuppressed(throwable2);
                            }
                            break block25;
                        }
                        bufferedInputStream.close();
                    }
                    return list2;
                }
                String string = new String(ByteStreams.toByteArray((InputStream)bufferedInputStream), Charsets.UTF_8);
                list = C03948_agQ.gf(string);
                if (bufferedInputStream == null) break block27;
                if (throwable == null) break block28;
                try {
                    bufferedInputStream.close();
                }
                catch (Throwable throwable3) {
                    throwable.addSuppressed(throwable3);
                }
                break block27;
            }
            bufferedInputStream.close();
        }
        return list;
        {
            catch (Exception exception) {
                ArrayList<C03947_agP> arrayList;
                block29: {
                    block30: {
                        arrayList = new ArrayList<C03947_agP>();
                        if (bufferedInputStream == null) break block29;
                        if (throwable == null) break block30;
                        try {
                            bufferedInputStream.close();
                        }
                        catch (Throwable throwable4) {
                            throwable.addSuppressed(throwable4);
                        }
                        break block29;
                    }
                    bufferedInputStream.close();
                }
                return arrayList;
                {
                    catch (Throwable throwable5) {
                        try {
                            try {
                                throwable = throwable5;
                                throw throwable5;
                            }
                            catch (Throwable throwable6) {
                                if (bufferedInputStream != null) {
                                    if (throwable != null) {
                                        try {
                                            bufferedInputStream.close();
                                        }
                                        catch (Throwable throwable7) {
                                            throwable.addSuppressed(throwable7);
                                        }
                                    } else {
                                        bufferedInputStream.close();
                                    }
                                }
                                throw throwable6;
                            }
                        }
                        catch (IOException iOException) {
                            return null;
                        }
                    }
                }
            }
        }
    }

    /*
     * Loose catch block
     */
    public Map<String, C03993_ahI> aAO() {
        Map<String, C03993_ahI> map;
        Throwable throwable;
        BufferedInputStream bufferedInputStream;
        block27: {
            block28: {
                block24: {
                    Map<String, C03993_ahI> map2;
                    block25: {
                        block26: {
                            bufferedInputStream = this.gh("timelines.json");
                            throwable = null;
                            if (bufferedInputStream != null) break block24;
                            map2 = null;
                            if (bufferedInputStream == null) break block25;
                            if (throwable == null) break block26;
                            try {
                                bufferedInputStream.close();
                            }
                            catch (Throwable throwable2) {
                                throwable.addSuppressed(throwable2);
                            }
                            break block25;
                        }
                        bufferedInputStream.close();
                    }
                    return map2;
                }
                C03936_agE c03936_agE = new C03936_agE();
                C04014_ahd c04014_ahd = new C04014_ahd(c03936_agE);
                String string = new String(ByteStreams.toByteArray((InputStream)bufferedInputStream), Charsets.UTF_8);
                map = c04014_ahd.gk(string);
                if (bufferedInputStream == null) break block27;
                if (throwable == null) break block28;
                try {
                    bufferedInputStream.close();
                }
                catch (Throwable throwable3) {
                    throwable.addSuppressed(throwable3);
                }
                break block27;
            }
            bufferedInputStream.close();
        }
        return map;
        {
            catch (Exception exception) {
                LinkedHashMap<String, C03993_ahI> linkedHashMap;
                block29: {
                    block30: {
                        LOGGER.error("Failed to parse timeline", (Throwable)exception);
                        linkedHashMap = new LinkedHashMap<String, C03993_ahI>();
                        if (bufferedInputStream == null) break block29;
                        if (throwable == null) break block30;
                        try {
                            bufferedInputStream.close();
                        }
                        catch (Throwable throwable4) {
                            throwable.addSuppressed(throwable4);
                        }
                        break block29;
                    }
                    bufferedInputStream.close();
                }
                return linkedHashMap;
                {
                    catch (Throwable throwable5) {
                        try {
                            try {
                                throwable = throwable5;
                                throw throwable5;
                            }
                            catch (Throwable throwable6) {
                                if (bufferedInputStream != null) {
                                    if (throwable != null) {
                                        try {
                                            bufferedInputStream.close();
                                        }
                                        catch (Throwable throwable7) {
                                            throwable.addSuppressed(throwable7);
                                        }
                                    } else {
                                        bufferedInputStream.close();
                                    }
                                }
                                throw throwable6;
                            }
                        }
                        catch (IOException iOException) {
                            return null;
                        }
                    }
                }
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @NotNull
    public Set<UUID> aAP() {
        try (BufferedInputStream bufferedInputStream = this.gh("visibility.json");){
            JsonObject jsonObject;
            Object object;
            Object object2;
            if (bufferedInputStream == null) {
                object2 = this.gh("visibility");
                object = null;
                try {
                    if (object2 == null) {
                        Set<UUID> set = Collections.emptySet();
                        return set;
                    }
                    jsonObject = (JsonObject)C05125_db.iR.fromJson((Reader)new InputStreamReader((InputStream)object2), JsonObject.class);
                }
                catch (Throwable throwable) {
                    object = throwable;
                    throw throwable;
                }
                finally {
                    if (object2 != null) {
                        if (object != null) {
                            try {
                                ((BufferedInputStream)object2).close();
                            }
                            catch (Throwable throwable) {
                                ((Throwable)object).addSuppressed(throwable);
                            }
                        } else {
                            ((BufferedInputStream)object2).close();
                        }
                    }
                }
            } else {
                jsonObject = (JsonObject)C05125_db.iR.fromJson((Reader)new InputStreamReader(bufferedInputStream), JsonObject.class);
            }
            object2 = new HashSet();
            for (JsonElement jsonElement : jsonObject.getAsJsonArray("hidden")) {
                object2.add(UUID.fromString(jsonElement.getAsString()));
            }
            object = object2;
            return object;
        }
        catch (Exception exception) {
            return Collections.emptySet();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public C04070_aig aAQ() {
        try (BufferedInputStream bufferedInputStream = this.gh("badlion.json");){
            if (bufferedInputStream == null) {
                C04070_aig c04070_aig2 = new C04070_aig();
                return c04070_aig2;
            }
            C04070_aig c04070_aig = (C04070_aig)C05125_db.iR.fromJson((Reader)new InputStreamReader(bufferedInputStream), C04070_aig.class);
            return c04070_aig;
        }
        catch (JsonIOException | JsonSyntaxException | IOException throwable7) {
            LOGGER.error("Something went wrong parsing Replay Badlion Data", throwable7);
            return new C04070_aig();
        }
    }

    public boolean aAR() {
        return this.beP;
    }

    public ZipFile aAS() {
        return this.beN;
    }

    public void ayK() {
        this.beP = false;
        try {
            this.beO.close();
            this.beO = new BufferedInputStream(this.beN.getInputStream(this.gg("recording.tmcpr")));
        }
        catch (IOException iOException) {
            // empty catch block
        }
    }

    public void close() {
        this.beO.close();
        this.beN.close();
    }
}

