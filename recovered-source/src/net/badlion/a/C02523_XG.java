/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public class C02523_XG {
    public static final C02523_XG[] aOm = new C02523_XG[64];
    public static final C02523_XG aOn = new C02523_XG(0, 0);
    public static final C02523_XG aOo = new C02523_XG(1, 8368696);
    public static final C02523_XG aOp = new C02523_XG(2, 16247203);
    public static final C02523_XG aOq = new C02523_XG(3, 0xC7C7C7);
    public static final C02523_XG aOr = new C02523_XG(4, 0xFF0000);
    public static final C02523_XG aOs = new C02523_XG(5, 0xA0A0FF);
    public static final C02523_XG aOt = new C02523_XG(6, 0xA7A7A7);
    public static final C02523_XG aOu = new C02523_XG(7, 31744);
    public static final C02523_XG aOv = new C02523_XG(8, 0xFFFFFF);
    public static final C02523_XG aOw = new C02523_XG(9, 10791096);
    public static final C02523_XG aOx = new C02523_XG(10, 9923917);
    public static final C02523_XG aOy = new C02523_XG(11, 0x707070);
    public static final C02523_XG aOz = new C02523_XG(12, 0x4040FF);
    public static final C02523_XG aOA = new C02523_XG(13, 9402184);
    public static final C02523_XG aOB = new C02523_XG(14, 0xFFFCF5);
    public static final C02523_XG aOC = new C02523_XG(15, 14188339);
    public static final C02523_XG aOD = new C02523_XG(16, 11685080);
    public static final C02523_XG aOE = new C02523_XG(17, 6724056);
    public static final C02523_XG aOF = new C02523_XG(18, 0xE5E533);
    public static final C02523_XG aOG = new C02523_XG(19, 8375321);
    public static final C02523_XG aOH = new C02523_XG(20, 15892389);
    public static final C02523_XG aOI = new C02523_XG(21, 0x4C4C4C);
    public static final C02523_XG aOJ = new C02523_XG(22, 0x999999);
    public static final C02523_XG aOK = new C02523_XG(23, 5013401);
    public static final C02523_XG aOL = new C02523_XG(24, 8339378);
    public static final C02523_XG aOM = new C02523_XG(25, 3361970);
    public static final C02523_XG aON = new C02523_XG(26, 6704179);
    public static final C02523_XG aOO = new C02523_XG(27, 6717235);
    public static final C02523_XG aOP = new C02523_XG(28, 0x993333);
    public static final C02523_XG aOQ = new C02523_XG(29, 0x191919);
    public static final C02523_XG aOR = new C02523_XG(30, 16445005);
    public static final C02523_XG aOS = new C02523_XG(31, 6085589);
    public static final C02523_XG aOT = new C02523_XG(32, 4882687);
    public static final C02523_XG aOU = new C02523_XG(33, 55610);
    public static final C02523_XG aOV = new C02523_XG(34, 8476209);
    public static final C02523_XG aOW = new C02523_XG(35, 0x700200);
    public static final C02523_XG aOX = new C02523_XG(36, 13742497);
    public static final C02523_XG aOY = new C02523_XG(37, 10441252);
    public static final C02523_XG aOZ = new C02523_XG(38, 9787244);
    public static final C02523_XG aPa = new C02523_XG(39, 7367818);
    public static final C02523_XG aPb = new C02523_XG(40, 12223780);
    public static final C02523_XG aPc = new C02523_XG(41, 6780213);
    public static final C02523_XG aPd = new C02523_XG(42, 10505550);
    public static final C02523_XG aPe = new C02523_XG(43, 0x392923);
    public static final C02523_XG aPf = new C02523_XG(44, 8874850);
    public static final C02523_XG aPg = new C02523_XG(45, 0x575C5C);
    public static final C02523_XG aPh = new C02523_XG(46, 8014168);
    public static final C02523_XG aPi = new C02523_XG(47, 4996700);
    public static final C02523_XG aPj = new C02523_XG(48, 4993571);
    public static final C02523_XG aPk = new C02523_XG(49, 5001770);
    public static final C02523_XG aPl = new C02523_XG(50, 9321518);
    public static final C02523_XG aPm = new C02523_XG(51, 2430480);
    public static final C02523_XG aPn = new C02523_XG(52, 12398641);
    public static final C02523_XG aPo = new C02523_XG(53, 9715553);
    public static final C02523_XG aPp = new C02523_XG(54, 6035741);
    public static final C02523_XG aPq = new C02523_XG(55, 1474182);
    public static final C02523_XG aPr = new C02523_XG(56, 3837580);
    public static final C02523_XG aPs = new C02523_XG(57, 5647422);
    public static final C02523_XG aPt = new C02523_XG(58, 1356933);
    public static final C02523_XG aPu = new C02523_XG(59, 0x646464);
    public static final C02523_XG aPv = new C02523_XG(60, 14200723);
    public static final C02523_XG aPw = new C02523_XG(61, 8365974);
    public final int aPx;
    public final int colorIndex;

    private C02523_XG(int n, int n2) {
        if (n < 0 || n > 63) {
            throw new IndexOutOfBoundsException("Map colour ID must be between 0 and 63 (inclusive)");
        }
        this.colorIndex = n;
        this.aPx = n2;
        C02523_XG.aOm[n] = this;
    }

    public int dT(int n) {
        int n2 = 220;
        if (n == 3) {
            n2 = 135;
        }
        if (n == 2) {
            n2 = 255;
        }
        if (n == 1) {
            n2 = 220;
        }
        if (n == 0) {
            n2 = 180;
        }
        int n3 = (this.aPx >> 16 & 0xFF) * n2 / 255;
        int n4 = (this.aPx >> 8 & 0xFF) * n2 / 255;
        int n5 = (this.aPx & 0xFF) * n2 / 255;
        return 0xFF000000 | n3 << 16 | n4 << 8 | n5;
    }
}

