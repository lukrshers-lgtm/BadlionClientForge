/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  com.google.common.collect.Lists
 */
package net.badlion.a;

import com.google.common.base.Function;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.badlion.a.C02464_WA;
import net.badlion.a.C02465_WB;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02511_Wv;
import net.badlion.a.C02513_Wx;
import net.badlion.a.C02514_Wy;
import net.badlion.a.C02515_Wz;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C03493_aPV;
import net.badlion.a.C03495_aPX;
import net.badlion.a.C03496_aPY;
import net.badlion.a.C03551_aQa;
import net.badlion.a.C03552_aQb;
import net.badlion.a.C04083_ait;
import net.minecraft.scoreboard.IScoreObjectiveCriteria;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Scoreboard;

public class C03497_aPZ
implements C02515_Wz {
    private static final Function<Score, C02513_Wx> ik = new C03551_aQa();
    private static final IScoreObjectiveCriteria.EnumRenderType[] cWn = IScoreObjectiveCriteria.EnumRenderType.values();
    private final Scoreboard cWo;

    public C03497_aPZ(Scoreboard scoreboard) {
        this.cWo = scoreboard;
    }

    @Override
    public C02514_Wy dr(int n) {
        ScoreObjective scoreObjective = this.cWo.getObjectiveInDisplaySlot(n);
        if (scoreObjective == null) {
            return null;
        }
        return new C03496_aPY(scoreObjective);
    }

    @Override
    public C02464_WA eq(String string) {
        ScorePlayerTeam scorePlayerTeam = this.cWo.getPlayersTeam(string);
        if (scorePlayerTeam == null) {
            return null;
        }
        return new C03552_aQb(scorePlayerTeam);
    }

    @Override
    public List<C02513_Wx> a(C02514_Wy c02514_Wy) {
        List list = (List)this.cWo.getSortedScores(((C03496_aPY)c02514_Wy).bJB());
        if (list.isEmpty()) {
            return Collections.emptyList();
        }
        return Lists.transform((List)list, ik);
    }

    @Override
    public List<String> agk() {
        ArrayList<String> arrayList = new ArrayList<String>();
        ScoreObjective scoreObjective = this.cWo.getObjectiveInDisplaySlot(1);
        if (scoreObjective != null) {
            ArrayList<Score> arrayList2 = new ArrayList<Score>(this.cWo.getScores());
            for (Score score : arrayList2) {
                C02464_WA c02464_WA = this.eq(score.getPlayerName());
                String string = score.getPlayerName();
                if (score.getObjective() == null || !score.getObjective().getName().equals(scoreObjective.getName())) continue;
                String string2 = "";
                String string3 = C02489_WZ.getTextWithoutFormattingCodes(c02464_WA == null ? string : c02464_WA.bd(string));
                String string4 = C04083_ait.bgQ.matcher(string3).replaceAll("");
                string2 = string2 + string4;
                arrayList.add(string2);
            }
        }
        return arrayList;
    }

    @Override
    public C02464_WA er(String string) {
        return new C03552_aQb(this.cWo.createTeam(string));
    }

    @Override
    public C02513_Wx a(C02555_Xm c02555_Xm, C02514_Wy c02514_Wy) {
        return new C03495_aPX(this.cWo.getValueFromObjective(c02555_Xm.ajr(), ((C03496_aPY)c02514_Wy).bJB()));
    }

    @Override
    public C02513_Wx a(String string, C02514_Wy c02514_Wy) {
        return new C03495_aPX(this.cWo.getValueFromObjective(string, ((C03496_aPY)c02514_Wy).bJB()));
    }

    @Override
    public C02514_Wy a(C02555_Xm c02555_Xm, C02511_Wv c02511_Wv, C02555_Xm c02555_Xm2, C02465_WB c02465_WB) {
        ScoreObjective scoreObjective = this.cWo.addScoreObjective(c02555_Xm.ajr(), ((C03493_aPV)c02511_Wv).bJA());
        scoreObjective.setDisplayName(c02555_Xm2.ajr());
        scoreObjective.setRenderType((IScoreObjectiveCriteria.EnumRenderType)c02465_WB.toMinecraftEnum(cWn));
        return new C03496_aPY(scoreObjective);
    }

    @Override
    public void a(int n, C02514_Wy c02514_Wy) {
        this.cWo.setObjectiveInDisplaySlot(n, ((C03496_aPY)c02514_Wy).bJB());
    }

    @Override
    public boolean a(C02555_Xm c02555_Xm, C02464_WA c02464_WA) {
        return this.cWo.addPlayerToTeam(c02555_Xm.ajr(), c02464_WA.getName());
    }

    @Override
    public C02513_Wx b(C02555_Xm c02555_Xm, C02514_Wy c02514_Wy) {
        return new C03495_aPX(this.cWo.getValueFromObjective(c02555_Xm.ajr(), ((C03496_aPY)c02514_Wy).bJB()));
    }

    @Override
    public Object agl() {
        return this.cWo;
    }

    @Override
    public C02514_Wy es(String string) {
        ScoreObjective scoreObjective = this.cWo.getObjective(string);
        if (scoreObjective == null) {
            return null;
        }
        return new C03496_aPY(scoreObjective);
    }
}

