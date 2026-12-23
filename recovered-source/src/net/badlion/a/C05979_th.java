/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C01883_LC;
import net.badlion.a.C04067_aid;
import net.badlion.a.C05918_sZ;

class C05979_th
implements Function<C04067_aid.N05198_a, String> {
    final /* synthetic */ C05918_sZ NY;

    C05979_th(C05918_sZ c05918_sZ) {
        this.NY = c05918_sZ;
    }

    public String b(C04067_aid.N05198_a n05198_a) {
        switch (n05198_a) {
            default: {
                return C01883_LC.b("MP4 - Custom bitrate", new Object[0]);
            }
            case MP4_HIGH: {
                return C01883_LC.b("MP4 - High quality", new Object[0]);
            }
            case MP4_MEDIUM: {
                return C01883_LC.b("MP4 - Medium quality", new Object[0]);
            }
            case MP4_LOW: {
                return C01883_LC.b("MP4 - Low quality", new Object[0]);
            }
            case MP4_LOSSLESS: {
                return C01883_LC.b("MP4 - Lossless", new Object[0]);
            }
            case MOV_CUSTOM_BITRATE: {
                return C01883_LC.b("MOV - Custom bitrate", new Object[0]);
            }
            case MOV_LOSSLESS: {
                return C01883_LC.b("MOV - Lossless", new Object[0]);
            }
            case MKV_CUSTOM_BITRATE: {
                return C01883_LC.b("MKV - Custom bitrate", new Object[0]);
            }
            case MKV_LOSSLESS: 
        }
        return C01883_LC.b("MKV - Lossless", new Object[0]);
    }

    public /* synthetic */ Object apply(Object object) {
        return this.b((C04067_aid.N05198_a)((Object)object));
    }
}

