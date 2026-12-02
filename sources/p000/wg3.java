package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wg3 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f38658i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ long f38659j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ fh3 f38660k;

    public /* synthetic */ wg3(long j, fh3 fh3Var, byte b) {
        this.f38658i = b;
        this.f38659j = j;
        this.f38660k = fh3Var;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001f  */
    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f38658i;
        boolean z = false;
        fh3 fh3Var = this.f38660k;
        long j = this.f38659j;
        switch (b) {
            case 0:
                if (j == fh3Var.f9438o) {
                    z = true;
                }
                break;
            case 1:
                if (j == fh3Var.f9439p) {
                    z = true;
                }
                break;
            default:
                if (j == fh3Var.f9438o) {
                    z = true;
                }
                break;
        }
        return Boolean.valueOf(z);
    }
}
