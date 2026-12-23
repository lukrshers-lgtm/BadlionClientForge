/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C05152_eB;
import net.badlion.a.C05155_eE;

public class C05153_eC {
    public byte pQ;
    public byte pR;
    public List<C05155_eE> pS = new ArrayList<C05155_eE>();

    public C05153_eC(String string, int n) {
        this.pQ = this.aj(string);
        this.pR = (byte)n;
    }

    private byte aj(String string) {
        switch (string) {
            case "location": {
                return 1;
            }
            case "rotation": {
                return 2;
            }
            case "scale": {
                return 3;
            }
        }
        return 0;
    }

    public float v(float f2) {
        int n = this.pS.size();
        if (n <= 0) {
            return 0.0f;
        }
        if (n == 1) {
            return this.pS.get((int)0).value;
        }
        C05155_eE c05155_eE = this.pS.get(0);
        if ((float)c05155_eE.pT > f2) {
            return c05155_eE.value;
        }
        for (int i = 0; i < n; ++i) {
            c05155_eE = this.pS.get(i);
            if (!((float)c05155_eE.pT > f2) || i == 0) continue;
            C05155_eE c05155_eE2 = this.pS.get(i - 1);
            float f3 = (f2 - (float)c05155_eE2.pT) / (float)(c05155_eE.pT - c05155_eE2.pT);
            return c05155_eE2.a(f3, c05155_eE);
        }
        return c05155_eE.value;
    }

    public C05155_eE b(float f2, boolean bl) {
        int n = this.pS.size();
        if (n == 0) {
            return null;
        }
        if (n == 1) {
            return this.pS.get(0);
        }
        C05155_eE c05155_eE = null;
        for (int i = 0; i < n; ++i) {
            c05155_eE = this.pS.get(i);
            if (!((float)c05155_eE.pT > f2) || i == 0) continue;
            return bl ? c05155_eE : this.pS.get(i - 1);
        }
        return c05155_eE;
    }

    public void a(C05152_eB c05152_eB, float f2) {
        if (this.pQ == 1) {
            if (this.pR == 0) {
                c05152_eB.x = this.v(f2);
            } else if (this.pR == 1) {
                c05152_eB.y = this.v(f2);
            } else if (this.pR == 2) {
                c05152_eB.z = this.v(f2);
            }
        } else if (this.pQ == 2) {
            if (this.pR == 0) {
                c05152_eB.pA = this.v(f2);
            } else if (this.pR == 1) {
                c05152_eB.pB = this.v(f2);
            } else if (this.pR == 2) {
                c05152_eB.pC = this.v(f2);
            }
        } else if (this.pQ == 3) {
            if (this.pR == 0) {
                c05152_eB.dK = this.v(f2);
            } else if (this.pR == 1) {
                c05152_eB.dL = this.v(f2);
            } else if (this.pR == 2) {
                c05152_eB.dM = this.v(f2);
            }
        }
    }

    public void a(C05152_eB c05152_eB, float f2, float f3) {
        float f4 = this.v(f2);
        if (this.pQ == 1) {
            if (this.pR == 0) {
                c05152_eB.x = f4 + (c05152_eB.x - f4) * f3;
            } else if (this.pR == 1) {
                c05152_eB.y = f4 + (c05152_eB.y - f4) * f3;
            } else if (this.pR == 2) {
                c05152_eB.z = f4 + (c05152_eB.z - f4) * f3;
            }
        } else if (this.pQ == 2) {
            if (this.pR == 0) {
                c05152_eB.pA = f4 + (c05152_eB.pA - f4) * f3;
            } else if (this.pR == 1) {
                c05152_eB.pB = f4 + (c05152_eB.pB - f4) * f3;
            } else if (this.pR == 2) {
                c05152_eB.pC = f4 + (c05152_eB.pC - f4) * f3;
            }
        } else if (this.pQ == 3) {
            if (this.pR == 0) {
                c05152_eB.dK = f4 + (c05152_eB.dK - f4) * f3;
            } else if (this.pR == 1) {
                c05152_eB.dL = f4 + (c05152_eB.dL - f4) * f3;
            } else if (this.pR == 2) {
                c05152_eB.dM = f4 + (c05152_eB.dM - f4) * f3;
            }
        }
    }
}

