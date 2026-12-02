package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h30 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f12104i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f12105j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ob5 f12106k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ long f12107l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f12108m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f12109n;

    public /* synthetic */ h30(String str, q03 q03Var, long j, p13 p13Var, ob5 ob5Var, int i) {
        this.f12105j = str;
        this.f12108m = q03Var;
        this.f12107l = j;
        this.f12109n = p13Var;
        this.f12106k = ob5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f12104i;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f12109n;
        Object obj4 = this.f12108m;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iM4828F = i15.m4828F(3457);
                p30.m8303d(this.f12105j, (q03) obj4, this.f12107l, (p13) obj3, this.f12106k, (k93) obj, iM4828F);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iM4828F2 = i15.m4828F(24961);
                x57.m11895q(this.f12105j, this.f12106k, this.f12107l, (w73) obj4, (bh1) obj3, (k93) obj, iM4828F2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM4828F3 = i15.m4828F(1);
                k15.m5949f(this.f12105j, this.f12106k, (w73) obj4, (w73) obj3, this.f12107l, (k93) obj, iM4828F3);
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ h30(String str, ob5 ob5Var, long j, w73 w73Var, bh1 bh1Var, int i) {
        this.f12105j = str;
        this.f12106k = ob5Var;
        this.f12107l = j;
        this.f12108m = w73Var;
        this.f12109n = bh1Var;
    }

    public /* synthetic */ h30(String str, ob5 ob5Var, w73 w73Var, w73 w73Var2, long j, int i) {
        this.f12105j = str;
        this.f12106k = ob5Var;
        this.f12108m = w73Var;
        this.f12109n = w73Var2;
        this.f12107l = j;
    }
}
