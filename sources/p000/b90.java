package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b90 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f2289i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ob5 f2290j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ v80 f2291k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ y80 f2292l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ long f2293m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ int f2294n;

    public /* synthetic */ b90(ob5 ob5Var, v80 v80Var, y80 y80Var, long j, int i, byte b) {
        this.f2289i = b;
        this.f2290j = ob5Var;
        this.f2291k = v80Var;
        this.f2292l = y80Var;
        this.f2293m = j;
        this.f2294n = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f2289i;
        dc9 dc9Var = dc9.f5870a;
        int i = this.f2294n;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iM4828F = i15.m4828F(i | 1);
                AbstractC0820w2.m11242b(this.f2290j, this.f2291k, this.f2292l, this.f2293m, (k93) obj, iM4828F);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iM4828F2 = i15.m4828F(i | 1);
                AbstractC0820w2.m11241a(this.f2290j, this.f2291k, this.f2292l, this.f2293m, (k93) obj, iM4828F2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM4828F3 = i15.m4828F(i | 1);
                rj4.m9297a(this.f2290j, this.f2291k, this.f2292l, this.f2293m, (k93) obj, iM4828F3);
                break;
        }
        return dc9Var;
    }
}
