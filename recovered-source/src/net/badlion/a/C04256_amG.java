/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02437_Va;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04255_amF;
import net.badlion.a.C04257_amH;
import net.badlion.a.C04259_amJ;
import net.badlion.a.C04260_amK;
import net.badlion.a.C05125_db;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05240_fk;
import net.badlion.a.C05244_fo;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06431_C;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C04256_amG
extends C04054_aiQ {
    private static final Logger LOGGER = LogManager.getLogger(C04256_amG.class);
    private static final Pattern byi = Pattern.compile("^^\\s+\\+(?<amount>[\\d,]+) Copper");
    private static final Pattern byj = Pattern.compile("^\\s+\\+(?<amount>[\\d,]+) Garden Experience");
    private static final Pattern byk = Pattern.compile("^\\s+(?<itemName>.+?)( x(?<amount>[\\d,]+))?");
    private static final int byl = 29;
    private static final int bym = 13;
    private final C04259_amJ byn = new C04259_amJ();
    private final C04255_amF byo = new C04255_amF();
    private N05410_a byp = null;

    @C04045_aiH
    private void e(C05223_fT c05223_fT) {
        if (C05125_db.minecraft.UT() == null) {
            this.byp = null;
            return;
        }
        if (this.byn.isEnabled() || this.byo.isEnabled()) {
            if (this.aNF() && this.byp == null) {
                this.aNE();
            }
            this.byo.KO();
        }
    }

    @C04045_aiH
    private void b(C05240_fk c05240_fk) {
        if (!this.byo.isEnabled() || !this.aNF() || c05240_fk.kS() == null) {
            return;
        }
        this.byo.b(c05240_fk);
    }

    @C04045_aiH
    public void e(C05244_fo c05244_fo) {
        if (!c05244_fo.lb()) {
            return;
        }
        this.byp = null;
    }

    public void c(C02444_Vh c02444_Vh, List<String> list) {
        if (c02444_Vh.isEmpty() || !c02444_Vh.aaH() || !C02489_WZ.getTextWithoutFormattingCodes(c02444_Vh.getDisplayName()).trim().startsWith("Accept Offer")) {
            return;
        }
        if (!this.aNF() || this.byp == null || this.byp.aNJ().isEmpty()) {
            return;
        }
        if (this.byn.isEnabled()) {
            this.byn.a(this.byp, list);
        }
        if (this.byo.isEnabled()) {
            this.byo.ai(list);
        }
    }

    private void aNE() {
        ArrayList<C04260_amK> arrayList = new ArrayList<C04260_amK>();
        int n = 0;
        int n2 = 0;
        C02437_Va c02437_Va = (C02437_Va)C05125_db.minecraft.UQ().Zi();
        C02444_Vh c02444_Vh = c02437_Va.cJ(29);
        List<String> list = c02444_Vh.dB(false);
        for (int i = 2; i < list.size(); ++i) {
            String string = C02489_WZ.getTextWithoutFormattingCodes(list.get(i));
            try {
                Matcher matcher = byj.matcher(string);
                if (matcher.matches() && matcher.group("amount") != null) {
                    n = Integer.parseInt(matcher.group("amount"));
                }
                if ((matcher = byi.matcher(string)).matches() && matcher.group("amount") != null) {
                    n2 = Integer.parseInt(matcher.group("amount"));
                }
                if (!(matcher = byk.matcher(string)).matches() || matcher.group("itemName") == null) continue;
                int n3 = 1;
                if (matcher.group("amount") != null) {
                    n3 = Integer.parseInt(matcher.group("amount"));
                }
                arrayList.add(new C04260_amK(matcher.group("itemName"), n3));
                continue;
            }
            catch (Exception exception) {
                LOGGER.error("error while trying to get visitor's offer data " + exception.getMessage());
                n2 = -1;
                n = -1;
            }
        }
        this.byp = new N05410_a(arrayList, n, n2, null);
    }

    public boolean aNF() {
        if (!this.byo.isEnabled() && !this.byn.isEnabled()) {
            return false;
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return false;
        }
        if (!(c02374_UQ.Zi() instanceof C02437_Va)) {
            return false;
        }
        C02437_Va c02437_Va = (C02437_Va)c02374_UQ.Zi();
        if (c02437_Va.ZR() == null) {
            return false;
        }
        String string = C02489_WZ.getTextWithoutFormattingCodes(c02437_Va.ZR());
        C02444_Vh c02444_Vh = c02437_Va.cJ(13);
        if (c02444_Vh.isEmpty() || !c02444_Vh.aaH() || !C02489_WZ.getTextWithoutFormattingCodes(c02444_Vh.getDisplayName()).trim().startsWith(string)) {
            return false;
        }
        C02444_Vh c02444_Vh2 = c02437_Va.cJ(29);
        return !c02444_Vh2.isEmpty() && c02444_Vh2.aaH() && C02489_WZ.getTextWithoutFormattingCodes(c02444_Vh2.getDisplayName()).trim().startsWith("Accept Offer");
    }

    public N05410_a aNG() {
        return this.byp;
    }

    public static class N05410_a {
        private final List<C04260_amK> byq;
        private final int byr;
        private final int bys;
        private int byt = 0;

        private N05410_a(List<C04260_amK> list, int n, int n2) {
            this.byq = list;
            this.byr = n;
            this.bys = n2;
            this.aNH();
        }

        private void aNH() {
            int n = 0;
            for (C04260_amK c04260_amK : this.byq) {
                String string = c04260_amK.getName();
                string = string.toUpperCase(Locale.ROOT).replace(" ", "_");
                C06431_C.N07862_a n07862_a = C04083_ait.bhy.aGl().get(string);
                if (n07862_a == null) continue;
                n = (int)((double)n + n07862_a.average * (double)c04260_amK.getCount());
            }
            this.byt = n;
        }

        public int aNI() {
            return this.byt;
        }

        public List<C04260_amK> aNJ() {
            return this.byq;
        }

        public int aNK() {
            return this.byr;
        }

        public int aNL() {
            return this.bys;
        }

        /* synthetic */ N05410_a(List list, int n, int n2, C04257_amH c04257_amH) {
            this(list, n, n2);
        }
    }
}

