/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import net.badlion.a.C03330_aMR;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;

public class C03326_aMN
implements Closeable,
AutoCloseable {
    private static final Logger LOGGER = LogManager.getLogger(C03326_aMN.class);
    private final C03330_aMR cRu;
    private ZipFile beN;
    private boolean closed = false;

    public C03326_aMN(C03330_aMR c03330_aMR) {
        this.cRu = c03330_aMR;
        if (c03330_aMR.file == null || !c03330_aMR.file.exists()) {
            throw new IOException("Shaderpack file doesn't exist '" + c03330_aMR.cRx + "'");
        }
        if (c03330_aMR.cRy) {
            this.beN = new ZipFile(c03330_aMR.file);
        }
    }

    @Nullable
    public InputStream nd(String string) {
        this.ensureOpen();
        if (this.cRu.cRy) {
            try {
                return this.beN.getInputStream(this.beN.getEntry(string));
            }
            catch (IOException iOException) {
                LOGGER.error(string, (Throwable)iOException);
                return null;
            }
        }
        try {
            return new FileInputStream(new File(this.cRu.file, string));
        }
        catch (FileNotFoundException fileNotFoundException) {
            LOGGER.error(string, (Throwable)fileNotFoundException);
            return null;
        }
    }

    public boolean ne(String string) {
        this.ensureOpen();
        if (this.cRu.cRy) {
            return this.beN.getEntry(string) != null;
        }
        return new File(this.cRu.file, string).exists();
    }

    public List<String> bGD() {
        ArrayList<String> arrayList;
        block4: {
            block3: {
                this.ensureOpen();
                arrayList = new ArrayList<String>();
                if (!this.cRu.cRy) break block3;
                Enumeration<? extends ZipEntry> enumeration = this.beN.entries();
                while (enumeration.hasMoreElements()) {
                    ZipEntry zipEntry = enumeration.nextElement();
                    if (zipEntry.isDirectory()) continue;
                    arrayList.add(zipEntry.getName());
                }
                break block4;
            }
            File[] fileArray = this.cRu.file.listFiles();
            if (fileArray == null) break block4;
            for (File file : fileArray) {
                String string = this.cRu.file.toPath().relativize(file.toPath()).toString().replace(File.separator, "/").toLowerCase(Locale.ROOT);
                if (file.isDirectory()) {
                    string = string + "/";
                }
                arrayList.add(string);
            }
        }
        return arrayList;
    }

    @Nullable
    public List<String> nf(String string) {
        InputStream inputStream = this.nd(string);
        if (inputStream == null) {
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<String>();
        try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));){
            String string2;
            while ((string2 = bufferedReader.readLine()) != null) {
                arrayList.add(string2);
            }
        }
        return arrayList;
    }

    @Override
    public void close() {
        if (this.closed) {
            return;
        }
        this.closed = true;
        if (this.beN != null) {
            this.beN.close();
            this.beN = null;
        }
    }

    private void ensureOpen() {
        if (this.closed) {
            throw new RuntimeException("Tried to read shaderpack via closed reader " + this.cRu.cRx);
        }
    }

    public boolean isClosed() {
        return this.closed;
    }
}

