package p000;

import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zd1 implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f43170i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ w73 f43171j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f43172k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f43173l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f43174m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f43175n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f43176o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f43177p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f43178q;

    public /* synthetic */ zd1(e42 e42Var, jg8 jg8Var, ef5 ef5Var, it5 it5Var, o01 o01Var, i80 i80Var, w73 w73Var, ef5 ef5Var2) {
        this.f43172k = e42Var;
        this.f43173l = jg8Var;
        this.f43174m = ef5Var;
        this.f43175n = it5Var;
        this.f43176o = o01Var;
        this.f43177p = i80Var;
        this.f43171j = w73Var;
        this.f43178q = ef5Var2;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        int i;
        byte b = this.f43170i;
        dc9 dc9Var = dc9.f5870a;
        dc4 dc4Var = te4.f33812a0;
        lb5 lb5Var = lb5.f19503i;
        C0769up c0769up = ti1.f33974a;
        Object obj4 = this.f43178q;
        Object obj5 = this.f43177p;
        Object obj6 = this.f43176o;
        Object obj7 = this.f43175n;
        Object obj8 = this.f43174m;
        Object obj9 = this.f43173l;
        Object obj10 = this.f43172k;
        switch (b) {
            case 0:
                jy7 jy7Var = (jy7) obj10;
                n19 n19Var = (n19) obj8;
                qe8 qe8Var = (qe8) obj7;
                w73 w73Var = (w73) obj6;
                jy7 jy7Var2 = (jy7) obj9;
                y73 y73Var = (y73) obj5;
                y73 y73Var2 = (y73) obj4;
                wz0 wz0Var = (wz0) obj;
                k93 k93Var = (k93) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                wz0Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= k93Var.m6070f(wz0Var) ? 4 : 2;
                }
                if (k93Var.m6053T(iIntValue & 1, (iIntValue & 19) != 18)) {
                    float f = ((gb2) nv4.m7756o(new gb2(wz0Var.m11728c() - 434.0f), new gb2(88.0f), new gb2(420.0f))).f10801i;
                    ob5 ob5VarM7960d = ob8.m7960d(lb5Var, 1.0f);
                    C0890xz c0890xz = r00.f29642c;
                    kx0 kx0Var = fv7.f10117v;
                    xc1 xc1VarM11457a = wc1.m11457a(c0890xz, kx0Var, k93Var, 0);
                    y73 y73Var3 = y73Var2;
                    int iHashCode = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l = k93Var.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7960d);
                    ni1.f23866d.getClass();
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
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
                    ob5 ob5VarM6747Q = ld0.m6747Q(ob8.m7962f(tc5.m10164g(k93Var, ob5VarM11941P, qh1Var4, 1.0f, true), 1.0f), jy7Var, false, 14);
                    xc1 xc1VarM11457a2 = wc1.m11457a(c0890xz, kx0Var, k93Var, 0);
                    int iHashCode2 = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l2 = k93Var.m6082l();
                    ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM6747Q);
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
                        k93Var.m6080k(dc4Var);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(qh1Var, k93Var, xc1VarM11457a2);
                    tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
                    ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
                    tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P2);
                    fe1.m3467c(0, w73Var, k93Var, !n19Var.f23128d);
                    xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 24.0f));
                    String strM2880a = ec4.m2880a((dl8) ok8.f25726D.getValue(), new Object[0], k93Var);
                    long j = bc1.f2451e;
                    q03 q03VarM1996C = cp4.m1996C(k93Var);
                    long jM8959o = qu4.m8959o(28);
                    long jM8959o2 = qu4.m8959o(38);
                    long jM8959o3 = qu4.m8959o(0);
                    ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
                    Object objM6051Q = k93Var.m6051Q();
                    if (objM6051Q == c0769up) {
                        objM6051Q = new md1((byte) 4);
                        k93Var.m6083l0(objM6051Q);
                    }
                    pw8.m8565b(strM2880a, e38.m2744b(ob5VarM7962f, false, (y73) objM6051Q), j, jM8959o, null, null, q03VarM1996C, jM8959o3, null, null, jM8959o2, 0, false, 0, 0, null, null, k93Var, 100688256, 48, 259688);
                    xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 16.0f));
                    pw8.m8565b(ec4.m2880a((dl8) gj8.f11236K.getValue(), new Object[0], k93Var), ob8.m7962f(lb5Var, 1.0f), fe1.f9263b, qu4.m8959o(14), null, null, cp4.m1997D(k93Var), qu4.m8959o(0), null, null, qu4.m8959o(22), 0, false, 0, 0, null, null, k93Var, 100688304, 48, 259688);
                    ob5 ob5VarM4228G = gp4.m4228G(ld0.m6747Q(ld0.m6766s(z14.m12788B(ob8.m7965i(ov6.m8180h(lb5Var, 20.0f, k93Var, lb5Var, 1.0f), 88.0f, f), new md1((byte) 1)), new ae1(jy7Var2, (byte) 0)), jy7Var2, false, 14));
                    xc1 xc1VarM11457a3 = wc1.m11457a(c0890xz, kx0Var, k93Var, 0);
                    int iHashCode3 = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l3 = k93Var.m6082l();
                    ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, ob5VarM4228G);
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
                        k93Var.m6080k(dc4Var);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(qh1Var, k93Var, xc1VarM11457a3);
                    tt4.m10372G(qh1Var2, k93Var, n16VarM6082l3);
                    ml1.m7232t(iHashCode3, k93Var, qh1Var3, k93Var);
                    tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P3);
                    k93Var.m6065c0(-1558700863);
                    int i2 = 0;
                    for (Object obj11 : yd1.f41701k) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            zl5.m13018R();
                            throw null;
                        }
                        yd1 yd1Var = (yd1) obj11;
                        boolean z = n19Var.f23126b == yd1Var;
                        boolean zM7404b = n19Var.m7404b();
                        y73 y73Var4 = y73Var3;
                        boolean zM6070f = k93Var.m6070f(y73Var4) | k93Var.m6066d(yd1Var.ordinal());
                        Object objM6051Q2 = k93Var.m6051Q();
                        if (zM6070f || objM6051Q2 == c0769up) {
                            objM6051Q2 = new C0058bh(y73Var4, yd1Var, (byte) 29);
                            k93Var.m6083l0(objM6051Q2);
                        }
                        fe1.m3469e(yd1Var, z, zM7404b, (w73) objM6051Q2, k93Var, 0);
                        if (i2 != zl5.m13046y(yd1.f41701k)) {
                            k93Var.m6065c0(-1003231606);
                            fy5.m3815d(null, 0.5f, bc1.m1005c(0.065f, bc1.f2451e), k93Var, 432, 1);
                            k93Var.m6090p(false);
                        } else {
                            k93Var.m6065c0(-1003101871);
                            k93Var.m6090p(false);
                        }
                        i2 = i3;
                        y73Var3 = y73Var4;
                    }
                    xo4.m12268c(k93Var, ov6.m8179g(k93Var, false, true, lb5Var, 18.0f));
                    byte b2 = n19.f23124g;
                    fe1.m3466b(n19Var, y73Var, k93Var, b2);
                    wv8.m11689h(lb5Var, 12.0f, k93Var, true);
                    String str = n19Var.f23129e;
                    if (str == null || nl8.m7654p0(str)) {
                        i = 0;
                        k93Var.m6065c0(692605845);
                        k93Var.m6090p(false);
                    } else {
                        tc5.m10179v(k93Var, 692286793, lb5Var, 10.0f, k93Var);
                        String str2 = n19Var.f23129e;
                        long j2 = fe1.f9264c;
                        q03 q03VarM1997D = cp4.m1997D(k93Var);
                        long jM8959o4 = qu4.m8959o(12);
                        long jM8959o5 = qu4.m8959o(18);
                        long jM8959o6 = qu4.m8959o(0);
                        ob5 ob5VarM7962f2 = ob8.m7962f(lb5Var, 1.0f);
                        Object objM6051Q3 = k93Var.m6051Q();
                        if (objM6051Q3 == c0769up) {
                            objM6051Q3 = new md1((byte) 5);
                            k93Var.m6083l0(objM6051Q3);
                        }
                        pw8.m8565b(str2, e38.m2744b(ob5VarM7962f2, false, (y73) objM6051Q3), j2, jM8959o4, null, null, q03VarM1997D, jM8959o6, null, null, jM8959o5, 0, false, 0, 0, null, null, k93Var, 100688256, 48, 259688);
                        i = 0;
                        k93Var.m6090p(false);
                    }
                    xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 8.0f));
                    pw8.m8565b(ec4.m2880a((dl8) bk8.f2888s0.getValue(), new Object[i], k93Var), ob8.m7962f(lb5Var, 1.0f), fe1.f9263b, qu4.m8959o(12), null, null, cp4.m1997D(k93Var), qu4.m8959o(i), null, null, qu4.m8959o(18), 0, false, 0, 0, null, null, k93Var, 100688304, 48, 259688);
                    xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 16.0f));
                    boolean zM6070f2 = k93Var.m6070f(qe8Var);
                    w73 w73Var2 = this.f43171j;
                    boolean zM6070f3 = zM6070f2 | k93Var.m6070f(w73Var2);
                    Object objM6051Q4 = k93Var.m6051Q();
                    if (zM6070f3 || objM6051Q4 == c0769up) {
                        objM6051Q4 = new ee1(qe8Var, w73Var2, (byte) 0);
                        k93Var.m6083l0(objM6051Q4);
                    }
                    fe1.m3470f(n19Var, (w73) objM6051Q4, k93Var, b2);
                    k93Var.m6090p(true);
                } else {
                    k93Var.m6056W();
                }
                return dc9Var;
            default:
                e42 e42Var = (e42) obj10;
                jg8 jg8Var = (jg8) obj9;
                ef5 ef5Var = (ef5) obj8;
                it5 it5Var = (it5) obj7;
                o01 o01Var = (o01) obj6;
                i80 i80Var = (i80) obj5;
                ef5 ef5Var2 = (ef5) obj4;
                gw5 gw5Var = (gw5) obj;
                k93 k93Var2 = (k93) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                gw5Var.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= k93Var2.m6070f(gw5Var) ? 4 : 2;
                }
                if (!k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    k93Var2.m6056W();
                    return dc9Var;
                }
                final float fMo859r0 = e42Var.mo859r0(85.0f);
                Object objM6051Q5 = k93Var2.m6051Q();
                if (objM6051Q5 == c0769up) {
                    objM6051Q5 = new gy5(0.0f);
                    k93Var2.m6083l0(objM6051Q5);
                }
                gy5 gy5Var = (gy5) objM6051Q5;
                Object objM6051Q6 = k93Var2.m6051Q();
                if (objM6051Q6 == c0769up) {
                    objM6051Q6 = new at5(gy5Var);
                    k93Var2.m6083l0(objM6051Q6);
                }
                at5 at5Var = (at5) objM6051Q6;
                float fM4324h = gy5Var.m4324h();
                final float f2 = -(fM4324h > fMo859r0 ? fMo859r0 : fM4324h);
                Integer numValueOf2 = Integer.valueOf(((Number) ef5Var.getValue()).intValue());
                Object objM6051Q7 = k93Var2.m6051Q();
                if (objM6051Q7 == c0769up) {
                    objM6051Q7 = new C0935z6(gy5Var, null, (byte) 17);
                    k93Var2.m6083l0(objM6051Q7);
                }
                ni0.m7556k((m83) objM6051Q7, k93Var2, numValueOf2);
                ob5 ob5VarM13011K = zl5.m13011K(ni0.m7533T(ob8.m7960d(lb5Var, 1.0f), 0.0f, 0.0f, 0.0f, gw5Var.mo1367a(), 7), at5Var, null);
                boolean zM6070f4 = k93Var2.m6070f(jg8Var);
                Object objM6051Q8 = k93Var2.m6051Q();
                if (zM6070f4 || objM6051Q8 == c0769up) {
                    objM6051Q8 = new ip0(jg8Var, (byte) 19);
                    k93Var2.m6083l0(objM6051Q8);
                }
                ob5 ob5VarM6764q = ld0.m6764q(ob5VarM13011K, (y73) objM6051Q8);
                mx0 mx0Var = fv7.f10105j;
                s15 s15VarM9036c = qz0.m9036c(mx0Var, false);
                int iHashCode4 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l4 = k93Var2.m6082l();
                ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var2, ob5VarM6764q);
                ni1.f23866d.getClass();
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(dc4Var);
                } else {
                    k93Var2.m6089o0();
                }
                qh1 qh1Var5 = fv7.f10075F;
                tt4.m10372G(qh1Var5, k93Var2, s15VarM9036c);
                qh1 qh1Var6 = fv7.f10074E;
                tt4.m10372G(qh1Var6, k93Var2, n16VarM6082l4);
                Integer numValueOf3 = Integer.valueOf(iHashCode4);
                qh1 qh1Var7 = fv7.f10076G;
                tt4.m10372G(qh1Var7, k93Var2, numValueOf3);
                tt4.m10369D(k93Var2);
                qh1 qh1Var8 = fv7.f10073D;
                tt4.m10372G(qh1Var8, k93Var2, ob5VarM11941P4);
                se7 se7Var = it5Var.f15163F;
                ef5 ef5VarM9511j = s05.m9511j(se7Var, se7Var.getValue(), k93Var2, 0, 0);
                boolean zM6070f5 = k93Var2.m6070f((Map) ef5VarM9511j.getValue());
                Object objM6051Q9 = k93Var2.m6051Q();
                if (zM6070f5 || objM6051Q9 == c0769up) {
                    objM6051Q9 = xb1.m12040T0(((Map) ef5VarM9511j.getValue()).values());
                    k93Var2.m6083l0(objM6051Q9);
                }
                List list = (List) objM6051Q9;
                ob5 ob5VarM7960d2 = ob8.m7960d(lb5Var, 1.0f);
                Object objM6051Q10 = k93Var2.m6051Q();
                if (objM6051Q10 == c0769up) {
                    objM6051Q10 = new wl5((byte) 29);
                    k93Var2.m6083l0(objM6051Q10);
                }
                ob5 ob5VarM12788B = z14.m12788B(ob5VarM7960d2, (y73) objM6051Q10);
                boolean zM6064c = k93Var2.m6064c(f2);
                Object objM6051Q11 = k93Var2.m6051Q();
                if (zM6064c || objM6051Q11 == c0769up) {
                    objM6051Q11 = new s50(f2, (byte) 3);
                    k93Var2.m6083l0(objM6051Q11);
                }
                ob5 ob5VarM6766s = ld0.m6766s(ob5VarM12788B, (y73) objM6051Q11);
                s15 s15VarM9036c2 = qz0.m9036c(mx0Var, false);
                int iHashCode5 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l5 = k93Var2.m6082l();
                ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var2, ob5VarM6766s);
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(dc4Var);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(qh1Var5, k93Var2, s15VarM9036c2);
                tt4.m10372G(qh1Var6, k93Var2, n16VarM6082l5);
                ml1.m7232t(iHashCode5, k93Var2, qh1Var7, k93Var2);
                tt4.m10372G(qh1Var8, k93Var2, ob5VarM11941P5);
                int iIntValue3 = ((Number) ef5Var.getValue()).intValue();
                ob5 ob5VarM7960d3 = ob8.m7960d(lb5Var, 1.0f);
                Integer numValueOf4 = Integer.valueOf(iIntValue3);
                Object objM6051Q12 = k93Var2.m6051Q();
                if (objM6051Q12 == c0769up) {
                    objM6051Q12 = new xs5((byte) 0);
                    k93Var2.m6083l0(objM6051Q12);
                }
                iz1.m5355b(numValueOf4, ob5VarM7960d3, (y73) objM6051Q12, null, "step_transition", null, e72.m2831y(-131494469, new ew3(it5Var, o01Var, i80Var, this.f43171j, list, (byte) 4), k93Var2), k93Var2, 1597872, 40);
                k93Var2.m6090p(true);
                ob5 ob5VarM7962f3 = ob8.m7962f(lb5Var, 1.0f);
                boolean zM6064c2 = k93Var2.m6064c(f2) | k93Var2.m6064c(fMo859r0);
                Object objM6051Q13 = k93Var2.m6051Q();
                if (zM6064c2 || objM6051Q13 == c0769up) {
                    objM6051Q13 = new y73() { // from class: ys5
                        @Override // p000.y73
                        /* JADX INFO: renamed from: c */
                        public final Object mo37c(Object obj12) {
                            ar7 ar7Var = (ar7) obj12;
                            ar7Var.getClass();
                            float f3 = f2;
                            ar7Var.m560D(f3);
                            ar7Var.m562c(1.0f - (Math.abs(f3) / fMo859r0));
                            return dc9.f5870a;
                        }
                    };
                    k93Var2.m6083l0(objM6051Q13);
                }
                ob5 ob5VarM12788B2 = z14.m12788B(ob5VarM7962f3, (y73) objM6051Q13);
                xc1 xc1VarM11457a4 = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
                int iHashCode6 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l6 = k93Var2.m6082l();
                ob5 ob5VarM11941P6 = C0863x8.m11941P(k93Var2, ob5VarM12788B2);
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(dc4Var);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(qh1Var5, k93Var2, xc1VarM11457a4);
                tt4.m10372G(qh1Var6, k93Var2, n16VarM6082l6);
                ml1.m7232t(iHashCode6, k93Var2, qh1Var7, k93Var2);
                tt4.m10372G(qh1Var8, k93Var2, ob5VarM11941P6);
                WeakHashMap weakHashMap = nn9.f24117w;
                xo4.m12268c(k93Var2, yb4.m12570D(lb5Var, s05.m9513l(k93Var2).f24123f));
                vv6.m11118d(hr3.m4698b((ae2) ud2.f35480v.getValue(), k93Var2, 0), null, ob8.m7974r(ob8.m7964h(new gk3(fv7.f10118w), 70.0f), 70.0f), null, null, 0.0f, null, k93Var2, 56, 120);
                k93Var2.m6090p(true);
                boolean z2 = !(((float) s05.m9513l(k93Var2).f24120c.m5833e().f24595d) > e42Var.mo859r0(80.0f));
                ob5 ob5VarM10834b = uz0.f36301a.m10834b(lb5Var, fv7.f10112q);
                tp2 tp2VarM8099d = op2.m8099d(x11.m11780Q(150, 0, null, 6), 2);
                k99 k99VarM11780Q = x11.m11780Q(150, 0, null, 6);
                Object objM6051Q14 = k93Var2.m6051Q();
                if (objM6051Q14 == c0769up) {
                    objM6051Q14 = new xs5((byte) 1);
                    k93Var2.m6083l0(objM6051Q14);
                }
                tp2 tp2VarM10355a = tp2VarM8099d.m10355a(op2.m8103h(k99VarM11780Q, (y73) objM6051Q14));
                ks2 ks2VarM8100e = op2.m8100e(x11.m11780Q(150, 0, null, 6), 2);
                k99 k99VarM11780Q2 = x11.m11780Q(150, 0, null, 6);
                Object objM6051Q15 = k93Var2.m6051Q();
                if (objM6051Q15 == c0769up) {
                    objM6051Q15 = new wl5((byte) 25);
                    k93Var2.m6083l0(objM6051Q15);
                }
                hz0.m4753K(z2, ob5VarM10834b, tp2VarM10355a, ks2VarM8100e.m6384a(op2.m8105j(k99VarM11780Q2, (y73) objM6051Q15)), null, e72.m2831y(87848515, new C0645rc((byte) 21, ef5Var, (Object) it5Var, (Object) ef5Var2), k93Var2), k93Var2, 200064, 16);
                k93Var2.m6090p(true);
                return dc9Var;
        }
    }

    public /* synthetic */ zd1(jy7 jy7Var, n19 n19Var, qe8 qe8Var, w73 w73Var, w73 w73Var2, jy7 jy7Var2, y73 y73Var, y73 y73Var2) {
        this.f43172k = jy7Var;
        this.f43174m = n19Var;
        this.f43175n = qe8Var;
        this.f43171j = w73Var;
        this.f43176o = w73Var2;
        this.f43173l = jy7Var2;
        this.f43177p = y73Var;
        this.f43178q = y73Var2;
    }
}
