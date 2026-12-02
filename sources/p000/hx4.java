package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hx4 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f13434i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ hy5 f13435j;

    public /* synthetic */ hx4(hy5 hy5Var, byte b) {
        this.f13434i = b;
        this.f13435j = hy5Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f13434i;
        hy5 hy5Var = this.f13435j;
        switch (b) {
            case 0:
                return Integer.valueOf(hy5Var.m4727h());
            case 1:
                return Integer.valueOf(hy5Var.m4727h());
            default:
                hy5Var.m4728i(hy5Var.m4727h() + 1);
                return dc9.f5870a;
        }
    }
}
