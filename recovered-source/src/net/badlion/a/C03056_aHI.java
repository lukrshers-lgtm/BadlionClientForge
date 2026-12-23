/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import java.util.UUID;
import net.badlion.a.C01343_At;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05270_gN;
import net.badlion.a.C05272_gP;
import net.badlion.clientcommon.util.Pair;

public class C03056_aHI {
    private String title;
    private String description;
    private String texture;
    private C02797_aCO textureColor;
    private UUID uuid;
    private List<Pair<String, C01343_At.N02094_a>> buttons;
    private Long cBi;
    private boolean closeOnClick;

    public C03056_aHI(String string, String string2, String string3, C02797_aCO c02797_aCO, UUID uUID, List<Pair<String, C01343_At.N02094_a>> list, long l, boolean bl) {
        this.title = string;
        this.description = string2;
        this.texture = string3;
        this.textureColor = c02797_aCO;
        this.uuid = uUID;
        this.buttons = list;
        this.cBi = l;
        this.closeOnClick = bl;
    }

    public String getTitle() {
        return this.title;
    }

    public String getDescription() {
        return this.description;
    }

    public String getTexture() {
        return this.texture;
    }

    public C02797_aCO getTextureColor() {
        return this.textureColor;
    }

    public UUID getUuid() {
        return this.uuid;
    }

    public List<Pair<String, C01343_At.N02094_a>> byQ() {
        return this.buttons;
    }

    public Long byR() {
        return this.cBi;
    }

    public boolean byS() {
        return this.closeOnClick;
    }

    public static enum N04018_a {
        ERROR(C05272_gP.uT, new C02797_aCO(-2342848)),
        WARNING(C05272_gP.uT, new C02797_aCO(-741078)),
        SUCCESS(C05272_gP.uU, new C02797_aCO(-16725194)),
        INFO(C05272_gP.uV, new C02797_aCO(-14826497));

        private final C05270_gN texture;
        private final C02797_aCO textureColor;

        private N04018_a(C05270_gN c05270_gN, C02797_aCO c02797_aCO) {
            this.texture = c05270_gN;
            this.textureColor = c02797_aCO;
        }

        public C05270_gN getTexture() {
            return this.texture;
        }

        public C02797_aCO getTextureColor() {
            return this.textureColor;
        }
    }
}

