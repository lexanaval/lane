package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ir4 extends gk9 {

    /* JADX INFO: renamed from: b */
    public final id0 f15050b;

    /* JADX INFO: renamed from: c */
    public final er4 f15051c;

    /* JADX INFO: renamed from: d */
    public final se7 f15052d;

    public ir4(nq4 nq4Var, id0 id0Var, C0715t8 c0715t8) {
        this.f15050b = id0Var;
        er4 er4Var = new er4(r00.m9066R(this), new C0056bf(3, nq4Var, nq4.class, "page", "page(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 10), new gr4(this, (byte) 0), new gr4(this, (byte) 1));
        this.f15051c = er4Var;
        this.f15052d = er4Var.f8270f;
        e65.m2776G(r00.m9066R(this), null, null, new C0045b4(this, null, (byte) 29), 3);
        e65.m2776G(r00.m9066R(this), null, null, new C0082c5((Object) c0715t8, ((Number) c0715t8.f33520u.f32186i.getValue()).longValue(), (Object) this, (nn1) null, (byte) 15), 3);
    }

    @Override // p000.gk9
    /* JADX INFO: renamed from: s */
    public final void mo319s() {
        er4 er4Var = this.f15051c;
        er4Var.f8273i = true;
        er4Var.f8272h = false;
        er4Var.m3155d(null);
    }

    /* JADX INFO: renamed from: t */
    public final boolean m5245t(long j) {
        id0 id0Var = this.f15050b;
        return id0Var.m5005n() == j && id0Var.m5004m() != null;
    }

    /* JADX INFO: renamed from: u */
    public final void m5246u(boolean z) {
        Object value;
        er4 er4Var = this.f15051c;
        if (er4Var.f8273i || er4Var.f8272h == z) {
            return;
        }
        er4Var.f8272h = z;
        if (z) {
            er4Var.m3158g(false);
            return;
        }
        er4Var.m3153b();
        mg8 mg8Var = er4Var.f8269e;
        do {
            value = mg8Var.getValue();
        } while (!mg8Var.m7179k(value, fr4.m3620a((fr4) value, null, false, false, false, false, null, null, null, 0L, 497)));
    }
}
