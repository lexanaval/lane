package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h84 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f12363i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0249gn f12364j;

    public /* synthetic */ h84(C0249gn c0249gn, byte b) {
        this.f12363i = b;
        this.f12364j = c0249gn;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f12363i;
        C0249gn c0249gn = this.f12364j;
        switch (b) {
            case 0:
                return c0249gn.m4164d();
            default:
                return new ub0(C0249gn.m4160b(), C0249gn.m4161c(), c0249gn.m4163a());
        }
    }
}
