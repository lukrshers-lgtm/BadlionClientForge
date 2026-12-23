/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02509_Wt;
import net.badlion.a.C02809_aCa;
import net.badlion.a.C02814_aCf;
import net.badlion.a.C02815_aCg;
import net.badlion.a.C02816_aCh;
import net.badlion.a.C02819_aCk;
import net.badlion.a.C02821_aCm;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C05102_dE;
import net.badlion.a.C05125_db;
import net.badlion.a.C05367_iE;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06239_yc;
import net.badlion.clientcommon.main.Launch;

public abstract class C02813_aCe {
    protected boolean csb = true;
    protected C02809_aCa csc;
    protected String name;
    protected int csd;
    protected String channel;
    private boolean hidden = false;
    private boolean cse = false;
    private boolean csf = false;
    private final List<C02821_aCm> messages = new ArrayList<C02821_aCm>();
    private final List<String> csg = new ArrayList<String>();

    public C02813_aCe(C02809_aCa c02809_aCa, String string, String string2) {
        this.csc = c02809_aCa;
        this.name = string;
        this.csd = 0;
        this.channel = string2;
    }

    public boolean bpZ() {
        return this.csb;
    }

    public C02809_aCa bqa() {
        return this.csc;
    }

    public void bqb() {
        this.csd = 0;
    }

    public String getName() {
        return C01883_LC.translate(this.name, new Object[0]);
    }

    public String bqc() {
        return this.name;
    }

    public String getChannel() {
        return this.channel;
    }

    public boolean isSelected() {
        return this.equals(C05125_db.jF.MI().getSelectedChat());
    }

    public void setHidden(boolean bl) {
        this.hidden = bl;
        if (bl) {
            this.messages.clear();
        }
    }

    public boolean isHidden() {
        return this.hidden;
    }

    public void a(C02821_aCm c02821_aCm, boolean bl) {
        this.messages.add(c02821_aCm);
        if (bl || c02821_aCm.getUuid().equals(Launch.BADLION_UUID.toString())) {
            return;
        }
        C05367_iE c05367_iE = C05125_db.getInstance().fI().r(C05367_iE.class);
        if (!this.isSelected() || c05367_iE == null) {
            ++this.csd;
            if (c05367_iE != null) {
                C05125_db.minecraft.q(new C02814_aCf(this, c05367_iE));
            }
            C05102_dE c05102_dE = C05125_db.getInstance().fu();
            String string = c02821_aCm.getMessage();
            if (string.length() > 100) {
                string = string.substring(0, 97) + "...";
            }
            if (this.csc == C02809_aCa.BLC && c05102_dE.hP().booleanValue()) {
                C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(c02821_aCm.getUsername() + " (" + this.getName() + ")").lN(string).N(UUID.fromString(c02821_aCm.getUuid())).e(C01883_LC.b("Read", new Object[0]), new C02815_aCg(this)).byT());
            } else if (this.csc == C02809_aCa.BLC_DM && c05102_dE.hO().booleanValue()) {
                C02819_aCk c02819_aCk = (C02819_aCk)this;
                C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(this.getName()).lN(string).N(c02819_aCk.getUuid()).e(C01883_LC.b("Read", new Object[0]), new C02816_aCh(this)).byT());
            }
        }
        this.hidden = false;
        if (this.csc == C02809_aCa.BLC_DM) {
            C05125_db.jF.c(this);
        }
    }

    public List<C02821_aCm> atr() {
        return this.messages;
    }

    public void bqd() {
        this.messages.sort(Comparator.comparingLong(C02821_aCm::getDate));
    }

    public int getTabIndex() {
        return 20;
    }

    public boolean bqe() {
        return this.cse || this.csf;
    }

    public void hb(boolean bl) {
        this.cse = false;
        this.csf = bl;
    }

    public void bqf() {
        if (this.cse || this.csf) {
            return;
        }
        this.cse = true;
        long l = this.messages.isEmpty() ? -1L : this.messages.get(0).getDate();
        C05125_db.jF.d(this.channel, l);
    }

    public List<String> bqg() {
        return this.csg;
    }

    public int getNumberOfUnreadMessages() {
        return this.csd;
    }

    public String bqh() {
        if (this.messages.size() == 0) {
            return null;
        }
        return this.messages.get(this.messages.size() - 1).getMessageId();
    }

    private void bqi() {
        C06223_yM c06223_yM = C05125_db.getInstance().fI().r(C05367_iE.class);
        if (c06223_yM == null) {
            if (!(C05125_db.minecraft.UT() instanceof C02509_Wt)) {
                if (C05125_db.minecraft.kA() == null) {
                    C05125_db.minecraft.k(C05125_db.jd.abQ().u(C06239_yc.class));
                } else {
                    C05125_db.minecraft.k(C05125_db.jd.abQ().acN());
                }
            }
            c06223_yM = C05125_db.getInstance().fI().k(C05367_iE.class);
        }
        C05125_db.jF.b(this.csc);
        this.csc.setSelectedChat(this);
        if (c06223_yM != null) {
            C06223_yM c06223_yM2 = c06223_yM;
            ((C05367_iE)c06223_yM2).pF();
            ((C05367_iE)c06223_yM2).pE();
        }
    }

    static /* synthetic */ void d(C02813_aCe c02813_aCe) {
        c02813_aCe.bqi();
    }
}

