/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C05125_db;

@C02744_aBO
public class C02864_aDc {
    private final int cosmeticId;
    private final C03374_aNI cosmeticType;
    private final int frames;
    private int msFrameDelay;
    private boolean customFrameDelay = false;
    private Map<Integer, Boolean> framesLoaded = new HashMap<Integer, Boolean>();
    private Map<Integer, C02474_WK> frameResources = new HashMap<Integer, C02474_WK>();
    private boolean fullyLoaded = false;
    private boolean active = false;

    public C02864_aDc(int n, C03374_aNI c03374_aNI, int n2, int n3, boolean bl) {
        this.cosmeticId = n;
        this.cosmeticType = c03374_aNI;
        this.frames = n2;
        this.msFrameDelay = n3;
        this.customFrameDelay = bl;
        this.btM();
    }

    private void btM() {
        this.active = true;
        for (int i = 0; i < this.frames; ++i) {
            this.framesLoaded.put(i, false);
            String string = this.cosmeticType.name().toLowerCase(Locale.ROOT);
            if (this.cosmeticType.equals((Object)C03374_aNI.CAPE)) {
                string = "cloak";
            }
            if (this.cosmeticType.equals((Object)C03374_aNI.EARS) || this.cosmeticType.equals((Object)C03374_aNI.NOSE) || this.cosmeticType.equals((Object)C03374_aNI.MOUTH) || this.cosmeticType.equals((Object)C03374_aNI.EYES) || this.cosmeticType.equals((Object)C03374_aNI.NECK) || this.cosmeticType.equals((Object)C03374_aNI.BANDANA)) {
                string = "hat";
            }
            if (this.cosmeticType.equals((Object)C03374_aNI.WINGS)) {
                string = "wing";
            }
            this.frameResources.put(i, C05125_db.jd.dY("blc/textures/cosmetics/" + string + "/" + this.cosmeticId + "/" + string + "_" + this.cosmeticId + "-" + i + ".png"));
        }
    }

    public void boZ() {
        this.active = false;
        for (int i = 0; i < this.frames; ++i) {
            this.framesLoaded.remove(i);
            C02474_WK c02474_WK = this.frameResources.remove(i);
            if (c02474_WK == null) continue;
            C05125_db.minecraft.UN().r(c02474_WK);
            C05125_db.jl.d(c02474_WK);
        }
    }

    public boolean btN() {
        if (!this.active) {
            this.btM();
        }
        boolean bl = true;
        if (this.fullyLoaded) {
            return true;
        }
        for (int i = 0; i < this.frames; ++i) {
            boolean bl2 = this.framesLoaded.get(i);
            if (bl2) continue;
            if (C05125_db.jl.b(this.frameResources.get(i))) {
                this.framesLoaded.put(i, true);
                continue;
            }
            bl = false;
        }
        if (bl) {
            this.fullyLoaded = true;
            this.frameResources.clear();
            this.framesLoaded.clear();
        }
        return this.fullyLoaded;
    }

    public boolean btO() {
        return this.customFrameDelay;
    }

    public int btP() {
        return this.frames;
    }

    public int btQ() {
        return this.msFrameDelay;
    }
}

