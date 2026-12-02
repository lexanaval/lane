package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class c69 {

    /* JADX INFO: renamed from: a */
    public final zo1 f3777a;

    /* JADX INFO: renamed from: b */
    public final mg8 f3778b;

    /* JADX INFO: renamed from: c */
    public final se7 f3779c;

    /* JADX INFO: renamed from: d */
    public boolean f3780d;

    /* JADX INFO: renamed from: e */
    public boolean f3781e;

    /* JADX INFO: renamed from: f */
    public long f3782f;

    /* JADX INFO: renamed from: g */
    public xf8 f3783g;

    public c69(zo1 zo1Var) {
        zo1Var.getClass();
        this.f3777a = zo1Var;
        mg8 mg8VarM51e = a25.m51e(new d69(3, (String) null));
        this.f3778b = mg8VarM51e;
        this.f3779c = ni0.m7572t(mg8VarM51e);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m1596a(long j) {
        return this.f3780d && !this.f3781e && this.f3782f == j;
    }

    /* JADX INFO: renamed from: b */
    public final void m1597b() {
        this.f3782f++;
        xf8 xf8Var = this.f3783g;
        String str = null;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f3783g = null;
        this.f3778b.m7181m(null, new d69(3, str));
    }
}
