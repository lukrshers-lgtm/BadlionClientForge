/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.awt.Color;
import java.util.Locale;
import net.badlion.a.C02535_XS;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05270_gN;
import net.badlion.a.C05271_gO;
import net.badlion.a.RenderDirection;
import net.badlion.clientcommon.util.C06910_W;

@C02744_aBO
public class C06241_ye {
    private static int imagePanelId = 0;
    private final transient int id = imagePanelId++;
    private String title = "";
    private int color;
    private String colorString = "0xFFFFFFFF";
    private int hoverColor;
    private String hoverColorString = "0xFFFFFFFF";
    private boolean fade = false;
    private String imageUrl;
    private boolean darkenImage = true;
    private transient C05270_gN textureKey;
    private String urlRedirect = "https://badlion.net";
    private transient boolean initTextures = false;
    private boolean panorama = false;
    private RenderDirection facing = RenderDirection.DOWN;
    private float blurriness;

    public void init() {
        Color color = C06910_W.mo(this.colorString.substring(2));
        this.color = (int)Long.parseLong(String.format(Locale.ROOT, "%02x%02x%02x%02x", color.getAlpha(), color.getRed(), color.getGreen(), color.getBlue()), 16);
        color = C06910_W.mo(this.hoverColorString.substring(2, this.colorString.length()));
        this.hoverColor = (int)Long.parseLong(String.format(Locale.ROOT, "%02x%02x%02x%02x", color.getAlpha(), color.getRed(), color.getGreen(), color.getBlue()), 16);
        this.textureKey = C05271_gO.b("main_menu_panel_" + this.id, this.imageUrl).U(true).oN();
    }

    public void yN() {
        if (this.textureKey != null) {
            C05125_db.jl.mg(this.textureKey.nz());
            this.textureKey = null;
        }
    }

    public void aB(boolean bl) {
        if (this.textureKey == null) {
            C05271_gO c05271_gO = C05271_gO.b("main_menu_panel_" + this.id, this.imageUrl).U(true);
            this.textureKey = bl ? c05271_gO.oN() : c05271_gO.oM();
        }
    }

    public boolean yO() {
        return this.initTextures;
    }

    public void aC(boolean bl) {
        this.initTextures = bl;
    }

    public C05270_gN getTextureKey() {
        return this.textureKey;
    }

    public String getTitle() {
        return this.title;
    }

    public String yP() {
        return this.urlRedirect;
    }

    public String bC(String string) {
        return C02535_XS.a(this.urlRedirect, "announcements", "minecraft", string);
    }

    public String yQ() {
        return this.imageUrl;
    }

    public boolean equals(Object object) {
        return object instanceof C06241_ye && this.id == ((C06241_ye)object).id;
    }

    public boolean yR() {
        return this.panorama;
    }

    public RenderDirection kJ() {
        return this.facing;
    }

    public float yS() {
        return this.blurriness;
    }
}

