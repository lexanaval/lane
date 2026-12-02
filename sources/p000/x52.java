package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class x52 extends gk9 {

    /* JADX INFO: renamed from: b */
    public final u52 f39750b;

    /* JADX INFO: renamed from: c */
    public final se7 f39751c;

    public x52(td0 td0Var, id0 id0Var) {
        Class<td0> cls = td0.class;
        int i = 0;
        u52 u52Var = new u52(r00.m9066R(this), new w52(1, td0Var, cls, "load", "load(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 0), new C0308i8(2, td0Var, cls, "revoke", "revoke(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", i, (byte) 16), new w52(1, td0Var, cls, "revokeOthers", "revokeOthers(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", i, (byte) 1), new C0850ww(id0Var, (byte) 17), new C0850ww(id0Var, (byte) 18));
        this.f39750b = u52Var;
        this.f39751c = u52Var.f35123m;
        e65.m2776G(r00.m9066R(this), null, null, new eo1(id0Var, this, null, (byte) 9), 3);
    }

    @Override // p000.gk9
    /* JADX INFO: renamed from: s */
    public final void mo319s() {
        u52 u52Var = this.f39750b;
        u52Var.f35119i = true;
        u52Var.f35118h = false;
        u52Var.m10609c();
        mg8 mg8Var = u52Var.f35122l;
        v52 v52Var = new v52(((Number) u52Var.f35116f.mo240b()).longValue(), 253);
        mg8Var.getClass();
        mg8Var.m7181m(null, v52Var);
    }

    /* JADX INFO: renamed from: t */
    public final void m11875t(boolean z) {
        u52 u52Var = this.f39750b;
        if (u52Var.f35119i || u52Var.f35118h == z) {
            return;
        }
        u52Var.f35118h = z;
        if (z) {
            u52Var.m10614h();
            return;
        }
        u52Var.m10609c();
        mg8 mg8Var = u52Var.f35122l;
        mg8Var.m7181m(null, v52.m10953a((v52) mg8Var.getValue(), null, false, false, null, null, null, false, null, 281));
    }
}
