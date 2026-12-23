/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.DataOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.zip.Deflater;
import net.badlion.a.C04927_ayp;
import net.badlion.a.C04929_ayr;
import net.badlion.a.C04931_ayt;

public class C04930_ays {
    private static final String[] cnG = new String[]{"Waypoint", "Unnamed group", "mc.hypixel.net", "SKYBLOCK", "Singleplayer", "Multiplayer", "Supplies", "Build Ballista", "Fuel Ballista", "Killed", "P5", "BLOOD_OPEN", "BLOOD_CLEAR", "F1_BONZO_1_KILLED", "F1_BONZO_2_KILLED", "F2_SCARF_FREED", "F2_SCARF_KILLED", "F3_BOSS_ENTERED", "F3_PROFESSOR_FREED", "F3_PROFESSOR_1_KILLED", "F3_PROFESSOR_2_KILLED", "F4_THORN_ENTERED", "F4_THORN_KILLED", "F5_LIVID_ENTERED", "F5_LIVID_KILLED", "F6_ENTRY", "F6_TERRACOTTA", "F6_GIANTS", "F6_SADAN", "F7_ENTRY", "F7_PHASE1", "F7_PHASE2", "F7_PHASE3", "F7_PHASE4", "F7_PHASE5"};
    public static String cnH = String.join((CharSequence)"", cnG);
    private String string = "";

    public void a(DataOutputStream dataOutputStream, C04929_ayr c04929_ayr) {
        int n;
        C04931_ayt.push("RawStringData");
        C04931_ayt.log("//Writing strings rawlen: " + this.string.length());
        C04931_ayt.log("//Raw: " + this.string);
        Deflater deflater = new Deflater(8);
        deflater.setInput(this.string.getBytes(StandardCharsets.UTF_8));
        deflater.finish();
        byte[] byArray = new byte[1024];
        byte[] byArray2 = new byte[]{};
        do {
            n = deflater.deflate(byArray, 0, byArray.length, 0);
            byArray2 = Arrays.copyOf(byArray2, byArray2.length + n);
            System.arraycopy(byArray, 0, byArray2, byArray2.length - n, n);
        } while (n >= byArray.length);
        deflater.end();
        C04931_ayt.log("//Strings compressed length: " + byArray2.length);
        boolean bl = byArray2.length < this.string.length();
        C04931_ayt.comment("whether strings stored are compressed");
        c04929_ayr.gN(bl);
        if (bl) {
            C04931_ayt.comment("data length");
            C04931_ayt.hx(32);
            C04931_ayt.log("Int(" + byArray2.length + ")");
            dataOutputStream.writeInt(byArray2.length);
            C04931_ayt.comment("raw data");
            C04931_ayt.hx(byArray2.length * 8);
            C04931_ayt.log("Bytes");
            dataOutputStream.write(byArray2);
        } else {
            C04931_ayt.comment("data length");
            C04931_ayt.hx(32);
            C04931_ayt.log("Int(" + this.string.length() + ")");
            dataOutputStream.writeInt(this.string.length());
            C04931_ayt.comment("raw data");
            C04931_ayt.hx(this.string.length() * 8);
            C04931_ayt.log("Bytes");
            dataOutputStream.write(this.string.getBytes(StandardCharsets.UTF_8));
        }
        C04931_ayt.pop();
    }

    public void a(String string, C04927_ayp c04927_ayp) {
        int n = cnH.indexOf(string);
        C04931_ayt.comment("whether string is in specialStrings");
        c04927_ayp.gL(n != -1);
        if (n == -1 && (n = this.string.indexOf(string)) == -1) {
            n = this.string.length();
            String string2 = string;
            for (int i = 1; i < string.length(); ++i) {
                String string3 = string.substring(0, string.length() - i);
                if (!this.string.endsWith(string3)) continue;
                string2 = string.substring(string.length() - i);
                n = this.string.length() - string3.length();
                System.out.println(this.string);
                System.out.println(string3 + " | " + i + " | " + string + " " + string2);
                break;
            }
            this.string = this.string + string2;
        }
        int n2 = string.length();
        C04931_ayt.comment("String start index");
        c04927_ayp.ar(n);
        C04931_ayt.comment("String length");
        c04927_ayp.ar(n2);
    }
}

