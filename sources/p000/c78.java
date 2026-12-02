package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c78 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f3821i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ob5 f3822j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ bh1 f3823k;

    public /* synthetic */ c78(ob5 ob5Var, bh1 bh1Var, int i, byte b) {
        this.f3821i = b;
        this.f3822j = ob5Var;
        this.f3823k = bh1Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f3821i;
        dc9 dc9Var = dc9.f5870a;
        bh1 bh1Var = this.f3823k;
        ob5 ob5Var = this.f3822j;
        k93 k93Var = (k93) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                m15.m7049j(ob5Var, bh1Var, k93Var, i15.m4828F(49));
                break;
            case 1:
                z88.m12902c(ob5Var, bh1Var, k93Var, i15.m4828F(1));
                break;
            default:
                cr4.m2066b(ob5Var, bh1Var, k93Var, i15.m4828F(49));
                break;
        }
        return dc9Var;
    }
}
