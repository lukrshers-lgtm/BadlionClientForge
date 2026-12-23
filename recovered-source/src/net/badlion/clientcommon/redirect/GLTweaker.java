/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.objectweb.asm.ClassReader
 *  org.objectweb.asm.ClassVisitor
 *  org.objectweb.asm.ClassWriter
 *  org.objectweb.asm.Handle
 *  org.objectweb.asm.Type
 *  org.objectweb.asm.tree.AbstractInsnNode
 *  org.objectweb.asm.tree.ClassNode
 *  org.objectweb.asm.tree.FieldInsnNode
 *  org.objectweb.asm.tree.FrameNode
 *  org.objectweb.asm.tree.InsnList
 *  org.objectweb.asm.tree.InsnNode
 *  org.objectweb.asm.tree.IntInsnNode
 *  org.objectweb.asm.tree.InvokeDynamicInsnNode
 *  org.objectweb.asm.tree.JumpInsnNode
 *  org.objectweb.asm.tree.LabelNode
 *  org.objectweb.asm.tree.LdcInsnNode
 *  org.objectweb.asm.tree.LineNumberNode
 *  org.objectweb.asm.tree.MethodInsnNode
 *  org.objectweb.asm.tree.MethodNode
 *  org.objectweb.asm.tree.TypeInsnNode
 *  org.objectweb.asm.tree.VarInsnNode
 */
package net.badlion.clientcommon.redirect;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import net.badlion.a.C02746_aBQ;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Handle;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.FrameNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.IntInsnNode;
import org.objectweb.asm.tree.InvokeDynamicInsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.LineNumberNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TypeInsnNode;
import org.objectweb.asm.tree.VarInsnNode;

@C02746_aBQ
public class GLTweaker {
    public static long TWEAK_TIME = 0L;
    private static final Logger LOGGER = LogManager.getLogger(GLTweaker.class);
    private static final String renderThreadClassInternal = "net/badlion/client/redirect/RenderThread";
    private static final List<String> forceSync = Arrays.asList("glTexSubImage2D(IIIIIIIIJ)V", "glTexImage2D(IIIIIIIIJ)V", "glGetTexImage(IIIIJ)V", "glTexImage2D(IIIIIIIILjava/nio/ByteBuffer;)V", "glTexImage2D(IIIIIIIILjava/nio/IntBuffer;)V", "glReadPixels(IIIIIIJ)V", "glReadPixels(IIIIIILjava/nio/ByteBuffer;)V", "glReadPixels(IIIIIILjava/nio/IntBuffer;)V", "glReadPixels(IIIIIILjava/nio/FloatBuffer;)V", "nglShaderSource(IIJJ)V", "glDrawPixels(IIIIJ)V", "glGetIntegerv(ILjava/nio/IntBuffer;)V", "glGetFloatv(ILjava/nio/FloatBuffer;)V", "glGetTexImage(IIIILjava/nio/IntBuffer;)V", "glGetTexImage(IIIILjava/nio/ByteBuffer;)V", "glGetFloat(ILjava/nio/FloatBuffer;)V", "glGetProgramiv(IILjava/nio/IntBuffer;)V", "glGetProgramInfoLog(ILjava/nio/IntBuffer;Ljava/nio/ByteBuffer;)V", "glGenTextures(Ljava/nio/IntBuffer;)V", "glfwGetWindowPos(J[I[I)V", "glfwGetFramebufferSize(J[I[I)V", "glGenTextures([I)V", "glfwSetWindowIcon(JLorg/lwjgl/glfw/GLFWImage$Buffer;)V", "glfwGetMonitorPos(J[I[I)V");
    private static final List<String> whiteList = Arrays.asList("glVertexAttribPointer(IIIZIJ)V", "glDeleteSync(J)V", "glDebugMessageCallback(Lorg/lwjgl/opengl/GLDebugMessageCallbackI;J)V", "glDebugMessageCallbackARB(Lorg/lwjgl/opengl/GLDebugMessageARBCallbackI;J)V", "glBufferData(IJI)V", "glVertexAttribIPointer(IIIIJ)V", "glDrawElements(IIIJ)V", "glVertexPointer(IIIJ)V", "glNormalPointer(IIJ)V", "glTexCoordPointer(IIIJ)V", "glColorPointer(IIIJ)V", "glBufferSubData(IJLjava/nio/ByteBuffer;)V", "glBufferSubData(IJLjava/nio/FloatBuffer;)V", "glCopyBufferSubData(IIJJJ)V", "glDrawElementsInstanced(IIIJI)V", "glDrawElementsInstancedBaseInstance(IIIJII)V", "glReadBuffer(I)V", "glBindImageTexture(IIIZIII)V", "glDeleteTextures([I)V", "glMultiDrawElements(I[IILorg/lwjgl/PointerBuffer;)V", "glDebugMessageControl(III[IZ)V", "glDebugMessageControlARB(III[IZ)V", "glfwSetWindowAttrib(JII)V", "glfwSetWindowMonitor(JJIIIII)V", "glfwMakeContextCurrent(J)V", "glfwDestroyWindow(J)V", "glfwSetWindowTitle(JLjava/lang/CharSequence;)V", "glfwSetInputMode(JII)V", "glfwSetCursorPos(JDD)V", "glfwSetClipboardString(JLjava/nio/ByteBuffer;)V");
    private static final List<String> redirectMethods = Arrays.asList("glUniformMatrix2fv(IZLjava/nio/FloatBuffer;)V", "glUniformMatrix3fv(IZLjava/nio/FloatBuffer;)V", "glUniformMatrix4fv(IZLjava/nio/FloatBuffer;)V", "glUniform4fv(ILjava/nio/FloatBuffer;)V", "glUniform3fv(ILjava/nio/FloatBuffer;)V", "glUniform2fv(ILjava/nio/FloatBuffer;)V", "glUniform1fv(ILjava/nio/FloatBuffer;)V", "glUniform4iv(ILjava/nio/IntBuffer;)V", "glUniform3iv(ILjava/nio/IntBuffer;)V", "glUniform2iv(ILjava/nio/IntBuffer;)V", "glUniform1iv(ILjava/nio/IntBuffer;)V", "getCapabilities()Lorg/lwjgl/opengl/GLCapabilities;", "nglBufferData(IJJI)V", "getMessage(IJ)Ljava/lang/String;");
    private static final List<String> dontTweakClasses = Arrays.asList("net/badlion/clientcommon/manager/buffer/AsyncGLThread");

