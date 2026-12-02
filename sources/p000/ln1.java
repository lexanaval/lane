package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ln1 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f20088i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f20089j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ w73 f20090k;

    public /* synthetic */ ln1(byte b, w73 w73Var, boolean z) {
        this.f20088i = b;
        this.f20089j = z;
        this.f20090k = w73Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f20088i;
        dc9 dc9Var = dc9.f5870a;
        w73 w73Var = this.f20090k;
        boolean z = this.f20089j;
        switch (b) {
            case 0:
                if (z) {
                    w73Var.mo240b();
                }
                break;
            case 1:
                if (!z) {
                    w73Var.mo240b();
                }
                break;
            case 2:
                if (z) {
                    w73Var.mo240b();
                }
                break;
            case 3:
                if (!z && w73Var != null) {
                    w73Var.mo240b();
                }
                break;
            default:
                if (!z) {
                    w73Var.mo240b();
                }
                break;
        }
        return dc9Var;
    }
}
