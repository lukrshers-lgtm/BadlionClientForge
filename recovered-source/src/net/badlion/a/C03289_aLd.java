/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02554_Xl;
import net.badlion.a.C03228_aKV;
import net.badlion.a.C03288_aLc;

public class C03289_aLd
extends C03288_aLc {
    @Override
    public int e(C03228_aKV c03228_aKV) {
        boolean bl = c03228_aKV.bER();
        boolean bl2 = c03228_aKV.bES();
        boolean bl3 = c03228_aKV.bET();
        boolean bl4 = c03228_aKV.bEU();
        C02554_Xl c02554_Xl = null;
        if (c03228_aKV.bFc()) {
            c02554_Xl = c03228_aKV.qx.a(c03228_aKV.cMa, 1);
            bl &= !c03228_aKV.N(c02554_Xl);
            bl2 &= !c03228_aKV.O(c02554_Xl);
            bl3 &= !c03228_aKV.P(c02554_Xl);
            bl4 &= !c03228_aKV.Q(c02554_Xl);
        }
        int n = 0;
        if (!(bl || bl2 || bl3 || bl4)) {
            n = 0;
        } else if (!bl && bl2 && !bl3 && !bl4) {
            n = 1;
        } else if (bl && bl2 && !bl3 && !bl4) {
            n = 2;
        } else if (bl && !bl2 && !bl3 && !bl4) {
            n = 3;
        } else if (!bl && !bl2 && !bl3 && bl4) {
            n = 12;
        } else if (!bl && bl2 && !bl3 && bl4) {
            n = 13;
        } else if (bl && bl2 && !bl3 && bl4) {
            n = 14;
        } else if (bl && !bl2 && !bl3 && bl4) {
            n = 15;
        } else if (!bl && !bl2 && bl3 && bl4) {
            n = 24;
        } else if (!bl && bl2 && bl3 && bl4) {
            n = 25;
        } else if (bl && bl2 && bl3 && bl4) {
            n = 26;
        } else if (bl && !bl2 && bl3 && bl4) {
            n = 27;
        } else if (!bl && !bl2 && bl3 && !bl4) {
            n = 36;
        } else if (!bl && bl2 && bl3 && !bl4) {
            n = 37;
        } else if (bl && bl2 && bl3 && !bl4) {
            n = 38;
        } else if (bl && !bl2 && bl3 && !bl4) {
            n = 39;
        }
        if (n == 0 || !c03228_aKV.cLW) {
            return n;
        }
        boolean bl5 = c03228_aKV.bEV();
        boolean bl6 = c03228_aKV.bEW();
        boolean bl7 = c03228_aKV.bEX();
        boolean bl8 = c03228_aKV.bEY();
        if (c02554_Xl != null) {
            bl5 &= !c03228_aKV.R(c02554_Xl);
            bl6 &= !c03228_aKV.S(c02554_Xl);
            bl7 &= !c03228_aKV.T(c02554_Xl);
            bl8 &= !c03228_aKV.U(c02554_Xl);
        }
        switch (n) {
            case 13: {
                if (bl8) break;
                return 4;
            }
            case 14: {
                if (!bl7 && !bl8) {
                    return 7;
                }
                if (!bl8) {
                    return 29;
                }
                if (bl7) break;
                return 31;
            }
            case 15: {
                if (bl7) break;
                return 5;
            }
            case 25: {
                if (!bl6 && !bl8) {
                    return 6;
                }
                if (!bl6) {
                    return 28;
                }
                if (bl8) break;
                return 30;
            }
            case 26: {
                if (!bl5 && bl6 && !bl7 && !bl8) {
                    return 8;
                }
                if (!bl5 && !bl6 && !bl7 && bl8) {
                    return 9;
                }
                if (bl5 && !bl6 && bl7 && !bl8) {
                    return 10;
                }
                if (bl5 && bl6 && !bl7 && !bl8) {
                    return 11;
                }
                if (bl5 && !bl6 && !bl7 && !bl8) {
                    return 20;
                }
                if (!bl5 && !bl6 && bl7 && !bl8) {
                    return 21;
                }
                if (!bl5 && !bl6 && bl7 && bl8) {
                    return 22;
                }
                if (!bl5 && bl6 && !bl7 && bl8) {
                    return 23;
                }
                if (bl5 && bl6 && bl7 && !bl8) {
                    return 32;
                }
                if (bl5 && bl6 && !bl7 && bl8) {
                    return 33;
                }
                if (!bl5 && bl6 && bl7 && !bl8) {
                    return 34;
                }
                if (bl5 && !bl6 && !bl7 && bl8) {
                    return 35;
                }
                if (bl5 && !bl6 && bl7 && bl8) {
                    return 44;
                }
                if (!bl5 && bl6 && bl7 && bl8) {
                    return 45;
                }
                if (bl5 || bl7 || bl6 || bl8) break;
                return 46;
            }
            case 27: {
                if (!bl5 && !bl7) {
                    return 19;
                }
                if (!bl7) {
                    return 41;
                }
                if (bl5) break;
                return 43;
            }
            case 37: {
                if (bl6) break;
                return 16;
            }
            case 38: {
                if (!bl5 && !bl6) {
                    return 18;
                }
                if (!bl5) {
                    return 40;
                }
                if (bl6) break;
                return 42;
            }
            case 39: {
                if (bl5) break;
                return 17;
            }
        }
        return n;
    }
}

