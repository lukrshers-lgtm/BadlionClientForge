/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02374_UQ;
import net.badlion.a.C04436_apb;
import net.badlion.a.C04610_asq;
import net.badlion.a.C05125_db;

public class C04438_apd
extends C04436_apb {
    public C04438_apd() {
        super("note.bassattack", "note.snare", "note.harp", "note.hat", "note.bd", "block.note.basedrum", "block.note.snare", "block.note.harp", "block.note.bass", "block.note.hat", "block.note_block.basedrum", "block.note_block.snare", "block.note_block.harp", "block.note_block.bass", "block.note_block.hat");
    }

    @Override
    protected boolean isEnabled() {
        return C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().muteStereoPants.isTrue();
    }

    @Override
    public boolean m(C02374_UQ c02374_UQ) {
        return "MUSIC_PANTS".equals(C04610_asq.ad(c02374_UQ.cI(2)));
    }
}

