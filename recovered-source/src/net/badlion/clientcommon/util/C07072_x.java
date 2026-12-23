/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.io.input.BoundedInputStream
 *  org.apache.http.client.methods.CloseableHttpResponse
 *  org.apache.http.client.methods.HttpGet
 *  org.apache.http.client.methods.HttpUriRequest
 *  org.apache.http.conn.ssl.SSLConnectionSocketFactory
 *  org.apache.http.impl.client.CloseableHttpClient
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.util;

import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.security.AccessController;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Security;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import javax.imageio.ImageIO;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import net.badlion.clientcommon.util.C06939_aY;
import net.badlion.clientcommon.util.C07073_y;
import org.apache.commons.io.input.BoundedInputStream;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C07072_x {
    private static final Logger LOGGER = LogManager.getLogger(C07072_x.class);
    private static final C06939_aY<CloseableHttpClient> cDs = new C07073_y();
    private static final int BUFFER_SIZE = 8192;
    private static final ClassLoader cDt = C07072_x.class.getClassLoader();
    private static final String[] cDu = new String[]{"blc/certs/ISRGRootX2.crt"};

    public static BufferedWriter a(Writer writer, int n) {
        if (writer instanceof BufferedWriter) {
            return (BufferedWriter)writer;
        }
        return new BufferedWriter(writer, n);
    }

    public static BufferedWriter a(Writer writer) {
        return C07072_x.a(writer, 8192);
    }

    public static BufferedWriter b(OutputStream outputStream, int n) {
        return new BufferedWriter(new OutputStreamWriter(outputStream, StandardCharsets.UTF_8), n);
    }

    public static BufferedWriter a(OutputStream outputStream) {
        return C07072_x.b(outputStream, 8192);
    }

    public static BufferedWriter a(File file, int n) {
        return C07072_x.b(new FileOutputStream(file), n);
    }

    public static BufferedWriter v(File file) {
        return C07072_x.a(file, 8192);
    }

    public static BufferedReader a(Reader reader, int n) {
        if (reader instanceof BufferedReader) {
            return (BufferedReader)reader;
        }
        return new BufferedReader(reader, n);
    }

    public static BufferedReader e(Reader reader) {
        return C07072_x.a(reader, 8192);
    }

    public static BufferedReader a(InputStream inputStream, int n) {
        return new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8), n);
    }

    public static BufferedReader j(InputStream inputStream) {
        return C07072_x.a(inputStream, 8192);
    }

    public static BufferedReader b(File file, int n) {
        return C07072_x.a((InputStream)new FileInputStream(file), n);
    }

    public static BufferedReader w(File file) {
        return C07072_x.b(file, 8192);
    }

    public static BufferedReader a(File file, long l) {
        return C07072_x.a((InputStream)new FileInputStream(file), l);
    }

    public static BufferedReader a(InputStream inputStream, long l) {
        return C07072_x.a(inputStream, 8192, l);
    }

    public static BufferedReader a(InputStream inputStream, int n, long l) {
        return new BufferedReader(new InputStreamReader((InputStream)new BoundedInputStream(inputStream, l), StandardCharsets.UTF_8), n);
    }

    public static long b(InputStream inputStream, OutputStream outputStream) {
        int n;
        byte[] byArray = new byte[8192];
        long l = 0L;
        while ((n = inputStream.read(byArray)) != -1) {
            outputStream.write(byArray, 0, n);
            l += (long)n;
        }
        return l;
    }

    public static long a(InputStream inputStream, Path path) {
        try (OutputStream outputStream = Files.newOutputStream(path, new OpenOption[0]);){
            long l = C07072_x.b(inputStream, outputStream);
            return l;
        }
    }

    public static long a(InputStream inputStream, File file) {
        return C07072_x.a(inputStream, file.toPath());
    }

    public static void M(Object object) {
        if (object instanceof Closeable) {
            try {
                ((Closeable)object).close();
            }
            catch (IOException iOException) {
                // empty catch block
            }
        }
    }

    public static CloseableHttpClient bAt() {
        return cDs.get();
    }

    public static long x(File file) {
        Path path = file.exists() ? file.toPath() : new File(".").toPath();
        return Files.getFileStore(path).getUsableSpace() / 1024L;
    }

    public static URL getResource(String string) {
        if (string.isEmpty()) {
            return null;
        }
        string = C07072_x.ml(string);
        return cDt.getResource(string);
    }

    public static InputStream getResourceAsStream(String string) {
        if (string.isEmpty()) {
            return null;
        }
        URL uRL = cDt.getResource(string = C07072_x.ml(string));
        if (uRL != null) {
            return C07072_x.a(uRL);
        }
        return null;
    }

    public static InputStream a(URL uRL) {
        try {
            return uRL.openStream();
        }
        catch (IOException iOException) {
            LOGGER.error("Could not open resource {}", (Object)uRL, (Object)iOException);
            return null;
        }
    }

    public static boolean mk(String string) {
        return C07072_x.getResource(string) != null;
    }

    public static InputStream ae(String string, String string2) {
        return C07072_x.getResourceAsStream("assets/" + string + "/" + string2);
    }

    private static String ml(String string) {
        if (string.charAt(0) == '/') {
            return string.substring(1);
        }
        return string;
    }

    private static SSLConnectionSocketFactory bAu() {
        try {
            String string;
            String string2;
            String string3;
            String string4 = AccessController.doPrivileged(() -> Security.getProperty("javax.net.ssl.keyStoreType"));
            if (string4 == null) {
                string4 = KeyStore.getDefaultType();
            }
            if ((string3 = AccessController.doPrivileged(() -> Security.getProperty("javax.net.ssl.keyStore"))) == null) {
                string2 = System.getProperty("java.home");
                string3 = string2 + File.separator + "lib" + File.separator + "security" + File.separator + "cacerts";
            }
            if ((string2 = AccessController.doPrivileged(() -> Security.getProperty("javax.net.ssl.keyStorePassword"))) == null) {
                string2 = "changeit";
            }
            KeyStore keyStore = (string = AccessController.doPrivileged(() -> Security.getProperty("javax.net.ssl.keyStoreProvider"))) != null ? KeyStore.getInstance(string4, string) : KeyStore.getInstance(string4);
            Object object = new FileInputStream(string3);
            Object object2 = null;
            try {
                keyStore.load((InputStream)object, string2.toCharArray());
            }
            catch (Throwable object3) {
                object2 = object3;
                throw object3;
            }
            finally {
                if (object != null) {
                    if (object2 != null) {
                        try {
                            ((FileInputStream)object).close();
                        }
                        catch (Throwable throwable) {
                            ((Throwable)object2).addSuppressed(throwable);
                        }
                    } else {
                        ((FileInputStream)object).close();
                    }
                }
            }
            object = CertificateFactory.getInstance("X.509");
            for (String string5 : cDu) {
                try (InputStream inputStream = C07072_x.getResourceAsStream(string5);){
                    X509Certificate x509Certificate = (X509Certificate)((CertificateFactory)object).generateCertificate(inputStream);
                    keyStore.setCertificateEntry(x509Certificate.getSubjectX500Principal().getName(), x509Certificate);
                }
            }
            object2 = TrustManagerFactory.getInstance("X.509");
            ((TrustManagerFactory)object2).init(keyStore);
            TrustManager[] trustManagerArray = ((TrustManagerFactory)object2).getTrustManagers();
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, trustManagerArray, null);
            return new SSLConnectionSocketFactory(sSLContext);
        }
        catch (IOException | KeyManagementException | KeyStoreException | NoSuchAlgorithmException | NoSuchProviderException | CertificateException exception) {
            LOGGER.error("Failed to create custom certificate factory", (Throwable)exception);
            return null;
        }
    }

    public static BufferedImage b(URL uRL) {
        try (CloseableHttpResponse closeableHttpResponse = C07072_x.bAt().execute((HttpUriRequest)new HttpGet(uRL.toExternalForm()));){
            BufferedImage bufferedImage = ImageIO.read(closeableHttpResponse.getEntity().getContent());
            return bufferedImage;
        }
    }

    static /* synthetic */ SSLConnectionSocketFactory bAz() {
        return C07072_x.bAu();
    }
}

