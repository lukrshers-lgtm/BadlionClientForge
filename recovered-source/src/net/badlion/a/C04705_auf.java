/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04703_aud;
import net.badlion.a.C04704_aue;
import net.badlion.a.C04708_aui;
import net.badlion.a.C05125_db;
import net.badlion.a.C05203_f;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.util.C06920_aF;

public class C04705_auf {
    public static final int cgN = 120;
    @C02746_aBQ
    private List<C04704_aue> boxLines = null;
    @C02746_aBQ
    private int widthOffset = 0;
    @C02746_aBQ
    private int currentWidth = -1;
    @C02746_aBQ
    private int currentHeight = -1;
    @C02746_aBQ
    private boolean lastState = false;
    private transient ArrayList<C04704_aue> cgO = new ArrayList();
    private transient int cgP = 2;
    private transient int cgQ = 8;
    private transient int cgR = 8;
    private transient int[][] cgS = null;
    private transient C04705_auf cgT = null;
    private transient int cgU = 0;
    private transient boolean cgV = false;
    private transient C06681_bF cgW;

    public C04704_aue bhN() {
        C04704_aue c04704_aue = new C04704_aue();
        this.cgO.add(c04704_aue);
        return c04704_aue;
    }

    public C04704_aue bhO() {
        C04704_aue c04704_aue = new C04704_aue();
        this.boxLines.add(c04704_aue);
        return c04704_aue;
    }

    public C04704_aue bhP() {
        return this.boxLines.get(this.bhQ());
    }

    public int bhQ() {
        return this.boxLines.size() - 1;
    }

    public void bhR() {
        if (this.cgV && this.bib()) {
            List<C04704_aue> list = this.bhW();
            this.aD(list);
            for (C04704_aue c04704_aue : list) {
                for (C04703_aud c04703_aud : c04704_aue.getBoxes()) {
                    C02797_aCO c02797_aCO = c04703_aud.getModColor();
                    if (c02797_aCO == null) continue;
                    c02797_aCO.awr();
                }
            }
        }
    }

