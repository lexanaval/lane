package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class a39 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public boolean f122m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ f39 f123n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ String f124o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ boolean f125p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ c39 f126q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ long f127r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ long f128s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ long f129t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a39(f39 f39Var, String str, boolean z, c39 c39Var, long j, long j2, long j3, nn1 nn1Var) {
        super(2, nn1Var);
        this.f123n = f39Var;
        this.f124o = str;
        this.f125p = z;
        this.f126q = c39Var;
        this.f127r = j;
        this.f128s = j2;
        this.f129t = j3;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((a39) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new a39(this.f123n, this.f124o, this.f125p, this.f126q, this.f127r, this.f128s, this.f129t, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        Object objMo25g;
        c39 c39Var = this.f126q;
        mg8 mg8Var = c39Var.f3658j;
        boolean z = this.f122m;
        if (!z) {
            yy4.m12769w(obj);
            Boolean boolValueOf = Boolean.valueOf(this.f125p);
            this.f122m = true;
            objMo25g = this.f123n.mo25g(this.f124o, boolValueOf, this);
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
        boolean zM1545w = c39Var.m1545w(this.f127r);
        dc9 dc9Var = dc9.f5870a;
        if (zM1545w && this.f128s == c39Var.f3663o) {
            if (this.f129t == ((d39) mg8Var.getValue()).f5437A) {
                c39Var.f3632B = null;
                if (qq7Var instanceof pq7) {
                    c39Var.f3665q = true;
                    d39 d39Var = (d39) mg8Var.getValue();
                    long jLongValue = ((Number) ((pq7) qq7Var).f27693a).longValue();
                    mg8Var.m7181m(null, d39.m2214b(d39Var, null, jLongValue < 0 ? 0L : jLongValue, 0L, false, false, false, null, null, false, null, null, 0L, null, null, null, false, null, false, null, null, null, null, null, null, null, 0L, null, null, null, false, null, null, null, -5, 15));
                }
            }
        }
        return dc9Var;
    }
}
