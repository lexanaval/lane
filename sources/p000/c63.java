package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c63 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f3756i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f3757j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f3758k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ w73 f3759l;

    public /* synthetic */ c63(boolean z, boolean z2, w73 w73Var, int i, byte b) {
        this.f3756i = b;
        this.f3757j = z;
        this.f3758k = z2;
        this.f3759l = w73Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f3756i;
        dc9 dc9Var = dc9.f5870a;
        w73 w73Var = this.f3759l;
        boolean z = this.f3758k;
        boolean z2 = this.f3757j;
        k93 k93Var = (k93) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                o99.m7867m(i15.m4828F(1), w73Var, k93Var, z2, z);
                break;
            default:
                th8.m10308b(i15.m4828F(385), w73Var, k93Var, z2, z);
                break;
        }
        return dc9Var;
    }
}
