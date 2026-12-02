package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qi6 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f28871i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ long f28872j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ bj6 f28873k;

    public /* synthetic */ qi6(long j, bj6 bj6Var, byte b) {
        this.f28871i = b;
        this.f28872j = j;
        this.f28873k = bj6Var;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001f  */
    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f28871i;
        boolean z = false;
        bj6 bj6Var = this.f28873k;
        long j = this.f28872j;
        switch (b) {
            case 0:
                if (j == bj6Var.f2729A) {
                    z = true;
                }
                break;
            case 1:
                if (j == bj6Var.f2729A) {
                    z = true;
                }
                break;
            default:
                if (j == bj6Var.f2730B) {
                    z = true;
                }
                break;
        }
        return Boolean.valueOf(z);
    }
}
