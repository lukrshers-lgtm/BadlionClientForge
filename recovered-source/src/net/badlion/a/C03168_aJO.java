/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import net.badlion.a.C03171_aJR;
import net.badlion.a.C03172_aJS;
import net.badlion.a.C03173_aJT;
import net.badlion.a.C03174_aJU;
import net.badlion.a.C03178_aJY;
import net.badlion.a.C03179_aJZ;
import net.badlion.a.C03236_aKd;

public class C03168_aJO
extends C03178_aJY<C03172_aJS, C03171_aJR> {
    public C03168_aJO() {
        super(new C03174_aJU(), new C03173_aJT());
    }

    @Override
    protected List<C03171_aJR> a(C03236_aKd<C03172_aJS> c03236_aKd) {
        ArrayList<C03171_aJR> arrayList = new ArrayList<C03171_aJR>();
        List<C03236_aKd.N04263_a<C03172_aJS>> list = c03236_aKd.bDN();
        Stack<C03172_aJS> stack = new Stack<C03172_aJS>();
        for (int i = 0; i < list.size(); ++i) {
            C03171_aJR c03171_aJR;
            Object object;
            C03172_aJS c03172_aJS;
            C03236_aKd.N04263_a<C03172_aJS> n04263_a = i == 0 ? null : list.get(i - 1);
            C03236_aKd.N04263_a<C03172_aJS> n04263_a2 = list.get(i);
            C03236_aKd.N04263_a<C03172_aJS> n04263_a3 = i == list.size() - 1 ? null : list.get(i + 1);
            C03172_aJS c03172_aJS2 = c03172_aJS = n04263_a == null ? null : n04263_a.bDQ();
            if (n04263_a2.bDO() == C03236_aKd.N04264_b.GROUP) {
                arrayList.addAll(this.a(n04263_a2.bDP()));
                if (c03172_aJS != null) {
                    if (c03172_aJS.bDH() == C03172_aJS.N04191_a.IDENTIFIER) {
                        arrayList.add(new C03171_aJR(C03171_aJR.N04189_a.FUNCTION, n04263_a.bDQ().getValue(), this.b(n04263_a2.bDP()) + 1));
                        if (i > 1) {
                            object = list.get(i - 2);
                            c03172_aJS = ((C03236_aKd.N04263_a)object).bDQ();
                        } else {
                            c03172_aJS = null;
                        }
                    }
                    if (c03172_aJS != null) {
                        if (c03172_aJS.bDH() == C03172_aJS.N04191_a.NEGATE) {
                            arrayList.add(new C03171_aJR(C03171_aJR.N04189_a.PUSH_FLOAT, Float.valueOf(-1.0f)));
                            arrayList.add(new C03171_aJR(C03171_aJR.N04189_a.MULTIPLY));
                        } else if (c03172_aJS.bDH() == C03172_aJS.N04191_a.INVERT) {
                            arrayList.add(new C03171_aJR(C03171_aJR.N04189_a.INVERT));
                        }
                    }
                }
                if ((object = this.a(stack, n04263_a, n04263_a2, n04263_a3)) == null) continue;
                arrayList.add((C03171_aJR)object);
                continue;
            }
            object = n04263_a2.bDQ();
            if (((C03172_aJS)object).bDH() == C03172_aJS.N04191_a.OPERATOR) {
                if (n04263_a3 == null) {
                    throw this.a(n04263_a, n04263_a2, n04263_a3, "Invalid token " + object);
                }
                if (i == list.size() - 1) {
                    throw this.a(n04263_a, n04263_a2, n04263_a3, "Invalid token " + object);
                }
                if (i == 0) {
                    if ("+".equals(((C03172_aJS)object).getValue()) || "-".equals(((C03172_aJS)object).getValue())) continue;
                    throw this.a(n04263_a, n04263_a2, n04263_a3, "Invalid token " + object);
                }
                stack.push((C03172_aJS)object);
                continue;
            }
            if (((C03172_aJS)object).bDH() == C03172_aJS.N04191_a.NUMBER) {
                if (c03172_aJS != null && !stack.contains(c03172_aJS) && c03172_aJS.bDH() != C03172_aJS.N04191_a.COMMA && c03172_aJS.bDH() != C03172_aJS.N04191_a.OPERATOR && c03172_aJS.bDH() != C03172_aJS.N04191_a.NEGATE) {
                    throw this.a(n04263_a, n04263_a2, n04263_a3, "Invalid token " + object);
                }
                arrayList.add(new C03171_aJR(C03171_aJR.N04189_a.PUSH_FLOAT, Float.valueOf(Float.parseFloat(((C03172_aJS)object).getValue()))));
                if (c03172_aJS != null && c03172_aJS.bDH() == C03172_aJS.N04191_a.NEGATE) {
                    arrayList.add(new C03171_aJR(C03171_aJR.N04189_a.PUSH_FLOAT, Float.valueOf(-1.0f)));
                    arrayList.add(new C03171_aJR(C03171_aJR.N04189_a.MULTIPLY));
                }
                if ((c03171_aJR = this.a(stack, n04263_a, n04263_a2, n04263_a3)) == null) continue;
                arrayList.add(c03171_aJR);
                continue;
            }
            if (((C03172_aJS)object).bDH() != C03172_aJS.N04191_a.IDENTIFIER || n04263_a3 != null && n04263_a3.bDO() == C03236_aKd.N04264_b.GROUP) continue;
            arrayList.add(new C03171_aJR(C03171_aJR.N04189_a.PUSH_IDENTIFIER, ((C03172_aJS)object).getValue()));
            if (c03172_aJS != null) {
                if (c03172_aJS.bDH() == C03172_aJS.N04191_a.NEGATE) {
                    arrayList.add(new C03171_aJR(C03171_aJR.N04189_a.PUSH_FLOAT, Float.valueOf(-1.0f)));
                    arrayList.add(new C03171_aJR(C03171_aJR.N04189_a.MULTIPLY));
                } else if (c03172_aJS.bDH() == C03172_aJS.N04191_a.INVERT) {
                    arrayList.add(new C03171_aJR(C03171_aJR.N04189_a.INVERT));
                }
            }
            if ((c03171_aJR = this.a(stack, n04263_a, n04263_a2, n04263_a3)) == null) continue;
            arrayList.add(c03171_aJR);
        }
        if (!stack.isEmpty()) {
            throw new C03179_aJZ("Operator stack was not empty at the end of compilation!");
        }
        return arrayList;
    }

    private int b(C03236_aKd<C03172_aJS> c03236_aKd) {
        int n = 0;
        for (C03236_aKd.N04263_a<C03172_aJS> n04263_a : c03236_aKd.bDN()) {
            if (n04263_a.bDQ() == null || n04263_a.bDQ().bDH() != C03172_aJS.N04191_a.COMMA) continue;
            ++n;
        }
        return n;
    }

    private C03171_aJR a(Stack<C03172_aJS> stack, C03236_aKd.N04263_a<C03172_aJS> n04263_a, C03236_aKd.N04263_a<C03172_aJS> n04263_a2, C03236_aKd.N04263_a<C03172_aJS> n04263_a3) {
        if (!stack.isEmpty()) {
            C03172_aJS c03172_aJS = stack.pop();
            C03171_aJR c03171_aJR = c03172_aJS.bDJ();
            if (c03171_aJR == null) {
                throw this.a(n04263_a, n04263_a2, n04263_a3, "Null instruction for operator token " + c03172_aJS);
            }
            return c03171_aJR;
        }
        return null;
    }

    private C03179_aJZ a(C03236_aKd.N04263_a<C03172_aJS> n04263_a, C03236_aKd.N04263_a<C03172_aJS> n04263_a2, C03236_aKd.N04263_a<C03172_aJS> n04263_a3, String string) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string).append(" ");
        if (n04263_a != null) {
            stringBuilder.append(n04263_a).append(" ");
        }
        if (n04263_a2 != null) {
            stringBuilder.append(n04263_a2).append(" ");
        }
        if (n04263_a3 != null) {
            stringBuilder.append(n04263_a3);
        }
        return new C03179_aJZ(stringBuilder.toString());
    }
}

