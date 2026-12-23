/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C05270_gN;
import net.badlion.a.C05271_gO;

public enum C02812_aCd {
    ADMIN("[ADMIN]", -43691, 6),
    DEV("[DEV]", -43691, 9),
    TECH_SUPPORT_MANAGER("[TECH-SUPPORT_MANAGER]", -43691, 9),
    MANAGER("[MANAGER]", -36461, 8),
    TESTER_MANAGER("[TEST-MANAGER]", -14629776, 11),
    EVENTS_SENIOR("[SR-EVENTS]", -5701463, 26),
    SUGGESTIONS_SENIOR("[SR-SUGGESTIONS]", -5701463, 27),
    COMMUNITY_MANAGER_SENIOR("[SR-COMMUNITY-MANAGER]", -5701463, 51),
    SENIOR("[SENIOR]", -5701463, 5),
    SENIOR_TECH_SUPPORT("[SR-TECH-SUPPORT]", -5701463, 22),
    SENIOR_TESTER("[SR-TESTER]", -14629776, 23),
    CLIENT_MOD("[STAFF]", -12146178, 4),
    TECH_SUPPORT("[TECH-SUPPORT]", -12146178, 21),
    EVENTS("[EVENTS]", -12146178, 25),
    SUGGESTIONS("[SUGGESTIONS]", -12146178, 28),
    COMMUNITY_MANAGER("[COMMUNITY-MANAGER]", -12146178, 50),
    TESTER("[TESTER]", -14629776, 12),
    TRIAL("[TRIAL]", -7216244, 7),
    TRANSLATOR("[TRANSLATOR]", -8141057, 10),
    YOUTUBE(true, -393216, 2),
    TWITCH(true, -8375902, 3),
    PREMIUM_PLUS(false, -741078, 39),
    INSIDER(false, -741078, 38),
    NONE;

    private final String tag;
    private final int tagColor;
    private final boolean hover;
    private final String hoverMessage = C01883_LC.cW("Click to see my channel!");
    private final C05270_gN textureKey;

    private C02812_aCd() {
        this("", -8026747);
    }

    private C02812_aCd(boolean bl, int n2) {
        this("", -8026747, n2, bl);
    }

    private C02812_aCd(boolean bl, int n2, int n3) {
        this("", n2, n3, bl);
    }

    private C02812_aCd(boolean bl) {
        this("", -8026747, -1, bl);
    }

    private C02812_aCd(String string2, int n2) {
        this(string2, n2, -1);
    }

    private C02812_aCd(String string2, int n2, int n3) {
        this(string2, n2, n3, false);
    }

    private C02812_aCd(String string2, int n2, int n3, boolean bl) {
        this.tag = string2;
        this.tagColor = n2;
        this.hover = bl;
        this.textureKey = n3 != -1 ? C05271_gO.b("chat-icon-" + this.name(), "blc/textures/cosmetics/insider_nametag/" + n3 + C02807_aCY.getExtension()).oN() : null;
    }

    public C05270_gN getTextureKey() {
        return this.textureKey;
    }

    public String getTag() {
        return this.tag;
    }

    public int getTagColor() {
        return this.tagColor;
    }

    public boolean isHover() {
        return this.hover;
    }

    public String getHoverMessage() {
        return C01883_LC.translate(this.hoverMessage, new Object[0]);
    }
}

