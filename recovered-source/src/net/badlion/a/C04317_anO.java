/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.Reader;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04115_ajY;
import net.badlion.a.C04312_anJ;
import net.badlion.a.C04316_anN;
import net.badlion.a.C04364_aoI;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07038_cm;
import net.badlion.clientcommon.util.C07072_x;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class C04317_anO {
    private static final C04312_anJ bCj = C04317_anO.aQv();
    private static Map<String, C04317_anO> bCk = null;
    private final String bCl;
    private final String petName;
    private final C04316_anN bCm;
    private final int bCn;
    private final float bCo;

    private C04317_anO(String string, C04316_anN c04316_anN) {
        this.bCl = string;
        this.petName = C04317_anO.if(string);
        this.bCm = c04316_anN;
        this.bCn = C04317_anO.ig(string);
        this.bCo = C04317_anO.ih(string);
    }

    private static String if(String string) {
        return C04317_anO.bCj.bBH.getOrDefault(string, C07038_cm.toTitleCase(string.replace("_", " ").toLowerCase()));
    }

    private static int ig(String string) {
        C04312_anJ.N05480_a n05480_a = C04317_anO.bCj.bBF.get(string);
        if (n05480_a != null && n05480_a.bBK != null) {
            return n05480_a.bBK;
        }
        return 100;
    }

    private static float ih(String string) {
        C04312_anJ.N05480_a n05480_a = C04317_anO.bCj.bBF.get(string);
        if (n05480_a != null && n05480_a.bBL != null) {
            return n05480_a.bBL.floatValue();
        }
        return 1.0f;
    }

    public static synchronized void aQt() {
        if (C04317_anO.isLoaded() || !C04083_ait.bhy.aGi()) {
            return;
        }
        bCk = C04317_anO.a(bCj);
    }

    public static boolean isLoaded() {
        return bCk != null;
    }

    public static C04317_anO[] aQu() {
        return bCk.values().toArray(new C04317_anO[0]);
    }

    public static Optional<C04317_anO> ofId(String string) {
        return Optional.ofNullable(bCk.get(string));
    }

    public static Optional<C04317_anO> ii(String string) {
        return Arrays.stream(C04317_anO.aQu()).filter(c04317_anO -> c04317_anO.getName().equalsIgnoreCase(string)).findAny();
    }

    public static Optional<C04317_anO> ij(String string) {
        return Arrays.stream(C04317_anO.aQu()).filter(c04317_anO -> c04317_anO.getName().equals(string)).findAny();
    }

    private static Map<String, C04317_anO> a(C04312_anJ c04312_anJ) {
        HashMap<String, C04317_anO> hashMap = new HashMap<String, C04317_anO>(c04312_anJ.bBG.size());
        for (Map.Entry<String, String> object : c04312_anJ.bBG.entrySet()) {
            hashMap.put(object.getKey(), new C04317_anO(object.getKey(), C04316_anN.ie(object.getValue())));
        }
        Map<String, C04364_aoI> map = C04083_ait.bhy.aFL();
        for (C04364_aoI c04364_aoI : map.values()) {
            C02444_Vh c02444_Vh = c04364_aoI.BB();
            List<String> list = c02444_Vh.dB(false);
            String string = c04364_aoI.getInternalName().split(";")[0];
            if (!c02444_Vh.getDisplayName().contains("[Lvl ") || list.size() <= 0 || list.get(0).contains("Pet") || hashMap.containsKey(string)) continue;
            hashMap.put(string, new C04317_anO(string, C04316_anN.aQs()));
        }
        return Collections.unmodifiableMap(hashMap);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static C04312_anJ aQv() {
        InputStream inputStream = C07072_x.getResourceAsStream("blc/skyblock/pets.json");
        if (inputStream == null) throw new IllegalStateException("Unable to load the pet data file!");
        try (BufferedReader bufferedReader = C07072_x.j(inputStream);){
            C04312_anJ c04312_anJ = (C04312_anJ)C05125_db.iQ.fromJson((Reader)bufferedReader, C04312_anJ.class);
            return c04312_anJ;
        }
        catch (Exception exception) {
            throw new IllegalStateException("Unable to load the pet data file!", exception);
        }
    }

    public boolean gS(String string) {
        return this.getId().equals(string);
    }

    public String getId() {
        return this.bCl;
    }

    public String getName() {
        return this.petName;
    }

    public boolean d(C04115_ajY c04115_ajY) {
        return this.bCm.b(c04115_ajY);
    }

    public boolean e(C04115_ajY c04115_ajY) {
        return this.bCm.c(c04115_ajY);
    }

    public int aQw() {
        return this.bCn;
    }

    public float aQx() {
        return this.bCo;
    }
}

