/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.http.HttpEntity
 *  org.apache.http.client.methods.HttpGet
 *  org.apache.http.client.methods.HttpUriRequest
 *  org.apache.http.util.EntityUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.clientcommon.mods.importer;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C02573_YD;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.importer.C06425_c;
import net.badlion.clientcommon.mods.importer.MappingFile;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.util.EntityUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;

public abstract class C06424_b {
    private static final Logger LOGGER = LogManager.getLogger(C06424_b.class);
    private final Path aSL;
    private final String aSM;
    private final String aSN;
    protected final C02573_YD aSO;

    protected C06424_b(C02573_YD c02573_YD, Path path, String string, String string2) {
        this.aSO = c02573_YD;
        this.aSL = path;
        this.aSM = string;
        this.aSN = string2;
    }

    public abstract void aoZ();

    protected List<Path> apa() {
        ArrayList<Path> arrayList = new ArrayList<Path>();
        if (!Files.exists(this.aSL, new LinkOption[0])) {
            LOGGER.debug("Failed to find profile directory {}", (Object)this.aSL);
            return arrayList;
        }
        try {
            Files.walkFileTree(this.aSL, new C06425_c(this, arrayList));
        }
        catch (IOException iOException) {
            LOGGER.error("Failed to walk profile directory {}", (Object)this.aSL);
        }
        arrayList.sort((path, path2) -> {
            try {
                return Files.getLastModifiedTime(path, new LinkOption[0]).compareTo(Files.getLastModifiedTime(path2, new LinkOption[0]));
            }
            catch (IOException iOException) {
                return -1;
            }
        });
        return arrayList;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Nullable
    protected MappingFile apb() {
        Object object;
        Object object2;
        LOGGER.info("Loading mapping files from asset {}", (Object)this.aSN);
        try {
            object2 = C07072_x.bAt().execute((HttpUriRequest)new HttpGet("https://assets.badlion.net/mappings/" + this.aSN));
            object = null;
            try {
                int n = object2.getStatusLine().getStatusCode();
                if (n == 200 && object2.getEntity().getContentType() != null) {
                    MappingFile mappingFile2 = (MappingFile)C05125_db.iR.fromJson(EntityUtils.toString((HttpEntity)object2.getEntity()), MappingFile.class);
                    return mappingFile2;
                }
            }
            catch (Throwable throwable4) {
                object = throwable4;
                throw throwable4;
            }
            finally {
                if (object2 != null) {
                    if (object != null) {
                        try {
                            object2.close();
                        }
                        catch (Throwable throwable2) {
                            ((Throwable)object).addSuppressed(throwable2);
                        }
                    } else {
                        object2.close();
                    }
                }
            }
        }
        catch (IOException iOException) {
            LOGGER.info("Failed to download mapping for {}", (Object)this.aSN, (Object)iOException);
        }
        LOGGER.info("Falling back to local mapping file");
        object2 = C07072_x.getResourceAsStream("blc/mapping/" + this.aSN);
        if (object2 == null) return null;
        try {
            object = C07072_x.j((InputStream)object2);
            Throwable throwable = null;
            try {
                MappingFile mappingFile = (MappingFile)C05125_db.iR.fromJson((Reader)object, MappingFile.class);
                return mappingFile;
            }
            catch (Throwable throwable8) {
                throwable = throwable8;
                throw throwable8;
            }
            finally {
                if (object != null) {
                    if (throwable != null) {
                        try {
                            ((BufferedReader)object).close();
                        }
                        catch (Throwable throwable7) {
                            throwable.addSuppressed(throwable7);
                        }
                    } else {
                        ((BufferedReader)object).close();
                    }
                }
            }
        }
        catch (IOException iOException) {
            LOGGER.info("Failed to load local mappings", (Throwable)iOException);
        }
        return null;
    }

    static /* synthetic */ Logger access$000() {
        return LOGGER;
    }

    static /* synthetic */ String a(C06424_b c06424_b) {
        return c06424_b.aSM;
    }
}

