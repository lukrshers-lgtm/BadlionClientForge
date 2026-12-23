/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public enum C04743_avQ {
    DANDELION(-919294, 37, 0),
    POPPY(-588017, 38, 0),
    BLUE_ORCHID(-14045445, 38, 1),
    ALLIUM(-4692485, 38, 2),
    HOUSTONIA(-855396, 38, 3),
    AZURE_BLUET(-855396),
    RED_TULIP(-588017, 38, 4),
    ORANGE_TULIP(-2198753, 38, 5),
    WHITE_TULIP(-1, 38, 6),
    PINK_TULIP(-1392918, 38, 7),
    OXEYE_DAISY(-2236963, 38, 8),
    CORNFLOWER(-12162325),
    LILY_OF_THE_VALLEY(-1579033),
    WITHER_ROSE(-15068400),
    SUNFLOWER(-924636, 175, 0),
    SYRINGA(-6326108, 175, 1),
    LILAC(-6326108),
    ROSE(-588017, 175, 4),
    ROSE_BUSH(-588017),
    PAEONIA(-1720841, 175, 5),
    PEONY(-1720841);

    private final int flowerColor;
    private final int legacyBlockId;
    private final int legacyBlockMeta;

    private C04743_avQ() {
        this(-1);
    }

    private C04743_avQ(int n2) {
        this(n2, -1, -1);
    }

    private C04743_avQ(int n2, int n3, int n4) {
        this.flowerColor = n2;
        this.legacyBlockId = n3;
        this.legacyBlockMeta = n4;
    }

    public int getFlowerColor() {
        return this.flowerColor;
    }

    public static C04743_avQ getFlowerByMeta(int n, int n2) {
        for (C04743_avQ c04743_avQ : C04743_avQ.values()) {
            if (n != c04743_avQ.legacyBlockId || n2 != c04743_avQ.legacyBlockMeta) continue;
            return c04743_avQ;
        }
        return null;
    }
}

