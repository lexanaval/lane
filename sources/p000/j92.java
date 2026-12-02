package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class j92 extends l92 implements bp1, nn1 {

    /* JADX INFO: renamed from: p */
    public static final /* synthetic */ long f15913p = t00.f33165a.objectFieldOffset(j92.class.getDeclaredField("_reusableCancellableContinuation$volatile"));
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    /* JADX INFO: renamed from: l */
    public final so1 f15914l;

    /* JADX INFO: renamed from: m */
    public final pn1 f15915m;

    /* JADX INFO: renamed from: n */
    public Object f15916n;

    /* JADX INFO: renamed from: o */
    public final Object f15917o;

    public j92(so1 so1Var, pn1 pn1Var) {
        super(-1);
        this.f15914l = so1Var;
        this.f15915m = pn1Var;
        this.f15916n = jo7.f16536j;
        this.f15917o = x11.m11776M(pn1Var.mo914q());
    }

    @Override // p000.bp1
    /* JADX INFO: renamed from: e */
    public final bp1 mo1232e() {
        return this.f15915m;
    }

    @Override // p000.l92
    /* JADX INFO: renamed from: i */
    public final Object mo5535i() {
        Object obj = this.f15916n;
        this.f15916n = jo7.f16536j;
        return obj;
    }

    @Override // p000.nn1
    /* JADX INFO: renamed from: k */
    public final void mo913k(Object obj) throws i92 {
        Throwable thM9410a = rq7.m9410a(obj);
        Object of1Var = thM9410a == null ? obj : new of1(thM9410a, false);
        pn1 pn1Var = this.f15915m;
        qo1 qo1VarMo914q = pn1Var.mo914q();
        so1 so1Var = this.f15914l;
        if (jo7.m5790M(so1Var, qo1VarMo914q)) {
            this.f15916n = of1Var;
            this.f19413k = 0;
            jo7.m5789L(so1Var, pn1Var.mo914q(), this);
            return;
        }
        gr2 gr2VarM13153a = zx8.m13153a();
        if (gr2VarM13153a.f11674k >= 4294967296L) {
            this.f15916n = of1Var;
            this.f19413k = 0;
            gr2VarM13153a.m4260d0(this);
            return;
        }
        gr2VarM13153a.m4261e0(true);
        try {
            qo1 qo1VarMo914q2 = pn1Var.mo914q();
            Object objM11781R = x11.m11781R(qo1VarMo914q2, this.f15917o);
            try {
                pn1Var.mo913k(obj);
                x11.m11773J(qo1VarMo914q2, objM11781R);
                while (gr2VarM13153a.m4263g0()) {
                }
            } catch (Throwable th) {
                x11.m11773J(qo1VarMo914q2, objM11781R);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                m6673h(th2);
            } finally {
                gr2VarM13153a.m4259c0(true);
            }
        }
    }

    @Override // p000.nn1
    /* JADX INFO: renamed from: q */
    public final qo1 mo914q() {
        return this.f15915m.mo914q();
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.f15914l + ", " + iz1.m5346P(this.f15915m) + ']';
    }

    @Override // p000.l92
    /* JADX INFO: renamed from: d */
    public final nn1 mo5534d() {
        return this;
    }
}