    public static byte[] hookClass(ByteBuffer byteBuffer, InputStream inputStream) {
        Object object;
        ClassNode classNode;
        long l;
        block23: {
            if (byteBuffer == null && inputStream == null) {
                return null;
            }
            l = System.nanoTime();
            byte[] byArray = null;
            if (inputStream == null) {
                byArray = new byte[byteBuffer.remaining()];
                byteBuffer.get(byArray);
            }
            boolean bl = false;
            boolean bl2 = false;
            ClassReader classReader = inputStream != null ? new ClassReader(inputStream) : new ClassReader(byArray);
            classNode = new ClassNode();
            classReader.accept((ClassVisitor)classNode, 0);
            if (dontTweakClasses.contains(classNode.name)) {
                return null;
            }
            int n = classNode.methods.size();
            ArrayList<MethodNode> arrayList = new ArrayList<MethodNode>();
            for (int i = 0; i < n; ++i) {
                object = (MethodNode)classNode.methods.get(i);
                LinkedList<MethodInsnNode> linkedList = new LinkedList<MethodInsnNode>();
                LinkedList<Integer> linkedList2 = new LinkedList<Integer>();
                AbstractInsnNode[] abstractInsnNodeArray = object.instructions.toArray();
                boolean bl3 = false;
                int n2 = -1;
                for (AbstractInsnNode abstractInsnNode : abstractInsnNodeArray) {
                    String string;
                    if (abstractInsnNode instanceof LineNumberNode) {
                        n2 = ((LineNumberNode)abstractInsnNode).line;
                        continue;
                    }
                    if (!(abstractInsnNode instanceof MethodInsnNode)) continue;
                    MethodInsnNode methodInsnNode = (MethodInsnNode)abstractInsnNode;
                    if (methodInsnNode.owner.contains("org/lwjgl/opengl")) {
                        string = methodInsnNode.name + methodInsnNode.desc;
                        if (methodInsnNode.name.equals("glBufferData")) {
                            boolean bl4;
                            Type[] typeArray = Type.getArgumentTypes((String)methodInsnNode.desc);
                            boolean bl5 = bl4 = typeArray.length == 3 && GLTweaker.isBufferClass(typeArray[1].getClassName());
                            if (bl4) {
                                methodInsnNode.owner = renderThreadClassInternal;
                                methodInsnNode.desc = "(ILjava/nio/Buffer;I)V";
                                bl2 = true;
                            } else {
                                linkedList2.add(n2);
                                linkedList.add(methodInsnNode);
                            }
                        } else if (redirectMethods.contains(string)) {
                            methodInsnNode.owner = renderThreadClassInternal;
                            bl2 = true;
                        } else {
                            linkedList2.add(n2);
                            linkedList.add(methodInsnNode);
                        }
                    } else if (methodInsnNode.owner.equals("org/lwjgl/glfw/GLFW")) {
                        string = methodInsnNode.name;
                        if (string.equals("glfwSwapBuffers") || string.equals("glfwPollEvents") || string.equals("glfwGetKey") || string.equals("glfwWaitEventsTimeout") || string.equals("glfwGetTime")) {
                            methodInsnNode.owner = renderThreadClassInternal;
                            bl2 = true;
                        } else if (!string.equals("glfwWindowShouldClose")) {
                            linkedList2.add(n2);
                            linkedList.add(methodInsnNode);
                        }
                    }
                    if (bl3 || !bl2 || !object.name.equals("<clinit>")) continue;
                    LOGGER.info("GLTWEAKER WARNING: Tweaking static constructor " + classNode.name);
                    bl3 = true;
                }
                if (linkedList.isEmpty()) continue;
                bl = true;
                GLTweaker.tweakMethod2(object, linkedList, linkedList2, classNode, arrayList);
                if (!object.name.equals("<clinit>")) continue;
                LOGGER.info("WARNING: Tweaking static constructor ");
            }
            classNode.methods.addAll(arrayList);
            if (bl || bl2) break block23;
            return null;
        }
        try {
            ClassWriter classWriter = new ClassWriter(1);
            classNode.accept((ClassVisitor)classWriter);
            object = classWriter.toByteArray();
            TWEAK_TIME = System.nanoTime() - l;
            return object;
        }
        catch (Throwable throwable) {
            try {
                LOGGER.info("failed to write: " + classNode.name);
                throwable.printStackTrace();
            }
            catch (Throwable throwable2) {
                throwable2.printStackTrace();
            }
        }
        TWEAK_TIME = System.nanoTime() - l;
        return null;
    }

