package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class r78 {

    /* JADX INFO: renamed from: a */
    public final zo1 f30098a;

    /* JADX INFO: renamed from: b */
    public final mg8 f30099b;

    /* JADX INFO: renamed from: c */
    public final se7 f30100c;

    /* JADX INFO: renamed from: d */
    public boolean f30101d;

    /* JADX INFO: renamed from: e */
    public boolean f30102e;

    /* JADX INFO: renamed from: f */
    public long f30103f;

    /* JADX INFO: renamed from: g */
    public xf8 f30104g;

    public r78(zo1 zo1Var) {
        zo1Var.getClass();
        this.f30098a = zo1Var;
        mg8 mg8VarM51e = a25.m51e(new s78(3, (String) null));
        this.f30099b = mg8VarM51e;
        this.f30100c = ni0.m7572t(mg8VarM51e);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m9204a(long j) {
        return this.f30101d && !this.f30102e && this.f30103f == j;
    }

    /* JADX INFO: renamed from: b */
    public final void m9205b() {
        this.f30103f++;
        xf8 xf8Var = this.f30104g;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f30104g = null;
        this.f30099b.m7181m(null, new s78(3, (String) null));
    }

    /* JADX INFO: renamed from: c */
    public final void m9206c(y73 y73Var, m83 m83Var) {
        if (this.f30101d && !this.f30102e && this.f30104g == null) {
            long j = this.f30103f;
            this.f30099b.m7181m(null, new s78(2, (String) null));
            xf8 xf8VarM2776G = e65.m2776G(this.f30098a, null, cp1.f4895j, new C0631r(y73Var, this, j, m83Var, (nn1) null), 1);
            this.f30104g = xf8VarM2776G;
            xf8VarM2776G.start();
        }
    }
}
