/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.codec.binary.Base64
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Locale;
import java.util.Random;
import javax.imageio.ImageIO;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C05125_db;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C02717_aAo {
    private static final Random aqc = new Random();
    @C02746_aBQ
    private final String name;
    @C02746_aBQ
    private final N03624_a variant;
    @C02746_aBQ
    private final MutableBoolean favorite = new MutableBoolean(false);
    @C02746_aBQ
    private final String imageData;
    @C02746_aBQ
    private final int pixelDataHashcode;
    @C02746_aBQ
    private final String skinURLHash;
    private transient BufferedImage cqk;
    private transient C02474_WK WC;

    public C02717_aAo(String string, N03624_a n03624_a, BufferedImage bufferedImage, int n, String string2) {
        this.name = string;
        this.variant = n03624_a;
        this.cqk = bufferedImage;
        this.imageData = this.bpf();
        this.pixelDataHashcode = n;
        this.skinURLHash = string2;
    }

    public String getName() {
        return this.name;
    }

    public N03624_a bpb() {
        return this.variant;
    }

    public MutableBoolean bpc() {
        return this.favorite;
    }

    public boolean isFavorite() {
        return this.favorite.booleanValue();
    }

    public BufferedImage getImage() {
        if (this.cqk == null) {
            this.cqk = this.bpe();
        }
        return this.cqk;
    }

    public C02474_WK blw() {
        if (this.WC == null) {
            this.WC = C02717_aAo.d(this.name, this.getImage());
        }
        return this.WC;
    }

    public static C02474_WK d(String string, BufferedImage bufferedImage) {
        return C05125_db.minecraft.UN().c("blc_skin_" + string.toLowerCase(Locale.ROOT) + aqc.nextLong(), bufferedImage);
    }

    public String bpd() {
        return this.skinURLHash;
    }

    private BufferedImage bpe() {
        try {
            byte[] byArray = Base64.decodeBase64((String)this.imageData);
            return ImageIO.read(new ByteArrayInputStream(byArray));
        }
        catch (IOException iOException) {
            return null;
        }
    }

    private String bpf() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ImageIO.write((RenderedImage)this.cqk, "png", byteArrayOutputStream);
            return Base64.encodeBase64String((byte[])byteArrayOutputStream.toByteArray());
        }
        catch (IOException iOException) {
            return null;
        }
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        C02717_aAo c02717_aAo = (C02717_aAo)object;
        if (this.pixelDataHashcode != c02717_aAo.pixelDataHashcode) {
            return false;
        }
        return this.variant == c02717_aAo.variant;
    }

    public int hashCode() {
        int n = this.variant.hashCode();
        n = 31 * n + this.pixelDataHashcode;
        return n;
    }

    public static enum N03624_a {
        classic,
        slim;

    }
}