    private static void tweakMethod2(MethodNode methodNode, List<MethodInsnNode> list, List<Integer> list2, ClassNode classNode, List<MethodNode> list3) {
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            MethodInsnNode methodInsnNode = list.get(i);
            int n2 = list2.get(i);
            String string = "wrapperRedirect" + methodInsnNode.name;
            boolean bl = true;
            for (MethodNode methodNode2 : list3) {
                if (!string.equals(methodNode2.name) || !methodInsnNode.desc.equals(methodNode2.desc)) continue;
                bl = false;
                break;
            }
            if (bl) {
                GLTweaker.generateWrapperMethod(string, methodInsnNode, classNode, list3, n2);
            }
            methodNode.instructions.insertBefore((AbstractInsnNode)methodInsnNode, (AbstractInsnNode)new MethodInsnNode(184, classNode.name, string, methodInsnNode.desc, false));
            methodNode.instructions.remove((AbstractInsnNode)methodInsnNode);
        }
    }

    private static void generateWrapperMethod(String string, MethodInsnNode methodInsnNode, ClassNode classNode, List<MethodNode> list, int n) {
        String string2 = methodInsnNode.desc;
        InsnList insnList = Type.getArgumentTypes((String)string2);
        Type type = Type.getReturnType((String)string2);
        int n2 = GLTweaker.getSize((Type[])insnList);
        boolean bl = type.getSort() == 0;
        int n3 = GLTweaker.getLocals((Type[])insnList);
        boolean bl2 = !bl || forceSync.contains(methodInsnNode.name + string2);
        MethodNode methodNode = new MethodNode(9, string, string2, null, null);
        InsnList insnList2 = new InsnList();
        insnList2.add((AbstractInsnNode)new MethodInsnNode(184, renderThreadClassInternal, "active", "()Z"));
        LabelNode labelNode = new LabelNode();
        insnList2.add((AbstractInsnNode)new JumpInsnNode(154, labelNode));
        int n4 = 0;
        for (Type type2 : insnList) {
            insnList2.add((AbstractInsnNode)new VarInsnNode(type2.getOpcode(21), n4));
            n4 += type2.getSize();
        }
        insnList2.add((AbstractInsnNode)new MethodInsnNode(methodInsnNode.getOpcode(), methodInsnNode.owner, methodInsnNode.name, methodInsnNode.desc, methodInsnNode.itf));
        insnList2.add((AbstractInsnNode)new InsnNode(type.getOpcode(172)));
        methodNode.instructions.add(insnList2);
        InsnList insnList3 = new InsnList();
        insnList3.add((AbstractInsnNode)labelNode);
        insnList3.add((AbstractInsnNode)new FrameNode(3, 0, null, 0, null));
        if (n2 != 0) {
            insnList3.add((AbstractInsnNode)new FieldInsnNode(178, "net/badlion/clientcommon/util/Internals", "UNSAFE", "Lsun/misc/Unsafe;"));
            int n5 = n3++;
            insnList3.add((AbstractInsnNode)new VarInsnNode(58, n5));
            insnList3.add((AbstractInsnNode)GLTweaker.loadIntConstant(n2));
            insnList3.add((AbstractInsnNode)new MethodInsnNode(184, renderThreadClassInternal, "allocate", "(I)J", false));
            int n6 = n3;
            insnList3.add((AbstractInsnNode)new VarInsnNode(55, n6));
            n3 += 2;
            int n7 = 0;
            int n8 = 0;
            int n9 = ((InsnList)insnList).length;
            for (int i = 0; i < n9; ++i) {
                boolean bl3;
                insnList3.add((AbstractInsnNode)new VarInsnNode(25, n5));
                insnList3.add((AbstractInsnNode)new VarInsnNode(22, n6));
                if (n8 != 0) {
                    insnList3.add((AbstractInsnNode)GLTweaker.loadIntConstant(n8));
                    insnList3.add((AbstractInsnNode)new InsnNode(133));
                    insnList3.add((AbstractInsnNode)new InsnNode(97));
                }
                InsnList insnList4 = insnList[i];
                insnList3.add((AbstractInsnNode)new VarInsnNode(insnList4.getOpcode(21), n7));
                boolean bl4 = insnList4.getSort() == 10;
                boolean bl5 = bl3 = insnList4.getSort() == 9;
                if (bl4 || bl3) {
                    if (!bl2) {
                        if (bl3) {
                            insnList3.add((AbstractInsnNode)new MethodInsnNode(184, renderThreadClassInternal, "handleArray", "(Ljava/lang/Object;)Ljava/lang/Object;", false));
                            insnList3.add((AbstractInsnNode)new TypeInsnNode(192, insnList4.getDescriptor()));
                        } else if (GLTweaker.isBufferClass(insnList4.getClassName())) {
                            insnList3.add((AbstractInsnNode)new MethodInsnNode(184, renderThreadClassInternal, "handleBufferData", "(Ljava/nio/Buffer;)Ljava/nio/Buffer;", false));
                            insnList3.add((AbstractInsnNode)new TypeInsnNode(192, insnList4.getClassName().replace(".", "/")));
                        } else if (GLTweaker.isLWJGLBuffer(insnList4.getClassName())) {
                            insnList3.add((AbstractInsnNode)new MethodInsnNode(184, renderThreadClassInternal, "handleBufferData", "(Lorg/lwjgl/system/CustomBuffer;)Lorg/lwjgl/system/CustomBuffer;", false));
                            insnList3.add((AbstractInsnNode)new TypeInsnNode(192, insnList4.getClassName().replace(".", "/")));
                        }
                    }
                    insnList3.add((AbstractInsnNode)new MethodInsnNode(184, renderThreadClassInternal, "getIndex", "(Ljava/lang/Object;)I", false));
                }
                n7 += insnList4.getSize();
                n8 += insnList4.getSize() * 4;
                insnList3.add((AbstractInsnNode)GLTweaker.saveArg((Type)insnList4));
            }
        }
        methodNode.instructions.add(insnList3);
        String string3 = GLTweaker.getLambdaName(list, methodInsnNode.name);
        Handle handle = new Handle(6, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;");
        Handle handle2 = new Handle(6, classNode.name, string3, "()V");
        InvokeDynamicInsnNode invokeDynamicInsnNode = new InvokeDynamicInsnNode("run", "()Ljava/lang/Runnable;", handle, new Object[]{Type.getMethodType((String)"()V"), handle2, Type.getMethodType((String)"()V")});
        methodNode.instructions.add((AbstractInsnNode)invokeDynamicInsnNode);
        methodNode.instructions.add((AbstractInsnNode)new LdcInsnNode((Object)methodInsnNode.name));
        methodNode.instructions.add((AbstractInsnNode)new InsnNode(bl2 ? 4 : 3));
        methodNode.instructions.add((AbstractInsnNode)new MethodInsnNode(184, renderThreadClassInternal, "addTask", "(Ljava/lang/Runnable;Ljava/lang/String;Z)V", false));
        InsnList insnList5 = new InsnList();
        switch (type.getSort()) {
            case 0: {
                break;
            }
            case 9: 
            case 10: {
                insnList5.add((AbstractInsnNode)new FieldInsnNode(178, renderThreadClassInternal, "OBJECT_SWAP", "Ljava/lang/Object;"));
                insnList5.add((AbstractInsnNode)new TypeInsnNode(192, type.getClassName().replace(".", "/")));
                break;
            }
            case 1: 
            case 3: 
            case 4: 
            case 5: {
                insnList5.add((AbstractInsnNode)new FieldInsnNode(178, renderThreadClassInternal, "INT_SWAP", "I"));
                break;
            }
            case 7: {
                insnList5.add((AbstractInsnNode)new FieldInsnNode(178, renderThreadClassInternal, "LONG_SWAP", "J"));
                break;
            }
            case 6: {
                insnList5.add((AbstractInsnNode)new FieldInsnNode(178, renderThreadClassInternal, "FLOAT_SWAP", "F"));
                break;
            }
            case 8: {
                insnList5.add((AbstractInsnNode)new FieldInsnNode(178, renderThreadClassInternal, "DOUBLE_SWAP", "D"));
                break;
            }
            default: {
                throw new RuntimeException("Unsupported Type " + type);
            }
        }
        if (bl) {
            insnList5.add((AbstractInsnNode)new InsnNode(177));
        } else {
            insnList5.add((AbstractInsnNode)new InsnNode(type.getOpcode(172)));
        }
        methodNode.instructions.add(insnList5);
        list.add(methodNode);
        list.add(GLTweaker.generateLambdaMethod(string3, (Type[])insnList, type, methodInsnNode, n));
    }

    private static MethodNode generateLambdaMethod(String string, Type[] typeArray, Type type, MethodInsnNode methodInsnNode, int n) {
        MethodNode methodNode = new MethodNode(9, string, "()V", null, null);
        InsnList insnList = new InsnList();
        LabelNode labelNode = new LabelNode();
        insnList.add((AbstractInsnNode)labelNode);
        insnList.add((AbstractInsnNode)new LineNumberNode(n, labelNode));
        if (typeArray.length > 0) {
            insnList.add((AbstractInsnNode)new FieldInsnNode(178, "net/badlion/clientcommon/util/Internals", "UNSAFE", "Lsun/misc/Unsafe;"));
            insnList.add((AbstractInsnNode)new VarInsnNode(58, 0));
            insnList.add((AbstractInsnNode)new MethodInsnNode(184, renderThreadClassInternal, "getArgs", "()J", false));
            insnList.add((AbstractInsnNode)new VarInsnNode(55, 1));
        }
        int n2 = 0;
        for (Type type2 : typeArray) {
            insnList.add((AbstractInsnNode)new VarInsnNode(25, 0));
            insnList.add((AbstractInsnNode)new VarInsnNode(22, 1));
            if (n2 != 0) {
                insnList.add((AbstractInsnNode)GLTweaker.loadIntConstant(n2));
                insnList.add((AbstractInsnNode)new InsnNode(133));
                insnList.add((AbstractInsnNode)new InsnNode(97));
            }
            switch (type2.getSort()) {
                case 9: {
                    insnList.add((AbstractInsnNode)new MethodInsnNode(182, "sun/misc/Unsafe", "getInt", "(J)I", false));
                    insnList.add((AbstractInsnNode)new MethodInsnNode(184, renderThreadClassInternal, "getObject", "(I)Ljava/lang/Object;", false));
                    insnList.add((AbstractInsnNode)new TypeInsnNode(192, type2.getDescriptor()));
                    break;
                }
                case 10: {
                    insnList.add((AbstractInsnNode)new MethodInsnNode(182, "sun/misc/Unsafe", "getInt", "(J)I", false));
                    insnList.add((AbstractInsnNode)new MethodInsnNode(184, renderThreadClassInternal, "getObject", "(I)Ljava/lang/Object;", false));
                    insnList.add((AbstractInsnNode)new TypeInsnNode(192, type2.getClassName().replace(".", "/")));
                    break;
                }
                case 1: 
                case 3: 
                case 4: 
                case 5: {
                    insnList.add((AbstractInsnNode)new MethodInsnNode(182, "sun/misc/Unsafe", "getInt", "(J)I", false));
                    break;
                }
                case 7: {
                    insnList.add((AbstractInsnNode)new MethodInsnNode(182, "sun/misc/Unsafe", "getLong", "(J)J", false));
                    break;
                }
                case 6: {
                    insnList.add((AbstractInsnNode)new MethodInsnNode(182, "sun/misc/Unsafe", "getFloat", "(J)F", false));
                    break;
                }
                case 8: {
                    insnList.add((AbstractInsnNode)new MethodInsnNode(182, "sun/misc/Unsafe", "getDouble", "(J)D", false));
                }
            }
            n2 += type2.getSize() * 4;
        }
        insnList.add((AbstractInsnNode)new MethodInsnNode(methodInsnNode.getOpcode(), methodInsnNode.owner, methodInsnNode.name, methodInsnNode.desc, methodInsnNode.itf));
        switch (type.getSort()) {
            case 9: 
            case 10: {
                insnList.add((AbstractInsnNode)new FieldInsnNode(179, renderThreadClassInternal, "OBJECT_SWAP", "Ljava/lang/Object;"));
                break;
            }
            case 1: 
            case 3: 
            case 4: 
            case 5: {
                insnList.add((AbstractInsnNode)new FieldInsnNode(179, renderThreadClassInternal, "INT_SWAP", "I"));
                break;
            }
            case 7: {
                insnList.add((AbstractInsnNode)new FieldInsnNode(179, renderThreadClassInternal, "LONG_SWAP", "J"));
                break;
            }
            case 6: {
                insnList.add((AbstractInsnNode)new FieldInsnNode(179, renderThreadClassInternal, "FLOAT_SWAP", "F"));
                break;
            }
            case 8: {
                insnList.add((AbstractInsnNode)new FieldInsnNode(179, renderThreadClassInternal, "DOUBLE_SWAP", "D"));
            }
        }
        insnList.add((AbstractInsnNode)new InsnNode(177));
        methodNode.instructions.add(insnList);
        return methodNode;
    }

    private static IntInsnNode loadIntConstant(int n) {
        if (n > 127) {
            return new IntInsnNode(16, n);
        }
        return new IntInsnNode(17, n);
    }

    private static MethodInsnNode saveArg(Type type) {
        switch (type.getSort()) {
            case 1: 
            case 3: 
            case 4: 
            case 5: 
            case 9: 
            case 10: {
                return new MethodInsnNode(182, "sun/misc/Unsafe", "putInt", "(JI)V", false);
            }
            case 7: {
                return new MethodInsnNode(182, "sun/misc/Unsafe", "putLong", "(JJ)V", false);
            }
            case 6: {
                return new MethodInsnNode(182, "sun/misc/Unsafe", "putFloat", "(JF)V", false);
            }
            case 8: {
                return new MethodInsnNode(182, "sun/misc/Unsafe", "putDouble", "(JD)V", false);
            }
        }
        throw new RuntimeException("Unsupported Type " + type);
    }

    private static int getLocals(Type[] typeArray) {
        int n = 0;
        for (Type type : typeArray) {
            n += type.getSize();
        }
        return n;
    }

    private static int getSize(Type[] typeArray) {
        int n = 0;
        for (Type type : typeArray) {
            n += type.getSize() * 4;
        }
        return n;
    }

    private static String getLambdaName(List<MethodNode> list, String string) {
        String string2 = "lambdaRedirect" + string;
        int n = 0;
        while (true) {
            boolean bl = false;
            for (MethodNode methodNode : list) {
                if (!methodNode.name.equals(string2)) continue;
                bl = true;
                break;
            }
            if (!bl) {
                return string2;
            }
            string2 = "lambdaRedirect" + string + n;
            ++n;
        }
    }

    private static boolean isBufferClass(String string) {
        if (string.startsWith("java.nio.")) {
            return string.endsWith(".ByteBuffer") || string.endsWith(".ShortBuffer") | string.endsWith(".IntBuffer") | string.endsWith(".FloatBuffer");
        }
        return false;
    }

    private static boolean isLWJGLBuffer(String string) {
        return string.equals("org.lwjgl.PointerBuffer");
    }

    private static void log(String string) {
        for (int i = 0; i < 10; ++i) {
            LOGGER.info("!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
            if (i != 5) continue;
            LOGGER.info(string);
        }
    }
}

