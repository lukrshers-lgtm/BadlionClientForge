/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C05125_db;

public class C02361_UD {
    private final List<C02361_UD> children;
    private String name;
    private N03224_a aLg;
    private C02361_UD aLh;
    private String path;
    private String aLi = null;
    private String aLj = null;
    private boolean isNew = false;
    private boolean toggled = false;

    public C02361_UD(String string, N03224_a n03224_a) {
        this.name = string;
        this.aLg = n03224_a;
        this.children = new ArrayList<C02361_UD>();
    }

    public String getName() {
        return this.name;
    }

    public void setName(String string) {
        this.name = string;
        this.setPath(this.path.substring(0, this.path.lastIndexOf(47) + 1));
        if (this.aLg != N03224_a.DIRECTORY) {
            this.aLg = C05125_db.minecraft.VN().a(false, this.name);
        }
    }

    public void h(C02361_UD c02361_UD) {
        this.aLh = c02361_UD;
    }

    public C02361_UD Wp() {
        return this.aLh;
    }

    public N03224_a Wq() {
        return this.aLg;
    }

    public List<C02361_UD> getChildren() {
        return this.children;
    }

    public void setPath(String string) {
        this.path = string + this.name;
        for (C02361_UD c02361_UD : this.children) {
            c02361_UD.setPath(this.path + "/");
            c02361_UD.h(this);
        }
    }

    public String getPath() {
        return this.path;
    }

    public void dM(String string) {
        this.aLi = string;
    }

    public boolean Wr() {
        return this.isNew || this.aLj != null && !this.aLj.equals(this.aLi);
    }

    public void dN(String string) {
        this.aLj = string;
    }

    public String Ws() {
        return this.aLj;
    }

    public void dy(boolean bl) {
        this.isNew = bl;
        if (!bl && this.aLh != null) {
            this.aLh.dy(false);
        }
    }

    public boolean Wt() {
        return this.isNew;
    }

    public boolean BY() {
        return this.toggled;
    }

    public void bC(boolean bl) {
        this.toggled = bl;
    }

    public static enum N03224_a {
        DIRECTORY(false),
        MC_FUNCTION(true),
        JSON(true),
        PNG(false),
        MCMETA(true),
        UNKNOWN(false);

        private final boolean allowEdit;

        private N03224_a(boolean bl) {
            this.allowEdit = bl;
        }

        public boolean isAllowEdit() {
            return this.allowEdit;
        }
    }
}

