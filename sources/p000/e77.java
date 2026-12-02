package p000;

import java.util.Locale;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e77 {

    /* JADX INFO: renamed from: a */
    public static final long f7279a = jo7.m5801h(4279045389L);

    /* JADX INFO: renamed from: b */
    public static final long f7280b = jo7.m5801h(4287401100L);

    /* JADX INFO: renamed from: c */
    public static final long f7281c = jo7.m5801h(4279966491L);

    /* JADX INFO: renamed from: d */
    public static final long f7282d = jo7.m5801h(4280821800L);

    /* JADX INFO: renamed from: e */
    public static final float f7283e = 48.0f;

    /* JADX INFO: renamed from: a */
    public static final void m2834a(w67 w67Var, w73 w73Var, k93 k93Var, int i) {
        String strM2880a;
        k93Var.m6067d0(1315430292);
        int i2 = (k93Var.m6074h(w67Var) ? 4 : 2) | i | (k93Var.m6074h(w73Var) ? 32 : 16);
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            boolean z = w67Var.f38300e;
            boolean z2 = w67Var.f38302g;
            if (z) {
                k93Var.m6065c0(1408129691);
                strM2880a = ec4.m2880a((dl8) gj8.f11268i.getValue(), new Object[0], k93Var);
            } else {
                k93Var.m6065c0(1408131129);
                strM2880a = ec4.m2880a((dl8) xj8.f40480q0.getValue(), new Object[0], k93Var);
            }
            k93Var.m6090p(false);
            boolean z3 = !z2;
            String str = w67Var.f38297b;
            if (nl8.m7654p0(str)) {
                str = w67Var.f38298c;
            }
            String str2 = strM2880a + " " + ((Object) str);
            ob5 ob5VarM2744b = lb5.f19503i;
            ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ds7.m2477S(ob8.m7964h(ob8.m7974r(ob5VarM2744b, 126.0f), 48.0f), "profile_connection_follow_".concat(w67Var.f38296a)), ot7.m8136b(28.0f)), w67Var.f38300e ? f7281c : bc1.f2451e, e65.f7205r);
            if (z2) {
                k93Var.m6065c0(1408147136);
                Object objM6051Q = k93Var.m6051Q();
                if (objM6051Q == ti1.f33974a) {
                    objM6051Q = new h67((byte) 8);
                    k93Var.m6083l0(objM6051Q);
                }
                ob5VarM2744b = e38.m2744b(ob5VarM2744b, false, (y73) objM6051Q);
            } else {
                k93Var.m6065c0(1408149692);
            }
            k93Var.m6090p(false);
            qp4.m8843b(w73Var, ob5VarM11969p.mo6714D(ob5VarM2744b), z3, str2, null, e72.m2831y(1184881322, new C0821w3(w67Var, strM2880a, (byte) 28), k93Var), k93Var, ((i2 >> 3) & 14) | 196608, 16);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new iw3(w67Var, w73Var, i, (byte) 21);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m2835b(f98 f98Var, int i, k93 k93Var, int i2) {
        ob5 ob5VarM6216A;
        qh1 qh1Var = fv7.f10073D;
        qh1 qh1Var2 = fv7.f10076G;
        qh1 qh1Var3 = fv7.f10074E;
        qh1 qh1Var4 = fv7.f10075F;
        kx0 kx0Var = fv7.f10117v;
        k93Var.m6067d0(201265912);
        int i3 = (k93Var.m6074h(f98Var) ? 4 : 2) | i2;
        if (k93Var.m6053T(i3 & 1, (i3 & 19) != 18)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
            byte b = 3;
            if (f98Var != null) {
                k93Var.m6065c0(143017288);
                ob5VarM6216A = kf2.m6216A(lb5Var, f98Var, k93Var, 70 | ((i3 << 3) & 112), 0);
                k93Var.m6090p(false);
            } else {
                k93Var.m6065c0(143017984);
                k93Var.m6090p(false);
                ob5VarM6216A = lb5Var;
            }
            ob5 ob5VarMo6714D = ob5VarM7962f.mo6714D(ob5VarM6216A);
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new h67((byte) 7);
                k93Var.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2743a = e38.m2743a(ob5VarMo6714D, (y73) objM6051Q);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, kx0Var, k93Var, 0);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM2743a);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            boolean z = k93Var.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var4, k93Var, xc1VarM11457a);
            tt4.m10372G(qh1Var3, k93Var, n16VarM6082l);
            ml1.m7232t(iHashCode, k93Var, qh1Var2, k93Var);
            tt4.m10372G(qh1Var, k93Var, ob5VarM11941P);
            k93Var.m6065c0(-529073531);
            int i4 = 0;
            while (i4 < i) {
                ob5 ob5VarM7964h = ob8.m7964h(ni0.m7531R(ob8.m7962f(lb5Var, 1.0f), 0.0f, 10.0f, 1), 48.0f);
                cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var, 48);
                int iHashCode2 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l2 = k93Var.m6082l();
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM7964h);
                ni1.f23866d.getClass();
                k93Var.m6071f0();
                int i5 = i4;
                if (k93Var.f17469S) {
                    k93Var.m6080k(dc4Var);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(qh1Var4, k93Var, cu7VarM628a);
                tt4.m10372G(qh1Var3, k93Var, n16VarM6082l2);
                ml1.m7232t(iHashCode2, k93Var, qh1Var2, k93Var);
                tt4.m10372G(qh1Var, k93Var, ob5VarM11941P2);
                ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 44.0f);
                mt7 mt7Var = ot7.f26218a;
                long j = f7282d;
                xo4.m12268c(k93Var, C0863x8.m11969p(ob5VarM7970n, j, mt7Var));
                xo4.m12268c(k93Var, ob8.m7974r(lb5Var, 14.0f));
                if4 if4Var = new if4(1.0f, true);
                xc1 xc1VarM11457a2 = wc1.m11457a(new C0964zz(8.0f, true, new fr2(b)), kx0Var, k93Var, 6);
                int iHashCode3 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l3 = k93Var.m6082l();
                ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, if4Var);
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(dc4Var);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(qh1Var4, k93Var, xc1VarM11457a2);
                tt4.m10372G(qh1Var3, k93Var, n16VarM6082l3);
                ml1.m7232t(iHashCode3, k93Var, qh1Var2, k93Var);
                tt4.m10372G(qh1Var, k93Var, ob5VarM11941P3);
                xo4.m12268c(k93Var, C0863x8.m11969p(ob8.m7964h(ob8.m7962f(lb5Var, 0.65f), 13.0f), j, ot7.m8136b(4.0f)));
                xo4.m12268c(k93Var, C0863x8.m11969p(ob8.m7964h(ob8.m7962f(lb5Var, 0.5f), 10.0f), j, ot7.m8136b(4.0f)));
                ov6.m8195w(k93Var, true, lb5Var, 12.0f, k93Var);
                xo4.m12268c(k93Var, C0863x8.m11969p(ob8.m7964h(ob8.m7974r(lb5Var, 126.0f), 48.0f), j, ot7.m8136b(28.0f)));
                k93Var.m6090p(true);
                i4 = i5 + 1;
                b = 3;
            }
            k93Var.m6090p(false);
            k93Var.m6090p(true);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new uq4(f98Var, i, i2, (byte) 2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m2836c(uk5 uk5Var, w73 w73Var, k93 k93Var, int i) {
        byte b;
        w73 w73Var2 = w73Var;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(1820929557);
        int i2 = i | (k93Var2.m6070f(uk5Var) ? 4 : 2) | (k93Var2.m6074h(w73Var2) ? 32 : 16);
        if (k93Var2.m6053T(i2 & 1, (i2 & 19) != 18)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7531R = ni0.m7531R(ob8.m7962f(lb5Var, 1.0f), 0.0f, 12.0f, 1);
            Object objM6051Q = k93Var2.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new h67((byte) 6);
                k93Var2.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2744b = e38.m2744b(ob5VarM7531R, false, (y73) objM6051Q);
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
            pw8.m8565b(m2839f(uk5Var, ec4.m2880a((dl8) tj8.f34153p.getValue(), new Object[0], k93Var2)), null, f7280b, qu4.m8959o(14), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(22), 0, false, 0, 0, null, null, k93Var, 24960, 48, 259946);
            if (z14.m12812k(uk5Var, sk5.f32500i)) {
                k93Var2 = k93Var;
                w73Var2 = w73Var;
                k93Var2.m6065c0(359684995);
                k93Var2.m6090p(false);
            } else {
                k93Var.m6065c0(359347684);
                k93Var2 = k93Var;
                w73Var2 = w73Var;
                qp4.m8843b(w73Var2, ni0.m7533T(lb5Var, 0.0f, 8.0f, 0.0f, 0.0f, 13), false, jd4.m5641b(mc4.f21259Da, new Object[0]), null, vv6.f37666n, k93Var2, ((i2 >> 3) & 14) | 196656, 20);
                k93Var2.m6090p(false);
            }
            b = 1;
            k93Var2.m6090p(true);
        } else {
            b = 1;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new vq4(uk5Var, w73Var2, i, b);
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x010e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0159  */
    /* JADX WARN: Code duplicated, block: B:49:0x015d  */
    /* JADX WARN: Code duplicated, block: B:52:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:53:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:60:0x0266  */
    /* JADX WARN: Code duplicated, block: B:63:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:65:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:68:0x0335  */
    /* JADX WARN: Code duplicated, block: B:70:0x034a  */
    /* JADX WARN: Code duplicated, block: B:72:0x034f  */
    /* JADX WARN: Code duplicated, block: B:77:0x035b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0367  */
    /* JADX WARN: Code duplicated, block: B:84:0x037f  */
    /* JADX WARN: Code duplicated, block: B:87:0x0392  */
    /* JADX WARN: Code duplicated, block: B:89:0x039e  */
    /* JADX WARN: Code duplicated, block: B:91:0x03e1  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static final void m2837d(w67 w67Var, final y73 y73Var, final y73 y73Var2, k93 k93Var, int i) {
        k93 k93Var2;
        final w67 w67Var2;
        final w67 w67Var3;
        boolean z;
        Object objM6051Q;
        C0769up c0769up;
        k93 k93Var3;
        String str;
        boolean z2;
        int i2;
        C0769up c0769up2;
        uk5 uk5Var;
        Object objM6051Q2;
        int i3;
        int i4;
        int i5;
        Object objM6051Q3;
        k93Var.m6067d0(-1131077228);
        int i6 = i | (k93Var.m6074h(w67Var) ? 4 : 2) | (k93Var.m6074h(y73Var) ? 32 : 16) | (k93Var.m6074h(y73Var2) ? 256 : 128);
        if (k93Var.m6053T(i6 & 1, (i6 & 147) != 146)) {
            k93Var.m6065c0(-338484317);
            String strM2880a = w67Var.f38297b;
            String str2 = w67Var.f38298c;
            if (nl8.m7654p0(strM2880a)) {
                k93Var.m6065c0(-338483389);
                strM2880a = nl8.m7654p0(str2) ? ec4.m2880a((dl8) gj8.f11286r.getValue(), new Object[0], k93Var) : str2;
                k93Var.m6090p(false);
            }
            k93Var.m6090p(false);
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM2477S = ds7.m2477S(ob8.m7962f(lb5Var, 1.0f), "profile_connection_".concat(w67Var.f38296a));
            C0890xz c0890xz = r00.f29642c;
            kx0 kx0Var = fv7.f10117v;
            xc1 xc1VarM11457a = wc1.m11457a(c0890xz, kx0Var, k93Var, 0);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM2477S);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            boolean z3 = k93Var.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z3) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var, xc1VarM11457a);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var, numValueOf);
            tt4.m10369D(k93Var);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P);
            ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
            String strM5641b = jd4.m5641b(mc4.f21832p9, strM2880a);
            tr7 tr7Var = new tr7(0);
            boolean z4 = (i6 & 112) == 32;
            int i7 = i6 & 14;
            if (i7 != 4) {
                w67Var3 = w67Var;
                boolean z5 = k93Var.m6074h(w67Var3);
                z = z4 | z5;
                objM6051Q = k93Var.m6051Q();
                c0769up = ti1.f33974a;
                if (z || objM6051Q == c0769up) {
                    final byte b = 0;
                    objM6051Q = new w73() { // from class: c77
                        @Override // p000.w73
                        /* JADX INFO: renamed from: b */
                        public final Object mo240b() {
                            byte b2 = b;
                            dc9 dc9Var = dc9.f5870a;
                            w67 w67Var4 = w67Var3;
                            y73 y73Var3 = y73Var;
                            switch (b2) {
                                case 0:
                                    y73Var3.mo37c(w67Var4.f38296a);
                                    break;
                                default:
                                    y73Var3.mo37c(w67Var4.f38296a);
                                    break;
                            }
                            return dc9Var;
                        }
                    };
                    k93Var.m6083l0(objM6051Q);
                }
                ob5 ob5VarM7966j = ob8.m7966j(ni0.m7531R(qp4.m8834C(ob5VarM7962f, 0.985f, false, strM5641b, tr7Var, (w73) objM6051Q, 2), 0.0f, 10.0f, 1), 48.0f, 0.0f, 2);
                cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var, 48);
                String str3 = strM2880a;
                int iHashCode2 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l2 = k93Var.m6082l();
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM7966j);
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(dc4Var);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var, cu7VarM628a);
                tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
                ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
                tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P2);
                ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob8.m7970n(lb5Var, 44.0f), ot7.f26218a), jo7.m5801h(4280558628L), e65.f7205r);
                s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
                int iHashCode3 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l3 = k93Var.m6082l();
                ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, ob5VarM11969p);
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(dc4Var);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var, s15VarM9036c);
                tt4.m10372G(qh1Var2, k93Var, n16VarM6082l3);
                ml1.m7232t(iHashCode3, k93Var, qh1Var3, k93Var);
                tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P3);
                String upperCase = nl8.m7637J0(1, str3).toUpperCase(Locale.ROOT);
                upperCase.getClass();
                q03 q03VarM1997D = cp4.m1997D(k93Var);
                long jM8959o = qu4.m8959o(18);
                long j = f7280b;
                w67Var2 = w67Var;
                pw8.m8565b(upperCase, null, j, jM8959o, null, null, q03VarM1997D, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
                k93Var3 = k93Var;
                str = w67Var2.f38299d;
                if (str != null || nl8.m7654p0(str)) {
                    z2 = false;
                    k93Var3.m6065c0(-1963519794);
                    k93Var3.m6090p(false);
                } else {
                    k93Var3.m6065c0(213751596);
                    l14.m6457d(w67Var2.f38299d, null, ob8.m7960d(lb5Var, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var, 12583344, 0, 8056);
                    k93Var3 = k93Var;
                    z2 = false;
                    k93Var3.m6090p(false);
                }
                k93Var3.m6090p(true);
                xo4.m12268c(k93Var3, ob8.m7974r(lb5Var, 14.0f));
                if4 if4Var = new if4(1.0f, true);
                xc1 xc1VarM11457a2 = wc1.m11457a(new C0964zz(4.0f, true, new fr2((byte) 3)), kx0Var, k93Var3, 6);
                int iHashCode4 = Long.hashCode(k93Var3.f17470T);
                n16 n16VarM6082l4 = k93Var3.m6082l();
                ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var3, if4Var);
                k93Var3.m6071f0();
                if (k93Var3.f17469S) {
                    k93Var3.m6080k(dc4Var);
                } else {
                    k93Var3.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var3, xc1VarM11457a2);
                tt4.m10372G(qh1Var2, k93Var3, n16VarM6082l4);
                ml1.m7232t(iHashCode4, k93Var3, qh1Var3, k93Var3);
                tt4.m10372G(qh1Var4, k93Var3, ob5VarM11941P4);
                i2 = z2;
                pw8.m8565b(str3, null, bc1.f2451e, qu4.m8959o(14), null, p13.f26602n, cp4.m1997D(k93Var3), 0L, null, null, qu4.m8959o(20), 2, false, 1, 0, null, null, k93Var3, 1597824, 25008, 239402);
                pw8.m8565b("@".concat(nl8.m7661w0(str2, "@")), null, j, qu4.m8959o(12), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(17), 2, false, 1, 0, null, null, k93Var, 24960, 25008, 239466);
                k93Var2 = k93Var;
                k93Var2.m6090p(true);
                if (w67Var2.f38301f) {
                    c0769up2 = c0769up;
                    k93Var2.m6065c0(-382783916);
                    k93Var2.m6090p(i2);
                } else {
                    k93Var2.m6065c0(-382928066);
                    xo4.m12268c(k93Var2, ob8.m7974r(lb5Var, 12.0f));
                    if ((i6 & 896) == 256) {
                        i3 = 1;
                    } else {
                        i3 = i2;
                    }
                    if (i7 != 4 || k93Var2.m6074h(w67Var2)) {
                        i4 = 1;
                    } else {
                        i4 = i2;
                    }
                    i5 = i3 | i4;
                    objM6051Q3 = k93Var2.m6051Q();
                    c0769up2 = c0769up;
                    if (i5 == 0 || objM6051Q3 == c0769up2) {
                        final byte b2 = 1;
                        objM6051Q3 = new w73() { // from class: c77
                            @Override // p000.w73
                            /* JADX INFO: renamed from: b */
                            public final Object mo240b() {
                                byte b3 = b2;
                                dc9 dc9Var = dc9.f5870a;
                                w67 w67Var4 = w67Var2;
                                y73 y73Var3 = y73Var2;
                                switch (b3) {
                                    case 0:
                                        y73Var3.mo37c(w67Var4.f38296a);
                                        break;
                                    default:
                                        y73Var3.mo37c(w67Var4.f38296a);
                                        break;
                                }
                                return dc9Var;
                            }
                        };
                        k93Var2.m6083l0(objM6051Q3);
                    }
                    m2834a(w67Var2, (w73) objM6051Q3, k93Var2, 8 | i7);
                    k93Var2.m6090p(i2);
                }
                k93Var2.m6090p(true);
                uk5Var = w67Var2.f38303h;
                if (uk5Var == null) {
                    k93Var2.m6065c0(1864074786);
                    k93Var2.m6090p(i2);
                } else {
                    k93Var2.m6065c0(1864074787);
                    String strM2839f = m2839f(uk5Var, ec4.m2880a((dl8) tj8.f34169x.getValue(), new Object[i2], k93Var2));
                    long jM5801h = jo7.m5801h(4294937483L);
                    q03 q03VarM1997D2 = cp4.m1997D(k93Var2);
                    long jM8959o2 = qu4.m8959o(11);
                    long jM8959o3 = qu4.m8959o(17);
                    ob5 ob5VarM7533T = ni0.m7533T(lb5Var, 58.0f, 0.0f, 0.0f, 8.0f, 6);
                    objM6051Q2 = k93Var2.m6051Q();
                    if (objM6051Q2 == c0769up2) {
                        objM6051Q2 = new h67((byte) 4);
                        k93Var2.m6083l0(objM6051Q2);
                    }
                    pw8.m8565b(strM2839f, e38.m2744b(ob5VarM7533T, i2, (y73) objM6051Q2), jM5801h, jM8959o2, null, null, q03VarM1997D2, 0L, null, null, jM8959o3, 0, false, 0, 0, null, null, k93Var2, 24960, 48, 259944);
                    k93Var2 = k93Var2;
                    k93Var2.m6090p(i2);
                }
                k93Var2.m6090p(true);
            } else {
                w67Var3 = w67Var;
            }
            z = z4 | z5;
            objM6051Q = k93Var.m6051Q();
            c0769up = ti1.f33974a;
            if (z) {
                final byte b3 = 0;
                objM6051Q = new w73() { // from class: c77
                    @Override // p000.w73
                    /* JADX INFO: renamed from: b */
                    public final Object mo240b() {
                        byte b4 = b3;
                        dc9 dc9Var = dc9.f5870a;
                        w67 w67Var4 = w67Var3;
                        y73 y73Var3 = y73Var;
                        switch (b4) {
                            case 0:
                                y73Var3.mo37c(w67Var4.f38296a);
                                break;
                            default:
                                y73Var3.mo37c(w67Var4.f38296a);
                                break;
                        }
                        return dc9Var;
                    }
                };
                k93Var.m6083l0(objM6051Q);
            } else {
                final byte b4 = 0;
                objM6051Q = new w73() { // from class: c77
                    @Override // p000.w73
                    /* JADX INFO: renamed from: b */
                    public final Object mo240b() {
                        byte b5 = b4;
                        dc9 dc9Var = dc9.f5870a;
                        w67 w67Var4 = w67Var3;
                        y73 y73Var3 = y73Var;
                        switch (b5) {
                            case 0:
                                y73Var3.mo37c(w67Var4.f38296a);
                                break;
                            default:
                                y73Var3.mo37c(w67Var4.f38296a);
                                break;
                        }
                        return dc9Var;
                    }
                };
                k93Var.m6083l0(objM6051Q);
            }
            ob5 ob5VarM7966j2 = ob8.m7966j(ni0.m7531R(qp4.m8834C(ob5VarM7962f, 0.985f, false, strM5641b, tr7Var, (w73) objM6051Q, 2), 0.0f, 10.0f, 1), 48.0f, 0.0f, 2);
            cu7 cu7VarM628a2 = au7.m628a(r00.f29640a, fv7.f10115t, k93Var, 48);
            String str4 = strM2880a;
            int iHashCode5 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l5 = k93Var.m6082l();
            ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var, ob5VarM7966j2);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, cu7VarM628a2);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l5);
            ml1.m7232t(iHashCode5, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P5);
            ob5 ob5VarM11969p2 = C0863x8.m11969p(e72.m2814h(ob8.m7970n(lb5Var, 44.0f), ot7.f26218a), jo7.m5801h(4280558628L), e65.f7205r);
            s15 s15VarM9036c2 = qz0.m9036c(fv7.f10109n, false);
            int iHashCode6 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l6 = k93Var.m6082l();
            ob5 ob5VarM11941P6 = C0863x8.m11941P(k93Var, ob5VarM11969p2);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, s15VarM9036c2);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l6);
            ml1.m7232t(iHashCode6, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P6);
            String upperCase2 = nl8.m7637J0(1, str4).toUpperCase(Locale.ROOT);
            upperCase2.getClass();
            q03 q03VarM1997D3 = cp4.m1997D(k93Var);
            long jM8959o4 = qu4.m8959o(18);
            long j2 = f7280b;
            w67Var2 = w67Var;
            pw8.m8565b(upperCase2, null, j2, jM8959o4, null, null, q03VarM1997D3, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
            k93Var3 = k93Var;
            str = w67Var2.f38299d;
            if (str != null) {
                z2 = false;
                k93Var3.m6065c0(-1963519794);
                k93Var3.m6090p(false);
            } else {
                z2 = false;
                k93Var3.m6065c0(-1963519794);
                k93Var3.m6090p(false);
            }
            k93Var3.m6090p(true);
            xo4.m12268c(k93Var3, ob8.m7974r(lb5Var, 14.0f));
            if4 if4Var2 = new if4(1.0f, true);
            xc1 xc1VarM11457a3 = wc1.m11457a(new C0964zz(4.0f, true, new fr2((byte) 3)), kx0Var, k93Var3, 6);
            int iHashCode7 = Long.hashCode(k93Var3.f17470T);
            n16 n16VarM6082l7 = k93Var3.m6082l();
            ob5 ob5VarM11941P7 = C0863x8.m11941P(k93Var3, if4Var2);
            k93Var3.m6071f0();
            if (k93Var3.f17469S) {
                k93Var3.m6080k(dc4Var);
            } else {
                k93Var3.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var3, xc1VarM11457a3);
            tt4.m10372G(qh1Var2, k93Var3, n16VarM6082l7);
            ml1.m7232t(iHashCode7, k93Var3, qh1Var3, k93Var3);
            tt4.m10372G(qh1Var4, k93Var3, ob5VarM11941P7);
            i2 = z2;
            pw8.m8565b(str4, null, bc1.f2451e, qu4.m8959o(14), null, p13.f26602n, cp4.m1997D(k93Var3), 0L, null, null, qu4.m8959o(20), 2, false, 1, 0, null, null, k93Var3, 1597824, 25008, 239402);
            pw8.m8565b("@".concat(nl8.m7661w0(str2, "@")), null, j2, qu4.m8959o(12), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(17), 2, false, 1, 0, null, null, k93Var, 24960, 25008, 239466);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
            if (w67Var2.f38301f) {
                k93Var2.m6065c0(-382928066);
                xo4.m12268c(k93Var2, ob8.m7974r(lb5Var, 12.0f));
                if ((i6 & 896) == 256) {
                    i3 = 1;
                } else {
                    i3 = i2;
                }
                if (i7 != 4) {
                    i4 = 1;
                } else {
                    i4 = 1;
                }
                i5 = i3 | i4;
                objM6051Q3 = k93Var2.m6051Q();
                c0769up2 = c0769up;
                if (i5 == 0) {
                    final byte b5 = 1;
                    objM6051Q3 = new w73() { // from class: c77
                        @Override // p000.w73
                        /* JADX INFO: renamed from: b */
                        public final Object mo240b() {
                            byte b6 = b5;
                            dc9 dc9Var = dc9.f5870a;
                            w67 w67Var4 = w67Var2;
                            y73 y73Var3 = y73Var2;
                            switch (b6) {
                                case 0:
                                    y73Var3.mo37c(w67Var4.f38296a);
                                    break;
                                default:
                                    y73Var3.mo37c(w67Var4.f38296a);
                                    break;
                            }
                            return dc9Var;
                        }
                    };
                    k93Var2.m6083l0(objM6051Q3);
                } else {
                    final byte b6 = 1;
                    objM6051Q3 = new w73() { // from class: c77
                        @Override // p000.w73
                        /* JADX INFO: renamed from: b */
                        public final Object mo240b() {
                            byte b7 = b6;
                            dc9 dc9Var = dc9.f5870a;
                            w67 w67Var4 = w67Var2;
                            y73 y73Var3 = y73Var2;
                            switch (b7) {
                                case 0:
                                    y73Var3.mo37c(w67Var4.f38296a);
                                    break;
                                default:
                                    y73Var3.mo37c(w67Var4.f38296a);
                                    break;
                            }
                            return dc9Var;
                        }
                    };
                    k93Var2.m6083l0(objM6051Q3);
                }
                m2834a(w67Var2, (w73) objM6051Q3, k93Var2, 8 | i7);
                k93Var2.m6090p(i2);
            } else {
                c0769up2 = c0769up;
                k93Var2.m6065c0(-382783916);
                k93Var2.m6090p(i2);
            }
            k93Var2.m6090p(true);
            uk5Var = w67Var2.f38303h;
            if (uk5Var == null) {
                k93Var2.m6065c0(1864074786);
                k93Var2.m6090p(i2);
            } else {
                k93Var2.m6065c0(1864074787);
                String strM2839f2 = m2839f(uk5Var, ec4.m2880a((dl8) tj8.f34169x.getValue(), new Object[i2], k93Var2));
                long jM5801h2 = jo7.m5801h(4294937483L);
                q03 q03VarM1997D4 = cp4.m1997D(k93Var2);
                long jM8959o5 = qu4.m8959o(11);
                long jM8959o6 = qu4.m8959o(17);
                ob5 ob5VarM7533T2 = ni0.m7533T(lb5Var, 58.0f, 0.0f, 0.0f, 8.0f, 6);
                objM6051Q2 = k93Var2.m6051Q();
                if (objM6051Q2 == c0769up2) {
                    objM6051Q2 = new h67((byte) 4);
                    k93Var2.m6083l0(objM6051Q2);
                }
                pw8.m8565b(strM2839f2, e38.m2744b(ob5VarM7533T2, i2, (y73) objM6051Q2), jM5801h2, jM8959o5, null, null, q03VarM1997D4, 0L, null, null, jM8959o6, 0, false, 0, 0, null, null, k93Var2, 24960, 48, 259944);
                k93Var2 = k93Var2;
                k93Var2.m6090p(i2);
            }
            k93Var2.m6090p(true);
        } else {
            k93Var2 = k93Var;
            w67Var2 = w67Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new rw6((byte) 2, i, w67Var2, y73Var, y73Var2);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m2838e(j77 j77Var, w73 w73Var, y73 y73Var, y73 y73Var2, w73 w73Var2, w73 w73Var3, float f, ob5 ob5Var, k93 k93Var, int i) {
        int i2;
        y73 y73Var3;
        ob5 ob5Var2;
        lb5 lb5Var;
        k93 k93Var2 = k93Var;
        j77Var.getClass();
        w73Var.getClass();
        y73Var.getClass();
        y73Var2.getClass();
        w73Var2.getClass();
        w73Var3.getClass();
        k93Var2.m6067d0(103157418);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var2.m6070f(j77Var) : k93Var2.m6074h(j77Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var2.m6074h(w73Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var2.m6074h(y73Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            y73Var3 = y73Var2;
            i2 |= k93Var2.m6074h(y73Var3) ? 2048 : 1024;
        } else {
            y73Var3 = y73Var2;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var2.m6074h(w73Var2) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i2 |= k93Var2.m6074h(w73Var3) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= k93Var2.m6064c(f) ? 1048576 : 524288;
        }
        int i3 = 12582912 | i2;
        if (k93Var2.m6053T(i3 & 1, (4793491 & i3) != 4793490)) {
            yi4 yi4VarM322a = aj4.m322a(0, 0, 3, k93Var2);
            int i4 = i3 & 14;
            ef5 ef5VarM4851u = i15.m4851u(j77Var, k93Var2);
            ef5 ef5VarM4851u2 = i15.m4851u(w73Var2, k93Var2);
            x67 x67Var = j77Var.f15864a;
            boolean zM6070f = k93Var2.m6070f(ef5VarM4851u) | k93Var2.m6070f(yi4VarM322a) | k93Var2.m6070f(ef5VarM4851u2);
            Object objM6051Q = k93Var2.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (zM6070f || objM6051Q == c0769up) {
                objM6051Q = new v24(yi4VarM322a, ef5VarM4851u, ef5VarM4851u2, null, (byte) 2);
                k93Var2.m6083l0(objM6051Q);
            }
            ni0.m7558l(yi4VarM322a, x67Var, (m83) objM6051Q, k93Var2);
            WeakHashMap weakHashMap = nn9.f24117w;
            float fM11163d = z14.m12814m(s05.m9513l(k93Var2).f24123f, k93Var2).m11163d() + 18.0f;
            float f2 = f7283e;
            float f3 = fM11163d + f2;
            f98 f98VarM7828c = o87.m7828c(j77Var.f15866c || j77Var.f15867d, k93Var2);
            lb5 lb5Var2 = lb5.f19503i;
            ob5 ob5VarM7960d = ob8.m7960d(lb5Var2, 1.0f);
            nk3 nk3Var = e65.f7205r;
            long j = f7279a;
            ob5 ob5VarM2477S = ds7.m2477S(C0863x8.m11969p(ob5VarM7960d, j, nk3Var), "profile_connections_screen");
            mx0 mx0Var = fv7.f10105j;
            s15 s15VarM9036c = qz0.m9036c(mx0Var, false);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM2477S);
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
            tt4.m10372G(qh1Var, k93Var2, s15VarM9036c);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var2, numValueOf);
            tt4.m10369D(k93Var2);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P);
            ob5 ob5VarM2477S2 = ds7.m2477S(ob8.m7960d(lb5Var2, 1.0f), "profile_connections_list");
            iw5 iw5Var = new iw5(24.0f, f3 + 24.0f, 24.0f, f + 28.0f);
            boolean zM6074h = (i4 == 4 || ((i3 & 8) != 0 && k93Var2.m6074h(j77Var))) | k93Var2.m6074h(f98VarM7828c) | ((458752 & i3) == 131072) | ((i3 & 896) == 256) | ((i3 & 7168) == 2048);
            Object objM6051Q2 = k93Var2.m6051Q();
            if (zM6074h || objM6051Q2 == c0769up) {
                lb5Var = lb5Var2;
                objM6051Q2 = new C0125d9(j77Var, f98VarM7828c, w73Var3, y73Var, y73Var3, (byte) 16);
                k93Var2.m6083l0(objM6051Q2);
            } else {
                lb5Var = lb5Var2;
            }
            lb5 lb5Var3 = lb5Var;
            zl5.m13026e(ob5VarM2477S2, yi4VarM322a, iw5Var, null, null, null, false, null, (y73) objM6051Q2, k93Var, 6, 504);
            k93Var2 = k93Var;
            ob5 ob5VarM7531R = ni0.m7531R(ni0.m7533T(j15.m5440H(C0863x8.m11969p(qp4.m8847f(ob8.m7962f(uz0.f36301a.m10834b(lb5Var3, mx0Var), 1.0f)), j, nk3Var)), 0.0f, 18.0f, 0.0f, 12.0f, 5), 24.0f, 0.0f, 2);
            s15 s15VarM9036c2 = qz0.m9036c(mx0Var, false);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM7531R);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var2, s15VarM9036c2);
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P2);
            ob5 ob5VarM2477S3 = ds7.m2477S(ob8.m7970n(lb5Var3, f2), "profile_connections_back");
            mt7 mt7Var = ot7.f26218a;
            qp4.m8843b(w73Var, kg3.m6292o(C0863x8.m11969p(e72.m2814h(ob5VarM2477S3, mt7Var), jo7.m5801h(4279505940L), nk3Var), 0.7f, bc1.m1005c(0.12f, bc1.f2451e), mt7Var), false, jd4.m5641b(mc4.f21653e0, new Object[0]), null, vv6.f37665m, k93Var2, ((i3 >> 3) & 14) | 196608, 20);
            k93Var2.m6090p(true);
            k93Var2.m6090p(true);
            ob5Var2 = lb5Var3;
        } else {
            k93Var2.m6056W();
            ob5Var2 = ob5Var;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new f16(j77Var, w73Var, y73Var, y73Var2, w73Var2, w73Var3, f, ob5Var2, i);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final String m2839f(uk5 uk5Var, String str) {
        if (z14.m12812k(uk5Var, qk5.f28926i)) {
            return jd4.m5641b(mc4.f21272E8, new Object[0]);
        }
        return z14.m12812k(uk5Var, sk5.f32500i) ? jd4.m5641b(mc4.f21261Dc, new Object[0]) : str;
    }
}
