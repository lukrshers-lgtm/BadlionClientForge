/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableFloat
 *  org.apache.commons.lang3.mutable.MutableLong
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.mlomb.freetypejni.Bitmap;
import com.mlomb.freetypejni.Face;
import com.mlomb.freetypejni.GlyphSlot;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import net.badlion.a.C01841_KN;
import net.badlion.a.C01945_ML;
import net.badlion.a.C01947_MN;
import net.badlion.a.C01948_MO;
import net.badlion.a.C01950_MQ;
import net.badlion.a.C01951_MR;
import net.badlion.a.C01959_MZ;
import net.badlion.a.C02013_Na;
import net.badlion.a.C05125_db;
import org.apache.commons.lang3.mutable.MutableFloat;
import org.apache.commons.lang3.mutable.MutableLong;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C01949_MP {
    private static final Logger LOGGER = LogManager.getLogger(C01949_MP.class);
    public static final int ayS = 1;
    public static final int ayT = 2;
    private static final int ayU = 3;
    private static final float ayV = 0.125f;
    private static final int ayW = 15;
    public static final C01959_MZ ayX = new C01959_MZ(new byte[]{-1}, 1, 1, 1, 1, 0, 0, 0.0f, false);
    private final MutableLong ayY = new MutableLong();
    private final MutableFloat ayZ = new MutableFloat();
    private final C01947_MN aza;
    private final C01947_MN azb;
    private final C01947_MN azc;
    private final C01947_MN azd;
    private final int aze;
    private final Map<MutableLong, C01945_ML> azf;
    private final Map<MutableFloat, N02761_a> azg;
    private final Map<MutableFloat, List<N02762_b>> azh;
    private C01951_MR azi;
    private C01945_ML azj;

    public C01949_MP(C01947_MN c01947_MN, C01947_MN c01947_MN2, C01947_MN c01947_MN3, C01947_MN c01947_MN4, int n) {
        this.aza = c01947_MN;
        this.azb = c01947_MN2;
        this.azc = c01947_MN3;
        this.azd = c01947_MN4;
        this.azf = new HashMap<MutableLong, C01945_ML>();
        this.azg = new HashMap<MutableFloat, N02761_a>();
        this.azh = new HashMap<MutableFloat, List<N02762_b>>();
        this.aze = n;
    }

    public C01945_ML d(int n, int n2, float f2) {
        long l = (long)(n | (n2 & 3) << 28) | (long)Float.floatToRawIntBits(f2) << 32;
        MutableLong mutableLong = this.ayY;
        mutableLong.setValue(l);
        C01945_ML c01945_ML = this.azf.get(mutableLong);
        if (c01945_ML == null) {
            c01945_ML = this.f(n, n2, f2);
            this.azf.put(new MutableLong(l), c01945_ML);
        }
        return c01945_ML;
    }

    public C01945_ML e(int n, int n2, float f2) {
        C01945_ML c01945_ML = this.d(n, n2, f2);
        if (c01945_ML == null || c01945_ML.isEmpty()) {
            return new C01945_ML(true, C01841_KN.aqb);
        }
        C01959_MZ c01959_MZ = c01945_ML.Ps();
        List<N02762_b> list = this.bI(f2);
        if (!list.isEmpty()) {
            int n3 = Collections.binarySearch(list, new N02762_b('\u0000', c01959_MZ.getAdvance()));
            if (n3 < 0) {
                n3 = -(n3 + 1);
            }
            while (n3 < list.size() && !(c01959_MZ.getAdvance() < list.get(n3).getAdvance())) {
                ++n3;
            }
            if (n3 > 0) {
                int n4 = C01841_KN.aqc.nextInt(n3);
                C01945_ML c01945_ML2 = this.d(list.get(n4).getChar(), n2, f2);
                if (c01945_ML2.isEmpty()) {
                    ListIterator<N02762_b> listIterator = list.listIterator(n4);
                    listIterator.next();
                    listIterator.remove();
                }
                return c01945_ML2;
            }
        }
        return new C01945_ML(true, C01841_KN.aqb);
    }

    public void a(C01945_ML c01945_ML) {
        if (c01945_ML.isLoaded()) {
            return;
        }
        C01951_MR c01951_MR = this.Px();
        if (!c01951_MR.b(c01945_ML)) {
            c01951_MR.release();
            int n = c01951_MR.getSize();
            boolean bl = c01951_MR == C05125_db.customFontManager.Lw();
            c01951_MR = new C01951_MR(c01951_MR);
            if (bl) {
                C05125_db.customFontManager.a(n, c01951_MR);
            } else {
                this.azi = c01951_MR;
                for (C02013_Na c02013_Na : C05125_db.customFontManager.aqi.values()) {
                    c02013_Na.aq(n, c01951_MR.getSize());
                }
                C05125_db.customFontManager.aql = true;
            }
            if (!c01951_MR.b(c01945_ML)) {
                c01945_ML.setEmpty(true);
            }
        }
        c01945_ML.dk(true);
    }

    public float a(float f2, C01948_MO c01948_MO) {
        N02761_a n02761_a = this.bJ(f2);
        switch (c01948_MO) {
            case ASCENT: {
                return n02761_a.getAscent();
            }
            case X_HEIGHT: {
                return n02761_a.Pz();
            }
            case M_HEIGHT: {
                return n02761_a.PA();
            }
            case DESCENT: {
                return n02761_a.getDescent();
            }
        }
        return 0.0f;
    }

    private List<N02762_b> bI(float f2) {
        int n;
        MutableFloat mutableFloat = this.ayZ;
        mutableFloat.setValue(f2);
        List<N02762_b> list = this.azh.get(mutableFloat);
        if (list != null) {
            return list;
        }
        list = new ArrayList<N02762_b>();
        this.azh.put(new MutableFloat((Number)mutableFloat), list);
        for (n = 32; n < 4095; n = (char)(n + '\u0001')) {
            C01959_MZ c01959_MZ;
            if (Character.isWhitespace((char)n) || (c01959_MZ = this.a(n, 0, f2, true)) == null || c01959_MZ.getAdvance() == 0.0f) continue;
            list.add(new N02762_b((char)n, c01959_MZ.getAdvance()));
        }
        if (list.isEmpty()) {
            LOGGER.error("No glyphs loaded at font size {}.", (Object)Float.valueOf(f2));
            return list;
        }
        Collections.shuffle(list);
        Collections.sort(list);
        n = 0;
        int n2 = 0;
        float f3 = list.get(0).getAdvance();
        float f4 = f2 * 0.125f;
        while (n < list.size()) {
            float f5 = list.get(n).getAdvance();
            while (f5 - f3 > f4) {
                f3 = list.get(++n2).getAdvance();
            }
            if (n - n2 > 15) {
                list.remove(n);
                continue;
            }
            ++n;
        }
        return list;
    }

    public N02761_a bJ(float f2) {
        MutableFloat mutableFloat = this.ayZ;
        mutableFloat.setValue(f2);
        N02761_a n02761_a = this.azg.get(mutableFloat);
        if (n02761_a == null) {
            n02761_a = new N02761_a(this.j(false, false), f2, null);
            this.azg.put(new MutableFloat(f2), n02761_a);
        }
        return n02761_a;
    }

    private C01945_ML f(int n, int n2, float f2) {
        C01959_MZ c01959_MZ = this.a(n, n2, f2, false);
        if (c01959_MZ == null || c01959_MZ.PU() <= 0 || c01959_MZ.PV() <= 0) {
            return new C01945_ML(true, c01959_MZ == null ? C01841_KN.aqb : c01959_MZ);
        }
        return new C01945_ML(false, c01959_MZ);
    }

    private C01959_MZ a(int n, int n2, float f2, boolean bl) {
        int n3;
        boolean bl2;
        boolean bl3 = (n2 & 1) != 0;
        C01947_MN c01947_MN = this.j(bl3, bl2 = (n2 & 2) != 0);
        if (c01947_MN == this.azb) {
            bl3 = false;
        } else if (c01947_MN == this.aza) {
            bl3 = false;
        }
        c01947_MN.bH(f2);
        GlyphSlot glyphSlot = null;
        for (Face face : c01947_MN.Pw()) {
            n3 = face.getCharIndex(n);
            if (n3 == 0 || face.loadGlyph(n3, 4 | this.aze)) continue;
            glyphSlot = face.getGlyphSlot();
        }
        if (glyphSlot == null) {
            return null;
        }
        if (bl) {
            return new C01959_MZ(null, 0, 0, 0, 0, 0, 0, (float)glyphSlot.getAdvance().getX() / 64.0f, false);
        }
        Bitmap bitmap = glyphSlot.getBitmap();
        int n4 = bitmap.getWidth();
        n3 = bitmap.getRows();
        int n5 = glyphSlot.getBitmapTop();
        byte[] byArray = new byte[n4 * n3];
        try {
            bitmap.getBuffer().get(byArray);
        }
        catch (Exception exception) {
            C05125_db.jZ = "char code " + n + " " + (char)n + " font " + c01947_MN.debugName + " style " + n2 + " size " + f2 + " width " + n4 + " rows " + n3 + " pitch " + bitmap.getPitch() + " ptr " + bitmap.getPointer();
            throw exception;
        }
        return new C01959_MZ(byArray, n4, n3, n4 + (bl3 ? 1 : 0), n3, glyphSlot.getBitmapLeft(), n5, (float)glyphSlot.getAdvance().getX() / 64.0f, bl3);
    }

    private C01947_MN j(boolean bl, boolean bl2) {
        if (bl) {
            if (bl2) {
                if (this.azd != null) {
                    return this.azd;
                }
                if (this.azc != null) {
                    return this.azc;
                }
                if (this.azb != null) {
                    return this.azb;
                }
                return this.aza;
            }
            if (this.azb != null) {
                return this.azb;
            }
            return this.aza;
        }
        if (bl2) {
            if (this.azc != null) {
                return this.azc;
            }
            return this.aza;
        }
        return this.aza;
    }

    public void release() {
        for (Face face : this.aza.Pw()) {
            face.delete();
        }
        if (this.azi != null) {
            this.azi.release();
        }
    }

    public C01951_MR Px() {
        return this.azi != null ? this.azi : C05125_db.customFontManager.Lw();
    }

    public void init() {
        this.azi = new C01951_MR(null);
    }

    public C01945_ML Py() {
        if (this.azj == null) {
            this.azj = new C01945_ML(false, ayX);
            this.a(this.azj);
        }
        return this.azj;
    }

    private static class N02762_b
    implements Comparable<N02762_b> {
        private final char azr;
        private final float advance;

        public N02762_b(char c2, float f2) {
            this.azr = c2;
            this.advance = f2;
        }

        public char getChar() {
            return this.azr;
        }

        public float getAdvance() {
            return this.advance;
        }

        public int a(N02762_b n02762_b) {
            return Float.compare(this.advance, n02762_b.advance);
        }

        @Override
        public /* synthetic */ int compareTo(Object object) {
            return this.a((N02762_b)object);
        }
    }

    public class N02761_a {
        private final float size;
        private final float ascent;
        private final float descent;
        private final float azl;
        private final float azm;
        private final float azn;
        private Integer azo;
        private Integer azp;

        private N02761_a(C01947_MN c01947_MN, float f2) {
            this.size = f2;
            Face face = c01947_MN.Pw().get(0);
            float f3 = f2 / (float)face.getUnitsPerEM();
            this.ascent = (float)face.getAscender() * f3;
            this.descent = (float)face.getDescender() * f3;
            this.azl = (float)face.getHeight() * f3;
            this.azm = (float)face.getUnderlinePosition() * f3;
            this.azn = (float)face.getUnderlineThickness() * f3;
        }

        public float getAscent() {
            return this.ascent;
        }

        public int Pz() {
            if (this.azo == null) {
                this.azo = C01949_MP.this.d(120, 0, this.size).Ps().PX();
            }
            return this.azo;
        }

        public int PA() {
            if (this.azp == null) {
                this.azp = C01949_MP.this.d(77, 0, this.size).Ps().PX();
            }
            return this.azp;
        }

        public float getDescent() {
            return this.descent;
        }

        public float PB() {
            return this.azl;
        }

        public float PC() {
            return this.azm;
        }

        public float getUnderlineThickness() {
            return this.azn;
        }

        /* synthetic */ N02761_a(C01947_MN c01947_MN, float f2, C01950_MQ c01950_MQ) {
            this(c01947_MN, f2);
        }
    }
}

