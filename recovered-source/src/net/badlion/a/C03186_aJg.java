/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.gson.JsonElement;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import net.badlion.a.C03181_aJb;
import net.badlion.a.C03182_aJc;
import net.badlion.a.C03184_aJe;
import net.badlion.a.C03186_aJg;
import net.badlion.a.C03187_aJh;
import net.badlion.a.C03188_aJi;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06943_ac;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C03186_aJg {
    private static final Logger LOGGER = LogManager.getLogger(C03186_aJg.class);
    private final Map<String, N04209_a> cBI = new ConcurrentHashMap<String, N04209_a>();

    public boolean e(C03181_aJb c03181_aJb) {
        N04209_a n04209_a = this.cBI.get(c03181_aJb.bzE());
        if (n04209_a == null) {
            return false;
        }
        C03184_aJe c03184_aJe = (C03184_aJe)C05125_db.iR.fromJson((JsonElement)c03181_aJb.bqJ(), C03184_aJe.class);
        n04209_a.a(c03181_aJb.bzF(), c03184_aJe);
        n04209_a.b(c03184_aJe);
        return true;
    }

    public <O, I> String a(C03188_aJi c03188_aJi, String string2, O o, Class<I> clazz, C06943_ac<I> c06943_ac) {
        C03182_aJc c03182_aJc = new C03182_aJc(C05125_db.minecraft.lT().getPlayerUUID(), c03188_aJi.bzH(), C05125_db.iR.toJsonTree((Object)new C03184_aJe(string2, C05125_db.iR.toJsonTree(o).getAsJsonObject())).getAsJsonObject());
        if (c06943_ac != null) {
            N04209_a n04209_a = this.cBI.computeIfAbsent(c03188_aJi.bzG(), string -> new N04209_a(null));
            n04209_a.a(c03182_aJc.bzF(), clazz, c06943_ac);
        }
        return this.a(c03182_aJc);
    }

    public <O> String a(C03188_aJi c03188_aJi, String string, O o, Runnable runnable) {
        return this.a(c03188_aJi, string, o, null, runnable == null ? null : object -> runnable.run());
    }

    public <O> String a(C03188_aJi c03188_aJi, String string, O o) {
        return this.a(c03188_aJi, string, o, null, null);
    }

    public <I> void a(C03188_aJi c03188_aJi, String string2, Class<I> clazz, C06943_ac<I> c06943_ac) {
        N04209_a n04209_a = this.cBI.computeIfAbsent(c03188_aJi.bzG(), string -> new N04209_a(null));
        n04209_a.a(string2, clazz, c06943_ac);
    }

    public String a(C03182_aJc c03182_aJc) {
        return C05125_db.getInstance().getWrapper().sendStreamsMessage(C05125_db.iR.toJson((Object)c03182_aJc));
    }

    private static class N04209_a {
        private final Map<UUID, N04208_a_a<?>> mS = new ConcurrentHashMap();
        private final Map<String, List<N04208_a_a<?>>> handlers = new ConcurrentHashMap();

        private N04209_a() {
        }

        public void a(UUID uUID, C03184_aJe c03184_aJe) {
            if (uUID == null) {
                return;
            }
            N04208_a_a<?> n04208_a_a = this.mS.remove(uUID);
            if (n04208_a_a != null) {
                try {
                    ((N04208_a_a)n04208_a_a).c(c03184_aJe);
                }
                catch (Exception exception) {
                    LOGGER.error("Error while processing streams response callback for {}", (Object)C05125_db.iR.toJson((Object)c03184_aJe), (Object)exception);
                }
            }
        }

        public void b(C03184_aJe c03184_aJe) {
            List<N04208_a_a<?>> list = this.handlers.get(c03184_aJe.getType());
            if (list != null) {
                list.forEach(n04208_a_a -> {
                    try {
                        ((N04208_a_a)n04208_a_a).c(c03184_aJe);
                    }
                    catch (Exception exception) {
                        LOGGER.error("Error while processing streams response handler for {}", (Object)C05125_db.iR.toJson((Object)c03184_aJe), (Object)exception);
                    }
                });
            }
        }

        public <I> void a(UUID uUID, Class<I> clazz, C06943_ac<I> c06943_ac) {
            this.mS.put(uUID, new N04208_a_a(c06943_ac, clazz, null));
        }

        public <I> void a(String string2, Class<I> clazz, C06943_ac<I> c06943_ac) {
            this.handlers.computeIfAbsent(string2, string -> new CopyOnWriteArrayList()).add(new N04208_a_a(c06943_ac, clazz, null));
        }

        /* synthetic */ N04209_a(C03187_aJh c03187_aJh) {
            this();
        }
    }
}

