/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 *  org.joml.Vector4fc
 */
package net.badlion.clientcommon.emotes.emotes.emoticons;

import java.util.Random;
import net.badlion.a.C02382_UY;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03456_aOl;
import net.badlion.a.C05125_db;
import net.badlion.a.C05151_eA;
import net.badlion.a.C05152_eB;
import net.badlion.a.C05158_eH;
import net.badlion.clientcommon.emotes.emotes.Emote;
import net.badlion.clientcommon.util.C07002_bi;
import org.joml.Vector4f;
import org.joml.Vector4fc;

@C02746_aBQ
public class AvatarEmote
extends Emote {
    private transient C02444_Vh stone;
    private transient Vector4f leftSide;
    private transient Vector4f rightSide;
    private transient Vector4f backSide;
    private transient Vector4f frontSide;
    private transient boolean init = false;

    public AvatarEmote() {
        if (C05125_db.getInstance() != null) {
            this.stone = this.version().is1_14AndUp() ? C05125_db.minecraft.UX().j("stone", true) : C05125_db.minecraft.UX().a(C02382_UY.STONE, 1, 0);
        }
    }

    @Override
    public void progressAnimation(C05158_eH c05158_eH, C05151_eA c05151_eA, int n, float f2) {
        Vector4f vector4f;
        C05152_eB c05152_eB;
        if (!this.init) {
            c05152_eB = c05151_eA.pF.get("low_body");
            vector4f = this.direction(c05158_eH, c05152_eB, 1.0f, 0.0f, 0.0f, f2);
            this.leftSide = new Vector4f((Vector4fc)vector4f);
            vector4f = this.direction(c05158_eH, c05152_eB, -1.0f, 0.0f, 0.0f, f2);
            this.rightSide = new Vector4f((Vector4fc)vector4f);
            vector4f = this.direction(c05158_eH, c05152_eB, 0.0f, 0.0f, 1.0f, f2);
            this.backSide = new Vector4f((Vector4fc)vector4f);
            vector4f = this.direction(c05158_eH, c05152_eB, 0.0f, 0.0f, -1.0f, f2);
            this.frontSide = new Vector4f((Vector4fc)vector4f);
            this.init = true;
        }
        if (n > this.tick(150)) {
            int n2;
            int n3;
            float f3;
            float f4;
            float f5;
            Vector4f vector4f2;
            c05152_eB = c05151_eA.pF.get("low_body");
            vector4f = c05158_eH.a(c05152_eB, 0.0f, 0.0f, 0.0f, f2);
            Random random = new Random();
            if (n > this.tick(220)) {
                vector4f2 = new Vector4f((Vector4fc)vector4f);
                vector4f2.add((Vector4fc)new Vector4f((Vector4fc)this.leftSide));
                f5 = this.leftSide.x;
                f4 = this.leftSide.y;
                f3 = this.leftSide.z;
                c05158_eH.a(C03456_aOl.FLAME, (double)vector4f2.x, (double)vector4f2.y, (double)vector4f2.z, (double)(f5 + random.nextFloat() / 4.0f), (double)f4, (double)(f3 + random.nextFloat() / 4.0f));
            }
            if (n > this.tick(205)) {
                vector4f2 = new Vector4f((Vector4fc)vector4f);
                vector4f2.add((Vector4fc)new Vector4f((Vector4fc)this.rightSide));
                f5 = this.rightSide.x * 2.0f;
                f4 = this.rightSide.y * 2.0f;
                f3 = this.rightSide.z * 2.0f;
                n3 = Math.min(15, n - this.tick(205));
                for (n2 = 0; n2 < n3; ++n2) {
                    vector4f2.add((Vector4fc)new Vector4f((Vector4fc)this.rightSide));
                    c05158_eH.a(this.stone, (double)(vector4f2.x + (1.0f - random.nextFloat() * 2.0f)), (double)(vector4f2.y + random.nextFloat()), (double)(vector4f2.z + (1.0f - random.nextFloat() * 2.0f)), (double)(f5 + random.nextFloat()), (double)(f4 + random.nextFloat()), (double)(f3 + random.nextFloat()));
                }
            }
            if (n > this.tick(150)) {
                vector4f2 = C07002_bi.a((Vector4fc)vector4f);
                vector4f2.add((Vector4fc)this.frontSide);
                f5 = this.frontSide.x * 2.0f;
                f4 = this.frontSide.y * 2.0f;
                f3 = this.frontSide.z * 2.0f;
                n3 = Math.min(30, n - this.tick(150));
                for (n2 = 0; n2 < n3; ++n2) {
                    if (n2 % 2 == 0) {
                        vector4f2.add((Vector4fc)this.frontSide);
                    }
                    c05158_eH.a(C03456_aOl.WATER_DROP, (double)(vector4f2.x + (1.0f - random.nextFloat() * 2.0f)), (double)(vector4f2.y + random.nextFloat()), (double)(vector4f2.z + (1.0f - random.nextFloat() * 2.0f)), (double)(f5 + random.nextFloat()), (double)(f4 + random.nextFloat()), (double)(f3 + random.nextFloat()));
                }
            }
            if (n > this.tick(264)) {
                vector4f2 = C07002_bi.a((Vector4fc)vector4f);
                f5 = this.backSide.x;
                f4 = this.backSide.y;
                f3 = this.backSide.z;
                vector4f2.add((Vector4fc)this.backSide);
                c05158_eH.a(C03456_aOl.CLOUD, (double)vector4f2.x, (double)vector4f2.y, (double)vector4f2.z, (double)(f5 + random.nextFloat() / 4.0f), (double)f4, (double)(f3 + random.nextFloat() / 4.0f));
            }
        }
    }
}

