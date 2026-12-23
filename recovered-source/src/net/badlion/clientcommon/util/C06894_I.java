/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.AxisAngle4f
 *  org.joml.Matrix4f
 *  org.joml.Quaternionf
 *  org.joml.Vector2f
 *  org.joml.Vector2i
 *  org.joml.Vector3d
 *  org.joml.Vector3f
 *  org.joml.Vector3i
 *  org.joml.Vector4f
 */
package net.badlion.clientcommon.util;

import net.badlion.clientcommon.util.C06893_H;
import net.badlion.clientcommon.util.C06896_J;
import net.badlion.clientcommon.util.C06897_K;
import net.badlion.clientcommon.util.C06898_L;
import net.badlion.clientcommon.util.C06899_M;
import net.badlion.clientcommon.util.C06900_N;
import net.badlion.clientcommon.util.C06901_O;
import net.badlion.clientcommon.util.C06902_P;
import net.badlion.clientcommon.util.C06904_Q;
import net.badlion.clientcommon.util.C06905_R;
import org.joml.AxisAngle4f;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector2f;
import org.joml.Vector2i;
import org.joml.Vector3d;
import org.joml.Vector3f;
import org.joml.Vector3i;
import org.joml.Vector4f;

public final class C06894_I {
    public final C06893_H<Vector2f> cDH = new C06896_J(this);
    public final C06893_H<Vector2i> cDI = new C06897_K(this);
    public final C06893_H<Vector3f> cDJ = new C06898_L(this);
    public final C06893_H<Vector3i> cDK = new C06899_M(this);
    public final C06893_H<Vector3d> cDL = new C06900_N(this);
    public final C06893_H<Vector4f> cDM = new C06901_O(this);
    public final C06893_H<Quaternionf> cDN = new C06902_P(this);
    public final C06893_H<AxisAngle4f> cDO = new C06904_Q(this);
    public final C06893_H<Matrix4f> cDP = new C06905_R(this);

    public void reset() {
        this.cDH.reset();
        this.cDI.reset();
        this.cDJ.reset();
        this.cDK.reset();
        this.cDL.reset();
        this.cDM.reset();
        this.cDN.reset();
        this.cDO.reset();
        this.cDP.reset();
    }
}

