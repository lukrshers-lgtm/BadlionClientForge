/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2f
 */
package net.badlion.a;

import net.badlion.a.C01325_Ab;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01857_Kd;
import net.badlion.a.C02470_WG;
import net.badlion.a.C02500_Wk;
import net.badlion.a.C02991_aFx;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.emotes.emotes.Emote;
import org.joml.Vector2f;

public class C01591_Fc
extends C01325_Ab<C01591_Fc> {
    private final C02991_aFx ZQ = new C02991_aFx();
    private float afx = 0.0f;
    private boolean afy;
    private int afz;

    public C01591_Fc(Emote emote) {
        this.ZQ.cyn.e(emote);
        this.a(C01856_Kc.RENDER, C01856_Kc.TICK, C01856_Kc.MOUSE_ACTION);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        this.Ev();
        Vector2f vector2f = this.Eu();
        this.ZQ.cyn.position.set(this.x + this.width / 2.0f, this.height / 2.0f + vector2f.y(), 0.0f);
        C02500_Wk.aLO.setup();
        if (C02470_WG.aif() && C05125_db.getInstance().fr().is1_16AndUp()) {
            this.ZQ.cyn.ab(vector2f.x(), this.afx);
        }
        C05125_db.iW.dd(516);
        this.ZQ.cyn.ab(vector2f.x(), this.afx);
        C05125_db.iW.dd(515);
        C02500_Wk.aLO.clear();
    }

    @Override
    public void tick() {
        super.tick();
        this.ZQ.cyn.bwd();
    }

    public void e(Emote emote) {
        this.afx = 0.0f;
        this.ZQ.cyn.e(emote);
    }

    private Vector2f Eu() {
        if (this.height <= 600.0f) {
            return new Vector2f(1.5f, 160.0f);
        }
        if (this.height <= 800.0f) {
            return new Vector2f(1.8f, 200.0f);
        }
        return new Vector2f(2.5f, 350.0f);
    }

    private void Ev() {
        if (this.afy) {
            if (C05125_db.minecraft.cG(0)) {
                int n = this.afz - C05125_db.minecraft.kY();
                this.afz = C05125_db.minecraft.kY();
                this.afx += (float)n / 5.0f;
                this.afx %= 360.0f;
                if (this.afx < 0.0f) {
                    this.afx = 360.0f + this.afx;
                }
            } else {
                this.afy = false;
            }
        }
    }

    @Override
    public boolean a(int n, int n2, int n3, C01857_Kd.N02652_a n02652_a) {
        if (n02652_a == C01857_Kd.N02652_a.PRESS && this.H(n, n2)) {
            this.afy = true;
            this.afz = n;
            return true;
        }
        return super.a(n, n2, n3, n02652_a);
    }
}

