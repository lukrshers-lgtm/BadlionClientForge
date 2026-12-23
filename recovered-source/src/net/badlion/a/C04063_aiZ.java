/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Optional;
import java.util.UUID;
import net.badlion.a.C01883_LC;
import net.badlion.a.C04117_aja;
import net.badlion.a.C04119_ajc;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07010_bq;
import net.badlion.clientcommon.util.Pair;

public class C04063_aiZ
extends C04119_ajc {
    public C04063_aiZ() {
        super("playerviewer", (String[] stringArray) -> {
            String string = ((String[])stringArray).length == 0 ? C05125_db.minecraft.UQ().getName() : stringArray[0];
            Optional<Pair<String, UUID>> optional = C07010_bq.mz(string);
            optional.ifPresent(pair -> {
                UUID uUID = (UUID)pair.getB();
                String string2 = string;
                C05125_db.jp.b(new C04117_aja(uUID, string2), 0L);
            });
        }, "pv", "player", "playerstats");
    }

    @Override
    public String abM() {
        return C01883_LC.b("{0} <Player Name>", "/" + this.getCommandName());
    }
}

