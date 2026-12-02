package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s79 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f31762i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ b89 f31763j;

    public /* synthetic */ s79(b89 b89Var, byte b) {
        this.f31762i = b;
        this.f31763j = b89Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f31762i;
        b89 b89Var = this.f31763j;
        switch (b) {
            case 0:
                return Boolean.valueOf(!z14.m12812k(b89Var.f2277d.getValue(), b89Var.f2274a.mo5295h1()) || b89Var.m962g() || ((Boolean) b89Var.f2282i.getValue()).booleanValue());
            default:
                return Long.valueOf(b89Var.m957b());
        }
    }
}
