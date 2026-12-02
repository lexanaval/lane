package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class br6 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public boolean f3178m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ fr6 f3179n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ String f3180o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ int f3181p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ String f3182q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ es6 f3183r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ long f3184s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ ck7 f3185t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public br6(fr6 fr6Var, String str, int i, String str2, es6 es6Var, long j, ck7 ck7Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f3179n = fr6Var;
        this.f3180o = str;
        this.f3181p = i;
        this.f3182q = str2;
        this.f3183r = es6Var;
        this.f3184s = j;
        this.f3185t = ck7Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((br6) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new br6(this.f3179n, this.f3180o, this.f3181p, this.f3182q, this.f3183r, this.f3184s, this.f3185t, nn1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11, types: [y22] */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v2, types: [y22] */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v9, types: [boolean] */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        ?? r12;
        Object value;
        ?? r13;
        Object objMo1172s;
        ?? r14;
        Object value2;
        fs6 fs6Var;
        Object value3;
        Object value4;
        Object value5;
        fr6 fr6Var = this.f3179n;
        mg8 mg8Var = fr6Var.f9881l;
        boolean z = this.f3178m;
        ck7 ck7Var = this.f3185t;
        int i = this.f3181p;
        long j = this.f3184s;
        String str = this.f3180o;
        ?? M3631f = 0;
        try {
            if (!z) {
                yy4.m12769w(obj);
                ks6 ks6Var = fr6Var.f9871b;
                try {
                    String str2 = this.f3180o;
                    try {
                        Integer num = new Integer(i);
                        try {
                            Boolean bool = Boolean.FALSE;
                            try {
                                String str3 = this.f3182q;
                                try {
                                    es6 es6Var = this.f3183r;
                                    this.f3178m = true;
                                    r12 = 0;
                                    try {
                                        objMo1172s = ks6Var.mo1172s(str2, num, bool, str3, es6Var, this);
                                        ap1 ap1Var = ap1.f1423i;
                                        r14 = r12;
                                        if (objMo1172s == ap1Var) {
                                            return ap1Var;
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        if (fr6Var.m3631f(j, str)) {
                                            y22 y22Var = fr6Var.f9895z;
                                            Object obj2 = ck7Var.f4584i;
                                            r13 = r12;
                                            if (obj2 != null) {
                                                if (y22Var == ((y22) obj2)) {
                                                    fr6Var.f9895z = r12;
                                                    do {
                                                        value = mg8Var.getValue();
                                                    } while (!mg8Var.m7179k(value, fs6.m3650b((fs6) value, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 268433407)));
                                                }
                                            }
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    r12 = 0;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                r12 = 0;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            r12 = 0;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        r12 = 0;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    r12 = 0;
                }
            } else {
                if (!z) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                objMo1172s = obj;
                r14 = 0;
            }
            Object nq7Var = (qq7) objMo1172s;
            qo1 qo1Var = this.f27540j;
            qo1Var.getClass();
            b04.m782t(qo1Var);
            M3631f = fr6Var.m3631f(j, str);
            if (M3631f == 0) {
                nq7 nq7Var2 = new nq7(sk5.f32500i);
                if (fr6Var.m3631f(j, str)) {
                    y22 y22Var2 = fr6Var.f9895z;
                    Object obj3 = ck7Var.f4584i;
                    r13 = r14;
                    if (obj3 != null) {
                        if (y22Var2 == ((y22) obj3)) {
                            fr6Var.f9895z = r14;
                            do {
                                value5 = mg8Var.getValue();
                            } while (!mg8Var.m7179k(value5, fs6.m3650b((fs6) value5, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 268433407)));
                        }
                    }
                }
                return nq7Var2;
            }
            if ((nq7Var instanceof pq7) && ((cl6) ((pq7) nq7Var).f27693a).f4618b.f18782c != i) {
                nq7Var = new nq7(new rk5("Unexpected playlist track page"));
            }
            if (nq7Var instanceof nq7) {
                do {
                    value4 = mg8Var.getValue();
                } while (!mg8Var.m7179k(value4, fs6.m3650b((fs6) value4, null, null, null, null, false, false, 0L, null, false, false, false, false, true, null, false, false, false, null, false, null, false, null, false, null, null, false, 268427263)));
            } else {
                if (!(nq7Var instanceof pq7)) {
                    throw new sf1();
                }
                fr6Var.f9890u = i;
                fr6Var.f9891v = ((cl6) ((pq7) nq7Var).f27693a).f4618b.f18784e;
                do {
                    value2 = mg8Var.getValue();
                    fs6Var = (fs6) value2;
                } while (!mg8Var.m7179k(value2, fs6.m3650b(fs6Var, null, v15.m10870B(xb1.m12073x0(fs6Var.f9924b, ((cl6) ((pq7) nq7Var).f27693a).f4618b.f18780a)), null, null, false, false, 0L, null, false, false, false, i < ((cl6) ((pq7) nq7Var).f27693a).f4618b.f18784e, false, null, false, false, false, null, false, null, false, null, ((cl6) ((pq7) nq7Var).f27693a).f4620d, ((cl6) ((pq7) nq7Var).f27693a).f4621e, ((cl6) ((pq7) nq7Var).f27693a).f4622f, false, 150982653)));
            }
            if (fr6Var.m3631f(j, str)) {
                y22 y22Var3 = fr6Var.f9895z;
                Object obj4 = ck7Var.f4584i;
                r13 = r14;
                if (obj4 != null) {
                    if (y22Var3 == ((y22) obj4)) {
                        fr6Var.f9895z = r14;
                        do {
                            value3 = mg8Var.getValue();
                        } while (!mg8Var.m7179k(value3, fs6.m3650b((fs6) value3, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 268433407)));
                    }
                }
            }
            return nq7Var;
        } catch (Throwable th7) {
            th = th7;
            r12 = M3631f;
        }
        z14.m12800N("request");
        throw r13;
    }
}
