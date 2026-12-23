/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C04202_alF;
import net.badlion.a.C04209_alM;

public class C04197_alA {
    public static final int bvp = 30;
    public static final int bvq = 66;
    public static final int bvr = 82;
    public static final int bvs = 18;
    public static final int bvt = 62;
    public static final int bvu = 74;
    public static final int bvv = 85;
    public static final int bvw = 63;
    public static final int bvx = 119;
    private static final Integer bvy = 34;
    public static final int bvz = 30;
    public static final int bvA = 66;
    public static final int bvB = 82;
    public static final int bvC = 18;
    public static final int bvD = 62;
    public static final int bvE = 74;
    public static final int bvF = 85;
    private static final int bvG = 63;
    private static final int bvH = 119;
    public static final Map<Integer, C04209_alM> bvI = new HashMap<Integer, C04209_alM>();
    public static final Map<Integer, C04202_alF> bvJ = new HashMap<Integer, C04202_alF>();

    static {
        bvI.put(30, C04209_alM.SPAWN);
        bvI.put(66, C04209_alM.PUZZLE);
        bvI.put(82, C04209_alM.FAIRY);
        bvI.put(18, C04209_alM.BLOOD);
        bvI.put(62, C04209_alM.TRAP);
        bvI.put(74, C04209_alM.MINIBOSS);
        bvI.put(85, C04209_alM.UNKNOWN);
        bvI.put(63, C04209_alM.NORMAL);
        bvI.put(119, C04209_alM.WITHER);
        bvJ.put(bvy, C04202_alF.CLEARED);
        bvJ.put(30, C04202_alF.COMPLETED);
        bvJ.put(18, C04202_alF.FAILED);
        bvJ.put(119, C04202_alF.ADJACENT);
    }
}

