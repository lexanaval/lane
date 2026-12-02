package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e30 implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f7063i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f7064j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f7065k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ boolean f7066l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ boolean f7067m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ boolean f7068n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f7069o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f7070p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f7071q;

    public /* synthetic */ e30(bz0 bz0Var, w73 w73Var, w73 w73Var2, boolean z, boolean z2, boolean z3, w73 w73Var3, re9 re9Var) {
        this.f7069o = bz0Var;
        this.f7064j = w73Var;
        this.f7065k = w73Var2;
        this.f7066l = z;
        this.f7067m = z2;
        this.f7068n = z3;
        this.f7070p = w73Var3;
        this.f7071q = re9Var;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        String strM2880a;
        String strM2880a2;
        byte b = this.f7063i;
        dc4 dc4Var = te4.f33812a0;
        boolean z = this.f7068n;
        dc9 dc9Var = dc9.f5870a;
        Object obj4 = this.f7065k;
        Object obj5 = this.f7064j;
        boolean z2 = this.f7067m;
        boolean z3 = this.f7066l;
        Object obj6 = this.f7070p;
        Object obj7 = this.f7071q;
        Object obj8 = this.f7069o;
        switch (b) {
            case 0:
                s30 s30Var = (s30) obj8;
                List list = (List) obj6;
                w73 w73Var = (w73) obj5;
                w73 w73Var2 = (w73) obj4;
                String str = (String) obj7;
                k93 k93Var = (k93) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                    k93Var.m6056W();
                } else if (z3 || s30Var.f31508c || (list.isEmpty() && z2)) {
                    k93Var.m6065c0(-1307131911);
                    lb5 lb5Var = lb5.f19503i;
                    ob5 ob5VarM7964h = ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 60.0f);
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
                    int iHashCode = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l = k93Var.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7964h);
                    ni1.f23866d.getClass();
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
                        k93Var.m6080k(dc4Var);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c);
                    tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var);
                    tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
                    la7.m6675a(ob8.m7970n(lb5Var, 24.0f), bc1.f2451e, 2.0f, 0L, 0, 0.0f, k93Var, 438, 56);
                    k93Var.m6090p(true);
                    k93Var.m6090p(false);
                } else if (z) {
                    k93Var.m6065c0(-1307121769);
                    p30.m8306g(0, 0, w73Var, k93Var, ec4.m2880a((dl8) tj8.f34151o.getValue(), new Object[0], k93Var));
                    k93Var.m6090p(false);
                } else if (s30Var.f31509d) {
                    k93Var.m6065c0(-1307117670);
                    p30.m8306g(0, 0, w73Var2, k93Var, ec4.m2880a((dl8) oj8.f25628Q0.getValue(), new Object[0], k93Var));
                    k93Var.m6090p(false);
                } else if (str.length() <= 0) {
                    k93Var.m6065c0(-1307109911);
                    p30.m8306g(0, 2, null, k93Var, ec4.m2880a((dl8) gk8.f11368P0.getValue(), new Object[0], k93Var));
                    k93Var.m6090p(false);
                } else {
                    k93Var.m6065c0(-1307113053);
                    p30.m8306g(0, 2, null, k93Var, ec4.m2880a((dl8) gk8.f11374S0.getValue(), new Object[0], k93Var));
                    k93Var.m6090p(false);
                }
                break;
            case 1:
                bz0 bz0Var = (bz0) obj8;
                w73 w73Var3 = (w73) obj5;
                w73 w73Var4 = (w73) obj4;
                w73 w73Var5 = (w73) obj6;
                re9 re9Var = (re9) obj7;
                k93 k93Var2 = (k93) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((yc1) obj).getClass();
                if (!k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    k93Var2.m6056W();
                } else {
                    lb5 lb5Var2 = lb5.f19503i;
                    ob5 ob5VarM7533T = ni0.m7533T(ni0.m7531R(ob8.m7962f(lb5Var2, 1.0f), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 20.0f, 7);
                    xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
                    int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l2 = k93Var2.m6082l();
                    ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM7533T);
                    ni1.f23866d.getClass();
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(dc4Var);
                    } else {
                        k93Var2.m6089o0();
                    }
                    qh1 qh1Var = fv7.f10075F;
                    tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a);
                    qh1 qh1Var2 = fv7.f10074E;
                    tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
                    Integer numValueOf = Integer.valueOf(iHashCode2);
                    qh1 qh1Var3 = fv7.f10076G;
                    tt4.m10372G(qh1Var3, k93Var2, numValueOf);
                    tt4.m10369D(k93Var2);
                    qh1 qh1Var4 = fv7.f10073D;
                    tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P2);
                    ob5 ob5VarM7533T2 = ni0.m7533T(ob8.m7962f(lb5Var2, 1.0f), 0.0f, 22.0f, 0.0f, 32.0f, 5);
                    s15 s15VarM9036c2 = qz0.m9036c(fv7.f10109n, false);
                    int iHashCode3 = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l3 = k93Var2.m6082l();
                    ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, ob5VarM7533T2);
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(dc4Var);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(qh1Var, k93Var2, s15VarM9036c2);
                    tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l3);
                    ml1.m7232t(iHashCode3, k93Var2, qh1Var3, k93Var2);
                    tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P3);
                    qz0.m9034a(C0863x8.m11969p(ob8.m7964h(ob8.m7974r(lb5Var2, 36.0f), 4.0f), jo7.m5801h(4287269514L), ot7.f26218a), k93Var2, 0);
                    k93Var2.m6090p(true);
                    lx0 lx0Var = fv7.f10115t;
                    ob5 ob5VarM7533T3 = ni0.m7533T(lb5Var2, 0.0f, 0.0f, 0.0f, 26.0f, 7);
                    cu7 cu7VarM628a = au7.m628a(r00.f29640a, lx0Var, k93Var2, 48);
                    int iHashCode4 = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l4 = k93Var2.m6082l();
                    ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var2, ob5VarM7533T3);
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(dc4Var);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(qh1Var, k93Var2, cu7VarM628a);
                    tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l4);
                    ml1.m7232t(iHashCode4, k93Var2, qh1Var3, k93Var2);
                    tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P4);
                    byte b2 = re9.f30381p;
                    tb1.m10133a(re9Var, null, 0.0f, k93Var2, b2, 6);
                    xo4.m12268c(k93Var2, ob8.m7974r(lb5Var2, 14.0f));
                    tb1.m10136d(re9Var, null, k93Var2, b2, 2);
                    k93Var2.m6090p(true);
                    boolean z4 = !bz0Var.m1382b();
                    ob5 ob5VarM2814h = e72.m2814h(ob8.m7964h(ob8.m7962f(lb5Var2, 1.0f), 68.0f), ot7.m8136b(24.0f));
                    long jM5801h = jo7.m5801h(4279834905L);
                    nk3 nk3Var = e65.f7205r;
                    ob5 ob5VarM11969p = C0863x8.m11969p(ob5VarM2814h, jM5801h, nk3Var);
                    String strM5641b = jd4.m5641b(mc4.f21797n6, new Object[0]);
                    boolean zM6070f = k93Var2.m6070f(bz0Var) | k93Var2.m6070f(w73Var3) | k93Var2.m6070f(w73Var4);
                    Object objM6051Q = k93Var2.m6051Q();
                    C0769up c0769up = ti1.f33974a;
                    if (zM6070f || objM6051Q == c0769up) {
                        objM6051Q = new C0274hb(w73Var4, bz0Var, w73Var3, (byte) 16);
                        k93Var2.m6083l0(objM6051Q);
                    }
                    qp4.m8843b((w73) objM6051Q, ob5VarM11969p, z4, strM5641b, null, kf2.f17762n, k93Var2, 196608, 16);
                    if (z3) {
                        k93Var2.m6065c0(-1931889451);
                        boolean z5 = !bz0Var.m1382b();
                        ob5 ob5VarM11969p2 = C0863x8.m11969p(e72.m2814h(ob8.m7964h(ob8.m7962f(ni0.m7533T(lb5Var2, 0.0f, 14.0f, 0.0f, 0.0f, 13), 1.0f), 68.0f), ot7.m8136b(24.0f)), jo7.m5801h(4279834905L), nk3Var);
                        String strM5641b2 = z2 ? jd4.m5641b(mc4.f21978z0, new Object[0]) : z ? jd4.m5641b(mc4.f21862r7, new Object[0]) : jd4.m5641b(mc4.f21865ra, new Object[0]);
                        boolean zM6070f2 = k93Var2.m6070f(bz0Var) | k93Var2.m6070f(w73Var3) | k93Var2.m6070f(w73Var5);
                        Object objM6051Q2 = k93Var2.m6051Q();
                        if (zM6070f2 || objM6051Q2 == c0769up) {
                            objM6051Q2 = new C0274hb(w73Var5, bz0Var, w73Var3, (byte) 17);
                            k93Var2.m6083l0(objM6051Q2);
                        }
                        qp4.m8843b((w73) objM6051Q2, ob5VarM11969p2, z5, strM5641b2, null, e72.m2831y(694283610, new wm0(z2, z, (byte) 3), k93Var2), k93Var2, 196608, 16);
                        k93Var2.m6090p(false);
                    } else {
                        k93Var2.m6065c0(-1930903465);
                        k93Var2.m6090p(false);
                    }
                    k93Var2.m6090p(true);
                }
                break;
            default:
                fs6 fs6Var = (fs6) obj8;
                String str2 = (String) obj7;
                ob5 ob5Var = (ob5) obj6;
                ef5 ef5Var = (ef5) obj5;
                ef5 ef5Var2 = (ef5) obj4;
                k93 k93Var3 = (k93) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (!k93Var3.m6053T(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    k93Var3.m6056W();
                } else if (fs6Var.f9947y && nl8.m7654p0(str2)) {
                    k93Var3.m6065c0(1643209758);
                    pw8.m8565b(ec4.m2880a((dl8) tk8.f34300q0.getValue(), new Object[0], k93Var3), ob5Var, hq6.f13222b, qu4.m8959o(14), null, null, cp4.m1997D(k93Var3), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var3, 24960, 0, 261992);
                    k93Var3.m6090p(false);
                } else if (z3 && !((Boolean) ef5Var.getValue()).booleanValue() && nl8.m7654p0(str2)) {
                    k93Var3.m6065c0(1643528841);
                    if (z2) {
                        k93Var3.m6065c0(1854135464);
                        strM2880a2 = ec4.m2880a((dl8) gj8.f11301y0.getValue(), new Object[0], k93Var3);
                    } else {
                        k93Var3.m6065c0(1854137631);
                        strM2880a2 = ec4.m2880a((dl8) tk8.f34314x0.getValue(), new Object[0], k93Var3);
                    }
                    k93Var3.m6090p(false);
                    String str3 = strM2880a2;
                    bc1 bc1Var = (bc1) ef5Var2.getValue();
                    hq6.m4672d(0, bc1Var != null ? bc1Var.f2457a : jo7.m5801h(4294932346L), k93Var3, ob5Var, str3, this.f7068n);
                    k93Var3.m6090p(false);
                } else {
                    k93Var3.m6065c0(1644084082);
                    if (nl8.m7654p0(str2)) {
                        k93Var3.m6065c0(1854150870);
                        strM2880a = ec4.m2880a((dl8) kk8.f18176b.getValue(), new Object[0], k93Var3);
                    } else {
                        k93Var3.m6065c0(1854152467);
                        strM2880a = ec4.m2880a((dl8) gk8.f11372R0.getValue(), new Object[0], k93Var3);
                    }
                    k93Var3.m6090p(false);
                    pw8.m8565b(strM2880a, ob5Var, hq6.f13222b, qu4.m8959o(14), null, null, cp4.m1997D(k93Var3), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var3, 24960, 0, 261992);
                    k93Var3.m6090p(false);
                }
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ e30(fs6 fs6Var, String str, ob5 ob5Var, boolean z, boolean z2, boolean z3, ef5 ef5Var, ef5 ef5Var2) {
        this.f7069o = fs6Var;
        this.f7071q = str;
        this.f7070p = ob5Var;
        this.f7066l = z;
        this.f7067m = z2;
        this.f7068n = z3;
        this.f7064j = ef5Var;
        this.f7065k = ef5Var2;
    }

    public /* synthetic */ e30(boolean z, s30 s30Var, List list, boolean z2, boolean z3, w73 w73Var, w73 w73Var2, String str) {
        this.f7066l = z;
        this.f7069o = s30Var;
        this.f7070p = list;
        this.f7067m = z2;
        this.f7068n = z3;
        this.f7064j = w73Var;
        this.f7065k = w73Var2;
        this.f7071q = str;
    }
}
