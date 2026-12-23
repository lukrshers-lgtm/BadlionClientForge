/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.Reader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04356_aoA;
import net.badlion.a.C04358_aoC;
import net.badlion.a.C04574_asG;
import net.badlion.a.C05125_db;
import net.badlion.a.C05165_eO;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06479_u;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.C06452_c;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.FishingData;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C04357_aoB
extends C04054_aiQ {
    private static final Logger LOGGER = LogManager.getLogger(C04357_aoB.class);
    private static final String bEq = "blc/skyblock/seaCreatures2.json";
    private final Set<String> bEr = new HashSet<String>();
    private final Set<String> bEs = new HashSet<String>();
    private final List<C04356_aoA> bEt = new ArrayList<C04356_aoA>();

    public void aRC() {
        InputStream inputStream = C07072_x.getResourceAsStream(bEq);
        if (inputStream != null) {
            try (BufferedReader bufferedReader = C07072_x.j(inputStream);){
                Map map = (Map)C05125_db.iR.fromJson((Reader)bufferedReader, new C04358_aoC(this).getType());
                for (Map.Entry object : map.entrySet()) {
                    FishingData.Event event = (FishingData.Event)((Object)object.getKey());
                    for (Map.Entry entry : ((Map)object.getValue()).entrySet()) {
                        ((C04356_aoA)entry.getValue()).setId((String)entry.getKey());
                        this.bEt.add((C04356_aoA)entry.getValue());
                        event.getSeaCreatures().add((C04356_aoA)entry.getValue());
                    }
                }
                for (C04356_aoA c04356_aoA : this.bEt) {
                    this.bEr.add(c04356_aoA.aRB());
                    if (c04356_aoA.getRarity() != C04574_asG.LEGENDARY) continue;
                    this.bEs.add(c04356_aoA.aRB());
                }
            }
            catch (Exception exception) {
                LOGGER.error("An error occurred while trying to load the sea creatures file!", (Throwable)exception);
            }
        } else {
            LOGGER.error("Unable to load the sea creatures file!");
        }
    }

    public C04356_aoA ip(String string) {
        return this.bEt.stream().filter(c04356_aoA -> c04356_aoA.aRB().equalsIgnoreCase(string)).findFirst().orElse(null);
    }

    @C04045_aiH
    private void f(C05165_eO c05165_eO) {
        String string = c05165_eO.kE().ajp();
        if (this.bEr.contains(string)) {
            C04356_aoA c04356_aoA;
            C06452_c.N07904_a n07904_a;
            ++C04083_ait.bhr.aFf().seaCreaturesKilled;
            C04083_ait.bhr.save();
            if (C04054_aiQ.getSkyblockAddons().legendarySeaCreatureWarning.isTrue() && this.bEs.contains(string)) {
                C05125_db.minecraft.UQ().b("random.orb", 1.0f, 0.5f);
                C04083_ait.bhb.a(C06479_u.N07948_a.LEGENDARY_SEA_CREATURE_WARNING, System.currentTimeMillis());
            }
            if ((n07904_a = C04083_ait.bhL.aOi()) != null) {
                n07904_a.fI(n07904_a.aOo() + 1);
            }
            if ((c04356_aoA = this.ip(string)) != null) {
                C04083_ait.bhL.c(c04356_aoA);
            }
        }
    }
}

