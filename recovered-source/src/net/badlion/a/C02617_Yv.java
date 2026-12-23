/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06930_aP;
import net.badlion.clientcommon.util.C06956_ap;
import net.badlion.clientcommon.util.C07056_h;
import net.badlion.clientcommon.util.Pair;

public class C02617_Yv {
    private static final int padding = 12;
    private static final int fontSize = 24;
    private static final int aRi = 8;
    private static int aRj;
    private static int aRk;
    private final String description;
    private final Map<N03516_a, String> aRl = new HashMap<N03516_a, String>();
    private final Map<N03516_a, Pair<Integer, Integer>> aRm = new HashMap<N03516_a, Pair<Integer, Integer>>();
    private int aRn;
    private int aRo;
    private int aRp;

    public C02617_Yv(String string) {
        this.description = string;
    }

    public C02617_Yv a(N03516_a n03516_a, String string) {
        this.aRl.put(n03516_a, string);
        return this;
    }

    public String getDescription() {
        return C01883_LC.translate(this.description, new Object[0]);
    }

    public Map<N03516_a, String> anF() {
        return this.aRl;
    }

    public void render(int n, int n2, int n3, int n4) {
        int n5 = C05125_db.badlionFontRenderer.a(this.description, 24.0f, C07056_h.N08647_a.TITLE);
        this.aRn = 24 + n5;
        int n6 = n3 - (int)Math.floor((float)this.aRn / 2.0f);
        int n7 = n4 + 8;
        this.aRo = n6;
        this.aRp = n7;
        C06930_aP.T(n6, n7, this.aRn, aRj);
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C05125_db.badlionFontRenderer.a((float)(n6 + 12), n7 += 12, C01883_LC.translate(this.description, new Object[0]), 24.0f, C07056_h.N08647_a.TITLE);
        int n8 = (this.aRl.size() - 1) * 12;
        for (N03516_a n03516_aArray : this.aRl.keySet()) {
            n8 += n03516_aArray.getTextureWidth();
        }
        n7 += 36;
        int n9 = n3 - (int)Math.floor((float)n8 / 2.0f);
        for (N03516_a n03516_a : N03516_a.values()) {
            if (!this.aRl.containsKey((Object)n03516_a)) continue;
            n03516_a.render(n, n2, n9, n7);
            this.aRm.put(n03516_a, new Pair<Integer, Integer>(n9, n7));
            n9 += 12 + n03516_a.getTextureWidth();
        }
    }

    public boolean q(int n, int n2, int n3) {
        if (C06956_ap.l(n, n2, this.aRo, this.aRp, this.aRn, aRj)) {
            for (Map.Entry<N03516_a, Pair<Integer, Integer>> entry : this.aRm.entrySet()) {
                N03516_a n03516_a = entry.getKey();
                Pair<Integer, Integer> pair = entry.getValue();
                if (!C06956_ap.l(n, n2, pair.getA(), pair.getB(), n03516_a.getTextureWidth(), n03516_a.getTextureHeight())) continue;
                C05125_db.minecraft.dI(this.aRl.get((Object)n03516_a));
            }
            return true;
        }
        return false;
    }

    static {
        aRk = 0;
        for (N03516_a n03516_a : N03516_a.values()) {
            int n = Math.max(aRk, n03516_a.getTextureHeight());
            if (n <= aRk) continue;
            aRk = n;
        }
        aRj = 60 + aRk;
    }

    public static enum N03516_a {
        TWITTER(20, 17, "blc/textures/mod/credits/social-twitter-icon.png"),
        YOUTUBE(25, 17, "blc/textures/mod/credits/social-youtube-icon.png"),
        GITHUB(20, 20, "blc/textures/mod/credits/social-github-icon.png");

        private final int textureWidth;
        private final int textureHeight;
        private final String resourceLocation;
        private String textureKey;

        private N03516_a(int n2, int n3, String string2) {
            this.textureWidth = n2;
            this.textureHeight = n3;
            this.resourceLocation = string2;
        }

        public String getTextureKey() {
            if (this.textureKey == null) {
                this.textureKey = C05125_db.jl.ad("mod-credits-" + this.name() + "-icon", this.resourceLocation);
            }
            return this.textureKey;
        }

        public void render(int n, int n2, int n3, int n4) {
            if (C06956_ap.l(n, n2, n3, n4, this.getTextureWidth(), this.getTextureHeight())) {
                C05125_db.iW.color(0.8f, 0.8f, 0.8f, 1.0f);
            } else {
                C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            }
            C05125_db.iW.aea();
            if (C05125_db.jl.lZ(this.getTextureKey())) {
                C05125_db.iY.c(n3, n4, 0.0f, 0.0f, this.textureWidth, this.textureHeight, this.textureWidth, this.textureHeight);
            }
        }

        public int getTextureWidth() {
            return this.textureWidth;
        }

        public int getTextureHeight() {
            return this.textureHeight;
        }
    }
}

