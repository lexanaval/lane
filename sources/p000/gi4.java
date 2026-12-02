package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gi4 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f11171i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ii4 f11172j;

    public /* synthetic */ gi4(ii4 ii4Var, byte b) {
        this.f11171i = b;
        this.f11172j = ii4Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f11171i;
        ii4 ii4Var = this.f11172j;
        switch (b) {
            case 0:
                return Float.valueOf(ii4Var.f14632x.mo1176b());
            case 1:
                return Float.valueOf(ii4Var.f14632x.mo1178d());
            default:
                return Float.valueOf(ii4Var.f14632x.mo1175a() - ii4Var.f14632x.mo1177c());
        }
    }
}
