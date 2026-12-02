package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xi3 {

    /* JADX INFO: renamed from: a */
    public static final long f40357a = jo7.m5801h(4288059030L);

    /* JADX INFO: renamed from: b */
    public static final Set f40358b = r00.m9108q0(new String[]{"daily_mix", "artist_mix", "genre_mix", "playlist_mix", "track_radio", "discovery_mix"});

    /* JADX INFO: renamed from: c */
    public static final float f40359c = 164.0f;

    /* JADX INFO: renamed from: d */
    public static final float f40360d = 184.0f;

    /* JADX INFO: renamed from: e */
    public static final float f40361e = 10.0f;

    /* JADX INFO: renamed from: f */
    public static final float f40362f = 2.0f;

    /* JADX INFO: renamed from: g */
    public static final long f40363g = qu4.m8959o(18);

    /* JADX INFO: renamed from: h */
    public static final long f40364h = qu4.m8959o(16);

    /* JADX WARN: Code duplicated, block: B:35:0x009c  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:45:0x011d  */
    /* JADX INFO: renamed from: a */
    public static final void m12179a(String str, ob5 ob5Var, mt7 mt7Var, boolean z, k93 k93Var, int i, int i2) {
        boolean z2;
        int i3;
        boolean z3;
        boolean z4;
        lb5 lb5Var;
        boolean z5;
        k93Var.m6067d0(231639256);
        int i4 = i | (k93Var.m6070f(str) ? 4 : 2) | (k93Var.m6070f(mt7Var) ? 256 : 128);
        int i5 = i2 & 8;
        if (i5 != 0) {
            i3 = i4 | 3072;
            z2 = z;
        } else {
            z2 = z;
            i3 = i4 | (k93Var.m6072g(z2) ? 2048 : 1024);
        }
        int i6 = i3;
        if (k93Var.m6053T(i6 & 1, (i6 & 1171) != 1170)) {
            k93Var.m6058Y();
            if ((i & 1) == 0 || k93Var.m6036B()) {
                if (i5 != 0) {
                    z4 = false;
                }
                k93Var.m6091q();
                ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob5Var, mt7Var), jo7.m5801h(4280492835L), e65.f7205r);
                s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
                int iHashCode = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l = k93Var.m6082l();
                ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM11969p);
                ni1.f23866d.getClass();
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(te4.f33812a0);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c);
                tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
                tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
                tt4.m10369D(k93Var);
                tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
                lb5Var = lb5.f19503i;
                if (z4) {
                    k93Var.m6065c0(31304143);
                    lq3.m6935a(s85.m9670q(), null, ob8.m7970n(lb5Var, 36.0f), f40357a, k93Var, 3504, 0);
                    k93Var.m6090p(false);
                } else {
                    k93Var.m6065c0(31416580);
                    k93Var.m6090p(false);
                }
                if (nl8.m7654p0(str)) {
                    z5 = false;
                    k93Var.m6065c0(31561412);
                } else {
                    k93Var.m6065c0(1014545);
                    l14.m6457d(str, null, ob8.m7960d(lb5Var, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var, (i6 & 14) | 12583344, 0, 8056);
                    z5 = false;
                }
                k93Var.m6090p(z5);
                k93Var.m6090p(true);
                z3 = z4;
            } else {
                k93Var.m6056W();
            }
            z4 = z2;
            k93Var.m6091q();
            ob5 ob5VarM11969p2 = C0863x8.m11969p(e72.m2814h(ob5Var, mt7Var), jo7.m5801h(4280492835L), e65.f7205r);
            s15 s15VarM9036c2 = qz0.m9036c(fv7.f10109n, false);
            int iHashCode2 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l2 = k93Var.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM11969p2);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(te4.f33812a0);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c2);
            tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l2);
            tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode2));
            tt4.m10369D(k93Var);
            tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P2);
            lb5Var = lb5.f19503i;
            if (z4) {
                k93Var.m6065c0(31304143);
                lq3.m6935a(s85.m9670q(), null, ob8.m7970n(lb5Var, 36.0f), f40357a, k93Var, 3504, 0);
                k93Var.m6090p(false);
            } else {
                k93Var.m6065c0(31416580);
                k93Var.m6090p(false);
            }
            if (nl8.m7654p0(str)) {
                k93Var.m6065c0(1014545);
                l14.m6457d(str, null, ob8.m7960d(lb5Var, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var, (i6 & 14) | 12583344, 0, 8056);
                z5 = false;
            } else {
                z5 = false;
                k93Var.m6065c0(31561412);
            }
            k93Var.m6090p(z5);
            k93Var.m6090p(true);
            z3 = z4;
        } else {
            k93Var.m6056W();
            z3 = z2;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ol6(str, ob5Var, mt7Var, z3, i, i2, (byte) 2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m12180b(rg3 rg3Var, ob5 ob5Var, w73 w73Var, k93 k93Var, int i) {
        k93 k93Var2;
        Long lM10763a0;
        qh1 qh1Var;
        lb5 lb5Var;
        qh1 qh1Var2;
        float f;
        dc4 dc4Var;
        boolean z;
        k93 k93Var3;
        qh1 qh1Var3;
        long j;
        k93Var.m6067d0(1711705449);
        int i2 = i | (k93Var.m6070f(rg3Var) ? 4 : 2);
        if ((i & 48) == 0) {
            i2 |= k93Var.m6070f(ob5Var) ? 32 : 16;
        }
        int i3 = i2 | (k93Var.m6074h(w73Var) ? 256 : 128);
        if (k93Var.m6053T(i3 & 1, (i3 & 147) != 146)) {
            boolean zM6070f = k93Var.m6070f(rg3Var.f30447n);
            Object objM6051Q = k93Var.m6051Q();
            if (zM6070f || objM6051Q == ti1.f33974a) {
                String str = rg3Var.f30447n;
                bc1 bc1Var = new bc1((str == null || (lM10763a0 = ul8.m10763a0(16, nl8.m7661w0(str, "#"))) == null) ? jo7.m5801h(4279834905L) : jo7.m5799f((int) (lM10763a0.longValue() | 4278190080L)));
                k93Var.m6083l0(bc1Var);
                objM6051Q = bc1Var;
            }
            long j2 = ((bc1) objM6051Q).f2457a;
            String str2 = rg3Var.f30446m;
            lb5 lb5Var2 = lb5.f19503i;
            ob5 ob5VarMo6714D = C0863x8.m11969p(e72.m2814h(ob8.m7964h(ob5Var, f40360d), ot7.m8136b(20.0f)), j2, e65.f7205r).mo6714D((str2 == null || nl8.m7654p0(str2)) ? lb5Var2 : ds7.m2498q(lb5Var2, false, null, new tr7(0), w73Var, 11));
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarMo6714D);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            boolean z2 = k93Var.f17469S;
            dc4 dc4Var2 = te4.f33812a0;
            if (z2) {
                k93Var.m6080k(dc4Var2);
            } else {
                k93Var.m6089o0();
            }
            qh1 qh1Var4 = fv7.f10075F;
            tt4.m10372G(qh1Var4, k93Var, s15VarM9036c);
            qh1 qh1Var5 = fv7.f10074E;
            tt4.m10372G(qh1Var5, k93Var, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var6 = fv7.f10076G;
            tt4.m10372G(qh1Var6, k93Var, numValueOf);
            tt4.m10369D(k93Var);
            qh1 qh1Var7 = fv7.f10073D;
            tt4.m10372G(qh1Var7, k93Var, ob5VarM11941P);
            if (nl8.m7654p0(rg3Var.f30437d)) {
                qh1Var = qh1Var7;
                lb5Var = lb5Var2;
                qh1Var2 = qh1Var6;
                f = 20.0f;
                dc4Var = dc4Var2;
                z = false;
                k93Var3 = k93Var;
                qh1Var3 = qh1Var4;
                k93Var3.m6065c0(253526367);
                k93Var3.m6090p(false);
            } else {
                k93Var.m6065c0(1255099578);
                qh1Var2 = qh1Var6;
                qh1Var3 = qh1Var4;
                qh1Var = qh1Var7;
                z = false;
                lb5Var = lb5Var2;
                f = 20.0f;
                dc4Var = dc4Var2;
                l14.m6457d(rg3Var.f30437d, null, ob8.m7960d(lb5Var2, 1.0f), null, null, null, tm1.f34371a, 0.4f, null, 0, false, null, k93Var, 113246640, 0, 7800);
                k93Var3 = k93Var;
                k93Var3.m6090p(false);
            }
            ob5 ob5VarM7529P = ni0.m7529P(ob8.m7960d(lb5Var, 1.0f), f);
            xc1 xc1VarM11457a = wc1.m11457a(new C0964zz(10.0f, true, new fr2((byte) 3)), fv7.f10117v, k93Var3, 6);
            int iHashCode2 = Long.hashCode(k93Var3.f17470T);
            n16 n16VarM6082l2 = k93Var3.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var3, ob5VarM7529P);
            k93Var3.m6071f0();
            if (k93Var3.f17469S) {
                k93Var3.m6080k(dc4Var);
            } else {
                k93Var3.m6089o0();
            }
            tt4.m10372G(qh1Var3, k93Var3, xc1VarM11457a);
            tt4.m10372G(qh1Var5, k93Var3, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var3, qh1Var2, k93Var3);
            tt4.m10372G(qh1Var, k93Var3, ob5VarM11941P2);
            String str3 = rg3Var.f30436c;
            long j3 = bc1.f2451e;
            pw8.m8565b(str3, null, j3, qu4.m8959o(18), null, p13.f26603o, cp4.m1997D(k93Var), 0L, null, null, 0L, 2, false, 2, 0, null, null, k93Var, 1597824, 24960, 241450);
            k93Var2 = k93Var;
            String str4 = rg3Var.f30438e;
            String str5 = null;
            if (str4 == null || nl8.m7654p0(str4)) {
                str4 = null;
            }
            if (str4 == null) {
                k93Var2.m6065c0(-1148953716);
                k93Var2.m6090p(z);
                j = j3;
            } else {
                k93Var2.m6065c0(-1148953715);
                j = j3;
                pw8.m8565b(str4, null, bc1.m1005c(0.8f, j3), qu4.m8959o(12), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 2, false, 2, 0, null, null, k93Var2, 24960, 24960, 241514);
                k93Var2 = k93Var2;
                k93Var2.m6090p(z);
            }
            xo4.m12268c(k93Var2, new if4(1.0f, true));
            String str6 = rg3Var.f30448o;
            if (str6 != null && !nl8.m7654p0(str6)) {
                str5 = str6;
            }
            if (str5 == null) {
                k93Var2.m6065c0(-1148659805);
                k93Var2.m6090p(z);
            } else {
                k93Var2.m6065c0(-1148659804);
                k93 k93Var4 = k93Var2;
                pw8.m8565b(str5, null, j, qu4.m8959o(13), null, p13.f26602n, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var4, 1597824, 0, 261930);
                k93Var2 = k93Var4;
                k93Var2.m6090p(z);
            }
            k93Var2.m6090p(true);
            k93Var2.m6090p(true);
        } else {
            k93Var2 = k93Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0605qa((byte) 2, i, (Object) rg3Var, (Object) ob5Var, (Object) w73Var, false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0202  */
    /* JADX WARN: Code duplicated, block: B:118:0x0235  */
    /* JADX WARN: Code duplicated, block: B:160:0x030b  */
    /* JADX WARN: Code duplicated, block: B:163:0x0312  */
    /* JADX WARN: Code duplicated, block: B:164:0x0319  */
    /* JADX WARN: Code duplicated, block: B:168:0x0341 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:169:0x0343  */
    /* JADX WARN: Code duplicated, block: B:171:0x035a  */
    /* JADX INFO: renamed from: c */
    public static final void m12181c(rg3 rg3Var, final String str, final String str2, final String str3, final uj7 uj7Var, final boolean z, final pg7 pg7Var, final y73 y73Var, final y73 y73Var2, ob5 ob5Var, final boolean z2, k93 k93Var, final int i) {
        final boolean z3;
        hj7 hj7VarM6095u;
        m83 m83Var;
        int i2;
        ob5 ob5VarM2470L;
        int i3;
        boolean z4;
        boolean zM6066d;
        Object objM6051Q;
        ef5 ef5Var;
        uj7 uj7Var2;
        boolean zM6074h;
        Object objM6051Q2;
        Object obj;
        Object obj2;
        ef5 ef5Var2;
        boolean zM6070f;
        Object objM6051Q3;
        final rg3 rg3Var2 = rg3Var;
        final ob5 ob5Var2 = ob5Var;
        k93Var.m6067d0(1347648968);
        int i4 = i | (k93Var.m6070f(rg3Var2) ? 4 : 2) | (k93Var.m6070f(str) ? 32 : 16) | (k93Var.m6070f(str2) ? 256 : 128) | (k93Var.m6070f(str3) ? 2048 : 1024) | (k93Var.m6070f(uj7Var) ? 16384 : 8192) | (k93Var.m6072g(z) ? 131072 : 65536) | (k93Var.m6070f(pg7Var) ? 1048576 : 524288) | (k93Var.m6074h(y73Var) ? 8388608 : 4194304) | (k93Var.m6074h(y73Var2) ? 67108864 : 33554432);
        if ((i & 805306368) == 0) {
            i4 |= k93Var.m6070f(ob5Var2) ? 536870912 : 268435456;
        }
        int i5 = i4;
        boolean z5 = true;
        if (k93Var.m6053T(i5 & 1, (306783379 & i5) != 306783378)) {
            boolean zM12812k = z14.m12812k(rg3Var2.f30435b, "banner");
            Object obj3 = ti1.f33974a;
            if (zM12812k) {
                k93Var.m6065c0(-1543517346);
                int i6 = i5 & 14;
                boolean z6 = (i6 == 4) | ((i5 & 234881024) == 67108864);
                Object objM6051Q4 = k93Var.m6051Q();
                if (z6 || objM6051Q4 == obj3) {
                    objM6051Q4 = new ki3(rg3Var2, y73Var2);
                    k93Var.m6083l0(objM6051Q4);
                }
                qg3 qg3Var = rg3.Companion;
                m12180b(rg3Var2, ob5Var2, (w73) objM6051Q4, k93Var, i6 | ((i5 >> 24) & 112));
                k93Var.m6090p(false);
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u == null) {
                    return;
                }
                final byte b = 0;
                m83Var = new m83() { // from class: li3
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj4, Object obj5) {
                        byte b2 = b;
                        dc9 dc9Var = dc9.f5870a;
                        int i7 = i;
                        switch (b2) {
                            case 0:
                                ((Integer) obj5).getClass();
                                int iM4828F = i15.m4828F(i7 | 1);
                                xi3.m12181c(rg3Var2, str, str2, str3, uj7Var, z, pg7Var, y73Var, y73Var2, ob5Var2, z2, (k93) obj4, iM4828F);
                                break;
                            default:
                                ((Integer) obj5).getClass();
                                int iM4828F2 = i15.m4828F(i7 | 1);
                                xi3.m12181c(rg3Var2, str, str2, str3, uj7Var, z, pg7Var, y73Var, y73Var2, ob5Var2, z2, (k93) obj4, iM4828F2);
                                break;
                        }
                        return dc9Var;
                    }
                };
            } else {
                boolean z7 = false;
                k93Var.m6065c0(-1543398182);
                k93Var.m6090p(false);
                fg3 fg3VarM2634N = dz0.m2634N(rg3Var2);
                ob5 ob5VarM2498q = lb5.f19503i;
                if (fg3VarM2634N != null) {
                    k93Var.m6065c0(-1989447738);
                    tr7 tr7Var = new tr7(0);
                    boolean z8 = ((i5 & 29360128) == 8388608) | ((i5 & 14) == 4);
                    Object objM6051Q5 = k93Var.m6051Q();
                    if (z8 || objM6051Q5 == obj3) {
                        objM6051Q5 = new ki3(y73Var, rg3Var2);
                        k93Var.m6083l0(objM6051Q5);
                    }
                    ob5VarM2498q = ds7.m2498q(ob5VarM2498q, false, null, tr7Var, (w73) objM6051Q5, 11);
                    z7 = false;
                } else {
                    k93Var.m6065c0(-1989445616);
                }
                k93Var.m6090p(z7);
                ri7 ri7Var = rg3Var2.f30449p;
                qi7 qi7Var = ri7.Companion;
                int i7 = ((i5 >> 27) & 14) | (i5 & 112) | (i5 & 896) | ((i5 >> 6) & 57344) | (i5 & 458752) | ((i5 << 6) & 3670016) | ((i5 << 12) & 29360128);
                ob5Var.getClass();
                str.getClass();
                str2.getClass();
                pg7Var.getClass();
                k93Var.m6065c0(946800258);
                if (ri7Var != null) {
                    int i8 = ri7Var.f30602b;
                    if (nl8.m7654p0(ri7Var.f30601a) || i8 < 0 || nl8.m7654p0(str) || nl8.m7654p0(str2)) {
                        ob5Var2 = ob5Var;
                        i2 = i5;
                        ob5VarM2498q = ob5VarM2498q;
                        k93Var.m6090p(false);
                        ob5VarM2470L = ob5Var2;
                    } else {
                        int i9 = (i7 & 112) ^ 48;
                        if (i9 <= 32 || !k93Var.m6070f(str)) {
                            i3 = 57344;
                            if ((i7 & 48) != 32) {
                                z4 = false;
                            }
                            int i10 = (i7 & 896) ^ 384;
                            zM6066d = z4 | ((i10 <= 256 && k93Var.m6070f(str2)) || (i7 & 384) == 256) | k93Var.m6066d(i8);
                            objM6051Q = k93Var.m6051Q();
                            if (zM6066d || objM6051Q == obj3) {
                                objM6051Q = i15.m4847q(uj7.f35798e);
                                k93Var.m6083l0(objM6051Q);
                            }
                            ef5Var = (ef5) objM6051Q;
                            long jM5718a = ((jj4) ((dm9) k93Var.m6078j(oj1.f25538u))).m5718a();
                            uj7Var2 = new uj7(0.0f, 0.0f, (int) (jM5718a >> 32), (int) (jM5718a & 4294967295L));
                            if (uj7Var != null) {
                                uj7Var2 = uj7Var.m10735i(uj7Var2);
                            }
                            ef5 ef5VarM4851u = i15.m4851u(uj7Var2, k93Var);
                            qn4 qn4VarMo1185g = ((mn4) k93Var.m6078j(os4.f26174a)).mo1185g();
                            ef5 ef5VarM11127m = vv6.m11127m(qn4VarMo1185g, k93Var);
                            i2 = i5;
                            Object[] objArr = {pg7Var, str, str2, ri7Var, Boolean.valueOf(z), (en4) ef5VarM11127m.getValue(), str3};
                            boolean zM6070f2 = ((((i7 & 458752) ^ 196608) <= 131072 && k93Var.m6072g(z)) || (i7 & 196608) == 131072) | k93Var.m6070f(ef5VarM11127m) | k93Var.m6070f(ef5Var) | k93Var.m6070f(ef5VarM4851u) | ((((i7 & i3) ^ 24576) <= 16384 && k93Var.m6074h(pg7Var)) || (i7 & 24576) == 16384) | ((((i7 & 29360128) ^ 12582912) <= 8388608 && k93Var.m6070f(str3)) || (i7 & 12582912) == 8388608) | k93Var.m6074h(qn4VarMo1185g) | ((i9 <= 32 && k93Var.m6070f(str)) || (i7 & 48) == 32);
                            if ((i10 > 256 || !k93Var.m6070f(str2)) && (i7 & 384) != 256) {
                            }
                            zM6074h = zM6070f2 | z5 | k93Var.m6074h(ri7Var);
                            objM6051Q2 = k93Var.m6051Q();
                            if (zM6074h) {
                                obj = obj3;
                            } else {
                                obj = obj3;
                                if (objM6051Q2 == obj) {
                                    obj2 = obj;
                                    ef5Var2 = ef5Var;
                                }
                                ni0.m7562n(objArr, (m83) objM6051Q2, k93Var);
                                zM6070f = k93Var.m6070f(ef5Var2);
                                objM6051Q3 = k93Var.m6051Q();
                                if (zM6070f || objM6051Q3 == obj2) {
                                    objM6051Q3 = new v26(ef5Var2, (byte) 20);
                                    k93Var.m6083l0(objM6051Q3);
                                }
                                ob5Var2 = ob5Var;
                                ob5VarM2470L = ds7.m2470L(ob5Var2, (y73) objM6051Q3);
                                k93Var.m6090p(false);
                            }
                            ef5Var2 = ef5Var;
                            obj2 = obj;
                            Object kg7Var = new kg7(z, ef5VarM11127m, ef5Var2, ef5VarM4851u, pg7Var, str3, qn4VarMo1185g, str, str2, ri7Var, null);
                            k93Var.m6083l0(kg7Var);
                            objM6051Q2 = kg7Var;
                            ni0.m7562n(objArr, (m83) objM6051Q2, k93Var);
                            zM6070f = k93Var.m6070f(ef5Var2);
                            objM6051Q3 = k93Var.m6051Q();
                            if (zM6070f) {
                                objM6051Q3 = new v26(ef5Var2, (byte) 20);
                                k93Var.m6083l0(objM6051Q3);
                            } else {
                                objM6051Q3 = new v26(ef5Var2, (byte) 20);
                                k93Var.m6083l0(objM6051Q3);
                            }
                            ob5Var2 = ob5Var;
                            ob5VarM2470L = ds7.m2470L(ob5Var2, (y73) objM6051Q3);
                            k93Var.m6090p(false);
                        } else {
                            i3 = 57344;
                        }
                        z4 = true;
                        int i11 = (i7 & 896) ^ 384;
                        zM6066d = z4 | ((i11 <= 256 && k93Var.m6070f(str2)) || (i7 & 384) == 256) | k93Var.m6066d(i8);
                        objM6051Q = k93Var.m6051Q();
                        if (zM6066d) {
                            objM6051Q = i15.m4847q(uj7.f35798e);
                            k93Var.m6083l0(objM6051Q);
                        } else {
                            objM6051Q = i15.m4847q(uj7.f35798e);
                            k93Var.m6083l0(objM6051Q);
                        }
                        ef5Var = (ef5) objM6051Q;
                        long jM5718a2 = ((jj4) ((dm9) k93Var.m6078j(oj1.f25538u))).m5718a();
                        uj7Var2 = new uj7(0.0f, 0.0f, (int) (jM5718a2 >> 32), (int) (jM5718a2 & 4294967295L));
                        if (uj7Var != null) {
                            uj7Var2 = uj7Var.m10735i(uj7Var2);
                        }
                        ef5 ef5VarM4851u2 = i15.m4851u(uj7Var2, k93Var);
                        qn4 qn4VarMo1185g2 = ((mn4) k93Var.m6078j(os4.f26174a)).mo1185g();
                        ef5 ef5VarM11127m2 = vv6.m11127m(qn4VarMo1185g2, k93Var);
                        i2 = i5;
                        Object[] objArr2 = {pg7Var, str, str2, ri7Var, Boolean.valueOf(z), (en4) ef5VarM11127m2.getValue(), str3};
                        boolean zM6070f3 = ((((i7 & 458752) ^ 196608) <= 131072 && k93Var.m6072g(z)) || (i7 & 196608) == 131072) | k93Var.m6070f(ef5VarM11127m2) | k93Var.m6070f(ef5Var) | k93Var.m6070f(ef5VarM4851u2) | ((((i7 & i3) ^ 24576) <= 16384 && k93Var.m6074h(pg7Var)) || (i7 & 24576) == 16384) | ((((i7 & 29360128) ^ 12582912) <= 8388608 && k93Var.m6070f(str3)) || (i7 & 12582912) == 8388608) | k93Var.m6074h(qn4VarMo1185g2) | ((i9 <= 32 && k93Var.m6070f(str)) || (i7 & 48) == 32);
                        z5 = i11 > 256 ? false : false;
                        zM6074h = zM6070f3 | z5 | k93Var.m6074h(ri7Var);
                        objM6051Q2 = k93Var.m6051Q();
                        if (zM6074h) {
                            obj = obj3;
                            if (objM6051Q2 == obj) {
                                obj2 = obj;
                                ef5Var2 = ef5Var;
                            }
                            ni0.m7562n(objArr2, (m83) objM6051Q2, k93Var);
                            zM6070f = k93Var.m6070f(ef5Var2);
                            objM6051Q3 = k93Var.m6051Q();
                            if (zM6070f) {
                                objM6051Q3 = new v26(ef5Var2, (byte) 20);
                                k93Var.m6083l0(objM6051Q3);
                            } else {
                                objM6051Q3 = new v26(ef5Var2, (byte) 20);
                                k93Var.m6083l0(objM6051Q3);
                            }
                            ob5Var2 = ob5Var;
                            ob5VarM2470L = ds7.m2470L(ob5Var2, (y73) objM6051Q3);
                            k93Var.m6090p(false);
                        } else {
                            obj = obj3;
                        }
                        ef5Var2 = ef5Var;
                        obj2 = obj;
                        Object kg7Var2 = new kg7(z, ef5VarM11127m2, ef5Var2, ef5VarM4851u2, pg7Var, str3, qn4VarMo1185g2, str, str2, ri7Var, null);
                        k93Var.m6083l0(kg7Var2);
                        objM6051Q2 = kg7Var2;
                        ni0.m7562n(objArr2, (m83) objM6051Q2, k93Var);
                        zM6070f = k93Var.m6070f(ef5Var2);
                        objM6051Q3 = k93Var.m6051Q();
                        if (zM6070f) {
                            objM6051Q3 = new v26(ef5Var2, (byte) 20);
                            k93Var.m6083l0(objM6051Q3);
                        } else {
                            objM6051Q3 = new v26(ef5Var2, (byte) 20);
                            k93Var.m6083l0(objM6051Q3);
                        }
                        ob5Var2 = ob5Var;
                        ob5VarM2470L = ds7.m2470L(ob5Var2, (y73) objM6051Q3);
                        k93Var.m6090p(false);
                    }
                } else {
                    ob5Var2 = ob5Var;
                    i2 = i5;
                    ob5VarM2498q = ob5VarM2498q;
                    k93Var.m6090p(false);
                    ob5VarM2470L = ob5Var2;
                }
                ob5 ob5VarMo6714D = ob5VarM2470L.mo6714D(ob5VarM2498q);
                qg3 qg3Var2 = rg3.Companion;
                rg3Var2 = rg3Var;
                z3 = z2;
                m12183e(rg3Var2, ob5VarMo6714D, z3, k93Var, (i2 & 14) | 384);
            }
            hj7VarM6095u.f12920d = m83Var;
        }
        z3 = z2;
        k93Var.m6056W();
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            final byte b2 = 1;
            m83Var = new m83() { // from class: li3
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj4, Object obj5) {
                    byte b3 = b2;
                    dc9 dc9Var = dc9.f5870a;
                    int i12 = i;
                    switch (b3) {
                        case 0:
                            ((Integer) obj5).getClass();
                            int iM4828F = i15.m4828F(i12 | 1);
                            xi3.m12181c(rg3Var2, str, str2, str3, uj7Var, z, pg7Var, y73Var, y73Var2, ob5Var2, z3, (k93) obj4, iM4828F);
                            break;
                        default:
                            ((Integer) obj5).getClass();
                            int iM4828F2 = i15.m4828F(i12 | 1);
                            xi3.m12181c(rg3Var2, str, str2, str3, uj7Var, z, pg7Var, y73Var, y73Var2, ob5Var2, z3, (k93) obj4, iM4828F2);
                            break;
                    }
                    return dc9Var;
                }
            };
            hj7VarM6095u.f12920d = m83Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:372:0x0713 A[PHI: r11
  0x0713: PHI (r11v23 yj3) = (r11v19 yj3), (r11v24 yj3) binds: [B:371:0x0711, B:367:0x070a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:376:0x0722  */
    /* JADX WARN: Code duplicated, block: B:377:0x0724  */
    /* JADX WARN: Code duplicated, block: B:380:0x072c  */
    /* JADX WARN: Code duplicated, block: B:381:0x072e  */
    /* JADX WARN: Code duplicated, block: B:384:0x0736  */
    /* JADX WARN: Code duplicated, block: B:386:0x073e  */
    /* JADX WARN: Code duplicated, block: B:387:0x0741  */
    /* JADX WARN: Code duplicated, block: B:390:0x0749 A[PHI: r13 r37
  0x0749: PHI (r13v34 tj3) = (r13v28 tj3), (r13v35 tj3) binds: [B:389:0x0747, B:386:0x073e] A[DONT_GENERATE, DONT_INLINE]
  0x0749: PHI (r37v4 hc7) = (r37v2 hc7), (r37v5 hc7) binds: [B:389:0x0747, B:386:0x073e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:391:0x074b  */
    /* JADX WARN: Code duplicated, block: B:394:0x0757  */
    /* JADX WARN: Code duplicated, block: B:395:0x0759  */
    /* JADX WARN: Code duplicated, block: B:398:0x0770  */
    /* JADX WARN: Code duplicated, block: B:403:0x077c  */
    /* JADX WARN: Code duplicated, block: B:406:0x0788  */
    /* JADX WARN: Code duplicated, block: B:407:0x078a  */
    /* JADX WARN: Code duplicated, block: B:410:0x0790  */
    /* JADX WARN: Code duplicated, block: B:411:0x0792  */
    /* JADX WARN: Code duplicated, block: B:414:0x079e  */
    /* JADX WARN: Code duplicated, block: B:415:0x07a0  */
    /* JADX WARN: Code duplicated, block: B:418:0x07aa  */
    /* JADX WARN: Code duplicated, block: B:420:0x07ae  */
    /* JADX WARN: Code duplicated, block: B:423:0x07b7  */
    /* JADX WARN: Code duplicated, block: B:425:0x07bb  */
    /* JADX WARN: Code duplicated, block: B:429:0x07c7  */
    /* JADX WARN: Code duplicated, block: B:430:0x07c9  */
    /* JADX WARN: Code duplicated, block: B:433:0x07d1  */
    /* JADX WARN: Code duplicated, block: B:434:0x07d3  */
    /* JADX WARN: Code duplicated, block: B:437:0x07db  */
    /* JADX WARN: Code duplicated, block: B:438:0x07dd  */
    /* JADX WARN: Code duplicated, block: B:441:0x07f6  */
    /* JADX WARN: Code duplicated, block: B:446:0x0804  */
    /* JADX WARN: Code duplicated, block: B:449:0x080c  */
    /* JADX WARN: Code duplicated, block: B:450:0x080e  */
    /* JADX WARN: Code duplicated, block: B:453:0x081d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:455:0x082a  */
    /* JADX WARN: Code duplicated, block: B:458:0x087f  */
    /* JADX WARN: Code duplicated, block: B:460:0x08ba  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v42, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r19v10 */
    /* JADX WARN: Type inference failed for: r19v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r19v20 */
    /* JADX WARN: Type inference failed for: r36v1, types: [f98, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v12, types: [nn1] */
    /* JADX WARN: Type inference failed for: r6v18, types: [yb7] */
    /* JADX WARN: Type inference failed for: r9v0, types: [k93] */
    /* JADX WARN: Type inference failed for: r9v1, types: [k93] */
    /* JADX WARN: Type inference failed for: r9v35, types: [k93] */
    /* JADX WARN: Type inference failed for: r9v36 */
    /* JADX WARN: Type inference failed for: r9v42 */
    /* JADX WARN: Type inference failed for: r9v43 */
    /* JADX WARN: Type inference failed for: r9v44 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: d */
    public static final void m12182d(final hj3 hj3Var, final float f, final float f2, final boolean z, final pg7 pg7Var, final y73 y73Var, final y73 y73Var2, final w73 w73Var, final w73 w73Var2, final w73 w73Var3, final m83 m83Var, final String str, final yj3 yj3Var, final tj3 tj3Var, final y73 y73Var3, final w73 w73Var4, final w73 w73Var5, final w73 w73Var6, final C0765ul c0765ul, final Integer num, k93 k93Var, final int i, final int i2) throws Throwable {
        hj3 hj3Var2;
        ?? r9;
        Throwable th;
        Object obj;
        Object objM6961v;
        Object string;
        boolean z2;
        boolean z3;
        Object pi3Var;
        uj7 uj7Var;
        yj3 yj3Var2;
        boolean z4;
        boolean z5;
        boolean z6;
        tj3 tj3Var2;
        hc7 hc7Var;
        boolean z7;
        boolean z8;
        final boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        C0765ul c0765ul2;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        final ?? r0;
        boolean zM6070f;
        Object objM6051Q;
        yi3 yi3Var;
        ?? r10;
        boolean z20;
        ?? r11 = k93Var;
        boolean z21 = hj3Var.f12900g;
        List list = hj3Var.f12898e;
        pg7Var.getClass();
        y73Var.getClass();
        y73Var2.getClass();
        w73Var.getClass();
        r11.m6067d0(74429668);
        int i3 = (i & 6) == 0 ? i | ((i & 8) == 0 ? r11.m6070f(hj3Var) : r11.m6074h(hj3Var) ? 4 : 2) : i;
        if ((i & 48) == 0) {
            i3 |= r11.m6064c(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= r11.m6064c(f2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= r11.m6072g(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= (i & 32768) == 0 ? r11.m6070f(pg7Var) : r11.m6074h(pg7Var) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= r11.m6074h(y73Var) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= r11.m6074h(y73Var2) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= r11.m6074h(w73Var) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= r11.m6074h(w73Var2) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= r11.m6074h(w73Var3) ? 536870912 : 268435456;
        }
        int i4 = i3;
        int i5 = (i2 & 6) == 0 ? i2 | (r11.m6074h(m83Var) ? 4 : 2) : i2;
        if ((i2 & 48) == 0) {
            i5 |= r11.m6070f(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i5 |= (i2 & 512) == 0 ? r11.m6070f(yj3Var) : r11.m6074h(yj3Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i5 |= (i2 & 4096) == 0 ? r11.m6070f(tj3Var) : r11.m6074h(tj3Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i5 |= r11.m6074h(y73Var3) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i5 |= r11.m6074h(w73Var4) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i5 |= r11.m6074h(w73Var5) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i5 |= r11.m6074h(w73Var6) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i5 |= (i2 & 134217728) == 0 ? r11.m6070f(c0765ul) : r11.m6074h(c0765ul) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i5 |= r11.m6070f(num) ? 536870912 : 268435456;
        }
        int i6 = i5;
        if (r11.m6053T(i4 & 1, ((i4 & 306783379) == 306783378 && (i6 & 306783379) == 306783378) ? false : true)) {
            r11.m6058Y();
            if ((i & 1) != 0 && !r11.m6036B()) {
                r11.m6056W();
            }
            r11.m6091q();
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    th = null;
                    obj = null;
                    break;
                }
                Object next = it.next();
                th = null;
                yi3 yi3Var2 = (yi3) next;
                Iterator it2 = it;
                if (z14.m12812k(yi3Var2.f41909a.f16241f, "wave_hero") && yi3Var2.f41909a.f16242g != null) {
                    obj = next;
                    break;
                }
                it = it2;
            }
            final yi3 yi3Var3 = (yi3) obj;
            boolean zM6070f2 = r11.m6070f(list) | r11.m6070f(yi3Var3);
            Object objM6051Q2 = r11.m6051Q();
            C0769up c0769up = ti1.f33974a;
            Object obj2 = objM6051Q2;
            if (zM6070f2 || objM6051Q2 == c0769up) {
                ArrayList arrayList = new ArrayList();
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    Iterator it4 = it3;
                    Object next2 = it4.next();
                    if (((yi3) next2) != yi3Var3) {
                        arrayList.add(next2);
                    }
                    it3 = it4;
                }
                r11.m6083l0(arrayList);
                obj2 = arrayList;
            }
            final List list2 = (List) obj2;
            boolean z22 = (z21 || hj3Var.m4571b()) && list2.isEmpty() && hj3Var.f12905l == null;
            boolean z23 = z22 || hj3Var.f12904k || (hj3Var.f12903j && hj3Var.f12899f.isEmpty()) || (hj3Var.f12901h && yi3Var3 == null);
            int i7 = (i4 >> 6) & 112;
            mt7 mt7Var = lh3.f19760b;
            boolean z24 = z23;
            r11.m6065c0(-453916807);
            if (z24 && z) {
                if (((en4) vv6.m11127m(((mn4) r11.m6078j(os4.f26174a)).mo1185g(), r11).getValue()).compareTo(en4.f8027m) >= 0) {
                    r11.m6065c0(-2078267644);
                    z20 = false;
                    objM6961v = lq4.m6961v(lh3.f19761c, r11, 0);
                    r11.m6090p(false);
                } else {
                    z20 = false;
                    r11.m6065c0(-2078195260);
                    r11.m6090p(false);
                    objM6961v = th;
                }
                r11.m6090p(z20);
            } else {
                r11.m6090p(false);
                objM6961v = th;
            }
            hc7 hc7VarM235d = ac7.m235d(r11);
            final ?? r36 = objM6961v;
            gh3 gh3Var = hj3Var.f12897d;
            yi4 yi4VarM322a = aj4.m322a(gh3Var.f11103a, gh3Var.f11104b, 0, r11);
            xv4 xv4Var = (xv4) r11.m6078j(yv4.f42430a);
            boolean zM6070f3 = r11.m6070f(xv4Var) | r11.m6070f(yi4VarM322a);
            Object objM6051Q3 = r11.m6051Q();
            if (zM6070f3 || objM6051Q3 == c0769up) {
                objM6051Q3 = new sa3(xv4Var, yi4VarM322a, (byte) 5);
                r11.m6083l0(objM6051Q3);
            }
            ni0.m7547f(xv4Var, yi4VarM322a, (y73) objM6051Q3, r11);
            byte b = hj3.f12893p;
            int i8 = i4 & 14;
            ef5 ef5VarM4851u = i15.m4851u(hj3Var, r11);
            ef5 ef5VarM4851u2 = i15.m4851u(w73Var2, r11);
            ef5 ef5VarM4851u3 = i15.m4851u(m83Var, r11);
            we2 we2Var = oj1.f25525h;
            ef5 ef5VarM4851u4 = i15.m4851u(Float.valueOf(((e42) r11.m6078j(we2Var)).mo859r0(f2)), r11);
            oe9 oe9Var = hj3Var.f12894a;
            if (oe9Var != null) {
                String str2 = oe9Var.f25264c;
                String str3 = oe9Var.f25266e;
                String str4 = oe9Var.f25271j;
                int size = list.size();
                StringBuilder sbM7228p = ml1.m7228p("home-page-end:", str2, ":", str3, ":");
                sbM7228p.append(str4);
                sbM7228p.append(":");
                sbM7228p.append(size);
                string = sbM7228p.toString();
            } else {
                string = th;
            }
            boolean z25 = w73Var6 != null;
            boolean zM6070f4 = (i8 == 4 || ((i4 & 8) != 0 && r11.m6070f(hj3Var))) | r11.m6070f(list2) | r11.m6070f(yi3Var3) | r11.m6072g(z22) | r11.m6072g(z25) | r11.m6070f(string);
            Object objM6051Q4 = r11.m6051Q();
            if (zM6070f4 || objM6051Q4 == c0769up) {
                boolean z26 = yi3Var3 != null;
                ArrayList arrayList2 = new ArrayList(yb1.m12566V(list2, 10));
                int i9 = 0;
                for (Object obj3 : list2) {
                    int i10 = i9 + 1;
                    if (i9 < 0) {
                        zl5.m13018R();
                        throw th;
                    }
                    arrayList2.add(new ox5(kg3.m6267B(i9, (yi3) obj3), Integer.valueOf(i9)));
                    i9 = i10;
                    z25 = z25;
                    z22 = z22;
                }
                boolean z27 = z25;
                z2 = z22;
                Map mapM9496K = s05.m9496K(arrayList2);
                e68 e68Var = new e68();
                e68Var.add(z26 ? "personal-wave" : "heading");
                String str5 = hj3Var.f12908o;
                String str6 = hj3Var.f12905l;
                if (str5 != null) {
                    e68Var.add("action-error");
                }
                if (z27) {
                    e68Var.add("year-review");
                }
                if (!hj3Var.f12899f.isEmpty() || hj3Var.f12903j || hj3Var.f12906m != null) {
                    e68Var.add("recent");
                }
                if (z2) {
                    int i11 = 0;
                    while (i11 < 2) {
                        e68Var.add("home-loading-section:" + i11);
                        i11++;
                        z26 = z26;
                    }
                }
                boolean z28 = z26;
                if (str6 != null) {
                    e68Var.add("error");
                }
                e68Var.addAll(mapM9496K.keySet());
                if (hj3Var.f12904k) {
                    for (int i12 = 0; i12 < 2; i12++) {
                        e68Var.add("home-loading-more:" + i12);
                    }
                }
                if (hj3Var.f12907n != null) {
                    e68Var.add("load-more-error");
                }
                if (!z21 && !hj3Var.m4571b() && list2.isEmpty() && !z28 && str6 == null) {
                    e68Var.add("empty");
                }
                if (string != null) {
                    e68Var.add(string);
                }
                objM6051Q4 = new vg3(mapM9496K, i15.m4836f(e68Var));
                r11.m6083l0(objM6051Q4);
            } else {
                z2 = z22;
            }
            ef5 ef5VarM4851u5 = i15.m4851u((vg3) objM6051Q4, r11);
            boolean zM6070f5 = r11.m6070f(yi4VarM322a);
            Object objM6051Q5 = r11.m6051Q();
            if (zM6070f5 || objM6051Q5 == c0769up) {
                objM6051Q5 = ae8.m271b(new bi3(yi4VarM322a, ef5VarM4851u5, (byte) 0));
                r11.m6083l0(objM6051Q5);
            }
            jg8 jg8Var = (jg8) objM6051Q5;
            String str7 = hj3Var.f12896c;
            if (str7 == null) {
                str7 = hj3Var.f12895b;
            }
            String str8 = str7;
            oe9 oe9Var2 = hj3Var.f12894a;
            kg3.m6286i(list2, yi4VarM322a, str8, oe9Var2 != null ? oe9Var2.f25264c : th, z && ((Boolean) jg8Var.getValue()).booleanValue() && !z21 && !hj3Var.m4571b(), r11, 0);
            boolean zM6070f6 = r11.m6070f(yi4VarM322a) | r11.m6070f(ef5VarM4851u3);
            Object objM6051Q6 = r11.m6051Q();
            if (zM6070f6 || objM6051Q6 == c0769up) {
                objM6051Q6 = new eo1(yi4VarM322a, ef5VarM4851u3, th, (byte) 22);
                r11.m6083l0(objM6051Q6);
            }
            ni0.m7556k((m83) objM6051Q6, r11, yi4VarM322a);
            Boolean boolValueOf = Boolean.valueOf(z);
            int i13 = i4 & 7168;
            boolean zM6070f7 = (i13 == 2048) | r11.m6070f(ef5VarM4851u3) | r11.m6070f(yi4VarM322a);
            Object objM6051Q7 = r11.m6051Q();
            if (zM6070f7 || objM6051Q7 == c0769up) {
                z3 = z;
                objM6051Q7 = new C0753u9(z3, yi4VarM322a, ef5VarM4851u3, (byte) 4);
                r11.m6083l0(objM6051Q7);
            } else {
                z3 = z;
            }
            fy5.m3818g(yi4VarM322a, boolValueOf, null, (y73) objM6051Q7, r11, i7);
            Boolean boolValueOf2 = Boolean.valueOf(z3);
            boolean zM6070f8 = (i13 == 2048) | r11.m6070f(ef5VarM4851u) | r11.m6070f(yi4VarM322a) | r11.m6070f(ef5VarM4851u5) | r11.m6070f(ef5VarM4851u4) | r11.m6070f(ef5VarM4851u2);
            Object objM6051Q8 = r11.m6051Q();
            if (zM6070f8 || objM6051Q8 == c0769up) {
                pi3Var = new pi3(z, yi4VarM322a, ef5VarM4851u, ef5VarM4851u5, ef5VarM4851u4, ef5VarM4851u2, (nn1) null);
                r11.m6083l0(pi3Var);
            } else {
                pi3Var = objM6051Q8;
            }
            ni0.m7558l(
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x060a: INVOKE 
                  (r5v15 ?? I:??[OBJECT, ARRAY])
                  (r4v44 'boolValueOf2' java.lang.Boolean)
                  (wrap m83:0x0608: CHECK_CAST (m83) (r3v38 'pi3Var' java.lang.Object))
                  (r9v0 'r11' ?? I:k93)
                 STATIC call: ni0.l(java.lang.Object, java.lang.Object, m83, k93):void A[MD:(java.lang.Object, java.lang.Object, m83, k93):void (m)] (LINE:127) in method: xi3.d(hj3, float, float, boolean, pg7, y73, y73, w73, w73, w73, m83, java.lang.String, yj3, tj3, y73, w73, w73, w73, ul, java.lang.Integer, k93, int, int):void, file: classes.dex
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r5v15 ??
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                */
            /*
                Method dump skipped, instruction units count: 2315
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: p000.xi3.m12182d(hj3, float, float, boolean, pg7, y73, y73, w73, w73, w73, m83, java.lang.String, yj3, tj3, y73, w73, w73, w73, ul, java.lang.Integer, k93, int, int):void");
        }

        /* JADX INFO: renamed from: e */
        public static final void m12183e(rg3 rg3Var, ob5 ob5Var, boolean z, k93 k93Var, int i) {
            ob5 ob5VarM2744b;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            k93 k93Var2 = k93Var;
            qh1 qh1Var = fv7.f10073D;
            qh1 qh1Var2 = fv7.f10076G;
            qh1 qh1Var3 = fv7.f10074E;
            qh1 qh1Var4 = fv7.f10075F;
            kx0 kx0Var = fv7.f10117v;
            k93Var2.m6067d0(2069423784);
            int i2 = i | (k93Var2.m6070f(rg3Var) ? 4 : 2) | (k93Var2.m6070f(ob5Var) ? 32 : 16);
            if (k93Var2.m6053T(i2 & 1, (i2 & 147) != 146)) {
                boolean zM12812k = z14.m12812k(rg3Var.f30435b, "artist");
                mt7 mt7VarM8136b = zM12812k ? ot7.f26218a : ot7.m8136b(16.0f);
                boolean zM12189k = m12189k(rg3Var);
                if (zM12189k) {
                    k93Var2.m6065c0(146407024);
                    k93Var2.m6090p(false);
                    ob5VarM2744b = ob5Var;
                } else {
                    k93Var2.m6065c0(146407797);
                    boolean z6 = (i2 & 14) == 4;
                    Object objM6051Q = k93Var2.m6051Q();
                    if (z6 || objM6051Q == ti1.f33974a) {
                        objM6051Q = new mi3(rg3Var, (byte) 0);
                        k93Var2.m6083l0(objM6051Q);
                    }
                    ob5VarM2744b = e38.m2744b(ob5Var, false, (y73) objM6051Q);
                    k93Var2.m6090p(false);
                }
                String strM12188j = m12188j(rg3Var);
                lb5 lb5Var = lb5.f19503i;
                dc4 dc4Var = te4.f33812a0;
                if (z) {
                    k93Var2.m6065c0(243815184);
                    xc1 xc1VarM11457a = wc1.m11457a(new C0964zz(f40361e, true, new fr2((byte) 3)), kx0Var, k93Var2, 6);
                    ob5 ob5Var2 = ob5VarM2744b;
                    int iHashCode = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l = k93Var2.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5Var2);
                    ni1.f23866d.getClass();
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(dc4Var);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(qh1Var4, k93Var2, xc1VarM11457a);
                    tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l);
                    ml1.m7232t(iHashCode, k93Var2, qh1Var2, k93Var2);
                    tt4.m10372G(qh1Var, k93Var2, ob5VarM11941P);
                    m12179a(rg3Var.f30437d, ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), f40359c), mt7VarM8136b, zM12812k, k93Var2, 48, 0);
                    if (zM12189k || strM12188j != null) {
                        k93Var2.m6065c0(-1550689895);
                        xc1 xc1VarM11457a2 = wc1.m11457a(new C0964zz(f40362f, true, new fr2((byte) 3)), kx0Var, k93Var2, 6);
                        int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                        n16 n16VarM6082l2 = k93Var2.m6082l();
                        ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, lb5Var);
                        k93Var2.m6071f0();
                        if (k93Var2.f17469S) {
                            k93Var2.m6080k(dc4Var);
                        } else {
                            k93Var2.m6089o0();
                        }
                        tt4.m10372G(qh1Var4, k93Var2, xc1VarM11457a2);
                        tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l2);
                        ml1.m7232t(iHashCode2, k93Var2, qh1Var2, k93Var2);
                        tt4.m10372G(qh1Var, k93Var2, ob5VarM11941P2);
                        if (zM12189k) {
                            k93Var2.m6065c0(1483766225);
                            String str = rg3Var.f30436c;
                            long j = bc1.f2451e;
                            q03 q03VarM1997D = cp4.m1997D(k93Var2);
                            z5 = false;
                            z4 = true;
                            pw8.m8565b(str, ob8.m7962f(lb5Var, 1.0f), j, qu4.m8959o(14), null, p13.f26602n, q03VarM1997D, 0L, null, new ir8(zM12812k ? 3 : 5), f40363g, 2, false, 2, 0, null, null, k93Var, 1597872, 25008, 238376);
                            k93Var2 = k93Var;
                            k93Var2.m6090p(false);
                        } else {
                            z4 = true;
                            z5 = false;
                            k93Var2.m6065c0(1484172728);
                            k93Var2.m6090p(false);
                        }
                        if (strM12188j == null) {
                            k93Var2.m6065c0(1484215600);
                            k93Var2.m6090p(z5);
                        } else {
                            k93Var2.m6065c0(1484215601);
                            pw8.m8565b(strM12188j, null, f40357a, qu4.m8959o(12), null, null, cp4.m1997D(k93Var2), 0L, null, null, f40364h, 2, false, 2, 0, null, null, k93Var, 24960, 25008, 239466);
                            k93Var2 = k93Var;
                            k93Var2.m6090p(z5);
                        }
                        k93Var2.m6090p(z4);
                        k93Var2.m6090p(z5);
                    } else {
                        k93Var2.m6065c0(-1549813463);
                        k93Var2.m6090p(false);
                        z5 = false;
                        z4 = true;
                    }
                    k93Var2.m6090p(z4);
                    k93Var2.m6090p(z5);
                } else {
                    k93Var2.m6065c0(244996997);
                    ob5 ob5VarM7529P = ni0.m7529P(C0863x8.m11969p(e72.m2814h(ob5VarM2744b, ot7.m8136b(18.0f)), jo7.m5801h(4279703319L), e65.f7205r), 14.0f);
                    cu7 cu7VarM628a = au7.m628a(new C0964zz(14.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var2, 54);
                    int iHashCode3 = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l3 = k93Var2.m6082l();
                    ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, ob5VarM7529P);
                    ni1.f23866d.getClass();
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(dc4Var);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(qh1Var4, k93Var2, cu7VarM628a);
                    tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l3);
                    ml1.m7232t(iHashCode3, k93Var2, qh1Var2, k93Var2);
                    tt4.m10372G(qh1Var, k93Var2, ob5VarM11941P3);
                    m12179a(rg3Var.f30437d, ob8.m7970n(lb5Var, 80.0f), mt7VarM8136b, zM12812k, k93Var2, 48, 0);
                    if4 if4Var = new if4(1.0f, true);
                    xc1 xc1VarM11457a3 = wc1.m11457a(new C0964zz(2.0f, true, new fr2((byte) 3)), kx0Var, k93Var2, 6);
                    int iHashCode4 = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l4 = k93Var2.m6082l();
                    ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var2, if4Var);
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(dc4Var);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(qh1Var4, k93Var2, xc1VarM11457a3);
                    tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l4);
                    ml1.m7232t(iHashCode4, k93Var2, qh1Var2, k93Var2);
                    tt4.m10372G(qh1Var, k93Var2, ob5VarM11941P4);
                    if (zM12189k) {
                        k93Var2.m6065c0(-2005591365);
                        z2 = true;
                        pw8.m8565b(rg3Var.f30436c, null, bc1.f2451e, qu4.m8959o(15), null, p13.f26602n, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(20), 2, false, 2, 0, null, null, k93Var, 1597824, 25008, 239402);
                        k93Var2 = k93Var;
                        z3 = false;
                        k93Var2.m6090p(false);
                    } else {
                        z2 = true;
                        z3 = false;
                        k93Var2.m6065c0(-2005375140);
                        k93Var2.m6090p(false);
                    }
                    if (strM12188j == null) {
                        k93Var2.m6065c0(-2005338840);
                        k93Var2.m6090p(z3);
                    } else {
                        k93Var2.m6065c0(-2005338839);
                        pw8.m8565b(strM12188j, null, f40357a, qu4.m8959o(12), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(16), 2, false, 2, 0, null, null, k93Var, 24960, 25008, 239466);
                        k93Var2 = k93Var;
                        k93Var2.m6090p(z3);
                    }
                    ov6.m8196x(k93Var2, z2, z2, z3);
                }
            } else {
                k93Var2.m6056W();
            }
            hj7 hj7VarM6095u = k93Var2.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new C0827w9(rg3Var, ob5Var, z, i, (byte) 5);
            }
        }

        /* JADX INFO: renamed from: f */
        public static final void m12184f(hj3 hj3Var, y73 y73Var, y73 y73Var2, w73 w73Var, f98 f98Var, k93 k93Var, int i) {
            int i2;
            int i3;
            boolean z;
            w73 w73Var2 = w73Var;
            k93 k93Var2 = k93Var;
            List list = hj3Var.f12899f;
            k93Var2.m6067d0(490882607);
            if ((i & 6) == 0) {
                i2 = ((i & 8) == 0 ? k93Var2.m6070f(hj3Var) : k93Var2.m6074h(hj3Var) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                i2 |= k93Var2.m6074h(y73Var) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                i2 |= k93Var2.m6074h(y73Var2) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                i2 |= k93Var2.m6074h(w73Var2) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                i2 |= (32768 & i) == 0 ? k93Var2.m6070f(f98Var) : k93Var2.m6074h(f98Var) ? 16384 : 8192;
            }
            if (k93Var2.m6053T(i2 & 1, (i2 & 9363) != 9362)) {
                xc1 xc1VarM11457a = wc1.m11457a(new C0964zz(24.0f, true, new fr2((byte) 3)), fv7.f10117v, k93Var2, 6);
                int iHashCode = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l = k93Var2.m6082l();
                lb5 lb5Var = lb5.f19503i;
                ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, lb5Var);
                ni1.f23866d.getClass();
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(te4.f33812a0);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(fv7.f10075F, k93Var2, xc1VarM11457a);
                tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
                tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
                tt4.m10369D(k93Var2);
                tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
                String strM2880a = ec4.m2880a((dl8) kk8.f18143I0.getValue(), new Object[0], k93Var2);
                long j = bc1.f2451e;
                q03 q03VarM1997D = cp4.m1997D(k93Var2);
                p13 p13Var = p13.f26603o;
                long jM8959o = qu4.m8959o(19);
                ob5 ob5VarM7531R = ni0.m7531R(lb5Var, 26.0f, 0.0f, 2);
                Object objM6051Q = k93Var2.m6051Q();
                C0769up c0769up = ti1.f33974a;
                if (objM6051Q == c0769up) {
                    objM6051Q = new va3((byte) 22);
                    k93Var2.m6083l0(objM6051Q);
                }
                int i4 = i2;
                pw8.m8565b(strM2880a, e38.m2744b(ob5VarM7531R, false, (y73) objM6051Q), j, jM8959o, null, p13Var, q03VarM1997D, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 1597824, 0, 261928);
                k93Var2 = k93Var;
                if (list.isEmpty()) {
                    i3 = i4;
                    z = false;
                    if (hj3Var.f12903j) {
                        k93Var2.m6065c0(-680503401);
                        lh3.m6818c(f98Var, null, ec4.m2880a((dl8) gk8.f11392e.getValue(), new Object[0], k93Var2), false, k93Var2, 3080 | ((i3 >> 12) & 14), 2);
                        k93Var2.m6090p(false);
                    } else {
                        k93Var2.m6065c0(-680363095);
                        k93Var2.m6090p(false);
                    }
                } else {
                    k93Var2.m6065c0(-681387304);
                    ob5 ob5VarM7964h = ob8.m7964h(lb5Var, m12190l(list, k93Var2));
                    iw5 iw5VarM7564o = ni0.m7564o(2, 26.0f);
                    C0964zz c0964zz = new C0964zz(14.0f, true, new fr2((byte) 3));
                    i3 = i4;
                    boolean z2 = ((i3 & 14) == 4 || ((i3 & 8) != 0 && k93Var2.m6074h(hj3Var))) | ((i3 & 112) == 32) | ((i3 & 896) == 256);
                    Object objM6051Q2 = k93Var2.m6051Q();
                    if (z2 || objM6051Q2 == c0769up) {
                        objM6051Q2 = new kf3(hj3Var, y73Var, y73Var2, (byte) 1);
                        k93Var2.m6083l0(objM6051Q2);
                    }
                    zl5.m13027f(ob5VarM7964h, null, iw5VarM7564o, c0964zz, null, null, false, null, (y73) objM6051Q2, k93Var2, 24960, 490);
                    k93Var2 = k93Var2;
                    z = false;
                    k93Var2.m6090p(false);
                }
                String str = hj3Var.f12906m;
                if (str == null) {
                    k93Var2.m6065c0(-680334328);
                    k93Var2.m6090p(z);
                    w73Var2 = w73Var;
                } else {
                    k93Var2.m6065c0(-680334327);
                    int i5 = (i3 >> 6) & 112;
                    w73Var2 = w73Var;
                    m12185g(str, w73Var2, k93Var2, i5);
                    k93Var2.m6090p(z);
                }
                k93Var2.m6090p(true);
            } else {
                k93Var2.m6056W();
            }
            hj7 hj7VarM6095u = k93Var2.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new C0830wc(hj3Var, y73Var, y73Var2, w73Var2, f98Var, i);
            }
        }

        /* JADX INFO: renamed from: g */
        public static final void m12185g(String str, w73 w73Var, k93 k93Var, int i) {
            int i2;
            byte b;
            k93 k93Var2 = k93Var;
            k93Var2.m6067d0(-2144597568);
            if ((i & 6) == 0) {
                i2 = i | (k93Var2.m6070f(str) ? 4 : 2);
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                i2 |= k93Var2.m6074h(w73Var) ? 32 : 16;
            }
            int i3 = i2;
            if (k93Var2.m6053T(i3 & 1, (i3 & 19) != 18)) {
                ob5 ob5VarM2498q = ds7.m2498q(ni0.m7531R(ob8.m7962f(lb5.f19503i, 1.0f), 26.0f, 0.0f, 2), false, null, new tr7(0), w73Var, 11);
                xc1 xc1VarM11457a = wc1.m11457a(new C0964zz(8.0f, true, new fr2((byte) 3)), fv7.f10117v, k93Var2, 6);
                int iHashCode = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l = k93Var2.m6082l();
                ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM2498q);
                ni1.f23866d.getClass();
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(te4.f33812a0);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(fv7.f10075F, k93Var2, xc1VarM11457a);
                tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
                tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
                tt4.m10369D(k93Var2);
                tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
                pw8.m8565b(str, null, bc1.f2451e, qu4.m8959o(15), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, (i3 & 14) | 24960, 0, 261994);
                pw8.m8565b(ec4.m2880a((dl8) oj8.f25681u0.getValue(), new Object[0], k93Var), null, f40357a, qu4.m8959o(13), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
                k93Var2 = k93Var;
                b = 1;
                k93Var2.m6090p(true);
            } else {
                b = 1;
                k93Var2.m6056W();
            }
            hj7 hj7VarM6095u = k93Var2.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new f20(str, w73Var, i, b);
            }
        }

        /* JADX INFO: renamed from: h */
        public static final void m12186h(final float f, final float f2, final boolean z, final y73 y73Var, final y73 y73Var2, final String str, final se7 se7Var, final m83 m83Var, final m83 m83Var2, final tj3 tj3Var, nj3 nj3Var, pg7 pg7Var, final w73 w73Var, final C0765ul c0765ul, final Integer num, k93 k93Var, final int i) throws Throwable {
            final nj3 nj3Var2;
            final pg7 pg7Var2;
            int i2;
            pg7 pg7Var3;
            ef5 ef5VarM3832u;
            yj3 yj3Var;
            yj3 yj3Var2;
            pg7 pg7Var4;
            Object next;
            ef5 ef5Var;
            nn1 nn1Var;
            nj3 nj3Var3;
            boolean z2;
            jh3 jh3Var;
            k93 k93Var2 = k93Var;
            y73Var.getClass();
            k93Var2.m6067d0(1348839625);
            int i3 = i | (k93Var2.m6064c(f) ? 4 : 2) | (k93Var2.m6064c(f2) ? 32 : 16) | (k93Var2.m6072g(z) ? 256 : 128) | (k93Var2.m6074h(y73Var) ? 2048 : 1024) | (k93Var2.m6074h(y73Var2) ? 16384 : 8192) | (k93Var2.m6070f(str) ? 131072 : 65536) | (k93Var2.m6070f(se7Var) ? 1048576 : 524288) | (k93Var2.m6074h(m83Var) ? 8388608 : 4194304) | (k93Var2.m6074h(m83Var2) ? 67108864 : 33554432) | (k93Var2.m6074h(tj3Var) ? 536870912 : 268435456);
            int i4 = 18 | (k93Var2.m6074h(w73Var) ? 256 : 128) | (k93Var2.m6070f(c0765ul) ? 2048 : 1024) | (k93Var2.m6070f(num) ? 16384 : 8192);
            if (k93Var2.m6053T(i3 & 1, ((i3 & 306783379) == 306783378 && (i4 & 9363) == 9362) ? false : true)) {
                k93Var2.m6058Y();
                int i5 = i & 1;
                C0769up c0769up = ti1.f33974a;
                if (i5 == 0 || k93Var2.m6036B()) {
                    pk9 pk9VarM13103a = zs4.m13103a(k93Var2);
                    if (pk9VarM13103a == null) {
                        fr2.m3619r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                        return;
                    }
                    nj3Var = (nj3) x11.m11772I(fk7.m3566a(nj3.class), pk9VarM13103a.mo1183e(), null, kf2.m6234n(pk9VarM13103a), c84.m1626a(k93Var2), null);
                    qx7 qx7VarM1626a = c84.m1626a(k93Var2);
                    boolean zM6070f = k93Var2.m6070f(null) | k93Var2.m6070f(qx7VarM1626a);
                    Object objM6051Q = k93Var2.m6051Q();
                    if (zM6070f || objM6051Q == c0769up) {
                        objM6051Q = ov6.m8183k(pg7.class, qx7VarM1626a, null, null, k93Var2);
                    }
                    i2 = i4 & (-127);
                    pg7Var3 = (pg7) objM6051Q;
                } else {
                    k93Var2.m6056W();
                    i2 = i4 & (-127);
                    pg7Var3 = pg7Var;
                }
                nj3 nj3Var4 = nj3Var;
                k93Var2.m6091q();
                ef5 ef5VarM3832u2 = fy5.m3832u(nj3Var4.f23908h, k93Var2, 0);
                String str2 = ((hj3) ef5VarM3832u2.getValue()).f12895b;
                String str3 = ((hj3) ef5VarM3832u2.getValue()).f12896c;
                if (se7Var == null) {
                    k93Var2.m6065c0(-431813669);
                    k93Var2.m6090p(false);
                    ef5VarM3832u = null;
                } else {
                    k93Var2.m6065c0(-845213466);
                    ef5VarM3832u = fy5.m3832u(se7Var, k93Var2, (i3 >> 18) & 14);
                    k93Var2.m6090p(false);
                }
                if (ef5VarM3832u == null || (yj3Var = (yj3) ef5VarM3832u.getValue()) == null) {
                    yj3Var = new yj3();
                }
                Iterator it = ((hj3) ef5VarM3832u2.getValue()).f12898e.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        yj3Var2 = yj3Var;
                        pg7Var4 = pg7Var3;
                        next = null;
                        break;
                    }
                    next = it.next();
                    yj3Var2 = yj3Var;
                    yi3 yi3Var = (yi3) next;
                    Iterator it2 = it;
                    pg7Var4 = pg7Var3;
                    if (z14.m12812k(yi3Var.f41909a.f16241f, "wave_hero") && yi3Var.f41909a.f16242g != null) {
                        break;
                    }
                    yj3Var = yj3Var2;
                    it = it2;
                    pg7Var3 = pg7Var4;
                }
                yi3 yi3Var2 = (yi3) next;
                qh3 qh3Var = (yi3Var2 == null || (jh3Var = yi3Var2.f41909a) == null) ? null : jh3Var.f16242g;
                ef5 ef5VarM4851u = i15.m4851u(m83Var2, k93Var2);
                String str4 = ((hj3) ef5VarM3832u2.getValue()).f12895b;
                boolean zM6070f2 = k93Var2.m6070f(ef5VarM4851u) | k93Var2.m6070f(ef5VarM3832u2) | k93Var2.m6074h(qh3Var);
                qh3 qh3Var2 = qh3Var;
                Object objM6051Q2 = k93Var2.m6051Q();
                if (zM6070f2 || objM6051Q2 == c0769up) {
                    ef5Var = ef5VarM3832u2;
                    nn1Var = null;
                    objM6051Q2 = new C0872xh(qh3Var2, ef5VarM4851u, ef5Var, null, (byte) 15);
                    k93Var2.m6083l0(objM6051Q2);
                } else {
                    ef5Var = ef5VarM3832u2;
                    nn1Var = null;
                }
                ph3 ph3Var = qh3.Companion;
                ni0.m7558l(str4, qh3Var2, (m83) objM6051Q2, k93Var2);
                boolean zM6070f3 = k93Var2.m6070f(((hj3) ef5Var.getValue()).f12895b);
                Object objM6051Q3 = k93Var2.m6051Q();
                if (zM6070f3 || objM6051Q3 == c0769up) {
                    objM6051Q3 = i15.m4847q(nn1Var);
                    k93Var2.m6083l0(objM6051Q3);
                }
                ef5 ef5Var2 = (ef5) objM6051Q3;
                Boolean boolValueOf = Boolean.valueOf(z);
                int i6 = i3 & 896;
                boolean zM6074h = k93Var2.m6074h(nj3Var4) | (i6 == 256);
                Object objM6051Q4 = k93Var2.m6051Q();
                if (zM6074h || objM6051Q4 == c0769up) {
                    objM6051Q4 = new zh0(nj3Var4, z, (byte) 2);
                    k93Var2.m6083l0(objM6051Q4);
                }
                nn1 nn1Var2 = nn1Var;
                fy5.m3818g(nj3Var4, boolValueOf, null, (y73) objM6051Q4, k93Var, 8 | ((i3 >> 3) & 112));
                String str5 = ((hj3) ef5Var.getValue()).f12896c;
                if (str5 == null) {
                    str5 = ((hj3) ef5Var.getValue()).f12895b;
                }
                k93Var.m6061a0(-845189279, str5);
                Object objM6051Q5 = k93Var.m6051Q();
                if (objM6051Q5 == c0769up) {
                    objM6051Q5 = i15.m4847q(Boolean.FALSE);
                    k93Var.m6083l0(objM6051Q5);
                }
                ef5 ef5Var3 = (ef5) objM6051Q5;
                Boolean boolValueOf2 = Boolean.valueOf(z);
                boolean z3 = i6 == 256;
                Object objM6051Q6 = k93Var.m6051Q();
                if (z3 || objM6051Q6 == c0769up) {
                    objM6051Q6 = new ui3(z, ef5Var3, nn1Var2, (byte) 0);
                    k93Var.m6083l0(objM6051Q6);
                }
                ni0.m7556k((m83) objM6051Q6, k93Var, boolValueOf2);
                hj3 hj3Var = (hj3) ef5Var.getValue();
                String str6 = (String) ef5Var2.getValue();
                if (str6 == null) {
                    str6 = ((hj3) ef5Var.getValue()).f12908o;
                }
                hj3 hj3VarM4570a = hj3.m4570a(hj3Var, null, null, null, null, false, false, false, false, false, null, null, null, str6, 16383);
                boolean zM6074h2 = k93Var.m6074h(nj3Var4);
                Object objM6051Q7 = k93Var.m6051Q();
                if (zM6074h2 || objM6051Q7 == c0769up) {
                    objM6051Q7 = new e03(0, nj3Var4, nj3.class, "loadMore", "loadMore()V", 0, (byte) 29);
                    k93Var.m6083l0(objM6051Q7);
                }
                w83 w83Var = (x83) objM6051Q7;
                boolean zM6074h3 = k93Var.m6074h(nj3Var4);
                Object objM6051Q8 = k93Var.m6051Q();
                if (zM6074h3 || objM6051Q8 == c0769up) {
                    objM6051Q8 = new vi3(0, nj3Var4, nj3.class, "refreshRecent", "refreshRecent()V", 0, (byte) 0);
                    k93Var.m6083l0(objM6051Q8);
                }
                w83 w83Var2 = (x83) objM6051Q8;
                boolean zM6074h4 = k93Var.m6074h(nj3Var4) | ((i3 & 7168) == 2048);
                Object objM6051Q9 = k93Var.m6051Q();
                if (zM6074h4 || objM6051Q9 == c0769up) {
                    objM6051Q9 = new sa3(nj3Var4, y73Var, (byte) 4);
                    k93Var.m6083l0(objM6051Q9);
                }
                y73 y73Var3 = (y73) objM6051Q9;
                boolean zM6074h5 = k93Var.m6074h(nj3Var4);
                Object objM6051Q10 = k93Var.m6051Q();
                if (zM6074h5 || objM6051Q10 == c0769up) {
                    objM6051Q10 = new ni3(nj3Var4, (byte) 0);
                    k93Var.m6083l0(objM6051Q10);
                }
                w73 w73Var2 = (w73) objM6051Q10;
                w73 w73Var3 = (w73) w83Var;
                w73 w73Var4 = (w73) w83Var2;
                boolean zM6074h6 = k93Var.m6074h(nj3Var4) | k93Var.m6070f(str2) | k93Var.m6070f(str3);
                Object objM6051Q11 = k93Var.m6051Q();
                if (zM6074h6 || objM6051Q11 == c0769up) {
                    objM6051Q11 = new C0618qn(nj3Var4, str2, str3, (byte) 15);
                    k93Var.m6083l0(objM6051Q11);
                }
                m83 m83Var3 = (m83) objM6051Q11;
                boolean zM6070f4 = k93Var.m6070f(ef5Var2) | ((i3 & 29360128) == 8388608) | k93Var.m6074h(nj3Var4);
                Object objM6051Q12 = k93Var.m6051Q();
                if (zM6070f4 || objM6051Q12 == c0769up) {
                    objM6051Q12 = new kf3(m83Var, nj3Var4, ef5Var2, (byte) 2);
                    k93Var.m6083l0(objM6051Q12);
                }
                y73 y73Var4 = (y73) objM6051Q12;
                boolean zM6074h7 = k93Var.m6074h(nj3Var4);
                Object objM6051Q13 = k93Var.m6051Q();
                if (zM6074h7 || objM6051Q13 == c0769up) {
                    objM6051Q13 = new ni3(nj3Var4, (byte) 1);
                    k93Var.m6083l0(objM6051Q13);
                }
                w73 w73Var5 = (w73) objM6051Q13;
                boolean zM6074h8 = k93Var.m6074h(nj3Var4);
                Object objM6051Q14 = k93Var.m6051Q();
                if (zM6074h8 || objM6051Q14 == c0769up) {
                    objM6051Q14 = new ee1(nj3Var4, ef5Var3, (byte) 22);
                    k93Var.m6083l0(objM6051Q14);
                }
                w73 w73Var6 = (w73) objM6051Q14;
                int i7 = i3 << 3;
                int i8 = hj3.f12893p | (i7 & 112) | (i7 & 896) | (i7 & 7168) | ((i3 << 6) & 3670016);
                tj3 tj3Var2 = tj3.f34045d;
                int i9 = i2 << 15;
                m12182d(hj3VarM4570a, f, f2, z, pg7Var4, y73Var3, y73Var2, w73Var2, w73Var3, w73Var4, m83Var3, str, yj3Var2, tj3Var, y73Var4, w73Var5, w73Var6, w73Var, c0765ul, num, k93Var, i8, ((i3 >> 12) & 112) | 4096 | ((i3 >> 18) & 7168) | (i9 & 29360128) | (i9 & 234881024) | (i9 & 1879048192));
                k93Var2 = k93Var;
                if (((Boolean) ef5Var3.getValue()).booleanValue() && z) {
                    k93Var2.m6065c0(-429492822);
                    z2 = false;
                    ef5 ef5VarM3832u3 = fy5.m3832u(nj3Var4.f23904d, k93Var2, 0);
                    xf7 xf7Var = ((dk3) ef5VarM3832u3.getValue()).f6285a;
                    boolean z4 = ((dk3) ef5VarM3832u3.getValue()).f6286b;
                    boolean z5 = ((dk3) ef5VarM3832u3.getValue()).f6287c;
                    boolean z6 = ((dk3) ef5VarM3832u3.getValue()).f6288d || ((dk3) ef5VarM3832u3.getValue()).f6289e;
                    boolean zM6074h9 = k93Var2.m6074h(nj3Var4);
                    Object objM6051Q15 = k93Var2.m6051Q();
                    if (zM6074h9 || objM6051Q15 == c0769up) {
                        objM6051Q15 = new e03(0, nj3Var4, nj3.class, "loadWaveSettings", "loadWaveSettings()V", 0, (byte) 28);
                        k93Var2.m6083l0(objM6051Q15);
                    }
                    w83 w83Var3 = (x83) objM6051Q15;
                    boolean zM6074h10 = k93Var2.m6074h(nj3Var4);
                    Object objM6051Q16 = k93Var2.m6051Q();
                    if (zM6074h10 || objM6051Q16 == c0769up) {
                        nj3Var3 = nj3Var4;
                        objM6051Q16 = new C0308i8(2, nj3Var3, nj3.class, "applyWaveSettings", "applyWaveSettings(Lcom/skiy/lane/data/model/RecommendationDiscoveryLevel;Lkotlin/jvm/functions/Function0;)V", 0, (byte) 23);
                        k93Var2.m6083l0(objM6051Q16);
                    } else {
                        nj3Var3 = nj3Var4;
                    }
                    w83 w83Var4 = (x83) objM6051Q16;
                    Object objM6051Q17 = k93Var2.m6051Q();
                    if (objM6051Q17 == c0769up) {
                        objM6051Q17 = new zq0(ef5Var3, (byte) 26);
                        k93Var2.m6083l0(objM6051Q17);
                    }
                    ck3.m1793a(xf7Var, z5, z6, (w73) objM6051Q17, (w73) w83Var3, (m83) w83Var4, z4, k93Var2, 24582);
                    k93Var2.m6090p(false);
                } else {
                    nj3Var3 = nj3Var4;
                    z2 = false;
                    k93Var2.m6065c0(-428955623);
                    k93Var2.m6090p(false);
                }
                k93Var2.m6090p(z2);
                nj3Var2 = nj3Var3;
                pg7Var2 = pg7Var4;
            } else {
                k93Var2.m6056W();
                nj3Var2 = nj3Var;
                pg7Var2 = pg7Var;
            }
            hj7 hj7VarM6095u = k93Var2.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83(f, f2, z, y73Var, y73Var2, str, se7Var, m83Var, m83Var2, tj3Var, nj3Var2, pg7Var2, w73Var, c0765ul, num, i) { // from class: gi3

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ float f11156i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ float f11157j;

                    /* JADX INFO: renamed from: k */
                    public final /* synthetic */ boolean f11158k;

                    /* JADX INFO: renamed from: l */
                    public final /* synthetic */ y73 f11159l;

                    /* JADX INFO: renamed from: m */
                    public final /* synthetic */ y73 f11160m;

                    /* JADX INFO: renamed from: n */
                    public final /* synthetic */ String f11161n;

                    /* JADX INFO: renamed from: o */
                    public final /* synthetic */ se7 f11162o;

                    /* JADX INFO: renamed from: p */
                    public final /* synthetic */ m83 f11163p;

                    /* JADX INFO: renamed from: q */
                    public final /* synthetic */ m83 f11164q;

                    /* JADX INFO: renamed from: r */
                    public final /* synthetic */ tj3 f11165r;

                    /* JADX INFO: renamed from: s */
                    public final /* synthetic */ nj3 f11166s;

                    /* JADX INFO: renamed from: t */
                    public final /* synthetic */ pg7 f11167t;

                    /* JADX INFO: renamed from: u */
                    public final /* synthetic */ w73 f11168u;

                    /* JADX INFO: renamed from: v */
                    public final /* synthetic */ C0765ul f11169v;

                    /* JADX INFO: renamed from: w */
                    public final /* synthetic */ Integer f11170w;

                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) throws Throwable {
                        ((Integer) obj2).getClass();
                        int iM4828F = i15.m4828F(1073741825);
                        xi3.m12186h(this.f11156i, this.f11157j, this.f11158k, this.f11159l, this.f11160m, this.f11161n, this.f11162o, this.f11163p, this.f11164q, this.f11165r, this.f11166s, this.f11167t, this.f11168u, this.f11169v, this.f11170w, (k93) obj, iM4828F);
                        return dc9.f5870a;
                    }
                };
            }
        }

        /* JADX WARN: Code duplicated, block: B:124:0x04a4  */
        /* JADX WARN: Code duplicated, block: B:125:0x04a6  */
        /* JADX WARN: Code duplicated, block: B:128:0x04ad  */
        /* JADX WARN: Code duplicated, block: B:129:0x04af  */
        /* JADX WARN: Code duplicated, block: B:132:0x04b7  */
        /* JADX WARN: Code duplicated, block: B:133:0x04b9  */
        /* JADX WARN: Code duplicated, block: B:136:0x04c1  */
        /* JADX WARN: Code duplicated, block: B:137:0x04c3  */
        /* JADX WARN: Code duplicated, block: B:140:0x04cb  */
        /* JADX WARN: Code duplicated, block: B:141:0x04cd  */
        /* JADX WARN: Code duplicated, block: B:144:0x04d5  */
        /* JADX WARN: Code duplicated, block: B:145:0x04d7  */
        /* JADX WARN: Code duplicated, block: B:148:0x04df  */
        /* JADX WARN: Code duplicated, block: B:149:0x04e1  */
        /* JADX WARN: Code duplicated, block: B:152:0x04e9  */
        /* JADX WARN: Code duplicated, block: B:153:0x04eb  */
        /* JADX WARN: Code duplicated, block: B:159:0x04f9  */
        /* JADX WARN: Code duplicated, block: B:161:0x052d A[PHI: r0 r3 r4 r5 r8 r11 r12 r63 r65
  0x052d: PHI (r0v5 float) = (r0v4 float), (r0v26 float) binds: [B:121:0x0479, B:118:0x0456] A[DONT_GENERATE, DONT_INLINE]
  0x052d: PHI (r3v8 float) = (r3v7 float), (r3v24 float) binds: [B:121:0x0479, B:118:0x0456] A[DONT_GENERATE, DONT_INLINE]
  0x052d: PHI (r4v7 float) = (r4v6 float), (r4v17 float) binds: [B:121:0x0479, B:118:0x0456] A[DONT_GENERATE, DONT_INLINE]
  0x052d: PHI (r5v10 java.util.List) = (r5v9 java.util.List), (r5v20 java.util.List) binds: [B:121:0x0479, B:118:0x0456] A[DONT_GENERATE, DONT_INLINE]
  0x052d: PHI (r8v8 int) = (r8v7 int), (r8v17 int) binds: [B:121:0x0479, B:118:0x0456] A[DONT_GENERATE, DONT_INLINE]
  0x052d: PHI (r11v2 ??) = (r11v18 ??), (r11v19 ??) binds: [B:121:0x0479, B:118:0x0456] A[DONT_GENERATE, DONT_INLINE]
  0x052d: PHI (r12v9 int) = (r12v34 int), (r12v35 int) binds: [B:121:0x0479, B:118:0x0456] A[DONT_GENERATE, DONT_INLINE]
  0x052d: PHI (r63v1 int) = (r63v0 int), (r63v3 int) binds: [B:121:0x0479, B:118:0x0456] A[DONT_GENERATE, DONT_INLINE]
  0x052d: PHI (r65v1 lb5) = (r65v0 lb5), (r65v3 lb5) binds: [B:121:0x0479, B:118:0x0456] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:163:0x0564  */
        /* JADX WARN: Code duplicated, block: B:165:0x056c  */
        /* JADX WARN: Code duplicated, block: B:169:0x058a A[LOOP:2: B:167:0x0584->B:169:0x058a, LOOP_END] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13 */
        /* JADX WARN: Type inference failed for: r0v14 */
        /* JADX WARN: Type inference failed for: r0v16 */
        /* JADX WARN: Type inference failed for: r0v18 */
        /* JADX WARN: Type inference failed for: r0v20 */
        /* JADX WARN: Type inference failed for: r0v25 */
        /* JADX WARN: Type inference failed for: r11v1 */
        /* JADX WARN: Type inference failed for: r11v13, types: [k93] */
        /* JADX WARN: Type inference failed for: r11v16 */
        /* JADX WARN: Type inference failed for: r11v17 */
        /* JADX WARN: Type inference failed for: r11v18 */
        /* JADX WARN: Type inference failed for: r11v19 */
        /* JADX WARN: Type inference failed for: r11v2, types: [k93] */
        /* JADX WARN: Type inference failed for: r11v3, types: [k93] */
        /* JADX WARN: Type inference failed for: r11v6 */
        /* JADX WARN: Type inference failed for: r11v7 */
        /* JADX WARN: Type inference failed for: r11v9, types: [k93] */
        /* JADX WARN: Type inference failed for: r12v13, types: [boolean] */
        /* JADX WARN: Type inference failed for: r12v15 */
        /* JADX WARN: Type inference failed for: r12v32 */
        /* JADX WARN: Type inference failed for: r12v33 */
        /* JADX WARN: Type inference failed for: r13v11, types: [k93] */
        /* JADX WARN: Type inference failed for: r14v5, types: [boolean] */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v12 */
        /* JADX WARN: Type inference failed for: r1v14 */
        /* JADX WARN: Type inference failed for: r1v15 */
        /* JADX WARN: Type inference failed for: r1v17 */
        /* JADX WARN: Type inference failed for: r1v18 */
        /* JADX WARN: Type inference failed for: r1v20 */
        /* JADX WARN: Type inference failed for: r1v21 */
        /* JADX WARN: Type inference failed for: r1v23 */
        /* JADX WARN: Type inference failed for: r1v24 */
        /* JADX WARN: Type inference failed for: r1v26 */
        /* JADX WARN: Type inference failed for: r1v27 */
        /* JADX WARN: Type inference failed for: r1v29 */
        /* JADX WARN: Type inference failed for: r1v30 */
        /* JADX WARN: Type inference failed for: r1v36 */
        /* JADX WARN: Type inference failed for: r1v37 */
        /* JADX WARN: Type inference failed for: r1v38 */
        /* JADX WARN: Type inference failed for: r1v39 */
        /* JADX WARN: Type inference failed for: r1v40 */
        /* JADX WARN: Type inference failed for: r1v41 */
        /* JADX WARN: Type inference failed for: r1v42 */
        /* JADX WARN: Type inference failed for: r6v0, types: [k93] */
        /* JADX WARN: Type inference failed for: r6v1, types: [k93] */
        /* JADX WARN: Type inference failed for: r6v13 */
        /* JADX WARN: Type inference failed for: r6v14, types: [k93] */
        /* JADX WARN: Type inference failed for: r6v16, types: [k93] */
        /* JADX WARN: Type inference failed for: r6v17 */
        /* JADX WARN: Type inference failed for: r6v18 */
        /* JADX WARN: Type inference failed for: r6v20 */
        /* JADX WARN: Type inference failed for: r6v22, types: [k93] */
        /* JADX WARN: Type inference failed for: r6v23 */
        /* JADX WARN: Type inference failed for: r6v24 */
        /* JADX WARN: Type inference failed for: r6v25 */
        /* JADX WARN: Type inference failed for: r6v26 */
        /* JADX WARN: Type inference failed for: r6v27 */
        /* JADX WARN: Type inference failed for: r6v28 */
        /* JADX WARN: Type inference failed for: r6v29 */
        /* JADX WARN: Type inference failed for: r6v3, types: [k93] */
        /* JADX WARN: Type inference failed for: r6v30 */
        /* JADX WARN: Type inference failed for: r6v7, types: [k93] */
        /* JADX WARN: Type inference failed for: r74v0, types: [k93] */
        /* JADX INFO: renamed from: i */
        public static final void m12187i(final jh3 jh3Var, final String str, final String str2, final uj7 uj7Var, final boolean z, final pg7 pg7Var, final y73 y73Var, final y73 y73Var2, k93 k93Var, final int i) {
            ?? r6;
            int i2;
            qh1 qh1Var;
            qh1 qh1Var2;
            qh1 qh1Var3;
            C0769up c0769up;
            lb5 lb5Var;
            dc4 dc4Var;
            boolean z2;
            int i3;
            ?? r7;
            int i4;
            List list;
            lb5 lb5Var2;
            float f;
            float f2;
            float f3;
            int i5;
            int i6;
            ?? r11;
            jh3 jh3Var2;
            int i7;
            lb5 lb5Var3;
            boolean z3;
            Iterator itM8190r;
            int i8;
            ?? r12;
            ?? r13;
            int i9;
            ?? r0;
            ?? r1;
            ?? r2;
            ?? r3;
            ?? r4;
            ?? r5;
            ?? r8;
            ?? r9;
            int i10;
            Object objM6051Q;
            ?? r10;
            dc4 dc4Var2;
            boolean z4;
            boolean z5;
            ?? r14 = k93Var;
            qh1 qh1Var4 = fv7.f10073D;
            qh1 qh1Var5 = fv7.f10076G;
            qh1 qh1Var6 = fv7.f10074E;
            qh1 qh1Var7 = fv7.f10075F;
            r14.m6067d0(-226696208);
            int i11 = i | (r14.m6070f(jh3Var) ? 4 : 2) | (r14.m6070f(str) ? 32 : 16) | (r14.m6070f(str2) ? 256 : 128) | (r14.m6070f(uj7Var) ? 2048 : 1024) | (r14.m6072g(z) ? 16384 : 8192) | (r14.m6070f(pg7Var) ? 131072 : 65536) | (r14.m6074h(y73Var) ? 1048576 : 524288) | (r14.m6074h(y73Var2) ? 8388608 : 4194304);
            if (r14.m6053T(i11 & 1, (i11 & 4793491) != 4793490)) {
                C0964zz c0964zz = new C0964zz(24.0f, true, new fr2((byte) 3));
                kx0 kx0Var = fv7.f10117v;
                xc1 xc1VarM11457a = wc1.m11457a(c0964zz, kx0Var, r14, 6);
                int iHashCode = Long.hashCode(r14.f17470T);
                n16 n16VarM6082l = r14.m6082l();
                lb5 lb5Var4 = lb5.f19503i;
                ob5 ob5VarM11941P = C0863x8.m11941P(r14, lb5Var4);
                ni1.f23866d.getClass();
                r14.m6071f0();
                boolean z6 = r14.f17469S;
                dc4 dc4Var3 = te4.f33812a0;
                if (z6) {
                    r14.m6080k(dc4Var3);
                } else {
                    r14.m6089o0();
                }
                tt4.m10372G(qh1Var7, r14, xc1VarM11457a);
                tt4.m10372G(qh1Var6, r14, n16VarM6082l);
                ml1.m7232t(iHashCode, r14, qh1Var5, r14);
                tt4.m10372G(qh1Var4, r14, ob5VarM11941P);
                String str3 = jh3Var.f16237b;
                List list2 = jh3Var.f16239d;
                boolean zM7654p0 = nl8.m7654p0(str3);
                C0769up c0769up2 = ti1.f33974a;
                if (zM7654p0) {
                    i2 = i11;
                    qh1Var = qh1Var5;
                    qh1Var2 = qh1Var6;
                    qh1Var3 = qh1Var7;
                    c0769up = c0769up2;
                    lb5Var = lb5Var4;
                    dc4Var = dc4Var3;
                    z2 = true;
                    i3 = 0;
                    r14.m6065c0(-544382520);
                    r14.m6090p(false);
                    r7 = r14;
                } else {
                    r14.m6065c0(-545032156);
                    ob5 ob5VarM7531R = ni0.m7531R(lb5Var4, 26.0f, 0.0f, 2);
                    cu7 cu7VarM628a = au7.m628a(new C0964zz(10.0f, true, new fr2((byte) 3)), fv7.f10115t, r14, 54);
                    int iHashCode2 = Long.hashCode(r14.f17470T);
                    n16 n16VarM6082l2 = r14.m6082l();
                    ob5 ob5VarM11941P2 = C0863x8.m11941P(r14, ob5VarM7531R);
                    r14.m6071f0();
                    if (r14.f17469S) {
                        r14.m6080k(dc4Var3);
                    } else {
                        r14.m6089o0();
                    }
                    tt4.m10372G(qh1Var7, r14, cu7VarM628a);
                    tt4.m10372G(qh1Var6, r14, n16VarM6082l2);
                    ml1.m7232t(iHashCode2, r14, qh1Var5, r14);
                    tt4.m10372G(qh1Var4, r14, ob5VarM11941P2);
                    ug3 ug3Var = jh3Var.f16240e;
                    if (ug3Var == null || nl8.m7654p0(ug3Var.f35641d)) {
                        ug3Var = null;
                    }
                    if (ug3Var == null) {
                        r14.m6065c0(-1719759397);
                        r14.m6090p(false);
                        z5 = true;
                    } else {
                        r14.m6065c0(-1719759396);
                        z5 = true;
                        m12179a(ug3Var.f35641d, ob8.m7970n(lb5Var4, 32.0f), z14.m12812k(ug3Var.f35638a, "artist") ? ot7.f26218a : ot7.m8136b(8.0f), false, r14, 48, 8);
                        r14.m6090p(false);
                    }
                    String str4 = jh3Var.f16237b;
                    long j = bc1.f2451e;
                    q03 q03VarM1997D = cp4.m1997D(r14);
                    p13 p13Var = p13.f26603o;
                    long jM8959o = qu4.m8959o(19);
                    Object objM6051Q2 = r14.m6051Q();
                    Object obj = objM6051Q2;
                    if (objM6051Q2 == c0769up2) {
                        va3 va3Var = new va3((byte) 20);
                        r14.m6083l0(va3Var);
                        obj = va3Var;
                    }
                    qh1Var = qh1Var5;
                    z2 = z5;
                    qh1Var2 = qh1Var6;
                    qh1Var3 = qh1Var7;
                    i3 = 0;
                    c0769up = c0769up2;
                    lb5Var = lb5Var4;
                    dc4Var = dc4Var3;
                    i2 = i11;
                    pw8.m8565b(str4, e38.m2744b(lb5Var4, false, (y73) obj), j, jM8959o, null, p13Var, q03VarM1997D, 0L, null, null, 0L, 0, false, 0, 0, null, null, r14, 1597824, 0, 261928);
                    ?? r15 = r14;
                    r15.m6090p(z2);
                    r15.m6090p(false);
                    r7 = r15;
                }
                String lowerCase = jh3Var.f16241f.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                int iHashCode3 = lowerCase.hashCode();
                float f4 = 14.0f;
                if (iHashCode3 != -1112196153) {
                    if (iHashCode3 == -444314602) {
                        int i12 = i3;
                        ?? r16 = r7;
                        i4 = i2;
                        list = 
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0444: MOVE (r5v20 'list' java.util.List) = (r30v1 java.util.List) (LINE:1093) in method: xi3.i(jh3, java.lang.String, java.lang.String, uj7, boolean, pg7, y73, y73, k93, int):void, file: classes.dex
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r30v1 java.util.List
                            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                            */
                        /*
                            Method dump skipped, instruction units count: 1535
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: p000.xi3.m12187i(jh3, java.lang.String, java.lang.String, uj7, boolean, pg7, y73, y73, k93, int):void");
                    }

                    /* JADX INFO: renamed from: j */
                    public static final String m12188j(rg3 rg3Var) {
                        if (z14.m12812k(rg3Var.f30435b, "artist")) {
                            return null;
                        }
                        String str = rg3Var.f30438e;
                        if (str != null) {
                            if (nl8.m7654p0(str)) {
                                str = null;
                            }
                            if (str != null) {
                                return str;
                            }
                        }
                        String str2 = rg3Var.f30440g;
                        if (str2 == null || nl8.m7654p0(str2)) {
                            return null;
                        }
                        return str2;
                    }

                    /* JADX INFO: renamed from: k */
                    public static final boolean m12189k(rg3 rg3Var) {
                        return (z14.m12812k(rg3Var.f30435b, "playlist") && xb1.m12051b0(f40358b, rg3Var.f30442i)) ? false : true;
                    }

                    /* JADX INFO: renamed from: l */
                    public static final float m12190l(List list, k93 k93Var) {
                        float f;
                        gb2 gb2Var;
                        float f2;
                        we2 we2Var = oj1.f25525h;
                        float fMo848G = ((e42) k93Var.m6078j(we2Var)).mo848G(f40363g) * 2.0f;
                        float fMo848G2 = ((e42) k93Var.m6078j(we2Var)).mo848G(f40364h) * 2.0f;
                        Iterator it = list.iterator();
                        if (it.hasNext()) {
                            rg3 rg3Var = (rg3) it.next();
                            boolean zM12812k = z14.m12812k(rg3Var.f30435b, "banner");
                            float f3 = f40362f;
                            float f4 = f40361e;
                            float f5 = f40359c;
                            float f6 = f40360d;
                            if (zM12812k) {
                                f = f6;
                            } else {
                                boolean zM12189k = m12189k(rg3Var);
                                boolean z = m12188j(rg3Var) != null;
                                f = ((zM12189k || z) ? f4 : 0.0f) + f5 + (zM12189k ? fMo848G : 0.0f) + ((zM12189k && z) ? f3 : 0.0f) + (z ? fMo848G2 : 0.0f);
                            }
                            gb2 gb2Var2 = new gb2(f);
                            while (it.hasNext()) {
                                rg3 rg3Var2 = (rg3) it.next();
                                if (z14.m12812k(rg3Var2.f30435b, "banner")) {
                                    f2 = f6;
                                } else {
                                    boolean zM12189k2 = m12189k(rg3Var2);
                                    boolean z2 = m12188j(rg3Var2) != null;
                                    f2 = ((zM12189k2 || z2) ? f4 : 0.0f) + f5 + (zM12189k2 ? fMo848G : 0.0f) + ((zM12189k2 && z2) ? f3 : 0.0f) + (z2 ? fMo848G2 : 0.0f);
                                }
                                gb2 gb2Var3 = new gb2(f2);
                                if (gb2Var2.compareTo(gb2Var3) < 0) {
                                    gb2Var2 = gb2Var3;
                                }
                            }
                            gb2Var = gb2Var2;
                        } else {
                            gb2Var = null;
                        }
                        if (gb2Var != null) {
                            return gb2Var.f10801i;
                        }
                        return 0.0f;
                    }

                    /* JADX INFO: renamed from: m */
                    public static final boolean m12191m(ri4 ri4Var, vg3 vg3Var) {
                        int i = ri4Var.f30569o;
                        List<si4> list = ri4Var.f30566l;
                        if (i != vg3Var.f37018b.mo2805a() || list.isEmpty()) {
                            return false;
                        }
                        if (list.isEmpty()) {
                            return true;
                        }
                        for (si4 si4Var : list) {
                            e68 e68Var = vg3Var.f37018b;
                            if (!e68Var.f7224i.containsKey(si4Var.f32354k)) {
                                return false;
                            }
                        }
                        return true;
                    }
                }
