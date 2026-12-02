package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g59 extends x83 implements w73 {

    /* JADX INFO: renamed from: A */
    public final /* synthetic */ ef5 f10562A;

    /* JADX INFO: renamed from: B */
    public final /* synthetic */ w73 f10563B;

    /* JADX INFO: renamed from: C */
    public final /* synthetic */ y73 f10564C;

    /* JADX INFO: renamed from: D */
    public final /* synthetic */ ef5 f10565D;

    /* JADX INFO: renamed from: E */
    public final /* synthetic */ ef5 f10566E;

    /* JADX INFO: renamed from: F */
    public final /* synthetic */ y73 f10567F;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ boolean f10568p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ zo1 f10569q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ ef5 f10570r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ ef5 f10571s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ ef5 f10572t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ bz0 f10573u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ ef5 f10574v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ ef5 f10575w;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ ef5 f10576x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ ef5 f10577y;

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ ef5 f10578z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g59(boolean z, zo1 zo1Var, ef5 ef5Var, ef5 ef5Var2, ef5 ef5Var3, bz0 bz0Var, ef5 ef5Var4, ef5 ef5Var5, ef5 ef5Var6, ef5 ef5Var7, ef5 ef5Var8, ef5 ef5Var9, w73 w73Var, y73 y73Var, ef5 ef5Var10, ef5 ef5Var11, y73 y73Var2) {
        super(0, C0863x8.class, "toggleExclusion", "TrackOptionsSheet$toggleExclusion(ZLkotlinx/coroutines/CoroutineScope;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Lcom/skiy/lane/ui/components/BottomSheetDismissal;Landroidx/compose/runtime/State;Landroidx/compose/runtime/State;Landroidx/compose/runtime/State;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/State;Landroidx/compose/runtime/MutableState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Lkotlin/jvm/functions/Function1;)V", 0);
        this.f10568p = z;
        this.f10569q = zo1Var;
        this.f10570r = ef5Var;
        this.f10571s = ef5Var2;
        this.f10572t = ef5Var3;
        this.f10573u = bz0Var;
        this.f10574v = ef5Var4;
        this.f10575w = ef5Var5;
        this.f10576x = ef5Var6;
        this.f10577y = ef5Var7;
        this.f10578z = ef5Var8;
        this.f10562A = ef5Var9;
        this.f10563B = w73Var;
        this.f10564C = y73Var;
        this.f10565D = ef5Var10;
        this.f10566E = ef5Var11;
        this.f10567F = y73Var2;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        if (this.f10568p) {
            ef5 ef5Var = this.f10570r;
            if (!((Boolean) ef5Var.getValue()).booleanValue()) {
                ef5 ef5Var2 = this.f10571s;
                Boolean bool = (Boolean) ef5Var2.getValue();
                if (bool != null) {
                    boolean zBooleanValue = bool.booleanValue();
                    ef5Var.setValue(Boolean.TRUE);
                    ef5 ef5Var3 = this.f10572t;
                    ef5Var3.setValue(null);
                    e65.m2776G(this.f10569q, null, null, new i59(zBooleanValue, this.f10573u, this.f10574v, this.f10575w, ef5Var2, this.f10576x, this.f10577y, this.f10578z, this.f10562A, this.f10563B, this.f10564C, this.f10565D, this.f10566E, this.f10567F, ef5Var3, ef5Var, null), 3);
                }
            }
        }
        return dc9.f5870a;
    }
}
