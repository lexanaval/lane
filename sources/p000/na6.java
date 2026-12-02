package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class na6 {

    /* JADX INFO: renamed from: a */
    public static final long f23483a = jo7.m5801h(4279308561L);

    /* JADX INFO: renamed from: b */
    public static final long f23484b = jo7.m5801h(4286940549L);

    /* JADX INFO: renamed from: a */
    public static final void m7457a(long j, boolean z, fa6 fa6Var, y73 y73Var, k93 k93Var, int i) {
        k93Var.m6067d0(709583004);
        byte b = 2;
        int i2 = i | (k93Var.m6068e(j) ? 4 : 2) | (k93Var.m6072g(z) ? 32 : 16) | (k93Var.m6066d(fa6Var == null ? -1 : fa6Var.ordinal()) ? 256 : 128) | (k93Var.m6074h(y73Var) ? 2048 : 1024);
        if (k93Var.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            boolean z2 = ((i2 & 14) == 4) | ((i2 & 896) == 256);
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (z2 || objM6051Q == obj) {
                objM6051Q = new gy5(j / 1000);
                k93Var.m6083l0(objM6051Q);
            }
            gy5 gy5Var = (gy5) objM6051Q;
            float fM4324h = gy5Var.m4324h();
            fb1 fb1Var = new fb1(0.0f, 12.0f);
            ob5 ob5VarM2477S = ds7.m2477S(ob8.m7964h(ob8.m7962f(lb5.f19503i, 1.0f), 48.0f), "playback_crossfade_duration");
            boolean zM6070f = k93Var.m6070f(gy5Var);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6070f || objM6051Q2 == obj) {
                objM6051Q2 = new hs0(gy5Var, (byte) 2);
                k93Var.m6083l0(objM6051Q2);
            }
            ob5 ob5VarM2744b = e38.m2744b(ob5VarM2477S, false, (y73) objM6051Q2);
            boolean zM6070f2 = k93Var.m6070f(gy5Var);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q3 == obj) {
                objM6051Q3 = new hs0(gy5Var, (byte) 3);
                k93Var.m6083l0(objM6051Q3);
            }
            y73 y73Var2 = (y73) objM6051Q3;
            boolean zM6070f3 = ((i2 & 7168) == 2048) | k93Var.m6070f(gy5Var);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6070f3 || objM6051Q4 == obj) {
                objM6051Q4 = new qh5((Object) y73Var, (Object) gy5Var, (byte) 12);
                k93Var.m6083l0(objM6051Q4);
            }
            bc8.m1106a(fM4324h, y73Var2, ob5VarM2744b, z, (w73) objM6051Q4, null, null, 11, e72.m2831y(-181566496, new eb3((byte) 1, z), k93Var), e72.m2831y(-487201025, new eb3(b, z), k93Var), fb1Var, k93Var, ((i2 << 6) & 7168) | 918552576);
            pw8.m8565b(ec4.m2880a((dl8) ok8.f25788k0.getValue(), new Object[]{Integer.valueOf(j15.m5435C(gy5Var.m4324h()))}, k93Var), null, bc1.f2451e, qu4.m8959o(14), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, 24960, 48, 259946);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0546op(j, z, fa6Var, y73Var, i);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m7458b(fa6 fa6Var, w73 w73Var, k93 k93Var, int i) {
        byte b;
        String strM2880a;
        w73 w73Var2 = w73Var;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-921840035);
        int i2 = i | (k93Var2.m6066d(fa6Var.ordinal()) ? 4 : 2) | (k93Var2.m6074h(w73Var2) ? 32 : 16);
        if (k93Var2.m6053T(i2 & 1, (i2 & 19) != 18)) {
            ob5 ob5VarM7962f = ob8.m7962f(lb5.f19503i, 1.0f);
            Object objM6051Q = k93Var2.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new xs5((byte) 24);
                k93Var2.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2744b = e38.m2744b(ob5VarM7962f, false, (y73) objM6051Q);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM2744b);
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
            int iOrdinal = fa6Var.ordinal();
            if (iOrdinal == 0) {
                k93Var2.m6065c0(1653567632);
                strM2880a = ec4.m2880a((dl8) oj8.f25632S0.getValue(), new Object[0], k93Var2);
                k93Var2.m6090p(false);
            } else {
                if (iOrdinal != 1) {
                    throw tc5.m10163f(1653565687, k93Var2, false);
                }
                k93Var2.m6065c0(1653571315);
                strM2880a = ec4.m2880a((dl8) tj8.f34165v.getValue(), new Object[0], k93Var2);
                k93Var2.m6090p(false);
            }
            pw8.m8565b(strM2880a, null, jo7.m5801h(4294941855L), qu4.m8959o(12), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(18), 0, false, 0, 0, null, null, k93Var, 24960, 48, 259946);
            k93Var2 = k93Var;
            b = 14;
            w73Var2 = w73Var;
            o99.m7873s(w73Var2, null, false, null, null, null, dz0.f6919e, k93Var2, ((i2 >> 3) & 14) | 805306368, 510);
            k93Var2.m6090p(true);
        } else {
            b = 14;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new iw3(fa6Var, w73Var2, i, b);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m7459c(oa6 oa6Var, pa6 pa6Var, w73 w73Var, float f, ob5 ob5Var, jy7 jy7Var, k93 k93Var, int i) {
        int i2;
        w73 w73Var2;
        float f2;
        ob5 ob5Var2;
        jy7 jy7Var2;
        jy7 jy7VarM6740H;
        int i3;
        ob5 ob5Var3;
        oa6Var.getClass();
        w73Var.getClass();
        k93Var.m6067d0(-2141091737);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var.m6070f(oa6Var) : k93Var.m6074h(oa6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6070f(pa6Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            w73Var2 = w73Var;
            i2 |= k93Var.m6074h(w73Var2) ? 256 : 128;
        } else {
            w73Var2 = w73Var;
        }
        if ((i & 3072) == 0) {
            f2 = f;
            i2 |= k93Var.m6064c(f2) ? 2048 : 1024;
        } else {
            f2 = f;
        }
        int i4 = i2 | 24576;
        if ((196608 & i) == 0) {
            i4 = 90112 | i2;
        }
        if (k93Var.m6053T(i4 & 1, (74899 & i4) != 74898)) {
            k93Var.m6058Y();
            if ((i & 1) == 0 || k93Var.m6036B()) {
                jy7VarM6740H = ld0.m6740H(k93Var);
                i3 = i4 & (-458753);
                ob5Var3 = lb5.f19503i;
            } else {
                k93Var.m6056W();
                jy7VarM6740H = jy7Var;
                i3 = i4 & (-458753);
                ob5Var3 = ob5Var;
            }
            k93Var.m6091q();
            int i5 = i3 >> 3;
            u68.m10642a(ec4.m2880a((dl8) kk8.f18181d0.getValue(), new Object[0], k93Var), w73Var2, f2, ob5Var3, jy7VarM6740H, "playback_compact_title", null, null, e72.m2831y(97450996, new C0821w3(oa6Var, pa6Var, (byte) 22), k93Var), k93Var, (i5 & 112) | 100859904 | (i5 & 896) | (i5 & 7168), 192);
            ob5Var2 = ob5Var3;
            jy7Var2 = jy7VarM6740H;
        } else {
            k93Var.m6056W();
            ob5Var2 = ob5Var;
            jy7Var2 = jy7Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ma6(oa6Var, pa6Var, w73Var, f, ob5Var2, jy7Var2, i);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m7460d(int i, k93 k93Var, boolean z) {
        k93 k93Var2;
        k93Var.m6067d0(1191371358);
        int i2 = (k93Var.m6072g(z) ? 4 : 2) | i;
        if (k93Var.m6053T(i2 & 1, (i2 & 3) != 2)) {
            jg8 jg8VarM8873b = AbstractC0622qr.m8873b(z ? 1.0f : 0.0f, x11.m11780Q(170, 0, null, 6), "playback-switch-position", k93Var, 3120, 20);
            jg8 jg8VarM12565a = ya8.m12565a(z ? bc1.f2451e : f23484b, x11.m11780Q(170, 0, null, 6), "playback-switch-color", k93Var, 432, 8);
            k93Var2 = k93Var;
            ob5 ob5VarM7971o = ob8.m7971o(lb5.f19503i, 24.0f, 14.0f);
            boolean zM6070f = k93Var2.m6070f(jg8VarM12565a) | k93Var2.m6070f(jg8VarM8873b);
            Object objM6051Q = k93Var2.m6051Q();
            if (zM6070f || objM6051Q == ti1.f33974a) {
                objM6051Q = new iy4(jg8VarM12565a, jg8VarM8873b, (byte) 1);
                k93Var2.m6083l0(objM6051Q);
            }
            z14.m12803a(ob5VarM7971o, (y73) objM6051Q, k93Var2, 6);
        } else {
            k93Var2 = k93Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new fm0(z, i, (byte) 3);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m7461e(String str, String str2, boolean z, boolean z2, String str3, y73 y73Var, k93 k93Var, int i) {
        k93 k93Var2;
        boolean z3 = z;
        k93Var.m6067d0(1583032820);
        byte b = 16;
        int i2 = i | (k93Var.m6070f(str) ? 4 : 2) | (k93Var.m6070f(str2) ? 32 : 16) | (k93Var.m6072g(z3) ? 256 : 128) | (k93Var.m6072g(z2) ? 2048 : 1024) | (k93Var.m6074h(y73Var) ? 131072 : 65536);
        if (k93Var.m6053T(i2 & 1, (74899 & i2) != 74898)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM11844M = C0860x5.m11844M(ds7.m2477S(C0863x8.m11969p(e72.m2814h(ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 88.0f, 0.0f, 2), ot7.m8136b(24.0f)), f23483a, e65.f7205r), str3), z3, z2, new tr7(2), y73Var);
            boolean z4 = (i2 & 896) == 256;
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (z4 || objM6051Q == c0769up) {
                objM6051Q = new h20(b, z3);
                k93Var.m6083l0(objM6051Q);
            }
            ob5 ob5VarM7532S = ni0.m7532S(e38.m2744b(ob5VarM11844M, false, (y73) objM6051Q), 14.0f, 16.0f, 4.0f, 16.0f);
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var, 48);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7532S);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            boolean z5 = k93Var.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z5) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var, cu7VarM628a);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var, numValueOf);
            tt4.m10369D(k93Var);
            qh1 qh1Var4 = fv7.f10073D;
            if4 if4VarM10164g = tc5.m10164g(k93Var, ob5VarM11941P, qh1Var4, 1.0f, true);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var, 0);
            int iHashCode2 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l2 = k93Var.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, if4VarM10164g);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, xc1VarM11457a);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P2);
            pw8.m8565b(str, null, bc1.f2451e, qu4.m8959o(14), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, (i2 & 14) | 24960, 48, 259946);
            xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 6.0f));
            pw8.m8565b(str2, null, f23484b, qu4.m8958n(10.5d), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(16), 0, false, 0, 0, null, null, k93Var, ((i2 >> 3) & 14) | 24960, 48, 259946);
            k93Var2 = k93Var;
            ov6.m8195w(k93Var2, true, lb5Var, 8.0f, k93Var2);
            ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 48.0f);
            Object objM6051Q2 = k93Var2.m6051Q();
            if (objM6051Q2 == c0769up) {
                objM6051Q2 = new xs5((byte) 23);
                k93Var2.m6083l0(objM6051Q2);
            }
            ob5 ob5VarM2743a = e38.m2743a(ob5VarM7970n, (y73) objM6051Q2);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
            int iHashCode3 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l3 = k93Var2.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, ob5VarM2743a);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var2, s15VarM9036c);
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var2, qh1Var3, k93Var2);
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P3);
            z3 = z;
            m7460d((i2 >> 6) & 14, k93Var2, z3);
            k93Var2.m6090p(true);
            k93Var2.m6090p(true);
        } else {
            k93Var2 = k93Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new la6(str, str2, z3, z2, str3, y73Var, i, (byte) 0);
        }
    }
}
