/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.Collections;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02514_Wy;
import net.badlion.a.C02515_Wz;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04112_ajV;
import net.badlion.a.C04114_ajX;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05165_eO;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;

public abstract class C04418_apJ
extends C04112_ajV {
    private static final Pattern bMe = Pattern.compile("You have (?<time>\\w+)\u0444 left before the rift collapses!");
    private transient int bMf;
    private transient boolean bMg;

    protected C04418_apJ(String string, C04114_ajX c04114_ajX) {
        super(string, c04114_ajX);
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.CHAT_RECEIVED);
        super.init();
    }

    @Override
    protected boolean f(C04083_ait c04083_ait) {
        boolean bl;
        boolean bl2 = bl = this.aVh().isTrue() && C04617_asx.isInTheRift();
        if (!bl && this.bMg) {
            this.bMf = 0;
        }
        this.bMg = bl;
        return bl;
    }

    @Override
    public void setDisabled() {
        this.aVh().setValue(false);
        super.setDisabled();
    }

    @Override
    public void onEvent(Event event) {
        String string;
        Matcher matcher;
        if (this.bMf == 0 && event instanceof C05165_eO && (matcher = bMe.matcher(string = C02489_WZ.getTextWithoutFormattingCodes(((C05165_eO)event).kE().ajr()).trim())).matches()) {
            this.bMf = C04418_apJ.iZ(matcher.group("time"));
        }
        super.onEvent(event);
    }

    protected int aVf() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (c02374_UQ == null || c02599_Yd == null) {
            return 0;
        }
        C02515_Wz c02515_Wz = c02374_UQ.Zc();
        if (c02515_Wz == null) {
            return 0;
        }
        C02514_Wy c02514_Wy = c02515_Wz.dr(2);
        if (c02514_Wy == null) {
            return 0;
        }
        return c02515_Wz.a(c02374_UQ.getName(), c02514_Wy).getValue();
    }

    protected int aVg() {
        return this.bMf;
    }

    protected String gz(int n) {
        String string = "";
        int n2 = n / 3600;
        boolean bl = n2 > 0;
        int n3 = n % 3600 / 60;
        boolean bl2 = n3 > 0;
        int n4 = n % 60;
        String string2 = "";
        if (bl) {
            string2 = string2 + "%02dh";
        }
        if (bl2) {
            string2 = string2 + "%02dm";
        }
        string2 = string2 + "%02ds";
        string = bl ? String.format(string2, n2, n3, n4) : String.format(string2, n3, n4);
        return string;
    }

    private static int iZ(String string) {
        String[] stringArray = string.split("[hms]");
        Collections.reverse(Arrays.asList(stringArray));
        int n = 1;
        int n2 = 0;
        for (String string2 : stringArray) {
            try {
                n2 += Integer.parseInt(string2) * n;
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
            n *= 60;
        }
        return n2;
    }

    public abstract MutableBoolean aVh();

    @Override
    public String aDQ() {
        return C01883_LC.b("Rift Timer Bar", new Object[0]);
    }
}

