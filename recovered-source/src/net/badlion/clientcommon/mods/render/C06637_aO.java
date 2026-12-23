/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05203_f;
import net.badlion.a.C05256_g;
import net.badlion.a.C05309_h;
import net.badlion.clientcommon.mods.render.C06638_aP;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.util.C06966_az;

public abstract class C06637_aO<T extends C06681_bF>
extends C02615_Yt {
    @C02746_aBQ
    protected C06966_az locked = new C06966_az(true);
    @C02746_aBQ
    protected LinkedList<T> childMods = new LinkedList();
    protected transient boolean firstLoaded = false;
    protected transient boolean registeredChildren = false;
    protected transient C05203_f box;
    private transient String boxId;

    public C06637_aO(String string, String string2, boolean bl, C02618_Yw ... c02618_YwArray) {
        this(string, string2, null, bl, c02618_YwArray);
    }

    public C06637_aO(String string, String string2, String string3, boolean bl, C02618_Yw ... c02618_YwArray) {
        super(string, string2, bl, c02618_YwArray);
        this.boxId = string3;
    }

    public String getBoxId() {
        return this.boxId == null ? this.getName() : this.boxId;
    }

    @Override
    public void init() {
        C02608_Ym c02608_Ym = C05125_db.getInstance().getWrapper().getActiveModProfile();
        C05203_f c05203_f = c02608_Ym.getBoxForName(this.getBoxId());
        if (c05203_f != null) {
            this.box = c05203_f;
        } else if (this.isEnabled() && this.isLocked()) {
            this.box = this.createDefaultBox();
            if (this.box != null) {
                this.box.setIdentifier(this.getBoxId());
            }
        }
        if (this.isEnabled() && this.box != null) {
            c02608_Ym.registerBox(this.box);
        }
        super.init();
    }

    @Override
    public void setEnabled(boolean bl) {
        super.setEnabled(bl);
        if (this.childMods == null || this.childMods.size() == 0) {
            this.reset();
        }
        for (C06681_bF c06681_bF : this.childMods) {
            c06681_bF.setEnabled(bl);
            c06681_bF.getDisableInF3().ao(this.getDisableInF3());
        }
        if (this.locked.booleanValue()) {
            if (bl) {
                if (this.box == null) {
                    this.updateBox();
                } else {
                    C05125_db.getInstance().getWrapper().getActiveModProfile().registerBox(this.box);
                }
            } else if (this.box != null) {
                C05125_db.getInstance().getWrapper().getActiveModProfile().unregisterBox(this.box);
            }
        }
    }

    @Override
    public void reset() {
        this.locked.setValue(true);
        for (C06681_bF c06681_bF : this.childMods) {
            c06681_bF.reset();
        }
        this.updateBox();
        super.reset();
    }

    public LinkedList<T> getDefaultChildren() {
        return new LinkedList();
    }

    public void registerChildren() {
        if (this.registeredChildren) {
            return;
        }
        this.registeredChildren = true;
        if (this.childMods == null || this.childMods.isEmpty()) {
            this.childMods = this.getDefaultChildren();
            this.firstLoaded = true;
        }
        C02608_Ym c02608_Ym = C05125_db.getInstance().getWrapper().getActiveModProfile();
        for (C06681_bF c06681_bF : this.childMods) {
            c02608_Ym.registerMod(c06681_bF);
        }
    }

    public void updateBox() {
        C02608_Ym c02608_Ym = C05125_db.getInstance().getWrapper().getActiveModProfile();
        if (this.box != null) {
            c02608_Ym.unregisterBox(this.box);
            c02608_Ym.removeBox(this.box);
        }
        this.box = this.createDefaultBox();
        if (this.box != null) {
            c02608_Ym.registerBox(this.box);
        }
    }

    public void lock() {
        C06638_aP c06638_aP = new C06638_aP(this);
        this.lock(c06638_aP);
    }

    public void lock(N08160_a<T> n08160_a) {
        C02608_Ym c02608_Ym = C05125_db.getInstance().getWrapper().getActiveModProfile();
        if (this.box != null) {
            c02608_Ym.unregisterBox(this.box);
            c02608_Ym.removeBox(this.box);
        }
        ArrayList<C05203_f> arrayList = new ArrayList<C05203_f>();
        for (C06681_bF c06681_bF : this.childMods) {
            if (!n08160_a.K(c06681_bF)) continue;
            arrayList.add(c06681_bF.mz());
            c02608_Ym.unregisterBox(c06681_bF.mz());
            c02608_Ym.removeBox(c06681_bF.mz());
        }
        C05309_h c05309_h = C05256_g.e(arrayList);
        if (c05309_h == null) {
            return;
        }
        c05309_h.setIdentifier(this.getBoxId());
        c05309_h.setEditable(false);
        this.box = c05309_h;
        C05125_db.getInstance().getWrapper().getActiveModProfile().registerBox(c05309_h);
        this.updateBoxes(c05309_h.getBoxes());
        this.locked.setValue(true);
    }

    public void unlock() {
        if (this.box != null && this.box instanceof C05309_h) {
            C05309_h c05309_h = (C05309_h)this.box;
            C02608_Ym c02608_Ym = C05125_db.getInstance().getWrapper().getActiveModProfile();
            c02608_Ym.unregisterBox(c05309_h);
            c02608_Ym.removeBox(c05309_h);
            List<C04991_b> list = C05256_g.a(c05309_h);
            this.updateBoxes(list);
            for (C04991_b c04991_b : list) {
                c02608_Ym.registerBox(c04991_b);
            }
            this.box = null;
        }
        this.locked.setValue(false);
    }

    private void updateBoxes(List<? extends C05203_f> list) {
        for (C05203_f c05203_f : list) {
            for (C06681_bF c06681_bF : this.childMods) {
                if (c06681_bF.mz() == null && c05203_f.getIdentifier().equalsIgnoreCase(c06681_bF.getName())) {
                    c06681_bF.g(c05203_f);
                    continue;
                }
                if (c06681_bF.mz() == null || !c05203_f.getIdentifier().equalsIgnoreCase(c06681_bF.mz().getIdentifier())) continue;
                c06681_bF.g(c05203_f);
            }
        }
    }

    public void addChild(T t) {
        ((C06681_bF)t).init();
        ((C02615_Yt)t).getDisableInF3().setValue(this.getDisableInF3().getValue());
        this.childMods.add(t);
        List<C02613_Yr> list = C05125_db.getInstance().getWrapper().getActiveModProfile().getAllMods();
        if (!list.contains(t)) {
            list.add((C02613_Yr)t);
        }
    }

    public void removeChild(T t) {
        C05125_db.getInstance().getWrapper().getActiveModProfile().forceRemove((C02613_Yr)t);
        this.childMods.remove(t);
    }

    public void clearChildren() {
        this.registeredChildren = false;
        Iterator iterator = this.childMods.iterator();
        C02608_Ym c02608_Ym = this.getActiveModProfile();
        while (iterator.hasNext()) {
            C06681_bF c06681_bF = (C06681_bF)iterator.next();
            c06681_bF.setEnabled(false);
            c02608_Ym.removeBox(c06681_bF.mz());
            c02608_Ym.forceRemove(c06681_bF);
            iterator.remove();
        }
    }

    public List<T> getChildMods() {
        return new ArrayList<T>(this.childMods);
    }

    public boolean isLocked() {
        return this.locked.getValue();
    }

    public abstract C05309_h createDefaultBox();

    public static interface N08160_a<T> {
        public boolean K(T var1);
    }
}

