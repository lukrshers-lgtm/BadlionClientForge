/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.common.collect.Lists;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Phaser;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.Collectors;
import net.badlion.a.C02049_OJ;
import net.badlion.a.C02051_OL;
import net.badlion.a.C02052_OM;
import net.badlion.a.C02053_ON;
import net.badlion.a.C02462_Vz;
import net.badlion.a.C02475_WL;
import net.badlion.a.C05102_dE;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class C02050_OK {
    private static final Logger LOGGER = LogManager.getLogger(C02050_OK.class);
    private static final ReentrantLock aEa = new ReentrantLock(true);
    private static C02049_OJ aEb;

    public static void a(C02049_OJ c02049_OJ) {
        aEb = c02049_OJ;
    }

    public static void p(Runnable runnable) {
        C05125_db.jp.l(new C02051_OL(runnable));
    }

    public static C02049_OJ RC() {
        return aEb;
    }

    public static C02049_OJ j(File file) {
        if (aEb == null) {
            return null;
        }
        return aEb.j(file);
    }

    public static List<C02475_WL> a(C02462_Vz c02462_Vz) {
        File file = c02462_Vz.acG();
        if (file.isDirectory()) {
            ArrayList arrayList = Lists.newArrayList();
            C02049_OJ c02049_OJ = new C02049_OJ(file);
            Phaser phaser = new Phaser(1);
            C02050_OK.a(c02462_Vz, c02049_OJ, 6, 0, arrayList, Collections.newSetFromMap(new ConcurrentHashMap()), phaser);
            phaser.arriveAndAwaitAdvance();
            C02050_OK.a(c02049_OJ);
            return arrayList;
        }
        return Collections.emptyList();
    }

    private static void a(C02462_Vz c02462_Vz, C02049_OJ c02049_OJ, int n, int n2, List<C02475_WL> list, Set<String> set, Phaser phaser) {
        if (n2 > n) {
            return;
        }
        File[] fileArray = c02049_OJ.getFile().listFiles();
        if (fileArray == null) {
            return;
        }
        for (File file : fileArray) {
            if (file.isFile() && file.getName().endsWith(".zip") || file.isDirectory() && new File(file, "pack.mcmeta").isFile()) {
                if (!set.add(file.getName())) {
                    LOGGER.info("Found duplicate resource pack: " + file.getName());
                    continue;
                }
                phaser.register();
                C05125_db.jp.l(new C02052_OM(c02462_Vz, file, list, set, c02049_OJ, phaser));
                continue;
            }
            if (!file.isDirectory()) continue;
            phaser.register();
            C02049_OJ c02049_OJ2 = c02049_OJ.i(file);
            C05125_db.jp.l(new C02053_ON(c02462_Vz, c02049_OJ2, n, n2, list, set, phaser));
        }
    }

    public static List<String> B(List<String> list) {
        C05102_dE c05102_dE = C05125_db.getInstance().fu();
        String string2 = c05102_dE.hh();
        List<String> list2 = c05102_dE.hg().get(string2);
        if (list2 == null || list2.size() == 0) {
            return list;
        }
        if (!C05125_db.getInstance().fr().is1_14AndUp()) {
            list2 = list2.stream().map(string -> string.replaceFirst("file/", "")).collect(Collectors.toList());
        }
        return Lists.reverse(list2);
    }

    static /* synthetic */ ReentrantLock RD() {
        return aEa;
    }

    static /* synthetic */ Logger eR() {
        return LOGGER;
    }

    static /* synthetic */ void b(C02462_Vz c02462_Vz, C02049_OJ c02049_OJ, int n, int n2, List list, Set set, Phaser phaser) {
        C02050_OK.a(c02462_Vz, c02049_OJ, n, n2, list, set, phaser);
    }
}

