package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yp1 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f42177i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f42178j;

    public /* synthetic */ yp1(byte b, boolean z) {
        this.f42177i = b;
        this.f42178j = z;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f42177i;
        boolean z = this.f42178j;
        switch (b) {
            case 0:
            case 1:
                return Boolean.valueOf(z);
            case 2:
                return i15.m4847q(z ? "TRACKS" : null);
            default:
                return Boolean.valueOf(!z);
        }
    }
}
