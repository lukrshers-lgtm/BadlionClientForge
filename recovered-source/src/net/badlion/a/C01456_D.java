/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C05125_db;
import net.badlion.a.C05293_gk;
import net.minecraft.client.settings.KeyBinding;
import org.apache.commons.lang3.mutable.MutableInt;

public class C01456_D
extends KeyBinding
implements C05293_gk {
    public MutableInt de;
    protected List<Integer> df;

    public C01456_D(String string, int n, String string2) {
        super(string, n, string2);
    }

    @Override
    public MutableInt cG() {
        return this.de;
    }

    @Override
    public void a(MutableInt mutableInt) {
        this.de = mutableInt;
        this.setKeyCode(mutableInt.getValue());
    }

    @Override
    public int getKey() {
        return this.getKeyCode();
    }

    @Override
    public int cH() {
        return super.getKeyCodeDefault();
    }

    @Override
    public int getKeyCode() {
        if (this.de == null) {
            return 0;
        }
        return this.de.intValue();
    }

    @Override
    public void setKeyCode(int n) {
        if (this.z(n)) {
            return;
        }
        super.setKeyCode(n);
        this.de.setValue(n);
    }

    @Override
    public C05293_gk y(int n) {
        if (this.df == null) {
            this.df = new ArrayList<Integer>();
        }
        this.df.add(n);
        return this;
    }

    @Override
    public C05293_gk a(C02565_Xw.N03455_a n03455_a) {
        return this.y(C05125_db.jG.j(n03455_a));
    }

    @Override
    public boolean z(int n) {
        if (C05125_db.jI.z(n)) {
            return true;
        }
        return this.df != null && this.df.contains(n);
    }

    @Override
    public String getTitle() {
        return C01883_LC.translate(this.getKeyDescription(), new Object[0]);
    }

    @Override
    public String cI() {
        return C01883_LC.translate(this.getKeyCategory(), new Object[0]);
    }

    @Override
    public int cJ() {
        return super.getKeyCode();
    }
}

