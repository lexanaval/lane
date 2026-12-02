package p000;

import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: u3 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0747u3 implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f35032i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f35033j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f35034k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f35035l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f35036m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f35037n;

    public /* synthetic */ C0747u3(af9 af9Var, l47 l47Var, w73 w73Var, ef5 ef5Var, m83 m83Var) {
        this.f35032i = (byte) 8;
        this.f35036m = af9Var;
        this.f35034k = l47Var;
        this.f35033j = w73Var;
        this.f35035l = ef5Var;
        this.f35037n = m83Var;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0121  */
    /* JADX WARN: Code duplicated, block: B:38:0x0124  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r11v2, types: [k93] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r29v0, types: [k93] */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX INFO: renamed from: a */
    private final Object m10598a(Object obj, Object obj2, Object obj3) {
        ?? r0;
        ?? r11;
        ?? r8;
        int iOrdinal;
        af9 af9Var = (af9) this.f35036m;
        l47 l47Var = (l47) this.f35034k;
        w73 w73Var = (w73) this.f35033j;
        ef5 ef5Var = (ef5) this.f35035l;
        m83 m83Var = (m83) this.f35037n;
        k93 k93Var = (k93) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((yc1) obj).getClass();
        boolean zM6053T = k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16);
        dc9 dc9Var = dc9.f5870a;
        if (!zM6053T) {
            k93Var.m6056W();
            return dc9Var;
        }
        if (af9Var == null) {
            k93Var.m6065c0(1961862252);
            if (l47Var.f19123a) {
                k93Var.m6065c0(-1045091803);
                i47.m4873e(0, k93Var);
                k93Var.m6090p(false);
            } else {
                k93Var.m6065c0(-1045090441);
                i47.m4871c(l47Var.f19126d, w73Var, k93Var, 0);
                k93Var.m6090p(false);
            }
            k93Var.m6090p(false);
            return dc9Var;
        }
        k93Var.m6065c0(1962024661);
        k93Var.m6090p(false);
        boolean zM288a = af9Var.m288a();
        lb5 lb5Var = lb5.f19503i;
        if (zM288a) {
            r0 = 0;
            k93Var.m6065c0(1962408565);
            k93Var.m6090p(false);
            r11 = k93Var;
        } else {
            k93Var.m6065c0(1962077981);
            r0 = 0;
            pw8.m8565b(ec4.m2880a((dl8) tk8.f34313x.getValue(), new Object[0], k93Var), null, i47.f13746b, qu4.m8959o(12), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(18), 0, false, 0, 0, null, null, k93Var, 24960, 48, 259946);
            k93 k93Var2 = k93Var;
            wv8.m11689h(lb5Var, 16.0f, k93Var2, false);
            r11 = k93Var2;
        }
        z37 z37VarM5857e = jt4.m5857e(af9Var, b47.f2066i);
        z37 z37VarM5857e2 = jt4.m5857e(af9Var, b47.f2067j);
        if (!af9Var.m288a() || (iOrdinal = z37VarM5857e.ordinal()) == 0) {
            r8 = r0;
        } else if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                fr2.m3615n();
                return null;
            }
            if (z37VarM5857e2 == z37.f42797j || z37VarM5857e2 == z37.f42798k) {
                r8 = 1;
            } else {
                r8 = r0;
            }
        } else if (z37VarM5857e2 == z37.f42797j) {
            r8 = 1;
        } else {
            r8 = r0;
        }
        i47.m4875g(null, false, e72.m2831y(679938603, new dk2(af9Var, l47Var, (boolean) r8, ef5Var, m83Var), r11), r11, 384, 3);
        String str = l47Var.f19126d;
        if (str == null) {
            r11.m6065c0(1964144068);
            r11.m6090p(r0);
        } else {
            tc5.m10179v(r11, 1964144069, lb5Var, 16.0f, r11);
            i47.m4871c(str, w73Var, r11, r0);
            r11.m6090p(r0);
        }
        String str2 = l47Var.f19127e;
        if (str2 == null) {
            r11.m6065c0(1964289396);
            r11.m6090p(r0);
            return dc9Var;
        }
        tc5.m10179v(r11, 1964289397, lb5Var, 16.0f, r11);
        long j = i47.f13747c;
        q03 q03VarM1997D = cp4.m1997D(r11);
        long jM8959o = qu4.m8959o(12);
        long jM8959o2 = qu4.m8959o(18);
        ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
        Object objM6051Q = r11.m6051Q();
        if (objM6051Q == ti1.f33974a) {
            objM6051Q = new yy6((byte) 15);
            r11.m6083l0(objM6051Q);
        }
        ?? r29 = r11;
        pw8.m8565b(str2, e38.m2744b(ob5VarM7962f, r0, (y73) objM6051Q), j, jM8959o, null, null, q03VarM1997D, 0L, null, null, jM8959o2, 0, false, 0, 0, null, null, r29, 24960, 48, 259944);
        r29.m6090p(r0);
        return dc9Var;
    }

    /* JADX INFO: renamed from: e */
    private final Object m10599e(Object obj, Object obj2, Object obj3) {
        gy5 gy5Var = (gy5) this.f35036m;
        gy5 gy5Var2 = (gy5) this.f35033j;
        gy5 gy5Var3 = (gy5) this.f35034k;
        ef5 ef5Var = (ef5) this.f35035l;
        hy5 hy5Var = (hy5) this.f35037n;
        float fFloatValue = ((Float) obj).floatValue();
        float fFloatValue2 = ((Float) obj2).floatValue();
        float fFloatValue3 = ((Float) obj3).floatValue();
        gy5Var.m4325i(nv4.m7751j(fFloatValue, 0.0f, 359.999f));
        gy5Var2.m4325i(nv4.m7751j(fFloatValue2, 0.0f, 1.0f));
        gy5Var3.m4325i(nv4.m7751j(fFloatValue3, 0.0f, 1.0f));
        ArrayList arrayListM12042V0 = xb1.m12042V0((List) ef5Var.getValue());
        int iM4727h = hy5Var.m4727h();
        int i = bc1.f2456j;
        arrayListM12042V0.set(iM4727h, new bc1(C0958zt.m13119y(gy5Var.m4324h(), gy5Var2.m4324h(), gy5Var3.m4324h())));
        ef5Var.setValue(arrayListM12042V0);
        return dc9.f5870a;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        byte b = this.f35032i;
        dc4 dc4Var = te4.f33812a0;
        C0769up c0769up = ti1.f33974a;
        lb5 lb5Var = lb5.f19503i;
        dc9 dc9Var = dc9.f5870a;
        Object obj4 = this.f35037n;
        Object obj5 = this.f35035l;
        Object obj6 = this.f35034k;
        Object obj7 = this.f35033j;
        Object obj8 = this.f35036m;
        switch (b) {
            case 0:
                C0932z3 c0932z3 = (C0932z3) obj8;
                w73 w73Var = (w73) obj7;
                w73 w73Var2 = (w73) obj6;
                w73 w73Var3 = (w73) obj5;
                w73 w73Var4 = (w73) obj4;
                k93 k93Var = (k93) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((yc1) obj).getClass();
                if (k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                    m15.m7049j(null, e72.m2831y(-274410461, new C0821w3(c0932z3, w73Var, (byte) 0), k93Var), k93Var, 48);
                    xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 18.0f));
                    m15.m7049j(null, e72.m2831y(-244668262, new C0858x3(w73Var2, w73Var3, w73Var4, (byte) 0), k93Var), k93Var, 48);
                } else {
                    k93Var.m6056W();
                }
                return dc9Var;
            case 1:
                w73 w73Var5 = (w73) obj7;
                w73 w73Var6 = (w73) obj6;
                ef5 ef5Var = (ef5) obj8;
                ef5 ef5Var2 = (ef5) obj4;
                w73 w73Var7 = (w73) obj5;
                k93 k93Var2 = (k93) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((yc1) obj).getClass();
                if (k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    AbstractC0298hz.m4734c(null, e72.m2831y(696651756, new kh4(w73Var5, w73Var6, ef5Var, ef5Var2), k93Var2), k93Var2, 48, 1);
                    xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 20.0f));
                    AbstractC0298hz.m4734c(null, e72.m2831y(-893518827, new C0756uc(w73Var7, (byte) 1), k93Var2), k93Var2, 48, 1);
                } else {
                    k93Var2.m6056W();
                }
                return dc9Var;
            case 2:
                bz0 bz0Var = (bz0) obj8;
                ef5 ef5Var3 = (ef5) obj7;
                bh1 bh1Var = (bh1) obj6;
                jg8 jg8Var = (jg8) obj5;
                ef5 ef5Var4 = (ef5) obj4;
                k93 k93Var3 = (k93) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((yc1) obj).getClass();
                if (k93Var3.m6053T(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    boolean z = ((Boolean) ef5Var3.getValue()).booleanValue() && !bz0Var.m1382b();
                    boolean zM6070f = k93Var3.m6070f(ef5Var3);
                    Object objM6051Q = k93Var3.m6051Q();
                    if (zM6070f || objM6051Q == c0769up) {
                        objM6051Q = new zq0(ef5Var3, (byte) 2);
                        k93Var3.m6083l0(objM6051Q);
                    }
                    zl5.m13023b(0, (w73) objM6051Q, k93Var3, z);
                    Boolean bool = (Boolean) ef5Var3.getValue();
                    bool.getClass();
                    boolean zM6070f2 = k93Var3.m6070f(bz0Var) | k93Var3.m6070f(ef5Var3);
                    Object objM6051Q2 = k93Var3.m6051Q();
                    if (zM6070f2 || objM6051Q2 == c0769up) {
                        objM6051Q2 = new su0(bz0Var, ef5Var3, (byte) 0);
                        k93Var3.m6083l0(objM6051Q2);
                    }
                    y73 y73Var = (y73) objM6051Q2;
                    Object objM6051Q3 = k93Var3.m6051Q();
                    if (objM6051Q3 == c0769up) {
                        objM6051Q3 = new C0864x9(ef5Var4, (byte) 19);
                        k93Var3.m6083l0(objM6051Q3);
                    }
                    bh1Var.mo1172s(bool, y73Var, jg8Var, mr9.m7311u(lb5Var, (y73) objM6051Q3), k93Var3, 3072);
                } else {
                    k93Var3.m6056W();
                }
                return dc9Var;
            case 3:
                hj3 hj3Var = (hj3) obj8;
                y73 y73Var2 = (y73) obj6;
                y73 y73Var3 = (y73) obj5;
                w73 w73Var8 = (w73) obj7;
                f98 f98Var = (f98) obj4;
                k93 k93Var4 = (k93) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (k93Var4.m6053T(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    xi3.m12184f(hj3Var, y73Var2, y73Var3, w73Var8, f98Var, k93Var4, hj3.f12893p | 32768);
                } else {
                    k93Var4.m6056W();
                }
                return dc9Var;
            case 4:
                bu3 bu3Var = (bu3) obj8;
                w73 w73Var9 = (w73) obj7;
                w73 w73Var10 = (w73) obj6;
                w73 w73Var11 = (w73) obj5;
                w73 w73Var12 = (w73) obj4;
                wz0 wz0Var = (wz0) obj;
                k93 k93Var5 = (k93) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                wz0Var.getClass();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= k93Var5.m6070f(wz0Var) ? 4 : 2;
                }
                if (k93Var5.m6053T(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                    float fM7751j = nv4.m7751j(Math.min(wz0Var.m11729d() / 390.0f, wz0Var.m11728c() / 790.0f), 0.72f, 1.15f);
                    ob5 ob5VarM7960d = ob8.m7960d(lb5Var, 1.0f);
                    WeakHashMap weakHashMap = nn9.f24117w;
                    ob5 ob5VarM7533T = ni0.m7533T(ld0.m6747Q(yb4.m12570D(ob5VarM7960d, s05.m9513l(k93Var5).f24129l), ld0.m6740H(k93Var5), false, 14), 0.0f, 20.0f * fM7751j, 0.0f, 12.0f, 5);
                    kx0 kx0Var = fv7.f10118w;
                    C0890xz c0890xz = r00.f29642c;
                    xc1 xc1VarM11457a = wc1.m11457a(c0890xz, kx0Var, k93Var5, 48);
                    int iHashCode = Long.hashCode(k93Var5.f17470T);
                    n16 n16VarM6082l = k93Var5.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var5, ob5VarM7533T);
                    ni1.f23866d.getClass();
                    k93Var5.m6071f0();
                    if (k93Var5.f17469S) {
                        k93Var5.m6080k(dc4Var);
                    } else {
                        k93Var5.m6089o0();
                    }
                    qh1 qh1Var = fv7.f10075F;
                    tt4.m10372G(qh1Var, k93Var5, xc1VarM11457a);
                    qh1 qh1Var2 = fv7.f10074E;
                    tt4.m10372G(qh1Var2, k93Var5, n16VarM6082l);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    qh1 qh1Var3 = fv7.f10076G;
                    tt4.m10372G(qh1Var3, k93Var5, numValueOf);
                    tt4.m10369D(k93Var5);
                    qh1 qh1Var4 = fv7.f10073D;
                    tt4.m10372G(qh1Var4, k93Var5, ob5VarM11941P);
                    ob5 ob5VarM7531R = ni0.m7531R(ob8.m7962f(lb5Var, 1.0f), 24.0f, 0.0f, 2);
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
                    int iHashCode2 = Long.hashCode(k93Var5.f17470T);
                    n16 n16VarM6082l2 = k93Var5.m6082l();
                    ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var5, ob5VarM7531R);
                    k93Var5.m6071f0();
                    if (k93Var5.f17469S) {
                        k93Var5.m6080k(dc4Var);
                    } else {
                        k93Var5.m6089o0();
                    }
                    tt4.m10372G(qh1Var, k93Var5, s15VarM9036c);
                    tt4.m10372G(qh1Var2, k93Var5, n16VarM6082l2);
                    ml1.m7232t(iHashCode2, k93Var5, qh1Var3, k93Var5);
                    tt4.m10372G(qh1Var4, k93Var5, ob5VarM11941P2);
                    String strM5641b = jd4.m5641b(mc4.f21653e0, new Object[0]);
                    ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 48.0f);
                    mt7 mt7Var = ot7.f26218a;
                    ob5 ob5VarM2814h = e72.m2814h(ob5VarM7970n, mt7Var);
                    long j = bc1.f2451e;
                    qp4.m8843b(w73Var9, kg3.m6292o(C0863x8.m11969p(ob5VarM2814h, bc1.m1005c(0.01f, j), e65.f7205r), 1.0f, bc1.m1005c(0.11f, j), mt7Var), false, strM5641b, null, r00.f29653n, k93Var5, 196608, 20);
                    k93Var5.m6090p(true);
                    xo4.m12268c(k93Var5, ob8.m7964h(lb5Var, 36.0f * fM7751j));
                    List list = bu3Var.f3244b;
                    long j2 = bu3Var.f3243a;
                    au3.m623b(list, fM7751j, k93Var5, 0);
                    xo4.m12268c(k93Var5, ob8.m7964h(lb5Var, 34.0f * fM7751j));
                    ob5 ob5VarM7531R2 = ni0.m7531R(ob8.m7962f(lb5Var, 1.0f), 24.0f, 0.0f, 2);
                    xc1 xc1VarM11457a2 = wc1.m11457a(c0890xz, kx0Var, k93Var5, 48);
                    int iHashCode3 = Long.hashCode(k93Var5.f17470T);
                    n16 n16VarM6082l3 = k93Var5.m6082l();
                    ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var5, ob5VarM7531R2);
                    k93Var5.m6071f0();
                    if (k93Var5.f17469S) {
                        k93Var5.m6080k(dc4Var);
                    } else {
                        k93Var5.m6089o0();
                    }
                    tt4.m10372G(qh1Var, k93Var5, xc1VarM11457a2);
                    tt4.m10372G(qh1Var2, k93Var5, n16VarM6082l3);
                    ml1.m7232t(iHashCode3, k93Var5, qh1Var3, k93Var5);
                    tt4.m10372G(qh1Var4, k93Var5, ob5VarM11941P3);
                    iz1.m5361h(ec4.m2880a((dl8) bk8.f2874l0.getValue(), new Object[0], k93Var5), j, null, 3, qu4.m8959o(24), qu4.m8959o(32), k93Var5, 221232, 4);
                    xo4.m12268c(k93Var5, ob8.m7964h(lb5Var, 14.0f * fM7751j));
                    ff8 ff8Var = new ff8(j, 0L, p13.f26603o, null, null, null, null, 0L, null, null, null, 0L, null, null, 65530);
                    long j3 = j2 < 0 ? 0L : j2;
                    C0624qt c0624qt = new C0624qt();
                    c0624qt.m8930b(jd4.m5641b(mc4.f21292Fd, new Object[0]));
                    int iM8932d = c0624qt.m8932d(ff8Var);
                    try {
                        c0624qt.m8930b(j3 + " " + jd4.m5645f(j3));
                        c0624qt.m8931c(iM8932d);
                        c0624qt.m8930b(jd4.m5641b(mc4.f21903u0, new Object[0]));
                        int iM8932d2 = c0624qt.m8932d(ff8Var);
                        try {
                            c0624qt.m8930b(String.valueOf(15));
                            c0624qt.m8931c(iM8932d2);
                            c0624qt.m8930b(".");
                            C0699st c0699stM8933e = c0624qt.m8933e();
                            long j4 = au3.f1687a;
                            pw8.m8566c(c0699stM8933e, null, j4, qu4.m8959o(13), null, cp4.m1997D(k93Var5), 0L, new ir8(3), qu4.m8959o(22), 0, false, 0, 0, null, null, null, k93Var5, 24960, 48, 521066);
                            xo4.m12268c(k93Var5, ob8.m7964h(lb5Var, 16.0f * fM7751j));
                            C0624qt c0624qt2 = new C0624qt();
                            c0624qt2.m8930b(jd4.m5641b(mc4.f21503U, new Object[0]));
                            int iM8932d3 = c0624qt2.m8932d(ff8Var);
                            long j5 = (j2 < 0 ? 0L : j2) - 15;
                            if (j5 < 0) {
                                j5 = 0;
                            }
                            if (j2 < 0) {
                                j2 = 0;
                            }
                            long j6 = j2 - 15;
                            try {
                                c0624qt2.m8930b(j5 + " " + jd4.m5645f(j6 >= 0 ? j6 : 0L));
                                c0624qt2.m8931c(iM8932d3);
                                c0624qt2.m8930b(jd4.m5641b(mc4.f21839q0, new Object[0]));
                                pw8.m8566c(c0624qt2.m8933e(), null, j4, qu4.m8959o(13), null, cp4.m1997D(k93Var5), 0L, new ir8(3), qu4.m8959o(22), 0, false, 0, 0, null, null, null, k93Var5, 24960, 48, 521066);
                                xo4.m12268c(k93Var5, ob8.m7964h(lb5Var, 29.0f * fM7751j));
                                au3.m622a(bu3Var, w73Var10, w73Var11, w73Var12, k93Var5, 8);
                                k93Var5.m6090p(true);
                                k93Var5.m6090p(true);
                            } catch (Throwable th) {
                                c0624qt2.m8931c(iM8932d3);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            c0624qt.m8931c(iM8932d2);
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        c0624qt.m8931c(iM8932d);
                        throw th3;
                    }
                } else {
                    k93Var5.m6056W();
                }
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                bz0 bz0Var2 = (bz0) obj8;
                w73 w73Var13 = (w73) obj7;
                w73 w73Var14 = (w73) obj6;
                w73 w73Var15 = (w73) obj5;
                w73 w73Var16 = (w73) obj4;
                k93 k93Var6 = (k93) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((yc1) obj).getClass();
                if (!k93Var6.m6053T(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    k93Var6.m6056W();
                    return dc9Var;
                }
                ob5 ob5VarM7533T2 = ni0.m7533T(j15.m5470z(ld0.m6747Q(ob8.m7962f(lb5Var, 1.0f), ld0.m6740H(k93Var6), false, 14)), 24.0f, 0.0f, 24.0f, 32.0f, 2);
                C0890xz c0890xz2 = r00.f29642c;
                kx0 kx0Var2 = fv7.f10117v;
                xc1 xc1VarM11457a3 = wc1.m11457a(c0890xz2, kx0Var2, k93Var6, 0);
                int iHashCode4 = Long.hashCode(k93Var6.f17470T);
                n16 n16VarM6082l4 = k93Var6.m6082l();
                ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var6, ob5VarM7533T2);
                ni1.f23866d.getClass();
                k93Var6.m6071f0();
                if (k93Var6.f17469S) {
                    k93Var6.m6080k(dc4Var);
                } else {
                    k93Var6.m6089o0();
                }
                qh1 qh1Var5 = fv7.f10075F;
                tt4.m10372G(qh1Var5, k93Var6, xc1VarM11457a3);
                qh1 qh1Var6 = fv7.f10074E;
                tt4.m10372G(qh1Var6, k93Var6, n16VarM6082l4);
                Integer numValueOf2 = Integer.valueOf(iHashCode4);
                qh1 qh1Var7 = fv7.f10076G;
                tt4.m10372G(qh1Var7, k93Var6, numValueOf2);
                tt4.m10369D(k93Var6);
                qh1 qh1Var8 = fv7.f10073D;
                tt4.m10372G(qh1Var8, k93Var6, ob5VarM11941P4);
                ob5 ob5VarM7533T3 = ni0.m7533T(ob8.m7962f(lb5Var, 1.0f), 0.0f, 20.0f, 0.0f, 34.0f, 5);
                s15 s15VarM9036c2 = qz0.m9036c(fv7.f10109n, false);
                int iHashCode5 = Long.hashCode(k93Var6.f17470T);
                n16 n16VarM6082l5 = k93Var6.m6082l();
                ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var6, ob5VarM7533T3);
                k93Var6.m6071f0();
                if (k93Var6.f17469S) {
                    k93Var6.m6080k(dc4Var);
                } else {
                    k93Var6.m6089o0();
                }
                tt4.m10372G(qh1Var5, k93Var6, s15VarM9036c2);
                tt4.m10372G(qh1Var6, k93Var6, n16VarM6082l5);
                ml1.m7232t(iHashCode5, k93Var6, qh1Var7, k93Var6);
                tt4.m10372G(qh1Var8, k93Var6, ob5VarM11941P5);
                ob5 ob5VarM2814h2 = e72.m2814h(ob8.m7971o(lb5Var, 36.0f, 4.0f), ot7.m8136b(2.0f));
                long j7 = bc1.f2451e;
                qz0.m9034a(C0863x8.m11969p(ob5VarM2814h2, bc1.m1005c(0.5f, j7), e65.f7205r), k93Var6, 0);
                k93Var6.m6090p(true);
                String strM2880a = ec4.m2880a((dl8) gk8.f11403j0.getValue(), new Object[0], k93Var6);
                Object objM6051Q4 = k93Var6.m6051Q();
                if (objM6051Q4 == c0769up) {
                    objM6051Q4 = new ui4((byte) 5);
                    k93Var6.m6083l0(objM6051Q4);
                }
                pw8.m8565b(strM2880a, e38.m2744b(lb5Var, false, (y73) objM6051Q4), j7, qu4.m8959o(22), null, p13.f26603o, cp4.m1997D(k93Var6), 0L, null, null, qu4.m8959o(28), 0, false, 0, 0, null, null, k93Var6, 1597824, 48, 259880);
                xo4.m12268c(k93Var6, ob8.m7964h(lb5Var, 18.0f));
                pw8.m8565b(ec4.m2880a((dl8) oj8.f25631S.getValue(), new Object[0], k93Var6), null, zj4.f43461b, qu4.m8959o(15), null, null, cp4.m1997D(k93Var6), 0L, null, null, qu4.m8959o(22), 0, false, 0, 0, null, null, k93Var6, 24960, 48, 259946);
                xo4.m12268c(k93Var6, ob8.m7964h(lb5Var, 28.0f));
                xc1 xc1VarM11457a4 = wc1.m11457a(new C0964zz(18.0f, true, new fr2((byte) 3)), kx0Var2, k93Var6, 6);
                int iHashCode6 = Long.hashCode(k93Var6.f17470T);
                n16 n16VarM6082l6 = k93Var6.m6082l();
                ob5 ob5VarM11941P6 = C0863x8.m11941P(k93Var6, lb5Var);
                k93Var6.m6071f0();
                if (k93Var6.f17469S) {
                    k93Var6.m6080k(dc4Var);
                } else {
                    k93Var6.m6089o0();
                }
                tt4.m10372G(qh1Var5, k93Var6, xc1VarM11457a4);
                tt4.m10372G(qh1Var6, k93Var6, n16VarM6082l6);
                ml1.m7232t(iHashCode6, k93Var6, qh1Var7, k93Var6);
                tt4.m10372G(qh1Var8, k93Var6, ob5VarM11941P6);
                String strM2880a2 = ec4.m2880a((dl8) kk8.f18187g0.getValue(), new Object[0], k93Var6);
                String strM2880a3 = ec4.m2880a((dl8) tj8.f34079C.getValue(), new Object[0], k93Var6);
                pr3 pr3VarM1394h = bz4.m1394h();
                boolean zM6070f3 = k93Var6.m6070f(bz0Var2) | k93Var6.m6070f(w73Var13) | k93Var6.m6070f(w73Var14);
                Object objM6051Q5 = k93Var6.m6051Q();
                if (zM6070f3 || objM6051Q5 == c0769up) {
                    objM6051Q5 = new C0274hb(w73Var14, bz0Var2, w73Var13, (byte) 5);
                    k93Var6.m6083l0(objM6051Q5);
                }
                zj4.m12983a(0, (w73) objM6051Q5, k93Var6, pr3VarM1394h, strM2880a2, strM2880a3);
                String strM2880a4 = ec4.m2880a((dl8) oj8.f25657i0.getValue(), new Object[0], k93Var6);
                String strM2880a5 = ec4.m2880a((dl8) tj8.f34075A.getValue(), new Object[0], k93Var6);
                pr3 pr3VarM8125e = z14.f42704n;
                if (pr3VarM8125e == null) {
                    or3 or3Var = new or3("Filled.Group", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i = hi9.f12865a;
                    te8 te8Var = new te8(bc1.f2448b);
                    vk1 vk1VarM7216d = ml1.m7216d(16.0f, 11.0f);
                    vk1VarM7216d.m11066y(1.66f, 0.0f, 2.99f, -1.34f, 2.99f, -3.0f);
                    vk1VarM7216d.m11055I(17.66f, 5.0f, 16.0f, 5.0f);
                    vk1VarM7216d.m11066y(-1.66f, 0.0f, -3.0f, 1.34f, -3.0f, 3.0f);
                    vk1VarM7216d.m11056J(1.34f, 3.0f, 3.0f, 3.0f);
                    vk1VarM7216d.m11064w();
                    vk1VarM7216d.m11052F(8.0f, 11.0f);
                    vk1VarM7216d.m11066y(1.66f, 0.0f, 2.99f, -1.34f, 2.99f, -3.0f);
                    vk1VarM7216d.m11055I(9.66f, 5.0f, 8.0f, 5.0f);
                    vk1VarM7216d.m11065x(6.34f, 5.0f, 5.0f, 6.34f, 5.0f, 8.0f);
                    vk1VarM7216d.m11056J(1.34f, 3.0f, 3.0f, 3.0f);
                    vk1VarM7216d.m11064w();
                    vk1VarM7216d.m11052F(8.0f, 13.0f);
                    vk1VarM7216d.m11066y(-2.33f, 0.0f, -7.0f, 1.17f, -7.0f, 3.5f);
                    vk1VarM7216d.m11049C(1.0f, 19.0f);
                    vk1VarM7216d.m11048B(14.0f);
                    vk1VarM7216d.m11061O(-2.5f);
                    vk1VarM7216d.m11066y(0.0f, -2.33f, -4.67f, -3.5f, -7.0f, -3.5f);
                    vk1VarM7216d.m11064w();
                    vk1VarM7216d.m11052F(16.0f, 13.0f);
                    vk1VarM7216d.m11066y(-0.29f, 0.0f, -0.62f, 0.02f, -0.97f, 0.05f);
                    vk1VarM7216d.m11066y(1.16f, 0.84f, 1.97f, 1.97f, 1.97f, 3.45f);
                    vk1VarM7216d.m11049C(17.0f, 19.0f);
                    vk1VarM7216d.m11048B(6.0f);
                    vk1VarM7216d.m11061O(-2.5f);
                    vk1VarM7216d.m11066y(0.0f, -2.33f, -4.67f, -3.5f, -7.0f, -3.5f);
                    vk1VarM7216d.m11064w();
                    or3.m8122d(or3Var, (ArrayList) vk1VarM7216d.f37208i, te8Var);
                    pr3VarM8125e = or3Var.m8125e();
                    z14.f42704n = pr3VarM8125e;
                }
                pr3 pr3Var = pr3VarM8125e;
                boolean zM6070f4 = k93Var6.m6070f(bz0Var2) | k93Var6.m6070f(w73Var13) | k93Var6.m6070f(w73Var15);
                Object objM6051Q6 = k93Var6.m6051Q();
                if (zM6070f4 || objM6051Q6 == c0769up) {
                    objM6051Q6 = new C0274hb(w73Var15, bz0Var2, w73Var13, (byte) 6);
                    k93Var6.m6083l0(objM6051Q6);
                }
                zj4.m12983a(0, (w73) objM6051Q6, k93Var6, pr3Var, strM2880a4, strM2880a5);
                String strM2880a6 = ec4.m2880a((dl8) bk8.f2825K.getValue(), new Object[0], k93Var6);
                String strM2880a7 = ec4.m2880a((dl8) oj8.f25656i.getValue(), new Object[0], k93Var6);
                pr3 pr3VarM8125e2 = nv4.f24434a;
                if (pr3VarM8125e2 == null) {
                    or3 or3Var2 = new or3("Outlined.MoveToInbox", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i2 = hi9.f12865a;
                    te8 te8Var2 = new te8(bc1.f2448b);
                    vk1 vk1Var = new vk1((byte) 14);
                    vk1Var.m11052F(16.0f, 9.0f);
                    vk1Var.m11048B(-2.55f);
                    vk1Var.m11049C(13.45f, 6.0f);
                    vk1Var.m11048B(-2.9f);
                    vk1Var.m11061O(3.0f);
                    vk1Var.m11049C(8.0f, 9.0f);
                    vk1Var.m11050D(4.0f, 4.0f);
                    vk1Var.m11064w();
                    vk1Var.m11052F(19.0f, 3.0f);
                    vk1Var.m11049C(4.99f, 3.0f);
                    vk1Var.m11065x(3.88f, 3.0f, 3.0f, 3.9f, 3.0f, 5.0f);
                    vk1Var.m11061O(14.0f);
                    vk1Var.m11066y(0.0f, 1.1f, 0.88f, 2.0f, 1.99f, 2.0f);
                    vk1Var.m11049C(19.0f, 21.0f);
                    vk1Var.m11066y(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                    vk1Var.m11049C(21.0f, 5.0f);
                    vk1Var.m11066y(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                    vk1Var.m11064w();
                    vk1Var.m11052F(19.0f, 19.0f);
                    vk1Var.m11049C(5.0f, 19.0f);
                    vk1Var.m11061O(-3.0f);
                    vk1Var.m11048B(3.56f);
                    vk1Var.m11066y(0.69f, 1.19f, 1.97f, 2.0f, 3.45f, 2.0f);
                    vk1Var.m11056J(2.75f, -0.81f, 3.45f, -2.0f);
                    vk1Var.m11049C(19.0f, 16.0f);
                    vk1Var.m11061O(3.0f);
                    vk1Var.m11064w();
                    vk1Var.m11052F(19.0f, 14.0f);
                    vk1Var.m11048B(-4.99f);
                    vk1Var.m11066y(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
                    vk1Var.m11056J(-2.0f, -0.9f, -2.0f, -2.0f);
                    vk1Var.m11049C(5.0f, 14.0f);
                    vk1Var.m11050D(-0.01f, -9.0f);
                    vk1Var.m11049C(19.0f, 5.0f);
                    vk1Var.m11061O(9.0f);
                    vk1Var.m11064w();
                    or3.m8122d(or3Var2, (ArrayList) vk1Var.f37208i, te8Var2);
                    pr3VarM8125e2 = or3Var2.m8125e();
                    nv4.f24434a = pr3VarM8125e2;
                }
                pr3 pr3Var2 = pr3VarM8125e2;
                boolean zM6070f5 = k93Var6.m6070f(bz0Var2) | k93Var6.m6070f(w73Var13) | k93Var6.m6070f(w73Var16);
                Object objM6051Q7 = k93Var6.m6051Q();
                if (zM6070f5 || objM6051Q7 == c0769up) {
                    objM6051Q7 = new C0274hb(w73Var16, bz0Var2, w73Var13, (byte) 7);
                    k93Var6.m6083l0(objM6051Q7);
                }
                zj4.m12983a(0, (w73) objM6051Q7, k93Var6, pr3Var2, strM2880a6, strM2880a7);
                k93Var6.m6090p(true);
                k93Var6.m6090p(true);
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                vm4 vm4Var = (vm4) obj8;
                kz2 kz2Var = (kz2) obj6;
                ef5 ef5Var5 = (ef5) obj5;
                ef5 ef5Var6 = (ef5) obj4;
                w73 w73Var17 = (w73) obj7;
                k93 k93Var7 = (k93) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (k93Var7.m6053T(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    sm4 sm4Var = vm4Var.f37283e;
                    boolean zM6074h = k93Var7.m6074h(kz2Var) | k93Var7.m6070f(ef5Var5);
                    Object objM6051Q8 = k93Var7.m6051Q();
                    if (zM6074h || objM6051Q8 == c0769up) {
                        objM6051Q8 = new C0201fc(kz2Var, ef5Var5, (byte) 2);
                        k93Var7.m6083l0(objM6051Q8);
                    }
                    w73 w73Var18 = (w73) objM6051Q8;
                    boolean zM6070f6 = k93Var7.m6070f(ef5Var6) | k93Var7.m6070f(w73Var17);
                    Object objM6051Q9 = k93Var7.m6051Q();
                    if (zM6070f6 || objM6051Q9 == c0769up) {
                        objM6051Q9 = new k50(w73Var17, ef5Var6, (byte) 2);
                        k93Var7.m6083l0(objM6051Q9);
                    }
                    qm4.m8776g(sm4Var, w73Var18, (w73) objM6051Q9, k93Var7, 0);
                    xo4.m12268c(k93Var7, ob8.m7964h(lb5Var, 8.0f));
                } else {
                    k93Var7.m6056W();
                }
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                fs6 fs6Var = (fs6) obj8;
                w73 w73Var19 = (w73) obj7;
                ob5 ob5Var = (ob5) obj6;
                jq6 jq6Var = (jq6) obj5;
                e42 e42Var = (e42) obj4;
                k93 k93Var8 = (k93) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (k93Var8.m6053T(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    String str = fs6Var.f9925c.f5046g;
                    boolean zM6070f7 = k93Var8.m6070f(jq6Var) | k93Var8.m6070f(e42Var);
                    Object objM6051Q10 = k93Var8.m6051Q();
                    if (zM6070f7 || objM6051Q10 == c0769up) {
                        objM6051Q10 = new ap6(jq6Var, e42Var, (byte) 0);
                        k93Var8.m6083l0(objM6051Q10);
                    }
                    hq6.m4677i(str, w73Var19, mr9.m7311u(ob5Var, (y73) objM6051Q10), k93Var8, 0);
                } else {
                    k93Var8.m6056W();
                }
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return m10598a(obj, obj2, obj3);
            case 9:
                yi4 yi4Var = (yi4) obj8;
                z57 z57Var = (z57) obj7;
                n57 n57Var = (n57) obj6;
                List list2 = (List) obj5;
                String str2 = (String) obj4;
                k93 k93Var9 = (k93) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((tz0) obj).getClass();
                if (k93Var9.m6053T(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    ob5 ob5VarM5440H = j15.m5440H(ob8.m7960d(lb5Var, 1.0f));
                    iw5 iw5Var = new iw5(24.0f, 100.0f, 24.0f, 64.0f);
                    C0964zz c0964zz = new C0964zz(14.0f, true, new fr2((byte) 3));
                    boolean zM6074h2 = k93Var9.m6074h(z57Var) | k93Var9.m6074h(n57Var) | k93Var9.m6074h(list2) | k93Var9.m6070f(str2);
                    Object objM6051Q11 = k93Var9.m6051Q();
                    if (zM6074h2 || objM6051Q11 == c0769up) {
                        objM6051Q11 = new q57(list2, z57Var, n57Var, str2, (byte) 0);
                        k93Var9.m6083l0(objM6051Q11);
                    }
                    zl5.m13026e(ob5VarM5440H, yi4Var, iw5Var, c0964zz, null, null, false, null, (y73) objM6051Q11, k93Var9, 24576, 488);
                } else {
                    k93Var9.m6056W();
                }
                return dc9Var;
            case 10:
                return m10599e(obj, obj2, obj3);
            default:
                sn8 sn8Var = (sn8) obj8;
                w73 w73Var20 = (w73) obj7;
                ArrayList arrayList = (ArrayList) obj6;
                qz6 qz6Var = (qz6) obj5;
                ef5 ef5Var7 = (ef5) obj4;
                k93 k93Var10 = (k93) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ((yc1) obj).getClass();
                if (k93Var10.m6053T(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                    qz6 qz6Var2 = sn8Var.f32608c;
                    xe9 xe9Var = sn8Var.f32609d;
                    rn8.m9366g(qz6Var2, true, null, k93Var10, 48, 4);
                    xo4.m12268c(k93Var10, ob8.m7964h(lb5Var, 16.0f));
                    rn8.m9362c(6, 0, k93Var10, ni0.m7531R(lb5Var, 2.0f, 0.0f, 2));
                    xo4.m12268c(k93Var10, ob8.m7964h(lb5Var, 16.0f));
                    if (xe9Var != null) {
                        k93Var10.m6065c0(1109249488);
                        ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
                        mt7 mt7Var2 = rn8.f30839d;
                        ob5 ob5VarM4228G = gp4.m4228G(kg3.m6292o(k15.m5965v(e72.m2814h(ob5VarM7962f, mt7Var2), rn8.f30836a, rn8.f30841f, null, 12), 0.5f, bc1.m1005c(0.06f, bc1.f2451e), mt7Var2));
                        xc1 xc1VarM11457a5 = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var10, 0);
                        int iHashCode7 = Long.hashCode(k93Var10.f17470T);
                        n16 n16VarM6082l7 = k93Var10.m6082l();
                        ob5 ob5VarM11941P7 = C0863x8.m11941P(k93Var10, ob5VarM4228G);
                        ni1.f23866d.getClass();
                        k93Var10.m6071f0();
                        if (k93Var10.f17469S) {
                            k93Var10.m6080k(dc4Var);
                        } else {
                            k93Var10.m6089o0();
                        }
                        tt4.m10372G(fv7.f10075F, k93Var10, xc1VarM11457a5);
                        tt4.m10372G(fv7.f10074E, k93Var10, n16VarM6082l7);
                        tt4.m10372G(fv7.f10076G, k93Var10, Integer.valueOf(iHashCode7));
                        tt4.m10369D(k93Var10);
                        tt4.m10372G(fv7.f10073D, k93Var10, ob5VarM11941P7);
                        k93Var10.m6065c0(-1335303793);
                        for (qz6 qz6Var3 : rn8.f30840e) {
                            boolean z2 = sn8Var.f32608c == qz6Var3;
                            qz6 qz6Var4 = (z2 || sn8Var.f32617l.contains(qz6Var3)) ? qz6Var3 : null;
                            rz6 rz6VarM6124M = qz6Var4 != null ? ka5.m6124M(qz6Var4, xe9Var) : null;
                            boolean z3 = qz6Var == qz6Var3;
                            boolean z4 = !sn8Var.f32612g && arrayList.contains(qz6Var3);
                            boolean zM6070f8 = k93Var10.m6070f(ef5Var7) | k93Var10.m6066d(qz6Var3.ordinal());
                            Object objM6051Q12 = k93Var10.m6051Q();
                            if (zM6070f8 || objM6051Q12 == c0769up) {
                                objM6051Q12 = new my6(qz6Var3, ef5Var7, (byte) 21);
                                k93Var10.m6083l0(objM6051Q12);
                            }
                            rn8.m9365f(qz6Var3, rz6VarM6124M, z2, z3, z4, (w73) objM6051Q12, k93Var10, 0);
                        }
                        ov6.m8196x(k93Var10, false, true, false);
                    } else {
                        k93Var10.m6065c0(1110101895);
                        k93Var10.m6090p(false);
                    }
                    rn8.m9367h(sn8Var, w73Var20, arrayList.isEmpty(), k93Var10, 0);
                } else {
                    k93Var10.m6056W();
                }
                return dc9Var;
        }
    }

    public /* synthetic */ C0747u3(hj3 hj3Var, y73 y73Var, y73 y73Var2, w73 w73Var, f98 f98Var) {
        this.f35032i = (byte) 3;
        this.f35036m = hj3Var;
        this.f35034k = y73Var;
        this.f35035l = y73Var2;
        this.f35033j = w73Var;
        this.f35037n = f98Var;
    }

    public /* synthetic */ C0747u3(vm4 vm4Var, kz2 kz2Var, ef5 ef5Var, ef5 ef5Var2, w73 w73Var) {
        this.f35032i = (byte) 6;
        this.f35036m = vm4Var;
        this.f35034k = kz2Var;
        this.f35035l = ef5Var;
        this.f35037n = ef5Var2;
        this.f35033j = w73Var;
    }

    public /* synthetic */ C0747u3(w73 w73Var, w73 w73Var2, ef5 ef5Var, ef5 ef5Var2, w73 w73Var3) {
        this.f35032i = (byte) 1;
        this.f35033j = w73Var;
        this.f35034k = w73Var2;
        this.f35036m = ef5Var;
        this.f35037n = ef5Var2;
        this.f35035l = w73Var3;
    }

    public /* synthetic */ C0747u3(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.f35032i = b;
        this.f35036m = obj;
        this.f35033j = obj2;
        this.f35034k = obj3;
        this.f35035l = obj4;
        this.f35037n = obj5;
    }
}
