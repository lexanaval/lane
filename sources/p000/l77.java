package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class l77 extends gk9 {

    /* JADX INFO: renamed from: b */
    public final i77 f19271b;

    /* JADX INFO: renamed from: c */
    public final se7 f19272c;

    public l77(id0 id0Var, t17 t17Var, ig9 ig9Var) {
        i77 i77Var = new i77(r00.m9066R(this), new r60(4, ig9Var, ig9.class, "getUserConnections", "getUserConnections$Lane_shared(Ljava/lang/String;ZILkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 6), new q84(ig9Var, null, (byte) 2), new C0056bf(3, ig9Var, ig9.class, "setUserFollowing", "setUserFollowing$Lane_shared(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 19), new h86(t17Var, (nn1) null, (byte) 20), new g84(id0Var, (byte) 29), new k77(id0Var, (byte) 0));
        this.f19271b = i77Var;
        this.f19272c = i77Var.f14010i;
        e65.m2776G(r00.m9066R(this), null, null, new h86(id0Var, this, (nn1) null, (byte) 19), 3);
    }

    @Override // p000.gk9
    /* JADX INFO: renamed from: s */
    public final void mo319s() {
        i77 i77Var = this.f19271b;
        if (i77Var.f14015n) {
            return;
        }
        i77Var.f14015n = true;
        i77Var.f14014m = false;
        i77Var.m4907i(null);
    }

    /* JADX INFO: renamed from: t */
    public final void m6584t(boolean z) {
        Object value;
        i77 i77Var = this.f19271b;
        if (i77Var.f14015n || i77Var.f14014m == z) {
            return;
        }
        i77Var.f14014m = z;
        if (z) {
            i77Var.m4905g();
            return;
        }
        i77Var.m4901c();
        mg8 mg8Var = i77Var.f14009h;
        do {
            value = mg8Var.getValue();
        } while (!mg8Var.m7179k(value, j77.m5523a((j77) value, null, false, false, false, null, null, 115)));
    }
}
