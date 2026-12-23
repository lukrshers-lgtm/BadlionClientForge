/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.a;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02402_Us;
import net.badlion.a.C02404_Uu;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03210_aKD;
import net.badlion.a.C03633_aaT;
import net.badlion.a.C03634_aaU;
import net.badlion.a.C04906_ayU;
import net.badlion.a.C05125_db;
import net.badlion.a.C05131_dh;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C06966_az;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;

public class C03632_aaS
extends C02615_Yt {
    private static final Pattern aTT = Pattern.compile("glass_pane_top_?([a-z_]*)\\.png$");
    private static final Pattern aTU = Pattern.compile("glass_?([a-z_]*)\\.png$");
    private static final Pattern aTV = Pattern.compile("(?:mcpatcher|optifine)/ctm/(?:default/)?(?:[0-9_]*glass[_ ]?([a-z_]*)/)?([0-9]*)(\\.png)?$");
    private static final Pattern aTW = Pattern.compile("([a-z]*_?[a-z]*)(?:_stained_)?glass_pane_top?(\\.png)?$");
    private static final Pattern aTX = Pattern.compile("([a-z]*_?[a-z]*)(?:_stained_)?glass(\\.png)?$");
    private final transient C07049_cx<MutableBoolean> aTY = new C03633_aaT(this);
    private static transient boolean aTZ;
    @C02746_aBQ
    private MutableBoolean makeRegularGlassClear = new MutableBoolean(true);
    @C02746_aBQ
    private MutableBoolean makeColoredGlassClear = new MutableBoolean(true);
    @C02746_aBQ
    private MutableBoolean enableGlassBorders = new MutableBoolean(true);
    @C02746_aBQ
    private MutableBoolean enableGlassBlockConnectedTextures = new MutableBoolean(true);
    @C02746_aBQ
    private MutableBoolean enableGlassPaneConnectedTextures = new MutableBoolean(false);
    @C02746_aBQ
    private MutableDouble glassBorderTransparency = new MutableDouble(0.75);
    @C02746_aBQ
    private MutableDouble glassBorderThickness = new MutableDouble(1.0);
    @C02746_aBQ
    private boolean migratedBetterframes = false;

    public C03632_aaS() {
        super(C01883_LC.cW("Clear Glass"), C01883_LC.cW("Easily modify glass without a texture pack"), false, C02618_Yw.VISUAL);
        this.iconDimension = new C06935_aU(128, 128);
        this.forceNoLiteIcon = true;
        this.setSection(C04906_ayU.cou);
    }

    @Override
    public void init() {
        super.init();
        if (!this.migratedBetterframes) {
            this.migratedBetterframes = true;
            C06966_az c06966_az = C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().isClearGlass();
            if (c06966_az.isTrue()) {
                this.makeRegularGlassClear = new MutableBoolean(true);
                this.makeColoredGlassClear = new MutableBoolean(false);
                this.enableGlassBorders = new MutableBoolean(false);
            }
        }
        boolean bl = this.isEnabled();
        C02402_Us c02402_Us = C05125_db.minecraft;
        if (aTZ != bl && c02402_Us.kA() != null) {
            this.reloadTextures();
            aTZ = bl;
        }
    }

    @Override
    public void reset() {
        this.makeRegularGlassClear = new MutableBoolean(true);
        this.makeColoredGlassClear = new MutableBoolean(true);
        this.enableGlassBorders = new MutableBoolean(true);
        this.enableGlassBlockConnectedTextures = new MutableBoolean(true);
        this.enableGlassPaneConnectedTextures = new MutableBoolean(false);
        this.glassBorderTransparency = new MutableDouble(0.75);
        this.glassBorderThickness = new MutableDouble(1.0);
        super.reset();
    }

    @Override
    public void setEnabled(boolean bl) {
        super.setEnabled(bl);
        aTZ = bl;
        this.reloadTextures();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        c02585_YP.a(C02580_YK.GENERAL).a(new C02657_Zi(C01883_LC.b("Clear Glass", new Object[0]), this.makeRegularGlassClear, this.aTY), new C02657_Zi(C01883_LC.b("Colored Clear Glass", new Object[0]), this.makeColoredGlassClear, this.aTY));
        if (this.makeRegularGlassClear.isTrue() || this.makeColoredGlassClear.isTrue()) {
            c02585_YP.a(C02580_YK.GENERAL).a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Clear Glass Borders", new Object[0]), this.enableGlassBorders, this.aTY)});
            if (this.enableGlassBorders.isTrue()) {
                if (C05125_db.getInstance().ft() || C03210_aKD.bEz()) {
                    c02585_YP.a(C02580_YK.GENERAL).a(new C02657_Zi(C01883_LC.b("Connected Glass Block (Optifine)", new Object[0]), this.enableGlassBlockConnectedTextures, this.aTY), new C02657_Zi(C01883_LC.b("Connected Glass Pane (Optifine)", new Object[0]), this.enableGlassPaneConnectedTextures, this.aTY));
                }
                if (!C03632_aaS.apT()) {
                    c02585_YP.a(C02580_YK.GENERAL).fh(C01883_LC.b("\"World Optimization\" in BLC Settings has to be disabled in order for Border Transparency to work!", new Object[0]));
                }
                c02585_YP.a(C02580_YK.GENERAL).a(new C02661_Zm(C01883_LC.b("Glass Border Transparency", new Object[0]), this.glassBorderTransparency, 0.0f, 1.0f, 0.01f), new C02661_Zm(C01883_LC.b("Glass Border Thickness", new Object[0]), this.glassBorderThickness, 1.0f, 8.0f, 1.0f));
            }
        }
        String string = C01883_LC.b("Apply & Reload Changes", new Object[0]);
        c02585_YP.a(C02580_YK.GENERAL).b(string, (C06310_zu<?>)new C01312_AO(string).f(new C03634_aaU(this)));
        return c02585_YP.r(this);
    }

    public static C03632_aaS apP() {
        C05131_dh c05131_dh = C05125_db.getInstance().getWrapper();
        if (c05131_dh != null && c05131_dh.getActiveModProfile() != null && c05131_dh.getActiveModProfile().getClearGlass() != null) {
            return c05131_dh.getActiveModProfile().getClearGlass();
        }
        return null;
    }

    @C02746_aBQ
    public static void processGlassTextureStatic(C02474_WK c02474_WK, BufferedImage bufferedImage) {
        C03632_aaS c03632_aaS = C03632_aaS.apP();
        if (c03632_aaS != null) {
            c03632_aaS.e(c02474_WK.ait(), bufferedImage);
        }
    }

    @C02746_aBQ
    public static void processGlassTextureStatic(C02474_WK c02474_WK, C02404_Uu c02404_Uu) {
        C03632_aaS c03632_aaS = C03632_aaS.apP();
        if (c03632_aaS != null) {
            c03632_aaS.e(c02474_WK.ait(), c02404_Uu);
        }
    }

    public void e(String string, Object object) {
        Object object2;
        if (!this.isEnabled()) {
            return;
        }
        if (this.enableGlassBorders.isFalse()) {
            return;
        }
        boolean bl = false;
        N04696_b n04696_b = null;
        boolean bl2 = false;
        boolean bl3 = false;
        Object object3 = "default";
        Matcher matcher = this.fl(string);
        if (matcher.find()) {
            object2 = matcher.group(1);
            bl2 = true;
            if (!((String)object2).isEmpty()) {
                object3 = object2;
            }
        } else {
            matcher = this.fk(string);
            if (matcher.find()) {
                object2 = matcher.group(1);
                if (!((String)object2).isEmpty()) {
                    object3 = object2;
                    if (this.makeColoredGlassClear.isFalse()) {
                        return;
                    }
                } else if (this.makeRegularGlassClear.isFalse()) {
                    return;
                }
            } else {
                matcher = aTV.matcher(string);
                if (matcher.find()) {
                    object2 = matcher.group(1);
                    int n = Integer.parseInt(matcher.group(2));
                    if (!C05125_db.getInstance().fr().is1_14AndUp() && (n >= 12 && n <= 15 || n >= 28 && n <= 31 || n >= 44 && n <= 47)) {
                        return;
                    }
                    bl3 = string.contains("default");
                    n04696_b = N04696_b.getTextureFormat(n, bl3);
                    bl = true;
                    if (object2 != null && !((String)object2).isEmpty()) {
                        object3 = object2;
                        if (this.makeColoredGlassClear.isFalse()) {
                            return;
                        }
                    } else if (this.makeRegularGlassClear.isFalse()) {
                        return;
                    }
                } else {
                    return;
                }
            }
        }
        object2 = N04697_c.fromName((String)object3);
        if (object2 != null) {
            if (bl2) {
                this.b(object, ((N04697_c)((Object)object2)).getColor(this.glassBorderTransparency.floatValue()));
            } else {
                if (!bl) {
                    n04696_b = N04696_b.ZERO;
                }
                if (n04696_b == null) {
                    return;
                }
                this.a(object, ((N04697_c)((Object)object2)).getColor(this.glassBorderTransparency.floatValue()), n04696_b.getSides());
            }
        }
    }

    public Matcher fk(String string) {
        if (C05125_db.getInstance().fr().is1_14AndUp()) {
            return aTX.matcher(string);
        }
        return aTU.matcher(string);
    }

    public Matcher fl(String string) {
        if (C05125_db.getInstance().fr().is1_14AndUp()) {
            return aTW.matcher(string);
        }
        return aTT.matcher(string);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void a(Object object, int n, Set<N04695_a> set) {
        int n2;
        int n3;
        BufferedImage bufferedImage = null;
        C02404_Uu c02404_Uu = null;
        if (object instanceof BufferedImage) {
            bufferedImage = (BufferedImage)object;
        } else {
            c02404_Uu = (C02404_Uu)object;
        }
        if (bufferedImage != null) {
            n3 = bufferedImage.getWidth();
            n2 = bufferedImage.getHeight();
        } else {
            n3 = c02404_Uu.getWidth();
            n2 = c02404_Uu.getHeight();
        }
        int n4 = Math.max(1, n3 / 16);
        int n5 = Math.min(8, Math.max(1, this.glassBorderThickness.intValue()));
        n4 *= n5;
        boolean bl = set.contains((Object)N04695_a.TOP);
        boolean bl2 = set.contains((Object)N04695_a.BOTTOM);
        boolean bl3 = set.contains((Object)N04695_a.LEFT);
        boolean bl4 = set.contains((Object)N04695_a.RIGHT);
        Graphics2D graphics2D = null;
        if (bufferedImage != null) {
            graphics2D = bufferedImage.createGraphics();
        }
        try {
            if (graphics2D != null) {
                graphics2D.setColor(new Color(n, true));
                graphics2D.setComposite(AlphaComposite.Clear);
                graphics2D.fillRect(0, 0, n3, n2);
                graphics2D.setComposite(AlphaComposite.DstOver);
            } else {
                this.a(null, c02404_Uu, 0, 0, n3, n2, 0xFFFFFF);
            }
            if (bl) {
                this.a(graphics2D, c02404_Uu, n4, 0, n3 - n4 * 2, n4, n);
            }
            if (bl2) {
                this.a(graphics2D, c02404_Uu, n4, n2 - n4, n3 - n4 * 2, n4, n);
            }
            if (bl3) {
                this.a(graphics2D, c02404_Uu, 0, n4, n4, n2 - n4 * 2, n);
            }
            if (bl4) {
                this.a(graphics2D, c02404_Uu, n3 - n4, n4, n4, n2 - n4 * 2, n);
            }
            if (bl || bl3 || set.contains((Object)N04695_a.TOP_LEFT)) {
                this.a(graphics2D, c02404_Uu, 0, 0, n4, n4, n);
            }
            if (bl || bl4 || set.contains((Object)N04695_a.TOP_RIGHT)) {
                this.a(graphics2D, c02404_Uu, n3 - n4, 0, n4, n4, n);
            }
            if (bl2 || bl3 || set.contains((Object)N04695_a.BOTTOM_LEFT)) {
                this.a(graphics2D, c02404_Uu, 0, n2 - n4, n4, n4, n);
            }
            if (bl2 || bl4 || set.contains((Object)N04695_a.BOTTOM_RIGHT)) {
                this.a(graphics2D, c02404_Uu, n3 - n4, n2 - n4, n4, n4, n);
            }
        }
        finally {
            if (graphics2D != null) {
                graphics2D.dispose();
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void b(Object object, int n) {
        int n2;
        int n3;
        BufferedImage bufferedImage = null;
        C02404_Uu c02404_Uu = null;
        if (object instanceof BufferedImage) {
            bufferedImage = (BufferedImage)object;
        } else {
            c02404_Uu = (C02404_Uu)object;
        }
        if (bufferedImage != null) {
            n3 = bufferedImage.getWidth();
            n2 = bufferedImage.getHeight();
        } else {
            n3 = c02404_Uu.getWidth();
            n2 = c02404_Uu.getHeight();
        }
        int n4 = Math.max(1, n3 / 8);
        Graphics2D graphics2D = null;
        if (bufferedImage != null) {
            graphics2D = bufferedImage.createGraphics();
        }
        try {
            if (graphics2D != null) {
                graphics2D.setColor(new Color(n, true));
                graphics2D.setComposite(AlphaComposite.Clear);
                graphics2D.fillRect(0, 0, n3, n2);
                graphics2D.setComposite(AlphaComposite.DstOver);
            } else {
                this.a(null, c02404_Uu, 0, 0, n3, n2, 0xFFFFFF);
            }
            this.a(graphics2D, c02404_Uu, n3 / 2 - 1, 0, n4, n2, n);
        }
        finally {
            if (graphics2D != null) {
                graphics2D.dispose();
            }
        }
    }

    public void a(Graphics2D graphics2D, C02404_Uu c02404_Uu, int n, int n2, int n3, int n4, int n5) {
        if (graphics2D != null) {
            graphics2D.fillRect(n, n2, n3, n4);
        } else {
            c02404_Uu.e(n, n2, n3, n4, n5);
        }
    }

    @C02746_aBQ
    public static boolean isGlassResource(C02474_WK c02474_WK) {
        C03632_aaS c03632_aaS = C03632_aaS.apP();
        if (c03632_aaS == null) {
            return false;
        }
        if (!c03632_aaS.isEnabled()) {
            return false;
        }
        if (c03632_aaS.enableGlassBorders.isFalse()) {
            return false;
        }
        return c02474_WK.ait().contains("glass");
    }

    @C02746_aBQ
    public static String[] filterFileNames(String[] stringArray) {
        C03632_aaS c03632_aaS = C03632_aaS.apP();
        if (c03632_aaS == null) {
            return stringArray;
        }
        if (!c03632_aaS.isEnabled()) {
            return stringArray;
        }
        if (c03632_aaS.enableGlassBorders.isFalse()) {
            return stringArray;
        }
        ArrayList<String> arrayList = new ArrayList<String>(Arrays.asList(stringArray));
        boolean bl = c03632_aaS.enableGlassBlockConnectedTextures.getValue() == false;
        boolean bl2 = c03632_aaS.enableGlassPaneConnectedTextures.getValue() == false;
        Iterator iterator = arrayList.iterator();
        while (iterator.hasNext()) {
            String string = (String)iterator.next();
            boolean bl3 = string.contains("glass");
            if (!bl3) continue;
            if (!string.contains("default")) {
                iterator.remove();
                continue;
            }
            if (string.contains("pane")) {
                if (!bl2) continue;
                iterator.remove();
                continue;
            }
            if (!bl) continue;
            iterator.remove();
        }
        return arrayList.toArray(new String[0]);
    }

    public MutableBoolean apQ() {
        return this.enableGlassBorders;
    }

    public MutableBoolean apR() {
        return this.makeRegularGlassClear;
    }

    public MutableBoolean apS() {
        return this.makeColoredGlassClear;
    }

    public static boolean apT() {
        C02608_Ym c02608_Ym;
        C05125_db c05125_db = C05125_db.getInstance();
        if (c05125_db != null && (c02608_Ym = c05125_db.getActiveModProfile()) != null) {
            return c02608_Ym.getBetterframesConfig().getWorldOptimization().isFalse();
        }
        return false;
    }

    public static enum N04695_a {
        TOP,
        RIGHT,
        BOTTOM,
        LEFT,
        TOP_LEFT,
        TOP_RIGHT,
        BOTTOM_RIGHT,
        BOTTOM_LEFT;

    }

    public static enum N04696_b {
        ZERO(N04695_a.LEFT, N04695_a.TOP, N04695_a.RIGHT, N04695_a.BOTTOM),
        ONE(N04695_a.LEFT, N04695_a.TOP, N04695_a.BOTTOM),
        TWO(N04695_a.TOP, N04695_a.BOTTOM),
        THREE(N04695_a.TOP, N04695_a.RIGHT, N04695_a.BOTTOM),
        FOUR(N04695_a.LEFT, N04695_a.TOP, N04695_a.BOTTOM_RIGHT),
        FIVE(N04695_a.RIGHT, N04695_a.TOP, N04695_a.BOTTOM_LEFT),
        SIX(N04695_a.LEFT, N04695_a.TOP_RIGHT, N04695_a.BOTTOM_RIGHT),
        SEVEN(N04695_a.TOP, N04695_a.BOTTOM_LEFT, N04695_a.BOTTOM_RIGHT),
        EIGHT(N04695_a.TOP_LEFT, N04695_a.BOTTOM_LEFT, N04695_a.BOTTOM_RIGHT),
        NINE(N04695_a.TOP_LEFT, N04695_a.BOTTOM_LEFT, N04695_a.TOP_RIGHT),
        TEN(N04695_a.BOTTOM_RIGHT, N04695_a.TOP_RIGHT),
        ELEVEN(N04695_a.BOTTOM_RIGHT, N04695_a.BOTTOM_LEFT),
        TWELVE(N04695_a.LEFT, N04695_a.TOP, N04695_a.RIGHT),
        THIRTEEN(N04695_a.LEFT, N04695_a.TOP),
        FOURTEEN(N04695_a.TOP),
        FIFTEEN(N04695_a.TOP, N04695_a.RIGHT),
        SIXTEEN(N04695_a.LEFT, N04695_a.BOTTOM, N04695_a.TOP_RIGHT),
        SEVENTEEN(N04695_a.RIGHT, N04695_a.BOTTOM, N04695_a.TOP_LEFT),
        EIGHTEEN(N04695_a.TOP_LEFT, N04695_a.BOTTOM, N04695_a.TOP_RIGHT),
        NINETEEN(N04695_a.TOP_LEFT, N04695_a.BOTTOM_LEFT, N04695_a.RIGHT),
        TWENTY(N04695_a.TOP_RIGHT, N04695_a.BOTTOM_RIGHT, N04695_a.BOTTOM_LEFT),
        TWENTY_ONE(N04695_a.TOP_RIGHT, N04695_a.BOTTOM_RIGHT, N04695_a.TOP_LEFT),
        TWENTY_TWO(N04695_a.TOP_RIGHT, N04695_a.TOP_LEFT),
        TWENTY_THREE(N04695_a.BOTTOM_LEFT, N04695_a.TOP_LEFT),
        TWENTY_FOUR(N04695_a.LEFT, N04695_a.RIGHT),
        TWENTY_FIVE(N04695_a.LEFT),
        TWENTY_SIX(new N04695_a[0]),
        TWENTY_SEVEN(N04695_a.RIGHT),
        TWENTY_EIGHT(N04695_a.LEFT, N04695_a.TOP_RIGHT),
        TWENTY_NINE(N04695_a.TOP, N04695_a.BOTTOM_RIGHT),
        THIRTY(N04695_a.LEFT, N04695_a.BOTTOM_RIGHT),
        THIRTY_ONE(N04695_a.TOP, N04695_a.BOTTOM_LEFT),
        THIRTY_TWO(N04695_a.BOTTOM_RIGHT),
        THIRTY_THREE(N04695_a.BOTTOM_LEFT),
        THIRTY_FOUR(N04695_a.BOTTOM_RIGHT, N04695_a.TOP_LEFT),
        THIRTY_FIVE(N04695_a.BOTTOM_LEFT, N04695_a.TOP_RIGHT),
        THIRTY_SIX(N04695_a.LEFT, N04695_a.RIGHT, N04695_a.BOTTOM),
        THIRTY_SEVEN(N04695_a.LEFT, N04695_a.BOTTOM),
        THIRTY_EIGHT(N04695_a.BOTTOM),
        THIRTY_NINE(N04695_a.RIGHT, N04695_a.BOTTOM),
        FORTY(N04695_a.TOP_LEFT, N04695_a.BOTTOM),
        FORTY_ONE(N04695_a.BOTTOM_LEFT, N04695_a.RIGHT),
        FORTY_TWO(N04695_a.TOP_RIGHT, N04695_a.BOTTOM),
        FORTY_THREE(N04695_a.TOP_LEFT, N04695_a.RIGHT),
        FORTY_FOUR(N04695_a.TOP_RIGHT),
        FORTY_FIVE(N04695_a.TOP_LEFT),
        FORTY_SIX(N04695_a.TOP_LEFT, N04695_a.TOP_RIGHT, N04695_a.BOTTOM_LEFT, N04695_a.BOTTOM_RIGHT);

        private Set<N04695_a> sides;

        private N04696_b(N04695_a ... n04695_aArray) {
            this.sides = n04695_aArray.length == 0 ? EnumSet.noneOf(N04695_a.class) : EnumSet.of(n04695_aArray[0], n04695_aArray);
        }

        public static N04696_b getTextureFormat(int n, boolean bl) {
            if (bl && !C05125_db.getInstance().fr().is1_14AndUp()) {
                if (n >= 16) {
                    n -= 4;
                }
                if (n >= 28) {
                    n -= 4;
                }
                if (n >= 40) {
                    n -= 4;
                }
            }
            if (n < 0 || n >= N04696_b.values().length) {
                return null;
            }
            return N04696_b.values()[n];
        }

        public Set<N04695_a> getSides() {
            return this.sides;
        }
    }

    public static enum N04698_d {
        GLASS,
        GLASS_PANE;

    }

    public static enum N04697_c {
        DEFAULT(254, 254, 254),
        TINTED(58, 12, 46),
        BLACK(25, 25, 25),
        BLUE(51, 76, 178),
        BROWN(102, 76, 51),
        CYAN(76, 127, 153),
        GRAY(76, 76, 76),
        GREEN(102, 127, 51),
        LIGHT_BLUE(102, 153, 216),
        LIME(127, 204, 25),
        MAGENTA(178, 76, 216),
        ORANGE(216, 127, 51),
        PINK(242, 127, 165),
        PURPLE(127, 63, 178),
        RED(153, 51, 51),
        SILVER(153, 153, 153),
        WHITE(255, 255, 255),
        YELLOW(229, 229, 51);

        private int r;
        private int g;
        private int b;

        private N04697_c(int n2, int n3, int n4) {
            this.r = n2;
            this.g = n3;
            this.b = n4;
        }

        public static N04697_c fromName(String string) {
            for (N04697_c n04697_c : N04697_c.values()) {
                if (!n04697_c.name().equalsIgnoreCase(string)) continue;
                return n04697_c;
            }
            if (string.equalsIgnoreCase("light_gray")) {
                return SILVER;
            }
            if (string.equalsIgnoreCase("tinted_")) {
                return TINTED;
            }
            return null;
        }

        public int getColor(float f2) {
            if (f2 < 0.0f) {
                f2 = 0.0f;
            }
            if ((double)f2 > 1.0) {
                f2 = 1.0f;
            }
            if (C05125_db.getInstance().fr().is1_14AndUp()) {
                return C06910_W.S((int)(f2 * 255.0f), this.b, this.g, this.r);
            }
            return C06910_W.S((int)(f2 * 255.0f), this.r, this.g, this.b);
        }
    }
}

