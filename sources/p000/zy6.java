package p000;

import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zy6 {

    /* JADX INFO: renamed from: a */
    public static final long f44099a = jo7.m5801h(4287466893L);

    /* JADX INFO: renamed from: b */
    public static final long f44100b = jo7.m5801h(4294960731L);

    /* JADX INFO: renamed from: c */
    public static final long f44101c = jo7.m5801h(4294946998L);

    /* JADX INFO: renamed from: d */
    public static final List f44102d = zl5.m13005E(qz6.f29607j, qz6.f29608k, qz6.f29609l);

    /* JADX INFO: renamed from: e */
    public static final mt7 f44103e = ot7.m8136b(24.0f);

    /* JADX INFO: renamed from: f */
    public static final List f44104f = zl5.m13004D(new pe8(jo7.m5801h(4291480271L), 4477658893540330045L, 0.95f, 0.47f, 0.035f));

    /* JADX INFO: renamed from: g */
    public static final List f44105g = zl5.m13004D(new pe8(jo7.m5801h(4291409755L), 4539628425455819817L, 0.95f, 0.55f, 0.11f));

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX INFO: renamed from: a */
    public static final void m13160a(qz6 qz6Var, xe9 xe9Var, boolean z, boolean z2, w73 w73Var, k93 k93Var, int i) {
        k93 k93Var2;
        String strM5641b;
        long j;
        ?? r3;
        k93 k93Var3;
        k93 k93Var4;
        boolean z3 = z;
        k93 k93Var5 = k93Var;
        k93Var5.m6067d0(-2056295142);
        int i2 = i | (k93Var5.m6066d(qz6Var.ordinal()) ? 4 : 2) | (k93Var5.m6070f(xe9Var) ? 32 : 16) | (k93Var5.m6072g(z3) ? 256 : 128) | (k93Var5.m6072g(z2) ? 2048 : 1024) | (k93Var5.m6074h(w73Var) ? 16384 : 8192);
        if (k93Var5.m6053T(i2 & 1, (i2 & 9363) != 9362)) {
            rz6 rz6VarM6124M = ka5.m6124M(qz6Var, xe9Var);
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM8834C = qp4.m8834C(ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 88.0f, 0.0f, 2), 0.985f, z2 && rz6VarM6124M != null, null, new tr7(3), w73Var, 4);
            boolean z4 = (i2 & 896) == 256;
            Object objM6051Q = k93Var5.m6051Q();
            Object obj = ti1.f33974a;
            if (z4 || objM6051Q == obj) {
                objM6051Q = new h20((byte) 29, z3);
                k93Var5.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2744b = e38.m2744b(ob5VarM8834C, true, (y73) objM6051Q);
            boolean zM6074h = k93Var5.m6074h(rz6VarM6124M);
            Object objM6051Q2 = k93Var5.m6051Q();
            if (zM6074h || objM6051Q2 == obj) {
                objM6051Q2 = new oy4(rz6VarM6124M, (byte) 29);
                k93Var5.m6083l0(objM6051Q2);
            }
            ob5 ob5VarM7530Q = ni0.m7530Q(z14.m12788B(ob5VarM2744b, (y73) objM6051Q2), 14.0f, 18.0f);
            lx0 lx0Var = fv7.f10115t;
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, lx0Var, k93Var5, 48);
            int iHashCode = Long.hashCode(k93Var5.f17470T);
            n16 n16VarM6082l = k93Var5.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var5, ob5VarM7530Q);
            ni1.f23866d.getClass();
            k93Var5.m6071f0();
            boolean z5 = k93Var5.f17469S;
            w73 w73Var2 = te4.f33812a0;
            if (z5) {
                k93Var5.m6080k(w73Var2);
            } else {
                k93Var5.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var5, cu7VarM628a);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var5, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var5, numValueOf);
            tt4.m10369D(k93Var5);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var5, ob5VarM11941P);
            if (1.15f <= 0.0d) {
                qy3.m9032a("invalid weight; must be greater than zero");
            }
            if4 if4Var = new if4(1.15f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.15f, true);
            C0890xz c0890xz = r00.f29642c;
            xc1 xc1VarM11457a = wc1.m11457a(c0890xz, fv7.f10117v, k93Var5, 0);
            int iHashCode2 = Long.hashCode(k93Var5.f17470T);
            n16 n16VarM6082l2 = k93Var5.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var5, if4Var);
            k93Var5.m6071f0();
            if (k93Var5.f17469S) {
                k93Var5.m6080k(w73Var2);
            } else {
                k93Var5.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var5, xc1VarM11457a);
            tt4.m10372G(qh1Var2, k93Var5, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var5, qh1Var3, k93Var5);
            tt4.m10372G(qh1Var4, k93Var5, ob5VarM11941P2);
            hz0.m4759Q(null, new C0964zz(5.0f, true, new fr2((byte) 3)), new C0964zz(3.0f, true, new fr2((byte) 3)), lx0Var, 0, 0, e72.m2831y(1413750937, new vy6(qz6Var, rz6VarM6124M, (byte) 0), k93Var5), k93Var5, 1576368, 49);
            xo4.m12268c(k93Var5, ob8.m7964h(lb5Var, 5.0f));
            int iOrdinal = qz6Var.ordinal();
            if (iOrdinal == 0) {
                strM5641b = jd4.m5641b(mc4.f21863r8, new Object[0]);
            } else if (iOrdinal == 1) {
                strM5641b = jd4.m5641b(mc4.f21871s0, new Object[0]);
            } else {
                if (iOrdinal != 2) {
                    fr2.m3615n();
                    return;
                }
                strM5641b = jd4.m5641b(mc4.f21830p7, new Object[0]);
            }
            q03 q03VarM1997D = cp4.m1997D(k93Var5);
            long jM8958n = qu4.m8958n(10.5d);
            long jM8959o = qu4.m8959o(16);
            long j2 = f44099a;
            pw8.m8565b(strM5641b, null, j2, jM8958n, null, null, q03VarM1997D, 0L, null, null, jM8959o, 0, false, 0, 0, null, null, k93Var, 24960, 48, 259946);
            ov6.m8195w(k93Var, true, lb5Var, 8.0f, k93Var);
            if (1.0f <= 0.0d) {
                qy3.m9032a("invalid weight; must be greater than zero");
            }
            if4 if4Var2 = new if4(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            kx0 kx0Var = fv7.f10119x;
            xc1 xc1VarM11457a2 = wc1.m11457a(c0890xz, kx0Var, k93Var, 48);
            int iHashCode3 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l3 = k93Var.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, if4Var2);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(w73Var2);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, xc1VarM11457a2);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P3);
            if (rz6VarM6124M == null) {
                k93Var.m6065c0(-548605660);
                pw8.m8565b(ec4.m2880a((dl8) gj8.f11266h.getValue(), new Object[0], k93Var), null, j2, qu4.m8959o(12), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
                k93 k93Var6 = k93Var;
                k93Var6.m6090p(false);
                k93Var4 = k93Var6;
            } else {
                k93Var.m6065c0(-548435687);
                C0624qt c0624qt = new C0624qt();
                String str = rz6VarM6124M.f31353b;
                if (str == null) {
                    str = rz6VarM6124M.f31352a;
                }
                c0624qt.m8930b(str);
                qz6 qz6Var2 = qz6.f29609l;
                if (qz6Var != qz6Var2) {
                    j = j2;
                    int iM8932d = c0624qt.m8932d(new ff8(j, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534));
                    try {
                        c0624qt.m8930b(" " + rz6VarM6124M.f31354c);
                        c0624qt.m8931c(iM8932d);
                    } catch (Throwable th) {
                        c0624qt.m8931c(iM8932d);
                        throw th;
                    }
                } else {
                    j = j2;
                }
                pw8.m8566c(c0624qt.m8933e(), null, bc1.f2451e, qu4.m8959o(14), null, cp4.m1997D(k93Var), 0L, new ir8(6), qu4.m8959o(20), 0, false, 0, 0, null, null, null, k93Var, 24960, 48, 521066);
                k93 k93Var7 = k93Var;
                if (qz6Var == qz6Var2) {
                    tc5.m10179v(k93Var7, -548029432, lb5Var, 5.0f, k93Var7);
                    pw8.m8565b(rz6VarM6124M.f31354c, null, j, qu4.m8959o(11), null, null, cp4.m1997D(k93Var7), 0L, null, null, qu4.m8959o(16), 0, false, 0, 0, null, null, k93Var, 24960, 48, 259946);
                    k93 k93Var8 = k93Var;
                    r3 = 0;
                    k93Var8.m6090p(false);
                    k93Var3 = k93Var8;
                } else {
                    r3 = 0;
                    k93Var7.m6065c0(-547830505);
                    k93Var7.m6090p(false);
                    k93Var3 = k93Var7;
                }
                String str2 = rz6VarM6124M.f31355d;
                if (str2 == null) {
                    k93Var3.m6065c0(-547768227);
                    k93Var3.m6090p(r3);
                } else {
                    k93Var3.m6065c0(-547768226);
                    xo4.m12268c(k93Var3, ob8.m7964h(lb5Var, 5.0f));
                    hz0.m4759Q(null, new C0964zz(5.0f, true, new C0161e9(kx0Var, (byte) 2)), null, null, 0, 0, e72.m2831y(-2039996468, new wy6(str2, rz6VarM6124M, r3), k93Var3), k93Var3, 1572912, 61);
                    k93Var3.m6090p(r3);
                }
                k93Var3.m6090p(r3);
                k93Var4 = k93Var3;
            }
            ov6.m8195w(k93Var4, true, lb5Var, 12.0f, k93Var4);
            z3 = z;
            m13161b(((i2 >> 6) & 14) | 48, k93Var4, ob8.m7970n(lb5Var, 20.0f), z3);
            k93Var4.m6090p(true);
            k93Var2 = k93Var4;
        } else {
            k93Var5.m6056W();
            k93Var2 = k93Var5;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new os1(qz6Var, xe9Var, z3, z2, w73Var, i, (byte) 5);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m13161b(int i, k93 k93Var, ob5 ob5Var, boolean z) {
        k93Var.m6067d0(310225650);
        int i2 = i | (k93Var.m6072g(z) ? 4 : 2);
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            jg8 jg8VarM8873b = AbstractC0622qr.m8873b(z ? 1.0f : 0.0f, x11.m11780Q(180, 0, null, 6), "giftPlanSelection", k93Var, 3120, 20);
            boolean zM6070f = ((i2 & 14) == 4) | k93Var.m6070f(jg8VarM8873b);
            Object objM6051Q = k93Var.m6051Q();
            if (zM6070f || objM6051Q == ti1.f33974a) {
                objM6051Q = new de1(z, jg8VarM8873b, (byte) 3);
                k93Var.m6083l0(objM6051Q);
            }
            z14.m12803a(ob5Var, (y73) objM6051Q, k93Var, 6);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0504nk(z, ob5Var, i, (byte) 5);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m13162c(String str, w73 w73Var, k93 k93Var, int i) {
        int i2;
        byte b;
        String strM2880a;
        w73 w73Var2 = w73Var;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(915066780);
        if ((i & 6) == 0) {
            i2 = i | (k93Var2.m6070f(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var2.m6074h(w73Var2) ? 32 : 16;
        }
        int i3 = i2;
        if (k93Var2.m6053T(i3 & 1, (i3 & 19) != 18)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7529P = ni0.m7529P(ob8.m7962f(lb5Var, 1.0f), 24.0f);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10118w, k93Var2, 48);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7529P);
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
            String strM2880a2 = ec4.m2880a((dl8) tj8.f34125b.getValue(), new Object[0], k93Var2);
            long j = bc1.f2451e;
            pw8.m8565b(strM2880a2, null, j, qu4.m8959o(14), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(22), 0, false, 0, 0, null, null, k93Var, 24960, 48, 259946);
            xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 10.0f));
            if (str == null) {
                k93Var.m6065c0(1928608694);
                strM2880a = ec4.m2880a((dl8) gj8.f11252a.getValue(), new Object[0], k93Var);
                k93Var.m6090p(false);
            } else {
                k93Var.m6065c0(1928608415);
                k93Var.m6090p(false);
                strM2880a = str;
            }
            q03 q03VarM1997D = cp4.m1997D(k93Var);
            long jM8959o = qu4.m8959o(12);
            long jM8959o2 = qu4.m8959o(19);
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new mu6((byte) 26);
                k93Var.m6083l0(objM6051Q);
            }
            pw8.m8565b(strM2880a, e38.m2744b(lb5Var, false, (y73) objM6051Q), f44099a, jM8959o, null, null, q03VarM1997D, 0L, null, new ir8(3), jM8959o2, 0, false, 0, 0, null, null, k93Var, 24960, 48, 258920);
            k93Var2 = k93Var;
            b = 2;
            w73Var2 = w73Var;
            qp4.m8843b(w73Var2, C0863x8.m11969p(ob8.m7966j(ov6.m8180h(lb5Var, 16.0f, k93Var2, lb5Var, 1.0f), 48.0f, 0.0f, 2), bc1.m1005c(0.06f, j), ot7.f26218a), false, null, null, j15.f15519n, k93Var2, ((i3 >> 3) & 14) | 196608, 28);
            k93Var2.m6090p(true);
        } else {
            b = 2;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new f20(str, w73Var2, i, b);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m13163d(int i, k93 k93Var) {
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(1857002925);
        if (k93Var2.m6053T(i & 1, i != 0)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7529P = ni0.m7529P(lb5Var, 24.0f);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10118w, k93Var2, 48);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7529P);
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
            ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 24.0f);
            Object objM6051Q = k93Var2.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new yy6((byte) 0);
                k93Var2.m6083l0(objM6051Q);
            }
            la7.m6675a(e38.m2744b(ob5VarM7970n, false, (y73) objM6051Q), f44100b, 2.0f, 0L, 0, 0.0f, k93Var2, 432, 56);
            xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 14.0f));
            pw8.m8565b(ec4.m2880a((dl8) gk8.f11388c.getValue(), new Object[0], k93Var2), null, f44099a, qu4.m8959o(14), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(22), 0, false, 0, 0, null, null, k93Var, 24960, 48, 259946);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ff6(i, (byte) 13);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m13164e(jz6 jz6Var, ob5 ob5Var, k93 k93Var, int i) {
        String str;
        k93Var.m6067d0(474959076);
        int i2 = i | (k93Var.m6070f(jz6Var) ? 4 : 2);
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob5Var, ot7.f26218a), jo7.m5801h(4280427042L), e65.f7205r);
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
            String str2 = null;
            String str3 = jz6Var != null ? jz6Var.f17055c : null;
            lb5 lb5Var = lb5.f19503i;
            if (str3 == null || nl8.m7654p0(str3)) {
                k93Var.m6065c0(-279221413);
                String str4 = null;
                pr3 pr3VarM9670q = s85.m9670q();
                if (jz6Var != null) {
                    str4 = jz6Var.f17054b;
                }
                lq3.m6935a(pr3VarM9670q, str4, ob8.m7970n(lb5Var, 28.0f), f44099a, k93Var, 3456, 0);
                k93Var.m6090p(false);
            } else {
                k93Var.m6065c0(-279226046);
                if (jz6Var != null) {
                    str2 = jz6Var.f17055c;
                    str = jz6Var.f17054b;
                } else {
                    str = null;
                }
                l14.m6457d(str2, str, ob8.m7960d(lb5Var, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var, 12583296, 0, 8056);
                k93Var.m6090p(false);
            }
            k93Var.m6090p(true);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new iw3(jz6Var, ob5Var, i, (byte) 19);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0539  */
    /* JADX WARN: Code duplicated, block: B:102:0x053d  */
    /* JADX WARN: Code duplicated, block: B:108:0x05f2  */
    /* JADX WARN: Code duplicated, block: B:111:0x061f  */
    /* JADX WARN: Code duplicated, block: B:114:0x06a7  */
    /* JADX WARN: Code duplicated, block: B:116:0x0723  */
    /* JADX WARN: Code duplicated, block: B:119:0x075e  */
    /* JADX WARN: Code duplicated, block: B:121:0x0764  */
    /* JADX WARN: Code duplicated, block: B:128:0x0788  */
    /* JADX WARN: Code duplicated, block: B:130:0x078b  */
    /* JADX WARN: Code duplicated, block: B:131:0x0796  */
    /* JADX WARN: Code duplicated, block: B:133:0x07b8  */
    /* JADX WARN: Code duplicated, block: B:137:0x07fb  */
    /* JADX WARN: Code duplicated, block: B:139:0x07ff  */
    /* JADX WARN: Code duplicated, block: B:142:0x0815  */
    /* JADX WARN: Code duplicated, block: B:147:0x0822  */
    /* JADX WARN: Instruction removed from duplicated block: B:114:0x06a7, please report this as an issue */
    /* JADX INFO: renamed from: f */
    public static final void m13165f(az6 az6Var, w73 w73Var, y73 y73Var, y73 y73Var2, w73 w73Var2, w73 w73Var3, ob5 ob5Var, k93 k93Var, int i) {
        az6 az6Var2;
        Object obj;
        int i2;
        C0769up c0769up;
        boolean z;
        C0769up c0769up2;
        dc4 dc4Var;
        long j;
        boolean z2;
        Object objM6051Q;
        C0769up c0769up3;
        vv8 vv8Var;
        int i3;
        String str;
        String str2;
        Object objM6051Q2;
        boolean z3;
        int i4;
        boolean z4;
        vv8 vv8Var2;
        boolean z5;
        Object c0533oc;
        float f;
        k93 k93Var2 = k93Var;
        lx0 lx0Var = fv7.f10115t;
        qh1 qh1Var = fv7.f10073D;
        qh1 qh1Var2 = fv7.f10076G;
        qh1 qh1Var3 = fv7.f10074E;
        qh1 qh1Var4 = fv7.f10075F;
        kx0 kx0Var = fv7.f10117v;
        C0890xz c0890xz = r00.f29642c;
        az6Var.getClass();
        jz6 jz6Var = az6Var.f1879a;
        wz6 wz6Var = az6Var.f1881c;
        w73Var.getClass();
        y73Var.getClass();
        y73Var2.getClass();
        w73Var2.getClass();
        w73Var3.getClass();
        k93Var2.m6067d0(308710419);
        int i5 = i | (k93Var2.m6070f(az6Var) ? 4 : 2) | (k93Var2.m6074h(w73Var) ? 32 : 16) | (k93Var2.m6074h(y73Var) ? 256 : 128) | (k93Var2.m6074h(y73Var2) ? 2048 : 1024) | (k93Var2.m6074h(w73Var2) ? 16384 : 8192) | (k93Var2.m6074h(w73Var3) ? 131072 : 65536) | 1572864;
        if (k93Var2.m6053T(i5 & 1, (i5 & 599187) != 599186)) {
            xe9 xe9Var = wz6Var.f39479b;
            boolean zM6068e = k93Var2.m6068e(az6Var.f1882d);
            Object objM6051Q3 = k93Var2.m6051Q();
            C0769up c0769up4 = ti1.f33974a;
            if (zM6068e || objM6051Q3 == c0769up4) {
                objM6051Q3 = new vv8(az6Var.f1880b);
                k93Var2.m6083l0(objM6051Q3);
            }
            vv8 vv8Var3 = (vv8) objM6051Q3;
            ef5 ef5VarM4851u = i15.m4851u(y73Var2, k93Var2);
            kz2 kz2Var = (kz2) k93Var2.m6078j(oj1.f25526i);
            qe8 qe8Var = (qe8) k93Var2.m6078j(oj1.f25534q);
            boolean zM6070f = k93Var2.m6070f(vv8Var3) | k93Var2.m6070f(ef5VarM4851u);
            Object objM6051Q4 = k93Var2.m6051Q();
            if (zM6070f || objM6051Q4 == c0769up4) {
                objM6051Q4 = new am2(vv8Var3, ef5VarM4851u, null, (byte) 2);
                k93Var2.m6083l0(objM6051Q4);
            }
            ni0.m7556k((m83) objM6051Q4, k93Var2, vv8Var3);
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM5965v = k15.m5965v(ob8.m7960d(lb5Var, 1.0f), jo7.m5801h(4279045389L), f44104f, null, 12);
            boolean zM6074h = k93Var2.m6074h(kz2Var) | k93Var2.m6070f(qe8Var);
            Object objM6051Q5 = k93Var2.m6051Q();
            if (zM6074h || objM6051Q5 == c0769up4) {
                objM6051Q5 = new dm2(kz2Var, qe8Var, (byte) 1);
                k93Var2.m6083l0(objM6051Q5);
            }
            ob5 ob5VarM1244b = bp8.m1244b(ob5VarM5965v, kz2Var, qe8Var, (PointerInputEventHandler) objM6051Q5);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM1244b);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z6 = k93Var2.f17469S;
            dc4 dc4Var2 = te4.f33812a0;
            if (z6) {
                k93Var2.m6080k(dc4Var2);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var4, k93Var2, s15VarM9036c);
            tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l);
            ml1.m7232t(iHashCode, k93Var2, qh1Var2, k93Var2);
            tt4.m10372G(qh1Var, k93Var2, ob5VarM11941P);
            ob5 ob5VarM5463s = j15.m5463s(j15.m5437E(ob8.m7960d(lb5Var, 1.0f)));
            xc1 xc1VarM11457a = wc1.m11457a(c0890xz, kx0Var, k93Var2, 0);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM5463s);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var2);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var4, k93Var2, xc1VarM11457a);
            tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var2, qh1Var2, k93Var2);
            ob5 ob5VarM7532S = ni0.m7532S(ld0.m6747Q(ob8.m7962f(tc5.m10164g(k93Var2, ob5VarM11941P2, qh1Var, 1.0f, true), 1.0f), ld0.m6740H(k93Var2), false, 14), 24.0f, 20.0f, 24.0f, 20.0f);
            xc1 xc1VarM11457a2 = wc1.m11457a(c0890xz, kx0Var, k93Var2, 0);
            int iHashCode3 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l3 = k93Var2.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, ob5VarM7532S);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var2);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var4, k93Var2, xc1VarM11457a2);
            tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var2, qh1Var2, k93Var2);
            tt4.m10372G(qh1Var, k93Var2, ob5VarM11941P3);
            ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 48.0f);
            long j2 = bc1.f2451e;
            long jM1005c = bc1.m1005c(0.025f, j2);
            mt7 mt7Var = ot7.f26218a;
            C0890xz c0890xz2 = c0890xz;
            kx0 kx0Var2 = kx0Var;
            qp4.m8843b(w73Var, kg3.m6292o(C0863x8.m11969p(ob5VarM7970n, jM1005c, mt7Var), 0.7f, bc1.m1005c(0.1f, j2), mt7Var), false, null, null, j15.f15518m, k93Var, ((i5 >> 3) & 14) | 196608, 28);
            xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 36.0f));
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, lx0Var, k93Var, 48);
            int iHashCode4 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l4 = k93Var.m6082l();
            ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var, lb5Var);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var2);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var4, k93Var, cu7VarM628a);
            tt4.m10372G(qh1Var3, k93Var, n16VarM6082l4);
            ml1.m7232t(iHashCode4, k93Var, qh1Var2, k93Var);
            tt4.m10372G(qh1Var, k93Var, ob5VarM11941P4);
            m13164e(jz6Var, ob8.m7970n(lb5Var, 48.0f), k93Var, 48);
            xo4.m12268c(k93Var, ob8.m7974r(lb5Var, 16.0f));
            String strM2880a = ec4.m2880a((dl8) bk8.f2867i.getValue(), new Object[0], k93Var);
            q03 q03VarM1996C = cp4.m1996C(k93Var);
            long jM8959o = qu4.m8959o(20);
            long jM8959o2 = qu4.m8959o(29);
            if4 if4Var = new if4(1.0f, true);
            Object objM6051Q6 = k93Var.m6051Q();
            if (objM6051Q6 == c0769up4) {
                objM6051Q6 = new mu6((byte) 25);
                k93Var.m6083l0(objM6051Q6);
            }
            C0769up c0769up5 = c0769up4;
            pw8.m8565b(strM2880a, e38.m2744b(if4Var, false, (y73) objM6051Q6), j2, jM8959o, null, null, q03VarM1996C, 0L, null, null, jM8959o2, 0, false, 0, 0, null, null, k93Var, 24960, 48, 259944);
            ov6.m8170A(k93Var, true, lb5Var, 32.0f, k93Var);
            pw8.m8565b(ec4.m2880a((dl8) bk8.f2813E.getValue(), new Object[0], k93Var), null, f44099a, qu4.m8959o(14), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(22), 0, false, 0, 0, null, null, k93Var, 24960, 48, 259946);
            ob5 ob5VarM7966j = ob8.m7966j(ov6.m8180h(lb5Var, 16.0f, k93Var, lb5Var, 1.0f), 264.0f, 0.0f, 2);
            mt7 mt7Var2 = f44103e;
            ob5 ob5VarM6292o = kg3.m6292o(k15.m5965v(e72.m2814h(ob5VarM7966j, mt7Var2), jo7.m5801h(4279242768L), f44105g, null, 12), 0.6f, bc1.m1005c(0.055f, j2), mt7Var2);
            s15 s15VarM9036c2 = qz0.m9036c(fv7.f10109n, false);
            int iHashCode5 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l5 = k93Var.m6082l();
            ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var, ob5VarM6292o);
            k93Var.m6071f0();
            dc4 dc4Var3 = dc4Var2;
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var3);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var4, k93Var, s15VarM9036c2);
            tt4.m10372G(qh1Var3, k93Var, n16VarM6082l5);
            ml1.m7232t(iHashCode5, k93Var, qh1Var2, k93Var);
            tt4.m10372G(qh1Var, k93Var, ob5VarM11941P5);
            if (wz6Var.f39478a) {
                k93Var.m6065c0(1001137839);
                m13163d(0, k93Var);
                k93Var.m6090p(false);
                i2 = i5;
            } else {
                if (xe9Var == null) {
                    k93Var.m6065c0(1001139905);
                    m13162c(wz6Var.f39482e, w73Var3, k93Var, (i5 >> 12) & 112);
                    k93Var.m6090p(false);
                    i2 = i5;
                } else {
                    int i6 = i5;
                    k93Var.m6065c0(1001142495);
                    ob5 ob5VarM4228G = gp4.m4228G(ob8.m7962f(lb5Var, 1.0f));
                    kx0 kx0Var3 = kx0Var2;
                    C0890xz c0890xz3 = c0890xz2;
                    xc1 xc1VarM11457a3 = wc1.m11457a(c0890xz3, kx0Var3, k93Var, 0);
                    int iHashCode6 = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l6 = k93Var.m6082l();
                    ob5 ob5VarM11941P6 = C0863x8.m11941P(k93Var, ob5VarM4228G);
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
                        dc4Var3 = dc4Var3;
                        k93Var.m6080k(dc4Var3);
                    } else {
                        dc4Var3 = dc4Var3;
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(qh1Var4, k93Var, xc1VarM11457a3);
                    tt4.m10372G(qh1Var3, k93Var, n16VarM6082l6);
                    ml1.m7232t(iHashCode6, k93Var, qh1Var2, k93Var);
                    tt4.m10372G(qh1Var, k93Var, ob5VarM11941P6);
                    k93Var.m6065c0(-308273585);
                    Iterator it = f44102d.iterator();
                    while (it.hasNext()) {
                        qz6 qz6Var = (qz6) it.next();
                        boolean z7 = wz6Var.f39480c == qz6Var;
                        boolean z8 = !wz6Var.f39481d;
                        kx0 kx0Var4 = kx0Var3;
                        C0890xz c0890xz4 = c0890xz3;
                        boolean zM6066d = ((i6 & 896) == 256) | k93Var.m6066d(qz6Var.ordinal());
                        Object objM6051Q7 = k93Var.m6051Q();
                        if (zM6066d) {
                            c0769up2 = c0769up5;
                        } else {
                            c0769up2 = c0769up5;
                            if (objM6051Q7 != c0769up2) {
                            }
                            C0769up c0769up6 = c0769up2;
                            m13160a(qz6Var, xe9Var, z7, z8, (w73) objM6051Q7, k93Var, 0);
                            it = it;
                            kx0Var3 = kx0Var4;
                            c0890xz3 = c0890xz4;
                            i6 = i6;
                            c0769up5 = c0769up6;
                        }
                        objM6051Q7 = new xy6(y73Var, qz6Var, (byte) 0);
                        k93Var.m6083l0(objM6051Q7);
                        C0769up c0769up7 = c0769up2;
                        m13160a(qz6Var, xe9Var, z7, z8, (w73) objM6051Q7, k93Var, 0);
                        it = it;
                        kx0Var3 = kx0Var4;
                        c0890xz3 = c0890xz4;
                        i6 = i6;
                        c0769up5 = c0769up7;
                    }
                    i2 = i6;
                    kx0Var2 = kx0Var3;
                    c0890xz2 = c0890xz3;
                    c0769up = c0769up5;
                    z = true;
                    ov6.m8196x(k93Var, false, true, false);
                }
                ov6.m8170A(k93Var, z, lb5Var, 24.0f, k93Var);
                ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
                cu7 cu7VarM628a2 = au7.m628a(r00.f29645f, lx0Var, k93Var, 54);
                int iHashCode7 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l7 = k93Var.m6082l();
                ob5 ob5VarM11941P7 = C0863x8.m11941P(k93Var, ob5VarM7962f);
                ni1.f23866d.getClass();
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(dc4Var3);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(qh1Var4, k93Var, cu7VarM628a2);
                tt4.m10372G(qh1Var3, k93Var, n16VarM6082l7);
                ml1.m7232t(iHashCode7, k93Var, qh1Var2, k93Var);
                tt4.m10372G(qh1Var, k93Var, ob5VarM11941P7);
                String strM2880a2 = ec4.m2880a((dl8) bk8.f2865h.getValue(), new Object[0], k93Var);
                long j3 = bc1.f2451e;
                dc4Var = dc4Var3;
                pw8.m8565b(strM2880a2, null, j3, qu4.m8959o(14), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(22), 0, false, 0, 0, null, null, k93Var, 24960, 48, 259946);
                String strM2880a3 = ec4.m2880a((dl8) kk8.f18142I.getValue(), new Object[0], k93Var);
                q03 q03VarM1997D = cp4.m1997D(k93Var);
                long jM8959o3 = qu4.m8959o(11);
                long jM8959o4 = qu4.m8959o(18);
                j = f44099a;
                pw8.m8565b(strM2880a3, null, j, jM8959o3, null, null, q03VarM1997D, 0L, null, null, jM8959o4, 0, false, 0, 0, null, null, k93Var, 24960, 48, 259946);
                ov6.m8170A(k93Var, true, lb5Var, 12.0f, k93Var);
                if (!wz6Var.f39481d || jz6Var == null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                ob5 ob5VarM7530Q = ni0.m7530Q(C0863x8.m11969p(ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 64.0f, 0.0f, 2), jo7.m5801h(4279769112L), ot7.m8136b(24.0f)), 18.0f, 20.0f);
                objM6051Q = k93Var.m6051Q();
                c0769up3 = c0769up;
                if (objM6051Q == c0769up3) {
                    objM6051Q = new mu6((byte) 27);
                    k93Var.m6083l0(objM6051Q);
                }
                gw0.m4312a(vv8Var3, e38.m2744b(ob5VarM7530Q, false, (y73) objM6051Q), z2, false, new xu2(new n15(1000)), new lx8(j3, qu4.m8959o(14), null, null, cp4.m1997D(k93Var), 0L, null, null, 0, 0, qu4.m8959o(22), null, 16646108), new u74(3, 0, 0, 126), null, new hu8(5, 1), new te8(j3), new rg2(vv8Var3, (byte) 17), null, k93Var, 102260736, 22152);
                k93Var2 = k93Var;
                if (vv8Var3.m11142b().f37527k.length() > 0) {
                    k93Var2.m6065c0(389271833);
                    vv8Var = vv8Var3;
                    pw8.m8565b(vv8Var3.m11142b().f37527k.length() + "/1000", ni0.m7533T(ob8.m7962f(lb5Var, 1.0f), 0.0f, 6.0f, 0.0f, 0.0f, 13), j, qu4.m8959o(10), null, null, cp4.m1997D(k93Var2), 0L, null, new ir8(6), qu4.m8959o(16), 0, false, 0, 0, null, null, k93Var, 25008, 48, 258920);
                    k93Var2 = k93Var;
                    i3 = 0;
                    k93Var2.m6090p(false);
                } else {
                    vv8Var = vv8Var3;
                    i3 = 0;
                    k93Var2.m6065c0(389525537);
                    k93Var2.m6090p(false);
                }
                k93Var2.m6090p(true);
                ob5 ob5VarM7532S2 = ni0.m7532S(ob8.m7962f(lb5Var, 1.0f), 24.0f, 8.0f, 24.0f, 24.0f);
                xc1 xc1VarM11457a4 = wc1.m11457a(c0890xz2, kx0Var2, k93Var2, i3);
                int iHashCode8 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l8 = k93Var2.m6082l();
                ob5 ob5VarM11941P8 = C0863x8.m11941P(k93Var2, ob5VarM7532S2);
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(dc4Var);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(qh1Var4, k93Var2, xc1VarM11457a4);
                tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l8);
                ml1.m7232t(iHashCode8, k93Var2, qh1Var2, k93Var2);
                tt4.m10372G(qh1Var, k93Var2, ob5VarM11941P8);
                str = wz6Var.f39482e;
                if (str != null || xe9Var == null || nl8.m7654p0(str)) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                if (str2 == null) {
                    k93Var2.m6065c0(1295662240);
                    z3 = false;
                    k93Var2.m6090p(false);
                } else {
                    k93Var2.m6065c0(1295662241);
                    q03 q03VarM1997D2 = cp4.m1997D(k93Var2);
                    long jM8959o5 = qu4.m8959o(12);
                    long jM8959o6 = qu4.m8959o(19);
                    ob5 ob5VarM7962f2 = ob8.m7962f(lb5Var, 1.0f);
                    objM6051Q2 = k93Var2.m6051Q();
                    if (objM6051Q2 == c0769up3) {
                        objM6051Q2 = new mu6((byte) 28);
                        k93Var2.m6083l0(objM6051Q2);
                    }
                    pw8.m8565b(str2, e38.m2744b(ob5VarM7962f2, false, (y73) objM6051Q2), f44101c, jM8959o5, null, null, q03VarM1997D2, 0L, null, null, jM8959o6, 0, false, 0, 0, null, null, k93Var, 24960, 48, 259944);
                    k93Var2 = k93Var;
                    z3 = false;
                    wv8.m11689h(lb5Var, 12.0f, k93Var2, false);
                }
                i4 = i2;
                if ((i4 & 7168) == 2048) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                vv8Var2 = vv8Var;
                boolean zM6070f2 = z4 | k93Var2.m6070f(vv8Var2) | k93Var2.m6070f(qe8Var);
                if ((57344 & i4) == 16384) {
                    z3 = true;
                }
                z5 = zM6070f2 | z3;
                Object objM6051Q8 = k93Var2.m6051Q();
                if (!z5 || objM6051Q8 == c0769up3) {
                    f = 0.0f;
                    c0533oc = new C0533oc(y73Var2, vv8Var2, qe8Var, w73Var2, (byte) 23);
                    k93Var2.m6083l0(c0533oc);
                } else {
                    c0533oc = objM6051Q8;
                    f = 0.0f;
                }
                az6Var2 = az6Var;
                qp4.m8843b((w73) c0533oc, ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 56.0f, f, 2), az6Var.m719b(), null, null, e72.m2831y(1577651124, new C0867xc(az6Var2, (byte) 21), k93Var2), k93Var2, 196656, 24);
                ov6.m8196x(k93Var2, true, true, true);
                obj = lb5Var;
            }
            c0769up = c0769up5;
            z = true;
            ov6.m8170A(k93Var, z, lb5Var, 24.0f, k93Var);
            ob5 ob5VarM7962f3 = ob8.m7962f(lb5Var, 1.0f);
            cu7 cu7VarM628a3 = au7.m628a(r00.f29645f, lx0Var, k93Var, 54);
            int iHashCode9 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l9 = k93Var.m6082l();
            ob5 ob5VarM11941P9 = C0863x8.m11941P(k93Var, ob5VarM7962f3);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var3);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var4, k93Var, cu7VarM628a3);
            tt4.m10372G(qh1Var3, k93Var, n16VarM6082l9);
            ml1.m7232t(iHashCode9, k93Var, qh1Var2, k93Var);
            tt4.m10372G(qh1Var, k93Var, ob5VarM11941P9);
            String strM2880a4 = ec4.m2880a((dl8) bk8.f2865h.getValue(), new Object[0], k93Var);
            long j4 = bc1.f2451e;
            dc4Var = dc4Var3;
            pw8.m8565b(strM2880a4, null, j4, qu4.m8959o(14), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(22), 0, false, 0, 0, null, null, k93Var, 24960, 48, 259946);
            String strM2880a5 = ec4.m2880a((dl8) kk8.f18142I.getValue(), new Object[0], k93Var);
            q03 q03VarM1997D3 = cp4.m1997D(k93Var);
            long jM8959o7 = qu4.m8959o(11);
            long jM8959o8 = qu4.m8959o(18);
            j = f44099a;
            pw8.m8565b(strM2880a5, null, j, jM8959o7, null, null, q03VarM1997D3, 0L, null, null, jM8959o8, 0, false, 0, 0, null, null, k93Var, 24960, 48, 259946);
            ov6.m8170A(k93Var, true, lb5Var, 12.0f, k93Var);
            if (wz6Var.f39481d) {
                z2 = false;
            } else {
                z2 = false;
            }
            ob5 ob5VarM7530Q2 = ni0.m7530Q(C0863x8.m11969p(ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 64.0f, 0.0f, 2), jo7.m5801h(4279769112L), ot7.m8136b(24.0f)), 18.0f, 20.0f);
            objM6051Q = k93Var.m6051Q();
            c0769up3 = c0769up;
            if (objM6051Q == c0769up3) {
                objM6051Q = new mu6((byte) 27);
                k93Var.m6083l0(objM6051Q);
            }
            gw0.m4312a(vv8Var3, e38.m2744b(ob5VarM7530Q2, false, (y73) objM6051Q), z2, false, new xu2(new n15(1000)), new lx8(j4, qu4.m8959o(14), null, null, cp4.m1997D(k93Var), 0L, null, null, 0, 0, qu4.m8959o(22), null, 16646108), new u74(3, 0, 0, 126), null, new hu8(5, 1), new te8(j4), new rg2(vv8Var3, (byte) 17), null, k93Var, 102260736, 22152);
            k93Var2 = k93Var;
            if (vv8Var3.m11142b().f37527k.length() > 0) {
                k93Var2.m6065c0(389271833);
                vv8Var = vv8Var3;
                pw8.m8565b(vv8Var3.m11142b().f37527k.length() + "/1000", ni0.m7533T(ob8.m7962f(lb5Var, 1.0f), 0.0f, 6.0f, 0.0f, 0.0f, 13), j, qu4.m8959o(10), null, null, cp4.m1997D(k93Var2), 0L, null, new ir8(6), qu4.m8959o(16), 0, false, 0, 0, null, null, k93Var, 25008, 48, 258920);
                k93Var2 = k93Var;
                i3 = 0;
                k93Var2.m6090p(false);
            } else {
                vv8Var = vv8Var3;
                i3 = 0;
                k93Var2.m6065c0(389525537);
                k93Var2.m6090p(false);
            }
            k93Var2.m6090p(true);
            ob5 ob5VarM7532S3 = ni0.m7532S(ob8.m7962f(lb5Var, 1.0f), 24.0f, 8.0f, 24.0f, 24.0f);
            xc1 xc1VarM11457a5 = wc1.m11457a(c0890xz2, kx0Var2, k93Var2, i3);
            int iHashCode10 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l10 = k93Var2.m6082l();
            ob5 ob5VarM11941P10 = C0863x8.m11941P(k93Var2, ob5VarM7532S3);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var4, k93Var2, xc1VarM11457a5);
            tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l10);
            ml1.m7232t(iHashCode10, k93Var2, qh1Var2, k93Var2);
            tt4.m10372G(qh1Var, k93Var2, ob5VarM11941P10);
            str = wz6Var.f39482e;
            if (str != null) {
                str2 = null;
            } else {
                str2 = null;
            }
            if (str2 == null) {
                k93Var2.m6065c0(1295662240);
                z3 = false;
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(1295662241);
                q03 q03VarM1997D4 = cp4.m1997D(k93Var2);
                long jM8959o9 = qu4.m8959o(12);
                long jM8959o10 = qu4.m8959o(19);
                ob5 ob5VarM7962f4 = ob8.m7962f(lb5Var, 1.0f);
                objM6051Q2 = k93Var2.m6051Q();
                if (objM6051Q2 == c0769up3) {
                    objM6051Q2 = new mu6((byte) 28);
                    k93Var2.m6083l0(objM6051Q2);
                }
                pw8.m8565b(str2, e38.m2744b(ob5VarM7962f4, false, (y73) objM6051Q2), f44101c, jM8959o9, null, null, q03VarM1997D4, 0L, null, null, jM8959o10, 0, false, 0, 0, null, null, k93Var, 24960, 48, 259944);
                k93Var2 = k93Var;
                z3 = false;
                wv8.m11689h(lb5Var, 12.0f, k93Var2, false);
            }
            i4 = i2;
            if ((i4 & 7168) == 2048) {
                z4 = true;
            } else {
                z4 = z3;
            }
            vv8Var2 = vv8Var;
            boolean zM6070f3 = z4 | k93Var2.m6070f(vv8Var2) | k93Var2.m6070f(qe8Var);
            if ((57344 & i4) == 16384) {
                z3 = true;
            }
            z5 = zM6070f3 | z3;
            Object objM6051Q9 = k93Var2.m6051Q();
            if (z5) {
                f = 0.0f;
                c0533oc = new C0533oc(y73Var2, vv8Var2, qe8Var, w73Var2, (byte) 23);
                k93Var2.m6083l0(c0533oc);
            } else {
                f = 0.0f;
                c0533oc = new C0533oc(y73Var2, vv8Var2, qe8Var, w73Var2, (byte) 23);
                k93Var2.m6083l0(c0533oc);
            }
            az6Var2 = az6Var;
            qp4.m8843b((w73) c0533oc, ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 56.0f, f, 2), az6Var.m719b(), null, null, e72.m2831y(1577651124, new C0867xc(az6Var2, (byte) 21), k93Var2), k93Var2, 196656, 24);
            ov6.m8196x(k93Var2, true, true, true);
            obj = lb5Var;
        } else {
            az6Var2 = az6Var;
            k93Var2.m6056W();
            obj = ob5Var;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new t11(az6Var2, w73Var, y73Var, y73Var2, w73Var2, w73Var3, obj, i, (byte) 2);
        }
    }
}
