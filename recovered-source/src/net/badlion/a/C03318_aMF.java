/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.io.File;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02474_WK;
import net.badlion.a.C03317_aME;
import net.badlion.a.C03319_aMG;
import net.badlion.a.C03341_aMc;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C03318_aMF {
    private static final Logger LOGGER = LogManager.getLogger(C03318_aMF.class);
    private final Map<String, C03319_aMG> properties = new HashMap<String, C03319_aMG>();
    private final Map<String, List<C02474_WK>> cgs = new HashMap<String, List<C02474_WK>>();
    private final Set<C02474_WK> cQT = new HashSet<C02474_WK>();
    private final List<C02474_WK> cQU = new ArrayList<C02474_WK>();
    private volatile boolean active = false;
    private volatile boolean cND = false;
    private final Map<Object, C03317_aME> cQV = new HashMap<Object, C03317_aME>();

    public void update(boolean bl) {
        this.active = bl;
        this.clearCache();
    }

    public boolean isActive() {
        return this.active;
    }

    public C02474_WK a(String string, C02367_UJ c02367_UJ) {
        if (this.cND) {
            return null;
        }
        C03317_aME c03317_aME = this.cQV.get(c02367_UJ);
        if (c03317_aME == null && c02367_UJ.kA().ea(c02367_UJ.WC()) == null) {
            c03317_aME = new C03317_aME(c02367_UJ);
        }
        if (c03317_aME == null) {
            c03317_aME = new C03317_aME(c02367_UJ);
            this.cQV.put(c02367_UJ, c03317_aME);
        }
        if (c03317_aME.bGv()) {
            return c03317_aME.bGu();
        }
        C03319_aMG c03319_aMG = this.properties.get(string);
        List<C02474_WK> list = this.cgs.get(string);
        if (c03319_aMG == null) {
            return c03317_aME.a(list, null);
        }
        int n = c03319_aMG.bGy();
        if (n <= 0) {
            return c03317_aME.a(list, null);
        }
        for (int i = 1; i <= n; ++i) {
            C02474_WK c02474_WK = c03319_aMG.a(i, c03317_aME);
            if (c02474_WK == null) continue;
            if (this.D(c02474_WK)) {
                return c02474_WK;
            }
            c03317_aME.bGw();
            return null;
        }
        c03317_aME.bGw();
        return null;
    }

    public boolean D(C02474_WK c02474_WK) {
        return this.cQT.contains(c02474_WK);
    }

    public void KO() {
        Iterator<Map.Entry<Object, C03317_aME>> iterator = this.cQV.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<Object, C03317_aME> entry = iterator.next();
            C03317_aME c03317_aME = entry.getValue();
            if (!c03317_aME.qw.isDead()) continue;
            iterator.remove();
        }
    }

    public void clearCache() {
        this.cQV.clear();
    }

    public List<C02474_WK> bGx() {
        return this.cQU;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void KN() {
        this.cND = true;
        try {
            Iterable<Path> iterable;
            Object object;
            ArrayList<C03341_aMc.N04384_a> arrayList = new ArrayList<C03341_aMc.N04384_a>();
            arrayList.addAll(C03341_aMc.a("random", true, null));
            arrayList.addAll(C03341_aMc.a("mob", true, null));
            HashMap<String, Object> hashMap = new HashMap<String, Object>();
            for (C03341_aMc.N04384_a object22 : arrayList) {
                object = C03341_aMc.a(object22, C03319_aMG.class);
                if (object == null) continue;
                Iterator<List<C02474_WK>> iterator = object22.bGq() + object22.getFileName();
                boolean path = ((String)((Object)iterator)).contains("/painting/");
                if (((String)((Object)iterator)).startsWith("mob/")) {
                    iterator = ((String)((Object)iterator)).substring("mob/".length());
                    if (!path) {
                        iterator = "entity/" + iterator;
                    }
                }
                if (((String)((Object)iterator)).startsWith("random/")) {
                    iterator = ((String)((Object)iterator)).substring("random/".length());
                }
                if (path) {
                    hashMap.put("minecraft:" + ((String)((Object)iterator)).replace("painting/", ""), object);
                    continue;
                }
                hashMap.put("minecraft:textures/" + iterator + ".png", object);
            }
            this.properties.clear();
            this.properties.putAll(hashMap);
            HashMap hashMap2 = new HashMap();
            ArrayList<Pair<Path, Path>> arrayList2 = new ArrayList<Pair<Path, Path>>();
            arrayList2.addAll(C03341_aMc.mW("random"));
            arrayList2.addAll(C03341_aMc.mW("mob"));
            for (Iterator<List<C02474_WK>> iterator : arrayList2) {
                Path string = (Path)((Pair)((Object)iterator)).getA();
                iterable = (Path)((Pair)((Object)iterator)).getB();
                if (!iterable.toString().endsWith(".png")) continue;
                this.a(string, (Path)iterable, hashMap2);
            }
            object = (List)hashMap2.remove("paintings");
            block5: for (String list : hashMap2.keySet()) {
                iterable = (List)hashMap2.get(list);
                if (iterable.isEmpty()) continue;
                for (C02474_WK c02474_WK : iterable) {
                    String string = c02474_WK.toString();
                    int n = string.indexOf("1.png");
                    if (n == -1 || Character.isDigit(string.charAt(n - 1))) continue;
                    continue block5;
                }
                iterable.add(null);
            }
            this.cgs.clear();
            this.cgs.putAll(hashMap2);
            this.cQT.clear();
            for (List<C02474_WK> list : this.cgs.values()) {
                this.cQT.addAll(list);
            }
            this.cQU.clear();
            if (object != null) {
                this.cQU.addAll((Collection<C02474_WK>)object);
            }
        }
        finally {
            this.cND = false;
        }
    }

    private void a(Path path, Path path2, Map<String, List<C02474_WK>> map) {
        String string = path.toString().toLowerCase(Locale.ROOT).replace(File.separator, "/");
        int n = string.indexOf("assets/minecraft/optifine/");
        if (n == -1) {
            return;
        }
        boolean bl = string.startsWith("assets/minecraft/optifine/mob/");
        String string2 = path.relativize(path2).toString().toLowerCase(Locale.ROOT).replace(File.separator, "/");
        if (string2.endsWith(".png")) {
            boolean bl2 = string2.startsWith("painting/");
            string2 = string2.substring(0, string2.length() - ".png".length());
            while (Character.isDigit(string2.charAt(string2.length() - 1))) {
                string2 = string2.substring(0, string2.length() - 1);
            }
            if (!bl2) {
                if (bl) {
                    string2 = "entity/" + string2;
                }
                string2 = "minecraft:textures/" + string2 + ".png";
            } else {
                string2 = "minecraft:" + string2.replace("painting/", "");
            }
            List<C02474_WK> list = map.get(string2);
            if (list == null) {
                list = new ArrayList<C02474_WK>();
                map.put(string2, list);
            }
            String string3 = path2.toString().replace(File.separator, "/");
            string3 = string3.substring(string3.indexOf("/minecraft/optifine/") + "/minecraft/optifine/".length());
            C02474_WK c02474_WK = C03341_aMc.ak("minecraft/optifine", string3);
            list.add(c02474_WK);
            if (bl2) {
                list = map.get("paintings");
                if (list == null) {
                    list = new ArrayList<C02474_WK>();
                    map.put("paintings", list);
                }
                list.add(c02474_WK);
            }
        }
    }
}

