/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02962_aFU;

@C02744_aBO
public class C02961_aFT {
    private long id;
    private String name;
    private String description;
    private String authorName;
    private String video;
    private String downloadUrl;
    private String rpDownloadUrl;
    private List<String> images;
    private List<C02962_aFU> tags;
    private List<String> versions;
    private int likes;
    private int views;
    private int downloads;
    private long createdAt;
    private long updatedAt;
    private boolean liked;
    private final transient Map<String, String> loadedImages = new LinkedHashMap<String, String>();

    public long getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getDescription() {
        return this.description;
    }

    public String amZ() {
        return this.authorName;
    }

    public String bxb() {
        return this.video;
    }

    public String bxc() {
        return this.downloadUrl;
    }

    public String bxd() {
        return this.rpDownloadUrl;
    }

    public List<String> Fe() {
        return this.images;
    }

    public List<C02962_aFU> anG() {
        return this.tags;
    }

    public List<String> bxe() {
        return this.versions;
    }

    public int bxf() {
        return this.likes;
    }

    public int bxg() {
        return this.views;
    }

    public int anO() {
        return this.downloads;
    }

    public long bxh() {
        return this.createdAt;
    }

    public long bxi() {
        return this.updatedAt;
    }

    public boolean bxj() {
        return this.liked;
    }

    public void hu(boolean bl) {
        this.liked = bl;
    }

    public Map<String, String> bxk() {
        return this.loadedImages;
    }
}

