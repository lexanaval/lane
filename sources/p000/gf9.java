package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gf9 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f11033i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ig9 f11034j;

    public /* synthetic */ gf9(ig9 ig9Var, byte b) {
        this.f11033i = b;
        this.f11034j = ig9Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f11033i;
        ig9 ig9Var = this.f11034j;
        switch (b) {
            case 0:
                return ig9Var.f14552b.m5004m();
            case 1:
                return Long.valueOf(ig9Var.f14552b.m5005n());
            case 2:
                return ig9Var.f14552b.m5004m();
            case 3:
                return Long.valueOf(ig9Var.f14552b.m5005n());
            case 4:
                return ig9Var.f14552b.m5004m();
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return Long.valueOf(ig9Var.f14552b.m5005n());
            default:
                return Long.valueOf(ig9Var.f14552b.m5005n());
        }
    }
}
