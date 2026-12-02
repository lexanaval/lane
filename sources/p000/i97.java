package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i97 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f14113i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ca7 f14114j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ef5 f14115k;

    public /* synthetic */ i97(ca7 ca7Var, ef5 ef5Var, byte b) {
        this.f14113i = b;
        this.f14114j = ca7Var;
        this.f14115k = ef5Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f14113i;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f14115k;
        ca7 ca7Var = this.f14114j;
        switch (b) {
            case 0:
                ca7Var.f3988h.m10633d();
                ef5Var.setValue(Boolean.FALSE);
                break;
            default:
                if (((v67) ca7Var.f3989i.f32186i.getValue()).f36669g == null) {
                    ef5Var.setValue(Boolean.FALSE);
                } else {
                    ca7Var.f3988h.m10633d();
                }
                break;
        }
        return dc9Var;
    }
}
