package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n50 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f23248i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ jy7 f23249j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f23250k;

    public /* synthetic */ n50(jy7 jy7Var, int i, byte b) {
        this.f23248i = b;
        this.f23249j = jy7Var;
        this.f23250k = i;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001c  */
    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f23248i;
        boolean z = false;
        int i = this.f23250k;
        jy7 jy7Var = this.f23249j;
        switch (b) {
            case 0:
                if (jy7Var.f17010a.m4727h() >= i) {
                    z = true;
                }
                break;
            default:
                if (jy7Var.f17010a.m4727h() >= i) {
                    z = true;
                }
                break;
        }
        return Boolean.valueOf(z);
    }
}
