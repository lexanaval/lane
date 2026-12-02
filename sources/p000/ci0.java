package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ci0 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f4323i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f4324j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ m83 f4325k;

    public /* synthetic */ ci0(boolean z, m83 m83Var, int i, byte b) {
        this.f4323i = b;
        this.f4324j = z;
        this.f4325k = m83Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f4323i;
        dc9 dc9Var = dc9.f5870a;
        m83 m83Var = this.f4325k;
        boolean z = this.f4324j;
        k93 k93Var = (k93) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                C0863x8.m11962i(i15.m4828F(1), m83Var, k93Var, z);
                break;
            default:
                m15.m7043d(i15.m4828F(1), m83Var, k93Var, z);
                break;
        }
        return dc9Var;
    }
}
