package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class uq6 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public boolean f36021m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ fr6 f36022n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ String f36023o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ long f36024p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ String f36025q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ long f36026r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ jk4 f36027s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ boolean f36028t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uq6(fr6 fr6Var, String str, long j, String str2, long j2, jk4 jk4Var, boolean z, nn1 nn1Var) {
        super(2, nn1Var);
        this.f36022n = fr6Var;
        this.f36023o = str;
        this.f36024p = j;
        this.f36025q = str2;
        this.f36026r = j2;
        this.f36027s = jk4Var;
        this.f36028t = z;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((uq6) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new uq6(this.f36022n, this.f36023o, this.f36024p, this.f36025q, this.f36026r, this.f36027s, this.f36028t, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        Object value;
        Object value2;
        Object objMo25g;
        Object value3;
        Object value4;
        Object value5;
        fr6 fr6Var = this.f36022n;
        mg8 mg8Var = fr6Var.f9881l;
        w73 w73Var = fr6Var.f9877h;
        w73 w73Var2 = fr6Var.f9876g;
        boolean z = this.f36021m;
        boolean z2 = this.f36028t;
        long j = this.f36026r;
        String str = this.f36025q;
        long j2 = this.f36024p;
        String str2 = this.f36023o;
        try {
            if (!z) {
                yy4.m12769w(obj);
                if (fr6Var.m3631f(j2, str2) && z14.m12812k(w73Var2.mo240b(), str) && ((Number) w73Var.mo240b()).longValue() == j) {
                    n83 n83Var = fr6Var.f9874e;
                    jk4 jk4Var = this.f36027s;
                    Boolean boolValueOf = Boolean.valueOf(z2);
                    this.f36021m = true;
                    objMo25g = n83Var.mo25g(jk4Var, boolValueOf, this);
                    ap1 ap1Var = ap1.f1423i;
                    if (objMo25g == ap1Var) {
                        return ap1Var;
                    }
                } else if (fr6Var.m3631f(j2, str2) && z14.m12812k(w73Var2.mo240b(), str) && ((Number) w73Var.mo240b()).longValue() == j) {
                    do {
                        value2 = mg8Var.getValue();
                    } while (!mg8Var.m7179k(value2, fs6.m3650b((fs6) value2, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 268369919)));
                }
                return dc9.f5870a;
            }
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
            objMo25g = obj;
            qq7 qq7Var = (qq7) objMo25g;
            qo1 qo1Var = this.f27540j;
            qo1Var.getClass();
            b04.m782t(qo1Var);
            if (fr6Var.m3631f(j2, str2) && z14.m12812k(w73Var2.mo240b(), str) && ((Number) w73Var.mo240b()).longValue() == j) {
                if (qq7Var instanceof pq7) {
                    boolean z3 = this.f36028t;
                    while (true) {
                        Object value6 = mg8Var.getValue();
                        boolean z4 = z3;
                        if (mg8Var.m7179k(value6, fs6.m3650b((fs6) value6, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, z4, false, false, null, false, null, false, null, false, null, null, false, 268402687))) {
                            break;
                        }
                        z3 = z4;
                    }
                } else {
                    if (!(qq7Var instanceof nq7)) {
                        throw new sf1();
                    }
                    do {
                        value4 = mg8Var.getValue();
                    } while (!mg8Var.m7179k(value4, fs6.m3650b((fs6) value4, null, null, null, null, false, false, 0L, null, false, false, false, false, false, z2 ? jd4.m5641b(mc4.f21357K3, new Object[0]) : jd4.m5641b(mc4.f21842q3, new Object[0]), false, false, false, null, false, null, false, null, false, null, null, false, 268419071)));
                }
                if (fr6Var.m3631f(j2, str2) && z14.m12812k(w73Var2.mo240b(), str) && ((Number) w73Var.mo240b()).longValue() == j) {
                    do {
                        value5 = mg8Var.getValue();
                    } while (!mg8Var.m7179k(value5, fs6.m3650b((fs6) value5, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 268369919)));
                }
            } else if (fr6Var.m3631f(j2, str2) && z14.m12812k(w73Var2.mo240b(), str) && ((Number) w73Var.mo240b()).longValue() == j) {
                do {
                    value3 = mg8Var.getValue();
                } while (!mg8Var.m7179k(value3, fs6.m3650b((fs6) value3, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 268369919)));
            }
            return dc9.f5870a;
        } catch (Throwable th) {
            if (fr6Var.m3631f(j2, str2) && z14.m12812k(w73Var2.mo240b(), str) && ((Number) w73Var.mo240b()).longValue() == j) {
                do {
                    value = mg8Var.getValue();
                } while (!mg8Var.m7179k(value, fs6.m3650b((fs6) value, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 268369919)));
            }
            throw th;
        }
    }
}
