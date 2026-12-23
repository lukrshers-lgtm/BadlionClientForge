/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicReference;
import net.badlion.a.C03101_aIA;
import net.badlion.a.C03103_aIC;
import net.badlion.a.C03105_aIE;
import net.badlion.a.C03114_aIN;
import net.badlion.a.C03150_aIx;
import net.badlion.a.C03151_aIy;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07049_cx;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C03149_aIw {
    private static final Logger LOGGER = LogManager.getLogger(C03149_aIw.class);
    public static Integer cBw = 1;
    private final AtomicReference<C07049_cx<List<String>>> cBx = new AtomicReference<Object>(null);
    private final AtomicReference<Pair<C03105_aIE, C07049_cx<List<C03114_aIN>>>> cBy = new AtomicReference<Object>(null);
    public final BlockingQueue<C03114_aIN> cBz = new LinkedBlockingQueue<C03114_aIN>();
    public final BlockingQueue<C03114_aIN.N04090_a> cBA = new LinkedBlockingQueue<C03114_aIN.N04090_a>();
    public final BlockingQueue<C03114_aIN> cBB = new LinkedBlockingQueue<C03114_aIN>();

    public C03149_aIw() {
        Thread thread = new Thread((Runnable)new C03150_aIx(this), "RP24-Native-Thread");
        thread.setDaemon(true);
        thread.start();
        thread = new Thread((Runnable)new C03151_aIy(this), "RP24-Thumbnail-Thread");
        thread.setDaemon(true);
        thread.start();
        thread = new Thread((Runnable)new C03101_aIA(this), "RP24-Screenshot-Thread");
        thread.setDaemon(true);
        thread.start();
        thread = new Thread((Runnable)new C03103_aIC(this), "RP24-Download-Thread");
        thread.setDaemon(true);
        thread.start();
    }

    public void R(C07049_cx<List<String>> c07049_cx) {
        this.cBx.set(c07049_cx);
    }

    public void a(C03105_aIE c03105_aIE, C07049_cx<List<C03114_aIN>> c07049_cx) {
        this.cBy.set(Pair.of(c03105_aIE, c07049_cx));
    }

    private void aN(List<C03114_aIN> list) {
        for (C03114_aIN c03114_aIN : list) {
            JsonArray jsonArray = (JsonArray)C05125_db.iR.fromJson(c03114_aIN.tags, JsonArray.class);
            StringBuilder stringBuilder = new StringBuilder();
            boolean bl = true;
            for (JsonElement jsonElement : jsonArray) {
                if (!bl) {
                    stringBuilder.append(" ");
                }
                stringBuilder.append("#").append(jsonElement.getAsString().replace(" ", ""));
                bl = false;
            }
            c03114_aIN.tags = stringBuilder.toString();
        }
    }

    static /* synthetic */ AtomicReference a(C03149_aIw c03149_aIw) {
        return c03149_aIw.cBx;
    }

    static /* synthetic */ Logger eR() {
        return LOGGER;
    }

    static /* synthetic */ AtomicReference b(C03149_aIw c03149_aIw) {
        return c03149_aIw.cBy;
    }

    static /* synthetic */ void a(C03149_aIw c03149_aIw, List list) {
        c03149_aIw.aN(list);
    }
}

