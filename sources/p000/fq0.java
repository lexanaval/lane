package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fq0 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f9793i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f9794j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ob5 f9795k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ int f9796l;

    public /* synthetic */ fq0(ob5 ob5Var, boolean z, int i) {
        this.f9793i = (byte) 0;
        this.f9795k = ob5Var;
        this.f9794j = z;
        this.f9796l = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f9793i;
        dc9 dc9Var = dc9.f5870a;
        int i = this.f9796l;
        ob5 ob5Var = this.f9795k;
        boolean z = this.f9794j;
        k93 k93Var = (k93) obj;
        ((Integer) obj2).getClass();
        int i2 = i | 1;
        switch (b) {
            case 0:
                fy5.m3813b(i15.m4828F(i2), k93Var, ob5Var, z);
                break;
            case 1:
                vz6.m11217e(i15.m4828F(i2), k93Var, ob5Var, z);
                break;
            case 2:
                tt4.m10380f(i15.m4828F(i2), k93Var, ob5Var, z);
                break;
            default:
                tt4.m10380f(i15.m4828F(i2), k93Var, ob5Var, z);
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ fq0(boolean z, ob5 ob5Var, int i, byte b) {
        this.f9793i = b;
        this.f9794j = z;
        this.f9795k = ob5Var;
        this.f9796l = i;
    }
}
