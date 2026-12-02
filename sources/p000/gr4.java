package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gr4 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f11683i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ir4 f11684j;

    public /* synthetic */ gr4(ir4 ir4Var, byte b) {
        this.f11683i = b;
        this.f11684j = ir4Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f11683i;
        ir4 ir4Var = this.f11684j;
        switch (b) {
            case 0:
                return ir4Var.f15050b.m5004m();
            default:
                return Long.valueOf(ir4Var.f15050b.m5005n());
        }
    }
}
