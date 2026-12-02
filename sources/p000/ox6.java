package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ox6 implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f26458i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f26459j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f26460k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ bh1 f26461l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f26462m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f26463n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f26464o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ i83 f26465p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f26466q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f26467r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f26468s;

    public /* synthetic */ ox6(l12 l12Var, w73 w73Var, w73 w73Var2, ef5 ef5Var, boolean z, rx6 rx6Var, bh1 bh1Var, boolean z2, w73 w73Var3, zo1 zo1Var) {
        this.f26462m = l12Var;
        this.f26463n = w73Var;
        this.f26464o = w73Var2;
        this.f26466q = ef5Var;
        this.f26459j = z;
        this.f26467r = rx6Var;
        this.f26461l = bh1Var;
        this.f26460k = z2;
        this.f26465p = w73Var3;
        this.f26468s = zo1Var;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        float f;
        float f2;
        lx8 lx8Var;
        lx0 lx0Var;
        ef5 ef5Var;
        byte b = this.f26458i;
        dc9 dc9Var = dc9.f5870a;
        Object obj4 = this.f26468s;
        Object obj5 = this.f26467r;
        Object obj6 = this.f26466q;
        i83 i83Var = this.f26465p;
        Object obj7 = this.f26464o;
        Object obj8 = this.f26463n;
        Object obj9 = this.f26462m;
        switch (b) {
            case 0:
                qh1 qh1Var = fv7.f10073D;
                qh1 qh1Var2 = fv7.f10076G;
                qh1 qh1Var3 = fv7.f10074E;
                qh1 qh1Var4 = fv7.f10075F;
                l12 l12Var = (l12) obj9;
                w73 w73Var = (w73) obj8;
                w73 w73Var2 = (w73) obj7;
                ef5 ef5Var2 = (ef5) obj6;
                rx6 rx6Var = (rx6) obj5;
                w73 w73Var3 = (w73) i83Var;
                zo1 zo1Var = (zo1) obj4;
                wz0 wz0Var = (wz0) obj;
                k93 k93Var = (k93) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                mx0 mx0Var = fv7.f10109n;
                lx0 lx0Var2 = fv7.f10115t;
                wz0Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= k93Var.m6070f(wz0Var) ? 4 : 2;
                }
                if (k93Var.m6053T(iIntValue & 1, (iIntValue & 19) != 18)) {
                    boolean z = gb2.m3990b(wz0Var.m11728c(), 660.0f) < 0;
                    e42 e42Var = (e42) k93Var.m6078j(oj1.f25525h);
                    boolean z2 = z;
                    zw8 zw8VarM4226E = gp4.m4226E(0, 0, 1, k93Var);
                    we2 we2Var = pw8.f28031a;
                    lx8 lx8VarM7011a = lx8.m7011a((lx8) k93Var.m6078j(we2Var), 0L, qu4.m8959o(z2 ? 20 : 21), null, cp4.m1996C(k93Var), 0L, qu4.m8959o(28), null, 16646109);
                    final lx8 lx8VarM7011a2 = lx8.m7011a((lx8) k93Var.m6078j(we2Var), 0L, qu4.m8959o(13), null, cp4.m1997D(k93Var), 0L, qu4.m8959o(z2 ? 22 : 25), null, 16646109);
                    final lx8 lx8VarM7011a3 = lx8.m7011a(lx8VarM7011a2, 0L, qu4.m8959o(11), null, null, 0L, qu4.m8959o(18), null, 16646141);
                    zo1 zo1Var2 = zo1Var;
                    gb2 gb2Var = new gb2(wz0Var.m11729d() - 48.0f);
                    gb2 gb2Var2 = new gb2(0.0f);
                    if (gb2Var.compareTo(gb2Var2) < 0) {
                        gb2Var = gb2Var2;
                    }
                    lb5 lb5Var = lb5.f19503i;
                    ob5 ob5VarM7958b = ob8.m7958b(ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 0.0f, gb2Var.f10801i * 0.92f, 1), 1.0f);
                    int iMo849H0 = e42Var.mo849H0(wz0Var.m11729d()) - (e42Var.mo849H0(24.0f) << 1);
                    if (iMo849H0 < 0) {
                        iMo849H0 = 0;
                    }
                    long jM8072b = ol1.m8072b(0, iMo849H0, 0, 0, 13);
                    if (z2) {
                        f2 = 10.0f;
                        f = 14.0f;
                    } else {
                        f = 18.0f;
                        f2 = 14.0f;
                    }
                    boolean zM6070f = k93Var.m6070f(zw8VarM4226E) | k93Var.m6070f(lx8VarM7011a) | k93Var.m6070f(lx8VarM7011a2) | k93Var.m6070f(lx8VarM7011a3) | k93Var.m6068e(jM8072b) | k93Var.m6070f(e42Var);
                    Object objM6051Q = k93Var.m6051Q();
                    C0769up c0769up = ti1.f33974a;
                    if (zM6070f || objM6051Q == c0769up) {
                        Iterator it = zl5.m13045x(qx6.m9023h()).iterator();
                        r04 r04Var = (r04) it;
                        if (!r04Var.f29677k) {
                            bf2.m1136e();
                            return null;
                        }
                        l04 l04Var = (l04) it;
                        int iNextInt = l04Var.nextInt();
                        sw8 sw8VarM13149a = zw8.m13149a(zw8VarM4226E, (String) qx6.m9023h().get(iNextInt), lx8VarM7011a, jM8072b, null, null, 988);
                        lx8 lx8Var2 = lx8VarM7011a;
                        int i = (int) (sw8VarM13149a.f32984c & 4294967295L);
                        long j = jM8072b;
                        Integer numValueOf = Integer.valueOf(e42Var.mo849H0(f) + i + ((int) (zw8.m13150b(zw8VarM4226E, qx6.m9021f(iNextInt), lx8VarM7011a2, 0, false, 0, jM8072b, null, null, null, 1980).f32984c & 4294967295L)) + (iNextInt == 5 ? ((int) (zw8.m13149a(zw8VarM4226E, jd4.m5641b(mc4.f21719i6, new Object[0]), lx8VarM7011a3, j, null, null, 988).f32984c & 4294967295L)) + e42Var.mo849H0(f2) : 0));
                        while (r04Var.f29677k) {
                            int iNextInt2 = l04Var.nextInt();
                            lx8 lx8Var3 = lx8Var2;
                            int i2 = (int) (zw8.m13149a(zw8VarM4226E, (String) qx6.m9023h().get(iNextInt2), lx8Var3, j, null, null, 988).f32984c & 4294967295L);
                            long j2 = j;
                            j = j2;
                            Integer numValueOf2 = Integer.valueOf(e42Var.mo849H0(f) + i2 + ((int) (zw8.m13150b(zw8VarM4226E, qx6.m9021f(iNextInt2), lx8VarM7011a2, 0, false, 0, j2, null, null, null, 1980).f32984c & 4294967295L)) + (iNextInt2 == 5 ? ((int) (zw8.m13149a(zw8VarM4226E, jd4.m5641b(mc4.f21719i6, new Object[0]), lx8VarM7011a3, j, null, null, 988).f32984c & 4294967295L)) + e42Var.mo849H0(f2) : 0));
                            if (numValueOf.compareTo(numValueOf2) < 0) {
                                numValueOf = numValueOf2;
                            }
                            r04Var = r04Var;
                            lx8Var2 = lx8Var3;
                        }
                        lx8Var = lx8Var2;
                        gb2 gb2Var3 = new gb2(e42Var.mo854b0(numValueOf.intValue()));
                        k93Var.m6083l0(gb2Var3);
                        objM6051Q = gb2Var3;
                    } else {
                        lx8Var = lx8VarM7011a;
                    }
                    float f3 = ((gb2) objM6051Q).f10801i;
                    ob5 ob5VarM7960d = ob8.m7960d(lb5Var, 1.0f);
                    C0890xz c0890xz = r00.f29642c;
                    kx0 kx0Var = fv7.f10117v;
                    final float f4 = f;
                    xc1 xc1VarM11457a = wc1.m11457a(c0890xz, kx0Var, k93Var, 0);
                    final float f5 = f2;
                    int iHashCode = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l = k93Var.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7960d);
                    ni1.f23866d.getClass();
                    k93Var.m6071f0();
                    boolean z3 = k93Var.f17469S;
                    dc4 dc4Var = te4.f33812a0;
                    if (z3) {
                        k93Var.m6080k(dc4Var);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(qh1Var4, k93Var, xc1VarM11457a);
                    tt4.m10372G(qh1Var3, k93Var, n16VarM6082l);
                    ml1.m7232t(iHashCode, k93Var, qh1Var2, k93Var);
                    tt4.m10372G(qh1Var, k93Var, ob5VarM11941P);
                    ob5 ob5VarM7531R = ni0.m7531R(ob8.m7962f(lb5Var, 1.0f), 24.0f, 0.0f, 2);
                    xc1 xc1VarM11457a2 = wc1.m11457a(c0890xz, kx0Var, k93Var, 0);
                    int iHashCode2 = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l2 = k93Var.m6082l();
                    ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM7531R);
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
                        k93Var.m6080k(dc4Var);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(qh1Var4, k93Var, xc1VarM11457a2);
                    tt4.m10372G(qh1Var3, k93Var, n16VarM6082l2);
                    ml1.m7232t(iHashCode2, k93Var, qh1Var2, k93Var);
                    tt4.m10372G(qh1Var, k93Var, ob5VarM11941P2);
                    if (z2) {
                        k93Var.m6065c0(1994995990);
                        lx0Var = lx0Var2;
                        cu7 cu7VarM628a = au7.m628a(r00.f29640a, lx0Var, k93Var, 48);
                        int iHashCode3 = Long.hashCode(k93Var.f17470T);
                        n16 n16VarM6082l3 = k93Var.m6082l();
                        ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, lb5Var);
                        k93Var.m6071f0();
                        if (k93Var.f17469S) {
                            k93Var.m6080k(dc4Var);
                        } else {
                            k93Var.m6089o0();
                        }
                        tt4.m10372G(qh1Var4, k93Var, cu7VarM628a);
                        tt4.m10372G(qh1Var3, k93Var, n16VarM6082l3);
                        ml1.m7232t(iHashCode3, k93Var, qh1Var2, k93Var);
                        tt4.m10372G(qh1Var, k93Var, ob5VarM11941P3);
                        qx6.m9017b(0, w73Var2, k93Var);
                        xo4.m12268c(k93Var, ob8.m7974r(lb5Var, 18.0f));
                        qx6.m9020e(6, k93Var, true);
                        k93Var.m6090p(true);
                        k93Var.m6090p(false);
                    } else {
                        lx0Var = lx0Var2;
                        k93Var.m6065c0(1995295016);
                        qx6.m9017b(0, w73Var2, k93Var);
                        xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 26.0f));
                        qx6.m9020e(6, k93Var, false);
                        k93Var.m6090p(false);
                    }
                    k93Var.m6090p(true);
                    xo4.m12268c(k93Var, ob8.m7964h(lb5Var, z2 ? 6.0f : 12.0f));
                    ob5 ob5VarM2815i = e72.m2815i(ob8.m7962f(new if4(1.0f, true), 1.0f));
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
                    int iHashCode4 = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l4 = k93Var.m6082l();
                    ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var, ob5VarM2815i);
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
                        k93Var.m6080k(dc4Var);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(qh1Var4, k93Var, s15VarM9036c);
                    tt4.m10372G(qh1Var3, k93Var, n16VarM6082l4);
                    ml1.m7232t(iHashCode4, k93Var, qh1Var2, k93Var);
                    tt4.m10372G(qh1Var, k93Var, ob5VarM11941P4);
                    ob5 ob5VarM7960d2 = ob8.m7960d(lb5Var, 1.0f);
                    Object objM6051Q2 = k93Var.m6051Q();
                    if (objM6051Q2 == c0769up) {
                        objM6051Q2 = new mu6((byte) 14);
                        k93Var.m6083l0(objM6051Q2);
                    }
                    tt4.m10375a(l12Var, ob5VarM7960d2, null, null, null, null, false, (y73) objM6051Q2, null, null, null, e72.m2831y(-232283726, new ox4(l12Var, this.f26459j, e42Var, rx6Var, ob5VarM7958b), k93Var), k93Var, 24624, 24582, 15340);
                    k93 k93Var2 = k93Var;
                    boolean zM6070f2 = k93Var2.m6070f(l12Var);
                    Object objM6051Q3 = k93Var2.m6051Q();
                    if (zM6070f2 || objM6051Q3 == c0769up) {
                        ef5Var = ef5Var2;
                        objM6051Q3 = ae8.m271b(new qh5(l12Var, ef5Var, (byte) 29));
                        k93Var2.m6083l0(objM6051Q3);
                    } else {
                        ef5Var = ef5Var2;
                    }
                    jg8 jg8Var = (jg8) objM6051Q3;
                    ob5 ob5VarM7960d3 = ob8.m7960d(lb5Var, 1.0f);
                    boolean zM6070f3 = k93Var2.m6070f(l12Var) | k93Var2.m6070f(ef5Var);
                    Object objM6051Q4 = k93Var2.m6051Q();
                    if (zM6070f3 || objM6051Q4 == c0769up) {
                        objM6051Q4 = new eg6(l12Var, ef5Var, (byte) 16);
                        k93Var2.m6083l0(objM6051Q4);
                    }
                    ob5 ob5VarM12788B = z14.m12788B(ob5VarM7960d3, (y73) objM6051Q4);
                    ob5VarM12788B.getClass();
                    ob5 ob5VarM7531R2 = ni0.m7531R(ob5VarM12788B.mo6714D(q78.f28483i), 24.0f, 0.0f, 2);
                    s15 s15VarM9036c2 = qz0.m9036c(mx0Var, false);
                    int iHashCode5 = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l5 = k93Var2.m6082l();
                    ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var2, ob5VarM7531R2);
                    k93Var2.m6071f0();
                    l12 l12Var2 = l12Var;
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(dc4Var);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(qh1Var4, k93Var2, s15VarM9036c2);
                    tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l5);
                    ml1.m7232t(iHashCode5, k93Var2, qh1Var2, k93Var2);
                    tt4.m10372G(qh1Var, k93Var2, ob5VarM11941P5);
                    yb4.m12573c(new fb7[]{oj1.f25525h.mo1659a(new h42(e42Var.mo184b(), 1.0f)), tq0.f34522c.mo1659a(jg8Var)}, e72.m2831y(309475191, new gg3(this.f26461l, rx6Var, ob5VarM7958b, this.f26460k, w73Var3), k93Var2), k93Var2, 48);
                    k93Var2.m6090p(true);
                    k93Var2.m6090p(true);
                    Integer numValueOf3 = Integer.valueOf(l12Var2.m2599k());
                    ob5 ob5VarM7964h = ob8.m7964h(ni0.m7531R(ob8.m7962f(lb5Var, 1.0f), 24.0f, 0.0f, 2), f3);
                    int i3 = 240;
                    final lx8 lx8Var4 = lx8Var;
                    yb4.m12575e(numValueOf3, ob5VarM7964h, x11.m11780Q(240, 0, null, 6), "premiumDescription", e72.m2831y(-782668879, new n83() { // from class: px6
                        @Override // p000.n83
                        /* JADX INFO: renamed from: g */
                        public final Object mo25g(Object obj10, Object obj11, Object obj12) {
                            int iIntValue2 = ((Integer) obj10).intValue();
                            k93 k93Var3 = (k93) obj11;
                            int iIntValue3 = ((Integer) obj12).intValue();
                            if ((iIntValue3 & 6) == 0) {
                                iIntValue3 |= k93Var3.m6066d(iIntValue2) ? 4 : 2;
                            }
                            if (k93Var3.m6053T(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                                ob5 ob5VarM7960d4 = ob8.m7960d(lb5.f19503i, 1.0f);
                                s15 s15VarM9036c3 = qz0.m9036c(fv7.f10111p, false);
                                int iHashCode6 = Long.hashCode(k93Var3.f17470T);
                                n16 n16VarM6082l6 = k93Var3.m6082l();
                                ob5 ob5VarM11941P6 = C0863x8.m11941P(k93Var3, ob5VarM7960d4);
                                ni1.f23866d.getClass();
                                k93Var3.m6071f0();
                                if (k93Var3.f17469S) {
                                    k93Var3.m6080k(te4.f33812a0);
                                } else {
                                    k93Var3.m6089o0();
                                }
                                tt4.m10372G(fv7.f10075F, k93Var3, s15VarM9036c3);
                                tt4.m10372G(fv7.f10074E, k93Var3, n16VarM6082l6);
                                tt4.m10372G(fv7.f10076G, k93Var3, Integer.valueOf(iHashCode6));
                                tt4.m10369D(k93Var3);
                                tt4.m10372G(fv7.f10073D, k93Var3, ob5VarM11941P6);
                                qx6.m9016a(iIntValue2, f4, f5, lx8Var4, lx8VarM7011a2, lx8VarM7011a3, k93Var3, iIntValue3 & 14);
                                k93Var3.m6090p(true);
                            } else {
                                k93Var3.m6056W();
                            }
                            return dc9.f5870a;
                        }
                    }, k93Var2), k93Var2, 28032, 0);
                    ob5 ob5VarM7532S = ni0.m7532S(ob8.m7962f(lb5Var, 1.0f), 24.0f, 12.0f, 24.0f, 14.0f);
                    float f6 = 2.0f;
                    cu7 cu7VarM628a2 = au7.m628a(new C0964zz(2.0f, true, new fr2((byte) 3)), lx0Var, k93Var2, 54);
                    int iHashCode6 = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l6 = k93Var2.m6082l();
                    ob5 ob5VarM11941P6 = C0863x8.m11941P(k93Var2, ob5VarM7532S);
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(dc4Var);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(qh1Var4, k93Var2, cu7VarM628a2);
                    tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l6);
                    ml1.m7232t(iHashCode6, k93Var2, qh1Var2, k93Var2);
                    tt4.m10372G(qh1Var, k93Var2, ob5VarM11941P6);
                    k93Var2.m6065c0(1227702476);
                    int size = qx6.m9023h().size();
                    final int i4 = 0;
                    while (i4 < size) {
                        final boolean z4 = l12Var2.m2599k() == i4;
                        k93 k93Var3 = k93Var2;
                        jg8 jg8VarM12565a = ya8.m12565a(z4 ? bc1.f2451e : jo7.m5801h(4286019447L), x11.m11780Q(i3, 0, null, 6), "premiumPageColor", k93Var3, 432, 8);
                        jg8 jg8VarM8873b = AbstractC0622qr.m8873b(z4 ? f6 : 1.75f, x11.m11780Q(i3, 0, null, 6), "premiumPageRadius", k93Var3, 3120, 20);
                        ob5 ob5VarM7971o = ob8.m7971o(lb5Var, 18.0f, 32.0f);
                        boolean zM6066d = k93Var3.m6066d(i4) | k93Var3.m6072g(z4);
                        Object objM6051Q5 = k93Var3.m6051Q();
                        C0769up c0769up2 = c0769up;
                        if (zM6066d || objM6051Q5 == c0769up2) {
                            objM6051Q5 = new y73() { // from class: lx6
                                @Override // p000.y73
                                /* JADX INFO: renamed from: c */
                                public final Object mo37c(Object obj10) {
                                    o38 o38Var = (o38) obj10;
                                    o38Var.getClass();
                                    m38.m7089g(o38Var, jd4.m5641b(mc4.f21855r0, Integer.valueOf(i4 + 1), Integer.valueOf(qx6.m9023h().size())));
                                    m38.m7098p(o38Var, z4);
                                    return dc9.f5870a;
                                }
                            };
                            k93Var3.m6083l0(objM6051Q5);
                        }
                        ob5 ob5VarM2744b = e38.m2744b(ob5VarM7971o, false, (y73) objM6051Q5);
                        tr7 tr7Var = new tr7(4);
                        zo1 zo1Var3 = zo1Var2;
                        l12 l12Var3 = l12Var2;
                        boolean zM6074h = k93Var3.m6074h(zo1Var3) | k93Var3.m6070f(l12Var3) | k93Var3.m6066d(i4);
                        int i5 = size;
                        Object objM6051Q6 = k93Var3.m6051Q();
                        if (zM6074h || objM6051Q6 == c0769up2) {
                            objM6051Q6 = new ru0(zo1Var3, l12Var3, i4, (byte) 4);
                            k93Var3.m6083l0(objM6051Q6);
                        }
                        ob5 ob5VarM8834C = qp4.m8834C(ob5VarM2744b, 0.0f, false, null, tr7Var, (w73) objM6051Q6, 7);
                        int i6 = i4;
                        s15 s15VarM9036c3 = qz0.m9036c(mx0Var, false);
                        zo1Var2 = zo1Var3;
                        int iHashCode7 = Long.hashCode(k93Var3.f17470T);
                        n16 n16VarM6082l7 = k93Var3.m6082l();
                        ob5 ob5VarM11941P7 = C0863x8.m11941P(k93Var3, ob5VarM8834C);
                        ni1.f23866d.getClass();
                        k93Var3.m6071f0();
                        if (k93Var3.f17469S) {
                            k93Var3.m6080k(dc4Var);
                        } else {
                            k93Var3.m6089o0();
                        }
                        tt4.m10372G(qh1Var4, k93Var3, s15VarM9036c3);
                        tt4.m10372G(qh1Var3, k93Var3, n16VarM6082l7);
                        ml1.m7232t(iHashCode7, k93Var3, qh1Var2, k93Var3);
                        tt4.m10372G(qh1Var, k93Var3, ob5VarM11941P7);
                        ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 6.0f);
                        boolean zM6070f4 = k93Var3.m6070f(jg8VarM12565a) | k93Var3.m6070f(jg8VarM8873b);
                        Object objM6051Q7 = k93Var3.m6051Q();
                        if (zM6070f4 || objM6051Q7 == c0769up2) {
                            objM6051Q7 = new iy4(jg8VarM12565a, jg8VarM8873b, (byte) 2);
                            k93Var3.m6083l0(objM6051Q7);
                        }
                        z14.m12803a(ob5VarM7970n, (y73) objM6051Q7, k93Var3, 6);
                        k93Var3.m6090p(true);
                        i4 = i6 + 1;
                        c0769up = c0769up2;
                        l12Var2 = l12Var3;
                        k93Var2 = k93Var3;
                        size = i5;
                        i3 = 240;
                        f6 = 2.0f;
                    }
                    k93 k93Var4 = k93Var2;
                    k93Var4.m6090p(false);
                    k93Var4.m6090p(true);
                    qp4.m8843b(w73Var, ob8.m7964h(ni0.m7531R(ob8.m7962f(lb5Var, 1.0f), 24.0f, 0.0f, 2), 56.0f), false, jd4.m5641b(mc4.f21414O0, new Object[0]), null, yb4.f41629e, k93Var4, 196656, 20);
                    wv8.m11689h(lb5Var, 4.0f, k93Var4, true);
                } else {
                    k93Var.m6056W();
                }
                return dc9Var;
            default:
                String str = (String) obj9;
                px7 px7Var = (px7) obj8;
                ee5 ee5Var = (ee5) obj7;
                bh1 bh1Var = (bh1) i83Var;
                bh1 bh1Var2 = (bh1) obj6;
                ws8 ws8Var = (ws8) obj5;
                k78 k78Var = (k78) obj4;
                m83 m83Var = (m83) obj;
                k93 k93Var5 = (k93) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= k93Var5.m6074h(m83Var) ? 4 : 2;
                }
                if (k93Var5.m6053T(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    ko3 ko3Var = ko3.f18342B;
                    boolean z5 = this.f26459j;
                    ko3Var.m6361e(str, m83Var, z5, this.f26460k, px7Var, ee5Var, this.f26461l, bh1Var, bh1Var2, ws8Var, null, e72.m2831y(-656940872, new x30(z5, ee5Var, ws8Var, k78Var), k93Var5), k93Var5, (iIntValue2 << 3) & 112);
                } else {
                    k93Var5.m6056W();
                }
                return dc9Var;
        }
    }

    public /* synthetic */ ox6(String str, boolean z, boolean z2, px7 px7Var, ee5 ee5Var, bh1 bh1Var, bh1 bh1Var2, bh1 bh1Var3, ws8 ws8Var, k78 k78Var) {
        this.f26462m = str;
        this.f26459j = z;
        this.f26460k = z2;
        this.f26463n = px7Var;
        this.f26464o = ee5Var;
        this.f26461l = bh1Var;
        this.f26465p = bh1Var2;
        this.f26466q = bh1Var3;
        this.f26467r = ws8Var;
        this.f26468s = k78Var;
    }
}
