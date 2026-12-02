package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bk6 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f2795i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f2796j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f2797k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ int f2798l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ boolean f2799m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ boolean f2800n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ boolean f2801o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f2802p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ ob5 f2803q;

    public /* synthetic */ bk6(String str, boolean z, v27 v27Var, boolean z2, ob5 ob5Var, boolean z3, Boolean bool, int i) {
        this.f2795i = (byte) 2;
        this.f2796j = str;
        this.f2799m = z;
        this.f2797k = v27Var;
        this.f2800n = z2;
        this.f2803q = ob5Var;
        this.f2801o = z3;
        this.f2802p = bool;
        this.f2798l = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f2795i;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f2797k;
        Object obj4 = this.f2796j;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iM4828F = i15.m4828F(1);
                tt4.m10376b((yi4) obj4, (jq6) obj3, this.f2798l, this.f2799m, this.f2800n, this.f2801o, this.f2802p, this.f2803q, (k93) obj, iM4828F);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iM4828F2 = i15.m4828F(1);
                tt4.m10376b((yi4) obj4, (jq6) obj3, this.f2798l, this.f2799m, this.f2800n, this.f2801o, this.f2802p, this.f2803q, (k93) obj, iM4828F2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM4828F3 = i15.m4828F(this.f2798l | 1);
                s85.m9656c((String) obj4, this.f2799m, (v27) obj3, this.f2800n, this.f2803q, this.f2801o, (Boolean) this.f2802p, (k93) obj, iM4828F3);
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ bk6(yi4 yi4Var, jq6 jq6Var, int i, boolean z, boolean z2, boolean z3, Object obj, ob5 ob5Var, int i2, byte b) {
        this.f2795i = b;
        this.f2796j = yi4Var;
        this.f2797k = jq6Var;
        this.f2798l = i;
        this.f2799m = z;
        this.f2800n = z2;
        this.f2801o = z3;
        this.f2802p = obj;
        this.f2803q = ob5Var;
    }
}
