package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hs5 extends x83 implements n83 {

    /* JADX INFO: renamed from: p */
    public static final hs5 f13277p = new hs5(3, is5.class, "register", "register(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        is5 is5Var = (is5) obj;
        f28 f28Var = (f28) obj2;
        long j = is5Var.f15112a;
        dc9 dc9Var = dc9.f5870a;
        if (j <= 0) {
            f28Var.f8763m = dc9Var;
            return dc9Var;
        }
        RunnableC0172ek runnableC0172ek = new RunnableC0172ek((Object) f28Var, (Object) is5Var, (byte) 27);
        f28Var.getClass();
        qo1 qo1Var = f28Var.f8759i;
        f28Var.f8761k = C0860x5.m11871y(qo1Var).mo3042f(j, runnableC0172ek, qo1Var);
        return dc9Var;
    }
}
