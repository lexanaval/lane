package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ni3 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f23874i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ nj3 f23875j;

    public /* synthetic */ ni3(nj3 nj3Var, byte b) {
        this.f23874i = b;
        this.f23875j = nj3Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f23874i;
        dc9 dc9Var = dc9.f5870a;
        nj3 nj3Var = this.f23875j;
        switch (b) {
            case 0:
                nj3Var.m7587t(false);
                return dc9Var;
            case 1:
                nj3Var.m7587t(true);
                return dc9Var;
            default:
                return Boolean.valueOf(nj3Var.f23906f);
        }
    }
}
