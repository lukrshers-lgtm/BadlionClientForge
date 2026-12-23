/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C01834_KG;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04051_aiN;
import net.badlion.a.C04053_aiP;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04056_aiS;
import net.badlion.a.C04059_aiV;
import net.badlion.a.C04170_aka;
import net.badlion.a.C04171_akb;
import net.badlion.a.C05221_fR;
import net.badlion.a.C05223_fT;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C04057_aiT
extends C04054_aiQ {
    @C02746_aBQ
    @C04056_aiS
    private final C04059_aiV subFeature = new C04059_aiV();
    @C02746_aBQ
    @C04051_aiN
    private MutableBoolean exampleEnabled = new MutableBoolean(false);
    @C02746_aBQ
    @C04051_aiN
    private C02797_aCO testColor = new C02797_aCO(-65536);
    @C02746_aBQ
    @C04051_aiN
    private C01834_KG.N02625_a exampleEnum = C01834_KG.N02625_a.CENTER;
    @C04045_aiH
    private final transient C04170_aka.N05315_a biW = new C04170_aka.N05315_a().b(Pattern.compile("\\+([\\d,]+) Coins!")).a((C04171_akb c04171_akb, Matcher matcher) -> {
        try {
            this.fd(Integer.parseInt(matcher.group(1).replace(",", "")));
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
    });

    public C04057_aiT() {
        super(C04053_aiP.FARMING);
    }

    @Override
    public List<C02584_YO<?, ?>> E(Runnable runnable) {
        return Lists.newArrayList();
    }

    @C04051_aiN
    private void aEc() {
    }

    @C04045_aiH
    private void a(C05223_fT c05223_fT) {
    }

    @C04045_aiH(aDR=C04045_aiH.N05172_a.HIGH)
    private void b(C05223_fT c05223_fT) {
    }

    @C04045_aiH(aDS=true)
    private void a(C05221_fR c05221_fR) {
    }

    private void fd(int n) {
    }

    @Override
    public boolean isEnabled() {
        return this.exampleEnabled.isTrue() && super.isEnabled();
    }
}

