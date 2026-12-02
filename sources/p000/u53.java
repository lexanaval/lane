package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u53 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f35124i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ bz0 f35125j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ef5 f35126k;

    public /* synthetic */ u53(bz0 bz0Var, ef5 ef5Var, byte b) {
        this.f35124i = b;
        this.f35125j = bz0Var;
        this.f35126k = ef5Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f35124i;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f35126k;
        bz0 bz0Var = this.f35125j;
        switch (b) {
            case 0:
                bz0Var.m1383c(true, new zq0(ef5Var, (byte) 22));
                break;
            default:
                bz0Var.m1381a((w73) ef5Var.getValue());
                break;
        }
        return dc9Var;
    }
}
