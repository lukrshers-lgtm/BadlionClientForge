/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonPrimitive
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import javax.imageio.ImageIO;
import net.badlion.a.C03936_agE;
import net.badlion.a.C03947_agP;
import net.badlion.a.C03948_agQ;
import net.badlion.a.C03955_agX;
import net.badlion.a.C03993_ahI;
import net.badlion.a.C04014_ahd;
import net.badlion.a.C04070_aig;
import net.badlion.a.C04078_aio;
import net.badlion.a.C04079_aip;
import net.badlion.a.C04080_aiq;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C04012_ahb {
    private static final Logger LOGGER = LogManager.getLogger(C04012_ahb.class);
    private final C03955_agX MX;
    private boolean beQ;
    private boolean beR = false;
    private final Set<String> beS = new HashSet<String>();
    private C04079_aip beT = null;
    private BufferedImage beU = null;
    private Map<Integer, String> beV = null;
    private final Map<String, byte[]> beW = new ConcurrentHashMap<String, byte[]>();
    private List<C03947_agP> beX = null;
    private Map<String, C03993_ahI> beY = null;
    private List<C03993_ahI> beZ = null;
    private Set<UUID> bfa = null;
    private C04070_aig bfb = null;
    private FileSystem bfc;
    private OutputStream bfd;

    public C04012_ahb(C03955_agX c03955_agX, File file, boolean bl) {
        this.MX = c03955_agX;
        this.beQ = bl;
        this.bfc = FileSystems.newFileSystem(URI.create("jar:" + file.toURI()), Collections.singletonMap("create", "true"));
    }

    public void a(C04078_aio c04078_aio) {
        try {
            C04080_aiq.a(this.bfd, (int)c04078_aio.getTime());
            C04080_aiq.a(this.bfd, c04078_aio.getPacketData().length);
            this.write(c04078_aio.getPacketData());
        }
        catch (IOException iOException) {
            LOGGER.error("Failed to write packet data {}", (Object)c04078_aio, (Object)iOException);
        }
    }

    public void c(C04079_aip c04079_aip) {
        if (this.beR) {
            this.beT = c04079_aip;
            return;
        }
        this.MX.a(c04079_aip);
        this.beT = null;
        try {
            this.gj("metaData.json");
            String string = C05125_db.iR.toJson((Object)c04079_aip);
            this.write(string.getBytes());
            this.beS.add("metaData.json");
        }
        catch (IOException iOException) {
            // empty catch block
        }
    }

    public void j(BufferedImage bufferedImage) {
        if (this.beR) {
            this.beU = bufferedImage;
            return;
        }
        this.beU = null;
        try {
            this.gj("thumb.jpg");
            ImageIO.write((RenderedImage)bufferedImage, "jpg", this.bfd);
            this.beS.add("thumb.jpg");
        }
        catch (IOException iOException) {
            LOGGER.error("Error saving Replay thumbnail");
            LOGGER.catching((Throwable)iOException);
        }
    }

    public void k(Map<Integer, String> map) {
        if (this.beR) {
            this.beV = map;
            return;
        }
        this.beV = null;
        try {
            this.gj("resourcepack/index.json");
            this.write(C05125_db.iR.toJson(map).getBytes());
            this.beS.add("resourcepack/index.json");
        }
        catch (IOException iOException) {
            // empty catch block
        }
    }

    public void c(String string, byte[] byArray) {
        if (this.beR) {
            this.beW.put(string, byArray);
            return;
        }
        this.beW.remove(string);
        try {
            String string2 = String.format(Locale.ROOT, "resourcepack/%s.zip", string);
            this.gj(string2);
            this.write(byArray);
            this.beS.add(string2);
        }
        catch (IOException iOException) {
            // empty catch block
        }
    }

    public void O(List<C03947_agP> list) {
        if (this.beR) {
            this.beX = list;
            return;
        }
        this.MX.q(list);
        this.beX = null;
        try {
            this.gj("markers.json");
            this.write(C03948_agQ.N(list).getBytes());
            this.beS.add("markers.json");
        }
        catch (IOException iOException) {
            // empty catch block
        }
    }

    public void l(Map<String, C03993_ahI> map) {
        if (this.beR) {
            this.beY = map;
            return;
        }
        this.MX.j(map);
        this.beY = null;
        try {
            this.gj("timelines.json");
            C03936_agE c03936_agE = new C03936_agE();
            C04014_ahd c04014_ahd = new C04014_ahd(c03936_agE);
            this.write(c04014_ahd.m(map).getBytes());
            this.beS.add("timelines.json");
        }
        catch (IOException iOException) {
            // empty catch block
        }
    }

    public void e(Set<UUID> set) {
        if (this.beR || this.beQ) {
            this.bfa = set;
            return;
        }
        this.bfa = null;
        try {
            this.gj("visibility.json");
            JsonArray jsonArray = new JsonArray();
            for (UUID uUID : set) {
                jsonArray.add((JsonElement)new JsonPrimitive(uUID.toString()));
            }
            JsonObject jsonObject = new JsonObject();
            jsonObject.add("hidden", (JsonElement)jsonArray);
            this.write(C05125_db.iR.toJson((JsonElement)jsonObject).getBytes());
            this.beS.add("visibility.json");
        }
        catch (IOException iOException) {
            // empty catch block
        }
    }

    public void b(C04070_aig c04070_aig) {
        if (this.beR) {
            this.bfb = c04070_aig;
            return;
        }
        this.MX.a(c04070_aig);
        this.bfb = null;
        try {
            c04070_aig.p(this.MX.azk());
            this.gj("badlion.json");
            this.write(C05125_db.iR.toJson((Object)c04070_aig).getBytes(StandardCharsets.UTF_8));
            this.beS.add("badlion.json");
        }
        catch (IOException iOException) {
            LOGGER.catching((Throwable)iOException);
        }
    }

    public void eU(boolean bl) {
        this.beR = bl;
        if (bl) {
            this.gj("recording.tmcpr");
            this.beS.add("recording.tmcpr");
        } else {
            if (this.beT != null) {
                this.c(this.beT);
            }
            if (this.beU != null) {
                this.j(this.beU);
            }
            if (this.beV != null) {
                this.k(this.beV);
            }
            if (!this.beW.isEmpty()) {
                for (Map.Entry<String, byte[]> entry : this.beW.entrySet()) {
                    this.c(entry.getKey(), entry.getValue());
                }
            }
            if (this.beX != null) {
                this.O(this.beX);
            }
            if (this.beY != null) {
                this.l(this.beY);
            }
            if (this.bfa != null) {
                this.e(this.bfa);
            }
            if (this.bfb != null) {
                this.b(this.bfb);
            }
        }
    }

    public N05131_a aAT() {
        if (this.beQ) {
            this.beQ = false;
            if (this.bfa != null) {
                this.e(this.bfa);
            }
            this.beQ = true;
            if (this.beS.isEmpty()) {
                return N05131_a.DELETE;
            }
            return N05131_a.MOVE;
        }
        return N05131_a.NOTHING;
    }

    public void gj(String string) {
        try {
            Path path;
            Path path2;
            if (this.bfd != null) {
                this.bfd.close();
                this.bfd = null;
            }
            if ((path2 = (path = this.bfc.getPath(string, new String[0])).getParent()) != null) {
                Files.createDirectories(path2, new FileAttribute[0]);
            }
            this.bfd = Files.newOutputStream(path, new OpenOption[0]);
        }
        catch (Throwable throwable) {
            LOGGER.error("Failed to create new entry", throwable);
        }
    }

    public void write(byte[] byArray) {
        this.bfd.write(byArray);
    }

    public void close() {
        if (this.bfd != null) {
            this.bfd.close();
            this.bfd = null;
        }
        this.bfc.close();
    }

    public boolean isRecording() {
        return this.beR;
    }

    public static enum N05131_a {
        DELETE,
        MOVE,
        NOTHING;

    }
}

