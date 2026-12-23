/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import java.net.URL;
import java.util.UUID;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02717_aAo;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07014_bu;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C02876_aDo {
    private static final Logger LOGGER = LogManager.getLogger(C02876_aDo.class);
    private static final C02474_WK cuN = new C07014_bu();
    private static final String cuO = "https://textures.minecraft.net/texture/";
    @C02746_aBQ
    private final UUID uuid;
    @C02746_aBQ
    private final String name;
    @C02746_aBQ
    private final C02717_aAo.N03624_a variant;
    @C02746_aBQ
    private final String imageUrlHash;
    private transient C02474_WK WC;
    private transient boolean cuP;

    public C02876_aDo(UUID uUID, String string, C02717_aAo.N03624_a n03624_a, String string2) {
        this.uuid = uUID;
        this.name = string;
        this.variant = n03624_a;
        this.imageUrlHash = string2;
    }

    public C02876_aDo(UUID uUID, String string, C02717_aAo.N03624_a n03624_a, String string2, C02474_WK c02474_WK) {
        this.uuid = uUID;
        this.name = string;
        this.variant = n03624_a;
        this.imageUrlHash = string2;
        this.WC = c02474_WK;
    }

    public UUID aLy() {
        return this.uuid;
    }

    public String getName() {
        return this.name;
    }

    public C02717_aAo.N03624_a bpb() {
        return this.variant;
    }

    public C02474_WK blw() {
        if (!this.cuP && this.WC == null) {
            this.cuP = true;
            C05125_db.jp.l(() -> {
                String string = cuO + this.imageUrlHash;
                try {
                    BufferedImage bufferedImage = C07072_x.b(new URL(string));
                    if (bufferedImage == null) {
                        throw new NullPointerException("ImageIO#read returned null");
                    }
                    C05125_db.minecraft.q(() -> {
                        try {
                            this.WC = C02717_aAo.d(this.name, bufferedImage);
                        }
                        catch (Exception exception) {
                            this.WC = cuN;
                            LOGGER.error("Error while creating player pet skin texture {}", (Object)this.uuid, (Object)exception);
                        }
                        finally {
                            this.cuP = false;
                        }
                    });
                }
                catch (Exception exception) {
                    C05125_db.minecraft.q(() -> {
                        this.cuP = false;
                        this.WC = cuN;
                    });
                    LOGGER.error("Error while fetching player pet skin {} {}", (Object)this.uuid, (Object)string, (Object)exception);
                }
            });
        }
        if (this.WC == cuN) {
            return null;
        }
        return this.WC;
    }

    public void cleanup() {
        if (this.WC != null && this.WC != cuN) {
            C05125_db.minecraft.UN().r(this.WC);
        }
    }
}

