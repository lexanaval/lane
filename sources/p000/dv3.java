package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dv3 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f6736i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f6737j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f6738k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ w73 f6739l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ boolean f6740m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ int f6741n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ byte f6742o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f6743p;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ dv3(String str, boolean z, w73 w73Var, boolean z2, bh1 bh1Var, int i, int i2) {
        this.f6737j = str;
        this.f6738k = z;
        this.f6739l = w73Var;
        this.f6740m = z2;
        this.f6743p = bh1Var;
        this.f6741n = i;
        this.f6742o = i2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f6736i;
        dc9 dc9Var = dc9.f5870a;
        int i = this.f6741n;
        Object obj3 = this.f6743p;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iM4828F = i15.m4828F(i | 1);
                fv3.m3677b(this.f6737j, this.f6738k, this.f6740m, this.f6739l, (ob5) obj3, (k93) obj, iM4828F, this.f6742o);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM4828F2 = i15.m4828F(i | 1);
                hq6.m4669a(this.f6737j, this.f6738k, this.f6739l, this.f6740m, (bh1) obj3, (k93) obj, iM4828F2, this.f6742o);
                break;
        }
        return dc9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ dv3(String str, boolean z, boolean z2, w73 w73Var, ob5 ob5Var, int i, int i2) {
        this.f6737j = str;
        this.f6738k = z;
        this.f6740m = z2;
        this.f6739l = w73Var;
        this.f6743p = ob5Var;
        this.f6741n = i;
        this.f6742o = i2;
    }
}
