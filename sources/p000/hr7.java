package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hr7 extends qa4 implements y73 {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ byte f13262j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ir7 f13263k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hr7(ir7 ir7Var, byte b) {
        super(1);
        this.f13262j = b;
        this.f13263k = ir7Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f13262j;
        ir7 ir7Var = this.f13263k;
        switch (b) {
            case 0:
                return Double.valueOf(ir7Var.f15074n.mo954b(nv4.m7750i(((Number) obj).doubleValue(), ir7Var.f15065e, ir7Var.f15066f)));
            default:
                return Double.valueOf(nv4.m7750i(ir7Var.f15071k.mo954b(((Number) obj).doubleValue()), ir7Var.f15065e, ir7Var.f15066f));
        }
    }
}
