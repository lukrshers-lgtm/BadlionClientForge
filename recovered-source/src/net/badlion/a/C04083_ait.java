/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  com.google.common.collect.Lists
 *  com.google.gson.JsonArray
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.commons.lang3.mutable.MutableFloat
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.common.base.Function;
import com.google.common.collect.Lists;
import com.google.gson.JsonArray;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01322_AY;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01341_Ar;
import net.badlion.a.C01343_At;
import net.badlion.a.C01508_Dz;
import net.badlion.a.C01565_FC;
import net.badlion.a.C01568_FF;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02032_Nt;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02464_WA;
import net.badlion.a.C02470_WG;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C02614_Ys;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02617_Yv;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02658_Zj;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02665_Zq;
import net.badlion.a.C02667_Zs;
import net.badlion.a.C02668_Zt;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C03255_aKw;
import net.badlion.a.C03542_aQR;
import net.badlion.a.C03915_afk;
import net.badlion.a.C04044_aiG;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04053_aiP;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04055_aiR;
import net.badlion.a.C04056_aiS;
import net.badlion.a.C04057_aiT;
import net.badlion.a.C04058_aiU;
import net.badlion.a.C04060_aiW;
import net.badlion.a.C04061_aiX;
import net.badlion.a.C04062_aiY;
import net.badlion.a.C04063_aiZ;
import net.badlion.a.C04092_ajB;
import net.badlion.a.C04093_ajC;
import net.badlion.a.C04094_ajD;
import net.badlion.a.C04095_ajE;
import net.badlion.a.C04097_ajG;
import net.badlion.a.C04100_ajJ;
import net.badlion.a.C04116_ajZ;
import net.badlion.a.C04118_ajb;
import net.badlion.a.C04120_ajd;
import net.badlion.a.C04123_ajg;
import net.badlion.a.C04142_ajz;
import net.badlion.a.C04147_akD;
import net.badlion.a.C04153_akJ;
import net.badlion.a.C04154_akK;
import net.badlion.a.C04155_akL;
import net.badlion.a.C04176_akg;
import net.badlion.a.C04185_akp;
import net.badlion.a.C04194_aky;
import net.badlion.a.C04232_alj;
import net.badlion.a.C04238_alp;
import net.badlion.a.C04253_amD;
import net.badlion.a.C04256_amG;
import net.badlion.a.C04258_amI;
import net.badlion.a.C04262_amM;
import net.badlion.a.C04265_amP;
import net.badlion.a.C04270_amU;
import net.badlion.a.C04271_amV;
import net.badlion.a.C04272_amW;
import net.badlion.a.C04274_amY;
import net.badlion.a.C04279_amd;
import net.badlion.a.C04280_ame;
import net.badlion.a.C04289_amn;
import net.badlion.a.C04301_amz;
import net.badlion.a.C04314_anL;
import net.badlion.a.C04320_anR;
import net.badlion.a.C04322_anT;
import net.badlion.a.C04325_anW;
import net.badlion.a.C04326_anX;
import net.badlion.a.C04328_anZ;
import net.badlion.a.C04330_anb;
import net.badlion.a.C04335_ang;
import net.badlion.a.C04343_ano;
import net.badlion.a.C04345_anq;
import net.badlion.a.C04346_anr;
import net.badlion.a.C04347_ans;
import net.badlion.a.C04348_ant;
import net.badlion.a.C04349_anu;
import net.badlion.a.C04357_aoB;
import net.badlion.a.C04361_aoF;
import net.badlion.a.C04380_aoY;
import net.badlion.a.C04382_aoa;
import net.badlion.a.C04384_aoc;
import net.badlion.a.C04385_aod;
import net.badlion.a.C04386_aoe;
import net.badlion.a.C04387_aof;
import net.badlion.a.C04388_aog;
import net.badlion.a.C04390_aoi;
import net.badlion.a.C04391_aoj;
import net.badlion.a.C04396_aoo;
import net.badlion.a.C04403_aov;
import net.badlion.a.C04404_aow;
import net.badlion.a.C04409_apA;
import net.badlion.a.C04410_apB;
import net.badlion.a.C04411_apC;
import net.badlion.a.C04412_apD;
import net.badlion.a.C04413_apE;
import net.badlion.a.C04414_apF;
import net.badlion.a.C04415_apG;
import net.badlion.a.C04416_apH;
import net.badlion.a.C04419_apK;
import net.badlion.a.C04420_apL;
import net.badlion.a.C04421_apM;
import net.badlion.a.C04425_apQ;
import net.badlion.a.C04426_apR;
import net.badlion.a.C04429_apU;
import net.badlion.a.C04431_apW;
import net.badlion.a.C04432_apX;
import net.badlion.a.C04433_apY;
import net.badlion.a.C04434_apZ;
import net.badlion.a.C04443_api;
import net.badlion.a.C04444_apj;
import net.badlion.a.C04449_apo;
import net.badlion.a.C04453_aps;
import net.badlion.a.C04455_apu;
import net.badlion.a.C04457_apw;
import net.badlion.a.C04458_apx;
import net.badlion.a.C04459_apy;
import net.badlion.a.C04460_apz;
import net.badlion.a.C04469_aqH;
import net.badlion.a.C04470_aqI;
import net.badlion.a.C04471_aqJ;
import net.badlion.a.C04472_aqK;
import net.badlion.a.C04473_aqL;
import net.badlion.a.C04474_aqM;
import net.badlion.a.C04477_aqP;
import net.badlion.a.C04478_aqQ;
import net.badlion.a.C04479_aqR;
import net.badlion.a.C04480_aqS;
import net.badlion.a.C04481_aqT;
import net.badlion.a.C04482_aqU;
import net.badlion.a.C04483_aqV;
import net.badlion.a.C04484_aqW;
import net.badlion.a.C04486_aqY;
import net.badlion.a.C04491_aqd;
import net.badlion.a.C04515_arA;
import net.badlion.a.C04517_arC;
import net.badlion.a.C04518_arD;
import net.badlion.a.C04519_arE;
import net.badlion.a.C04520_arF;
import net.badlion.a.C04521_arG;
import net.badlion.a.C04522_arH;
import net.badlion.a.C04524_arJ;
import net.badlion.a.C04525_arK;
import net.badlion.a.C04526_arL;
import net.badlion.a.C04527_arM;
import net.badlion.a.C04529_arO;
import net.badlion.a.C04531_arQ;
import net.badlion.a.C04534_arT;
import net.badlion.a.C04536_arV;
import net.badlion.a.C04537_arW;
import net.badlion.a.C04545_are;
import net.badlion.a.C04546_arf;
import net.badlion.a.C04547_arg;
import net.badlion.a.C04548_arh;
import net.badlion.a.C04550_arj;
import net.badlion.a.C04551_ark;
import net.badlion.a.C04552_arl;
import net.badlion.a.C04554_arn;
import net.badlion.a.C04555_aro;
import net.badlion.a.C04556_arp;
import net.badlion.a.C04558_arr;
import net.badlion.a.C04559_ars;
import net.badlion.a.C04560_art;
import net.badlion.a.C04561_aru;
import net.badlion.a.C04563_arw;
import net.badlion.a.C04565_ary;
import net.badlion.a.C04597_asd;
import net.badlion.a.C04598_ase;
import net.badlion.a.C04600_asg;
import net.badlion.a.C04602_asi;
import net.badlion.a.C04604_ask;
import net.badlion.a.C04605_asl;
import net.badlion.a.C04612_ass;
import net.badlion.a.C04616_asw;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04619_asz;
import net.badlion.a.C04843_axK;
import net.badlion.a.C05125_db;
import net.badlion.a.C05165_eO;
import net.badlion.a.C05172_eV;
import net.badlion.a.C05174_eX;
import net.badlion.a.C05203_f;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05212_fI;
import net.badlion.a.C05221_fR;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05228_fY;
import net.badlion.a.C05244_fo;
import net.badlion.a.C05246_fq;
import net.badlion.a.C05250_fu;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05284_gb;
import net.badlion.a.C05295_gm;
import net.badlion.a.C05296_gn;
import net.badlion.a.C05634_nG;
import net.badlion.a.C05637_nJ;
import net.badlion.a.C05657_nd;
import net.badlion.a.C05685_oE;
import net.badlion.a.C05687_oG;
import net.badlion.a.C05823_qk;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06431_C;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06433_E;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06434_F;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06435_G;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06436_H;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06437_I;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06439_K;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06441_M;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06443_a;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06444_b;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06446_d;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06447_e;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06448_f;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06453_g;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06455_i;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06456_j;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06457_k;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06458_l;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06459_m;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06472_n;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06473_o;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06476_r;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06477_s;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06478_t;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06479_u;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06481_w;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06482_x;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06484_z;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.PersistentValuesManager;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.C06450_a;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.C06451_b;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.C06452_c;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.C06461_a;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.C06463_c;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.C06468_h;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.C06470_j;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.C06471_k;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.DwarvenMinesData;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06485_A;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06486_B;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06487_C;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06488_D;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06490_F;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06493_H;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06498_M;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06499_N;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06500_O;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06501_P;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06507_V;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06508_W;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06509_X;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06510_Y;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06511_Z;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06512_a;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06515_aC;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06517_aE;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06518_aF;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06519_aG;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06520_aH;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06522_aJ;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06523_aa;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06524_ab;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06525_ac;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06526_ad;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06527_ae;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06528_af;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06529_ag;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06531_ai;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06533_ak;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06534_al;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06535_am;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06536_an;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06537_ao;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06538_ap;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06539_aq;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06541_as;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06544_av;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06545_aw;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06546_ax;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06547_ay;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06548_az;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06549_b;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06551_d;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06573_e;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06574_f;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06575_g;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06576_h;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06577_i;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06578_j;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06579_k;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06580_l;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06581_m;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06582_n;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06583_o;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06584_p;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06585_q;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06586_r;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06587_s;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06588_t;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06589_u;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06590_v;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06592_x;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.FairySoulWaypoints;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.C06553_a;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.C06557_e;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.C06558_f;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.C06560_h;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.C06564_l;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.C06565_m;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.C06566_n;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.C06568_p;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.C06570_r;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.C06571_s;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.C06572_t;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.DwarvenMinesScoreboard;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C06944_ad;
import net.badlion.clientcommon.util.C06966_az;
import net.badlion.clientcommon.util.C07015_bv;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableFloat;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C04083_ait
extends C02615_Yt {
    public static final Pattern TD = Pattern.compile("\\w{3,16}");
    private static final Logger LOGGER = LogManager.getLogger(C04083_ait.class);
    public static final Pattern bgP = Pattern.compile("\u2727?(?<damage>(\\d[,.]?)+)[\u2694+\u2727\u2764\u265e\u2604\u2737]*");
    public static final Pattern bgQ = Pattern.compile("[^a-z A-Z:0-9_/'.!\u00a7\\[\\]\u2764]");
    public static final Pattern bgR = Pattern.compile("(?i)\\u00A7[0-9A-FK-OR]");
    private static final Pattern bgS = Pattern.compile("(?:\\[[a-zA-Z0-9_]+\\+*] )?([a-zA-Z0-9_]+) has disbanded the party!");
    private static final Pattern aVx = Pattern.compile("-+\n(?:\\[[a-zA-Z0-9_]+\\+*] )?([a-zA-Z0-9_]+) has invited you to join their party!\nYou have 60 seconds to accept. Click here to join!\n-+");
    public static final Pattern bgT = Pattern.compile("((?<!^,)\\d+(,(?!$)|$))*");
    public static final Pattern bgU = Pattern.compile(" {10,50}(?<boss>BLADESOUL|MAGMA BOSS|BARBARIAN DUKE X|MAGE OUTLAW|ASHFANG) DOWN!");
    public static C02554_Xl bgV;
    @C04056_aiS
    public final transient C04100_ajJ bgW = new C04100_ajJ();
    public final transient List<String> baZ;
    public final transient C07049_cx<MutableBoolean> refreshSettings = mutableBoolean -> this.refreshSettingsPage();
    @C04056_aiS
    public static final C04325_anW bgX;
    public static final C03542_aQR bgY;
    public static final C03542_aQR bgZ;
    public static final C03542_aQR bha;
    @C04056_aiS
    public static final C06479_u bhb;
    @C04056_aiS
    public static final C06484_z bhc;
    public static final C06446_d bhd;
    @C04056_aiS
    public static final C06472_n bhe;
    @C04056_aiS
    public static final C06448_f bhf;
    @C04056_aiS
    public static final C04602_asi bhg;
    @C04056_aiS
    public static final C04604_ask bhh;
    @C04056_aiS
    public static final C04605_asl bhi;
    public static final C06457_k bhj;
    @C04056_aiS
    public static final C06458_l bhk;
    @C04056_aiS
    public static final C06476_r bhl;
    @C04056_aiS
    public static final C06482_x bhm;
    public static final C06439_K bhn;
    @C04056_aiS
    public static final C06434_F bho;
    @C04056_aiS
    public static final C06455_i bhp;
    public static final C06456_j bhq;
    public static final PersistentValuesManager bhr;
    public static final C04320_anR bhs;
    public static final C04449_apo bht;
    @C04056_aiS
    public static final C06443_a bhu;
    @C04056_aiS
    public static final C06459_m bhv;
    public static final C04453_aps bhw;
    @C04056_aiS
    public static final C06447_e bhx;
    @C04056_aiS
    public static final C06431_C bhy;
    public static final C06433_E bhz;
    @C04056_aiS
    public static final C04265_amP bhA;
    @C04056_aiS
    public static final C04443_api bhB;
    public static final C04444_apj bhC;
    public static final C06435_G bhD;
    @C04056_aiS
    public static final C04147_akD bhE;
    @C04056_aiS
    public static final C06481_w bhF;
    @C04056_aiS
    public static final C06437_I bhG;
    @C04056_aiS
    public static final C04357_aoB bhH;
    public static final C04194_aky bhI;
    public static final C06478_t bhJ;
    @C04056_aiS
    public static final C04314_anL bhK;
    @C04056_aiS
    public static final C06452_c bhL;
    @C04056_aiS
    public static final C04301_amz bhM;
    public static final C06468_h bhN;
    @C04056_aiS
    public static final C06441_M bhO;
    @C04056_aiS
    public static final C06453_g bhP;
    public static final C04471_aqJ bhQ;
    @C04056_aiS
    public static final C04343_ano bhR;
    @C04056_aiS
    public static final C06537_ao bhS;
    @C04056_aiS
    public static final C04270_amU bhT;
    @C04056_aiS
    public static final C04271_amV bhU;
    @C04056_aiS
    public static final C06473_o bhV;
    @C04056_aiS
    public static final C04470_aqI bhW;
    @C04056_aiS
    public static final C04432_apX bhX;
    @C04056_aiS
    public static final C06444_b bhY;
    @C04056_aiS
    public static final C06477_s bhZ;
    @C04056_aiS
    public static final C04185_akp bia;
    @C04056_aiS
    public static final C04491_aqd bib;
    @C04056_aiS
    public static final C04482_aqU bic;
    @C04056_aiS
    public static final C04256_amG bid;
    public static final C04262_amM bie;
    @C04056_aiS
    public static final C06471_k bif;
    @C04056_aiS
    public static final C04386_aoe big;
    @C04056_aiS
    public static final C04384_aoc bih;
    @C04056_aiS
    public static final C04382_aoa bii;
    @C04056_aiS
    public static final C04391_aoj bij;
    @C04056_aiS
    public static final C04387_aof bik;
    @C04056_aiS
    public static final C04335_ang bil;
    @C04056_aiS
    public static final C04385_aod bim;
    @C04056_aiS
    public static final C04390_aoi bio;
    @C04056_aiS
    public static final C04326_anX bip;
    @C04056_aiS
    public static final C04328_anZ biq;
    public static final C04280_ame bir;
    @C04056_aiS
    public static final C04274_amY bis;
    @C04056_aiS
    public static final C06463_c bit;
    @C04056_aiS
    public static final C04176_akg biu;
    public static final C06518_aF biv;
    @C04056_aiS
    public static final C04253_amD biw;
    private static int bix;
    private static long biy;
    private static int biz;
    public final transient C06450_a biA = new C06450_a();
    @C04056_aiS
    @C02746_aBQ
    public final C04479_aqR m7P5Stuff = new C04479_aqR();
    @C04056_aiS
    @C02746_aBQ
    public final C03915_afk customEnchantColorSettings = new C03915_afk();
    @C04056_aiS
    @C02746_aBQ
    public final C04480_aqS secretCollectIndicator = new C04480_aqS();
    @C02746_aBQ
    public final C06548_az triviaAskerSolver = new C06548_az();
    @C02746_aBQ
    public final C04537_arW waterRoomSolver = new C04537_arW();
    @C02746_aBQ
    private final MutableBoolean lockInventorySlots = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableBoolean bindInventorySlots = new MutableBoolean(false);
    @C02746_aBQ
    private final C06581_m darkAuctionTimer = new C06581_m();
    @C02746_aBQ
    private final C06533_ak skeletonHelmetCounter = new C06533_ak();
    @C02746_aBQ
    private final C04460_apz healthBar = new C04460_apz();
    @C02746_aBQ
    @C04056_aiS
    private final C04434_apZ trophyFishExchange = new C04434_apZ();
    @C02746_aBQ
    private final C04409_apA healthTextBar = new C04409_apA();
    @C02746_aBQ
    private final C04410_apB healthUpdatesBar = new C04410_apB();
    @C02746_aBQ
    private final C04419_apK riftTimeBar = new C04419_apK();
    @C02746_aBQ
    private final C04420_apL riftTimeTextBar = new C04420_apL();
    @C02746_aBQ
    private final C04411_apC manaBar = new C04411_apC();
    @C02746_aBQ
    private final C04412_apD manaTextBar = new C04412_apD();
    @C02746_aBQ
    private final C04458_apx defenceTextBar = new C04458_apx();
    @C02746_aBQ
    private final C04457_apw defencePercentageBar = new C04457_apw();
    @C02746_aBQ
    private final C04416_apH speedPercentageBar = new C04416_apH();
    @C02746_aBQ
    private final C04414_apF skillTextBar = new C04414_apF();
    @C02746_aBQ
    private final C06508_W itemPickupLogBar = new C06508_W();
    @C02746_aBQ
    private final C04415_apG slayerIndicatorBar = new C04415_apG();
    @C02746_aBQ
    private final C06522_aJ zealotCounterMod = new C06522_aJ();
    @C02746_aBQ
    private final C06525_ac powerOrbStatus = new C06525_ac();
    @C02746_aBQ
    private final C06545_aw totalZealotCount = new C06545_aw();
    @C02746_aBQ
    private final C06536_an summoningEyeCount = new C06536_an();
    @C02746_aBQ
    @C04056_aiS
    private final C04396_aoo riftSlayerFeatures = new C04396_aoo();
    @C02746_aBQ
    private final C06551_d showAverageZealotsPerEye = new C06551_d();
    @C02746_aBQ
    private final C06544_av tickerChargesDisplay = new C06544_av();
    @C02746_aBQ
    @Deprecated
    private final C06538_ap tabEffectTimers = new C06538_ap();
    @C02746_aBQ
    private final C06574_f birchParkRainmakerTimer = new C06574_f();
    @C02746_aBQ
    private final C04597_asd denRainTimer = new C04597_asd();
    @C02746_aBQ
    private final C06578_j combatTimerDisplay = new C06578_j();
    @C02746_aBQ
    private final C06487_C endstoneProtectorDisplay = new C06487_C();
    @C02746_aBQ
    private final C04560_art dropshipAlert = new C04560_art();
    @C02746_aBQ
    private final C06573_e baitList = new C06573_e();
    @C02746_aBQ
    private final C06549_b adBlock = new C06549_b();
    @C02746_aBQ
    private final C06575_g breadCrumbs = new C06575_g();
    @C02746_aBQ
    private final C06498_M ferocityIndicator = new C06498_M();
    @C02746_aBQ
    private final C06500_O heartOfTheMountainShowcase = new C06500_O();
    @C02746_aBQ
    private final C06523_aa petDisplay = new C06523_aa();
    @C02746_aBQ
    private final C04258_amI skymartCopperValues = new C04258_amI();
    @C02746_aBQ
    private final C06509_X jacobsContestTimer = new C06509_X();
    @C02746_aBQ
    private final C04413_apE skillBar = new C04413_apE();
    @C02746_aBQ
    private final C06587_s dungeonMap = new C06587_s();
    @C02746_aBQ
    private final C06588_t dungeonMapTwo = new C06588_t();
    @C02746_aBQ
    private final C04232_alj mapSettings = new C04232_alj();
    @C02746_aBQ
    private final C04472_aqK dungeonRoomName = new C04472_aqK();
    @C02746_aBQ
    private final C06585_q dungeonCollectedEssencesDisplay = new C06585_q();
    @C02746_aBQ
    private final C06490_F essenceDisplay = new C06490_F();
    @C02746_aBQ
    private final C06529_ag scathaDisplay = new C06529_ag();
    @C02746_aBQ
    @C04056_aiS
    public final C04388_aog riftWizardman4InARow = new C04388_aog();
    @C02746_aBQ
    public final C06586_r dungeonDeathCounter = new C06586_r();
    @C02746_aBQ
    private final C06589_u dungeonMilestoneDisplay = new C06589_u();
    @C02746_aBQ
    private final C06485_A dungeonSecrets = new C06485_A();
    @C02746_aBQ
    @C04056_aiS
    private final C06486_B dungeonsHealerCooldownDisplay = new C06486_B();
    @C02746_aBQ
    private final C06579_k cookieBuffTimer = new C06579_k();
    @C02746_aBQ
    private final C04521_arG revenantSlayerTracker = new C04521_arG();
    @C02746_aBQ
    private final C04525_arK tarantulaSlayerTracker = new C04525_arK();
    @C02746_aBQ
    private final C04524_arJ svenSlayerTracker = new C04524_arJ();
    @C02746_aBQ
    private final C04526_arL voidgloomSlayerTracker = new C04526_arL();
    @C02746_aBQ
    private final C04520_arF demonlordSlayerTracker = new C04520_arF();
    @C02746_aBQ
    private final C06520_aH witherImpactTimer = new C06520_aH();
    @C02746_aBQ
    private final C06510_Y legionCounter = new C06510_Y();
    @C02746_aBQ
    private final C06584_p dragonTrackerDisplay = new C06584_p();
    @C02746_aBQ
    private final C06528_af rockPetDisplay = new C06528_af();
    @C02746_aBQ
    private final C06583_o dolphinPetCounter = new C06583_o();
    @C02746_aBQ
    private final C06493_H expGlobes = new C06493_H();
    @C02746_aBQ
    private final C04421_apM bazaarHelper = new C04421_apM();
    @C02746_aBQ
    private final C04425_apQ bazaarSuggestions = new C04425_apQ();
    @C02746_aBQ
    @C04056_aiS
    private final C04515_arA keyGuardianTimer = new C04515_arA();
    @C02746_aBQ
    private final C04527_arM blazeRoomSolver = new C04527_arM();
    @C02746_aBQ
    private final C06541_as ticTacToeSolver = new C06541_as();
    @C02746_aBQ
    private final C06519_aG weirdosRiddleSolver = new C06519_aG();
    @C02746_aBQ
    private final C06531_ai silverfishPathSolver = new C06531_ai();
    @C02746_aBQ
    private final C04536_arV teleportPadSolver = new C04536_arV();
    @C02746_aBQ
    private final C06580_l creeperRoom = new C06580_l();
    @C02746_aBQ
    private final C04534_arT iceFillSolver = new C04534_arT();
    @C02746_aBQ
    private final C04529_arO boulderSolver = new C04529_arO();
    @C02746_aBQ
    private final C06539_aq terminalSolver = new C06539_aq();
    @C02746_aBQ
    private final C06590_v dungeonProfitCalculator = new C06590_v();
    @C02746_aBQ
    private final FairySoulWaypoints fairySoulWaypoints = new FairySoulWaypoints();
    @C02746_aBQ
    private final C06568_p gemstoneWaypoints = new C06568_p();
    @C02746_aBQ
    private final C04478_aqQ lividHealthDisplayMod = new C04478_aqQ();
    @C02746_aBQ
    private final C06592_x dungeonSecretWaypoints = new C06592_x();
    @C02746_aBQ
    private final C04600_asg skyblockStatsDisplay = new C04600_asg();
    @C02746_aBQ
    private final C06499_N fishingUtilitiesDisplay = new C06499_N();
    @C02746_aBQ
    private final C04598_ase dungeonStatsDisplay = new C04598_ase();
    @C02746_aBQ
    private final DwarvenMinesScoreboard dwarvenMinesScoreboard = new DwarvenMinesScoreboard();
    @C02746_aBQ
    private final C04459_apy drillFuelBar = new C04459_apy();
    @C02746_aBQ
    private final C06535_am soulflowShowcase = new C06535_am();
    @C02746_aBQ
    private final C06515_aC voidgloomInfo = new C06515_aC();
    @C02746_aBQ
    private final C06517_aE voidgloomNukeTimer = new C06517_aE();
    @C02746_aBQ
    private final C06564_l dwarvenMinesWaypoints = new C06564_l();
    @C02746_aBQ
    private final C06553_a automatonPartsDisplay = new C06553_a();
    @C02746_aBQ
    private final C06526_ad prehistoricEggDisplay = new C06526_ad();
    @C02746_aBQ
    private final C06571_s miningPassDisplay = new C06571_s();
    @C02746_aBQ
    private final C06560_h dwarvenMinesMap = new C06560_h();
    @C02746_aBQ
    private final C06557_e crystalHollowsMap = new C06557_e();
    @C02746_aBQ
    private final C06570_r metalDetectorDisplay = new C06570_r();
    @C02746_aBQ
    private final C06512_a abilityCooldownTimer = new C06512_a();
    @C02746_aBQ
    private final C06507_V invincibilityTimer = new C06507_V();
    @C02746_aBQ
    @C04056_aiS
    private final C06558_f crystalHollowsWaypoints = new C06558_f();
    @C02746_aBQ
    private final C06572_t pickonimbusDurabilityDisplay = new C06572_t();
    @C02746_aBQ
    private final C06547_ay treasureChestHelper = new C06547_ay();
    @C02746_aBQ
    private final C04474_aqM dungeonTimers = new C04474_aqM();
    @C02746_aBQ
    private final C04433_apY kuudraTimers = new C04433_apY();
    @C02746_aBQ
    private final C04473_aqL dungeonScoreCalculator = new C04473_aqL();
    @C02746_aBQ
    private final C06488_D enhancedMinionMenuDisplay = new C06488_D();
    @C02746_aBQ
    private final C04426_apR bingoMod = new C04426_apR();
    @C02746_aBQ
    private final C04431_apW crimsonIsleMap = new C04431_apW();
    @C02746_aBQ
    private final C04558_arr jerryBoxCooldownTimer = new C04558_arr();
    @C02746_aBQ
    private final C04559_ars jerryBoxTracker = new C04559_ars();
    @C02746_aBQ
    private final C04349_anu glowingMushroomHighlight = new C04349_anu();
    @C02746_aBQ
    private final C04348_ant endNodeHighlight = new C04348_ant();
    @C02746_aBQ
    private final C04154_akK mobHealthDisplay = new C04154_akK();
    @C02746_aBQ
    private final C06461_a gemstoneMiningProfit = new C06461_a();
    @C02746_aBQ
    private final C06470_j powderMiningTracker = new C06470_j();
    @C02746_aBQ
    private final C04155_akL terminalWaypoints = new C04155_akL();
    @C02746_aBQ
    private final C06577_i chumBucketHider = new C06577_i();
    @C02746_aBQ
    private final C06576_h chatLocation = new C06576_h();
    @C02746_aBQ
    private final C06582_n disableEndermanTeleportation = new C06582_n();
    @C02746_aBQ
    public final C04403_aov deadCatWaypoints = new C04403_aov();
    @C02746_aBQ
    public final C04404_aow enigmaSoulWaypoints = new C04404_aow();
    @C02746_aBQ
    @C04056_aiS
    private final C04057_aiT exampleMod = new C04057_aiT();
    @C02746_aBQ
    @C04056_aiS
    private final C04058_aiU exampleGuiComponentMod = new C04058_aiU();
    @C02746_aBQ
    private final C04545_are cropMilestoneTracker = new C04545_are();
    @C02746_aBQ
    private final C04518_arD skillExpTracker = new C04518_arD();
    @C02746_aBQ
    private final C04517_arC riftMap = new C04517_arC();
    @C02746_aBQ
    private final C06511_Z lobbyDay = new C06511_Z();
    @C02746_aBQ
    private final C06546_ax toxicArrowPoisonCounter = new C06546_ax();
    @C02746_aBQ
    private final C04519_arE totemOfCorruptionTimer = new C04519_arE();
    @C02746_aBQ
    private final C04483_aqV blessingDisplay = new C04483_aqV();
    @C02746_aBQ
    @C04056_aiS
    private final C06527_ae quiverDisplay = new C06527_ae();
    @C02746_aBQ
    @C04056_aiS
    private final C04547_arg farmingPestTimer = new C04547_arg();
    @C02746_aBQ
    @C04056_aiS
    private final C04550_arj gardenVisitorDisplay = new C04550_arj();
    @C02746_aBQ
    @C04056_aiS
    private final C04551_ark pestRepellentDuration = new C04551_ark();
    @C02746_aBQ
    @C04056_aiS
    public final C04548_arh farmingTracker = new C04548_arh();
    @C02746_aBQ
    @C04056_aiS
    public final C04429_apU centuryCakeTimer = new C04429_apU();
    @C02746_aBQ
    @C04056_aiS
    public final C04552_arl pestsHighlight = new C04552_arl();
    @C02746_aBQ
    @C04056_aiS
    public final C04477_aqP highlightStarredMobs = new C04477_aqP();
    @C02746_aBQ
    @C04056_aiS
    public final C04563_arw zombieShootout = new C04563_arw();
    @C02746_aBQ
    @C04056_aiS
    public final C04561_aru minesweeper = new C04561_aru();
    @C02746_aBQ
    private final C04556_arp chestWorth = new C04556_arp();
    @C02746_aBQ
    @C04056_aiS
    public final C06534_al skyblockScoreboard = new C06534_al();
    @C02746_aBQ
    @C04056_aiS
    public final C04486_aqY terminalSolvers = new C04486_aqY();
    @C02746_aBQ
    @C04056_aiS
    private final C04481_aqT spiritBearHighlight = new C04481_aqT();
    @C02746_aBQ
    @C04056_aiS
    public final C04330_anb clientSideMining = new C04330_anb();
    @C02746_aBQ
    @C04056_aiS
    public final C04272_amW smoothAote = new C04272_amW();
    @C02746_aBQ
    @C04056_aiS
    private final C04565_ary glaciteTunnelsWaypoints = new C04565_ary();
    @C02746_aBQ
    public MutableBoolean fancyFont = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean hidePlayersNearNPCs = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean hidePlayersInLobby = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean ignoreItemFrameClicks = new MutableBoolean(false);
    @C02746_aBQ
    @Deprecated
    public C06966_az showMagmaBossTimer = new C06966_az(false);
    @C02746_aBQ
    @Deprecated
    public MutableBoolean showMagmaBossTimerInOtherGames = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showDarkAuctionTimer = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showDarkAuctionTimerInOtherGames = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showBackpackPreview = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showBackpackPreviewShift = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean makeBackpackInventoriesColored = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean hideBones = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean skeletonHelmetBar = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean avoidBreakingStems = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean onlyMineOresDeepCavern = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean stopBowChargeReset = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean disableEmberRod = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean dontResetCursorInventory = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean hideFoodAndArmorBars = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean hideVanillaHealthBar = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showManaBar = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showManaText = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showHealthBar = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showHealthText = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showDefenceText = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showDefencePercentage = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showHealthUpdates = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showSpeedPercentage = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showCollectionProgress = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean slayerIndicator = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean changeBarColorForPotions = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public MutableBoolean changeBarColorForAbsorption = new MutableBoolean(false);
    @C02746_aBQ
    @Deprecated
    public MutableBoolean alertMagmaBoss = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean alertInventoryFull = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean alertSummoningEye = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean alertSpecialZealot = new MutableBoolean(false);
    @C02746_aBQ
    public C02797_aCO alertsColor = new C02797_aCO(-43691);
    @C02746_aBQ
    public MutableBoolean alertStoppedMinions = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean alertFullMinions = new MutableBoolean(false);
    @C02746_aBQ
    public C02797_aCO minionWarningsColor = new C02797_aCO(-43691);
    @C02746_aBQ
    public MutableDouble warningCooldown = new MutableDouble(4.0);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16")
    public final MutableBoolean showVoidgloomLazerTimer = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean alertVoidgloomBeacon = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.5")
    public MutableBoolean voidgloomBeaconRedScreen = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean voidgloomBeaconHighlight = new MutableBoolean(false);
    @C02746_aBQ
    public C02797_aCO voidgloomBeaconColor = new C02797_aCO(-855703552);
    @C02746_aBQ
    public MutableBoolean voidgloomBeaconBeam = new MutableBoolean(false);
    @C02746_aBQ
    public C04843_axK.N06148_b voidgloomBeaconBeamMode = C04843_axK.N06148_b.SINGLE;
    @C02746_aBQ
    @C02754_aBY(bpX="3.5")
    public MutableBoolean voidgloomBeaconTimer = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean alertVoidgloomSkull = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean voidgloomSkullHighlight = new MutableBoolean(false);
    @C02746_aBQ
    public C02797_aCO voidgloomSkullColor = new C02797_aCO(-855703552);
    @C02746_aBQ
    @C02754_aBY(bpX="3.5")
    public MutableBoolean showVoidgloomInfo = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16")
    public final MutableBoolean slayerMinibossHighlight = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16")
    public final MutableBoolean slayerMinibossSpawnAlert = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16")
    public final MutableBoolean slayerMinibossSpawnPing = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16")
    public final MutableBoolean slayerAreaMinibossHighlight = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16")
    public final MutableBoolean slayerMinibossDisableWhenBoss = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public MutableBoolean colorBlazeSlayer = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.5")
    public MutableBoolean enableSoulflowShowcase = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showWitherImpactTimer = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16", bpY="showWitherImpactTimer")
    public C06520_aH.N08004_a witherImpactDisplayMode = C06520_aH.N08004_a.FULL;
    @C02746_aBQ
    @C02754_aBY(bpX="3.16", bpY="showWitherImpactTimer")
    public MutableBoolean witherImpactHideWhenReady = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16", bpY="showWitherImpactTimer")
    public MutableBoolean witherImpact1Dp = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showLegionCounter = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean greenEnderChests = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean dropConfirmation = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean dropConfirmationInOtherGames = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean preventDropSellRareItems = new MutableBoolean(false);
    @C02746_aBQ
    public C06966_az showEnchantmentsReforges = new C06966_az(false);
    @C02746_aBQ
    public MutableBoolean legendarySeaCreatureWarning = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean onlyBreakLogsPark = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean bossApproachAlert = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean disableTeleportPadMessages = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean enableBaitList = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean enableAdBlock = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean enablePetDisplay = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public C06523_aa.N08008_a petDisplayType = C06523_aa.N08008_a.BOTH;
    @C02746_aBQ
    public MutableDouble hiddenPlayerRadius = new MutableDouble(0.0);
    @C02746_aBQ
    public MutableBoolean showJacobContestTimer = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showJacobContestTimerInOtherGames = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showPersonalCompactorPreview = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showExpGlobes = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean betterBatphone = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean enableBazaarHelper = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean enableBazaarSuggestions = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean enableChestWorth = new MutableBoolean(false);
    @C02746_aBQ
    public C04556_arp.N05775_b enableChestWorthWhere = C04556_arp.N05775_b.WHITELIST;
    @C02746_aBQ
    public MutableBoolean enableBlazeSolver = new MutableBoolean(false);
    @C02746_aBQ
    public C04527_arM.N05735_a blazeSolverMode = C04527_arM.N05735_a.OUTLINE;
    @C02746_aBQ
    public C02797_aCO blazeSmallTextColor = new C02797_aCO(-256);
    @C02746_aBQ
    public C02797_aCO blazeLargeTextColor = new C02797_aCO(-16711936);
    @C02746_aBQ
    public MutableBoolean blazeSolverSimpleMode = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15", bpY="blazeSolverSimpleMode")
    public MutableBoolean blazeSolverRenderLine = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean enableSilverfishPathSolver = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean enableTicTacToeSolver = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean enableTeleportPadSolver = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean enableIceFillSolver = new MutableBoolean(false);
    @C02746_aBQ
    public C02797_aCO iceFillSolverColor = new C02797_aCO(-65536);
    @C02746_aBQ
    public MutableDouble iceFillSolverLineWidth = new MutableDouble(3.0);
    @C02746_aBQ
    public MutableBoolean enableBoulderSolver = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean boulderSolverButtons = new MutableBoolean(false);
    @C02746_aBQ
    public C06966_az enableTerminalSolver = new C06966_az(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.17", bpY="enableTerminalSolver")
    public C06966_az terminalSolverHideTooltip = new C06966_az(true);
    @C02746_aBQ
    public C06966_az enableDungeonProfitCalculator = new C06966_az(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public MutableBoolean highlightUnopenedCroesusChests = new MutableBoolean(false);
    @C02746_aBQ
    public C06590_v.N08099_a dungeonProfitCalculatorType = C06590_v.N08099_a.LOWEST_BIN;
    @C02746_aBQ
    public MutableBoolean enableExperimentationSolver = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean autoAcceptRepartyInvites = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean realLividTracker = new MutableBoolean(false);
    @C02754_aBY(bpX="3.16")
    @C02746_aBQ
    public MutableBoolean lividTrackerOverwriteColor = new MutableBoolean(false);
    @C02754_aBY(bpX="3.16")
    @C02746_aBQ
    public C02797_aCO lividTrackerOverwriteColorColor = new C02797_aCO(-16711936);
    @C02746_aBQ
    public MutableBoolean lividHealthDisplay = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean lividHealthDisplayOnlyInBossRoom = new MutableBoolean(false);
    @C02754_aBY(bpX="3.5")
    @C02746_aBQ
    public MutableBoolean skyMallBuffWarning = new MutableBoolean(false);
    @C02754_aBY(bpX="3.5")
    @C02746_aBQ
    public MutableBoolean radiusShowcase = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.5")
    public MutableBoolean showDwarvenMinesMap = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.5")
    public C02797_aCO dwarvenMinesMapColor = new C02797_aCO(-65536);
    @C02746_aBQ
    public C02565_Xw.N03455_a lockInventorySlotsKey = C02565_Xw.N03455_a.KEY_O;
    @C02746_aBQ
    public C05295_gm lockInventorySlotKeybinding = new C05295_gm(C02565_Xw.N03455_a.KEY_O, false, false, false);
    @C02746_aBQ
    public C05295_gm bindInventorySlotKeybinding = new C05295_gm();
    @C02746_aBQ
    public C02565_Xw.N03455_a repartyKey = C02565_Xw.N03455_a.KEY_UNKNOWN;
    @C02746_aBQ
    public C05295_gm repartyKeybinding = new C05295_gm();
    @C02746_aBQ
    public C05295_gm fairySoulWaypointKeybinding = new C05295_gm();
    @C02746_aBQ
    public C05295_gm itemsAndRecipeUiKeybinding = new C05295_gm();
    @C02746_aBQ
    public C05295_gm sendChatLocation = new C05295_gm();
    @C02746_aBQ
    public C05295_gm chatLocationTemporaryWaypoint = new C05295_gm();
    @C02746_aBQ
    private Set<Integer> lockedSlots = new HashSet<Integer>();
    @C02746_aBQ
    private Set<Integer> lockedSlotsRift = new HashSet<Integer>();
    @C02746_aBQ
    private Map<Integer, Integer> boundSlots = new HashMap<Integer, Integer>();
    @C02746_aBQ
    private Map<Integer, Integer> boundSlotsRift = new HashMap<Integer, Integer>();
    @C02746_aBQ
    public MutableBoolean replaceRomanNumerals = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showAnvilUses = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean fishingSoundIndicator = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean avoidBlinkingNightVision = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean disableMinionLocationWarning = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean disableDungeonsNPCMessages = new MutableBoolean(false);
    @C02746_aBQ
    public C06966_az preventMovementOnDeath = new C06966_az(false);
    @C02746_aBQ
    public MutableBoolean showItemCooldowns = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean jungleAxeCooldown = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean hideGreyEnchants = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean organizeEnchantments = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean craftingPatterns = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean itemPickupLog = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean zealotCounter = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean zealotCounterNestOnly = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.12")
    public MutableBoolean zealotCounterEndOnly = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean onlyMineValuablesNether = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean hidePetHealthBar = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean disableMagicalSoupMessages = new MutableBoolean(false);
    @C02746_aBQ
    @Deprecated
    public MutableBoolean hideNightVisionFromTimers = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean noArrowsLeftAlert = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean cakeBagPreview = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean disableSBAMiningMessages = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showBrokenFragments = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean turnBowGreenToxicArrowPoison = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean toxicArrowPoisonHud = new MutableBoolean(false);
    @C02746_aBQ
    public C06546_ax.N08040_a toxicArrowPoisonMode = C06546_ax.N08040_a.FULL;
    @C02746_aBQ
    public MutableBoolean fancyWarpMenu = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean fancyWarpMenuDoubleWarp = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showPowerOrbStatus = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean powerOrbDetailedMode = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showTotalZealotCount = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showSummoningEyeCount = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showShowAverageZealotsPerEye = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showTickerChargesDisplay = new MutableBoolean(false);
    @C02746_aBQ
    @Deprecated
    public MutableBoolean showTabEffectTimers = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showBirchParkRainmakerTimer = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showCombatTimerDisplay = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showEndstoneProtectorDisplay = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean changeZealotColor = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean itemRarityShowcase = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean itemRarityShowcaseRounded = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean glowingDroppedItems = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean glowingDungeonTeammates = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showGlowingItemsOnIsland = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showBaseStatBoost = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showBaseStatBoostColorByRarity = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showItemDungeonFloor = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showRarityUpgraded = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showSwordKills = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showExpertiseKills = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean actionsUntilNextLevel = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean skillPercentageInsteadOfXP = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showSkillXPGained = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showSkillBar = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean stopBonzoStaffSounds = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean healingCircleOverlay = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean hideOtherPlayersPresents = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean easierPresentOpening = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean compactTabList = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean muteFishHat = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean muteStereoPants = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showDungeonRoomName = new MutableBoolean(false);
    @C02746_aBQ
    @Deprecated
    public MutableBoolean rotateMap = new MutableBoolean(false);
    @C02746_aBQ
    @Deprecated
    public MutableBoolean rotateMapAroundPlayer = new MutableBoolean(false);
    @C02746_aBQ
    @Deprecated
    public MutableDouble mapZoom = new MutableDouble(1.0);
    @C02746_aBQ
    @Deprecated
    public MutableBoolean showPlayerHeadsOnMap = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean criticalDungeonTeammates = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.17")
    public MutableBoolean dungeonTeamNameHighlight = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showDungeonMilestoneDisplay = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showDungeonCollectedEssencesDisplay = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="4.3")
    public MutableBoolean showScathaCounterHud = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="4.3")
    public MutableBoolean scathaCounterCooldown = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="4.3")
    public MutableBoolean scathaCounterSinceLastPet = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="4.3")
    public MutableBoolean scathaCounterSinceLastScatha = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="4.3")
    public MutableBoolean scathaCounterTimeFarming = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="4.3")
    public MutableBoolean scathaCounterScathaStreak = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="4.3")
    public MutableBoolean scathaCounterTimeAndWall = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="4.3")
    public MutableBoolean scathaCounterSpawnsTable = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="4.3")
    public MutableBoolean scathaCounterPetsCounter = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="4.3")
    public MutableBoolean showEssenceHud = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="4.3")
    public C02797_aCO showEssenceHudColor = new C02797_aCO(-1);
    @C02746_aBQ
    @C02754_aBY(bpX="4.3")
    public MutableBoolean essenceHudIslandSpecific = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="4.3")
    public MutableBoolean showWitherEssenceInHud = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="4.3")
    public MutableBoolean showSpiderEssenceInHud = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="4.3")
    public MutableBoolean showUndeadEssenceInHud = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="4.3")
    public MutableBoolean showDragonEssenceInHud = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="4.3")
    public MutableBoolean showGoldEssenceInHud = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="4.3")
    public MutableBoolean showDiamondEssenceInHud = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="4.3")
    public MutableBoolean showIceEssenceInHud = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="4.3")
    public MutableBoolean showCrimsonEssenceInHud = new MutableBoolean(true);
    @C02746_aBQ
    public MutableBoolean showDungeonDeathCounter = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showDungeonSecretDisplay = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showDungeonsHealerCooldownDisplay = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean enableTriviaAskerSolver = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showBoosterCookieTimer = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean boosterCookieTimeLimit = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showBuildersWandOverlay = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public final MutableBoolean showBuildersRulerOverlay = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showRockPetCounter = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showDolphinPetCounter = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showDragonTracker = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showDragonTrackerNestOnly = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean dragonTrackerColorByRarity = new MutableBoolean(true);
    @C02746_aBQ
    public MutableBoolean enableWeirdosRiddleSolver = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean enableWaterRoomSolver = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15", bpY="enableWaterRoomSolver")
    public MutableBoolean enableWaterRoomAdvancedSolver = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean waterPuzzleRenderLever = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean findFairySouls = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean renderFairySoulBeam = new MutableBoolean(true);
    @C02746_aBQ
    public MutableBoolean secretRoutesEnabled = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean defaultSecretRoutesEnabled = new MutableBoolean(true);
    @C02746_aBQ
    public MutableBoolean secretRoutesNamesAtStart = new MutableBoolean(false);
    @C02746_aBQ
    public C02797_aCO secretRoutesNameColor = new C02797_aCO(-65536);
    @C02746_aBQ
    public MutableBoolean secretRoutesAllowPearling = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean secretRoutesDisableHelpText = new MutableBoolean(false);
    @C02746_aBQ
    public C04289_amn secretRoutesPathType = C04289_amn.PARTICLES;
    @C02746_aBQ
    public MutableBoolean secretRoutesDisableSuperboom = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean secretRoutesDisableBlock = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean secretRoutesDisableLever = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean secretRoutesDisableEtherwarp = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean secretRoutesDisableSecret = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean secretRoutesDisableMisc = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean secretRoutesDisablePearls = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean dungeonSecretDisplay = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.5", bpY="dungeonSecretDisplay")
    public MutableBoolean dungeonSecretDisplayFairysouls = new MutableBoolean(true);
    @C02746_aBQ
    public MutableBoolean dungeonSecretDisplayBeam = new MutableBoolean(true);
    @C02746_aBQ
    public MutableBoolean dungeonSecretDisplayBeamThroughWalls = new MutableBoolean(true);
    @C02746_aBQ
    public MutableBoolean dungeonSecretDisplayName = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.5", bpY="dungeonSecretDisplay")
    public MutableBoolean dungeonSecretDisplayHideClaimedFairysouls = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.5", bpY="dungeonSecretDisplay")
    public MutableBoolean dungeonSecretDisplayBetterFit = new MutableBoolean(false);
    @C02746_aBQ
    public MutableDouble dungeonSecretWaypointsOpacity = new MutableDouble(0.5);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15", bpY="dungeonSecretDisplay")
    public MutableBoolean dungeonSecretWaypointsHideLever = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15", bpY="dungeonSecretDisplay")
    public MutableBoolean dungeonSecretWaypointsHideEntrance = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.18", bpY="dungeonSecretDisplay")
    public MutableBoolean dungeonSecretWaypointsHideSuperboom = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15", bpY="dungeonSecretDisplay")
    public MutableBoolean dungeonSecretWaypointsBeacon = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15", bpY="dungeonSecretDisplay")
    public MutableBoolean dungeonSecretWaypointsOutLines = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.8", bpY="dungeonSecretDisplay")
    public MutableBoolean dungeonSecretDisplayHighlightWholeCrypt = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean hideNonCrits = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean formatDamage = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.12")
    public MutableBoolean updatedCropHitboxes = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.12")
    public MutableBoolean updatedCropHitboxesInOtherGames = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean dungeonPartyMembersStats = new MutableBoolean(false);
    @C02746_aBQ
    public C02797_aCO dungeonSecretTextColor = new C02797_aCO(-1);
    @C02746_aBQ
    public C02797_aCO dungeonSecretBGColor = new C02797_aCO(-1);
    @C02746_aBQ
    public C05295_gm removeDungeonEntranceWaypoint = new C05295_gm(C02565_Xw.N03455_a.KEY_UNKNOWN, false, false, false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.7", bpY="dungeonSecretDisplay")
    public MutableBoolean dungeonSecretPartySupport = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.5")
    public MutableBoolean showDwarvenMinesWaypoints = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.5")
    public MutableBoolean showTreasureChestHelper = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15", bpY="showTreasureChestHelper")
    public MutableBoolean treasureChestReplaceParticles = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean dwarvenMinesWaypointsBadlionFont = new MutableBoolean(false);
    @C02746_aBQ
    public C02797_aCO dwarvenMinesWaypointBackground = new C02797_aCO(0x68000000, true);
    @C02746_aBQ
    public C02797_aCO dwarvenMinesWaypointText = new C02797_aCO(-16727809);
    @C02746_aBQ
    public C05295_gm dwarvenMinesWaypointToggle = new C05295_gm(C02565_Xw.N03455_a.KEY_UNKNOWN, false, false, false);
    @C02746_aBQ
    public MutableBoolean dwarvenMinesWaypointsDynamicColor = new MutableBoolean(true);
    @C02746_aBQ
    public C02797_aCO dwarvenMinesWaypointsDistanceColor = new C02797_aCO(-16727809);
    @C02746_aBQ
    public MutableBoolean dwarvenMinesWaypointsTextShadow = new MutableBoolean(true);
    @C02746_aBQ
    public MutableBoolean dwarvenMinesWaypointsFocusOnAim = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.5")
    public MutableBoolean showAutomatonParts = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showAutomatonPartsMessage = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.5")
    public MutableBoolean showPrehistoricEggSteps = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean prehistoricDynamicColor = new MutableBoolean(true);
    @C02746_aBQ
    public C02797_aCO prehistoricTextColor = new C02797_aCO();
    @C02746_aBQ
    @C02754_aBY(bpX="3.5")
    public MutableBoolean showMiningPass = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean dynamicMiningPassColor = new MutableBoolean(true);
    @C02746_aBQ
    public C02797_aCO miningPassColor = new C02797_aCO();
    @C02746_aBQ
    public MutableBoolean digitalMiningPassFormat = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.5")
    public MutableBoolean wormSpawnWarning = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.5")
    public MutableBoolean minesOfDivanMetalDetectorHelper = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public MutableBoolean minesOfDivanAllToolsAlert = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.5")
    public MutableBoolean enableBreadCrumbs = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public MutableBoolean enableFerocityIndicator = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean enableFerocityEnderman = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean enableFerocityDamageBoost = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean enableFerocityDecimal = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean enableBreadCrumbsOnlyDwarvenMines = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean enableBreadCrumbsOnlyCrystalHollows = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean breadCrumbsLine = new MutableBoolean(false);
    @C02746_aBQ
    public MutableDouble breadCrumbsLineThickness = new MutableDouble(2.0);
    @C02746_aBQ
    public C02797_aCO breadCrumbsLineColor = new C02797_aCO(-1427749597);
    @C02746_aBQ
    public MutableDouble breadCrumbsSize = new MutableDouble(0.2);
    @C02746_aBQ
    public MutableDouble breadCrumbsDuration = new MutableDouble(30.0);
    @C02746_aBQ
    public MutableDouble breadCrumbsDistance = new MutableDouble(5.0);
    @C02746_aBQ
    public C02797_aCO breadCrumbsColor = new C02797_aCO(-1427749597);
    @C02754_aBY(bpX="3.6")
    @C02746_aBQ
    public MutableBoolean mythologicalRitualRedParticles = new MutableBoolean(false);
    @C02754_aBY(bpX="3.6")
    @C02746_aBQ
    public MutableBoolean mythologicalRitualAnnounceMythosLoot = new MutableBoolean(false);
    @C02754_aBY(bpX="3.6")
    @C02746_aBQ
    public MutableBoolean mythologicalRitualShowBurrowInChat = new MutableBoolean(false);
    @C02754_aBY(bpX="3.6")
    @C02746_aBQ
    public MutableBoolean mythologicalRitualPingNearbyParticles = new MutableBoolean(false);
    @C02754_aBY(bpX="3.6")
    @C02746_aBQ
    public MutableBoolean mythologicalRitualShowWaypoints = new MutableBoolean(false);
    @C02754_aBY(bpX="3.15")
    @C02746_aBQ
    public MutableBoolean mythologicalRitualShowGuess = new MutableBoolean(false);
    @C02746_aBQ
    public C05295_gm mythologicalRitualGuessWarp = new C05295_gm();
    @C02754_aBY(bpX="3.15")
    @C02746_aBQ
    public MutableBoolean mythologicalRitualGiaShield = new MutableBoolean(false);
    @C02754_aBY(bpX="3.6")
    @C02746_aBQ
    public MutableFloat mythologicalRitualSoundVolume = new MutableFloat(-10.0f);
    @C02754_aBY(bpX="3.6")
    @C02746_aBQ
    public MutableBoolean showCrystalHollowsWaypoints = new MutableBoolean(false);
    @C02754_aBY(bpX="3.7")
    @C02746_aBQ
    public MutableBoolean showCrystalHollowsMap = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean showCrystalHollowsWaypointOnMap = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean automaticallyAddWaypoints = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.7")
    public MutableBoolean showPickonimbusDurability = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.7", bpY="showPickonimbusDurability")
    public MutableBoolean showPickonimbusDurabilityBar = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.7", bpY="showPickonimbusDurability")
    public MutableBoolean showPickonimbusDurabilityDisplay = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.7", bpY="showPickonimbusDurability")
    public MutableBoolean showPickonimbusDurabilityDisplayWhenHeld = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.7")
    public MutableBoolean enableDungeonTimers = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.7", bpY="enableDungeonTimers")
    public MutableBoolean dungeonTimersNewBestMessage = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.7", bpY="enableDungeonTimers")
    public MutableBoolean dungeonTimersShowStats = new MutableBoolean(false);
    @C02746_aBQ
    public C04153_akJ selectedTimer = C04153_akJ.BLOOD_OPEN;
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public MutableBoolean enableKuudraTimers = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.7")
    public MutableBoolean enableDungeonScoreCalculator = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public C04473_aqL.N05674_b scoreCalculatorRenderMode = C04473_aqL.N05674_b.FULL;
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public MutableBoolean send270ScoreAlert = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public MutableBoolean send300ScoreAlert = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public MutableBoolean send270ScoreChat = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public MutableBoolean send300ScoreChat = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public String send270ScoreChatMessage = "270 Score!";
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public String send300ScoreChatMessage = "300 Score!";
    @C02746_aBQ
    @C02754_aBY(bpX="3.7", bpY="enableDungeonScoreCalculator")
    public C02797_aCO dungeonScoreCalculatorColor = new C02797_aCO(C02489_WZ.AQUA.getModColor().Ay());
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public MutableBoolean enableChumBucketHider = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public MutableBoolean enableChumBucketHiderShowBucket = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public MutableBoolean enableChumBucketHiderShowWhenLooking = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.8")
    public MutableBoolean enableItemsUi = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.8", bpY="enableItemsUi")
    public C05637_nJ itemUiDisplayType = C05637_nJ.PAGINATION;
    @C02746_aBQ
    @C02754_aBY(bpX="3.9", bpY="enableItemsUi")
    public MutableBoolean itemsUiDisplayCosmetics = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.8")
    public MutableBoolean enhancedMinionMenu = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.8")
    public MutableBoolean bingoHelper = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.9")
    public MutableBoolean bingoHelperShowOnlyInBingo = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.8")
    public MutableBoolean enableCrimsonIsleMap = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.8", bpY="enableCrimsonIsleMap")
    public C02797_aCO crimsonMapMarkerColor = new C02797_aCO(C02489_WZ.DARK_RED.getModColor().Ay());
    @C02746_aBQ
    @C02754_aBY(bpX="3.8", bpY="enableCrimsonIsleMap")
    public MutableDouble crimsonMapMarkerScale = new MutableDouble(1.0);
    @C02746_aBQ
    @C02754_aBY(bpX="3.8.1")
    public MutableBoolean alertFirePillar = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.8.1")
    public MutableBoolean firePillarRedScreen = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.8.1")
    public MutableBoolean firePillarHighlight = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.8.1", bpY="firePillarHighlight")
    public C02797_aCO firePillarHighlightColor = new C02797_aCO(-855703552);
    @C02746_aBQ
    @C02754_aBY(bpX="3.8.1")
    public MutableBoolean alertFirePit = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.8.1")
    public MutableBoolean firePitRedScreen = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.8.1")
    public MutableBoolean firePitHighlight = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.8.1", bpY="firePitHighlight")
    public C02797_aCO firePitHighlightColor = new C02797_aCO(-855703552);
    @C02746_aBQ
    @C02754_aBY(bpX="3.10")
    public MutableBoolean hideFishingRods = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.10")
    public MutableBoolean enableFishTracker = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.10", bpY="enableFishTracker")
    public MutableBoolean playFishNotificationSound = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.10", bpY="enableFishTracker")
    public C06451_b fishTrackerMarker = C06451_b.EXCLAMATION_MARK;
    @C02746_aBQ
    @C02754_aBY(bpX="3.10")
    public MutableBoolean jerrySpawnAlert = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.10")
    public MutableBoolean jerrySpawnTracker = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.10")
    public MutableBoolean jerrySpawnCooldown = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public MutableBoolean showEtherwarpOverlay = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15", bpY="showEtherwarpOverlay")
    public C02797_aCO etherwarpOverlayAllowed = new C02797_aCO(-872349952);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15", bpY="showEtherwarpOverlay")
    public C02797_aCO etherwarpOverlayDenied = new C02797_aCO(-855703552);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16")
    public MutableBoolean showGyroOverlay = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16", bpY="showGyroOverlay")
    public C02797_aCO gyroOverlayColor = new C02797_aCO(-872349952);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public MutableBoolean enableSendChatLocation = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean enableChatLocationWaypoints = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean enableAddOwnChatLocation = new MutableBoolean(true);
    @C02746_aBQ
    public MutableDouble waypointLength = new MutableDouble(1.0);
    @C02746_aBQ
    public String sendChatLocationCommand = "sendlocation";
    @C02746_aBQ
    @C02754_aBY(bpX="3.16")
    public MutableBoolean enableDisableEndermanTeleportation = new MutableBoolean(false);
    @C02746_aBQ
    public C02565_Xw.N03455_a removeDungeonEntranceWaypointKey = C02565_Xw.N03455_a.KEY_UNKNOWN;
    @C02746_aBQ
    @Deprecated
    public C02797_aCO magmaBossTimerColor = new C02797_aCO(-1);
    @C02746_aBQ
    public C02797_aCO darkAuctionTimerColor = new C02797_aCO(-1);
    @C02746_aBQ
    public C02797_aCO jacobsContestTimerColor = new C02797_aCO(-1);
    @C02746_aBQ
    public C02797_aCO fairySoulWaypointColor = new C02797_aCO(1358916020);
    @C02746_aBQ
    public C02797_aCO radiusShowcaseColor = new C02797_aCO(1090473293);
    @C02746_aBQ
    public C02489_WZ healthBarColor = C02489_WZ.RED;
    @C02746_aBQ
    public C02489_WZ healthTextBarColor = C02489_WZ.RED;
    @C02746_aBQ
    public C02489_WZ healthUpdatesBarColor = C02489_WZ.WHITE;
    @C02746_aBQ
    public C02489_WZ manaBarColor = C02489_WZ.BLUE;
    @C02746_aBQ
    public C02489_WZ manaTextBarColor = C02489_WZ.BLUE;
    @C02746_aBQ
    public C02489_WZ defenceTextBarColor = C02489_WZ.GREEN;
    @C02746_aBQ
    public C02489_WZ defencePercentageBarColor = C02489_WZ.GREEN;
    @C02746_aBQ
    public C02489_WZ speedPercentageBarColor = C02489_WZ.WHITE;
    @C02746_aBQ
    public C02489_WZ skillBarColor = C02489_WZ.AQUA;
    @C02746_aBQ
    public C02489_WZ skillTextBarColor = C02489_WZ.AQUA;
    @C02746_aBQ
    public C02489_WZ triviaChatHighlightColor = C02489_WZ.DARK_RED;
    @C02746_aBQ
    public C02489_WZ triviaHoloHighlightColor = C02489_WZ.DARK_RED;
    @C02746_aBQ
    public C02797_aCO slayerIndicatorBarColor = new C02797_aCO(-1);
    @C02746_aBQ
    public C02797_aCO zealotCounterModColor = new C02797_aCO(-1);
    @C02746_aBQ
    public C02797_aCO totalZealotCountColor = new C02797_aCO(-1);
    @C02746_aBQ
    public C02797_aCO summoningEyeCountColor = new C02797_aCO(-1);
    @C02746_aBQ
    public C02797_aCO showAverageZealotsPerEyeColor = new C02797_aCO(-1);
    @C02746_aBQ
    @Deprecated
    public C02797_aCO tabEffectTimersColor = new C02797_aCO(-1);
    @C02746_aBQ
    public C02797_aCO birchParkRainmakerTimerColor = new C02797_aCO(-1);
    @C02746_aBQ
    public C02797_aCO combatTimerDisplayColor = new C02797_aCO(-1);
    @C02746_aBQ
    public C02797_aCO endstoneProtectorDisplayColor = new C02797_aCO(-1);
    @C02746_aBQ
    public C02797_aCO waterPathColor = new C02797_aCO(-16711936).dL(0.3f);
    @C02746_aBQ
    public C02797_aCO baitListColor = new C02797_aCO(-1);
    @C02746_aBQ
    public C02797_aCO weirdosChestBorderColor = new C02797_aCO(-16711936).dL(0.5f);
    @C02746_aBQ
    public C02489_WZ showBaseStatBoostColor = C02489_WZ.RED;
    @C02746_aBQ
    public C02489_WZ showExpertiseKillsColor = C02489_WZ.RED;
    @C02746_aBQ
    public C02489_WZ showItemDungeonFloorColor = C02489_WZ.RED;
    @C02746_aBQ
    public C02489_WZ showSwordKillsColor = C02489_WZ.RED;
    @C02746_aBQ
    public C02489_WZ showRarityUpgradedColor = C02489_WZ.LIGHT_PURPLE;
    @C02746_aBQ
    public N05215_a damageFormat = N05215_a.ROUNDED;
    @Deprecated
    @C02746_aBQ
    public MutableDouble damageFormatDecimalPoint = new MutableDouble(2.0);
    @C02746_aBQ
    public C02797_aCO healingCircleOverlayColor = new C02797_aCO(-1);
    @C02746_aBQ
    public C02797_aCO dungeonMapBorderColor = new C02797_aCO(-1);
    @C02746_aBQ
    public C02797_aCO collectedEssencesDisplayColor = new C02797_aCO(-1);
    @C02746_aBQ
    public C02797_aCO dungeonDeathCounterColor = new C02797_aCO(-1);
    @C02746_aBQ
    public C02797_aCO dungeonMilestoneColor = new C02797_aCO(-12910787);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15", bpY="showDungeonMilestoneDisplay")
    public C02797_aCO dungeonMilestoneValueColor = new C02797_aCO(-256);
    @C02746_aBQ
    public C02797_aCO dungeonSecretsColor = new C02797_aCO(-1);
    @C02746_aBQ
    public C02797_aCO showBuildersWandOverlayColor = new C02797_aCO(Integer.MAX_VALUE);
    @C02746_aBQ
    public C02797_aCO dragonTrackerColor = new C02797_aCO(-1);
    @C02746_aBQ
    public C02797_aCO changeZealotColorColor = new C02797_aCO(-65281);
    @C02746_aBQ
    public C02797_aCO changeEnderchestColor = new C02797_aCO(-16711936);
    @C02746_aBQ
    public C02797_aCO expGlobeInnerColor = new C02797_aCO(-16777216);
    @C02746_aBQ
    public C02797_aCO expGlobeExpColor = new C02797_aCO(-16711933);
    @C02746_aBQ
    public C02797_aCO expGlobeBorderColor = new C02797_aCO(-16777216);
    @C02746_aBQ
    public C02797_aCO healersHudHeaderColor = new C02797_aCO(-1);
    @C02746_aBQ
    public C02797_aCO healersHudNamesColor = new C02797_aCO(-1);
    @C02746_aBQ
    public C02797_aCO healersHudCooldownColor = new C02797_aCO(-3726080);
    @C02746_aBQ
    public C02797_aCO healersHudReviveReadyColor = new C02797_aCO(-16711936);
    @C02746_aBQ
    public C02797_aCO teleportPadSolverOutlineColor = new C02797_aCO(-855703552);
    @C02746_aBQ
    public C02797_aCO teleportPadSolverCorrectColor = new C02797_aCO(-872349952);
    @C02746_aBQ
    public C02797_aCO boosterCookieTimerColor = new C02797_aCO(-1);
    @C02746_aBQ
    public C02797_aCO tictactoeIndicatorColor = new C02797_aCO(1086849279);
    @C02746_aBQ
    public C02797_aCO boulderSolverIndicatorColor = new C02797_aCO(1086849279);
    @C02746_aBQ
    public C02797_aCO terminalSolverIndicatorColor = new C02797_aCO(-1056899073);
    @C02746_aBQ
    public C02797_aCO terminalSolverArrowPuzzleTextColor = new C02797_aCO(-65536);
    @C02746_aBQ
    @C02754_aBY(bpX="4.4.1")
    public MutableBoolean terminalSolverArrowPuzzleCancelMisclicks = new MutableBoolean(true);
    @C02746_aBQ
    public C02797_aCO experimentationSolverColor = new C02797_aCO(-1043857153);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public final C02797_aCO showBuildersRulerOverlayColor = new C02797_aCO(0x7F00FF00);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public final C02797_aCO showBuildersRulerOverlayRemoveColor = new C02797_aCO(0x7FFF0000);
    @C02746_aBQ
    public MutableInt hoursLeftToShowCookieTimer = new MutableInt(336);
    @C02746_aBQ
    @C02754_aBY(bpX="3.13")
    public final MutableBoolean guiSearch = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.13")
    public final C02797_aCO guiSearchColor = new C02797_aCO(-1711341568);
    @C02746_aBQ
    private boolean migratedKeys = false;
    @C02746_aBQ
    public MutableBoolean jungleAxeTreecapitatorIndicator = new MutableBoolean(false);
    @C02746_aBQ
    @Deprecated
    public MutableBoolean auctionHouse = new MutableBoolean(false);
    @C02746_aBQ
    public MutableBoolean playerViewer = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.5")
    public MutableBoolean puzzlerSolver = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.5")
    public C02797_aCO puzzlerSolverColor = new C02797_aCO(-16711936);
    @C02746_aBQ
    @C02754_aBY(bpX="3.5")
    public MutableBoolean showGemstoneBuffs = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.5")
    public MutableBoolean showPowerScrollBuffs = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.5")
    public MutableBoolean alwaysShowItemBuffs = new MutableBoolean(false);
    @C02746_aBQ
    public C05295_gm showGemstoneOrPowerScrollKeybind = new C05295_gm(C02565_Xw.N03455_a.KEY_LSHIFT, false, false, false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.6")
    public MutableBoolean showAbilityCooldownTimer = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.6", bpY="showAbilityCooldownTimer")
    public MutableBoolean abilityCooldownItem = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.6", bpY="showAbilityCooldownTimer")
    public MutableBoolean abilityCooldownDynamicColor = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.6", bpY="showAbilityCooldownTimer")
    public C02797_aCO abilityCooldownColor = new C02797_aCO();
    @C02746_aBQ
    @C02754_aBY(bpX="3.6", bpY="showAbilityCooldownTimer")
    public MutableBoolean hideCooldownMessages = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.6")
    public MutableBoolean dungeonBlockColors = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.6", bpY="dungeonBlockColors")
    public C02797_aCO cracakedStoneBrickColor = new C02797_aCO(-16711681);
    @C02746_aBQ
    @C02754_aBY(bpX="3.6", bpY="dungeonBlockColors")
    public C02797_aCO batColor = new C02797_aCO(-15925504);
    @C02746_aBQ
    @C02754_aBY(bpX="3.6", bpY="dungeonBlockColors")
    public C02797_aCO chestColor = new C02797_aCO(-16711936);
    @C02746_aBQ
    @C02754_aBY(bpX="3.6", bpY="dungeonBlockColors")
    public C02797_aCO trappedChestColor = new C02797_aCO(-59392);
    @C02746_aBQ
    @C02754_aBY(bpX="3.6", bpY="dungeonBlockColors")
    public C02797_aCO tripwireColor = new C02797_aCO(-59392);
    @C02746_aBQ
    @C02754_aBY(bpX="3.6", bpY="dungeonBlockColors")
    public C02797_aCO dispenserColor = new C02797_aCO(-59392);
    @C02746_aBQ
    public C02797_aCO gemstonesWaypointBackground = new C02797_aCO(0x68000000, true);
    @C02746_aBQ
    public C02797_aCO gemstonesWaypointText = new C02797_aCO(-16727809);
    @C02746_aBQ
    public Set<String> dungeonRoutesRoomWhitelist = new HashSet<String>();
    @C02746_aBQ
    public Set<String> dungeonRoutesRoomBlacklist = new HashSet<String>();
    @C02746_aBQ
    public Map<String, Set<C04116_ajZ>> profileEnabledChallenges = new HashMap<String, Set<C04116_ajZ>>();
    @C02746_aBQ
    public Map<String, Set<String>> profileUnlockedItems = new HashMap<String, Set<String>>();
    @C02746_aBQ
    public C02797_aCO jungleAxeAOEIndicatorColor = new C02797_aCO(-2147418128);
    @C02746_aBQ
    @Deprecated
    public C05295_gm activateAuctionHouse = new C05295_gm(C02565_Xw.N03455_a.KEY_I, false, false, false);
    @C02746_aBQ
    public C05295_gm activatePlayerViewer = new C05295_gm();
    @C02746_aBQ
    public C02565_Xw.N03455_a activateKey = C02565_Xw.N03455_a.KEY_I;
    @C02746_aBQ
    public MutableBoolean useCustomEnchantColors = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.5", bpY="dungeonSecretDisplay")
    public MutableBoolean customDungeonWaypointColors = new MutableBoolean(false);
    @C02746_aBQ
    public List<C06592_x.N08105_d> customDungeonWaypointColorList = new ArrayList<C06592_x.N08105_d>();
    @C02746_aBQ
    @C02754_aBY(bpX="3.5")
    public MutableBoolean showItemPriceInfo = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.7")
    public MutableBoolean showItemPriceWithKeybind = new MutableBoolean(false);
    @C02746_aBQ
    public C05295_gm showItemStackPrice = new C05295_gm(C02565_Xw.N03455_a.KEY_LSHIFT, false, false, false);
    @C02746_aBQ
    @Deprecated
    public C05295_gm showItemPriceKeybind = new C05295_gm(C02565_Xw.N03455_a.KEY_UNKNOWN, false, false, false);
    @C02746_aBQ
    public MutableBoolean showGemstoneOrPowerScrollInfo = new MutableBoolean(false);
    @C02746_aBQ
    @Deprecated
    public MutableBoolean isShowItemStackPrice = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16")
    public C06439_K.N07880_a itemStackPriceMode = C06439_K.N07880_a.KEYBIND;
    @C02746_aBQ
    public C02797_aCO defaultEnchantColor = new C02797_aCO(-11184641);
    @C02746_aBQ
    public C02797_aCO globalHyperMaxColor = new C02797_aCO(this.defaultEnchantColor.Ay());
    @C02746_aBQ
    public C02797_aCO globalMaxColor = new C02797_aCO(this.defaultEnchantColor.Ay());
    @C02746_aBQ
    public C02797_aCO globalColor = new C02797_aCO(this.defaultEnchantColor.Ay());
    @C02746_aBQ
    private final C04531_arQ experimentationTableSolver = new C04531_arQ();
    @C02746_aBQ
    @C02754_aBY(bpX="3.6")
    public MutableBoolean partyFinderInfo = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.6")
    public MutableBoolean partyShowPlayers = new MutableBoolean(true);
    @C02754_aBY(bpX="3.13")
    @C02746_aBQ
    public MutableBoolean allPagesMenu = new MutableBoolean(false);
    @C02746_aBQ
    public C05295_gm openPagesMenu = new C05295_gm();
    @C02746_aBQ
    @C02754_aBY(bpX="3.13")
    public MutableBoolean hidePlayersNearFishingBob = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.13")
    public MutableDouble hidePlayersNearFishingBobRadius = new MutableDouble(5.0);
    @C02746_aBQ
    @C02754_aBY(bpX="3.13")
    public MutableBoolean trackGemstoneMine = new MutableBoolean(false);
    @C02746_aBQ
    private final C06566_n gemstoneMineTracker = new C06566_n();
    @C02746_aBQ
    @C02754_aBY(bpX="3.13")
    public MutableBoolean enableGemstoneWaypoints = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    @Deprecated
    public MutableBoolean hyperionBrokenAlert = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public MutableBoolean showKuudraDropshipAlert = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="4.2")
    public MutableBoolean showKuudraSupplyWaypoints = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="4.2")
    public MutableBoolean showKuudraSupplyPiles = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="4.2")
    public MutableBoolean kuudraCleanVisuals = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="4.2")
    public MutableBoolean kuudraFreshToolsVisual = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="4.2")
    public MutableBoolean showKuudraPearlMarkers = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="4.2.1")
    public MutableBoolean showKuudraHp = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public MutableBoolean highlightGlowingMushrooms = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15", bpY="highlightGlowingMushrooms")
    public C02797_aCO glowingMushroomColor = new C02797_aCO(-16711936);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public MutableBoolean highlightEnderNodes = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15", bpY="highlightEnderNodes")
    public C02797_aCO endNodeColor = new C02797_aCO(0x7700FF00);
    @C02754_aBY(bpX="3.15")
    @C02746_aBQ
    public MutableBoolean showM3GuardianHp = new MutableBoolean(false);
    @C02754_aBY(bpX="3.15")
    @C02746_aBQ
    public MutableBoolean showM7DragonHp = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public final MutableBoolean m7p5DragonBoxes = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.17")
    public final MutableBoolean m7ptDragonNearAlert = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16")
    public final MutableBoolean m7p5DragonCountdown = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16")
    public final MutableBoolean m7p5DragonAlert = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public final MutableBoolean m7p5RelicWaypoints = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.17")
    public final MutableBoolean m7p5DimensionalSlash = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.17")
    public final MutableBoolean disableRandomBossbarsF7 = new MutableBoolean(true);
    @C02754_aBY(bpX="3.15")
    @C02746_aBQ
    public MutableBoolean showDungeon3FireFreezeTimer = new MutableBoolean(false);
    @C02754_aBY(bpX="3.15")
    @C02746_aBQ
    public MutableBoolean showDungeon4BearSpawnTimer = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16")
    public MutableBoolean showPowderMiningTracker = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public MutableBoolean showGemstoneMiningProfit = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15", bpY="showGemstoneMiningProfit")
    public MutableBoolean gemstoneMiningProfitUseNpcPrice = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15", bpY="showGemstoneMiningProfit")
    public C02489_WZ gemstoneMiningProfitKeyColor = C02489_WZ.GOLD;
    @C02746_aBQ
    @C02754_aBY(bpX="3.15", bpY="showGemstoneMiningProfit")
    public C02489_WZ gemstoneMiningProfitValueColor = C02489_WZ.WHITE;
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public MutableBoolean crimsonMinibossRespawnNotif = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public MutableBoolean showTerminalWaypoints = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15", bpY="showTerminalWaypoints")
    public C02797_aCO terminalWaypointsColor = new C02797_aCO(-16711936);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public C04554_arn fishingRodCastTimer = new C04554_arn();
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public C04555_aro fullThunderBottleWarning = new C04555_aro();
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public MutableBoolean enableFishBobTimer = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="4.4.2")
    public MutableBoolean showFishBobTimerOnBob = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public MutableBoolean showFishBobTimerHUD = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public C02797_aCO fishBobPrefixColor = new C02797_aCO();
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public C02797_aCO fishBobTimerTextColor = new C02797_aCO();
    @C02746_aBQ
    @C02754_aBY(bpX="4.4.2")
    public MutableBoolean showFishBobTimerHudPrefix = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public MutableBoolean inventoryButtonsEnabled = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15", bpY="inventoryButtonsEnabled")
    public ArrayList<String> inventoryButtonItems = new ArrayList();
    @C02746_aBQ
    @C02754_aBY(bpX="3.15", bpY="inventoryButtonsEnabled")
    public ArrayList<String> inventoryButtonCommands = new ArrayList();
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public MutableBoolean showFallenStarTimer = new MutableBoolean();
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public MutableBoolean showFallenStarTimerInOtherGames = new MutableBoolean();
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public C02797_aCO showFallenStarTimerColor = new C02797_aCO();
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    private final C06565_m fallenStarTimer = new C06565_m();
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public final MutableBoolean shareItemInfo = new MutableBoolean(true);
    @C02746_aBQ
    private final C06524_ab potionEffectsDisplay = new C06524_ab();
    @C02746_aBQ
    private final C04522_arH slayerTimer = new C04522_arH();
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public MutableBoolean enableSlayerTimer = new MutableBoolean();
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public MutableBoolean enableSlayerTimerHUD = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public MutableBoolean sendSlayerTimerMessages = new MutableBoolean();
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public C02489_WZ slayerTimerTitleColor = C02489_WZ.DARK_AQUA;
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public C02489_WZ slayerTimerPrefixColor = C02489_WZ.AQUA;
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public C02489_WZ slayerTimerStatColor = C02489_WZ.GRAY;
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public MutableBoolean highlightTrashDungeonsLootInTrade = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public C02797_aCO highlightTrashDungeonsLootColor = new C02797_aCO(-16711681);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public final MutableBoolean warpTabComplete = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public MutableBoolean enableStatsCommands = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public MutableBoolean enableBloodCampAssist = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15", bpY="enableBloodCampAssist")
    public MutableBoolean bloodCampAssistShowPingBox = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15", bpY="enableBloodCampAssist")
    public MutableBoolean bloodCampAssistShowLine = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16")
    public MutableBoolean enableTerracorraRespawnTimer = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public final MutableBoolean locationShareShareSlayers = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public final MutableBoolean locationShareShareVanquishers = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public final MutableBoolean locationShareShareInquisitors = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public final MutableBoolean locationShareAlertOnInquis = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public final MutableBoolean blockZapperBuilderRulerTimer = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public final MutableBoolean showTerminalCompletionCounts = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16")
    public final MutableBoolean showDenRainTimer = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16")
    public final MutableBoolean showDenThunderTimer = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16", bpY="showDenRainTimer")
    public final MutableBoolean showDenRainTimerBackground = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16", bpY="showDenRainTimer")
    public final MutableBoolean showDenRainTimerOnlyInDen = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16")
    public final MutableBoolean dojoMasteryHelper = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16", bpY="dojoMasteryHelper")
    public final MutableBoolean dojoMasteryHelperGreen = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16")
    public final MutableBoolean dojoDisciplineHelper = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16")
    public final MutableBoolean dojoTenacityHelper = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16")
    public final MutableBoolean dojoControlHelper = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16", bpY="dojoControlHelper")
    public final MutableBoolean dojoControlHelperPingAccounting = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16", bpY="dojoControlHelper")
    public final MutableBoolean dojoControlHelperHighlightHover = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16")
    public final MutableBoolean dojoSwiftnessHelper = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16")
    public final MutableBoolean easyVisitorBzGrabEnabled = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public final MutableBoolean showPotionOverlay = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15", bpY="showPotionOverlay")
    public final MutableBoolean showPotionOverlayBackground = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15", bpY="showPotionOverlay")
    public final MutableBoolean potionOverlayRomanNumerals = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15", bpY="showPotionOverlay")
    public final MutableBoolean potionOverlayShowDisabled = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.15")
    public final MutableBoolean warningWhenPotionsEnding = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16")
    public final MutableBoolean showHostageWaypoints = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16")
    public final MutableBoolean customStorageOverlay = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16", bpY="customStorageOverlay")
    public final MutableBoolean storageMenuAnimationsEnabled = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16", bpY="customStorageOverlay")
    public final MutableInt storageMenuChestsPerRow = new MutableInt(1);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16", bpY="customStorageOverlay")
    public final MutableInt storageMenuHeight = new MutableInt(1);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16", bpY="customStorageOverlay")
    public final MutableInt storageMenuStyle = new MutableInt(0);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16", bpY="customStorageOverlay")
    public final MutableInt storageOverlayTheme = new MutableInt(0);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16", bpY="customStorageOverlay")
    public final MutableBoolean storageOverlayAutofocusInputbox = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16", bpY="customStorageOverlay")
    public final MutableInt storageOverlayLockedSlots = new MutableInt(0);
    @C02746_aBQ
    @C02754_aBY(bpX="3.18", bpY="customStorageOverlay")
    public final MutableInt storageOverlayScale = new MutableInt(0);
    @C02754_aBY(bpX="4.3")
    @C02746_aBQ
    public final MutableBoolean fossilExcavatorSolverEnabled = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16")
    public final MutableBoolean middleClickSkyblockGuis = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.16")
    public final MutableBoolean toxicRainSlimeRecolor = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.17")
    public final MutableBoolean calcInSigns = new MutableBoolean(true);
    @C02746_aBQ
    public final Deque<String> pastAhSearches = new ArrayDeque<String>();
    @C02746_aBQ
    public final Deque<String> pastBzSearches = new ArrayDeque<String>();
    @C02746_aBQ
    @C02754_aBY(bpX="3.17")
    public final MutableBoolean betterBzAhSearch = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.17")
    public final MutableBoolean mirrorVerseSolverEnabled = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.17")
    public final MutableBoolean twoPlayerEnigmaPuzzleEnabled = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.17")
    public final MutableBoolean riftOrbHelper = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.17")
    public final MutableBoolean mushroomCollectHelperEnabled = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.17")
    public final MutableBoolean riftTerminalHelper = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.17")
    public final MutableBoolean riftEnigmaSoulWaypoints = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.17")
    public final MutableBoolean riftDeadCatWaypoints = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.17")
    public final MutableBoolean riftButtonsHelper = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.17")
    public final MutableBoolean enableRiftTimerBar = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.17")
    public C02489_WZ riftTimerBarColor = C02489_WZ.LIGHT_PURPLE;
    @C02746_aBQ
    @C02754_aBY(bpX="3.17")
    public MutableBoolean enableRiftTimerText = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.17")
    public C02489_WZ riftTimerTextColor = C02489_WZ.LIGHT_PURPLE;
    @C02746_aBQ
    @C02754_aBY(bpX="3.17")
    public MutableBoolean hideExperienceBarInRift = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.17")
    public MutableBoolean hideHealthBarInRift = new MutableBoolean(true);
    @C02746_aBQ
    public MutableBoolean hideVanillaHealthBarInRift = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.17")
    public MutableBoolean riftOdonataHighlight = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.17")
    public MutableBoolean riftRuneTreeSolver = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.17")
    public MutableBoolean riftLeechSafe = new MutableBoolean(true);
    @C02754_aBY(bpX="4.3")
    @C02746_aBQ
    public final MutableBoolean glacialMineshaftCorpseLocations = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.17")
    public MutableBoolean enableCropMilestoneTracker = new MutableBoolean(true);
    @C02746_aBQ
    @C02754_aBY(bpX="3.17")
    public MutableBoolean enableExpTracker = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="4.2")
    public MutableBoolean enableSkymartCopperValues = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="4.2")
    public MutableBoolean enableVisitorCopperValues = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="3.17")
    public C05295_gm resetCropMilestoneTracker = new C05295_gm();
    @C02754_aBY(bpX="3.18")
    @C02746_aBQ
    public MutableBoolean showRiftMap = new MutableBoolean(false);
    @C02754_aBY(bpX="3.18")
    @C02746_aBQ
    public MutableDouble riftMapMarkerScale = new MutableDouble(1.0);
    @C02746_aBQ
    public C02797_aCO riftMapMarkerColor = new C02797_aCO(-1);
    @C02754_aBY(bpX="4.2")
    @C02746_aBQ
    public MutableBoolean enableLobbyDay = new MutableBoolean(false);
    @C02754_aBY(bpX="4.2")
    @C02746_aBQ
    public MutableBoolean enableTitaniumAlert = new MutableBoolean(false);
    @C02754_aBY(bpX="4.12")
    @C02746_aBQ
    public final MutableBoolean mouseLock = new MutableBoolean(false);
    @C02754_aBY(bpX="4.4.2")
    @C02746_aBQ
    public final MutableBoolean mouseLockScatha = new MutableBoolean(false);
    @C02754_aBY(bpX="4.12")
    @C02746_aBQ
    public final C02797_aCO mouseLockWarningColor = new C02797_aCO(-65536);
    @C02746_aBQ
    public final C04546_arf mouseLockMod = new C04546_arf();
    @C02754_aBY(bpX="4.2")
    @C02746_aBQ
    public final MutableBoolean invinciblilityHud = new MutableBoolean(false);
    @C02754_aBY(bpX="4.2")
    @C02746_aBQ
    public final MutableBoolean invinciblilityHudPheonixPetOnlyWhenEquipped = new MutableBoolean(true);
    @C02754_aBY(bpX="4.2")
    @C02746_aBQ
    public final MutableBoolean invinciblilityHudHideWhenReady = new MutableBoolean(false);
    @C02754_aBY(bpX="4.3")
    @C02746_aBQ
    public final MutableBoolean smallPlayersEnabled = new MutableBoolean(false);
    @C02754_aBY(bpX="4.3")
    @C02746_aBQ
    public final MutableBoolean smallPlayersSelfEnabled = new MutableBoolean(true);
    @C02754_aBY(bpX="4.3")
    @C02746_aBQ
    public final MutableFloat smallPlayersSelfScale = new MutableFloat(0.5f);
    @C02754_aBY(bpX="4.3")
    @C02746_aBQ
    public final MutableBoolean smallPlayersOthersEnabled = new MutableBoolean(true);
    @C02754_aBY(bpX="4.3.2")
    @C02746_aBQ
    public final MutableBoolean smallPlayersNoNpcs = new MutableBoolean(true);
    @C02754_aBY(bpX="4.3")
    @C02746_aBQ
    public final MutableFloat smallPlayersOthersScale = new MutableFloat(0.5f);
    @C02754_aBY(bpX="4.3")
    @C02746_aBQ
    public final MutableBoolean corruptionTotemTimerEnabled = new MutableBoolean(false);
    @C02754_aBY(bpX="4.3")
    @C02746_aBQ
    public final MutableFloat totemTimeLeftForAlert = new MutableFloat(20.0f);
    @C02754_aBY(bpX="4.3")
    @C02746_aBQ
    public final MutableBoolean enableDungeonBlessingDisplay = new MutableBoolean();
    @C02754_aBY(bpX="4.3")
    @C02746_aBQ
    public final MutableBoolean showBlessingDisplayTitle = new MutableBoolean(true);
    @C02754_aBY(bpX="4.3")
    @C02746_aBQ
    public final MutableBoolean showBlessingLevelsRoman = new MutableBoolean();
    @C02754_aBY(bpX="4.3")
    @C02746_aBQ
    public C02489_WZ blessingDisplayTitleColor = C02489_WZ.AQUA;
    @C02754_aBY(bpX="4.3")
    @C02746_aBQ
    public C02489_WZ blessingNameColor = C02489_WZ.AQUA;
    @C02754_aBY(bpX="4.3")
    @C02746_aBQ
    public C02489_WZ blessingLevelColor = C02489_WZ.AQUA;
    @C02754_aBY(bpX="4.3")
    @C02746_aBQ
    public final MutableBoolean showWatcherDoneAlert = new MutableBoolean(true);
    @C02754_aBY(bpX="4.3")
    @C02746_aBQ
    public final MutableBoolean hideExCoops = new MutableBoolean(false);
    @C02754_aBY(bpX="4.3")
    @C02746_aBQ
    public final MutableBoolean showBinItemPrices = new MutableBoolean(true);
    @C02754_aBY(bpX="4.3")
    @C02746_aBQ
    public final MutableBoolean showCurrentLowestBin = new MutableBoolean(true);
    @C02754_aBY(bpX="4.3")
    @C02746_aBQ
    public final MutableBoolean showLowestBinAvg = new MutableBoolean(true);
    @C02754_aBY(bpX="4.3")
    @C02746_aBQ
    public final MutableBoolean showAhAvg = new MutableBoolean(true);
    @C02754_aBY(bpX="4.3")
    @C02746_aBQ
    public final MutableBoolean showCleanLowestBin = new MutableBoolean(true);
    @C02754_aBY(bpX="4.3")
    @C02746_aBQ
    public final MutableBoolean showAhSalesPerDay = new MutableBoolean(true);
    @C02754_aBY(bpX="4.3")
    @C02746_aBQ
    public final MutableBoolean showAhCleanAvg = new MutableBoolean(true);
    @C02754_aBY(bpX="4.3")
    @C02746_aBQ
    public final MutableBoolean showCleanAhSalesPerDay = new MutableBoolean(true);
    @C02754_aBY(bpX="4.3")
    @C02746_aBQ
    public final MutableBoolean showNetworthValue = new MutableBoolean(true);
    @C02754_aBY(bpX="4.3")
    @C02746_aBQ
    public final MutableBoolean showEstimatedPrice = new MutableBoolean(true);
    @C02754_aBY(bpX="4.3")
    @C02746_aBQ
    public final MutableBoolean showBazaarInstaSell = new MutableBoolean(true);
    @C02754_aBY(bpX="4.3")
    @C02746_aBQ
    public final MutableBoolean showBazaarInstaBuy = new MutableBoolean(true);
    @C02754_aBY(bpX="4.3")
    @C02746_aBQ
    public final MutableBoolean showDungeonizationPrice = new MutableBoolean(true);
    @C02754_aBY(bpX="4.3")
    @C02746_aBQ
    public final MutableBoolean showNpcSell = new MutableBoolean(true);
    @C02754_aBY(bpX="4.3")
    @C02746_aBQ
    public final MutableBoolean showChocolateUpgradeHighlight = new MutableBoolean(true);
    @C02754_aBY(bpX="4.3")
    @C02746_aBQ
    public final MutableBoolean enableWardrobeKeybinds = new MutableBoolean(false);
    @C02746_aBQ
    @C02754_aBY(bpX="4.3.2")
    public MutableBoolean showItemTimestamp = new MutableBoolean(false);
    @C02746_aBQ
    public C05295_gm showItemAgeKeybind = new C05295_gm(C02565_Xw.N03455_a.KEY_LSHIFT, false, false, false);
    @C02746_aBQ
    @C02754_aBY(bpX="4.5")
    public C05295_gm toggleMouseLockKeybind = new C05295_gm();
    @C02746_aBQ
    @C02754_aBY(bpX="4.5")
    public C05295_gm warpInfectedGardenPlotKeybind = new C05295_gm();
    @C02746_aBQ
    @C02754_aBY(bpX="4.5")
    public MutableBoolean showMiningBoostAlert = new MutableBoolean(false);
    private final transient Set<Class<? extends Event>> registeredEvents = new HashSet<Class<? extends Event>>();
    private final transient List<C04054_aiQ> biB = new ArrayList<C04054_aiQ>();
    private final transient Map<C04053_aiP, List<C04054_aiQ>> biC = new HashMap<C04053_aiP, List<C04054_aiQ>>();
    private final transient MutableBoolean biD = new MutableBoolean(false);
    private transient String biE;
    private transient long biF;
    private transient List<String> biG;
    private transient C03255_aKw.N04287_b biH;
    private transient boolean biI = false;

    public C04083_ait() {
        super(C01883_LC.cW("Skyblock"), C01883_LC.cW("Useful features for Hypixel Skyblock"), false, true, C02618_Yw.HYPIXEL, C02618_Yw.POPULAR);
        this.iconDimension = new C06935_aU(80, 80);
        this.names.addAll(Arrays.asList("SBA", "Skyblock Addons", "Hypixel", "NEU", "Not Enough Updates", "Extras"));
        this.addModCredits(new C02617_Yv(C01883_LC.cW("Created by Biscuit")).a(C02617_Yv.N03516_a.YOUTUBE, "https://www.youtube.com/channel/UCYmE9-052frn0wQwqa6i8_Q").a(C02617_Yv.N03516_a.TWITTER, "https://twitter.com/bisccut"));
        this.addModCredits(new C02617_Yv(C01883_LC.cW("Powered by NotEnoughUpdates")).a(C02617_Yv.N03516_a.YOUTUBE, "https://www.youtube.com/channel/UCPh-OKmRSS3IQi9p6YppLcw").a(C02617_Yv.N03516_a.TWITTER, "https://twitter.com/moulberry"));
        this.addModCredits(new C02617_Yv(C01883_LC.cW("Adapted, improved and reworked by the Badlion team")));
        this.setWikiUrl("https://badlion.net/wiki/skyblock-add-ons");
        this.baZ = Arrays.asList("custom", "ultimate");
        this.forceAddMod = true;
    }

    private void aCv() {
        this.biB.clear();
        C04044_aiG.f(this.getClass(), C04056_aiS.class).forEach(field -> {
            try {
                field.setAccessible(true);
                C04054_aiQ c04054_aiQ = (C04054_aiQ)field.get(this);
                this.biB.add(c04054_aiQ);
            }
            catch (IllegalAccessException illegalAccessException) {
                throw new RuntimeException(illegalAccessException);
            }
        });
    }

    public Optional<C04055_aiR> f(C05203_f c05203_f) {
        return this.biB.stream().flatMap(c04054_aiQ -> Stream.concat(Stream.of(c04054_aiQ), c04054_aiQ.aDX())).filter(c04054_aiQ -> c04054_aiQ instanceof C04055_aiR).map(c04054_aiQ -> (C04055_aiR)c04054_aiQ).filter(c04055_aiR -> c04055_aiR.mz() == c05203_f).findFirst();
    }

    public void w(Class<? extends Event> clazz) {
        this.registeredEvents.add(clazz);
    }

    public static boolean aCw() {
        return System.currentTimeMillis() - biy > 3000L;
    }

    @Override
    public void registerKeybinds(C02614_Ys c02614_Ys) {
        if (!this.migratedKeys) {
            this.lockInventorySlotKeybinding.b(this.lockInventorySlotsKey);
            this.migratedKeys = true;
        }
        this.lockInventorySlotKeybinding.c(C02565_Xw.N03455_a.KEY_L);
        this.activateAuctionHouse.c(C02565_Xw.N03455_a.KEY_I);
        this.removeDungeonEntranceWaypoint.c(C02565_Xw.N03455_a.KEY_Z);
        super.registerKeybinds(c02614_Ys);
        for (C04054_aiQ c04054_aiQ : this.biB) {
            c04054_aiQ.registerKeybinds(c02614_Ys);
        }
        c02614_Ys.a(new C05296_gn(C01883_LC.b("SkyblockAddons", new Object[0]), C01883_LC.b("Remove Entrance waypoint", new Object[0]), this.removeDungeonEntranceWaypoint, (Function<Boolean, Boolean>)((Function)bl -> {
            if (bl.booleanValue() && this.isEnabled() && C04617_asx.isInDungeon()) {
                this.dungeonSecretWaypoints.aTq();
                return true;
            }
            return false;
        })), new C05296_gn(C01883_LC.b("SkyblockAddons", new Object[0]), C01883_LC.b("Lock Inventory Slot", new Object[0]), this.lockInventorySlotKeybinding, null), new C05296_gn(C01883_LC.b("SkyblockAddons", new Object[0]), C01883_LC.b("Bind Inventory Slots (held)", new Object[0]), this.bindInventorySlotKeybinding, (Function<Boolean, Boolean>)((Function)bl -> {
            if (C04617_asx.isOnSkyblock() && this.isEnabled()) {
                bhl.fg((boolean)bl);
                return true;
            }
            return false;
        })), new C05296_gn(C01883_LC.b("Player Viewer", new Object[0]), C01883_LC.b("Open Player Viewer", new Object[0]), this.activatePlayerViewer, (Function<Boolean, Boolean>)((Function)bl -> {
            if (bl.booleanValue() && this.isEnabled() && this.playerViewer.getValue().booleanValue() && C04617_asx.isOnSkyblock() && C05125_db.minecraft.UT() == null) {
                C05125_db.getInstance().fI().k(C05687_oG.class);
                return true;
            }
            return false;
        })), new C05296_gn(C01883_LC.b("SkyblockAddons", new Object[0]), C01883_LC.b("Reparty Dungeon's Party", new Object[0]), this.repartyKeybinding, (Function<Boolean, Boolean>)((Function)bl -> {
            C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
            if (bl.booleanValue() && this.isEnabled() && C04617_asx.isOnSkyblock() && c02374_UQ != null) {
                this.aCx();
                return true;
            }
            return false;
        })), new C05296_gn(C01883_LC.b("SkyblockAddons", new Object[0]), C01883_LC.b("Toggle Fairysoul Waypoints", new Object[0]), this.fairySoulWaypointKeybinding, (Function<Boolean, Boolean>)((Function)bl -> {
            if (bl.booleanValue() && this.isEnabled() && C04617_asx.isOnSkyblock()) {
                this.findFairySouls.setValue(!this.findFairySouls.booleanValue());
                return true;
            }
            return false;
        })), new C05296_gn(C01883_LC.b("SkyblockAddons", new Object[0]), C01883_LC.b("Show Temporary Chat Location Waypoints", new Object[0]), this.chatLocationTemporaryWaypoint, (Function<Boolean, Boolean>)((Function)bl -> {
            if (bl.booleanValue() && this.aDs().isEnabled() && this.isEnabled() && C04617_asx.isOnSkyblock()) {
                this.aDs().fN(!this.aDs().aTf());
            }
            return true;
        })), new C05296_gn(C01883_LC.b("SkyblockAddons", new Object[0]), C01883_LC.b("Send Location In Chat", new Object[0]), this.sendChatLocation, (Function<Boolean, Boolean>)((Function)bl -> {
            if (C05125_db.minecraft.UT() != null) {
                return true;
            }
            if (C05125_db.getInstance().fI().Ab() != null) {
                return true;
            }
            if (bl.booleanValue() && this.aDs().isEnabled() && this.isEnabled() && C04617_asx.isOnSkyblock()) {
                this.aDs().aTe();
            }
            return true;
        })), new C05296_gn(C01883_LC.b("SkyblockAddons", new Object[0]), C01883_LC.b("Toggle Mining Island Waypoints", new Object[0]), this.dwarvenMinesWaypointToggle, (Function<Boolean, Boolean>)((Function)bl -> {
            C04617_asx c04617_asx = C04617_asx.getCurrentLocation();
            if (bl.booleanValue() && this.isEnabled() && c04617_asx != null) {
                if (c04617_asx.isDwarvenMines() && !c04617_asx.isCrystalHollows()) {
                    this.showDwarvenMinesWaypoints.setValue(!this.showDwarvenMinesWaypoints.booleanValue());
                    return true;
                }
                if (c04617_asx.isCrystalHollows()) {
                    this.showCrystalHollowsWaypoints.setValue(!this.showCrystalHollowsWaypoints.booleanValue());
                    return true;
                }
            }
            return false;
        })), new C05296_gn(C01883_LC.b("SkyblockAddons", new Object[0]), C01883_LC.b("Toggle Items/Recipe UI", new Object[0]), this.itemsAndRecipeUiKeybinding, (Function<Boolean, Boolean>)((Function)bl -> {
            if (bl.booleanValue() && this.isEnabled() && C04617_asx.isOnSkyblock()) {
                this.enableItemsUi.setValue(!this.enableItemsUi.booleanValue());
                return true;
            }
            return false;
        })), new C05296_gn(C01883_LC.b("SkyblockAddons", new Object[0]), C01883_LC.b("Open Skyblock Pages Menu", new Object[0]), this.openPagesMenu, (Function<Boolean, Boolean>)((Function)bl -> {
            if (bl.booleanValue() && this.isEnabled() && this.allPagesMenu.getValue().booleanValue() && C04617_asx.isOnSkyblock() && C05125_db.minecraft.UT() == null) {
                return true;
            }
            return false;
        })), new C05296_gn(C01883_LC.b("SkyblockAddons", new Object[0]), C01883_LC.b("Reset Crop Milestone Tracker", new Object[0]), this.resetCropMilestoneTracker, (Function<Boolean, Boolean>)((Function)bl -> {
            if (bl.booleanValue() && this.isEnabled() && this.enableCropMilestoneTracker.isTrue() && C04617_asx.isOnSkyblock() && C04617_asx.getCurrentLocation() == C04617_asx.THE_GARDEN) {
                biw.axJ();
                return true;
            }
            return false;
        })), new C05296_gn(C01883_LC.b("SkyblockAddons", new Object[0]), C01883_LC.b("Warp to Nearest To Mythological Guess Waypoint", new Object[0]), this.mythologicalRitualGuessWarp, (Function<Boolean, Boolean>)((Function)bl -> {
            if (C04617_asx.isOnSkyblock() && this.isEnabled() && bl.booleanValue()) {
                bhR.aPQ();
                return true;
            }
            return false;
        })), new C05296_gn(C01883_LC.b("SkyblockAddons", new Object[0]), C01883_LC.b("Toggle Mouse Lock For Farming Or Scatha Hunting", new Object[0]), this.toggleMouseLockKeybind, (Function<Boolean, Boolean>)((Function)bl -> {
            if (C04617_asx.isOnSkyblock() && this.isEnabled() && bl.booleanValue()) {
                this.mouseLockMod.aYq();
                return true;
            }
            return false;
        })), new C05296_gn(C01883_LC.b("SkyblockAddons", new Object[0]), C01883_LC.b("Warp To Infected Plots In Your Garden", new Object[0]), this.warpInfectedGardenPlotKeybind, (Function<Boolean, Boolean>)((Function)bl -> {
            if (C04617_asx.isOnSkyblock() && this.isEnabled() && C04617_asx.getCurrentLocation() == C04617_asx.THE_GARDEN && bl.booleanValue()) {
                this.pestsHighlight.aZe();
                return true;
            }
            return false;
        })));
    }

    @Override
    public void init() {
        super.init();
        this.aCv();
        this.biC.clear();
        for (C04054_aiQ c04054_aiQ : this.biB) {
            try {
                c04054_aiQ.init();
            }
            catch (Exception exception) {
                LOGGER.error("Failed to init skyblock feature!", (Throwable)exception);
                this.biI = true;
            }
            if (c04054_aiQ.aDV() == null) continue;
            this.biC.computeIfAbsent(c04054_aiQ.aDV(), c04053_aiP -> new ArrayList()).add(c04054_aiQ);
        }
        this.showEnchantmentsReforges.a(false, C01883_LC.cW("This mod is disallowed"));
        this.preventMovementOnDeath.a(false, C01883_LC.cW("This mod is disallowed"));
        for (C06391_a c06391_a : C06391_a.values()) {
            this.registerEvent(c06391_a);
        }
        this.showMagmaBossTimer.a(false, C01883_LC.b("The magma boss spawn logic has been fully changed with the Crimson Isle update.", new Object[0]));
        C05125_db.minecraft.Vm().a(new C04061_aiX());
        C05125_db.minecraft.Vm().a(new C04060_aiW());
        C05125_db.minecraft.Vm().a(new C04118_ajb());
        C05125_db.minecraft.Vm().a(new C04120_ajd());
        C05125_db.minecraft.Vm().a(new C04063_aiZ());
        C05125_db.minecraft.Vm().a(new C04142_ajz());
        C05125_db.minecraft.Vm().a(new C04095_ajE());
        C05125_db.minecraft.Vm().a(new C04092_ajB());
        C05125_db.minecraft.Vm().a(new C04094_ajD());
        C05125_db.minecraft.Vm().a(new C04093_ajC());
        C05125_db.minecraft.Vm().a(new C04097_ajG());
        C05125_db.minecraft.Vm().a(new C04123_ajg());
        C05125_db.minecraft.Vm().a(new C04062_aiY());
        this.defaultEnchantColor.init();
        this.globalMaxColor.init();
        this.globalColor.init();
        bhH.aRC();
        this.q(this.boundSlots);
        this.q(this.boundSlotsRift);
        this.deadCatWaypoints.aRv();
        this.enigmaSoulWaypoints.aRv();
    }

    private void q(Map<Integer, Integer> map) {
        ArrayList<Map.Entry<Integer, Integer>> arrayList = new ArrayList<Map.Entry<Integer, Integer>>();
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (map.containsKey(entry.getValue())) continue;
            arrayList.add(entry);
        }
        for (Map.Entry<Integer, Integer> entry : arrayList) {
            map.put(entry.getValue(), entry.getKey());
        }
    }

    @Override
    public void reset() {
        this.biB.forEach(C04054_aiQ::reset);
        bhr.aFf().aFh();
        this.fancyFont.setValue(false);
        this.hidePlayersNearNPCs.setValue(false);
        this.hidePlayersInLobby.setValue(false);
        this.hiddenPlayerRadius.setValue(0.0);
        this.ignoreItemFrameClicks.setValue(false);
        this.showMagmaBossTimer.setValue(false);
        this.showMagmaBossTimerInOtherGames.setValue(false);
        this.showDarkAuctionTimer.setValue(false);
        this.showDarkAuctionTimerInOtherGames.setValue(false);
        this.showJacobContestTimer.setValue(false);
        this.showJacobContestTimerInOtherGames.setValue(false);
        this.showBackpackPreview.setValue(false);
        this.showBackpackPreviewShift.setValue(false);
        this.showPersonalCompactorPreview.setValue(false);
        this.hideBones.setValue(false);
        this.skeletonHelmetBar.setValue(false);
        this.avoidBreakingStems.setValue(false);
        this.onlyMineOresDeepCavern.setValue(false);
        this.stopBowChargeReset.setValue(false);
        this.disableEmberRod.setValue(false);
        this.dontResetCursorInventory.setValue(false);
        this.hideFoodAndArmorBars.setValue(false);
        this.hideVanillaHealthBar.setValue(false);
        this.showSkillBar.setValue(false);
        this.showManaBar.setValue(false);
        this.showManaText.setValue(false);
        this.showHealthBar.setValue(false);
        this.showHealthText.setValue(false);
        this.showDefenceText.setValue(false);
        this.showDefencePercentage.setValue(false);
        this.showHealthUpdates.setValue(false);
        this.showSpeedPercentage.setValue(false);
        this.showCollectionProgress.setValue(false);
        this.showExpGlobes.setValue(false);
        this.slayerIndicator.setValue(false);
        this.changeBarColorForPotions.setValue(false);
        this.changeBarColorForAbsorption.setValue(false);
        this.alertMagmaBoss.setValue(false);
        this.alertInventoryFull.setValue(false);
        this.alertSummoningEye.setValue(false);
        this.alertSpecialZealot.setValue(false);
        this.alertsColor.setColor(-43691);
        this.alertStoppedMinions.setValue(false);
        this.alertFullMinions.setValue(false);
        this.minionWarningsColor.setColor(-43691);
        this.warningCooldown.setValue(4.0);
        this.showVoidgloomLazerTimer.setValue(false);
        this.alertVoidgloomBeacon.setValue(false);
        this.voidgloomBeaconRedScreen.setValue(false);
        this.voidgloomBeaconHighlight.setValue(false);
        this.voidgloomBeaconColor.setColor(-855703552);
        this.voidgloomBeaconBeam.setValue(false);
        this.voidgloomBeaconBeamMode = C04843_axK.N06148_b.SINGLE;
        this.voidgloomBeaconTimer.setValue(false);
        this.alertVoidgloomSkull.setValue(false);
        this.voidgloomSkullHighlight.setValue(false);
        this.voidgloomSkullColor.setColor(-855703552);
        this.showVoidgloomInfo.setValue(false);
        this.slayerMinibossHighlight.setValue(false);
        this.slayerMinibossSpawnAlert.setValue(false);
        this.slayerMinibossSpawnPing.setValue(false);
        this.slayerAreaMinibossHighlight.setValue(false);
        this.slayerMinibossDisableWhenBoss.setValue(false);
        this.colorBlazeSlayer.setValue(false);
        this.enableSoulflowShowcase.setValue(false);
        this.showWitherImpactTimer.setValue(false);
        this.witherImpactDisplayMode = C06520_aH.N08004_a.FULL;
        this.witherImpactHideWhenReady.setValue(false);
        this.witherImpact1Dp.setValue(false);
        this.showLegionCounter.setValue(false);
        this.hideNonCrits.setValue(false);
        this.formatDamage.setValue(false);
        this.updatedCropHitboxes.setValue(true);
        this.updatedCropHitboxesInOtherGames.setValue(false);
        this.greenEnderChests.setValue(false);
        this.dropConfirmation.setValue(false);
        this.dropConfirmationInOtherGames.setValue(false);
        this.preventDropSellRareItems.setValue(false);
        this.showEnchantmentsReforges.setValue(false);
        this.lockInventorySlots.setValue(false);
        this.bindInventorySlots.setValue(false);
        this.lockInventorySlotKeybinding.reset();
        this.bindInventorySlotKeybinding.reset();
        this.lockedSlots.clear();
        this.lockedSlotsRift.clear();
        this.boundSlots.clear();
        this.boundSlotsRift.clear();
        this.replaceRomanNumerals.setValue(false);
        this.showAnvilUses.setValue(false);
        this.fishingSoundIndicator.setValue(false);
        this.avoidBlinkingNightVision.setValue(false);
        this.disableMinionLocationWarning.setValue(false);
        this.preventMovementOnDeath.setValue(false);
        this.showItemCooldowns.setValue(false);
        this.jungleAxeCooldown.setValue(false);
        this.hideGreyEnchants.setValue(false);
        this.organizeEnchantments.setValue(false);
        this.craftingPatterns.setValue(false);
        this.itemPickupLog.setValue(false);
        this.zealotCounter.setValue(false);
        this.zealotCounterNestOnly.setValue(false);
        this.zealotCounterEndOnly.setValue(false);
        this.onlyMineValuablesNether.setValue(false);
        this.hidePetHealthBar.setValue(false);
        this.disableMagicalSoupMessages.setValue(false);
        this.noArrowsLeftAlert.setValue(false);
        this.cakeBagPreview.setValue(false);
        this.disableSBAMiningMessages.setValue(false);
        this.disableDungeonsNPCMessages.setValue(false);
        this.showBrokenFragments.setValue(false);
        this.turnBowGreenToxicArrowPoison.setValue(false);
        this.toxicArrowPoisonHud.setValue(false);
        this.toxicArrowPoisonMode = C06546_ax.N08040_a.FULL;
        this.fancyWarpMenu.setValue(false);
        this.fancyWarpMenuDoubleWarp.setValue(false);
        this.showPowerOrbStatus.setValue(false);
        this.powerOrbDetailedMode.setValue(false);
        this.showTotalZealotCount.setValue(false);
        this.showSummoningEyeCount.setValue(false);
        this.showShowAverageZealotsPerEye.setValue(false);
        this.showTickerChargesDisplay.setValue(false);
        this.showBirchParkRainmakerTimer.setValue(false);
        this.showCombatTimerDisplay.setValue(false);
        this.showEndstoneProtectorDisplay.setValue(false);
        this.legendarySeaCreatureWarning.setValue(false);
        this.onlyBreakLogsPark.setValue(false);
        this.bossApproachAlert.setValue(false);
        this.disableTeleportPadMessages.setValue(false);
        this.enableBaitList.setValue(false);
        this.enableAdBlock.setValue(false);
        this.compactTabList.setValue(false);
        this.hideOtherPlayersPresents.setValue(false);
        this.easierPresentOpening.setValue(false);
        this.muteFishHat.setValue(false);
        this.muteStereoPants.setValue(false);
        this.enableBazaarHelper.setValue(false);
        this.enableBazaarSuggestions.setValue(false);
        this.enableChestWorth.setValue(false);
        this.enableChestWorthWhere = C04556_arp.N05775_b.WHITELIST;
        this.blazeSolverMode = C04527_arM.N05735_a.OUTLINE;
        this.enableBlazeSolver.setValue(false);
        this.blazeSmallTextColor.setColor(-65536);
        this.blazeLargeTextColor.setColor(-16711936);
        this.blazeSolverSimpleMode.setValue(true);
        this.blazeSolverRenderLine.setValue(false);
        this.enablePetDisplay.setValue(false);
        this.petDisplayType = C06523_aa.N08008_a.BOTH;
        this.enableTriviaAskerSolver.setValue(false);
        this.enableSilverfishPathSolver.setValue(false);
        this.enableTerminalSolver.setValue(false);
        this.terminalSolverHideTooltip.setValue(true);
        this.enableTicTacToeSolver.setValue(false);
        this.enableTeleportPadSolver.setValue(false);
        this.teleportPadSolverOutlineColor.setColor(-855703552);
        this.teleportPadSolverCorrectColor.setColor(-872349952);
        this.enableWaterRoomSolver.setValue(false);
        this.enableWaterRoomAdvancedSolver.setValue(false);
        this.waterPuzzleRenderLever.setValue(false);
        this.findFairySouls.setValue(false);
        this.renderFairySoulBeam.setValue(true);
        this.fairySoulWaypointKeybinding.reset();
        this.dungeonSecretDisplay.setValue(false);
        this.dungeonPartyMembersStats.setValue(false);
        this.waterPathColor.setColor(-16711936);
        this.waterPathColor.dL(0.3f);
        this.enableIceFillSolver.setValue(false);
        this.iceFillSolverColor.setColor(-65536);
        this.iceFillSolverLineWidth.setValue(3.0);
        this.dungeonSecretBGColor.setColor(-1);
        this.dungeonSecretTextColor.setColor(-1);
        this.magmaBossTimerColor.setColor(-1);
        this.darkAuctionTimerColor.setColor(-1);
        this.jacobsContestTimerColor.setColor(-1);
        this.fairySoulWaypointColor.setColor(1358916020);
        this.healthBarColor = C02489_WZ.RED;
        this.healthTextBarColor = C02489_WZ.RED;
        this.healthUpdatesBarColor = C02489_WZ.WHITE;
        this.manaBarColor = C02489_WZ.BLUE;
        this.manaTextBarColor = C02489_WZ.BLUE;
        this.defenceTextBarColor = C02489_WZ.GREEN;
        this.defencePercentageBarColor = C02489_WZ.GREEN;
        this.speedPercentageBarColor = C02489_WZ.WHITE;
        this.skillBarColor = C02489_WZ.AQUA;
        this.skillTextBarColor = C02489_WZ.AQUA;
        this.triviaChatHighlightColor = C02489_WZ.DARK_RED;
        this.triviaHoloHighlightColor = C02489_WZ.DARK_RED;
        this.riftTimerBarColor = C02489_WZ.LIGHT_PURPLE;
        this.riftTimerTextColor = C02489_WZ.LIGHT_PURPLE;
        this.slayerIndicatorBarColor.setColor(-1);
        this.zealotCounterModColor.setColor(-1);
        this.totalZealotCountColor.setColor(-1);
        this.summoningEyeCountColor.setColor(-1);
        this.showAverageZealotsPerEyeColor.setColor(-1);
        this.birchParkRainmakerTimerColor.setColor(-1);
        this.combatTimerDisplayColor.setColor(-1);
        this.endstoneProtectorDisplayColor.setColor(-1);
        this.baitListColor.setColor(-1);
        this.itemRarityShowcase.setValue(false);
        this.itemRarityShowcaseRounded.setValue(true);
        this.highlightTrashDungeonsLootInTrade.setValue(false);
        this.highlightTrashDungeonsLootColor.setColor(-16711681);
        this.changeZealotColor.setValue(false);
        this.changeZealotColorColor.setColor(-65281);
        this.changeEnderchestColor.setColor(-16711936);
        this.glowingDroppedItems.setValue(false);
        this.glowingDungeonTeammates.setValue(false);
        this.showGlowingItemsOnIsland.setValue(false);
        this.enableBoulderSolver.setValue(false);
        this.expGlobeInnerColor.setColor(-16777216);
        this.expGlobeExpColor.setColor(-16711933);
        this.expGlobeBorderColor.setColor(-16777216);
        this.enableBloodCampAssist.setValue(false);
        this.bloodCampAssistShowPingBox.setValue(false);
        this.bloodCampAssistShowLine.setValue(true);
        this.enableTerracorraRespawnTimer.setValue(false);
        this.boosterCookieTimerColor.setColor(-1);
        this.showBoosterCookieTimer.setValue(false);
        this.boosterCookieTimeLimit.setValue(false);
        this.hoursLeftToShowCookieTimer.setValue(336);
        this.enableDungeonProfitCalculator.setValue(false);
        this.highlightUnopenedCroesusChests.setValue(false);
        this.darkAuctionTimer.reset();
        this.skeletonHelmetCounter.reset();
        this.healthBar.reset();
        this.healthTextBar.reset();
        this.healthUpdatesBar.reset();
        this.riftTimeBar.reset();
        this.riftTimeTextBar.reset();
        this.manaBar.reset();
        this.manaTextBar.reset();
        this.defenceTextBar.reset();
        this.defencePercentageBar.reset();
        this.speedPercentageBar.reset();
        this.skillTextBar.reset();
        this.itemPickupLogBar.reset();
        this.slayerIndicatorBar.reset();
        this.zealotCounterMod.reset();
        this.powerOrbStatus.reset();
        this.totalZealotCount.reset();
        this.summoningEyeCount.reset();
        this.showAverageZealotsPerEye.reset();
        this.tickerChargesDisplay.reset();
        this.birchParkRainmakerTimer.reset();
        this.denRainTimer.reset();
        this.combatTimerDisplay.reset();
        this.endstoneProtectorDisplay.reset();
        this.baitList.reset();
        this.breadCrumbs.reset();
        this.ferocityIndicator.reset();
        this.heartOfTheMountainShowcase.reset();
        this.petDisplay.reset();
        this.skymartCopperValues.reset();
        this.jacobsContestTimer.reset();
        this.skillBar.reset();
        this.dungeonMap.reset();
        this.dungeonMapTwo.reset();
        this.mapSettings.reset();
        this.dungeonRoomName.reset();
        this.dungeonCollectedEssencesDisplay.reset();
        this.essenceDisplay.reset();
        this.scathaDisplay.reset();
        this.dungeonDeathCounter.reset();
        this.dungeonMilestoneDisplay.reset();
        this.dungeonSecrets.reset();
        this.cookieBuffTimer.reset();
        this.revenantSlayerTracker.reset();
        this.revenantSlayerTracker.setEnabled(false);
        this.tarantulaSlayerTracker.reset();
        this.tarantulaSlayerTracker.setEnabled(false);
        this.svenSlayerTracker.reset();
        this.svenSlayerTracker.setEnabled(false);
        this.voidgloomSlayerTracker.reset();
        this.voidgloomSlayerTracker.setEnabled(false);
        this.demonlordSlayerTracker.reset();
        this.demonlordSlayerTracker.setEnabled(false);
        this.dragonTrackerDisplay.reset();
        this.rockPetDisplay.reset();
        this.dolphinPetCounter.reset();
        this.expGlobes.reset();
        this.bazaarHelper.reset();
        this.bazaarSuggestions.reset();
        this.lividHealthDisplayMod.reset();
        this.skyblockStatsDisplay.reset();
        this.fishingUtilitiesDisplay.reset();
        this.dungeonStatsDisplay.reset();
        this.dwarvenMinesScoreboard.reset();
        this.drillFuelBar.reset();
        this.soulflowShowcase.reset();
        this.voidgloomInfo.reset();
        this.voidgloomNukeTimer.reset();
        this.dwarvenMinesWaypoints.reset();
        this.dwarvenMinesMap.reset();
        this.crystalHollowsMap.reset();
        this.treasureChestHelper.reset();
        this.riftMap.reset();
        this.toxicArrowPoisonCounter.reset();
        this.totemOfCorruptionTimer.reset();
        this.riftMapMarkerScale.setValue(1.0);
        this.riftMapMarkerColor.setColor(-1);
        this.riftMapMarkerColor.d(C02797_aCO.N03726_a.STATIC);
        this.chestWorth.reset();
        this.blessingDisplay.reset();
        this.blessingDisplay.setDisabled();
        this.showBlessingDisplayTitle.setTrue();
        this.showBlessingLevelsRoman.setFalse();
        this.blessingDisplayTitleColor = C02489_WZ.AQUA;
        this.blessingNameColor = C02489_WZ.AQUA;
        this.blessingLevelColor = C02489_WZ.AQUA;
        this.enableWeirdosRiddleSolver.setValue(false);
        this.weirdosChestBorderColor.setColor(-16711936);
        this.weirdosChestBorderColor.dL(0.5f);
        this.silverfishPathSolver.reset();
        this.ticTacToeSolver.reset();
        this.tictactoeIndicatorColor.setColor(1086849279);
        this.boulderSolver.reset();
        this.boulderSolverIndicatorColor.setColor(1086849279);
        this.boulderSolverButtons.setValue(false);
        this.creeperRoom.creeperLineColor.setColor(-1);
        this.creeperRoom.creeperLineWidth.setValue(3.0);
        this.creeperRoom.doCreeperRoom.setValue(false);
        this.creeperRoom.mode = C06580_l.N08088_b.BOTH;
        this.blazeRoomSolver.reset();
        this.iceFillSolver.reset();
        this.terminalSolver.reset();
        this.terminalSolverIndicatorColor.setColor(-1056899073);
        this.terminalSolverArrowPuzzleTextColor.setColor(-65536);
        this.terminalSolverArrowPuzzleCancelMisclicks.setTrue();
        this.experimentationTableSolver.aUN();
        this.enableExperimentationSolver.setValue(false);
        this.experimentationSolverColor.setColor(-1043857153);
        this.dungeonRoutesRoomWhitelist.clear();
        this.dungeonRoutesRoomBlacklist.clear();
        this.jungleAxeTreecapitatorIndicator.setValue(false);
        this.profileEnabledChallenges.clear();
        this.profileUnlockedItems.clear();
        this.jungleAxeAOEIndicatorColor.setColor(-2147418128);
        this.activateAuctionHouse.reset();
        this.removeDungeonEntranceWaypoint.reset();
        this.dungeonSecretPartySupport.setValue(true);
        this.activatePlayerViewer.reset();
        this.useCustomEnchantColors.setValue(false);
        this.customDungeonWaypointColors.setValue(false);
        this.showItemPriceInfo.setValue(false);
        this.itemStackPriceMode = C06439_K.N07880_a.KEYBIND;
        this.showItemStackPrice.reset();
        this.customDungeonWaypointColorList.clear();
        this.defaultEnchantColor.setColor(-11184641);
        this.globalMaxColor.b(this.defaultEnchantColor.Ay());
        this.globalColor.b(this.defaultEnchantColor.Ay());
        this.makeBackpackInventoriesColored.setValue(false);
        this.betterBatphone.setValue(false);
        this.lockInventorySlotsKey = C02565_Xw.N03455_a.KEY_O;
        this.repartyKey = C02565_Xw.N03455_a.KEY_UNKNOWN;
        this.repartyKeybinding = new C05295_gm();
        this.showBaseStatBoost.setValue(false);
        this.showBaseStatBoostColorByRarity.setValue(false);
        this.showItemDungeonFloor.setValue(false);
        this.showRarityUpgraded.setValue(false);
        this.showSwordKills.setValue(false);
        this.showExpertiseKills.setValue(false);
        this.actionsUntilNextLevel.setValue(false);
        this.skillPercentageInsteadOfXP.setValue(false);
        this.showSkillXPGained.setValue(false);
        this.stopBonzoStaffSounds.setValue(false);
        this.healingCircleOverlay.setValue(false);
        this.showDungeonRoomName.setValue(false);
        this.dungeonSecretDisplayHideClaimedFairysouls.setValue(false);
        this.dungeonSecretDisplayBetterFit.setValue(false);
        this.dungeonSecretDisplayHighlightWholeCrypt.setValue(false);
        this.criticalDungeonTeammates.setValue(false);
        this.dungeonTeamNameHighlight.setValue(false);
        this.showDungeonMilestoneDisplay.setValue(false);
        this.showDungeonCollectedEssencesDisplay.setValue(false);
        this.showScathaCounterHud.setValue(false);
        this.scathaCounterCooldown.setValue(true);
        this.scathaCounterSinceLastPet.setValue(true);
        this.scathaCounterSinceLastScatha.setValue(true);
        this.scathaCounterTimeFarming.setValue(true);
        this.scathaCounterScathaStreak.setValue(true);
        this.scathaCounterTimeAndWall.setValue(true);
        this.scathaCounterSpawnsTable.setValue(true);
        this.scathaCounterPetsCounter.setValue(true);
        this.showEssenceHud.setValue(false);
        this.showEssenceHudColor.setColor(-1);
        this.essenceHudIslandSpecific.setValue(true);
        this.showWitherEssenceInHud.setValue(true);
        this.showSpiderEssenceInHud.setValue(true);
        this.showUndeadEssenceInHud.setValue(true);
        this.showDragonEssenceInHud.setValue(true);
        this.showGoldEssenceInHud.setValue(true);
        this.showDiamondEssenceInHud.setValue(true);
        this.showIceEssenceInHud.setValue(true);
        this.showCrimsonEssenceInHud.setValue(true);
        this.showDungeonDeathCounter.setValue(false);
        this.showDungeonSecretDisplay.setValue(false);
        this.showDungeonsHealerCooldownDisplay.setValue(false);
        this.showBuildersWandOverlay.setValue(false);
        this.showRockPetCounter.setValue(false);
        this.showDolphinPetCounter.setValue(false);
        this.showDragonTracker.setValue(false);
        this.showDragonTrackerNestOnly.setValue(false);
        this.dragonTrackerColorByRarity.setValue(true);
        this.showBaseStatBoostColor = C02489_WZ.RED;
        this.showExpertiseKillsColor = C02489_WZ.RED;
        this.showItemDungeonFloorColor = C02489_WZ.RED;
        this.showSwordKillsColor = C02489_WZ.RED;
        this.showRarityUpgradedColor = C02489_WZ.LIGHT_PURPLE;
        this.damageFormat = N05215_a.ROUNDED;
        this.damageFormatDecimalPoint.setValue(2.0);
        this.healingCircleOverlayColor.setColor(-1);
        this.dungeonMapBorderColor.setColor(-1);
        this.collectedEssencesDisplayColor.setColor(-1);
        this.dungeonDeathCounterColor.setColor(-1);
        this.dungeonMilestoneColor.setColor(-12910787);
        this.dungeonMilestoneValueColor.setColor(-256);
        this.dungeonSecretsColor.setColor(-1);
        this.showBuildersWandOverlayColor.setColor(Integer.MAX_VALUE);
        this.showBuildersRulerOverlay.setValue(false);
        this.showBuildersRulerOverlayColor.setColor(0x7F00FF00);
        this.showBuildersRulerOverlayColor.d(C02797_aCO.N03726_a.STATIC);
        this.showBuildersRulerOverlayRemoveColor.setColor(0x7FFF0000);
        this.showBuildersRulerOverlayRemoveColor.d(C02797_aCO.N03726_a.STATIC);
        this.dragonTrackerColor.setColor(-1);
        this.healersHudHeaderColor.setColor(-1);
        this.healersHudNamesColor.setColor(-1);
        this.healersHudCooldownColor.setColor(-3726080);
        this.healersHudReviveReadyColor.setColor(-16711936);
        this.auctionHouse.setValue(false);
        this.playerViewer.setValue(false);
        this.puzzlerSolver.setValue(false);
        this.puzzlerSolverColor.setColor(-16711936);
        this.activateKey = C02565_Xw.N03455_a.KEY_I;
        this.dungeonProfitCalculatorType = C06590_v.N08099_a.LOWEST_BIN;
        this.autoAcceptRepartyInvites.setValue(false);
        this.realLividTracker.setValue(false);
        this.lividTrackerOverwriteColor.setValue(false);
        this.lividTrackerOverwriteColorColor.setColor(-16711936);
        this.lividHealthDisplay.setValue(false);
        this.lividHealthDisplayOnlyInBossRoom.setValue(false);
        this.dungeonSecretWaypointsHideLever.setValue(false);
        this.dungeonSecretWaypointsBeacon.setValue(false);
        this.dungeonSecretWaypointsOutLines.setValue(false);
        this.dungeonSecretWaypointsHideEntrance.setValue(false);
        this.dungeonSecretWaypointsHideSuperboom.setValue(false);
        this.dungeonSecretWaypointsOpacity.setValue(0.5);
        this.dungeonSecretDisplayFairysouls.setValue(true);
        this.dungeonSecretDisplayBeam.setValue(true);
        this.dungeonSecretDisplayBeamThroughWalls.setValue(true);
        this.dungeonSecretDisplayName.setValue(true);
        this.radiusShowcase.setValue(false);
        this.radiusShowcaseColor.setColor(1090473293);
        this.skyMallBuffWarning.setValue(false);
        this.showDwarvenMinesWaypoints.setValue(false);
        this.enableGemstoneWaypoints.setValue(false);
        this.showKuudraDropshipAlert.setValue(false);
        this.showKuudraSupplyWaypoints.setValue(true);
        this.showKuudraSupplyPiles.setValue(true);
        this.kuudraCleanVisuals.setValue(false);
        this.kuudraFreshToolsVisual.setValue(true);
        this.showKuudraPearlMarkers.setValue(true);
        this.showKuudraHp.setValue(true);
        this.gemstonesWaypointText.setColor(-16727809);
        this.gemstonesWaypointBackground.setColor(0x68000000);
        this.showTreasureChestHelper.setValue(false);
        this.treasureChestReplaceParticles.setValue(false);
        this.dwarvenMinesWaypointsBadlionFont.setValue(false);
        this.dwarvenMinesWaypointBackground.setColor(0x68000000);
        this.dwarvenMinesWaypointBackground.setEnabled(true);
        this.dwarvenMinesWaypointBackground.d(C02797_aCO.N03726_a.STATIC);
        this.dwarvenMinesWaypointText.setColor(-16727809);
        this.dwarvenMinesWaypointToggle.reset();
        this.dwarvenMinesWaypointsDynamicColor.setValue(true);
        this.dwarvenMinesWaypointsDistanceColor.setColor(-16727809);
        this.dwarvenMinesWaypointsTextShadow.setValue(true);
        this.dwarvenMinesWaypointsFocusOnAim.setValue(true);
        this.showAutomatonParts.setValue(false);
        this.showAutomatonPartsMessage.setValue(true);
        this.automatonPartsDisplay.reset();
        this.prehistoricEggDisplay.reset();
        this.showPrehistoricEggSteps.setValue(false);
        this.prehistoricDynamicColor.setValue(true);
        this.prehistoricTextColor.setColor(-1);
        this.miningPassDisplay.reset();
        this.showMiningPass.setValue(false);
        this.dynamicMiningPassColor.setValue(true);
        this.miningPassColor.setColor(-1);
        this.digitalMiningPassFormat.setValue(true);
        this.enableBreadCrumbs.setValue(false);
        this.enableFerocityIndicator.setValue(false);
        this.enableFerocityEnderman.setValue(false);
        this.enableFerocityDamageBoost.setValue(false);
        this.enableFerocityDecimal.setValue(false);
        this.enableBreadCrumbsOnlyDwarvenMines.setValue(false);
        this.enableBreadCrumbsOnlyCrystalHollows.setValue(false);
        this.breadCrumbsLine.setValue(false);
        this.breadCrumbsLineColor.setColor(-1427749597);
        this.breadCrumbsSize.setValue(0.2);
        this.breadCrumbsLineThickness.setValue(2.0);
        this.breadCrumbsDistance.setValue(5.0);
        this.breadCrumbsDuration.setValue(30.0);
        this.breadCrumbsColor.setColor(-1427749597);
        this.showDwarvenMinesMap.setValue(false);
        this.dwarvenMinesMapColor.setColor(-65536);
        this.wormSpawnWarning.setValue(false);
        this.showMiningBoostAlert.setValue(false);
        this.minesOfDivanMetalDetectorHelper.setValue(false);
        this.minesOfDivanAllToolsAlert.setValue(false);
        this.metalDetectorDisplay.reset();
        this.showGemstoneBuffs.setValue(true);
        this.showPowerScrollBuffs.setValue(true);
        this.alwaysShowItemBuffs.setValue(false);
        this.showGemstoneOrPowerScrollKeybind.reset();
        this.showAbilityCooldownTimer.setValue(false);
        this.abilityCooldownItem.setValue(true);
        this.abilityCooldownDynamicColor.setValue(true);
        this.abilityCooldownColor.setColor(-1);
        this.abilityCooldownTimer.reset();
        this.invincibilityTimer.reset();
        this.hideCooldownMessages.setValue(false);
        this.partyFinderInfo.setValue(true);
        this.partyShowPlayers.setValue(true);
        this.mythologicalRitualRedParticles.setValue(false);
        this.mythologicalRitualAnnounceMythosLoot.setValue(false);
        this.mythologicalRitualShowBurrowInChat.setValue(false);
        this.mythologicalRitualPingNearbyParticles.setValue(false);
        this.mythologicalRitualShowWaypoints.setValue(false);
        this.mythologicalRitualShowGuess.setValue(false);
        this.mythologicalRitualGuessWarp.reset();
        this.mythologicalRitualGiaShield.setValue(false);
        this.mythologicalRitualSoundVolume.setValue(-10.0f);
        this.dungeonBlockColors.setValue(false);
        this.cracakedStoneBrickColor.setColor(-16711681);
        this.batColor.setColor(-16711936);
        this.chestColor.setColor(-16711936);
        this.trappedChestColor.setColor(-59392);
        this.tripwireColor.setColor(-59392);
        this.dispenserColor.setColor(-59392);
        this.crystalHollowsWaypoints.reset();
        this.showCrystalHollowsWaypoints.setValue(false);
        this.showCrystalHollowsMap.setValue(false);
        this.showCrystalHollowsWaypointOnMap.setValue(false);
        this.automaticallyAddWaypoints.setValue(true);
        this.pickonimbusDurabilityDisplay.reset();
        this.showPickonimbusDurability.setValue(true);
        this.showPickonimbusDurabilityBar.setValue(true);
        this.showPickonimbusDurabilityDisplay.setValue(false);
        this.showPickonimbusDurabilityDisplayWhenHeld.setValue(false);
        this.dungeonTimers.reset();
        this.kuudraTimers.reset();
        this.enableDungeonTimers.setValue(false);
        this.dungeonTimersNewBestMessage.setValue(true);
        this.dungeonTimersShowStats.setValue(false);
        this.selectedTimer = C04153_akJ.BLOOD_OPEN;
        this.enableKuudraTimers.setValue(false);
        this.dungeonScoreCalculator.reset();
        this.bingoMod.reset();
        this.enableDungeonScoreCalculator.setValue(false);
        this.scoreCalculatorRenderMode = C04473_aqL.N05674_b.FULL;
        this.send270ScoreAlert.setValue(false);
        this.send300ScoreAlert.setValue(false);
        this.send270ScoreChat.setValue(false);
        this.send300ScoreChat.setValue(false);
        this.enableChumBucketHiderShowBucket.setValue(false);
        this.enableChumBucketHider.setValue(false);
        this.enableChumBucketHiderShowWhenLooking.setValue(false);
        this.send270ScoreChatMessage = "270 Score!";
        this.send300ScoreChatMessage = "300 Score!";
        this.dungeonScoreCalculatorColor = new C02797_aCO(C02489_WZ.AQUA.getModColor().Ay());
        this.enableItemsUi.setValue(true);
        this.itemsAndRecipeUiKeybinding.reset();
        this.itemUiDisplayType = C05637_nJ.PAGINATION;
        this.itemsUiDisplayCosmetics.setValue(false);
        this.enhancedMinionMenu.setValue(false);
        this.bingoHelper.setValue(false);
        this.bingoHelperShowOnlyInBingo.setValue(false);
        this.crimsonIsleMap.reset();
        this.enableCrimsonIsleMap.setValue(false);
        this.crimsonMapMarkerColor = new C02797_aCO(C02489_WZ.DARK_RED.getModColor().Ay());
        this.crimsonMapMarkerScale.setValue(1.0);
        this.waypointLength.setValue(1.0);
        this.alertFirePillar.setValue(false);
        this.firePillarRedScreen.setValue(false);
        this.firePillarHighlight.setValue(false);
        this.firePillarHighlightColor.setColor(-855703552);
        this.alertFirePit.setValue(false);
        this.firePitRedScreen.setValue(false);
        this.firePitHighlight.setValue(false);
        this.firePitHighlightColor.setColor(-855703552);
        this.hideFishingRods.setValue(false);
        this.enableFishTracker.setValue(false);
        this.playFishNotificationSound.setValue(true);
        this.fishTrackerMarker = C06451_b.EXCLAMATION_MARK;
        this.jerrySpawnAlert.setValue(false);
        this.jerrySpawnTracker.setValue(false);
        this.jerrySpawnCooldown.setValue(false);
        this.jerryBoxCooldownTimer.reset();
        this.jerryBoxTracker.reset();
        this.hidePlayersNearFishingBob.setValue(false);
        this.hidePlayersNearFishingBobRadius.setValue(5.0);
        this.showGyroOverlay.setValue(true);
        this.gyroOverlayColor.setColor(-872349952);
        this.showEtherwarpOverlay.setValue(false);
        this.enableSendChatLocation.setValue(false);
        this.enableAddOwnChatLocation.setValue(true);
        this.enableChatLocationWaypoints.setValue(false);
        this.enableDisableEndermanTeleportation.setValue(false);
        this.etherwarpOverlayAllowed.setColor(-872349952);
        this.etherwarpOverlayAllowed.setColor(-872349952);
        this.etherwarpOverlayDenied.setColor(-855703552);
        this.highlightGlowingMushrooms.setValue(false);
        this.highlightEnderNodes.setValue(false);
        this.crimsonMinibossRespawnNotif.setValue(false);
        this.glowingMushroomColor.setColor(-16711936);
        this.endNodeColor.setColor(0x7700FF00);
        this.showM3GuardianHp.setValue(false);
        this.showM7DragonHp.setValue(false);
        this.m7p5DragonBoxes.setValue(false);
        this.m7ptDragonNearAlert.setValue(false);
        this.m7p5DragonCountdown.setValue(false);
        this.m7p5DragonAlert.setValue(false);
        this.m7p5RelicWaypoints.setValue(false);
        this.m7p5DimensionalSlash.setValue(false);
        this.disableRandomBossbarsF7.setValue(true);
        this.showDungeon3FireFreezeTimer.setValue(false);
        this.showDungeon4BearSpawnTimer.setValue(false);
        this.gemstoneMiningProfitUseNpcPrice.setValue(false);
        this.showGemstoneMiningProfit.setValue(false);
        this.showPowderMiningTracker.setValue(true);
        this.gemstoneMiningProfitKeyColor = C02489_WZ.GOLD;
        this.gemstoneMiningProfitValueColor = C02489_WZ.WHITE;
        this.showTerminalWaypoints.setValue(false);
        this.terminalWaypointsColor.setColor(-16711936);
        this.inventoryButtonsEnabled.setValue(false);
        this.inventoryButtonCommands.clear();
        this.inventoryButtonItems.clear();
        this.allPagesMenu.setValue(false);
        this.openPagesMenu.reset();
        this.trackGemstoneMine.setValue(false);
        this.gemstoneMineTracker.reset();
        this.guiSearch.setValue(true);
        this.guiSearchColor.setColor(-1711341568);
        this.guiSearchColor.d(C02797_aCO.N03726_a.STATIC);
        C04616_asw.baR();
        this.enableFishBobTimer.setFalse();
        this.showFishBobTimerOnBob.setTrue();
        this.showFishBobTimerHUD.setTrue();
        this.fishBobPrefixColor.setColor(-1);
        this.fishBobTimerTextColor.setColor(-1);
        this.showFishBobTimerHudPrefix.setTrue();
        this.fishingRodCastTimer.reset();
        this.showFallenStarTimer.setValue(false);
        this.showFallenStarTimerInOtherGames.setValue(false);
        this.showFallenStarTimerColor.d(C02797_aCO.N03726_a.STATIC);
        this.showFallenStarTimerColor.setColor(-1);
        this.fallenStarTimer.reset();
        this.shareItemInfo.setValue(true);
        this.enableSlayerTimer.setValue(false);
        this.enableSlayerTimerHUD.setValue(true);
        this.sendSlayerTimerMessages.setValue(false);
        this.slayerTimerTitleColor = C02489_WZ.DARK_AQUA;
        this.slayerTimerPrefixColor = C02489_WZ.AQUA;
        this.slayerTimerStatColor = C02489_WZ.GRAY;
        this.slayerTimer.reset();
        this.warpTabComplete.setValue(true);
        this.enableStatsCommands.setValue(true);
        this.locationShareShareSlayers.setValue(true);
        this.locationShareShareVanquishers.setValue(true);
        this.locationShareShareInquisitors.setValue(true);
        this.locationShareAlertOnInquis.setValue(true);
        this.blockZapperBuilderRulerTimer.setValue(true);
        this.showTerminalCompletionCounts.setValue(false);
        this.dojoMasteryHelper.setValue(false);
        this.dojoMasteryHelperGreen.setValue(true);
        this.dojoDisciplineHelper.setValue(false);
        this.dojoTenacityHelper.setValue(false);
        this.dojoControlHelper.setValue(false);
        this.dojoControlHelperPingAccounting.setValue(true);
        this.dojoControlHelperHighlightHover.setValue(false);
        this.dojoSwiftnessHelper.setValue(false);
        this.showDenRainTimer.setValue(false);
        this.showDenThunderTimer.setValue(false);
        this.showDenRainTimerBackground.setValue(true);
        this.showDenRainTimerOnlyInDen.setValue(false);
        this.easyVisitorBzGrabEnabled.setValue(false);
        this.showPotionOverlay.setValue(false);
        this.showPotionOverlayBackground.setValue(true);
        this.potionOverlayRomanNumerals.setValue(false);
        this.potionOverlayShowDisabled.setValue(false);
        this.warningWhenPotionsEnding.setValue(false);
        this.showHostageWaypoints.setValue(false);
        this.customStorageOverlay.setValue(false);
        this.storageMenuAnimationsEnabled.setValue(true);
        this.storageMenuHeight.setValue(1);
        this.storageMenuChestsPerRow.setValue(1);
        this.storageMenuStyle.setValue(0);
        this.storageOverlayTheme.setValue(0);
        this.storageOverlayAutofocusInputbox.setValue(false);
        this.storageOverlayLockedSlots.setValue(0);
        this.calcInSigns.setValue(true);
        this.toxicRainSlimeRecolor.setValue(false);
        this.middleClickSkyblockGuis.setValue(false);
        this.betterBzAhSearch.setValue(false);
        this.mirrorVerseSolverEnabled.setValue(true);
        this.twoPlayerEnigmaPuzzleEnabled.setValue(true);
        this.riftOrbHelper.setValue(false);
        this.enableRiftTimerBar.setValue(false);
        this.enableRiftTimerText.setValue(false);
        this.hideExperienceBarInRift.setValue(false);
        this.mushroomCollectHelperEnabled.setValue(true);
        this.riftTerminalHelper.setValue(true);
        this.riftEnigmaSoulWaypoints.setValue(false);
        this.riftDeadCatWaypoints.setValue(false);
        this.riftButtonsHelper.setValue(true);
        this.hideHealthBarInRift.setValue(true);
        this.hideVanillaHealthBarInRift.setValue(false);
        this.riftOdonataHighlight.setValue(true);
        this.riftRuneTreeSolver.setValue(true);
        this.riftLeechSafe.setValue(true);
        this.enableCropMilestoneTracker.setValue(false);
        this.enableExpTracker.setValue(false);
        this.enableSkymartCopperValues.setValue(false);
        this.enableVisitorCopperValues.setValue(false);
        this.cropMilestoneTracker.reset();
        this.skillExpTracker.reset();
        this.resetCropMilestoneTracker.reset();
        this.showRiftMap.setValue(false);
        this.secretRoutesEnabled.setValue(false);
        this.defaultSecretRoutesEnabled.setValue(true);
        this.secretRoutesNamesAtStart.setValue(false);
        this.secretRoutesNameColor.setColor(-65536);
        this.secretRoutesDisableHelpText.setValue(false);
        this.secretRoutesPathType = C04289_amn.PARTICLES;
        this.secretRoutesDisableSuperboom.setValue(false);
        this.secretRoutesDisableBlock.setValue(false);
        this.secretRoutesDisableLever.setValue(false);
        this.secretRoutesDisableEtherwarp.setValue(false);
        this.secretRoutesDisableSecret.setValue(false);
        this.secretRoutesDisableMisc.setValue(false);
        this.secretRoutesAllowPearling.setValue(false);
        this.secretRoutesDisablePearls.setValue(false);
        this.dungeonSecretDisplay.setValue(false);
        this.enableLobbyDay.setValue(false);
        this.lobbyDay.reset();
        this.invinciblilityHud.setValue(false);
        this.invinciblilityHudPheonixPetOnlyWhenEquipped.setValue(true);
        this.invinciblilityHudHideWhenReady.setValue(false);
        this.smallPlayersEnabled.setValue(false);
        this.smallPlayersSelfEnabled.setValue(true);
        this.smallPlayersSelfScale.setValue(0.5f);
        this.smallPlayersOthersEnabled.setValue(true);
        this.smallPlayersNoNpcs.setValue(true);
        this.smallPlayersOthersScale.setValue(0.5f);
        this.fossilExcavatorSolverEnabled.setValue(true);
        this.showWatcherDoneAlert.setValue(true);
        this.glacialMineshaftCorpseLocations.setValue(true);
        this.mouseLock.setFalse();
        this.mouseLockScatha.setFalse();
        this.mouseLockWarningColor.setColor(-65536);
        this.mouseLockWarningColor.setEnabled(false);
        this.mouseLockMod.reset();
        this.hideExCoops.setFalse();
        this.showBinItemPrices.setTrue();
        this.showCurrentLowestBin.setTrue();
        this.showLowestBinAvg.setTrue();
        this.showAhAvg.setTrue();
        this.showAhCleanAvg.setTrue();
        this.showCleanAhSalesPerDay.setTrue();
        this.showNetworthValue.setTrue();
        this.showEstimatedPrice.setTrue();
        this.showBazaarInstaSell.setTrue();
        this.showBazaarInstaBuy.setTrue();
        this.showDungeonizationPrice.setTrue();
        this.showNpcSell.setTrue();
        this.showChocolateUpgradeHighlight.setTrue();
        this.enableWardrobeKeybinds.setFalse();
        this.showItemTimestamp.setFalse();
        this.showItemAgeKeybind.reset();
        this.toggleMouseLockKeybind.reset();
        this.refreshSettingsPage();
        super.reset();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f3) {
        Object object;
        C02584_YO<?, ?>[] c02584_YOArray;
        C04238_alp c04238_alp;
        Object object2;
        C04238_alp c04238_alp2;
        C02585_YP c02585_YP = new C02585_YP(this, f3);
        C02587_YR c02587_YR = c02585_YP.a(C02580_YK.NONE);
        C02587_YR c02587_YR2 = c02587_YR.b(C01883_LC.b("Auctions / Bazaar", new Object[0]), C05272_gP.xt);
        c02587_YR2.a(new C04238_alp(C01883_LC.b("Bazaar", new Object[0]), "sba_bazaar", this::refreshSettingsPage).b(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Bazaar Helper", new Object[0]), this.enableBazaarHelper), new C02657_Zi(C01883_LC.b("Bazaar Suggestions", new Object[0]), this.enableBazaarSuggestions), new C02657_Zi(C01883_LC.b("Better Bazaar And Auctions Search", new Object[0]), this.betterBzAhSearch).ff("betterBzAhSearch")}), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Show Item Price Info", new Object[0]), this.showItemPriceInfo, this.refreshSettings), "sba_item_price", this::refreshSettingsPage).b(this.showItemPriceInfo.isTrue(), new C02654_Zf<C06439_K.N07880_a>(C01883_LC.b("Show Stack Price For Items", new Object[0]), this.itemStackPriceMode, C06439_K.N07880_a.values(), n07880_a -> {
            if (this.itemStackPriceMode != n07880_a) {
                this.itemStackPriceMode = n07880_a;
                this.refreshSettingsPage();
            }
        }), new C04238_alp(C01883_LC.b("Customize Shown Prices", new Object[0]), "sba_item_price_toggles", this::refreshSettingsPage).b(new C02657_Zi(C01883_LC.b("Current Lowest BIN", new Object[0]), this.showCurrentLowestBin), new C02657_Zi(C01883_LC.b("Lowest BIN Average", new Object[0]), this.showLowestBinAvg), new C02657_Zi(C01883_LC.b("AH Average", new Object[0]), this.showAhAvg), new C02657_Zi(C01883_LC.b("Clean Lowest BIN Average", new Object[0]), this.showCleanLowestBin), new C02657_Zi(C01883_LC.b("AH Clean Average", new Object[0]), this.showAhCleanAvg), new C02657_Zi(C01883_LC.b("AH Sales", new Object[0]), this.showAhSalesPerDay), new C02657_Zi(C01883_LC.b("Clean AH Sales", new Object[0]), this.showCleanAhSalesPerDay), new C02657_Zi(C01883_LC.b("Networth Value", new Object[0]), this.showNetworthValue), new C02657_Zi(C01883_LC.b("Estimated Price", new Object[0]), this.showEstimatedPrice), new C02657_Zi(C01883_LC.b("Bazaar Insta-Sell", new Object[0]), this.showBazaarInstaSell), new C02657_Zi(C01883_LC.b("Bazaar Insta-Buy", new Object[0]), this.showBazaarInstaBuy), new C02657_Zi(C01883_LC.b("Dungenization Price", new Object[0]), this.showDungeonizationPrice), new C02657_Zi(C01883_LC.b("NPC Sell Price", new Object[0]), this.showNpcSell))).b(this.showItemPriceInfo.isTrue() && this.itemStackPriceMode == C06439_K.N07880_a.KEYBIND, new C02665_Zq(C01883_LC.b("Show Stack Price - Keybind", new Object[0]), this.showItemStackPrice))).a(this.a(C04053_aiP.AUCTIONS_BAZZAR));
        C02584_YO<?, ?>[] c02584_YOArray2 = this.a(C04053_aiP.AUCTIONS_BAZZAR_OTHER);
        if (c02584_YOArray2.length > 0) {
            c02587_YR2.a(new C02584_YO[]{new C04238_alp(C01883_LC.b("Other", new Object[0]), (MutableBoolean)null, null).b(c02584_YOArray2)});
        }
        C02587_YR c02587_YR3 = c02587_YR.b(C01883_LC.b("Combat", new Object[0]), C05272_gP.xu);
        c02587_YR3.a(new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Show Sword Kills", new Object[0]), this.showSwordKills, this.refreshSettings), "sba_combat_swordkills", this::refreshSettingsPage).b(this.showSwordKills.isTrue(), new C02658_Zj(C01883_LC.b("Show Sword Kills - Color", new Object[0]), this.showSwordKillsColor, c02489_WZ -> {
            this.showSwordKillsColor = c02489_WZ;
        })), new C04238_alp(C01883_LC.b("Skeleton Helmet", new Object[0]), "sba_combat_skeleton_helmet", this::refreshSettingsPage).b(new C02657_Zi(C01883_LC.b("Hide Skeleton Helmet Bones", new Object[0]), this.hideBones), new C02657_Zi(C01883_LC.b("Skeleton Helmet Bones Bar", new Object[0]), this.skeletonHelmetBar)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Ferocity Indicator", new Object[0]), this.enableFerocityIndicator, this.refreshSettings), "sba_combat_ferocity", this::refreshSettingsPage).b(this.enableFerocityIndicator.isTrue(), new C02657_Zi(C01883_LC.b("Ferocity Number For Endermen", new Object[0]), this.enableFerocityEnderman), new C02657_Zi(C01883_LC.b("Show Decimal Points For Ferocity", new Object[0]), this.enableFerocityDecimal), new C02657_Zi(C01883_LC.b("Show Ferocity Hit Boost", new Object[0]), this.enableFerocityDamageBoost)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Format Damage", new Object[0]), this.formatDamage, this.refreshSettings), "sba_combat_dmgformat", this::refreshSettingsPage).b(this.formatDamage.isTrue(), new C02654_Zf<N05215_a>(C01883_LC.b("Damage Format", new Object[0]), this.damageFormat, N05215_a.supportedValues(), n05215_a -> {
            this.damageFormat = n05215_a;
        }, n05215_a -> ((N05215_a)n05215_a).name)), new C04238_alp(C01883_LC.b("Toxic Arrow Poison", new Object[0]), "sba_combat_toxicarrowpoison", this::refreshSettingsPage).b(new C02657_Zi(C01883_LC.b("Turn Bow Green When Using Toxic Arrow Poison", new Object[0]), this.turnBowGreenToxicArrowPoison), new C02657_Zi(C01883_LC.b("Toxic Arrow Poison HUD Element", new Object[0]), this.toxicArrowPoisonHud)).b(this.toxicArrowPoisonHud.isTrue(), new C02654_Zf<C06546_ax.N08040_a>(C01883_LC.b("Toxic Arrow Poison HUD Render Mode", new Object[0]), this.toxicArrowPoisonMode, C06546_ax.N08040_a.values(), n08040_a -> {
            this.toxicArrowPoisonMode = n08040_a;
        }, C06546_ax.N08040_a::getPrettyName)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Invincibility HUD", new Object[0]), this.invinciblilityHud, mutableBoolean -> this.refreshSettingsPage()), "sba_combat_invincibilityhud", this::refreshSettingsPage).b(this.invinciblilityHud.isTrue(), new C02657_Zi(C01883_LC.b("Hide Ready Abilities", new Object[0]), this.invinciblilityHudHideWhenReady), new C02657_Zi(C01883_LC.b("Show Phoenix Pet Only When Equipped", new Object[0]), this.invinciblilityHudPheonixPetOnlyWhenEquipped))).a(this.a(C04053_aiP.COMBAT)).a(new C02584_YO[]{new C04238_alp(C01883_LC.b("Other", new Object[0]), (MutableBoolean)null, null).b(new C02657_Zi(C01883_LC.b("Stop Bow Charge From Resetting", new Object[0]), this.stopBowChargeReset), new C02657_Zi(C01883_LC.b("Hide Non Crits", new Object[0]), this.hideNonCrits), !C05125_db.getInstance().fr().is1_14AndUp() ? new C02657_Zi(C01883_LC.b("Disable Enderman Teleportation", new Object[0]), this.enableDisableEndermanTeleportation).ff("enableDisableEndermanTeleportation") : null, new C02657_Zi(C01883_LC.b("Toxic Rain Slime Highlight", new Object[0]), this.toxicRainSlimeRecolor)).b(this.a(C04053_aiP.COMBAT_OTHER))});
        C02587_YR c02587_YR4 = c02587_YR.b(C01883_LC.b("Dungeons", new Object[0]), C05272_gP.xw);
        c02587_YR4.a(new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Real Livid Tracker", new Object[0]), this.realLividTracker, this.refreshSettings), "sba_dungeons_livid", this::refreshSettingsPage).b(this.realLividTracker.isTrue(), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Custom Color", new Object[0]), this.lividTrackerOverwriteColor, this.refreshSettings), "sba_dungeons_livid_customcolor", this::refreshSettingsPage).b(this.lividTrackerOverwriteColor.isTrue(), new C02659_Zk(C01883_LC.b("Real Livid Tracker - Custom Color - Color", new Object[0]), this.lividTrackerOverwriteColorColor)), new C02657_Zi(C01883_LC.b("Livid Health Display", new Object[0]), this.lividHealthDisplay), new C02657_Zi(C01883_LC.b("Livid Health Display - Only In Boss Room", new Object[0]), this.lividHealthDisplayOnlyInBossRoom)), new C04238_alp(C01883_LC.b("Party Utilities", new Object[0]), "sba_dungeons_party", this::refreshSettingsPage).b(new C04238_alp(C01883_LC.b("Reparty", new Object[0]), "sba_dungeons_party_reparty", this::refreshSettingsPage).b(new C02665_Zq(C01883_LC.b("Reparty Keybind", new Object[0]), this.repartyKeybinding), new C02657_Zi(C01883_LC.b("Auto Accept Reparty Invites", new Object[0]), this.autoAcceptRepartyInvites)), new C02657_Zi(C01883_LC.b("Party Member Stats", new Object[0]), this.dungeonPartyMembersStats), new C02657_Zi(C01883_LC.b("Party Finder Info", new Object[0]), this.partyFinderInfo, this.refreshSettings), new C02657_Zi(C01883_LC.b("Party Player Count", new Object[0]), this.partyShowPlayers)), new C04238_alp(C01883_LC.b("Teammate Utilities", new Object[0]), "sba_dungeons_team", this::refreshSettingsPage).b(C05125_db.getInstance().fr() == C02749_aBT.v1_8, new C02657_Zi(C01883_LC.b("Glowing Dungeon Teammates", new Object[0]), this.glowingDungeonTeammates)).b(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Critical Dungeon Teammates", new Object[0]), this.criticalDungeonTeammates), new C02657_Zi(C01883_LC.b("Teammate Name Highlight", new Object[0]), this.dungeonTeamNameHighlight).ff("dungeonTeamNameHighlight")}), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Show Item Dungeon Floor", new Object[0]), this.showItemDungeonFloor, this.refreshSettings), "sba_dungeons_itemdngfloor", this::refreshSettingsPage).b(this.showItemDungeonFloor.isTrue(), new C02658_Zj(C01883_LC.b("Show Item Dungeon Floor - Color", new Object[0]), this.showItemDungeonFloorColor, c02489_WZ -> {
            this.showItemDungeonFloorColor = c02489_WZ;
        })), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Highlight Trash Dungeon Items in Trade Menus", new Object[0]), this.highlightTrashDungeonsLootInTrade, this.refreshSettings), "sba_dungeons_trashitems", this::refreshSettingsPage).b(this.highlightTrashDungeonsLootInTrade.isTrue(), new C02584_YO[]{new C02659_Zk(C01883_LC.b("Highlight Trash Dunegeon Items Color", new Object[0]), this.highlightTrashDungeonsLootColor).aoL().ff("highlightTrashDungeonsLootColor")}), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Healing Circle Overlay", new Object[0]), this.healingCircleOverlay, this.refreshSettings), "sba_dungeons_healingcircle", this::refreshSettingsPage).b(this.healingCircleOverlay.isTrue(), new C02659_Zk(C01883_LC.b("Healing Circle Overlay - Color", new Object[0]), this.healingCircleOverlayColor).aoL()), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Milestone Display", new Object[0]), this.showDungeonMilestoneDisplay, this.refreshSettings), "sba_dungeons_milestone", this::refreshSettingsPage).b(this.showDungeonMilestoneDisplay.isTrue(), new C02659_Zk(C01883_LC.b("Milestone Color", new Object[0]), this.dungeonMilestoneColor), new C02659_Zk(C01883_LC.b("Milestone Value Color", new Object[0]), this.dungeonMilestoneValueColor).aoL()), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Blessing Display", new Object[0]), this.enableDungeonBlessingDisplay, this.refreshSettings), "sba_dungeons_blessings", this::refreshSettingsPage).b(this.enableDungeonBlessingDisplay.isTrue(), new C04238_alp(C01883_LC.b("General", new Object[0]), (MutableBoolean)null, null).b(new C02657_Zi(C01883_LC.b("Show Title", new Object[0]), this.showBlessingDisplayTitle, this.refreshSettings), new C02657_Zi(C01883_LC.b("Show Levels As Roman Numerals", new Object[0]), this.showBlessingLevelsRoman)), new C04238_alp(C01883_LC.b("Colors", new Object[0]), (MutableBoolean)null, null).b(this.showBlessingDisplayTitle.isTrue(), new C02658_Zj(C01883_LC.b("Title", new Object[0]), this.blessingDisplayTitleColor, c02489_WZ -> {
            this.blessingDisplayTitleColor = c02489_WZ;
        })).b(new C02658_Zj(C01883_LC.b("Blessing Name", new Object[0]), this.blessingNameColor, c02489_WZ -> {
            this.blessingNameColor = c02489_WZ;
        }), new C02658_Zj(C01883_LC.b("Blessing Level", new Object[0]), this.blessingLevelColor, c02489_WZ -> {
            this.blessingLevelColor = c02489_WZ;
        })), new C04238_alp(C01883_LC.b("Enabled Blessings", new Object[0]), (MutableBoolean)null, null).a(this.enableDungeonBlessingDisplay.isTrue(), "", new C01565_FC(this, f3 - (float)(C05125_db.getInstance().fu().hl() == C05657_nd.CENTER ? 20 : 16), new ArrayList<C04484_aqW>(this.blessingDisplay.aXK().values()), null, null))), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Collected Essences Display", new Object[0]), this.showDungeonCollectedEssencesDisplay, this.refreshSettings), "sba_dungeons_essences", this::refreshSettingsPage).b(this.showDungeonCollectedEssencesDisplay.isTrue(), new C02659_Zk(C01883_LC.b("Collected Essences Display - Color", new Object[0]), this.collectedEssencesDisplayColor)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Death Counter", new Object[0]), this.showDungeonDeathCounter, this.refreshSettings), "sba_dungeons_deaths", this::refreshSettingsPage).b(this.showDungeonDeathCounter.isTrue(), new C02659_Zk(C01883_LC.b("Dungeon Death Counter - Color", new Object[0]), this.dungeonDeathCounterColor)), c04238_alp2 = new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Block Colors", new Object[0]), this.dungeonBlockColors, mutableBoolean -> {
            if (C04617_asx.isInDungeon()) {
                C05125_db.minecraft.Vh();
            }
            this.refreshSettingsPage();
        }), "sba_dungeons_blockcolors", this::refreshSettingsPage).b(this.dungeonBlockColors.isTrue(), new C04238_alp(C01883_LC.b("Block Colors - Blocks", new Object[0]), (MutableBoolean)null, null).b(new C02659_Zk(C01883_LC.b("Cracked Stone Bricks", new Object[0]), this.cracakedStoneBrickColor).aoL(), new C02659_Zk(C01883_LC.b("Chests", new Object[0]), this.chestColor).aoL(), new C02659_Zk(C01883_LC.b("Trapped Chests", new Object[0]), this.trappedChestColor).aoL(), new C02659_Zk(C01883_LC.b("Bats", new Object[0]), this.batColor).aoL(), new C02659_Zk(C01883_LC.b("Tripwires", new Object[0]), this.tripwireColor).aoL(), new C02659_Zk(C01883_LC.b("Dispensers", new Object[0]), this.dispenserColor).aoL())), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Timers", new Object[0]), this.enableDungeonTimers, this.refreshSettings), "sba_dungeons_timers", this::refreshSettingsPage).b(this.enableDungeonTimers.isTrue(), new C02657_Zi(C01883_LC.b("Notify When New Best", new Object[0]), this.dungeonTimersNewBestMessage), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Show Timer Stats", new Object[0]), this.dungeonTimersShowStats, this.refreshSettings), "sba_dungeons_timers_stats", this::refreshSettingsPage).b(this.dungeonTimersShowStats.isTrue(), new C02654_Zf<C04153_akJ>(C01883_LC.b("Select Timer", new Object[0]), this.selectedTimer, C04153_akJ.values(), c04153_akJ -> {
            if (this.selectedTimer != c04153_akJ) {
                this.selectedTimer = c04153_akJ;
            }
        }, c04153_akJ -> {
            String string = "";
            if (c04153_akJ.name().startsWith("F")) {
                string = c04153_akJ.name().split("_")[0] + " ";
            }
            return string + c04153_akJ.getName();
        }))), new C04238_alp(C01883_LC.b("Score Calculator", new Object[0]), "sba_dungeons_calcs", this::refreshSettingsPage).b(new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Score Calculator HUD", new Object[0]), C01883_LC.b("Estimates what your final dungeon score will be. Note that this feature does not guarantee the score it predicts.", new Object[0]), this.enableDungeonScoreCalculator, this.refreshSettings), "sba_dungeons_calcs_score", this::refreshSettingsPage).b(this.enableDungeonScoreCalculator.isTrue(), new C02659_Zk(C01883_LC.b("Color", new Object[0]), this.dungeonScoreCalculatorColor), new C02654_Zf<C04473_aqL.N05674_b>(C01883_LC.b("Display Mode", new Object[0]), this.scoreCalculatorRenderMode, C04473_aqL.N05674_b.values(), n05674_b -> {
            if (this.scoreCalculatorRenderMode != n05674_b) {
                this.scoreCalculatorRenderMode = n05674_b;
            }
        })), new C02657_Zi(C01883_LC.b("270 Score Alert", new Object[0]), this.send270ScoreAlert), new C02657_Zi(C01883_LC.b("300 Score Alert", new Object[0]), this.send300ScoreAlert), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Send 270 Score Chat Message", new Object[0]), this.send270ScoreChat, this.refreshSettings), "sba_dungeons_timers_stats", this::refreshSettingsPage).b(this.send270ScoreChat.isTrue(), new C02667_Zs(C01883_LC.b("270 Message", new Object[0]), this.send270ScoreChatMessage, string -> {
            this.send270ScoreChatMessage = string;
        })), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Send 300 Score Chat Message", new Object[0]), this.send300ScoreChat, this.refreshSettings), "sba_dungeons_timers_stats", this::refreshSettingsPage).b(this.send300ScoreChat.isTrue(), new C02667_Zs(C01883_LC.b("Dungeon Score Calculator - 300 Message", new Object[0]), this.send300ScoreChatMessage, string -> {
            this.send300ScoreChatMessage = string;
        }))), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Terminal Waypoints", new Object[0]), this.showTerminalWaypoints, this.refreshSettings), "sba_dungeons_waypoints", this::refreshSettingsPage).b(this.showTerminalWaypoints.isTrue(), new C02659_Zk(C01883_LC.b("Waypoint Color", new Object[0]), this.terminalWaypointsColor)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Blood Camp Assist", new Object[0]), this.enableBloodCampAssist, this.refreshSettings), "sba_dungeons_bca", this::refreshSettingsPage).b(this.enableBloodCampAssist.isTrue(), new C02657_Zi(C01883_LC.b("Draw Ping Box", new Object[0]), this.bloodCampAssistShowPingBox), new C02657_Zi(C01883_LC.b("Draw Line", new Object[0]), this.bloodCampAssistShowLine)), new C04238_alp(C01883_LC.b("Dungeon Floor Utilities", new Object[0]), "sba_dungeons_floors", this::refreshSettingsPage).b(new C04238_alp(C01883_LC.b("M3/F3", new Object[0]), "sba_dungeons_m3f3", this::refreshSettingsPage).b(new C02657_Zi(C01883_LC.b("Guardian HP", new Object[0]), this.showM3GuardianHp), new C02657_Zi(C01883_LC.b("Fire Freeze Timer", new Object[0]), this.showDungeon3FireFreezeTimer)), new C02657_Zi(C01883_LC.b("M4/F4 Spirit Bear Spawn Timer", new Object[0]), this.showDungeon4BearSpawnTimer), new C02657_Zi(C01883_LC.b("Hide Random 'Ender Dragon' / 'Wither' Bossbars In F7/M7", new Object[0]), this.disableRandomBossbarsF7), this.m7P5Stuff.G(this::refreshSettingsPage))).a(this.a(C04053_aiP.DUNGEONS)).a(new C02584_YO[]{new C04238_alp(C01883_LC.b("Other", new Object[0]), (MutableBoolean)null, null).b(new C02657_Zi(C01883_LC.b("Disable Mort And Dungeon Boss Messages", new Object[0]), this.disableDungeonsNPCMessages), new C02657_Zi(C01883_LC.b("Show Terminal Completion Counts", new Object[0]), this.showTerminalCompletionCounts), new C02657_Zi(C01883_LC.b("Terracotta Respawn Timer", new Object[0]), this.enableTerracorraRespawnTimer), new C02657_Zi(C01883_LC.b("Watcher Finished Spawning Mobs Alert", new Object[0]), this.showWatcherDoneAlert)).b(this.a(C04053_aiP.DUNGEONS_OTHER))});
        if (this.dungeonBlockColors.isTrue()) {
            c04238_alp2.c(C01883_LC.b("Refresh Colors", new Object[0]), C01883_LC.b("Press to refresh block colors in the game.", new Object[0]), () -> C05125_db.minecraft.Vh());
        }
        C02587_YR c02587_YR5 = c02587_YR.b(C01883_LC.b("Dungeon Map", new Object[0]), C05272_gP.xw);
        this.mapSettings.a(c02587_YR5, this);
        C02587_YR c02587_YR6 = c02587_YR.b(C01883_LC.b("Enchants", new Object[0]), C05272_gP.xx);
        c02587_YR6.a(this.customEnchantColorSettings.D(this::refreshSettingsPage).toArray(new C02584_YO[0]));
        c02587_YR6.a(this.a(C04053_aiP.ENCHANTS));
        c02587_YR6.a(new C02584_YO[]{new C04238_alp(C01883_LC.b("Other", new Object[0]), (MutableBoolean)null, null).b(new C02657_Zi(C01883_LC.b("Replace Roman Numerals", new Object[0]), this.replaceRomanNumerals), new C02657_Zi(C01883_LC.b("Show Item Anvil Uses", new Object[0]), this.showAnvilUses), new C02657_Zi(C01883_LC.b("Hide Grey Enchants", new Object[0]), this.hideGreyEnchants), new C02657_Zi(C01883_LC.b("Organize Long Enchantment Lists", new Object[0]), this.organizeEnchantments)).b(this.a(C04053_aiP.ENCHANTS_OTHER))});
        C02587_YR c02587_YR7 = c02587_YR.b(C01883_LC.b("Events", new Object[0]), C05272_gP.xL);
        C02749_aBT c02749_aBT = C05125_db.getInstance().fr();
        c02587_YR7.a(new C04238_alp(C01883_LC.b("Mythological Ritual", new Object[0]), "sba_events_mythrit", this::refreshSettingsPage).b(c02749_aBT == C02749_aBT.v1_8 || c02749_aBT == C02749_aBT.v1_12, new C02657_Zi(C01883_LC.b("Red Particles", new Object[0]), this.mythologicalRitualRedParticles)).b(new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Show Waypoints", new Object[0]), C01883_LC.b("Will only show up when Diana is elected", new Object[0]), this.mythologicalRitualShowWaypoints, this.refreshSettings), "sba_events_mythritwp", this::refreshSettingsPage).b(this.mythologicalRitualShowWaypoints.isTrue(), new C02657_Zi(C01883_LC.b("Sync Inquisitor Waypoints Through BLC Party", new Object[0]), this.locationShareShareInquisitors, this.refreshSettings)).b(this.mythologicalRitualShowWaypoints.isTrue() && this.locationShareShareInquisitors.isTrue(), new C02657_Zi(C01883_LC.b("Alert When An Inquisitor Is Synced Through BLC Party", new Object[0]), this.locationShareAlertOnInquis)), new C02657_Zi(C01883_LC.b("Show Guess", new Object[0]), this.mythologicalRitualShowGuess, this.refreshSettings)).b(this.mythologicalRitualShowGuess.isTrue(), new C02665_Zq("Warp To Nearest Warp To Guess", this.mythologicalRitualGuessWarp)).b(new C02657_Zi(C01883_LC.b("Announce Mythos Loot", new Object[0]), this.mythologicalRitualAnnounceMythosLoot), new C02657_Zi(C01883_LC.b("Show Burrow In Chat", new Object[0]), C01883_LC.b("Will only show up when Diana is elected", new Object[0]), this.mythologicalRitualShowBurrowInChat), new C02657_Zi(C01883_LC.b("Ping Nearby Particles", new Object[0]), C01883_LC.b("Will only show up when Diana is elected", new Object[0]), this.mythologicalRitualPingNearbyParticles), new C02657_Zi(C01883_LC.b("Show Gaia Construct's Shield", new Object[0]), this.mythologicalRitualGiaShield), new C02661_Zm(C01883_LC.b("Sound Volume", new Object[0]), (c01764_Iq, f2) -> this.mythologicalRitualSoundVolume.setValue(f2 - 20.0f), this.mythologicalRitualSoundVolume.floatValue() + 20.0f, 1.0f, 50.0f, 1.0f)), new C04238_alp(C01883_LC.b("Jerry Mayor", new Object[0]), "sba_events_jerry", this::refreshSettingsPage).b(new C02657_Zi(C01883_LC.b("Jerry Spawn Alert", new Object[0]), this.jerrySpawnAlert), new C02657_Zi(C01883_LC.b("Jerry Spawn Tracker", new Object[0]), C01883_LC.b("Will only show up when Jerry is elected", new Object[0]), this.jerrySpawnTracker), new C02657_Zi(C01883_LC.b("Jerry Spawn Cooldown", new Object[0]), C01883_LC.b("Will only show up when Jerry is elected", new Object[0]), this.jerrySpawnCooldown))).a(this.a(C04053_aiP.EVENTS)).a(new C02584_YO[]{new C04238_alp(C01883_LC.b("Other", new Object[0]), (MutableBoolean)null, null).b(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Show Best Chocolate Factory Upgrade", new Object[0]), C01883_LC.b("Shows a green highlight on the most optimal Chocolate Factory upgrade in the menu", new Object[0]), this.showChocolateUpgradeHighlight)}).b(this.a(C04053_aiP.EVENTS_OTHER))});
        C02587_YR c02587_YR8 = c02587_YR.b(C01883_LC.b("Fairy Souls", new Object[0]), C05272_gP.xz);
        C04238_alp c04238_alp3 = new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Fairy Soul Waypoints", new Object[0]), this.findFairySouls, this.refreshSettings), "sba_fairysouls_wp", this::refreshSettingsPage).b(this.findFairySouls.isTrue(), new C02657_Zi(C01883_LC.b("Render Waypoint Beam", new Object[0]), this.renderFairySoulBeam), new C02659_Zk(C01883_LC.b("Waypoint Color", new Object[0]), this.fairySoulWaypointColor).aoL(), new C02665_Zq(C01883_LC.b("Toggle Waypoints Keybind", new Object[0]), this.fairySoulWaypointKeybinding)).b(this.findFairySouls.isTrue(), C01883_LC.b("Reset Obtained Fairy Souls", new Object[0]), () -> {
            C05823_qk c05823_qk = new C05823_qk(C01883_LC.b("Reset Fairy Souls", new Object[0]), C01883_LC.b("Are you sure you want to reset all your obtained fairy soul waypoints for the profile {0}?", bhB.getProfileName()), C01883_LC.b("Yes", new Object[0]), C01883_LC.b("No", new Object[0]), bl -> {
                if (!bl.booleanValue()) {
                    return;
                }
                this.fairySoulWaypoints.aTQ();
                this.fairySoulWaypoints.save();
            });
            C05125_db.getInstance().fI().a((C06223_yM)c05823_qk, true);
        });
        c02587_YR8.a((C02584_YO<?, ?>)c04238_alp3);
        for (C04617_asx object32 : this.fairySoulWaypoints.aTR().keySet()) {
            object2 = () -> {
                this.fairySoulWaypoints.e(object32);
                this.fairySoulWaypoints.save();
                this.refreshSettingsPage();
            };
            c04238_alp3.c(C01883_LC.b("Reset Obtained Fairy Souls in {0}", object32.getScoreboardName()), (C01343_At.N02094_a)object2);
        }
        C02587_YR c02587_YR9 = c02587_YR.b(C01883_LC.b("Fishing", new Object[0]), C05272_gP.xA);
        c02587_YR9.a(new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Fishing Utilities", new Object[0]), this.fishingUtilitiesDisplay.aUf(), this.refreshSettings), "sba_fishing_utils", this::refreshSettingsPage).b(this.fishingUtilitiesDisplay.aUf().isTrue(), new C02668_Zt(C01883_LC.b("Background", new Object[0]), this.fishingUtilitiesDisplay.getGraphicModeSettings().jg()), new C02668_Zt(C01883_LC.b("Border", new Object[0]), this.fishingUtilitiesDisplay.getGraphicModeSettings().jh())), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Bait List", new Object[0]), this.enableBaitList, mutableBoolean -> {
            this.refreshSettingsPage();
            if (this.enableBaitList.isTrue()) {
                bhx.aEp();
            }
        }), "sba_fishing_baitlist", this::refreshSettingsPage).b(this.enableBaitList.isTrue(), new C02659_Zk(C01883_LC.b("Color", new Object[0]), this.baitListColor)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Show Expertise Kills", new Object[0]), this.showExpertiseKills, this.refreshSettings), "sba_fishing_expertisekc", this::refreshSettingsPage).b(this.showExpertiseKills.isTrue(), new C02658_Zj(C01883_LC.b("Show Expertise Kills - Color", new Object[0]), this.showExpertiseKillsColor, c02489_WZ -> {
            this.showExpertiseKillsColor = c02489_WZ;
        })), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Enable Fish Tracker", new Object[0]), C01883_LC.b("Attempts to track the fish movement and notify you when a fish is on your hook.", new Object[0]), this.enableFishTracker, this.refreshSettings), "sba_fishing_tracker", this::refreshSettingsPage).b(this.enableFishTracker.isTrue(), new C02657_Zi(C01883_LC.b("Play Sounds", new Object[0]), this.playFishNotificationSound), new C02654_Zf<C06451_b>(C01883_LC.b("Marker Type", new Object[0]), this.fishTrackerMarker, C06451_b.values(), c06451_b -> {
            this.fishTrackerMarker = c06451_b;
        }, C06451_b::getName)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Hide Players Near Fishing Bobber", new Object[0]), this.hidePlayersNearFishingBob, this.refreshSettings).ff("hidePlayersNearFishingBob"), "sba_fishing_hidenearbob", this::refreshSettingsPage).b(this.hidePlayersNearFishingBob.isTrue(), new C02584_YO[]{new C02661_Zm(C01883_LC.b("Hide Players Near Fishing Bobber Radius", new Object[0]), this.hidePlayersNearFishingBobRadius, 1.0f, 10.0f, 1.0f).ff("hidePlayersNearFishingBobRadius")}), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Rod Cast Timer", new Object[0]), this.enableFishBobTimer, this.refreshSettings).ff("enableFishBobTimer"), "sba_fishing_bobtimer", this::refreshSettingsPage).b(this.enableFishBobTimer.isTrue(), new C02659_Zk(C01883_LC.b("Timer Color", new Object[0]), this.fishBobTimerTextColor), new C02657_Zi(C01883_LC.b("Show Timer On Bob", new Object[0]), this.showFishBobTimerOnBob), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Show Timer HUD", new Object[0]), this.showFishBobTimerHUD, this.refreshSettings), "sba_fishing_bobtimerhud", this::refreshSettingsPage).b(this.showFishBobTimerHUD.isTrue(), new C02657_Zi(C01883_LC.b("Show HUD prefix", new Object[0]), this.showFishBobTimerHudPrefix, mutableBoolean -> this.refreshSettingsPage())).b(this.showFishBobTimerHUD.isTrue() && this.showFishBobTimerHudPrefix.isTrue(), new C02659_Zk(C01883_LC.b("HUD Prefix Color", new Object[0]), this.fishBobPrefixColor)).b(this.showFishBobTimerHUD.isTrue(), new C02659_Zk(C01883_LC.b("HUD Background Color", new Object[0]), this.fishingRodCastTimer.getGraphicModeSettings().jg()).eA(true), new C02659_Zk(C01883_LC.b("HUD Border Color", new Object[0]), this.fishingRodCastTimer.getGraphicModeSettings().jh()).eA(true))), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Chum Bucket Hider", new Object[0]), this.enableChumBucketHider, this.refreshSettings).ff("enableChumBucketHider"), "sba_fishing_chumbucket", this::refreshSettingsPage).b(this.enableChumBucketHider.isTrue(), new C02584_YO[]{new C02657_Zi(C01883_LC.b("Hide Only Chum Bucket Text", new Object[0]), this.enableChumBucketHiderShowBucket).ff("enableChumBucketHiderShowBucket"), new C02657_Zi(C01883_LC.b("Show Chum Bucket When Looking At It", new Object[0]), this.enableChumBucketHiderShowWhenLooking).ff("enableChumBucketHiderShowBucket")})).a(this.a(C04053_aiP.FISHING)).a(new C02584_YO[]{new C04238_alp(C01883_LC.b("Other", new Object[0]), (MutableBoolean)null, null).b(new C02657_Zi(C01883_LC.b("Fishing Sound Indicator", new Object[0]), this.fishingSoundIndicator), new C02657_Zi(C01883_LC.b("Legendary Sea Creature Warning", new Object[0]), this.legendarySeaCreatureWarning), new C02657_Zi(C01883_LC.b("Hide Fishing Rods", new Object[0]), C01883_LC.b("Hide other players' fishing bobbers and lines when you are fishing", new Object[0]), this.hideFishingRods)).b(this.a(C04053_aiP.FISHING_OTHER))});
        C02587_YR c02587_YR10 = c02587_YR.b(C01883_LC.b("HUD", new Object[0]), C05272_gP.xB);
        c02587_YR10.a(this.a(C04053_aiP.HUD_START));
        c02587_YR10.a(new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Fancy Warp Menu", new Object[0]), this.fancyWarpMenu, this.refreshSettingsPageCallback()), "sba_hud_fancywarp", this::refreshSettingsPage).b(this.fancyWarpMenu.isTrue(), new C02657_Zi(C01883_LC.b("Fancy Warp Menu - Warp Twice", new Object[0]), this.fancyWarpMenuDoubleWarp)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Dark Auction Timer", new Object[0]), this.showDarkAuctionTimer, this.refreshSettingsPageCallback()), "sba_hud_darkauction", this::refreshSettingsPage).b(this.showDarkAuctionTimer.isTrue(), new C02657_Zi(C01883_LC.b("Dark Auction Timer in Other Games", new Object[0]), this.showDarkAuctionTimerInOtherGames), new C02659_Zk(C01883_LC.b("Dark Auction Timer - Color", new Object[0]), this.darkAuctionTimerColor)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Farming Contest Timer", new Object[0]), this.showJacobContestTimer, this.refreshSettingsPageCallback()), "sba_hud_farmingcontest", this::refreshSettingsPage).b(this.showJacobContestTimer.isTrue(), new C02657_Zi(C01883_LC.b("Jacob's Farming Contest Timer in Other Games", new Object[0]), this.showJacobContestTimerInOtherGames), new C02659_Zk(C01883_LC.b("Jacob's Farming Contest - Color", new Object[0]), this.jacobsContestTimerColor)), new C04238_alp(C01883_LC.b("Status Bars", new Object[0]), "sba_hud_bars", this::refreshSettingsPage).b(new C02657_Zi(C01883_LC.b("Hide Food & Armor Bar", new Object[0]), this.hideFoodAndArmorBars), new C02657_Zi(C01883_LC.b("Hide Vanilla Health Bar", new Object[0]), this.hideVanillaHealthBar), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Mana Bar", new Object[0]), this.showManaBar, this.refreshSettingsPageCallback()), "sba_hud_bars_mana", this::refreshSettingsPage).b(this.showManaBar.isTrue(), new C02658_Zj(C01883_LC.b("Bar Color", new Object[0]), this.manaBarColor, c02489_WZ -> {
            this.manaBarColor = c02489_WZ;
        })), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Mana Number", new Object[0]), this.showManaText, this.refreshSettingsPageCallback()), "sba_hud_bars_mananumber", this::refreshSettingsPage).b(this.showManaText.isTrue(), new C02658_Zj(C01883_LC.b("Number Color", new Object[0]), this.manaTextBarColor, c02489_WZ -> {
            this.manaTextBarColor = c02489_WZ;
        })), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Health Bar", new Object[0]), this.showHealthBar, this.refreshSettingsPageCallback()), "sba_hud_bars_health", this::refreshSettingsPage).b(this.showHealthBar.isTrue(), new C02658_Zj(C01883_LC.b("Bar Color", new Object[0]), this.healthBarColor, c02489_WZ -> {
            this.healthBarColor = c02489_WZ;
        }), new C02657_Zi(C01883_LC.b("Change Health Bar Color for Wither & Poison", new Object[0]), this.changeBarColorForPotions), new C02657_Zi(C01883_LC.b("Change Health Bar Color for Absorption", new Object[0]), this.changeBarColorForAbsorption)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Health Number", new Object[0]), this.showHealthText, this.refreshSettingsPageCallback()), "sba_hud_bars_healthnumber", this::refreshSettingsPage).b(this.showHealthText.isTrue(), new C02658_Zj(C01883_LC.b("Number Color", new Object[0]), this.healthTextBarColor, c02489_WZ -> {
            this.healthTextBarColor = c02489_WZ;
        })), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Defence Number", new Object[0]), this.showDefenceText, this.refreshSettingsPageCallback()), "sba_hud_bars_defence", this::refreshSettingsPage).b(this.showDefenceText.isTrue(), new C02658_Zj(C01883_LC.b("Number Color", new Object[0]), this.defenceTextBarColor, c02489_WZ -> {
            this.defenceTextBarColor = c02489_WZ;
        })), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Defence Percentage", new Object[0]), this.showDefencePercentage, this.refreshSettingsPageCallback()), "sba_hud_bars_defencepct", this::refreshSettingsPage).b(this.showDefencePercentage.isTrue(), new C02658_Zj(C01883_LC.b("Percentage Color", new Object[0]), this.defencePercentageBarColor, c02489_WZ -> {
            this.defencePercentageBarColor = c02489_WZ;
        })), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Show Health Updates", new Object[0]), this.showHealthUpdates, this.refreshSettingsPageCallback()), "sba_hud_bars_healthupdate", this::refreshSettingsPage).b(this.showHealthUpdates.isTrue(), new C02658_Zj(C01883_LC.b("Health Update Color", new Object[0]), this.healthUpdatesBarColor, c02489_WZ -> {
            this.healthUpdatesBarColor = c02489_WZ;
        })), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Speed Percentage", new Object[0]), this.showSpeedPercentage, this.refreshSettingsPageCallback()), "sba_hud_bars_speed", this::refreshSettingsPage).b(this.showSpeedPercentage.isTrue(), new C02658_Zj(C01883_LC.b("Percentage Color", new Object[0]), this.speedPercentageBarColor, c02489_WZ -> {
            this.speedPercentageBarColor = c02489_WZ;
        }))), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Booster Cookie Timer", new Object[0]), this.showBoosterCookieTimer, this.refreshSettingsPageCallback()), "sba_hud_boostercookie", this::refreshSettingsPage).b(this.showBoosterCookieTimer.isTrue(), new C02657_Zi(C01883_LC.b("Booster Cookie Timer - Minimal Time", new Object[0]), this.boosterCookieTimeLimit, this.refreshSettingsPageCallback())).b(this.showBoosterCookieTimer.isTrue() && this.boosterCookieTimeLimit.isTrue(), new C02661_Zm(C01883_LC.b("Booster Cookie Timer - Hours Left To Show Timer", new Object[0]), (c01764_Iq, f2) -> this.hoursLeftToShowCookieTimer.setValue((int)f2), this.hoursLeftToShowCookieTimer.floatValue(), 1.0f, 336.0f, 1.0f)).b(this.showBoosterCookieTimer.isTrue(), new C02659_Zk(C01883_LC.b("Booster Cookie Timer - Color", new Object[0]), this.boosterCookieTimerColor)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Pet Display", new Object[0]), this.enablePetDisplay, mutableBoolean -> this.refreshSettingsPage()), "sba_hud_petdisplay", this::refreshSettingsPage).b(this.enablePetDisplay.isTrue(), new C02654_Zf<C06523_aa.N08008_a>(C01883_LC.b("Pet Display Type", new Object[0]), this.petDisplayType, C06523_aa.N08008_a.values(), n08008_a -> {
            this.petDisplayType = n08008_a;
        }, C06523_aa.N08008_a::getDisplayName)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Show Power Orb Status", new Object[0]), this.showPowerOrbStatus, this.refreshSettings), "sba_hud_powerorb", this::refreshSettingsPage).b(this.showPowerOrbStatus.isTrue(), new C02657_Zi(C01883_LC.b("Detailed Mode", new Object[0]), this.powerOrbDetailedMode)), new C04238_alp(C01883_LC.b("Builders Wand / Ruler", new Object[0]), "sba_hud_wandruler", this::refreshSettingsPage).b(new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Builders Wand Overlay", new Object[0]), this.showBuildersWandOverlay), "sba_hud_builderwand", this::refreshSettingsPage).b(this.showBuildersWandOverlay.isTrue(), new C02659_Zk(C01883_LC.b("Overlay Color", new Object[0]), this.showBuildersWandOverlayColor)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Ruler Overlay", new Object[0]), this.showBuildersRulerOverlay), "sba_hud_builderruler", this::refreshSettingsPage).b(this.showBuildersRulerOverlay.isTrue(), new C02584_YO[]{new C02659_Zk(C01883_LC.b("Build Color", new Object[0]), this.showBuildersRulerOverlayColor).ff("showBuildersRulerOverlayColor"), new C02659_Zk(C01883_LC.b("Remove Color", new Object[0]), this.showBuildersRulerOverlayRemoveColor).ff("showBuildersRulerOverlayRemoveColor")})), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Wither Impact Timer", new Object[0]), this.showWitherImpactTimer, this.refreshSettings), "sba_hud_witherimpact", this::refreshSettingsPage).b(this.showWitherImpactTimer.isTrue(), new C02654_Zf<C06520_aH.N08004_a>(C01883_LC.b("Timer Display Mode", new Object[0]), this.witherImpactDisplayMode, C06520_aH.N08004_a.values(), n08004_a -> {
            if (this.witherImpactDisplayMode != n08004_a) {
                this.witherImpactDisplayMode = n08004_a;
            }
        }), new C02657_Zi(C01883_LC.b("Hide When Ready", new Object[0]), this.witherImpactHideWhenReady), new C02657_Zi(C01883_LC.b("Show 1 Decimal Place", new Object[0]), this.witherImpact1Dp)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Prehistoric Egg Blocks Walked", new Object[0]), this.showPrehistoricEggSteps, this.refreshSettingsPageCallback()), "sba_hud_preheggs", this::refreshSettingsPage).b(this.showPrehistoricEggSteps.isTrue(), new C02657_Zi(C01883_LC.b("Rarity Color", new Object[0]), this.prehistoricDynamicColor), new C02659_Zk(C01883_LC.b("Color", new Object[0]), this.prehistoricTextColor)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Bingo Helper", new Object[0]), this.bingoHelper, mutableBoolean -> {
            this.refreshSettings.update((MutableBoolean)mutableBoolean);
            this.bingoMod.aVA();
        }), "sba_hud_bingohelper", this::refreshSettingsPage).b(this.bingoHelper.isTrue(), new C02657_Zi(C01883_LC.b("Show Only In Bingo Profile", new Object[0]), this.bingoHelperShowOnlyInBingo)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Fallen Star Cult Meeting Timer", new Object[0]), this.showFallenStarTimer, this.refreshSettingsPageCallback()), "sba_hud_fallenstar", this::refreshSettingsPage).b(this.showFallenStarTimer.isTrue(), new C02657_Zi(C01883_LC.b("Show Timer In Other Games", new Object[0]), this.showFallenStarTimerInOtherGames), new C02659_Zk(C01883_LC.b("Timer Color", new Object[0]), this.showFallenStarTimerColor)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Potion Overlay", new Object[0]), this.showPotionOverlay, this.refreshSettingsPageCallback()), "sba_hud_potionoverlay", this::refreshSettingsPage).b(this.showPotionOverlay.isTrue(), new C02657_Zi(C01883_LC.b("Show Background", new Object[0]), this.showPotionOverlayBackground), new C02657_Zi(C01883_LC.b("Show As Roman Numerals", new Object[0]), this.potionOverlayRomanNumerals), new C02657_Zi(C01883_LC.b("Show Disabled Potions", new Object[0]), this.potionOverlayShowDisabled)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Show Current Lobby Day", new Object[0]), this.enableLobbyDay, this.refreshSettingsPageCallback()), "sba_hud_lobby_day", this::refreshSettingsPage).b(this.enableLobbyDay.isTrue(), new C02657_Zi(C01883_LC.b("Show Current Lobby Day ONLY when under day 30", new Object[0]), this.lobbyDay.showLobbyDayUnder30)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Essence HUD Element", new Object[0]), this.showEssenceHud, this.refreshSettings), "sba_hud_essence", this::refreshSettingsPage).b(this.showEssenceHud.isTrue(), new C02659_Zk(C01883_LC.b("Text Color", new Object[0]), this.showEssenceHudColor), new C02657_Zi(C01883_LC.b("Show Essence Based On Island", new Object[0]), this.essenceHudIslandSpecific, this.refreshSettings)).b(this.showEssenceHud.isTrue() && this.essenceHudIslandSpecific.isFalse(), new C02657_Zi(C01883_LC.b("Show Wither Essence", new Object[0]), this.showWitherEssenceInHud), new C02657_Zi(C01883_LC.b("Show Spider Essence", new Object[0]), this.showSpiderEssenceInHud), new C02657_Zi(C01883_LC.b("Show Undead Essence", new Object[0]), this.showUndeadEssenceInHud), new C02657_Zi(C01883_LC.b("Show Dragon Essence", new Object[0]), this.showDragonEssenceInHud), new C02657_Zi(C01883_LC.b("Show Gold Essence", new Object[0]), this.showGoldEssenceInHud), new C02657_Zi(C01883_LC.b("Show Diamond Essence", new Object[0]), this.showDiamondEssenceInHud), new C02657_Zi(C01883_LC.b("Show Ice Essence", new Object[0]), this.showIceEssenceInHud), new C02657_Zi(C01883_LC.b("Show Crimson Essence", new Object[0]), this.showCrimsonEssenceInHud))).a(this.a(C04053_aiP.HUD)).a(new C02584_YO[]{new C04238_alp(C01883_LC.b("Other", new Object[0]), (MutableBoolean)null, null).b(new C02657_Zi(C01883_LC.b("Badlion Font", new Object[0]), this.fancyFont), new C02657_Zi(C01883_LC.b("Warning When Potions About To End", new Object[0]), this.warningWhenPotionsEnding), new C02657_Zi(C01883_LC.b("Legion Player Counter", new Object[0]), this.showLegionCounter), new C02657_Zi(C01883_LC.b("Item Pickup Log", new Object[0]), this.itemPickupLog), new C02657_Zi(C01883_LC.b("Show Ticker Charges", new Object[0]), this.showTickerChargesDisplay), new C02657_Zi(C01883_LC.b("Rock Pet Counter", new Object[0]), this.showRockPetCounter), new C02657_Zi(C01883_LC.b("Dolphin Pet Counter", new Object[0]), this.showDolphinPetCounter), new C02657_Zi(C01883_LC.b("Hide Pet Health Bar", new Object[0]), this.hidePetHealthBar)).b(this.a(C04053_aiP.HUD_OTHER))});
        object2 = c02587_YR.b(C01883_LC.b("Items / Inventory", new Object[0]), C05272_gP.xC);
        ((C02587_YR)object2).a(new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Item Search", new Object[0]), C01883_LC.b("Searches for items by name {0}lore: Searches items by lore", "\n"), this.guiSearch, this.refreshSettingsPageCallback()).ff("guiSearch"), "sba_itemsinv_itemsearch", this::refreshSettingsPage).b(this.guiSearch.isTrue(), ((C02659_Zk)new C02659_Zk(C01883_LC.b("Highlight Color", new Object[0]), this.guiSearchColor).ff("guiSearchColor")).aoL()), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Backpack Preview", new Object[0]), C01883_LC.b("Shows the contents in your backpacks.", new Object[0]), this.showBackpackPreview, this.refreshSettingsPageCallback()), "sba_itemsinv_backpackprev", this::refreshSettingsPage).b(this.showBackpackPreview.isTrue(), new C02657_Zi(C01883_LC.b("Show Only By Pressing Shift", new Object[0]), this.showBackpackPreviewShift)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Item Rarity Showcase", new Object[0]), this.itemRarityShowcase, this.refreshSettingsPageCallback()), "sba_itemsinv_itemrarity", this::refreshSettingsPage).b(this.itemRarityShowcase.isTrue(), new C02657_Zi(C01883_LC.b("Rounded Edges", new Object[0]), this.itemRarityShowcaseRounded)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Hotbar Drop Confirmation", new Object[0]), this.dropConfirmation, this.refreshSettingsPageCallback()), "sba_itemsinv_dropconfirm", this::refreshSettingsPage).b(this.dropConfirmation.isTrue(), new C02657_Zi(C01883_LC.b("Activate In Other Games", new Object[0]), this.dropConfirmationInOtherGames)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Inventory Slot Locking", new Object[0]), this.lockInventorySlots, this.refreshSettingsPageCallback()), "sba_itemsinv_slotlock", this::refreshSettingsPage).b(this.lockInventorySlots.isTrue(), new C02665_Zq(C01883_LC.b("Locking Keybind", new Object[0]), this.lockInventorySlotKeybinding)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Inventory Slot Binding", new Object[0]), this.bindInventorySlots, this.refreshSettings), "sba_itemsinv_slotbind", this::refreshSettingsPage).b(this.bindInventorySlots.isTrue(), new C02665_Zq(C01883_LC.b("Binding Keybind (held)", new Object[0]), this.bindInventorySlotKeybinding)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Show Item Base Stat Boost", new Object[0]), this.showBaseStatBoost, this.refreshSettings), "sba_itemsinv_basestatboost", this::refreshSettingsPage).b(this.showBaseStatBoost.isTrue(), new C02658_Zj(C01883_LC.b("Color", new Object[0]), this.showBaseStatBoostColor, c02489_WZ -> {
            this.showBaseStatBoostColor = c02489_WZ;
        }), new C02657_Zi(C01883_LC.b("Color Base Stat Boost By Rarity", new Object[0]), this.showBaseStatBoostColorByRarity)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Show If Item Is Recombobulated", new Object[0]), this.showRarityUpgraded, this.refreshSettingsPageCallback()), "sba_itemsinv_recombob", this::refreshSettingsPage).b(this.showRarityUpgraded.isTrue(), new C02658_Zj(C01883_LC.b("Color", new Object[0]), this.showRarityUpgradedColor, c02489_WZ -> {
            this.showRarityUpgradedColor = c02489_WZ;
        })), new C04238_alp(C01883_LC.b("Gemstone / Power Scroll Buffs", new Object[0]), "sba_itemsinv_gemscrollbuff", this::refreshSettingsPage).b(new C02657_Zi(C01883_LC.b("Show Gemstone Buffs", new Object[0]), this.showGemstoneBuffs, this.refreshSettings), new C02657_Zi(C01883_LC.b("Show Power Scroll Buffs", new Object[0]), this.showPowerScrollBuffs, this.refreshSettings)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Ability Cooldown Timer", new Object[0]), this.showAbilityCooldownTimer, this.refreshSettings), "sba_itemsinv_abilitycooldown", this::refreshSettingsPage).b(this.showAbilityCooldownTimer.isTrue(), new C02657_Zi(C01883_LC.b("Show Item", new Object[0]), this.abilityCooldownItem), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Dynamic Color", new Object[0]), this.abilityCooldownDynamicColor, this.refreshSettings), "sba_itemsinv_abilitycooldown_dynamic_color", this::refreshSettingsPage).b(this.abilityCooldownDynamicColor.isFalse(), new C02659_Zk(C01883_LC.b("Static Timer Color", new Object[0]), this.abilityCooldownColor)), new C02668_Zt(C01883_LC.b("Background", new Object[0]), this.abilityCooldownTimer.getGraphicModeSettings().jg()), new C02668_Zt(C01883_LC.b("Border", new Object[0]), this.abilityCooldownTimer.getGraphicModeSettings().jh()), new C02657_Zi(C01883_LC.b("Hide Cooldown Messages", new Object[0]), this.hideCooldownMessages)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Items/Recipe UI", new Object[0]), this.enableItemsUi), "sba_itemsinv_itemsrecipeui", this::refreshSettingsPage).b(this.enableItemsUi.isTrue(), new C02665_Zq(C01883_LC.b("Toggle Keybind", new Object[0]), this.itemsAndRecipeUiKeybinding), new C02654_Zf<C05637_nJ>(C01883_LC.b("Display Type", new Object[0]), this.itemUiDisplayType, C05637_nJ.values(), c05637_nJ -> {
            if (this.itemUiDisplayType != c05637_nJ) {
                this.itemUiDisplayType = c05637_nJ;
            }
        }, C05637_nJ::getName), new C02657_Zi(C01883_LC.b("Render Item Cosmetics", new Object[0]), this.itemsUiDisplayCosmetics)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Etherwarp Overlay", new Object[0]), this.showEtherwarpOverlay, this.refreshSettingsPageCallback()), "sba_itemsinv_etherwarp", this::refreshSettingsPage).b(this.showEtherwarpOverlay.isTrue(), new C02659_Zk(C01883_LC.b("Allowed Color", new Object[0]), this.etherwarpOverlayAllowed), new C02659_Zk(C01883_LC.b("Denied Color", new Object[0]), this.etherwarpOverlayDenied)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Gyrokinetic Wand Overlay", new Object[0]), this.showGyroOverlay, this.refreshSettingsPageCallback()), "sba_itemsinv_gyrokinwand", this::refreshSettingsPage).b(this.showGyroOverlay.isTrue(), new C02659_Zk(C01883_LC.b("Overlay Color", new Object[0]), this.gyroOverlayColor)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Inventory Buttons", new Object[0]), this.inventoryButtonsEnabled, this.refreshSettingsPageCallback()), "sba_itemsinv_buttons", this::refreshSettingsPage).b(this.inventoryButtonsEnabled.isTrue(), C01883_LC.b("Edit Inventory Buttons", new Object[0]), () -> C05125_db.getInstance().fI().d(new C06501_P(true), true)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Chest Value", new Object[0]), C01883_LC.b("Shows how much all items are worth in the open chest", new Object[0]), this.enableChestWorth, this.refreshSettings), "sba_itemsinv_chestvalue", this::refreshSettingsPage).b(this.enableChestWorth.isTrue(), new C02654_Zf<C04556_arp.N05775_b>(C01883_LC.b("Show Value In What Gui's", new Object[0]), this.enableChestWorthWhere, C04556_arp.N05775_b.values(), n05775_b -> {
            this.enableChestWorthWhere = n05775_b;
        }, C04556_arp.N05775_b::getText))).a(this.a(C04053_aiP.ITEMS_INVENTORY)).a(new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Show Item TimeStamp", new Object[0]), this.showItemTimestamp, this.refreshSettings), "sba_item_timestamp", this::refreshSettingsPage).b(this.showItemTimestamp.isTrue(), new C02665_Zq(C01883_LC.b("Show Item Age", new Object[0]), this.showItemAgeKeybind)), new C04238_alp(C01883_LC.b("Other", new Object[0]), (MutableBoolean)null, null).b(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Storage Overlay", new Object[0]), C01883_LC.b("Custom overlay for the storage menu", new Object[0]), this.customStorageOverlay).ff("customStorageOverlay"), new C02657_Zi(C01883_LC.b("Make Backpack Inventories Colored", new Object[0]), this.makeBackpackInventoriesColored), new C02657_Zi(C01883_LC.b("Show Personal Compactor Preview", new Object[0]), this.showPersonalCompactorPreview), new C02657_Zi(C01883_LC.b("Don't Reset Cursor Between Inventories", new Object[0]), this.dontResetCursorInventory), new C02657_Zi(C01883_LC.b("Choose Crafting Patterns", new Object[0]), this.craftingPatterns), new C02657_Zi(C01883_LC.b("Enhanced Minion Menu", new Object[0]), this.enhancedMinionMenu), new C02657_Zi(C01883_LC.b("Cake Bag Preview", new Object[0]), this.cakeBagPreview), new C02657_Zi(C01883_LC.b("Share Item Info In Chat", new Object[0]), C01883_LC.b("Allows you to type [item] in chat, and other users on BLC can hover over this message to view the name & lore of your currently held item.", new Object[0]), this.shareItemInfo), new C02657_Zi(C01883_LC.b("Block Zapper / Builders Ruler Fatigue Timer", new Object[0]), C01883_LC.b("When its fatigued just go to hub then wait for it to no longer be!", new Object[0]), this.blockZapperBuilderRulerTimer)}).b(C05125_db.getInstance().fr() == C02749_aBT.v1_8, new C02657_Zi(C01883_LC.b("Prevent Selling/Dropping Rare Items", new Object[0]), this.preventDropSellRareItems), new C02657_Zi(C01883_LC.b("Show Glowing Items On Island", new Object[0]), this.showGlowingItemsOnIsland), new C02657_Zi(C01883_LC.b("Glowing Dropped Items", new Object[0]), this.glowingDroppedItems, mutableBoolean -> {
            this.glowingDroppedItems.setValue(mutableBoolean.getValue());
            if (mutableBoolean.getValue().booleanValue() && C02470_WG.aid()) {
                C05823_qk c05823_qk = new C05823_qk(C01883_LC.b("Fast Render Notice", new Object[0]), C01883_LC.b("This feature does not work with fast render enabled.{0}In order to use this feature, disable fast render by going to Options > Video Settings > Performance.", "\n\n"), C01883_LC.b("Okay", new Object[0]), null, null);
                C05125_db.getInstance().fI().a((C06223_yM)c05823_qk, true);
            }
        })).b(this.a(C04053_aiP.ITEMS_INVENTORY_OTHER)));
        C02587_YR c02587_YR11 = c02587_YR.b(C01883_LC.b("Mining", new Object[0]), C05272_gP.xD);
        c02587_YR11.a(new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Crystal Hollows Mouse Lock", new Object[0]), C01883_LC.b("Locks your in-game mouse so that it does not move anymore to make tunnel mining easier in the Crystal Hollows.", new Object[0]), this.mouseLockScatha, this.refreshSettings), "sba_mining_mouse_lock", this::refreshSettingsPage).b(this.mouseLockScatha.isTrue(), new C02665_Zq(C01883_LC.b("Toggle Mouse Lock", new Object[0]), this.toggleMouseLockKeybind), new C02668_Zt(C01883_LC.b("Mouse Lock Warning Text", new Object[0]), C01883_LC.b("Shows a warning if you have mouse lock enabled. This can be moved & resized just like other mods.", new Object[0]), this.mouseLockWarningColor)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Mining Islands Scoreboard", new Object[0]), this.dwarvenMinesScoreboard.aXW(), this.refreshSettingsPageCallback()), "sba_mining_dwarvenMinesScoreboard", this::refreshSettingsPage).b(this.dwarvenMinesScoreboard.aXW().isTrue(), new C02654_Zf<DwarvenMinesScoreboard.DrillDisplayMode>(C01883_LC.b("Drill Fuel Display", new Object[0]), this.dwarvenMinesScoreboard.aXX(), DwarvenMinesScoreboard.DrillDisplayMode.values(), drillDisplayMode -> {
            if (this.aDc().aXX() != drillDisplayMode) {
                this.aDc().b((DwarvenMinesScoreboard.DrillDisplayMode)((Object)((Object)drillDisplayMode)));
            }
        }, DwarvenMinesScoreboard.DrillDisplayMode::getName), new C02654_Zf<DwarvenMinesScoreboard.ProgressDisplayType>(C01883_LC.b("Commission Progress Display", new Object[0]), this.dwarvenMinesScoreboard.aXY(), DwarvenMinesScoreboard.ProgressDisplayType.values(), progressDisplayType -> {
            if (this.aDc().aXY() != progressDisplayType) {
                this.aDc().b((DwarvenMinesScoreboard.ProgressDisplayType)((Object)((Object)progressDisplayType)));
            }
        }, DwarvenMinesScoreboard.ProgressDisplayType::getName), new C02668_Zt(C01883_LC.b("Background", new Object[0]), this.dwarvenMinesScoreboard.getGraphicModeSettings().jg()), new C02668_Zt(C01883_LC.b("Border", new Object[0]), this.dwarvenMinesScoreboard.getGraphicModeSettings().jh()), new C02657_Zi(C01883_LC.b("Show Commissions", new Object[0]), this.dwarvenMinesScoreboard.showCommissions), new C02657_Zi(C01883_LC.b("Show Drill", new Object[0]), this.dwarvenMinesScoreboard.showDrill), new C02657_Zi(C01883_LC.b("Show Forges", new Object[0]), this.dwarvenMinesScoreboard.showForges), new C02657_Zi(C01883_LC.b("Show Event", new Object[0]), this.dwarvenMinesScoreboard.showEvent), new C02657_Zi(C01883_LC.b("Show Powders", new Object[0]), this.dwarvenMinesScoreboard.showPowders)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Minion Buff Crystal Radius Showcase", new Object[0]), this.radiusShowcase, this.refreshSettingsPageCallback()), "sba_mining_radiusShowcase", this::refreshSettingsPage).b(this.radiusShowcase.isTrue(), new C02659_Zk(C01883_LC.b("Color", new Object[0]), this.radiusShowcaseColor).aoL()), new C04238_alp(C01883_LC.b("Waypoints", new Object[0]), "sba_mining_waypoints", this::refreshSettingsPage).b(new C02657_Zi(C01883_LC.b("Dwarven Mines", new Object[0]), this.showDwarvenMinesWaypoints, this.refreshSettings), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Crystal Hollows", new Object[0]), this.showCrystalHollowsWaypoints, this.refreshSettings), "sba_mining_waypoints_ch", this::refreshSettingsPage).b(this.showCrystalHollowsWaypoints.isTrue(), new C02657_Zi(C01883_LC.b("Add Waypoints Automatically", new Object[0]), this.automaticallyAddWaypoints), new C02657_Zi(C01883_LC.b("Show Waypoints On Map", new Object[0]), this.showCrystalHollowsWaypointOnMap), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Gemstone Waypoints", new Object[0]), this.enableGemstoneWaypoints, this.refreshSettings), "sba_mining_waypoints_chgems", this::refreshSettingsPage).b(this.enableGemstoneWaypoints.isTrue(), new C02659_Zk(C01883_LC.b("Waypoint Background Color", new Object[0]), this.gemstonesWaypointBackground), new C02659_Zk(C01883_LC.b("Waypoint Text Color", new Object[0]), this.gemstonesWaypointText))), new C04238_alp(C01883_LC.b("Global Settings", new Object[0]), "sba_mining_waypoints_global", this::refreshSettingsPage).b(this.showCrystalHollowsWaypoints.isTrue() || this.showDwarvenMinesWaypoints.isTrue(), new C02659_Zk(C01883_LC.b("Waypoint Background Color", new Object[0]), this.dwarvenMinesWaypointBackground), new C02659_Zk(C01883_LC.b("Waypoint Text Color", new Object[0]), this.dwarvenMinesWaypointText), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Dynamic Waypoint Color", new Object[0]), this.dwarvenMinesWaypointsDynamicColor, this.refreshSettingsPageCallback()), "sba_mining_waypoints_global_dynamiccolor", this::refreshSettingsPage).b(this.dwarvenMinesWaypointsDynamicColor.isFalse(), new C02659_Zk(C01883_LC.b("Waypoint Distance Color", new Object[0]), this.dwarvenMinesWaypointsDistanceColor)), new C02657_Zi(C01883_LC.b("Waypoint Focus On Aim", new Object[0]), this.dwarvenMinesWaypointsFocusOnAim), new C02665_Zq(C01883_LC.b("Waypoint Toggle Keybind", new Object[0]), this.dwarvenMinesWaypointToggle))), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Automaton Parts Showcase", new Object[0]), C01883_LC.b("Displays Automaton parts held in inventory after first interaction with {0} in the Precursor City", "Professor Robot"), this.showAutomatonParts, this.refreshSettings), "sba_mining_automaton", this::refreshSettingsPage).b(this.showAutomatonParts.isTrue(), new C02657_Zi(C01883_LC.b("Automaton Parts - Message When In Inventory", new Object[0]), this.showAutomatonPartsMessage)).b(this.showAutomatonParts.isTrue(), C01883_LC.b("Reset Automaton Data", new Object[0]), () -> {
            C05823_qk c05823_qk = new C05823_qk(C01883_LC.b("Reset Automaton Data", new Object[0]), C01883_LC.b("Are you sure you want to reset all your automaton parts data for the profile {0}?", bhB.getProfileName()), C01883_LC.b("Yes", new Object[0]), C01883_LC.b("No", new Object[0]), bl -> {
                if (!bl.booleanValue()) {
                    return;
                }
                C04361_aoF.aRU().aRS().w(DwarvenMinesData.aOX());
            });
            C05125_db.getInstance().fI().a((C06223_yM)c05823_qk, true);
        }), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Mining Duration Pass Showcase", new Object[0]), this.showMiningPass, this.refreshSettings), "sba_mining_durationpass", this::refreshSettingsPage).b(this.showMiningPass.isTrue(), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Dynamic Color", new Object[0]), this.dynamicMiningPassColor, this.refreshSettings), "sba_mining_durationpass", this::refreshSettingsPage).b(this.dynamicMiningPassColor.isFalse(), new C02659_Zk(C01883_LC.b("Mining Duration Pass - Color", new Object[0]), this.miningPassColor)), new C02657_Zi(C01883_LC.b("Digital Format", new Object[0]), this.digitalMiningPassFormat)), new C04238_alp(C01883_LC.b("Minimaps", new Object[0]), "sba_mining_minimaps", this::refreshSettingsPage).b(new C02657_Zi(C01883_LC.b("Crystal Hollows Map", new Object[0]), this.showCrystalHollowsMap), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Dwarven Mines Map", new Object[0]), this.showDwarvenMinesMap, this.refreshSettings), "sba_mining_minimaps_dwarf", this::refreshSettingsPage).b(this.showDwarvenMinesMap.isTrue(), new C02659_Zk(C01883_LC.b("Marker Color", new Object[0]), this.dwarvenMinesMapColor).aoL())), new C04238_alp(C01883_LC.b("Mines Of Divan", new Object[0]), "sba_mining_divan", this::refreshSettingsPage).b(new C02657_Zi(C01883_LC.b("Metal Detector Helper", new Object[0]), this.minesOfDivanMetalDetectorHelper), new C02657_Zi(C01883_LC.b("All Tools Alert", new Object[0]), this.minesOfDivanAllToolsAlert)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Treasure Chest Helper", new Object[0]), this.showTreasureChestHelper, this.refreshSettings), "sba_mining_treasurechest", this::refreshSettingsPage).b(this.showTreasureChestHelper.isTrue(), new C02657_Zi(C01883_LC.b("Replace Particles", new Object[0]), this.treasureChestReplaceParticles)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Pickonimbus Durability Display", new Object[0]), this.showPickonimbusDurability, this.refreshSettings), "sba_mining_pickonimbus", this::refreshSettingsPage).b(this.showPickonimbusDurability.isTrue(), new C02657_Zi(C01883_LC.b("Show Durability Bar", new Object[0]), this.showPickonimbusDurabilityBar), new C02657_Zi(C01883_LC.b("Show Display", new Object[0]), this.showPickonimbusDurabilityDisplay), new C02657_Zi(C01883_LC.b("Show Display Only When Held", new Object[0]), this.showPickonimbusDurabilityDisplayWhenHeld)), new C04238_alp(C01883_LC.b("Mining Trackers", new Object[0]), "sba_mining_trackers", this::refreshSettingsPage).b(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Gemstone Mine Tracker", new Object[0]), this.trackGemstoneMine).ff("trackGemstoneMine"), new C02657_Zi(C01883_LC.b("Show Powder Mining Tracker", new Object[0]), this.showPowderMiningTracker), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Gemstone Mining Profit Display", new Object[0]), this.showGemstoneMiningProfit, this.refreshSettingsPageCallback()), "sba_mining_trackers_profit", this::refreshSettingsPage).b(this.showGemstoneMiningProfit.isTrue(), new C02657_Zi(C01883_LC.b("Use NPC Sell Price", new Object[0]), this.gemstoneMiningProfitUseNpcPrice), new C02658_Zj(C01883_LC.b("Key Color", new Object[0]), this.gemstoneMiningProfitKeyColor, c02489_WZ -> {
            this.gemstoneMiningProfitKeyColor = c02489_WZ;
            this.gemstoneMiningProfit.aPc();
        }), new C02658_Zj(C01883_LC.b("Value Color", new Object[0]), this.gemstoneMiningProfitValueColor, c02489_WZ -> {
            this.gemstoneMiningProfitValueColor = c02489_WZ;
            this.gemstoneMiningProfit.aPc();
        }))}), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Scatha Tracker", new Object[0]), this.showScathaCounterHud, this.refreshSettings), "sba_mining_scathas", this::refreshSettingsPage).b(this.showScathaCounterHud.isTrue(), new C02657_Zi(C01883_LC.b("Show Cooldown", new Object[0]), this.scathaCounterCooldown), new C02657_Zi(C01883_LC.b("Show Since Last Pet", new Object[0]), this.scathaCounterSinceLastPet), new C02657_Zi(C01883_LC.b("Show Since Last Scatha", new Object[0]), this.scathaCounterSinceLastScatha), new C02657_Zi(C01883_LC.b("Show Time Farming", new Object[0]), this.scathaCounterTimeFarming), new C02657_Zi(C01883_LC.b("Show Scatha Streak", new Object[0]), this.scathaCounterScathaStreak), new C02657_Zi(C01883_LC.b("Show Lobby Time & Progress To Wall", new Object[0]), this.scathaCounterTimeAndWall), new C02657_Zi(C01883_LC.b("Show Spawns Table", new Object[0]), this.scathaCounterSpawnsTable), new C02657_Zi(C01883_LC.b("Show Pet Drops", new Object[0]), this.scathaCounterPetsCounter))).a(this.a(C04053_aiP.MINING)).a(new C02584_YO[]{new C04238_alp(C01883_LC.b("Other", new Object[0]), (MutableBoolean)null, null).b(new C02657_Zi(C01883_LC.b("Only Mine Ores in the Deep Caverns", new Object[0]), this.onlyMineOresDeepCavern), new C02657_Zi(C01883_LC.b("Only Mine Valuables in the Nether", new Object[0]), this.onlyMineValuablesNether), new C02657_Zi(C01883_LC.b("Disable SkyblockAddons Mining Messages", new Object[0]), this.disableSBAMiningMessages), new C02657_Zi(C01883_LC.b("Sky Mall Buff Alert", new Object[0]), this.skyMallBuffWarning), new C02657_Zi(C01883_LC.b("Worm Spawn Warning", new Object[0]), this.wormSpawnWarning), new C02657_Zi(C01883_LC.b("Show Mining Boost Alert", new Object[0]), this.showMiningBoostAlert), new C02657_Zi(C01883_LC.b("Titanium Spawn Alert", new Object[0]), this.enableTitaniumAlert), new C02657_Zi(C01883_LC.b("Fossil Excavator Solver", new Object[0]), this.fossilExcavatorSolverEnabled), new C02657_Zi(C01883_LC.b("Glacial Mineshaft Corpse Waypoints", new Object[0]), this.glacialMineshaftCorpseLocations)).b(this.a(C04053_aiP.MINING_OTHER))});
        C02587_YR c02587_YR12 = c02587_YR.b(C01883_LC.b("Other", new Object[0]), C05272_gP.xE);
        c02587_YR12.a("Skyblock Challenges", () -> C05125_db.getInstance().fI().l(C05634_nG.class));
        c02587_YR12.a(new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Small Players", new Object[0]), this.smallPlayersEnabled, this.refreshSettings), "sba_other_smallplayers", this::refreshSettingsPage).b(this.smallPlayersEnabled.isTrue(), new C02657_Zi(C01883_LC.b("Change Self Size", new Object[0]), this.smallPlayersSelfEnabled, this.refreshSettings)).b(this.smallPlayersEnabled.isTrue() && this.smallPlayersSelfEnabled.isTrue(), new C02661_Zm(C01883_LC.b("Self Size", new Object[0]), this.smallPlayersSelfScale, 0.1f, 1.0f, 0.1f)).b(this.smallPlayersEnabled.isTrue(), new C02657_Zi(C01883_LC.b("Change Others Size", new Object[0]), this.smallPlayersOthersEnabled, this.refreshSettings)).b(this.smallPlayersEnabled.isTrue() && this.smallPlayersOthersEnabled.isTrue(), new C02661_Zm(C01883_LC.b("Others Size", new Object[0]), this.smallPlayersOthersScale, 0.1f, 1.0f, 0.1f), new C02657_Zi(C01883_LC.b("Don't Make NPCs Small", new Object[0]), this.smallPlayersNoNpcs)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Show Birch Park Rainmaker Timer", new Object[0]), this.showBirchParkRainmakerTimer, this.refreshSettings), "sba_other_rainmaker", this::refreshSettingsPage).b(this.showBirchParkRainmakerTimer.isTrue(), new C02659_Zk(C01883_LC.b("Show Birch Park Rainmaker Timer - Color", new Object[0]), this.birchParkRainmakerTimerColor)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Combat Timer Display", new Object[0]), this.showCombatTimerDisplay, this.refreshSettings), "sba_other_combattimer", this::refreshSettingsPage).b(this.showCombatTimerDisplay.isTrue(), new C02659_Zk(C01883_LC.b("Color", new Object[0]), this.combatTimerDisplayColor)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Highlight Glowing Mushrooms", new Object[0]), this.highlightGlowingMushrooms, this.refreshSettingsPageCallback()), "sba_other_glowingmushroom", this::refreshSettingsPage).b(this.highlightGlowingMushrooms.isTrue(), new C02659_Zk(C01883_LC.b("Mushroom Color", new Object[0]), this.glowingMushroomColor)), new C04238_alp(C01883_LC.b("Spider's Den Rain/Thunder Timers", new Object[0]), "sba_other_rainthunder", this::refreshSettingsPage).b(new C02657_Zi(C01883_LC.b("Spider's Den Thunder Timer", new Object[0]), this.showDenThunderTimer, this.refreshSettingsPageCallback()), new C02657_Zi(C01883_LC.b("Spider's Den Rain Timer", new Object[0]), this.showDenRainTimer, this.refreshSettingsPageCallback())).b(this.showDenRainTimer.isTrue() || this.showDenThunderTimer.isTrue(), new C02657_Zi(C01883_LC.b("Spider's Den Rain/Thunder Timer Background", new Object[0]), this.showDenRainTimerBackground), new C02657_Zi(C01883_LC.b("Spider's Den Rain/Thunder Timer Only In Den", new Object[0]), this.showDenRainTimerOnlyInDen)), new C04238_alp(C01883_LC.b("BLC Party Sync", new Object[0]), "sba_other_blcparty", this::refreshSettingsPage).b(new C02657_Zi(C01883_LC.b("Sync Slayer Waypoints Through BLC Party", new Object[0]), this.locationShareShareSlayers), new C02657_Zi(C01883_LC.b("Sync Vanquisher Waypoints Through BLC Party", new Object[0]), this.locationShareShareVanquishers))).a(this.a(C04053_aiP.OTHER)).a(new C02584_YO[]{new C04238_alp(C01883_LC.b("Other", new Object[0]), (MutableBoolean)null, null).b(new C02657_Zi(C01883_LC.b("Disable Teleport Pad Messages", new Object[0]), this.disableTeleportPadMessages), new C02657_Zi(C01883_LC.b("Enchants & Reforges", new Object[0]), this.showEnchantmentsReforges), new C02657_Zi(C01883_LC.b("Disable Night Vision Potion Blinking", new Object[0]), this.avoidBlinkingNightVision), new C02657_Zi(C01883_LC.b("No Arrows Left Alert", new Object[0]), this.noArrowsLeftAlert), new C02657_Zi(C01883_LC.b("Show Broken Dragon Fragments", new Object[0]), this.showBrokenFragments), new C02657_Zi(C01883_LC.b("Middle Click Skyblock GUIs", new Object[0]), this.middleClickSkyblockGuis), new C02657_Zi(C01883_LC.b("Calculator In Signs", new Object[0]), this.calcInSigns)).b(this.a(C04053_aiP.OTHER_OTHER))});
        C02587_YR c02587_YR13 = c02587_YR.b(C01883_LC.b("Player Stats", new Object[0]), C05272_gP.xF);
        C02584_YO[] c02584_YOArray3 = new C02584_YO[2];
        c02584_YOArray3[0] = new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Player Viewer", new Object[0]), this.playerViewer, this.refreshSettingsPageCallback()), "sba_playerstats_playerviewer", this::refreshSettingsPage).b(this.playerViewer.isTrue(), new C02665_Zq(C01883_LC.b("Open Player Viewer", new Object[0]), this.activatePlayerViewer));
        C02584_YO[] c02584_YOArray4 = new C02584_YO[6];
        c02584_YOArray4[0] = new C02657_Zi(C01883_LC.b("Enable Stats Showcase", new Object[0]), this.skyblockStatsDisplay.bao());
        c02584_YOArray4[1] = new C02654_Zf<C04600_asg.N05841_a>(C01883_LC.b("Display Option", new Object[0]), this.skyblockStatsDisplay.baq(), C04600_asg.N05841_a.values(), this.skyblockStatsDisplay::b, C04600_asg.N05841_a::getNiceName);
        c02584_YOArray4[2] = new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Dungeon Stats", new Object[0]), this.dungeonStatsDisplay.baj(), this.refreshSettingsPageCallback()), "sba_playerstats_statsshowcase_dungeons", this::refreshSettingsPage).b(this.dungeonStatsDisplay.baj().isTrue(), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Separate Dungeon Stats", new Object[0]), C01883_LC.b("If enabled, the dungeon stats will be separated into a new HUD on the screen.", new Object[0]), this.dungeonStatsDisplay.bak(), this.refreshSettingsPageCallback()), "sba_playerstats_statsshowcase_dungeons_seperate", this::refreshSettingsPage).b(this.dungeonStatsDisplay.bak().isTrue(), new C02668_Zt(C01883_LC.b("Stats Showcase - Dungeon Stats Background", new Object[0]), this.dungeonStatsDisplay.getGraphicModeSettings().jg()), new C02668_Zt(C01883_LC.b("Stats Showcase - Dungeon Stats Border", new Object[0]), this.dungeonStatsDisplay.getGraphicModeSettings().jh())));
        c02584_YOArray4[3] = new C02657_Zi(C01883_LC.b("Update Dynamically", new Object[0]), C01883_LC.b("When enabled, the stats display will dynamically update based on your location or what you're doing.", new Object[0]), this.skyblockStatsDisplay.bap());
        c02584_YOArray4[4] = new C02657_Zi(C01883_LC.b("Session Only", new Object[0]), C01883_LC.b("When disabled, stats will always show total. Otherwise it updates appropriately to your progress in your sessions.", new Object[0]), this.skyblockStatsDisplay.bar(), this.refreshSettingsPageCallback());
        c02584_YOArray4[5] = new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Split Display", new Object[0]), this.skyblockStatsDisplay.bas(), this.refreshSettings), "sba_playerstats_statsshowcase_split", this::refreshSettingsPage).b(this.skyblockStatsDisplay.bas().isTrue(), new C02668_Zt(C01883_LC.b("Background", new Object[0]), this.skyblockStatsDisplay.getGraphicModeSettings().jg()), new C02668_Zt(C01883_LC.b("Border", new Object[0]), this.skyblockStatsDisplay.getGraphicModeSettings().jh()));
        c02584_YOArray3[1] = new C04238_alp(C01883_LC.b("Stats Showcase", new Object[0]), "sba_playerstats_statsshowcase", this::refreshSettingsPage).b(c02584_YOArray4).c(C01883_LC.b("Reset Session Data", new Object[0]), () -> {
            C05823_qk c05823_qk = new C05823_qk(C01883_LC.b("Reset Session Data", new Object[0]), C01883_LC.b("Are you sure you want to reset your current session data? No total stats will be lost.", new Object[0]), C01883_LC.b("Yes", new Object[0]), C01883_LC.b("No", new Object[0]), bl -> {
                if (!bl.booleanValue()) {
                    return;
                }
                C04600_asg.aRU().aRT();
            });
            C05125_db.getInstance().fI().a((C06223_yM)c05823_qk, true);
        });
        c02587_YR13.a(c02584_YOArray3).a(this.a(C04053_aiP.PLAYER_STATS)).a(new C02584_YO[]{new C04238_alp(C01883_LC.b("Other", new Object[0]), (MutableBoolean)null, null).b(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Stats Commands", new Object[0]), this.enableStatsCommands)}).b(this.a(C04053_aiP.PLAYER_STATS_OTHER))});
        C02587_YR c02587_YR14 = c02587_YR.b(C01883_LC.b("Profit Calculator", new Object[0]), C05272_gP.xG);
        c02587_YR14.a(new C02584_YO[]{new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Enable Dungeon Profit Calculator", new Object[0]), this.enableDungeonProfitCalculator, this.refreshSettings), "sba_profitcalc_dungeon", this::refreshSettingsPage).b(this.enableDungeonProfitCalculator.isTrue(), new C02654_Zf<C06590_v.N08099_a>(C01883_LC.b("Dungeon Profit Calculator - Calculate By", new Object[0]), this.dungeonProfitCalculatorType, C06590_v.N08099_a.values(), n08099_a -> {
            this.dungeonProfitCalculatorType = n08099_a;
        }, C06590_v.N08099_a::getName))}).a(this.a(C04053_aiP.PROFIT_CALC)).a(new C02584_YO[]{new C04238_alp(C01883_LC.b("Other", new Object[0]), (MutableBoolean)null, null).b(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Highlight Unopened Chests At Croesus", new Object[0]), this.highlightUnopenedCroesusChests)}).b(this.a(C04053_aiP.PROFIT_CALC_OTHER))});
        C02587_YR c02587_YR15 = c02587_YR.b(C01883_LC.b("QoL", new Object[0]), C05272_gP.xH);
        if (C05125_db.getInstance().fr().is1_8()) {
            c02587_YR15.a(new C02584_YO[]{new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Update Crop Hitboxes To 1.12", new Object[0]), this.updatedCropHitboxes, mutableBoolean -> {
                this.refreshSettings.update((MutableBoolean)mutableBoolean);
                if (mutableBoolean.isFalse()) {
                    this.updatedCropHitboxesInOtherGames.setValue(false);
                }
            }).ff("updatedCropHitboxes"), "sba_qol_crophitbox", this::refreshSettingsPage).b(this.updatedCropHitboxes.isTrue(), new C02584_YO[]{new C02657_Zi(C01883_LC.b("Update Crop Hitboxes To 1.12 In Other Games", new Object[0]), this.updatedCropHitboxesInOtherGames).ff("updatedCropHitboxesInOtherGames")})});
        }
        c02587_YR15.a(new C04238_alp(C01883_LC.b("Entity Hider", new Object[0]), "sba_qol_playerhider", this::refreshSettingsPage).b(new C02657_Zi(C01883_LC.b("Hide Players Near NPCs", new Object[0]), this.hidePlayersNearNPCs), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Hide Far Entities In Lobby", new Object[0]), this.hidePlayersInLobby, this.refreshSettingsPageCallback()), "sba_qol_playerhider_farentities", this::refreshSettingsPage).b(this.hidePlayersInLobby.isTrue(), new C02661_Zm(C01883_LC.b("Hide Close Players In Lobby", new Object[0]), this.hiddenPlayerRadius, 0.0f, 7.0f, 0.5f))), new C04238_alp(C01883_LC.b("Jungle Axe / Treecapitator", new Object[0]), "sba_qol_axes", this::refreshSettingsPage).b(new C02657_Zi(C01883_LC.b("Jungle Axe Cooldown", new Object[0]), this.jungleAxeCooldown), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Jungle Axe/Treecapitator Overlay", new Object[0]), this.jungleAxeTreecapitatorIndicator, this.refreshSettingsPageCallback()), "sba_qol_axes_overlay", this::refreshSettingsPage).b(this.jungleAxeTreecapitatorIndicator.isTrue(), new C02659_Zk(C01883_LC.b("Overlay Color", new Object[0]), this.jungleAxeAOEIndicatorColor).aoL())), new C04238_alp(C01883_LC.b("Warnings", new Object[0]), "sba_qol_warnings", this::refreshSettingsPage).b(new C02657_Zi(C01883_LC.b("Full Inventory Warning", new Object[0]), this.alertInventoryFull), new C04238_alp(C01883_LC.b("Minion Warnings", new Object[0]), "sba_qol_warnings_minion", this::refreshSettingsPage).b(this.alertsColor.isEnabled(), new C02657_Zi(C01883_LC.b("\"Minion Cannot Reach\" Warning", new Object[0]), this.alertStoppedMinions), new C02657_Zi(C01883_LC.b("Full Minion Warning", new Object[0]), this.alertFullMinions), new C02659_Zk(C01883_LC.b("Minion Warnings Color", new Object[0]), this.minionWarningsColor).aoL(), new C02657_Zi(C01883_LC.b("Disable Minion Location Warning", new Object[0]), this.disableMinionLocationWarning)), new C04238_alp((C02584_YO)new C02659_Zk(C01883_LC.b("Warnings Color", new Object[0]), this.alertsColor).aoL().K((V c02797_aCO) -> this.refreshSettingsPage()), "sba_qol_warnings_warningscolor", this::refreshSettingsPage).b(this.alertsColor.isEnabled(), new C02661_Zm(C01883_LC.b("Warning Duration", new Object[0]), this.warningCooldown, 0.0f, 100.0f, 1.0f))), new C04238_alp(C01883_LC.b("Sounds Muting", new Object[0]), "sba_qol_sounds", this::refreshSettingsPage).b(new C02657_Zi(C01883_LC.b("Fish Hat", new Object[0]), this.muteFishHat), new C02657_Zi(C01883_LC.b("Stereo Pants", new Object[0]), this.muteStereoPants), new C02657_Zi(C01883_LC.b("Bonzo Staff Sounds", new Object[0]), this.stopBonzoStaffSounds)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Breadcrumbs", new Object[0]), this.enableBreadCrumbs, this.refreshSettingsPageCallback()), "sba_qol_breadcrumbs", this::refreshSettingsPage).b(this.enableBreadCrumbs.isTrue(), new C02657_Zi(C01883_LC.b("Only In The Dwarven Mines", new Object[0]), this.enableBreadCrumbsOnlyDwarvenMines), new C02657_Zi(C01883_LC.b("Only In The Crystal Hollows", new Object[0]), this.enableBreadCrumbsOnlyCrystalHollows), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Draw Line Between Breadcrumbs", new Object[0]), this.breadCrumbsLine, this.refreshSettingsPageCallback()), "sba_qol_breadcrumbs_line", this::refreshSettingsPage).b(this.breadCrumbsLine.isTrue(), new C02661_Zm(C01883_LC.b("Line Thickness", new Object[0]), this.breadCrumbsLineThickness, 1.0f, 10.0f, 1.0f), new C02659_Zk(C01883_LC.b("Line Color", new Object[0]), this.breadCrumbsLineColor)), new C02661_Zm(C01883_LC.b("Size", new Object[0]), this.breadCrumbsSize, 0.1f, 1.0f, 0.1f), new C02661_Zm(C01883_LC.b("Distance Between Breadcrumbs", new Object[0]), this.breadCrumbsDistance, 1.0f, 100.0f, 1.0f), new C02661_Zm(C01883_LC.b("Duration", new Object[0]), this.breadCrumbsDuration, 5.0f, 90.0f, 5.0f), new C02659_Zk(C01883_LC.b("Color", new Object[0]), this.breadCrumbsColor)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Send Location In Chat", new Object[0]), this.enableSendChatLocation, this.refreshSettingsPageCallback()).ff("enableSendChatLocation"), "sba_qol_locationchat", this::refreshSettingsPage).b(this.enableSendChatLocation.isTrue(), new C02657_Zi(C01883_LC.b("Always Show Temporary Chat Location Waypoints", new Object[0]), this.enableChatLocationWaypoints), new C02657_Zi(C01883_LC.b("Add Own Chat Location", new Object[0]), this.enableAddOwnChatLocation), new C02661_Zm(C01883_LC.b("Chat Location Waypoints Duration", new Object[0]), this.waypointLength, 1.0f, 10.0f), new C02665_Zq(C01883_LC.b("Temporary Chat Location Waypoints", new Object[0]), this.chatLocationTemporaryWaypoint), new C02665_Zq(C01883_LC.b("Send Location In Chat Keybind", new Object[0]), this.sendChatLocation), new C02667_Zs(C01883_LC.b("Send Location Command", new Object[0]), C01883_LC.b("Set a command to send current location in chat", new Object[0]), this.sendChatLocationCommand, null).P(string -> {
            this.sendChatLocationCommand = string.replace("/", "");
        }))).a(this.a(C04053_aiP.QOL)).a(new C02584_YO[]{new C04238_alp(C01883_LC.b("Other", new Object[0]), (MutableBoolean)null, null).b(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Enable Wardrobe Hotbar Hotkey Swapping", new Object[0]), C01883_LC.b("Allows you to swap between outfits in wardrobe using your hotbar hotkeys.", new Object[0]), this.enableWardrobeKeybinds), new C02657_Zi(C01883_LC.b("Hide Ex-Coop Members From Collections", new Object[0]), this.hideExCoops), new C02657_Zi(C01883_LC.b("Compact Tab List", new Object[0]), this.compactTabList), new C02657_Zi(C01883_LC.b("Avoid Breaking Stems", new Object[0]), this.avoidBreakingStems), new C02657_Zi(C01883_LC.b("Only Break Logs In The Park", new Object[0]), this.onlyBreakLogsPark), new C02657_Zi(C01883_LC.b("Show Item Cooldowns", new Object[0]), this.showItemCooldowns), new C02657_Zi(C01883_LC.b("Disable Ember Rod On Island", new Object[0]), this.disableEmberRod), new C02657_Zi(C01883_LC.b("Ignore Item Frame Clicks", new Object[0]), this.ignoreItemFrameClicks), new C02657_Zi(C01883_LC.b("Disable Magical Soup Messages", new Object[0]), this.disableMagicalSoupMessages), new C02657_Zi(C01883_LC.b("Hide Other Player's Presents", new Object[0]), this.hideOtherPlayersPresents, mutableBoolean -> {
            if (mutableBoolean.isFalse()) {
                C04322_anT.aQQ();
            }
        }), new C02657_Zi(C01883_LC.b("Open Presents Easier", new Object[0]), this.easierPresentOpening), new C02657_Zi(C01883_LC.b("Prevent Walking After Death", new Object[0]), this.preventMovementOnDeath), new C02657_Zi(C01883_LC.b("Enable Ad Blocker", new Object[0]), this.enableAdBlock), new C02657_Zi(C01883_LC.b("Tab Complete Warps", new Object[0]), this.warpTabComplete).ff("warpTabComplete")}).b(this.a(C04053_aiP.QOL_OTHER))});
        C02587_YR c02587_YR16 = c02587_YR.b(C01883_LC.b("Secrets Guide", new Object[0]), C05272_gP.xv);
        c02587_YR16.a(new C02584_YO[]{new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Secret Display", new Object[0]), this.showDungeonSecretDisplay, this.refreshSettingsPageCallback()), "sba_secretsguide_display", this::refreshSettingsPage).b(this.showDungeonSecretDisplay.isTrue(), new C02659_Zk(C01883_LC.b("Color", new Object[0]), this.dungeonSecretsColor))});
        if (C05125_db.minecraft.UQ() != null) {
            c04238_alp = new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Secret Routes", new Object[0]), this.secretRoutesEnabled, mutableBoolean -> {
                this.refreshSettings.update((MutableBoolean)mutableBoolean);
                C02032_Nt.aAP.dn(mutableBoolean.booleanValue());
            }), this.biD, this::refreshSettingsPage);
            c02587_YR16.a((C02584_YO<?, ?>)c04238_alp);
            if (this.secretRoutesEnabled.isTrue()) {
                c04238_alp.hC(C01883_LC.b("Do /route help inside a dungeon for more info on how to record a route", new Object[0]));
                c04238_alp.b(new C02657_Zi(C01883_LC.b("Enable Default Routes (Provided By FlameOfWar & HIHIE)", new Object[0]), this.defaultSecretRoutesEnabled), new C02657_Zi(C01883_LC.b("Show Route Name At Starting Location", new Object[0]), this.secretRoutesNamesAtStart, this.refreshSettings));
                if (this.secretRoutesNamesAtStart.isTrue()) {
                    c04238_alp.b((C02584_YO<?, ?>)new C02659_Zk(C01883_LC.b("Color Of Route Name", new Object[0]), this.secretRoutesNameColor));
                }
                c04238_alp.b(new C02657_Zi(C01883_LC.b("Disable Interaction Text", new Object[0]), this.secretRoutesDisableHelpText), new C02654_Zf<C04289_amn>(C01883_LC.b("Path Display Type", new Object[0]), this.secretRoutesPathType, C04289_amn.values(), c04289_amn -> {
                    this.secretRoutesPathType = c04289_amn;
                }, C04289_amn::getDisplayName), new C02657_Zi(C01883_LC.b("Allow Pearling In Routes", new Object[0]), C01883_LC.b("Only Enable If You Know The Pearling Tech", new Object[0]), this.secretRoutesAllowPearling));
                c04238_alp.b(new C02657_Zi(C01883_LC.b("Disable Superboom Locations", new Object[0]), this.secretRoutesDisableSuperboom), new C02657_Zi(C01883_LC.b("Disable Block Break Locations", new Object[0]), this.secretRoutesDisableBlock), new C02657_Zi(C01883_LC.b("Disable Lever Locations", new Object[0]), this.secretRoutesDisableLever), new C02657_Zi(C01883_LC.b("Disable Etherwarp Locations", new Object[0]), this.secretRoutesDisableEtherwarp), new C02657_Zi(C01883_LC.b("Disable Secret Locations", new Object[0]), this.secretRoutesDisableSecret), new C02657_Zi(C01883_LC.b("Disable Misc Locations (Eg Mushroom)", new Object[0]), this.secretRoutesDisableMisc), new C02657_Zi(C01883_LC.b("Disable Pearl Locations", new Object[0]), this.secretRoutesDisablePearls));
            }
        }
        C02584_YO[] c02584_YOArray5 = new C02584_YO[1];
        C02584_YO[] c02584_YOArray6 = new C02584_YO[12];
        c02584_YOArray6[0] = new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Show Waypoint", new Object[0]), this.dungeonSecretDisplayBeam, this.refreshSettingsPageCallback()), "sba_secretsguide_waypoints_wp", this::refreshSettingsPage).b(this.dungeonSecretDisplayBeam.isTrue(), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Show Name", new Object[0]), this.dungeonSecretDisplayName, this.refreshSettingsPageCallback()), "sba_secretsguide_waypoints_wp_names", this::refreshSettingsPage).b(this.dungeonSecretDisplayName.isTrue(), new C02659_Zk(C01883_LC.b("Text Color", new Object[0]), this.dungeonSecretTextColor).aoL(), new C02668_Zt(C01883_LC.b("Background Color", new Object[0]), this.dungeonSecretBGColor).aoL()), new C02657_Zi(C01883_LC.b("Show Through Walls", new Object[0]), this.dungeonSecretDisplayBeamThroughWalls), new C02657_Zi(C01883_LC.b("Hide Beacon", new Object[0]), this.dungeonSecretWaypointsBeacon), new C02657_Zi(C01883_LC.b("Show Outline", new Object[0]), this.dungeonSecretWaypointsOutLines), new C02661_Zm(C01883_LC.b("Waypoint Opacity", new Object[0]), this.dungeonSecretWaypointsOpacity, 0.0f, 1.0f, 0.1f));
        c02584_YOArray6[1] = new C02657_Zi(C01883_LC.b("Show Fairy Souls", new Object[0]), this.dungeonSecretDisplayFairysouls);
        c02584_YOArray6[2] = new C02657_Zi(C01883_LC.b("Hide Obtained Fairy Souls", new Object[0]), this.dungeonSecretDisplayHideClaimedFairysouls);
        c02584_YOArray6[3] = new C02657_Zi(C01883_LC.b("Better Block Fit", new Object[0]), this.dungeonSecretDisplayBetterFit);
        c02584_YOArray6[4] = new C02657_Zi(C01883_LC.b("Highlight Whole Crypt", new Object[0]), this.dungeonSecretDisplayHighlightWholeCrypt);
        c02584_YOArray6[5] = new C02657_Zi(C01883_LC.b("Hide Lever Waypoints", new Object[0]), this.dungeonSecretWaypointsHideLever);
        c02584_YOArray6[6] = new C02657_Zi(C01883_LC.b("Hide Entrance Waypoints", new Object[0]), this.dungeonSecretWaypointsHideEntrance);
        c02584_YOArray6[7] = new C02657_Zi(C01883_LC.b("Hide Superboom Waypoints", new Object[0]), this.dungeonSecretWaypointsHideSuperboom);
        c02584_YOArray6[8] = new C02665_Zq(C01883_LC.b("Remove Secret Guide Waypoint Key", new Object[0]), this.removeDungeonEntranceWaypoint);
        c02584_YOArray6[9] = new C02657_Zi(C01883_LC.b("Secret Guide Integrate Badlion Parties", new Object[0]), this.dungeonSecretPartySupport);
        c02584_YOArray6[10] = new C02657_Zi(C01883_LC.b("Show Dungeon Room Name", new Object[0]), this.showDungeonRoomName);
        c04238_alp = new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Custom Waypoint Colors", new Object[0]), this.customDungeonWaypointColors, this.refreshSettingsPageCallback()), "sba_secretsguide_waypoints_customcolor", this::refreshSettingsPage);
        c02584_YOArray6[11] = c04238_alp;
        c02584_YOArray5[0] = new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Secret Waypoints", new Object[0]), this.dungeonSecretDisplay, this.refreshSettingsPageCallback()), "sba_secretsguide_waypoints", this::refreshSettingsPage).b(this.dungeonSecretDisplay.isTrue(), c02584_YOArray6);
        c02587_YR16.a(c02584_YOArray5);
        if (this.dungeonSecretDisplay.getValue().booleanValue() && this.customDungeonWaypointColors.isTrue()) {
            c02584_YOArray = C01883_LC.b("Add Waypoint Color", new Object[0]);
            object = C01883_LC.b("Add All Waypoints", new Object[0]);
            if (!this.customDungeonWaypointColorList.isEmpty()) {
                Collections.sort(this.customDungeonWaypointColorList, (n08105_d, n08105_d2) -> Integer.compare(n08105_d2.secretNumber, n08105_d.secretNumber));
            }
            if (C05125_db.getInstance().fu().hl() != C05657_nd.CENTER) {
                c04238_alp.L((C06310_zu<?>)((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-options-sba-enchant")).h(f3 - 20.0f, 50.0f, f3 - 20.0f, 200.0f)).d(new C06310_zu[]{((C01312_AO)new C01312_AO((String)c02584_YOArray).bT("mod-options-sba-enchant-button")).f(() -> {
                    this.customDungeonWaypointColorList.add(new C06592_x.N08105_d(this.customDungeonWaypointColorList.size() + 1, C06592_x.N08104_c.ENTRANCE));
                    this.refreshSettingsPage();
                }), ((C01312_AO)new C01312_AO((String)object).bT("mod-options-sba-enchant-button")).f(this::aCU)}));
            } else {
                c04238_alp.c((String)c02584_YOArray, () -> {
                    this.customDungeonWaypointColorList.add(new C06592_x.N08105_d(1, C06592_x.N08104_c.ENTRANCE));
                    this.refreshSettingsPage();
                });
                c04238_alp.c((String)object, this::aCU);
            }
            c04238_alp.L(new C01565_FC(this, f3, Lists.reverse(this.customDungeonWaypointColorList), c03080_aHg -> {
                if (c03080_aHg instanceof C06592_x.N08105_d) {
                    this.customDungeonWaypointColorList.remove(c03080_aHg);
                }
            }, (c03080_aHg, f2) -> {
                ArrayList arrayList = new ArrayList();
                if (!(c03080_aHg instanceof C06592_x.N08105_d)) {
                    return arrayList;
                }
                C06592_x.N08105_d n08105_d = (C06592_x.N08105_d)c03080_aHg;
                arrayList.add(((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f2.floatValue() - 20.0f, 30.0f, f2.floatValue() - 20.0f, 300.0f)).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Waypoint Number", new Object[0])).bT("mod-list-options-option-sub-option-label"), new C01508_Dz<String>(String.valueOf(n08105_d.secretNumber), new String[]{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}, string -> {
                    n08105_d.gq(Integer.parseInt(string));
                    this.refreshSettingsPage();
                }).bT("mod-list-options-option-sub-option-dropdown")}));
                arrayList.add(((C06309_zt)((C06309_zt)new C06309_zt().bT("mod-list-options-option-sub-option-anchor")).h(f2.floatValue() - 20.0f, 30.0f, f2.floatValue() - 20.0f, 300.0f)).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Color", new Object[0])).bT("mod-list-options-option-sub-option-label"), new C01341_Ar((Function<Boolean, Boolean>)((Function)bl -> {
                    n08105_d.color.setEnabled((boolean)bl);
                    return bl;
                }), n08105_d.color.isEnabled()).bT("mod-list-options-option-sub-option-color-checkbox"), new C01322_AY(n08105_d.color).bT("mod-list-options-option-sub-option-color-picker")}));
                return arrayList;
            }));
        }
        c02587_YR16.a(this.a(C04053_aiP.SECRETS));
        c02584_YOArray = this.a(C04053_aiP.SECRETS_OTHER);
        if (c02584_YOArray.length > 0) {
            c02587_YR16.a(new C02584_YO[]{new C04238_alp(C01883_LC.b("Other", new Object[0]), (MutableBoolean)null, null).b(c02584_YOArray)});
        }
        object = c02587_YR.b(C01883_LC.b("Skills", new Object[0]), C05272_gP.xI);
        ((C02587_YR)object).a(new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("XP Globes", new Object[0]), this.showExpGlobes, this.refreshSettingsPageCallback()), "sba_skills_globes", this::refreshSettingsPage).b(this.showExpGlobes.isTrue(), new C02659_Zk(C01883_LC.b("Inner Color", new Object[0]), this.expGlobeInnerColor), new C02659_Zk(C01883_LC.b("XP Color", new Object[0]), this.expGlobeExpColor), new C02659_Zk(C01883_LC.b("Border Color", new Object[0]), this.expGlobeBorderColor)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Skill Bar", new Object[0]), this.showSkillBar, this.refreshSettingsPageCallback()), "sba_skills_bar", this::refreshSettingsPage).b(this.showSkillBar.isTrue(), new C02658_Zj(C01883_LC.b("Color", new Object[0]), this.skillBarColor, c02489_WZ -> {
            this.skillBarColor = c02489_WZ;
        })), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Skill XP Tracker", new Object[0]), this.enableExpTracker), (MutableBoolean)null, null), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Skill Hotbar Progress Display", new Object[0]), this.showCollectionProgress, this.refreshSettingsPageCallback()), "sba_skills_progress", this::refreshSettingsPage).b(this.showCollectionProgress.isTrue(), new C02658_Zj(C01883_LC.b("Color", new Object[0]), this.skillTextBarColor, c02489_WZ -> {
            this.skillTextBarColor = c02489_WZ;
        }), new C02657_Zi(C01883_LC.b("Show Actions Until Next Level", new Object[0]), this.actionsUntilNextLevel), new C02657_Zi(C01883_LC.b("Percentage Mode", new Object[0]), this.skillPercentageInsteadOfXP), new C02657_Zi(C01883_LC.b("Show Skill XP Gained", new Object[0]), this.showSkillXPGained))).a(this.a(C04053_aiP.SKILLS));
        C02584_YO<?, ?>[] c02584_YOArray7 = this.a(C04053_aiP.SKILLS_OTHER);
        if (c02584_YOArray7.length > 0) {
            ((C02587_YR)object).a(new C02584_YO[]{new C04238_alp(C01883_LC.b("Other", new Object[0]), (MutableBoolean)null, null).b(c02584_YOArray7)});
        }
        C02587_YR c02587_YR17 = c02587_YR.b(C01883_LC.b("Slayer", new Object[0]), C05272_gP.xJ);
        c02587_YR17.a(new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Slayer Armor Progress Indicator", new Object[0]), this.slayerIndicator, this.refreshSettings), "sba_slayer_armorprogress", this::refreshSettingsPage).b(this.slayerIndicator.isTrue(), new C02659_Zk(C01883_LC.b("Color", new Object[0]), this.slayerIndicatorBarColor)), new C04238_alp(C01883_LC.b("Slayer Trackers", new Object[0]), "sba_slayer_trackers", this::refreshSettingsPage).L(new C01565_FC(this, f3 - (float)(C05125_db.getInstance().fu().hl() == C05657_nd.CENTER ? 16 : 12), Arrays.asList(this.revenantSlayerTracker.aSu(), this.tarantulaSlayerTracker.aSu(), this.svenSlayerTracker.aSu(), this.voidgloomSlayerTracker.aSu(), this.demonlordSlayerTracker.aSu()), null, (c03080_aHg, f2) -> {
            if (c03080_aHg instanceof C04380_aoY.N05563_a) {
                C04380_aoY.N05563_a n05563_a = (C04380_aoY.N05563_a)c03080_aHg;
                ArrayList arrayList = new ArrayList();
                arrayList.add(new C01568_FF(f2.floatValue(), n05563_a.aSv(), n05563_a.aSw(), c05284_gb -> {
                    n05563_a.b((C05284_gb)((Object)((Object)((Object)c05284_gb))));
                    n05563_a.aSx();
                    n05563_a.aSy();
                    this.refreshSettingsPage();
                }));
                C02585_YP c02585_YP = new C02585_YP(this, f2.floatValue());
                n05563_a.a(c02585_YP, (Float)f2, false);
                for (Map<C06310_zu<?>, String> map : c02585_YP.r(this).values()) {
                    for (Map.Entry<C06310_zu<?>, String> entry : map.entrySet()) {
                        arrayList.add(entry.getKey());
                    }
                }
                return arrayList;
            }
            return Collections.emptyList();
        })), new C04238_alp(C01883_LC.b("Voidgloom", new Object[0]), "sba_slayer_voidgloom", this::refreshSettingsPage).b(new C02657_Zi(C01883_LC.b("Voidgloom Beacon Alert", new Object[0]), this.alertVoidgloomBeacon), new C02657_Zi(C01883_LC.b("Voidgloom Beacon Red Screen", new Object[0]), this.voidgloomBeaconRedScreen), new C02657_Zi(C01883_LC.b("Voidgloom Beacon Highlight", new Object[0]), this.voidgloomBeaconHighlight), new C02659_Zk(C01883_LC.b("Voidgloom Beacon Highlight Color", new Object[0]), this.voidgloomBeaconColor), new C02657_Zi(C01883_LC.b("Voidgloom Beacon Beam", new Object[0]), this.voidgloomBeaconBeam), new C02654_Zf<C04843_axK.N06148_b>(C01883_LC.b("Voidgloom Beacon Beam Mode", new Object[0]), this.voidgloomBeaconBeamMode, C04843_axK.N06148_b.values(), n06148_b -> {
            this.voidgloomBeaconBeamMode = n06148_b;
        }, Enum::name), new C02657_Zi(C01883_LC.b("Voidgloom Skull Alert", new Object[0]), this.alertVoidgloomSkull), new C02657_Zi(C01883_LC.b("Voidgloom Beacon Timer", new Object[0]), this.voidgloomBeaconTimer), new C02657_Zi(C01883_LC.b("Voidgloom Skull Highlight", new Object[0]), this.voidgloomSkullHighlight), new C02659_Zk(C01883_LC.b("Voidgloom Skull Highlight Color", new Object[0]), this.voidgloomSkullColor), new C02657_Zi(C01883_LC.b("Voidgloom Info", new Object[0]), this.showVoidgloomInfo), new C02657_Zi(C01883_LC.b("Voidgloom Laser Phase Timer", new Object[0]), this.showVoidgloomLazerTimer)), new C04238_alp(C01883_LC.b("Minibosses", new Object[0]), "sba_slayer_miniboss", this::refreshSettingsPage).b(new C02657_Zi(C01883_LC.b("Slayer Miniboss Highlight", new Object[0]), this.slayerMinibossHighlight), new C02657_Zi(C01883_LC.b("Slayer Miniboss Spawn Alert", new Object[0]), this.slayerMinibossSpawnAlert), new C02657_Zi(C01883_LC.b("Slayer Miniboss Spawn Ping", new Object[0]), this.slayerMinibossSpawnPing), new C02657_Zi(C01883_LC.b("Slayer Area Miniboss Highlight", new Object[0]), this.slayerAreaMinibossHighlight), new C02657_Zi(C01883_LC.b("Disable Slayer Miniboss Stuff When Boss Spawned", new Object[0]), this.slayerMinibossDisableWhenBoss)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Slayer Boss Timer", new Object[0]), this.enableSlayerTimer, this.refreshSettings), "sba_slayer_bosstimer", this::refreshSettingsPage).b(this.enableSlayerTimer.isTrue(), new C02657_Zi(C01883_LC.b("Slayer Boss Timer - HUD", new Object[0]), this.enableSlayerTimerHUD), new C02657_Zi(C01883_LC.b("Slayer Boss Timer - Info In Chat After Task", new Object[0]), this.sendSlayerTimerMessages), new C02658_Zj(C01883_LC.b("Slayer Boss Timer - Title Color", new Object[0]), this.slayerTimerTitleColor, c02489_WZ -> {
            this.slayerTimerTitleColor = c02489_WZ;
        }), new C02658_Zj(C01883_LC.b("Slayer Boss Timer - Prefix Color", new Object[0]), this.slayerTimerPrefixColor, c02489_WZ -> {
            this.slayerTimerPrefixColor = c02489_WZ;
        }), new C02658_Zj(C01883_LC.b("Slayer Boss Timer - Statistic Color", new Object[0]), this.slayerTimerStatColor, c02489_WZ -> {
            this.slayerTimerStatColor = c02489_WZ;
        }), new C02659_Zk(C01883_LC.b("Slayer Boss Timer - Background Color", new Object[0]), this.slayerTimer.getGraphicModeSettings().jg()).eA(true), new C02659_Zk(C01883_LC.b("Slayer Boss Timer - Border Color", new Object[0]), this.slayerTimer.getGraphicModeSettings().jh()).eA(true))).a(this.a(C04053_aiP.SLAYER)).a(new C02584_YO[]{new C04238_alp(C01883_LC.b("Other", new Object[0]), (MutableBoolean)null, null).b(new C02657_Zi(C01883_LC.b("Better Batphone", new Object[0]), this.betterBatphone), new C02657_Zi(C01883_LC.b("Slayer Boss Approach Alert", new Object[0]), this.bossApproachAlert), new C02657_Zi(C01883_LC.b("Color Blaze Slayer", new Object[0]), this.colorBlazeSlayer), new C02657_Zi(C01883_LC.b("Soulflow Showcase", new Object[0]), this.enableSoulflowShowcase)).b(this.a(C04053_aiP.SLAYER_OTHER))});
        C02587_YR c02587_YR18 = c02587_YR.b(C01883_LC.b("Solvers", new Object[0]), C05272_gP.xK);
        c02587_YR18.a(new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Experimentation Table Solver", new Object[0]), this.enableExperimentationSolver, this.refreshSettingsPageCallback()), "sba_solvers_exptable", this::refreshSettingsPage).b(this.enableExperimentationSolver.isTrue(), new C02659_Zk(C01883_LC.b("Color", new Object[0]), this.experimentationSolverColor)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Enable Blaze Room Solver", new Object[0]), this.enableBlazeSolver, this.refreshSettingsPageCallback()), "sba_solvers_blazeroom", this::refreshSettingsPage).b(this.enableBlazeSolver.isTrue(), new C02654_Zf<C04527_arM.N05735_a>(C01883_LC.b("Solver Mode", new Object[0]), this.blazeSolverMode, C04527_arM.N05735_a.values(), n05735_a -> {
            this.blazeSolverMode = n05735_a;
        }, Enum::name), new C02659_Zk(C01883_LC.b("First Blaze Highlight Color", new Object[0]), this.blazeLargeTextColor).aoL(), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Simple Mode", new Object[0]), this.blazeSolverSimpleMode, this.refreshSettingsPageCallback()), "sba_solvers_blazeroom_simple", this::refreshSettingsPage).b(this.blazeSolverSimpleMode.isFalse(), new C02659_Zk(C01883_LC.b("Second Blaze Highlight Color", new Object[0]), this.blazeSmallTextColor), new C02657_Zi(C01883_LC.b("Draw Line Between Blazes", new Object[0]), this.blazeSolverRenderLine))), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Puzzler Solver", new Object[0]), this.puzzlerSolver, this.refreshSettings), "sba_solvers_puzzler", this::refreshSettingsPage).b(this.puzzlerSolver.isTrue(), new C02659_Zk(C01883_LC.b("Puzzler Solver Color", new Object[0]), this.puzzlerSolverColor).aoL()), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Trivia Asker Solver", new Object[0]), this.enableTriviaAskerSolver, this.refreshSettingsPageCallback()), "sba_solvers_trivia", this::refreshSettingsPage).b(this.enableTriviaAskerSolver.isTrue(), new C02658_Zj(C01883_LC.b("Trivia Asker Solver - Chat Highlight", new Object[0]), this.triviaChatHighlightColor, c02489_WZ -> {
            this.triviaChatHighlightColor = c02489_WZ;
        }), new C02658_Zj(C01883_LC.b("Trivia Asker Solver - Hologram Highlight", new Object[0]), this.triviaHoloHighlightColor, c02489_WZ -> {
            this.triviaHoloHighlightColor = c02489_WZ;
        })), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Weirdos Riddle Solver", new Object[0]), this.enableWeirdosRiddleSolver, this.refreshSettingsPageCallback()), "sba_solvers_weirdos", this::refreshSettingsPage).b(this.enableWeirdosRiddleSolver.isTrue(), new C02659_Zk(C01883_LC.b("Chest Color", new Object[0]), this.weirdosChestBorderColor).aoL()), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Enable Silverfish Path Solver", new Object[0]), this.enableSilverfishPathSolver), (MutableBoolean)null, null), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("TicTacToe Solver", new Object[0]), this.enableTicTacToeSolver, this.refreshSettingsPageCallback()), "sba_solvers_tictactoe", this::refreshSettingsPage).b(this.enableTicTacToeSolver.isTrue(), new C02659_Zk(C01883_LC.b("Color", new Object[0]), this.tictactoeIndicatorColor).aoL()), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Dungeon Teleport Pad Solver", new Object[0]), this.enableTeleportPadSolver, this.refreshSettingsPageCallback()), "sba_solvers_tppad", this::refreshSettingsPage).b(this.enableTeleportPadSolver.isTrue(), new C02659_Zk(C01883_LC.b("Outline", new Object[0]), this.teleportPadSolverOutlineColor).aoL(), new C02659_Zk(C01883_LC.b("Correct Teleporter", new Object[0]), this.teleportPadSolverCorrectColor).aoL()), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Water Board Solver", new Object[0]), this.enableWaterRoomSolver, this.refreshSettingsPageCallback()), "sba_solvers_waterboard", this::refreshSettingsPage).b(this.enableWaterRoomSolver.isTrue(), new C02657_Zi(C01883_LC.b("Water Board Solver - Render Lever", new Object[0]), this.waterPuzzleRenderLever), new C02657_Zi(C01883_LC.b("Water Board Solver - Advanced (1 Flow) Mode", new Object[0]), this.enableWaterRoomAdvancedSolver)));
        this.creeperRoom.a(c02587_YR18);
        c02587_YR18.a(new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Ice Fill Solver", new Object[0]), this.enableIceFillSolver, this.refreshSettingsPageCallback()), "sba_solvers_icefill", this::refreshSettingsPage).b(this.enableIceFillSolver.isTrue(), new C02659_Zk(C01883_LC.b("Color", new Object[0]), this.iceFillSolverColor), new C02661_Zm(C01883_LC.b("Line Width", new Object[0]), this.iceFillSolverLineWidth, 1.0f, 10.0f)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Terminal Solvers", new Object[0]), this.enableTerminalSolver, this.refreshSettingsPageCallback()), "sba_solvers_terminal", this::refreshSettingsPage).b(this.enableTerminalSolver.isTrue(), new C02657_Zi(C01883_LC.b("Hide Tooltip", new Object[0]), this.terminalSolverHideTooltip), new C02659_Zk(C01883_LC.b("Color", new Object[0]), this.terminalSolverIndicatorColor), new C02659_Zk(C01883_LC.b("Arrow Puzzle Text Color", new Object[0]), this.terminalSolverArrowPuzzleTextColor), new C02657_Zi(C01883_LC.b("Arrow Puzzle Cancel Mis-Clicks", new Object[0]), C01883_LC.b("Hold control to overwrite!", new Object[0]), this.terminalSolverArrowPuzzleCancelMisclicks)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Boulder Solver", new Object[0]), this.enableBoulderSolver, this.refreshSettingsPageCallback()), "sba_solvers_boulder", this::refreshSettingsPage).b(this.enableBoulderSolver.isTrue(), new C02659_Zk(C01883_LC.b("Color", new Object[0]), this.boulderSolverIndicatorColor), new C02657_Zi(C01883_LC.b("Buttons", new Object[0]), this.boulderSolverButtons))).a(this.a(C04053_aiP.SOLVERS));
        C02584_YO<?, ?>[] c02584_YOArray8 = this.a(C04053_aiP.SOLVERS_OTHER);
        if (c02584_YOArray8.length > 0) {
            c02587_YR18.a(new C02584_YO[]{new C04238_alp(C01883_LC.b("Other", new Object[0]), (MutableBoolean)null, null).b(c02584_YOArray8)});
        }
        C02587_YR c02587_YR19 = c02587_YR.b(C01883_LC.b("The End", new Object[0]), C05272_gP.xy);
        c02587_YR19.a(new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Change Ender Chest Color", new Object[0]), this.greenEnderChests, this.refreshSettingsPageCallback()), "sba_end_echest", this::refreshSettingsPage).b(this.greenEnderChests.isTrue(), new C02659_Zk(C01883_LC.b("Color", new Object[0]), this.changeEnderchestColor).aoL()), new C04238_alp(C01883_LC.b("Zealot Utilities", new Object[0]), "sba_end_zealot", this::refreshSettingsPage).b(new C02657_Zi(C01883_LC.b("Special Zealot Alert", new Object[0]), this.alertSpecialZealot), new C02657_Zi(C01883_LC.b("Summoning Eye Alert", new Object[0]), this.alertSummoningEye), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Change Zealot Color", new Object[0]), this.changeZealotColor, this.refreshSettingsPageCallback()), "sba_end_zealot_color", this::refreshSettingsPage).b(this.changeZealotColor.isTrue(), new C02659_Zk(C01883_LC.b("Change Zealot Color - Color", new Object[0]), this.changeZealotColorColor, false).aoL()), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Zealot Counter", new Object[0]), this.zealotCounter, this.refreshSettingsPageCallback()), "sba_end_zealot_counter", this::refreshSettingsPage).b(this.zealotCounter.isTrue(), new C02657_Zi(C01883_LC.b("Nest Only", new Object[0]), this.zealotCounterNestOnly), new C02659_Zk(C01883_LC.b("Color", new Object[0]), this.zealotCounterModColor)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Total Zealot Counter", new Object[0]), this.showTotalZealotCount, this.refreshSettingsPageCallback()), "sba_end_zealot_totalcounter", this::refreshSettingsPage).b(this.showTotalZealotCount.isTrue(), new C02659_Zk(C01883_LC.b("Color", new Object[0]), this.totalZealotCountColor)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Summoning Eye Counter", new Object[0]), this.showSummoningEyeCount, this.refreshSettingsPageCallback()), "sba_end_zealot_summoneyecount", this::refreshSettingsPage).b(this.showSummoningEyeCount.isTrue(), new C02659_Zk(C01883_LC.b("Color", new Object[0]), this.summoningEyeCountColor)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Average Zealots Per Eye Counter", new Object[0]), this.showShowAverageZealotsPerEye, this.refreshSettingsPageCallback()), "sba_end_zealot_avgzealoteyes", this::refreshSettingsPage).b(this.showShowAverageZealotsPerEye.isTrue(), new C02659_Zk(C01883_LC.b("Color", new Object[0]), this.showAverageZealotsPerEyeColor))).b(this.zealotCounter.getValue() != false || this.showTotalZealotCount.getValue() != false || this.showSummoningEyeCount.getValue() != false || this.showShowAverageZealotsPerEye.getValue() != false, new C02584_YO[]{new C02657_Zi(C01883_LC.b("Zealot Counters - End Only", new Object[0]), this.zealotCounterEndOnly).ff("zealotCounterEndOnly")}).c(C01883_LC.b("Reset Zealot Counter", new Object[0]), () -> {
            C05823_qk c05823_qk = new C05823_qk(C01883_LC.b("Reset Zealot Counter", new Object[0]), C01883_LC.b("Are you sure you want to reset your zealot counter?", new Object[0]), C01883_LC.b("Yes", new Object[0]), C01883_LC.b("No", new Object[0]), bl -> {
                if (!bl.booleanValue()) {
                    return;
                }
                PersistentValuesManager.a a2 = bhr.aFf();
                a2.aFh();
                bhr.save();
            });
            C05125_db.getInstance().fI().a((C06223_yM)c05823_qk, true);
        }), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Endstone Protector Display", new Object[0]), this.showEndstoneProtectorDisplay, this.refreshSettingsPageCallback()), "sba_end_endstoneprotect", this::refreshSettingsPage).b((boolean)this.showEndstoneProtectorDisplay.getValue(), new C02659_Zk(C01883_LC.b("Color", new Object[0]), this.endstoneProtectorDisplayColor)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Dragon Tracker Display", new Object[0]), this.showDragonTracker, this.refreshSettings), "sba_end_dragontracker", this::refreshSettingsPage).b((boolean)this.showDragonTracker.getValue(), new C02657_Zi(C01883_LC.b("Nest Only", new Object[0]), this.showDragonTrackerNestOnly), new C02657_Zi(C01883_LC.b("Color By Rarity", new Object[0]), this.dragonTrackerColorByRarity), new C02659_Zk(C01883_LC.b("Color", new Object[0]), this.dragonTrackerColor)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Highlight Ender Nodes", new Object[0]), this.highlightEnderNodes, this.refreshSettingsPageCallback()), "sba_end_endnodes", this::refreshSettingsPage).b((boolean)this.highlightEnderNodes.getValue(), new C02659_Zk(C01883_LC.b("Color", new Object[0]), this.endNodeColor).aoL())).a(this.a(C04053_aiP.END));
        C02584_YO<?, ?>[] c02584_YOArray9 = this.a(C04053_aiP.END_OTHER);
        if (c02584_YOArray9.length > 0) {
            c02587_YR18.a(new C02584_YO[]{new C04238_alp(C01883_LC.b("Other", new Object[0]), (MutableBoolean)null, null).b(c02584_YOArray9)});
        }
        C02587_YR c02587_YR20 = c02587_YR.b(C01883_LC.b("Crimson Isle", new Object[0]), C05272_gP.xN);
        c02587_YR20.a(new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Crimson Isle Map", new Object[0]), this.enableCrimsonIsleMap, this.refreshSettings), "sba_crimsonisle_map", this::refreshSettingsPage).b(this.enableCrimsonIsleMap.isTrue(), new C02659_Zk(C01883_LC.b("Marker Color", new Object[0]), this.crimsonMapMarkerColor).aoL(), new C02661_Zm(C01883_LC.b("Marker Scale", new Object[0]), this.crimsonMapMarkerScale, 0.5f, 2.5f, 0.1f)), new C04238_alp(C01883_LC.b("Blaze Slayer", new Object[0]), "sba_crimsonisle_blazeslayer", this::refreshSettingsPage).b(new C02657_Zi(C01883_LC.b("Alert Fire Pillar", new Object[0]), this.alertFirePillar), new C02657_Zi(C01883_LC.b("Fire Pillar Red Screen", new Object[0]), this.firePillarRedScreen), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Highlight Fire Pillar", new Object[0]), this.firePillarHighlight, this.refreshSettings), "sba_crimsonisle_blazeslayer_pillarhighlight", this::refreshSettingsPage).b(this.firePillarHighlight.isTrue(), new C02659_Zk(C01883_LC.b("Color", new Object[0]), this.firePillarHighlightColor)), new C02657_Zi(C01883_LC.b("Alert Fire Pit", new Object[0]), this.alertFirePit), new C02657_Zi(C01883_LC.b("Fire Pit Red Screen", new Object[0]), this.firePitRedScreen), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Highlight Fire Pit", new Object[0]), this.firePitHighlight, this.refreshSettings), "sba_crimsonisle_blazeslayer_firepithighlight", this::refreshSettingsPage).b(this.firePitHighlight.isTrue(), new C02659_Zk(C01883_LC.b("Color", new Object[0]), this.firePitHighlightColor))), new C04238_alp(C01883_LC.b("Dojo Utilities", new Object[0]), "sba_crimsonisle_dojo", this::refreshSettingsPage).b(new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Dojo Mastery Helper", new Object[0]), this.dojoMasteryHelper, this.refreshSettings), "sba_crimsonisle_dojo_mastery", this::refreshSettingsPage).b(this.dojoMasteryHelper.isTrue(), new C02657_Zi(C01883_LC.b("Green When Low Time (ping accounted)", new Object[0]), this.dojoMasteryHelperGreen)), new C02657_Zi(C01883_LC.b("Dojo Discipline Helper", new Object[0]), this.dojoDisciplineHelper), new C02657_Zi(C01883_LC.b("Dojo Tenacity Helper", new Object[0]), this.dojoTenacityHelper), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Dojo Control Helper", new Object[0]), this.dojoControlHelper, this.refreshSettings), "sba_crimsonisle_dojo_control", this::refreshSettingsPage).b(this.dojoControlHelper.isTrue(), new C02657_Zi(C01883_LC.b("Account For Ping", new Object[0]), this.dojoControlHelperPingAccounting), new C02657_Zi(C01883_LC.b("Highlight On Hover", new Object[0]), this.dojoControlHelperHighlightHover)), new C02657_Zi(C01883_LC.b("Dojo Swiftness Helper", new Object[0]), this.dojoSwiftnessHelper)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Corruption Totem Expiration Timer", new Object[0]), this.corruptionTotemTimerEnabled, this.refreshSettings), "sba_crimsonisle_corruptiontotem", this::refreshSettingsPage).b(this.corruptionTotemTimerEnabled.isTrue(), new C02661_Zm(C01883_LC.b("Seconds Left Before Alert", new Object[0]), this.totemTimeLeftForAlert, 5.0f, 30.0f, 1.0f))).a(this.a(C04053_aiP.CRIMSON_ISLE)).a(new C02584_YO[]{new C04238_alp(C01883_LC.b("Other", new Object[0]), (MutableBoolean)null, null).b(new C02657_Zi(C01883_LC.b("Show Hostage Waypoints", new Object[0]), this.showHostageWaypoints), new C02657_Zi(C01883_LC.b("Magma Boss Warning", new Object[0]), this.alertMagmaBoss, this.refreshSettingsPageCallback()), new C02657_Zi(C01883_LC.b("Crimson Isle Miniboss Respawn Alert", new Object[0]), this.crimsonMinibossRespawnNotif)).b(this.a(C04053_aiP.CRIMSON_ISLE_OTHER))});
        C02587_YR c02587_YR21 = c02587_YR.b(C01883_LC.b("Kuudra", new Object[0]), C05272_gP.xO);
        c02587_YR21.a(new C02584_YO[]{new C04238_alp("Waypoints", "sba_kuudra_waypoints", this::refreshSettingsPage).b(new C02657_Zi(C01883_LC.b("Kuudra Supply Waypoints", new Object[0]), this.showKuudraSupplyWaypoints), new C02657_Zi(C01883_LC.b("Kuudra Supply Piles", new Object[0]), this.showKuudraSupplyPiles), new C02657_Zi(C01883_LC.b("Kuudra Pearl Markers", new Object[0]), this.showKuudraPearlMarkers))}).a(this.a(C04053_aiP.KUUDRA)).a(new C02584_YO[]{new C04238_alp(C01883_LC.b("Other", new Object[0]), (MutableBoolean)null, null).b(new C02657_Zi(C01883_LC.b("Kuudra HP", new Object[0]), this.showKuudraHp), new C02657_Zi(C01883_LC.b("Kuudra Dropship Alert", new Object[0]), this.showKuudraDropshipAlert), new C02657_Zi(C01883_LC.b("Kuudra Splits", new Object[0]), this.enableKuudraTimers), new C02657_Zi(C01883_LC.b("Kuudra Clean Visuals", new Object[0]), this.kuudraCleanVisuals), new C02657_Zi(C01883_LC.b("Kuudra Fresh Tools Visuals", new Object[0]), this.kuudraFreshToolsVisual)).b(this.a(C04053_aiP.KUUDRA_OTHER))});
        C02587_YR c02587_YR22 = c02587_YR.b(C01883_LC.b("Rift", new Object[0]), C05272_gP.xP);
        c02587_YR22.a(new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Rift Map", new Object[0]), this.showRiftMap, this.refreshSettings).ff("showRiftMap"), "sba_rift_map", this::refreshSettingsPage).b(this.showRiftMap.isTrue(), new C02659_Zk(C01883_LC.b("Marker Color", new Object[0]), this.riftMapMarkerColor).aoL(), new C02661_Zm(C01883_LC.b("Marker Scale", new Object[0]), this.riftMapMarkerScale, 0.5f, 2.5f, 0.1f)), new C04238_alp(C01883_LC.b("Rift HUDs", new Object[0]), "sba_rift_huds", this::refreshSettingsPage).b(new C02584_YO[]{new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Rift Timer Bar", new Object[0]), this.enableRiftTimerBar, this.refreshSettings).ff("enableRiftTimerBar"), "sba_rift_timer_bar", this::refreshSettingsPage).b(this.enableRiftTimerBar.isTrue(), new C02584_YO[]{new C02658_Zj(C01883_LC.b("Color", new Object[0]), this.riftTimerBarColor, c02489_WZ -> {
            this.riftTimerBarColor = c02489_WZ;
        }).ff("riftTimerBarColor")}), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Rift Timer Text", new Object[0]), this.enableRiftTimerText, this.refreshSettings).ff("enableRiftTimerText"), "sba_rift_timer_text", this::refreshSettingsPage).b(this.enableRiftTimerText.isTrue(), new C02584_YO[]{new C02658_Zj(C01883_LC.b("Rift Timer Text - Color", new Object[0]), this.riftTimerTextColor, c02489_WZ -> {
            this.riftTimerTextColor = c02489_WZ;
        }).ff("riftTimerTextColor")}), new C02657_Zi(C01883_LC.b("Hide Experience Bar In Rift", new Object[0]), this.hideExperienceBarInRift).ff("hideExperienceBarInRift"), new C02657_Zi(C01883_LC.b("Hide (Custom) Health Bar In Rift", new Object[0]), C01883_LC.b("Bar Will Still Show In Vampire Slayer", new Object[0]), this.hideHealthBarInRift).ff("hideHealthBarInRift"), new C02657_Zi(C01883_LC.b("Hide (Vanilla) Health Bar In Rift", new Object[0]), C01883_LC.b("Bar Will Still Show In Vampire Slayer", new Object[0]), this.hideVanillaHealthBarInRift).ff("hideVanillaHealthBarInRift")}), new C04238_alp(C01883_LC.b("Solvers", new Object[0]), "sba_rift_solvers", this::refreshSettingsPage).b(new C02657_Zi(C01883_LC.b("Mirrorverse", new Object[0]), this.mirrorVerseSolverEnabled), new C02657_Zi(C01883_LC.b("Two Player Enigma Puzzle", new Object[0]), this.twoPlayerEnigmaPuzzleEnabled), new C02657_Zi(C01883_LC.b("Rune Tree", new Object[0]), this.riftRuneTreeSolver), this.riftWizardman4InARow.B(this::refreshSettingsPage)), new C04238_alp(C01883_LC.b("Helpers", new Object[0]), "sba_rift_helpers", this::refreshSettingsPage).b(new C02657_Zi(C01883_LC.b("Mushroom Collect", new Object[0]), this.mushroomCollectHelperEnabled), new C02657_Zi(C01883_LC.b("Rift Kloon Terminal", new Object[0]), this.riftTerminalHelper), new C02657_Zi(C01883_LC.b("Rift 56 Buttons", new Object[0]), this.riftButtonsHelper)), new C04238_alp(C01883_LC.b("Waypoints", new Object[0]), "sba_rift_waypoints", this::refreshSettingsPage).b(new C02657_Zi(C01883_LC.b("Enigma Soul", new Object[0]), this.riftEnigmaSoulWaypoints), new C02657_Zi(C01883_LC.b("Dead Cat", new Object[0]), this.riftDeadCatWaypoints)), new C04238_alp(C01883_LC.b("Highlights", new Object[0]), "sba_rift_highlights", this::refreshSettingsPage).b(new C02657_Zi(C01883_LC.b("Orb Center", new Object[0]), this.riftOrbHelper), new C02657_Zi(C01883_LC.b("Odonata", new Object[0]), this.riftOdonataHighlight), new C02657_Zi(C01883_LC.b("Leech Boss Safe Location", new Object[0]), this.riftLeechSafe))).a(this.a(C04053_aiP.RIFT));
        C02584_YO<?, ?>[] c02584_YOArray10 = this.a(C04053_aiP.RIFT_OTHER);
        if (c02584_YOArray10.length > 0) {
            c02587_YR18.a(new C02584_YO[]{new C04238_alp(C01883_LC.b("Other", new Object[0]), (MutableBoolean)null, null).b(c02584_YOArray10)});
        }
        C02587_YR c02587_YR23 = c02587_YR.b(C01883_LC.b("Farming", new Object[0]), C05272_gP.xQ);
        c02587_YR23.a(new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Crop Milestone Tracker", new Object[0]), this.enableCropMilestoneTracker, this.refreshSettings).ff("enableCropMilestoneTracker"), "sba_farming_cropmilestone", this::refreshSettingsPage).b(this.enableCropMilestoneTracker.isTrue(), new C02665_Zq(C01883_LC.b("Reset Tracker Keybind", new Object[0]), this.resetCropMilestoneTracker)), new C04238_alp((C02584_YO)new C02657_Zi(C01883_LC.b("Mouse Lock", new Object[0]), C01883_LC.b("Locks your in-game mouse so that it does not move anymore to make farming easier.", new Object[0]), this.mouseLock, this.refreshSettings), "sba_farming_mouse_lock", this::refreshSettingsPage).b(this.mouseLock.isTrue(), new C02665_Zq(C01883_LC.b("Toggle Mouse Lock", new Object[0]), this.toggleMouseLockKeybind), new C02668_Zt(C01883_LC.b("Mouse Lock Warning Text", new Object[0]), C01883_LC.b("Shows a warning if you have mouse lock enabled. This can be moved & resized just like other mods.", new Object[0]), this.mouseLockWarningColor))).a(this.a(C04053_aiP.FARMING)).a((C02584_YO<?, ?>)new C04238_alp(C01883_LC.b("Other", new Object[0]), (MutableBoolean)null, null).b(new C02657_Zi(C01883_LC.b("Easy Visitor BZ Grab", new Object[0]), this.easyVisitorBzGrabEnabled), new C02657_Zi(C01883_LC.b("Skymart Copper Values", new Object[0]), this.enableSkymartCopperValues), new C02657_Zi(C01883_LC.b("Visitor Copper Values", new Object[0]), this.enableVisitorCopperValues)).b(this.a(C04053_aiP.FARMING_OTHER)));
        return c02585_YP.r(this);
    }

    private C02584_YO<?, ?>[] a(C04053_aiP c04053_aiP2) {
        return this.biC.computeIfAbsent(c04053_aiP2, c04053_aiP -> new ArrayList()).stream().flatMap(c04054_aiQ -> c04054_aiQ.D(this::refreshSettingsPage).stream()).collect(Collectors.toList()).toArray(new C02584_YO[0]);
    }

    @Override
    public void onEvent(Event event, C04045_aiH.N05172_a n05172_a) {
        Class<?> clazz = event.getClass();
        if (this.registeredEvents.contains(clazz)) {
            for (C04054_aiQ c04054_aiQ : this.biB) {
                c04054_aiQ.b(n05172_a, event, clazz);
            }
        }
        super.onEvent(event, n05172_a);
    }

    @Override
    public void onEvent(Event event) {
        C05244_fo c05244_fo;
        Object object;
        if (C04617_asx.isOnSkyblock() && event instanceof C05221_fR) {
            C04279_amd.b((C05221_fR)event);
        }
        if (event instanceof C05250_fu) {
            C04279_amd.B(((C05250_fu)event).kw());
        }
        if (event instanceof C05223_fT) {
            this.deadCatWaypoints.KO();
            this.enigmaSoulWaypoints.KO();
            C04279_amd.KO();
            if (C04617_asx.isInDungeon()) {
                if (this.enableBlazeSolver.isTrue()) {
                    this.blazeRoomSolver.tick();
                }
                if (this.enableSilverfishPathSolver.getValue().booleanValue()) {
                    this.silverfishPathSolver.run();
                }
                if (this.enableTicTacToeSolver.getValue().booleanValue()) {
                    this.ticTacToeSolver.run();
                }
                if (this.enableWaterRoomSolver.getValue().booleanValue()) {
                    this.waterRoomSolver.run();
                }
                if (this.enableIceFillSolver.isTrue()) {
                    this.iceFillSolver.aZu();
                }
                if (this.enableBoulderSolver.isTrue()) {
                    this.boulderSolver.aZC();
                }
            }
            if (this.gemstoneWaypoints.isEnabled()) {
                this.gemstoneWaypoints.KO();
            }
        }
        if (event instanceof C05228_fY) {
            float f2 = C05125_db.minecraft.US().akf();
            this.deadCatWaypoints.cZ(f2);
            this.enigmaSoulWaypoints.cZ(f2);
            bik.cZ(f2);
            C04279_amd.cZ(f2);
            if (C04617_asx.isInDungeon()) {
                if (this.enableSilverfishPathSolver.getValue().booleanValue()) {
                    this.silverfishPathSolver.render();
                }
                if (this.enableWeirdosRiddleSolver.isTrue()) {
                    this.weirdosRiddleSolver.aVe();
                }
                if (this.enableBlazeSolver.isTrue()) {
                    this.blazeRoomSolver.cM(f2);
                }
                if (this.enableTicTacToeSolver.isTrue()) {
                    this.ticTacToeSolver.render();
                }
                if (this.enableWaterRoomSolver.isTrue()) {
                    this.waterRoomSolver.cM(f2);
                }
                if (this.enableIceFillSolver.isTrue()) {
                    this.iceFillSolver.render();
                }
                if (this.enableBoulderSolver.isTrue()) {
                    this.boulderSolver.aZD();
                }
                if (this.enableTerminalSolver.isTrue()) {
                    this.terminalSolver.cM(f2);
                }
                if (this.dungeonSecretDisplay.isTrue()) {
                    this.dungeonSecretWaypoints.render();
                }
            }
            if (this.findFairySouls.isTrue()) {
                this.fairySoulWaypoints.render();
            }
            if (this.enableGemstoneWaypoints.isTrue()) {
                this.gemstoneWaypoints.render();
            }
            if (this.showDwarvenMinesWaypoints.isTrue()) {
                this.dwarvenMinesWaypoints.render();
            }
        }
        if (event instanceof C05206_fC) {
            this.alertsColor.awr();
            this.minionWarningsColor.awr();
            this.magmaBossTimerColor.awr();
            this.darkAuctionTimerColor.awr();
            this.jacobsContestTimerColor.awr();
            this.fairySoulWaypointColor.awr();
            this.radiusShowcaseColor.awr();
            this.slayerIndicatorBarColor.awr();
            this.zealotCounterModColor.awr();
            this.totalZealotCountColor.awr();
            this.summoningEyeCountColor.awr();
            this.showAverageZealotsPerEyeColor.awr();
            this.birchParkRainmakerTimerColor.awr();
            this.combatTimerDisplayColor.awr();
            this.endstoneProtectorDisplayColor.awr();
            this.baitListColor.awr();
            this.changeZealotColorColor.awr();
            this.changeEnderchestColor.awr();
            this.healingCircleOverlayColor.awr();
            this.dungeonMapBorderColor.awr();
            this.collectedEssencesDisplayColor.awr();
            this.dungeonDeathCounterColor.awr();
            this.dungeonMilestoneColor.awr();
            this.dungeonMilestoneValueColor.awr();
            this.dungeonSecretsColor.awr();
            this.showBuildersWandOverlayColor.awr();
            this.showBuildersRulerOverlayColor.awr();
            this.showBuildersRulerOverlayRemoveColor.awr();
            this.dragonTrackerColor.awr();
            this.voidgloomBeaconColor.awr();
            this.voidgloomSkullColor.awr();
            this.expGlobeInnerColor.awr();
            this.expGlobeExpColor.awr();
            this.expGlobeBorderColor.awr();
            this.healersHudHeaderColor.awr();
            this.healersHudNamesColor.awr();
            this.healersHudCooldownColor.awr();
            this.healersHudReviveReadyColor.awr();
            this.boosterCookieTimerColor.awr();
            this.blazeLargeTextColor.awr();
            this.blazeSmallTextColor.awr();
            this.weirdosChestBorderColor.awr();
            this.tictactoeIndicatorColor.awr();
            this.teleportPadSolverOutlineColor.awr();
            this.teleportPadSolverCorrectColor.awr();
            this.waterPathColor.awr();
            this.iceFillSolverColor.awr();
            this.boulderSolverIndicatorColor.awr();
            this.terminalSolverIndicatorColor.awr();
            this.terminalSolverArrowPuzzleTextColor.awr();
            this.experimentationSolverColor.awr();
            this.dwarvenMinesMapColor.awr();
            this.puzzlerSolverColor.awr();
            if (this.dwarvenMinesWaypointBackground.isEnabled()) {
                this.dwarvenMinesWaypointBackground.awr();
            }
            this.dungeonSecretTextColor.awr();
            this.dungeonSecretBGColor.awr();
            this.dwarvenMinesWaypointText.awr();
            this.dwarvenMinesWaypointsDistanceColor.awr();
            this.prehistoricTextColor.awr();
            this.miningPassColor.awr();
            this.breadCrumbsLineColor.awr();
            this.breadCrumbsColor.awr();
            this.abilityCooldownColor.awr();
            this.jungleAxeAOEIndicatorColor.awr();
            this.globalColor.awr();
            this.globalMaxColor.awr();
            this.defaultEnchantColor.awr();
            this.dungeonScoreCalculatorColor.awr();
            this.crimsonMapMarkerColor.awr();
            this.firePillarHighlightColor.awr();
            this.firePitHighlightColor.awr();
            this.fishBobTimerTextColor.awr();
            this.guiSearchColor.awr();
            if (this.aDf()) {
                this.cracakedStoneBrickColor.awr();
                this.batColor.awr();
                this.chestColor.awr();
                this.trappedChestColor.awr();
                this.tripwireColor.awr();
                this.dispenserColor.awr();
            }
            this.showFallenStarTimerColor.awr();
        }
        if (event instanceof C05212_fI) {
            C05125_db.getInstance().getActiveModProfile().getShowPing().e(event);
        }
        if (event instanceof C05246_fq) {
            C05125_db.getInstance().getActiveModProfile().getShowPing().e(event);
            if (++bix % 20 == 0) {
                this.aDc().aQl();
            }
            if (bix % 5 == 0) {
                C04617_asx.updateLocation();
                C04612_ass.update();
                C03255_aKw c03255_aKw = C05125_db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector();
                object = c03255_aKw.bEc();
                if (object != null && (this.biH == null || this.biH.equals(object))) {
                    C04322_anT.aQQ();
                    this.biH = object;
                }
                if (this.hideOtherPlayersPresents.isTrue()) {
                    C04322_anT.aQR();
                }
                this.totemOfCorruptionTimer.aZr();
            } else if (bix > 20) {
                C06436_H.aGF().aGG();
                bix = 1;
            }
        }
        if (event instanceof C05165_eO && this.isEnabled()) {
            Matcher matcher;
            Object object2;
            C05165_eO c05165_eO = (C05165_eO)event;
            if (C04617_asx.isInDungeon() && c05165_eO.kE() != null) {
                this.aCS().jc(C02489_WZ.getTextWithoutFormattingCodes(c05165_eO.kE().ajp()));
            }
            object = C02489_WZ.getTextWithoutFormattingCodes(((C05165_eO)event).kE().ajp());
            if (C04617_asx.getCurrentLocation() == C04617_asx.KUUDRAS_HOLLOW) {
                this.kuudraTimers.jc((String)object);
            }
            this.fairySoulWaypoints.A(((C05165_eO)event).kE());
            this.dwarvenMinesScoreboard.hB((String)object);
            this.deadCatWaypoints.in((String)object);
            this.enigmaSoulWaypoints.in((String)object);
            if (this.autoAcceptRepartyInvites.isTrue() && C04617_asx.isOnSkyblock()) {
                long l = System.currentTimeMillis();
                if (this.biE != null && this.biF < l - 20000L) {
                    this.biE = null;
                }
                if (((Matcher)(object2 = bgS.matcher((CharSequence)object))).matches()) {
                    this.biE = ((Matcher)object2).group(1);
                    this.biF = l;
                } else if (this.biE != null && ((Matcher)(object2 = aVx.matcher((CharSequence)object))).matches() && this.biE.equals(((Matcher)object2).group(1))) {
                    C05125_db.minecraft.UQ().dP("/party accept " + this.biE);
                    this.biE = null;
                }
            }
            if (this.enableWeirdosRiddleSolver.isTrue() && C04617_asx.isInDungeon() && ((String)object).startsWith("[NPC] ")) {
                this.weirdosRiddleSolver.A(((C05165_eO)event).kE());
            }
            if (this.disableDungeonsNPCMessages.isTrue() && C04617_asx.isInDungeon()) {
                if (((String)object).startsWith("[NPC] ")) {
                    String string;
                    String[] stringArray = ((String)object).split(" ");
                    if (stringArray.length > 1 && stringArray[1].endsWith(":") && (string = stringArray[1].replace(":", "")).equalsIgnoreCase("Mort")) {
                        event.setCancelled(true);
                    }
                } else if (((String)object).startsWith("[BOSS] ")) {
                    event.setCancelled(true);
                }
            }
            if (this.enableTriviaAskerSolver.isTrue()) {
                this.triviaAskerSolver.A(((C05165_eO)event).kE());
            }
            if (this.showAutomatonParts.isTrue()) {
                this.automatonPartsDisplay.jF((String)object);
            }
            if (this.showAbilityCooldownTimer.isTrue()) {
                this.abilityCooldownTimer.e((C05165_eO)event);
            }
            if (this.crimsonMinibossRespawnNotif.isTrue() && (matcher = bgU.matcher((CharSequence)object)).matches()) {
                int n = biz;
                object2 = C06944_ad.mt(matcher.group("boss"));
                C05125_db.jp.b(() -> this.h(n, (String)object2), 110000L);
            }
            if (!event.isCancelled() && this.adBlock.iI((String)object)) {
                event.setCancelled(true);
            }
        }
        if (event instanceof C05244_fo && (c05244_fo = (C05244_fo)event).kw().lb()) {
            this.dungeonTimers.aXA();
            ++biz;
            biy = System.currentTimeMillis();
            bhv.reset();
            this.waterRoomSolver.aZR();
            C04279_amd.aMr();
            this.blazeRoomSolver.reset();
            this.iceFillSolver.reset();
            object = C05685_oE.tx();
            if (object != null) {
                C05685_oE.a(null);
                C05125_db.minecraft.UQ().dP("/warp " + ((C04455_apu)((Object)object)).getWarpName());
            }
            C04619_asz.baT().clear();
            if (this.trackGemstoneMine.isTrue()) {
                this.gemstoneMineTracker.aYf();
            }
            if (this.biI) {
                this.biI = false;
                C05125_db.jp.b(() -> C05125_db.getInstance().fI().a((C06223_yM)new C05823_qk(C01883_LC.b("Something is broken!", new Object[0]), C01883_LC.b("A developer made a mistake and some skyblock features failed to load!{0}Please make a bug report with the button at the bottom of the launcher!", "\n"), C01883_LC.b("Confirm", new Object[0]), null, null), true), 1000L);
            }
        }
        if (event instanceof C05172_eV) {
            C05172_eV c05172_eV = (C05172_eV)event;
            if (C04617_asx.isInDungeon() && this.enableBlazeSolver.isTrue() && c05172_eV.kw().WU()) {
                this.blazeRoomSolver.aZt();
            }
        }
        if (event instanceof C05174_eX) {
            C04619_asz.baT().remove(((C05174_eX)event).kw().WM());
            if (C04617_asx.isInDungeon() && this.enableBlazeSolver.isTrue() && ((C05174_eX)event).kw().WU()) {
                this.blazeRoomSolver.aZt();
            }
        }
        if (this.creeperRoom.doCreeperRoom.isTrue()) {
            this.creeperRoom.onEvent(event);
        }
        super.onEvent(event);
    }

    public void M(List<C02613_Yr> list) {
        list.add(this.darkAuctionTimer);
        list.add(this.jacobsContestTimer);
        list.add(this.skeletonHelmetCounter);
        list.add(this.healthBar);
        list.add(this.riftTimeBar);
        list.add(this.riftTimeTextBar);
        list.add(this.manaBar);
        list.add(this.skillBar);
        list.add(this.manaTextBar);
        list.add(this.healthTextBar);
        list.add(this.defenceTextBar);
        list.add(this.defencePercentageBar);
        list.add(this.healthUpdatesBar);
        list.add(this.speedPercentageBar);
        list.add(this.skillTextBar);
        list.add(this.itemPickupLogBar);
        list.add(this.slayerIndicatorBar);
        list.add(this.zealotCounterMod);
        list.add(this.powerOrbStatus);
        list.add(this.totalZealotCount);
        list.add(this.summoningEyeCount);
        list.add(this.showAverageZealotsPerEye);
        list.add(this.tickerChargesDisplay);
        list.add(this.birchParkRainmakerTimer);
        list.add(this.denRainTimer);
        list.add(this.combatTimerDisplay);
        list.add(this.endstoneProtectorDisplay);
        list.add(this.baitList);
        list.add(this.adBlock);
        list.add(this.breadCrumbs);
        list.add(this.ferocityIndicator);
        list.add(this.heartOfTheMountainShowcase);
        list.add(this.petDisplay);
        list.add(this.skymartCopperValues);
        list.add(this.bazaarHelper);
        list.add(this.dungeonProfitCalculator);
        list.add(this.bazaarSuggestions);
        list.add(this.dungeonMap);
        list.add(this.dungeonMapTwo);
        list.add(this.dungeonRoomName);
        list.add(this.dungeonCollectedEssencesDisplay);
        list.add(this.essenceDisplay);
        list.add(this.scathaDisplay);
        list.add(this.dungeonDeathCounter);
        list.add(this.dungeonMilestoneDisplay);
        list.add(this.dungeonSecrets);
        list.add(this.revenantSlayerTracker);
        list.add(this.tarantulaSlayerTracker);
        list.add(this.svenSlayerTracker);
        list.add(this.voidgloomSlayerTracker);
        list.add(this.demonlordSlayerTracker);
        list.add(this.witherImpactTimer);
        list.add(this.legionCounter);
        list.add(this.dragonTrackerDisplay);
        list.add(this.rockPetDisplay);
        list.add(this.dolphinPetCounter);
        list.add(this.triviaAskerSolver);
        list.add(this.teleportPadSolver);
        list.add(this.expGlobes);
        list.add(this.cookieBuffTimer);
        list.add(this.weirdosRiddleSolver);
        list.add(this.waterRoomSolver);
        list.add(this.experimentationTableSolver);
        list.add(this.fairySoulWaypoints);
        list.add(this.gemstoneWaypoints);
        list.add(this.terminalSolver);
        list.add(this.lividHealthDisplayMod);
        list.add(this.skyblockStatsDisplay);
        list.add(this.fishingUtilitiesDisplay);
        list.add(this.dungeonStatsDisplay);
        list.add(this.dungeonSecretWaypoints);
        list.add(this.dwarvenMinesScoreboard);
        list.add(this.drillFuelBar);
        list.add(this.soulflowShowcase);
        list.add(this.voidgloomInfo);
        list.add(this.voidgloomNukeTimer);
        list.add(this.dwarvenMinesWaypoints);
        list.add(this.automatonPartsDisplay);
        list.add(this.prehistoricEggDisplay);
        list.add(this.miningPassDisplay);
        list.add(this.dwarvenMinesMap);
        list.add(this.crystalHollowsMap);
        list.add(this.metalDetectorDisplay);
        list.add(this.treasureChestHelper);
        list.add(this.abilityCooldownTimer);
        list.add(this.invincibilityTimer);
        list.add(this.pickonimbusDurabilityDisplay);
        list.add(this.dungeonTimers);
        list.add(this.kuudraTimers);
        list.add(this.dungeonScoreCalculator);
        list.add(this.enhancedMinionMenuDisplay);
        list.add(this.bingoMod);
        list.add(this.crimsonIsleMap);
        list.add(this.jerryBoxCooldownTimer);
        list.add(this.jerryBoxTracker);
        list.add(this.gemstoneMineTracker);
        list.add(this.dropshipAlert);
        list.add(this.glowingMushroomHighlight);
        list.add(this.endNodeHighlight);
        list.add(this.mobHealthDisplay);
        list.add(this.gemstoneMiningProfit);
        list.add(this.powderMiningTracker);
        list.add(this.terminalWaypoints);
        list.add(this.chatLocation);
        list.add(this.disableEndermanTeleportation);
        list.add(this.fallenStarTimer);
        list.add(this.slayerTimer);
        list.add(this.potionEffectsDisplay);
        list.add(this.fishingRodCastTimer);
        list.add(this.cropMilestoneTracker);
        list.add(this.skillExpTracker);
        list.add(this.riftMap);
        list.add(this.lobbyDay);
        list.add(this.mouseLockMod);
        list.add(this.toxicArrowPoisonCounter);
        list.add(this.totemOfCorruptionTimer);
        list.add(this.blessingDisplay);
        list.add(this.chestWorth);
    }

    public boolean r(C02367_UJ c02367_UJ) {
        if (c02367_UJ.WP() && c02367_UJ.WQ()) {
            boolean bl;
            boolean bl2 = bl = this.hideNonCrits.getValue() != false || this.formatDamage.getValue() != false;
            if (bl) {
                String string = C02489_WZ.getTextWithoutFormattingCodes(c02367_UJ.WR());
                String string2 = c02367_UJ.WR().replace("\u00a7r", "");
                Matcher matcher = bgP.matcher(string);
                boolean bl3 = string.startsWith("\u2727");
                if (this.hideNonCrits.isTrue() && !bl3 && bgT.matcher(string).matches()) {
                    return false;
                }
                if (!matcher.matches()) {
                    return true;
                }
                if (this.formatDamage.isTrue()) {
                    long l;
                    String string3 = matcher.group("damage");
                    string3 = string3.replace(",", "");
                    StringBuilder stringBuilder = new StringBuilder();
                    if (this.damageFormat == N05215_a.TRUNCATED) {
                        try {
                            string = C07015_bv.aL(Long.parseLong(string3));
                        }
                        catch (NumberFormatException numberFormatException) {
                            LOGGER.error("Failed to parse damage", (Throwable)numberFormatException);
                            return true;
                        }
                    }
                    if (this.damageFormat == N05215_a.ROUNDED) {
                        try {
                            string = C07015_bv.aK(Long.parseLong(string3));
                        }
                        catch (NumberFormatException numberFormatException) {
                            LOGGER.error("Failed to parse damage", (Throwable)numberFormatException);
                            return true;
                        }
                    }
                    try {
                        l = Integer.parseInt(string3);
                    }
                    catch (NumberFormatException numberFormatException) {
                        LOGGER.error("Failed to parse damage", (Throwable)numberFormatException);
                        return true;
                    }
                    double d2 = Math.pow(10.0, Math.floor(Math.log10(l) - 1.0));
                    double d3 = Math.floor(((double)l + d2 / 2.0) / d2) * d2;
                    string = "" + (long)d3;
                    if (!bl3) {
                        stringBuilder.append("\u00a77").append(string);
                    } else {
                        char[] cArray = string.toCharArray();
                        stringBuilder.append("\u2727");
                        for (int i = 0; i < cArray.length; ++i) {
                            if (i == 1) {
                                stringBuilder.append("\u00a7e");
                            } else if (i == 2) {
                                stringBuilder.append("\u00a76");
                            } else if (i > 0) {
                                stringBuilder.append("\u00a7c");
                            }
                            stringBuilder.append(cArray[i]);
                        }
                        stringBuilder.append("\u00a7r\u2727");
                    }
                    c02367_UJ.dO(stringBuilder.append("\u00a7r").toString());
                    return true;
                }
            }
        }
        return true;
    }

    public void aCx() {
        C03255_aKw c03255_aKw = C05125_db.iS;
        if (c03255_aKw.bEg() == null || c03255_aKw.bEf() == null) {
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("You are not in a party!", new Object[0])).lN(C01883_LC.b("Reparty only works if you are in a party!", new Object[0])).hw(true).a(C03056_aHI.N04018_a.WARNING).byT());
            return;
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return;
        }
        String string = C02489_WZ.getTextWithoutFormattingCodes(c02374_UQ.getName());
        if (c03255_aKw.bEf().equals(string)) {
            int n = 1;
            C05125_db.jp.a(() -> {
                if (C04617_asx.isOnSkyblock()) {
                    C05125_db.minecraft.UQ().dP("/party disband");
                }
            }, 500L * (long)n++);
            for (String string2 : c03255_aKw.bEg()) {
                if (string2.equals(C05125_db.minecraft.UQ().getName())) continue;
                C05125_db.jp.a(() -> {
                    if (C04617_asx.isOnSkyblock()) {
                        C05125_db.minecraft.UQ().dP("/party invite " + string2);
                    }
                }, 500L * (long)n++);
            }
        } else {
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("You are not the party leader!", new Object[0])).lN(C01883_LC.b("Only the party leader can reparty!", new Object[0])).hw(true).a(C03056_aHI.N04018_a.WARNING).byT());
        }
    }

    public C04529_arO aCy() {
        return this.boulderSolver;
    }

    public boolean aCz() {
        return this.glowingDroppedItems.isTrue() && !C02470_WG.aid();
    }

    public C04421_apM aCA() {
        return this.bazaarHelper;
    }

    public C06523_aa aCB() {
        return this.petDisplay;
    }

    public C04258_amI aCC() {
        return this.skymartCopperValues;
    }

    public boolean aCD() {
        return this.isEnabled() && this.preventDropSellRareItems.isTrue();
    }

    public boolean aCE() {
        if (C04469_aqH.aWS()) {
            return false;
        }
        return this.isEnabled() && this.lockInventorySlots.isTrue();
    }

    public boolean aCF() {
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        if (c04083_ait.storageOverlayLockedSlots.getValue() == 2) {
            return false;
        }
        return this.isEnabled() && this.lockInventorySlots.isTrue();
    }

    public boolean aCG() {
        return this.isEnabled() && this.bindInventorySlots.isTrue();
    }

    public C05295_gm aCH() {
        return this.lockInventorySlotKeybinding;
    }

    public C06574_f aCI() {
        return this.birchParkRainmakerTimer;
    }

    public C06587_s aCJ() {
        return this.dungeonMap;
    }

    public C04232_alj aCK() {
        return this.mapSettings;
    }

    public C06539_aq aCL() {
        return this.terminalSolver;
    }

    public C06592_x aCM() {
        return this.dungeonSecretWaypoints;
    }

    public C04531_arQ aCN() {
        return this.experimentationTableSolver;
    }

    public C06585_q aCO() {
        return this.dungeonCollectedEssencesDisplay;
    }

    public C06490_F aCP() {
        return this.essenceDisplay;
    }

    public C06529_ag aCQ() {
        return this.scathaDisplay;
    }

    public C04536_arV aCR() {
        return this.teleportPadSolver;
    }

    public C04474_aqM aCS() {
        return this.dungeonTimers;
    }

    public C04433_apY aCT() {
        return this.kuudraTimers;
    }

    private void aCU() {
        C05823_qk c05823_qk = new C05823_qk(C01883_LC.b("Add All Waypoints", new Object[0]), C01883_LC.b("Are you sure you want add all the waypoints?", new Object[0]), C01883_LC.b("Yes", new Object[0]), C01883_LC.b("No", new Object[0]), bl -> {
            if (!bl.booleanValue()) {
                return;
            }
            for (int i = 1; i <= 10; ++i) {
                if (this.fc(i)) continue;
                this.customDungeonWaypointColorList.add(new C06592_x.N08105_d(i, C06592_x.N08104_c.ENTRANCE));
            }
            this.refreshSettingsPage();
        });
        C05125_db.getInstance().fI().a((C06223_yM)c05823_qk, true);
    }

    private boolean fc(int n) {
        for (C06592_x.N08105_d n08105_d : this.customDungeonWaypointColorList) {
            if (n08105_d.secretNumber != n) continue;
            return true;
        }
        return false;
    }

    public boolean aCV() {
        if (C05125_db.getInstance().fr().is1_8()) {
            return this.fishingSoundIndicator.isTrue() || this.playFishNotificationSound.isTrue();
        }
        return false;
    }

    public C02797_aCO aCW() {
        return this.globalColor;
    }

    public C02797_aCO aCX() {
        return this.globalMaxColor;
    }

    public FairySoulWaypoints aCY() {
        return this.fairySoulWaypoints;
    }

    public C04600_asg aCZ() {
        return this.skyblockStatsDisplay;
    }

    public C06499_N aDa() {
        return this.fishingUtilitiesDisplay;
    }

    public C04598_ase aDb() {
        return this.dungeonStatsDisplay;
    }

    public DwarvenMinesScoreboard aDc() {
        return this.dwarvenMinesScoreboard;
    }

    public C04459_apy aDd() {
        return this.drillFuelBar;
    }

    public C06553_a aDe() {
        return this.automatonPartsDisplay;
    }

    public boolean aDf() {
        return this.isEnabled() && this.dungeonBlockColors.isTrue() && C04617_asx.isInDungeon();
    }

    public boolean aDg() {
        return this.isEnabled() && this.colorBlazeSlayer.isTrue();
    }

    public C06558_f aDh() {
        return this.crystalHollowsWaypoints;
    }

    public C06572_t aDi() {
        return this.pickonimbusDurabilityDisplay;
    }

    public C04473_aqL aDj() {
        return this.dungeonScoreCalculator;
    }

    public C06579_k aDk() {
        return this.cookieBuffTimer;
    }

    public C04521_arG aDl() {
        return this.revenantSlayerTracker;
    }

    public C06584_p aDm() {
        return this.dragonTrackerDisplay;
    }

    public C04534_arT aDn() {
        return this.iceFillSolver;
    }

    public C04537_arW aDo() {
        return this.waterRoomSolver;
    }

    public C06566_n aDp() {
        return this.gemstoneMineTracker;
    }

    public C06528_af aDq() {
        return this.rockPetDisplay;
    }

    public C06577_i aDr() {
        return this.chumBucketHider;
    }

    public C06576_h aDs() {
        return this.chatLocation;
    }

    public C06522_aJ aDt() {
        return this.zealotCounterMod;
    }

    public static C02554_Xl aDu() {
        if (bgV == null) {
            bgV = C05125_db.minecraft.Vs().T(7, 77, 34);
        }
        return bgV;
    }

    public C04522_arH aDv() {
        return this.slayerTimer;
    }

    public C06498_M aDw() {
        return this.ferocityIndicator;
    }

    public C04597_asd aDx() {
        return this.denRainTimer;
    }

    public C04545_are aDy() {
        return this.cropMilestoneTracker;
    }

    public static boolean aDz() {
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.disableRandomBossbarsF7.isTrue() && C04617_asx.isInDungeon();
    }

    public static boolean aDA() {
        return false;
    }

    @Override
    public Set<String> getToggledCategories() {
        if (this.toggledCategories == null) {
            this.toggledCategories = new HashSet();
            this.toggledCategories.add(C01883_LC.b("Slayer", new Object[0]));
            this.toggledCategories.add(C01883_LC.b("Skilling", new Object[0]));
            this.toggledCategories.add(C01883_LC.b("The End & Nether", new Object[0]));
            this.toggledCategories.add(C01883_LC.b("Combat", new Object[0]));
            this.toggledCategories.add(C01883_LC.b("General", new Object[0]));
            this.toggledCategories.add(C01883_LC.b("Modify Enchantment Colors", new Object[0]));
            this.toggledCategories.add(C01883_LC.b("HUD", new Object[0]));
            this.toggledCategories.add(C01883_LC.b("Dungeons", new Object[0]));
            this.toggledCategories.add(C01883_LC.b("Minions", new Object[0]));
        }
        return this.toggledCategories;
    }

    public Set<Integer> aDB() {
        if (C04617_asx.isInTheRift()) {
            return this.lockedSlotsRift;
        }
        return this.lockedSlots;
    }

    public Map<Integer, Integer> aDC() {
        if (C04617_asx.isInTheRift()) {
            return this.boundSlotsRift;
        }
        return this.boundSlots;
    }

    public C04414_apF aDD() {
        return this.skillTextBar;
    }

    public C04556_arp aDE() {
        return this.chestWorth;
    }

    public static boolean s(C02367_UJ c02367_UJ) {
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        if (!C04617_asx.isOnSkyblock() || !c04083_ait.isEnabled() || c04083_ait.smallPlayersEnabled.isFalse()) {
            return false;
        }
        if (c02367_UJ.lb()) {
            return c04083_ait.smallPlayersSelfEnabled.isTrue();
        }
        if (c02367_UJ.WD() && (c04083_ait.smallPlayersNoNpcs.isFalse() || !C04083_ait.h((C02374_UQ)c02367_UJ))) {
            return c04083_ait.smallPlayersOthersEnabled.isTrue();
        }
        return false;
    }

    public static float t(C02367_UJ c02367_UJ) {
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        if (c02367_UJ.lb()) {
            return c04083_ait.smallPlayersSelfScale.getValue().floatValue();
        }
        if (c02367_UJ.WD()) {
            return c04083_ait.smallPlayersOthersScale.getValue().floatValue();
        }
        return 1.0f;
    }

    private static boolean h(C02374_UQ c02374_UQ) {
        if (c02374_UQ.Zd() == null) {
            return false;
        }
        return c02374_UQ.Zd().agm() == C02464_WA.N03337_a.NEVER;
    }

    private /* synthetic */ void h(int n, String string) {
        if (n != biz || this.crimsonMinibossRespawnNotif.isFalse()) {
            return;
        }
        C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Miniboss about to respawn", new Object[0])).lN(C01883_LC.b("The {0} is going to respawn in 10s!", string)).hw(true).a(C03056_aHI.N04018_a.INFO).byT());
    }

    static {
        bgX = new C04325_anW();
        bgY = new C03542_aQR(C06436_H::he, new C04347_ans(), new JsonArray());
        bgZ = new C03542_aQR(new C04345_anq(), new C04347_ans(), new JsonArray());
        bha = new C03542_aQR(new C04346_anr(), new C04347_ans(), new JsonArray());
        bhb = new C06479_u();
        bhc = new C06484_z();
        bhd = new C06446_d();
        bhe = new C06472_n();
        bhf = new C06448_f();
        bhg = new C04602_asi();
        bhh = new C04604_ask();
        bhi = new C04605_asl();
        bhj = new C06457_k();
        bhk = new C06458_l();
        bhl = new C06476_r();
        bhm = new C06482_x();
        bhn = new C06439_K();
        bho = new C06434_F();
        bhp = new C06455_i();
        bhq = new C06456_j();
        bhr = new PersistentValuesManager();
        bhs = new C04320_anR();
        bht = new C04449_apo();
        bhu = new C06443_a();
        bhv = new C06459_m();
        bhw = new C04453_aps();
        bhx = new C06447_e();
        bhy = new C06431_C();
        bhz = new C06433_E();
        bhA = new C04265_amP();
        bhB = new C04443_api();
        bhC = new C04444_apj();
        bhD = new C06435_G();
        bhE = new C04147_akD();
        bhF = new C06481_w();
        bhG = new C06437_I();
        bhH = new C04357_aoB();
        bhI = new C04194_aky();
        bhJ = new C06478_t();
        bhK = new C04314_anL();
        bhL = new C06452_c();
        bhM = new C04301_amz();
        bhN = new C06468_h();
        bhO = new C06441_M();
        bhP = new C06453_g();
        bhQ = new C04471_aqJ();
        bhR = new C04343_ano();
        bhS = new C06537_ao();
        bhT = new C04270_amU();
        bhU = new C04271_amV();
        bhV = new C06473_o();
        bhW = new C04470_aqI();
        bhX = new C04432_apX();
        bhY = new C06444_b();
        bhZ = new C06477_s();
        bia = new C04185_akp();
        bib = new C04491_aqd();
        bic = new C04482_aqU();
        bid = new C04256_amG();
        bie = new C04262_amM();
        bif = new C06471_k();
        big = new C04386_aoe();
        bih = new C04384_aoc();
        bii = new C04382_aoa();
        bij = new C04391_aoj();
        bik = new C04387_aof();
        bil = new C04335_ang();
        bim = new C04385_aod();
        bio = new C04390_aoi();
        bip = new C04326_anX();
        biq = new C04328_anZ();
        bir = new C04280_ame();
        bis = new C04274_amY();
        bit = new C06463_c();
        biu = new C04176_akg();
        biv = new C06518_aF();
        biw = new C04253_amD();
        bix = 1;
        biy = System.currentTimeMillis();
        biz = 0;
    }

    public static enum N05215_a {
        ROUNDED(C01883_LC.cW("3 Sig Figs")),
        COMMAS(C01883_LC.cW("With Commas")),
        TRUNCATED(C01883_LC.cW("2 Decimal Places"));

        private final String name;

        private N05215_a(String string2) {
            this.name = string2;
        }

        public static N05215_a[] supportedValues() {
            return new N05215_a[]{ROUNDED, TRUNCATED};
        }
    }
}

