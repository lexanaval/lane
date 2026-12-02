package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f59 extends x83 implements w73 {

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ boolean f8867p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ zo1 f8868q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ ef5 f8869r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ ef5 f8870s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ ef5 f8871t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ ef5 f8872u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f59(boolean z, zo1 zo1Var, ef5 ef5Var, ef5 ef5Var2, ef5 ef5Var3, ef5 ef5Var4) {
        super(0, C0863x8.class, "retryExclusionState", "TrackOptionsSheet$retryExclusionState(ZLkotlinx/coroutines/CoroutineScope;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/State;Landroidx/compose/runtime/MutableState;)V", 0);
        this.f8867p = z;
        this.f8868q = zo1Var;
        this.f8869r = ef5Var;
        this.f8870s = ef5Var2;
        this.f8871t = ef5Var3;
        this.f8872u = ef5Var4;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        if (this.f8867p) {
            ef5 ef5Var = this.f8869r;
            if (!((Boolean) ef5Var.getValue()).booleanValue()) {
                ef5Var.setValue(Boolean.TRUE);
                ef5 ef5Var2 = this.f8870s;
                ef5Var2.setValue(null);
                e65.m2776G(this.f8868q, null, null, new rh6(this.f8871t, ef5Var2, this.f8872u, ef5Var, null, (byte) 13), 3);
            }
        }
        return dc9.f5870a;
    }
}
