package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class mk6 {

    /* JADX INFO: renamed from: a */
    public static final long f22379a = jo7.m5801h(4279308561L);

    /* JADX INFO: renamed from: b */
    public static final long f22380b = jo7.m5801h(4287203721L);

    /* JADX INFO: renamed from: c */
    public static final mt7 f22381c = ot7.m8137c(32.0f, 32.0f, 12);

    /* JADX INFO: renamed from: a */
    public static final void m7210a(final String str, final boolean z, final boolean z2, final boolean z3, final w73 w73Var, final ob5 ob5Var, k93 k93Var, final int i) {
        boolean z4;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(31194149);
        int i2 = (k93Var2.m6070f(str) ? 4 : 2) | i | (k93Var2.m6072g(z2) ? 256 : 128);
        if ((i & 3072) == 0) {
            i2 |= k93Var2.m6072g(z3) ? 2048 : 1024;
        }
        int i3 = i2 | (k93Var2.m6074h(w73Var) ? 16384 : 8192) | (k93Var2.m6070f(ob5Var) ? 131072 : 65536);
        if (k93Var2.m6053T(i3 & 1, (74899 & i3) != 74898)) {
            mt7 mt7VarM8136b = ot7.m8136b(100.0f);
            ob5 ob5VarM6292o = kg3.m6292o(C0863x8.m11969p(e72.m2814h(qp4.m8833B(ob8.m7964h(ob5Var, 56.0f), 0.97f, z2, str, new tr7(0), w73Var), mt7VarM8136b), z ? bc1.f2451e : jo7.m5801h(4280295456L), e65.f7205r), 0.7f, bc1.m1005c(z ? 0.0f : 0.08f, bc1.f2451e), mt7VarM8136b);
            boolean z5 = (i3 & 7168) == 2048;
            Object objM6051Q = k93Var2.m6051Q();
            if (z5 || objM6051Q == ti1.f33974a) {
                objM6051Q = new h20((byte) 26, z3);
                k93Var2.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2744b = e38.m2744b(ob5VarM6292o, false, (y73) objM6051Q);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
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
            tt4.m10372G(fv7.f10075F, k93Var2, s15VarM9036c);
            tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var2);
            tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
            lb5 lb5Var = lb5.f19503i;
            if (z3) {
                k93Var2.m6065c0(-1086519097);
                z4 = true;
                la7.m6675a(ob8.m7970n(lb5Var, 20.0f), bc1.f2448b, 2.0f, 0L, 0, 0.0f, k93Var2, 438, 56);
                k93Var2.m6090p(false);
            } else {
                z4 = true;
                k93Var2.m6065c0(-1086384123);
                pw8.m8565b(str, ni0.m7531R(lb5Var, 8.0f, 0.0f, 2), z ? bc1.f2448b : f22380b, qu4.m8959o(14), null, p13.f26603o, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 1, 0, null, null, k93Var, (i3 & 14) | 1597488, 24576, 245544);
                k93Var2 = k93Var;
                k93Var2.m6090p(false);
            }
            k93Var2.m6090p(z4);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: jk6
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    mk6.m7210a(str, z, z2, z3, w73Var, ob5Var, (k93) obj, i15.m4828F(i | 1));
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0525  */
    /* JADX WARN: Code duplicated, block: B:115:0x053f  */
    /* JADX WARN: Code duplicated, block: B:116:0x0541  */
    /* JADX WARN: Code duplicated, block: B:120:0x054a  */
    /* JADX WARN: Code duplicated, block: B:122:0x0568  */
    /* JADX WARN: Code duplicated, block: B:86:0x0422  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX INFO: renamed from: b */
    public static final void m7211b(ok6 ok6Var, y73 y73Var, w73 w73Var, ob5 ob5Var, boolean z, k93 k93Var, int i) {
        y73 y73Var2;
        w73 w73Var2;
        Object obj;
        nk6 nk6Var;
        int i2;
        dc4 dc4Var;
        float f;
        mc4 mc4Var;
        String strM5641b;
        Object objM6051Q;
        C0769up c0769up;
        boolean z2;
        boolean z3;
        ?? r13;
        Object objM6051Q2;
        k93 k93Var2 = k93Var;
        uk5 uk5Var = ok6Var.f25717d;
        y73Var.getClass();
        w73Var.getClass();
        k93Var2.m6067d0(1996341549);
        int i3 = i | (k93Var2.m6070f(ok6Var) ? 4 : 2) | (k93Var2.m6074h(y73Var) ? 32 : 16) | (k93Var2.m6074h(w73Var) ? 256 : 128) | 3072 | (k93Var2.m6072g(z) ? 16384 : 8192);
        if (k93Var2.m6053T(i3 & 1, (i3 & 9363) != 9362)) {
            nk6 nk6Var2 = ok6Var.f25714a;
            k93Var2.m6065c0(-1366143492);
            String strM2880a = nk6Var2.f24001e.f19410b;
            if (nl8.m7654p0(strM2880a)) {
                strM2880a = ec4.m2880a((dl8) gj8.f11286r.getValue(), new Object[0], k93Var2);
            }
            k93Var2.m6090p(false);
            boolean z4 = (!z || ok6Var.f25716c || ok6Var.f25718e) ? false : true;
            mc4 mc4VarM1356x = bv4.m1356x(uk5Var);
            if (!nk6Var2.f24002f) {
                mc4VarM1356x = null;
            }
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM2814h = e72.m2814h(ob8.m7962f(lb5Var, 1.0f), f22381c);
            nk3 nk3Var = e65.f7205r;
            ob5 ob5VarM7533T = ni0.m7533T(ni0.m7531R(j15.m5470z(ld0.m6747Q(C0863x8.m11969p(ob5VarM2814h, f22379a, nk3Var), ld0.m6740H(k93Var2), false, 14)), 24.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 18.0f, 7);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7533T);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z5 = k93Var2.f17469S;
            mc4 mc4Var2 = mc4VarM1356x;
            dc4 dc4Var2 = te4.f33812a0;
            if (z5) {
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
            ob5 ob5VarM7533T2 = ni0.m7533T(ob8.m7962f(lb5Var, 1.0f), 0.0f, 24.0f, 0.0f, 30.0f, 5);
            mx0 mx0Var = fv7.f10109n;
            String str = strM2880a;
            s15 s15VarM9036c = qz0.m9036c(mx0Var, false);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM7533T2);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var2);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var2, s15VarM9036c);
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P2);
            ob5 ob5VarM2814h2 = e72.m2814h(ob8.m7971o(lb5Var, 36.0f, 4.0f), ot7.m8136b(2.0f));
            long j = bc1.f2451e;
            qz0.m9034a(C0863x8.m11969p(ob5VarM2814h2, bc1.m1005c(0.5f, j), nk3Var), k93Var2, 0);
            k93Var2.m6090p(true);
            String strM2880a2 = ec4.m2880a((dl8) bk8.f2862f0.getValue(), new Object[]{str}, k93Var2);
            q03 q03VarM1997D = cp4.m1997D(k93Var2);
            long jM8959o = qu4.m8959o(21);
            long jM8959o2 = qu4.m8959o(28);
            p13 p13Var = p13.f26602n;
            mc4 mc4Var3 = mc4Var2;
            lb5 lb5Var2 = lb5Var;
            pw8.m8565b(strM2880a2, null, j, jM8959o, null, p13Var, q03VarM1997D, 0L, null, null, jM8959o2, 0, false, 0, 0, null, null, k93Var, 1597824, 48, 259882);
            ob5 ob5VarM8180h = ov6.m8180h(lb5Var2, 28.0f, k93Var, lb5Var2, 1.0f);
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var, 48);
            int iHashCode3 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l3 = k93Var.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, ob5VarM8180h);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var2);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, cu7VarM628a);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P3);
            ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob8.m7970n(lb5Var2, 72.0f), ot7.m8136b(20.0f)), jo7.m5801h(4280558628L), nk3Var);
            s15 s15VarM9036c2 = qz0.m9036c(mx0Var, false);
            int iHashCode4 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l4 = k93Var.m6082l();
            ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var, ob5VarM11969p);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var2);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, s15VarM9036c2);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l4);
            ml1.m7232t(iHashCode4, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P4);
            lq3.m6935a(yy4.m12763q(), null, ob8.m7970n(lb5Var2, 28.0f), f22380b, k93Var, 3504, 0);
            k93 k93Var3 = k93Var;
            if (nl8.m7654p0(nk6Var2.f24000d)) {
                nk6Var = nk6Var2;
                i2 = 0;
                dc4Var = dc4Var2;
                f = 28.0f;
                k93Var3.m6065c0(-596202603);
                k93Var3.m6090p(false);
            } else {
                k93Var3.m6065c0(-596408257);
                nk6Var = nk6Var2;
                i2 = 0;
                dc4Var = dc4Var2;
                f = 28.0f;
                l14.m6457d(nk6Var2.f24000d, ec4.m2880a((dl8) kk8.f18189h0.getValue(), new Object[0], k93Var3), ob8.m7960d(lb5Var2, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var, 12583296, 0, 8056);
                k93Var3 = k93Var;
                k93Var3.m6090p(false);
            }
            ov6.m8195w(k93Var3, true, lb5Var2, 20.0f, k93Var3);
            String str2 = nk6Var.f23999c;
            q03 q03VarM1997D2 = cp4.m1997D(k93Var3);
            long jM8959o3 = qu4.m8959o(18);
            long jM8959o4 = qu4.m8959o(26);
            eu7 eu7Var = eu7.f8415a;
            pw8.m8565b(str2, eu7Var.mo2574b(lb5Var2, 1.0f, true), j, jM8959o3, null, p13Var, q03VarM1997D2, 0L, null, new ir8(6), jM8959o4, 2, false, 3, 0, null, null, k93Var, 1597824, 25008, 238376);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
            C0769up c0769up2 = ti1.f33974a;
            if (uk5Var == null) {
                k93Var2.m6065c0(-55183944);
                k93Var2.m6090p(i2);
            } else {
                k93Var2.m6065c0(-55183943);
                if (mc4Var3 != null) {
                    mc4Var = mc4Var3;
                    strM5641b = jd4.m5641b(mc4Var, new Object[i2]);
                    if (strM5641b == null) {
                    }
                    long jM5801h = jo7.m5801h(4294941338L);
                    q03 q03VarM1997D3 = cp4.m1997D(k93Var2);
                    long jM8959o5 = qu4.m8959o(13);
                    long jM8959o6 = qu4.m8959o(20);
                    ob5 ob5VarM7533T3 = ni0.m7533T(lb5Var2, 0.0f, 18.0f, 0.0f, 0.0f, 13);
                    objM6051Q = k93Var2.m6051Q();
                    if (objM6051Q == c0769up2) {
                        objM6051Q = new lk6(i2);
                        k93Var2.m6083l0(objM6051Q);
                    }
                    ob5 ob5VarM2744b = e38.m2744b(ob5VarM7533T3, i2, (y73) objM6051Q);
                    mc4Var3 = mc4Var;
                    lb5Var2 = lb5Var2;
                    pw8.m8565b(strM5641b, ob5VarM2744b, jM5801h, jM8959o5, null, null, q03VarM1997D3, 0L, null, null, jM8959o6, 0, false, 0, 0, null, null, k93Var, 24960, 48, 259944);
                    k93Var2 = k93Var;
                    k93Var2.m6090p(i2);
                } else {
                    mc4Var = mc4Var3;
                }
                if (uk5Var.equals(qk5.f28926i)) {
                    strM5641b = jd4.m5641b(mc4.f21302G8, new Object[i2]);
                } else if (uk5Var.equals(sk5.f32500i)) {
                    strM5641b = jd4.m5641b(mc4.f21261Dc, new Object[i2]);
                } else if (uk5Var instanceof pk5) {
                    int i4 = ((pk5) uk5Var).f27406i;
                    strM5641b = (i4 == 400 || i4 == 403) ? jd4.m5641b(mc4.f21730j2, new Object[i2]) : jd4.m5641b(mc4.f21537W3, new Object[i2]);
                } else {
                    strM5641b = jd4.m5641b(mc4.f21537W3, new Object[i2]);
                }
                long jM5801h2 = jo7.m5801h(4294941338L);
                q03 q03VarM1997D4 = cp4.m1997D(k93Var2);
                long jM8959o7 = qu4.m8959o(13);
                long jM8959o8 = qu4.m8959o(20);
                ob5 ob5VarM7533T4 = ni0.m7533T(lb5Var2, 0.0f, 18.0f, 0.0f, 0.0f, 13);
                objM6051Q = k93Var2.m6051Q();
                if (objM6051Q == c0769up2) {
                    objM6051Q = new lk6(i2);
                    k93Var2.m6083l0(objM6051Q);
                }
                ob5 ob5VarM2744b2 = e38.m2744b(ob5VarM7533T4, i2, (y73) objM6051Q);
                mc4Var3 = mc4Var;
                lb5Var2 = lb5Var2;
                pw8.m8565b(strM5641b, ob5VarM2744b2, jM5801h2, jM8959o7, null, null, q03VarM1997D4, 0L, null, null, jM8959o8, 0, false, 0, 0, null, null, k93Var, 24960, 48, 259944);
                k93Var2 = k93Var;
                k93Var2.m6090p(i2);
            }
            ob5 ob5VarM8180h2 = ov6.m8180h(lb5Var2, f, k93Var2, lb5Var2, 1.0f);
            cu7 cu7VarM628a2 = au7.m628a(new C0964zz(8.0f, true, new fr2((byte) 3)), fv7.f10114s, k93Var2, 6);
            int iHashCode5 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l5 = k93Var2.m6082l();
            ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var2, ob5VarM8180h2);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var2, cu7VarM628a2);
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l5);
            ml1.m7232t(iHashCode5, k93Var2, qh1Var3, k93Var2);
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P5);
            String strM2880a3 = ec4.m2880a(mc4Var3 != null ? (dl8) oj8.f25645c0.getValue() : (dl8) kk8.f18182e.getValue(), new Object[i2], k93Var2);
            ?? r0 = (k93Var2.m6074h(nk6Var) ? 1 : 0) | ((i3 & 896) == 256 ? 1 : i2);
            int i5 = i3 & 112;
            ?? r1 = r0 | (i5 == 32 ? 1 : i2);
            Object objM6051Q3 = k93Var2.m6051Q();
            if (r1 == 0) {
                c0769up = c0769up2;
                if (objM6051Q3 != c0769up) {
                    y73Var2 = y73Var;
                    w73Var2 = w73Var;
                }
                ob5 ob5VarMo2574b = eu7Var.mo2574b(lb5Var2, 1.0f, true);
                z2 = z4;
                m7210a(strM2880a3, false, z2, false, (w73) objM6051Q3, ob5VarMo2574b, k93Var2, 3120);
                if (mc4Var3 == null) {
                    k93Var2.m6065c0(-1676206675);
                    String strM2880a4 = ec4.m2880a((dl8) bk8.f2870j0.getValue(), new Object[i2], k93Var2);
                    boolean z6 = ok6Var.f25716c;
                    if (i5 == 32) {
                        r13 = 1;
                    } else {
                        r13 = i2;
                    }
                    objM6051Q2 = k93Var2.m6051Q();
                    if (r13 == 0 || objM6051Q2 == c0769up) {
                        objM6051Q2 = new C0313id(y73Var2, (byte) 16);
                        k93Var2.m6083l0(objM6051Q2);
                    }
                    w73 w73Var3 = (w73) objM6051Q2;
                    z3 = true;
                    m7210a(strM2880a4, true, z2, z6, w73Var3, eu7Var.mo2574b(lb5Var2, 1.0f, true), k93Var2, 48);
                    k93Var2.m6090p(i2);
                } else {
                    z3 = true;
                    k93Var2.m6065c0(-1675969308);
                    k93Var2.m6090p(i2);
                }
                k93Var2.m6090p(z3);
                k93Var2.m6090p(z3);
                obj = lb5Var2;
            } else {
                c0769up = c0769up2;
            }
            y73Var2 = y73Var;
            w73Var2 = w73Var;
            objM6051Q3 = new qw4((Object) nk6Var, (Object) w73Var2, (Object) y73Var2, (byte) 12);
            k93Var2.m6083l0(objM6051Q3);
            ob5 ob5VarMo2574b2 = eu7Var.mo2574b(lb5Var2, 1.0f, true);
            z2 = z4;
            m7210a(strM2880a3, false, z2, false, (w73) objM6051Q3, ob5VarMo2574b2, k93Var2, 3120);
            if (mc4Var3 == null) {
                k93Var2.m6065c0(-1676206675);
                String strM2880a5 = ec4.m2880a((dl8) bk8.f2870j0.getValue(), new Object[i2], k93Var2);
                boolean z7 = ok6Var.f25716c;
                if (i5 == 32) {
                    r13 = 1;
                } else {
                    r13 = i2;
                }
                objM6051Q2 = k93Var2.m6051Q();
                if (r13 == 0) {
                    objM6051Q2 = new C0313id(y73Var2, (byte) 16);
                    k93Var2.m6083l0(objM6051Q2);
                } else {
                    objM6051Q2 = new C0313id(y73Var2, (byte) 16);
                    k93Var2.m6083l0(objM6051Q2);
                }
                w73 w73Var4 = (w73) objM6051Q2;
                z3 = true;
                m7210a(strM2880a5, true, z2, z7, w73Var4, eu7Var.mo2574b(lb5Var2, 1.0f, true), k93Var2, 48);
                k93Var2.m6090p(i2);
            } else {
                z3 = true;
                k93Var2.m6065c0(-1675969308);
                k93Var2.m6090p(i2);
            }
            k93Var2.m6090p(z3);
            k93Var2.m6090p(z3);
            obj = lb5Var2;
        } else {
            y73Var2 = y73Var;
            w73Var2 = w73Var;
            k93Var2.m6056W();
            obj = ob5Var;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new gg3(ok6Var, y73Var2, w73Var2, obj, z, i, (byte) 2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m7212c(ok6 ok6Var, y73 y73Var, w73 w73Var, y73 y73Var2, k93 k93Var, int i) {
        Boolean bool;
        k93 k93Var2 = k93Var;
        boolean z = ok6Var.f25718e;
        y73Var.getClass();
        w73Var.getClass();
        y73Var2.getClass();
        k93Var2.m6067d0(783537683);
        int i2 = i | (k93Var2.m6070f(ok6Var) ? 4 : 2) | (k93Var2.m6074h(y73Var) ? 32 : 16) | (k93Var2.m6074h(w73Var) ? 256 : 128) | (k93Var2.m6074h(y73Var2) ? 2048 : 1024);
        if (k93Var2.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            k93Var2.m6061a0(1360443621, ok6Var.f25714a.f23997a);
            ef5 ef5VarM4851u = i15.m4851u(Boolean.valueOf(ok6Var.f25716c && !z), k93Var2);
            boolean zM6070f = k93Var2.m6070f(ef5VarM4851u);
            Object objM6051Q = k93Var2.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (zM6070f || objM6051Q == c0769up) {
                objM6051Q = new v26(ef5VarM4851u, (byte) 7);
                k93Var2.m6083l0(objM6051Q);
            }
            c98 c98VarM4224C = gp4.m4224C((y73) objM6051Q, k93Var2, 6, 0);
            bz0 bz0VarM5341K = iz1.m5341K(c98VarM4224C, k93Var2, 0);
            ef5 ef5VarM4851u2 = i15.m4851u(y73Var2, k93Var);
            Boolean boolValueOf = Boolean.valueOf(z);
            int i3 = i2 & 14;
            boolean zM6070f2 = (i3 == 4) | k93Var2.m6070f(bz0VarM5341K) | k93Var2.m6070f(ef5VarM4851u2);
            Object objM6051Q2 = k93Var2.m6051Q();
            if (zM6070f2 || objM6051Q2 == c0769up) {
                bool = boolValueOf;
                C0872xh c0872xh = new C0872xh(ok6Var, bz0VarM5341K, ef5VarM4851u2, null, (byte) 27);
                k93Var2.m6083l0(c0872xh);
                objM6051Q2 = c0872xh;
            } else {
                bool = boolValueOf;
            }
            ni0.m7556k((m83) objM6051Q2, k93Var2, bool);
            long jM1005c = bc1.m1005c(0.55f, bc1.f2448b);
            boolean zM6070f3 = k93Var2.m6070f(ef5VarM4851u) | (i3 == 4);
            Object objM6051Q3 = k93Var2.m6051Q();
            if (zM6070f3 || objM6051Q3 == c0769up) {
                objM6051Q3 = new kk6(ok6Var, ef5VarM4851u, (byte) 0);
                k93Var2.m6083l0(objM6051Q3);
            }
            iz1.m5362i(w73Var, c98VarM4224C, bz0VarM5341K, null, (w73) objM6051Q3, 0.0f, false, f22381c, f22379a, 0L, jM1005c, null, new ff6((byte) 4), null, e72.m2831y(2019373676, new kh4(ok6Var, y73Var, bz0VarM5341K, w73Var, (byte) 10), k93Var2), k93Var, ((i2 >> 6) & 14) | 113246208, 197040, 18024);
            k93Var2 = k93Var;
            k93Var2.m6090p(false);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new d20((Object) ok6Var, (Object) y73Var, (Object) w73Var, (Object) y73Var2, i, (byte) 28);
        }
    }
}
