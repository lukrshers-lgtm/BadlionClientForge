/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 */
package net.badlion.clientcommon.emotes.emotes.anime;

import net.badlion.a.C02367_UJ;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03456_aOl;
import net.badlion.a.C05125_db;
import net.badlion.a.C05151_eA;
import net.badlion.a.C05158_eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector3d;

@C02746_aBQ
public class CaptureEmote
extends PropEmote {
    private transient boolean spawnedPig = false;
    private transient C02367_UJ pig;

    public CaptureEmote() {
        this.props("prop_pokeball");
    }

    @Override
    public void startAnimation(C05158_eH c05158_eH) {
        C02367_UJ c02367_UJ = c05158_eH.cF();
        Vector3d vector3d = c02367_UJ.WN().normalize(new Vector3d());
        vector3d = vector3d.add(vector3d.x() * 2.0, 0.0, vector3d.z() * 2.0, new Vector3d());
        this.spawnPig((float)(c02367_UJ.lO() + vector3d.x()), (float)c02367_UJ.lP(), (float)(c02367_UJ.lQ() + vector3d.z()));
        super.startAnimation(c05158_eH);
    }

    @Override
    public void stopAnimation(C05158_eH c05158_eH) {
        this.despawnPig();
        super.stopAnimation(c05158_eH);
    }

    @Override
    public void progressAnimation(C05158_eH c05158_eH, C05151_eA c05151_eA, int n, float f2) {
        if (n == 22) {
            for (int i = 0; i < 3; ++i) {
                c05158_eH.a(C03456_aOl.SMOKE, Math.random() + this.pig.lO() - 0.5, Math.random() + this.pig.lP() - 0.5, Math.random() + this.pig.lQ() - 0.5, 0.0, 0.0, 0.0);
            }
            this.despawnPig();
        }
    }

    private void spawnPig(float f2, float f3, float f4) {
        if (!this.spawnedPig) {
            this.pig = C05125_db.minecraft.kA().z(f2, f3, f4);
            this.spawnedPig = true;
        }
    }

    private void despawnPig() {
        if (this.spawnedPig) {
            C05125_db.minecraft.kA().m(this.pig);
            this.spawnedPig = false;
        }
    }
}

