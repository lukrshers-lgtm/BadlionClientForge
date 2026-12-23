/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02378_UU;
import net.badlion.a.C02382_UY;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C04786_awG;
import net.badlion.a.C05125_db;

public class C04860_axb
implements C04786_awG {
    private static final C02444_Vh clt = C05125_db.minecraft.UX().b(C02382_UY.GRASS);
    private C02444_Vh clu;
    private final C02541_XY[][][] clv;
    private final List<C02378_UU> clw = new ArrayList<C02378_UU>();
    private final List<C02367_UJ> bED = new ArrayList<C02367_UJ>();
    private final int width;
    private final int height;
    private final int length;
    private String author;

    public C04860_axb(C02444_Vh c02444_Vh, int n, int n2, int n3) {
        this(c02444_Vh, n, n2, n3, "");
    }

    public C04860_axb(C02444_Vh c02444_Vh, int n, int n2, int n3, String string) {
        if (string == null) {
            throw new IllegalArgumentException("Author cannot be null");
        }
        this.clu = c02444_Vh;
        this.clv = new C02541_XY[n][n2][n3];
        this.width = n;
        this.height = n2;
        this.length = n3;
        this.author = string;
    }

    @Override
    public C02541_XY k(C02554_Xl c02554_Xl) {
        C02541_XY c02541_XY = null;
        if (this.K(c02554_Xl)) {
            int n = c02554_Xl.getX();
            int n2 = c02554_Xl.getY();
            int n3 = c02554_Xl.getZ();
            c02541_XY = this.clv[n][n2][n3];
        }
        return c02541_XY != null ? c02541_XY : C05125_db.minecraft.UX().d(C02382_UY.AIR);
    }

    @Override
    public boolean a(C02554_Xl c02554_Xl, C02541_XY c02541_XY) {
        if (!this.K(c02554_Xl)) {
            return false;
        }
        int n = c02554_Xl.getX();
        int n2 = c02554_Xl.getY();
        int n3 = c02554_Xl.getZ();
        this.clv[n][n2][n3] = c02541_XY;
        return true;
    }

    @Override
    public C02378_UU l(C02554_Xl c02554_Xl) {
        for (C02378_UU c02378_UU : this.clw) {
            if (!c02378_UU.ZC().equals(c02554_Xl)) continue;
            return c02378_UU;
        }
        return null;
    }

    @Override
    public List<C02378_UU> bkO() {
        return this.clw;
    }

    @Override
    public void a(C02554_Xl c02554_Xl, C02378_UU c02378_UU) {
        if (!this.K(c02554_Xl)) {
            return;
        }
        this.J(c02554_Xl);
        if (c02378_UU != null) {
            this.clw.add(c02378_UU);
        }
    }

    @Override
    public void J(C02554_Xl c02554_Xl) {
        Iterator<C02378_UU> iterator = this.clw.iterator();
        while (iterator.hasNext()) {
            C02378_UU c02378_UU = iterator.next();
            if (!c02378_UU.ZC().equals(c02554_Xl)) continue;
            iterator.remove();
        }
    }

    @Override
    public List<C02367_UJ> getEntities() {
        return this.bED;
    }

    @Override
    public void ag(C02367_UJ c02367_UJ) {
        if (c02367_UJ == null || c02367_UJ.WM() == null || c02367_UJ instanceof C02374_UQ) {
            return;
        }
        for (C02367_UJ c02367_UJ2 : this.bED) {
            if (!c02367_UJ.WM().equals(c02367_UJ2.WM())) continue;
            return;
        }
        this.bED.add(c02367_UJ);
    }

    @Override
    public void ah(C02367_UJ c02367_UJ) {
        if (c02367_UJ == null || c02367_UJ.WM() == null) {
            return;
        }
        Iterator<C02367_UJ> iterator = this.bED.iterator();
        while (iterator.hasNext()) {
            C02367_UJ c02367_UJ2 = iterator.next();
            if (!c02367_UJ.WM().equals(c02367_UJ2.WM())) continue;
            iterator.remove();
        }
    }

    @Override
    public C02444_Vh getIcon() {
        return this.clu;
    }

    @Override
    public void ao(C02444_Vh c02444_Vh) {
        this.clu = c02444_Vh != null ? c02444_Vh : clt.aaM();
    }

    @Override
    public int getWidth() {
        return this.width;
    }

    @Override
    public int getLength() {
        return this.length;
    }

    @Override
    public int getHeight() {
        return this.height;
    }

    private boolean K(C02554_Xl c02554_Xl) {
        int n = c02554_Xl.getX();
        int n2 = c02554_Xl.getY();
        int n3 = c02554_Xl.getZ();
        return n >= 0 && n2 >= 0 && n3 >= 0 && n < this.width && n2 < this.height && n3 < this.length;
    }

    @Override
    public String amZ() {
        return this.author;
    }

    @Override
    public void eT(String string) {
        if (string == null) {
            throw new IllegalArgumentException("Author cannot be null");
        }
        this.author = string;
    }
}

