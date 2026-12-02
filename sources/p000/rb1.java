package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rb1 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f30260i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ w73 f30261j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f30262k;

    public /* synthetic */ rb1(byte b, int i, w73 w73Var) {
        this.f30260i = b;
        this.f30261j = w73Var;
        this.f30262k = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f30260i;
        dc9 dc9Var = dc9.f5870a;
        int i = this.f30262k;
        w73 w73Var = this.f30261j;
        k93 k93Var = (k93) obj;
        ((Integer) obj2).intValue();
        int i2 = i | 1;
        switch (b) {
            case 0:
                z14.m12804b(i15.m4828F(i2), w73Var, k93Var);
                break;
            case 1:
                tb1.m10134b(i15.m4828F(i2), w73Var, k93Var);
                break;
            default:
                gc6.m3999b(i15.m4828F(i2), w73Var, k93Var);
                break;
        }
        return dc9Var;
    }
}
