package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class oi7 extends gk9 implements bi7 {

    /* JADX INFO: renamed from: b */
    public final mi7 f25506b;

    /* JADX INFO: renamed from: c */
    public final se7 f25507c;

    public oi7(xh7 xh7Var, ig9 ig9Var, id0 id0Var) {
        mi7 mi7Var = new mi7(r00.m9066R(this), new tz6(1, xh7Var, xh7.class, "getSettings", "getSettings(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 15), new zh6(2, xh7Var, xh7.class, "updateSettings", "updateSettings(Lcom/skiy/lane/data/model/UpdateRecommendationSettingsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 23), new C0887xw(ig9Var, null, (byte) 10), new k77(id0Var, (byte) 8), new k77(id0Var, (byte) 9));
        this.f25506b = mi7Var;
        this.f25507c = mi7Var.f22283h;
        e65.m2776G(r00.m9066R(this), null, null, new h86(id0Var, this, (nn1) null, (byte) 25), 3);
    }

    @Override // p000.gk9
    /* JADX INFO: renamed from: s */
    public final void mo319s() {
        this.f25506b.m7194c();
    }

    /* JADX INFO: renamed from: t */
    public final void m8041t() {
        mi7 mi7Var = this.f25506b;
        mg8 mg8Var = mi7Var.f22282g;
        if (((ni7) mg8Var.getValue()).f23886b) {
            return;
        }
        ki7 ki7VarM7193b = mi7Var.m7193b();
        if (ki7VarM7193b == null) {
            mi7Var.m7196e();
            return;
        }
        xf8 xf8Var = mi7Var.f22285j;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        xf8 xf8Var2 = mi7Var.f22286k;
        if (xf8Var2 != null) {
            xf8Var2.mo895i(null);
        }
        long j = mi7Var.f22288m + 1;
        mi7Var.f22288m = j;
        mi7Var.f22284i = ki7VarM7193b;
        mg8Var.m7181m(null, new ni7(991, null));
        mi7Var.f22285j = e65.m2776G(mi7Var.f22276a, null, null, new li7(mi7Var, ki7VarM7193b, j, null, (byte) 0), 3);
        if (z14.m12812k(mi7Var.f22284i, ki7VarM7193b)) {
            mi7Var.m7197f(ki7VarM7193b);
        }
    }
}
