package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f01 extends x83 implements w73 {

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ byte f8639p = 1;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f8640q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f8641r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f8642s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f01(h01 h01Var, im5 im5Var, C0058bh c0058bh) {
        super(0, C0863x8.class, "localRect", "bringIntoView$localRect(Landroidx/compose/foundation/relocation/BringIntoViewResponderNode;Landroidx/compose/ui/layout/LayoutCoordinates;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/geometry/Rect;", 0);
        this.f8640q = h01Var;
        this.f8641r = im5Var;
        this.f8642s = c0058bh;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f8639p;
        Object obj = this.f8642s;
        Object obj2 = this.f8641r;
        Object obj3 = this.f8640q;
        switch (b) {
            case 0:
                return h01.m4342n1((h01) obj3, (im5) obj2, (C0058bh) obj);
            case 1:
                ef5 ef5Var = (ef5) obj2;
                ef5 ef5Var2 = (ef5) obj;
                Boolean bool = Boolean.FALSE;
                ((ef5) obj3).setValue(bool);
                if (((Boolean) ef5Var.getValue()).booleanValue()) {
                    ef5Var2.setValue(Boolean.TRUE);
                }
                ef5Var.setValue(bool);
                return dc9.f5870a;
            default:
                return Boolean.valueOf(j59.m5514h((m83) obj3, (ef5) obj2, (ef5) obj));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f01(m83 m83Var, ef5 ef5Var, ef5 ef5Var2) {
        super(0, C0863x8.class, "canDismiss", "TrackOptionsSheet$canDismiss(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;)Z", 0);
        this.f8640q = m83Var;
        this.f8641r = ef5Var;
        this.f8642s = ef5Var2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f01(ef5 ef5Var, ef5 ef5Var2, ef5 ef5Var3) {
        super(0, C0863x8.class, "closeTimer", "FullPlayerRouteOverlay$closeTimer(Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;)V", 0);
        this.f8640q = ef5Var;
        this.f8641r = ef5Var2;
        this.f8642s = ef5Var3;
    }
}
