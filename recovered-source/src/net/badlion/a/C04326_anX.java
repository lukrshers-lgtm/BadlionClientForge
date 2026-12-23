/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector3i
 */
package net.badlion.a;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.Reader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04170_aka;
import net.badlion.a.C04175_akf;
import net.badlion.a.C04327_anY;
import net.badlion.a.C05125_db;
import net.badlion.a.C05228_fY;
import net.badlion.a.C05244_fo;
import net.badlion.clientcommon.util.C07034_ci;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3i;

public class C04326_anX
extends C04054_aiQ {
    private static final String bCO = "blc/skyblock/rift/buttonlocations.json";
    private static final Logger LOGGER = LogManager.getLogger(C04326_anX.class);
    private static final C02797_aCO bqL = new C02797_aCO(-65536);
    private static final C02797_aCO bCP = new C02797_aCO(1694433280);
    private final List<Vector3i> buttons = new ArrayList<Vector3i>();
    private final Set<Vector3i> bCQ = new HashSet<Vector3i>();
    private boolean bCR = false;
    @C04045_aiH
    private final C04170_aka.N05315_a bCS = new C04170_aka.N05315_a().aHX().b(Pattern.compile("You have hit \\d{1,2}/56 of the wooden buttons!")).a((c04171_akb, matcher) -> this.aQV());
    @C04045_aiH
    private final C04170_aka.N05315_a bCT = new C04170_aka.N05315_a().aHX().a(C04175_akf.EQUALS, "You've hit all 56 wooden buttons!").a((c04171_akb, matcher) -> this.aQV());

    public C04326_anX() {
        InputStream inputStream = C07072_x.getResourceAsStream(bCO);
        if (inputStream != null) {
            try (BufferedReader bufferedReader = C07072_x.j(inputStream);){
                List list = (List)C05125_db.iQ.fromJson((Reader)bufferedReader, new C04327_anY(this).getType());
                for (int[] nArray : list) {
                    this.buttons.add(new Vector3i(nArray[0], nArray[1], nArray[2]));
                }
            }
            catch (Exception exception) {
                LOGGER.error("An error occurred while trying to load the buttons enigma file!", (Throwable)exception);
            }
        } else {
            LOGGER.error("Unable to load the buttons enigma file!");
        }
    }

    @C04045_aiH
    private void e(C05228_fY c05228_fY) {
        float f2 = c05228_fY.lY();
        if (!this.bCR) {
            return;
        }
        C04083_ait c04083_ait = C04054_aiQ.getSkyblockAddons();
        if (c04083_ait.riftButtonsHelper.isFalse()) {
            return;
        }
        for (Vector3i vector3i : this.buttons) {
            if (this.bCQ.contains(vector3i)) continue;
            C07034_ci.a((double)vector3i.x, (double)vector3i.y, (double)vector3i.z, 1.0, 1.0, 1.0, bCP, true, 1.0f, true, f2);
            C07034_ci.a((double)vector3i.x, (double)vector3i.y, (double)vector3i.z, 1.0, 1.0, 1.0, bqL, false, 3.0f, false, f2);
        }
    }

    private void aQV() {
        this.bCR = true;
        C05125_db.jp.b(() -> {
            C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
            if (c02599_Yd == null) {
                return;
            }
            for (Vector3i vector3i : this.buttons) {
                if (this.bCQ.contains(vector3i) || !c02599_Yd.k(C05125_db.minecraft.Vs().T(vector3i.x, vector3i.y, vector3i.z)).amc()) continue;
                this.bCQ.add(vector3i);
            }
        }, 100L);
    }

    public void B(C02554_Xl c02554_Xl) {
        if (c02554_Xl == null) {
            return;
        }
        Vector3i vector3i = new Vector3i(c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ());
        if (this.buttons.contains(vector3i)) {
            this.bCQ.add(vector3i);
        }
    }

    @C04045_aiH
    private void b(C05244_fo c05244_fo) {
        if (c05244_fo.lb()) {
            this.bCQ.clear();
            this.bCR = false;
        }
    }
}

