package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gk2 {

    /* JADX INFO: renamed from: a */
    public static final long f11317a = jo7.m5801h(4287796626L);

    /* JADX INFO: renamed from: b */
    public static final long f11318b = jo7.m5801h(4280298277L);

    /* JADX INFO: renamed from: c */
    public static final long f11319c = jo7.m5801h(4290369992L);

    /* JADX INFO: renamed from: d */
    public static final long f11320d = jo7.m5801h(4294950743L);

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f11321e = 0;

    /* JADX INFO: renamed from: a */
    public static final void m4120a(ff2 ff2Var, String str, Long l, C0765ul c0765ul, ob5 ob5Var, k93 k93Var, int i) {
        k93 k93Var2;
        k93Var.m6067d0(1697743286);
        int i2 = i | (k93Var.m6074h(ff2Var) ? 4 : 2) | (k93Var.m6070f(str) ? 32 : 16) | (k93Var.m6070f(l) ? 256 : 128) | (k93Var.m6070f(c0765ul) ? 2048 : 1024) | (k93Var.m6070f(ob5Var) ? 16384 : 8192);
        if (k93Var.m6053T(i2 & 1, (i2 & 9363) != 9362)) {
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new yf2((byte) 10);
                k93Var.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2744b = e38.m2744b(ob5Var, true, (y73) objM6051Q);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var, 0);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM2744b);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(te4.f33812a0);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var, xc1VarM11457a);
            tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var);
            tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
            lb5 lb5Var = lb5.f19503i;
            m4123d(c0765ul, false, e72.m2814h(b04.m771i(ob8.m7962f(lb5Var, 1.0f), 1.0f), ot7.m8136b(28.0f)), k93Var, ((i2 >> 9) & 14) | 48);
            pw8.m8565b(ff2Var.f9301b, ni0.m7533T(lb5Var, 0.0f, 12.0f, 0.0f, 0.0f, 13), bc1.f2451e, qu4.m8959o(14), null, p13.f26603o, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(19), 2, false, 2, 0, null, null, k93Var, 1597872, 25008, 239400);
            k93Var2 = k93Var;
            if (str.length() > 0) {
                k93Var2.m6065c0(905137880);
                pw8.m8565b(str, ni0.m7533T(lb5Var, 0.0f, 6.0f, 0.0f, 0.0f, 13), f11317a, qu4.m8959o(11), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(15), 2, false, 2, 0, null, null, k93Var2, ((i2 >> 3) & 14) | 25008, 25008, 239464);
                k93Var2 = k93Var2;
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(905320470);
                k93Var2.m6090p(false);
            }
            Long l2 = ff2Var.f9304e;
            if (l2 == null) {
                k93Var2.m6065c0(905348059);
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(905348060);
                k93 k93Var3 = k93Var2;
                pw8.m8565b(fw8.m3707b(l2.longValue()), ni0.m7533T(lb5Var, 0.0f, 4.0f, 0.0f, 0.0f, 13), f11320d, qu4.m8959o(11), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(15), 0, false, 0, 0, null, null, k93Var3, 25008, 48, 259944);
                k93Var2 = k93Var3;
                k93Var2.m6090p(false);
            }
            Long l3 = null;
            if (l != null && l.longValue() >= 0) {
                l3 = l;
            }
            if (l3 == null) {
                k93Var2.m6065c0(905575568);
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(905575569);
                long jLongValue = l3.longValue() / 60;
                k93 k93Var4 = k93Var2;
                pw8.m8565b(ml1.m7224l(m4124e(jLongValue, ff2Var.f9305f == null), " ", m4125f(jLongValue, k93Var2)), ni0.m7533T(lb5Var, 0.0f, 4.0f, 0.0f, 0.0f, 13), f11317a, qu4.m8959o(11), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(15), 0, false, 0, 0, null, null, k93Var4, 25008, 48, 259944);
                k93Var2 = k93Var4;
                k93Var2.m6090p(false);
            }
            k93Var2.m6090p(true);
        } else {
            k93Var2 = k93Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ek2((Object) ff2Var, (Object) str, (Object) l, (Object) c0765ul, (Object) ob5Var, i, (byte) 0);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m4121b(if2 if2Var, Long l, C0765ul c0765ul, k93 k93Var, int i) {
        k93 k93Var2;
        k93Var.m6067d0(998489518);
        int i2 = (k93Var.m6070f(if2Var) ? 4 : 2) | i | (k93Var.m6070f(l) ? 32 : 16) | (k93Var.m6070f(c0765ul) ? 256 : 128);
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ni0.m7533T(ob8.m7962f(lb5.f19503i, 1.0f), 0.0f, 0.0f, 0.0f, 18.0f, 7), ot7.m8136b(32.0f)), f11318b, e65.f7205r);
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new yf2((byte) 8);
                k93Var.m6083l0(objM6051Q);
            }
            k93Var2 = k93Var;
            C0863x8.m11953b(e38.m2744b(ob5VarM11969p, true, (y73) objM6051Q), null, e72.m2831y(-949914088, new C0645rc((Object) c0765ul, (Object) if2Var, (Object) l, (byte) 10), k93Var), k93Var2, 3072, 6);
        } else {
            k93Var2 = k93Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0618qn((byte) 10, i, if2Var, l, c0765ul);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m4122c(int i, if2 if2Var, Long l, C0765ul c0765ul, k93 k93Var, int i2) {
        k93 k93Var2;
        String str;
        k93Var.m6067d0(503938576);
        int i3 = i2 | (k93Var.m6066d(i) ? 4 : 2) | (k93Var.m6070f(if2Var) ? 32 : 16) | (k93Var.m6070f(l) ? 256 : 128) | (k93Var.m6070f(c0765ul) ? 2048 : 1024);
        if (k93Var.m6053T(i3 & 1, (i3 & 1171) != 1170)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7533T = ni0.m7533T(ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 65.0f, 0.0f, 2), 6.0f, 8.0f, 0.0f, 8.0f, 4);
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new yf2((byte) 9);
                k93Var.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2744b = e38.m2744b(ob5VarM7533T, true, (y73) objM6051Q);
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var, 48);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM2744b);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            boolean z = k93Var.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z) {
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
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P);
            String strM7659u0 = nl8.m7659u0(2, String.valueOf(i));
            q03 q03VarM1997D = cp4.m1997D(k93Var);
            long jM8959o = qu4.m8959o(11);
            long j = f11317a;
            pw8.m8565b(strM7659u0, null, j, jM8959o, null, null, q03VarM1997D, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
            xo4.m12268c(k93Var, ob8.m7974r(lb5Var, 7.0f));
            m4123d(c0765ul, true, e72.m2814h(ob8.m7970n(lb5Var, 42.0f), ot7.f26218a), k93Var, ((i3 >> 9) & 14) | 48);
            ob5 ob5VarM7533T2 = ni0.m7533T(new if4(1.0f, true), 13.0f, 0.0f, 0.0f, 0.0f, 14);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var, 0);
            int iHashCode2 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l2 = k93Var.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM7533T2);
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
            pw8.m8565b(if2Var.f14472b, null, bc1.f2451e, qu4.m8959o(16), null, p13.f26602n, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(21), 2, false, 2, 0, null, null, k93Var, 1597824, 25008, 239402);
            k93Var2 = k93Var;
            if (l == null) {
                k93Var2.m6065c0(-1854291664);
                k93Var2.m6090p(false);
                str = null;
            } else {
                k93Var2.m6065c0(-1854291663);
                long jLongValue = l.longValue();
                str = m4124e(jLongValue, if2Var.f14475e == null) + " " + m4125f(jLongValue, k93Var2);
                k93Var2.m6090p(false);
            }
            Long l2 = if2Var.f14474d;
            String strM12066q0 = xb1.m12066q0(r00.m9055G(new String[]{str, l2 != null ? fw8.m3707b(l2.longValue()) : null}), " · ", null, null, null, 62);
            if (strM12066q0.length() > 0) {
                k93Var2.m6065c0(-1854075717);
                pw8.m8565b(strM12066q0, ni0.m7533T(lb5Var, 0.0f, 5.0f, 0.0f, 0.0f, 13), j, qu4.m8959o(11), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(15), 0, false, 0, 0, null, null, k93Var2, 25008, 48, 259944);
                k93Var2 = k93Var2;
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(-1853936372);
                k93Var2.m6090p(false);
            }
            k93Var2.m6090p(true);
            k93Var2.m6090p(true);
        } else {
            k93Var2 = k93Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0727tk(i, if2Var, l, c0765ul, i2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m4123d(C0765ul c0765ul, boolean z, ob5 ob5Var, k93 k93Var, int i) {
        int i2;
        boolean z2;
        ob5Var.getClass();
        k93Var.m6067d0(1184982332);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var.m6070f(c0765ul) : k93Var.m6074h(c0765ul) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6072g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6070f(ob5Var) ? 256 : 128;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            ob5 ob5VarM11969p = C0863x8.m11969p(ob5Var, jo7.m5801h(z ? 4281418296L : 4280755233L), e65.f7205r);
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
            lb5 lb5Var = lb5.f19503i;
            if (c0765ul == null) {
                k93Var.m6065c0(2084477372);
                lq3.m6935a(z ? s85.m9670q() : yy4.m12763q(), null, ob8.m7960d(lb5Var, 0.4f), f11317a, k93Var, 3504, 0);
                k93Var.m6090p(false);
                z2 = true;
            } else {
                k93Var.m6065c0(2084483042);
                z2 = true;
                vv6.m11119e(c0765ul, ob8.m7960d(lb5Var, 1.0f), tm1.f34371a, k93Var, (i2 & 14) | 25008, 232);
                k93Var.m6090p(false);
            }
            k93Var.m6090p(z2);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new fk2(c0765ul, z, ob5Var, i, (byte) 0);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final String m4124e(long j, boolean z) {
        return (z ? "≈ " : "").concat(fv7.m3686o(j));
    }

    /* JADX INFO: renamed from: f */
    public static final String m4125f(long j, k93 k93Var) {
        int i = j <= 2147483647L ? (int) j : ((int) (j % 100)) + 100;
        k93Var.m6061a0(-1589841138, k93Var.m6078j(ec4.f7506a));
        String strM6123L = ka5.m6123L((zs6) dt6.f6678b.getValue(), i, k93Var);
        k93Var.m6090p(false);
        return strM6123L;
    }
}
