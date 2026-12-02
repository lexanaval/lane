package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ps1 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ long f27759m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ boolean f27760n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ es1 f27761o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ float f27762p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ cs1 f27763q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ uj7 f27764r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ ef5 f27765s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ ef5 f27766t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ ef5 f27767u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ y73 f27768v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ps1(long j, boolean z, es1 es1Var, float f, cs1 cs1Var, uj7 uj7Var, ef5 ef5Var, ef5 ef5Var2, ef5 ef5Var3, y73 y73Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f27759m = j;
        this.f27760n = z;
        this.f27761o = es1Var;
        this.f27762p = f;
        this.f27763q = cs1Var;
        this.f27764r = uj7Var;
        this.f27765s = ef5Var;
        this.f27766t = ef5Var2;
        this.f27767u = ef5Var3;
        this.f27768v = y73Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        ps1 ps1Var = (ps1) mo6u((nn1) obj2, (zo1) obj);
        dc9 dc9Var = dc9.f5870a;
        ps1Var.mo7w(dc9Var);
        return dc9Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new ps1(this.f27759m, this.f27760n, this.f27761o, this.f27762p, this.f27763q, this.f27764r, this.f27765s, this.f27766t, this.f27767u, this.f27768v, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        yy4.m12769w(obj);
        p34 p34Var = (p34) this.f27765s.getValue();
        if (p34Var != null) {
            p34Var.mo895i(null);
        }
        this.f27766t.setValue(Boolean.FALSE);
        long j = this.f27759m;
        boolean zM4956e = ib8.m4956e(j);
        dc9 dc9Var = dc9.f5870a;
        if (!zM4956e && !this.f27760n) {
            long jM785w = b04.m785w(b04.m756T(this.f27762p, this.f27761o.f8327a), j);
            ef5 ef5Var = this.f27767u;
            fs1 fs1Var = (fs1) ef5Var.getValue();
            y73 y73Var = this.f27768v;
            cs1 cs1Var = this.f27763q;
            if (fs1Var != null) {
                uj7 uj7Var = fs1Var.f9909b;
                if (ib8.m4952a(fs1Var.f9908a, j) && fs1Var.f9911d == cs1Var) {
                    float fMax = Math.max(fs1Var.f9912e, b04.m779q(jM785w, uj7Var));
                    fs1 fs1VarM3646a = fs1.m3646a(fs1Var, null, this.f27762p, fMax, b04.m776n(this.f27759m, jM785w, uj7Var, fMax, fs1Var.f9913f), 11);
                    ef5Var.setValue(fs1VarM3646a);
                    y73Var.mo37c(fs1VarM3646a);
                    return dc9Var;
                }
            }
            fs1 fs1Var2 = new fs1(this.f27759m, b04.m774l(this.f27764r.m10735i(b04.m778p(this.f27759m, jM785w, 1.0f, 0L)), cs1Var.f5030j), this.f27762p, this.f27763q, 1.0f, 0L);
            ef5Var.setValue(fs1Var2);
            y73Var.mo37c(fs1Var2);
        }
        return dc9Var;
    }
}
