/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02107_PO;
import net.badlion.a.C02115_PW;
import net.badlion.a.C02116_PX;
import net.badlion.a.C02117_PY;
import net.badlion.a.C02172_Qa;
import net.badlion.a.C02175_Qd;
import net.badlion.a.C02176_Qe;
import net.badlion.a.C02177_Qf;
import net.badlion.a.C02178_Qg;
import net.badlion.a.C02394_Uk;
import net.badlion.a.C02395_Ul;
import net.badlion.a.C02397_Un;
import net.badlion.a.C02398_Uo;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C02676_aA;
import net.badlion.a.C02729_aB;
import net.badlion.a.C03491_aPT;
import net.badlion.a.C04673_au;
import net.badlion.a.C04779_aw;
import net.badlion.a.C04832_ax;
import net.badlion.a.C04885_ay;
import net.badlion.a.C04938_az;
import net.badlion.a.C05125_db;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import org.jetbrains.annotations.Nullable;

public class C04726_av
extends GuiScreen
implements C02107_PO {
    private boolean eK;
    private String title;
    private C02394_Uk eL;
    private final C02116_PX eM = new C02116_PX();
    private final C02398_Uo eN = new C02398_Uo(this.dd(), this.eM);
    private final C02397_Un eO = new C02397_Un();
    private boolean eP;
    private String id = null;

    @Override
    public void initGui() {
        this.buttonList.clear();
        this.labelList.clear();
        this.eP = false;
        for (C02117_PY c02117_PY : this.eM) {
            C02117_PY c02117_PY2;
            C02172_Qa c02172_Qa = c02117_PY.Tv();
            c02172_Qa.TJ().cA(0);
            int n = c02172_Qa.aL(c02117_PY.getWidth(), this.width);
            int n2 = c02172_Qa.aM(c02117_PY.getHeight(), this.height);
            if (c02117_PY instanceof C02175_Qd) {
                c02117_PY2 = (C02175_Qd)c02117_PY;
                ((C02175_Qd)c02117_PY2).t(((C02175_Qd)c02117_PY2).TL());
                this.buttonList.add(new GuiButton(c02117_PY2.getId(), n, n2, c02117_PY2.getWidth(), c02117_PY2.getHeight(), ((C02175_Qd)c02117_PY2).getText()));
            }
            if (!(c02117_PY instanceof C02178_Qg)) continue;
            c02117_PY2 = (C02178_Qg)c02117_PY;
            ((C02178_Qg)c02117_PY2).t(((C02178_Qg)c02117_PY2).TQ());
            this.buttonList.add(new C02729_aB((C02178_Qg<?>)c02117_PY2, n, n2));
        }
        this.db();
        this.eM.d(new C04779_aw(this));
        super.initGui();
    }

    @Override
    public void updateScreen() {
        super.updateScreen();
        this.db();
    }

    @Override
    public void drawScreen(int n, int n2, float f2) {
        if (this.eK || C05125_db.minecraft.UQ() == null) {
            this.drawDefaultBackground();
        }
        if (this.title != null) {
            this.drawCenteredString(this.fontRendererObj, this.title, this.width / 2, 15, 0xFFFFFF);
        }
        this.eM.a(C02177_Qf.class, new C04832_ax(this));
        super.drawScreen(n, n2, f2);
        this.eM.a(C02176_Qe.class, new C04885_ay(this));
        this.eM.d(new C04938_az(this, n, n2));
        this.eN.aO(n, n2);
        this.eO.a(this, this.width, this.height);
    }

    @Override
    protected void mouseClicked(int n, int n2, int n3) {
        super.mouseClicked(n, n2, n3);
        if (n3 == 1) {
            this.eM.a(C02175_Qd.class, new C02676_aA(this));
        }
        this.eP = true;
    }

    @Override
    protected void mouseReleased(int n, int n2, int n3) {
        super.mouseReleased(n, n2, n3);
        this.eP = false;
    }

    @Override
    protected void actionPerformed(GuiButton guiButton) {
        super.actionPerformed(guiButton);
        C02117_PY c02117_PY = this.eM.a(guiButton.id, C02117_PY.class);
        if (c02117_PY instanceof C02175_Qd) {
            C02175_Qd c02175_Qd = (C02175_Qd)c02117_PY;
            c02175_Qd.TO();
            guiButton.displayString = c02175_Qd.getText();
        }
    }

    private void db() {
        for (GuiButton guiButton : this.buttonList) {
            C02117_PY c02117_PY = this.eM.cy(guiButton.id);
            guiButton.enabled = !c02117_PY.Tx();
        }
    }

    @Override
    public void setTitle(String string) {
        this.title = string;
    }

    @Override
    public void a(C02117_PY c02117_PY) {
        this.eM.b(c02117_PY);
    }

    @Override
    public C02117_PY dc() {
        return this.eM.Tu();
    }

    @Override
    public void m(boolean bl) {
        this.eK = bl;
    }

    @Override
    public C02117_PY B(int n) {
        return this.eM.a(n, C02117_PY.class);
    }

    @Override
    public C02508_Ws dd() {
        return new C03491_aPT(this);
    }

    @Override
    public void onGuiClosed() {
        super.onGuiClosed();
        if (this.eL != null) {
            this.eL.c(this);
        }
    }

    @Override
    public void a(C02394_Uk c02394_Uk) {
        this.eL = c02394_Uk;
    }

    @Override
    public C02394_Uk de() {
        return this.eL;
    }

    @Override
    public void a(C02395_Ul c02395_Ul) {
        this.eO.a(c02395_Ul);
    }

    @Override
    public C02115_PW C(int n) {
        C04673_au c04673_au = new C04673_au(n, this);
        this.eM.b(c04673_au);
        return c04673_au;
    }

    @Override
    public int getWidth() {
        return this.width;
    }

    @Override
    public int getHeight() {
        return this.height;
    }

    @Override
    public C02116_PX df() {
        return this.eM;
    }

    @Override
    public void setId(String string) {
        this.id = string;
    }

    @Override
    @Nullable
    public String getId() {
        return this.id;
    }

    public GuiButton D(int n) {
        for (GuiButton guiButton : this.buttonList) {
            if (guiButton.id != n) continue;
            return guiButton;
        }
        return null;
    }

    public C02116_PX dg() {
        return this.eM;
    }

    static /* synthetic */ boolean a(C04726_av c04726_av) {
        return c04726_av.eP;
    }
}

