package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ya3 {

    /* JADX INFO: renamed from: a */
    public final zo1 f41599a;

    /* JADX INFO: renamed from: b */
    public final z02 f41600b;

    /* JADX INFO: renamed from: c */
    public final se7 f41601c;

    /* JADX INFO: renamed from: d */
    public final C0887xw f41602d;

    /* JADX INFO: renamed from: e */
    public final mg8 f41603e;

    /* JADX INFO: renamed from: f */
    public final se7 f41604f;

    /* JADX INFO: renamed from: g */
    public t07 f41605g;

    /* JADX INFO: renamed from: h */
    public long f41606h;

    /* JADX INFO: renamed from: i */
    public xf8 f41607i;

    /* JADX INFO: renamed from: j */
    public xf8 f41608j;

    /* JADX INFO: renamed from: k */
    public final xf8 f41609k;

    public ya3(zo1 zo1Var, z02 z02Var, se7 se7Var, C0887xw c0887xw) {
        zo1Var.getClass();
        z02Var.getClass();
        this.f41599a = zo1Var;
        this.f41600b = z02Var;
        this.f41601c = se7Var;
        this.f41602d = c0887xw;
        mg8 mg8VarM51e = a25.m51e(null);
        this.f41603e = mg8VarM51e;
        this.f41604f = ni0.m7572t(mg8VarM51e);
        this.f41609k = e65.m2776G(zo1Var, null, null, new C0045b4(this, null, (byte) 22), 3);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m12559a(long j) {
        t07 t07Var;
        return this.f41606h == j && (t07Var = this.f41605g) != null && t07Var.equals(this.f41601c.f32186i.getValue());
    }

    /* JADX INFO: renamed from: b */
    public final void m12560b() {
        this.f41606h++;
        xf8 xf8Var = this.f41607i;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        xf8 xf8Var2 = this.f41608j;
        if (xf8Var2 != null) {
            xf8Var2.mo895i(null);
        }
        this.f41607i = null;
        this.f41608j = null;
        this.f41605g = null;
        this.f41603e.m7180l(null);
    }
}
