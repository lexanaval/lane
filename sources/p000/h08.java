package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h08 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f12000i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ l08 f12001j;

    public /* synthetic */ h08(l08 l08Var, byte b) {
        this.f12000i = b;
        this.f12001j = l08Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f12000i;
        l08 l08Var = this.f12001j;
        switch (b) {
            case 0:
                return l08Var.f18892b.m5004m();
            default:
                return Long.valueOf(l08Var.f18892b.m5005n());
        }
    }
}
