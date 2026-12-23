/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  com.google.common.collect.Iterators
 *  com.google.common.collect.Lists
 */
package net.badlion.a;

import com.google.common.base.Function;
import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import net.badlion.a.C02487_WX;
import net.badlion.a.C02550_Xh;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02564_Xv;
import net.badlion.a.C03573_aQw;
import net.badlion.a.C03575_aQy;
import net.badlion.clientcommon.util.C06913_Z;
import net.badlion.clientcommon.util.C06942_ab;
import net.minecraft.util.ChatComponentScore;
import net.minecraft.util.ChatComponentSelector;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.ChatStyle;
import net.minecraft.util.IChatComponent;

public class C03572_aQv
extends C02555_Xm {
    private static final Function<IChatComponent, C02555_Xm> ik = new C03573_aQw();
    private final IChatComponent cXm;

    public C03572_aQv(IChatComponent iChatComponent) {
        this.cXm = iChatComponent;
    }

    @Override
    public boolean ajo() {
        return false;
    }

    @Override
    public String getString() {
        return this.cXm.getUnformattedTextForChat();
    }

    @Override
    public String ajp() {
        return this.cXm.getUnformattedText();
    }

    @Override
    public String ajr() {
        return this.cXm.getFormattedText();
    }

    @Override
    public List<C02555_Xm> ajs() {
        List<IChatComponent> list = this.cXm.getSiblings();
        if (list.isEmpty()) {
            return Collections.emptyList();
        }
        return Lists.transform(list, ik);
    }

    @Override
    public void ajt() {
        this.cXm.getSiblings().clear();
    }

    @Override
    public Date getDate() {
        return this.cXm.getDate();
    }

    public IChatComponent bJI() {
        return this.cXm;
    }

    @Override
    public C02555_Xm ajv() {
        return new C03572_aQv(this.cXm.createCopy());
    }

    @Override
    public C02555_Xm ajw() {
        return new C03572_aQv(this.cXm.createShallowCopy());
    }

    @Override
    public C02564_Xv ajx() {
        return new C03575_aQy(this.cXm.getChatStyle());
    }

    @Override
    public void c(C02564_Xv c02564_Xv) {
        this.cXm.setChatStyle((ChatStyle)c02564_Xv.ajT());
    }

    @Override
    public boolean ajy() {
        return this.cXm instanceof ChatComponentText;
    }

    @Override
    public boolean ajz() {
        return this.cXm instanceof ChatComponentTranslation;
    }

    @Override
    public String ajA() {
        return this.cXm.getClass().getName();
    }

    @Override
    public C02555_Xm s(C02555_Xm c02555_Xm) {
        if (c02555_Xm == null) {
            return this;
        }
        C03572_aQv c03572_aQv = null;
        if (c02555_Xm instanceof C03572_aQv) {
            c03572_aQv = (C03572_aQv)c02555_Xm;
        } else {
            for (C02555_Xm.N03441_a n03441_a : c02555_Xm) {
                if (c03572_aQv == null) {
                    c03572_aQv = this.b(n03441_a.text, n03441_a.aNZ);
                    continue;
                }
                c03572_aQv.s(this.b(n03441_a.text, n03441_a.aNZ));
            }
        }
        if (c03572_aQv == null) {
            return this;
        }
        this.cXm.appendSibling(c03572_aQv.cXm);
        return this;
    }

    @Override
    public void setDate(Date date) {
        this.cXm.setDate(date);
    }

    @Override
    public String ajB() {
        return IChatComponent.Serializer.componentToJson(this.cXm);
    }

    public C03572_aQv b(String string, C02564_Xv c02564_Xv) {
        C03572_aQv c03572_aQv = new C03572_aQv(new ChatComponentText(string));
        c03572_aQv.c(c02564_Xv);
        return c03572_aQv;
    }

    @Override
    public <T> void a(C02550_Xh<T> c02550_Xh, T t) {
        C06913_Z.a(this, c02550_Xh, t);
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        C03572_aQv c03572_aQv = (C03572_aQv)object;
        return Objects.equals(this.cXm, c03572_aQv.cXm);
    }

    @Override
    public void a(C02487_WX c02487_WX) {
        IChatComponent iChatComponent = this.cXm;
        if (iChatComponent instanceof ChatComponentText) {
            c02487_WX.eD(iChatComponent.getUnformattedTextForChat());
        } else if (iChatComponent instanceof ChatComponentTranslation) {
            ChatComponentTranslation chatComponentTranslation = (ChatComponentTranslation)iChatComponent;
            c02487_WX.g(chatComponentTranslation.getKey(), C06942_ab.m(chatComponentTranslation.getFormatArgs()));
        } else if (iChatComponent instanceof ChatComponentSelector) {
            c02487_WX.d(((ChatComponentSelector)iChatComponent).getSelector(), null);
        } else if (iChatComponent instanceof ChatComponentScore) {
            ChatComponentScore chatComponentScore = (ChatComponentScore)iChatComponent;
            c02487_WX.q(chatComponentScore.getName(), chatComponentScore.getObjective());
        } else {
            throw new IllegalStateException();
        }
        c02487_WX.b(this.ajx().ajL());
    }

    @Override
    public Iterator<C02555_Xm> ajE() {
        return Iterators.transform(this.cXm.iterator(), ik);
    }

    @Override
    public /* synthetic */ C02555_Xm a(String string, C02564_Xv c02564_Xv) {
        return this.b(string, c02564_Xv);
    }

    @Override
    public /* synthetic */ Object aju() {
        return this.bJI();
    }
}

