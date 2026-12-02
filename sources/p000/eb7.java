package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class eb7 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f7434i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ long f7435j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f7436k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f7437l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ short f7438m;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ eb7(String str, ob5 ob5Var, long j, int i) {
        this.f7434i = (byte) 2;
        this.f7436k = str;
        this.f7437l = ob5Var;
        this.f7435j = j;
        this.f7438m = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f7434i;
        dc9 dc9Var = dc9.f5870a;
        short s = this.f7438m;
        Object obj3 = this.f7437l;
        Object obj4 = this.f7436k;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iM4828F = i15.m4828F(s | 1);
                cp4.m2024g(this.f7435j, (lx8) obj4, (bh1) obj3, (k93) obj, iM4828F);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iM4828F2 = i15.m4828F(s | 1);
                vz4.m11189c(this.f7435j, (lx8) obj4, (bh1) obj3, (k93) obj, iM4828F2);
                break;
            default:
                k93 k93Var = (k93) obj;
                ((Integer) obj2).getClass();
                int iM4828F3 = i15.m4828F(s | 1);
                long j = this.f7435j;
                cy6.m2165b(iM4828F3, j, k93Var, (ob5) obj3, (String) obj4);
                break;
        }
        return dc9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ eb7(long j, lx8 lx8Var, bh1 bh1Var, int i, byte b) {
        this.f7434i = b;
        this.f7435j = j;
        this.f7436k = lx8Var;
        this.f7437l = bh1Var;
        this.f7438m = i;
    }
}
