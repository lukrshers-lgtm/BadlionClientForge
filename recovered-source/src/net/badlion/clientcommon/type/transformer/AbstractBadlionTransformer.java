/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.objectweb.asm.ClassReader
 *  org.objectweb.asm.ClassVisitor
 *  org.objectweb.asm.ClassWriter
 */
package net.badlion.clientcommon.type.transformer;

import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C02746_aBQ;
import net.badlion.clientcommon.main.Launch;
import net.badlion.clientcommon.type.transformer.C06877_a;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassWriter;

@C02746_aBQ
public class AbstractBadlionTransformer {
    protected static Map<String, C06877_a> classVisitorMap = new HashMap<String, C06877_a>();

    /*
     * Exception decompiling
     */
    protected byte[] overwriteClass(String var1_1, byte[] var2_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 3 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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

    public static String getClassName(Class clazz) {
        return clazz.getName().replace(".", "/");
    }

    protected static void registerClassVisitor(C06877_a c06877_a) {
        classVisitorMap.put(AbstractBadlionTransformer.getClassName(c06877_a.bzL()), c06877_a);
    }

    protected static C06877_a newBadlionClassVisitor(Class clazz, int n) {
        return AbstractBadlionTransformer.newBadlionClassVisitor(clazz, n, false);
    }

    protected static C06877_a newBadlionClassVisitor(Class clazz, int n, boolean bl) {
        return AbstractBadlionTransformer.newBadlionClassVisitor(clazz, n, bl, false);
    }

    protected static C06877_a newBadlionClassVisitor(Class clazz, int n, boolean bl, boolean bl2) {
        ClassWriter classWriter = new ClassWriter(bl2 ? 2 : 1);
        return new C06877_a(n, classWriter, bl, clazz);
    }

    protected byte[] handleTransform(String string, byte[] byArray) {
        System.out.println("BLC: Transformer class " + string);
        C06877_a c06877_a = classVisitorMap.get(string);
        return this.handleClassVisitor(c06877_a.bzI(), c06877_a, byArray, c06877_a.bzJ());
    }

    private byte[] handleClassVisitor(ClassWriter classWriter, ClassVisitor classVisitor, byte[] byArray) {
        return this.handleClassVisitor(classWriter, classVisitor, byArray, false);
    }

    protected byte[] handleClassVisitor(ClassWriter classWriter, ClassVisitor classVisitor, byte[] byArray, boolean bl) {
        if (!bl && !Launch.OPTIFINE_LOADED) {
            return byArray;
        }
        ClassReader classReader = new ClassReader(byArray);
        classReader.accept(classVisitor, 0);
        return classWriter.toByteArray();
    }
}

