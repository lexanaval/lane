package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qe1 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f28677i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ pv8 f28678j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f28679k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ bh1 f28680l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ int f28681m;

    public /* synthetic */ qe1(pv8 pv8Var, boolean z, bh1 bh1Var, int i, byte b) {
        this.f28677i = b;
        this.f28678j = pv8Var;
        this.f28679k = z;
        this.f28680l = bh1Var;
        this.f28681m = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f28677i;
        dc9 dc9Var = dc9.f5870a;
        int i = this.f28681m;
        bh1 bh1Var = this.f28680l;
        boolean z = this.f28679k;
        pv8 pv8Var = this.f28678j;
        k93 k93Var = (k93) obj;
        ((Integer) obj2).getClass();
        int i2 = i | 1;
        switch (b) {
            case 0:
                ld0.m6751d(pv8Var, z, bh1Var, k93Var, i15.m4828F(i2));
                break;
            default:
                AbstractC0021ak.m335d(pv8Var, z, bh1Var, k93Var, i15.m4828F(i2));
                break;
        }
        return dc9Var;
    }
}
