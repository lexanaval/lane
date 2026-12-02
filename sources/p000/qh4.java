package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qh4 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f28817i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ l12 f28818j;

    public /* synthetic */ qh4(l12 l12Var, byte b) {
        this.f28817i = b;
        this.f28818j = l12Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f28817i;
        l12 l12Var = this.f28818j;
        switch (b) {
            case 0:
                return Integer.valueOf(l12Var.mo2602n());
            case 1:
                return Integer.valueOf(l12Var.mo2602n());
            default:
                return Float.valueOf(nv4.m7751j(l12Var.m2600l() + l12Var.m2599k(), 0.0f, 1.0f));
        }
    }
}
