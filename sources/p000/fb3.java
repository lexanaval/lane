package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fb3 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f9145i = 0;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f9146j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ jg8 f9147k;

    public /* synthetic */ fb3(jg8 jg8Var, boolean z) {
        this.f9147k = jg8Var;
        this.f9146j = z;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0031  */
    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f9145i;
        boolean z = true;
        jg8 jg8Var = this.f9147k;
        boolean z2 = this.f9146j;
        switch (b) {
            case 0:
                if (((Number) jg8Var.getValue()).floatValue() < 0.98f || z2) {
                    z = false;
                }
                break;
            default:
                if (!z2 && ((Number) jg8Var.getValue()).floatValue() >= 1.0f) {
                    z = false;
                }
                break;
        }
        return Boolean.valueOf(z);
    }

    public /* synthetic */ fb3(boolean z, jg8 jg8Var) {
        this.f9146j = z;
        this.f9147k = jg8Var;
    }
}
