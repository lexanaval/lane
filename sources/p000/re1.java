package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class re1 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f30348i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ yu8 f30349j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ bh1 f30350k;

    public /* synthetic */ re1(yu8 yu8Var, bh1 bh1Var, int i, byte b) {
        this.f30348i = b;
        this.f30349j = yu8Var;
        this.f30350k = bh1Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f30348i;
        dc9 dc9Var = dc9.f5870a;
        bh1 bh1Var = this.f30350k;
        yu8 yu8Var = this.f30349j;
        k93 k93Var = (k93) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                ld0.m6750c(yu8Var, bh1Var, k93Var, i15.m4828F(49));
                break;
            default:
                AbstractC0021ak.m334c(yu8Var, bh1Var, k93Var, i15.m4828F(49));
                break;
        }
        return dc9Var;
    }
}
