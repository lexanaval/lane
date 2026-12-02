package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class b87 extends gk9 {

    /* JADX INFO: renamed from: b */
    public final x77 f2272b;

    /* JADX INFO: renamed from: c */
    public final mg8 f2273c;

    public b87(ig9 ig9Var, id0 id0Var) {
        nn1 nn1Var = null;
        int i = 0;
        int i2 = 2;
        Class<ig9> cls = ig9.class;
        x77 x77Var = new x77(r00.m9066R(this), new C0887xw(ig9Var, nn1Var, (byte) 8), new zh6(i2, ig9Var, cls, "checkUsername", "checkUsername(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", i, (byte) 18), new C0868xd(ig9Var, nn1Var, (byte) 7), new zh6(i2, ig9Var, cls, "editProfile", "editProfile(Lcom/skiy/lane/data/model/EditProfileData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", i, (byte) 19), new k77(id0Var, (byte) 1), new k77(id0Var, (byte) 2));
        this.f2272b = x77Var;
        this.f2273c = x77Var.f39907j;
        e65.m2776G(r00.m9066R(this), null, null, new h86((Object) id0Var, (Object) this, nn1Var, (byte) 21), 3);
    }

    @Override // p000.gk9
    /* JADX INFO: renamed from: s */
    public final void mo319s() {
        x77 x77Var = this.f2272b;
        x77Var.f39919v = true;
        x77Var.m11915c();
        mg8 mg8Var = x77Var.f39907j;
        y77 y77Var = new y77(null, null, null, null, null, null, ((Number) x77Var.f39904g.mo240b()).longValue(), false, 1835007);
        mg8Var.getClass();
        mg8Var.m7181m(null, y77Var);
    }
}
