package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ai8 extends gk9 {

    /* JADX INFO: renamed from: b */
    public final ig9 f871b;

    /* JADX INFO: renamed from: c */
    public final id0 f872c;

    /* JADX INFO: renamed from: d */
    public final xh8 f873d;

    /* JADX INFO: renamed from: e */
    public final se7 f874e;

    public ai8(lb0 lb0Var, ig9 ig9Var, id0 id0Var) {
        this.f871b = ig9Var;
        this.f872c = id0Var;
        Class<lb0> cls = lb0.class;
        int i = 0;
        nn1 nn1Var = null;
        xh8 xh8Var = new xh8(r00.m9066R(this), new tz6(1, lb0Var, cls, "load", "load(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 22), new tz6(1, lb0Var, cls, "clear", "clear(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", i, (byte) 23), new b18(2, lb0Var, cls, "setLimit", "setLimit(Ljava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", i, (byte) 1), new C0934z5(this, nn1Var, (byte) 13), new zh8(this, (byte) 0), new zh8(this, (byte) 1));
        this.f873d = xh8Var;
        this.f874e = xh8Var.f40326i;
        e65.m2776G(r00.m9066R(this), null, null, new w05(this, nn1Var, (byte) 24), 3);
    }

    @Override // p000.gk9
    /* JADX INFO: renamed from: s */
    public final void mo319s() {
        xh8 xh8Var = this.f873d;
        if (xh8Var.f40338u) {
            return;
        }
        xh8Var.f40338u = true;
        xh8Var.f40337t = false;
        xh8Var.m12171g();
    }

    /* JADX INFO: renamed from: t */
    public final void m320t(boolean z) {
        xh8 xh8Var = this.f873d;
        if (xh8Var.f40338u || xh8Var.f40337t == z) {
            return;
        }
        xh8Var.f40337t = z;
        if (z) {
            xh8Var.m12169e();
            return;
        }
        xf8 xf8Var = xh8Var.f40333p;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        xh8Var.f40333p = null;
        xh8Var.m12167c();
    }
}
