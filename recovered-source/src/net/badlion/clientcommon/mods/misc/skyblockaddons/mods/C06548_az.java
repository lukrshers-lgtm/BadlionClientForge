/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02564_Xv;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04569_asB;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06513_aA;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06514_aB;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C07068_t;
import net.badlion.clientcommon.util.C07072_x;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C06548_az
extends C02615_Yt {
    private static final String bLB = "https://assets.badlion.net/mods/skyblock-trivia.json";
    private static final String bLC = "blc/skyblock/trivia.json";
    private static final Logger LOGGER = LogManager.getLogger(C06548_az.class);
    private transient Map<String, List<String>> bLD = new HashMap<String, List<String>>();
    private transient boolean bLE = false;
    private transient boolean bLF = false;
    private transient List<String> bLG = new ArrayList<String>();
    private transient String bLH;

    public C06548_az() {
        super("Trivia Asker Solver", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
    }

    @Override
    public void init() {
        this.aVb();
        super.init();
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.enableTriviaAskerSolver.isTrue() && C04617_asx.isInDungeon();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.enableTriviaAskerSolver.setValue(false);
        super.setDisabled();
    }

    @Override
    public C02615_Yt getParentMod() {
        return C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
    }

    public void A(C02555_Xm c02555_Xm) {
        if (this.bLD == null) {
            return;
        }
        String string = C02489_WZ.getTextWithoutFormattingCodes(c02555_Xm.ajp());
        if (this.bLE && (string.endsWith("answered the final question correctly!") || string.endsWith("chose the wrong answer! I shall never forget this moment of misrememberance."))) {
            this.cleanup();
            return;
        }
        if (!this.bLE) {
            if (string.toLowerCase(Locale.ROOT).contains("[STATUE] Oruo the Omniscient".toLowerCase(Locale.ROOT))) {
                this.bLE = true;
            }
        } else {
            Pair<Boolean, String> pair;
            if (string.trim().contains("Question #")) {
                this.bLF = true;
                this.bLH = null;
                return;
            }
            if (this.bLH == null && this.bLF && (pair = this.iV(string)).getA().booleanValue()) {
                this.bLH = pair.getB();
                this.bLG = this.bLH.equalsIgnoreCase("What SkyBlock year is it?") ? Collections.singletonList("Year " + C04569_asB.baU()) : this.iW(this.bLH);
            }
        }
    }

    public Pair<Boolean, String> iV(String string) {
        string = string.trim();
        for (Map.Entry<String, List<String>> entry : this.bLD.entrySet()) {
            if (!string.contains(entry.getKey())) continue;
            return Pair.of(true, string);
        }
        return Pair.of(false, null);
    }

    public List<String> aUZ() {
        if (this.bLG != null) {
            return this.bLG;
        }
        return this.iW(this.bLH);
    }

    public List<String> iW(String string) {
        if (string == null) {
            return null;
        }
        string = string.trim();
        Map.Entry<String, List<String>> entry = null;
        for (Map.Entry<String, List<String>> entry2 : this.bLD.entrySet()) {
            if (!entry2.getKey().equalsIgnoreCase(string)) continue;
            entry = entry2;
            break;
        }
        if (entry == null) {
            return null;
        }
        return (List)entry.getValue();
    }

    public boolean aVa() {
        return this.bLE && this.bLF && this.isEnabled();
    }

    public String o(String string, boolean bl) {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        char c2 = bl ? c04083_ait.triviaChatHighlightColor.getCode() : c04083_ait.triviaHoloHighlightColor.getCode();
        String string2 = string;
        for (String string3 : this.bLG) {
            int n;
            if (!string.contains(string3) || (n = string.indexOf(string3)) == -1) continue;
            String string4 = string.substring(0, n);
            String string5 = C02489_WZ.getLastColors(string4);
            string2 = string4 + "\u00a7r\u00a7" + c2 + string2.substring(n, n + string3.length()) + "\u00a7r" + string5 + string2.substring(n + string3.length());
        }
        return string2;
    }

    public C02555_Xm a(C02555_Xm c02555_Xm, boolean bl) {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        C02489_WZ c02489_WZ = bl ? c04083_ait.triviaChatHighlightColor : c04083_ait.triviaHoloHighlightColor;
        c02555_Xm = c02555_Xm.ajv();
        c02555_Xm = this.a(null, c02555_Xm, c02489_WZ);
        return c02555_Xm;
    }

    private C02555_Xm a(C02555_Xm c02555_Xm, C02555_Xm c02555_Xm2, C02489_WZ c02489_WZ) {
        List<C02555_Xm> list;
        ArrayList<C02555_Xm> arrayList = new ArrayList<C02555_Xm>(c02555_Xm2.ajs());
        ListIterator<C02555_Xm> listIterator = arrayList.listIterator();
        while (listIterator.hasNext()) {
            list = this.b(c02555_Xm2, (C02555_Xm)listIterator.next(), c02489_WZ);
            listIterator.remove();
            for (C02555_Xm c02555_Xm3 : list) {
                listIterator.add(c02555_Xm3);
            }
        }
        c02555_Xm2.ajt();
        for (C02555_Xm c02555_Xm4 : arrayList) {
            c02555_Xm2.s(c02555_Xm4);
        }
        list = this.c(c02555_Xm, c02555_Xm2, c02489_WZ);
        if (list != null) {
            C02555_Xm c02555_Xm5 = C06942_ab.bBb();
            for (C02555_Xm c02555_Xm6 : list) {
                c02555_Xm5.s(c02555_Xm6);
            }
            return c02555_Xm5;
        }
        return c02555_Xm2;
    }

    private List<C02555_Xm> b(C02555_Xm c02555_Xm, C02555_Xm c02555_Xm2, C02489_WZ c02489_WZ) {
        List<C02555_Xm> list = this.c(c02555_Xm, c02555_Xm2, c02489_WZ);
        if (list != null) {
            return list;
        }
        return Collections.singletonList(this.a(c02555_Xm, c02555_Xm2, c02489_WZ));
    }

    private List<C02555_Xm> c(C02555_Xm c02555_Xm, C02555_Xm c02555_Xm2, C02489_WZ c02489_WZ) {
        String string = c02555_Xm2.getString();
        for (String string2 : this.bLG) {
            int n = string.indexOf(string2);
            if (n == -1) continue;
            C02564_Xv c02564_Xv = c02555_Xm == null ? null : c02555_Xm.ajx();
            C02564_Xv c02564_Xv2 = c02555_Xm2.ajx();
            C02555_Xm c02555_Xm3 = C06942_ab.mp(string.substring(0, n));
            c02555_Xm3.c(c02564_Xv2.ajL().d(c02564_Xv));
            C02555_Xm c02555_Xm4 = C06942_ab.mp(string2);
            c02555_Xm4.c(c02555_Xm4.ajx().f(c02489_WZ));
            C02555_Xm c02555_Xm5 = C06942_ab.mp(string.substring(n + string2.length()));
            c02555_Xm5.c(c02564_Xv2.ajL().d(c02564_Xv));
            return Arrays.asList(c02555_Xm3, c02555_Xm4, c02555_Xm5);
        }
        return null;
    }

    private void aVb() {
        C07068_t.c(bLB, n08665_a -> {
            if (!n08665_a.isSuccess()) {
                this.aVc();
                LOGGER.error("An error occurred while trying to load the trivia answers file!");
                return;
            }
            try {
                this.bLD = (Map)C05125_db.iQ.fromJson(n08665_a.getContent(), new C06513_aA(this).getType());
            }
            catch (Exception exception) {
                LOGGER.error("Failed to parse trivia answers", (Throwable)exception);
            }
        });
    }

    private void aVc() {
        try (InputStream inputStream = C07072_x.getResourceAsStream(bLC);){
            if (inputStream == null) {
                LOGGER.error("Failed to load fallback trivia answers file!");
                return;
            }
            try (BufferedReader bufferedReader = C07072_x.j(inputStream);){
                this.bLD = (Map)C05125_db.iQ.fromJson((Reader)bufferedReader, new C06514_aB(this).getType());
            }
        }
        catch (Exception exception) {
            LOGGER.error("Failed to parse trivia answers", (Throwable)exception);
        }
    }

    private void cleanup() {
        this.bLH = null;
        this.bLF = false;
        this.bLE = false;
    }
}

