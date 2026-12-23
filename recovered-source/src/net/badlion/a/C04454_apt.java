/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;
import javax.imageio.ImageIO;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02473_WJ;
import net.badlion.a.C02474_WK;
import net.badlion.a.C05125_db;

public enum C04454_apt {
    THE_END(C01883_LC.cW("The End"), 0.15f, 0.0f, 0.27f, 0.88f),
    CRIMSON_ISLE(C01883_LC.cW("Crimson Isle"), 0.45f, 0.0f, 0.3f, 0.64f),
    THE_PARK(C01883_LC.cW("The Park"), 0.04f, 0.25f, 0.2f, 1.08f),
    SPIDERS_DEN(C01883_LC.cW("Spider's Den"), 0.25f, 0.35f, 0.3f, 0.57f),
    DEEP_CAVERNS(C01883_LC.cW("Deep Caverns"), 0.72f, 0.23f, 0.15f, 1.29f),
    GOLD_MINE(C01883_LC.cW("Gold Mine"), 0.57f, 0.4f, 0.12f, 1.32f),
    THE_BARN(C01883_LC.cW("The Barn"), 0.55f, 0.65f, 0.25f, 0.5625f),
    HUB(C01883_LC.cW("Hub"), 0.19f, 0.6f, 0.4f, 0.65f),
    MUSHROOM_DESERT(C01883_LC.cW("Mushroom Desert"), 0.75f, 0.43f, 0.25f, 0.725f),
    PRIVATE_ISLAND(C01883_LC.cW("Private Island"), 0.15f, 0.85f, 0.05f, 1.19f),
    THE_GARDEN(C01883_LC.cW("The Garden"), 0.05f, 0.75f, 0.08f, 0.565f),
    DUNGEON_HUB(C01883_LC.cW("Dungeon Hub"), 0.7f, 0.85f, 0.03f, 2.17f);

    public static final float IMAGE_SCALED_DOWN_FACTOR = 0.75f;
    private final String label;
    private final float x;
    private final float y;
    private final float w;
    private final float h;
    private String textureKey;
    private final C02474_WK resourceLocation;
    private BufferedImage bufferedImage;

    private C04454_apt(String string2, float f2, float f3, float f4, float f5) {
        this.label = string2;
        this.x = f2;
        this.y = f3;
        this.w = f4;
        this.h = f5;
        this.resourceLocation = C05125_db.jd.n("skyblockaddons", "islands/" + this.name().toLowerCase(Locale.US).replace("_", "") + ".png");
        C02473_WJ c02473_WJ = C05125_db.minecraft.UO().o(this.resourceLocation);
        if (c02473_WJ == null) {
            return;
        }
        try (InputStream inputStream = c02473_WJ.getInputStream();){
            this.bufferedImage = ImageIO.read(inputStream);
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }

    public String getLabel() {
        return C01883_LC.translate(this.label, new Object[0]);
    }

    public float getX() {
        return this.x;
    }

    public float getY() {
        return this.y;
    }

    public float getW() {
        return this.w;
    }

    public float getH() {
        return this.h;
    }

    public String getTextureKey() {
        if (this.textureKey == null) {
            this.textureKey = C05125_db.jl.a("sba-warp-island-" + this.name(), "skyblockaddons", "islands/" + this.name().toLowerCase(Locale.US).replace("_", "") + ".png", true, true, true, false);
        }
        return this.textureKey;
    }

    public C02474_WK getResourceLocation() {
        return this.resourceLocation;
    }

    public BufferedImage getBufferedImage() {
        return this.bufferedImage;
    }
}

