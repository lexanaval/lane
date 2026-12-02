package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b60 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f2162i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f2163j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f2164k;

    public /* synthetic */ b60(int i, int i2, byte b) {
        this.f2162i = b;
        this.f2163j = i;
        this.f2164k = i2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f2162i;
        dc9 dc9Var = dc9.f5870a;
        int i = this.f2164k;
        int i2 = this.f2163j;
        k93 k93Var = (k93) obj;
        ((Integer) obj2).intValue();
        int i3 = i | 1;
        switch (b) {
            case 0:
                i60.m4885i(i2, k93Var, i15.m4828F(i3));
                break;
            default:
                c18.m1430l(i2, k93Var, i15.m4828F(i3));
                break;
        }
        return dc9Var;
    }
}
