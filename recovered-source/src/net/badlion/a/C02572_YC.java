/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02749_aBT;

@C02744_aBO
public class C02572_YC {
    public static final int PROFILE_VERSION = 12;
    private String name;
    private String description;
    private List<String> tags = new ArrayList<String>();
    private UUID profileUuid = null;
    private Integer version;
    private Integer originalVersion;
    private C02749_aBT mcVersionCreatedOn = null;
    private String badlionVersionCreatedOn = null;
    private Long uploadDate = null;
    private String guiScale = null;
    private String iconUrl = null;
    private UUID randomUUID = UUID.randomUUID();
    private transient String author;
    private transient String authorUuid;
    private transient int downloads = 0;
    private transient String profileJsonUrl;
    private transient String profileZipUrl;
    @Deprecated
    private boolean active = false;
    private boolean isPreset = false;
    private int orderPriority = 0;
    private transient C02474_WK iconLocation;
    private transient String iconKey;

    public String getName() {
        return this.name;
    }

    public void setName(String string) {
        this.name = string;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String string) {
        this.description = string;
    }

    public List<String> anG() {
        return this.tags;
    }

    public String anH() {
        StringBuilder stringBuilder = new StringBuilder();
        for (String string : this.tags) {
            stringBuilder.append(string);
            stringBuilder.append(", ");
        }
        stringBuilder.setLength(Math.max(0, stringBuilder.length() - 2));
        return stringBuilder.toString();
    }

    public void I(List<String> list) {
        this.tags = list;
    }

    public UUID anI() {
        return this.profileUuid;
    }

    public void eV(String string) {
        this.profileUuid = UUID.fromString(string);
    }

    public UUID randomUUID() {
        if (this.randomUUID == null) {
            this.randomUUID = UUID.randomUUID();
        }
        return this.randomUUID;
    }

    public Integer anJ() {
        return this.version;
    }

    public void k(Integer n) {
        this.version = n;
    }

    public Integer anK() {
        return this.originalVersion;
    }

    public void l(Integer n) {
        this.originalVersion = n;
    }

    public C02749_aBT anL() {
        return this.mcVersionCreatedOn;
    }

    public void a(C02749_aBT c02749_aBT) {
        this.mcVersionCreatedOn = c02749_aBT;
    }

    public String anM() {
        return this.badlionVersionCreatedOn;
    }

    public void eW(String string) {
        this.badlionVersionCreatedOn = string;
    }

    public String amZ() {
        return this.author;
    }

    public void eT(String string) {
        this.author = string;
    }

    public String anN() {
        return this.authorUuid;
    }

    public void eX(String string) {
        this.authorUuid = string;
    }

    public int anO() {
        return this.downloads;
    }

    public void ec(int n) {
        this.downloads = n;
    }

    public void anP() {
        ++this.downloads;
    }

    public String anQ() {
        return this.profileJsonUrl;
    }

    public void eY(String string) {
        this.profileJsonUrl = string;
    }

    public String anR() {
        return this.profileZipUrl;
    }

    public void eZ(String string) {
        this.profileZipUrl = string;
    }

    public String anS() {
        return this.iconUrl;
    }

    public void fa(String string) {
        this.iconUrl = string;
    }

    public boolean isActive() {
        return this.active;
    }

    public boolean isPreset() {
        return this.isPreset;
    }

    public void ex(boolean bl) {
        this.isPreset = bl;
    }

    public void v(C02474_WK c02474_WK) {
        this.iconLocation = c02474_WK;
    }

    public C02474_WK Ww() {
        return this.iconLocation;
    }

    public void fb(String string) {
        this.iconKey = string;
    }

    public String kr() {
        return this.iconKey;
    }

    public Long anT() {
        return this.uploadDate;
    }

    public void d(Long l) {
        this.uploadDate = l;
    }

    public String anU() {
        return this.guiScale;
    }

    public void fc(String string) {
        this.guiScale = string;
    }

    public void h(C02572_YC c02572_YC) {
        this.name = c02572_YC.name;
        this.description = c02572_YC.description;
        this.tags = new ArrayList<String>(c02572_YC.tags);
        this.version = c02572_YC.version;
        this.originalVersion = c02572_YC.originalVersion;
        this.mcVersionCreatedOn = c02572_YC.mcVersionCreatedOn;
        this.badlionVersionCreatedOn = c02572_YC.badlionVersionCreatedOn;
        this.guiScale = c02572_YC.guiScale;
        this.iconUrl = c02572_YC.iconUrl;
    }

    public int anV() {
        return this.orderPriority;
    }

    public static String m(Integer n) {
        if (n == null) {
            return "Unknown";
        }
        switch (n) {
            case 0: {
                return "Auto";
            }
            case 1: {
                return "Small";
            }
            case 2: {
                return "Normal";
            }
            case 3: {
                return "Large";
            }
        }
        return n + "x";
    }
}

