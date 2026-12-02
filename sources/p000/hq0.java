package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hq0 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f13191i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ hc5 f13192j;

    public /* synthetic */ hq0(hc5 hc5Var, byte b) {
        this.f13191i = b;
        this.f13192j = hc5Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f13191i;
        float fMo1630B = 1.0f;
        hc5 hc5Var = this.f13192j;
        switch (b) {
            case 0:
                if (hc5Var != null) {
                    fMo1630B = hc5Var.mo1630B();
                }
                break;
            case 1:
                if (hc5Var != null) {
                    fMo1630B = hc5Var.mo1630B();
                }
                break;
            case 2:
                if (hc5Var != null) {
                    fMo1630B = hc5Var.mo1630B();
                }
                break;
            default:
                return Boolean.valueOf((hc5Var != null ? hc5Var.mo1630B() : 1.0f) > 0.0f);
        }
        return Float.valueOf(fMo1630B);
    }
}
