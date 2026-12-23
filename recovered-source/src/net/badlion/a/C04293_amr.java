/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C04294_ams;
import org.joml.Vector3d;
import org.joml.Vector3dc;

@C02744_aBO
public class C04293_amr {
    public static final C04293_amr EMPTY = new C04293_amr();
    public String swapOnLocked;
    public List<N05454_a> textHolograms;
    private transient String swapOnLockedCache;
    private transient List<C04294_ams> swapOnLockedCacheList;

    public C04293_amr() {
    }

    public C04293_amr(C04293_amr c04293_amr) {
        this.swapOnLocked = c04293_amr.swapOnLocked;
        this.textHolograms = c04293_amr.textHolograms.stream().map(N05454_a::new).collect(Collectors.toList());
    }

    public List<C04294_ams> aNd() {
        if (!Objects.equals(this.swapOnLockedCache, this.swapOnLocked)) {
            this.swapOnLockedCacheList = C04294_ams.hN(this.swapOnLocked);
            this.swapOnLockedCache = this.swapOnLocked;
        }
        return this.swapOnLockedCacheList;
    }

    public List<N05454_a> aNe() {
        if (this.textHolograms == null) {
            this.textHolograms = new ArrayList<N05454_a>();
        }
        return this.textHolograms;
    }

    @C02744_aBO
    public static class N05454_a {
        public String text;
        public Vector3d pos;

        public N05454_a() {
        }

        public N05454_a(String string, Vector3d vector3d) {
            this.text = string;
            this.pos = vector3d;
        }

        public N05454_a(N05454_a n05454_a) {
            this.text = n05454_a.text;
            this.pos = new Vector3d((Vector3dc)n05454_a.pos);
        }
    }
}

