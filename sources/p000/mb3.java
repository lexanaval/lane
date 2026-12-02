package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class mb3 {

    /* JADX INFO: renamed from: a */
    public static final long f21147a = jo7.m5801h(4279045389L);

    /* JADX INFO: renamed from: b */
    public static final long f21148b = jo7.m5801h(4288124823L);

    /* JADX INFO: renamed from: c */
    public static final ot1 f21149c = new ot1(0.16f, 1.0f, 0.3f, 1.0f);

    /* JADX INFO: renamed from: d */
    public static final List f21150d = zl5.m13005E(new pe8(jo7.m5801h(4287664272L), 4541069575963195474L, 1.2f, 0.92f, 0.54f), new pe8(jo7.m5801h(4286085240L), 4578539527778127053L, 0.98f, 0.75f, 0.18f));

    /* JADX INFO: renamed from: a */
    public static final void m7134a(final db3 db3Var, final w73 w73Var, final w73 w73Var2, ob5 ob5Var, final boolean z, final String str, boolean z2, k93 k93Var, int i) {
        ob5 ob5Var2;
        w73Var.getClass();
        w73Var2.getClass();
        k93Var.m6067d0(-1320046821);
        int i2 = i | (k93Var.m6070f(db3Var) ? 4 : 2) | (k93Var.m6074h(w73Var) ? 32 : 16) | (k93Var.m6074h(w73Var2) ? 256 : 128) | 3072 | (k93Var.m6072g(z) ? 16384 : 8192) | (k93Var.m6070f(str) ? 131072 : 65536) | (k93Var.m6072g(z2) ? 1048576 : 524288) | 12582912;
        if (k93Var.m6053T(i2 & 1, (4793491 & i2) != 4793490)) {
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (objM6051Q == obj) {
                objM6051Q = i15.m4847q(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q);
            }
            ef5 ef5Var = (ef5) objM6051Q;
            Object objM6051Q2 = k93Var.m6051Q();
            if (objM6051Q2 == obj) {
                objM6051Q2 = new a53(ef5Var, (byte) 5);
                k93Var.m6083l0(objM6051Q2);
            }
            fy5.m3817f(dc9.f5870a, null, (y73) objM6051Q2, k93Var, 390);
            k93Var.m6065c0(-1549627015);
            Object obj2 = db3Var.f5796a;
            boolean z3 = z2 && ((Boolean) ef5Var.getValue()).booleanValue();
            boolean zM6070f = k93Var.m6070f(obj2);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6070f || objM6051Q3 == obj) {
                objM6051Q3 = new cb3();
                k93Var.m6083l0(objM6051Q3);
            }
            cb3 cb3Var = (cb3) objM6051Q3;
            boolean zM6070f2 = k93Var.m6070f(obj2);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q4 == obj) {
                objM6051Q4 = new gy5(0.0f);
                k93Var.m6083l0(objM6051Q4);
            }
            final gy5 gy5Var = (gy5) objM6051Q4;
            Boolean boolValueOf = Boolean.valueOf(z3);
            boolean zM6072g = k93Var.m6072g(z3) | k93Var.m6074h(cb3Var) | k93Var.m6070f(gy5Var);
            Object objM6051Q5 = k93Var.m6051Q();
            if (zM6072g || objM6051Q5 == obj) {
                objM6051Q5 = new lb3(z3, cb3Var, gy5Var, null);
                k93Var.m6083l0(objM6051Q5);
            }
            ni0.m7558l(cb3Var, boolValueOf, (m83) objM6051Q5, k93Var);
            k93Var.m6090p(false);
            final String strM2880a = ec4.m2880a((dl8) bk8.f2869j.getValue(), new Object[0], k93Var);
            boolean zM6070f3 = k93Var.m6070f(gy5Var);
            Object objM6051Q6 = k93Var.m6051Q();
            if (zM6070f3 || objM6051Q6 == obj) {
                objM6051Q6 = ae8.m271b(new h50(gy5Var, (byte) 9));
                k93Var.m6083l0(objM6051Q6);
            }
            final jg8 jg8Var = (jg8) objM6051Q6;
            boolean zM6070f4 = k93Var.m6070f(gy5Var) | ((i2 & 57344) == 16384);
            Object objM6051Q7 = k93Var.m6051Q();
            if (zM6070f4 || objM6051Q7 == obj) {
                objM6051Q7 = ae8.m271b(new fb3(gy5Var, z));
                k93Var.m6083l0(objM6051Q7);
            }
            final jg8 jg8Var2 = (jg8) objM6051Q7;
            final boolean z4 = ((e42) k93Var.m6078j(oj1.f25525h)).mo188k0() > 1.3f;
            final jy7 jy7VarM6740H = ld0.m6740H(k93Var);
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM5965v = k15.m5965v(e72.m2815i(ob8.m7960d(lb5Var, 1.0f)), f21147a, f21150d, null, 12);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM5965v);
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
            ob5 ob5VarMo10593a = uz0.f36301a.mo10593a(lb5Var);
            boolean zM6070f5 = k93Var.m6070f(gy5Var);
            Object objM6051Q8 = k93Var.m6051Q();
            if (zM6070f5 || objM6051Q8 == obj) {
                objM6051Q8 = new ip0(gy5Var, (byte) 9);
                k93Var.m6083l0(objM6051Q8);
            }
            iz1.m5359f(0, k93Var, z14.m12788B(ob5VarMo10593a, (y73) objM6051Q8), z2 && ((Boolean) ef5Var.getValue()).booleanValue());
            C0863x8.m11953b(j15.m5437E(ob8.m7960d(lb5Var, 1.0f)), null, e72.m2831y(606231031, new n83() { // from class: gb3
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v3 */
                /* JADX WARN: Type inference failed for: r0v6 */
                @Override // p000.n83
                /* JADX INFO: renamed from: g */
                public final Object mo25g(Object obj3, Object obj4, Object obj5) {
                    qh1 qh1Var;
                    long j;
                    kx0 kx0Var;
                    qh1 qh1Var2;
                    qh1 qh1Var3;
                    qh1 qh1Var4;
                    dc4 dc4Var;
                    int i3;
                    float f;
                    boolean z5;
                    long j2;
                    boolean z6;
                    gb3 gb3Var;
                    C0769up c0769up;
                    C0769up c0769up2;
                    ob5 ob5VarM2744b;
                    dc4 dc4Var2;
                    String strM5641b;
                    String string;
                    db3 db3Var2 = db3Var;
                    boolean z7 = db3Var2.f5801f;
                    wz0 wz0Var = (wz0) obj3;
                    k93 k93Var2 = (k93) obj4;
                    int iIntValue = ((Integer) obj5).intValue();
                    wz0Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= k93Var2.m6070f(wz0Var) ? 4 : 2;
                    }
                    if (k93Var2.m6053T(iIntValue & 1, (iIntValue & 19) != 18)) {
                        float f2 = gb2.m3990b(wz0Var.m11729d(), 350.0f) < 0 ? 20.0f : 24.0f;
                        float f3 = f2 * 2.0f;
                        float fM11729d = wz0Var.m11729d() - f3;
                        float f4 = ((gb2) nv4.m7756o(new gb2(wz0Var.m11728c() * 0.48f), new gb2(230.0f), new gb2(380.0f))).f10801i;
                        float f5 = ((gb2) C0860x5.m11839H(new gb2((wz0Var.m11729d() - f3) * 0.7f), new gb2(0.82f * f4))).f10801i;
                        float f6 = 0.47f * f4;
                        lb5 lb5Var2 = lb5.f19503i;
                        ob5 ob5VarM7531R = ni0.m7531R(ob8.m7960d(lb5Var2, 1.0f), f2, 0.0f, 2);
                        C0890xz c0890xz = r00.f29642c;
                        kx0 kx0Var2 = fv7.f10117v;
                        xc1 xc1VarM11457a = wc1.m11457a(c0890xz, kx0Var2, k93Var2, 0);
                        int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                        n16 n16VarM6082l2 = k93Var2.m6082l();
                        ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM7531R);
                        ni1.f23866d.getClass();
                        k93Var2.m6071f0();
                        boolean z8 = k93Var2.f17469S;
                        dc4 dc4Var3 = te4.f33812a0;
                        if (z8) {
                            k93Var2.m6080k(dc4Var3);
                        } else {
                            k93Var2.m6089o0();
                        }
                        qh1 qh1Var5 = fv7.f10075F;
                        tt4.m10372G(qh1Var5, k93Var2, xc1VarM11457a);
                        qh1 qh1Var6 = fv7.f10074E;
                        tt4.m10372G(qh1Var6, k93Var2, n16VarM6082l2);
                        Integer numValueOf = Integer.valueOf(iHashCode2);
                        qh1 qh1Var7 = fv7.f10076G;
                        tt4.m10372G(qh1Var7, k93Var2, numValueOf);
                        tt4.m10369D(k93Var2);
                        qh1 qh1Var8 = fv7.f10073D;
                        db3 db3Var3 = db3Var2;
                        float f7 = f2;
                        ob5 ob5VarM7962f = ob8.m7962f(tc5.m10164g(k93Var2, ob5VarM11941P2, qh1Var8, 1.0f, true), 1.0f);
                        jg8 jg8Var3 = jg8Var;
                        ob5 ob5VarM6747Q = ld0.m6747Q(ob5VarM7962f, jy7VarM6740H, ((Boolean) jg8Var3.getValue()).booleanValue(), 12);
                        xc1 xc1VarM11457a2 = wc1.m11457a(c0890xz, kx0Var2, k93Var2, 0);
                        int iHashCode3 = Long.hashCode(k93Var2.f17470T);
                        n16 n16VarM6082l3 = k93Var2.m6082l();
                        ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, ob5VarM6747Q);
                        k93Var2.m6071f0();
                        if (k93Var2.f17469S) {
                            k93Var2.m6080k(dc4Var3);
                        } else {
                            k93Var2.m6089o0();
                        }
                        tt4.m10372G(qh1Var5, k93Var2, xc1VarM11457a2);
                        tt4.m10372G(qh1Var6, k93Var2, n16VarM6082l3);
                        ml1.m7232t(iHashCode3, k93Var2, qh1Var7, k93Var2);
                        tt4.m10372G(qh1Var8, k93Var2, ob5VarM11941P3);
                        ob5 ob5VarM7964h = ob8.m7964h(ob8.m7962f(lb5Var2, 1.0f), f4);
                        s15 s15VarM9036c2 = qz0.m9036c(fv7.f10105j, false);
                        int iHashCode4 = Long.hashCode(k93Var2.f17470T);
                        n16 n16VarM6082l4 = k93Var2.m6082l();
                        ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var2, ob5VarM7964h);
                        k93Var2.m6071f0();
                        if (k93Var2.f17469S) {
                            k93Var2.m6080k(dc4Var3);
                        } else {
                            k93Var2.m6089o0();
                        }
                        tt4.m10372G(qh1Var5, k93Var2, s15VarM9036c2);
                        tt4.m10372G(qh1Var6, k93Var2, n16VarM6082l4);
                        ml1.m7232t(iHashCode4, k93Var2, qh1Var7, k93Var2);
                        tt4.m10372G(qh1Var8, k93Var2, ob5VarM11941P4);
                        ob5 ob5VarM7970n = ob8.m7970n(jo7.m5784G(uz0.f36301a.m10834b(lb5Var2, fv7.f10106k), 0.0f, f6 - (f5 / 2.0f), 1), f5);
                        jg8 jg8Var4 = gy5Var;
                        boolean zM6070f6 = k93Var2.m6070f(jg8Var4) | k93Var2.m6064c(f4) | k93Var2.m6064c(f6);
                        Object objM6051Q9 = k93Var2.m6051Q();
                        C0769up c0769up3 = ti1.f33974a;
                        if (zM6070f6 || objM6051Q9 == c0769up3) {
                            objM6051Q9 = new hb3(jg8Var4, f4, f6, (byte) 0);
                            k93Var2.m6083l0(objM6051Q9);
                        }
                        ob5 ob5VarM12788B = z14.m12788B(ob5VarM7970n, (y73) objM6051Q9);
                        Object objM6051Q10 = k93Var2.m6051Q();
                        if (objM6051Q10 == c0769up3) {
                            objM6051Q10 = new va3((byte) 6);
                            k93Var2.m6083l0(objM6051Q10);
                        }
                        iz1.m5360g(e38.m2744b(ob5VarM12788B, false, (y73) objM6051Q10), k93Var2, 0);
                        k93Var2.m6090p(true);
                        String strM2880a2 = ec4.m2880a((dl8) bk8.f2866h0.getValue(), new Object[0], k93Var2);
                        q03 q03VarM1996C = cp4.m1996C(k93Var2);
                        long jM8959o = qu4.m8959o(24);
                        long jM8959o2 = qu4.m8959o(33);
                        long j3 = bc1.f2451e;
                        boolean zM6070f7 = k93Var2.m6070f(jg8Var4) | k93Var2.m6064c(fM11729d);
                        Object objM6051Q11 = k93Var2.m6051Q();
                        if (zM6070f7 || objM6051Q11 == c0769up3) {
                            objM6051Q11 = new ib3(jg8Var4, fM11729d, (byte) 0);
                            k93Var2.m6083l0(objM6051Q11);
                        }
                        ob5 ob5VarM12788B2 = z14.m12788B(lb5Var2, (y73) objM6051Q11);
                        Object objM6051Q12 = k93Var2.m6051Q();
                        byte b = 3;
                        if (objM6051Q12 == c0769up3) {
                            objM6051Q12 = new va3(b);
                            k93Var2.m6083l0(objM6051Q12);
                        }
                        C0890xz c0890xz2 = c0890xz;
                        lb5 lb5Var3 = lb5Var2;
                        pw8.m8565b(strM2880a2, e38.m2744b(ob5VarM12788B2, false, (y73) objM6051Q12), j3, jM8959o, null, null, q03VarM1996C, 0L, null, new ir8(5), jM8959o2, 0, false, 0, 0, null, null, k93Var2, 24960, 48, 258920);
                        k93 k93Var3 = k93Var2;
                        if (((Boolean) jg8Var3.getValue()).booleanValue()) {
                            k93Var3.m6065c0(1552534369);
                            ob5 ob5VarM7962f2 = ob8.m7962f(lb5Var3, 1.0f);
                            boolean zM6070f8 = k93Var3.m6070f(jg8Var4);
                            Object objM6051Q13 = k93Var3.m6051Q();
                            if (zM6070f8 || objM6051Q13 == c0769up3) {
                                objM6051Q13 = new ip0(jg8Var4, (byte) 7);
                                k93Var3.m6083l0(objM6051Q13);
                            }
                            ob5 ob5VarM12788B3 = z14.m12788B(ob5VarM7962f2, (y73) objM6051Q13);
                            xc1 xc1VarM11457a3 = wc1.m11457a(c0890xz2, kx0Var2, k93Var3, 0);
                            int iHashCode5 = Long.hashCode(k93Var3.f17470T);
                            n16 n16VarM6082l5 = k93Var3.m6082l();
                            ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var3, ob5VarM12788B3);
                            k93Var3.m6071f0();
                            if (k93Var3.f17469S) {
                                dc4Var2 = dc4Var3;
                                k93Var3.m6080k(dc4Var2);
                            } else {
                                dc4Var2 = dc4Var3;
                                k93Var3.m6089o0();
                            }
                            tt4.m10372G(qh1Var5, k93Var3, xc1VarM11457a3);
                            tt4.m10372G(qh1Var6, k93Var3, n16VarM6082l5);
                            ml1.m7232t(iHashCode5, k93Var3, qh1Var7, k93Var3);
                            tt4.m10372G(qh1Var8, k93Var3, ob5VarM11941P5);
                            xo4.m12268c(k93Var3, ob8.m7964h(lb5Var3, 20.0f));
                            int iOrdinal = db3Var3.f5799d.ordinal();
                            if (iOrdinal == 0) {
                                strM5641b = jd4.m5641b(mc4.f21697ge, new Object[0]);
                            } else if (iOrdinal == 1) {
                                strM5641b = jd4.m5641b(mc4.f21712he, new Object[0]);
                            } else {
                                if (iOrdinal != 2) {
                                    fr2.m3615n();
                                    return null;
                                }
                                strM5641b = jd4.m5641b(mc4.f21727ie, new Object[0]);
                            }
                            c0890xz2 = c0890xz2;
                            db3Var3 = db3Var3;
                            qh1Var = qh1Var7;
                            kx0Var = kx0Var2;
                            qh1Var2 = qh1Var5;
                            qh1Var3 = qh1Var6;
                            qh1Var4 = qh1Var8;
                            i3 = 0;
                            dc4Var = dc4Var2;
                            pw8.m8565b(strM5641b, null, mb3.f21148b, qu4.m8959o(14), null, null, cp4.m1997D(k93Var3), 0L, null, null, qu4.m8959o(22), 0, false, 0, 0, null, null, k93Var3, 24960, 48, 259946);
                            k93Var3 = k93Var3;
                            String str2 = db3Var3.f5800e;
                            if (str2 == null || (string = nl8.m7639L0(str2).toString()) == null || string.length() <= 0) {
                                string = null;
                            }
                            if (string == null) {
                                k93Var3.m6065c0(294004272);
                                k93Var3.m6090p(false);
                                j = j3;
                                f = 24.0f;
                            } else {
                                k93Var3.m6065c0(294004273);
                                xo4.m12268c(k93Var3, ob8.m7964h(lb5Var3, 24.0f));
                                f = 24.0f;
                                pw8.m8565b(ml1.m7224l("«", string, "»"), null, j3, qu4.m8959o(15), null, null, cp4.m1997D(k93Var3), 0L, null, null, qu4.m8959o(24), 0, false, 0, 0, null, null, k93Var3, 24960, 48, 259946);
                                j = j3;
                                k93Var3 = k93Var3;
                                k93Var3.m6090p(false);
                            }
                            xo4.m12268c(k93Var3, ob8.m7964h(lb5Var3, f));
                            z5 = true;
                            k93Var3.m6090p(true);
                            k93Var3.m6090p(false);
                        } else {
                            qh1Var = qh1Var7;
                            j = j3;
                            kx0Var = kx0Var2;
                            qh1Var2 = qh1Var5;
                            qh1Var3 = qh1Var6;
                            qh1Var4 = qh1Var8;
                            dc4Var = dc4Var3;
                            i3 = 0;
                            f = 24.0f;
                            z5 = true;
                            k93Var3.m6065c0(1553455007);
                            k93Var3.m6090p(false);
                        }
                        k93Var3.m6090p(z5);
                        if (((Boolean) jg8Var3.getValue()).booleanValue()) {
                            k93Var3.m6065c0(-84689030);
                            ob5 ob5VarM7533T = ni0.m7533T(ob8.m7962f(lb5Var3, 1.0f), 0.0f, 10.0f, 0.0f, 20.0f, 5);
                            boolean zM6070f9 = k93Var3.m6070f(jg8Var4);
                            Object objM6051Q14 = k93Var3.m6051Q();
                            if (zM6070f9 || objM6051Q14 == c0769up3) {
                                objM6051Q14 = new ip0(jg8Var4, (byte) 8);
                                k93Var3.m6083l0(objM6051Q14);
                            }
                            ob5 ob5VarM12788B4 = z14.m12788B(ob5VarM7533T, (y73) objM6051Q14);
                            xc1 xc1VarM11457a4 = wc1.m11457a(c0890xz2, kx0Var, k93Var3, i3);
                            int iHashCode6 = Long.hashCode(k93Var3.f17470T);
                            n16 n16VarM6082l6 = k93Var3.m6082l();
                            ob5 ob5VarM11941P6 = C0863x8.m11941P(k93Var3, ob5VarM12788B4);
                            k93Var3.m6071f0();
                            if (k93Var3.f17469S) {
                                k93Var3.m6080k(dc4Var);
                            } else {
                                k93Var3.m6089o0();
                            }
                            tt4.m10372G(qh1Var2, k93Var3, xc1VarM11457a4);
                            tt4.m10372G(qh1Var3, k93Var3, n16VarM6082l6);
                            ml1.m7232t(iHashCode6, k93Var3, qh1Var, k93Var3);
                            tt4.m10372G(qh1Var4, k93Var3, ob5VarM11941P6);
                            k93 k93Var4 = k93Var3;
                            fy5.m3815d(null, 0.5f, bc1.m1005c(0.08f, j), k93Var4, 432, 1);
                            k93Var3 = k93Var4;
                            xo4.m12268c(k93Var3, ob8.m7964h(lb5Var3, 18.0f));
                            mb3.m7135b(db3Var3, k93Var3, i3);
                            xo4.m12268c(k93Var3, ob8.m7964h(lb5Var3, f));
                            String str3 = str;
                            String str4 = (str3 == null || nl8.m7654p0(str3)) ? null : str3;
                            if (str4 == null) {
                                k93Var3.m6065c0(2009091310);
                                k93Var3.m6090p(i3);
                                j2 = j;
                                c0769up = c0769up3;
                            } else {
                                k93Var3.m6065c0(2009091311);
                                long jM5801h = jo7.m5801h(4294944682L);
                                long j4 = j;
                                q03 q03VarM1997D = cp4.m1997D(k93Var3);
                                long jM8959o3 = qu4.m8959o(13);
                                long jM8959o4 = qu4.m8959o(20);
                                ob5 ob5VarM7533T2 = ni0.m7533T(ob8.m7962f(lb5Var3, 1.0f), 0.0f, 0.0f, 0.0f, 12.0f, 7);
                                Object objM6051Q15 = k93Var3.m6051Q();
                                if (objM6051Q15 == c0769up3) {
                                    objM6051Q15 = new va3((byte) 4);
                                    k93Var3.m6083l0(objM6051Q15);
                                }
                                j2 = j4;
                                c0769up = c0769up3;
                                pw8.m8565b(str4, e38.m2744b(ob5VarM7533T2, i3, (y73) objM6051Q15), jM5801h, jM8959o3, null, null, q03VarM1997D, 0L, null, null, jM8959o4, 0, false, 0, 0, null, null, k93Var3, 24960, 48, 259944);
                                k93Var3 = k93Var3;
                                k93Var3.m6090p(i3);
                            }
                            ob5 ob5VarM11969p = C0863x8.m11969p(ob8.m7966j(ob8.m7962f(lb5Var3, 1.0f), 56.0f, 0.0f, 2), j2, ot7.f26218a);
                            String str5 = strM2880a;
                            if (z7) {
                                k93Var3.m6065c0(2143036940);
                                boolean zM6070f10 = k93Var3.m6070f(str5);
                                Object objM6051Q16 = k93Var3.m6051Q();
                                c0769up2 = c0769up;
                                if (zM6070f10 || objM6051Q16 == c0769up2) {
                                    objM6051Q16 = new C0712t5(str5, (byte) 20);
                                    k93Var3.m6083l0(objM6051Q16);
                                }
                                ob5VarM2744b = e38.m2744b(lb5Var3, i3, (y73) objM6051Q16);
                                k93Var3.m6090p(i3);
                            } else {
                                c0769up2 = c0769up;
                                k93Var3.m6065c0(2143038566);
                                k93Var3.m6090p(i3);
                                ob5VarM2744b = lb5Var3;
                            }
                            qp4.m8843b(w73Var, ob5VarM11969p.mo6714D(ob5VarM2744b), ((Boolean) jg8Var2.getValue()).booleanValue(), jd4.m5641b(mc4.f21474S0, new Object[i3]), null, e72.m2831y(-258269356, new eb3(i3, z), k93Var3), k93Var3, 196608, 16);
                            if (!z7 || z4) {
                                gb3Var = this;
                                k93Var3.m6065c0(2011022084);
                                k93Var3.m6090p(i3);
                            } else {
                                k93Var3.m6065c0(2010646488);
                                q03 q03VarM1997D2 = cp4.m1997D(k93Var3);
                                long jM8959o5 = qu4.m8959o(11);
                                long jM8959o6 = qu4.m8959o(17);
                                long j5 = mb3.f21148b;
                                ob5 ob5VarM7533T3 = ni0.m7533T(ob8.m7962f(lb5Var3, 1.0f), 0.0f, 10.0f, 0.0f, 0.0f, 13);
                                Object objM6051Q17 = k93Var3.m6051Q();
                                if (objM6051Q17 == c0769up2) {
                                    objM6051Q17 = new va3((byte) 5);
                                    k93Var3.m6083l0(objM6051Q17);
                                }
                                k93 k93Var5 = k93Var3;
                                gb3Var = this;
                                pw8.m8565b(str5, e38.m2744b(ob5VarM7533T3, i3, (y73) objM6051Q17), j5, jM8959o5, null, null, q03VarM1997D2, 0L, null, new ir8(3), jM8959o6, 0, false, 0, 0, null, null, k93Var5, 24960, 48, 258920);
                                k93Var3 = k93Var5;
                                k93Var3.m6090p(i3);
                            }
                            z6 = true;
                            k93Var3.m6090p(true);
                            k93Var3.m6090p(i3);
                        } else {
                            lb5Var3 = lb5Var3;
                            j2 = j;
                            z6 = true;
                            gb3Var = this;
                            k93Var3.m6065c0(-82202923);
                            k93Var3.m6090p(i3);
                        }
                        k93Var3.m6090p(z6);
                        ob5 ob5VarM7970n2 = ob8.m7970n(ni0.m7533T(lb5Var3, f7, 12.0f, 0.0f, 0.0f, 12), 44.0f);
                        wy0 wy0VarM764b = b04.m764b(1.0f, bc1.m1005c(0.1f, j2));
                        mt7 mt7Var = ot7.f26218a;
                        qp4.m8843b(w73Var2, C0863x8.m11969p(kg3.m6293p(ob5VarM7970n2, wy0VarM764b.f39441a, wy0VarM764b.f39442b, mt7Var), bc1.m1005c(0.35f, mb3.f21147a), mt7Var), false, jd4.m5641b(mc4.f21504U0, new Object[i3]), null, C0860x5.f39741g, k93Var3, 196608, 20);
                    } else {
                        k93Var2.m6056W();
                    }
                    return dc9.f5870a;
                }
            }, k93Var), k93Var, 3072, 6);
            k93Var.m6090p(true);
            ob5Var2 = lb5Var;
        } else {
            k93Var.m6056W();
            ob5Var2 = ob5Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new qm0(db3Var, w73Var, w73Var2, ob5Var2, z, str, z2, i);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m7135b(db3 db3Var, k93 k93Var, int i) {
        k93 k93Var2 = k93Var;
        qh1 qh1Var = fv7.f10073D;
        qh1 qh1Var2 = fv7.f10076G;
        qh1 qh1Var3 = fv7.f10074E;
        qh1 qh1Var4 = fv7.f10075F;
        lx0 lx0Var = fv7.f10114s;
        C0890xz c0890xz = r00.f29642c;
        k93Var2.m6067d0(-1660020324);
        int i2 = i | (k93Var2.m6070f(db3Var) ? 4 : 2);
        if (k93Var2.m6053T(i2 & 1, (i2 & 3) != 2)) {
            float fMo188k0 = ((e42) k93Var2.m6078j(oj1.f25525h)).mo188k0();
            lb5 lb5Var = lb5.f19503i;
            eu7 eu7Var = eu7.f8415a;
            dc4 dc4Var = te4.f33812a0;
            if (fMo188k0 > 1.3f) {
                k93Var2.m6065c0(-1411879322);
                ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
                xc1 xc1VarM11457a = wc1.m11457a(c0890xz, fv7.f10117v, k93Var2, 0);
                int iHashCode = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l = k93Var2.m6082l();
                ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7962f);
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
                m7136c(db3Var, null, k93Var2, i2 & 14, 2);
                ob5 ob5VarM8180h = ov6.m8180h(lb5Var, 14.0f, k93Var2, lb5Var, 1.0f);
                cu7 cu7VarM628a = au7.m628a(new C0964zz(16.0f, true, new fr2((byte) 3)), lx0Var, k93Var2, 54);
                int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l2 = k93Var2.m6082l();
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM8180h);
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(dc4Var);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(qh1Var4, k93Var2, cu7VarM628a);
                tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l2);
                ml1.m7232t(iHashCode2, k93Var2, qh1Var2, k93Var2);
                tt4.m10372G(qh1Var, k93Var2, ob5VarM11941P2);
                pw8.m8565b(ec4.m2880a((dl8) cj8.f4466e.getValue(), new Object[0], k93Var2), eu7Var.mo2574b(lb5Var, 1.0f, true), f21148b, qu4.m8959o(13), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, 24960, 48, 259944);
                pw8.m8565b(db3Var.m2289a(), eu7Var.mo2574b(lb5Var, 1.0f, true), bc1.f2451e, qu4.m8959o(14), null, null, cp4.m1997D(k93Var), 0L, null, new ir8(6), qu4.m8959o(22), 0, false, 0, 0, null, null, k93Var, 24960, 48, 258920);
                k93Var2 = k93Var;
                ov6.m8196x(k93Var2, true, true, false);
            } else {
                k93Var2.m6065c0(-1846637195);
                ob5 ob5VarM7962f2 = ob8.m7962f(lb5Var, 1.0f);
                cu7 cu7VarM628a2 = au7.m628a(r00.f29640a, lx0Var, k93Var2, 48);
                int iHashCode3 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l3 = k93Var2.m6082l();
                ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, ob5VarM7962f2);
                ni1.f23866d.getClass();
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(dc4Var);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(qh1Var4, k93Var2, cu7VarM628a2);
                tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l3);
                ml1.m7232t(iHashCode3, k93Var2, qh1Var2, k93Var2);
                tt4.m10372G(qh1Var, k93Var2, ob5VarM11941P3);
                m7136c(db3Var, eu7Var.mo2574b(lb5Var, 1.0f, true), k93Var2, i2 & 14, 0);
                xo4.m12268c(k93Var2, ob8.m7974r(lb5Var, 16.0f));
                ob5 ob5VarMo2574b = eu7Var.mo2574b(lb5Var, 0.42f, true);
                xc1 xc1VarM11457a2 = wc1.m11457a(c0890xz, fv7.f10119x, k93Var2, 48);
                int iHashCode4 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l4 = k93Var2.m6082l();
                ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var2, ob5VarMo2574b);
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(dc4Var);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(qh1Var4, k93Var2, xc1VarM11457a2);
                tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l4);
                ml1.m7232t(iHashCode4, k93Var2, qh1Var2, k93Var2);
                tt4.m10372G(qh1Var, k93Var2, ob5VarM11941P4);
                pw8.m8565b(ec4.m2880a((dl8) cj8.f4466e.getValue(), new Object[0], k93Var2), null, f21148b, qu4.m8959o(13), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, 24960, 48, 259946);
                xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 7.0f));
                pw8.m8565b(db3Var.m2289a(), null, bc1.f2451e, qu4.m8959o(14), null, null, cp4.m1997D(k93Var), 0L, null, new ir8(6), qu4.m8959o(22), 0, false, 0, 0, null, null, k93Var, 24960, 48, 258922);
                k93Var2 = k93Var;
                ov6.m8196x(k93Var2, true, true, false);
            }
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0928z(db3Var, i, (byte) 27);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m7136c(db3 db3Var, ob5 ob5Var, k93 k93Var, int i, int i2) {
        ob5 ob5Var2;
        int i3;
        ob5 ob5Var3;
        dc4 dc4Var;
        boolean z;
        long j;
        String str;
        boolean z2;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-651264483);
        int i4 = i | (k93Var2.m6070f(db3Var) ? 4 : 2);
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 = i4 | 48;
            ob5Var2 = ob5Var;
        } else {
            ob5Var2 = ob5Var;
            i3 = i4 | (k93Var2.m6070f(ob5Var2) ? 32 : 16);
        }
        if (k93Var2.m6053T(i3 & 1, (i3 & 19) != 18)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5Var4 = i5 != 0 ? lb5Var : ob5Var2;
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5Var4);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z3 = k93Var2.f17469S;
            dc4 dc4Var2 = te4.f33812a0;
            if (z3) {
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
            ob5 ob5Var5 = ob5Var4;
            pw8.m8565b(ec4.m2880a((dl8) ok8.f25814x0.getValue(), new Object[0], k93Var2), null, f21148b, qu4.m8959o(13), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, 24960, 48, 259946);
            k93 k93Var3 = k93Var;
            xo4.m12268c(k93Var3, ob8.m7964h(lb5Var, 7.0f));
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var3, 48);
            int iHashCode2 = Long.hashCode(k93Var3.f17470T);
            n16 n16VarM6082l2 = k93Var3.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var3, lb5Var);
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
            k93Var3.m6065c0(-768744361);
            String strM2880a = db3Var.f5797b;
            if (nl8.m7654p0(strM2880a)) {
                z = false;
                strM2880a = ec4.m2880a((dl8) bk8.f2894v0.getValue(), new Object[0], k93Var3);
            } else {
                z = false;
            }
            k93Var3.m6090p(z);
            ob5 ob5VarM2814h = e72.m2814h(ob8.m7970n(lb5Var, 24.0f), ot7.f26218a);
            long j2 = bc1.f2451e;
            ob5 ob5VarM11969p = C0863x8.m11969p(ob5VarM2814h, bc1.m1005c(0.12f, j2), e65.f7205r);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, z);
            int iHashCode3 = Long.hashCode(k93Var3.f17470T);
            n16 n16VarM6082l3 = k93Var3.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var3, ob5VarM11969p);
            k93Var3.m6071f0();
            if (k93Var3.f17469S) {
                k93Var3.m6080k(dc4Var);
            } else {
                k93Var3.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var3, s15VarM9036c);
            tt4.m10372G(qh1Var2, k93Var3, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var3, qh1Var3, k93Var3);
            tt4.m10372G(qh1Var4, k93Var3, ob5VarM11941P3);
            String str2 = db3Var.f5798c;
            if (str2 == null || nl8.m7654p0(str2)) {
                String str3 = strM2880a;
                k93Var3.m6065c0(1070062092);
                j = j2;
                str = str3;
                z2 = true;
                pw8.m8565b(nl8.m7637J0(1, str3), null, j, qu4.m8959o(12), null, null, cp4.m1997D(k93Var3), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
                k93Var3 = k93Var;
                k93Var3.m6090p(false);
            } else {
                k93Var3.m6065c0(1069865025);
                l14.m6457d(db3Var.f5798c, null, ob8.m7960d(lb5Var, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var3, 12583344, 0, 8056);
                k93Var3.m6090p(false);
                str = strM2880a;
                j = j2;
                z2 = true;
            }
            ov6.m8195w(k93Var3, z2, lb5Var, 8.0f, k93Var3);
            pw8.m8565b(str, new if4(1.0f, z2), j, qu4.m8959o(14), null, null, cp4.m1997D(k93Var3), 0L, null, null, qu4.m8959o(22), 0, false, 0, 0, null, null, k93Var, 24960, 48, 259944);
            k93Var2 = k93Var;
            k93Var2.m6090p(z2);
            k93Var2.m6090p(z2);
            ob5Var3 = ob5Var5;
        } else {
            k93Var2.m6056W();
            ob5Var3 = ob5Var2;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ce1(db3Var, ob5Var3, i, i2, (byte) 6);
        }
    }
}
