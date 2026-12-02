package p000;

/* JADX INFO: renamed from: fq */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0215fq implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f9789i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ob5 f9790j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ bh1 f9791k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ int f9792l;

    public /* synthetic */ C0215fq(ob5 ob5Var, bh1 bh1Var, int i, byte b) {
        this.f9789i = b;
        this.f9790j = ob5Var;
        this.f9791k = bh1Var;
        this.f9792l = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f9789i;
        dc9 dc9Var = dc9.f5870a;
        int i = this.f9792l;
        bh1 bh1Var = this.f9791k;
        ob5 ob5Var = this.f9790j;
        k93 k93Var = (k93) obj;
        ((Integer) obj2).getClass();
        int i2 = i | 1;
        switch (b) {
            case 0:
                mr9.m7297e(ob5Var, bh1Var, k93Var, i15.m4828F(i2));
                break;
            case 1:
                mr9.m7298f(ob5Var, bh1Var, k93Var, i15.m4828F(i2));
                break;
            case 2:
                r22.m9142d(ob5Var, bh1Var, k93Var, i15.m4828F(i2));
                break;
            case 3:
                cp4.m2025h(ob5Var, bh1Var, k93Var, i15.m4828F(i2));
                break;
            default:
                cp4.m2023f(ob5Var, bh1Var, k93Var, i15.m4828F(i2));
                break;
        }
        return dc9Var;
    }
}
