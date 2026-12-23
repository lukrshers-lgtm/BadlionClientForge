/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Joiner
 *  com.google.common.collect.Lists
 *  org.apache.commons.io.IOUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.common.base.Joiner;
import com.google.common.collect.Lists;
import com.mlomb.freetypejni.Face;
import com.mlomb.freetypejni.Library;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C01947_MN {
    private static final Logger LOGGER = LogManager.getLogger(C01947_MN.class);
    public static int ayR = 18;
    private final List<Face> qc;
    public String debugName;

    private C01947_MN(List<Face> list) {
        this.qc = Lists.reverse(list);
    }

    public static C01947_MN a(Library library, File file) {
        Face face = library.newFace(file.getAbsolutePath(), 0);
        if (face == null) {
            return null;
        }
        C01947_MN c01947_MN = new C01947_MN(Collections.singletonList(face));
        c01947_MN.debugName = file.getAbsolutePath();
        return c01947_MN;
    }

    public static C01947_MN a(Library library, List<String> list) {
        ArrayList<Face> arrayList = new ArrayList<Face>();
        for (String string : list) {
            try {
                InputStream inputStream = C01947_MN.class.getResourceAsStream(string);
                Throwable throwable = null;
                try {
                    if (inputStream == null) {
                        LOGGER.error("Failed to find stream for font: " + string);
                        continue;
                    }
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    IOUtils.copy((InputStream)inputStream, (OutputStream)byteArrayOutputStream);
                    byte[] byArray = byteArrayOutputStream.toByteArray();
                    Face face = library.newFace(byArray, 0);
                    if (face == null) {
                        LOGGER.error("FT Failed trying to load face for : " + string);
                        continue;
                    }
                    arrayList.add(face);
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
            catch (Exception exception) {
                LOGGER.warn("Failed to load font " + string + " : " + exception.getMessage(), (Throwable)exception);
                return null;
            }
        }
        C01947_MN c01947_MN = new C01947_MN(arrayList);
        c01947_MN.debugName = Joiner.on((char)' ').join(list);
        return c01947_MN;
    }

    public List<Face> Pw() {
        return this.qc;
    }

    public void bH(float f2) {
        for (Face face : this.qc) {
            face.setPixelSizes(0.0f, f2);
        }
    }
}