    public void aD(List<C04704_aue> list) {
        int n = this.cgP + this.cgU;
        if (this.cgU > 0) {
            n += this.cgP;
        }
        int n2 = 0;
        if (this.cgS == null || list.size() != this.cgS.length) {
            this.cgS = new int[list.size()][];
        }
        for (int i = 0; i < list.size(); ++i) {
            C04704_aue c04704_aue = list.get(i);
            int n3 = 0;
            n += this.cgR + this.cgP;
            this.cgS[i] = new int[c04704_aue.getBoxes().size()];
            for (int j = 0; j < c04704_aue.getBoxes().size(); ++j) {
                C04703_aud c04703_aud = c04704_aue.getBoxes().get(j);
                String string = c04703_aud.bhL();
                int n4 = -1;
                if (!this.cgW.getGraphicModeSettings().iG().getValue().booleanValue()) {
                    String string2 = string.replace('\u2758', '!');
                    this.cgS[i][j] = C05125_db.minecraft.UP().cq(string2);
                    if (c04703_aud.bhJ() && c04703_aud.bhK().getLongestProbableString() != null) {
                        string2 = c04703_aud.bhK().getLongestProbableString().replace('\u2758', '!');
                        n4 = C05125_db.minecraft.UP().cq(string2);
                    }
                } else {
                    float f2 = 2.0f * (float)this.cgW.getScaleY();
                    this.cgS[i][j] = (int)(C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 10.0f * f2, string) / f2);
                    if (c04703_aud.bhJ() && c04703_aud.bhK().getLongestProbableString() != null) {
                        n4 = (int)(C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 10.0f * f2, c04703_aud.bhK().getLongestProbableString()) / f2);
                    }
                }
                if (n4 != -1) {
                    n3 += n4;
                    continue;
                }
                n3 += this.cgS[i][j];
            }
            if (n3 > 0) {
                n3 += this.cgQ * 2;
            }
            if (n3 <= n2) continue;
            n2 = n3;
        }
        if (list.size() == 0 || n2 == 0) {
            n2 = this.cgQ * 2;
            n = this.cgR + this.cgP * 2;
        }
        if (n2 < 1) {
            n2 = 1;
        }
        if (n < 1) {
            n = 1;
        }
        n2 *= 2;
        if (this.currentWidth != (n2 += this.widthOffset) || this.currentHeight != (n *= 2)) {
            this.currentWidth = n2;
            this.currentHeight = n;
        }
    }

    public void init() {
        if (this.bib()) {
            C05203_f c05203_f = this.cgW.aDT();
            if (this.currentWidth == -1) {
                this.currentWidth = (int)c05203_f.getWidth();
            }
            if (this.currentHeight == -1) {
                this.currentHeight = (int)c05203_f.getHeight();
            }
        }
        if (this.cgO != null) {
            this.cgO.clear();
        }
    }

    public void bhS() {
        this.lastState = this.boxLines != null ? C04705_auf.yY() : false;
        if (!this.cgV && this.bib()) {
            this.cgV = true;
            this.lastState = true;
            this.aD(this.bhW());
        } else if (this.cgV && !this.bib()) {
            this.cgV = false;
            this.lastState = false;
        }
    }

    public void a(C04708_aui c04708_aui, boolean bl, int n, int n2) {
        List<C04704_aue> list = this.bhW();
        this.bhS();
        if (this.cgS == null || this.isEditing()) {
            this.aD(list);
        }
        c04708_aui.c(0.0f, 0.0f, this.currentWidth, this.currentHeight, this.cgW.getGraphicModeSettings().jg());
        int n3 = this.cgP + this.cgU;
        if (this.cgU > 0) {
            n3 += this.cgP;
        }
        C06920_aF.glPushMatrix();
        C06920_aF.glScaled(2.0, 2.0, 1.0);
        for (int i = 0; i < list.size(); ++i) {
            C04704_aue c04704_aue = list.get(i);
            int n4 = this.cgQ;
            for (int j = 0; j < c04704_aue.getBoxes().size(); ++j) {
                C04703_aud c04703_aud = c04704_aue.getBoxes().get(j);
                String string = c04703_aud.bhL();
                C02797_aCO c02797_aCO = c04703_aud.getModColor();
                if (c02797_aCO == null) {
                    C02797_aCO c02797_aCO2 = new C02797_aCO(-1);
                    c04703_aud.G(c02797_aCO2);
                    c02797_aCO = c02797_aCO2;
                }
                boolean bl2 = this.cgW.getGraphicModeSettings().jp().getValue();
                boolean bl3 = this.cgW.getGraphicModeSettings().iG().getValue();
                if (string != null) {
                    if (!bl3) {
                        if (!bl && C05125_db.jn.Mm()) {
                            C05125_db.jn.a(c04703_aud.getRenderStringId(), string, n4 + n, n3 + n2, c02797_aCO, bl2);
                        } else {
                            C05125_db.minecraft.UP().a(string, n4 + n, n3 + n2, c02797_aCO, bl2, false);
                        }
                    } else {
                        float f2 = 2.0f * (float)this.cgW.getScaleY();
                        C06920_aF.glPushMatrix();
                        C06920_aF.glScalef(1.0f / f2, 1.0f / f2, 1.0f);
                        C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, (float)(n4 + n) * f2, (float)(n3 - 2 + n2) * f2, 10.0f * f2, string, c02797_aCO, bl2);
                        C06920_aF.glPopMatrix();
                    }
                }
                if (i >= this.cgS.length || j >= this.cgS[i].length) continue;
                n4 += this.cgS[i][j];
            }
            n3 += this.cgR + this.cgP;
        }
        C06920_aF.glPopMatrix();
    }

    public void a(C04708_aui c04708_aui, boolean bl) {
        this.a(c04708_aui, bl, 0, 0);
    }

    public int bhT() {
        return this.currentHeight;
    }

    public int bhU() {
        return this.currentWidth;
    }

    public void a(C04705_auf c04705_auf) {
        this.cgT = c04705_auf != null ? new C04705_auf().b(c04705_auf) : null;
    }

    public C04705_auf b(C04705_auf c04705_auf) {
        this.currentWidth = c04705_auf.currentWidth;
        this.currentHeight = c04705_auf.currentHeight;
        this.cgO = c04705_auf.cgO;
        this.widthOffset = c04705_auf.widthOffset;
        if (c04705_auf.boxLines != null) {
            ArrayList<C04704_aue> arrayList = new ArrayList<C04704_aue>();
            for (C04704_aue c04704_aue : c04705_auf.boxLines) {
                C04704_aue c04704_aue2 = new C04704_aue();
                for (C04703_aud c04703_aud : c04704_aue.getBoxes()) {
                    C04703_aud c04703_aud2 = c04703_aud.bhI() ? new C04703_aud(c04703_aud.getText()) : new C04703_aud(c04703_aud.bhK());
                    if (c04703_aud.getModColor() != null) {
                        C02797_aCO c02797_aCO = new C02797_aCO(-1);
                        c02797_aCO.K(c04703_aud.getModColor());
                        c04703_aud2.G(c02797_aCO);
                    }
                    c04704_aue2.getBoxes().add(c04703_aud2);
                }
                arrayList.add(c04704_aue2);
            }
            this.boxLines = arrayList;
        } else {
            this.boxLines = null;
        }
        return this;
    }

    public void bhV() {
        this.widthOffset = 0;
        ArrayList<C04704_aue> arrayList = new ArrayList<C04704_aue>();
        for (C04704_aue c04704_aue : this.cgO) {
            C04704_aue c04704_aue2 = new C04704_aue();
            for (C04703_aud c04703_aud : c04704_aue.getBoxes()) {
                C04703_aud c04703_aud2 = c04703_aud.bhI() ? new C04703_aud(c04703_aud.getText()) : new C04703_aud(c04703_aud.bhK());
                if (c04703_aud.getModColor() != null) {
                    C02797_aCO c02797_aCO = new C02797_aCO(-1);
                    c02797_aCO.K(c04703_aud.getModColor());
                    c04703_aud2.G(c02797_aCO);
                }
                c04704_aue2.getBoxes().add(c04703_aud2);
            }
            arrayList.add(c04704_aue2);
        }
        this.boxLines = arrayList;
    }

    public List<C04704_aue> bhW() {
        List<C04704_aue> list = this.boxLines;
        if (list == null || !C04705_auf.yY()) {
            list = this.cgO;
        }
        return list;
    }

    public int gA(boolean bl) {
        int n = 0;
        int n2 = 0;
        for (C04704_aue c04704_aue : this.bhW()) {
            if (n2++ != 0) {
                ++n;
            }
            for (C04703_aud c04703_aud : c04704_aue.getBoxes()) {
                if (bl && c04703_aud.bhJ()) {
                    if (c04703_aud.bhK().getLongestProbableString() == null) {
                        n += c04703_aud.bhL().length();
                        continue;
                    }
                    n += c04703_aud.bhK().getLongestProbableString().length();
                    continue;
                }
                n += c04703_aud.bhL().length();
            }
        }
        return n;
    }

    public boolean bhX() {
        return this.gA(true) >= 120;
    }

    public C04705_auf bhY() {
        return this.cgT;
    }

    public int hashCode() {
        List<C04704_aue> list = this.bhW();
        return Objects.hash(this.widthOffset, list, list.size());
    }

    public boolean bhZ() {
        return this.hashCode() == Objects.hash(0, this.cgO, this.cgO.size());
    }

    public void bia() {
        if (this.boxLines == null) {
            this.bhV();
        }
    }

    public boolean bib() {
        if (this.isEditing()) {
            return true;
        }
        if (this.boxLines != null) {
            if (C04705_auf.yY() && !this.lastState) {
                return false;
            }
            if (!C04705_auf.yY() && this.lastState) {
                return true;
            }
        }
        return !this.bhZ() && C04705_auf.yY();
    }

    public boolean bic() {
        if (this.boxLines == null) {
            return false;
        }
        return !this.bhZ();
    }

    public void aE(List<C04704_aue> list) {
        this.boxLines = list;
    }

    public ArrayList<C04704_aue> bid() {
        return this.cgO;
    }

    public List<C04704_aue> bie() {
        return this.boxLines;
    }

    public static boolean yY() {
        return C05125_db.getInstance().getWrapper().getPermissions().contains("insider");
    }

    public boolean bif() {
        return this.cgV;
    }

    public void hf(int n) {
        this.cgU = n;
    }

    public int big() {
        return this.widthOffset;
    }

    public void hg(int n) {
        this.widthOffset = n;
    }

    public boolean isEditing() {
        return this.cgT != null;
    }

    public boolean bih() {
        return this.cgT.bie() != null;
    }

    public void b(C06681_bF c06681_bF) {
        this.cgW = c06681_bF;
        this.init();
    }

    public int[][] bii() {
        return this.cgS;
    }

    public int bij() {
        return this.cgQ;
    }
}

