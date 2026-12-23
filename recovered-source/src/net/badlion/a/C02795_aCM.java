/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.badlion.a;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02797_aCO;

@C02744_aBO
public class C02795_aCM {
    public static final float MAXIMUM_SEGMENT_SIZE = 32.0f;
    private N03722_a mode = N03722_a.GRADIENT;
    private List<C02797_aCO> modColors = Lists.newArrayList((Object[])new C02797_aCO[]{new C02797_aCO(-14826497), new C02797_aCO(-741078), new C02797_aCO(-16579837)});
    private int segmentWidth = 10;
    private int animationSpeed = 10;
    private N03723_b motionDirection = N03723_b.CIRCULAR;
    private transient int totalSegments;
    private transient float roundedSegmentWidth;

    public C02795_aCM() {
    }

    public C02795_aCM(C02795_aCM c02795_aCM) {
        this.mode = c02795_aCM.mode;
        this.segmentWidth = c02795_aCM.segmentWidth;
        this.animationSpeed = c02795_aCM.animationSpeed;
        this.motionDirection = c02795_aCM.motionDirection;
        this.modColors = new ArrayList<C02797_aCO>();
        for (C02797_aCO c02797_aCO : c02795_aCM.bqR()) {
            this.modColors.add(new C02797_aCO().K(c02797_aCO));
        }
    }

    public int bqK() {
        int n = this.bqR().size();
        int n2 = (int)(this.bqM() * (float)n);
        return n - n2 - 1;
    }

    public float bqL() {
        return this.bqM() * (float)this.bqR().size() * this.bqQ() % this.bqQ();
    }

    public float bqM() {
        int n = Math.round(this.bqQ() * (float)this.bqR().size() / (float)this.animationSpeed * 1000.0f);
        return (float)(System.currentTimeMillis() % (long)n) / (float)n;
    }

    public int bqN() {
        return this.animationSpeed;
    }

    public int bqO() {
        return this.segmentWidth;
    }

    public N03722_a bqP() {
        return this.mode;
    }

    public float bqQ() {
        return this.roundedSegmentWidth;
    }

    public List<C02797_aCO> bqR() {
        if (this.modColors == null || this.modColors.isEmpty()) {
            this.modColors = Lists.newArrayList((Object[])new C02797_aCO[]{new C02797_aCO(-1)});
        }
        return this.modColors;
    }

    public N03723_b bqS() {
        return this.motionDirection;
    }

    public void a(N03722_a n03722_a) {
        this.mode = n03722_a;
    }

    public void a(N03723_b n03723_b) {
        this.motionDirection = n03723_b;
    }

    public void hI(int n) {
        this.segmentWidth = n;
    }

    public void hJ(int n) {
        this.animationSpeed = n;
    }

    public void hK(int n) {
        if (this.segmentWidth < 1) {
            this.segmentWidth = 1;
        }
        if (this.motionDirection == N03723_b.CIRCULAR) {
            this.totalSegments = Math.round((1.0f - (float)this.segmentWidth / 100.0f) * 32.0f) * this.bqR().size();
            this.totalSegments = Math.max(1, this.totalSegments);
            if (this.mode == N03722_a.GRADIENT && this.bqR().size() > 2) {
                int n2 = this.bqR().size() - 4;
                if (n2 < 0) {
                    n2 += this.bqR().size();
                }
                this.totalSegments += n2;
            }
            this.roundedSegmentWidth = (float)n / (float)this.totalSegments;
        } else {
            this.totalSegments = (int)Math.ceil(0.5f * (float)n / (float)this.segmentWidth) * 2;
            this.roundedSegmentWidth = this.segmentWidth;
        }
    }

    public int bqT() {
        return this.totalSegments;
    }

    public boolean bqU() {
        return this.mode != N03722_a.MOD_COLOR && this.bqR().size() > 1;
    }

    public boolean equals(Object object) {
        if (!(object instanceof C02795_aCM)) {
            return false;
        }
        C02795_aCM c02795_aCM = (C02795_aCM)object;
        if (this.mode != c02795_aCM.mode || this.segmentWidth != c02795_aCM.segmentWidth || this.animationSpeed != c02795_aCM.animationSpeed || this.motionDirection != c02795_aCM.motionDirection || this.modColors.size() != c02795_aCM.modColors.size()) {
            return false;
        }
        for (int i = 0; i < this.modColors.size(); ++i) {
            C02797_aCO c02797_aCO;
            C02797_aCO c02797_aCO2 = this.modColors.get(i);
            if (c02797_aCO2.equals(c02797_aCO = c02795_aCM.modColors.get(i))) continue;
            return false;
        }
        return true;
    }

    public static enum N03723_b {
        DIAGONAL(C01883_LC.cW("Diagonal")),
        CIRCULAR(C01883_LC.cW("Circular"));

        private final String name;

        private N03723_b(String string2) {
            this.name = string2;
        }

        public String getName() {
            return C01883_LC.translate(this.name, new Object[0]);
        }
    }

    public static enum N03722_a {
        MOD_COLOR(C01883_LC.cW("Color")),
        STRIPED(C01883_LC.cW("Striped")),
        GRADIENT(C01883_LC.cW("Gradient"));

        private final String name;

        private N03722_a(String string2) {
            this.name = string2;
        }

        public String getName() {
            return C01883_LC.translate(this.name, new Object[0]);
        }
    }
}

