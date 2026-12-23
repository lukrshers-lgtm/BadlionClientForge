/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02474_WK;
import net.badlion.a.C04181_akl;
import net.badlion.a.C04268_amS;
import net.badlion.a.C05125_db;

public enum C04180_akk {
    FREE(0, null),
    THREE(1, new int[]{1, 1, 1, 0, 0, 0, 0, 0, 0}),
    FIVE(2, new int[]{1, 1, 1, 1, 1, 0, 0, 0, 0}),
    SIX(3, new int[]{1, 1, 1, 1, 1, 1, 0, 0, 0});

    public static final C02474_WK ICONS;
    public static final String CRAFTING_TABLE_DISPLAY_NAME = "Craft Item";
    public static final int CRAFTING_RESULT_INDEX = 24;
    public static final List<Integer> CRAFTING_GRID_SLOTS;
    private final int index;
    private final int[] pattern;

    private C04180_akk(int n2, int[] nArray) {
        this.index = n2;
        this.pattern = nArray;
    }

    public int getIndex() {
        return this.index;
    }

    public int[] getPattern() {
        return this.pattern;
    }

    public boolean isSlotInPattern(int n) {
        return n >= 0 && n <= 8 && this.pattern[n] == 1;
    }

    public C04181_akl checkAgainstGrid(C02444_Vh[] c02444_VhArray) {
        if (c02444_VhArray == null || c02444_VhArray.length < 9) {
            throw new IllegalArgumentException("grid cannot be null or smaller than 9.");
        }
        boolean bl = true;
        boolean bl2 = true;
        int n = 0;
        HashMap<String, C04268_amS> hashMap = new HashMap<String, C04268_amS>();
        for (int i = 0; i < this.pattern.length; ++i) {
            C02444_Vh c02444_Vh = c02444_VhArray[i];
            boolean bl3 = !c02444_Vh.isEmpty();
            boolean bl4 = this.isSlotInPattern(i);
            if (bl4 && !bl3) {
                bl = false;
                bl2 = false;
            } else if (!bl4 && bl3) {
                bl2 = false;
            }
            if (!bl4) continue;
            if (bl3) {
                if (!hashMap.containsKey(c02444_Vh.getDisplayName())) {
                    hashMap.put(c02444_Vh.getDisplayName(), new C04268_amS(c02444_Vh.getDisplayName(), null, 0));
                }
                C04268_amS c04268_amS = (C04268_amS)hashMap.get(c02444_Vh.getDisplayName());
                c04268_amS.add(c02444_Vh.getMaxStackSize() - c02444_Vh.getStackSize());
                continue;
            }
            n += 64;
        }
        return new C04181_akl(bl, bl2, n, hashMap);
    }

    public static int slotToCraftingGridIndex(int n) {
        return CRAFTING_GRID_SLOTS.indexOf(n);
    }

    public static int craftingGridIndexToSlot(int n) {
        if (n < 0 || n > 8) {
            throw new IndexOutOfBoundsException("Crafting Grid index must be between 0 and 8");
        }
        return CRAFTING_GRID_SLOTS.get(n);
    }

    static {
        ICONS = C05125_db.jd.n("skyblockaddons", "craftingpatterns.png");
        CRAFTING_GRID_SLOTS = Arrays.asList(10, 11, 12, 19, 20, 21, 28, 29, 30);
    }
}

