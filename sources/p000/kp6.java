package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kp6 implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f18409i = 0;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ w73 f18410j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ w73 f18411k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ ef5 f18412l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f18413m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f18414n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f18415o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f18416p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f18417q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f18418r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f18419s;

    public /* synthetic */ kp6(nb3 nb3Var, w73 w73Var, jk4 jk4Var, fs6 fs6Var, kz2 kz2Var, ef5 ef5Var, w73 w73Var2, ef5 ef5Var2, ef5 ef5Var3, ef5 ef5Var4) {
        this.f18413m = nb3Var;
        this.f18410j = w73Var;
        this.f18414n = jk4Var;
        this.f18415o = fs6Var;
        this.f18416p = kz2Var;
        this.f18412l = ef5Var;
        this.f18411k = w73Var2;
        this.f18417q = ef5Var2;
        this.f18418r = ef5Var3;
        this.f18419s = ef5Var4;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x02ae  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v37 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v41 */
    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        w73 w73Var;
        w73 w73Var2;
        boolean z;
        w73 w73Var3;
        String strM10313g;
        String strM2880a;
        int i;
        String strM2880a2;
        boolean z2;
        boolean z3;
        boolean z4;
        byte b = this.f18409i;
        dc9 dc9Var = dc9.f5870a;
        C0769up c0769up = ti1.f33974a;
        Object obj4 = this.f18419s;
        Object obj5 = this.f18418r;
        Object obj6 = this.f18417q;
        Object obj7 = this.f18416p;
        Object obj8 = this.f18415o;
        Object obj9 = this.f18414n;
        Object obj10 = this.f18413m;
        lb5 lb5Var = lb5.f19503i;
        switch (b) {
            case 0:
                nb3 nb3Var = (nb3) obj10;
                jk4 jk4Var = (jk4) obj9;
                fs6 fs6Var = (fs6) obj8;
                kz2 kz2Var = (kz2) obj7;
                ef5 ef5Var = (ef5) obj6;
                ef5 ef5Var2 = (ef5) obj5;
                ef5 ef5Var3 = (ef5) obj4;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                k93 k93Var = (k93) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= k93Var.m6072g(zBooleanValue) ? 4 : 2;
                }
                if (k93Var.m6053T(iIntValue & 1, (iIntValue & 19) != 18)) {
                    w73 w73Var4 = this.f18410j;
                    ef5 ef5Var4 = this.f18412l;
                    if (zBooleanValue) {
                        k93Var.m6065c0(-766930721);
                        qq6.m8870c(((rq6) ef5Var4.getValue()).f31009b.size(), nb3Var, w73Var4, ni0.m7533T(ni0.m7531R(j15.m5440H(qp4.m8847f(ob8.m7962f(lb5Var, 1.0f))), 24.0f, 0.0f, 2), 0.0f, 18.0f, 0.0f, 0.0f, 13), !((rq6) ef5Var4.getValue()).f31012e, k93Var, nb3.f23497d << 3);
                        k93Var.m6090p(false);
                    } else {
                        k93Var.m6065c0(-301819973);
                        String str = jk4Var != null ? jk4Var.f16353c : null;
                        if (str == null) {
                            str = "";
                        }
                        String str2 = str;
                        es6 es6Var = fs6Var.f9926d;
                        boolean zM6074h = k93Var.m6074h(kz2Var) | k93Var.m6070f(ef5Var4) | k93Var.m6070f(w73Var4);
                        w73 w73Var5 = this.f18411k;
                        boolean zM6070f = zM6074h | k93Var.m6070f(w73Var5);
                        Object objM6051Q = k93Var.m6051Q();
                        if (zM6070f || objM6051Q == c0769up) {
                            C0533oc c0533oc = new C0533oc((Object) kz2Var, (Object) w73Var4, (Object) w73Var5, ef5Var4, (byte) 22);
                            k93Var.m6083l0(c0533oc);
                            objM6051Q = c0533oc;
                        }
                        w73 w73Var6 = (w73) objM6051Q;
                        if (((rq6) ef5Var4.getValue()).f31008a || jk4Var == null || fs6Var.f9931i || fs6Var.f9939q) {
                            k93Var.m6065c0(-766058196);
                            k93Var.m6090p(false);
                            w73Var = null;
                        } else {
                            k93Var.m6065c0(-766153675);
                            boolean zM6074h2 = k93Var.m6074h(kz2Var) | k93Var.m6070f(ef5Var);
                            Object objM6051Q2 = k93Var.m6051Q();
                            if (zM6074h2 || objM6051Q2 == c0769up) {
                                objM6051Q2 = new C0201fc(kz2Var, ef5Var, (byte) 4);
                                k93Var.m6083l0(objM6051Q2);
                            }
                            k93Var.m6090p(false);
                            w73Var = (w73) objM6051Q2;
                        }
                        if (((rq6) ef5Var4.getValue()).f31008a || jk4Var == null) {
                            k93Var.m6065c0(-765916340);
                            k93Var.m6090p(false);
                            w73Var2 = null;
                        } else {
                            k93Var.m6065c0(-765982028);
                            boolean zM6074h3 = k93Var.m6074h(kz2Var) | k93Var.m6070f(ef5Var2);
                            Object objM6051Q3 = k93Var.m6051Q();
                            if (zM6074h3 || objM6051Q3 == c0769up) {
                                objM6051Q3 = new C0201fc(kz2Var, ef5Var2, (byte) 5);
                                k93Var.m6083l0(objM6051Q3);
                            }
                            k93Var.m6090p(false);
                            w73Var2 = (w73) objM6051Q3;
                        }
                        if (((rq6) ef5Var4.getValue()).f31008a || jk4Var == null) {
                            z = false;
                            k93Var.m6065c0(-765782420);
                            k93Var.m6090p(false);
                            w73Var3 = null;
                        } else {
                            k93Var.m6065c0(-765839459);
                            boolean zM6074h4 = k93Var.m6074h(kz2Var) | k93Var.m6070f(ef5Var3);
                            Object objM6051Q4 = k93Var.m6051Q();
                            if (zM6074h4 || objM6051Q4 == c0769up) {
                                objM6051Q4 = new C0201fc(kz2Var, ef5Var3, (byte) 6);
                                k93Var.m6083l0(objM6051Q4);
                            }
                            z = false;
                            k93Var.m6090p(false);
                            w73Var3 = (w73) objM6051Q4;
                        }
                        hq6.m4665A(str2, nb3Var, es6Var, w73Var6, w73Var, w73Var2, w73Var3, k93Var, nb3.f23497d << 3);
                        k93Var.m6090p(z);
                    }
                } else {
                    k93Var.m6056W();
                }
                break;
            default:
                yh8 yh8Var = (yh8) obj10;
                List<eb2> list = (List) obj9;
                List<eb2> list2 = (List) obj8;
                final y73 y73Var = (y73) obj7;
                final y73 y73Var2 = (y73) obj6;
                final y73 y73Var3 = (y73) obj5;
                final y73 y73Var4 = (y73) obj4;
                k93 k93Var2 = (k93) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((yc1) obj).getClass();
                if (k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    n90 n90Var = yh8Var.f41890c;
                    boolean z5 = yh8Var.f41892e;
                    ih8 ih8Var = yh8Var.f41891d;
                    boolean z6 = yh8Var.f41889b;
                    Long lValueOf = n90Var != null ? Long.valueOf(n90Var.f23443a) : null;
                    if (lValueOf == null || (strM10313g = th8.m10313g(lValueOf.longValue())) == null) {
                        strM10313g = "—";
                    }
                    Long l = lValueOf;
                    String str3 = strM10313g;
                    jg8 jg8VarM12565a = ya8.m12565a(yh8Var.m12640b() ? th8.f33966b : bc1.f2451e, x11.m11780Q(180, 0, null, 6), "storage-amount-color", k93Var2, 432, 8);
                    if (z6) {
                        k93Var2.m6065c0(861777192);
                        strM2880a = ec4.m2880a((dl8) gj8.f11284q.getValue(), new Object[0], k93Var2);
                    } else {
                        k93Var2.m6065c0(861778970);
                        strM2880a = ec4.m2880a((dl8) oj8.f25672q.getValue(), new Object[0], k93Var2);
                    }
                    k93Var2.m6090p(false);
                    String str4 = strM2880a;
                    long j = bc1.f2451e;
                    pw8.m8565b(str4, null, j, qu4.m8959o(14), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var2, 24960, 48, 259946);
                    xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 12.0f));
                    pw8.m8565b(str3, null, ((bc1) jg8VarM12565a.getValue()).f2457a, qu4.m8959o(26), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(34), 0, false, 0, 0, null, null, k93Var2, 24576, 48, 259946);
                    xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 20.0f));
                    Long lM5105a = ih8Var.m5105a();
                    if (lM5105a == null) {
                        k93Var2.m6065c0(945698346);
                        k93Var2.m6090p(false);
                    } else {
                        k93Var2.m6065c0(945698347);
                        th8.m10312f(l != null ? l.longValue() : 0L, lM5105a.longValue(), yh8Var.m12640b(), k93Var2, 0);
                        wv8.m11689h(lb5Var, 14.0f, k93Var2, false);
                    }
                    ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
                    cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10114s, k93Var2, 0);
                    int iHashCode = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l = k93Var2.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7962f);
                    ni1.f23866d.getClass();
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(te4.f33812a0);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var2, cu7VarM628a);
                    tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var2);
                    tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
                    long j2 = th8.f33965a;
                    pw8.m8565b(str3, new if4(1.0f, true), j2, qu4.m8959o(12), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var2, 24960, 0, 261992);
                    Integer num = ih8Var.f14600i;
                    if (num == null) {
                        k93Var2.m6065c0(1266323444);
                        i = 0;
                        k93Var2.m6090p(false);
                        strM2880a2 = null;
                    } else {
                        i = 0;
                        k93Var2.m6065c0(1266323445);
                        strM2880a2 = ec4.m2880a((dl8) bk8.f2824J0.getValue(), new Object[]{Integer.valueOf(num.intValue())}, k93Var2);
                        k93Var2.m6090p(false);
                    }
                    if (strM2880a2 == null) {
                        k93Var2.m6065c0(1841966209);
                        strM2880a2 = ec4.m2880a((dl8) gk8.f11354I0.getValue(), new Object[i], k93Var2);
                    } else {
                        k93Var2.m6065c0(1841963791);
                    }
                    k93Var2.m6090p(i);
                    pw8.m8565b(strM2880a2, null, j2, qu4.m8959o(12), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var2, 24960, 0, 261994);
                    ov6.m8170A(k93Var2, true, lb5Var, 20.0f, k93Var2);
                    if (yh8Var.f41888a || z5) {
                        z2 = false;
                    } else {
                        n90 n90Var2 = yh8Var.f41890c;
                        if ((n90Var2 != null ? n90Var2.f23443a : 0L) > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                    Object objM6051Q5 = k93Var2.m6051Q();
                    if (objM6051Q5 == c0769up) {
                        objM6051Q5 = new pp6(this.f18412l, (byte) 27);
                        k93Var2.m6083l0(objM6051Q5);
                    }
                    th8.m10308b(384, (w73) objM6051Q5, k93Var2, z2, z5);
                    xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 20.0f));
                    int i2 = 0;
                    th8.m10309c(yh8Var, this.f18410j, k93Var2, 0);
                    th8.m10311e(yh8Var, this.f18411k, k93Var2, 0);
                    if (z6 || !list.isEmpty()) {
                        tc5.m10179v(k93Var2, 946585691, lb5Var, 24.0f, k93Var2);
                        String strM2880a3 = ec4.m2880a((dl8) tj8.f34156q0.getValue(), new Object[0], k93Var2);
                        q03 q03VarM1997D = cp4.m1997D(k93Var2);
                        long jM8959o = qu4.m8959o(14);
                        long jM8959o2 = qu4.m8959o(20);
                        Object objM6051Q6 = k93Var2.m6051Q();
                        if (objM6051Q6 == c0769up) {
                            objM6051Q6 = new a78((byte) 8);
                            k93Var2.m6083l0(objM6051Q6);
                        }
                        pw8.m8565b(strM2880a3, e38.m2744b(lb5Var, false, (y73) objM6051Q6), j, jM8959o, null, null, q03VarM1997D, 0L, null, null, jM8959o2, 0, false, 0, 0, null, null, k93Var2, 24960, 48, 259944);
                        xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 18.0f));
                        if (list.isEmpty()) {
                            k93Var2.m6065c0(946938037);
                            pw8.m8565b(ec4.m2880a((dl8) gk8.f11338A0.getValue(), new Object[0], k93Var2), null, j2, qu4.m8959o(r1), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(18), 0, false, 0, 0, null, null, k93Var2, 24960, 48, 259946);
                            z3 = false;
                            k93Var2.m6090p(false);
                        } else {
                            k93Var2.m6065c0(947158137);
                            for (final eb2 eb2Var : list) {
                                boolean zM6070f2 = k93Var2.m6070f(y73Var) | k93Var2.m6074h(eb2Var);
                                Object objM6051Q7 = k93Var2.m6051Q();
                                if (zM6070f2 || objM6051Q7 == c0769up) {
                                    final byte b2 = 1;
                                    objM6051Q7 = new w73() { // from class: ph8
                                        @Override // p000.w73
                                        /* JADX INFO: renamed from: b */
                                        public final Object mo240b() {
                                            byte b3 = b2;
                                            dc9 dc9Var2 = dc9.f5870a;
                                            eb2 eb2Var2 = eb2Var;
                                            y73 y73Var5 = y73Var;
                                            switch (b3) {
                                                case 0:
                                                    y73Var5.mo37c(eb2Var2);
                                                    break;
                                                case 1:
                                                    y73Var5.mo37c(eb2Var2);
                                                    break;
                                                case 2:
                                                    y73Var5.mo37c(eb2Var2);
                                                    break;
                                                default:
                                                    y73Var5.mo37c(eb2Var2);
                                                    break;
                                            }
                                            return dc9Var2;
                                        }
                                    };
                                    k93Var2.m6083l0(objM6051Q7);
                                }
                                w73 w73Var7 = (w73) objM6051Q7;
                                boolean zM6070f3 = k93Var2.m6070f(y73Var2) | k93Var2.m6074h(eb2Var);
                                Object objM6051Q8 = k93Var2.m6051Q();
                                if (zM6070f3 || objM6051Q8 == c0769up) {
                                    final byte b3 = 2;
                                    objM6051Q8 = new w73() { // from class: ph8
                                        @Override // p000.w73
                                        /* JADX INFO: renamed from: b */
                                        public final Object mo240b() {
                                            byte b4 = b3;
                                            dc9 dc9Var2 = dc9.f5870a;
                                            eb2 eb2Var2 = eb2Var;
                                            y73 y73Var5 = y73Var2;
                                            switch (b4) {
                                                case 0:
                                                    y73Var5.mo37c(eb2Var2);
                                                    break;
                                                case 1:
                                                    y73Var5.mo37c(eb2Var2);
                                                    break;
                                                case 2:
                                                    y73Var5.mo37c(eb2Var2);
                                                    break;
                                                default:
                                                    y73Var5.mo37c(eb2Var2);
                                                    break;
                                            }
                                            return dc9Var2;
                                        }
                                    };
                                    k93Var2.m6083l0(objM6051Q8);
                                }
                                th8.m10307a(eb2Var, w73Var7, (w73) objM6051Q8, k93Var2, eb2.f7410f);
                            }
                            z3 = false;
                            k93Var2.m6090p(false);
                        }
                        k93Var2.m6090p(z3);
                        i2 = z3;
                    } else {
                        k93Var2.m6065c0(947309324);
                        k93Var2.m6090p(false);
                    }
                    if (z6 || !list2.isEmpty()) {
                        tc5.m10179v(k93Var2, 947394481, lb5Var, 24.0f, k93Var2);
                        String strM2880a4 = ec4.m2880a((dl8) tj8.f34148m0.getValue(), new Object[i2], k93Var2);
                        long j3 = bc1.f2451e;
                        q03 q03VarM1997D2 = cp4.m1997D(k93Var2);
                        long jM8959o3 = qu4.m8959o(14);
                        long jM8959o4 = qu4.m8959o(20);
                        Object objM6051Q9 = k93Var2.m6051Q();
                        if (objM6051Q9 == c0769up) {
                            objM6051Q9 = new a78((byte) 9);
                            k93Var2.m6083l0(objM6051Q9);
                        }
                        pw8.m8565b(strM2880a4, e38.m2744b(lb5Var, false, (y73) objM6051Q9), j3, jM8959o3, null, null, q03VarM1997D2, 0L, null, null, jM8959o4, 0, false, 0, 0, null, null, k93Var2, 24960, 48, 259944);
                        xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 18.0f));
                        if (list2.isEmpty()) {
                            k93Var2.m6065c0(947741464);
                            pw8.m8565b(ec4.m2880a((dl8) gk8.f11433y0.getValue(), new Object[0], k93Var2), null, th8.f33965a, qu4.m8959o(12), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(18), 0, false, 0, 0, null, null, k93Var2, 24960, 48, 259946);
                            z4 = false;
                            k93Var2.m6090p(false);
                        } else {
                            k93Var2.m6065c0(947955395);
                            for (final eb2 eb2Var2 : list2) {
                                boolean zM6070f4 = k93Var2.m6070f(y73Var3) | k93Var2.m6074h(eb2Var2);
                                Object objM6051Q10 = k93Var2.m6051Q();
                                if (zM6070f4 || objM6051Q10 == c0769up) {
                                    final byte b4 = 3;
                                    objM6051Q10 = new w73() { // from class: ph8
                                        @Override // p000.w73
                                        /* JADX INFO: renamed from: b */
                                        public final Object mo240b() {
                                            byte b5 = b4;
                                            dc9 dc9Var2 = dc9.f5870a;
                                            eb2 eb2Var3 = eb2Var2;
                                            y73 y73Var5 = y73Var3;
                                            switch (b5) {
                                                case 0:
                                                    y73Var5.mo37c(eb2Var3);
                                                    break;
                                                case 1:
                                                    y73Var5.mo37c(eb2Var3);
                                                    break;
                                                case 2:
                                                    y73Var5.mo37c(eb2Var3);
                                                    break;
                                                default:
                                                    y73Var5.mo37c(eb2Var3);
                                                    break;
                                            }
                                            return dc9Var2;
                                        }
                                    };
                                    k93Var2.m6083l0(objM6051Q10);
                                }
                                w73 w73Var8 = (w73) objM6051Q10;
                                boolean zM6070f5 = k93Var2.m6070f(y73Var4) | k93Var2.m6074h(eb2Var2);
                                Object objM6051Q11 = k93Var2.m6051Q();
                                if (zM6070f5 || objM6051Q11 == c0769up) {
                                    final byte b5 = 0;
                                    objM6051Q11 = new w73() { // from class: ph8
                                        @Override // p000.w73
                                        /* JADX INFO: renamed from: b */
                                        public final Object mo240b() {
                                            byte b6 = b5;
                                            dc9 dc9Var2 = dc9.f5870a;
                                            eb2 eb2Var3 = eb2Var2;
                                            y73 y73Var5 = y73Var4;
                                            switch (b6) {
                                                case 0:
                                                    y73Var5.mo37c(eb2Var3);
                                                    break;
                                                case 1:
                                                    y73Var5.mo37c(eb2Var3);
                                                    break;
                                                case 2:
                                                    y73Var5.mo37c(eb2Var3);
                                                    break;
                                                default:
                                                    y73Var5.mo37c(eb2Var3);
                                                    break;
                                            }
                                            return dc9Var2;
                                        }
                                    };
                                    k93Var2.m6083l0(objM6051Q11);
                                }
                                th8.m10307a(eb2Var2, w73Var8, (w73) objM6051Q11, k93Var2, eb2.f7410f);
                            }
                            z4 = false;
                            k93Var2.m6090p(false);
                        }
                        k93Var2.m6090p(z4);
                    } else {
                        k93Var2.m6065c0(948096972);
                        k93Var2.m6090p(i2);
                    }
                } else {
                    k93Var2.m6056W();
                }
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ kp6(yh8 yh8Var, w73 w73Var, w73 w73Var2, List list, List list2, ef5 ef5Var, y73 y73Var, y73 y73Var2, y73 y73Var3, y73 y73Var4) {
        this.f18413m = yh8Var;
        this.f18410j = w73Var;
        this.f18411k = w73Var2;
        this.f18414n = list;
        this.f18415o = list2;
        this.f18412l = ef5Var;
        this.f18416p = y73Var;
        this.f18417q = y73Var2;
        this.f18418r = y73Var3;
        this.f18419s = y73Var4;
    }
}
