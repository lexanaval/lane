package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gs6 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f11752i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ms6 f11753j;

    public /* synthetic */ gs6(ms6 ms6Var, byte b) {
        this.f11752i = b;
        this.f11753j = ms6Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f11752i;
        ms6 ms6Var = this.f11753j;
        switch (b) {
            case 0:
                return ms6Var.f22709b.m5004m();
            case 1:
                return Long.valueOf(ms6Var.f22709b.m5005n());
            case 2:
                return ms6Var.f22709b.m5004m();
            default:
                return Long.valueOf(ms6Var.f22709b.m5005n());
        }
    }
}
