package p000;

/* JADX INFO: renamed from: td */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0720td implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f33727i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f33728j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ w73 f33729k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ int f33730l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ boolean f33731m;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C0720td(int i, int i2, w73 w73Var, boolean z) {
        this.f33728j = z;
        this.f33729k = w73Var;
        this.f33730l = i;
        this.f33731m = i2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f33727i;
        dc9 dc9Var = dc9.f5870a;
        boolean z = this.f33731m;
        int i = this.f33730l;
        w73 w73Var = this.f33729k;
        boolean z2 = this.f33728j;
        k93 k93Var = (k93) obj;
        ((Integer) obj2).getClass();
        int i2 = i | 1;
        switch (b) {
            case 0:
                AbstractC0498ne.m7473c(i15.m4828F(i2), w73Var, k93Var, z2, z);
                break;
            default:
                b04.m763a(i15.m4828F(i2), z ? 1 : 0, w73Var, k93Var, z2);
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ C0720td(w73 w73Var, boolean z, boolean z2, int i) {
        this.f33729k = w73Var;
        this.f33728j = z;
        this.f33731m = z2;
        this.f33730l = i;
    }
}
