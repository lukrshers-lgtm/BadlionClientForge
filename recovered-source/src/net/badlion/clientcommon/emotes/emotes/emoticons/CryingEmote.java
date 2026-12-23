/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.clientcommon.emotes.emotes.emoticons;

import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03456_aOl;
import net.badlion.a.C05125_db;
import net.badlion.a.C05151_eA;
import net.badlion.a.C05158_eH;
import net.badlion.clientcommon.emotes.emotes.Emote;
import org.joml.Vector4f;

@C02746_aBQ
public class CryingEmote
extends Emote {
    @Override
    public void progressAnimation(C05158_eH c05158_eH, C05151_eA c05151_eA, int n, float f2) {
        if (n % 2 == 0) {
            float f3 = C05125_db.getInstance().fr().is1_15AndUp() ? 0.35f : 0.15f;
            float f4 = C05125_db.getInstance().fr().is1_15AndUp() ? 0.15f : 0.3f;
            float f5 = C05125_db.getInstance().fr().is1_15AndUp() ? 0.1f : 0.0f;
            Vector4f vector4f = this.position(c05158_eH, c05151_eA, "head", f5, f3, f4, f2);
            this.spawnParticle(c05158_eH, C03456_aOl.WATER_DROP, vector4f.x, vector4f.y, vector4f.z, 0.25f);
            if (C05125_db.getInstance().fr().is1_15AndUp()) {
                vector4f = this.position(c05158_eH, c05151_eA, "head", -0.1f, f3, f4, f2);
                this.spawnParticle(c05158_eH, C03456_aOl.WATER_DROP, vector4f.x, vector4f.y, vector4f.z, 0.25f);
            }
        }
    }
}

