/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector3i
 *  org.joml.Vector3ic
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining;

import com.google.common.collect.Lists;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02464_WA;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02514_Wy;
import net.badlion.a.C02515_Wz;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05227_fX;
import net.badlion.a.C05228_fY;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.C06464_d;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.C06465_e;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.C06466_f;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.C06467_g;
import net.badlion.clientcommon.util.C07034_ci;
import net.badlion.clientcommon.util.C07068_t;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3i;
import org.joml.Vector3ic;

public class C06463_c
extends C04054_aiQ {
    private static final Logger LOGGER = LogManager.getLogger(C06463_c.class);
    private static final String bzU = "https://assets.badlion.net/mods/mineshaftcorpse.json";
    private static final String bzV = "blc/skyblock/mineshaftcorpse.json";
    private static final C02797_aCO brq = new C02797_aCO(-16711936);
    private static final C02797_aCO bzW = new C02797_aCO(-1442775296);
    public static Map<String, List<Vector3i>> bzX = C06463_c.aPe();
    private final List<Vector3i> bzY = new ArrayList<Vector3i>();
    private boolean bzZ;

    @C04045_aiH
    private void e(C05223_fT c05223_fT) {
        Object object2;
        if (!this.bzZ) {
            return;
        }
        if (!C04617_asx.isOnSkyblock() || C04617_asx.getCurrentIsland() != C04617_asx.N05870_b.GLACIAL_MINESHAFT) {
            this.bzY.clear();
            return;
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return;
        }
        C02515_Wz c02515_Wz = c02374_UQ.Zc();
        if (c02515_Wz == null) {
            return;
        }
        C02514_Wy c02514_Wy = c02515_Wz.dr(1);
        if (c02514_Wy == null) {
            return;
        }
        List list = Lists.reverse(c02515_Wz.a(c02514_Wy));
        boolean bl = C05125_db.getInstance().fr().ordinal() >= C02749_aBT.v1_14.ordinal();
        String[] stringArray = null;
        for (Object object2 : list) {
            String string = object2.getPlayerName();
            if (string == null || string.startsWith("#")) continue;
            C02464_WA c02464_WA = c02515_Wz.eq(string);
            String string2 = C02489_WZ.getTextWithoutFormattingCodes(c02464_WA == null ? string : c02464_WA.bd(bl ? "" : object2.agi()));
            String string3 = C04617_asx.ALPHA_NUMERIC_PATTERN.matcher(string2).replaceAll("");
            stringArray = string3.split(" ");
            break;
        }
        if (stringArray == null || stringArray.length != 3) {
            return;
        }
        Object object3 = stringArray[2];
        if (((String)object3).endsWith("2")) {
            object3 = "ONYX2";
        }
        if ((object2 = bzX.get(object3)) == null) {
            return;
        }
        this.bzY.addAll((Collection<Vector3i>)object2);
        this.bzZ = false;
    }

    @C04045_aiH
    private void a(C05227_fX c05227_fX) {
        this.bzY.clear();
        this.bzZ = true;
    }

    @C04045_aiH
    private void c(C05228_fY c05228_fY) {
        float f2 = c05228_fY.lY();
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null || C04054_aiQ.getSkyblockAddons().glacialMineshaftCorpseLocations.isFalse()) {
            return;
        }
        ArrayList<Vector3i> arrayList = new ArrayList<Vector3i>();
        for (Vector3i vector3i : this.bzY) {
            C07034_ci.a((double)vector3i.x, (double)vector3i.y, (double)vector3i.z, 1.0, 1.0, 1.0, bzW, true, true, f2);
            C07034_ci.a((double)vector3i.x, (double)vector3i.y, (double)vector3i.z, 1.0, 1.0, 1.0, brq, false, false, f2);
            if (!(c02374_UQ.a((Vector3ic)vector3i) < 25.0)) continue;
            arrayList.add(vector3i);
        }
        this.bzY.removeAll(arrayList);
    }

    private static Map<String, List<Vector3i>> aPe() {
        C06463_c.aPf();
        return new C06464_d();
    }

    public static void aPf() {
        C07068_t.c(bzU, n08665_a -> {
            if (!n08665_a.isSuccess()) {
                C06463_c.aPg();
                return;
            }
            Map map = (Map)C05125_db.iQ.fromJson(n08665_a.getContent(), new C06465_e().getType());
            bzX = C06463_c.x(map);
        });
    }

    private static Map<String, List<Vector3i>> x(Map<String, List<List<Integer>>> map) {
        C06466_f c06466_f = new C06466_f();
        for (Map.Entry<String, List<List<Integer>>> entry : map.entrySet()) {
            ArrayList<Vector3i> arrayList = new ArrayList<Vector3i>();
            for (List<Integer> list : entry.getValue()) {
                arrayList.add(new Vector3i(list.get(0).intValue(), list.get(1).intValue(), list.get(2).intValue()));
            }
            c06466_f.put(entry.getKey(), arrayList);
        }
        return c06466_f;
    }

    public static void aPg() {
        InputStream inputStream = C07072_x.getResourceAsStream(bzV);
        if (inputStream != null) {
            try (BufferedReader bufferedReader = C07072_x.j(inputStream);){
                Map map = (Map)C05125_db.iQ.fromJson((Reader)bufferedReader, new C06467_g().getType());
                bzX = C06463_c.x(map);
            }
            catch (Exception exception) {
                LOGGER.error("An error occurred while trying to load the mineshaft corpse file!", (Throwable)exception);
            }
        } else {
            LOGGER.error("Unable to load the mineshaft corpse file!");
        }
    }
}

