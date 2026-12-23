/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Cache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  com.google.gson.JsonElement
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.gson.JsonElement;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01891_LK;
import net.badlion.a.C01892_LL;
import net.badlion.a.C01893_LM;
import net.badlion.a.C01894_LN;
import net.badlion.a.C01895_LO;
import net.badlion.a.C01896_LP;
import net.badlion.a.C01898_LR;
import net.badlion.a.C02755_aBZ;
import net.badlion.a.C02783_aCA;
import net.badlion.a.C02785_aCC;
import net.badlion.a.C02786_aCD;
import net.badlion.a.C02809_aCa;
import net.badlion.a.C02811_aCc;
import net.badlion.a.C02812_aCd;
import net.badlion.a.C02813_aCe;
import net.badlion.a.C02818_aCj;
import net.badlion.a.C02819_aCk;
import net.badlion.a.C02821_aCm;
import net.badlion.a.C02822_aCn;
import net.badlion.a.C02823_aCo;
import net.badlion.a.C02824_aCp;
import net.badlion.a.C02825_aCq;
import net.badlion.a.C02827_aCs;
import net.badlion.a.C02828_aCt;
import net.badlion.a.C02829_aCu;
import net.badlion.a.C02830_aCv;
import net.badlion.a.C02831_aCw;
import net.badlion.a.C02832_aCx;
import net.badlion.a.C02833_aCy;
import net.badlion.a.C02834_aCz;
import net.badlion.a.C03022_aGb;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C03181_aJb;
import net.badlion.a.C03182_aJc;
import net.badlion.a.C05125_db;
import net.badlion.a.C05367_iE;
import net.badlion.a.C06223_yM;
import net.badlion.clientcommon.main.Launch;
import net.badlion.clientcommon.type.chat.message.attachments.C06846_a;
import net.badlion.clientcommon.type.chat.message.attachments.MessageAttachment;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C01890_LJ {
    private static final Logger LOGGER = LogManager.getLogger(C01890_LJ.class);
    private final Map<C02809_aCa, Queue<C02813_aCe>> atn = new ConcurrentHashMap<C02809_aCa, Queue<C02813_aCe>>();
    private final Map<UUID, String> blockedUsers = new HashMap<UUID, String>();
    private final Cache<UUID, Byte> ato = Caffeine.newBuilder().expireAfterWrite(1L, TimeUnit.MINUTES).build();
    private C02809_aCa atp = C02809_aCa.BLC;
    private boolean initialized = false;

    public C01890_LJ() {
        for (C02809_aCa enum_ : C02809_aCa.values()) {
            this.atn.put(enum_, new ConcurrentLinkedQueue());
        }
        for (Enum enum_ : C02811_aCc.values()) {
            this.a((C02811_aCc)enum_);
        }
        for (Enum enum_ : C02809_aCa.values()) {
            ArrayList arrayList = new ArrayList(this.atn.get(enum_));
            if (arrayList.size() <= 0) continue;
            ((C02809_aCa)enum_).setSelectedChat((C02813_aCe)arrayList.get(0));
        }
    }

    public void MH() {
        C05125_db.jp.l(new C01891_LK(this));
    }

    public void w(List<String> list) {
        C02825_aCq c02825_aCq = new C02825_aCq(-1L, list);
        this.a(new C01898_LR("FETCH_MESSAGES", C05125_db.iR.toJsonTree((Object)c02825_aCq).getAsJsonObject()));
    }

    public void d(String string, long l) {
        C02825_aCq c02825_aCq = new C02825_aCq(l, Collections.singletonList(string));
        this.a(new C01898_LR("FETCH_MESSAGES", C05125_db.iR.toJsonTree((Object)c02825_aCq).getAsJsonObject()));
    }

    public boolean a(C02813_aCe c02813_aCe, String string, MessageAttachment[] messageAttachmentArray) {
        String string2 = string.trim();
        if (string2.isEmpty()) {
            return true;
        }
        if (string2.startsWith("/")) {
            return true;
        }
        if (messageAttachmentArray != null && c02813_aCe.bqa() != C02809_aCa.BLC_DM) {
            throw new IllegalStateException("Sending an attachment in not allowed category!");
        }
        ArrayList<C06846_a> arrayList = new ArrayList<C06846_a>();
        if (messageAttachmentArray != null) {
            for (MessageAttachment messageAttachment : messageAttachmentArray) {
                arrayList.add(new C06846_a(messageAttachment.bqp(), messageAttachment.toJson()));
            }
        }
        C02830_aCv c02830_aCv = new C02830_aCv(Base64.getEncoder().encodeToString(string2.getBytes(StandardCharsets.UTF_8)), true, c02813_aCe.getChannel(), arrayList);
        this.a(new C01898_LR("SEND_MESSAGE", C05125_db.iR.toJsonTree((Object)c02830_aCv).getAsJsonObject()));
        return true;
    }

    public void c(C02821_aCm c02821_aCm) {
        C02824_aCp c02824_aCp = new C02824_aCp("~_~", c02821_aCm.getMessageId(), false);
        this.a(new C01898_LR("EDIT_MESSAGE", C05125_db.iR.toJsonTree((Object)c02824_aCp).getAsJsonObject()));
    }

    public void a(C02813_aCe c02813_aCe) {
        String string = c02813_aCe.bqh();
        if (string == null) {
            return;
        }
        C02828_aCt c02828_aCt = new C02828_aCt(c02813_aCe.getChannel(), string);
        this.a(new C01898_LR("READ_MESSAGE", C05125_db.iR.toJsonTree((Object)c02828_aCt).getAsJsonObject()));
    }

    public void b(C02813_aCe c02813_aCe) {
        this.a(c02813_aCe, !c02813_aCe.isHidden());
    }

    public void a(C02813_aCe c02813_aCe, boolean bl) {
        C02829_aCu c02829_aCu = new C02829_aCu(c02813_aCe.getChannel(), bl);
        this.a(new C01898_LR("SELECT_CHANNEL", C05125_db.iR.toJsonTree((Object)c02829_aCu).getAsJsonObject()));
    }

    public void a(UUID uUID, boolean bl, String string) {
        C02827_aCs c02827_aCs = new C02827_aCs(uUID, bl, "Muted via BLC", 86400000L, string);
        this.a(new C01898_LR("MUTE_USER", C05125_db.iR.toJsonTree((Object)c02827_aCs).getAsJsonObject()));
    }

    public void h(UUID uUID) {
        C02823_aCo c02823_aCo = new C02823_aCo(uUID, !this.j(uUID));
        this.a(new C01898_LR("BLOCK_USER", C05125_db.iR.toJsonTree((Object)c02823_aCo).getAsJsonObject()));
    }

    private void a(C01898_LR c01898_LR) {
        C03182_aJc c03182_aJc = new C03182_aJc(C05125_db.minecraft.lT().getPlayerUUID(), "chatservice", C05125_db.iR.toJsonTree((Object)c01898_LR).getAsJsonObject());
        this.ato.put((Object)c03182_aJc.bzF(), (Object)0);
        String string = C05125_db.iR.toJson((Object)c03182_aJc);
        LOGGER.info("Sending request to chat service: " + string);
        C05125_db.jp.l(new C01892_LL(this, string));
    }

    public void a(C03181_aJb c03181_aJb) {
        C01898_LR c01898_LR = (C01898_LR)C05125_db.iR.fromJson((JsonElement)c03181_aJb.bqJ(), C01898_LR.class);
        if (c01898_LR.MO() != null && this.ato.getIfPresent((Object)c01898_LR.MO()) == null) {
            return;
        }
        switch (c01898_LR.getType()) {
            case "SEND_MESSAGE_RESPONSE": {
                C02755_aBZ c02755_aBZ = (C02755_aBZ)C05125_db.iR.fromJson((JsonElement)c01898_LR.bqJ(), C02755_aBZ.class);
                this.b(c02755_aBZ);
                break;
            }
            case "EDIT_MESSAGE_RESPONSE": {
                C02832_aCx c02832_aCx = (C02832_aCx)C05125_db.iR.fromJson((JsonElement)c01898_LR.bqJ(), C02832_aCx.class);
                this.a(c02832_aCx);
                break;
            }
            case "FETCH_CHANNELS_RESPONSE": {
                C02834_aCz c02834_aCz = (C02834_aCz)C05125_db.iR.fromJson((JsonElement)c01898_LR.bqJ(), C02834_aCz.class);
                this.a(c02834_aCz);
                break;
            }
            case "FETCH_BLOCKED_USERS": {
                C02833_aCy c02833_aCy = (C02833_aCy)C05125_db.iR.fromJson((JsonElement)c01898_LR.bqJ(), C02833_aCy.class);
                this.a(c02833_aCy);
                break;
            }
            case "FETCH_MESSAGES_RESPONSE": {
                C02783_aCA c02783_aCA = (C02783_aCA)C05125_db.iR.fromJson((JsonElement)c01898_LR.bqJ(), C02783_aCA.class);
                this.a(c02783_aCA);
                break;
            }
            case "SELECT_CHANNEL_RESPONSE": {
                C02786_aCD c02786_aCD = (C02786_aCD)C05125_db.iR.fromJson((JsonElement)c01898_LR.bqJ(), C02786_aCD.class);
                this.a(c02786_aCD);
                break;
            }
            case "MUTE_USER_RESPONSE": {
                C02785_aCC c02785_aCC = (C02785_aCC)C05125_db.iR.fromJson((JsonElement)c01898_LR.bqJ(), C02785_aCC.class);
                this.a(c02785_aCC);
                break;
            }
            case "MESSAGE_RECEIVE": {
                C02822_aCn c02822_aCn = (C02822_aCn)C05125_db.iR.fromJson((JsonElement)c01898_LR.bqJ(), C02822_aCn.class);
                this.a(c02822_aCn, false);
                break;
            }
            case "BLOCK_USER_RESPONSE": {
                C02831_aCw c02831_aCw = (C02831_aCw)C05125_db.iR.fromJson((JsonElement)c01898_LR.bqJ(), C02831_aCw.class);
                this.a(c02831_aCw);
            }
        }
    }

    private void b(C02755_aBZ c02755_aBZ) {
        String string;
        if (c02755_aBZ.isSuccess()) {
            return;
        }
        boolean bl = this.cY(c02755_aBZ.getErrorMessage());
        if (bl) {
            return;
        }
        switch (c02755_aBZ.getErrorMessage()) {
            case "SPAM": {
                string = C01883_LC.b("Please do not spam the channel!", new Object[0]);
                break;
            }
            case "SPAM_REPEAT": {
                string = C01883_LC.b("Please do not repeat the same message!", new Object[0]);
                break;
            }
            case "INVALID_CHANNEL": {
                string = C01883_LC.b("That channel does not exists!", new Object[0]);
                break;
            }
            case "UNKNOWN": {
                string = C01883_LC.b("Failed to send message: unknown error", new Object[0]);
                break;
            }
            case "INVALID_ATTACHMENT": {
                string = C01883_LC.b("One or more of the attachments is not allowed or invalid!", new Object[0]);
                break;
            }
            default: {
                return;
            }
        }
        C05125_db.getInstance().fJ().a(new C03057_aHJ().a(C03056_aHI.N04018_a.ERROR).lM(C01883_LC.b("Chat", new Object[0])).lN(string).byT());
    }

    private void a(C02832_aCx c02832_aCx) {
        String string;
        if (c02832_aCx.isSuccess() && !c02832_aCx.bqy()) {
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Chat", new Object[0])).lN(C01883_LC.b("You've deleted the message", new Object[0])).a(C03056_aHI.N04018_a.SUCCESS).byT());
            return;
        }
        switch (c02832_aCx.getErrorMessage()) {
            case "NOT_FOUND": {
                string = C01883_LC.b("Message not found", new Object[0]);
                break;
            }
            case "NOT_ALLOWED": {
                string = C01883_LC.b("You are not allowed to do this", new Object[0]);
                break;
            }
            case "UNKNOWN": {
                string = C01883_LC.b("Unknown error", new Object[0]);
                break;
            }
            case "INVALID_ATTACHMENT": {
                string = C01883_LC.b("One or more of the attachments is not allowed or invalid", new Object[0]);
                break;
            }
            default: {
                return;
            }
        }
        C05125_db.getInstance().fJ().a(new C03057_aHJ().a(C03056_aHI.N04018_a.ERROR).lM(C01883_LC.b("Chat", new Object[0])).lN(C01883_LC.b("Failed to delete message: {0}", string)).byT());
    }

    private void a(C02834_aCz c02834_aCz) {
        if (this.initialized) {
            return;
        }
        if (!c02834_aCz.isSuccess()) {
            return;
        }
        for (C02813_aCe c02813_aCe : this.atn.get((Object)C02809_aCa.BLC)) {
            c02813_aCe.setHidden(!c02834_aCz.pC().contains(c02813_aCe.getChannel()));
            if (C02809_aCa.BLC.getSelectedChat() != null) continue;
            C02809_aCa.BLC.setSelectedChat(c02813_aCe);
        }
        this.initialized = true;
        this.w(c02834_aCz.pC());
    }

    private void a(C02833_aCy c02833_aCy) {
        if (c02833_aCy.MN() != null) {
            this.blockedUsers.putAll(c02833_aCy.MN());
        }
    }

    private void a(C02783_aCA c02783_aCA) {
        C02813_aCe c02813_aCe = this.cZ(c02783_aCA.getChannel());
        if (c02813_aCe == null) {
            return;
        }
        boolean bl = c02813_aCe.atr().size() > 0;
        C05367_iE c05367_iE = C05125_db.getInstance().fI().r(C05367_iE.class);
        if (c02783_aCA.atr() == null) {
            c02813_aCe.hb(true);
            if (c05367_iE != null) {
                c05367_iE.pH();
            }
            return;
        }
        for (C02822_aCn c02822_aCn : c02783_aCA.atr()) {
            this.a(c02822_aCn, true);
        }
        boolean bl2 = false;
        boolean bl3 = false;
        boolean bl4 = false;
        c02813_aCe.bqd();
        if (c05367_iE != null) {
            c02813_aCe.bqb();
        }
        boolean bl5 = c02813_aCe.bqe();
        c02813_aCe.hb(false);
        if (c02813_aCe.isSelected()) {
            bl2 = true;
            bl3 = bl5 && bl;
        } else if (this.atp.equals((Object)c02813_aCe.bqa())) {
            bl4 = true;
        }
        if (c05367_iE != null) {
            this.a(c05367_iE, bl2, bl3, bl4);
        }
    }

    private void a(C02786_aCD c02786_aCD) {
        C02813_aCe c02813_aCe = this.cZ(c02786_aCD.getChannel());
        if (c02813_aCe == null) {
            LOGGER.warn("Could not find chat channel to update: {}", (Object)c02786_aCD.getChannel());
            return;
        }
        if (!c02786_aCD.isSuccess()) {
            String string = c02786_aCD.bqI() ? C01883_LC.b("Failed to subscribe to channel {0}", c02813_aCe.getName()) : C01883_LC.b("Failed to unsubscribe from channel {0}", c02813_aCe.getName());
            C05125_db.getInstance().fJ().a(new C03057_aHJ().a(C03056_aHI.N04018_a.ERROR).lM(C01883_LC.b("Chat", new Object[0])).lN(string).byT());
            return;
        }
        c02813_aCe.setHidden(!c02786_aCD.bqI());
        if (!c02813_aCe.isHidden()) {
            c02813_aCe.bqa().setSelectedChat(c02813_aCe);
            this.c(c02813_aCe);
            c02813_aCe.bqf();
            C05125_db.minecraft.q(new C01893_LM(this));
        }
    }

    private void a(C02785_aCC c02785_aCC) {
        String string;
        if (c02785_aCC.isSuccess()) {
            String string2 = c02785_aCC.bqH() ? C01883_LC.b("Successfully muted the user!", new Object[0]) : C01883_LC.b("Successfully unmuted the user!", new Object[0]);
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Chat", new Object[0])).lN(string2).a(C03056_aHI.N04018_a.SUCCESS).byT());
            return;
        }
        switch (c02785_aCC.getErrorMessage()) {
            case "NOT_ALLOWED": {
                string = C01883_LC.b("You are not allowed to do this", new Object[0]);
                break;
            }
            case "ALREADY_MUTED": {
                string = C01883_LC.b("User is already muted", new Object[0]);
                break;
            }
            case "NOT_MUTED": {
                string = C01883_LC.b("User is not muted", new Object[0]);
                break;
            }
            case "UNKNOWN": {
                string = C01883_LC.b("Unknown error", new Object[0]);
                break;
            }
            default: {
                return;
            }
        }
        String string3 = c02785_aCC.bqH() ? C01883_LC.b("Failed to mute user: {0}", string) : C01883_LC.b("Failed to unmute user: {0}", string);
        C05125_db.getInstance().fJ().a(new C03057_aHJ().a(C03056_aHI.N04018_a.ERROR).lM(C01883_LC.b("Chat", new Object[0])).lN(string3).byT());
    }

    private void a(C02822_aCn c02822_aCn, boolean bl) {
        String[] stringArray;
        Object object;
        String string = c02822_aCn.bqr();
        if (this.blockedUsers.containsKey(UUID.fromString(string))) {
            return;
        }
        String string2 = c02822_aCn.getUserName();
        String string3 = c02822_aCn.getChannel();
        MessageAttachment[] messageAttachmentArray = null;
        if (c02822_aCn.getAttachments() != null) {
            messageAttachmentArray = new MessageAttachment[c02822_aCn.getAttachments().size()];
            for (int i = 0; i < messageAttachmentArray.length; ++i) {
                object = c02822_aCn.getAttachments().get(i);
                stringArray = ((C06846_a)object).bqp().createMessageAttachment();
                stringArray.setData(object.toString());
                messageAttachmentArray[i] = stringArray;
            }
        }
        String string4 = Launch.BADLION_UUID.toString();
        if (!string.isEmpty()) {
            String string5;
            object = this.cZ(string3);
            if (object == null && string3.startsWith("DM:") && (stringArray = string3.replace("DM:", "").split(":")).length == 2) {
                string5 = stringArray[0].equals(string4) ? stringArray[1] : stringArray[0];
                object = new C02819_aCk(C02809_aCa.BLC_DM, string.equals(string4) ? c02822_aCn.bqv() : string2, UUID.fromString(string5), string3);
                this.a(C02809_aCa.BLC_DM, (C02813_aCe)object);
            }
            if (object == null) {
                LOGGER.debug("Chat is null");
                return;
            }
            if (((C02813_aCe)object).isHidden() && string3.startsWith("DM:")) {
                ((C02813_aCe)object).setHidden(false);
            }
            stringArray = C05125_db.getInstance().fI().r(C05367_iE.class);
            string5 = c02822_aCn.bqt() ? new String(Base64.getDecoder().decode(c02822_aCn.getMessage()), StandardCharsets.UTF_8) : c02822_aCn.getMessage();
            String string6 = c02822_aCn.getMessageId();
            C02822_aCn.N03754_a n03754_a = c02822_aCn.bqu();
            long l = c02822_aCn.getDate();
            C02812_aCd c02812_aCd = c02822_aCn.bqw();
            if (c02812_aCd == null) {
                c02812_aCd = C02812_aCd.NONE;
            }
            switch (n03754_a) {
                case CHAT: {
                    Object object2;
                    C02821_aCm c02821_aCm = null;
                    if (string.equals("00000000-0000-0000-0000-000000000000")) {
                        if (this.cY(string5)) {
                            return;
                        }
                        if (string5.startsWith("MUTE")) {
                            object2 = string5.split(" ");
                            c02821_aCm = new C02821_aCm((C02813_aCe)object, "eef55197-d8f8-46d9-bab6-57818e38484d", string2, C01883_LC.b("{0} has been muted.", object2[1]), l, c02822_aCn.bqs(), c02812_aCd, messageAttachmentArray);
                            c02821_aCm.setMessageId(string6);
                            ((C02813_aCe)object).a(c02821_aCm, bl);
                        }
                    } else {
                        object2 = null;
                        if (c02822_aCn.bqx() != null) {
                            try {
                                String string7 = c02822_aCn.bqx();
                                if (string7 != null && !string7.isEmpty()) {
                                    object2 = new URI(string7);
                                }
                            }
                            catch (URISyntaxException uRISyntaxException) {
                                LOGGER.warn("Something went wrong trying to set a link to a chat icon!", (Throwable)uRISyntaxException);
                            }
                        }
                        c02821_aCm = new C02821_aCm((C02813_aCe)object, string, string2, string5, l, c02822_aCn.bqs(), c02812_aCd, messageAttachmentArray);
                        c02821_aCm.setMessageId(string6);
                        c02821_aCm.c((URI)object2);
                        ((C02813_aCe)object).a(c02821_aCm, bl);
                    }
                    if (stringArray == null || bl || !((C02813_aCe)object).isSelected() || ((C02813_aCe)object).bqa() != this.atp) break;
                    object2 = c02821_aCm;
                    C05125_db.minecraft.q(new C01894_LN(this, (C06223_yM)stringArray, (C02821_aCm)object2));
                    return;
                }
                case EDIT: {
                    for (C02821_aCm c02821_aCm : ((C02813_aCe)object).atr()) {
                        if (!string6.equals(c02821_aCm.getMessageId())) continue;
                        c02821_aCm.setMessage(string5);
                    }
                    break;
                }
                case DEL: {
                    C02821_aCm c02821_aCm = null;
                    for (C02821_aCm c02821_aCm2 : ((C02813_aCe)object).atr()) {
                        if (!c02821_aCm2.getMessageId().equals(string6)) continue;
                        c02821_aCm = c02821_aCm2;
                        break;
                    }
                    ((C02813_aCe)object).atr().remove(c02821_aCm);
                }
            }
            if (((C02813_aCe)object).isSelected() && !bl && stringArray != null) {
                C05125_db.minecraft.q(new C01895_LO(this, (C06223_yM)stringArray));
            }
        }
    }

    private void a(C02831_aCw c02831_aCw) {
        String string;
        if (c02831_aCw.isSuccess()) {
            Object object;
            String string2;
            if (c02831_aCw.isBlocking()) {
                C02813_aCe c02813_aCe;
                string2 = C01883_LC.b("Successfully blocked the user!", new Object[0]);
                this.blockedUsers.put(c02831_aCw.getUuid(), c02831_aCw.getUsername());
                object = C05125_db.getInstance().eZ().e(c02831_aCw.getUuid());
                if (object != null && (c02813_aCe = this.i(((C03022_aGb)object).getUuid())) != null) {
                    C05367_iE c05367_iE;
                    C02809_aCa c02809_aCa = this.MI();
                    boolean bl = c02813_aCe.isSelected();
                    this.atn.get((Object)c02809_aCa).remove(c02813_aCe);
                    if (bl) {
                        boolean bl2 = false;
                        for (C02813_aCe c02813_aCe2 : this.atn.get((Object)c02809_aCa)) {
                            if (c02813_aCe2.isHidden()) continue;
                            c02809_aCa.setSelectedChat(c02813_aCe2);
                            bl2 = true;
                            break;
                        }
                        if (!bl2) {
                            c02809_aCa.setSelectedChat(null);
                        }
                    }
                    if ((c05367_iE = C05125_db.getInstance().fI().r(C05367_iE.class)) != null) {
                        c05367_iE.pE();
                        if (bl) {
                            c05367_iE.pF();
                        }
                    }
                }
            } else {
                string2 = C01883_LC.b("Successfully unblocked the user!", new Object[0]);
                this.blockedUsers.remove(c02831_aCw.getUuid());
            }
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Chat", new Object[0])).lN(string2).a(C03056_aHI.N04018_a.SUCCESS).byT());
            object = C05125_db.getInstance().fI().r(C05367_iE.class);
            if (object != null) {
                this.a((C06223_yM)object, true, false, false);
            }
            return;
        }
        switch (c02831_aCw.getErrorMessage()) {
            case "BAD_REQUEST": {
                string = C01883_LC.b("Something went wrong trying to block the user", new Object[0]);
                break;
            }
            case "BLOCK_SELF": {
                string = C01883_LC.b("You cannot block yourself!", new Object[0]);
                break;
            }
            case "BLOCK_STAFF": {
                string = C01883_LC.b("You cannot block staff members!", new Object[0]);
                break;
            }
            case "UNKNOWN": {
                string = C01883_LC.b("Unknown error", new Object[0]);
                break;
            }
            default: {
                return;
            }
        }
        String string3 = c02831_aCw.isBlocking() ? C01883_LC.b("Failed to block user: {0}", string) : C01883_LC.b("Failed to block user: {0}", string);
        C05125_db.getInstance().fJ().a(new C03057_aHJ().a(C03056_aHI.N04018_a.ERROR).lM(C01883_LC.b("Chat", new Object[0])).lN(string3).byT());
    }

    private void a(C02811_aCc c02811_aCc) {
        C02818_aCj c02818_aCj = new C02818_aCj(C02809_aCa.BLC, c02811_aCc.getName(), c02811_aCc.getChannel(), c02811_aCc.getIcon());
        this.a(C02809_aCa.BLC, c02818_aCj);
    }

    private void a(C06223_yM c06223_yM, boolean bl, boolean bl2, boolean bl3) {
        C05125_db.minecraft.q(new C01896_LP(this, c06223_yM, bl, bl2, bl3));
    }

    private boolean cY(String string) {
        if (string.equals("UNMUTED")) {
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Chat", new Object[0])).lN(C01883_LC.b("You have been unmuted", new Object[0])).a(C03056_aHI.N04018_a.WARNING).byT());
            return true;
        }
        if (string.startsWith("MUTED")) {
            String[] stringArray = string.split(" ");
            if (stringArray.length >= 3) {
                Date date = new Date(Integer.parseInt(stringArray[1]));
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MM-yy");
                StringBuilder stringBuilder = new StringBuilder();
                for (int i = 2; i < stringArray.length; ++i) {
                    stringBuilder.append(stringArray[i]).append(" ");
                }
                C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Chat", new Object[0])).lN(C01883_LC.b("You have been muted until {0}. Reason: {1}", simpleDateFormat.format(date), stringBuilder.toString())).a(C03056_aHI.N04018_a.WARNING).byT());
            }
            return true;
        }
        return false;
    }

    public boolean a(String string, UUID uUID) {
        if (this.blockedUsers.containsKey(uUID)) {
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Chat", new Object[0])).lN(C01883_LC.b("You cannot message this friend as you have them on your block list!", new Object[0])).a(C03056_aHI.N04018_a.ERROR).byT());
            return false;
        }
        ArrayList<String> arrayList = new ArrayList<String>();
        arrayList.add(uUID.toString());
        arrayList.add(Launch.BADLION_UUID.toString());
        Collections.sort(arrayList);
        C02813_aCe c02813_aCe = this.a(C02809_aCa.BLC_DM, "DM:" + (String)arrayList.get(0) + ":" + (String)arrayList.get(1));
        if (c02813_aCe == null) {
            c02813_aCe = new C02819_aCk(C02809_aCa.BLC_DM, string, uUID, "DM:" + (String)arrayList.get(0) + ":" + (String)arrayList.get(1));
            this.a(C02809_aCa.BLC_DM, c02813_aCe);
            c02813_aCe.bqf();
        } else if (c02813_aCe.atr().isEmpty()) {
            c02813_aCe.bqf();
        }
        C02809_aCa.BLC_DM.setSelectedChat(c02813_aCe);
        this.c(c02813_aCe);
        return true;
    }

    public void c(C02813_aCe c02813_aCe) {
        C02809_aCa c02809_aCa = c02813_aCe.bqa();
        ArrayList<C02813_aCe> arrayList = new ArrayList<C02813_aCe>((Collection)this.atn.get((Object)c02809_aCa));
        arrayList.remove(c02813_aCe);
        arrayList.add(0, c02813_aCe);
        this.atn.get((Object)c02809_aCa).clear();
        this.atn.get((Object)c02809_aCa).addAll(arrayList);
    }

    public void a(C02809_aCa c02809_aCa, C02813_aCe c02813_aCe) {
        this.atn.get((Object)c02809_aCa).add(c02813_aCe);
    }

    public void b(C02809_aCa c02809_aCa) {
        this.atp = c02809_aCa;
    }

    public C02809_aCa MI() {
        return this.atp;
    }

    public C02813_aCe cZ(String string) {
        for (C02809_aCa c02809_aCa : C02809_aCa.values()) {
            C02813_aCe c02813_aCe = this.a(c02809_aCa, string);
            if (c02813_aCe == null) continue;
            return c02813_aCe;
        }
        return null;
    }

    public C02813_aCe a(C02809_aCa c02809_aCa, String string) {
        for (C02813_aCe c02813_aCe : this.atn.get((Object)c02809_aCa)) {
            if (!c02813_aCe.getChannel().equals(string)) continue;
            return c02813_aCe;
        }
        return null;
    }

    public C02813_aCe i(UUID uUID) {
        for (C02813_aCe c02813_aCe : this.atn.get((Object)C02809_aCa.BLC_DM)) {
            if (!(c02813_aCe instanceof C02819_aCk) || !((C02819_aCk)c02813_aCe).getUuid().equals(uUID)) continue;
            return c02813_aCe;
        }
        return null;
    }

    public List<C02813_aCe> MJ() {
        ArrayList<C02813_aCe> arrayList = new ArrayList<C02813_aCe>();
        for (C02813_aCe c02813_aCe : this.atn.get((Object)C02809_aCa.BLC)) {
            if (!c02813_aCe.isHidden()) continue;
            arrayList.add(c02813_aCe);
        }
        return arrayList;
    }

    public boolean MK() {
        for (C02813_aCe c02813_aCe : this.atn.get((Object)C02809_aCa.BLC)) {
            if (c02813_aCe.getNumberOfUnreadMessages() <= 0) continue;
            return true;
        }
        return false;
    }

    public boolean ML() {
        for (C02813_aCe c02813_aCe : this.atn.get((Object)C02809_aCa.BLC_DM)) {
            if (c02813_aCe.getNumberOfUnreadMessages() <= 0) continue;
            return true;
        }
        return false;
    }

    public Map<C02809_aCa, Queue<C02813_aCe>> MM() {
        return this.atn;
    }

    public boolean j(UUID uUID) {
        return this.blockedUsers.containsKey(uUID);
    }

    public Map<UUID, String> MN() {
        return this.blockedUsers;
    }

    static /* synthetic */ boolean a(C01890_LJ c01890_LJ) {
        return c01890_LJ.initialized;
    }

    static /* synthetic */ void a(C01890_LJ c01890_LJ, C01898_LR c01898_LR) {
        c01890_LJ.a(c01898_LR);
    }
}

