/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C03376_aNK;

@C03376_aNK
public class C03389_aNX {
    public String classImpl;
    public String id;
    public String title;
    public int looping = 1;
    public List<String> props;
    public String nextId;
    public boolean supportsRunning;

    public String bIq() {
        return this.classImpl;
    }

    public String getId() {
        return this.id;
    }

    public String getTitle() {
        return this.title;
    }

    public int bIr() {
        return this.looping;
    }

    public List<String> bIs() {
        return this.props;
    }

    public String getNextId() {
        return this.nextId;
    }

    public boolean bIt() {
        return this.supportsRunning;
    }

    public void setClassImpl(String string) {
        this.classImpl = string;
    }

    public void setId(String string) {
        this.id = string;
    }

    public void setTitle(String string) {
        this.title = string;
    }

    public void ju(int n) {
        this.looping = n;
    }

    public void aS(List<String> list) {
        this.props = list;
    }

    public void no(String string) {
        this.nextId = string;
    }

    public void hW(boolean bl) {
        this.supportsRunning = bl;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof C03389_aNX)) {
            return false;
        }
        C03389_aNX c03389_aNX = (C03389_aNX)object;
        if (!c03389_aNX.G(this)) {
            return false;
        }
        if (this.bIr() != c03389_aNX.bIr()) {
            return false;
        }
        if (this.bIt() != c03389_aNX.bIt()) {
            return false;
        }
        String string = this.bIq();
        String string2 = c03389_aNX.bIq();
        if (string == null ? string2 != null : !string.equals(string2)) {
            return false;
        }
        String string3 = this.getId();
        String string4 = c03389_aNX.getId();
        if (string3 == null ? string4 != null : !string3.equals(string4)) {
            return false;
        }
        String string5 = this.getTitle();
        String string6 = c03389_aNX.getTitle();
        if (string5 == null ? string6 != null : !string5.equals(string6)) {
            return false;
        }
        List<String> list = this.bIs();
        List<String> list2 = c03389_aNX.bIs();
        if (list == null ? list2 != null : !((Object)list).equals(list2)) {
            return false;
        }
        String string7 = this.getNextId();
        String string8 = c03389_aNX.getNextId();
        return !(string7 == null ? string8 != null : !string7.equals(string8));
    }

    protected boolean G(Object object) {
        return object instanceof C03389_aNX;
    }

    public int hashCode() {
        int n = 59;
        int n2 = 1;
        n2 = n2 * 59 + this.bIr();
        n2 = n2 * 59 + (this.bIt() ? 79 : 97);
        String string = this.bIq();
        n2 = n2 * 59 + (string == null ? 43 : string.hashCode());
        String string2 = this.getId();
        n2 = n2 * 59 + (string2 == null ? 43 : string2.hashCode());
        String string3 = this.getTitle();
        n2 = n2 * 59 + (string3 == null ? 43 : string3.hashCode());
        List<String> list = this.bIs();
        n2 = n2 * 59 + (list == null ? 43 : ((Object)list).hashCode());
        String string4 = this.getNextId();
        n2 = n2 * 59 + (string4 == null ? 43 : string4.hashCode());
        return n2;
    }

    public String toString() {
        return "Emote(classImpl=" + this.bIq() + ", id=" + this.getId() + ", title=" + this.getTitle() + ", looping=" + this.bIr() + ", props=" + this.bIs() + ", nextId=" + this.getNextId() + ", supportsRunning=" + this.bIt() + ")";
    }
}

