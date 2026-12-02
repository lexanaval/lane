package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a44 extends x83 implements n83 {

    /* JADX INFO: renamed from: p */
    public static final a44 f145p = new a44(3, b44.class, "registerSelectForOnJoin", "registerSelectForOnJoin(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        Object objM882W;
        dc9 dc9Var;
        b44 b44Var = (b44) obj;
        f28 f28Var = (f28) obj2;
        int i = b44.f2058k;
        do {
            objM882W = b44Var.m882W();
            boolean z = objM882W instanceof yw3;
            dc9Var = dc9.f5870a;
            if (!z) {
                f28Var.f8763m = dc9Var;
                return dc9Var;
            }
        } while (b44Var.m902m0(objM882W) < 0);
        f28Var.f8761k = b04.m741E(b44Var, true, new x34(b44Var, f28Var));
        return dc9Var;
    }
}
