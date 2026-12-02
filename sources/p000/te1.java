package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class te1 implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f33798i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ float f33799j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f33800k;

    public /* synthetic */ te1(float f, Object obj, byte b) {
        this.f33798i = b;
        this.f33799j = f;
        this.f33800k = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        byte b = this.f33798i;
        Object obj4 = this.f33800k;
        float f = this.f33799j;
        switch (b) {
            case 0:
                w73 w73Var = (w73) obj4;
                wz0 wz0Var = (wz0) obj;
                k93 k93Var = (k93) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                wz0Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= k93Var.m6070f(wz0Var) ? 4 : 2;
                }
                if (k93Var.m6053T(iIntValue & 1, (iIntValue & 19) != 18)) {
                    float fM11729d = wz0Var.m11729d() / 390.0f;
                    float fM11729d2 = wz0Var.m11729d();
                    float f2 = 1.5092748f * fM11729d2;
                    lb5 lb5Var = lb5.f19503i;
                    ob5 ob5VarM7966j = ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 310.0f * fM11729d, 0.0f, 2);
                    mx0 mx0Var = fv7.f10105j;
                    s15 s15VarM9036c = qz0.m9036c(mx0Var, false);
                    int iHashCode = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l = k93Var.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7966j);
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
                    uz0 uz0Var = uz0.f36301a;
                    ob5 ob5VarM7978v = ob8.m7978v(uz0Var.mo10593a(lb5Var), mx0Var, true);
                    s15 s15VarM9036c2 = qz0.m9036c(mx0Var, false);
                    int iHashCode2 = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l2 = k93Var.m6082l();
                    ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM7978v);
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
                        k93Var.m6080k(dc4Var);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(qh1Var, k93Var, s15VarM9036c2);
                    tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
                    ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
                    tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P2);
                    ob5 ob5VarM5965v = k15.m5965v(ld0.m6765r(z14.m12788B(jo7.m5784G(ob8.m7968l(lb5Var, fM11729d2, f2), 0.0f, (f - 184.0f) * fM11729d, 1), new md1((byte) 8)), new md1((byte) 9)), bc1.f2454h, ve1.f36956a, null, 12);
                    s15 s15VarM9036c3 = qz0.m9036c(mx0Var, false);
                    int iHashCode3 = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l3 = k93Var.m6082l();
                    ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, ob5VarM5965v);
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
                        k93Var.m6080k(dc4Var);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(qh1Var, k93Var, s15VarM9036c3);
                    tt4.m10372G(qh1Var2, k93Var, n16VarM6082l3);
                    ml1.m7232t(iHashCode3, k93Var, qh1Var3, k93Var);
                    tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P3);
                    float f3 = 0.5f * fM11729d;
                    vv6.m11118d(hr3.m4698b((ae2) ud2.f35460b.getValue(), k93Var, 0), null, e72.m2813g(uz0Var.mo10593a(lb5Var), f3, f3, null), null, tm1.f34373c, 0.0f, null, k93Var, 24632, 104);
                    k93 k93Var2 = k93Var;
                    k93Var2.m6090p(true);
                    k93Var2.m6090p(true);
                    ob5 ob5VarM7533T = ni0.m7533T(ni0.m7531R(ob8.m7962f(lb5Var, 1.0f), 28.0f, 0.0f, 2), 0.0f, f * fM11729d, 0.0f, 74.0f * fM11729d, 5);
                    C0890xz c0890xz = r00.f29642c;
                    kx0 kx0Var = fv7.f10117v;
                    int i = 0;
                    xc1 xc1VarM11457a = wc1.m11457a(c0890xz, kx0Var, k93Var2, 0);
                    int iHashCode4 = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l4 = k93Var2.m6082l();
                    ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var2, ob5VarM7533T);
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(dc4Var);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a);
                    tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l4);
                    ml1.m7232t(iHashCode4, k93Var2, qh1Var3, k93Var2);
                    tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P4);
                    boolean z2 = true;
                    C0964zz c0964zz = new C0964zz(6.0f * fM11729d, true, new fr2((byte) 3));
                    Object objM6051Q = k93Var2.m6051Q();
                    if (objM6051Q == ti1.f33974a) {
                        objM6051Q = new md1((byte) 7);
                        k93Var2.m6083l0(objM6051Q);
                    }
                    ob5 ob5VarM2744b = e38.m2744b(lb5Var, true, (y73) objM6051Q);
                    xc1 xc1VarM11457a2 = wc1.m11457a(c0964zz, kx0Var, k93Var2, 0);
                    int iHashCode5 = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l5 = k93Var2.m6082l();
                    ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var2, ob5VarM2744b);
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(dc4Var);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a2);
                    tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l5);
                    ml1.m7232t(iHashCode5, k93Var2, qh1Var3, k93Var2);
                    tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P5);
                    k93Var2.m6065c0(-1890126042);
                    for (String str : zl5.m13005E(ec4.m2880a((dl8) tk8.f34315y.getValue(), new Object[0], k93Var2), ec4.m2880a((dl8) gk8.f11430x.getValue(), new Object[0], k93Var2))) {
                        long j = bc1.f2451e;
                        q03 q03VarM1996C = cp4.m1996C(k93Var2);
                        long jM8958n = qu4.m8958n(19.5d);
                        qu4.m8951g(jM8958n);
                        long jM8963s = qu4.m8963s(rx8.m9446c(jM8958n) * fM11729d, jM8958n & 1095216660480L);
                        long jM8959o = qu4.m8959o(24);
                        qu4.m8951g(jM8959o);
                        long jM8963s2 = qu4.m8963s(rx8.m9446c(jM8959o) * fM11729d, jM8959o & 1095216660480L);
                        long jM8958n2 = qu4.m8958n(-0.6d);
                        qu4.m8951g(jM8958n2);
                        k93 k93Var3 = k93Var2;
                        pw8.m8565b(str, null, j, jM8963s, null, null, q03VarM1996C, qu4.m8963s(rx8.m9446c(jM8958n2) * fM11729d, jM8958n2 & 1095216660480L), null, null, jM8963s2, 0, false, 0, 0, null, new lx8(0L, 0L, null, null, null, 0L, null, null, 0, 0, 0L, new lo4(io4.f14934b, 17, i), 15728639), k93Var3, 384, 0, 128618);
                        z2 = true;
                        i = i;
                        k93Var2 = k93Var3;
                    }
                    int i2 = i;
                    boolean z3 = z2;
                    k93Var2.m6090p(i2);
                    k93Var2.m6090p(z3);
                    xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 8.0f * fM11729d));
                    String strM2880a = ec4.m2880a((dl8) xj8.f40464i0.getValue(), new Object[i2], k93Var2);
                    long jM5801h = jo7.m5801h(4288716960L);
                    q03 q03VarM1997D = cp4.m1997D(k93Var2);
                    long jM8959o2 = qu4.m8959o(15);
                    qu4.m8951g(jM8959o2);
                    long jM8963s3 = qu4.m8963s(rx8.m9446c(jM8959o2) * fM11729d, jM8959o2 & 1095216660480L);
                    long jM8959o3 = qu4.m8959o(26);
                    qu4.m8951g(jM8959o3);
                    k93 k93Var4 = k93Var2;
                    pw8.m8565b(strM2880a, null, jM5801h, jM8963s3, null, null, q03VarM1997D, 0L, null, null, qu4.m8963s(rx8.m9446c(jM8959o3) * fM11729d, jM8959o3 & 1095216660480L), 0, false, 0, 0, null, null, k93Var4, 384, 0, 259946);
                    xo4.m12268c(k93Var4, ob8.m7964h(lb5Var, 16.0f * fM11729d));
                    qp4.m8843b(w73Var, null, false, jd4.m5641b(mc4.f21848q9, new Object[i2]), null, e72.m2831y(548367294, new y50(fM11729d, z3 ? (byte) 1 : (byte) 0), k93Var4), k93Var4, 196608, 22);
                    k93Var4.m6090p(z3);
                    k93Var4.m6090p(z3);
                } else {
                    k93Var.m6056W();
                }
                return dc9.f5870a;
            default:
                u15 u15Var = (u15) obj;
                o15 o15Var = (o15) obj2;
                nl1 nl1Var = (nl1) obj3;
                u15Var.getClass();
                o15Var.getClass();
                int iM8076f = ol1.m8076f(j15.m5435C(((Number) ((jg8) obj4).getValue()).floatValue() * u15Var.mo859r0(f)), nl1Var.f24018a);
                l36 l36VarMo30s = o15Var.mo30s(nl1.m7596a(nl1Var.f24018a, 0, 0, iM8076f, iM8076f, 3));
                return u15Var.mo7507T(l36VarMo30s.f19043i, l36VarMo30s.f19044j, xn2.f40641i, new C0077c0(l36VarMo30s, (byte) 24));
        }
    }
}
