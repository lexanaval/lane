package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class em7 implements zo1, yl7 {

    /* JADX INFO: renamed from: l */
    public static final w61 f8000l = new w61((byte) 0);

    /* JADX INFO: renamed from: i */
    public final qo1 f8001i;

    /* JADX INFO: renamed from: j */
    public final em7 f8002j = this;

    /* JADX INFO: renamed from: k */
    public volatile qo1 f8003k;

    public em7(qo1 qo1Var) {
        this.f8001i = qo1Var;
    }

    @Override // p000.yl7
    /* JADX INFO: renamed from: a */
    public final void mo1110a() {
        m3028d();
    }

    @Override // p000.yl7
    /* JADX INFO: renamed from: b */
    public final void mo1111b() {
        m3028d();
    }

    /* JADX INFO: renamed from: d */
    public final void m3028d() {
        synchronized (this.f8002j) {
            qo1 qo1Var = this.f8003k;
            if (qo1Var == null) {
                this.f8003k = f8000l;
            } else {
                b04.m773k(qo1Var, new u13((byte) 0));
            }
        }
    }

    @Override // p000.zo1
    /* JADX INFO: renamed from: f */
    public final qo1 mo672f() {
        qo1 qo1VarMo88J;
        qo1 qo1Var = this.f8003k;
        if (qo1Var == null || qo1Var == f8000l) {
            fj1 fj1Var = (fj1) this.f8001i.mo89O(fj1.f9499j);
            qo1 dm7Var = fj1Var != null ? new dm7(fj1Var, this) : tn2.f34412i;
            synchronized (this.f8002j) {
                qo1 qo1Var2 = this.f8003k;
                if (qo1Var2 == null) {
                    qo1 qo1Var3 = this.f8001i;
                    qo1VarMo88J = qo1Var3.mo88J(new r34((p34) qo1Var3.mo89O(ko3.f18367w))).mo88J(tn2.f34412i).mo88J(dm7Var);
                } else if (qo1Var2 == f8000l) {
                    qo1 qo1Var4 = this.f8001i;
                    r34 r34Var = new r34((p34) qo1Var4.mo89O(ko3.f18367w));
                    r34Var.m867D(new u13((byte) 0));
                    qo1VarMo88J = qo1Var4.mo88J(r34Var).mo88J(tn2.f34412i).mo88J(dm7Var);
                } else {
                    qo1VarMo88J = qo1Var2;
                }
                this.f8003k = qo1VarMo88J;
            }
            qo1Var = qo1VarMo88J;
        }
        qo1Var.getClass();
        return qo1Var;
    }

    @Override // p000.yl7
    /* JADX INFO: renamed from: c */
    public final void mo1112c() {
    }
}
