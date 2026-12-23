/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02744_aBO;

@C02744_aBO
public class C04079_aip {
    private boolean singleplayer;
    private String serverName;
    private int duration;
    private long date;
    private String mcversion;
    private String fileFormat;
    private int fileFormatVersion;
    private int protocol;
    private String generator;
    private int selfId = -1;
    private String[] players = new String[0];
    private UUID selfUuid = null;
    private String selfName = null;

    public C04079_aip() {
    }

    public C04079_aip(C04079_aip c04079_aip) {
        this.singleplayer = c04079_aip.singleplayer;
        this.serverName = c04079_aip.serverName;
        this.duration = c04079_aip.duration;
        this.date = c04079_aip.date;
        this.mcversion = c04079_aip.mcversion;
        this.fileFormat = c04079_aip.fileFormat;
        this.fileFormatVersion = c04079_aip.fileFormatVersion;
        this.generator = c04079_aip.generator;
        this.selfId = c04079_aip.selfId;
        this.players = Arrays.copyOf(c04079_aip.players, c04079_aip.players.length);
    }

    public boolean aCo() {
        return this.singleplayer;
    }

    public String getServerName() {
        return this.serverName == null ? C01883_LC.b("Unknown", new Object[0]) : this.serverName;
    }

    public int ke() {
        return this.duration;
    }

    public long getDate() {
        return this.date;
    }

    public String aCp() {
        return this.mcversion;
    }

    public String aCq() {
        return this.fileFormat;
    }

    public int getFileFormatVersion() {
        return this.fileFormatVersion;
    }

    public int getProtocolVersion() {
        return this.protocol;
    }

    public String aCr() {
        return this.generator;
    }

    public int aCs() {
        return this.selfId;
    }

    public String[] aCt() {
        return this.players;
    }

    public UUID awV() {
        return this.selfUuid;
    }

    public String getSelfName() {
        return this.selfName;
    }

    public void fc(boolean bl) {
        this.singleplayer = bl;
    }

    public void ec(String string) {
        this.serverName = string;
    }

    public void eY(int n) {
        this.duration = n;
    }

    public void D(long l) {
        this.date = l;
    }

    public void gn(String string) {
        this.mcversion = string;
    }

    public void go(String string) {
        this.fileFormat = string;
    }

    public void eZ(int n) {
        this.fileFormatVersion = n;
    }

    public void fa(int n) {
        this.protocol = n;
    }

    public void gp(String string) {
        this.generator = string;
    }

    public void fb(int n) {
        this.selfId = n;
    }

    public void m(String[] stringArray) {
        this.players = stringArray;
    }

    public void x(UUID uUID) {
        this.selfUuid = uUID;
    }

    public void gq(String string) {
        this.selfName = string;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof C04079_aip)) {
            return false;
        }
        C04079_aip c04079_aip = (C04079_aip)object;
        if (!(c04079_aip.G(this) && this.singleplayer == c04079_aip.singleplayer && Objects.equals(this.serverName, c04079_aip.serverName) && this.duration == c04079_aip.duration && this.date == c04079_aip.date && Objects.equals(this.mcversion, c04079_aip.mcversion) && Objects.equals(this.fileFormat, c04079_aip.fileFormat) && this.fileFormatVersion == c04079_aip.fileFormatVersion && this.protocol == c04079_aip.protocol && Objects.equals(this.generator, c04079_aip.generator) && this.selfId == c04079_aip.selfId)) {
            return false;
        }
        return Arrays.deepEquals(this.players, c04079_aip.players);
    }

    public int hashCode() {
        int n = 1;
        n = n * 59 + (this.singleplayer ? 79 : 97);
        n = n * 59 + (this.serverName == null ? 0 : this.serverName.hashCode());
        n = n * 59 + this.duration;
        n = n * 59 + (int)(this.date >>> 32 ^ this.date);
        n = n * 59 + (this.mcversion == null ? 0 : this.mcversion.hashCode());
        n = n * 59 + (this.fileFormat == null ? 0 : this.fileFormat.hashCode());
        n = n * 59 + this.fileFormatVersion;
        n = n * 59 + this.protocol;
        n = n * 59 + (this.generator == null ? 0 : this.generator.hashCode());
        n = n * 59 + this.selfId;
        n = n * 59 + Arrays.deepHashCode(this.players);
        return n;
    }

    protected boolean G(Object object) {
        return object instanceof C04079_aip;
    }

    public String toString() {
        return "ReplayMetaData{singleplayer=" + this.singleplayer + ", serverName='" + this.serverName + '\'' + ", duration=" + this.duration + ", date=" + this.date + ", mcversion='" + this.mcversion + '\'' + ", fileFormat='" + this.fileFormat + '\'' + ", fileFormatVersion=" + this.fileFormatVersion + ", protocol=" + this.protocol + ", generator='" + this.generator + '\'' + ", selfId=" + this.selfId + ", players=" + Arrays.toString(this.players) + '}';
    }
}

