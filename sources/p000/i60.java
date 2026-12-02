package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i60 {

    /* JADX INFO: renamed from: a */
    public static final long f13817a = jo7.m5801h(4279241999L);

    /* JADX INFO: renamed from: b */
    public static final float f13818b = 530.0f;

    /* JADX INFO: renamed from: c */
    public static final float f13819c = 720.0f;

    /* JADX INFO: renamed from: d */
    public static final float f13820d = 800.0f;

    /* JADX INFO: renamed from: e */
    public static final float f13821e = 490.0f;

    /* JADX INFO: renamed from: f */
    public static final float f13822f = 20.0f;

    /* JADX INFO: renamed from: g */
    public static final long f13823g = jo7.m5801h(4289176741L);

    /* JADX WARN: Code duplicated, block: B:63:0x01ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:66:0x01c6  */
    /* JADX INFO: renamed from: a */
    public static final void m4877a(o20 o20Var, w73 w73Var, ob5 ob5Var, k93 k93Var, int i) {
        int i2;
        String strM2880a;
        String str;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(957989847);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var2.m6070f(o20Var) : k93Var2.m6074h(o20Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var2.m6074h(w73Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var2.m6070f(ob5Var) ? 256 : 128;
        }
        if (k93Var2.m6053T(i2 & 1, (i2 & 147) != 146)) {
            boolean z = o20Var.f24709c;
            w00 w00Var = o20Var.f24711e;
            boolean z2 = z || o20Var.f24720n != null;
            jg8 jg8VarM8873b = AbstractC0622qr.m8873b(z2 ? 1.0f : 0.0f, x11.m11780Q(180, 0, null, 6), "artist-candle-ready", k93Var2, 3120, 20);
            ob5 ob5VarM7531R = ni0.m7531R(qp4.m8834C(ob8.m7964h(ob5Var, 48.0f), 0.0f, z2, null, new tr7(0), w73Var, 5), 12.0f, 0.0f, 2);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7531R);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z3 = k93Var2.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z3) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var2, s15VarM9036c);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var2, numValueOf);
            tt4.m10369D(k93Var2);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P);
            ob5 ob5VarM340i = AbstractC0021ak.m340i(lb5.f19503i, ((Number) jg8VarM8873b.getValue()).floatValue());
            cu7 cu7VarM628a = au7.m628a(new C0964zz(6.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var2, 54);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM340i);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var2, cu7VarM628a);
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P2);
            pw8.m8565b("🕯️", null, 0L, qu4.m8959o(16), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24582, 0, 262126);
            if (o20Var.f24709c) {
                k93Var.m6065c0(1887121951);
                if (w00Var == null || (str = w00Var.f37887b) == null) {
                    if (w00Var != null) {
                        k93Var.m6065c0(1584898666);
                        strM2880a = ec4.m2880a((dl8) oj8.f25688y.getValue(), new Object[0], k93Var);
                    } else {
                        k93Var.m6065c0(1584900174);
                        strM2880a = ec4.m2880a((dl8) bk8.f2818G0.getValue(), new Object[0], k93Var);
                    }
                    k93Var.m6090p(false);
                } else {
                    if (nl8.m7654p0(str)) {
                        str = null;
                    }
                    if (str != null) {
                        strM2880a = str;
                    } else {
                        if (w00Var != null) {
                            k93Var.m6065c0(1584898666);
                            strM2880a = ec4.m2880a((dl8) oj8.f25688y.getValue(), new Object[0], k93Var);
                        } else {
                            k93Var.m6065c0(1584900174);
                            strM2880a = ec4.m2880a((dl8) bk8.f2818G0.getValue(), new Object[0], k93Var);
                        }
                        k93Var.m6090p(false);
                    }
                }
            } else {
                k93Var.m6065c0(1584893712);
                strM2880a = ec4.m2880a((dl8) gk8.f11363N.getValue(), new Object[0], k93Var);
            }
            k93Var.m6090p(false);
            long j = bc1.f2451e;
            pw8.m8565b(strM2880a, new if4(1.0f, false), bc1.m1005c(w00Var != null ? 0.58f : 1.0f, j), qu4.m8959o(16), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var, 24576, 24960, 241512);
            k93Var2 = k93Var;
            if (w00Var != null) {
                k93Var2.m6065c0(1584913521);
                pw8.m8565b("›", null, j, qu4.m8959o(20), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var2, 24966, 0, 262122);
                k93Var2 = k93Var2;
            } else {
                k93Var2.m6065c0(1887725025);
            }
            k93Var2.m6090p(false);
            k93Var2.m6090p(true);
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0727tk(o20Var, w73Var, ob5Var, i, (byte) 4);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m4878b(final fb4 fb4Var, final n60 n60Var, final boolean z, final w73 w73Var, final w73 w73Var2, final w73 w73Var3, final ob5 ob5Var, final long j, final ob5 ob5Var2, k93 k93Var, final int i) {
        int i2;
        long j2;
        dc4 dc4Var;
        pr3 pr3VarM8857p;
        String strM2880a;
        long j3;
        String strValueOf;
        long j4;
        String strValueOf2;
        k93 k93Var2 = k93Var;
        fb4Var.getClass();
        long j5 = fb4Var.f9158i;
        n60Var.getClass();
        boolean z2 = n60Var.f23321n;
        w73Var.getClass();
        w73Var2.getClass();
        w73Var3.getClass();
        k93Var2.m6067d0(2079553373);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var2.m6070f(fb4Var) : k93Var2.m6074h(fb4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? k93Var2.m6070f(n60Var) : k93Var2.m6074h(n60Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var2.m6072g(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var2.m6074h(w73Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var2.m6074h(w73Var2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= k93Var2.m6074h(w73Var3) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= k93Var2.m6070f(ob5Var) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= k93Var2.m6068e(j) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i2 |= k93Var2.m6070f(ob5Var2) ? 67108864 : 33554432;
        }
        int i3 = i2;
        if (k93Var2.m6053T(i3 & 1, (i3 & 38347923) != 38347922)) {
            boolean z3 = (fb4Var.f9159j.isEmpty() && n60Var.f23309b.isEmpty() && n60Var.f23310c.f31506a.isEmpty()) ? false : true;
            ob5 ob5VarM7533T = ni0.m7533T(ni0.m7531R(ob8.m7962f(ob5Var, 1.0f), 26.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 1.0f, 7);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7533T);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z4 = k93Var2.f17469S;
            dc4 dc4Var2 = te4.f33812a0;
            if (z4) {
                k93Var2.m6080k(dc4Var2);
            } else {
                k93Var2.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var2, numValueOf);
            tt4.m10369D(k93Var2);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P);
            String str = fb4Var.f9150a;
            long j6 = bc1.f2451e;
            pw8.m8565b(str, null, j6, qu4.m8959o(28), null, null, cp4.m1996C(k93Var2), 0L, null, null, qu4.m8959o(34), 2, false, 2, 0, null, null, k93Var, 24960, 25008, 239466);
            k93 k93Var3 = k93Var;
            lb5 lb5Var = lb5.f19503i;
            if (j5 >= 100) {
                tc5.m10179v(k93Var3, -1956401417, lb5Var, 10.0f, k93Var3);
                dl8 dl8Var = (dl8) gk8.f11371R.getValue();
                if (j5 >= 1000000) {
                    j3 = 1000000;
                    j4 = 1000000;
                } else {
                    j3 = 1000;
                    if (j5 >= 1000) {
                        j4 = 1000000;
                    } else {
                        strValueOf = String.valueOf(j5);
                    }
                    j2 = j6;
                    pw8.m8565b(ec4.m2880a(dl8Var, new Object[]{strValueOf}, k93Var3), ob5Var2, j, qu4.m8959o(15), null, null, cp4.m1997D(k93Var3), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var, ((i3 >> 21) & 112) | 24576 | ((i3 >> 15) & 896), 24960, 241512);
                    k93Var3 = k93Var;
                    k93Var3.m6090p(false);
                }
                long j7 = j5 / j3;
                long j8 = (j5 % j3) / (j3 / 10);
                if (j8 == 0) {
                    strValueOf2 = String.valueOf(j7);
                } else {
                    strValueOf2 = j7 + "," + j8;
                }
                strValueOf = strValueOf2 + " " + (j3 == j4 ? jd4.m5641b(mc4.f21511U7, new Object[0]) : jd4.m5641b(mc4.f21645d7, new Object[0]));
                j2 = j6;
                pw8.m8565b(ec4.m2880a(dl8Var, new Object[]{strValueOf}, k93Var3), ob5Var2, j, qu4.m8959o(15), null, null, cp4.m1997D(k93Var3), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var, ((i3 >> 21) & 112) | 24576 | ((i3 >> 15) & 896), 24960, 241512);
                k93Var3 = k93Var;
                k93Var3.m6090p(false);
            } else {
                j2 = j6;
                k93Var3.m6065c0(-1955967045);
                k93Var3.m6090p(false);
            }
            ob5 ob5VarM8180h = ov6.m8180h(lb5Var, 22.0f, k93Var3, lb5Var, 1.0f);
            cu7 cu7VarM628a = au7.m628a(new C0964zz(12.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var3, 54);
            int iHashCode2 = Long.hashCode(k93Var3.f17470T);
            n16 n16VarM6082l2 = k93Var3.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var3, ob5VarM8180h);
            k93Var3.m6071f0();
            if (k93Var3.f17469S) {
                dc4Var = dc4Var2;
                k93Var3.m6080k(dc4Var);
            } else {
                dc4Var = dc4Var2;
                k93Var3.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var3, cu7VarM628a);
            tt4.m10372G(qh1Var2, k93Var3, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var3, qh1Var3, k93Var3);
            tt4.m10372G(qh1Var4, k93Var3, ob5VarM11941P2);
            boolean z5 = !n60Var.f23315h;
            ob5 ob5VarM7964h = ob8.m7964h(new if4(1.0f, true), 52.0f);
            mt7 mt7VarM8136b = ot7.m8136b(18.0f);
            iw5 iw5Var = h21.f12063a;
            dc4 dc4Var3 = dc4Var;
            long j9 = j2;
            k93 k93Var4 = k93Var3;
            o99.m7857c(w73Var, ob5VarM7964h, z5, mt7VarM8136b, h21.m4358a(j9, jo7.m5801h(4279374354L), bc1.m1005c(0.72f, j2), jo7.m5801h(4279374354L), k93Var4, 0), null, null, null, e72.m2831y(63436243, new C0867xc(n60Var, (byte) 2), k93Var4), k93Var, ((i3 >> 9) & 14) | 805306368, 480);
            z14.m12806d(w73Var3, ob8.m7970n(lb5Var, 52.0f), z3 && !z2, null, null, b04.f1909g, k93Var, ((i3 >> 15) & 14) | 1572912, 56);
            ob5 ob5VarM2498q = ds7.m2498q(C0863x8.m11969p(e72.m2814h(ob8.m7970n(lb5Var, 56.0f), ot7.f26218a), bc1.m1005c(z3 ? 1.0f : 0.55f, j9), e65.f7205r), z3 && !z2, null, new tr7(0), w73Var2, 10);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
            int iHashCode3 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l3 = k93Var.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, ob5VarM2498q);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var3);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, s15VarM9036c);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P3);
            if (z2) {
                k93Var.m6065c0(420383349);
                la7.m6675a(ob8.m7970n(lb5Var, 25.0f), jo7.m5801h(4279242768L), 2.0f, 0L, 0, 0.0f, k93Var, 438, 56);
                k93Var2 = k93Var;
                k93Var2.m6090p(false);
            } else {
                k93Var2 = k93Var;
                k93Var2.m6065c0(420653142);
                if (z) {
                    pr3VarM8857p = k15.m5954k();
                    k93Var2.m6065c0(-124973311);
                    strM2880a = ec4.m2880a((dl8) kk8.f18148L.getValue(), new Object[0], k93Var2);
                } else {
                    pr3VarM8857p = qp4.m8857p();
                    k93Var2.m6065c0(-124971961);
                    strM2880a = ec4.m2880a((dl8) kk8.f18177b0.getValue(), new Object[0], k93Var2);
                }
                k93Var2.m6090p(false);
                lq3.m6935a(pr3VarM8857p, strM2880a, ob8.m7970n(lb5Var, 31.0f), jo7.m5801h(4279242768L), k93Var2, 3456, 0);
                k93Var2.m6090p(false);
            }
            ov6.m8196x(k93Var2, true, true, true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: r50
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    i60.m4878b(fb4Var, n60Var, z, w73Var, w73Var2, w73Var3, ob5Var, j, ob5Var2, (k93) obj, i15.m4828F(i | 1));
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m4879c(final float f, k93 k93Var, final int i) {
        int i2;
        k93Var.m6067d0(1891280616);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6064c(f) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 3) != 2)) {
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (objM6051Q == c0769up) {
                objM6051Q = zl5.m13004D(new pe8(jo7.m5801h(4280360480L), 4539628425434680525L, 4.0f, 0.72f, 1.0f));
                k93Var.m6083l0(objM6051Q);
            }
            List list = (List) objM6051Q;
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM6216A = kf2.m6216A(ob8.m7960d(lb5Var, 1.0f), null, k93Var, 6, 1);
            Object objM6051Q2 = k93Var.m6051Q();
            if (objM6051Q2 == c0769up) {
                objM6051Q2 = new C0099cm((byte) 28);
                k93Var.m6083l0(objM6051Q2);
            }
            ob5 ob5VarM2743a = e38.m2743a(ob5VarM6216A, (y73) objM6051Q2);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM2743a);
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
            qz0.m9034a(k15.m5965v(e72.m2814h(ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), f13820d), ot7.m8137c(38.0f, 38.0f, 12)), f13817a, list, null, 12), k93Var, 0);
            ob5 ob5VarM7960d = ob8.m7960d(lb5Var, 1.0f);
            boolean z = (i2 & 14) == 4;
            Object objM6051Q3 = k93Var.m6051Q();
            if (z || objM6051Q3 == c0769up) {
                objM6051Q3 = new s50(f, (byte) 0);
                k93Var.m6083l0(objM6051Q3);
            }
            zl5.m13026e(ob5VarM7960d, null, null, null, null, null, false, null, (y73) objM6051Q3, k93Var, 12582918, 382);
            k93Var.m6090p(true);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: t50
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int iM4828F = i15.m4828F(i | 1);
                    i60.m4879c(f, (k93) obj, iM4828F);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m4880d(ob5 ob5Var, mt7 mt7Var, k93 k93Var, int i, int i2) {
        int i3;
        k93Var.m6067d0(1482963854);
        if ((i & 6) == 0) {
            i3 = (k93Var.m6070f(ob5Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i3 | (((i2 & 2) == 0 && k93Var.m6070f(mt7Var)) ? 32 : 16);
        if (k93Var.m6053T(i4 & 1, (i4 & 19) != 18)) {
            k93Var.m6058Y();
            if ((i & 1) != 0 && !k93Var.m6036B()) {
                k93Var.m6056W();
                int i5 = i2 & 2;
            } else if ((i2 & 2) != 0) {
                mt7Var = ot7.m8136b(8.0f);
            }
            k93Var.m6091q();
            qz0.m9034a(C0863x8.m11969p(e72.m2814h(ob5Var, mt7Var), jo7.m5801h(4281348144L), e65.f7205r), k93Var, 0);
        } else {
            k93Var.m6056W();
        }
        mt7 mt7Var2 = mt7Var;
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new c60(ob5Var, mt7Var2, i, i2, (byte) 0);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m4881e(w73 w73Var, nb3 nb3Var, ob5 ob5Var, k93 k93Var, int i) {
        int i2;
        k93Var.m6067d0(-2016047241);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6074h(w73Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? k93Var.m6070f(nb3Var) : k93Var.m6074h(nb3Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6070f(ob5Var) ? 256 : 128;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            e72.m2809c(nb3Var, ot7.f26218a, ob8.m7970n(ob5Var, 46.0f), null, 0L, e72.m2831y(-1086011407, new C0756uc(w73Var, (byte) 7), k93Var), k93Var, nb3.f23497d | 196608 | ((i2 >> 3) & 14), 24);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0727tk((byte) 5, i, w73Var, nb3Var, ob5Var);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m4882f(String str, final float f, final w73 w73Var, final o83 o83Var, final y73 y73Var, final y73 y73Var2, final m83 m83Var, m83 m83Var2, final n83 n83Var, final y73 y73Var3, y60 y60Var, l86 l86Var, k93 k93Var, final int i) {
        final m83 m83Var3;
        final y60 y60Var2;
        final l86 l86Var2;
        l86 l86Var3;
        y60 y60Var3;
        boolean z;
        int i2;
        Object obj;
        y60 y60Var4;
        int i3;
        boolean z2;
        final String str2 = str;
        str2.getClass();
        w73Var.getClass();
        o83Var.getClass();
        y73Var.getClass();
        y73Var2.getClass();
        m83Var.getClass();
        m83Var2.getClass();
        n83Var.getClass();
        y73Var3.getClass();
        k93Var.m6067d0(-1592252981);
        int i4 = i | (k93Var.m6070f(str2) ? 4 : 2) | (k93Var.m6064c(f) ? 32 : 16) | (k93Var.m6074h(w73Var) ? 256 : 128) | (k93Var.m6074h(o83Var) ? 2048 : 1024) | (k93Var.m6074h(y73Var) ? 16384 : 8192) | (k93Var.m6074h(y73Var2) ? 131072 : 65536) | (k93Var.m6074h(m83Var) ? 1048576 : 524288) | (k93Var.m6074h(m83Var2) ? 8388608 : 4194304) | (k93Var.m6074h(n83Var) ? 67108864 : 33554432) | (k93Var.m6074h(y73Var3) ? 536870912 : 268435456);
        if (k93Var.m6053T(i4 & 1, (i4 & 306783379) != 306783378)) {
            k93Var.m6058Y();
            int i5 = i & 1;
            Object obj2 = ti1.f33974a;
            if (i5 == 0 || k93Var.m6036B()) {
                pk9 pk9VarM13103a = zs4.m13103a(k93Var);
                if (pk9VarM13103a == null) {
                    fr2.m3619r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                y60 y60Var5 = (y60) x11.m11772I(fk7.m3566a(y60.class), pk9VarM13103a.mo1183e(), null, kf2.m6234n(pk9VarM13103a), c84.m1626a(k93Var), null);
                qx7 qx7VarM1626a = c84.m1626a(k93Var);
                boolean zM6070f = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a);
                Object objM6051Q = k93Var.m6051Q();
                if (zM6070f || objM6051Q == obj2) {
                    objM6051Q = ov6.m8183k(l86.class, qx7VarM1626a, null, null, k93Var);
                }
                l86Var3 = (l86) objM6051Q;
                y60Var3 = y60Var5;
            } else {
                k93Var.m6056W();
                y60Var3 = y60Var;
                l86Var3 = l86Var;
            }
            k93Var.m6091q();
            ef5 ef5VarM3832u = fy5.m3832u(y60Var3.f41396d, k93Var, 0);
            ef5 ef5VarM3832u2 = fy5.m3832u(y60Var3.f41398f, k93Var, 0);
            ef5 ef5VarM3832u3 = fy5.m3832u(y60Var3.f41400h, k93Var, 0);
            ef5 ef5VarM12515L = y95.m12515L(l86Var3, k93Var, 8);
            se7 se7Var = l86Var3.f19399y;
            List list = ((n60) ef5VarM3832u.getValue()).f23309b;
            if (list.isEmpty()) {
                fb4 fb4Var = ((n60) ef5VarM3832u.getValue()).f23308a;
                list = fb4Var != null ? fb4Var.f9159j : null;
                if (list == null) {
                    list = wn2.f38991i;
                }
            }
            if (list.isEmpty()) {
                list = ((n60) ef5VarM3832u.getValue()).f23310c.f31506a;
            }
            int i6 = i4 & 14;
            boolean z3 = i6 == 4;
            Object objM6051Q2 = k93Var.m6051Q();
            if (z3 || objM6051Q2 == obj2) {
                objM6051Q2 = new n96(str2);
                k93Var.m6083l0(objM6051Q2);
            }
            n96 n96Var = (n96) objM6051Q2;
            boolean zM6070f2 = k93Var.m6070f(l86Var3) | k93Var.m6070f(list) | k93Var.m6070f(n96Var);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q3 == obj2) {
                z = true;
                objM6051Q3 = iz1.m5373w(new C0203fe(se7Var, list, n96Var, (byte) 1));
                k93Var.m6083l0(objM6051Q3);
            } else {
                z = true;
            }
            ef5 ef5VarM3830s = fy5.m3830s((ex2) objM6051Q3, jt4.m5872t(list, (sa6) se7Var.f32186i.getValue(), n96Var), k93Var, 0);
            boolean zM6074h = k93Var.m6074h(y60Var3) | (i6 == 4 ? z : false);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6074h || objM6051Q4 == obj2) {
                objM6051Q4 = new e20(y60Var3, str2, null, (byte) 3);
                k93Var.m6083l0(objM6051Q4);
            }
            ni0.m7556k((m83) objM6051Q4, k93Var, str2);
            int i7 = i4 & 234881024;
            boolean zM6074h2 = k93Var.m6074h(y60Var3) | (i6 == 4) | ((i4 & 7168) == 2048) | (i7 == 67108864);
            Object objM6051Q5 = k93Var.m6051Q();
            if (zM6074h2 || objM6051Q5 == obj2) {
                i2 = i4;
                obj = obj2;
                y60Var4 = y60Var3;
                i3 = i6;
                z2 = false;
                Object c0314ie = new C0314ie(y60Var4, str2, o83Var, n83Var, (nn1) null, (byte) 4);
                k93Var.m6083l0(c0314ie);
                objM6051Q5 = c0314ie;
            } else {
                i2 = i4;
                y60Var4 = y60Var3;
                obj = obj2;
                z2 = false;
                i3 = i6;
            }
            ni0.m7558l(y60Var4, str2, (m83) objM6051Q5, k93Var);
            n60 n60Var = (n60) ef5VarM3832u.getValue();
            jy7 jy7VarM6740H = ld0.m6740H(k93Var);
            o20 o20Var = (o20) ef5VarM3832u3.getValue();
            boolean z4 = ((k59) ef5VarM3830s.getValue()) == k59.f17347j ? true : z2;
            lh6 lh6Var = (lh6) ef5VarM12515L.getValue();
            boolean zM6074h3 = k93Var.m6074h(y60Var4);
            Object objM6051Q6 = k93Var.m6051Q();
            if (zM6074h3 || objM6051Q6 == obj) {
                objM6051Q6 = new C0015ae(0, y60Var4, y60.class, "retry", "retry()Lkotlin/Unit;", 8, (byte) 3);
                k93Var.m6083l0(objM6051Q6);
            }
            w73 w73Var2 = (w73) objM6051Q6;
            boolean zM6074h4 = k93Var.m6074h(y60Var4);
            Object objM6051Q7 = k93Var.m6051Q();
            if (zM6074h4 || objM6051Q7 == obj) {
                objM6051Q7 = new C0673s3(0, y60Var4, y60.class, "toggleFollow", "toggleFollow()V", 0, (byte) 26);
                k93Var.m6083l0(objM6051Q7);
            }
            w83 w83Var = (x83) objM6051Q7;
            boolean zM6074h5 = k93Var.m6074h(y60Var4);
            Object objM6051Q8 = k93Var.m6051Q();
            if (zM6074h5 || objM6051Q8 == obj) {
                objM6051Q8 = new C0673s3(0, y60Var4, y60.class, "toggleRecommendationExclusion", "toggleRecommendationExclusion()V", 0, (byte) 27);
                k93Var.m6083l0(objM6051Q8);
            }
            w83 w83Var2 = (x83) objM6051Q8;
            boolean zM6074h6 = k93Var.m6074h(y60Var4);
            Object objM6051Q9 = k93Var.m6051Q();
            if (zM6074h6 || objM6051Q9 == obj) {
                objM6051Q9 = new C0673s3(0, y60Var4, y60.class, "ensureExclusionStatus", "ensureExclusionStatus()V", 0, (byte) 28);
                k93Var.m6083l0(objM6051Q9);
            }
            w83 w83Var3 = (x83) objM6051Q9;
            boolean zM6074h7 = k93Var.m6074h(y60Var4);
            Object objM6051Q10 = k93Var.m6051Q();
            if (zM6074h7 || objM6051Q10 == obj) {
                objM6051Q10 = new C0673s3(0, y60Var4, y60.class, "clearOptionsErrors", "clearOptionsErrors()V", 0, (byte) 29);
                k93Var.m6083l0(objM6051Q10);
            }
            w83 w83Var4 = (x83) objM6051Q10;
            boolean zM6074h8 = k93Var.m6074h(y60Var4);
            Object objM6051Q11 = k93Var.m6051Q();
            if (zM6074h8 || objM6051Q11 == obj) {
                objM6051Q11 = new e60(0, y60Var4, y60.class, "openRecommendationFeedback", "openRecommendationFeedback()V", 0, (byte) 0);
                k93Var.m6083l0(objM6051Q11);
            }
            w83 w83Var5 = (x83) objM6051Q11;
            boolean zM6074h9 = k93Var.m6074h(y60Var4);
            Object objM6051Q12 = k93Var.m6051Q();
            if (zM6074h9 || objM6051Q12 == obj) {
                objM6051Q12 = new C0557p(1, y60Var4, y60.class, "playTopTrack", "playTopTrack(I)V", 0, (byte) 12);
                k93Var.m6083l0(objM6051Q12);
            }
            w83 w83Var6 = (x83) objM6051Q12;
            w73 w73Var3 = (w73) w83Var;
            w73 w73Var4 = (w73) w83Var2;
            w73 w73Var5 = (w73) w83Var3;
            w73 w73Var6 = (w73) w83Var4;
            w73 w73Var7 = (w73) w83Var5;
            boolean zM6074h10 = k93Var.m6074h(y60Var4) | k93Var.m6074h(l86Var3) | k93Var.m6074h(n96Var);
            Object objM6051Q13 = k93Var.m6051Q();
            if (zM6074h10 || objM6051Q13 == obj) {
                objM6051Q13 = new C0053bc(y60Var4, l86Var3, n96Var, (byte) 7);
                k93Var.m6083l0(objM6051Q13);
            }
            w73 w73Var8 = (w73) objM6051Q13;
            boolean zM6074h11 = k93Var.m6074h(y60Var4);
            Object objM6051Q14 = k93Var.m6051Q();
            if (zM6074h11 || objM6051Q14 == obj) {
                objM6051Q14 = new o50(y60Var4, (byte) 0);
                k93Var.m6083l0(objM6051Q14);
            }
            w73 w73Var9 = (w73) objM6051Q14;
            y73 y73Var4 = (y73) w83Var6;
            boolean zM6074h12 = k93Var.m6074h(y60Var4) | k93Var.m6070f(ef5VarM3832u) | (i7 == 67108864) | (i3 == 4);
            Object objM6051Q15 = k93Var.m6051Q();
            if (zM6074h12 || objM6051Q15 == obj) {
                Object c0437lr = new C0437lr(y60Var4, n83Var, str2, ef5VarM3832u, (byte) 1);
                str2 = str2;
                k93Var.m6083l0(c0437lr);
                objM6051Q15 = c0437lr;
            }
            y73 y73Var5 = (y73) objM6051Q15;
            boolean zM6074h13 = k93Var.m6074h(y60Var4) | k93Var.m6070f(ef5VarM3832u) | ((i2 & 1879048192) == 536870912);
            Object objM6051Q16 = k93Var.m6051Q();
            if (zM6074h13 || objM6051Q16 == obj) {
                objM6051Q16 = new C0053bc(y60Var4, y73Var3, ef5VarM3832u, (byte) 8);
                k93Var.m6083l0(objM6051Q16);
            }
            w73 w73Var10 = (w73) objM6051Q16;
            boolean z5 = ((i2 & 3670016) == 1048576) | (i3 == 4);
            Object objM6051Q17 = k93Var.m6051Q();
            if (z5 || objM6051Q17 == obj) {
                final byte b = 0;
                objM6051Q17 = new y73() { // from class: a60
                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final Object mo37c(Object obj3) {
                        byte b2 = b;
                        dc9 dc9Var = dc9.f5870a;
                        String str3 = str2;
                        m83 m83Var4 = m83Var;
                        String str4 = (String) obj3;
                        switch (b2) {
                            case 0:
                                str4.getClass();
                                m83Var4.mo5o(str3, str4);
                                break;
                            default:
                                str4.getClass();
                                m83Var4.mo5o(str3, str4);
                                break;
                        }
                        return dc9Var;
                    }
                };
                k93Var.m6083l0(objM6051Q17);
            }
            y73 y73Var6 = (y73) objM6051Q17;
            boolean z6 = ((i2 & 29360128) == 8388608) | (i3 == 4);
            Object objM6051Q18 = k93Var.m6051Q();
            if (z6 || objM6051Q18 == obj) {
                m83Var3 = m83Var2;
                final byte b2 = 1;
                objM6051Q18 = new y73() { // from class: a60
                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final Object mo37c(Object obj3) {
                        byte b3 = b2;
                        dc9 dc9Var = dc9.f5870a;
                        String str3 = str2;
                        m83 m83Var4 = m83Var3;
                        String str4 = (String) obj3;
                        switch (b3) {
                            case 0:
                                str4.getClass();
                                m83Var4.mo5o(str3, str4);
                                break;
                            default:
                                str4.getClass();
                                m83Var4.mo5o(str3, str4);
                                break;
                        }
                        return dc9Var;
                    }
                };
                k93Var.m6083l0(objM6051Q18);
            } else {
                m83Var3 = m83Var2;
            }
            int i8 = i2 << 9;
            l86 l86Var4 = l86Var3;
            Object obj3 = obj;
            m4883g(n60Var, jy7VarM6740H, o20Var, z4, f, w73Var, w73Var2, w73Var3, w73Var4, w73Var5, w73Var6, w73Var7, w73Var8, w73Var9, y73Var4, y73Var5, w73Var10, y73Var, y73Var2, y73Var6, (y73) objM6051Q18, lh6Var, k93Var, n60.f23307o | (o20.f24706q << 6) | (i8 & 57344) | (i8 & 458752));
            lh7 lh7Var = (lh7) ef5VarM3832u2.getValue();
            boolean zM6074h14 = k93Var.m6074h(y60Var4);
            Object objM6051Q19 = k93Var.m6051Q();
            if (zM6074h14 || objM6051Q19 == obj3) {
                objM6051Q19 = new C0557p(1, y60Var4, y60.class, "chooseRecommendationFeedback", "chooseRecommendationFeedback(Lcom/skiy/lane/data/model/RecommendationFeedbackValue;)V", 0, (byte) 11);
                k93Var.m6083l0(objM6051Q19);
            }
            y73 y73Var7 = (y73) ((x83) objM6051Q19);
            boolean zM6074h15 = k93Var.m6074h(y60Var4);
            Object objM6051Q20 = k93Var.m6051Q();
            if (zM6074h15 || objM6051Q20 == obj3) {
                objM6051Q20 = new C0673s3(0, y60Var4, y60.class, "resetRecommendationFeedback", "resetRecommendationFeedback()V", 0, (byte) 23);
                k93Var.m6083l0(objM6051Q20);
            }
            w73 w73Var11 = (w73) ((x83) objM6051Q20);
            boolean zM6074h16 = k93Var.m6074h(y60Var4);
            Object objM6051Q21 = k93Var.m6051Q();
            if (zM6074h16 || objM6051Q21 == obj3) {
                objM6051Q21 = new C0673s3(0, y60Var4, y60.class, "retryRecommendationFeedback", "retryRecommendationFeedback()V", 0, (byte) 24);
                k93Var.m6083l0(objM6051Q21);
            }
            w73 w73Var12 = (w73) ((x83) objM6051Q21);
            boolean zM6074h17 = k93Var.m6074h(y60Var4);
            Object objM6051Q22 = k93Var.m6051Q();
            if (zM6074h17 || objM6051Q22 == obj3) {
                objM6051Q22 = new C0673s3(0, y60Var4, y60.class, "closeRecommendationFeedback", "closeRecommendationFeedback()V", 0, (byte) 25);
                k93Var.m6083l0(objM6051Q22);
            }
            jh7.m5705c(lh7Var, y73Var7, w73Var11, w73Var12, (w73) ((x83) objM6051Q22), null, k93Var, 0);
            l86Var2 = l86Var4;
            y60Var2 = y60Var4;
        } else {
            m83Var3 = m83Var2;
            k93Var.m6056W();
            y60Var2 = y60Var;
            l86Var2 = l86Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            final String str3 = str2;
            final m83 m83Var4 = m83Var3;
            hj7VarM6095u.f12920d = new m83(str3, f, w73Var, o83Var, y73Var, y73Var2, m83Var, m83Var4, n83Var, y73Var3, y60Var2, l86Var2, i) { // from class: d60

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ String f5549i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ float f5550j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ w73 f5551k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ o83 f5552l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ y73 f5553m;

                /* JADX INFO: renamed from: n */
                public final /* synthetic */ y73 f5554n;

                /* JADX INFO: renamed from: o */
                public final /* synthetic */ m83 f5555o;

                /* JADX INFO: renamed from: p */
                public final /* synthetic */ m83 f5556p;

                /* JADX INFO: renamed from: q */
                public final /* synthetic */ n83 f5557q;

                /* JADX INFO: renamed from: r */
                public final /* synthetic */ y73 f5558r;

                /* JADX INFO: renamed from: s */
                public final /* synthetic */ y60 f5559s;

                /* JADX INFO: renamed from: t */
                public final /* synthetic */ l86 f5560t;

                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj4, Object obj5) {
                    ((Integer) obj5).getClass();
                    int iM4828F = i15.m4828F(1);
                    i60.m4882f(this.f5549i, this.f5550j, this.f5551k, this.f5552l, this.f5553m, this.f5554n, this.f5555o, this.f5556p, this.f5557q, this.f5558r, this.f5559s, this.f5560t, (k93) obj4, iM4828F);
                    return dc9.f5870a;
                }
            };
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r44v6 java.lang.Object
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    /* JADX INFO: renamed from: g */
    public static final void m4883g(final p000.n60 r88, final p000.jy7 r89, final p000.o20 r90, final boolean r91, final float r92, final p000.w73 r93, final p000.w73 r94, final p000.w73 r95, final p000.w73 r96, final p000.w73 r97, final p000.w73 r98, final p000.w73 r99, final p000.w73 r100, final p000.w73 r101, final p000.y73 r102, final p000.y73 r103, final p000.w73 r104, final p000.y73 r105, final p000.y73 r106, final p000.y73 r107, final p000.y73 r108, final p000.lh6 r109, p000.k93 r110, final int r111) {
        /*
            Method dump skipped, instruction units count: 3306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.i60.m4883g(n60, jy7, o20, boolean, float, w73, w73, w73, w73, w73, w73, w73, w73, w73, y73, y73, w73, y73, y73, y73, y73, lh6, k93, int):void");
    }

    /* JADX WARN: Code duplicated, block: B:33:0x005a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0060  */
    /* JADX WARN: Code duplicated, block: B:36:0x0063  */
    /* JADX WARN: Code duplicated, block: B:40:0x006a  */
    /* JADX WARN: Code duplicated, block: B:42:0x006f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0073  */
    /* JADX WARN: Code duplicated, block: B:46:0x007b  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0087  */
    /* JADX WARN: Code duplicated, block: B:53:0x008a  */
    /* JADX WARN: Code duplicated, block: B:55:0x008e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0093  */
    /* JADX WARN: Code duplicated, block: B:58:0x0098  */
    /* JADX WARN: Code duplicated, block: B:60:0x009e  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:78:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:85:0x0134  */
    /* JADX WARN: Code duplicated, block: B:86:0x013a  */
    /* JADX WARN: Code duplicated, block: B:89:0x0191  */
    /* JADX WARN: Code duplicated, block: B:90:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:92:0x0203  */
    /* JADX WARN: Code duplicated, block: B:95:0x020e  */
    /* JADX WARN: Code duplicated, block: B:97:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: h */
    public static final void m4884h(final w73 w73Var, final fb4 fb4Var, w73 w73Var2, final ob5 ob5Var, w73 w73Var3, nb3 nb3Var, k93 k93Var, final int i, final int i2) {
        int i3;
        w73 w73Var4;
        int i4;
        w73 w73Var5;
        int i5;
        int i6;
        boolean zM6074h;
        int i7;
        int i8;
        boolean z;
        final nb3 nb3Var2;
        final w73 w73Var6;
        hj7 hj7VarM6095u;
        C0769up c0769up;
        w73 w73Var7;
        nb3 nb3Var3;
        uz0 uz0Var;
        lb5 lb5Var;
        byte b;
        int i9;
        w73 w73Var8;
        w73 w73Var9;
        boolean z2;
        Object objM6051Q;
        Object objM6051Q2;
        int i10;
        nb3 nb3Var4 = nb3Var;
        k93Var.m6067d0(-1303717920);
        if ((i & 6) == 0) {
            i3 = (k93Var.m6074h(w73Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? k93Var.m6070f(fb4Var) : k93Var.m6074h(fb4Var) ? 32 : 16;
        }
        int i11 = i2 & 4;
        if (i11 == 0) {
            if ((i & 384) == 0) {
                w73Var4 = w73Var2;
                i3 |= k93Var.m6074h(w73Var4) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                if (k93Var.m6070f(ob5Var)) {
                    i10 = 2048;
                } else {
                    i10 = 1024;
                }
                i3 |= i10;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    w73Var5 = w73Var3;
                    if (k93Var.m6074h(w73Var5)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 32;
                if (i6 != 0) {
                    i3 |= 196608;
                } else if ((i & 196608) == 0) {
                    if ((262144 & i) == 0) {
                        zM6074h = k93Var.m6070f(nb3Var4);
                    } else {
                        zM6074h = k93Var.m6074h(nb3Var4);
                    }
                    if (zM6074h) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                i8 = i3;
                if ((74899 & i8) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (k93Var.m6053T(i8 & 1, z)) {
                    c0769up = ti1.f33974a;
                    if (i11 != 0) {
                        objM6051Q2 = k93Var.m6051Q();
                        if (objM6051Q2 == c0769up) {
                            objM6051Q2 = new C0061bk((byte) 29);
                            k93Var.m6083l0(objM6051Q2);
                        }
                        w73Var4 = (w73) objM6051Q2;
                    }
                    if (i4 != 0) {
                        objM6051Q = k93Var.m6051Q();
                        if (objM6051Q == c0769up) {
                            objM6051Q = new u50((byte) 0);
                            k93Var.m6083l0(objM6051Q);
                        }
                        w73Var7 = (w73) objM6051Q;
                    } else {
                        w73Var7 = w73Var5;
                    }
                    if (i6 != 0) {
                        nb3Var4 = null;
                    }
                    nb3Var3 = nb3Var4;
                    ob5 ob5VarM7964h = ob8.m7964h(ni0.m7533T(j15.m5440H(qp4.m8847f(ob8.m7962f(ob5Var, 1.0f))), 24.0f, 18.0f, 24.0f, 0.0f, 8), 46.0f);
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
                    int iHashCode = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l = k93Var.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7964h);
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
                    mt7 mt7Var = ot7.f26218a;
                    mx0 mx0Var = fv7.f10108m;
                    uz0Var = uz0.f36301a;
                    lb5Var = lb5.f19503i;
                    ob5 ob5VarM7970n = ob8.m7970n(uz0Var.m10834b(lb5Var, mx0Var), 46.0f);
                    bh1 bh1VarM2831y = e72.m2831y(1894921056, new C0756uc(w73Var, (byte) 6), k93Var);
                    b = nb3.f23497d;
                    i9 = b | 196608 | ((i8 >> 15) & 14);
                    w73Var8 = w73Var4;
                    e72.m2809c(nb3Var3, mt7Var, ob5VarM7970n, null, 0L, bh1VarM2831y, k93Var, i9, 24);
                    if (fb4Var != null) {
                        k93Var.m6065c0(-1558068852);
                        w73Var9 = w73Var7;
                        z2 = true;
                        e72.m2809c(nb3Var3, ot7.m8136b(28.0f), ob8.m7975s(ob8.m7964h(uz0Var.m10834b(lb5Var, fv7.f10109n), 46.0f), 0.0f, 190.0f, 1), w73Var9, 0L, e72.m2831y(431797413, new C0867xc(fb4Var, (byte) 3), k93Var), k93Var, i9 | ((i8 >> 3) & 7168), 16);
                        m4881e(w73Var8, nb3Var3, uz0Var.m10834b(lb5Var, fv7.f10110o), k93Var, ((i8 >> 6) & 14) | (b << 3) | ((i8 >> 12) & 112));
                        k93Var.m6090p(false);
                    } else {
                        w73Var9 = w73Var7;
                        z2 = true;
                        k93Var.m6065c0(-1557242392);
                        k93Var.m6090p(false);
                    }
                    k93Var.m6090p(z2);
                    w73Var4 = w73Var8;
                    nb3Var2 = nb3Var3;
                    w73Var6 = w73Var9;
                } else {
                    k93Var.m6056W();
                    nb3Var2 = nb3Var4;
                    w73Var6 = w73Var5;
                }
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    final w73 w73Var10 = w73Var4;
                    hj7VarM6095u.f12920d = new m83() { // from class: v50
                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            i60.m4884h(w73Var, fb4Var, w73Var10, ob5Var, w73Var6, nb3Var2, (k93) obj, i15.m4828F(i | 1), i2);
                            return dc9.f5870a;
                        }
                    };
                }
            }
            i3 |= 24576;
            w73Var5 = w73Var3;
            i6 = i2 & 32;
            if (i6 != 0) {
                i3 |= 196608;
            } else if ((i & 196608) == 0) {
                if ((262144 & i) == 0) {
                    zM6074h = k93Var.m6070f(nb3Var4);
                } else {
                    zM6074h = k93Var.m6074h(nb3Var4);
                }
                if (zM6074h) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i3 |= i7;
            }
            i8 = i3;
            if ((74899 & i8) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (k93Var.m6053T(i8 & 1, z)) {
                c0769up = ti1.f33974a;
                if (i11 != 0) {
                    objM6051Q2 = k93Var.m6051Q();
                    if (objM6051Q2 == c0769up) {
                        objM6051Q2 = new C0061bk((byte) 29);
                        k93Var.m6083l0(objM6051Q2);
                    }
                    w73Var4 = (w73) objM6051Q2;
                }
                if (i4 != 0) {
                    objM6051Q = k93Var.m6051Q();
                    if (objM6051Q == c0769up) {
                        objM6051Q = new u50((byte) 0);
                        k93Var.m6083l0(objM6051Q);
                    }
                    w73Var7 = (w73) objM6051Q;
                } else {
                    w73Var7 = w73Var5;
                }
                if (i6 != 0) {
                    nb3Var4 = null;
                }
                nb3Var3 = nb3Var4;
                ob5 ob5VarM7964h2 = ob8.m7964h(ni0.m7533T(j15.m5440H(qp4.m8847f(ob8.m7962f(ob5Var, 1.0f))), 24.0f, 18.0f, 24.0f, 0.0f, 8), 46.0f);
                s15 s15VarM9036c2 = qz0.m9036c(fv7.f10105j, false);
                int iHashCode2 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l2 = k93Var.m6082l();
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM7964h2);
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
                mt7 mt7Var2 = ot7.f26218a;
                mx0 mx0Var2 = fv7.f10108m;
                uz0Var = uz0.f36301a;
                lb5Var = lb5.f19503i;
                ob5 ob5VarM7970n2 = ob8.m7970n(uz0Var.m10834b(lb5Var, mx0Var2), 46.0f);
                bh1 bh1VarM2831y2 = e72.m2831y(1894921056, new C0756uc(w73Var, (byte) 6), k93Var);
                b = nb3.f23497d;
                i9 = b | 196608 | ((i8 >> 15) & 14);
                w73Var8 = w73Var4;
                e72.m2809c(nb3Var3, mt7Var2, ob5VarM7970n2, null, 0L, bh1VarM2831y2, k93Var, i9, 24);
                if (fb4Var != null) {
                    k93Var.m6065c0(-1558068852);
                    w73Var9 = w73Var7;
                    z2 = true;
                    e72.m2809c(nb3Var3, ot7.m8136b(28.0f), ob8.m7975s(ob8.m7964h(uz0Var.m10834b(lb5Var, fv7.f10109n), 46.0f), 0.0f, 190.0f, 1), w73Var9, 0L, e72.m2831y(431797413, new C0867xc(fb4Var, (byte) 3), k93Var), k93Var, i9 | ((i8 >> 3) & 7168), 16);
                    m4881e(w73Var8, nb3Var3, uz0Var.m10834b(lb5Var, fv7.f10110o), k93Var, ((i8 >> 6) & 14) | (b << 3) | ((i8 >> 12) & 112));
                    k93Var.m6090p(false);
                } else {
                    w73Var9 = w73Var7;
                    z2 = true;
                    k93Var.m6065c0(-1557242392);
                    k93Var.m6090p(false);
                }
                k93Var.m6090p(z2);
                w73Var4 = w73Var8;
                nb3Var2 = nb3Var3;
                w73Var6 = w73Var9;
            } else {
                k93Var.m6056W();
                nb3Var2 = nb3Var4;
                w73Var6 = w73Var5;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                final w73 w73Var11 = w73Var4;
                hj7VarM6095u.f12920d = new m83() { // from class: v50
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        i60.m4884h(w73Var, fb4Var, w73Var11, ob5Var, w73Var6, nb3Var2, (k93) obj, i15.m4828F(i | 1), i2);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i3 |= 384;
        w73Var4 = w73Var2;
        if ((i & 3072) == 0) {
            if (k93Var.m6070f(ob5Var)) {
                i10 = 2048;
            } else {
                i10 = 1024;
            }
            i3 |= i10;
        }
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                w73Var5 = w73Var3;
                if (k93Var.m6074h(w73Var5)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                i3 |= 196608;
            } else if ((i & 196608) == 0) {
                if ((262144 & i) == 0) {
                    zM6074h = k93Var.m6070f(nb3Var4);
                } else {
                    zM6074h = k93Var.m6074h(nb3Var4);
                }
                if (zM6074h) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i3 |= i7;
            }
            i8 = i3;
            if ((74899 & i8) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (k93Var.m6053T(i8 & 1, z)) {
                c0769up = ti1.f33974a;
                if (i11 != 0) {
                    objM6051Q2 = k93Var.m6051Q();
                    if (objM6051Q2 == c0769up) {
                        objM6051Q2 = new C0061bk((byte) 29);
                        k93Var.m6083l0(objM6051Q2);
                    }
                    w73Var4 = (w73) objM6051Q2;
                }
                if (i4 != 0) {
                    objM6051Q = k93Var.m6051Q();
                    if (objM6051Q == c0769up) {
                        objM6051Q = new u50((byte) 0);
                        k93Var.m6083l0(objM6051Q);
                    }
                    w73Var7 = (w73) objM6051Q;
                } else {
                    w73Var7 = w73Var5;
                }
                if (i6 != 0) {
                    nb3Var4 = null;
                }
                nb3Var3 = nb3Var4;
                ob5 ob5VarM7964h3 = ob8.m7964h(ni0.m7533T(j15.m5440H(qp4.m8847f(ob8.m7962f(ob5Var, 1.0f))), 24.0f, 18.0f, 24.0f, 0.0f, 8), 46.0f);
                s15 s15VarM9036c3 = qz0.m9036c(fv7.f10105j, false);
                int iHashCode3 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l3 = k93Var.m6082l();
                ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, ob5VarM7964h3);
                ni1.f23866d.getClass();
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(te4.f33812a0);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c3);
                tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l3);
                tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode3));
                tt4.m10369D(k93Var);
                tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P3);
                mt7 mt7Var3 = ot7.f26218a;
                mx0 mx0Var3 = fv7.f10108m;
                uz0Var = uz0.f36301a;
                lb5Var = lb5.f19503i;
                ob5 ob5VarM7970n3 = ob8.m7970n(uz0Var.m10834b(lb5Var, mx0Var3), 46.0f);
                bh1 bh1VarM2831y3 = e72.m2831y(1894921056, new C0756uc(w73Var, (byte) 6), k93Var);
                b = nb3.f23497d;
                i9 = b | 196608 | ((i8 >> 15) & 14);
                w73Var8 = w73Var4;
                e72.m2809c(nb3Var3, mt7Var3, ob5VarM7970n3, null, 0L, bh1VarM2831y3, k93Var, i9, 24);
                if (fb4Var != null) {
                    k93Var.m6065c0(-1558068852);
                    w73Var9 = w73Var7;
                    z2 = true;
                    e72.m2809c(nb3Var3, ot7.m8136b(28.0f), ob8.m7975s(ob8.m7964h(uz0Var.m10834b(lb5Var, fv7.f10109n), 46.0f), 0.0f, 190.0f, 1), w73Var9, 0L, e72.m2831y(431797413, new C0867xc(fb4Var, (byte) 3), k93Var), k93Var, i9 | ((i8 >> 3) & 7168), 16);
                    m4881e(w73Var8, nb3Var3, uz0Var.m10834b(lb5Var, fv7.f10110o), k93Var, ((i8 >> 6) & 14) | (b << 3) | ((i8 >> 12) & 112));
                    k93Var.m6090p(false);
                } else {
                    w73Var9 = w73Var7;
                    z2 = true;
                    k93Var.m6065c0(-1557242392);
                    k93Var.m6090p(false);
                }
                k93Var.m6090p(z2);
                w73Var4 = w73Var8;
                nb3Var2 = nb3Var3;
                w73Var6 = w73Var9;
            } else {
                k93Var.m6056W();
                nb3Var2 = nb3Var4;
                w73Var6 = w73Var5;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                final w73 w73Var12 = w73Var4;
                hj7VarM6095u.f12920d = new m83() { // from class: v50
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        i60.m4884h(w73Var, fb4Var, w73Var12, ob5Var, w73Var6, nb3Var2, (k93) obj, i15.m4828F(i | 1), i2);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i3 |= 24576;
        w73Var5 = w73Var3;
        i6 = i2 & 32;
        if (i6 != 0) {
            i3 |= 196608;
        } else if ((i & 196608) == 0) {
            if ((262144 & i) == 0) {
                zM6074h = k93Var.m6070f(nb3Var4);
            } else {
                zM6074h = k93Var.m6074h(nb3Var4);
            }
            if (zM6074h) {
                i7 = 131072;
            } else {
                i7 = 65536;
            }
            i3 |= i7;
        }
        i8 = i3;
        if ((74899 & i8) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (k93Var.m6053T(i8 & 1, z)) {
            c0769up = ti1.f33974a;
            if (i11 != 0) {
                objM6051Q2 = k93Var.m6051Q();
                if (objM6051Q2 == c0769up) {
                    objM6051Q2 = new C0061bk((byte) 29);
                    k93Var.m6083l0(objM6051Q2);
                }
                w73Var4 = (w73) objM6051Q2;
            }
            if (i4 != 0) {
                objM6051Q = k93Var.m6051Q();
                if (objM6051Q == c0769up) {
                    objM6051Q = new u50((byte) 0);
                    k93Var.m6083l0(objM6051Q);
                }
                w73Var7 = (w73) objM6051Q;
            } else {
                w73Var7 = w73Var5;
            }
            if (i6 != 0) {
                nb3Var4 = null;
            }
            nb3Var3 = nb3Var4;
            ob5 ob5VarM7964h4 = ob8.m7964h(ni0.m7533T(j15.m5440H(qp4.m8847f(ob8.m7962f(ob5Var, 1.0f))), 24.0f, 18.0f, 24.0f, 0.0f, 8), 46.0f);
            s15 s15VarM9036c4 = qz0.m9036c(fv7.f10105j, false);
            int iHashCode4 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l4 = k93Var.m6082l();
            ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var, ob5VarM7964h4);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(te4.f33812a0);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c4);
            tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l4);
            tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode4));
            tt4.m10369D(k93Var);
            tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P4);
            mt7 mt7Var4 = ot7.f26218a;
            mx0 mx0Var4 = fv7.f10108m;
            uz0Var = uz0.f36301a;
            lb5Var = lb5.f19503i;
            ob5 ob5VarM7970n4 = ob8.m7970n(uz0Var.m10834b(lb5Var, mx0Var4), 46.0f);
            bh1 bh1VarM2831y4 = e72.m2831y(1894921056, new C0756uc(w73Var, (byte) 6), k93Var);
            b = nb3.f23497d;
            i9 = b | 196608 | ((i8 >> 15) & 14);
            w73Var8 = w73Var4;
            e72.m2809c(nb3Var3, mt7Var4, ob5VarM7970n4, null, 0L, bh1VarM2831y4, k93Var, i9, 24);
            if (fb4Var != null) {
                k93Var.m6065c0(-1558068852);
                w73Var9 = w73Var7;
                z2 = true;
                e72.m2809c(nb3Var3, ot7.m8136b(28.0f), ob8.m7975s(ob8.m7964h(uz0Var.m10834b(lb5Var, fv7.f10109n), 46.0f), 0.0f, 190.0f, 1), w73Var9, 0L, e72.m2831y(431797413, new C0867xc(fb4Var, (byte) 3), k93Var), k93Var, i9 | ((i8 >> 3) & 7168), 16);
                m4881e(w73Var8, nb3Var3, uz0Var.m10834b(lb5Var, fv7.f10110o), k93Var, ((i8 >> 6) & 14) | (b << 3) | ((i8 >> 12) & 112));
                k93Var.m6090p(false);
            } else {
                w73Var9 = w73Var7;
                z2 = true;
                k93Var.m6065c0(-1557242392);
                k93Var.m6090p(false);
            }
            k93Var.m6090p(z2);
            w73Var4 = w73Var8;
            nb3Var2 = nb3Var3;
            w73Var6 = w73Var9;
        } else {
            k93Var.m6056W();
            nb3Var2 = nb3Var4;
            w73Var6 = w73Var5;
        }
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            final w73 w73Var13 = w73Var4;
            hj7VarM6095u.f12920d = new m83() { // from class: v50
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    i60.m4884h(w73Var, fb4Var, w73Var13, ob5Var, w73Var6, nb3Var2, (k93) obj, i15.m4828F(i | 1), i2);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m4885i(int i, k93 k93Var, int i2) {
        int i3;
        byte b;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-558749019);
        if ((i2 & 6) == 0) {
            i3 = i2 | (k93Var2.m6066d(i) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if (k93Var2.m6053T(i3 & 1, (i3 & 3) != 2)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7531R = ni0.m7531R(ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 68.0f), 26.0f, 0.0f, 2);
            cu7 cu7VarM628a = au7.m628a(new C0964zz(14.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var2, 54);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7531R);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z = k93Var2.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var2, cu7VarM628a);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var2, numValueOf);
            tt4.m10369D(k93Var2);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P);
            ob5 ob5VarM7974r = ob8.m7974r(lb5Var, 22.0f);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM7974r);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var2, s15VarM9036c);
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P2);
            pw8.m8565b(String.valueOf(i + 1), null, jo7.m5801h(4286019447L), qu4.m8959o(15), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 262122);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
            ob5 ob5VarM2814h = e72.m2814h(ob8.m7970n(lb5Var, 48.0f), ot7.m8136b(8.0f));
            long jM5801h = jo7.m5801h(4280887593L);
            nk3 nk3Var = e65.f7205r;
            qz0.m9034a(C0863x8.m11969p(ob5VarM2814h, jM5801h, nk3Var), k93Var2, 0);
            if4 if4Var = new if4(1.0f, true);
            xc1 xc1VarM11457a = wc1.m11457a(new C0964zz(8.0f, true, new fr2((byte) 3)), fv7.f10117v, k93Var2, 6);
            int iHashCode3 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l3 = k93Var2.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, if4Var);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a);
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var2, qh1Var3, k93Var2);
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P3);
            b = 0;
            qz0.m9034a(C0863x8.m11969p(e72.m2814h(ob8.m7964h(ob8.m7962f(lb5Var, 0.68f), 15.0f), ot7.m8136b(8.0f)), jo7.m5801h(4281348144L), nk3Var), k93Var2, 0);
            qz0.m9034a(C0863x8.m11969p(e72.m2814h(ob8.m7964h(ob8.m7962f(lb5Var, 0.42f), 12.0f), ot7.m8136b(7.0f)), jo7.m5801h(4280756007L), nk3Var), k93Var2, 0);
            k93Var2.m6090p(true);
            k93Var2.m6090p(true);
        } else {
            b = 0;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new b60(i, i2, b);
        }
    }

    /* JADX INFO: renamed from: j */
    public static final void m4886j(final String str, final String str2, final List list, final y73 y73Var, final lh6 lh6Var, k93 k93Var, final int i) {
        boolean z;
        dc4 dc4Var;
        k93 k93Var2 = k93Var;
        qh1 qh1Var = fv7.f10073D;
        qh1 qh1Var2 = fv7.f10076G;
        qh1 qh1Var3 = fv7.f10074E;
        qh1 qh1Var4 = fv7.f10075F;
        str.getClass();
        str2.getClass();
        list.getClass();
        y73Var.getClass();
        k93Var2.m6067d0(-604302748);
        int i2 = (k93Var2.m6070f(str) ? 4 : 2) | i | (k93Var2.m6070f(str2) ? 32 : 16) | (k93Var2.m6070f(list) ? 256 : 128) | (k93Var2.m6074h(y73Var) ? 2048 : 1024);
        if ((i & 24576) == 0) {
            i2 |= (32768 & i) == 0 ? k93Var2.m6070f(lh6Var) : k93Var2.m6074h(lh6Var) ? 16384 : 8192;
        }
        if (k93Var2.m6053T(i2 & 1, (i2 & 9363) != 9362)) {
            Object[] objArr = {str};
            Object objM6051Q = k93Var2.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (objM6051Q == c0769up) {
                objM6051Q = new C0061bk((byte) 28);
                k93Var2.m6083l0(objM6051Q);
            }
            ef5 ef5Var = (ef5) cp4.m2007N(objArr, (w73) objM6051Q, k93Var2, 48);
            List listM12033M0 = ((Boolean) ef5Var.getValue()).booleanValue() ? list : xb1.m12033M0(list, 5);
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM2811e = e72.m2811e(ni0.m7533T(ob8.m7962f(lb5Var, 1.0f), 0.0f, 26.0f, 0.0f, 0.0f, 13), x11.m11780Q(qc4.m8695a((EnumC0218ft) k93Var2.m6078j(qc4.f28609c), 220), 0, null, 6));
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
            int i3 = i2;
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM2811e);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z2 = k93Var2.f17469S;
            dc4 dc4Var2 = te4.f33812a0;
            if (z2) {
                k93Var2.m6080k(dc4Var2);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var4, k93Var2, xc1VarM11457a);
            tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l);
            ml1.m7232t(iHashCode, k93Var2, qh1Var2, k93Var2);
            tt4.m10372G(qh1Var, k93Var2, ob5VarM11941P);
            lb5 lb5Var2 = lb5Var;
            pw8.m8565b(ec4.m2880a((dl8) tk8.f34227C0.getValue(), new Object[0], k93Var2), ni0.m7531R(lb5Var, 26.0f, 0.0f, 2), bc1.f2451e, qu4.m8959o(20), null, p13.f26603o, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 1597872, 0, 261928);
            k93 k93Var3 = k93Var;
            xo4.m12268c(k93Var3, ob8.m7964h(lb5Var2, 12.0f));
            k93Var3.m6065c0(-1116160733);
            int i4 = 0;
            for (Object obj : listM12033M0) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    zl5.m13018R();
                    throw null;
                }
                j39 j39Var = (j39) obj;
                k93 k93Var4 = k93Var3;
                jp8.m5824a(j39Var, null, e72.m2831y(1384706282, new C0278hf(j39Var, str2, lh6Var, i4, y73Var), k93Var3), k93Var4, j39.f15649n | 384, 2);
                k93Var3 = k93Var4;
                lb5Var2 = lb5Var2;
                qh1Var3 = qh1Var3;
                i4 = i5;
            }
            qh1 qh1Var5 = qh1Var3;
            lb5 lb5Var3 = lb5Var2;
            k93 k93Var5 = k93Var3;
            k93Var5.m6090p(false);
            if (((Boolean) ef5Var.getValue()).booleanValue() || list.size() <= 5) {
                k93Var2 = k93Var5;
                z = true;
                k93Var2.m6065c0(-239241784);
                k93Var2.m6090p(false);
            } else {
                k93Var5.m6065c0(-240869718);
                ob5 ob5VarM7962f = ob8.m7962f(lb5Var3, 1.0f);
                s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
                int iHashCode2 = Long.hashCode(k93Var5.f17470T);
                n16 n16VarM6082l2 = k93Var5.m6082l();
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var5, ob5VarM7962f);
                ni1.f23866d.getClass();
                k93Var5.m6071f0();
                if (k93Var5.f17469S) {
                    dc4Var = dc4Var2;
                    k93Var5.m6080k(dc4Var);
                } else {
                    dc4Var = dc4Var2;
                    k93Var5.m6089o0();
                }
                tt4.m10372G(qh1Var4, k93Var5, s15VarM9036c);
                tt4.m10372G(qh1Var5, k93Var5, n16VarM6082l2);
                ml1.m7232t(iHashCode2, k93Var5, qh1Var2, k93Var5);
                tt4.m10372G(qh1Var, k93Var5, ob5VarM11941P2);
                j39 j39Var2 = (j39) list.get(5);
                boolean z3 = lh6Var != null && lh6Var.m6821a(j39Var2);
                ob5 ob5VarM5819z = jo7.m5819z(lb5Var3, 0.12f, 0.74f, false);
                Object objM6051Q2 = k93Var5.m6051Q();
                if (objM6051Q2 == c0769up) {
                    objM6051Q2 = new C0099cm((byte) 27);
                    k93Var5.m6083l0(objM6051Q2);
                }
                dc4 dc4Var3 = dc4Var;
                m4887k(j39Var2, str2, z3, 5, e38.m2743a(ob5VarM5819z, (y73) objM6051Q2), null, k93Var5, j39.f15649n | 3072 | (i3 & 112), 32);
                ob5 ob5VarM7966j = ob8.m7966j(uz0.f36301a.m10834b(lb5Var3, fv7.f10112q), 48.0f, 0.0f, 2);
                String strM5641b = jd4.m5641b(mc4.f21754kb, new Object[0]);
                tr7 tr7Var = new tr7(0);
                boolean zM6070f = k93Var5.m6070f(ef5Var);
                Object objM6051Q3 = k93Var5.m6051Q();
                if (zM6070f || objM6051Q3 == c0769up) {
                    objM6051Q3 = new C0126da(ef5Var, (byte) 17);
                    k93Var5.m6083l0(objM6051Q3);
                }
                ob5 ob5VarM8834C = qp4.m8834C(ob5VarM7966j, 0.0f, false, strM5641b, tr7Var, (w73) objM6051Q3, 3);
                s15 s15VarM9036c2 = qz0.m9036c(fv7.f10109n, false);
                int iHashCode3 = Long.hashCode(k93Var5.f17470T);
                n16 n16VarM6082l3 = k93Var5.m6082l();
                ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var5, ob5VarM8834C);
                k93Var5.m6071f0();
                if (k93Var5.f17469S) {
                    k93Var5.m6080k(dc4Var3);
                } else {
                    k93Var5.m6089o0();
                }
                tt4.m10372G(qh1Var4, k93Var5, s15VarM9036c2);
                tt4.m10372G(qh1Var5, k93Var5, n16VarM6082l3);
                ml1.m7232t(iHashCode3, k93Var5, qh1Var2, k93Var5);
                tt4.m10372G(qh1Var, k93Var5, ob5VarM11941P3);
                e72.m2809c(null, ot7.f26218a, ob8.m7966j(ob8.m7975s(lb5Var3, 60.0f, 0.0f, 2), 34.0f, 0.0f, 2), null, jo7.m5801h(4279834905L), b04.f1910h, k93Var, 221574, 8);
                k93Var2 = k93Var;
                z = true;
                ov6.m8196x(k93Var2, true, true, false);
            }
            k93Var2.m6090p(z);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: q50
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    i60.m4886j(str, str2, list, y73Var, lh6Var, (k93) obj2, i15.m4828F(i | 1));
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:102:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:105:0x0328  */
    /* JADX WARN: Code duplicated, block: B:107:0x0330  */
    /* JADX WARN: Code duplicated, block: B:110:0x037f  */
    /* JADX WARN: Code duplicated, block: B:111:0x0382  */
    /* JADX WARN: Code duplicated, block: B:113:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:116:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0073  */
    /* JADX WARN: Code duplicated, block: B:42:0x0078  */
    /* JADX WARN: Code duplicated, block: B:44:0x007c  */
    /* JADX WARN: Code duplicated, block: B:46:0x0084  */
    /* JADX WARN: Code duplicated, block: B:47:0x0087  */
    /* JADX WARN: Code duplicated, block: B:51:0x0090  */
    /* JADX WARN: Code duplicated, block: B:54:0x0096  */
    /* JADX WARN: Code duplicated, block: B:56:0x0099  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:79:0x00da  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:84:0x013c  */
    /* JADX WARN: Code duplicated, block: B:85:0x0140  */
    /* JADX WARN: Code duplicated, block: B:88:0x0165  */
    /* JADX WARN: Code duplicated, block: B:90:0x018e  */
    /* JADX WARN: Code duplicated, block: B:91:0x0194  */
    /* JADX WARN: Code duplicated, block: B:93:0x0217  */
    /* JADX WARN: Code duplicated, block: B:96:0x0269  */
    /* JADX WARN: Code duplicated, block: B:98:0x026f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    /* JADX INFO: renamed from: k */
    public static final void m4887k(j39 j39Var, String str, boolean z, Integer num, ob5 ob5Var, w73 w73Var, k93 k93Var, int i, int i2) {
        int i3;
        Integer num2;
        int i4;
        ob5 ob5Var2;
        int i5;
        int i6;
        w73 w73Var2;
        int i7;
        int i8;
        boolean z2;
        Integer num3;
        ob5 ob5Var3;
        w73 w73Var3;
        k93 k93Var2;
        hj7 hj7VarM6095u;
        Integer num4;
        lb5 lb5Var;
        ob5 ob5Var4;
        w73 w73Var4;
        lb5 lb5Var2;
        ob5 ob5VarM2498q;
        boolean z3;
        w73 w73Var5;
        qh1 qh1Var;
        qh1 qh1Var2;
        qh1 qh1Var3;
        qh1 qh1Var4;
        qh1 qh1Var5;
        ob5 ob5Var5;
        lb5 lb5Var3;
        ?? r0;
        w73 w73Var6;
        qh1 qh1Var6;
        qh1 qh1Var7;
        qh1 qh1Var8;
        boolean z4;
        k93 k93Var3;
        w73 w73Var7;
        qh1 qh1Var9;
        qh1 qh1Var10;
        qh1 qh1Var11;
        w73 w73Var8;
        qh1 qh1Var12;
        qh1 qh1Var13;
        qh1 qh1Var14;
        k93 k93Var4;
        String str2;
        String str3;
        w73 w73Var9;
        j39 j39Var2 = j39Var;
        k93 k93Var5 = k93Var;
        mx0 mx0Var = fv7.f10109n;
        j39Var2.getClass();
        str.getClass();
        k93Var5.m6067d0(162776074);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? k93Var5.m6070f(j39Var2) : k93Var5.m6074h(j39Var2) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= k93Var5.m6070f(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= k93Var5.m6072g(z) ? 256 : 128;
        }
        int i9 = i2 & 8;
        if (i9 == 0) {
            if ((i & 3072) == 0) {
                num2 = num;
                i3 |= k93Var5.m6070f(num2) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    ob5Var2 = ob5Var;
                    if (k93Var5.m6070f(ob5Var2)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 32;
                if (i6 != 0) {
                    if ((196608 & i) == 0) {
                        w73Var2 = w73Var;
                        if (k93Var5.m6074h(w73Var2)) {
                            i7 = 131072;
                        } else {
                            i7 = 65536;
                        }
                        i3 |= i7;
                    }
                    i8 = i3;
                    if ((i8 & 74899) != 74898) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (k93Var5.m6053T(i8 & 1, z2)) {
                        if (i9 != 0) {
                            num4 = null;
                        } else {
                            num4 = num2;
                        }
                        lb5Var = lb5.f19503i;
                        if (i4 != 0) {
                            ob5Var4 = lb5Var;
                        } else {
                            ob5Var4 = ob5Var2;
                        }
                        if (i6 != 0) {
                            w73Var4 = null;
                        } else {
                            w73Var4 = w73Var2;
                        }
                        if (w73Var4 != null) {
                            ob5VarM2498q = ds7.m2498q(lb5Var, false, null, new tr7(0), w73Var4, 11);
                            lb5Var2 = lb5Var;
                        } else {
                            lb5Var2 = lb5Var;
                            ob5VarM2498q = lb5Var2;
                        }
                        w73 w73Var10 = w73Var4;
                        ob5 ob5VarM7531R = ni0.m7531R(ob8.m7964h(ob8.m7962f(ob5Var4, 1.0f), 68.0f).mo6714D(ob5VarM2498q), 26.0f, 0.0f, 2);
                        cu7 cu7VarM628a = au7.m628a(new C0964zz(14.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var5, 54);
                        int iHashCode = Long.hashCode(k93Var5.f17470T);
                        n16 n16VarM6082l = k93Var5.m6082l();
                        ob5 ob5VarM11941P = C0863x8.m11941P(k93Var5, ob5VarM7531R);
                        ni1.f23866d.getClass();
                        k93Var5.m6071f0();
                        z3 = k93Var5.f17469S;
                        w73Var5 = te4.f33812a0;
                        if (z3) {
                            k93Var5.m6080k(w73Var5);
                        } else {
                            k93Var5.m6089o0();
                        }
                        qh1Var = fv7.f10075F;
                        tt4.m10372G(qh1Var, k93Var5, cu7VarM628a);
                        qh1Var2 = fv7.f10074E;
                        tt4.m10372G(qh1Var2, k93Var5, n16VarM6082l);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        qh1Var3 = fv7.f10076G;
                        tt4.m10372G(qh1Var3, k93Var5, numValueOf);
                        tt4.m10369D(k93Var5);
                        qh1Var4 = fv7.f10073D;
                        tt4.m10372G(qh1Var4, k93Var5, ob5VarM11941P);
                        if (num4 != null) {
                            k93Var5.m6065c0(1449798266);
                            ob5 ob5VarM7974r = ob8.m7974r(lb5Var2, 22.0f);
                            s15 s15VarM9036c = qz0.m9036c(mx0Var, false);
                            int iHashCode2 = Long.hashCode(k93Var5.f17470T);
                            n16 n16VarM6082l2 = k93Var5.m6082l();
                            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var5, ob5VarM7974r);
                            k93Var5.m6071f0();
                            if (k93Var5.f17469S) {
                                w73Var9 = w73Var5;
                                k93Var5.m6080k(w73Var9);
                            } else {
                                w73Var9 = w73Var5;
                                k93Var5.m6089o0();
                            }
                            tt4.m10372G(qh1Var, k93Var5, s15VarM9036c);
                            tt4.m10372G(qh1Var2, k93Var5, n16VarM6082l2);
                            ml1.m7232t(iHashCode2, k93Var5, qh1Var3, k93Var5);
                            tt4.m10372G(qh1Var4, k93Var5, ob5VarM11941P2);
                            ob5Var5 = ob5Var4;
                            qh1Var8 = qh1Var;
                            qh1Var7 = qh1Var3;
                            qh1Var5 = qh1Var2;
                            w73Var6 = w73Var9;
                            z4 = true;
                            lb5Var3 = lb5Var2;
                            qh1Var6 = qh1Var4;
                            r0 = 0;
                            pw8.m8565b(String.valueOf(num4.intValue() + 1), null, jo7.m5801h(4287466893L), qu4.m8959o(15), null, null, cp4.m1997D(k93Var5), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
                            k93 k93Var6 = k93Var;
                            k93Var6.m6090p(true);
                            k93Var6.m6090p(false);
                            k93Var3 = k93Var6;
                        } else {
                            qh1Var5 = qh1Var2;
                            ob5Var5 = ob5Var4;
                            lb5Var3 = lb5Var2;
                            r0 = 0;
                            w73Var6 = w73Var5;
                            qh1Var6 = qh1Var4;
                            qh1Var7 = qh1Var3;
                            qh1Var8 = qh1Var;
                            z4 = true;
                            k93Var5.m6065c0(1450107708);
                            k93Var5.m6090p(false);
                            k93Var3 = k93Var5;
                        }
                        ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob8.m7970n(lb5Var3, 48.0f), ot7.m8136b(8.0f)), jo7.m5801h(4280887593L), e65.f7205r);
                        s15 s15VarM9036c2 = qz0.m9036c(mx0Var, r0);
                        int iHashCode3 = Long.hashCode(k93Var3.f17470T);
                        n16 n16VarM6082l3 = k93Var3.m6082l();
                        ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var3, ob5VarM11969p);
                        k93Var3.m6071f0();
                        w73Var7 = w73Var6;
                        if (k93Var3.f17469S) {
                            k93Var3.m6080k(w73Var7);
                        } else {
                            k93Var3.m6089o0();
                        }
                        qh1Var9 = qh1Var8;
                        tt4.m10372G(qh1Var9, k93Var3, s15VarM9036c2);
                        qh1 qh1Var15 = qh1Var5;
                        tt4.m10372G(qh1Var15, k93Var3, n16VarM6082l3);
                        qh1Var10 = qh1Var7;
                        ml1.m7232t(iHashCode3, k93Var3, qh1Var10, k93Var3);
                        qh1Var11 = qh1Var6;
                        tt4.m10372G(qh1Var11, k93Var3, ob5VarM11941P3);
                        lq3.m6935a(fy5.m3834w(), null, ob8.m7970n(lb5Var3, 24.0f), jo7.m5801h(4287466893L), k93Var3, 3504, 0);
                        if (nl8.m7654p0(j39Var.f15655e)) {
                            w73Var8 = w73Var7;
                            qh1Var12 = qh1Var9;
                            qh1Var13 = qh1Var10;
                            qh1Var14 = qh1Var11;
                            k93Var3.m6065c0(-1070711806);
                            k93Var3.m6090p(r0);
                            k93Var4 = k93Var3;
                        } else {
                            k93Var3.m6065c0(-1070945763);
                            qh1Var12 = qh1Var9;
                            qh1Var13 = qh1Var10;
                            qh1Var14 = qh1Var11;
                            w73Var8 = w73Var7;
                            l14.m6457d(j39Var.f15655e, null, ob8.m7960d(lb5Var3, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var, 12583344, 0, 8056);
                            k93 k93Var7 = k93Var;
                            k93Var7.m6090p(r0);
                            k93Var4 = k93Var7;
                        }
                        tt4.m10380f((i8 >> 6) & 14, k93Var4, uz0.f36301a.mo10593a(lb5Var3), z);
                        k93Var4.m6090p(z4);
                        if4 if4Var = new if4(1.0f, z4);
                        xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var4, r0);
                        int iHashCode4 = Long.hashCode(k93Var4.f17470T);
                        n16 n16VarM6082l4 = k93Var4.m6082l();
                        ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var4, if4Var);
                        k93Var4.m6071f0();
                        if (k93Var4.f17469S) {
                            k93Var4.m6080k(w73Var8);
                        } else {
                            k93Var4.m6089o0();
                        }
                        tt4.m10372G(qh1Var12, k93Var4, xc1VarM11457a);
                        tt4.m10372G(qh1Var15, k93Var4, n16VarM6082l4);
                        ml1.m7232t(iHashCode4, k93Var4, qh1Var13, k93Var4);
                        tt4.m10372G(qh1Var14, k93Var4, ob5VarM11941P4);
                        j39Var2 = j39Var;
                        pw8.m8565b(j39Var2.f15653c, null, bc1.f2451e, qu4.m8959o(16), null, p13.f26602n, cp4.m1997D(k93Var4), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var, 1597824, 24960, 241450);
                        str2 = j39Var2.f15654d;
                        if (nl8.m7654p0(str2)) {
                            str3 = str;
                        } else {
                            str3 = str2;
                        }
                        pw8.m8565b(str3, null, jo7.m5801h(4288124823L), qu4.m8959o(13), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var, 24960, 24960, 241514);
                        k93 k93Var8 = k93Var;
                        k93Var8.m6090p(z4);
                        k93Var8.m6090p(z4);
                        num3 = num4;
                        w73Var3 = w73Var10;
                        ob5Var3 = ob5Var5;
                        k93Var2 = k93Var8;
                    } else {
                        k93Var5.m6056W();
                        num3 = num2;
                        ob5Var3 = ob5Var2;
                        w73Var3 = w73Var2;
                        k93Var2 = k93Var5;
                    }
                    hj7VarM6095u = k93Var2.m6095u();
                    if (hj7VarM6095u != null) {
                        hj7VarM6095u.f12920d = new z50(j39Var2, str, z, num3, ob5Var3, w73Var3, i, i2);
                    }
                }
                i3 |= 196608;
                w73Var2 = w73Var;
                i8 = i3;
                if ((i8 & 74899) != 74898) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (k93Var5.m6053T(i8 & 1, z2)) {
                    if (i9 != 0) {
                        num4 = null;
                    } else {
                        num4 = num2;
                    }
                    lb5Var = lb5.f19503i;
                    if (i4 != 0) {
                        ob5Var4 = lb5Var;
                    } else {
                        ob5Var4 = ob5Var2;
                    }
                    if (i6 != 0) {
                        w73Var4 = null;
                    } else {
                        w73Var4 = w73Var2;
                    }
                    if (w73Var4 != null) {
                        ob5VarM2498q = ds7.m2498q(lb5Var, false, null, new tr7(0), w73Var4, 11);
                        lb5Var2 = lb5Var;
                    } else {
                        lb5Var2 = lb5Var;
                        ob5VarM2498q = lb5Var2;
                    }
                    w73 w73Var11 = w73Var4;
                    ob5 ob5VarM7531R2 = ni0.m7531R(ob8.m7964h(ob8.m7962f(ob5Var4, 1.0f), 68.0f).mo6714D(ob5VarM2498q), 26.0f, 0.0f, 2);
                    cu7 cu7VarM628a2 = au7.m628a(new C0964zz(14.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var5, 54);
                    int iHashCode5 = Long.hashCode(k93Var5.f17470T);
                    n16 n16VarM6082l5 = k93Var5.m6082l();
                    ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var5, ob5VarM7531R2);
                    ni1.f23866d.getClass();
                    k93Var5.m6071f0();
                    z3 = k93Var5.f17469S;
                    w73Var5 = te4.f33812a0;
                    if (z3) {
                        k93Var5.m6080k(w73Var5);
                    } else {
                        k93Var5.m6089o0();
                    }
                    qh1Var = fv7.f10075F;
                    tt4.m10372G(qh1Var, k93Var5, cu7VarM628a2);
                    qh1Var2 = fv7.f10074E;
                    tt4.m10372G(qh1Var2, k93Var5, n16VarM6082l5);
                    Integer numValueOf2 = Integer.valueOf(iHashCode5);
                    qh1Var3 = fv7.f10076G;
                    tt4.m10372G(qh1Var3, k93Var5, numValueOf2);
                    tt4.m10369D(k93Var5);
                    qh1Var4 = fv7.f10073D;
                    tt4.m10372G(qh1Var4, k93Var5, ob5VarM11941P5);
                    if (num4 != null) {
                        k93Var5.m6065c0(1449798266);
                        ob5 ob5VarM7974r2 = ob8.m7974r(lb5Var2, 22.0f);
                        s15 s15VarM9036c3 = qz0.m9036c(mx0Var, false);
                        int iHashCode6 = Long.hashCode(k93Var5.f17470T);
                        n16 n16VarM6082l6 = k93Var5.m6082l();
                        ob5 ob5VarM11941P6 = C0863x8.m11941P(k93Var5, ob5VarM7974r2);
                        k93Var5.m6071f0();
                        if (k93Var5.f17469S) {
                            w73Var9 = w73Var5;
                            k93Var5.m6080k(w73Var9);
                        } else {
                            w73Var9 = w73Var5;
                            k93Var5.m6089o0();
                        }
                        tt4.m10372G(qh1Var, k93Var5, s15VarM9036c3);
                        tt4.m10372G(qh1Var2, k93Var5, n16VarM6082l6);
                        ml1.m7232t(iHashCode6, k93Var5, qh1Var3, k93Var5);
                        tt4.m10372G(qh1Var4, k93Var5, ob5VarM11941P6);
                        ob5Var5 = ob5Var4;
                        qh1Var8 = qh1Var;
                        qh1Var7 = qh1Var3;
                        qh1Var5 = qh1Var2;
                        w73Var6 = w73Var9;
                        z4 = true;
                        lb5Var3 = lb5Var2;
                        qh1Var6 = qh1Var4;
                        r0 = 0;
                        pw8.m8565b(String.valueOf(num4.intValue() + 1), null, jo7.m5801h(4287466893L), qu4.m8959o(15), null, null, cp4.m1997D(k93Var5), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
                        k93 k93Var9 = k93Var;
                        k93Var9.m6090p(true);
                        k93Var9.m6090p(false);
                        k93Var3 = k93Var9;
                    } else {
                        qh1Var5 = qh1Var2;
                        ob5Var5 = ob5Var4;
                        lb5Var3 = lb5Var2;
                        r0 = 0;
                        w73Var6 = w73Var5;
                        qh1Var6 = qh1Var4;
                        qh1Var7 = qh1Var3;
                        qh1Var8 = qh1Var;
                        z4 = true;
                        k93Var5.m6065c0(1450107708);
                        k93Var5.m6090p(false);
                        k93Var3 = k93Var5;
                    }
                    ob5 ob5VarM11969p2 = C0863x8.m11969p(e72.m2814h(ob8.m7970n(lb5Var3, 48.0f), ot7.m8136b(8.0f)), jo7.m5801h(4280887593L), e65.f7205r);
                    s15 s15VarM9036c4 = qz0.m9036c(mx0Var, r0);
                    int iHashCode7 = Long.hashCode(k93Var3.f17470T);
                    n16 n16VarM6082l7 = k93Var3.m6082l();
                    ob5 ob5VarM11941P7 = C0863x8.m11941P(k93Var3, ob5VarM11969p2);
                    k93Var3.m6071f0();
                    w73Var7 = w73Var6;
                    if (k93Var3.f17469S) {
                        k93Var3.m6080k(w73Var7);
                    } else {
                        k93Var3.m6089o0();
                    }
                    qh1Var9 = qh1Var8;
                    tt4.m10372G(qh1Var9, k93Var3, s15VarM9036c4);
                    qh1 qh1Var16 = qh1Var5;
                    tt4.m10372G(qh1Var16, k93Var3, n16VarM6082l7);
                    qh1Var10 = qh1Var7;
                    ml1.m7232t(iHashCode7, k93Var3, qh1Var10, k93Var3);
                    qh1Var11 = qh1Var6;
                    tt4.m10372G(qh1Var11, k93Var3, ob5VarM11941P7);
                    lq3.m6935a(fy5.m3834w(), null, ob8.m7970n(lb5Var3, 24.0f), jo7.m5801h(4287466893L), k93Var3, 3504, 0);
                    if (nl8.m7654p0(j39Var.f15655e)) {
                        k93Var3.m6065c0(-1070945763);
                        qh1Var12 = qh1Var9;
                        qh1Var13 = qh1Var10;
                        qh1Var14 = qh1Var11;
                        w73Var8 = w73Var7;
                        l14.m6457d(j39Var.f15655e, null, ob8.m7960d(lb5Var3, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var, 12583344, 0, 8056);
                        k93 k93Var10 = k93Var;
                        k93Var10.m6090p(r0);
                        k93Var4 = k93Var10;
                    } else {
                        w73Var8 = w73Var7;
                        qh1Var12 = qh1Var9;
                        qh1Var13 = qh1Var10;
                        qh1Var14 = qh1Var11;
                        k93Var3.m6065c0(-1070711806);
                        k93Var3.m6090p(r0);
                        k93Var4 = k93Var3;
                    }
                    tt4.m10380f((i8 >> 6) & 14, k93Var4, uz0.f36301a.mo10593a(lb5Var3), z);
                    k93Var4.m6090p(z4);
                    if4 if4Var2 = new if4(1.0f, z4);
                    xc1 xc1VarM11457a2 = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var4, r0);
                    int iHashCode8 = Long.hashCode(k93Var4.f17470T);
                    n16 n16VarM6082l8 = k93Var4.m6082l();
                    ob5 ob5VarM11941P8 = C0863x8.m11941P(k93Var4, if4Var2);
                    k93Var4.m6071f0();
                    if (k93Var4.f17469S) {
                        k93Var4.m6080k(w73Var8);
                    } else {
                        k93Var4.m6089o0();
                    }
                    tt4.m10372G(qh1Var12, k93Var4, xc1VarM11457a2);
                    tt4.m10372G(qh1Var16, k93Var4, n16VarM6082l8);
                    ml1.m7232t(iHashCode8, k93Var4, qh1Var13, k93Var4);
                    tt4.m10372G(qh1Var14, k93Var4, ob5VarM11941P8);
                    j39Var2 = j39Var;
                    pw8.m8565b(j39Var2.f15653c, null, bc1.f2451e, qu4.m8959o(16), null, p13.f26602n, cp4.m1997D(k93Var4), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var, 1597824, 24960, 241450);
                    str2 = j39Var2.f15654d;
                    if (nl8.m7654p0(str2)) {
                        str3 = str;
                    } else {
                        str3 = str2;
                    }
                    pw8.m8565b(str3, null, jo7.m5801h(4288124823L), qu4.m8959o(13), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var, 24960, 24960, 241514);
                    k93 k93Var11 = k93Var;
                    k93Var11.m6090p(z4);
                    k93Var11.m6090p(z4);
                    num3 = num4;
                    w73Var3 = w73Var11;
                    ob5Var3 = ob5Var5;
                    k93Var2 = k93Var11;
                } else {
                    k93Var5.m6056W();
                    num3 = num2;
                    ob5Var3 = ob5Var2;
                    w73Var3 = w73Var2;
                    k93Var2 = k93Var5;
                }
                hj7VarM6095u = k93Var2.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new z50(j39Var2, str, z, num3, ob5Var3, w73Var3, i, i2);
                }
            }
            i3 |= 24576;
            ob5Var2 = ob5Var;
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    w73Var2 = w73Var;
                    if (k93Var5.m6074h(w73Var2)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                i8 = i3;
                if ((i8 & 74899) != 74898) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (k93Var5.m6053T(i8 & 1, z2)) {
                    if (i9 != 0) {
                        num4 = null;
                    } else {
                        num4 = num2;
                    }
                    lb5Var = lb5.f19503i;
                    if (i4 != 0) {
                        ob5Var4 = lb5Var;
                    } else {
                        ob5Var4 = ob5Var2;
                    }
                    if (i6 != 0) {
                        w73Var4 = null;
                    } else {
                        w73Var4 = w73Var2;
                    }
                    if (w73Var4 != null) {
                        ob5VarM2498q = ds7.m2498q(lb5Var, false, null, new tr7(0), w73Var4, 11);
                        lb5Var2 = lb5Var;
                    } else {
                        lb5Var2 = lb5Var;
                        ob5VarM2498q = lb5Var2;
                    }
                    w73 w73Var12 = w73Var4;
                    ob5 ob5VarM7531R3 = ni0.m7531R(ob8.m7964h(ob8.m7962f(ob5Var4, 1.0f), 68.0f).mo6714D(ob5VarM2498q), 26.0f, 0.0f, 2);
                    cu7 cu7VarM628a3 = au7.m628a(new C0964zz(14.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var5, 54);
                    int iHashCode9 = Long.hashCode(k93Var5.f17470T);
                    n16 n16VarM6082l9 = k93Var5.m6082l();
                    ob5 ob5VarM11941P9 = C0863x8.m11941P(k93Var5, ob5VarM7531R3);
                    ni1.f23866d.getClass();
                    k93Var5.m6071f0();
                    z3 = k93Var5.f17469S;
                    w73Var5 = te4.f33812a0;
                    if (z3) {
                        k93Var5.m6080k(w73Var5);
                    } else {
                        k93Var5.m6089o0();
                    }
                    qh1Var = fv7.f10075F;
                    tt4.m10372G(qh1Var, k93Var5, cu7VarM628a3);
                    qh1Var2 = fv7.f10074E;
                    tt4.m10372G(qh1Var2, k93Var5, n16VarM6082l9);
                    Integer numValueOf3 = Integer.valueOf(iHashCode9);
                    qh1Var3 = fv7.f10076G;
                    tt4.m10372G(qh1Var3, k93Var5, numValueOf3);
                    tt4.m10369D(k93Var5);
                    qh1Var4 = fv7.f10073D;
                    tt4.m10372G(qh1Var4, k93Var5, ob5VarM11941P9);
                    if (num4 != null) {
                        k93Var5.m6065c0(1449798266);
                        ob5 ob5VarM7974r3 = ob8.m7974r(lb5Var2, 22.0f);
                        s15 s15VarM9036c5 = qz0.m9036c(mx0Var, false);
                        int iHashCode10 = Long.hashCode(k93Var5.f17470T);
                        n16 n16VarM6082l10 = k93Var5.m6082l();
                        ob5 ob5VarM11941P10 = C0863x8.m11941P(k93Var5, ob5VarM7974r3);
                        k93Var5.m6071f0();
                        if (k93Var5.f17469S) {
                            w73Var9 = w73Var5;
                            k93Var5.m6080k(w73Var9);
                        } else {
                            w73Var9 = w73Var5;
                            k93Var5.m6089o0();
                        }
                        tt4.m10372G(qh1Var, k93Var5, s15VarM9036c5);
                        tt4.m10372G(qh1Var2, k93Var5, n16VarM6082l10);
                        ml1.m7232t(iHashCode10, k93Var5, qh1Var3, k93Var5);
                        tt4.m10372G(qh1Var4, k93Var5, ob5VarM11941P10);
                        ob5Var5 = ob5Var4;
                        qh1Var8 = qh1Var;
                        qh1Var7 = qh1Var3;
                        qh1Var5 = qh1Var2;
                        w73Var6 = w73Var9;
                        z4 = true;
                        lb5Var3 = lb5Var2;
                        qh1Var6 = qh1Var4;
                        r0 = 0;
                        pw8.m8565b(String.valueOf(num4.intValue() + 1), null, jo7.m5801h(4287466893L), qu4.m8959o(15), null, null, cp4.m1997D(k93Var5), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
                        k93 k93Var12 = k93Var;
                        k93Var12.m6090p(true);
                        k93Var12.m6090p(false);
                        k93Var3 = k93Var12;
                    } else {
                        qh1Var5 = qh1Var2;
                        ob5Var5 = ob5Var4;
                        lb5Var3 = lb5Var2;
                        r0 = 0;
                        w73Var6 = w73Var5;
                        qh1Var6 = qh1Var4;
                        qh1Var7 = qh1Var3;
                        qh1Var8 = qh1Var;
                        z4 = true;
                        k93Var5.m6065c0(1450107708);
                        k93Var5.m6090p(false);
                        k93Var3 = k93Var5;
                    }
                    ob5 ob5VarM11969p3 = C0863x8.m11969p(e72.m2814h(ob8.m7970n(lb5Var3, 48.0f), ot7.m8136b(8.0f)), jo7.m5801h(4280887593L), e65.f7205r);
                    s15 s15VarM9036c6 = qz0.m9036c(mx0Var, r0);
                    int iHashCode11 = Long.hashCode(k93Var3.f17470T);
                    n16 n16VarM6082l11 = k93Var3.m6082l();
                    ob5 ob5VarM11941P11 = C0863x8.m11941P(k93Var3, ob5VarM11969p3);
                    k93Var3.m6071f0();
                    w73Var7 = w73Var6;
                    if (k93Var3.f17469S) {
                        k93Var3.m6080k(w73Var7);
                    } else {
                        k93Var3.m6089o0();
                    }
                    qh1Var9 = qh1Var8;
                    tt4.m10372G(qh1Var9, k93Var3, s15VarM9036c6);
                    qh1 qh1Var17 = qh1Var5;
                    tt4.m10372G(qh1Var17, k93Var3, n16VarM6082l11);
                    qh1Var10 = qh1Var7;
                    ml1.m7232t(iHashCode11, k93Var3, qh1Var10, k93Var3);
                    qh1Var11 = qh1Var6;
                    tt4.m10372G(qh1Var11, k93Var3, ob5VarM11941P11);
                    lq3.m6935a(fy5.m3834w(), null, ob8.m7970n(lb5Var3, 24.0f), jo7.m5801h(4287466893L), k93Var3, 3504, 0);
                    if (nl8.m7654p0(j39Var.f15655e)) {
                        k93Var3.m6065c0(-1070945763);
                        qh1Var12 = qh1Var9;
                        qh1Var13 = qh1Var10;
                        qh1Var14 = qh1Var11;
                        w73Var8 = w73Var7;
                        l14.m6457d(j39Var.f15655e, null, ob8.m7960d(lb5Var3, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var, 12583344, 0, 8056);
                        k93 k93Var13 = k93Var;
                        k93Var13.m6090p(r0);
                        k93Var4 = k93Var13;
                    } else {
                        w73Var8 = w73Var7;
                        qh1Var12 = qh1Var9;
                        qh1Var13 = qh1Var10;
                        qh1Var14 = qh1Var11;
                        k93Var3.m6065c0(-1070711806);
                        k93Var3.m6090p(r0);
                        k93Var4 = k93Var3;
                    }
                    tt4.m10380f((i8 >> 6) & 14, k93Var4, uz0.f36301a.mo10593a(lb5Var3), z);
                    k93Var4.m6090p(z4);
                    if4 if4Var3 = new if4(1.0f, z4);
                    xc1 xc1VarM11457a3 = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var4, r0);
                    int iHashCode12 = Long.hashCode(k93Var4.f17470T);
                    n16 n16VarM6082l12 = k93Var4.m6082l();
                    ob5 ob5VarM11941P12 = C0863x8.m11941P(k93Var4, if4Var3);
                    k93Var4.m6071f0();
                    if (k93Var4.f17469S) {
                        k93Var4.m6080k(w73Var8);
                    } else {
                        k93Var4.m6089o0();
                    }
                    tt4.m10372G(qh1Var12, k93Var4, xc1VarM11457a3);
                    tt4.m10372G(qh1Var17, k93Var4, n16VarM6082l12);
                    ml1.m7232t(iHashCode12, k93Var4, qh1Var13, k93Var4);
                    tt4.m10372G(qh1Var14, k93Var4, ob5VarM11941P12);
                    j39Var2 = j39Var;
                    pw8.m8565b(j39Var2.f15653c, null, bc1.f2451e, qu4.m8959o(16), null, p13.f26602n, cp4.m1997D(k93Var4), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var, 1597824, 24960, 241450);
                    str2 = j39Var2.f15654d;
                    if (nl8.m7654p0(str2)) {
                        str3 = str;
                    } else {
                        str3 = str2;
                    }
                    pw8.m8565b(str3, null, jo7.m5801h(4288124823L), qu4.m8959o(13), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var, 24960, 24960, 241514);
                    k93 k93Var14 = k93Var;
                    k93Var14.m6090p(z4);
                    k93Var14.m6090p(z4);
                    num3 = num4;
                    w73Var3 = w73Var12;
                    ob5Var3 = ob5Var5;
                    k93Var2 = k93Var14;
                } else {
                    k93Var5.m6056W();
                    num3 = num2;
                    ob5Var3 = ob5Var2;
                    w73Var3 = w73Var2;
                    k93Var2 = k93Var5;
                }
                hj7VarM6095u = k93Var2.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new z50(j39Var2, str, z, num3, ob5Var3, w73Var3, i, i2);
                }
            }
            i3 |= 196608;
            w73Var2 = w73Var;
            i8 = i3;
            if ((i8 & 74899) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (k93Var5.m6053T(i8 & 1, z2)) {
                if (i9 != 0) {
                    num4 = null;
                } else {
                    num4 = num2;
                }
                lb5Var = lb5.f19503i;
                if (i4 != 0) {
                    ob5Var4 = lb5Var;
                } else {
                    ob5Var4 = ob5Var2;
                }
                if (i6 != 0) {
                    w73Var4 = null;
                } else {
                    w73Var4 = w73Var2;
                }
                if (w73Var4 != null) {
                    ob5VarM2498q = ds7.m2498q(lb5Var, false, null, new tr7(0), w73Var4, 11);
                    lb5Var2 = lb5Var;
                } else {
                    lb5Var2 = lb5Var;
                    ob5VarM2498q = lb5Var2;
                }
                w73 w73Var13 = w73Var4;
                ob5 ob5VarM7531R4 = ni0.m7531R(ob8.m7964h(ob8.m7962f(ob5Var4, 1.0f), 68.0f).mo6714D(ob5VarM2498q), 26.0f, 0.0f, 2);
                cu7 cu7VarM628a4 = au7.m628a(new C0964zz(14.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var5, 54);
                int iHashCode13 = Long.hashCode(k93Var5.f17470T);
                n16 n16VarM6082l13 = k93Var5.m6082l();
                ob5 ob5VarM11941P13 = C0863x8.m11941P(k93Var5, ob5VarM7531R4);
                ni1.f23866d.getClass();
                k93Var5.m6071f0();
                z3 = k93Var5.f17469S;
                w73Var5 = te4.f33812a0;
                if (z3) {
                    k93Var5.m6080k(w73Var5);
                } else {
                    k93Var5.m6089o0();
                }
                qh1Var = fv7.f10075F;
                tt4.m10372G(qh1Var, k93Var5, cu7VarM628a4);
                qh1Var2 = fv7.f10074E;
                tt4.m10372G(qh1Var2, k93Var5, n16VarM6082l13);
                Integer numValueOf4 = Integer.valueOf(iHashCode13);
                qh1Var3 = fv7.f10076G;
                tt4.m10372G(qh1Var3, k93Var5, numValueOf4);
                tt4.m10369D(k93Var5);
                qh1Var4 = fv7.f10073D;
                tt4.m10372G(qh1Var4, k93Var5, ob5VarM11941P13);
                if (num4 != null) {
                    k93Var5.m6065c0(1449798266);
                    ob5 ob5VarM7974r4 = ob8.m7974r(lb5Var2, 22.0f);
                    s15 s15VarM9036c7 = qz0.m9036c(mx0Var, false);
                    int iHashCode14 = Long.hashCode(k93Var5.f17470T);
                    n16 n16VarM6082l14 = k93Var5.m6082l();
                    ob5 ob5VarM11941P14 = C0863x8.m11941P(k93Var5, ob5VarM7974r4);
                    k93Var5.m6071f0();
                    if (k93Var5.f17469S) {
                        w73Var9 = w73Var5;
                        k93Var5.m6080k(w73Var9);
                    } else {
                        w73Var9 = w73Var5;
                        k93Var5.m6089o0();
                    }
                    tt4.m10372G(qh1Var, k93Var5, s15VarM9036c7);
                    tt4.m10372G(qh1Var2, k93Var5, n16VarM6082l14);
                    ml1.m7232t(iHashCode14, k93Var5, qh1Var3, k93Var5);
                    tt4.m10372G(qh1Var4, k93Var5, ob5VarM11941P14);
                    ob5Var5 = ob5Var4;
                    qh1Var8 = qh1Var;
                    qh1Var7 = qh1Var3;
                    qh1Var5 = qh1Var2;
                    w73Var6 = w73Var9;
                    z4 = true;
                    lb5Var3 = lb5Var2;
                    qh1Var6 = qh1Var4;
                    r0 = 0;
                    pw8.m8565b(String.valueOf(num4.intValue() + 1), null, jo7.m5801h(4287466893L), qu4.m8959o(15), null, null, cp4.m1997D(k93Var5), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
                    k93 k93Var15 = k93Var;
                    k93Var15.m6090p(true);
                    k93Var15.m6090p(false);
                    k93Var3 = k93Var15;
                } else {
                    qh1Var5 = qh1Var2;
                    ob5Var5 = ob5Var4;
                    lb5Var3 = lb5Var2;
                    r0 = 0;
                    w73Var6 = w73Var5;
                    qh1Var6 = qh1Var4;
                    qh1Var7 = qh1Var3;
                    qh1Var8 = qh1Var;
                    z4 = true;
                    k93Var5.m6065c0(1450107708);
                    k93Var5.m6090p(false);
                    k93Var3 = k93Var5;
                }
                ob5 ob5VarM11969p4 = C0863x8.m11969p(e72.m2814h(ob8.m7970n(lb5Var3, 48.0f), ot7.m8136b(8.0f)), jo7.m5801h(4280887593L), e65.f7205r);
                s15 s15VarM9036c8 = qz0.m9036c(mx0Var, r0);
                int iHashCode15 = Long.hashCode(k93Var3.f17470T);
                n16 n16VarM6082l15 = k93Var3.m6082l();
                ob5 ob5VarM11941P15 = C0863x8.m11941P(k93Var3, ob5VarM11969p4);
                k93Var3.m6071f0();
                w73Var7 = w73Var6;
                if (k93Var3.f17469S) {
                    k93Var3.m6080k(w73Var7);
                } else {
                    k93Var3.m6089o0();
                }
                qh1Var9 = qh1Var8;
                tt4.m10372G(qh1Var9, k93Var3, s15VarM9036c8);
                qh1 qh1Var18 = qh1Var5;
                tt4.m10372G(qh1Var18, k93Var3, n16VarM6082l15);
                qh1Var10 = qh1Var7;
                ml1.m7232t(iHashCode15, k93Var3, qh1Var10, k93Var3);
                qh1Var11 = qh1Var6;
                tt4.m10372G(qh1Var11, k93Var3, ob5VarM11941P15);
                lq3.m6935a(fy5.m3834w(), null, ob8.m7970n(lb5Var3, 24.0f), jo7.m5801h(4287466893L), k93Var3, 3504, 0);
                if (nl8.m7654p0(j39Var.f15655e)) {
                    k93Var3.m6065c0(-1070945763);
                    qh1Var12 = qh1Var9;
                    qh1Var13 = qh1Var10;
                    qh1Var14 = qh1Var11;
                    w73Var8 = w73Var7;
                    l14.m6457d(j39Var.f15655e, null, ob8.m7960d(lb5Var3, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var, 12583344, 0, 8056);
                    k93 k93Var16 = k93Var;
                    k93Var16.m6090p(r0);
                    k93Var4 = k93Var16;
                } else {
                    w73Var8 = w73Var7;
                    qh1Var12 = qh1Var9;
                    qh1Var13 = qh1Var10;
                    qh1Var14 = qh1Var11;
                    k93Var3.m6065c0(-1070711806);
                    k93Var3.m6090p(r0);
                    k93Var4 = k93Var3;
                }
                tt4.m10380f((i8 >> 6) & 14, k93Var4, uz0.f36301a.mo10593a(lb5Var3), z);
                k93Var4.m6090p(z4);
                if4 if4Var4 = new if4(1.0f, z4);
                xc1 xc1VarM11457a4 = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var4, r0);
                int iHashCode16 = Long.hashCode(k93Var4.f17470T);
                n16 n16VarM6082l16 = k93Var4.m6082l();
                ob5 ob5VarM11941P16 = C0863x8.m11941P(k93Var4, if4Var4);
                k93Var4.m6071f0();
                if (k93Var4.f17469S) {
                    k93Var4.m6080k(w73Var8);
                } else {
                    k93Var4.m6089o0();
                }
                tt4.m10372G(qh1Var12, k93Var4, xc1VarM11457a4);
                tt4.m10372G(qh1Var18, k93Var4, n16VarM6082l16);
                ml1.m7232t(iHashCode16, k93Var4, qh1Var13, k93Var4);
                tt4.m10372G(qh1Var14, k93Var4, ob5VarM11941P16);
                j39Var2 = j39Var;
                pw8.m8565b(j39Var2.f15653c, null, bc1.f2451e, qu4.m8959o(16), null, p13.f26602n, cp4.m1997D(k93Var4), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var, 1597824, 24960, 241450);
                str2 = j39Var2.f15654d;
                if (nl8.m7654p0(str2)) {
                    str3 = str;
                } else {
                    str3 = str2;
                }
                pw8.m8565b(str3, null, jo7.m5801h(4288124823L), qu4.m8959o(13), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var, 24960, 24960, 241514);
                k93 k93Var17 = k93Var;
                k93Var17.m6090p(z4);
                k93Var17.m6090p(z4);
                num3 = num4;
                w73Var3 = w73Var13;
                ob5Var3 = ob5Var5;
                k93Var2 = k93Var17;
            } else {
                k93Var5.m6056W();
                num3 = num2;
                ob5Var3 = ob5Var2;
                w73Var3 = w73Var2;
                k93Var2 = k93Var5;
            }
            hj7VarM6095u = k93Var2.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new z50(j39Var2, str, z, num3, ob5Var3, w73Var3, i, i2);
            }
        }
        i3 |= 3072;
        num2 = num;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                ob5Var2 = ob5Var;
                if (k93Var5.m6070f(ob5Var2)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    w73Var2 = w73Var;
                    if (k93Var5.m6074h(w73Var2)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                i8 = i3;
                if ((i8 & 74899) != 74898) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (k93Var5.m6053T(i8 & 1, z2)) {
                    if (i9 != 0) {
                        num4 = null;
                    } else {
                        num4 = num2;
                    }
                    lb5Var = lb5.f19503i;
                    if (i4 != 0) {
                        ob5Var4 = lb5Var;
                    } else {
                        ob5Var4 = ob5Var2;
                    }
                    if (i6 != 0) {
                        w73Var4 = null;
                    } else {
                        w73Var4 = w73Var2;
                    }
                    if (w73Var4 != null) {
                        ob5VarM2498q = ds7.m2498q(lb5Var, false, null, new tr7(0), w73Var4, 11);
                        lb5Var2 = lb5Var;
                    } else {
                        lb5Var2 = lb5Var;
                        ob5VarM2498q = lb5Var2;
                    }
                    w73 w73Var14 = w73Var4;
                    ob5 ob5VarM7531R5 = ni0.m7531R(ob8.m7964h(ob8.m7962f(ob5Var4, 1.0f), 68.0f).mo6714D(ob5VarM2498q), 26.0f, 0.0f, 2);
                    cu7 cu7VarM628a5 = au7.m628a(new C0964zz(14.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var5, 54);
                    int iHashCode17 = Long.hashCode(k93Var5.f17470T);
                    n16 n16VarM6082l17 = k93Var5.m6082l();
                    ob5 ob5VarM11941P17 = C0863x8.m11941P(k93Var5, ob5VarM7531R5);
                    ni1.f23866d.getClass();
                    k93Var5.m6071f0();
                    z3 = k93Var5.f17469S;
                    w73Var5 = te4.f33812a0;
                    if (z3) {
                        k93Var5.m6080k(w73Var5);
                    } else {
                        k93Var5.m6089o0();
                    }
                    qh1Var = fv7.f10075F;
                    tt4.m10372G(qh1Var, k93Var5, cu7VarM628a5);
                    qh1Var2 = fv7.f10074E;
                    tt4.m10372G(qh1Var2, k93Var5, n16VarM6082l17);
                    Integer numValueOf5 = Integer.valueOf(iHashCode17);
                    qh1Var3 = fv7.f10076G;
                    tt4.m10372G(qh1Var3, k93Var5, numValueOf5);
                    tt4.m10369D(k93Var5);
                    qh1Var4 = fv7.f10073D;
                    tt4.m10372G(qh1Var4, k93Var5, ob5VarM11941P17);
                    if (num4 != null) {
                        k93Var5.m6065c0(1449798266);
                        ob5 ob5VarM7974r5 = ob8.m7974r(lb5Var2, 22.0f);
                        s15 s15VarM9036c9 = qz0.m9036c(mx0Var, false);
                        int iHashCode18 = Long.hashCode(k93Var5.f17470T);
                        n16 n16VarM6082l18 = k93Var5.m6082l();
                        ob5 ob5VarM11941P18 = C0863x8.m11941P(k93Var5, ob5VarM7974r5);
                        k93Var5.m6071f0();
                        if (k93Var5.f17469S) {
                            w73Var9 = w73Var5;
                            k93Var5.m6080k(w73Var9);
                        } else {
                            w73Var9 = w73Var5;
                            k93Var5.m6089o0();
                        }
                        tt4.m10372G(qh1Var, k93Var5, s15VarM9036c9);
                        tt4.m10372G(qh1Var2, k93Var5, n16VarM6082l18);
                        ml1.m7232t(iHashCode18, k93Var5, qh1Var3, k93Var5);
                        tt4.m10372G(qh1Var4, k93Var5, ob5VarM11941P18);
                        ob5Var5 = ob5Var4;
                        qh1Var8 = qh1Var;
                        qh1Var7 = qh1Var3;
                        qh1Var5 = qh1Var2;
                        w73Var6 = w73Var9;
                        z4 = true;
                        lb5Var3 = lb5Var2;
                        qh1Var6 = qh1Var4;
                        r0 = 0;
                        pw8.m8565b(String.valueOf(num4.intValue() + 1), null, jo7.m5801h(4287466893L), qu4.m8959o(15), null, null, cp4.m1997D(k93Var5), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
                        k93 k93Var18 = k93Var;
                        k93Var18.m6090p(true);
                        k93Var18.m6090p(false);
                        k93Var3 = k93Var18;
                    } else {
                        qh1Var5 = qh1Var2;
                        ob5Var5 = ob5Var4;
                        lb5Var3 = lb5Var2;
                        r0 = 0;
                        w73Var6 = w73Var5;
                        qh1Var6 = qh1Var4;
                        qh1Var7 = qh1Var3;
                        qh1Var8 = qh1Var;
                        z4 = true;
                        k93Var5.m6065c0(1450107708);
                        k93Var5.m6090p(false);
                        k93Var3 = k93Var5;
                    }
                    ob5 ob5VarM11969p5 = C0863x8.m11969p(e72.m2814h(ob8.m7970n(lb5Var3, 48.0f), ot7.m8136b(8.0f)), jo7.m5801h(4280887593L), e65.f7205r);
                    s15 s15VarM9036c10 = qz0.m9036c(mx0Var, r0);
                    int iHashCode19 = Long.hashCode(k93Var3.f17470T);
                    n16 n16VarM6082l19 = k93Var3.m6082l();
                    ob5 ob5VarM11941P19 = C0863x8.m11941P(k93Var3, ob5VarM11969p5);
                    k93Var3.m6071f0();
                    w73Var7 = w73Var6;
                    if (k93Var3.f17469S) {
                        k93Var3.m6080k(w73Var7);
                    } else {
                        k93Var3.m6089o0();
                    }
                    qh1Var9 = qh1Var8;
                    tt4.m10372G(qh1Var9, k93Var3, s15VarM9036c10);
                    qh1 qh1Var19 = qh1Var5;
                    tt4.m10372G(qh1Var19, k93Var3, n16VarM6082l19);
                    qh1Var10 = qh1Var7;
                    ml1.m7232t(iHashCode19, k93Var3, qh1Var10, k93Var3);
                    qh1Var11 = qh1Var6;
                    tt4.m10372G(qh1Var11, k93Var3, ob5VarM11941P19);
                    lq3.m6935a(fy5.m3834w(), null, ob8.m7970n(lb5Var3, 24.0f), jo7.m5801h(4287466893L), k93Var3, 3504, 0);
                    if (nl8.m7654p0(j39Var.f15655e)) {
                        k93Var3.m6065c0(-1070945763);
                        qh1Var12 = qh1Var9;
                        qh1Var13 = qh1Var10;
                        qh1Var14 = qh1Var11;
                        w73Var8 = w73Var7;
                        l14.m6457d(j39Var.f15655e, null, ob8.m7960d(lb5Var3, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var, 12583344, 0, 8056);
                        k93 k93Var19 = k93Var;
                        k93Var19.m6090p(r0);
                        k93Var4 = k93Var19;
                    } else {
                        w73Var8 = w73Var7;
                        qh1Var12 = qh1Var9;
                        qh1Var13 = qh1Var10;
                        qh1Var14 = qh1Var11;
                        k93Var3.m6065c0(-1070711806);
                        k93Var3.m6090p(r0);
                        k93Var4 = k93Var3;
                    }
                    tt4.m10380f((i8 >> 6) & 14, k93Var4, uz0.f36301a.mo10593a(lb5Var3), z);
                    k93Var4.m6090p(z4);
                    if4 if4Var5 = new if4(1.0f, z4);
                    xc1 xc1VarM11457a5 = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var4, r0);
                    int iHashCode110 = Long.hashCode(k93Var4.f17470T);
                    n16 n16VarM6082l110 = k93Var4.m6082l();
                    ob5 ob5VarM11941P110 = C0863x8.m11941P(k93Var4, if4Var5);
                    k93Var4.m6071f0();
                    if (k93Var4.f17469S) {
                        k93Var4.m6080k(w73Var8);
                    } else {
                        k93Var4.m6089o0();
                    }
                    tt4.m10372G(qh1Var12, k93Var4, xc1VarM11457a5);
                    tt4.m10372G(qh1Var19, k93Var4, n16VarM6082l110);
                    ml1.m7232t(iHashCode110, k93Var4, qh1Var13, k93Var4);
                    tt4.m10372G(qh1Var14, k93Var4, ob5VarM11941P110);
                    j39Var2 = j39Var;
                    pw8.m8565b(j39Var2.f15653c, null, bc1.f2451e, qu4.m8959o(16), null, p13.f26602n, cp4.m1997D(k93Var4), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var, 1597824, 24960, 241450);
                    str2 = j39Var2.f15654d;
                    if (nl8.m7654p0(str2)) {
                        str3 = str;
                    } else {
                        str3 = str2;
                    }
                    pw8.m8565b(str3, null, jo7.m5801h(4288124823L), qu4.m8959o(13), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var, 24960, 24960, 241514);
                    k93 k93Var110 = k93Var;
                    k93Var110.m6090p(z4);
                    k93Var110.m6090p(z4);
                    num3 = num4;
                    w73Var3 = w73Var14;
                    ob5Var3 = ob5Var5;
                    k93Var2 = k93Var110;
                } else {
                    k93Var5.m6056W();
                    num3 = num2;
                    ob5Var3 = ob5Var2;
                    w73Var3 = w73Var2;
                    k93Var2 = k93Var5;
                }
                hj7VarM6095u = k93Var2.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new z50(j39Var2, str, z, num3, ob5Var3, w73Var3, i, i2);
                }
            }
            i3 |= 196608;
            w73Var2 = w73Var;
            i8 = i3;
            if ((i8 & 74899) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (k93Var5.m6053T(i8 & 1, z2)) {
                if (i9 != 0) {
                    num4 = null;
                } else {
                    num4 = num2;
                }
                lb5Var = lb5.f19503i;
                if (i4 != 0) {
                    ob5Var4 = lb5Var;
                } else {
                    ob5Var4 = ob5Var2;
                }
                if (i6 != 0) {
                    w73Var4 = null;
                } else {
                    w73Var4 = w73Var2;
                }
                if (w73Var4 != null) {
                    ob5VarM2498q = ds7.m2498q(lb5Var, false, null, new tr7(0), w73Var4, 11);
                    lb5Var2 = lb5Var;
                } else {
                    lb5Var2 = lb5Var;
                    ob5VarM2498q = lb5Var2;
                }
                w73 w73Var15 = w73Var4;
                ob5 ob5VarM7531R6 = ni0.m7531R(ob8.m7964h(ob8.m7962f(ob5Var4, 1.0f), 68.0f).mo6714D(ob5VarM2498q), 26.0f, 0.0f, 2);
                cu7 cu7VarM628a6 = au7.m628a(new C0964zz(14.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var5, 54);
                int iHashCode111 = Long.hashCode(k93Var5.f17470T);
                n16 n16VarM6082l111 = k93Var5.m6082l();
                ob5 ob5VarM11941P111 = C0863x8.m11941P(k93Var5, ob5VarM7531R6);
                ni1.f23866d.getClass();
                k93Var5.m6071f0();
                z3 = k93Var5.f17469S;
                w73Var5 = te4.f33812a0;
                if (z3) {
                    k93Var5.m6080k(w73Var5);
                } else {
                    k93Var5.m6089o0();
                }
                qh1Var = fv7.f10075F;
                tt4.m10372G(qh1Var, k93Var5, cu7VarM628a6);
                qh1Var2 = fv7.f10074E;
                tt4.m10372G(qh1Var2, k93Var5, n16VarM6082l111);
                Integer numValueOf6 = Integer.valueOf(iHashCode111);
                qh1Var3 = fv7.f10076G;
                tt4.m10372G(qh1Var3, k93Var5, numValueOf6);
                tt4.m10369D(k93Var5);
                qh1Var4 = fv7.f10073D;
                tt4.m10372G(qh1Var4, k93Var5, ob5VarM11941P111);
                if (num4 != null) {
                    k93Var5.m6065c0(1449798266);
                    ob5 ob5VarM7974r6 = ob8.m7974r(lb5Var2, 22.0f);
                    s15 s15VarM9036c11 = qz0.m9036c(mx0Var, false);
                    int iHashCode112 = Long.hashCode(k93Var5.f17470T);
                    n16 n16VarM6082l112 = k93Var5.m6082l();
                    ob5 ob5VarM11941P112 = C0863x8.m11941P(k93Var5, ob5VarM7974r6);
                    k93Var5.m6071f0();
                    if (k93Var5.f17469S) {
                        w73Var9 = w73Var5;
                        k93Var5.m6080k(w73Var9);
                    } else {
                        w73Var9 = w73Var5;
                        k93Var5.m6089o0();
                    }
                    tt4.m10372G(qh1Var, k93Var5, s15VarM9036c11);
                    tt4.m10372G(qh1Var2, k93Var5, n16VarM6082l112);
                    ml1.m7232t(iHashCode112, k93Var5, qh1Var3, k93Var5);
                    tt4.m10372G(qh1Var4, k93Var5, ob5VarM11941P112);
                    ob5Var5 = ob5Var4;
                    qh1Var8 = qh1Var;
                    qh1Var7 = qh1Var3;
                    qh1Var5 = qh1Var2;
                    w73Var6 = w73Var9;
                    z4 = true;
                    lb5Var3 = lb5Var2;
                    qh1Var6 = qh1Var4;
                    r0 = 0;
                    pw8.m8565b(String.valueOf(num4.intValue() + 1), null, jo7.m5801h(4287466893L), qu4.m8959o(15), null, null, cp4.m1997D(k93Var5), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
                    k93 k93Var111 = k93Var;
                    k93Var111.m6090p(true);
                    k93Var111.m6090p(false);
                    k93Var3 = k93Var111;
                } else {
                    qh1Var5 = qh1Var2;
                    ob5Var5 = ob5Var4;
                    lb5Var3 = lb5Var2;
                    r0 = 0;
                    w73Var6 = w73Var5;
                    qh1Var6 = qh1Var4;
                    qh1Var7 = qh1Var3;
                    qh1Var8 = qh1Var;
                    z4 = true;
                    k93Var5.m6065c0(1450107708);
                    k93Var5.m6090p(false);
                    k93Var3 = k93Var5;
                }
                ob5 ob5VarM11969p6 = C0863x8.m11969p(e72.m2814h(ob8.m7970n(lb5Var3, 48.0f), ot7.m8136b(8.0f)), jo7.m5801h(4280887593L), e65.f7205r);
                s15 s15VarM9036c12 = qz0.m9036c(mx0Var, r0);
                int iHashCode113 = Long.hashCode(k93Var3.f17470T);
                n16 n16VarM6082l113 = k93Var3.m6082l();
                ob5 ob5VarM11941P113 = C0863x8.m11941P(k93Var3, ob5VarM11969p6);
                k93Var3.m6071f0();
                w73Var7 = w73Var6;
                if (k93Var3.f17469S) {
                    k93Var3.m6080k(w73Var7);
                } else {
                    k93Var3.m6089o0();
                }
                qh1Var9 = qh1Var8;
                tt4.m10372G(qh1Var9, k93Var3, s15VarM9036c12);
                qh1 qh1Var110 = qh1Var5;
                tt4.m10372G(qh1Var110, k93Var3, n16VarM6082l113);
                qh1Var10 = qh1Var7;
                ml1.m7232t(iHashCode113, k93Var3, qh1Var10, k93Var3);
                qh1Var11 = qh1Var6;
                tt4.m10372G(qh1Var11, k93Var3, ob5VarM11941P113);
                lq3.m6935a(fy5.m3834w(), null, ob8.m7970n(lb5Var3, 24.0f), jo7.m5801h(4287466893L), k93Var3, 3504, 0);
                if (nl8.m7654p0(j39Var.f15655e)) {
                    k93Var3.m6065c0(-1070945763);
                    qh1Var12 = qh1Var9;
                    qh1Var13 = qh1Var10;
                    qh1Var14 = qh1Var11;
                    w73Var8 = w73Var7;
                    l14.m6457d(j39Var.f15655e, null, ob8.m7960d(lb5Var3, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var, 12583344, 0, 8056);
                    k93 k93Var112 = k93Var;
                    k93Var112.m6090p(r0);
                    k93Var4 = k93Var112;
                } else {
                    w73Var8 = w73Var7;
                    qh1Var12 = qh1Var9;
                    qh1Var13 = qh1Var10;
                    qh1Var14 = qh1Var11;
                    k93Var3.m6065c0(-1070711806);
                    k93Var3.m6090p(r0);
                    k93Var4 = k93Var3;
                }
                tt4.m10380f((i8 >> 6) & 14, k93Var4, uz0.f36301a.mo10593a(lb5Var3), z);
                k93Var4.m6090p(z4);
                if4 if4Var6 = new if4(1.0f, z4);
                xc1 xc1VarM11457a6 = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var4, r0);
                int iHashCode114 = Long.hashCode(k93Var4.f17470T);
                n16 n16VarM6082l114 = k93Var4.m6082l();
                ob5 ob5VarM11941P114 = C0863x8.m11941P(k93Var4, if4Var6);
                k93Var4.m6071f0();
                if (k93Var4.f17469S) {
                    k93Var4.m6080k(w73Var8);
                } else {
                    k93Var4.m6089o0();
                }
                tt4.m10372G(qh1Var12, k93Var4, xc1VarM11457a6);
                tt4.m10372G(qh1Var110, k93Var4, n16VarM6082l114);
                ml1.m7232t(iHashCode114, k93Var4, qh1Var13, k93Var4);
                tt4.m10372G(qh1Var14, k93Var4, ob5VarM11941P114);
                j39Var2 = j39Var;
                pw8.m8565b(j39Var2.f15653c, null, bc1.f2451e, qu4.m8959o(16), null, p13.f26602n, cp4.m1997D(k93Var4), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var, 1597824, 24960, 241450);
                str2 = j39Var2.f15654d;
                if (nl8.m7654p0(str2)) {
                    str3 = str;
                } else {
                    str3 = str2;
                }
                pw8.m8565b(str3, null, jo7.m5801h(4288124823L), qu4.m8959o(13), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var, 24960, 24960, 241514);
                k93 k93Var113 = k93Var;
                k93Var113.m6090p(z4);
                k93Var113.m6090p(z4);
                num3 = num4;
                w73Var3 = w73Var15;
                ob5Var3 = ob5Var5;
                k93Var2 = k93Var113;
            } else {
                k93Var5.m6056W();
                num3 = num2;
                ob5Var3 = ob5Var2;
                w73Var3 = w73Var2;
                k93Var2 = k93Var5;
            }
            hj7VarM6095u = k93Var2.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new z50(j39Var2, str, z, num3, ob5Var3, w73Var3, i, i2);
            }
        }
        i3 |= 24576;
        ob5Var2 = ob5Var;
        i6 = i2 & 32;
        if (i6 != 0) {
            if ((196608 & i) == 0) {
                w73Var2 = w73Var;
                if (k93Var5.m6074h(w73Var2)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i3 |= i7;
            }
            i8 = i3;
            if ((i8 & 74899) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (k93Var5.m6053T(i8 & 1, z2)) {
                if (i9 != 0) {
                    num4 = null;
                } else {
                    num4 = num2;
                }
                lb5Var = lb5.f19503i;
                if (i4 != 0) {
                    ob5Var4 = lb5Var;
                } else {
                    ob5Var4 = ob5Var2;
                }
                if (i6 != 0) {
                    w73Var4 = null;
                } else {
                    w73Var4 = w73Var2;
                }
                if (w73Var4 != null) {
                    ob5VarM2498q = ds7.m2498q(lb5Var, false, null, new tr7(0), w73Var4, 11);
                    lb5Var2 = lb5Var;
                } else {
                    lb5Var2 = lb5Var;
                    ob5VarM2498q = lb5Var2;
                }
                w73 w73Var16 = w73Var4;
                ob5 ob5VarM7531R7 = ni0.m7531R(ob8.m7964h(ob8.m7962f(ob5Var4, 1.0f), 68.0f).mo6714D(ob5VarM2498q), 26.0f, 0.0f, 2);
                cu7 cu7VarM628a7 = au7.m628a(new C0964zz(14.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var5, 54);
                int iHashCode115 = Long.hashCode(k93Var5.f17470T);
                n16 n16VarM6082l115 = k93Var5.m6082l();
                ob5 ob5VarM11941P115 = C0863x8.m11941P(k93Var5, ob5VarM7531R7);
                ni1.f23866d.getClass();
                k93Var5.m6071f0();
                z3 = k93Var5.f17469S;
                w73Var5 = te4.f33812a0;
                if (z3) {
                    k93Var5.m6080k(w73Var5);
                } else {
                    k93Var5.m6089o0();
                }
                qh1Var = fv7.f10075F;
                tt4.m10372G(qh1Var, k93Var5, cu7VarM628a7);
                qh1Var2 = fv7.f10074E;
                tt4.m10372G(qh1Var2, k93Var5, n16VarM6082l115);
                Integer numValueOf7 = Integer.valueOf(iHashCode115);
                qh1Var3 = fv7.f10076G;
                tt4.m10372G(qh1Var3, k93Var5, numValueOf7);
                tt4.m10369D(k93Var5);
                qh1Var4 = fv7.f10073D;
                tt4.m10372G(qh1Var4, k93Var5, ob5VarM11941P115);
                if (num4 != null) {
                    k93Var5.m6065c0(1449798266);
                    ob5 ob5VarM7974r7 = ob8.m7974r(lb5Var2, 22.0f);
                    s15 s15VarM9036c13 = qz0.m9036c(mx0Var, false);
                    int iHashCode116 = Long.hashCode(k93Var5.f17470T);
                    n16 n16VarM6082l116 = k93Var5.m6082l();
                    ob5 ob5VarM11941P116 = C0863x8.m11941P(k93Var5, ob5VarM7974r7);
                    k93Var5.m6071f0();
                    if (k93Var5.f17469S) {
                        w73Var9 = w73Var5;
                        k93Var5.m6080k(w73Var9);
                    } else {
                        w73Var9 = w73Var5;
                        k93Var5.m6089o0();
                    }
                    tt4.m10372G(qh1Var, k93Var5, s15VarM9036c13);
                    tt4.m10372G(qh1Var2, k93Var5, n16VarM6082l116);
                    ml1.m7232t(iHashCode116, k93Var5, qh1Var3, k93Var5);
                    tt4.m10372G(qh1Var4, k93Var5, ob5VarM11941P116);
                    ob5Var5 = ob5Var4;
                    qh1Var8 = qh1Var;
                    qh1Var7 = qh1Var3;
                    qh1Var5 = qh1Var2;
                    w73Var6 = w73Var9;
                    z4 = true;
                    lb5Var3 = lb5Var2;
                    qh1Var6 = qh1Var4;
                    r0 = 0;
                    pw8.m8565b(String.valueOf(num4.intValue() + 1), null, jo7.m5801h(4287466893L), qu4.m8959o(15), null, null, cp4.m1997D(k93Var5), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
                    k93 k93Var114 = k93Var;
                    k93Var114.m6090p(true);
                    k93Var114.m6090p(false);
                    k93Var3 = k93Var114;
                } else {
                    qh1Var5 = qh1Var2;
                    ob5Var5 = ob5Var4;
                    lb5Var3 = lb5Var2;
                    r0 = 0;
                    w73Var6 = w73Var5;
                    qh1Var6 = qh1Var4;
                    qh1Var7 = qh1Var3;
                    qh1Var8 = qh1Var;
                    z4 = true;
                    k93Var5.m6065c0(1450107708);
                    k93Var5.m6090p(false);
                    k93Var3 = k93Var5;
                }
                ob5 ob5VarM11969p7 = C0863x8.m11969p(e72.m2814h(ob8.m7970n(lb5Var3, 48.0f), ot7.m8136b(8.0f)), jo7.m5801h(4280887593L), e65.f7205r);
                s15 s15VarM9036c14 = qz0.m9036c(mx0Var, r0);
                int iHashCode117 = Long.hashCode(k93Var3.f17470T);
                n16 n16VarM6082l117 = k93Var3.m6082l();
                ob5 ob5VarM11941P117 = C0863x8.m11941P(k93Var3, ob5VarM11969p7);
                k93Var3.m6071f0();
                w73Var7 = w73Var6;
                if (k93Var3.f17469S) {
                    k93Var3.m6080k(w73Var7);
                } else {
                    k93Var3.m6089o0();
                }
                qh1Var9 = qh1Var8;
                tt4.m10372G(qh1Var9, k93Var3, s15VarM9036c14);
                qh1 qh1Var111 = qh1Var5;
                tt4.m10372G(qh1Var111, k93Var3, n16VarM6082l117);
                qh1Var10 = qh1Var7;
                ml1.m7232t(iHashCode117, k93Var3, qh1Var10, k93Var3);
                qh1Var11 = qh1Var6;
                tt4.m10372G(qh1Var11, k93Var3, ob5VarM11941P117);
                lq3.m6935a(fy5.m3834w(), null, ob8.m7970n(lb5Var3, 24.0f), jo7.m5801h(4287466893L), k93Var3, 3504, 0);
                if (nl8.m7654p0(j39Var.f15655e)) {
                    k93Var3.m6065c0(-1070945763);
                    qh1Var12 = qh1Var9;
                    qh1Var13 = qh1Var10;
                    qh1Var14 = qh1Var11;
                    w73Var8 = w73Var7;
                    l14.m6457d(j39Var.f15655e, null, ob8.m7960d(lb5Var3, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var, 12583344, 0, 8056);
                    k93 k93Var115 = k93Var;
                    k93Var115.m6090p(r0);
                    k93Var4 = k93Var115;
                } else {
                    w73Var8 = w73Var7;
                    qh1Var12 = qh1Var9;
                    qh1Var13 = qh1Var10;
                    qh1Var14 = qh1Var11;
                    k93Var3.m6065c0(-1070711806);
                    k93Var3.m6090p(r0);
                    k93Var4 = k93Var3;
                }
                tt4.m10380f((i8 >> 6) & 14, k93Var4, uz0.f36301a.mo10593a(lb5Var3), z);
                k93Var4.m6090p(z4);
                if4 if4Var7 = new if4(1.0f, z4);
                xc1 xc1VarM11457a7 = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var4, r0);
                int iHashCode118 = Long.hashCode(k93Var4.f17470T);
                n16 n16VarM6082l118 = k93Var4.m6082l();
                ob5 ob5VarM11941P118 = C0863x8.m11941P(k93Var4, if4Var7);
                k93Var4.m6071f0();
                if (k93Var4.f17469S) {
                    k93Var4.m6080k(w73Var8);
                } else {
                    k93Var4.m6089o0();
                }
                tt4.m10372G(qh1Var12, k93Var4, xc1VarM11457a7);
                tt4.m10372G(qh1Var111, k93Var4, n16VarM6082l118);
                ml1.m7232t(iHashCode118, k93Var4, qh1Var13, k93Var4);
                tt4.m10372G(qh1Var14, k93Var4, ob5VarM11941P118);
                j39Var2 = j39Var;
                pw8.m8565b(j39Var2.f15653c, null, bc1.f2451e, qu4.m8959o(16), null, p13.f26602n, cp4.m1997D(k93Var4), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var, 1597824, 24960, 241450);
                str2 = j39Var2.f15654d;
                if (nl8.m7654p0(str2)) {
                    str3 = str;
                } else {
                    str3 = str2;
                }
                pw8.m8565b(str3, null, jo7.m5801h(4288124823L), qu4.m8959o(13), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var, 24960, 24960, 241514);
                k93 k93Var116 = k93Var;
                k93Var116.m6090p(z4);
                k93Var116.m6090p(z4);
                num3 = num4;
                w73Var3 = w73Var16;
                ob5Var3 = ob5Var5;
                k93Var2 = k93Var116;
            } else {
                k93Var5.m6056W();
                num3 = num2;
                ob5Var3 = ob5Var2;
                w73Var3 = w73Var2;
                k93Var2 = k93Var5;
            }
            hj7VarM6095u = k93Var2.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new z50(j39Var2, str, z, num3, ob5Var3, w73Var3, i, i2);
            }
        }
        i3 |= 196608;
        w73Var2 = w73Var;
        i8 = i3;
        if ((i8 & 74899) != 74898) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (k93Var5.m6053T(i8 & 1, z2)) {
            if (i9 != 0) {
                num4 = null;
            } else {
                num4 = num2;
            }
            lb5Var = lb5.f19503i;
            if (i4 != 0) {
                ob5Var4 = lb5Var;
            } else {
                ob5Var4 = ob5Var2;
            }
            if (i6 != 0) {
                w73Var4 = null;
            } else {
                w73Var4 = w73Var2;
            }
            if (w73Var4 != null) {
                ob5VarM2498q = ds7.m2498q(lb5Var, false, null, new tr7(0), w73Var4, 11);
                lb5Var2 = lb5Var;
            } else {
                lb5Var2 = lb5Var;
                ob5VarM2498q = lb5Var2;
            }
            w73 w73Var17 = w73Var4;
            ob5 ob5VarM7531R8 = ni0.m7531R(ob8.m7964h(ob8.m7962f(ob5Var4, 1.0f), 68.0f).mo6714D(ob5VarM2498q), 26.0f, 0.0f, 2);
            cu7 cu7VarM628a8 = au7.m628a(new C0964zz(14.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var5, 54);
            int iHashCode119 = Long.hashCode(k93Var5.f17470T);
            n16 n16VarM6082l119 = k93Var5.m6082l();
            ob5 ob5VarM11941P119 = C0863x8.m11941P(k93Var5, ob5VarM7531R8);
            ni1.f23866d.getClass();
            k93Var5.m6071f0();
            z3 = k93Var5.f17469S;
            w73Var5 = te4.f33812a0;
            if (z3) {
                k93Var5.m6080k(w73Var5);
            } else {
                k93Var5.m6089o0();
            }
            qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var5, cu7VarM628a8);
            qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var5, n16VarM6082l119);
            Integer numValueOf8 = Integer.valueOf(iHashCode119);
            qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var5, numValueOf8);
            tt4.m10369D(k93Var5);
            qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var5, ob5VarM11941P119);
            if (num4 != null) {
                k93Var5.m6065c0(1449798266);
                ob5 ob5VarM7974r8 = ob8.m7974r(lb5Var2, 22.0f);
                s15 s15VarM9036c15 = qz0.m9036c(mx0Var, false);
                int iHashCode1110 = Long.hashCode(k93Var5.f17470T);
                n16 n16VarM6082l1110 = k93Var5.m6082l();
                ob5 ob5VarM11941P1110 = C0863x8.m11941P(k93Var5, ob5VarM7974r8);
                k93Var5.m6071f0();
                if (k93Var5.f17469S) {
                    w73Var9 = w73Var5;
                    k93Var5.m6080k(w73Var9);
                } else {
                    w73Var9 = w73Var5;
                    k93Var5.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var5, s15VarM9036c15);
                tt4.m10372G(qh1Var2, k93Var5, n16VarM6082l1110);
                ml1.m7232t(iHashCode1110, k93Var5, qh1Var3, k93Var5);
                tt4.m10372G(qh1Var4, k93Var5, ob5VarM11941P1110);
                ob5Var5 = ob5Var4;
                qh1Var8 = qh1Var;
                qh1Var7 = qh1Var3;
                qh1Var5 = qh1Var2;
                w73Var6 = w73Var9;
                z4 = true;
                lb5Var3 = lb5Var2;
                qh1Var6 = qh1Var4;
                r0 = 0;
                pw8.m8565b(String.valueOf(num4.intValue() + 1), null, jo7.m5801h(4287466893L), qu4.m8959o(15), null, null, cp4.m1997D(k93Var5), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
                k93 k93Var117 = k93Var;
                k93Var117.m6090p(true);
                k93Var117.m6090p(false);
                k93Var3 = k93Var117;
            } else {
                qh1Var5 = qh1Var2;
                ob5Var5 = ob5Var4;
                lb5Var3 = lb5Var2;
                r0 = 0;
                w73Var6 = w73Var5;
                qh1Var6 = qh1Var4;
                qh1Var7 = qh1Var3;
                qh1Var8 = qh1Var;
                z4 = true;
                k93Var5.m6065c0(1450107708);
                k93Var5.m6090p(false);
                k93Var3 = k93Var5;
            }
            ob5 ob5VarM11969p8 = C0863x8.m11969p(e72.m2814h(ob8.m7970n(lb5Var3, 48.0f), ot7.m8136b(8.0f)), jo7.m5801h(4280887593L), e65.f7205r);
            s15 s15VarM9036c16 = qz0.m9036c(mx0Var, r0);
            int iHashCode1111 = Long.hashCode(k93Var3.f17470T);
            n16 n16VarM6082l1111 = k93Var3.m6082l();
            ob5 ob5VarM11941P1111 = C0863x8.m11941P(k93Var3, ob5VarM11969p8);
            k93Var3.m6071f0();
            w73Var7 = w73Var6;
            if (k93Var3.f17469S) {
                k93Var3.m6080k(w73Var7);
            } else {
                k93Var3.m6089o0();
            }
            qh1Var9 = qh1Var8;
            tt4.m10372G(qh1Var9, k93Var3, s15VarM9036c16);
            qh1 qh1Var112 = qh1Var5;
            tt4.m10372G(qh1Var112, k93Var3, n16VarM6082l1111);
            qh1Var10 = qh1Var7;
            ml1.m7232t(iHashCode1111, k93Var3, qh1Var10, k93Var3);
            qh1Var11 = qh1Var6;
            tt4.m10372G(qh1Var11, k93Var3, ob5VarM11941P1111);
            lq3.m6935a(fy5.m3834w(), null, ob8.m7970n(lb5Var3, 24.0f), jo7.m5801h(4287466893L), k93Var3, 3504, 0);
            if (nl8.m7654p0(j39Var.f15655e)) {
                k93Var3.m6065c0(-1070945763);
                qh1Var12 = qh1Var9;
                qh1Var13 = qh1Var10;
                qh1Var14 = qh1Var11;
                w73Var8 = w73Var7;
                l14.m6457d(j39Var.f15655e, null, ob8.m7960d(lb5Var3, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var, 12583344, 0, 8056);
                k93 k93Var118 = k93Var;
                k93Var118.m6090p(r0);
                k93Var4 = k93Var118;
            } else {
                w73Var8 = w73Var7;
                qh1Var12 = qh1Var9;
                qh1Var13 = qh1Var10;
                qh1Var14 = qh1Var11;
                k93Var3.m6065c0(-1070711806);
                k93Var3.m6090p(r0);
                k93Var4 = k93Var3;
            }
            tt4.m10380f((i8 >> 6) & 14, k93Var4, uz0.f36301a.mo10593a(lb5Var3), z);
            k93Var4.m6090p(z4);
            if4 if4Var8 = new if4(1.0f, z4);
            xc1 xc1VarM11457a8 = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var4, r0);
            int iHashCode1112 = Long.hashCode(k93Var4.f17470T);
            n16 n16VarM6082l1112 = k93Var4.m6082l();
            ob5 ob5VarM11941P1112 = C0863x8.m11941P(k93Var4, if4Var8);
            k93Var4.m6071f0();
            if (k93Var4.f17469S) {
                k93Var4.m6080k(w73Var8);
            } else {
                k93Var4.m6089o0();
            }
            tt4.m10372G(qh1Var12, k93Var4, xc1VarM11457a8);
            tt4.m10372G(qh1Var112, k93Var4, n16VarM6082l1112);
            ml1.m7232t(iHashCode1112, k93Var4, qh1Var13, k93Var4);
            tt4.m10372G(qh1Var14, k93Var4, ob5VarM11941P1112);
            j39Var2 = j39Var;
            pw8.m8565b(j39Var2.f15653c, null, bc1.f2451e, qu4.m8959o(16), null, p13.f26602n, cp4.m1997D(k93Var4), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var, 1597824, 24960, 241450);
            str2 = j39Var2.f15654d;
            if (nl8.m7654p0(str2)) {
                str3 = str;
            } else {
                str3 = str2;
            }
            pw8.m8565b(str3, null, jo7.m5801h(4288124823L), qu4.m8959o(13), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var, 24960, 24960, 241514);
            k93 k93Var119 = k93Var;
            k93Var119.m6090p(z4);
            k93Var119.m6090p(z4);
            num3 = num4;
            w73Var3 = w73Var17;
            ob5Var3 = ob5Var5;
            k93Var2 = k93Var119;
        } else {
            k93Var5.m6056W();
            num3 = num2;
            ob5Var3 = ob5Var2;
            w73Var3 = w73Var2;
            k93Var2 = k93Var5;
        }
        hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new z50(j39Var2, str, z, num3, ob5Var3, w73Var3, i, i2);
        }
    }

    /* JADX INFO: renamed from: l */
    public static final float m4888l(ArrayList arrayList, long j) {
        float fM5780C = jo7.m5780C(j);
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            bf2.m1136e();
            return 0.0f;
        }
        float fFloatValue = ((Number) it.next()).floatValue();
        float fMax = (Math.max(fFloatValue, fM5780C) + 0.05f) / (Math.min(fFloatValue, fM5780C) + 0.05f);
        while (it.hasNext()) {
            float fFloatValue2 = ((Number) it.next()).floatValue();
            fMax = Math.min(fMax, (Math.max(fFloatValue2, fM5780C) + 0.05f) / (Math.min(fFloatValue2, fM5780C) + 0.05f));
        }
        return fMax;
    }
}
