/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Strings
 */
package net.badlion.a;

import com.google.common.base.Strings;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import net.badlion.a.C01343_At;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03055_aHH;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03058_aHK;
import net.badlion.a.C03060_aHM;
import net.badlion.a.C03061_aHN;
import net.badlion.clientcommon.util.Pair;

public class C03057_aHJ {
    private String title;
    private String description;
    private String texture;
    private C02797_aCO textureColor = new C02797_aCO(-1);
    private UUID uuid;
    private final List<Pair<String, C01343_At.N02094_a>> buttons = new ArrayList<Pair<String, C01343_At.N02094_a>>();
    private long cBj = 5000L;
    private boolean closeOnClick = true;

    public C03057_aHJ lM(String string) {
        Objects.requireNonNull(string);
        this.title = string;
        return this;
    }

    public C03057_aHJ lN(String string) {
        Objects.requireNonNull(string);
        this.description = string;
        return this;
    }

    public C03057_aHJ lO(String string) {
        Objects.requireNonNull(string);
        this.texture = string;
        return this;
    }

    public C03057_aHJ N(C02797_aCO c02797_aCO) {
        Objects.requireNonNull(c02797_aCO);
        this.textureColor = c02797_aCO;
        return this;
    }

    public C03057_aHJ N(UUID uUID) {
        Objects.requireNonNull(uUID);
        this.uuid = uUID;
        return this;
    }

    public C03057_aHJ a(C03056_aHI.N04018_a n04018_a) {
        Objects.requireNonNull(n04018_a);
        this.texture = n04018_a.getTexture().nz();
        this.textureColor = n04018_a.getTextureColor();
        return this;
    }

    public C03057_aHJ e(String string, C01343_At.N02094_a n02094_a) {
        Objects.requireNonNull(string);
        Objects.requireNonNull(n02094_a);
        this.buttons.add(Pair.of(string, n02094_a));
        return this;
    }

    public C03057_aHJ a(String string, C03055_aHH c03055_aHH, String string2) {
        Objects.requireNonNull(c03055_aHH);
        Objects.requireNonNull(string2);
        switch (c03055_aHH) {
            case OPEN_URL: {
                C03058_aHK c03058_aHK = new C03058_aHK(this, string2);
                this.buttons.add(Pair.of(Strings.isNullOrEmpty((String)string) ? C01883_LC.b("Open URL", new Object[0]) : string, c03058_aHK));
                break;
            }
            case RUN_COMMAND: {
                C03060_aHM c03060_aHM = new C03060_aHM(this, string2);
                this.buttons.add(Pair.of(Strings.isNullOrEmpty((String)string) ? C01883_LC.b("Run command", new Object[0]) : string, c03060_aHM));
                break;
            }
            case SUGGEST_COMMAND: {
                C03061_aHN c03061_aHN = new C03061_aHN(this, string2);
                this.buttons.add(Pair.of(Strings.isNullOrEmpty((String)string) ? C01883_LC.b("Suggest command", new Object[0]) : string, c03061_aHN));
            }
        }
        return this;
    }

    public C03057_aHJ aC(long l) {
        this.cBj = l;
        return this;
    }

    public C03057_aHJ hw(boolean bl) {
        this.closeOnClick = bl;
        return this;
    }

    public C03056_aHI byT() {
        if (this.title == null) {
            throw new RuntimeException("Title of notification cannot be null!");
        }
        if (this.description == null) {
            throw new RuntimeException("Description of notification cannot be null!");
        }
        if (this.texture == null && this.uuid == null) {
            throw new RuntimeException("Texture/Head of notification cannot be null!");
        }
        return new C03056_aHI(this.title, this.description, this.texture, this.textureColor, this.uuid, this.buttons, this.cBj, this.closeOnClick);
    }

    public static C03057_aHJ b(C03056_aHI.N04018_a n04018_a, String string, String string2) {
        return new C03057_aHJ().a(n04018_a).lM(string).lN(string2);
    }
}

