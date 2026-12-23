/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import net.badlion.a.C02777_aBv;
import net.badlion.a.C02961_aFT;
import net.badlion.a.C02963_aFV;
import net.badlion.a.C02967_aFZ;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.type.cosmetics.response.C06874_f;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C02966_aFY {
    public static final List<String> czq = new ArrayList<String>(Arrays.asList("1.16", "1.17", "1.18", "1.19", "1.20"));
    public static final File czr = new File(C05125_db.minecraft.UF(), "BLClient-Datapacks");
    public static final File czs = new File(C05125_db.minecraft.UF(), "resourcepacks/DataPacks");
    private static final Logger LOGGER = LogManager.getLogger(C02966_aFY.class);
    private final transient Executor aqO = C02777_aBv.newFixedThreadPool(2, new ThreadFactoryBuilder().setNameFormat("DataPack Thread #%d").build());
    private final Set<Long> czt = new HashSet<Long>();
    private final Set<Long> czu = new HashSet<Long>();

    public void b(C02961_aFT c02961_aFT) {
        if (this.czt.contains(c02961_aFT.getId())) {
            return;
        }
        try {
            C02963_aFV c02963_aFV = new C02963_aFV(c02961_aFT.getId(), C02963_aFV.N03906_a.VIEW);
            C05125_db.getInstance().getWrapper().incrementPackStat(C05125_db.iR.toJson((Object)c02963_aFV));
            this.czt.add(c02961_aFT.getId());
        }
        catch (Exception exception) {
            LOGGER.error("Failed to update like status of datapack: " + exception.getMessage());
        }
    }

    public void a(C02961_aFT c02961_aFT, C07049_cx<Boolean> c07049_cx) {
        boolean bl = !c02961_aFT.bxj();
        try {
            C02963_aFV c02963_aFV = new C02963_aFV(c02961_aFT.getId(), bl ? C02963_aFV.N03906_a.LIKE : C02963_aFV.N03906_a.UNLIKE);
            String string = C05125_db.getInstance().getWrapper().incrementPackStat(C05125_db.iR.toJson((Object)c02963_aFV));
            C06874_f c06874_f = (C06874_f)C05125_db.iR.fromJson(string, C06874_f.class);
            if (c06874_f != null && c06874_f.isSuccess()) {
                c02961_aFT.hu(bl);
                c07049_cx.update(bl);
            } else {
                c07049_cx.update(null);
            }
        }
        catch (Exception exception) {
            LOGGER.error("Failed to update like status of datapack: " + exception.getMessage());
        }
    }

    public void c(C02961_aFT c02961_aFT) {
        try {
            C02963_aFV c02963_aFV = new C02963_aFV(c02961_aFT.getId(), C02963_aFV.N03906_a.DOWNLOAD);
            C05125_db.getInstance().getWrapper().incrementPackStat(C05125_db.iR.toJson((Object)c02963_aFV));
            this.czu.add(c02961_aFT.getId());
        }
        catch (Exception exception) {
            LOGGER.error("Failed to update download status of datapack: " + exception.getMessage());
        }
    }

    public void a(String string, C07049_cx<String> c07049_cx, C07049_cx<Boolean> c07049_cx2, boolean bl) {
        File file = bl ? czr : czs;
        this.a(string, c07049_cx, c07049_cx2, file);
    }

    private void a(String string, C07049_cx<String> c07049_cx, C07049_cx<Boolean> c07049_cx2, File file) {
        this.aqO.execute(new C02967_aFZ(this, file, string, c07049_cx2, c07049_cx));
    }

    public boolean d(C02961_aFT c02961_aFT) {
        return this.czt.contains(c02961_aFT.getId());
    }

    public boolean e(C02961_aFT c02961_aFT) {
        return this.czu.contains(c02961_aFT.getId());
    }

    public void resetCache() {
        this.czu.clear();
        this.czt.clear();
    }

    static /* synthetic */ Logger access$000() {
        return LOGGER;
    }
}

