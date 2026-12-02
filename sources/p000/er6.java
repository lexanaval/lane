package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class er6 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public boolean f8310m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ fr6 f8311n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ jk4 f8312o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ String f8313p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ long f8314q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ String f8315r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ long f8316s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ String f8317t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ long f8318u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public er6(fr6 fr6Var, jk4 jk4Var, String str, long j, String str2, long j2, String str3, long j3, nn1 nn1Var) {
        super(2, nn1Var);
        this.f8311n = fr6Var;
        this.f8312o = jk4Var;
        this.f8313p = str;
        this.f8314q = j;
        this.f8315r = str2;
        this.f8316s = j2;
        this.f8317t = str3;
        this.f8318u = j3;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((er6) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new er6(this.f8311n, this.f8312o, this.f8313p, this.f8314q, this.f8315r, this.f8316s, this.f8317t, this.f8318u, nn1Var);
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0260  */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        long j;
        Object value;
        Object objMo25g;
        Object value2;
        Object value3;
        Object value4;
        fs6 fs6Var;
        jk4 jk4Var;
        Object value5;
        Object value6;
        String str = this.f8315r;
        boolean z = this.f8310m;
        String str2 = this.f8313p;
        jk4 jk4Var2 = this.f8312o;
        long j2 = this.f8314q;
        fr6 fr6Var = this.f8311n;
        try {
            if (!z) {
                yy4.m12769w(obj);
                n83 n83Var = fr6Var.f9879j;
                this.f8310m = true;
                objMo25g = n83Var.mo25g(jk4Var2, str2, this);
                ap1 ap1Var = ap1.f1423i;
                if (objMo25g == ap1Var) {
                    return ap1Var;
                }
            } else {
                if (!z) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                objMo25g = obj;
            }
            qq7 qq7Var = (qq7) objMo25g;
            qo1 qo1Var = this.f27540j;
            qo1Var.getClass();
            b04.m782t(qo1Var);
            long j3 = fr6Var.f9864H;
            mg8 mg8Var = fr6Var.f9881l;
            dc9 dc9Var = dc9.f5870a;
            if (j3 == j2 && fr6Var.m3631f(this.f8316s, str) && z14.m12812k(fr6Var.f9876g.mo240b(), this.f8317t)) {
                j = j2;
                try {
                    if (((Number) fr6Var.f9877h.mo240b()).longValue() == this.f8318u) {
                        if (qq7Var instanceof nq7) {
                            do {
                                value6 = mg8Var.getValue();
                            } while (!mg8Var.m7179k(value6, fs6.m3650b((fs6) value6, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, v15.m10886R((uk5) ((nq7) qq7Var).f24238a), false, null, false, null, false, null, null, false, 268173311)));
                        } else {
                            if (!(qq7Var instanceof pq7)) {
                                throw new sf1();
                            }
                            jk4 jk4Var3 = (jk4) ((pq7) qq7Var).f27693a;
                            if (z14.m12812k(jk4Var3.f16351a, str) && z14.m12812k(jk4Var3.f16358h, jk4Var2.f16358h) && z14.m12812k(jk4Var3.f16361k, str2)) {
                                do {
                                    value4 = mg8Var.getValue();
                                    fs6Var = (fs6) value4;
                                    jk4Var = fs6Var.f9923a;
                                } while (!mg8Var.m7179k(value4, fs6.m3650b(fs6Var, jk4Var != null ? jk4.m5723a(jk4Var, null, null, null, null, null, null, 0, 0L, jk4Var3.f16361k, null, null, null, false, 130047) : null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 268435454)));
                            } else {
                                do {
                                    value3 = mg8Var.getValue();
                                } while (!mg8Var.m7179k(value3, fs6.m3650b((fs6) value3, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, jd4.m5641b(mc4.f21760l1, new Object[0]), false, null, false, null, false, null, null, false, 268173311)));
                            }
                        }
                        if (fr6Var.f9864H == j) {
                            fr6Var.f9863G = null;
                            do {
                                value5 = mg8Var.getValue();
                            } while (!mg8Var.m7179k(value5, fs6.m3650b((fs6) value5, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 268304383)));
                            if (fr6Var.f9865I) {
                                fr6Var.f9865I = false;
                                fr6Var.m3639s();
                            }
                        }
                    }
                    return dc9Var;
                } catch (Throwable th) {
                    th = th;
                    if (fr6Var.f9864H == j) {
                        fr6Var.f9863G = null;
                        mg8 mg8Var2 = fr6Var.f9881l;
                        do {
                            value = mg8Var2.getValue();
                        } while (!mg8Var2.m7179k(value, fs6.m3650b((fs6) value, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 268304383)));
                        if (fr6Var.f9865I) {
                            fr6Var.f9865I = false;
                            fr6Var.m3639s();
                        }
                    }
                    throw th;
                }
            }
            j = j2;
            if (fr6Var.f9864H == j) {
                fr6Var.f9863G = null;
                do {
                    value2 = mg8Var.getValue();
                } while (!mg8Var.m7179k(value2, fs6.m3650b((fs6) value2, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 268304383)));
                if (fr6Var.f9865I) {
                    fr6Var.f9865I = false;
                    fr6Var.m3639s();
                }
            }
            return dc9Var;
        } catch (Throwable th2) {
            th = th2;
            j = j2;
        }
    }
}
