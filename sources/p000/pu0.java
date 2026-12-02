package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pu0 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f27878i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ y73 f27879j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f27880k;

    public /* synthetic */ pu0(y73 y73Var, boolean z, byte b) {
        this.f27878i = b;
        this.f27879j = y73Var;
        this.f27880k = z;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f27878i;
        dc9 dc9Var = dc9.f5870a;
        boolean z = this.f27880k;
        y73 y73Var = this.f27879j;
        switch (b) {
            case 0:
                y73Var.mo37c(Boolean.valueOf(!z));
                break;
            case 1:
                y73Var.mo37c(z ? hj6.f12914i : hj6.f12915j);
                break;
            case 2:
                y73Var.mo37c(Boolean.valueOf(!z));
                break;
            default:
                y73Var.mo37c(Boolean.valueOf(!z));
                break;
        }
        return dc9Var;
    }
}
