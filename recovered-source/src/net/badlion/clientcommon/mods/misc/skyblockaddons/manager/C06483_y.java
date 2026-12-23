/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import java.util.regex.Pattern;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04342_ann;
import net.badlion.a.C04600_asg;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.FishingData;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.DwarvenMinesData;

public class C06483_y {
    private static final Pattern bmX = Pattern.compile("\\D");

    public static void gW(String string) {
        C06483_y.gX(string);
        C06483_y.gZ(string);
        C06483_y.gY(string);
    }

    private static void gX(String string) {
        if (string.startsWith("GOOD CATCH!")) {
            FishingData.a a2 = C04600_asg.aRU().aRQ().a(C04083_ait.bhL.aOh());
            a2.fF(a2.aNZ() + 1);
            if (C04600_asg.bat()) {
                FishingData.a a3 = C04600_asg.aRU().fK(true).a(C04083_ait.bhL.aOh());
                a3.fF(a3.aNZ() + 1);
            }
        } else if (string.startsWith("GREAT CATCH!")) {
            FishingData.a a4 = C04600_asg.aRU().aRQ().a(C04083_ait.bhL.aOh());
            a4.fG(a4.aOa() + 1);
            if (C04600_asg.bat()) {
                FishingData.a a5 = C04600_asg.aRU().fK(true).a(C04083_ait.bhL.aOh());
                a5.fG(a5.aOa() + 1);
            }
        }
    }

    private static void gY(String string) {
        if (string.startsWith("RARE DROP!")) {
            DwarvenMinesData dwarvenMinesData = C04600_asg.aRU().aRS();
            if (string.contains("Sorrow")) {
                dwarvenMinesData.fL(dwarvenMinesData.aOM() + 1);
                if (C04600_asg.bat()) {
                    DwarvenMinesData dwarvenMinesData2 = C04600_asg.aRU().fM(true);
                    dwarvenMinesData2.fL(dwarvenMinesData2.aOM() + 1);
                }
            } else if (string.contains("Plasma")) {
                dwarvenMinesData.fM(dwarvenMinesData.aON() + 1);
                if (C04600_asg.bat()) {
                    DwarvenMinesData dwarvenMinesData3 = C04600_asg.aRU().fM(true);
                    dwarvenMinesData3.fM(dwarvenMinesData3.aON() + 1);
                }
            } else if (string.contains("Volta")) {
                dwarvenMinesData.fK(dwarvenMinesData.aOL() + 1);
                if (C04600_asg.bat()) {
                    DwarvenMinesData dwarvenMinesData4 = C04600_asg.aRU().fM(true);
                    dwarvenMinesData4.fK(dwarvenMinesData4.aOL() + 1);
                }
            } else if (string.contains("Bag of Cash")) {
                dwarvenMinesData.fO(dwarvenMinesData.aOP() + 1);
                if (C04600_asg.bat()) {
                    DwarvenMinesData dwarvenMinesData5 = C04600_asg.aRU().fM(true);
                    dwarvenMinesData5.fO(dwarvenMinesData5.aOP() + 1);
                }
            } else if (string.contains("Ghostly Boots")) {
                dwarvenMinesData.fN(dwarvenMinesData.aOO() + 1);
                if (C04600_asg.bat()) {
                    DwarvenMinesData dwarvenMinesData6 = C04600_asg.aRU().fM(true);
                    dwarvenMinesData6.fN(dwarvenMinesData6.aOO() + 1);
                }
            }
        }
    }

    private static void gZ(String string) {
        if (!(string.startsWith("You dug out") || string.startsWith("RARE DROP! You dug out") || string.startsWith("Danger! You dug out") || string.startsWith("Yikes! You dug out") || string.startsWith("Wow! You dug out") || string.startsWith("Uh oh! You dug out") || string.startsWith("Woah! You dug out") || string.startsWith("Oi! You dug out") || string.startsWith("Good Grief! You dug out"))) {
            return;
        }
        C04342_ann c04342_ann = C04600_asg.aRU().aRR();
        C04342_ann c04342_ann2 = C04600_asg.aRU().fL(true);
        if (string.contains("a Griffin Feather!")) {
            c04342_ann.fU(c04342_ann.aPC() + 1);
            if (C04600_asg.bat()) {
                c04342_ann2.fU(c04342_ann2.aPC() + 1);
            }
        } else if (string.contains("a Crown of Greed!")) {
            c04342_ann.fW(c04342_ann.aPD() + 1);
            if (C04600_asg.bat()) {
                c04342_ann2.fW(c04342_ann2.aPD() + 1);
            }
        } else if (string.contains("a Washed-up Souvenir!")) {
            c04342_ann.fX(c04342_ann.aPF() + 1);
            if (C04600_asg.bat()) {
                c04342_ann2.fX(c04342_ann2.aPF() + 1);
            }
        } else if (string.contains("a Minos Hunter!")) {
            c04342_ann.fY(c04342_ann.aPG() + 1);
            if (C04600_asg.bat()) {
                c04342_ann2.fY(c04342_ann2.aPG() + 1);
            }
        } else if (string.contains("Siamese Lynxes!")) {
            c04342_ann.fZ(c04342_ann.aPH() + 1);
            if (C04600_asg.bat()) {
                c04342_ann2.fZ(c04342_ann2.aPH() + 1);
            }
        } else if (string.contains("a Minotaur!")) {
            c04342_ann.ga(c04342_ann.aPI() + 1);
            if (C04600_asg.bat()) {
                c04342_ann2.ga(c04342_ann2.aPI() + 1);
            }
        } else if (string.contains("a Gaia Construct!")) {
            c04342_ann.fV(c04342_ann.aPE() + 1);
            if (C04600_asg.bat()) {
                c04342_ann2.fV(c04342_ann2.aPE() + 1);
            }
        } else if (string.contains("a Minos Champion!")) {
            c04342_ann.gb(c04342_ann.aPJ() + 1);
            if (C04600_asg.bat()) {
                c04342_ann2.gb(c04342_ann2.aPJ() + 1);
            }
        } else if (string.contains("a Minos Inquisitor!")) {
            c04342_ann.gc(c04342_ann.aPK() + 1);
            if (C04600_asg.bat()) {
                c04342_ann2.gc(c04342_ann2.aPK() + 1);
            }
        } else if (string.contains(" coins!")) {
            double d2 = Double.parseDouble(bmX.matcher(string).replaceAll(""));
            c04342_ann.S(c04342_ann.aPB() + d2);
            if (C04600_asg.bat()) {
                c04342_ann2.S(c04342_ann2.aPB() + d2);
            }
        }
    }
}

