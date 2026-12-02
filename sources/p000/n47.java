package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class n47 extends gk9 {

    /* JADX INFO: renamed from: b */
    public final k47 f23245b;

    /* JADX INFO: renamed from: c */
    public final se7 f23246c;

    public n47(id0 id0Var, t17 t17Var, ig9 ig9Var) {
        k47 k47Var = new k47(r00.m9066R(this), new tz6(1, ig9Var, ig9.class, "getCurrentUserPrivacy", "getCurrentUserPrivacy$Lane_shared(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 1), new m47(t17Var, ig9Var, id0Var, null), new g84(id0Var, (byte) 26), new g84(id0Var, (byte) 27));
        this.f23245b = k47Var;
        this.f23246c = k47Var.f17299g;
        e65.m2776G(r00.m9066R(this), null, null, new h86(id0Var, this, (nn1) null, (byte) 16), 3);
    }

    @Override // p000.gk9
    /* JADX INFO: renamed from: s */
    public final void mo319s() {
        this.f23245b.m6023c();
    }

    /* JADX INFO: renamed from: t */
    public final void m7413t() {
        k47 k47Var = this.f23245b;
        mg8 mg8Var = k47Var.f17298f;
        if (((l47) mg8Var.getValue()).f19125c.isEmpty()) {
            j47 j47VarM6022b = k47Var.m6022b();
            if (j47VarM6022b == null) {
                k47Var.m6024d();
                return;
            }
            xf8 xf8Var = k47Var.f17302j;
            if (xf8Var != null) {
                xf8Var.mo895i(null);
            }
            long j = k47Var.f17301i + 1;
            k47Var.f17301i = j;
            k47Var.f17300h = j47VarM6022b;
            mg8Var.m7181m(null, new l47(null, null, 31));
            k47Var.f17302j = e65.m2776G(k47Var.f17293a, null, null, new C0082c5(k47Var, j47VarM6022b, j, (nn1) null, (byte) 23), 3);
        }
    }
}
