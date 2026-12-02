package p000;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vz6 {

    /* JADX INFO: renamed from: a */
    public static final long f37850a = jo7.m5801h(4287335305L);

    /* JADX INFO: renamed from: b */
    public static final long f37851b = jo7.m5801h(4294946998L);

    /* JADX INFO: renamed from: c */
    public static final long f37852c = jo7.m5801h(4294960731L);

    /* JADX INFO: renamed from: d */
    public static final mt7 f37853d = ot7.m8136b(24.0f);

    /* JADX INFO: renamed from: e */
    public static final List f37854e = zl5.m13004D(new pe8(jo7.m5801h(4290224196L), 4528099210642283561L, 1.08f, 0.55f, 0.12f));

    /* JADX INFO: renamed from: f */
    public static final List f37855f = zl5.m13005E(qz6.f29609l, qz6.f29608k, qz6.f29607j);

    /* JADX INFO: renamed from: g */
    public static final float f37856g = 264.0f;

    /* JADX INFO: renamed from: a */
    public static final void m11213a(int i, w73 w73Var, k93 k93Var, ob5 ob5Var, String str, boolean z, boolean z2) {
        int i2;
        k93Var.m6067d0(-772825758);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6072g(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6070f(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6072g(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6074h(w73Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var.m6070f(ob5Var) ? 16384 : 8192;
        }
        byte b = 1;
        if (k93Var.m6053T(i2 & 1, (i2 & 9363) != 9362)) {
            int i3 = i2 >> 9;
            qp4.m8843b(w73Var, ob5Var, z2, null, null, e72.m2831y(653963660, new vn5(z2, z, str, b), k93Var), k93Var, (i3 & 14) | 196608 | (i3 & 112) | (i2 & 896), 24);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new yn5(i, w73Var, ob5Var, str, z, z2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m11214b(qz6 qz6Var, xe9 xe9Var, boolean z, boolean z2, w73 w73Var, ob5 ob5Var, k93 k93Var, int i) {
        int i2;
        String strM5641b;
        boolean z3;
        boolean z4 = z;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(1420097805);
        int i3 = i | (k93Var2.m6066d(qz6Var.ordinal()) ? 4 : 2) | (k93Var2.m6070f(xe9Var) ? 32 : 16) | (k93Var2.m6072g(z4) ? 256 : 128) | (k93Var2.m6072g(z2) ? 2048 : 1024) | (k93Var2.m6074h(w73Var) ? 16384 : 8192);
        byte b = 0;
        if (k93Var2.m6053T(i3 & 1, (74899 & i3) != 74898)) {
            rz6 rz6VarM6124M = ka5.m6124M(qz6Var, xe9Var);
            boolean z5 = rz6VarM6124M != null;
            ob5 ob5VarM8834C = qp4.m8834C(ob8.m7966j(ob5Var, 88.0f, 0.0f, 2), 0.985f, z2 && z5, null, new tr7(3), w73Var, 4);
            boolean z6 = (i3 & 896) == 256;
            Object objM6051Q = k93Var2.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (z6 || objM6051Q == c0769up) {
                objM6051Q = new uz6(b, z4);
                k93Var2.m6083l0(objM6051Q);
            }
            byte b2 = 1;
            ob5 ob5VarM2744b = e38.m2744b(ob5VarM8834C, true, (y73) objM6051Q);
            boolean zM6072g = k93Var2.m6072g(z5);
            Object objM6051Q2 = k93Var2.m6051Q();
            if (zM6072g || objM6051Q2 == c0769up) {
                objM6051Q2 = new uz6(b2, z5);
                k93Var2.m6083l0(objM6051Q2);
            }
            ob5 ob5VarM7530Q = ni0.m7530Q(z14.m12788B(ob5VarM2744b, (y73) objM6051Q2), 14.0f, 20.0f);
            lx0 lx0Var = fv7.f10115t;
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, lx0Var, k93Var2, 48);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7530Q);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z7 = k93Var2.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z7) {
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
            if (1.2f <= 0.0d) {
                qy3.m9032a("invalid weight; must be greater than zero");
            }
            if4 if4Var = new if4(1.2f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.2f, true);
            C0890xz c0890xz = r00.f29642c;
            xc1 xc1VarM11457a = wc1.m11457a(c0890xz, fv7.f10117v, k93Var2, 0);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, if4Var);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a);
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P2);
            lb5 lb5Var = lb5.f19503i;
            hz0.m4759Q(ob8.m7962f(lb5Var, 1.0f), new C0964zz(5.0f, true, new fr2((byte) 3)), new C0964zz(3.0f, true, new fr2((byte) 3)), lx0Var, 0, 0, e72.m2831y(-1075185716, new vy6(qz6Var, rz6VarM6124M, (byte) 1), k93Var2), k93Var2, 1576374, 48);
            xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 5.0f));
            int iOrdinal = qz6Var.ordinal();
            if (iOrdinal == 0) {
                i2 = 0;
                strM5641b = jd4.m5641b(mc4.f21863r8, new Object[0]);
            } else if (iOrdinal == 1) {
                i2 = 0;
                strM5641b = jd4.m5641b(mc4.f21871s0, new Object[0]);
            } else if (iOrdinal != 2) {
                fr2.m3615n();
                return;
            } else {
                i2 = 0;
                strM5641b = jd4.m5641b(mc4.f21830p7, new Object[0]);
            }
            q03 q03VarM1997D = cp4.m1997D(k93Var2);
            long jM8958n = qu4.m8958n(10.5d);
            long jM8959o = qu4.m8959o(16);
            long jM8959o2 = qu4.m8959o(i2);
            ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
            long j = f37850a;
            pw8.m8565b(strM5641b, ob5VarM7962f, j, jM8958n, null, null, q03VarM1997D, jM8959o2, null, null, jM8959o, 0, false, 0, 0, null, null, k93Var, 100688304, 48, 259688);
            ov6.m8195w(k93Var, true, lb5Var, 9.0f, k93Var);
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
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, xc1VarM11457a2);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P3);
            if (rz6VarM6124M == null) {
                k93Var.m6065c0(-1731726347);
                pw8.m8565b(ec4.m2880a((dl8) gj8.f11266h.getValue(), new Object[0], k93Var), ob8.m7962f(lb5Var, 1.0f), j, qu4.m8959o(12), null, null, cp4.m1997D(k93Var), 0L, null, new ir8(6), qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, 25008, 48, 258920);
                k93Var2 = k93Var;
                k93Var2.m6090p(false);
            } else {
                String str = rz6VarM6124M.f31352a;
                if (qz6Var == qz6.f29609l) {
                    k93Var.m6065c0(-1731430576);
                    pw8.m8565b(str, ob8.m7962f(lb5Var, 1.0f), bc1.f2451e, qu4.m8959o(14), null, null, cp4.m1997D(k93Var), 0L, null, new ir8(6), qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, 25008, 48, 258920);
                    xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 5.0f));
                    pw8.m8565b(rz6VarM6124M.f31354c, ob8.m7962f(lb5Var, 1.0f), j, qu4.m8959o(12), null, null, cp4.m1997D(k93Var), 0L, null, new ir8(6), qu4.m8959o(18), 0, false, 0, 0, null, null, k93Var, 25008, 48, 258920);
                    k93Var2 = k93Var;
                    k93Var2.m6090p(false);
                } else {
                    k93Var.m6065c0(-1730820310);
                    C0624qt c0624qt = new C0624qt();
                    String str2 = rz6VarM6124M.f31353b;
                    if (str2 != null) {
                        str = str2;
                    }
                    c0624qt.m8930b(str);
                    int iM8932d = c0624qt.m8932d(new ff8(j, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534));
                    try {
                        c0624qt.m8930b(" " + rz6VarM6124M.f31354c);
                        c0624qt.m8931c(iM8932d);
                        pw8.m8566c(c0624qt.m8933e(), ob8.m7962f(lb5Var, 1.0f), bc1.f2451e, qu4.m8959o(14), null, cp4.m1997D(k93Var), 0L, new ir8(6), qu4.m8959o(20), 0, false, 0, 0, null, null, null, k93Var, 25008, 48, 521064);
                        k93Var2 = k93Var;
                        String str3 = rz6VarM6124M.f31355d;
                        if (str3 == null) {
                            k93Var2.m6065c0(-1730355745);
                            z3 = false;
                            k93Var2.m6090p(false);
                        } else {
                            tc5.m10179v(k93Var2, -1730355744, lb5Var, 5.0f, k93Var2);
                            hz0.m4759Q(ob8.m7962f(lb5Var, 1.0f), new C0964zz(6.0f, true, new C0161e9((Object) kx0Var, (byte) 2)), new C0964zz(2.0f, true, new fr2((byte) 3)), null, 0, 0, e72.m2831y(343458332, new wy6(str3, rz6VarM6124M, (byte) 1), k93Var2), k93Var2, 1573302, 56);
                            z3 = false;
                            k93Var2.m6090p(false);
                        }
                        k93Var2.m6090p(z3);
                    } catch (Throwable th) {
                        c0624qt.m8931c(iM8932d);
                        throw th;
                    }
                }
            }
            ov6.m8195w(k93Var2, true, lb5Var, 13.0f, k93Var2);
            z4 = z;
            m11217e(((i3 >> 6) & 14) | 48, k93Var2, ob8.m7970n(lb5Var, 20.0f), z4);
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new la6(qz6Var, xe9Var, z4, z2, w73Var, ob5Var, i, (byte) 3);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m11215c(String str, w73 w73Var, boolean z, ob5 ob5Var, k93 k93Var, int i) {
        int i2;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-1750556617);
        if ((i & 6) == 0) {
            i2 = (k93Var2.m6070f(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var2.m6074h(w73Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var2.m6072g(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var2.m6070f(ob5Var) ? 2048 : 1024;
        }
        if (k93Var2.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10118w, k93Var2, 48);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5Var);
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
            String strM2880a = ec4.m2880a((dl8) tj8.f34125b.getValue(), new Object[0], k93Var2);
            long j = bc1.f2451e;
            q03 q03VarM1997D = cp4.m1997D(k93Var2);
            long jM8959o = qu4.m8959o(15);
            long jM8959o2 = qu4.m8959o(23);
            lb5 lb5Var = lb5.f19503i;
            pw8.m8565b(strM2880a, ob8.m7962f(lb5Var, 1.0f), j, jM8959o, null, null, q03VarM1997D, 0L, null, new ir8(3), jM8959o2, 0, false, 0, 0, null, null, k93Var, 25008, 48, 258920);
            xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 10.0f));
            String strM2880a2 = null;
            if (str != null && !nl8.m7654p0(str)) {
                strM2880a2 = str;
            }
            if (strM2880a2 == null) {
                k93Var.m6065c0(-465344047);
                strM2880a2 = ec4.m2880a((dl8) gj8.f11252a.getValue(), new Object[0], k93Var);
            } else {
                k93Var.m6065c0(-465345194);
            }
            k93Var.m6090p(false);
            q03 q03VarM1997D2 = cp4.m1997D(k93Var);
            long jM8959o3 = qu4.m8959o(13);
            long jM8959o4 = qu4.m8959o(20);
            ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new yy6((byte) 4);
                k93Var.m6083l0(objM6051Q);
            }
            pw8.m8565b(strM2880a2, e38.m2744b(ob5VarM7962f, false, (y73) objM6051Q), f37850a, jM8959o3, null, null, q03VarM1997D2, 0L, null, new ir8(3), jM8959o4, 0, false, 0, 0, null, null, k93Var, 24960, 48, 258920);
            k93Var2 = k93Var;
            qp4.m8843b(w73Var, ob8.m7966j(ov6.m8180h(lb5Var, 20.0f, k93Var2, lb5Var, 1.0f), 48.0f, 0.0f, 2), z, null, null, a25.f68d, k93Var2, ((i2 >> 3) & 14) | 196656 | (i2 & 896), 24);
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0608qd((byte) 6, i, str, w73Var, ob5Var, z);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m11216d(ob5 ob5Var, k93 k93Var, int i) {
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-505788732);
        if (k93Var2.m6053T(i & 1, (i & 3) != 2)) {
            ob5 ob5VarM7529P = ni0.m7529P(ob5Var, 20.0f);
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
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 24.0f);
            Object objM6051Q = k93Var2.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new yy6((byte) 7);
                k93Var2.m6083l0(objM6051Q);
            }
            la7.m6675a(e38.m2744b(ob5VarM7970n, false, (y73) objM6051Q), f37852c, 2.0f, 0L, 0, 0.0f, k93Var2, 432, 56);
            xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 16.0f));
            String strM2880a = ec4.m2880a((dl8) gk8.f11388c.getValue(), new Object[0], k93Var2);
            q03 q03VarM1997D = cp4.m1997D(k93Var);
            pw8.m8565b(strM2880a, ob8.m7962f(lb5Var, 1.0f), f37850a, qu4.m8959o(14), null, null, q03VarM1997D, 0L, null, new ir8(3), qu4.m8959o(22), 0, false, 0, 0, null, null, k93Var, 25008, 48, 258920);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0129dd(ob5Var, i, (byte) 9);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m11217e(int i, k93 k93Var, ob5 ob5Var, boolean z) {
        int i2;
        k93Var.m6067d0(-1164082256);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6072g(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6070f(ob5Var) ? 32 : 16;
        }
        int i3 = i2;
        if (k93Var.m6053T(i3 & 1, (i3 & 19) != 18)) {
            jg8 jg8VarM8873b = AbstractC0622qr.m8873b(z ? 1.0f : 0.0f, x11.m11780Q(180, 0, cf2.f4164a, 2), "premiumPlanSelection", k93Var, 3072, 20);
            boolean zM6070f = ((i3 & 14) == 4) | k93Var.m6070f(jg8VarM8873b);
            Object objM6051Q = k93Var.m6051Q();
            if (zM6070f || objM6051Q == ti1.f33974a) {
                objM6051Q = new de1(z, jg8VarM8873b, (byte) 4);
                k93Var.m6083l0(objM6051Q);
            }
            z14.m12803a(ob5Var, (y73) objM6051Q, k93Var, (i3 >> 3) & 14);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new fq0(z, ob5Var, i, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:84:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:85:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:88:0x0402  */
    /* JADX WARN: Code duplicated, block: B:97:0x0473  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v21, types: [int] */
    /* JADX WARN: Type inference failed for: r10v32 */
    /* JADX WARN: Type inference failed for: r10v34 */
    /* JADX INFO: renamed from: f */
    public static final void m11218f(wz6 wz6Var, y73 y73Var, w73 w73Var, w73 w73Var2, w73 w73Var3, ob5 ob5Var, k93 k93Var, int i) {
        ob5 ob5Var2;
        qh1 qh1Var;
        boolean z;
        C0890xz c0890xz;
        float f;
        C0769up c0769up;
        ?? r10;
        int i2;
        boolean z2;
        String str;
        wz6 wz6Var2 = wz6Var;
        k93 k93Var2 = k93Var;
        qh1 qh1Var2 = fv7.f10073D;
        qh1 qh1Var3 = fv7.f10076G;
        qh1 qh1Var4 = fv7.f10074E;
        qh1 qh1Var5 = fv7.f10075F;
        kx0 kx0Var = fv7.f10117v;
        C0890xz c0890xz2 = r00.f29642c;
        wz6Var2.getClass();
        boolean z3 = wz6Var2.f39478a;
        qz6 qz6Var = wz6Var2.f39480c;
        boolean z4 = wz6Var2.f39481d;
        xe9 xe9Var = wz6Var2.f39479b;
        y73Var.getClass();
        w73Var.getClass();
        w73Var2.getClass();
        w73Var3.getClass();
        k93Var2.m6067d0(-570633935);
        int i3 = i | (k93Var2.m6070f(wz6Var2) ? 4 : 2) | (k93Var2.m6074h(y73Var) ? 32 : 16) | (k93Var2.m6074h(w73Var) ? 256 : 128) | (k93Var2.m6074h(w73Var2) ? 2048 : 1024) | 196608;
        if (k93Var2.m6053T(i3 & 1, (i3 & 66707) != 66706)) {
            rz6 rz6VarM6124M = ka5.m6124M(qz6Var, xe9Var);
            String str2 = rz6VarM6124M != null ? rz6VarM6124M.f31352a : null;
            boolean z5 = (z3 || z4 || str2 == null) ? false : true;
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
            xc1 xc1VarM11457a = wc1.m11457a(c0890xz2, kx0Var, k93Var2, 0);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7962f);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z6 = k93Var2.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z6) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var5, k93Var2, xc1VarM11457a);
            tt4.m10372G(qh1Var4, k93Var2, n16VarM6082l);
            ml1.m7232t(iHashCode, k93Var2, qh1Var3, k93Var2);
            ob5 ob5VarM7533T = ni0.m7533T(ld0.m6747Q(ob8.m7962f(tc5.m10164g(k93Var2, ob5VarM11941P, qh1Var2, 1.0f, false), 1.0f), ld0.m6740H(k93Var2), false, 14), 20.0f, 8.0f, 20.0f, 0.0f, 8);
            xc1 xc1VarM11457a2 = wc1.m11457a(c0890xz2, kx0Var, k93Var2, 0);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM7533T);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var5, k93Var2, xc1VarM11457a2);
            tt4.m10372G(qh1Var4, k93Var2, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
            tt4.m10372G(qh1Var2, k93Var2, ob5VarM11941P2);
            String strM2880a = ec4.m2880a((dl8) oj8.f25633T.getValue(), new Object[0], k93Var2);
            long j = bc1.f2451e;
            q03 q03VarM1996C = cp4.m1996C(k93Var2);
            long jM8959o = qu4.m8959o(19);
            long jM8959o2 = qu4.m8959o(28);
            long jM8959o3 = qu4.m8959o(0);
            ob5 ob5VarM7962f2 = ob8.m7962f(lb5Var, 1.0f);
            Object objM6051Q = k93Var2.m6051Q();
            byte b = 3;
            C0769up c0769up2 = ti1.f33974a;
            if (objM6051Q == c0769up2) {
                objM6051Q = new yy6(b);
                k93Var2.m6083l0(objM6051Q);
            }
            kx0 kx0Var2 = kx0Var;
            boolean z7 = false;
            C0769up c0769up3 = c0769up2;
            qz6 qz6Var2 = qz6Var;
            pw8.m8565b(strM2880a, e38.m2744b(ob5VarM7962f2, false, (y73) objM6051Q), j, jM8959o, null, null, q03VarM1996C, jM8959o3, null, null, jM8959o2, 0, false, 0, 0, null, null, k93Var, 100688256, 48, 259688);
            xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 12.0f));
            pw8.m8565b(ec4.m2880a((dl8) tj8.f34126b0.getValue(), new Object[0], k93Var), ob8.m7962f(lb5Var, 1.0f), f37850a, qu4.m8959o(13), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, 25008, 48, 259944);
            k93 k93Var3 = k93Var;
            ob5 ob5VarM7966j = ob8.m7966j(ov6.m8180h(lb5Var, 22.0f, k93Var3, lb5Var, 1.0f), f37856g, 0.0f, 2);
            mt7 mt7Var = f37853d;
            ob5 ob5VarM6292o = kg3.m6292o(k15.m5965v(e72.m2814h(ob5VarM7966j, mt7Var), jo7.m5801h(4279242768L), f37854e, null, 12), 0.55f, jo7.m5801h(4280624416L), mt7Var);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
            int iHashCode3 = Long.hashCode(k93Var3.f17470T);
            n16 n16VarM6082l3 = k93Var3.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var3, ob5VarM6292o);
            k93Var3.m6071f0();
            if (k93Var3.f17469S) {
                k93Var3.m6080k(dc4Var);
            } else {
                k93Var3.m6089o0();
            }
            tt4.m10372G(qh1Var5, k93Var3, s15VarM9036c);
            tt4.m10372G(qh1Var4, k93Var3, n16VarM6082l3);
            qh1 qh1Var6 = qh1Var3;
            ml1.m7232t(iHashCode3, k93Var3, qh1Var6, k93Var3);
            tt4.m10372G(qh1Var2, k93Var3, ob5VarM11941P3);
            if (z3) {
                k93Var3.m6065c0(-1331208663);
                m11216d(ob8.m7962f(lb5Var, 1.0f), k93Var3, 6);
                k93Var3.m6090p(false);
                qh1Var = qh1Var2;
                f = 20.0f;
                z = true;
            } else {
                if (xe9Var == null) {
                    k93Var3.m6065c0(-1331205750);
                    m11215c(wz6Var.f39482e, w73Var2, !z4, ni0.m7529P(ob8.m7962f(lb5Var, 1.0f), 20.0f), k93Var3, ((i3 >> 6) & 112) | 3072);
                    k93Var3.m6090p(false);
                    k93Var3 = k93Var3;
                    qh1Var = qh1Var2;
                    z = true;
                    f = 20.0f;
                } else {
                    qh1 qh1Var7 = qh1Var2;
                    k93 k93Var4 = k93Var3;
                    k93Var4.m6065c0(-1331200095);
                    ob5 ob5VarM4228G = gp4.m4228G(ob8.m7962f(lb5Var, 1.0f));
                    kx0 kx0Var3 = kx0Var2;
                    C0890xz c0890xz3 = c0890xz2;
                    xc1 xc1VarM11457a3 = wc1.m11457a(c0890xz3, kx0Var3, k93Var4, 0);
                    boolean z8 = true;
                    int iHashCode4 = Long.hashCode(k93Var4.f17470T);
                    n16 n16VarM6082l4 = k93Var4.m6082l();
                    ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var4, ob5VarM4228G);
                    k93Var4.m6071f0();
                    if (k93Var4.f17469S) {
                        k93Var4.m6080k(dc4Var);
                    } else {
                        k93Var4.m6089o0();
                    }
                    tt4.m10372G(qh1Var5, k93Var4, xc1VarM11457a3);
                    tt4.m10372G(qh1Var4, k93Var4, n16VarM6082l4);
                    ml1.m7232t(iHashCode4, k93Var4, qh1Var6, k93Var4);
                    tt4.m10372G(qh1Var7, k93Var4, ob5VarM11941P4);
                    k93Var4.m6065c0(1455945277);
                    Iterator it = f37855f.iterator();
                    while (it.hasNext()) {
                        qz6 qz6Var3 = (qz6) it.next();
                        kx0 kx0Var4 = kx0Var3;
                        xe9 xe9Var2 = wz6Var.f39479b;
                        qz6 qz6Var4 = qz6Var2;
                        boolean z9 = qz6Var4 == qz6Var3 ? z8 : z7;
                        C0890xz c0890xz4 = c0890xz3;
                        boolean z10 = !z4;
                        boolean zM6066d = ((i3 & 112) == 32 ? z8 : false) | k93Var4.m6066d(qz6Var3.ordinal());
                        Object objM6051Q2 = k93Var4.m6051Q();
                        if (zM6066d) {
                            c0769up = c0769up3;
                        } else {
                            c0769up = c0769up3;
                            if (objM6051Q2 != c0769up) {
                            }
                            c0769up3 = c0769up;
                            k93 k93Var5 = k93Var4;
                            m11214b(qz6Var3, xe9Var2, z9, z10, (w73) objM6051Q2, ob8.m7962f(lb5Var, 1.0f), k93Var5, 196608);
                            c0890xz3 = c0890xz4;
                            k93Var4 = k93Var5;
                            z8 = true;
                            qh1Var6 = qh1Var6;
                            kx0Var3 = kx0Var4;
                            it = it;
                            qh1Var7 = qh1Var7;
                            qz6Var2 = qz6Var4;
                            z7 = false;
                        }
                        objM6051Q2 = new xy6(y73Var, qz6Var3, z8 ? (byte) 1 : (byte) 0);
                        k93Var4.m6083l0(objM6051Q2);
                        c0769up3 = c0769up;
                        k93 k93Var6 = k93Var4;
                        m11214b(qz6Var3, xe9Var2, z9, z10, (w73) objM6051Q2, ob8.m7962f(lb5Var, 1.0f), k93Var6, 196608);
                        c0890xz3 = c0890xz4;
                        k93Var4 = k93Var6;
                        z8 = true;
                        qh1Var6 = qh1Var6;
                        kx0Var3 = kx0Var4;
                        it = it;
                        qh1Var7 = qh1Var7;
                        qz6Var2 = qz6Var4;
                        z7 = false;
                    }
                    kx0Var2 = kx0Var3;
                    k93Var3 = k93Var4;
                    qh1Var6 = qh1Var6;
                    qh1Var = qh1Var7;
                    z = z8;
                    c0769up3 = c0769up3;
                    boolean z11 = z7;
                    c0890xz = c0890xz3;
                    ov6.m8196x(k93Var3, z11, z, z11);
                    f = 20.0f;
                    r10 = z11;
                }
                ov6.m8170A(k93Var3, z, lb5Var, f, k93Var3);
                k93Var3.m6090p(z);
                ob5 ob5VarM7533T2 = ni0.m7533T(ob8.m7962f(lb5Var, 1.0f), 24.0f, 0.0f, 24.0f, 22.0f, 2);
                xc1 xc1VarM11457a4 = wc1.m11457a(c0890xz, kx0Var2, k93Var3, r10);
                int iHashCode5 = Long.hashCode(k93Var3.f17470T);
                n16 n16VarM6082l5 = k93Var3.m6082l();
                ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var3, ob5VarM7533T2);
                ni1.f23866d.getClass();
                k93Var3.m6071f0();
                if (k93Var3.f17469S) {
                    k93Var3.m6080k(dc4Var);
                } else {
                    k93Var3.m6089o0();
                }
                tt4.m10372G(qh1Var5, k93Var3, xc1VarM11457a4);
                tt4.m10372G(qh1Var4, k93Var3, n16VarM6082l5);
                ml1.m7232t(iHashCode5, k93Var3, qh1Var6, k93Var3);
                tt4.m10372G(qh1Var, k93Var3, ob5VarM11941P5);
                if (xe9Var != null) {
                    wz6Var2 = wz6Var;
                    str = wz6Var2.f39482e;
                    if (str != null || nl8.m7654p0(str)) {
                        i2 = 2;
                        z2 = false;
                    } else {
                        k93Var3.m6065c0(402923359);
                        String str3 = wz6Var2.f39482e;
                        q03 q03VarM1997D = cp4.m1997D(k93Var3);
                        long jM8959o4 = qu4.m8959o(13);
                        long jM8959o5 = qu4.m8959o(20);
                        ob5 ob5VarM7962f3 = ob8.m7962f(lb5Var, 1.0f);
                        Object objM6051Q3 = k93Var3.m6051Q();
                        if (objM6051Q3 == c0769up3) {
                            objM6051Q3 = new yy6((byte) 6);
                            k93Var3.m6083l0(objM6051Q3);
                        }
                        i2 = 2;
                        pw8.m8565b(str3, e38.m2744b(ob5VarM7962f3, false, (y73) objM6051Q3), f37851b, jM8959o4, null, null, q03VarM1997D, 0L, null, null, jM8959o5, 0, false, 0, 0, null, null, k93Var, 24960, 48, 259944);
                        k93Var3 = k93Var;
                        wv8.m11689h(lb5Var, 14.0f, k93Var3, false);
                    }
                    k93 k93Var7 = k93Var3;
                    m11213a(((i3 << 3) & 7168) | 24576, w73Var, k93Var7, ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 56.0f, 0.0f, i2), str2, wz6Var2.f39481d, z5);
                    k93Var2 = k93Var7;
                    k93Var2.m6090p(true);
                    k93Var2.m6090p(true);
                    ob5Var2 = lb5Var;
                } else {
                    i2 = 2;
                    z2 = false;
                    wz6Var2 = wz6Var;
                }
                k93Var3.m6065c0(403220308);
                k93Var3.m6090p(z2);
                k93 k93Var8 = k93Var3;
                m11213a(((i3 << 3) & 7168) | 24576, w73Var, k93Var8, ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 56.0f, 0.0f, i2), str2, wz6Var2.f39481d, z5);
                k93Var2 = k93Var8;
                k93Var2.m6090p(true);
                k93Var2.m6090p(true);
                ob5Var2 = lb5Var;
            }
            r10 = 0;
            c0890xz = c0890xz2;
            ov6.m8170A(k93Var3, z, lb5Var, f, k93Var3);
            k93Var3.m6090p(z);
            ob5 ob5VarM7533T3 = ni0.m7533T(ob8.m7962f(lb5Var, 1.0f), 24.0f, 0.0f, 24.0f, 22.0f, 2);
            xc1 xc1VarM11457a5 = wc1.m11457a(c0890xz, kx0Var2, k93Var3, r10);
            int iHashCode6 = Long.hashCode(k93Var3.f17470T);
            n16 n16VarM6082l6 = k93Var3.m6082l();
            ob5 ob5VarM11941P6 = C0863x8.m11941P(k93Var3, ob5VarM7533T3);
            ni1.f23866d.getClass();
            k93Var3.m6071f0();
            if (k93Var3.f17469S) {
                k93Var3.m6080k(dc4Var);
            } else {
                k93Var3.m6089o0();
            }
            tt4.m10372G(qh1Var5, k93Var3, xc1VarM11457a5);
            tt4.m10372G(qh1Var4, k93Var3, n16VarM6082l6);
            ml1.m7232t(iHashCode6, k93Var3, qh1Var6, k93Var3);
            tt4.m10372G(qh1Var, k93Var3, ob5VarM11941P6);
            if (xe9Var != null) {
                wz6Var2 = wz6Var;
                str = wz6Var2.f39482e;
                if (str != null) {
                }
                i2 = 2;
                z2 = false;
            } else {
                i2 = 2;
                z2 = false;
                wz6Var2 = wz6Var;
            }
            k93Var3.m6065c0(403220308);
            k93Var3.m6090p(z2);
            k93 k93Var9 = k93Var3;
            m11213a(((i3 << 3) & 7168) | 24576, w73Var, k93Var9, ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 56.0f, 0.0f, i2), str2, wz6Var2.f39481d, z5);
            k93Var2 = k93Var9;
            k93Var2.m6090p(true);
            k93Var2.m6090p(true);
            ob5Var2 = lb5Var;
        } else {
            k93Var2.m6056W();
            ob5Var2 = ob5Var;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0422lc(wz6Var2, y73Var, w73Var, w73Var2, w73Var3, ob5Var2, i);
        }
    }
}
