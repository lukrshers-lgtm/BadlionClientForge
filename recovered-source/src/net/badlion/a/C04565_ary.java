/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.jetbrains.annotations.Nullable
 *  org.joml.Vector3ic
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04049_aiL;
import net.badlion.a.C04051_aiN;
import net.badlion.a.C04053_aiP;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04238_alp;
import net.badlion.a.C04282_amg;
import net.badlion.a.C04289_amn;
import net.badlion.a.C04305_anC;
import net.badlion.a.C04307_anE;
import net.badlion.a.C04354_anz;
import net.badlion.a.C04451_apq;
import net.badlion.a.C04566_arz;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05228_fY;
import net.badlion.clientcommon.util.C07034_ci;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3ic;

public class C04565_ary
extends C04054_aiQ {
    private static final C04305_anC<?> bTK = C04307_anE.ic("glaciteTunnels");
    private static final Map<C04451_apq, List<Vector3ic>> bTL = new C04566_arz();
    private static final C02797_aCO brq = new C02797_aCO(-16711936);
    private static final C02797_aCO bTM = new C02797_aCO(0x5500FF00);
    @C02746_aBQ
    @C04051_aiN
    private MutableBoolean enabled = new MutableBoolean(true);
    @C02746_aBQ
    @C04051_aiN
    private C04289_amn lineStyle = C04289_amn.ARROW_DASHED;
    @Nullable
    private transient C04451_apq bTN = null;
    @Nullable
    private transient List<int[]> bTO = null;

    public C04565_ary() {
        super(C04053_aiP.MINING);
    }

    @Override
    public C02584_YO<?, ?> B(Runnable runnable) {
        return new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Glacite Tunnels Commission Waypoints", new Object[0]), this.enabled, mutableBoolean -> runnable.run()), this.aDW(), runnable).b(this.enabled.isTrue(), new C02654_Zf<C04289_amn>(C01883_LC.b("Pathfind Display Type", new Object[0]), this.lineStyle, C04289_amn.values(), c04289_amn -> {
            this.lineStyle = c04289_amn;
        }, C04289_amn::getDisplayName));
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && this.enabled.getValue() != false && C04617_asx.getCurrentLocation() != null && C04617_asx.getCurrentLocation().isGlaciteMineshaftsArea() && C04617_asx.getCurrentLocation() != C04617_asx.GLACITE_MINESHAFT;
    }

    /*
     * Exception decompiling
     */
    @C04049_aiL(aDU=5)
    private void update() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.UnsupportedOperationException
         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.NewAnonymousArray.getDimSize(NewAnonymousArray.java:142)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.LambdaRewriter.isNewArrayLambda(LambdaRewriter.java:455)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.LambdaRewriter.rewriteDynamicExpression(LambdaRewriter.java:409)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.LambdaRewriter.rewriteDynamicExpression(LambdaRewriter.java:167)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.LambdaRewriter.rewriteExpression(LambdaRewriter.java:105)
         *     at org.benf.cfr.reader.bytecode.analysis.parse.rewriters.ExpressionRewriterHelper.applyForwards(ExpressionRewriterHelper.java:12)
         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractMemberFunctionInvokation.applyExpressionRewriterToArgs(AbstractMemberFunctionInvokation.java:101)
         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractMemberFunctionInvokation.applyExpressionRewriter(AbstractMemberFunctionInvokation.java:88)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.LambdaRewriter.rewriteExpression(LambdaRewriter.java:103)
         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractMemberFunctionInvokation.applyExpressionRewriter(AbstractMemberFunctionInvokation.java:87)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.LambdaRewriter.rewriteExpression(LambdaRewriter.java:103)
         *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.StructuredAssignment.rewriteExpressions(StructuredAssignment.java:146)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.LambdaRewriter.rewrite(LambdaRewriter.java:88)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.rewriteLambdas(Op04StructuredStatement.java:1137)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:912)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private List<C04451_apq> aZo() {
        return C04083_ait.bhB.iA("Commissions").map(c04447_apm -> {
            HashSet<C04451_apq> hashSet = new HashSet<C04451_apq>();
            for (String string2 : c04447_apm.keySet()) {
                if (!string2.endsWith("Gemstone Collector") || !c04447_apm.iF(string2).map(string -> !string.contains("DONE")).orElse(false).booleanValue()) continue;
                for (C04451_apq c04451_apq : bTL.keySet()) {
                    if (!string2.toLowerCase(Locale.ROOT).startsWith(c04451_apq.getName().toLowerCase(Locale.ROOT))) continue;
                    hashSet.add(c04451_apq);
                }
            }
            return new ArrayList(hashSet);
        }).orElse(new ArrayList());
    }

    @C04045_aiH
    private void c(C05228_fY c05228_fY) {
        if (this.bTO == null || this.bTO.isEmpty() || this.bTN == null) {
            return;
        }
        int[] nArray = this.bTO.get(this.bTO.size() - 1);
        C07034_ci.a((double)nArray[0], (double)nArray[1], (double)nArray[2], 1.0, 1.0, 1.0, brq, false, 2.0f, true, c05228_fY.lY());
        C07034_ci.a((double)nArray[0], (double)nArray[1], (double)nArray[2], 1.0, 1.0, 1.0, bTM, true, true, c05228_fY.lY());
        C07034_ci.a((double)nArray[0] + 0.5, (double)nArray[1] + 1.5, (double)nArray[2] + 0.5, this.bTN.getName(), false, true, false, true, brq, c05228_fY.lY());
        if (this.lineStyle != C04289_amn.NONE) {
            C04282_amg.a(this.bTO, null, this.lineStyle, brq, c05228_fY.lY());
        }
    }

    private C04354_anz<?> a(C04451_apq c04451_apq) {
        List<Vector3ic> list = bTL.get((Object)c04451_apq);
        if (list == null) {
            return C04354_anz.aPV();
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        int n = (int)Math.floor(c02374_UQ.lO());
        int n2 = (int)Math.floor(c02374_UQ.lP());
        int n3 = (int)Math.floor(c02374_UQ.lQ());
        double d2 = Double.MAX_VALUE;
        C04354_anz<Object> c04354_anz = C04354_anz.aPV();
        for (Vector3ic vector3ic : list) {
            double d3;
            C04354_anz<?> c04354_anz2 = bTK.a(n, n2, n3, vector3ic.x(), vector3ic.y(), vector3ic.z(), d2);
            if (!c04354_anz2.isSuccess() || !((d3 = c04354_anz2.length()) < d2)) continue;
            d2 = d3;
            c04354_anz = c04354_anz2;
        }
        return c04354_anz;
    }
}

