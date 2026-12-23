/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import net.badlion.a.C03021_aGa;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C05125_db;
import net.badlion.a.C05186_ej;
import net.badlion.a.C05187_ek;
import net.badlion.clientcommon.emotes.emotes.Emote;
import net.badlion.clientcommon.type.cosmetics.response.C06875_g;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;

public class C05945_t
implements C03021_aGa {
    @Override
    public void r(String string) {
        if (!C05125_db.getInstance().getWrapper().getActiveModProfile().getEmoteSettings().isEnabled()) {
            return;
        }
        Minecraft minecraft = Minecraft.getMinecraft();
        EntityPlayerSP entityPlayerSP = minecraft.thePlayer;
        C05187_ek c05187_ek = C05125_db.getInstance().fk();
        if (entityPlayerSP == null) {
            return;
        }
        if (string == null || string.isEmpty()) {
            entityPlayerSP.controller.cn = null;
        } else if (c05187_ek.oT.contains(string)) {
            int n = C05125_db.getInstance().fk().ac(string);
            Emote emote = C05125_db.getInstance().fk().Z(n);
            if (emote != null) {
                boolean bl = C05125_db.getInstance().getWrapper().getActiveModProfile().getEmoteSettings().W(emote.id);
                if (bl) {
                    emote.setInfinite();
                } else {
                    emote.resetLoops();
                }
                entityPlayerSP.controller.a(entityPlayerSP, emote, null);
                C05186_ej.d(n, bl);
                if (C05125_db.getInstance().fC().isRecording()) {
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("infinite", Boolean.valueOf(bl));
                    C05125_db.getInstance().fC().ayl().a(new C06875_g(entityPlayerSP.getUniqueID(), C03374_aNI.EMOTE, n).r(jsonObject));
                }
            }
        }
    }
}

