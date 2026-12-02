package p000;

/* JADX INFO: renamed from: zc */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0941zc implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f43126i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ob5 f43127j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ float f43128k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ byte f43129l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f43130m;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C0941zc(ob5 ob5Var, float f, int i, int i2, byte b) {
        this.f43126i = b;
        this.f43127j = ob5Var;
        this.f43128k = f;
        this.f43129l = i;
        this.f43130m = i2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f43126i;
        dc9 dc9Var = dc9.f5870a;
        byte b2 = this.f43130m;
        byte b3 = this.f43129l;
        float f = this.f43128k;
        ob5 ob5Var = this.f43127j;
        k93 k93Var = (k93) obj;
        ((Integer) obj2).getClass();
        int i = b3 | 1;
        switch (b) {
            case 0:
                AbstractC0498ne.m7476f(ob5Var, f, k93Var, i15.m4828F(i), b2);
                break;
            default:
                hq6.m4675g(ob5Var, f, k93Var, i15.m4828F(i), b2);
                break;
        }
        return dc9Var;
    }
}
