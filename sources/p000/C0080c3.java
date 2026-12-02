package p000;

/* JADX INFO: renamed from: c3 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0080c3 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f3584i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ l36 f3585j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f3586k;

    public /* synthetic */ C0080c3(l36 l36Var, int i, byte b) {
        this.f3584i = b;
        this.f3585j = l36Var;
        this.f3586k = i;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f3584i;
        dc9 dc9Var = dc9.f5870a;
        int i = this.f3586k;
        l36 l36Var = this.f3585j;
        k36 k36Var = (k36) obj;
        switch (b) {
            case 0:
                k36Var.m6007f(l36Var, -i, 0, 0.0f);
                break;
            case 1:
                k36Var.m6007f(l36Var, 0, -i, 0.0f);
                break;
            default:
                k36Var.getClass();
                k36Var.m6007f(l36Var, 0, -i, 0.0f);
                break;
        }
        return dc9Var;
    }
}
