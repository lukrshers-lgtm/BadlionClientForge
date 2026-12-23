/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.scoreboard;

import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.scoreboard.IScoreObjectiveCriteria;
import net.minecraft.scoreboard.ScoreDummyCriteria;
import net.minecraft.util.MathHelper;

public class ScoreHealthCriteria
extends ScoreDummyCriteria {
    public ScoreHealthCriteria(String string) {
        super(string);
    }

    @Override
    public int setScore(List<EntityPlayer> list2) {
        List<EntityPlayer> list2;
        float f2 = 0.0f;
        for (EntityPlayer entityPlayer : list2) {
            f2 += entityPlayer.getHealth() + entityPlayer.getAbsorptionAmount();
        }
        if (list2.size() > 0) {
            f2 /= (float)list2.size();
        }
        return MathHelper.ceiling_float_int(f2);
    }

    @Override
    public boolean isReadOnly() {
        return true;
    }

    @Override
    public IScoreObjectiveCriteria.EnumRenderType getRenderType() {
        return IScoreObjectiveCriteria.EnumRenderType.HEARTS;
    }
}

