package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q10 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f28208i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ float f28209j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ob5 f28210k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ int f28211l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f28212m;

    public /* synthetic */ q10(j39 j39Var, ob5 ob5Var, float f, int i) {
        this.f28208i = (byte) 2;
        this.f28212m = j39Var;
        this.f28210k = ob5Var;
        this.f28209j = f;
        this.f28211l = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f28208i;
        dc9 dc9Var = dc9.f5870a;
        int i = this.f28211l;
        float f = this.f28209j;
        ob5 ob5Var = this.f28210k;
        Object obj3 = this.f28212m;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iM4828F = i15.m4828F(i | 1);
                fy5.m3825n(f, iM4828F, (k93) obj, ob5Var, (String) obj3);
                break;
            case 1:
                ((Integer) obj2).getClass();
                o87.m7826a((f98) obj3, f, ob5Var, (k93) obj, i15.m4828F(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                j59.m5509c((j39) obj3, ob5Var, f, (k93) obj, i15.m4828F(i | 1));
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ q10(byte b, float f, int i, ob5 ob5Var, Object obj) {
        this.f28208i = b;
        this.f28212m = obj;
        this.f28209j = f;
        this.f28210k = ob5Var;
        this.f28211l = i;
    }
}
