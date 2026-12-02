package p000;

/* JADX INFO: renamed from: y9 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0901y9 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f41540i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f41541j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ef5 f41542k;

    public /* synthetic */ C0901y9(boolean z, ef5 ef5Var, byte b) {
        this.f41540i = b;
        this.f41541j = z;
        this.f41542k = ef5Var;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0032  */
    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f41540i;
        boolean z = false;
        ef5 ef5Var = this.f41542k;
        boolean z2 = this.f41541j;
        switch (b) {
            case 0:
                if (!((Boolean) ef5Var.getValue()).booleanValue() && !z2) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                if (!((Boolean) ef5Var.getValue()).booleanValue() && !z2) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                if (z2) {
                    ef5Var.setValue(Boolean.TRUE);
                }
                return dc9.f5870a;
        }
    }
}
