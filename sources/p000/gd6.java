package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gd6 {

    /* JADX INFO: renamed from: a */
    public static final mt7 f10936a = ot7.m8137c(40.0f, 40.0f, 12);

    /* JADX INFO: renamed from: b */
    public static final long f10937b = jo7.m5801h(4279308561L);

    /* JADX INFO: renamed from: c */
    public static final long f10938c = jo7.m5801h(4287795341L);

    /* JADX INFO: renamed from: d */
    public static final List f10939d = zl5.m13005E(new bc1(jo7.m5801h(4293244002L)), new bc1(jo7.m5801h(4292583532L)), new bc1(jo7.m5801h(4291923045L)));

    /* JADX INFO: renamed from: e */
    public static final List f10940e = zl5.m13005E(new pe8(jo7.m5801h(4285355319L), -4770212723384637194L, 1.5f, 1.05f, 0.5f), new pe8(jo7.m5801h(4285284917L), 4579260103036093071L, 1.5f, 1.0f, 0.34f));

    /* JADX INFO: renamed from: f */
    public static final rp8 f10941f = new rp8(new v96(13));

    /* JADX INFO: renamed from: a */
    public static final void m4039a(hd6 hd6Var, w73 w73Var, w73 w73Var2, k93 k93Var, int i) {
        int i2;
        String strM2880a;
        boolean z;
        boolean z2;
        lb5 lb5Var;
        int i3;
        k93 k93Var2 = k93Var;
        boolean z3 = hd6Var.f12578e;
        k93Var2.m6067d0(2052267302);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var2.m6070f(hd6Var) : k93Var2.m6074h(hd6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var2.m6074h(w73Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var2.m6074h(w73Var2) ? 256 : 128;
        }
        int i4 = i2;
        if (k93Var2.m6053T(i4 & 1, (i4 & 147) != 146)) {
            boolean z4 = hd6Var.f12577d;
            String str = hd6Var.f12576c;
            boolean z5 = !z3;
            if (z3) {
                k93Var2.m6065c0(838899413);
                strM2880a = ec4.m2880a((dl8) kk8.f18136F.getValue(), new Object[0], k93Var2);
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(838904028);
                strM2880a = ec4.m2880a((dl8) oj8.f25596A0.getValue(), new Object[0], k93Var2);
                k93Var2.m6090p(false);
            }
            lb5 lb5Var2 = lb5.f19503i;
            qp4.m8843b(w73Var, ob8.m7964h(ob8.m7962f(lb5Var2, 1.0f), 56.0f), z5, null, null, e72.m2831y(-2106941488, new C0793vc(strM2880a, (byte) 15), k93Var2), k93Var2, ((i4 >> 3) & 14) | 196656, 24);
            ob5 ob5VarM8180h = ov6.m8180h(lb5Var2, 20.0f, k93Var2, lb5Var2, 1.0f);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM8180h);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z6 = k93Var2.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z6) {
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
            if (z4) {
                k93Var2.m6065c0(-1193485903);
                cu7 cu7VarM628a = au7.m628a(r00.f29643d, fv7.f10115t, k93Var2, 54);
                int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l2 = k93Var2.m6082l();
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, lb5Var2);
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
                z = false;
                la7.m6675a(ob8.m7970n(lb5Var2, 12.0f), f10938c, 1.5f, 0L, 0, 0.0f, k93Var, 438, 56);
                k93Var2 = k93Var;
                xo4.m12268c(k93Var2, ob8.m7974r(lb5Var2, 8.0f));
                m4041c(ec4.m2880a((dl8) gk8.f11386b.getValue(), new Object[0], k93Var2), k93Var2, 0);
                k93Var2.m6090p(true);
                k93Var2.m6090p(false);
            } else {
                z = false;
                if (str == null || nl8.m7654p0(str)) {
                    k93Var2.m6065c0(-1192994398);
                    k93Var2.m6090p(false);
                } else {
                    k93Var2.m6065c0(-1839601777);
                    m4041c(ec4.m2880a((dl8) xj8.f40423I0.getValue(), new Object[]{str}, k93Var2), k93Var2, 0);
                    k93Var2.m6090p(false);
                }
            }
            k93Var2.m6090p(true);
            String str2 = hd6Var.f12579f;
            if (str2 == null) {
                k93Var2.m6065c0(237499316);
                k93Var2.m6090p(z);
                lb5Var = lb5Var2;
                i3 = i4;
                z2 = z3;
            } else {
                k93Var2.m6065c0(237499317);
                long jM5801h = jo7.m5801h(4294947763L);
                q03 q03VarM1997D = cp4.m1997D(k93Var2);
                long jM8959o = qu4.m8959o(12);
                long jM8959o2 = qu4.m8959o(18);
                ob5 ob5VarM7533T = ni0.m7533T(ob8.m7962f(lb5Var2, 1.0f), 0.0f, 12.0f, 0.0f, 0.0f, 13);
                Object objM6051Q = k93Var2.m6051Q();
                if (objM6051Q == ti1.f33974a) {
                    objM6051Q = new ec6((byte) 8);
                    k93Var2.m6083l0(objM6051Q);
                }
                z2 = z3;
                lb5Var = lb5Var2;
                i3 = i4;
                pw8.m8565b(str2, e38.m2744b(ob5VarM7533T, false, (y73) objM6051Q), jM5801h, jM8959o, null, null, q03VarM1997D, 0L, null, new ir8(3), jM8959o2, 0, false, 0, 0, null, null, k93Var, 24960, 48, 258920);
                k93Var2 = k93Var;
                k93Var2.m6090p(false);
            }
            if (z4 || !(str == null || nl8.m7654p0(str))) {
                k93Var2.m6065c0(238183580);
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(237869147);
                qp4.m8843b(w73Var2, ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 48.0f), !z2, null, null, x11.f39559h, k93Var2, ((i3 >> 6) & 14) | 196656, 24);
                k93Var2.m6090p(false);
            }
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0727tk((Object) hd6Var, w73Var, (Object) w73Var2, i, (byte) 20);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m4040b(int i, k93 k93Var) {
        k93Var.m6067d0(747981572);
        if (k93Var.m6053T(i & 1, i != 0)) {
            ob5 ob5VarM7970n = ob8.m7970n(lb5.f19503i, 22.0f);
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (objM6051Q == c0769up) {
                objM6051Q = new ec6((byte) 6);
                k93Var.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2744b = e38.m2744b(ob5VarM7970n, false, (y73) objM6051Q);
            Object objM6051Q2 = k93Var.m6051Q();
            if (objM6051Q2 == c0769up) {
                objM6051Q2 = new ec6((byte) 7);
                k93Var.m6083l0(objM6051Q2);
            }
            z14.m12803a(ob5VarM2744b, (y73) objM6051Q2, k93Var, 48);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new yi5(i, (byte) 28);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m4041c(String str, k93 k93Var, int i) {
        k93Var.m6067d0(-67976845);
        int i2 = i | (k93Var.m6070f(str) ? 4 : 2);
        if (k93Var.m6053T(i2 & 1, (i2 & 3) != 2)) {
            q03 q03VarM1997D = cp4.m1997D(k93Var);
            pw8.m8565b(str, null, f10938c, qu4.m8959o(14), null, null, q03VarM1997D, 0L, null, new ir8(3), qu4.m8959o(22), 0, false, 0, 0, null, null, k93Var, (i2 & 14) | 24960, 48, 258922);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0239gd(str, i, (byte) 12);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m4042d(final int i, final int i2, final int i3, k93 k93Var) {
        k93Var.m6067d0(-795730223);
        int i4 = (k93Var.m6066d(i) ? 4 : 2) | i3 | (k93Var.m6066d(i2) ? 32 : 16);
        if (k93Var.m6053T(i4 & 1, (i4 & 19) != 18)) {
            ob5 ob5VarM7964h = ob8.m7964h(ob8.m7962f(lb5.f19503i, 1.0f), 32.0f);
            int i5 = i4 & 14;
            int i6 = i4 & 112;
            boolean z = (i5 == 4) | (i6 == 32);
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (z || objM6051Q == c0769up) {
                objM6051Q = new ed6(i, i2, (byte) 0);
                k93Var.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2744b = e38.m2744b(ob5VarM7964h, false, (y73) objM6051Q);
            boolean z2 = (i5 == 4) | (i6 == 32);
            Object objM6051Q2 = k93Var.m6051Q();
            if (z2 || objM6051Q2 == c0769up) {
                objM6051Q2 = new ed6(i, i2, (byte) 1);
                k93Var.m6083l0(objM6051Q2);
            }
            z14.m12803a(ob5VarM2744b, (y73) objM6051Q2, k93Var, 0);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83(i, i2, i3) { // from class: fd6

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ int f9239i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ byte f9240j;

                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM4828F = i15.m4828F(1);
                    gd6.m4042d(this.f9239i, this.f9240j, iM4828F, (k93) obj);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m4043e(hd6 hd6Var, w73 w73Var, w73 w73Var2, ob5 ob5Var, k93 k93Var, int i) {
        k93 k93Var2;
        w73 w73Var3;
        w73 w73Var4;
        hd6 hd6Var2;
        ob5 ob5Var2;
        w73Var.getClass();
        w73Var2.getClass();
        k93Var.m6067d0(-1633081196);
        int i2 = i | (k93Var.m6070f(hd6Var) ? 4 : 2) | (k93Var.m6074h(w73Var) ? 32 : 16) | (k93Var.m6074h(w73Var2) ? 256 : 128) | 3072;
        if (k93Var.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM5965v = k15.m5965v(e72.m2814h(ob8.m7962f(lb5Var, 1.0f), f10936a), f10937b, f10940e, null, 12);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM5965v);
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
            tt4.m10372G(qh1Var, k93Var, s15VarM9036c);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var, numValueOf);
            tt4.m10369D(k93Var);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P);
            ob5 ob5VarM7532S = ni0.m7532S(j15.m5470z(ld0.m6747Q(ob8.m7962f(lb5Var, 1.0f), ld0.m6740H(k93Var), false, 14)), 22.0f, 23.0f, 22.0f, 20.0f);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var, 0);
            int iHashCode2 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l2 = k93Var.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM7532S);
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
            ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
            s15 s15VarM9036c2 = qz0.m9036c(fv7.f10109n, false);
            int iHashCode3 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l3 = k93Var.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, ob5VarM7962f);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, s15VarM9036c2);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P3);
            qz0.m9034a(C0863x8.m11969p(ob8.m7971o(lb5Var, 38.0f, 3.0f), jo7.m5801h(4286940549L), ot7.m8136b(2.0f)), k93Var, 0);
            ov6.m8170A(k93Var, true, lb5Var, 40.0f, k93Var);
            m4040b(0, k93Var);
            xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 20.0f));
            String strM2880a = ec4.m2880a((dl8) gj8.f11272k.getValue(), new Object[0], k93Var);
            long j = bc1.f2451e;
            pw8.m8565b(strM2880a, null, j, qu4.m8959o(20), null, p13.f26603o, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(26), 0, false, 0, 0, null, null, k93Var, 1597824, 48, 259882);
            pw8.m8565b(ec4.m2880a(hd6Var.f12580g == e19.f7038m ? (dl8) xj8.f40491w.getValue() : (dl8) xj8.f40406A.getValue(), new Object[0], k93Var), null, j, qu4.m8959o(20), null, null, cp4.m1996C(k93Var), 0L, null, null, qu4.m8959o(26), 0, false, 0, 0, null, null, k93Var, 24960, 48, 259946);
            xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 20.0f));
            byte b = hd6Var.f12575b;
            if (b < 1) {
                b = 1;
            }
            int iM7752k = nv4.m7752k(hd6Var.f12574a, 0, b);
            String strM2880a2 = ec4.m2880a((dl8) gj8.f11282p.getValue(), new Object[]{Integer.valueOf(iM7752k), Integer.valueOf(b)}, k93Var);
            q03 q03VarM1997D = cp4.m1997D(k93Var);
            long jM8959o = qu4.m8959o(14);
            long jM8959o2 = qu4.m8959o(22);
            long j2 = f10938c;
            ob5Var2 = lb5Var;
            pw8.m8565b(strM2880a2, null, j2, jM8959o, null, null, q03VarM1997D, 0L, null, null, jM8959o2, 0, false, 0, 0, null, null, k93Var, 24960, 48, 259946);
            xo4.m12268c(k93Var, ob8.m7964h(ob5Var2, 20.0f));
            m4042d(iM7752k, b, 0, k93Var);
            xo4.m12268c(k93Var, ob8.m7964h(ob5Var2, 20.0f));
            pw8.m8565b(jd4.m5641b(mc4.f21849qa, new Object[0]) + ec4.m2880a((dl8) xj8.f40427K0.getValue(), new Object[0], k93Var), null, j2, qu4.m8959o(14), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(26), 0, false, 0, 0, null, null, k93Var, 24960, 48, 259946);
            k93Var2 = k93Var;
            xo4.m12268c(k93Var2, ob8.m7964h(ob5Var2, 24.0f));
            hd6Var2 = hd6Var;
            w73Var4 = w73Var;
            w73Var3 = w73Var2;
            m4039a(hd6Var2, w73Var4, w73Var3, k93Var2, i2 & 1022);
            k93Var2.m6090p(true);
            k93Var2.m6090p(true);
        } else {
            k93Var2 = k93Var;
            w73Var3 = w73Var2;
            w73Var4 = w73Var;
            hd6Var2 = hd6Var;
            k93Var2.m6056W();
            ob5Var2 = ob5Var;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new d20((Object) hd6Var2, w73Var4, (Object) w73Var3, (Object) ob5Var2, i, (byte) 25);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m4044f(hd6 hd6Var, w73 w73Var, w73 w73Var2, w73 w73Var3, k93 k93Var, int i) {
        w73Var.getClass();
        w73Var2.getClass();
        w73Var3.getClass();
        k93Var.m6067d0(-2074155847);
        int i2 = i | (k93Var.m6070f(hd6Var) ? 4 : 2) | (k93Var.m6074h(w73Var) ? 32 : 16) | (k93Var.m6074h(w73Var2) ? 256 : 128) | (k93Var.m6074h(w73Var3) ? 2048 : 1024);
        if (k93Var.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            iz1.m5362i(w73Var3, gp4.m4224C(null, k93Var, 6, 2), null, null, null, 0.0f, false, f10936a, bc1.f2454h, bc1.f2451e, 0L, null, new yi5((byte) 29), null, e72.m2831y(1455582413, new C0645rc((Object) hd6Var, (Object) w73Var, (Object) w73Var2, (byte) 22), k93Var), k93Var, ((i2 >> 9) & 14) | 918552576, 196998, 18556);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new d20((Object) hd6Var, w73Var, (Object) w73Var2, (Object) w73Var3, i, (byte) 24);
        }
    }
}
