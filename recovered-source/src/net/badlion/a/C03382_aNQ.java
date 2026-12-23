/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collections;
import java.util.List;
import net.badlion.a.C03376_aNK;
import net.badlion.a.C03385_aNT;
import net.badlion.a.C03387_aNV;
import net.badlion.a.C03388_aNW;

@C03376_aNK
public class C03382_aNQ {
    public static final C03387_aNV DEFAULT_ANIM = new C03387_aNV(C03388_aNW.POSE_SWITCH, 0);
    public static final C03382_aNQ DEFAULT = new C03382_aNQ(true, true, true, DEFAULT_ANIM, Collections.emptyList());
    private boolean lighting;
    private boolean smooth;
    private boolean culled;
    private C03387_aNV petAnimationData;
    private List<C03385_aNT> emotes;
    private boolean onHead;

    public C03382_aNQ(boolean bl, boolean bl2, boolean bl3, C03387_aNV c03387_aNV, List<C03385_aNT> list) {
        this(bl, bl2, bl3, c03387_aNV, list, false);
    }

    public C03382_aNQ(boolean bl, boolean bl2, boolean bl3, C03387_aNV c03387_aNV, List<C03385_aNT> list, boolean bl4) {
        this.lighting = bl;
        this.smooth = bl2;
        this.culled = bl3;
        this.petAnimationData = c03387_aNV;
        this.emotes = list;
        this.onHead = bl4;
    }

    public C03387_aNV bIb() {
        if (this.petAnimationData == null) {
            return DEFAULT_ANIM;
        }
        return this.petAnimationData;
    }

    public boolean bIc() {
        return this.lighting;
    }

    public boolean bHV() {
        return this.smooth;
    }

    public boolean bId() {
        return this.culled;
    }

    public List<C03385_aNT> bIe() {
        return this.emotes;
    }

    public boolean bIf() {
        return this.onHead;
    }

    public void hS(boolean bl) {
        this.lighting = bl;
    }

    public void hQ(boolean bl) {
        this.smooth = bl;
    }

    public void hT(boolean bl) {
        this.culled = bl;
    }

    public void a(C03387_aNV c03387_aNV) {
        this.petAnimationData = c03387_aNV;
    }

    public void aR(List<C03385_aNT> list) {
        this.emotes = list;
    }

    public void hU(boolean bl) {
        this.onHead = bl;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof C03382_aNQ)) {
            return false;
        }
        C03382_aNQ c03382_aNQ = (C03382_aNQ)object;
        if (!c03382_aNQ.G(this)) {
            return false;
        }
        if (this.bIc() != c03382_aNQ.bIc()) {
            return false;
        }
        if (this.bHV() != c03382_aNQ.bHV()) {
            return false;
        }
        if (this.bId() != c03382_aNQ.bId()) {
            return false;
        }
        if (this.bIf() != c03382_aNQ.bIf()) {
            return false;
        }
        C03387_aNV c03387_aNV = this.bIb();
        C03387_aNV c03387_aNV2 = c03382_aNQ.bIb();
        if (c03387_aNV == null ? c03387_aNV2 != null : !((Object)c03387_aNV).equals(c03387_aNV2)) {
            return false;
        }
        List<C03385_aNT> list = this.bIe();
        List<C03385_aNT> list2 = c03382_aNQ.bIe();
        return !(list == null ? list2 != null : !((Object)list).equals(list2));
    }

    protected boolean G(Object object) {
        return object instanceof C03382_aNQ;
    }

    public int hashCode() {
        int n = 59;
        int n2 = 1;
        n2 = n2 * 59 + (this.bIc() ? 79 : 97);
        n2 = n2 * 59 + (this.bHV() ? 79 : 97);
        n2 = n2 * 59 + (this.bId() ? 79 : 97);
        n2 = n2 * 59 + (this.bIf() ? 79 : 97);
        C03387_aNV c03387_aNV = this.bIb();
        n2 = n2 * 59 + (c03387_aNV == null ? 43 : ((Object)c03387_aNV).hashCode());
        List<C03385_aNT> list = this.bIe();
        n2 = n2 * 59 + (list == null ? 43 : ((Object)list).hashCode());
        return n2;
    }

    public String toString() {
        return "CosmeticPetData(lighting=" + this.bIc() + ", smooth=" + this.bHV() + ", culled=" + this.bId() + ", petAnimationData=" + this.bIb() + ", emotes=" + this.bIe() + ", onHead=" + this.bIf() + ")";
    }
}

